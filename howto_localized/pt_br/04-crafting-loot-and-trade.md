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
  "untag": ["minecraft:stick"],
  "withPlacedForm": true,
  "bridges": true
}
```

| Chave            | Obrigatória | Valor                                    | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ---------------- | ----------- | ---------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `names`          | não         | lista de nomes de blocos e itens         | nenhum  | O que é desativado. Metadados como terceira parte, `"thermalfoundation:material:128"`, desativam apenas esse item, e `:*` todos os metadados. Um nome terminado em `*` casa com todo nome que começa com o restante. `"@tab:buildingBlocks"` casa com todo item daquela aba criativa, escrito com o rótulo da aba como texto sensível a maiúsculas depois de `@tab:`; um rótulo desconhecido registra um erro no log, que lista os rótulos conhecidos, e não casa com nada. `"*"` sozinho significa tudo                                                                                                          |
| `namespaces`     | não         | lista de ids de mods                     | nenhum  | Todo bloco e item do mod                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `oreDict`        | não         | lista de nomes do dicionário de minérios | nenhum  | Todo item registrado sob o nome, que passa a ficar vazio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `hideOnly`       | não         | `true` ou `false`                        | `false` | Com `true`, o arquivo esconde o que lista apenas no JEI e no HEI. Esses blocos e itens continuam fabricáveis, colocáveis e utilizáveis                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `untag`          | não         | lista de nomes de blocos e itens         | nenhum  | Tira os itens listados de todos os nomes do dicionário de minérios de uma vez. Eles continuam no jogo, ao contrário dos desativados. Os nomes se escrevem como em `names`                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `hideCategories` | não         | lista de ids de categorias do JEI        | nenhum  | Categorias de receitas do JEI a esconder, pelo id que o JEI dá à categoria, como `minecraft.smelting` para receitas de fornalha. Toda categoria listada some do JEI e do HEI, com as suas receitas. Vale em todo arquivo, qualquer que seja o valor de `hideOnly`, e não muda nada no jogo em si. Um id que nenhum plugin carregado registra vai para o log como erro, e a categoria continua aparecendo como antes. Não faz nada sem JEI ou HEI. Um pacote que esconde categorias sem um arquivo de desativação faz isso em um [arquivo de visualização](10-other-mods.md#arquivos-de-visualizador-de-receitas). |
| `fluids`         | não         | lista de nomes de fluido                 | nenhum  | Todo item que contém um destes fluidos, como um balde cheio, um item de tanque ou um canister, fica desativado como um item listado, e por isso não pode ser usado, colocado nem recolhido, e o fluido não pode ser retirado dele. Os nomes são os de fluido do 1.12.2, como `lava`; um nome que não é de um fluido registrado vai para o log como erro                                                                                                                                                                                                                                                           |
| `dimensions`     | não         | lista de dimensões                       | nenhum  | Limita o que o arquivo desativa para uso, colocação, coleta e varredura a estas dimensões, por id como `-1` ou por nome como `the_nether`. Receitas, saques e trocas continuam desativados em todos os lugares. Um arquivo sem este campo desativa em todos os lugares                                                                                                                                                                                                                                                                                                                                            |
| `requires`       | não         | lista de ids de mods                     | nenhum  | O arquivo é ignorado a menos que todos estejam carregados. Entradas `config:` e `file:` funcionam como em todo o resto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `withPlacedForm` | não         | `true` ou `false`                        | `false` | `true` também desativa, para cada item que este arquivo seleciona, o item em que ele é colocado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `bridges`        | não         | `true` ou `false`                        | `false` | `true` também remove entradas desativadas das máquinas alcançadas por uma [ponte de receitas](#receitas-de-máquinas). Um arquivo que a define a liga para todos os arquivos de desativação                                                                                                                                                                                                                                                                                                                                                                                                                        |

Um bloco ou item desativado:

- sai de todas as abas criativas e da aba de busca, e fica oculto no JEI e no HEI
- não tem receita que o produza nem que o use: toda receita de criação com ele como resultado sai, e também toda receita de criação com um espaço que só ele pode preencher, junto com toda receita de fornalha que o derreta ou derreta algo até ele. Um espaço que também aceita outra coisa mantém sua receita, e um espaço de dicionário de minérios simplesmente perde a receita junto com o nome
- é retirado de todo nome do dicionário de minérios
- é removido de todo sorteio de saque de baús, mobs e pesca, de drops de blocos e de trocas de aldeões, e uma pilha dele solta desaparece
- não pode ser colocado, usado, usado para atacar nem coletado, e a pilha na mão é apagada quando um jogador tenta
- é apagado onde quer que uma pilha dele apareça: do inventário e do baú do Ender de um jogador ao entrar e a cada segundo depois, de qualquer contêiner quando um jogador o abre, de baús e outros inventários conforme o chunk deles carrega, e de um armazenamento de Ender do pack ao entrar e sempre que ele é aberto ou alcançado por automação. A varredura também cobre o que mobs e entidades carregam, verificado quando entram no mundo ou quando o chunk deles carrega: molduras de item, suportes de armadura e equipamento de mobs, baús de carrinho de mina, inventários de cavalos e aldeões e o armazenamento de entidades do pack, que também recusa uma pilha desativada vinda de automação
- é removido do mundo onde está colocado: cada bloco dele vira ar, junto com sua entidade de bloco, conforme seu chunk carrega, e de novo quando o chunk e seus vizinhos são populados, então um bloco que a geração de mundo decora também é varrido
- nunca é colocado por uma reação de fluido nem por uma troca `becomes` de dureza: uma reação ou troca que colocaria um bloco desativado não coloca nada, e o registro informa isso na inicialização

Para trocar blocos colocados por outra coisa em vez de removê-los, dê a eles uma linha `blockReplacements` como `thermalfoundation:ore=minecraft:stone` no modelo de mundo, veja [Substituições](09-control-2.md#substituições). Um bloco que o processo de substituição troca fica por conta dele. As receitas que outro mod mantém dentro de suas próprias máquinas pertencem a esse mod e não são alcançadas, exceto as que uma ponte de receitas alcança quando `bridges` é `true`. Os arquivos são lidos uma vez na inicialização, e `content.disabled` na config desativa a pasta, o que exige reinício.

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
  "tooltip": "Reserved for the miners team",
  "message": "Only the miners team can craft this",
  "withPlacedForm": true
}
```

| Chave                                                                                                   | Obrigatória | Valor                                    | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                            |
| ------------------------------------------------------------------------------------------------------- | ----------- | ---------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | sim         | `namespace:path`                         | nenhum  | O avanço que o jogador precisa ter conquistado para que esses itens apareçam para ele. Um arquivo sem este campo nem uma das chaves de condição abaixo continua bloqueado para todos, assim como um que cita um avanço que nenhum pack define; o registro avisa ao iniciar o servidor                                                                |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como em um bloqueio de receita           | nenhum  | A posição que um jogador precisa ter, verificada como em um bloqueio de receita. Com `advancement` definido, o jogador precisa dos dois                                                                                                                                                                                                              |
| `data`                                                                                                  | não         | objeto ou lista de objetos               | nenhum  | Verificações de dados sincronizados que o jogador precisa atender, escritas como o `data` de um portão de spawn. Todas as verificações precisam valer                                                                                                                                                                                                |
| `worn`                                                                                                  | não         | nome de item                             | nenhum  | Um item que o jogador precisa vestir em um slot de armadura, ou em um slot de Baubles quando Baubles está instalado                                                                                                                                                                                                                                  |
| `gate`                                                                                                  | não         | id de portão                             | nenhum  | Um [portão](06-the-world-2.md#passagens) que o jogador precisa ter desbloqueado. Um portão que nada define nunca abre                                                                                                                                                                                                                                |
| `names`                                                                                                 | não         | lista de nomes de itens                  | nenhum  | O que é bloqueado. Metadados como terceira parte, `"thermalfoundation:material:128"`, bloqueiam apenas esse item, e `:*` todos os metadados. Um nome terminado em `*` casa com todo nome que começa com o restante. `"@tab:buildingBlocks"` casa com todo item daquela aba criativa, como em um arquivo de desativação. `"*"` sozinho significa tudo |
| `namespaces`                                                                                            | não         | lista de ids de mods                     | nenhum  | Todo item do mod                                                                                                                                                                                                                                                                                                                                     |
| `oreDict`                                                                                               | não         | lista de nomes do dicionário de minérios | nenhum  | Todo item registrado sob o nome                                                                                                                                                                                                                                                                                                                      |
| `fluids`                                                                                                | não         | lista de nomes de fluido                 | nenhum  | Todo item que contém um destes fluidos, como um balde cheio ou um item de tanque. Os nomes são nomes de fluido do 1.12.2, como `lava`                                                                                                                                                                                                                |
| `recipes`                                                                                               | não         | `true` ou `false`                        | `false` | `true` também barra a criação: uma receita de criação cujo resultado é um destes itens mostra um espaço de resultado vazio enquanto o bloqueio está fechado para aquele jogador, do mesmo jeito que um [bloqueio de receita](#bloqueios-de-receitas) faz. Um jogador que cumpriu o bloqueio cria normalmente                                         |
| `tooltip`                                                                                               | não         | texto                                    | nenhum  | Uma linha acrescentada à dica de um item bloqueado enquanto a condição de `team`, `notTeam`, `anyTeam` ou de placar do jogador falha. O cliente vê os times sempre e um placar só quando o placar enviou esse objetivo, então um bloqueio que espera por `tag`, `dietAtLeast`, `data`, `worn`, `gate` ou um avanço não mostra linha                  |
| `requires`                                                                                              | não         | lista de ids de mods                     | nenhum  | O arquivo é ignorado a menos que todos estejam carregados. Entradas `config:` e `file:` funcionam como em todo o resto                                                                                                                                                                                                                               |
| `message`                                                                                               | não         | texto ou `card:<id>`                     | nenhum  | Texto simples, não uma chave de idioma, mostrado em vermelho com as marcações de texto usuais (negrito, itálico, código) acima da barra de atalhos quando o bloqueio impede uma criação, então só com `recipes` definido como `true`, no máximo uma vez a cada 2 segundos. `card:<id>` mostra esse cartão no lugar                                   |
| `withPlacedForm`                                                                                        | não         | `true` ou `false`                        | `false` | `true` também bloqueia, para cada item que este arquivo seleciona, o item em que ele é colocado                                                                                                                                                                                                                                                      |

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
    { "input": "mypack:ruby_ore", "output": "mypack:ruby", "count": 2, "experience": 1.0, "time": 100 }
  ],
  "fuel_conversions": [
    { "smelted": "minecraft:sponge:1", "fuel": "minecraft:bucket", "leaves": "minecraft:water_bucket" }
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
| `time`       | não         | int, ticks   | `200`  | Quanto tempo leva uma fundição, no mínimo 1                                                                               |

Uma adição cuja entrada algo já funde é ignorada, e o log informa em que essa entrada se funde agora; remova essa receita no mesmo arquivo para substituí-la. A exceção é uma adição com a mesma entrada e saída de uma receita existente e um `time` diferente de 200, que apenas define o tempo dessa receita.

As entradas em `remove` são um nome de item simples, que remove toda receita que o produz, ou um objeto que cita `input`, `result` ou ambos para restringir a remoção. Um `input` que começa com `#` é um nome de dicionário de minérios e remove as receitas de todo item sob ele. Uma remoção que não cita nenhum dos dois é ignorada, e o log avisa.

`fuel_conversions` é uma lista de regras para o espaço de combustível: quando uma fornalha termina de fundir um `smelted` com `fuel` nesse espaço, todo o conteúdo do espaço é substituído por um item `leaves`, do jeito que uma esponja molhada com balde vazio deixa um balde de água. Vence a regra posterior.

| Chave     | Obrigatório | Valor                         | Padrão | O que faz                                           |
| --------- | ----------- | ----------------------------- | ------ | --------------------------------------------------- |
| `smelted` | sim         | nome de item, nome `#` ou `*` | nenhum | O que precisa ser fundido                           |
| `fuel`    | sim         | nome de item, nome `#` ou `*` | nenhum | O que precisa estar no espaço de combustível        |
| `leaves`  | sim         | nome de item                  | nenhum | O que o espaço de combustível passa a conter depois |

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

O nome do arquivo é de sua escolha, só a pasta é lida, e vários arquivos se acumulam. Apaga receitas de criação, e outros tipos de receita como descrevem `types` e as chaves abaixo. Uma receita sai quando qualquer um dos seletores casa com ela, ou, com `match` definido como `all`, quando todas as chaves listadas no arquivo casam com ela.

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

`outputNbt` escolhe uma receita pelo NBT do seu resultado, e `grid` pelo layout em que ela é criada. Este arquivo remove a receita de tocha em formato:

```json
{
  "grid": { "pattern": ["C", "S"], "key": { "C": "minecraft:coal", "S": "#stickWood" } }
}
```

Este remove receitas cujo resultado carrega a tag:

```json
{
  "outputNbt": "{display:{Name:\"Old Blade\"}}"
}
```

| Chave             | Obrigatória | Valor                  | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ----------------- | ----------- | ---------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`        | não         | lista de strings       | nenhum  | Ids de mods, namespaces de pacote ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                                                                                                                                                                                                                                                               |
| `includeScripted` | não         | booleano               | `false` | `true`: este arquivo também remove as receitas poupadas citadas abaixo; `false`: elas continuam                                                                                                                                                                                                                                                                                                                                                                                                              |
| `names`           | não         | lista                  | nenhum  | Nomes de receitas a remover. Um `*` no fim casa com todo nome que começa com aquele texto                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `namespaces`      | não         | lista                  | nenhum  | Toda receita desses namespaces                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `outputs`         | não         | lista de nomes de item | nenhum  | Toda receita que cria um desses itens. Um nome que começa com `#` é um nome de dicionário de minérios e casa com toda receita cujo resultado está nele                                                                                                                                                                                                                                                                                                                                                       |
| `inputs`          | não         | lista de nomes de item | nenhum  | Toda receita com um ingrediente em que um desses itens encaixa. Um nome que começa com `#` é um nome de dicionário de minérios                                                                                                                                                                                                                                                                                                                                                                               |
| `regex`           | não         | lista de texto         | nenhum  | Uma expressão regular Java que casa com qualquer parte do nome da receita (encontrada, não uma correspondência inteira; ancore com `^` e `$`), como `minecraft:oak_.*`                                                                                                                                                                                                                                                                                                                                       |
| `types`           | não         | lista                  | nenhum  | Na 1.12.2 nomeia tipos de receita: `minecraft:crafting` (com e sem forma), `minecraft:smelting`, `minecraft:brewing` (receitas de fermentação do Forge e as misturas do vanilla), `minecraft:anvil` (trabalhos de bigorna do pacote), um id de ponte como `ie:crusher`, ou um glob como `ie:*`. `*` e `minecraft:*` nunca alcançam fundição, fermentação ou bigorna, então nomeie esses. Com `match` definido como `any`, seleciona tipos inteiros; com `all`, restringe as outras chaves aos tipos listados |
| `paths`           | não         | lista                  | nenhum  | Não disponível no 1.12.2, que lê os ingredientes do objeto da receita. O log avisa uma vez por arquivo e a chave é ignorada                                                                                                                                                                                                                                                                                                                                                                                  |
| `groups`          | não         | lista de texto         | nenhum  | Toda receita cujo texto `group` está entre estes                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `match`           | não         | `any` ou `all`         | `any`   | `any`: uma receita é selecionada quando qualquer chave listada casa. `all`: só quando todas as chaves listadas casam; dentro de uma chave, basta qualquer um dos valores dela. Qualquer outro valor registra uma linha no log e não seleciona nada. Cada arquivo mantém o seu próprio `match`                                                                                                                                                                                                                |
| `outputNbt`       | não         | texto SNBT             | nenhum  | Receitas cujo resultado contém este NBT. Casamento parcial, então o resultado pode ter mais. Funciona sozinho; com outras chaves ao lado, todas devem valer                                                                                                                                                                                                                                                                                                                                                  |
| `grid`            | não         | objeto ou lista        | nenhum  | Receitas criadas dessa forma. Um objeto com `pattern` e `key` é um layout com forma do mesmo tamanho, a forma espelhada também aceita, sendo um espaço um slot vazio. Uma lista é um layout sem forma com a mesma contagem. Cada célula é `mod:item`, `mod:item:meta` ou `#ore` e deve ser igual ao que o slot aceita. Nunca casa com entradas de fornalha, fermentação, bigorna ou ponte. Funciona sozinho; com outras chaves ao lado, todas devem valer                                                    |

Um seletor só com `types` funciona em `recipe_removals`, no escopo de uma troca, nas reescritas de receita e nas dicas de ferramenta dos bloqueios de receitas. Um pacote que listava `types` antes na 1.12.2 tinha a chave ignorada; agora seleciona tipos inteiros com `any` e restringe com `all`. Numa ponte de máquina, um texto de entrada ou saída sem `:` é o nome de um fluido, e `gas:<nome>` nomeia um gás do Mekanism. Um bloco numa receita, como a entrada da Margarida Pura, casa como o seu item ou pelo nome do fluido quando for um fluido, como a água. Um seletor que nomeia um id de ponte em `types` também remove as receitas de máquina daquela ponte, e o resumo as conta separadas das receitas de criação.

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
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle", "slot": 2 },
    { "ingredient": "minecraft:shears", "mode": "damage", "damage": 2 }
  ]
}
```

| Chave       | Obrigatória                                                                                            | Valor                | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ----------- | ------------------------------------------------------------------------------------------------------ | -------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`  | não                                                                                                    | lista de ids de mods | nenhum | O arquivo só é lido quando todos esses mods estão carregados                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `swaps`     | sim, a menos que o arquivo tenha `remainder`, `transfer`, `template`, `edit`, `script` ou `scriptFile` | lista                | nenhum | As trocas, aplicadas em ordem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `transfer`  | não                                                                                                    | objeto               | nenhum | Um arquivo com `transfer` e um objeto `recipes`, e sem `swaps`, faz as receitas de criação indicadas levarem dados da grade para o resultado, como descrito em Transferência abaixo                                                                                                                                                                                                                                                                                                                           |
| `remainder` | não                                                                                                    | lista                | nenhum | Um arquivo com `remainder` e um objeto `recipes`, e sem `swaps`, define o que as receitas de criação indicadas deixam na grade: cada entrada tem um `ingredient` (nome de item ou nome de dicionário com `#`) e um item `returns`, mais um `slot` opcional (o índice da grade a partir de 0, como em Regras de criação; sem ele, todo slot conta). Cada `ingredient` consumido deixa `returns`, no lugar do que deixava antes. `recipes` aceita os seletores de [Remoções de receitas](#remoções-de-receitas) |

Entradas em `remainder`:

| Chave        | Obrigatório     | Valor                                           | Padrão    | O que faz                                                                                                                             |
| ------------ | --------------- | ----------------------------------------------- | --------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `ingredient` | sim             | nome de item ou nome `#`                        | nenhum    | O ingrediente consumido ao qual a entrada se aplica                                                                                   |
| `returns`    | no modo `fixed` | nome de item, `"self"`, `"none"` ou objeto      | nenhum    | O que deixa. `"self"` é o mesmo que `reuse` e `"none"` o mesmo que `none`; ambos, e a forma de objeto, contam só no modo `fixed`      |
| `slot`       | não             | int                                             | todo slot | O índice da grade a partir de 0, como em Regras de criação                                                                            |
| `mode`       | não             | `fixed`, `reuse`, `damage`, `none` ou `destroy` | `fixed`   | `fixed` deixa `returns`; `reuse` deixa o próprio ingrediente; `damage` deixa ele danificado; `none` e `destroy` deixam o espaço vazio |
| `amount`     | não             | int                                             | `1`       | Quantos são devolvidos, nos modos `fixed`, `reuse` e `damage`. No modo `fixed` sem ele, vale a contagem escrita em `returns`          |
| `damage`     | não             | int                                             | `1`       | Dano somado no modo `damage`. Um item que passa do máximo quebra, e um sem durabilidade não muda                                      |
| `nbt`        | não             | texto SNBT                                      | nenhum    | Mesclado ao que é devolvido                                                                                                           |

Entradas em `swaps`:

| Chave      | Obrigatória | Valor        | Padrão       | O que faz                                                                                                                                                                                                                                                                                                                               |
| ---------- | ----------- | ------------ | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`     | sim         | objeto       | nenhum       | O que é substituído: `names` (com um valor de metadados como terceira parte, `:*` para todos, ou um `*` no final), `namespaces` e `oreDict`, as chaves de [Blocos e itens desativados](#blocos-e-itens-desativados)                                                                                                                     |
| `to`       | sim         | nome de item | nenhum       | O que ocupa o lugar, com um valor de metadados opcional, como `thermalfoundation:material:128`. Um curinga ou item desconhecido pula a entrada e o log avisa                                                                                                                                                                            |
| `output`   | não         | booleano     | `false`      | `true`: também substitui `from` onde ele é o que uma receita produz. A quantidade permanece. `false`: as saídas ficam como estão                                                                                                                                                                                                        |
| `recipes`  | não         | objeto       | cada receita | Limita a troca às receitas de criação que o seu seletor escolhe, com as mesmas chaves e o mesmo `match` de [Remoções de receitas](#remoções-de-receitas). Uma entrada com `recipes` deixa as receitas de fornalha em paz, já que elas não têm nome. Trabalhos de fermentação e bigorna só são trocados quando `recipes.types` os nomeia |
| `types`    | não         | lista        | nenhum       | Não é lida diretamente em uma entrada de troca na 1.12.2; indique os tipos em `recipes.types`. A entrada continua funcionando para receitas de criação e de fornalha, e o log diz `A swap in <file> has types, which 1.12.2 does not read, ignoring it`                                                                                 |
| `except`   | não         | objeto       | nenhum       | Deixa de fora as receitas que seleciona: as chaves de `recipes` e também `outputs`, os nomes de itens ou nomes com `#` do que uma receita produz                                                                                                                                                                                        |
| `to` + NBT | não         | texto        | nenhum       | `to` pode levar NBT depois do nome, como `mod:sword{Tier:2}`. Um espaço trocado então aceita apenas itens com esse NBT, e um resultado trocado o carrega. A 1.12.2 não mexe nas entradas de fornalha com ele. Na 1.21.1 e na 26.x cada componente deve ser exatamente igual                                                             |
| `paths`    | não         | lista        | nenhum       | Não é lida na 1.12.2. A entrada continua funcionando para receitas de criação e de fornalha, e o log diz `A swap in <file> has paths, which 1.12.2 does not read, ignoring it`                                                                                                                                                          |

Um slot que aceita só itens `from` vira `to`. Um slot que também aceita outros itens mantém esses e passa a aceitar `to` também, mas perde a ligação com o dicionário de minérios, então um item adicionado depois a esse nome não é pego ali. Um item oculto nas abas criativas também sai desse slot.

Na 1.12.2 um `to` que começa com `#` é um nome do dicionário de minérios, então um espaço trocado aceita qualquer item sob ele. As entradas de fornalha ficam como estão, e `output` é registrado no log e ignorado com ele. Também não consegue trocar um resultado de fermentação, nem um reagente de fermentação que não seja item. A 1.12.2 alcança apenas receitas de criação e de fornalha. Não há tipos de receita, então nada fora delas é reescrito.

Trabalhos de fermentação e bigorna só são tocados quando `recipes.types` nomeia `minecraft:brewing` ou `minecraft:anvil`, e então `output` troca os resultados deles também. Misturas de poção ficam como estão.

Um `to` que o próprio `from` também inclui é mantido: os outros itens de `from` são trocados, e um slot que só contém `to` fica como está. Um ingrediente de fornalha não é trocado quando `to` já vira outra coisa na fornalha, e o log indica essa receita.

As trocas rodam quando o carregamento termina, depois que remoções e bloqueios de receitas escolheram suas receitas, então eles ainda julgam uma receita pelo que ela produzia antes da troca. [Blocos e itens desativados](#blocos-e-itens-desativados) e os [bloqueios de receitas](#bloqueios-de-receitas) enxergam a receita já trocada.

Receitas de criação com forma e sem forma, do vanilla e do Forge, são reescritas, além da fornalha, das máquinas com ponte e dos trabalhos de fermentação e bigorna quando nomeados. Uma receita de outro mod com tipo próprio que cite um item trocado fica como está, e o log cita o tipo uma vez com um exemplo. O log resume: `Replaced N ingredient(s) and N result(s) in N crafting and N furnace recipe(s)`, e `Left N recipe(s) of N type(s) alone` quando alguma ficou.

As trocas também reescrevem as receitas de máquina de uma ponte ([Receitas de máquinas](#receitas-de-máquinas)). Uma troca com escopo, ou seja, com `recipes`, alcança uma ponte só quando o `recipes.types` dela lista o id da ponte, e uma troca sem escopo alcança todas as pontes. Nomes de minério ficam como estão e são registrados no log: uma entrada que nomeia um deles é pulada, e o log diz `Left <n> entry(ies) of bridge <id> alone, they name a replaced item where RDPL cannot rewrite it`. Fluidos e gases nunca são reescritos e não são registrados. O resumo conta o que foi trocado como `Replaced <n> item(s) in <n> entry(ies) of bridge <id>`.

Uma reescrita de receitas também pode mudar as entradas de máquina de uma ponte, só com `edit`. Cada `path` é um membro da entrada de máquina; um número, texto ou booleano existente pode ser definido ou trocado por um do mesmo tipo, nada é adicionado, e `multiply` também escala as contagens de pilha. Um `template` ou `script` apontado para uma ponte registra um erro no log e é ignorado.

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

| Chave        | Obrigatória                | Valor         | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ------------ | -------------------------- | ------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | não                        | lista de mods | nenhum | O arquivo só é lido quando todos esses mods estão carregados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `recipes`    | um de `recipes` ou `types` | objeto        | nenhum | Quais receitas, com as mesmas chaves e o mesmo `match` de [Remoções de receitas](#remoções-de-receitas): `names` (um `*` no final casa com todo nome que começa com esse texto), `namespaces`, `regex`, uma lista de expressões testadas contra o id inteiro da receita, como `minecraft:iron_ingot`, onde casar em qualquer ponto conta, e também `outputs`, `inputs`, `groups` e `types`. Na 1.12.2, `inputs`, `outputs` e `groups` leem a receita registrada, e `types` funciona como em [Remoções de receitas](#remoções-de-receitas). Um `regex` que não é válido é registrado no log e o arquivo é pulado |
| `types`      | um de `recipes` ou `types` | lista         | nenhum | A string `type` do JSON da receita, com um `*` no final para um prefixo, como em `types` de uma troca. Um tipo escrito sem namespace, como faz o vanilla, conta no namespace da própria receita, então `crafting_shaped` num arquivo do vanilla é `minecraft:crafting_shaped`                                                                                                                                                                                                                                                                                                                                   |
| `template`   | não                        | objeto        | nenhum | A receita vira este objeto. Em toda string, `{path}` é trocado pelo que a receita antiga tem naquele caminho com pontos, como `{result.item}` ou `{ingredients.0.item}`. Uma string que é só um marcador recebe o valor como ele é, seja número, texto, objeto ou lista. Um marcador dentro de um texto maior precisa de um valor único; do contrário a receita fica como está e o log diz por quê. Um caminho que a receita antiga não tem deixa a receita como está. Um template que não é um objeto é registrado no log e ignorado. As condições da receita são mantidas quando o template não tem nenhuma   |
| `edit`       | não                        | lista         | nenhum | Alterações feitas na receita, em ordem. Veja abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `script`     | não                        | texto         | nenhum | JavaScript que altera cada receita casada, veja abaixo. Não junto com `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `scriptFile` | não                        | caminho       | nenhum | O mesmo, como um caminho em `scripts/` no mesmo namespace, terminando em `.js`, veja [Scripts](09-control-1.md#scripts)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |

| Chave de `edit` | Obrigatória            | Valor              | Padrão    | O que faz                                                                                                                                                                                                                            |
| --------------- | ---------------------- | ------------------ | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `op`            | sim                    | texto              | nenhum    | `set` coloca `value` em `path`, criando-o quando falta, desde que a parte acima dele exista. `replace` coloca `value` em `path` e exige que o caminho exista. `multiply` multiplica o número em `path` por `by`                      |
| `path`          | sim                    | caminho com pontos | nenhum    | Onde no JSON da receita, como `cookingtime`, `result.count` ou `ingredients.0.item`. Um caminho com uma parte vazia é registrado no log e a alteração é pulada                                                                       |
| `value`         | para `set` e `replace` | qualquer JSON      | nenhum    | O que colocar ali. Um `value` faltando é registrado no log e a alteração é pulada                                                                                                                                                    |
| `by`            | para `multiply`        | número             | nenhum    | O fator. Um `by` faltando ou não numérico é registrado no log e a alteração é pulada                                                                                                                                                 |
| `round`         | não                    | texto              | `nearest` | Para `multiply` num número inteiro: `nearest`, `down` ou `up`. Um número positivo nunca arredonda para 0, vira 1. Um número escrito com ponto decimal continua decimal. Qualquer outro valor é registrado no log e `nearest` é usado |

Um script de reescrita roda uma vez para cada receita casada, depois da lista `edit` e do `template` do arquivo. O script precisa avaliar para uma função, então envolva-o em parênteses como no exemplo. A função recebe o JSON da receita como texto, nada mais, e devolve texto JSON ou um objeto, que vira a receita. Uma receita fica como estava antes do script quando a função devolve null ou nada, devolve algo que não é um objeto JSON, devolve uma receita que não é válida ou falha. Um script que falha ou passa de 50 ms não é chamado de novo até o próximo recarregamento, então as outras receitas desse arquivo continuam como estavam. O log registra cada caso uma vez por arquivo a cada recarregamento: `The script of recipe rewrite file <file> <why> (first seen on <recipe>), keeping each such recipe as it was before the script`, com `<why>` sendo `failed: <message>`, `returned null`, `returned text that is not JSON`, `returned JSON that is not an object` ou `returned a recipe that does not parse`. Um arquivo com `script` e `scriptFile` ao mesmo tempo é registrado como `Recipe rewrite file <file> has more than one of script and scriptFile, ignoring both`; a lista `edit` e o `template` dele continuam valendo.

Uma alteração que não pode ser aplicada, porque o caminho falta para `replace` ou `multiply` ou o número não é um número, deixa aquela receita como está, e o log diz qual. Uma receita cuja forma reescrita não é válida fica como estava, e o log diz `Left <recipe> alone, its rewritten form from <file> does not parse`. Uma alteração com um `op` diferente desses três, ou sem `path`, é registrada no log e pulada. O log resume com `Edited N recipe(s) and rewrote N recipe(s) from a template`. Um arquivo em `recipe_swaps` que não tem `swaps`, `template`, `edit`, `remainder` nem `transfer` é registrado no log como sem array de trocas. Definir `swaps` como `false` na config `recipes` desliga as reescritas junto com as trocas. Uma receita que nenhum arquivo de receita fez, como uma que um mod registra por código, a receita de um mod de script ou uma das receitas especiais do vanilla (tingimento de armadura, fogos de artifício, clonagem de mapa e de livro, bandeiras, decoração de escudo, flechas com poção, conserto, coloração de caixa de shulker), fica como está, e o log diz `Left <recipe> alone, no recipe file made it` para cada uma que um limite `recipes` nomeou. As reescritas rodam antes das trocas e antes das remoções quando as receitas são registradas, e cada arquivo de reescrita roda uma vez na inicialização, então `before_swaps` não é lido.

## Receitas de máquinas

*criação, saque e comércio*

Uma ponte de receita diz à RDPL como alcançar a lista de receitas da máquina de outro mod. Ela é um arquivo JSON em `<namespace>/recipe_bridges/`, e a RDPL lê a lista e chama o método `add` do mod por reflexão. Um arquivo `machine_recipes` então adiciona e remove entradas por meio de uma ponte, nomeada pelo seu id.

`<namespace>/machine_recipes/*.json`

O nome do arquivo é você quem escolhe, só a pasta é lida, e vários arquivos se somam. As entradas vão para a lista da própria máquina, então é assim que um pacote altera as receitas de máquina de um mod, como o triturador do Immersive Engineering.

```json
{
  "bridge": "ie:crusher",
  "remove": [
    { "input": "minecraft:iron_ore" }
  ],
  "add": [
    { "output": "mypack:ruby_dust", "input": "mypack:ruby_ore", "energy": 6400 }
  ]
}
```

| Chave      | Obrigatória | Valor            | Padrão | O que faz                                                                                                                                                                                                                                                    |
| ---------- | ----------- | ---------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `bridge`   | sim         | id da ponte      | nenhum | O id da ponte de receita, como `ie:crusher`. Um arquivo sem ele é registrado no log e ignorado                                                                                                                                                               |
| `add`      | não         | lista de objetos | nenhum | Uma receita por objeto. Cada chave é o nome de um argumento da chamada `add` da ponte, como `output`, `input` e `energy` para `ie:crusher`. Um argumento opcional pode ser omitido                                                                           |
| `remove`   | não         | lista de objetos | nenhum | Entradas retiradas da lista da máquina. Cada objeto nomeia `input`, `output`, ou ambos, com `shape` (`shaped` ou `shapeless`) e `exact` ao lado deles, ou é `{ "all": true }`, que esvazia a lista. Um objeto sem nenhum destes é registrado no log e pulado |
| `requires` | não         | lista de texto   | nenhum | Ids de mod, namespaces de pacote ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                |

Para `remove` não é preciso nenhum método do mod: as entradas que casam são retiradas da lista. `{ "all": true }` esvazia a lista inteira antes das outras remoções do arquivo e antes de qualquer `add`, então um arquivo pode limpar uma máquina e adicionar só as suas próprias receitas. Um recarregamento devolve todas as entradas removidas. `{ "all": true }` também esvazia uma ponte que usa adaptador, como a tabela de máquina do Thermal Expansion. Um arquivo que nomeia uma ponte cujo mod está ausente é pulado com uma linha informativa.

```json
{
  "bridge": "mekanism:sawmill",
  "remove": [
    { "all": true }
  ],
  "add": [
    { "input": "minecraft:log", "primary": "minecraft:planks 0*6" }
  ]
}
```

Uma entrada `remove` pode listar vários textos para `input` ou `output`, e `exact` torna a casa inteira. Este exemplo retira só as receitas da botica cujas entradas são exatamente essas duas pétalas:

```json
{
  "bridge": "botania:apothecary",
  "remove": [
    { "input": ["#petalYellow", "#petalBrown"], "exact": true }
  ]
}
```

Em `input` e `output`, aceita-se um texto ou uma lista de textos, e cada texto da lista precisa casar com a receita. Com `exact: true` ao lado deles, cada seletor precisa casar com um slot e cada slot da receita precisa ser casado por um seletor. `shape` limita a casa a receitas dessa forma. Um gás casa como `#gas:<nome>` ou pelo nome puro, um fluido pelo nome puro, e uma classe de entidade pelo seu id no registro de entidades, como `minecraft:zombie`. Tokens de papel `#<papel>:<id>[:meta]`, como `#catalyst:`, `#additive:` ou `#no_additive`, e tokens de nome `#<nome>` casam onde uma ponte os expõe; a seção de cada mod nomeia os seus tokens. `exact` falha numa ponte cujas entradas expõem tokens de nome ou de papel, já que um token ocupa um slot que nenhum seletor de item atinge, então use ali a forma de lista.

Algumas pontes do Immersive Engineering aceitam argumentos extras ou respondem a um `remove` de um jeito que vale explicar. Este arquivo acrescenta uma receita de forno de arco do tipo Alloying, uma prensa de metal que precisa de 2 itens de entrada e um mineral da escavadora que só funciona no Overworld e no Nether:

```json
{
  "bridge": "ie:arc_furnace",
  "add": [
    { "output": "minecraft:iron_ingot", "input": "minecraft:iron_ore", "time": 200, "energy": 512, "additives": [], "specialRecipeType": "Alloying" }
  ]
}
```

```json
{
  "bridge": "ie:metal_press",
  "remove": [{ "input": "immersiveengineering:mold:4" }],
  "add": [
    { "output": "minecraft:stick 0*4", "input": "minecraft:planks", "mold": "immersiveengineering:mold:2", "energy": 2400, "inputSize": 2 }
  ]
}
```

```json
{
  "bridge": "ie:excavator",
  "add": [
    { "name": "mypack_gold", "weight": 20, "failChance": 0.1, "ores": ["oreGold"], "chances": [1.0], "whitelist": [0, -1] }
  ]
}
```

`specialRecipeType` é o texto que o manual e os scripts do Immersive Engineering usam para a aba do forno de arco: `Alloying`, `Ores` ou `Recycling`. `inputSize` é a quantidade de itens que a prensa pega da entrada. Em `ie:excavator`, `whitelist` lista os ids de dimensão em que o mineral pode gerar, e `blacklist` os que ele não pode; sem nenhum dos dois, vale a blacklist padrão do mod. Um `remove` em `ie:metal_press` que nomeia um item de molde tira todas as receitas feitas com esse molde, e um `remove` em `ie:blueprint` cujo `input` é um nome de categoria, como `components`, tira todas as receitas dessa blueprint. Os combustíveis do gerador a diesel, da broca e as fontes térmicas termoelétricas são pontes separadas:

```json
{
  "bridge": "ie:diesel_fuel",
  "remove": [{ "input": "biodiesel" }],
  "add": [{ "fuel": "lava", "burnTime": 100 }]
}
```

```json
{
  "bridge": "ie:thermoelectric",
  "add": [{ "source": "blockGold", "kelvin": 900 }]
}
```

`ie:diesel_fuel` recebe o nome do fluido e o tempo de queima para 1000 mB, `ie:drill_fuel` só `fuel`, `ie:thermoelectric` um nome de dicionário de minérios e uma temperatura em Kelvin, e `ie:thermoelectric_item` grava a fonte como um objeto, como `{ "item": "minecraft:magma" }`. Um `remove` nomeia o fluido, o nome do minério ou o item do mesmo jeito.

O Immersive Petroleum e o Immersive Technology têm mais algumas pontes que são só um fluido e um ou dois números. Este arquivo acrescenta um reservatório que só se forma no Nether e fora dos biomas frios, um combustível para gerador portátil, um lubrificante, um combustível para barco a motor e um fluido que os canos do Immersive Technology tratam como naturalmente pressurizado:

```json
{
  "bridge": "immersivepetroleum:reservoir",
  "add": [
    { "name": "mypack_lava", "fluid": "lava", "minSize": 1000, "maxSize": 5000, "replenishRate": 100, "weight": 20, "dimensionWhitelist": [-1], "biomeBlacklist": ["cold"] }
  ]
}
```

```json
{
  "bridge": "immersivepetroleum:portable_generator_fuel",
  "add": [{ "fuel": "lava", "fluxPerTick": 150, "mbPerTick": 2 }]
}
```

```json
{
  "bridge": "immersivetech:pressurized_fluid",
  "remove": [{ "input": "fluegas" }],
  "add": [{ "fluid": "lava" }]
}
```

Em `immersivepetroleum:reservoir`, `dimensionWhitelist` e `dimensionBlacklist` são listas de ids de dimensão, e `biomeWhitelist` e `biomeBlacklist` listas de nomes de tipo de bioma, como `cold` ou `hot`; uma whitelist vence a blacklist do seu tipo, e sem nenhuma delas o reservatório se forma em todo lugar. `immersivepetroleum:portable_generator_fuel` recebe o fluido, o fluxo produzido por tick e os mB usados por tick, `immersivepetroleum:motorboat_fuel` o fluido (`fuel`) e `mbPerTick`, e `immersivepetroleum:lubricant` o fluido (`lubricant`) e o seu `amount`, o número que o Immersive Petroleum guarda para ele. `immersivetech:pressurized_fluid` recebe só `fluid`. Um `remove` nesses quatro nomeia o fluido em `input`; num combustível de gerador portátil, tira o combustível da lista de combustíveis válidos.

A ponte é ela mesma um arquivo JSON. Este exemplo inventado alcança a lista de receitas de um mod de moinho:

```json
{
  "id": "mypack:mill",
  "requires": ["mypack"],
  "class": "com.example.mill.MillRecipes",
  "list": { "field": "RECIPES", "input": "input", "output": "output" },
  "add": { "method": "addRecipe", "args": ["output:stack", "input:ingredient", "energy:int?"] }
}
```

Uma ponte com `inherit` pode criar uma receita correspondente em outra máquina depois que uma receita do pacote é adicionada, como o próprio mod faz quando a sua receita é adicionada com herança. A ponte de bigorna Pyrotech que vem com o mod tem esta chave:

```json
{
  "inherit": [
    {
      "when": "inherit",
      "into": "pyrotech:anvil",
      "from": "add",
      "transform": {
        "class": "com.codetaylor.mc.pyrotech.modules.tech.basic.init.recipe.AnvilIroncladRecipesAdd",
        "field": "INHERIT_TRANSFORMER"
      },
      "prefix": "granite_anvil",
      "if": { "tier": ["granite"] }
    }
  ]
}
```

| Chave          | Obrigatória   | Valor                      | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| -------------- | ------------- | -------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`           | sim           | texto `mod:nome`           | nenhum | O id que os arquivos `machine_recipes` nomeiam. Dois pacotes não podem definir o mesmo id; um arquivo de pacote com o id de uma ponte enviada na RDPL substitui a enviada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `requires`     | não           | lista de texto             | nenhum | Ids de mod, namespaces de pacote ou opções `config:` que precisam estar presentes. A ponte é pulada sem eles                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `class`        | sim           | nome de classe             | nenhum | A classe que tem o campo da lista e a chamada add, pelo nome completo. Uma classe ausente, ou que não pode ser usada deste lado, é registrada no log e a ponte é pulada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `add`          | não           | objeto                     | nenhum | A chamada que adiciona uma receita. Tem `method` (um método de `class`) ou `new` (um construtor), exatamente um, mais `args`, a lista de argumentos, e `then`, chamadas feitas no objeto que a chamada devolve. Cada chamada de `then` tem um `method` e os seus próprios `args`, ou um `set` que nomeia um campo público desse objeto e recebe exatamente um argumento, que é gravado no campo. Uma chamada de `then` cujos argumentos opcionais são todos omitidos é pulada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `list`         | sim           | objeto                     | nenhum | Onde ficam as receitas. `field` é um campo estático de `class`. `get` é um método sem argumentos chamado sobre esse campo quando a lista fica um passo adiante. `input` e `output` nomeiam os campos de cada entrada que guardam as suas entradas e saídas, como texto ou lista de texto. `key` é `input` ou `field:<nome>` e é a chave de um armazenamento em mapa, obrigatória com `new`. `roles` dá tokens de papel, como `{ "<papel>": ["<caminho>", ...] }`: cada caminho é lido como `input`, e cada valor que ele alcança vira um token de entrada `<papel>:<id>`, que um remove seleciona como `#<papel>:<id>[:meta]`, para que uma ponte JSON exponha peças que não têm slot próprio. `by`, `kind` e `sort` são descritos abaixo desta tabela                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `refresh`      | não           | objeto ou lista de objetos | nenhum | Uma chamada com `method` ou `new` e `args`, executada depois que a ponte muda a sua lista, ou uma lista dessas chamadas executadas em ordem. Uma falha é registrada no log e a próxima chamada ainda roda. Uma chamada também pode ter `each`, descrita abaixo desta tabela                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `refresh_with` | não           | objeto                     | nenhum | Valores para os argumentos da chamada `refresh`, nomeados como numa entrada de `machine_recipes`. Precisa de `refresh`; sem ele a chave é registrada no log e ignorada. `{ "refresh": { "method": "recalculateChances", "args": ["mute:boolean"] }, "refresh_with": { "mute": false } }` é como uma ponte dá à sua chamada refresh um booleano                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `adapter`      | não           | texto                      | nenhum | Um adaptador embutido pelo nome, usado no lugar de `class`, `add`, `list` e `refresh`. Os adaptadores são `enderio_xml` (veja Máquinas do Ender IO abaixo), `thermalexpansion_native` (Máquinas do Thermal Expansion), `chisel_native`, `draconicevolution_native` e `industrialforegoing_native` (as três seções depois de Máquinas do Thermal Expansion), `appliedenergistics2_native` (Máquinas do Applied Energistics 2), `ic2classic_native` (máquinas do IndustrialCraft 2 Classic), `extrautils2_native` (máquinas do Extra Utilities 2), `botania_native` (Botania), `astralsorcery_native` (Astral Sorcery), `armorplus_native` (bancadas do ArmorPlus), `avaritia_native` (Mesa de Criação Extrema do Avaritia), `extendedcrafting_native` (mesa do Extended Crafting e Ender Crafter), `betterwithmods_native` (bigorna do Better With Mods), `pyrotech_native` (configurações do Pyrotech), `quarryplus_native` (Quarry Plus), `advancedmortars_native` (Advanced Mortars), `advancedrocketry_native` (Advanced Rocketry) e `alchemistry_native` (eletrolisador do Alchemistry); um nome desconhecido, ou cujo mod não está carregado, é registrado no log e a ponte é pulada |
| `machine`      | com `adapter` | texto                      | nenhum | A máquina que o adaptador alimenta. Para `enderio_xml` é `alloying`, `sagmilling`, `enchanting`, `slicing`, `fermenting`, `grinding`, `soulbinding`, `tanking`, `fuel` ou `coolant`; os outros adaptadores listam as suas na própria seção                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |

`inherit` é mais uma chave de ponte: uma lista de passos. Não serve para pontes de adaptador.

| Chave       | Obrigatório              | Valor                        | Padrão | O que faz                                                                                                                                            |
| ----------- | ------------------------ | ---------------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `when`      | sim                      | nome de membro               | nenhum | Um membro `true` ou `false` da entrada de receita do pacote. Quando ele é `false` ou está ausente, o passo é pulado                                  |
| `into`      | sim                      | id de ponte                  | nenhum | A ponte que recebe a cópia                                                                                                                           |
| `from`      | não                      | `add` ou `previous`          | `add`  | De onde o passo parte: a receita recém-adicionada, ou o que o último passo executado produziu                                                        |
| `transform` | um destes ou `native`    | objeto com `class` e `field` | nenhum | Um `Function` estático no código do mod que recebe a receita de origem e devolve a nova                                                              |
| `prefix`    | com `transform`          | texto                        | nenhum | A cópia é registrada como `<namespace>:<prefix>/<path>` da origem, então a origem precisa de um nome de registro                                     |
| `native`    | um destes ou `transform` | nome                         | nenhum | Um passo embutido no RDPL, sem `prefix`. Atende as pontes que o RDPL traz; um pacote normalmente usa `transform`                                     |
| `if`        | não                      | objeto                       | nenhum | Mais membros da entrada, cada um com um valor ou uma lista de valores aceitos, sem diferenciar maiúsculas. Todos precisam casar, ou o passo é pulado |

Quando a máquina em que um passo entra não está carregada, ou um passo não produz nada, os passos restantes não rodam.

Um mod que guarda um cache de busca ao lado da sua lista de receitas precisa que o cache seja refeito depois que a RDPL edita a lista, ou uma receita removida continua funcionando. Uma lista `refresh` pode fazer isso. Uma chamada com `each` nomeia um caminho, escrito como um campo de `list` é escrito, que dá uma coleção, e o seu `method` roda uma vez para cada elemento dela. Cada argumento dessa chamada é `name:each`, que entrega o próprio elemento, e `then` não é permitido nela. As pontes de máquinas do IC2 que vêm com a RDPL limpam os dois caches do gerenciador e adicionam de volta cada receita restante:

```json
{
  "refresh": [
    { "method": "macerator.recipeCache#clear" },
    { "method": "macerator.uncacheableRecipes#clear" },
    { "each": "macerator.recipes.values()", "method": "macerator#addToCache", "args": ["recipe:each"] }
  ]
}
```

Quatro chaves de `list` mudam como o armazenamento é lido. Elas ficam ao lado de `field`, e os `field`, `input` e `output` da própria lista ainda nomeiam o armazenamento e as entradas.

```json
{
  "id": "mypack:reservoir",
  "requires": ["mypack"],
  "class": "com.example.oil.Reservoirs",
  "list": { "field": "reservoirList", "by": "key", "input": ["name"], "output": ["fluid"] },
  "add": { "method": "addReservoir", "args": ["name:string", "fluid:string", "weight:int"] }
}
```

| Chave     | Valor                                       | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| --------- | ------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `by`      | `key`                                       | O armazenamento é um mapa cujas chaves são as receitas e cujos valores são só um peso ou uma quantidade. As entradas são lidas, casadas e removidas pela chave, e um par removido é devolvido inteiro num recarregamento. Uma adição precisa passar por `method`, e esse método tem de pôr o par ele mesmo; `new` num mapa assim não é suportado. Um campo que não é um mapa é registrado no log e a chave é ignorada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `entries` | nome de classe                              | Só as entradas dessa classe são lidas, casadas e removidas; qualquer outra entrada do armazenamento fica intacta. Use quando um mod guarda vários tipos de receita numa mesma lista. Uma classe que não é encontrada é registrada no log e todas as entradas são lidas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `kind`    | `forge_registry`                            | `field` é um registro estático do Forge. A RDPL o desbloqueia, registra cada objeto adicionado e remove editando as tabelas do próprio registro, depois o congela de novo se estava congelado. O objeto adicionado precisa de um nome de registro, então o seu `add` define um com uma chamada `then` para `setRegistryName`. Um recarregamento devolve as entradas removidas e descarta as adicionadas. O nome é um texto completo `namespace:name`, e uma entrada `add` cujo nome já está registrado é registrada no log e pulada. Variantes que um mod deriva por conta própria, como as cópias de tijolo e mecânicas do Pyrotech, são entradas `add` separadas. Um registro salvo com o mundo e sincronizado com os jogadores mantém as entradas adicionadas: todo cliente precisa do mesmo pacote, e tirar o pacote de um mundo existente faz o Forge perguntar sobre as entradas que faltam. Não pode ser definido junto com `by` |
| `sort`    | caminho, com `-` na frente para decrescente | Um caminho, escrito como em `input` e `output`, até um número em cada entrada de um armazenamento em lista. Depois das adições a lista é ordenada por ele, mantendo a ordem das entradas iguais. Um caminho que não dá número é registrado no log e a ordem fica. Um recarregamento desfaz a ordenação antes de devolver as outras entradas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |

Num caminho de `input` ou `output`, um segmento pode dar vários nomes separados por `|`, como `getMatchingStacks|func_193365_a()`. A RDPL tenta-os em ordem na entrada e usa o primeiro que existir, como campo ou método, o que deixa um arquivo de ponte funcionar tanto numa cópia de desenvolvimento quanto numa versão lançada de um mod. O `()` no fim marca o segmento inteiro como chamada de método. O mesmo vale para o tipo `lookup`, escrito `lookup:<classe>.<nome>|<nome>`, que usa o primeiro método estático público desse nome que recebe um texto. Nada é registrado no log a menos que nenhum nome exista.

Os tipos `pattern` e `map` recebem estruturas JSON. Esta entrada de `machine_recipes` para as pontes enviadas `forestry:carpenter` e `forestry:centrifuge` escreve uma grade com formato e um mapa de saídas com chances:

```json
{
  "bridge": "forestry:carpenter",
  "add": [
    {
      "packagingTime": 50,
      "box": "minecraft:paper",
      "product": "minecraft:book",
      "materials": { "rows": ["PP", "P "], "key": { "P": "#paper" } }
    }
  ]
}
```

```json
{
  "bridge": "forestry:centrifuge",
  "add": [
    {
      "timePerItem": 20,
      "resource": "minecraft:string",
      "products": { "minecraft:wool 0": 0.5, "minecraft:feather": 0.25 }
    }
  ]
}
```

Cada entrada de `args` é `nome:tipo`, como `output:stack`. Um `?` depois do tipo, como em `energy:int?`, marca um argumento opcional; ele fica de fora quando a entrada de `machine_recipes` não o nomeia. Um `?=<literal>` depois do tipo, como em `chance:int?=0`, dá o valor a usar quando a entrada não o nomeia. Um padrão de lista é um array JSON, como em `output:list:stack?=[]`. Um padrão de valor de mapa segue o tipo do valor depois de um `=`, como em `products:map:stack:float=1.0`, e vale para uma chave cujo valor é `null` ou que não vem. Um intervalo vai por último, depois de qualquer padrão, como em `chance:int?=0@0..100`; ele é inclusivo, qualquer extremo pode ser omitido (`int@1..`), e só é conferido em argumentos `int`, `long` e `float`. Um valor fora dele é registrado no log como `<nome> is X, which is outside the range a..b, skipping it`, e essa entrada é pulada. Um argumento opcional escrito como `null` numa entrada de `machine_recipes` passa `null` para a chamada, para um mod que não aceita valor ali; um argumento de lista não pode receber `null`. Quando os construtores de um mod aceitam apenas a forma curta ou apenas a forma completa, os argumentos opcionais são dados juntos ou não são dados: `chops` e `quantities` de `pyrotech:chopping_block` são ambos nomeados ou ambos deixados de fora.

```json
{
  "add": { "method": "addRecipe", "args": ["output:list:stack?=[]", "products:map:stack:float=1.0", "chance:int?=0@0..100", "energy:int@1.."] }
}
```

| Tipo               | Recebe                                                                                                                                                                                                                                                                                                                                                                                                                        | Exemplo                                                                                                      |
| ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------ |
| `stack`            | Um nome de item, com metadado e quantidade opcionais depois de um espaço: `4*2` é metadado 4 e quantidade 2. Um nome do dicionário de minérios escrito `#ore`, que se expande como descrito abaixo da tabela. Chaves depois da quantidade guardam SNBT que a pilha mantém, como em `minecraft:stick 0*1 {Unbreakable:1b}`. O texto `empty` dá uma pilha vazia                                                                 | `minecraft:dye 4*2`                                                                                          |
| `ingredient`       | Um item como em `stack`, um nome do dicionário de minérios, ou vários itens separados por `\|`, que casam como um só ingrediente. Onde o construtor recebe o Ingredient do Minecraft, um nome de minério vira um ingrediente de minério, e itens unidos com `\|` viram um que aceita qualquer um deles                                                                                                                        | `#ingotIron` ou `minecraft:coal\|minecraft:charcoal`                                                         |
| `fluid`            | Um nome de fluido, com quantidade opcional em milibaldes depois de um espaço. A quantidade é 1000 quando omitida                                                                                                                                                                                                                                                                                                              | `water 250`                                                                                                  |
| `int`              | Um número inteiro. Também preenche um parâmetro byte ou short, e um valor fora dessa faixa é um erro                                                                                                                                                                                                                                                                                                                          | `6400`                                                                                                       |
| `long`             | Um número inteiro até a faixa de um long. Também preenche um parâmetro int, com a faixa conferida. Um valor que não é um long é registrado no log e a entrada é pulada                                                                                                                                                                                                                                                        | `9000000000`                                                                                                 |
| `float`            | Um número, com casas decimais permitidas                                                                                                                                                                                                                                                                                                                                                                                      | `0.5`                                                                                                        |
| `block`            | Um nome de bloco. O argumento é o bloco, não um estado; dê o metadado como um argumento `int` separado                                                                                                                                                                                                                                                                                                                        | `minecraft:log`                                                                                              |
| `registry`         | Um nome procurado no registro do Forge que guarda a classe, escrito `registry:<classe>`; a classe é o tipo de entrada do registro. Um nome desconhecido é registrado no log e a entrada é pulada. A receita precisa ser adicionada antes, então uma ponte que cita as entradas de outra ponte tem de vir depois dela                                                                                                          | `"name:registry:<class>"`                                                                                    |
| `crafting`         | Uma receita de criação vanilla para uma grade 3 x 3, escrita como objeto no formato de tabela comum: `pattern` e `key` para uma receita com formato, ou `ingredients` para uma sem formato, mais `output` (`mod:item meta*count`). O argumento é a receita, para um parâmetro que recebe `IRecipe`                                                                                                                            | `{ "pattern": ["XX", "XX"], "key": { "X": "minecraft:cobblestone" }, "output": "minecraft:stonebrick 0*4" }` |
| `string`           | Um texto. Um parâmetro que recebe um ResourceLocation recebe o texto lido como um                                                                                                                                                                                                                                                                                                                                             | `"metal"`                                                                                                    |
| `boolean`          | `true` ou `false`                                                                                                                                                                                                                                                                                                                                                                                                             | `true`                                                                                                       |
| `enum`             | O nome de uma constante do tipo enum do parâmetro, em qualquer caixa                                                                                                                                                                                                                                                                                                                                                          | `"HIGH"`                                                                                                     |
| `list`             | Uma lista JSON cujas entradas recebem o tipo depois dos dois-pontos, escrito como `list:<tipo>`. Um padrão é um array JSON, como em `?=[]`                                                                                                                                                                                                                                                                                    | `"additives:list:ingredient"`                                                                                |
| `lookup`           | Um texto passado a um método estático público, escrito como `lookup:<classe>.<método>`, que recebe um texto. O objeto que ele devolve é o argumento. Um resultado `null` é registrado no log e a entrada é pulada                                                                                                                                                                                                             | `"gas:lookup:<classe>.<método>"`                                                                             |
| `field:<Classe>`   | O nome de um campo estático público da classe, escrito `field:<pacote.completo.Classe>`. O valor do campo é o argumento e precisa caber no parâmetro. Um padrão é um nome entre aspas. Um nome sem campo é registrado no log e a entrada é pulada                                                                                                                                                                             | `"lensDefaultConversion"`                                                                                    |
| `pattern`          | Uma grade com formato para um parâmetro que recebe `Object[]` na forma de receita com formato do vanilla. Um objeto com `rows`, uma lista de textos, uma por linha da grade, e `key`, um objeto que mapeia cada símbolo de um caractere usado nas linhas para um `ingredient` (um item, ou um nome do dicionário de minérios). Um espaço numa linha não precisa de chave e é um slot vazio                                    | `{ "rows": ["II", "I "], "key": { "I": "minecraft:iron_ingot" } }`                                           |
| `map`              | Um objeto JSON ou uma lista de pares, escrito como `map:<tipo da chave>:<tipo do valor>`. O tipo da chave é um tipo simples como `stack`; o tipo do valor é qualquer tipo, então `map:stack:float` mapeia itens para números. Como objeto, as chaves são os textos das chaves; como lista de pares, cada entrada é `[chave, valor]`. Um padrão de valor segue o tipo do valor depois de um `=`, como em `map:stack:float=1.0` | `"products:map:stack:float"` com `{ "minecraft:string": 0.5 }` ou `[["minecraft:string", 0.5]]`              |
| `entity`           | Um id de entidade, que vira a classe da entidade. Um id desconhecido é registrado no log e a entrada é pulada. O parâmetro precisa receber uma classe                                                                                                                                                                                                                                                                         | `minecraft:zombie`                                                                                           |
| `entity_predicate` | Um id de entidade, que a receita recebe como um teste que casa com aquele tipo de entidade. Um id desconhecido é registrado no log e a entrada é pulada                                                                                                                                                                                                                                                                       | `minecraft:zombie`                                                                                           |
| `predicate`        | Um texto de ingrediente, como `ingredient` aceita, montado como um predicado sobre pilhas de itens que aceita qualquer item que o ingrediente aceita                                                                                                                                                                                                                                                                          | `minecraft:nether_star`                                                                                      |
| `object`           | Escrito como objeto, não como texto: `name`, `kind` com valor `object`, `class` e `args`. O argumento é montado pelo construtor de `class` a partir dos próprios `args`, e `optional` pode ser definido                                                                                                                                                                                                                       | `{ "name": "left", "kind": "object", "class": "<classe>", "args": [] }`                                      |
| `objects`          | Escrito como objeto, como `object`, com `kind` com valor `objects`. O valor de `machine_recipes` é uma lista JSON de objetos, e cada um é montado pelo construtor de `class` a partir de `args`. O argumento é uma lista quando a chamada recebe `List`, e um array dessa classe quando recebe varargs; quando as duas formas servem, escolhe-se a de `List`                                                                  | `{ "name": "outputs", "kind": "objects", "class": "<classe>", "args": ["name:string", "amount:int"] }`       |

Um nome `#ore` dado como pilha expande-se em uma receita para cada item sob esse nome de minério, e a pilha mantém o SNBT escrito depois da quantidade. A expansão também chega a uma `list` de pilhas, e a pilhas dentro de argumentos `object` e `objects` e em listas deles, com uma receita para cada combinação.

As pontes Mekanism enviadas usam `lookup` para os argumentos de tipo de gás e de infusão.

```json
{
  "bridge": "mekanism:osmium_compressor",
  "add": [
    { "input": "minecraft:glowstone_dust", "output": "minecraft:glowstone" }
  ]
}
```

Algumas pontes do Mekanism e do Tinkers' Construct aceitam chaves que as outras pontes do seu mod não aceitam. As listas completas de chaves estão na [referência](11-reference.md).

| Ponte                                                        | Observações                                                                                                                                                                                                                                                      |
| ------------------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mekanism:smelter`                                           | A Energized Smelter. `input` e `output` são pilhas; `add` e `remove` funcionam os dois.                                                                                                                                                                          |
| `mekanism:osmium_compressor`, `mekanism:purification`        | `gas` é opcional. Sem ele, a receita usa o gás padrão da máquina.                                                                                                                                                                                                |
| `mekanism:gas_conversion`                                    | Faz um item ou um nome de minério contar como gás. `item` ou `ore`, um dos dois; `gas`, um nome de gás; `amount`, um número inteiro. Um `remove` tira a entrada do mapa de conversão, mas a deixa na lista de exibição do próprio Mekanism (`gasToIngredients`). |
| `tconstruct:melting`, `tconstruct:melting_ore`               | `temperature` é opcional e é a temperatura bruta do Tinkers. Sem ele, a receita usa a temperatura padrão do Tinkers.                                                                                                                                             |
| `tconstruct:entity_melting`, `tconstruct:entity_melting_key` | Ambas adicionam a mesma receita. Um `remove` em `entity_melting` casa pelo `fluid`; um `remove` em `entity_melting_key` casa pelo id da `entity`.                                                                                                                |
| `tconstruct:casting_table`, `tconstruct:casting_basin`       | Uma entrada `remove` casa pelo `cast`.                                                                                                                                                                                                                           |

### Máquinas do Ender IO

O Ender IO lê as suas receitas de XML, então as pontes enviadas usam o adaptador `enderio_xml` no lugar de `class`, `add` e `list`. A RDPL escreve cada entrada de `add` como XML de receita do Ender IO e a entrega ao carregador do próprio Ender IO, e tira uma entrada de `remove` da lista ativa da máquina.

```json
{
  "bridge": "enderio:alloysmelter",
  "remove": [
    { "output": "enderio:item_alloy_ingot 3" }
  ],
  "add": [
    { "input": ["minecraft:iron_ingot", "#dustRedstone"], "output": "mypack:red_iron", "energy": 3000, "exp": 0.2, "level": "advanced" }
  ]
}
```

| Ponte                      | Máquina           | Chaves da entrada                                                                                                                                                                                                                                                                                                          |
| -------------------------- | ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enderio:alloysmelter`     | Alloy Smelter     | `input`, de um a três itens; `output`, um item; `energy`, opcional, padrão 5000 (valor abaixo de 1 usa 5000); `exp`, opcional, padrão 0, vira 0 quando abaixo de 0 e fica quando acima de 1; `level`, opcional, `any`, `simple`, `normal` ou `advanced`, o tier da Alloy Smelter que pode executá-la, padrão `any`         |
| `enderio:sagmill`          | SAG Mill          | `input`, um item; `output`, de um a quatro itens; `energy`, opcional, padrão 5000 (valor abaixo de 1 usa 5000); `chance`, um número de 0 a 1, ou uma lista deles, um por saída na ordem, padrão 1; `bonus`, `none`, `multiply_output` ou `chance_only`, padrão `none`; `level`, opcional, `simple`, `normal` ou `advanced` |
| `enderio:sagmill_grinding` | SAG Mill (moagem) | `input`, um item sem quantidade; `duration`, número inteiro acima de 0; `chance`, `power` e `grinding`, multiplicadores acima de 0, cada um opcional com padrão 1; valores acima de 5 são limitados a 5                                                                                                                    |
| `enderio:enchanter`        | Enchanter         | `input`, um item, cuja quantidade é a quantidade por nível; `enchantment`, um id de encantamento; `cost` acima de 0, padrão 1, o multiplicador de custo                                                                                                                                                                    |
| `enderio:slicensplice`     | Slice'n'Splice    | `input`, de um a seis itens; `output`, um item; `energy`, opcional, padrão 5000 (valor abaixo de 1 usa 5000); `xp`, opcional, a experiência que a saída dá, padrão 0 (valor abaixo de 0 usa 0)                                                                                                                             |
| `enderio:soulbinder`       | Soul Binder       | `input`, um item; `output`, um item; `entity`, um id de entidade ou uma lista deles, as almas que a receita aceita (um id desconhecido pula a entrada); `energy`, opcional, padrão 5000; `levels`, opcional, de 1 a 100, padrão 2, os níveis de experiência que a receita custa                                            |
| `enderio:tank`             | Tank              | `type`, `fill` ou `empty`; `input`, um item; `fluid`, texto como `"water 500"`, quantidade padrão 1000; `output`, opcional, um item                                                                                                                                                                                        |
| `enderio:fuel`             | Fuel              | `fluid`, um nome de fluido; `perTick`, número inteiro acima de 0, a quantidade queimada a cada tick; `ticks`, número inteiro acima de 0, por quanto tempo uma porção queima                                                                                                                                                |
| `enderio:coolant`          | Coolant           | `fluid`, um nome de fluido; `amount`, um número acima de 0, o valor de resfriamento do fluido                                                                                                                                                                                                                              |
| `enderio:vat`              | Vat               | `input`, um ou dois itens, um por slot, quantidade 1 em cada; `inputFluid` e `outputFluid`, texto como `"water 500"`, ambas as quantidades acima de 0; `energy`, opcional, padrão 5000                                                                                                                                     |

Um item é escrito como em `stack`, ou como um nome do dicionário de minérios que começa com `#`. Uma entrada com quantidade errada, um item ou encantamento desconhecido, ou um nome de minério sem itens é registrada no log e pulada antes que o Ender IO a veja, pois o Ender IO interrompe o jogo com uma receita que não consegue ler tão tarde. O Enchanter indexa uma receita pela sua entrada, então uma receita adicionada cuja entrada já é usada por uma receita do Ender IO substitui essa receita; um recarregamento a devolve.

`enderio:sagmill_grinding` recebe um item como `input`, sem quantidade, e uma entrada `remove` casa por `input`.

```json
{
  "bridge": "enderio:soulbinder",
  "remove": [
    { "input": "enderio:item_soul_vial", "output": "enderio:item_soul_vial" }
  ],
  "add": [
    { "input": "minecraft:emerald", "output": "mypack:soul_gem", "entity": ["minecraft:villager", "minecraft:witch"], "energy": 20000, "levels": 4 }
  ]
}
```

A entrada `remove` do Soul Binder casa com as pilhas de itens de `input` e `output`. A entrada `remove` do Tank casa com o item junto com o fluido, que fica em `input` numa receita `fill` e em `output` numa receita `empty`. `enderio:fuel` e `enderio:coolant` removem com `{ "input": "<nome do fluido>" }`. A entrada `remove` do Vat lista em `input` um item por slot e o fluido de entrada, e em `output` somente o fluido de saída; as receitas de Vat que o Ender IO traz leem o fluido de entrada como 1000 qualquer que seja o multiplicador do item, então informe o fluido sem quantidade.

### Máquinas do Thermal Expansion

As pontes do Thermal Expansion só carregam quando o Thermal Expansion está instalado. As suas entradas de `add` usam como chaves os nomes dos argumentos do próprio método de receita da máquina, e uma entrada de `remove` tira uma receita do mapa ativo da máquina.

```json
{
  "bridge": "thermalexpansion:pulverizer",
  "remove": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel" }
  ],
  "add": [
    { "energy": 4000, "input": "minecraft:iron_ore", "output": "mypack:iron_dust", "secondary": "minecraft:gravel", "chance": 10 }
  ]
}
```

Uma entrada de mob em `thermalexpansion:centrifuge_mobs` nomeia uma entidade, e uma ponte de conjunto como `thermalexpansion:food` recebe só um `input`.

```json
{
  "bridge": "thermalexpansion:centrifuge_mobs",
  "remove": [
    { "input": "minecraft:zombie" }
  ],
  "add": [
    { "entity": "minecraft:cow", "xp": 100, "output": ["minecraft:leather", "minecraft:beef"], "chance": [50, 25] }
  ]
}
```

```json
{
  "bridge": "thermalexpansion:fossil_fuel",
  "add": [
    { "input": "creosote" }
  ]
}
```

| Ponte                                       | Máquina                      | Chaves da entrada                                                                                                                                                                                                                                                                                |
| ------------------------------------------- | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `thermalexpansion:pulverizer`               | Pulverizer                   | `energy`, inteiro, opcional, padrão 4000; `input`, um item; `output`, um item; `secondary`, um item, opcional, padrão `empty`; `chance`, inteiro, opcional, padrão 0                                                                                                                             |
| `thermalexpansion:sawmill`                  | Sawmill                      | `energy`, inteiro, opcional, padrão 2000; `input`, um item; `output`, um item; `secondary`, um item, opcional, padrão `empty`; `chance`, inteiro, opcional, padrão 0                                                                                                                             |
| `thermalexpansion:furnace`                  | Redstone Furnace             | `energy`, inteiro, opcional, padrão 2000; `input`, um item; `output`, um item                                                                                                                                                                                                                    |
| `thermalexpansion:furnace_pyrolysis`        | Pyrolyzer                    | `energy`, inteiro, opcional, padrão 2000; `input`, um item; `output`, um item; `creosote`, inteiro, opcional, padrão 0                                                                                                                                                                           |
| `thermalexpansion:charger`                  | Charger                      | `energy`, inteiro, opcional, padrão 8000; `input`, um item; `output`, um item                                                                                                                                                                                                                    |
| `thermalexpansion:smelter`                  | Induction Smelter            | `energy`, inteiro, opcional, padrão 4000; `primaryInput`, um item; `secondaryInput`, um item; `primaryOutput`, um item; `secondaryOutput`, um item, opcional, padrão `empty`; `secondaryChance`, inteiro, opcional, padrão 0                                                                     |
| `thermalexpansion:insolator`                | Phytogenic Insolator         | `energy`, inteiro, opcional, padrão 4800; `primary`, um item; `secondary`, um item; `output`, um item; `water`, inteiro, opcional, padrão 0; `byproduct`, um item, opcional, padrão `empty`; `chance`, inteiro, opcional, padrão 0, no mínimo 0; `type`, enumeração, opcional, padrão `STANDARD` |
| `thermalexpansion:crucible`                 | Magma Crucible               | `energy`, inteiro, opcional, padrão 8000; `input`, um item; `output`, um fluido                                                                                                                                                                                                                  |
| `thermalexpansion:brewer`                   | Alchemical Imbuer            | `energy`, inteiro, opcional, padrão 4800; `input`, um item; `inputFluid`, um fluido; `outputFluid`, um fluido                                                                                                                                                                                    |
| `thermalexpansion:compactor_plate`          | Compactor (plate)            | `energy`, inteiro, opcional, padrão 4000; `input`, um item; `output`, um item; `mode`, enumeração, opcional, padrão o modo do próprio arquivo (PLATE)                                                                                                                                            |
| `thermalexpansion:compactor_coin`           | Compactor (coin)             | `energy`, inteiro, opcional, padrão 4000; `input`, um item; `output`, um item; `mode`, enumeração, opcional, padrão o modo do próprio arquivo (COIN)                                                                                                                                             |
| `thermalexpansion:compactor_gear`           | Compactor (gear)             | `energy`, inteiro, opcional, padrão 4000; `input`, um item; `output`, um item; `mode`, enumeração, opcional, padrão o modo do próprio arquivo (GEAR)                                                                                                                                             |
| `thermalexpansion:transposer_fill`          | Fluid Transposer (fill)      | `energy`, inteiro, opcional, padrão 400; `input`, um item; `output`, um item, opcional, padrão `empty`; `fluid`, um fluido; `chance`, inteiro, opcional, padrão 0, de 0 a 100; `reversible`, booleano, opcional, padrão `false`                                                                  |
| `thermalexpansion:transposer_extract`       | Fluid Transposer (extract)   | `energy`, inteiro, opcional, padrão 400; `input`, um item; `output`, um item, opcional, padrão `empty`; `fluid`, um fluido; `chance`, inteiro, opcional, padrão 0, de 0 a 100; `reversible`, booleano, opcional, padrão `false`                                                                  |
| `thermalexpansion:centrifuge`               | Centrifuge                   | `energy`, inteiro, opcional, padrão 2000; `input`, um item; `output`, uma lista de itens; `chance`, uma lista de inteiros de 0 a 100, opcional, padrão 100 para cada saída; `fluid`, um fluido, opcional                                                                                         |
| `thermalexpansion:centrifuge_mobs`          | Centrifuge (mobs)            | Em uma de duas formas: `energy`, inteiro, opcional, padrão 2000; `input`, um item; `output`, uma lista de itens; `chance`, uma lista de inteiros, obrigatório; `fluid`, um fluido, opcional. Ou, com a chave `entity`, uma receita de morb como na tabela abaixo                                 |
| `thermalexpansion:compactor_all`            | Compactor (all modes)        | `energy`, inteiro, opcional, padrão 4000; `input`, um item; `output`, um item; `mode`, enumeração, opcional, padrão o modo do próprio arquivo (ALL)                                                                                                                                              |
| `thermalexpansion:fossil_fuel`              | Fractionating Still (fossil) | `input`, um fluido                                                                                                                                                                                                                                                                               |
| `thermalexpansion:bio_fuel`                 | Fractionating Still (bio)    | `input`, um fluido                                                                                                                                                                                                                                                                               |
| `thermalexpansion:food`                     | Redstone Furnace (food)      | `input`, um item                                                                                                                                                                                                                                                                                 |
| `thermalexpansion:fertilizer`               | Phytogenic Insolator (lock)  | `input`, um item                                                                                                                                                                                                                                                                                 |
| `thermalexpansion:flux`                     | Induction Smelter (lock)     | `input`, um item                                                                                                                                                                                                                                                                                 |
| `thermalexpansion:arcana`                   | Arcane Ensorcellator (lock)  | `input`, um item                                                                                                                                                                                                                                                                                 |
| `thermalexpansion:reactant_fluid_elemental` | Reactant Dynamo (fluids)     | `input`, um fluido                                                                                                                                                                                                                                                                               |
| `thermalexpansion:refinery`                 | Fractionating Still          | `energy`, inteiro, opcional, padrão 5000; `input`, um fluido; `output`, um fluido; `item`, um item, opcional, padrão `empty`; `chance`, inteiro, opcional, padrão 0                                                                                                                              |
| `thermalexpansion:refinery_potion`          | Fractionating Still (potion) | `energy`, inteiro, opcional, padrão 5000; `input`, um fluido; `output`, um fluido; `item`, um item, opcional, padrão `empty`; `chance`, inteiro, opcional, padrão 0, de 0 a 100                                                                                                                  |
| `thermalexpansion:enchanter`                | Arcane Ensorcellator         | `energy`, inteiro, opcional, padrão 4000; `primaryInput`, um item; `secondaryInput`, um item; `output`, um item; `experience`, inteiro, opcional, padrão 500; `type`, enumeração, opcional, padrão `STANDARD`                                                                                    |
| `thermalexpansion:factorizer`               | Pneumatic Servo              | `input`, um item; `output`, um item; `reverse`, booleano, opcional, padrão `false`                                                                                                                                                                                                               |
| `thermalexpansion:factorizer_reverse`       | Pneumatic Servo (reverse)    | `input`, um item; `output`, um item; `reverse`, booleano, opcional, padrão `true`                                                                                                                                                                                                                |
| `thermalexpansion:reactant`                 | Reactant Dynamo              | `reactant`, um item; `fluid`, um fluido; `energy`, inteiro, opcional, padrão 100000, de 10000 a 200000000                                                                                                                                                                                        |
| `thermalexpansion:reactant_elemental`       | Reactant Dynamo (elemental)  | `reactant`, um item; `fluid`, um fluido; `energy`, inteiro, de 10000 a 200000000, obrigatório                                                                                                                                                                                                    |

Uma entrada de `remove` casa por `input` e `output`, e as pontes Reactant removem só por `input` (`reactant`). As chaves marcadas como opcional podem ser omitidas; as demais são obrigatórias. Uma entrada de mob em `centrifuge_mobs` recebe `entity`, um id de entidade que o Thermal Expansion aceita como morb; `xp`, inteiro, opcional, padrão 0; `energy`, inteiro, opcional, padrão 4000; `output`, uma lista de itens; `chance`, uma lista de inteiros, um para cada saída; e `fluid`, um fluido, opcional. Quando `fluid` é omitido e `xp` é maior que 0, o fluido é experiência em `xp` vezes 20. Ela adiciona a receita de morb padrão e a reutilizável, e uma entrada `remove` em `centrifuge_mobs` pode nomear o id da entidade como o seu `input` para tirar as duas. As sete pontes de conjunto (`fossil_fuel`, `bio_fuel`, `food`, `fertilizer`, `flux`, `arcana` e `reactant_fluid_elemental`) adicionam ou removem um `input` nas listas próprias do Thermal Expansion de fluidos válidos e itens travados, e um fluido é escrito pelo nome. `{ "all": true }` esvazia qualquer uma dessas tabelas. As pontes `transposer_fill`, `insolator` e `refinery_potion` substituem uma receita que tem a mesma chave em vez de recusar a adição. As chaves `chance` de `transposer_extract`, `transposer_fill` e `refinery_potion` vão de 0 a 100, e a `chance` de `insolator` aceita 0 ou mais.

O adaptador `thermalexpansion_native` alcança uma máquina do Thermal Expansion pelo nome, e não por uma classe, então a ponte nomeia uma `machine` no lugar de `class`, `add` e `list`. As 21 pontes que recebem uma receita pelos próprios argumentos do método ou editam uma das listas do Thermal Expansion, `compactor_plate`, `compactor_coin`, `compactor_gear`, `compactor_all`, `factorizer`, `factorizer_reverse`, `transposer_fill`, `transposer_extract`, `insolator`, `refinery_potion`, `reactant`, `reactant_elemental`, `reactant_fluid_elemental`, `centrifuge`, `centrifuge_mobs`, `fossil_fuel`, `bio_fuel`, `food`, `fertilizer`, `flux` e `arcana`, também usam este adaptador. O arquivo de ponte do Magmatic Dynamo define `"id": "thermalexpansion:magmatic"`, `"requires": ["thermalexpansion"]`, `"adapter": "thermalexpansion_native"` e `"machine": "magmatic"`; o seu arquivo machine_recipes fica assim.

```json
{
  "bridge": "thermalexpansion:magmatic",
  "remove": [
    { "input": "lava" }
  ],
  "add": [
    { "input": "creosote", "energy": 120000 }
  ]
}
```

| Máquina                | O que guarda                                                         | Chaves de `add`                                                 |
| ---------------------- | -------------------------------------------------------------------- | --------------------------------------------------------------- |
| `extruder_igneous`     | Receitas do Igneous Extruder                                         | `energy`, `output`, `hot`, `cold`                               |
| `extruder_sedimentary` | Receitas do Sedimentary Extruder                                     | `energy`, `output`, `hot`, `cold`                               |
| `precipitator`         | Receitas do Precipitator                                             | `energy`, `output`, `input`                                     |
| `fisher`               | Saídas de pesca do Fisher, com peso                                  | `output`, `weight`                                              |
| `steam`                | Combustíveis de item para o Steam Dynamo                             | `input`, `energy`                                               |
| `enervation`           | Combustíveis de item para o Enervation Dynamo                        | `input`, `energy`                                               |
| `numismatic`           | Combustíveis de item para o Numismatic Dynamo                        | `input`, `energy`                                               |
| `lapidary`             | Combustíveis de gema para o Lapidary Dynamo                          | `input`, `energy`                                               |
| `gourmand`             | Combustíveis de comida para o Gourmand Dynamo                        | `input`, `energy`                                               |
| `magmatic`             | Combustíveis de fluido para o Magmatic Dynamo                        | `input`, `energy`                                               |
| `compression`          | Combustíveis de fluido para o Compression Dynamo                     | `input`, `energy`                                               |
| `coolant`              | Refrigerantes, cada um com um valor de RF e um fator                 | `input`, `rf`, `factor`                                         |
| `fisher_bait`          | Iscas para o Fisher, cada uma com um multiplicador                   | `input`, `multiplier`                                           |
| `tapper_fertilizer`    | Fertilizantes para o Tapper, cada um com um multiplicador            | `input`, `multiplier`                                           |
| `xp_collector`         | Catalisadores para o XP Collector, cada um com XP e um fator         | `input`, `xp`, `factor`                                         |
| `diffuser`             | Reagentes para o Diffuser, cada um com um amplificador e uma duração | `input`, `amplifier`, `duration`                                |
| `tapper_item`          | Saída de fluido para um item de entrada                              | `input`, `output` (um fluido)                                   |
| `tapper_block`         | Saída de fluido para um bloco de entrada                             | `input`, `output` (um fluido)                                   |
| `tapper_tree`          | Blocos de tronco e folha que o Tapper lê de uma árvore               | `log`, `leaf` (um bloco como `modid:name` ou `modid:name:meta`) |

Uma entrada de `remove` casa por `input` (`output` para `fisher`, `log` para `tapper_tree`). Um recarregamento devolve os valores originais. A última entrada de `fisher` e a última entrada de `tapper_tree` não podem ser removidas, porque o Thermal Expansion travaria; a RDPL registra isso no log e mantém essa entrada.

### Entalhe do Chisel

O adaptador `chisel_native` edita os grupos de entalhe do Chisel, os conjuntos de blocos que o cinzel transforma uns nos outros. A ponte `chisel:carving` só carrega quando o Chisel está instalado. As suas entradas são de três tipos: uma por grupo, que tem um nome e nenhuma saída; uma por variação, que tem uma saída e nenhum nome; e uma por som de grupo, que tem um nome e nenhuma saída. Uma entrada de `remove` nomeia, portanto, um grupo, uma variação ou, pelo nome do grupo, o seu som. O Chisel guarda os seus grupos em vários índices ligados, então a RDPL só os altera pelas próprias chamadas do Chisel.

```json
{
  "bridge": "chisel:carving",
  "remove": [
    { "input": "#cobblestone" },
    { "output": "minecraft:stonebrick:1" }
  ],
  "add": [
    { "group": "mypack_marble", "output": "minecraft:stone:3" },
    { "group": "cobblestone", "output": "minecraft:glass", "order": 40 },
    { "group": "cobblestone", "sound": "minecraft:block.glass.break" }
  ]
}
```

| Chave da entrada | Onde   | Valor                         | O que faz                                                                                                                                               |
| ---------------- | ------ | ----------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`          | remove | `#<nome do grupo>`            | Remove o grupo inteiro com as suas variações                                                                                                            |
| `output`         | remove | item                          | Remove essa variação de todo grupo que a tem. Com `input` igual a `#<nome do grupo>` na mesma entrada, remove a variação só desse grupo                 |
| `group`          | add    | texto, obrigatório            | O nome do grupo. Um grupo que não existe é criado                                                                                                       |
| `output`         | add    | item, opcional                | A variação a pôr no grupo. Omitida, a entrada só cria um grupo vazio                                                                                    |
| `order`          | add    | número inteiro, opcional      | Onde a variação fica ordenada no grupo. O padrão é a maior ordem do grupo mais 1                                                                        |
| `sound`          | add    | id de evento de som, opcional | O som que o cinzel toca para o grupo. Sem `output`, define o som de um grupo existente, ou cria o grupo antes. Um evento de som desconhecido é recusado |

Uma adição é recusada e registrada no log quando o grupo já existe e nem `output` nem `sound` é dado, ou quando o grupo já tem esse item. O Chisel não tira variações de um grupo montado a partir de um nome do dicionário de minérios, então remover dele registra a recusa do próprio Chisel. Um recarregamento desfaz cada adição e cada remoção, e devolve o som anterior a um grupo cujo som foi alterado.

### Fusão do Draconic Evolution

O adaptador `draconicevolution_native` edita as receitas de Fusion Crafting. A ponte `draconicevolution:fusion` só carrega quando o Draconic Evolution está instalado. Cada receita de fusão é uma entrada: as suas entradas são o catalisador e os ingredientes, e a sua saída é o resultado. A estrutura do Energy Core não faz parte dela: os seus blocos têm a própria ponte, `draconicevolution:energy_core`, na seção seguinte.

```json
{
  "bridge": "draconicevolution:fusion",
  "remove": [
    { "output": "draconicevolution:draconic_core" }
  ],
  "add": [
    { "output": "minecraft:diamond 2", "catalyst": "minecraft:diamond", "ingredients": ["#gemEmerald", "minecraft:gold_ingot"], "energy": 20000, "tier": 1 }
  ]
}
```

| Chave da entrada | Onde   | Valor                                  | O que faz                                                                            |
| ---------------- | ------ | -------------------------------------- | ------------------------------------------------------------------------------------ |
| `input`          | remove | item ou `#<nome de minério>`           | Casa com o catalisador ou com qualquer ingrediente                                   |
| `output`         | remove | item                                   | Casa com o resultado. Dê as duas chaves para casar as duas coisas                    |
| `output`         | add    | item, obrigatório                      | O resultado                                                                          |
| `catalyst`       | add    | item, obrigatório                      | O item no injetor do meio                                                            |
| `ingredients`    | add    | lista de itens ou `#<nome de minério>` | Um ou mais itens para os injetores externos. Um nome de minério sem itens é recusado |
| `energy`         | add    | número inteiro, 0 ou mais              | A energia que cada ingrediente custa                                                 |
| `tier`           | add    | número inteiro de 0 a 3, opcional      | `0` é básico e `3` é caótico. O padrão é `0`                                         |

A própria verificação do Draconic Evolution ainda pode recusar uma receita, por exemplo quando ela tem ingredientes demais, e a recusa é registrada no log. Um recarregamento devolve o que foi removido e descarta o que foi adicionado.

### Bioreator e reator de proteína do Industrial Foregoing

O adaptador `industrialforegoing_native` edita os itens que o Bioreator e o Reator de Proteína aceitam. As pontes `industrialforegoing:bioreactor` e `industrialforegoing:protein_reactor` só carregam quando o Industrial Foregoing está instalado. Cada entrada é um item aceito e não tem saída.

```json
{
  "bridge": "industrialforegoing:bioreactor",
  "remove": [
    { "input": "minecraft:carrot" }
  ],
  "add": [
    { "input": "minecraft:apple" },
    { "input": "minecraft:golden_apple", "nbt": { "Foo": 1 } }
  ]
}
```

| Chave da entrada | Onde   | Valor                            | O que faz                                                                                                                                                                                              |
| ---------------- | ------ | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `input`          | remove | item ou `#<nome de minério>`     | Remove a entrada que aceita esse item                                                                                                                                                                  |
| `input`          | add    | item, obrigatório                | O item que a máquina aceita                                                                                                                                                                            |
| `nbt`            | add    | compound ou texto SNBT, opcional | Uma pilha com NBT só é aceita quando a sua tag tem todas as chaves e valores dados aqui. Uma pilha sem NBT é sempre aceita. Omitido, o NBT nunca é verificado. Um compound que não lê recusa a entrada |

Um recarregamento descarta as entradas adicionadas e devolve as removidas ao seu lugar.

### Núcleo de energia do Draconic Evolution

O adaptador `draconicevolution_native` também edita a estrutura do Energy Core. A ponte `draconicevolution:energy_core` só carrega quando o Draconic Evolution está instalado. Cada entrada define o bloco que substitui uma camada de um nível do núcleo, a externa ou a interna, em todo energy core desse nível. As camadas são as de fábrica: a camada externa tem blocos de draconium nos níveis 2 a 7 e blocos draconic no nível 8, e a camada interna tem blocos de redstone nos níveis 4 a 7 e blocos de draconium no nível 8.

```json
{
  "bridge": "draconicevolution:energy_core",
  "add": [
    { "tier": 5, "inner": "minecraft:gold_block", "outer": "minecraft:iron_block" }
  ]
}
```

| Chave da entrada | Onde | Valor                                | O que faz                                                                       |
| ---------------- | ---- | ------------------------------------ | ------------------------------------------------------------------------------- |
| `tier`           | add  | número inteiro de 1 a 8, obrigatório | O nível do núcleo a editar                                                      |
| `inner`          | add  | nome de bloco registrado, opcional   | Substitui a camada interna desse nível. Os níveis 1 a 3 não têm blocos internos |
| `outer`          | add  | nome de bloco registrado, opcional   | Substitui a camada externa desse nível. O nível 1 não tem blocos externos       |

Dê `inner`, `outer` ou os dois. Um nome que não é um bloco registrado, ou uma camada que o nível não tem, recusa a entrada inteira e registra o motivo, e a outra chave dessa entrada também não é aplicada. Um recarregamento desfaz cada alteração e devolve os blocos de fábrica.

### Broca a laser do Industrial Foregoing

O adaptador `industrialforegoing_native` edita o que a Broca a Laser minera. A ponte `industrialforegoing:laser_drill` só carrega quando o Industrial Foregoing está instalado. Cada entrada é uma raridade de um minério: a saída é o minério, e não há entradas. Depois de cada mudança a RDPL reconstrói as tabelas por nível da broca do mesmo jeito que o Industrial Foregoing faz.

```json
{
  "bridge": "industrialforegoing:laser_drill",
  "remove": [
    { "output": "minecraft:coal_ore" },
    { "lens": 4, "output": "minecraft:glowstone" },
    { "whitelist": "minecraft:mesa" }
  ],
  "add": [
    { "output": "minecraft:diamond_ore", "lens": 3, "weight": 4, "minY": 5, "maxY": 40, "whitelist": ["minecraft:plains"] }
  ]
}
```

| Chave da entrada | Onde   | Valor                                     | O que faz                                                                                                                             |
| ---------------- | ------ | ----------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `output`         | remove | item ou `#<nome de minério>`              | Remove toda raridade desse minério                                                                                                    |
| `lens`           | remove | número inteiro de 0 a 32767               | Remove as raridades de todo minério minerado com essa lente, pelo seu valor de metadado                                               |
| `whitelist`      | remove | id de bioma ou lista de ids de bioma      | Remove as raridades cuja whitelist tem algum desses biomas. Um id de bioma que não existe não remove nada                             |
| `blacklist`      | remove | id de bioma ou lista de ids de bioma      | Remove as raridades cuja blacklist tem algum desses biomas. Um id de bioma que não existe não remove nada                             |
| `output`         | add    | item ou `#<nome de minério>`, obrigatório | O minério. Um nome do dicionário de minérios usa a sua primeira entrada                                                               |
| `lens`           | add    | número inteiro de 0 a 32767, obrigatório  | A lente, pelo seu valor de metadado, que minera. Se o minério já tem uma entrada, o Industrial Foregoing mantém a lente dessa entrada |
| `weight`         | add    | número inteiro, 1 ou mais, obrigatório    | Quão provável é em relação aos outros minérios na mesma altura                                                                        |
| `minY`           | add    | número inteiro de 0 a 255, obrigatório    | A altura mais baixa em que é encontrado                                                                                               |
| `maxY`           | add    | número inteiro de 0 a 255, obrigatório    | A altura mais alta. `minY` não pode estar acima dela                                                                                  |
| `whitelist`      | add    | lista de ids de bioma, opcional           | Os biomas em que é encontrado. Omitida, qualquer bioma                                                                                |
| `blacklist`      | add    | lista de ids de bioma, opcional           | Os biomas em que não é encontrado. Um id de bioma que não existe recusa a entrada                                                     |

Uma entrada de remove pode ter `output`, `input`, `lens`, `whitelist` e `blacklist` juntos, e remove só as raridades que casam com todas as chaves que ela nomeia. Uma entrada só com `lens`, `whitelist` ou `blacklist` é válida. Um minério que fica sem nenhuma raridade sai da broca.

Um recarregamento devolve as raridades removidas ao seu lugar e descarta as adicionadas.

### Máquinas do Applied Energistics 2

As pontes do Applied Energistics 2 só carregam quando o Applied Energistics 2 está instalado. `appliedenergistics2:charger` é uma ponte comum. O Grinder, o Inscriber, o Attunement (túneis P2P), o Matter Cannon e o Spatial passam pelo adaptador `appliedenergistics2_native`, então os seus arquivos de ponte nomeiam uma `machine` (`grinder`, `inscriber`, `attunement`, `cannon` ou `spatial`) no lugar de `class`, `add` e `list`.

```json
{
  "bridge": "appliedenergistics2:grinder",
  "remove": [
    { "input": "minecraft:gravel" }
  ],
  "add": [
    { "input": "minecraft:stick", "output": "minecraft:planks 0*2", "turns": 4, "optional": "minecraft:gravel", "optional_chance": 0.3 }
  ]
}
```

| Ponte                            | Máquina                                      | Chaves da entrada                                                                                                                                                                                                                                                                                                                               |
| -------------------------------- | -------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `appliedenergistics2:charger`    | Charger                                      | `item`, um item; `rate`, um número, que o Applied Energistics 2 limita a 16000                                                                                                                                                                                                                                                                  |
| `appliedenergistics2:grinder`    | Grinder                                      | `input`, um item; `output`, um item; `turns`, número inteiro, padrão 8; `optional`, um item, opcional; `optional_chance`, um número, opcional, padrão 1.0; `second_optional`, um item, opcional; `second_chance`, um número, opcional, padrão 1.0                                                                                               |
| `appliedenergistics2:inscriber`  | Inscriber                                    | `type`, `inscribe` ou `press`, opcional, padrão `press`; `input`, uma lista de itens ou nomes de minérios; `output`, um item; `top`, um item; `bottom`, um item                                                                                                                                                                                 |
| `appliedenergistics2:attunement` | Attunement (túneis P2P)                      | exatamente um entre `item` (um item ou um nome de minério que começa com `#`), `mod` (um id de mod) ou `capability` (o nome da classe da interface de capability, como `net.minecraftforge.energy.IEnergyStorage`); `tunnel`, um de `ME`, `IC2_POWER`, `FE_POWER`, `REDSTONE`, `FLUID`, `ITEM`, `LIGHT`, `BUNDLED_REDSTONE`, `COMPUTER_MESSAGE` |
| `appliedenergistics2:cannon`     | Munição do Matter Cannon                     | `item`, um item (o seu tamanho é ignorado); `weight`, um número igual ou maior que zero                                                                                                                                                                                                                                                         |
| `appliedenergistics2:spatial`    | Lista de permissão do armazenamento espacial | `class`, o nome da classe de uma tile entity que o armazenamento espacial pode mover                                                                                                                                                                                                                                                            |

Uma entrada `remove` do Charger recebe `input`, o item, e mais nada, já que o carregador guarda só uma taxa para cada item. Adicionar um item que já tem uma taxa muda a taxa, e um recarregamento não devolve a taxa antiga. O Grinder e o Inscriber casam uma entrada `remove` por `input` e `output`, e o `input` do Inscriber também aceita um nome de minério que começa com `#`. Uma entrada `add` do Inscriber precisa de pelo menos um entre `top` e `bottom`. O Grinder registra no log `already has a recipe` quando a entrada já está ocupada. Um `optional_chance` ou `second_chance` dado sem o seu item é recusado. Uma entrada `remove` do Attunement recebe `input`, o item, o id do mod ou o nome da classe da capability. Uma entrada `remove` do Matter Cannon recebe `input`, o item. Uma entrada `remove` do Spatial recebe `input`, o nome da classe. Adicionar um item que o Attunement ou o Matter Cannon já têm substitui o valor antigo. O Spatial recusa uma classe que não é tile entity, a própria `TileEntity` e uma classe que já está na lista.

Uma receita removida do Inscriber continua nas listas de entradas aceitas e de itens opcionais do Applied Energistics 2, porque a API dele não consegue limpá-las. A receita em si não roda mais.

### Máquinas do Forestry

As pontes do Forestry só carregam quando o Forestry está instalado. A maioria recebe a receita ou o combustível de uma máquina como os argumentos da própria chamada add, então uma entrada nomeia esses argumentos como chaves. Uma entrada `remove` casa pela entrada e pela saída de uma receita, e `{ "all": true }` limpa a máquina.

```json
{
  "bridge": "forestry:carpenter",
  "remove": [
    { "output": "minecraft:paper" }
  ],
  "add": [
    {
      "packagingTime": 50,
      "liquid": "water 250",
      "box": "minecraft:paper",
      "product": "minecraft:book",
      "materials": { "rows": ["PP", "P "], "key": { "P": "#paper" } }
    }
  ]
}
```

As entradas de abelhas e de carvão vegetal nomeiam as espécies pelo uid e os blocos pelo nome:

```json
{
  "bridge": "forestry:bee_mutation",
  "remove": [
    { "input": "forestry.speciesWintry", "output": "forestry.speciesCommon" }
  ],
  "add": [
    {
      "output": "forestry.speciesDiligent",
      "first": "forestry.speciesForest",
      "second": "forestry.speciesValiant",
      "chance": 0.2,
      "temperature": "ICY",
      "maxTemperature": "COLD",
      "time": "night"
    }
  ]
}
```

| Ponte                          | Máquina                             | Chaves da entrada                                                                                                                                                                                    |
| ------------------------------ | ----------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `forestry:carpenter`           | Carpenter                           | `packagingTime`, int, opcional, padrão 20; `liquid`, um fluido, opcional; `box`, um item, opcional, padrão `empty`; `product`, um item; `materials`, um `pattern`                                    |
| `forestry:centrifuge`          | Centrifuge                          | `timePerItem`, int, opcional, padrão 20; `resource`, um item; `products`, um `map:stack:float` de itens para chances; uma chance omitida é 1.0                                                       |
| `forestry:fabricator`          | Thermionic Fabricator               | `plan`, um item, opcional, padrão `empty`; `molten`, um fluido; `result`, um item; `pattern`, um `pattern`                                                                                           |
| `forestry:fabricator_smelting` | Fusão do Thermionic Fabricator      | `resource`, um item; `molten`, um fluido; `meltingPoint`, int                                                                                                                                        |
| `forestry:fermenter`           | Fermenter                           | `resource`, um item; `fermentationValue`, int, opcional, padrão 100; `modifier`, float, opcional, padrão 1.0; `output`, um fluido; `liquid`, um fluido, opcional                                     |
| `forestry:fermenter_ore`       | Fermenter (ore)                     | `resource`, um nome do dicionário de minérios; `fermentationValue`, int, opcional, padrão 100; `modifier`, float, opcional, padrão 1.0; `output`, um fluido; `liquid`, um fluido, opcional           |
| `forestry:moistener`           | Moistener                           | `resource`, um item; `product`, um item; `timePerItem`, int, opcional, padrão 20                                                                                                                     |
| `forestry:squeezer`            | Squeezer                            | `timePerItem`, int, opcional, padrão 20; `resources`, uma lista de um a nove itens; `liquid`, um fluido; `remnants`, um item, opcional, padrão `empty`; `chance`, int, opcional, padrão 100          |
| `forestry:still`               | Still                               | `timePerUnit`, int, opcional, padrão 100; `input`, um fluido; `output`, um fluido                                                                                                                    |
| `forestry:hygroregulator`      | Hygroregulator                      | `resource`, um fluido; `transferTime`, int; `tempChange`, float; `humidChange`, float                                                                                                                |
| `forestry:squeezer_container`  | Squeezer (recipientes)              | `container`, um item; `time`, int; `remnants`, um item; `chance`, float                                                                                                                              |
| `forestry:fermenter_fuel`      | Combustível do Fermenter            | `item`, um item; `fermentPerCycle`, int; `burnDuration`, int                                                                                                                                         |
| `forestry:moistener_resource`  | Recursos do Moistener               | `item`, um item; `product`, um item; `stage`, int; `moistenerValue`, int                                                                                                                             |
| `forestry:rain_substrate`      | Substratos do Rainmaker             | `item`, um item; `duration`, int, opcional; `speed`, float                                                                                                                                           |
| `forestry:bronze_engine_fuel`  | Combustível do Bronze Engine        | `fluid`, um nome de fluido; `powerPerCycle`, int; `burnDuration`, int; `dissipationMultiplier`, int                                                                                                  |
| `forestry:copper_engine_fuel`  | Combustível do Copper Engine        | `fuel`, um item; `powerPerCycle`, int; `burnDuration`, int                                                                                                                                           |
| `forestry:generator_fuel`      | Combustível do Electrical Engine    | `fuel`, um fluido; `eu`, int; `rate`, int                                                                                                                                                            |
| `forestry:bee_product`         | Produtos de abelhas                 | `species`, um uid de espécie de abelha como `forestry.speciesForest`; `output`, um item; `chance`, um número acima de 0 e até 1. Um `remove` dá o uid da espécie como `input` e o item como `output` |
| `forestry:bee_specialty`       | Produtos especiais de abelhas       | `species`, um uid de espécie de abelha; `output`, um item; `chance`, um número acima de 0 e até 1. Um `remove` dá o uid da espécie como `input` e o item como `output`                               |
| `forestry:bee_mutation`        | Mutações de abelhas                 | `output`, `first` e `second`, uids de espécies de abelhas; `chance`, um número acima de 0 e até 1; condições opcionais `secret`, `temperature`, `maxTemperature`, `humidity`, `maxHumidity` e `time` |
| `forestry:charcoal_wall`       | Paredes da pilha de carvão          | `block`, um bloco; `amount`, int                                                                                                                                                                     |
| `forestry:charcoal_wall_state` | Paredes da pilha de carvão (estado) | `state`, um estado de bloco; `amount`, int                                                                                                                                                           |

O Carpenter e o Fabricator recebem a grade como um `pattern`. Os padrões deles não têm flag de espelhamento, e o Forestry rejeita um ingrediente alternativo com `|`, então escreva cada alternativa como um nome do dicionário de minérios. No Carpenter, `liquid` pode ser omitido. Os `resources` do Squeezer são uma lista, escritos como `["minecraft:sugar"]`; uma string sozinha não funciona mais. O `remnants` e o `chance` do Squeezer vão juntos: dê os dois ou nenhum. Uma entrada de `rain_substrate` sem `duration` é um substrato reverso que o Rainmaker usa como carga de dissipação padrão. Em `bronze_engine_fuel` o fluido é escrito só com o nome, como `water`, e uma entrada de `remove` o nomeia do mesmo jeito. As entradas padrão de `generator_fuel` usam uma pilha de 1 mB, então um pacote escreve `"bio.ethanol 1"` para o seu combustível.

O Hygroregulator e os combustíveis que não têm produto não têm `output` para casar, então uma entrada de `remove` para eles dá só `input`.

Uma entrada `remove` pula a remoção própria do Forestry, então o Still e o Fermenter mantêm o fluido de uma receita removida nas suas listas de fluidos aceitos, e o tanque ainda o aceita. Uma máquina que a configuração do Forestry desativa não tem lista de receitas, e a sua ponte registra no log que não consegue achá-la. As listas de combustível são preenchidas durante a pré-inicialização do Forestry, então uma ponte só as muda depois disso.

`forestry:fermenter_ore` recebe o seu `resource` como um nome do dicionário de minérios puro, sem `#`, como `treeSapling`, e fora isso tem as chaves, os padrões e a lista de receitas de `forestry:fermenter`.

As pontes de abelhas nomeiam uma espécie pelo seu uid, como `forestry.speciesForest`, e uma espécie que não está registrada pula a entrada. `bee_product` adiciona um produto que uma abelha dessa espécie faz no apiário, e `bee_specialty` adiciona um produto especial, que uma abelha só faz enquanto está jubilosa, contente com o que a cerca; cada uma aceita um `chance` acima de 0 e até 1. Um `remove` de qualquer uma das duas dá o uid da espécie como `input` e o item como `output`. Ele casa o produto pelo item, então o `chance` da entrada não é comparado e a remoção leva o produto qualquer que seja a sua chance.

`forestry:bee_mutation` adiciona uma mutação de duas espécies-pai em um resultado. `chance` é uma fração, e o Forestry guarda como porcentagem inteira, arredondada, então `0.2` são 20 por cento. `secret` é true ou false e marca a mutação como secreta, como o Forestry faz com as suas próprias mutações secretas. `temperature` e `humidity` são nomes como `ICY`, `COLD`, `NORMAL`, `WARM`, `HOT`, `HELLISH` (e `NONE`) e `ARID`, `NORMAL`, `DAMP`; com uma chave `max` ao lado, eles dão um intervalo, e uma chave `max` sozinha é recusada. `time` é `day` ou `night`. Uma mutação não pode receber um tipo de bioma, um intervalo de datas ou uma exigência de bloco. Um `remove` aceita qualquer uid de pai como `input` e o uid do resultado como `output`; `output` sozinho remove toda mutação que gera essa espécie.

As duas pontes de carvão vegetal adicionam uma parede para a pilha de carvão. `forestry:charcoal_wall` aceita um bloco inteiro de qualquer estado, e `forestry:charcoal_wall_state` um estado de bloco, escrito como `minecraft:stone[variant=granite]`. `amount` é quanto carvão vegetal a parede adiciona, de -7 a 54 com a quantidade padrão de carvão do Forestry. O Forestry recusa qualquer outra quantidade, e a RDPL registra essa entrada como falha. Um `remove` em qualquer uma das duas pontes dá o nome do bloco como `input` e tira toda parede que casa com ele, qualquer que seja a ponte que a adicionou, onde a própria remoção do Forestry tira só a primeira.

### Máquinas do IndustrialCraft 2

O IndustrialCraft 2 vem em duas versões que compartilham o id de mod `ic2`, a experimental e o IndustrialCraft 2 Classic, e o código das suas máquinas é diferente. As pontes da versão experimental são descritas aqui e carregam a entrada `class:` de [Opções de pacotes](02-how-packs-work.md#opções-de-pacotes) no seu `requires`, então ficam inativas sob o Classic. As pontes do Classic estão na próxima seção.

```json
{
  "bridge": "ic2:macerator",
  "remove": [
    { "input": "minecraft:iron_ore" }
  ],
  "add": [
    {
      "input": "minecraft:cobblestone*2",
      "metadata": "{}",
      "replace": false,
      "outputs": ["minecraft:gravel"]
    }
  ]
}
```

Uma `input` é escrita como `modid:item@meta*quantidade`, `OreDict:nome*quantidade` ou, para um fluido, `Fluid:nome*quantidade`. Deixar de fora `@meta` significa metadado 0, e `@*` casa com qualquer metadado. O `metadata` é um texto na forma de um compound NBT, como `{minHeat:1000}`, e `{}` quando a máquina não precisa de nenhum. Com `replace` em `true`, uma receita existente para a mesma entrada é substituída. Um item desconhecido é registrado no log e a entrada é pulada.

| Ponte                        | Máquina                                  | Chaves da entrada                                                                                      |
| ---------------------------- | ---------------------------------------- | ------------------------------------------------------------------------------------------------------ |
| `ic2:macerator`              | Macerator                                | `input`, `metadata`, `replace`, `outputs`, uma lista de itens                                          |
| `ic2:extractor`              | Extrator                                 | `input`, `metadata`, `replace`, `outputs`                                                              |
| `ic2:compressor`             | Compressor                               | `input`, `metadata`, `replace`, `outputs`                                                              |
| `ic2:centrifuge`             | Centrífuga térmica                       | `input`, `metadata` com `minHeat`, `replace`, `outputs`                                                |
| `ic2:block_cutter`           | Cortador de blocos                       | `input`, `metadata` com `hardness`, `replace`, `outputs`                                               |
| `ic2:blast_furnace`          | Alto-forno                               | `input`, `metadata` com `fluid` e `duration`, `replace`, `outputs`                                     |
| `ic2:metal_former_extruding` | Metal Former (extrusão)                  | `input`, `metadata`, `replace`, `outputs`                                                              |
| `ic2:metal_former_cutting`   | Metal Former (corte)                     | `input`, `metadata`, `replace`, `outputs`                                                              |
| `ic2:metal_former_rolling`   | Metal Former (laminação)                 | `input`, `metadata`, `replace`, `outputs`                                                              |
| `ic2:ore_washing`            | Usina de lavagem de minério              | `input`, `metadata` com `amount`, `replace`, `outputs`                                                 |
| `ic2:canner_bottle`          | Máquina de enlatar (enchimento)          | `container`, `fill`, ambos escritos como um `input`; `output`, um item                                 |
| `ic2:canner_enrich`          | Máquina de enlatar (enriquecimento)      | `fluid`, um fluido; `additive`, escrito como um `input`; `output`, um fluido                           |
| `ic2:fermenter`              | Fermentador                              | `input`, um nome de fluido; `inputAmount`; `heat`; `output`, um nome de fluido; `outputAmount`         |
| `ic2:electrolyzer`           | Eletrolisador                            | `input`, um nome de fluido; `inputAmount`; `euPerTick`; `ticksNeeded`; `outputs`, uma lista de objetos |
| `ic2:semi_fluid_generator`   | Gerador semifluido                       | `fluidName`; `energyPerMb`; `energyPerTick`                                                            |
| `ic2:fluid_heat_generator`   | Fornalha de combustível líquido          | `fluidName`; `amount`; `heat`                                                                          |
| `ic2:liquid_heatup`          | Trocador de calor líquido (aquecimento)  | `fluidName`, o fluido frio; `fluidOutput`; `huPerMB`                                                   |
| `ic2:liquid_cooldown`        | Trocador de calor líquido (resfriamento) | `fluidName`, o fluido quente; `fluidOutput`; `huPerMB`                                                 |
| `ic2:matter_amplifier`       | Amplificadores do Mass Fabricator        | `input`, `amplification`, `metadata`, `replace`                                                        |
| `ic2:recycler_blacklist`     | Lista de bloqueio da Recycler            | `input`                                                                                                |
| `ic2:recycler_whitelist`     | Lista de permissão da Recycler           | `input`                                                                                                |
| `ic2:scrapbox_drops`         | Drops da Scrap Box                       | `drop`, um item; `weight`, um número relativo aos outros drops                                         |

Os `outputs` do Electrolyzer são objetos com `fluidName`, `fluidAmount` e `tankDirection`, um nome de lado; este é o tipo `objects` da tabela de tipos de argumento em [Receitas de máquinas](#receitas-de-máquinas). Uma entrada `remove` casa por `input` e `output` quando a lista da máquina guarda os dois. O Fermentador e o Eletrolisador casam uma entrada `remove` pelo nome do fluido de saída. Os combustíveis de fluido, o trocador de calor e as listas da Recycler não têm saída para casar, então as suas entradas de `remove` dão só `input`, e os amplificadores do Mass Fabricator funcionam do mesmo jeito. Os drops da Scrap Box casam por `output`, o item. As máquinas que guardam um cache de receitas, do Macerator às listas da Recycler, são atualizadas depois de uma mudança, como mostrado em `refresh` acima, então uma receita removida para de funcionar na hora. Informe as chaves de metadado que a tabela lista: uma receita do Alto-forno com `{}` tem `fluid` e `duration` 0 e nunca roda.

O IndustrialCraft 2 não tem armazenamento que uma ponte possa mudar para quatro coisas, então elas não têm ponte: as próprias receitas da Recycler (use as duas listas acima), as máquinas que esvaziam e enchem recipientes de fluido, a fornalha (ela lê as receitas de fornalha do vanilla, veja [Receitas de fornalha e combustíveis](#receitas-de-fornalha-e-combustíveis)) e as receitas de crafting avançado, que são receitas da mesa de criação.

O Fermentador e o Eletrolisador também passam pelo adaptador `ic2_native`, com as máquinas `fermenter` e `electrolyzer`, então uma entrada `remove` de qualquer um dos dois casa pelo nome do fluido de saída, e as chaves de `add` são as da tabela. Os drops da Scrap Box passam pelo mesmo adaptador, com a máquina `scrapbox`. Depois de qualquer mudança, uma remoção, uma adição ou uma restauração, a ponte refaz os limites de chance acumulada dos drops, então os drops restantes dividem a chance pelos seus pesos.

### Máquinas do IndustrialCraft 2 Classic

As pontes do Classic só carregam sob o IndustrialCraft 2 Classic, que elas reconhecem pela entrada `class:` do seu `requires`. Cada entrada de `add` precisa de um `id`, um nome à sua escolha para a receita; uma duplicata ganha um sufixo. A máquina de enlatar, o seu combustível e os seus reparos passam pelo adaptador `ic2classic_native`, então os arquivos das suas pontes nomeiam um `machine` no lugar de `class`, `add` e `list`.

```json
{
  "bridge": "ic2classic:macerator",
  "remove": [
    { "input": "minecraft:redstone_ore" }
  ],
  "add": [
    {
      "id": "pack_gravel",
      "input": { "stack": "minecraft:cobblestone", "amount": 2 },
      "output": "minecraft:gravel"
    }
  ]
}
```

| Ponte                               | Máquina                           | Chaves da entrada                                                                                                                                                                                                               |
| ----------------------------------- | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ic2classic:macerator`              | Macerator                         | `id`; `input`, um objeto com `stack` e `amount`; `output`, um item; `xp`, número, opcional, padrão 0                                                                                                                            |
| `ic2classic:compressor`             | Compressor                        | `id`, `input`, `output`, `xp`, número, opcional, padrão 0                                                                                                                                                                       |
| `ic2classic:extractor`              | Extrator                          | `id`, `input`, `output`, `xp`, número, opcional, padrão 0                                                                                                                                                                       |
| `ic2classic:sawmill`                | Serraria                          | `id`, `input`, `output`, `xp`, número, opcional, padrão 0                                                                                                                                                                       |
| `ic2classic:massfab_amplifier`      | Amplificadores do Mass Fabricator | `input`, um item; `amplification`, número inteiro; `id`, opcional; a saída de matéria UU é adicionada pelo IC2 Classic                                                                                                          |
| `ic2classic:recycler`               | Recycler                          | `id`, `input`, `output`                                                                                                                                                                                                         |
| `ic2classic:electrolyzer_charge`    | Eletrolisador (carregando)        | `id`; `input`, um item; `output`, um item; `energy`, número inteiro                                                                                                                                                             |
| `ic2classic:electrolyzer_discharge` | Eletrolisador (descarregando)     | `id`, `input`, `output`, `energy`                                                                                                                                                                                               |
| `ic2classic:electrolyzer_both`      | Eletrolisador (nos dois sentidos) | `id`, `input`, `output`, `energy`; uma receita que carrega e descarrega                                                                                                                                                         |
| `ic2classic:fluid_generator`        | Gerador de fluido                 | `fluid`, um nome de fluido; `burnTicks`, número inteiro; `euPerTick`, um número                                                                                                                                                 |
| `ic2classic:rare_earth`             | Extrator de terras raras          | `value`, um número; `items`, uma lista de itens                                                                                                                                                                                 |
| `ic2classic:scrapbox`               | Drops da Scrap Box                | `drop`, um item; `chance`, um número                                                                                                                                                                                            |
| `ic2classic:canner`                 | Máquina de enlatar                | `container`, um item; `input`, um item ou um nome de minério que começa com `#`; `output`, um item; `amount`, opcional                                                                                                          |
| `ic2classic:canner_fuel`            | Combustível da máquina de enlatar | `item`, um item; `amount`, obrigatório, de 1 a 1000000; `multiplier`, opcional, padrão 0                                                                                                                                        |
| `ic2classic:canner_effect`          | Máquina de enlatar (efeito)       | `item`, um item; `effect`, número inteiro de 1 a 1023                                                                                                                                                                           |
| `ic2classic:canner_repair`          | Máquina de enlatar (reparo)       | `item`, um item danificável do IC2 Classic; `meta`, número inteiro de 0 a 32767, opcional, padrão 32767; `input`, um item ou um nome de minério que começa com `#`; `amount`, opcional; `effect`, número inteiro de 1 a 1000000 |

`ic2classic:canner_repair` lista as receitas de reparo da Máquina de enlatar, então uma entrada `remove` casa por `input`, e um `all` no nível do arquivo as limpa.

`ic2classic:canner_effect` define qual id de efeito a Máquina de enlatar dá a um item. Um `add` dá ao item um id de efeito, e uma entrada `remove` nomeia o `item` e tira o seu id de efeito. O efeito em si, o que o id faz quando o item é enlatado, é código do IC2 Classic, então um pack só pode prender a um item um id que já existe; um efeito novo está em Deixadas de fora na [referência](11-reference.md).

Nas pontes de máquinas, uma entrada `remove` casa por `input` e `output`. O Gerador de fluido e o Extrator de terras raras dão só `input`, e a Scrap Box dá `output`. Um `remove` da Recycler não impede um item de ser reciclado, porque itens sem receita caem para sucata na própria máquina. Uma receita do Eletrolisador que funciona nos dois sentidos é uma entrada só, em `ic2classic:electrolyzer_both`; removê-la dali tira os dois sentidos, enquanto uma remoção na ponte de carregamento ou na de descarregamento deixa o outro sentido. Se um `id` já estiver em uso, a ponte tenta `id_2`, `id_3` e assim por diante, até 99, antes de desistir. Depois de uma mudança na Scrap Box, a ponte recalcula sozinha as chances dos drops.

O IndustrialCraft 2 Classic não tem ponte para a fornalha (ela lê as receitas de fornalha do vanilla), para as receitas de crafting avançado (são receitas da mesa de criação), para o registro de escaneamento de minérios nem para o registro de teletransportadores, nenhum dos quais é uma lista de receitas de máquinas.

### Máquinas do Extra Utilities 2

As pontes do Extra Utilities 2 só carregam quando o Extra Utilities 2 está instalado. A fornalha, o triturador, o encantador, o ressonador e os dez geradores passam pelo adaptador `extrautils2_native`, e cada arquivo de ponte nomeia a máquina ou o gerador como o seu `machine`.

```json
{
  "bridge": "extrautils2:crusher",
  "remove": [
    { "input": "minecraft:blaze_rod" }
  ],
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:gold_nugget 0*9", "secondary": "minecraft:gravel", "chance": 0.25, "energy": 6000, "time": 100 }
  ]
}
```

```json
{
  "bridge": "extrautils2:resonator",
  "add": [
    { "input": "minecraft:diamond", "output": "minecraft:emerald", "energy": 4000, "ownerTag": false, "rainbow": true, "requirementText": "Needs a rainbow" }
  ]
}
```

| Ponte                              | Máquina                      | Chaves da entrada                                                                                                                            |
| ---------------------------------- | ---------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `extrautils2:furnace`              | Fornalha                     | `input`, um item; `output`, um item; `energy`, opcional, padrão 2000; `time`, opcional, padrão 200                                           |
| `extrautils2:crusher`              | Triturador                   | `input`, `output`; `secondary` e `chance` juntos, opcional; `energy`, opcional, padrão 4000; `time`, opcional, padrão 200                    |
| `extrautils2:enchanter`            | Encantador                   | `input`, `output`; `lapis`, número inteiro; `gem`, um nome de minério; `energy`, obrigatório; `time`, opcional                               |
| `extrautils2:resonator`            | Ressonador                   | `input`, `output`; `energy`, número inteiro; `ownerTag`, `true` ou `false`; `requirementText`, opcional; `rainbow`, opcional, padrão `false` |
| `extrautils2:generator_tnt`        | Gerador de TNT               | `input`, um item; `energy`, RF total; `rate`, RF por tick, obrigatório                                                                       |
| `extrautils2:generator_pink`       | Gerador rosa                 | `input`, `energy`, `rate`, obrigatório                                                                                                       |
| `extrautils2:generator_netherstar` | Gerador de estrela do Nether | `input`, `energy`, `rate`, obrigatório                                                                                                       |
| `extrautils2:generator_ender`      | Gerador ender                | `input`, `energy`, `rate`, obrigatório                                                                                                       |
| `extrautils2:generator_dragon`     | Gerador do dragão            | `input`, `energy`, `rate`, obrigatório                                                                                                       |
| `extrautils2:generator_ice`        | Gerador de gelo              | `input`, `energy`, `rate`, obrigatório                                                                                                       |
| `extrautils2:generator_death`      | Gerador da morte             | `input`, `energy`, `rate`, obrigatório                                                                                                       |
| `extrautils2:generator_lava`       | Gerador de lava              | `energy`, `rate`; `fluid`, um nome de fluido; `amount`, em milibaldes                                                                        |
| `extrautils2:generator_redstone`   | Gerador de redstone          | `energy`, `rate`; `item`, um item ou um nome de minério; `count`; `fluid`; `amount`                                                          |
| `extrautils2:generator_slime`      | Gerador de slime             | `energy`, `rate`; `item`; `count`; `item2`, um item com a sua quantidade                                                                     |

Para a Fornalha, o Triturador e o Encantador, `energy` é o RF total que uma receita consome e `time` é o tempo de processamento em ticks (de 1 a 1000000). O Encantador exige `energy`; sem `time` ele usa a taxa do Encantador, 40 RF por tick. O `secondary` e o `chance` do Triturador devem ser dados juntos ou omitidos juntos. No Ressonador, `rainbow` com `true` faz a receita avançar só enquanto um Gerador Arco-Íris na mesma frequência estiver fornecendo energia, e define o texto de requisito como "[Requires an active Rainbow Generator]", a menos que `requirementText` dê outro texto. Sem `rainbow`, `requirementText` só muda o texto exibido. Um `shouldProgress` closure do ressonador (uma função Groovy) não tem forma de dados, então um pacote não pode definir um; `rainbow` cobre o caso padrão.

O primeiro grupo de geradores aceita um item queimável. O seu tempo de queima é `energy` dividido por `rate`, e `rate` é obrigatório. O Gerador de gelo também aceita neve, já que ela é um dos seus combustíveis. Os três últimos geradores recebem uma receita com as entradas mostradas, e uma chave que a máquina não tem é recusada. Uma entrada `remove` casa com o item, ou para o Triturador com `input` e `output`. As receitas embutidas da fornalha espelham a fundição do vanilla, então um `remove` em `extrautils2:furnace` nunca casa com elas: remova-as pela fundição do vanilla (veja [Receitas de fornalha e combustíveis](#receitas-de-fornalha-e-combustíveis)), e use a ponte só para adicionar receitas exclusivas da fornalha. A receita padrão do Gerador rosa não tem entradas listadas, então um `remove` nunca a tira. A ponte do Encantador só fica ativa depois que o Extra Utilities 2 monta as suas máquinas, e os geradores e as outras máquinas devolvem uma receita removida ao seu lugar antigo quando o jogo recarrega.

Seis geradores não têm ponte. A fornalha, o gerador de sobrevivência e o gerador de overclock usam os tempos de queima do vanilla, que mudam por um handler de combustível do Forge. Os geradores de poção, de encantamento e culinário calculam a sua saída a partir da pilha, então não existe lista de receitas para eles.

A ponte do Grid Power (`extrautils2:grid_power`) define o multiplicador de energia, a escala e a energia base de um gerador passivo. Cada entrada nomeia um `generator`, um dos tipos de gerador passivo do Extra Utilities 2, casado sem diferenciar maiúsculas. Dê um `multiplier`, um `scaling`, um `basePower` ou qualquer combinação deles. `basePower` é a energia base do gerador em GP, o número que o Extra Utilities 2 mostra como "Base Power Given": a saída do gerador é multiplicada pelo seu valor dividido pelo valor original, então o Painel Solar com `basePower` 3 dá três vezes a sua saída normal, e um valor igual ao original não muda nada. A dica de ferramenta continua mostrando o número original. O nível de energia de fechamento não pode ser alterado. Esta ponte não tem `remove`: tire a entrada do arquivo, ou o pacote inteiro, e recarregue, e os valores do gerador voltam exatamente como estavam.

```json
{
  "bridge": "extrautils2:grid_power",
  "add": [
    { "generator": "dragon", "multiplier": "solar" },
    { "generator": "netherstar", "scaling": [80, 0.66, 160, 0.5] },
    { "generator": "wind", "basePower": 3 }
  ]
}
```

| Chave        | Obrigatória                                   | Tipo             | Padrão                  | O que faz                                                                                                                   |
| ------------ | --------------------------------------------- | ---------------- | ----------------------- | --------------------------------------------------------------------------------------------------------------------------- |
| `generator`  | Sim                                           | Texto            | Nenhum                  | O tipo de gerador passivo. O erro lista os nomes aceitos.                                                                   |
| `multiplier` | Uma de `multiplier`, `scaling` ou `basePower` | Número ou texto  | O valor antes do pacote | Um número de 0 a 1000000, ou um de `constant`, `solar`, `lunar` ou `wind`.                                                  |
| `scaling`    | Uma de `multiplier`, `scaling` ou `basePower` | Lista de números | O valor antes do pacote | Pares de um limite de energia (GP, de 0 a 1000000000, crescente) e um fator (de 0 a 1), como `[80, 0.66, 160, 0.5]`.        |
| `basePower`  | Uma de `multiplier`, `scaling` ou `basePower` | Número           | O valor antes do pacote | Um número de 0 a 1000000, a energia base do gerador em GP; a saída é escalada por esse valor sobre a energia base original. |

### Botania

As pontes do Botania só carregam quando o Botania está instalado. A maioria é de pontes comuns que declaram as suas chaves no arquivo da ponte. As flores especiais, os tipos de brew, as entradas do Lexicon, as páginas do Lexicon e os mapeamentos de receita do Lexicon passam pelo adaptador `botania_native`, então os seus arquivos de ponte nomeiam uma `machine` no lugar de `class`, `add` e `list`. Os construtores e as páginas de aglomeração do Botania Tweaks passam pelo mesmo adaptador (veja Botania Tweaks abaixo). Estes são os limites conhecidos:

- Remover por uma saída de item também remove as receitas do dicionário de minérios que produzem esse item.
- Remover a saída de uma flor especial (Apotecário de Pétalas) remove toda receita do apotecário para uma flor especial, já que as saídas casam sem NBT.
- Uma receita removida continua aparecendo na sua página do Lexicon.
- Infusão de mana, alquimia de mana e conjuração de mana compartilham uma só lista de receitas, então uma remoção por saída numa ponte também remove as receitas correspondentes das outras duas.
- Uma receita cuja entrada é um recipiente de fluido nunca casa com um seletor por nome de fluido.
- Uma flor colocada cuja chave foi removida continua no mundo e não faz nada.
- As páginas de receita do Lexicon (crafting, infusão, runa, pétala, élfica) pegam a primeira receita cuja saída casa com o item e o meta da entrada, sem NBT; uma página de crafting pega um id `recipe` ou uma lista de ids; uma página de poção pega `brew` e o texto `bottom`. Um `remove` em `botania:lexicon_entry` com `input` definido como `#<nome da categoria>` remove todas as entradas dessa categoria, e em `botania:lexicon_page` com `input` definido como `#<nome da entrada>` remove as páginas dessa entrada.
- Um mapeamento de receita do Lexicon decide qual entrada e qual página o Lexicon abre para um item. Uma remoção tira só o mapeamento; a página fica.
- Um `remove` em `botania:mana_infusion` com `input` definido como `#catalyst:<bloco>` ou `#catalyst:<bloco>:<meta>` remove as receitas da lista compartilhada que usam esse bloco como catalisador, como `#catalyst:botania:alchemycatalyst`; uma receita sem catalisador nunca casa com ele. Só a infusão de mana tem o papel de catalisador.
- Uma flor adicionada com `mini` é removida junto com a sua flor mini quando o pacote recarrega; remover uma flor do próprio Botania não remove a sua flor Chibi, que fica com a sua própria chave.

```json
{
  "bridge": "botania:apothecary",
  "remove": [
    { "output": "botania:petal 0" }
  ],
  "add": [
    { "output": "mypack:mossy_petal", "inputs": ["minecraft:cobblestone", "minecraft:vine"] }
  ]
}
```

```json
{
  "bridge": "botania:mana_infusion",
  "remove": [
    { "input": "#catalyst:botania:conjurationcatalyst" }
  ],
  "add": [
    { "output": "minecraft:emerald", "input": "minecraft:bone", "mana": 700, "catalyst": "botania:alchemycatalyst" }
  ]
}
```

```json
{
  "bridge": "botania:brew",
  "add": [
    {
      "brew": {
        "key": "mypack_quick",
        "name": "mypack.quick",
        "cost": 1200,
        "incense": false,
        "bloodPendant": false,
        "effects": [{ "potion": "minecraft:speed", "duration": 200, "amplifier": 0 }]
      }
    }
  ]
}
```

| Ponte                      | Máquina                                       | Chaves da entrada                                                                                                                                                                                                                                                                                                                                                                              |
| -------------------------- | --------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `botania:apothecary`       | Apotecário de Pétalas                         | `output`, um item; `inputs`, uma lista de ingredientes                                                                                                                                                                                                                                                                                                                                         |
| `botania:brew`             | Tipos de brew                                 | `brew`, um objeto com `key`, `name`, `color`, `cost`, `effects`, `incense` e `bloodPendant`; `color` é opcional, padrão 16777215 (0xFFFFFF); cada efeito tem `potion`, `duration` e `amplifier`; `incense` e `bloodPendant` são opcionais, `true` ou `false`, padrão `true`, e `false` mantém o brew fora dos incensos ou do pingente de sangue. Um remove recebe a `key` do brew como `input` |
| `botania:brew_recipe`      | Receitas de brew                              | `brew`, a chave de um tipo de brew; `inputs`, uma lista de ingredientes                                                                                                                                                                                                                                                                                                                        |
| `botania:elven_trade`      | Comércio Élfico                               | `outputs`, uma lista de itens; `inputs`, uma lista de ingredientes                                                                                                                                                                                                                                                                                                                             |
| `botania:flower_menu`      | Menu de flores do criativo                    | `key`, a chave de uma flor especial                                                                                                                                                                                                                                                                                                                                                            |
| `botania:flowers`          | Flores especiais (adaptador)                  | `key`; `class`, a classe da flor; `mod`, opcional, padrão `botania`; `mini`, opcional, a classe de uma flor mini, registrada como `<key>Chibi` com a sua assinatura, a sua entrada na tabela de flores mini e a receita de infusão de mana que transforma a flor nela                                                                                                                          |
| `botania:knowledge`        | Tipos de conhecimento do Lexicon              | `id`; `color`, um nome de cor, opcional, padrão `RESET`; `autoUnlock`, `true` ou `false`, opcional, padrão `false`                                                                                                                                                                                                                                                                             |
| `botania:lexicon_category` | Categorias do Lexicon                         | `name`; `icon`, um objeto com `path`; `priority`, um número inteiro, opcional, padrão 5                                                                                                                                                                                                                                                                                                        |
| `botania:lexicon_entry`    | Entradas do Lexicon (adaptador)               | `name`; `category`; `icon`, opcional; `priority`, opcional, `true` ou `false`; `knowledge`, opcional, um id de tipo de conhecimento; `extra`, um item ou uma lista, opcional                                                                                                                                                                                                                   |
| `botania:lexicon_page`     | Páginas do Lexicon (adaptador)                | `entry`, o nome da entrada do Lexicon; `type`; `name`; `index`, opcional; `resource` para uma imagem; `entity` e `size` para uma página de entidade, `size` um número inteiro a partir de 1; `recipe` para uma página de crafting, um id ou uma lista; `output` para uma página de pétala, runa, infusão ou élfica, um item ou uma lista; `brew` e `bottom` para uma página de poção           |
| `botania:lexicon_mapping`  | Mapeamentos de receita do Lexicon (adaptador) | `stack`, um item; `entry`, o nome da entrada do Lexicon; `page`, um número inteiro de 0 até a última página da entrada. Uma adição é recusada quando a stack já tem um mapeamento, a entrada é desconhecida ou a página está fora do intervalo. Um remove recebe o item mapeado como `input`, ou `#<nome da entrada>` para todos os mapeamentos de uma entrada                                 |
| `botania:magnet_block`     | Lista de blocos do ímã de mana                | `block`, um nome de bloco; `meta`, um número inteiro                                                                                                                                                                                                                                                                                                                                           |
| `botania:magnet_item`      | Lista de itens do ímã de mana                 | `item`, um item                                                                                                                                                                                                                                                                                                                                                                                |
| `botania:mana_alchemy`     | Alquimia de mana                              | `output`, um item; `input`, um ingrediente; `mana`, um número inteiro, opcional, padrão 100                                                                                                                                                                                                                                                                                                    |
| `botania:mana_conjuration` | Conjuração de mana                            | `output`, um item; `input`, um ingrediente; `mana`, um número inteiro, opcional, padrão 100                                                                                                                                                                                                                                                                                                    |
| `botania:mana_infusion`    | Infusão de mana                               | `output`, um item; `input`, um ingrediente; `mana`, um número inteiro, opcional, padrão 100; `catalyst`, um estado de bloco, opcional, como `botania:alchemycatalyst`                                                                                                                                                                                                                          |
| `botania:orechid`          | Orechid                                       | `ore`, um nome de minério; `weight`, um número inteiro                                                                                                                                                                                                                                                                                                                                         |
| `botania:orechid_ignem`    | Orechid Ignem                                 | `ore`, um nome de minério; `weight`, um número inteiro                                                                                                                                                                                                                                                                                                                                         |
| `botania:pure_daisy`       | Margarida Pura                                | `input`, um estado de bloco; `output`, um estado de bloco; `time`, opcional, um número inteiro                                                                                                                                                                                                                                                                                                 |
| `botania:rune_altar`       | Altar de runas                                | `output`, um item; `mana`, um número inteiro; `inputs`, uma lista de ingredientes                                                                                                                                                                                                                                                                                                              |

Um `remove` por `input` pega as receitas que contêm todas as entradas dadas; com `exact: true`, as entradas da receita têm que ser exatamente o conjunto dado.

### Mesas de criação

As bancadas do ArmorPlus, a Mesa de Criação Extrema do Avaritia, as mesas do Extended Crafting e a bigorna do Better With Mods compartilham um formato de receita. Cada ponte só carrega quando o seu mod está instalado. Uma receita tem formato (`pattern` e `key`) ou não tem (`ingredients`), nunca os dois. Uma entrada `remove` tira receitas pelo `output` ou pelo `input`; `{ "all": true }` não é permitido nessas pontes. Um recarregamento devolve o que foi removido e descarta o que foi adicionado.

```json
{
  "bridge": "avaritia:extreme_crafting",
  "remove": [
    { "output": "avaritia:resource" }
  ],
  "add": [
    { "pattern": ["XXX", "X X", "XXX"], "key": { "X": "minecraft:gold_ingot" }, "output": "minecraft:gold_block 0*2" },
    { "ingredients": ["minecraft:stone", "#ingotIron"], "output": "minecraft:diamond" }
  ]
}
```

O worktable do Pyrotech aceita o mesmo formato de receita em `recipe` e um `name`, com uma ferramenta opcional: `tool` é um item ou `#<nome de minério>` que o jogador precisa segurar, e `toolDamage` é o dano que cada criação causa a ela. As pontes `pyrotech:worktable_blacklist` e `pyrotech:worktable_whitelist` adicionam um id de receita vanilla (`recipe`) às listas do worktable; um caminho `*` pega um mod inteiro, como em `minecraft:*`. `stages`, opcional, é a árvore de estágios que o jogador precisa para usar aquela receita, como na seção do Pyrotech abaixo.

```json
{
  "bridge": "pyrotech:worktable",
  "add": [
    { "name": "mypack:iron_plate", "recipe": { "ingredients": ["minecraft:iron_ingot", "minecraft:iron_ingot"], "output": "minecraft:iron_block" }, "tool": "pyrotech:iron_hammer", "toolDamage": 3 }
  ]
}
```

| Chave da entrada | Onde   | Valor                                                              | O que faz                                                                                                                                                                                                                                                                                                  |
| ---------------- | ------ | ------------------------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`          | remove | item ou `#<nome de minério>`                                       | Casa com qualquer ingrediente                                                                                                                                                                                                                                                                              |
| `output`         | remove | item                                                               | Casa com o resultado                                                                                                                                                                                                                                                                                       |
| `output`         | add    | item como `mod:item meta*count`, obrigatório                       | O resultado e a sua quantidade                                                                                                                                                                                                                                                                             |
| `pattern`        | add    | lista de linhas                                                    | A grade com formato, uma string por linha, com um espaço para um slot vazio; toda linha com o mesmo tamanho e dentro do tamanho da mesa                                                                                                                                                                    |
| `key`            | add    | objeto de nomes de um caractere para itens ou `#<nome de minério>` | O que cada caractere significa; toda chave precisa ser usada. Um nome de minério sem itens é recusado                                                                                                                                                                                                      |
| `ingredients`    | add    | lista de itens ou `#<nome de minério>`                             | As entradas sem formato, no máximo quantos slots a mesa tiver                                                                                                                                                                                                                                              |
| `mirrored`       | add    | `true` ou `false`, opcional                                        | Se o padrão espelhado também casa; o padrão é `false` para a Mesa de Criação Extrema do Avaritia, as mesas do Extended Crafting, a bigorna do Better With Mods, o worktable do Pyrotech e o infusor do Better With Addons, e `true` nos demais. O ArmorPlus casa nos dois sentidos, qualquer que seja isto |
| `tier`           | add    | número inteiro de 0 a 4, opcional                                  | Só do Extended Crafting: `1` Básica, `2` Avançada, `3` Elite, `4` Ultimate; `0`, o padrão, serve em qualquer mesa grande o bastante                                                                                                                                                                        |
| `shape`          | remove | `shaped` ou `shapeless`, opcional                                  | Limita o remove a receitas com formato ou sem formato; sozinho, remove toda receita desse formato. As mesas do Extended Crafting não distinguem os dois, então ali registra um erro e não remove nada                                                                                                      |

| Ponte                       | Mesa                                          | Grade         |
| --------------------------- | --------------------------------------------- | ------------- |
| `armorplus:workbench`       | Bancada do ArmorPlus                          | 3 x 3         |
| `armorplus:high_tech_bench` | Bancada High-Tech do ArmorPlus                | 5 x 5         |
| `armorplus:ulti_tech_bench` | Bancada Ulti-Tech do ArmorPlus                | 7 x 7         |
| `armorplus:champion_bench`  | Bancada Campeã do ArmorPlus                   | 9 x 9         |
| `avaritia:extreme_crafting` | Mesa de Criação Extrema do Avaritia           | 9 x 9         |
| `extendedcrafting:table`    | Mesas do Extended Crafting                    | 3 x 3 a 9 x 9 |
| `betterwithmods:anvil`      | Bigorna de Aço Soulforged do Better With Mods | 4 x 4         |

Limites: a bigorna do Better With Mods também cria toda receita vanilla que cabe, e um `remove` só alcança a lista própria da bigorna. O worktable do Pyrotech também cria receitas vanilla, a não ser que a sua blacklist as esconda, e um `remove` alcança só a lista própria dele. "Blacklist everything" não é oferecido; liste as receitas vanilla ou `mod:*` no lugar.

```json
{
  "bridge": "extendedcrafting:ender",
  "remove": [
    { "input": "minecraft:redstone_block" }
  ],
  "add": [
    { "pattern": ["XXX", "X X", "XXX"], "key": { "X": "minecraft:iron_ingot" }, "output": "minecraft:iron_block", "time": 10 }
  ]
}
```

`extendedcrafting:ender` (Ender Crafter) aceita as chaves de ponte de mesa acima, exceto `tier`, numa grade 3 x 3. `time` é o tempo de criação em segundos inteiros, 1 ou mais; quando ele está ausente, a configuração do mod define. Um `remove` tira receitas pelo `output` ou pelo `input`.

```json
{
  "bridge": "extendedcrafting:compression",
  "add": [
    { "output": "minecraft:gold_ingot 0*7", "input": "minecraft:clay_ball", "inputCount": 100, "catalyst": "minecraft:diamond", "consumeCatalyst": true, "powerCost": 10000, "powerRate": 1000 }
  ],
  "remove": [
    { "output": "extendedcrafting:singularity:6" }
  ]
}
```

`extendedcrafting:compression` (Compressor) recebe `inputCount` itens por criação, e `catalyst` fica no slot de catalisador e é opcional: o padrão é `extendedcrafting:material 11`, e a configuração `default_catalyst` do mod não é lida. `consumeCatalyst` tem padrão false. `powerCost` é o total de RF e `powerRate` o RF por tick, o padrão da configuração quando ausente. Um `remove` por `input` também derruba receitas que usam esse item como catalisador.

```json
{
  "bridge": "extendedcrafting:combination",
  "add": [
    { "input": "minecraft:iron_block", "pedestals": ["minecraft:redstone", "minecraft:gold_ingot"], "output": "minecraft:diamond", "cost": 10000, "perTick": 100 }
  ]
}
```

`extendedcrafting:combination` (Crafting Core) recebe `input` no núcleo e `pedestals`, uma lista de itens ou `#ore`. `cost` é o total de RF e `perTick` o RF por tick, o padrão da configuração quando ausente. `cost` é um número inteiro de 0 até 9223372036854775807.

```json
{
  "bridge": "avaritia:compressor",
  "add": [
    { "name": "mypack:iron_compressed", "output": "minecraft:iron_block", "cost": 9, "absolute": true, "ingredients": ["#ingotIron"] }
  ],
  "remove": [
    { "output": "avaritia:singularity" }
  ]
}
```

`avaritia:compressor` (Neutronium Compressor) recebe `cost`, a quantidade de itens necessária, opcional, padrão 300, e `ingredients`, uma lista de itens ou `#ore` dos quais um é necessário. `absolute: true` pula o fator de equilíbrio do Avaritia, e `name` é o nome da receita.

```json
{
  "bridge": "armorplus:lava_infuser",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:clay_ball 0*2", "xp": 5.0 }
  ],
  "remove": [
    { "output": "armorplus:lava_infused_obsidian" }
  ]
}
```

`armorplus:lava_infuser` recebe os itens `input` e `output` e um `xp` opcional (padrão 0). Um `remove` por `input` ou `output` também para a máquina e esconde a receita do JEI.

### Pyrotech

As pontes do Pyrotech só carregam quando o Pyrotech está instalado; `pyrotech:stages` também precisa do Game Stages. Quatro delas não adicionam receitas: elas mudam as configurações do Pyrotech do jeito que o CraftTweaker faz, e cada entrada diz o que muda com `target`. Um arquivo de máquina pode misturar alvos. Um `remove` por `input` alcança só `pyrotech:lists` e `pyrotech:fuel_modifier`, em todos os seus alvos; para desfazer os outros, apague a entrada e recarregue, e a configuração volta ao que era.

```json
{
  "bridge": "pyrotech:stages",
  "add": [
    { "target": "drying_rack", "stages": { "and": ["chapter_1", { "not": "cursed" }] } },
    { "target": "crate", "stages": "chapter_2" }
  ]
}
```

```json
{
  "bridge": "pyrotech:lists",
  "add": [
    { "target": "campfire_fuel_whitelist", "item": "minecraft:coal_block" }
  ]
}
```

```json
{
  "bridge": "pyrotech:biome_speed",
  "add": [
    { "target": "drying_rack", "biome": "minecraft:desert", "speed": 2.0 }
  ]
}
```

```json
{
  "bridge": "pyrotech:fuel_modifier",
  "add": [
    { "target": "bloomery", "fuel": "minecraft:coal_block", "value": 1.5 }
  ]
}
```

| Nó             | O que faz                           |
| -------------- | ----------------------------------- |
| `<stage name>` | Um jogador precisa daquele estágio. |
| `and`          | Todo nó de uma lista não vazia.     |
| `or`           | Qualquer nó de uma lista não vazia. |
| `not`          | O nó não pode valer.                |

Os alvos de `pyrotech:stages`, uma linha por módulo. Um alvo recebe o nome do seu campo de configuração no Pyrotech, em minúsculas, e `drying_rack_crude` aparece como `crude_drying_rack`.

| Módulo          | Alvos                                                                                                                                                                                                                                       |
| --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `storage`       | `durable_rock_bag`, `simple_rock_bag`, `brick_tank`, `stone_tank`, `wood_rack`, `crate`, `durable_crate`, `shelf`, `durable_shelf`, `stash`, `durable_stash`, `faucet_stone`, `faucet_brick`                                                |
| `hunting`       | `carcass`, `butchers_block`                                                                                                                                                                                                                 |
| `ignition`      | `oil_lamp`                                                                                                                                                                                                                                  |
| `tech.basic`    | `worktable`, `worktable_stone`, `soaking_pot`, `pit_kiln`, `crude_drying_rack`, `drying_rack`, `compacting_bin`, `compost_bin`, `chopping_block`, `campfire`, `anvil_ironclad`, `anvil_granite`, `anvil_obsidian`, `barrel`, `tanning_rack` |
| `tech.bloomery` | `bloom`, `bloomery`, `wither_forge`                                                                                                                                                                                                         |
| `tech.machine`  | `brick_crucible`, `brick_kiln`, `brick_oven`, `brick_sawmill`, `stone_crucible`, `stone_kiln`, `stone_oven`, `stone_sawmill`, `mechanical_hopper`, `mechanical_mulcher`, `trip_hammer`, `bellows`, `mechanical_bellows`                     |

Para os alvos de `pyrotech:lists`, `item` é um item, `#<nome de minério>` ou itens unidos por `|`.

| Alvo                            | O que faz                                                 |
| ------------------------------- | --------------------------------------------------------- |
| `campfire_smelting_blacklist`   | Itens que a fogueira não pode fundir.                     |
| `campfire_smelting_whitelist`   | Itens que a fogueira pode fundir.                         |
| `stone_oven_smelting_blacklist` | Itens que o forno de pedra não pode fundir.               |
| `stone_oven_smelting_whitelist` | Itens que o forno de pedra pode fundir.                   |
| `brick_oven_smelting_blacklist` | Itens que o forno de tijolo não pode fundir.              |
| `brick_oven_smelting_whitelist` | Itens que o forno de tijolo pode fundir.                  |
| `campfire_fuel_whitelist`       | Itens que a fogueira pode queimar.                        |
| `campfire_fuel_blacklist`       | Itens que a fogueira não pode queimar; a blacklist vence. |

`speed` em `pyrotech:biome_speed` é um número, 1.0 é o normal. Um bioma desconhecido registra um erro.

`value` em `pyrotech:fuel_modifier` multiplica a queima. As entradas são checadas em ordem, e vale a primeira que casar.

"Blacklist everything" não tem ponte.

As pontes de máquina do Pyrotech nomeiam cada uma uma máquina e pegam a receita dessa máquina. Só carregam quando o Pyrotech está instalado, e toda entrada recebe `name`, o nome no registro da receita.

```json
{
  "bridge": "pyrotech:stone_sawmill",
  "add": [
    { "name": "mypack:planks_sawing", "output": "minecraft:stick 0*4", "input": "minecraft:planks", "time": 100, "woodChips": 2, "tiers": true }
  ]
}
```

Com `tiers` true e sem `blade`, a entrada é a receita da lâmina de pedra, tier 0, e os tiers 1 a 3 (as lâminas de sílex e osso, de ferro e de diamante) são adicionados como `<name>_tier_1` até `<name>_tier_3`, cada um com o seu próprio tempo e saída. A serra de tijolo aceita as mesmas chaves e o mesmo padrão de lâmina. Uma receita da serra de pedra com `inherit` também vai para a serra de tijolo, e com `tiers` true só a sua receita de tier 0 vai.

| Ponte                                                    | Chaves obrigatórias                                                              | Chaves opcionais, com padrões                                                                                                                   |
| -------------------------------------------------------- | -------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `pyrotech:stone_sawmill`, `pyrotech:brick_sawmill`       | `name`, `output`, `input`, `time`, `woodChips`                                   | `blade` (um ingrediente, `pyrotech:sawmill_blade_stone:*` por padrão), `tiers` (true ou false), `inherit` (só da serra de pedra, true ou false) |
| `pyrotech:bloomery`, `pyrotech:wither_forge`             | `name`, `output`, `input`, `slagCount`, `slagItem`, `failureItems`, `anvilTiers` | `burnTimeTicks` 21600, `experience` 0, `failureChance` 0.25, `bloomYieldMin` 12, `bloomYieldMax` 15, `langKey` (um texto)                       |
| `pyrotech:bloomery_anvil`, `pyrotech:wither_forge_anvil` | `name`, `output`, `input`, `tiers`                                               | `hits` 8, `type` `hammer`                                                                                                                       |
| `pyrotech:soaking_pot`                                   | `name`, `output`, `input`, `fluid`, `time`                                       | `campfire` false                                                                                                                                |
| `pyrotech:mechanical_compacting_bin`                     | `name`, `output`, `input`, `amount`                                              | `toolUses` `[4,3,2,1]`                                                                                                                          |

`failureItems` é uma lista de objetos, cada um com `itemStack` e `weight`. O `hits` padrão da bigorna, 8, e o `toolUses` padrão do depósito de compactação, `[4,3,2,1]`, são os padrões de configuração do Pyrotech, escritos na ponte. Uma configuração alterada não é seguida, então defina o valor na entrada quando um pack precisar de outro.

### Advanced Mortars

A ponte `advancedmortars:mortar` só carrega quando o Advanced Mortars está instalado e usa o adaptador `advancedmortars_native`.

```json
{
  "bridge": "advancedmortars:mortar",
  "add": [
    { "types": ["stone", "iron"], "output": "minecraft:blaze_powder 0*2", "duration": 3, "secondaryOutput": "minecraft:gunpowder", "secondaryChance": 0.25, "inputs": ["minecraft:blaze_rod"] }
  ]
}
```

`types` lista os pilões que recebem a receita: `wood`, `stone`, `iron`, `diamond`, `gold`, `obsidian` ou `emerald`. `output` é um item e `duration` um número inteiro, 1 ou mais. `secondaryOutput` é um segundo item opcional e `secondaryChance` a sua chance, de 0 a 1, padrão 1.0. `inputs` são de um a oito itens ou nomes `#ore`. Um `remove` por `input` ou `output` tira a receita de todo tipo de pilão que a tem; `output` também casa com a saída secundária.

### Advanced Rocketry

As pontes do Advanced Rocketry só carregam quando o Advanced Rocketry e o LibVulpes estão instalados e usam o adaptador `advancedrocketry_native`. Há uma ponte por máquina, nomeada na chave `machine`: `advancedrocketry:arc_furnace`, `centrifuge`, `chemical_reactor`, `crystallizer`, `cutting_machine`, `electrolyser`, `laser_etcher`, `lathe`, `plate_press`, `precision_assembler` e `rolling_machine`.

```json
{
  "bridge": "advancedrocketry:crystallizer",
  "add": [
    { "inputs": ["minecraft:quartz 0*2"], "fluidInputs": ["water 500"], "outputs": ["minecraft:quartz_block", { "item": "minecraft:diamond", "chance": 0.1 }], "time": 100, "power": 40 }
  ]
}
```

`time` é 1 ou mais e `power` 1 ou mais, nas unidades do próprio mod. `inputs` é uma lista de itens ou nomes `#ore`, `fluidInputs` uma lista de fluidos com uma quantidade opcional em milibaldes (1000 quando omitida). `outputs` é uma lista cujas entradas são um item ou um objeto com `item` e `chance` (0 a 1, padrão 1), e `fluidOutputs` uma lista de fluidos. Uma entrada precisa de pelo menos uma entrada de qualquer tipo e pelo menos uma saída de qualquer tipo. `outputSize` é opcional, 0 ou mais, e limita a quantidade de saída; 0 ou ausente não define limite. Um `remove` por `input` ou `output` funciona; `{ "all": true }` não, já que essas pontes usam um adaptador. Cada máquina confere a própria quantidade de entradas e saídas, como o GroovyScript faz: o forno de arco aceita 11 escotilhas e a montadora de precisão 6, e a prensa de chapas aceita só blocos como entradas.

### Aether

As pontes do Aether só carregam quando o Aether (legacy) está instalado. Elas adicionam aos registros do próprio Aether, então um `remove` tira uma entrada do registro e um reload a devolve.

```json
{
  "bridge": "aether:enchanter",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:gold_block", "time": 1000 }
  ]
}
```

| Ponte                   | Chaves                                        |
| ----------------------- | --------------------------------------------- |
| `aether:enchanter`      | `input`, `output`, `time` (um número inteiro) |
| `aether:enchanter_fuel` | `fuel`, `time`                                |
| `aether:freezer`        | `input`, `output`, `time`                     |
| `aether:freezer_fuel`   | `fuel`, `time`                                |
| `aether:accessory`      | `item`, `type`                                |

`type` de `aether:accessory` é o nome de um dos tipos de acessório do Aether, em qualquer caixa. As duas pontes de combustível e a ponte de acessório não têm saída, então um `remove` nomeia `input` (o combustível ou o item).

### Alchemistry

As pontes do Alchemistry só carregam quando o Alchemistry está instalado. Cinco são pontes simples e `alchemistry:electrolyzer` usa o adaptador `alchemistry_native`.

```json
{
  "bridge": "alchemistry:combiner",
  "add": [
    { "output": "minecraft:diamond", "inputs": ["minecraft:coal 0*4", "minecraft:coal_block"] }
  ]
}
```

| Ponte                      | Chaves                                                         |
| -------------------------- | -------------------------------------------------------------- |
| `alchemistry:atomizer`     | `reversible?`, `input` (um fluido), `output`                   |
| `alchemistry:combiner`     | `output`, `inputs`, `gamestage?`                               |
| `alchemistry:dissolver`    | `input`, `reversible?`, `outputs`                              |
| `alchemistry:evaporator`   | `input` (um fluido), `output`                                  |
| `alchemistry:liquifier`    | `input`, `output` (um fluido)                                  |
| `alchemistry:electrolyzer` | `input`, `electrolyte?`, `consumption?`, `outputs`, `chances?` |

`reversible` é false por padrão. O `outputs` de um dissolver é um objeto escrito como na tabela de tipos acima: `groups`, uma lista de objetos com `items` (uma lista de itens) e `probability` (padrão 1.0), mais `relativeProbability` (padrão false) e `rolls` (padrão 1). Um dissolver só é removido por `input`.

```json
{
  "bridge": "alchemistry:electrolyzer",
  "add": [
    { "input": "water 1000", "electrolyte": "minecraft:redstone", "consumption": 10, "outputs": ["minecraft:redstone", "minecraft:glowstone_dust"], "chances": [50] }
  ]
}
```

No eletrolisador, `input` é um fluido com uma quantidade opcional (1000 quando omitida) e `electrolyte` um item ou nome `#ore` opcional. `consumption` é um número inteiro de 0 a 100, padrão 0. `outputs` são de um a quatro itens, e `chances` até dois números inteiros de 0 a 100, para a terceira e a quarta saída, em ordem; uma chance omitida vale 50.

### Arcane Archives

`arcanearchives:gem_cutting_table` só carrega quando o Arcane Archives está instalado e usa o adaptador `arcanearchives_native`.

```json
{
  "bridge": "arcanearchives:gem_cutting_table",
  "add": [
    {
      "recipe": {
        "name": "mypack:cut_diamond",
        "result": "minecraft:diamond 0*2",
        "ingredients": [ { "stack": "minecraft:diamond_ore" } ]
      }
    }
  ]
}
```

A entrada tem uma só chave, `recipe`, um objeto com `name` (um texto), `result` (um item) e `ingredients`, uma lista de objetos que têm cada um um `stack`: um item ou um nome `#ore`, com um `* quantidade` opcional, como `"#gemDiamond * 2"`. O `refresh` da ponte remove uma receita pelo seu `name` antes de o RDPL pôr a lista de volta no reload. Um nome sem dois-pontos recebe o namespace `arcanearchives`, e um nome com namespace mantém o seu; um nome repetido é recusado. Um `remove` vale por `input`, que casa com as pilhas de ingredientes, ou por `output`.

### Arcane World

As pontes de ritual do Arcane World só carregam quando o Arcane World está instalado. Cada uma adiciona um tipo de ritual ao registro de rituais, então toda entrada recebe `name` (o nome no registro, `mod:name`), `key` (a chave de tradução) e `ingredients` (uma lista de itens ou nomes `#ore`), mais as chaves da tabela.

```json
{
  "bridge": "arcaneworld:ritual_time",
  "add": [
    { "name": "mypack:ritual_midnight", "key": "mypack.ritual.midnight", "time": 18000, "ingredients": ["minecraft:clock", "minecraft:ender_pearl"] }
  ]
}
```

| Ponte                              | Chaves extras                                    |
| ---------------------------------- | ------------------------------------------------ |
| `arcaneworld:ritual_arena`         | `entity`, um id de entidade                      |
| `arcaneworld:ritual_command`       | `commands`, uma lista de textos                  |
| `arcaneworld:ritual_create_item`   | `result`, um item                                |
| `arcaneworld:ritual_dragon_breath` | nenhuma                                          |
| `arcaneworld:ritual_dungeon`       | nenhuma                                          |
| `arcaneworld:ritual_summon`        | `entity`, um id de entidade                      |
| `arcaneworld:ritual_time`          | `time`, um número inteiro                        |
| `arcaneworld:ritual_weather`       | `weather`, o nome de um clima, em qualquer caixa |

Um `remove` vale por `input`, que casa com os ingredientes do ritual, e `arcaneworld:ritual_create_item` também aceita `output`. `arcaneworld:ritual_command` só aceita adição. Um ritual adicionado é descartado de novo no reload.

### Atum

As pontes do Atum só carregam quando o Atum está instalado. Cada uma adiciona às listas de receitas do próprio Atum, então toda entrada recebe um `name`, o nome da receita no registro.

```json
{
  "bridge": "atum:quern",
  "add": [
    { "name": "mypack:flint_dust", "input": "minecraft:flint", "output": "minecraft:gunpowder", "rotations": 3 }
  ]
}
```

| Ponte                     | Chaves                                                             |
| ------------------------- | ------------------------------------------------------------------ |
| `atum:kiln`               | `name`, `input`, `output`, `experience?` (um número, 0 por padrão) |
| `atum:kiln_ore`           | `name`, `input` (um nome de minério), `output`, `experience?`      |
| `atum:quern`              | `name`, `input`, `output`, `rotations` (um número inteiro)         |
| `atum:quern_ore`          | `name`, `input` (um nome de minério), `output`, `rotations`        |
| `atum:spinning_wheel`     | `name`, `input`, `output`, `rotations`                             |
| `atum:spinning_wheel_ore` | `name`, `input` (um nome de minério), `output`, `rotations`        |

As pontes `_ore` recebem um nome do dicionário de minérios como texto de `input`, como `ingotIron`, e dividem a lista da sua ponte simples; os dois tipos são lidos e removidos por `input` e `output`.

### The Aurorian

As pontes do The Aurorian só carregam quando The Aurorian está instalado.

```json
{
  "bridge": "theaurorian:moonlight_forge",
  "add": [
    { "input1": "minecraft:iron_ingot", "input2": "minecraft:coal", "output": "minecraft:diamond" }
  ]
}
```

| Ponte                         | Chaves                       |
| ----------------------------- | ---------------------------- |
| `theaurorian:moonlight_forge` | `input1`, `input2`, `output` |
| `theaurorian:scrapper`        | `input`, `output`            |

Cada um de `input1`, `input2` e `input` é um item ou um nome de minério com `#`, e precisa casar com pelo menos um item. `output` é um item. Todas as chaves são obrigatórias, e nenhuma chave é opcional em nenhuma das duas pontes.

`theaurorian:moonlight_forge` adiciona uma receita para cada par de pilhas casadas por `input1` e `input2`. `theaurorian:scrapper` adiciona uma receita para cada pilha casada por `input`.

### Better With Addons

As pontes do Better With Addons só carregam quando o Better With Addons está instalado. Duas delas também precisam de um módulo do Better With Mods: `betterwithaddons:packing` e `betterwithaddons:spindle` precisam do módulo CondensedOutputs do Better With Mods, e uma ponte cuja classe falta é registrada no log e pulada.

```json
{
  "bridge": "betterwithaddons:sand_net",
  "add": [
    { "outputs": ["minecraft:gold_nugget", "minecraft:flint"], "input": "minecraft:gravel", "sand": 2 }
  ]
}
```

| Ponte                                  | Chaves                                     |
| -------------------------------------- | ------------------------------------------ |
| `betterwithaddons:drying_box`          | `input`, `output`                          |
| `betterwithaddons:soaking_box`         | `input`, `output`                          |
| `betterwithaddons:tatara`              | `input`, `output`                          |
| `betterwithaddons:fire_net`            | `outputs`, `input`, `sand?`                |
| `betterwithaddons:sand_net`            | `outputs`, `input`, `sand?`                |
| `betterwithaddons:water_net`           | `outputs`, `input`, `sand?`                |
| `betterwithaddons:infuser`             | `recipe`, `spirits`                        |
| `betterwithaddons:transmutation`       | `input`, `spirits`, `output`               |
| `betterwithaddons:packing`             | `output`, `jeiOutput?`, `input`            |
| `betterwithaddons:spindle`             | `outputs`, `input`, `consumesSpindle`      |
| `betterwithaddons:lure_tree`           | `stack`, `amount`                          |
| `betterwithaddons:lure_tree_blacklist` | `entity` (um nome de registro de entidade) |
| `betterwithaddons:rotting`             | `match`, `time?`, `baseName?`, `rotted?`   |

`input` é um item, um nome `#ore` ou itens unidos por `|`. `outputs` é uma lista de itens. `spirits`, `sand`, `amount` e `time` são números inteiros, e `consumesSpindle` é true ou false. `recipe` do infuser é uma receita de crafting no formato compartilhado do tipo `crafting`. `output` de `betterwithaddons:packing` é um estado de bloco, um nome de bloco com propriedades opcionais como em `minecraft:stone[variant=granite]`, e `jeiOutput` é um item mostrado no JEI. `betterwithaddons:lure_tree` não tem saída, então um `remove` nomeia a comida como `input`. `betterwithaddons:rotting` recebe `match` como o item que apodrece, `baseName` como um nome para o estágio de apodrecimento e `rotted` como o item em que ele se torna. Omitidos, `time` é o padrão de configuração de 72000, que uma configuração alterada não segue, `baseName` é `food` e `rotted` é `betterwithaddons:rotten_food`. `betterwithaddons:lure_tree_blacklist` adiciona uma entidade à lista negra da árvore isca, e um `remove` nomeia a entidade como `input` pelo nome da sua classe.

### Better With Mods

As pontes do Better With Mods só carregam quando o Better With Mods está instalado.

```json
{
  "bridge": "betterwithmods:cauldron",
  "add": [
    { "input": ["#ingotIron*2", "minecraft:gunpowder"], "output": ["mypack:red_mash"], "heat": 2, "priority": 2 }
  ]
}
```

| Ponte                           | Chaves                                                                                                                                                      |
| ------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `betterwithmods:cauldron`       | `input` (lista de ingredientes contados), `output` (lista de pilhas), `heat?` (número inteiro), `ignoreHeat?` (true ou false), `priority?` (número inteiro) |
| `betterwithmods:crucible`       | `input` (lista de ingredientes contados), `output` (lista de pilhas), `heat?` (número inteiro), `ignoreHeat?` (true ou false), `priority?` (número inteiro) |
| `betterwithmods:heat`           | `input` (ingrediente de bloco), `heat` (número inteiro)                                                                                                     |
| `betterwithmods:hopper`         | `name` (texto), `input` (ingrediente contado), `output?` (lista de pilhas), `inWorldItemOutput?` (lista de pilhas)                                          |
| `betterwithmods:hopper_filters` | `name` (texto), `filter` (ingrediente), `filtered?` (lista de ingredientes)                                                                                 |
| `betterwithmods:kiln`           | `input` (ingrediente de bloco), `output` (lista de pilhas), `heat?` (número inteiro), `ignoreHeat?` (true ou false)                                         |
| `betterwithmods:mill`           | `input` (lista de ingredientes contados), `output` (lista de pilhas), `sound?` (texto), `ticks?` (número inteiro), `priority?` (número inteiro)             |
| `betterwithmods:saw`            | `input` (ingrediente de bloco), `output` (lista de pilhas)                                                                                                  |
| `betterwithmods:turntable`      | `input` (ingrediente de bloco), `output?` (lista de pilhas), `outputBlock?` (estado de bloco), `rotations?` (número inteiro)                                |

Um ingrediente de bloco é um objeto com a chave `ingredient`, `{ "ingredient": "#ore" }` ou `{ "ingredient": "mod:item meta" }`. O kiln, a serra, o turntable e o heat o recebem. Um nome de minério em um ingrediente de bloco é lido para as suas pilhas quando a ponte é montada.

Um ingrediente contado é `#ore*N` ou `mod:item meta*N`. A quantidade depois de `*` é 1 quando omitida. O cauldron, o crucible, o mill e o hopper o recebem.

`heat` vale 1 por padrão, `ignoreHeat` false e `priority` 1 no cauldron e no crucible. O `heat` e o `ignoreHeat` do kiln têm o mesmo padrão. No mill, `ticks` e `priority` valem 1, e `sound` só é aplicado quando é dado. O `outputBlock` do turntable vale `minecraft:air` e `rotations` 1. O `output` do turntable, e o `output` e o `inWorldItemOutput` do hopper, valem uma lista vazia, e o mesmo vale para a lista `filtered` de um filtro de hopper. O `name` de um filtro de hopper não tem padrão e continua obrigatório.

Uma entrada de `remove` recebe `input`, `output` ou `all`, como nas outras pontes. O heat e o filtro de hopper recebem só `input` e `all`. No hopper, `input` casa com as entradas e `output` casa com a inserção e as saídas no mundo. No filtro de hopper, `input` casa com o nome, o filtro ou os itens filtrados. Remover do kiln, da serra ou do turntable também limpa o cache de receitas daquela máquina.

A bigorna do Better With Mods (`betterwithmods:anvil`) está documentada em Mesas de criação.

### The Betweenlands

As pontes do The Betweenlands só carregam quando o The Betweenlands está instalado. Os ids delas usam o id de mod `thebetweenlands`.

```json
{
  "bridge": "thebetweenlands:purifier",
  "add": [
    { "output": "minecraft:iron_ingot", "input": "minecraft:iron_ore" }
  ]
}
```

| Ponte                                   | Chaves                                                                                          |
| --------------------------------------- | ----------------------------------------------------------------------------------------------- |
| `thebetweenlands:animator`              | `input`, `fuel`, `life`, `result?`, `lootTable?`, `entity?`, `render?`                          |
| `thebetweenlands:compost`               | `amount`, `time`, `input`                                                                       |
| `thebetweenlands:crab_pot_bubbler`      | `output`, `input`                                                                               |
| `thebetweenlands:crab_pot_silt`         | `output`, `input`                                                                               |
| `thebetweenlands:druid_altar`           | `input1`, `input2`, `input3`, `input4`, `output`                                                |
| `thebetweenlands:pestle_mortar`         | `output`, `input`                                                                               |
| `thebetweenlands:purifier`              | `output`, `input`                                                                               |
| `thebetweenlands:smoking_rack`          | `output`, `time?`, `input`                                                                      |
| `thebetweenlands:steeping_pot`          | `output`, `fluid`, `input`, uma lista de itens                                                  |
| `thebetweenlands:steeping_pot_fluid`    | `fluidOutput`, `fluid`, `input` (uma lista de itens), `meta?` (um número inteiro, 0 por padrão) |
| `thebetweenlands:steeping_pot_accepted` | `stack` (um item que o pote aceita)                                                             |

Todos os itens são escritos como `stack`; `fluid` é um fluido com uma quantidade opcional. `amount`, `fuel`, `life` e `time` são números inteiros. A ponte de defumação tem `time` opcional, 1 por padrão, e o animator aceita um entre `result`, `lootTable` ou `entity`. O animator é removido por `input` ou `result`, ou por `output` como `#<id da lootTable>` para a sua tabela de loot, ou como `#<id de registro da entidade>`, como `#minecraft:zombie`, para a sua entidade. A ponte de compost é removida só por `input`, e as outras por `input` ou `output`.

A ponte `thebetweenlands:steeping_pot` vaza os itens que aceita no reload. `thebetweenlands:steeping_pot_accepted` e `thebetweenlands:steeping_pot_fluid` substituem essa parte: a primeira adiciona os itens aceitos, um `stack` por entrada, e a segunda adiciona a receita de fluido. Uma entrada de `remove` de `steeping_pot_accepted` casa por `stack`, e `all` no nível do arquivo limpa todos os itens aceitos.

### Quarry Plus

`quarryplus:workbench` só carrega quando o Quarry Plus está instalado e usa o adaptador `quarryplus_native`.

```json
{
  "bridge": "quarryplus:workbench",
  "add": [
    { "name": "mypack:iron_block_craft", "output": "minecraft:iron_block", "energy": 4000, "inputs": ["minecraft:iron_ingot 0*9"] }
  ]
}
```

`name` é o nome da receita; sem um `:` ela vai para o namespace `rdpl`. `output` é um item e `energy` um número acima de 0. `inputs` é uma lista de um ou mais itens ou nomes `#ore`, um espaço cada. Um item leva a sua quantidade como `minecraft:iron_ingot 0*9`, um nome de minério como `#ingotIron*9`; a quantidade é 1 quando omitida. Um `remove` por `input` ou `output` funciona.

### Astral Sorcery

As pontes do Astral Sorcery só carregam quando o Astral Sorcery está instalado. A maioria é de pontes comuns que declaram as suas chaves no arquivo da ponte. O altar, as constelações, o efeito do mapa de constelações, a árvore de perks, as quatro pontes de chance de minério e a ponte de pesquisa passam pelo adaptador `astralsorcery_native`, então os seus arquivos de ponte nomeiam uma `machine` no lugar de `class`, `add` e `list`. Estes são os limites conhecidos:

- Toda mudança do Astral também precisa estar no pacote do cliente: o diário, o JEI e os ids de receita vêm do registro do próprio cliente, e nenhum pacote sincroniza isso.
- Mudanças de infusão reatribuem os ids de receita salvos nos altares de infusão colocados.
- A infusão não pode definir "consumir múltiplos".
- A transmutação de luz aceita em `constellation`, também na ponte de bloco, apenas constelações maiores.
- Adições ao altar não podem definir um tempo de crafting, e as mudanças no altar não são passadas ao JEI.
- Alterações de pesquisa só funcionam no cliente; um servidor dedicado registra uma linha e as pula.
- `/rdpl reload` em um servidor dedicado não chega aos clientes. Depois de uma mudança de constelação ou de árvore de perks, reinicie o servidor e os clientes.

```json
{
  "bridge": "astralsorcery:infusion",
  "remove": [
    { "output": "minecraft:emerald" }
  ],
  "add": [
    { "output": "mypack:star_crystal", "input": "minecraft:quartz", "consumptionChance": 0.5 }
  ]
}
```

| Ponte                                       | Máquina                                           | Chaves da entrada                                                                                                                                                                                                                                                             |
| ------------------------------------------- | ------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `astralsorcery:altar`                       | Altar de starlight (adaptador)                    | `tier`, um de `discovery`, `attunement`, `constellation` ou `trait`; `id`; `output`; `rows`; `key`; `outer`, opcional; `starlight`, opcional, 1 por padrão e limitado ao máximo do tier; `constellation`, opcional; `attunement_slots`, `constellation_slots` e `trait_slots` |
| `astralsorcery:chalice_interaction`         | Interação de líquidos do cálice                   | `probability`, opcional, um número inteiro, 1 por padrão; `fluid1` e `fluid2`, nomes de fluido; `action`, um objeto com `chance1` e `chance2`, ambos opcionais, 1.0 por padrão, e `result`                                                                                    |
| `astralsorcery:fountain`                    | Fonte                                             | `fluid`, um nome de fluido; `rarity`, um número inteiro; `guaranteedAmount`, um número inteiro; `additionalRandomAmount`, um número inteiro                                                                                                                                   |
| `astralsorcery:grindstone`                  | Rebolo                                            | `recipe`, um objeto com `input`, um item, ou `inputOre`, um objeto com `ore`, um nome do dicionário de minérios; `output`, um item; `chance`, um número inteiro; `doubleChance`, um número                                                                                    |
| `astralsorcery:infusion`                    | Infusão de starlight                              | `output`, um item; `input`, um item; `consumptionChance`, opcional, um número, 0.05 por padrão; `chalices`, opcional, `true` ou `false`, `true` por padrão                                                                                                                    |
| `astralsorcery:infusion_low`                | Infusão de baixo consumo                          | `output`, um item; `input`, um item; `consumptionChance`, opcional, um número, 0.05 por padrão; `chalices`, opcional, `true` ou `false`, `true` por padrão                                                                                                                    |
| `astralsorcery:light_transmutation`         | Transmutação de luz                               | `transmutation`, um objeto com `input`, um estado de bloco; `output`, um estado de bloco; `cost`, um número; `constellation`, opcional, o nome de uma constelação maior                                                                                                       |
| `astralsorcery:light_transmutation_block`   | Transmutação de luz, entrada de bloco             | `input`, um bloco; `output`, um estado de bloco; `inputDisplay`, uma pilha; `outputDisplay?`, uma pilha, `empty` por padrão; `cost`, um número; `constellation?`, o nome de uma constelação maior                                                                             |
| `astralsorcery:lightwell`                   | Poço de luz                                       | `catalyst`, um item; `fluid`, um nome de fluido; `productionMultiplier` e `shatterMultiplier`, números; `color`, um objeto com `rgb`                                                                                                                                          |
| `astralsorcery:lightwell_nocolor`           | Poço de luz sem cor                               | As chaves de `astralsorcery:lightwell`, sem `color`                                                                                                                                                                                                                           |
| `astralsorcery:constellation_map_effect`    | Efeito do mapa de constelações (adaptador)        | `constellation`; `enchantments`, uma lista de `enchantment`, `min`, `max` e `ignoreCompatibility` opcional; `potions`, uma lista de `potion`, `min` e `max`                                                                                                                   |
| `astralsorcery:aevitas_ore_perk`            | Perk de minério de Aevitas (adaptador)            | `ore`; `weight`, um número inteiro                                                                                                                                                                                                                                            |
| `astralsorcery:mineralis_ritual`            | Ritual de Mineralis (adaptador)                   | `ore`; `weight`, um número inteiro                                                                                                                                                                                                                                            |
| `astralsorcery:treasure_shrine`             | Santuário do tesouro (adaptador)                  | `ore`; `weight`, um número inteiro                                                                                                                                                                                                                                            |
| `astralsorcery:perk_void_trash_replacement` | Perk de substituição do lixo do vazio (adaptador) | `ore`; `weight`, um número inteiro                                                                                                                                                                                                                                            |
| `astralsorcery:research`                    | Nós de pesquisa (adaptador)                       | veja Pesquisa do Astral Sorcery                                                                                                                                                                                                                                               |
| `astralsorcery:constellation`               | Constelações e itens de assinatura (adaptador)    | veja Constelações do Astral Sorcery                                                                                                                                                                                                                                           |
| `astralsorcery:perk_tree`                   | Árvore de perks (adaptador)                       | veja Árvore de perks do Astral Sorcery                                                                                                                                                                                                                                        |
| `astralsorcery:stage_level_cap`             | Limite de nível por estágio de jogo               | `stage`, um nome de estágio de jogo; `levelCap`, um número inteiro de 1 a 100                                                                                                                                                                                                 |
| `astralsorcery:stage_constellation`         | Descoberta de constelação por estágio de jogo     | `stage`, um nome de estágio de jogo; `constellation`, o nome completo da constelação, por exemplo `astralsorcery.constellation.discidia`                                                                                                                                      |

`astralsorcery:light_transmutation_block` é a transmutação de luz para uma entrada de bloco. `inputDisplay` é obrigatório, já que o mod falha com uma entrada de bloco e um display vazio. `astralsorcery:lightwell_nocolor` recebe as chaves do poço de luz sem `color` e não registra cor, como o GroovyScript faz. Como em `astralsorcery:light_transmutation`, `constellation` aceita só constelações maiores.

O rebolo aceita `input` ou `inputOre` no seu `recipe`; com `inputOre`, cada item desse dicionário de minérios é moído. `astralsorcery:stage_level_cap` e `astralsorcery:stage_constellation` precisam do Astral Sorcery, do CraftTweaker e do Game Stages juntos, já que o mod só os lê assim. Um limite de nível restringe o nível de perk do jogador enquanto ele tem o estágio. Uma constelação com pelo menos um estágio listado só pode ser descoberta por um jogador que tenha um dos seus estágios, e uma sem nenhum fica aberta a todos.

### Constelações do Astral Sorcery

`astralsorcery:constellation` adiciona e remove constelações inteiras e os seus itens de assinatura, os itens que entram no papel de constelação e na capa.

```json
{
  "bridge": "astralsorcery:constellation",
  "remove": [
    { "input": "astralsorcery.constellation.bootes" },
    { "input": "astralsorcery.constellation.discidia.signature" }
  ],
  "add": [
    {
      "type": "major",
      "name": "square",
      "color": "0xE01903",
      "connections": [[12, 2, 2, 2], [12, 12, 12, 2], [2, 12, 12, 12], [2, 2, 2, 12]],
      "signature": ["minecraft:diamond", "#gemEmerald"]
    },
    {
      "type": "minor",
      "name": "slow",
      "connections": [[10, 5, 5, 5], [5, 10, 5, 5]],
      "phases": ["FULL", "NEW"]
    },
    { "constellation": "astralsorcery.constellation.discidia", "signature": ["minecraft:gold_ingot"] }
  ]
}
```

Uma entrada de adição com `type` cria uma constelação. Uma entrada de adição com `constellation` dá itens de assinatura a uma que já existe.

| Chave           | Valor                                                                                                                                         |
| --------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`          | `major`, `weak` ou `minor`                                                                                                                    |
| `name`          | Letras minúsculas, dígitos e sublinhados. O nome completo vira `astralsorcery.constellation.<name>`                                           |
| `connections`   | As linhas, cada uma `[x1, y1, x2, y2]` com números inteiros de 0 a 29. Cada ponta é uma estrela, e uma linha liga duas estrelas diferentes    |
| `stars`         | Opcional. Mais estrelas, cada uma `[x, y]` de 0 a 29                                                                                          |
| `color`         | Opcional. Um número inteiro, ou texto como `0xE01903` ou `#E01903`                                                                            |
| `phases`        | Somente `minor`, e obrigatório ali. Uma lista de `FULL`, `WANING3_4`, `WANING1_2`, `WANING1_4`, `NEW`, `WAXING1_4`, `WAXING1_2` e `WAXING3_4` |
| `signature`     | Uma lista de itens: `modid:item`, `modid:item:meta`, `#oreName` ou `~fluid`. Opcional em uma constelação nova                                 |
| `constellation` | O nome completo da constelação que recebe os itens de assinatura                                                                              |

Em `remove`, o `input` é um nome completo de constelação, um nome completo com `.signature` depois, que remove todos os seus itens de assinatura, ou um item, que remove os itens de assinatura que o aceitam.

Dê a uma constelação nova estas chaves de lang: `astralsorcery.constellation.<name>` para o seu nome e `astralsorcery.constellation.<name>.info` para a sua linha de tema. O diário também mostra `.effect`, `.enchantments`, `.capeeffect`, `.ritual` e `.trait` depois do mesmo nome quando existirem.

Estes são os limites:

- Uma constelação nova `weak` ou `major` pode ser descoberta e sintonizada, mas não tem ritual, efeito de capa nem perk raiz. Um pedestal de ritual com o seu cristal não faz nada.
- Adicionar ou remover uma constelação muda em quais noites cada constelação aparece, também em mundos existentes.
- Remover uma constelação dessintoniza, para sempre, os jogadores sintonizados a ela. Os seus cristais coletores somem sem devolver nada, e os papéis dela viram outra constelação. O que os jogadores descobriram é mantido e volta se a constelação for adicionada de novo.
- Nunca adicione de volta um nome removido com o outro tipo, `minor` no lugar de `weak` ou `major`, ou o contrário: os cristais dele derrubam o jogo.
- Nunca remova todas as constelações `weak` e `major`: o aprimoramento de cristal precisa de pelo menos uma.
- Uma mudança de assinatura reescreve as receitas do papel de constelação e da capa, e o diário. As outras receitas de altar mantêm os seus itens.
- Depois de um reload, um mundo com `doDaylightCycle` desligado não tem constelação no céu até a regra ser ligada de novo.

### Árvore de perks do Astral Sorcery

`astralsorcery:perk_tree` remove perks, e as suas entradas de adição fazem cada uma uma operação, nomeada por `op`.

```json
{
  "bridge": "astralsorcery:perk_tree",
  "remove": [
    { "input": "astralsorcery.mec_inc_ms_2" }
  ],
  "add": [
    { "op": "disable", "perk": "astralsorcery:key_reach" },
    { "op": "modify", "perk": "astralsorcery:med_inc_ms", "multiplier": 2.0 },
    { "op": "move", "perk": "astralsorcery:magnet_ats_reach", "x": 30, "y": 30 },
    { "op": "connect", "perk": "astralsorcery:med_inc_ms", "to": "astralsorcery:magnet_ats_reach" },
    { "op": "disconnect", "perk": "astralsorcery:med_inc_ms", "to": "astralsorcery:not_vic_dodge_ms" },
    {
      "op": "add",
      "perk": "mypack:swift",
      "x": 40,
      "y": 12,
      "connect": ["astralsorcery:med_inc_ms"],
      "modifiers": [{ "type": "astralsorcery.movespeed", "mode": "added_multiply", "value": 0.1 }]
    },
    { "op": "levels", "cap": 5, "xp": [200, 250, 300, 350, 400] }
  ]
}
```

| `op`                      | Chaves                                                                                                                                                                                                                                                              |
| ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disable`                 | `perk`. O perk continua na árvore e os seus bônus de atributo param                                                                                                                                                                                                 |
| `modify`                  | `perk`; `multiplier`, de 0.001 a 1000, multiplica o que o perk dá                                                                                                                                                                                                   |
| `move`                    | `perk`; `x` e `y`, números inteiros de -1000 a 1000, um ponto que nenhum outro perk ocupa                                                                                                                                                                           |
| `connect` ou `disconnect` | `perk` e `to`, os dois perks                                                                                                                                                                                                                                        |
| `add`                     | `perk`, o novo id com o seu namespace; `x` e `y`; `connect`, uma lista de pelo menos um perk; `modifiers`, uma lista de `type`, um atributo como `astralsorcery.movespeed`; `mode`, um de `addition`, `added_multiply` ou `stacking_multiply`; e `value`, um número |
| `levels`                  | `cap`, o maior nível do perk, de 1 a 100; `xp`, a experiência que cada nível custa, um número inteiro por nível. Qualquer um dos dois pode ficar de fora                                                                                                            |

Em `remove`, escreva o id do perk com um ponto no lugar dos dois-pontos, `astralsorcery.mec_inc_ms_2`, já que texto com dois-pontos é lido como item. Um `output` de `base`, `root`, `major`, `key`, `epiphany` ou `focus` remove todos os perks desse tipo.

Dê a um perk novo as chaves de lang `perk.<namespace>.<path>.name` e `perk.<namespace>.<path>.desc`.

Estes são os limites:

- `disable` não para o efeito especial de um perk-chave ou de um perk raiz. Remova o perk para parar esse efeito também.
- Um perk removido sai do progresso do jogador quando o servidor ou o mundo inicia de novo, e o seu ponto volta. Ele não é devolvido se o perk voltar. Os pontos livres de um perk epifania removido são mantidos.
- Jogadores sintonizados a uma constelação cujo perk raiz foi removido não têm ponto de partida na árvore.
- Um limite de nível menor não tira perks, mas um jogador acima dele não pode gastar pontos até os pontos voltarem a ficar acima de zero.
- Depois de um reload, os jogadores no mundo precisam se reconectar para ver a mudança. No single player, reconecte antes de desbloquear outro perk. Um jogador que já tem um perk criado por `add` mantém os valores antigos até o servidor ou o mundo reiniciar.

### Pesquisa do Astral Sorcery

`astralsorcery:research` remove, adiciona, move e liga os nós do diário. Em `remove`, o `input` é o nome de um nó.

```json
{
  "bridge": "astralsorcery:research",
  "remove": [
    { "input": "CPAPER" }
  ],
  "add": [
    {
      "name": "MY_NODE",
      "tab": "discovery",
      "x": 3,
      "z": 4,
      "icon": "minecraft:pumpkin",
      "pages": [
        { "type": "text", "key": "mypack.journal.my_node.1" },
        { "type": "empty" },
        { "type": "discovery", "output": "astralsorcery:blockaltar 1" }
      ],
      "connections": ["ALTAR1"]
    },
    { "op": "move", "name": "SOOTYMARBLE", "x": 5, "z": 4 },
    { "op": "connect", "from": "MY_NODE", "to": "SOOTYMARBLE" },
    { "op": "disconnect", "from": "SHRINES", "to": "WAND" }
  ]
}
```

| `op`                      | Chaves                                                                                                                                                                                                                                                                                     |
| ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `node`, ou sem `op`       | `name`, novo e único; `tab`, um de `discovery`, `exploration`, `attunement`, `constellation`, `radiance` ou `brilliance`; `x` e `z`, números inteiros de -100 a 100, um lugar que nenhum outro nó ocupa; `icon`, um item, ou `texture`; `pages`; `connections`, opcional, uma lista de nós |
| `move`                    | `name`, `x` e `z`                                                                                                                                                                                                                                                                          |
| `connect` ou `disconnect` | `from` e `to`, os dois nós                                                                                                                                                                                                                                                                 |

Uma `texture` é um objeto com `location`, um de `items`, `blocks`, `gui`, `misc`, `models`, `effect` ou `environment`, e `name`, um arquivo em `assets/astralsorcery/textures/<location>/` sem `.png`. `rows` e `columns`, dados juntos, leem o arquivo como uma folha de sprites.

| `type` da página                                      | Mostra                                                                   |
| ----------------------------------------------------- | ------------------------------------------------------------------------ |
| `text`                                                | O texto da chave de lang em `key`. `<NL>` no texto inicia uma nova linha |
| `empty`                                               | Nada                                                                     |
| `discovery`, `attunement`, `constellation` ou `trait` | A receita de altar daquele nível que faz `output`, um item               |

O título de um nó novo é a chave de lang `research.<NAME>.name`. Para substituir um nó, remova-o e adicione um com o mesmo nome no mesmo arquivo. Depois de um reload, abra a aba de novo para ver a mudança.

### Bewitchment

As pontes do Bewitchment só carregam quando o Bewitchment está instalado. O forno dele recebe um stack como entrada, não um nome de minério.

```json
{
  "bridge": "bewitchment:oven",
  "add": [
    { "name": "mypack:bone_oven", "input": "minecraft:bone", "output": "minecraft:stick", "byproduct": "minecraft:flint", "chance": 0.5, "requiresJar": false }
  ]
}
```

| Ponte                        | Chaves                                                                                                                                                                                                                                                              |
| ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bewitchment:altar_upgrade`  | `type`, `state` ou `item`, `gain?`, `multiplier?`                                                                                                                                                                                                                   |
| `bewitchment:athame_loot`    | `entity` (um predicado de entidade), `loot` (uma lista de stacks)                                                                                                                                                                                                   |
| `bewitchment:brew`           | `name`, `input` (um ingrediente), `output?` (um stack), `effect` (um objeto: `potion`, `duration`, `amplifier`), `outputCheck?` (um ingrediente, que precisa de `output`)                                                                                           |
| `bewitchment:cauldron`       | `name`, `input` (uma lista de ingredientes), `output` (uma lista de stacks)                                                                                                                                                                                         |
| `bewitchment:curse`          | (só remoção)                                                                                                                                                                                                                                                        |
| `bewitchment:distillery`     | `name`, `input` (uma lista de ingredientes), `output` (uma lista de stacks)                                                                                                                                                                                         |
| `bewitchment:fortune`        | (só remoção)                                                                                                                                                                                                                                                        |
| `bewitchment:frostfire`      | `name`, `input` (um ingrediente), `output` (um stack)                                                                                                                                                                                                               |
| `bewitchment:incense`        | `name`, `input` (uma lista de ingredientes), `effects` (uma lista de poções), `time` (um número inteiro acima de 0)                                                                                                                                                 |
| `bewitchment:oven`           | `name`, `input` (um stack), `output` (um stack), `byproduct?` (um stack, `empty` por padrão), `chance?` (um número), `requiresJar?` (true ou false, false por padrão)                                                                                               |
| `bewitchment:pet`            | `entity` (um nome de registro de entidade)                                                                                                                                                                                                                          |
| `bewitchment:ritual`         | `name`, `input` (uma lista de ingredientes), `sacrifice?` (um predicado de entidade), `output` (uma lista de stacks), `remote?` (true ou false), `time`, `startingPower`, `runningPower`, `small` (números inteiros acima de 0), `medium`, `big` (números inteiros) |
| `bewitchment:sigil`          | `name`, `input` (uma lista de ingredientes), `output` (um stack)                                                                                                                                                                                                    |
| `bewitchment:spinning_wheel` | `name`, `input` (uma lista de ingredientes), `output` (uma lista de stacks)                                                                                                                                                                                         |

A ponte `altar_upgrade` é uma ponte de adaptador. `type` é `cup`, `pentacle`, `sword` ou `wand`, e cada entrada recebe exatamente um de `state`, um estado de bloco, ou `item`, um item ou nome de minério. `gain` é um número inteiro e `multiplier` um número qualquer, com decimais e negativos incluídos; os dois valem 0 quando omitidos. Um `remove` por `output` nomeia o tipo de melhoria, como `cup`, e tira toda melhoria desse tipo. `curse` e `fortune` só removem o que a lista já tem.

Um brew é removido por `input`, que também casa com o nome de registro da sua poção, como `minecraft:strength`. Um incenso é removido por `input` como `#potion:<nome da poção>`, como `#potion:minecraft:haste`. Um ritual sem saída é escrito com `"output": []`, uma lista vazia.

### Blood Arsenal

As pontes do Blood Arsenal só carregam quando o Blood Arsenal está instalado.

```json
{
  "bridge": "bloodarsenal:sanguine_infusion",
  "add": [
    { "output": "mypack:ruby_dust", "cost": 500, "infuse": "minecraft:redstone", "inputs": [{ "left": "minecraft:gold_ingot", "right": 2 }] }
  ]
}
```

| Ponte                             | Chaves                                                                                                                                                |
| --------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bloodarsenal:sanguine_blacklist` | `class` (um nome de classe)                                                                                                                           |
| `bloodarsenal:sanguine_infusion`  | `output` (um stack), `cost?` (um número inteiro, 0 por padrão), `infuse` (um stack), `inputs` (uma lista de pares)                                    |
| `bloodarsenal:sanguine_modifier`  | `cost?` (um número inteiro, 0 por padrão), `modifier` (um texto), `levelMultiplier?` (um número inteiro, 0 por padrão), `inputs` (uma lista de pares) |

Cada par em `inputs` é um objeto com `left`, um ingrediente, e `right`, um número inteiro. `left` também pode ser um nome de minério com `#`, itens unidos por `|` (o primeiro conta), ou `filter:<item, a|b ou #ore>`, que recebe `right` 0. A `class` do bloqueio é um nome de classe completo, procurado pelo nome.

### Blood Magic

As pontes do Blood Magic só carregam quando o Blood Magic está instalado.

```json
{
  "bridge": "bloodmagic:blood_altar",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "mypack:blood_gold", "minimumTier": 1, "syphon": 500, "consumeRate": 10, "drainRate": 5 }
  ]
}
```

| Ponte                               | Chaves                                                                                                                                                                                                                           |
| ----------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bloodmagic:alchemy_array`          | `input` (um ingrediente), `catalyst` (um ingrediente), `output` (um stack), `texture?` (um texto)                                                                                                                                |
| `bloodmagic:alchemy_array_catalyst` | (só remoção)                                                                                                                                                                                                                     |
| `bloodmagic:alchemy_table`          | `inputs` (uma lista de ingredientes), `output` (um stack), `syphon?`, `ticks`, `minimumTier?` (números inteiros; syphon e minimumTier valem 0 por padrão)                                                                        |
| `bloodmagic:blood_altar`            | `input` (um ingrediente), `output` (um stack), `minimumTier?`, `syphon?`, `consumeRate?`, `drainRate?` (números inteiros, 0 por padrão)                                                                                          |
| `bloodmagic:meteor`                 | `catalyst` (um stack), `components` (uma lista de objetos), `explosionStrength?` (um número, 0 por padrão), `radius` (um número inteiro), `cost?` (um número inteiro, definido depois que o meteoro é feito, 1000000 por padrão) |
| `bloodmagic:sacrificial`            | `entity` (um texto), `value` (um número inteiro)                                                                                                                                                                                 |
| `bloodmagic:tartaric_forge`         | `inputs` (uma lista de ingredientes), `output` (um stack), `minimumSouls?`, `soulDrain?` (números, 0 por padrão)                                                                                                                 |
| `bloodmagic:tranquility_block`      | `block` (um bloco), `tranquility` (um objeto: `type`, um nome de tipo de tranquilidade, e `value`, um número)                                                                                                                    |
| `bloodmagic:tranquility`            | `state` (um estado de bloco), `type` (um texto), `value` (um número)                                                                                                                                                             |

Cada entrada de `components` em um meteoro é um objeto com `weight`, um número inteiro, e `oreName`, um nome do dicionário de minérios. O `cost` do meteoro não faz parte do construtor dele; a RDPL o define no meteoro depois que ele é construído. A chave `entity` de `sacrificial` é o nome da entidade sem o namespace. Um remove de sacrificial por input recebe a entidade como `#minecraft:villager`; um nome simples não casa mais. `alchemy_array` remove só por input, `alchemy_array_catalyst` remove pelo seu catalyst, e `tranquility_block` adiciona o valor para todo estado do bloco.

`bloodmagic:alchemy_array_catalyst` não tem entradas de adição. Uma entrada de `remove` casa o catalyst por `input`. `bloodmagic:tranquility_block` define o valor de tranquilidade de todo estado de `block`.

### Botania Tweaks

As pontes do Botania Tweaks só carregam quando o Botania Tweaks está instalado. Os construtores de aglomeração e as páginas de aglomeração passam pelo adaptador `botania_native`, então os seus arquivos de ponte nomeiam uma `machine`.

```json
{
  "bridge": "botaniatweaks:agglomeration",
  "add": [
    { "inputs": ["minecraft:diamond", "#gemEmerald"], "output": "mypack:agglomerated_gem", "mana": 5000, "colorStart": 0, "colorEnd": 16777215, "center": "minecraft:diamond_block", "edge": "minecraft:emerald_block", "corner": "minecraft:lapis_block" }
  ]
}
```

```json
{
  "bridge": "botaniatweaks:agglomeration_multiblock",
  "add": [
    { "inputs": ["minecraft:flint"], "output": "minecraft:diamond", "mana": 4242, "checker": { "five": "minecraft:stone", "four": "minecraft:cobblestone" }, "allReplacement": "minecraft:air" }
  ]
}
```

```json
{
  "bridge": "botaniatweaks:agglomeration_page",
  "add": [
    { "entry": "botania.entry.terrasteel", "name": "mypack.page", "inputs": ["minecraft:flint"], "output": "minecraft:prismarine_shard" }
  ]
}
```

| Ponte                                    | Chaves                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ---------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `botaniatweaks:agglomeration`            | `inputs` (uma lista de ingredientes), `output` (um stack), `mana?`, `colorStart?`, `colorEnd?` (números inteiros; mana 500000 por padrão e pelo menos 1, as cores 0), `center`, `edge`, `corner` (estados de bloco), `centerReplacement?`, `edgeReplacement?`, `cornerReplacement?` (estados de bloco)                                                                                                                                                                                                                                                                                                                                       |
| `botaniatweaks:agglomeration_multiblock` | `inputs` (itens ou nomes de minério com `#`), `output` (um item), `mana?`, `colorStart?`, `colorEnd?` (mana 500000 e pelo menos 1, cores 255 e 65280 por padrão); o multibloco como `center`, `edge`, `corner`, ou `all`, ou `checker` (um objeto com `five` para o centro e os cantos e `four` para as bordas), uma das três formas, omitido para livingrock no centro, bloco de lápis-lazúli nas bordas e livingrock nos cantos; a substituição como `centerReplacement`, `edgeReplacement`, `cornerReplacement` (qualquer um omitido), ou `allReplacement`, ou `checkerReplacement`. Um bloco é `<mod>:<bloco>` com um `:<meta>` opcional |
| `botaniatweaks:agglomeration_page`       | `entry`, o nome da entrada do Lexicon; `name`; `index?` (padrão depois da última página); e as mesmas chaves de receita de `botaniatweaks:agglomeration_multiblock`                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |

As três chaves `Replacement` são estados de bloco que ficam de fora por padrão. Uma remoção por input aceita `#center:<bloco>`, `#edge:<bloco>` ou `#corner:<bloco>`, cada um com um `:<meta>` opcional. `inputs` aceita itens ou nomes de minério, como o tipo `ingredient` faz. Uma remoção em `botaniatweaks:agglomeration` também aceita `#mana:<quantidade>`, `#centerReplacement:<bloco>`, `#edgeReplacement:<bloco>` e `#cornerReplacement:<bloco>`, e com `"exact": true` casa a receita inteira, como a remoção do CraftTweaker faz, que ignora as cores. Para consumir um bloco ao fim da receita (`consumeCenter` do CraftTweaker), dê à substituição `minecraft:air`. As pontes `agglomeration_multiblock` e `agglomeration_page` removem pelo item de entrada e de saída; uma remoção na ponte de páginas aceita `#<nome da entrada>` ou o nome da página, e também tira o mapeamento do item no Lexicon.

### Botanic Additions

As pontes do Botanic Additions só carregam quando o Botanic Additions está instalado.

```json
{
  "bridge": "botanicadds:gaia_plate",
  "add": [
    { "output": "minecraft:diamond", "mana": 10000, "inputs": ["minecraft:emerald", "#gemLapis"] }
  ]
}
```

| Ponte                    | Chaves                                                                                                          |
| ------------------------ | --------------------------------------------------------------------------------------------------------------- |
| `botanicadds:gaia_plate` | `output` (um stack), `mana?` (um número inteiro acima de 0, 1 por padrão), `inputs` (uma lista de ingredientes) |

A lista `inputs` aceita itens ou nomes de minério, como o tipo `ingredient` faz.

### Calculator

As pontes do Calculator só carregam quando o Calculator está instalado. Cada máquina recebe as chaves do próprio tipo, e cada ponte nomeia a sua máquina pelo adaptador.

```json
{
  "bridge": "calculator:calculator",
  "add": [
    { "inputs": ["minecraft:iron_ingot", "minecraft:redstone"], "outputs": ["mypack:iron_alloy"] }
  ]
}
```

| Ponte                              | Chaves                                                                                 |
| ---------------------------------- | -------------------------------------------------------------------------------------- |
| `calculator:algorithm_separator`   | `inputs` (1 item ou nome de minério), `outputs` (2 itens)                              |
| `calculator:analysing_chamber`     | `slot`, `location` (números inteiros), `output` (um stack)                             |
| `calculator:atomic_calculator`     | `inputs` (3 itens ou nomes de minério), `outputs` (1 item)                             |
| `calculator:calculator`            | `inputs` (2 itens ou nomes de minério), `outputs` (1 item)                             |
| `calculator:conductor_mast`        | `input` (um item ou nome de minério), `value` (um número inteiro), `output` (um stack) |
| `calculator:extraction_chamber`    | `input` (um item ou nome de minério), `output` (um stack), `damaged?` (true ou false)  |
| `calculator:fabrication_chamber`   | `inputs` (uma lista de placas de circuito), `output` (um stack)                        |
| `calculator:flawless_calculator`   | `inputs` (4 itens ou nomes de minério), `outputs` (1 item)                             |
| `calculator:glowstone_extractor`   | `input` (um item ou nome de minério), `value` (um número inteiro)                      |
| `calculator:health_processor`      | `input` (um item ou nome de minério), `value` (um número inteiro)                      |
| `calculator:precision_chamber`     | `inputs` (1 item ou nome de minério), `outputs` (2 itens)                              |
| `calculator:processing_chamber`    | `inputs` (1 item ou nome de minério), `outputs` (1 item)                               |
| `calculator:reassembly_chamber`    | `inputs` (1 item ou nome de minério), `outputs` (1 item)                               |
| `calculator:redstone_extractor`    | `input` (um item ou nome de minério), `value` (um número inteiro)                      |
| `calculator:restoration_chamber`   | `inputs` (1 item ou nome de minério), `outputs` (1 item)                               |
| `calculator:scientific_calculator` | `inputs` (2 itens ou nomes de minério), `outputs` (1 item)                             |
| `calculator:starch_extractor`      | `input` (um item ou nome de minério), `value` (um número inteiro)                      |
| `calculator:stone_separator`       | `inputs` (1 item ou nome de minério), `outputs` (2 itens)                              |

As listas `inputs` e `outputs` são escritas como texto: um nome de item, ou um nome de minério com um `#` na frente para uma entrada. Uma entrada de item pode terminar com SNBT, como em `calculator:circuitboard:8 {Stable:0,Analysed:1}`. `damaged` na câmara de extração é uma flag, e os outros números inteiros são lidos como estão escritos.

### Compact Machines

A ponte do Compact Machines só carrega quando o Compact Machines está instalado. Ela acrescenta às receitas de miniaturização.

```json
{
  "bridge": "compactmachines3:miniaturization",
  "add": [
    { "name": "mypack:stone_cell", "input": "minecraft:stone", "output": "mypack:miniature_stone", "shape": [["XX", "X "]], "keys": { "X": { "state": "minecraft:stone" } } }
  ]
}
```

| Ponte                              | Chaves                                                                                                                                                                                          |
| ---------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `compactmachines3:miniaturization` | `name?`, `input` (um item), `output` (um item), `symmetrical?` (uma flag), `ticks?` (um número inteiro, 100 por padrão), `shape` (uma lista de camadas), `keys` (um objeto de objetos de chave) |

Cada camada de `shape` é uma lista de linhas de texto, e cada caractere de uma linha é uma posição. Um espaço ou `_` é ar. Cada letra em `keys` é um objeto com `state`, um bloco como `modid:name` ou `modid:name:meta`, e os opcionais `ignoreMeta`, `nbt` (NBT escrito como texto) e `reference` (um item). Uma receita sem nome recebe `rdpl:autogenerated_<n>`, o primeiro número livre. O nome precisa ser único entre as receitas de miniaturização.

### Cyclic

As pontes do Cyclic só carregam quando o Cyclic está instalado.

```json
{
  "bridge": "cyclic:packager",
  "add": [
    { "output": "mypack:packed_coal", "inputs": ["minecraft:coal", "minecraft:coal"] }
  ]
}
```

| Ponte               | Chaves                                                                                                                            |
| ------------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `cyclic:dehydrator` | `input` (um stack), `output` (um stack), `time?` (um número inteiro, 10 por padrão), `water?` (um número inteiro, 100 por padrão) |
| `cyclic:hydrator`   | `inputs` (uma lista de stacks), `output` (um stack), `water?` (um número inteiro, 25 por padrão)                                  |
| `cyclic:melter`     | `inputs` (uma lista de stacks), `fluidName` (um texto), `amount` (um número inteiro)                                              |
| `cyclic:packager`   | `output` (um stack), `inputs` (uma lista de stacks)                                                                               |
| `cyclic:solidifier` | `inputs` (uma lista de stacks), `output` (um stack), `fluidName` (um texto), `amount` (um número inteiro)                         |

A chave `fluidName` é um nome de fluido, e `amount` é o fluido em milibaldes. Um nome de fluido desconhecido pula a entrada e registra um erro. As chaves `water` e `time` ficam de fora por padrão, então valem os padrões da tabela.

### Erebus

As pontes do Erebus só carregam quando o Erebus está instalado. A ponte de material da composteira é uma ponte de adaptador.

```json
{
  "bridge": "erebus:offering_altar",
  "add": [
    { "output": "mypack:cursed_gem", "inputs": ["minecraft:bone", "#gemEmerald"] }
  ]
}
```

| Ponte                        | Chaves                                                                                                                                                                                                                                                                                                                                                                               |
| ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `erebus:composter_blacklist` | `item` (um stack)                                                                                                                                                                                                                                                                                                                                                                    |
| `erebus:composter_material`  | `material` (um de: `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`) |
| `erebus:composter_registry`  | `item` (um stack)                                                                                                                                                                                                                                                                                                                                                                    |
| `erebus:offering_altar`      | `output` (um stack), `inputs` (uma lista de ingredientes)                                                                                                                                                                                                                                                                                                                            |
| `erebus:smoothie`            | `output` (um stack), `container` (um stack), `fluids` (uma lista de fluidos), `inputs` (uma lista de ingredientes)                                                                                                                                                                                                                                                                   |

A chave `material` de `composter_material` nomeia um material vanilla, um dos nomes acima, que a composteira acrescenta à sua lista. Um material que a lista já tem não é acrescentado de novo. Uma remoção de smoothie por input usa `#container:<item>` para casar com o recipiente.

### EssentialCraft

As pontes do EssentialCraft só carregam quando o EssentialCraft está instalado. As pontes de troca com demônio, de runa de vento, de mesa de mago e de câmara radiante são pontes de adaptador.

```json
{
  "bridge": "essentialcraft:magician_table",
  "add": [
    { "inputs": ["minecraft:diamond", "minecraft:gold_ingot"], "output": "mypack:arcane_ingot", "mru": 2000 }
  ]
}
```

| Ponte                               | Chaves                                                                                                                                                                                                  |
| ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `essentialcraft:demon_trade`        | `item` (um stack) ou `entity` (um nome de registro), exatamente um dos dois                                                                                                                             |
| `essentialcraft:magician_table`     | `inputs` (uma lista de ingredientes), `output` (um stack), `mru` (um número inteiro)                                                                                                                    |
| `essentialcraft:magmatic_smeltery`  | `ore` (um texto), `output` (um texto), `color`, `amount?` (números inteiros; amount 1 por padrão)                                                                                                       |
| `essentialcraft:mithriline_furnace` | `input` (um ingrediente), `output` (um stack), `espe` (um número), `count?` (um número inteiro, 1 por padrão)                                                                                           |
| `essentialcraft:radiating_chamber`  | `inputs` (uma lista de ingredientes), `output` (um stack), `mru` (um número inteiro), `upper?`, `lower?` (números de 0 a 2, 2.0 e 0.0 por padrão), `modifier?` (um número, 1.0 ou mais, 1.0 por padrão) |
| `essentialcraft:wind_rune`          | `input` (um item ou nome de minério), `output` (um stack), `espe` (um número inteiro, 1 ou mais)                                                                                                        |

Uma troca com demônio é encontrada e removida pelo id da entidade, como `minecraft:zombie`. O `input` de uma runa de vento é um item ou um nome de minério com um `#` na frente, e o `espe` dela é um número inteiro de 1 ou mais. A mesa de mago aceita de 1 a 5 entradas, e a câmara radiante 1 ou 2; qualquer outra quantidade é recusada.

### EvilCraft

As pontes do EvilCraft só carregam quando o EvilCraft está instalado. As duas pontes são pontes de adaptador.

```json
{
  "bridge": "evilcraft:environmental_accumulator",
  "add": [
    { "input": "minecraft:sand", "output": "minecraft:glass", "input_weather": "rain", "output_weather": "clear", "duration": 100, "cooldown": 20, "speed": 1.5 }
  ]
}
```

| Ponte                                 | Chaves                                                                                                                                                                                                         |
| ------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `evilcraft:blood_infuser`             | `input` (um item ou nome de minério), `output` (um stack), `fluid` (um nome de fluido), `amount` (um número inteiro), `tier?` (um número inteiro de 0 a 3), `duration?` (um número inteiro), `xp?` (um número) |
| `evilcraft:environmental_accumulator` | `input` (um item ou nome de minério), `output` (um stack), `input_weather`, `output_weather` (any, clear, rain ou lightning), `duration?`, `cooldown?` (números inteiros), `speed?` (um número, 0 ou mais)     |

A `duration` e a `speed` do acumulador podem ser 0. As chaves de clima são obrigatórias e recebem um de `any`, `clear`, `rain` ou `lightning`. Um `duration`, `cooldown` ou `speed` que não for definido usa o padrão da config do EvilCraft. No infusor de sangue, um `tier`, `duration` ou `xp` não definido vale 0.

### ExtraBotany

As pontes do ExtraBotany só carregam quando o ExtraBotany está instalado.

```json
{
  "bridge": "extrabotany:pedestal",
  "add": [
    { "output": "minecraft:diamond", "input": "minecraft:coal" }
  ]
}
```

| Ponte                  | Chaves                                  |
| ---------------------- | --------------------------------------- |
| `extrabotany:pedestal` | `output` (um stack), `input` (um stack) |

As duas chaves recebem um stack inteiro, sem lista e sem nome de minério, e a ponte do pedestal é a única do mod.

### Factory Tech

As pontes do Factory Tech só carregam quando o Factory Tech está instalado. As pontes da centrífuga, da centrífuga magnética, da broca profunda, da grade do rio e do desmontador são pontes de adaptador.

```json
{
  "bridge": "factorytech:compressor",
  "add": [
    { "input": "minecraft:cobblestone", "fluidIn": "water", "output": "minecraft:gravel" }
  ]
}
```

| Ponte                           | Chaves                                                                                                                                               |
| ------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `factorytech:agitator`          | `input?` (um stack ou um nome de dicionário de minérios), `output?` (um stack), `fluidOut?` (um fluido), `fluidA` (um fluido), `fluidB?` (um fluido) |
| `factorytech:centrifuge`        | `input` (um stack ou um nome de dicionário de minérios), `outputs` (uma lista de stacks), `bad?` (true ou false)                                     |
| `factorytech:compressor`        | `input` (um stack ou um nome de dicionário de minérios), `fluidIn?` (um fluido), `output` (um stack)                                                 |
| `factorytech:crucible`          | `input` (um stack ou um nome de dicionário de minérios), `output` (um fluido)                                                                        |
| `factorytech:deep_drill`        | `output` (um stack), `weight?` (um número, 0 por padrão)                                                                                             |
| `factorytech:disassembler`      | `entity` (um nome de registro de uma entidade viva), `outputs` (uma lista de stacks)                                                                 |
| `factorytech:electroplater`     | `input` (um stack ou um nome de dicionário de minérios), `output` (um stack), `bad?` (true ou false)                                                 |
| `factorytech:grindstone`        | `input` (um stack ou um nome de dicionário de minérios), `output` (um stack), `bad?` (true ou false)                                                 |
| `factorytech:hightechfurnace`   | `input` (um stack ou um nome de dicionário de minérios), `output` (um stack), `bad?` (true ou false)                                                 |
| `factorytech:magnet_centrifuge` | `input` (um stack ou um nome de dicionário de minérios), `outputs` (uma lista de stacks), `bad?` (true ou false)                                     |
| `factorytech:magnetizer`        | `input` (um stack ou um nome de dicionário de minérios), `output` (um stack), `bad?` (true ou false)                                                 |
| `factorytech:metalcutter`       | `input` (um stack ou um nome de dicionário de minérios), `output` (um stack), `bad?` (true ou false)                                                 |
| `factorytech:oredrill`          | `input` (um stack ou um nome de dicionário de minérios), `output` (um stack), `bad?` (true ou false)                                                 |
| `factorytech:reclaimer`         | `input` (um stack ou um nome de dicionário de minérios), `output` (um stack), `bad?` (true ou false)                                                 |
| `factorytech:refrigerator`      | `input` (um fluido), `output` (um stack)                                                                                                             |
| `factorytech:river_grate`       | `weight?` (um número, 0 por padrão), `output` (um stack), `bad?` (true ou false)                                                                     |
| `factorytech:saw`               | `input` (um stack ou um nome de dicionário de minérios), `output` (um stack), `bad?` (true ou false)                                                 |
| `factorytech:temperer`          | `input` (um stack ou um nome de dicionário de minérios), `output` (um stack), `time?` (um número inteiro, 5 por padrão)                              |

Uma flag `bad?` é false quando omitida, em toda máquina que a recebe, as centrífugas inclusive. Os valores de `weight` da broca e da grade do rio são números de 0 para cima, 0 por padrão. Uma entrada do desmontador é encontrada e removida pelo id da entidade, como `minecraft:zombie`, e o `entity` dela precisa ser uma entidade viva.

### FutureMC

As pontes do FutureMC só carregam quando o FutureMC está instalado.

```json
{
  "bridge": "futuremc:smoker",
  "add": [
    { "input": "minecraft:kelp", "output": "minecraft:dried_kelp" }
  ]
}
```

| Ponte                    | Chaves                                                                        |
| ------------------------ | ----------------------------------------------------------------------------- |
| `futuremc:blast_furnace` | `input` (um ingrediente), `output` (um stack)                                 |
| `futuremc:campfire`      | `input` (um ingrediente), `output` (um stack), `duration` (um número inteiro) |
| `futuremc:composter`     | `input` (um ingrediente), `chance` (um número inteiro de 0 a 100)             |
| `futuremc:smithing`      | `input` (um ingrediente), `material` (um ingrediente), `output` (um stack)    |
| `futuremc:smoker`        | `input` (um ingrediente), `output` (um stack)                                 |
| `futuremc:stonecutter`   | `input` (um ingrediente), `output` (um stack)                                 |

Cada `input` e `material` recebe um item ou um nome de minério, como o tipo `ingredient` faz. A ponte `composter` não tem saída: ela acrescenta o `input` dela aos itens válidos da composteira, com um `chance` de número inteiro. A ponte `smithing` recebe dois ingredientes, `input` e `material`.

### HorsePower

As pontes do HorsePower só carregam quando o HorsePower está instalado.

```json
{
  "bridge": "horsepower:grindstone",
  "add": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel", "secondary": "minecraft:flint", "chance": 25, "time": 200, "hand": false }
  ]
}
```

| Ponte                              | Chaves                                                                                                                                          |
| ---------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `horsepower:chopping_block`        | `input`, `output`, `secondary?` (stacks, nenhum por padrão), `chance?`, `time` (números inteiros, chance 0 por padrão), `hand?` (true ou false) |
| `horsepower:grindstone`            | `input`, `output`, `secondary?` (stacks, nenhum por padrão), `chance?`, `time` (números inteiros, chance 0 por padrão), `hand?` (true ou false) |
| `horsepower:manual_chopping_block` | `input`, `output`, `secondary?` (stacks, nenhum por padrão), `chance?`, `time` (números inteiros, chance 0 por padrão), `hand?` (true ou false) |
| `horsepower:manual_grindstone`     | `input`, `output`, `secondary?` (stacks, nenhum por padrão), `chance?`, `time` (números inteiros, chance 0 por padrão), `hand?` (true ou false) |
| `horsepower:press`                 | `input` (um stack), `output` (um stack)                                                                                                         |
| `horsepower:press_fluid`           | `input` (um stack), `fluidOutput` (um fluido)                                                                                                   |

A flag `hand` é false por padrão nas pontes de máquina e true nas manuais. O bloco de corte manual também solta o `secondary`. As pontes do HorsePower são aplicadas de novo sempre que o HorsePower recarrega as próprias receitas, então o reload dele mantém as mudanças do pacote. Com a config padrão do HorsePower, a pedra de amolar manual e o bloco de corte manual dividem a lista da máquina principal.

### Ice and Fire

As pontes do Ice and Fire só carregam quando o Ice and Fire está instalado.

```json
{
  "bridge": "iceandfire:ice_forge",
  "add": [
    { "input": "minecraft:packed_ice", "blood": "minecraft:redstone", "output": "mypack:frost_ingot" }
  ]
}
```

| Ponte                   | Chaves                              |
| ----------------------- | ----------------------------------- |
| `iceandfire:fire_forge` | `input`, `blood`, `output` (stacks) |
| `iceandfire:ice_forge`  | `input`, `blood`, `output` (stacks) |

Cada forja recebe os mesmos três stacks, `input`, `blood` e `output`, como mostram as suas chaves. Cada forja mantém a própria lista, então a forja de fogo e a de gelo não dividem receitas.

### Inspirations

As pontes do Inspirations só carregam quando o Inspirations está instalado.

```json
{
  "bridge": "inspirations:cauldron_standard",
  "add": [
    { "input": { "stacks": ["minecraft:gold_ingot"] }, "fluidInput": "water", "output": "minecraft:gold_nugget", "levels": 1, "sound": "minecraft:block.anvil.land" }
  ]
}
```

| Ponte                                | Chaves                                                         |
| ------------------------------------ | -------------------------------------------------------------- |
| `inspirations:anvil_breaking`        | (só remoção)                                                   |
| `inspirations:anvil_smashing`        | `input`, `output`                                              |
| `inspirations:anvil_smashing_blocks` | `input`, `output`                                              |
| `inspirations:cauldron_brewing`      | `inputPotion`, `input`, `outputPotion`                         |
| `inspirations:cauldron_dye`          | `input`, `dye`, `output`, `levels`                             |
| `inspirations:cauldron_fill`         | `input`, `fluidInput`, `amount`, `output`, `boiling?`, `sound` |
| `inspirations:cauldron_mix`          | `fluidInput`, `secondFluidInput`, `output`                     |
| `inspirations:cauldron_potion`       | `input`, `inputPotion`, `output`, `levels`, `boiling?`         |
| `inspirations:cauldron_standard`     | `input`, `fluidInput`, `output`, `boiling?`, `levels`, `sound` |
| `inspirations:cauldron_transform`    | `input`, `fluidInput`, `fluidOutput`, `boiling?`, `levels`     |

As pontes de caldeirão não têm classe adaptadora. As suas chaves vêm do JSON da ponte. Nas pontes de caldeirão, `input` é um objeto com `stacks`, uma lista de itens (obrigatória), `needed` (padrão 1) e `matched` (padrão 1).

`boiling` é opcional e o padrão é nulo, o que significa qualquer um dos dois estados de fervura. `levels` é obrigatório e é um número inteiro acima de 0, até o máximo do caldeirão. `dye` é um nome de enum, em qualquer caixa. `inputPotion` e `outputPotion` são nomes de registro de tipo de poção. `sound` é um id de evento de som. `amount` em `cauldron_fill` é um número inteiro.

Na ponte de amassar com bigorna, `input` e `output` são estados de bloco. Na ponte de amassar blocos com bigorna, `input` é um id de bloco e `output` é um estado de bloco. As duas chaves são obrigatórias. Um nome ausente ou desconhecido é recusado.

`inspirations:anvil_breaking` não tem add. Ele é removido por `input`, que casa com qualquer bloco do material. Remover por um dos seus blocos remove o material inteiro.

Os seletores de remoção são `input` e `output`. Nas pontes de amassar com bigorna, eles casam com o par de entrada e saída. `cauldron_mix` e `cauldron_brewing` não têm seletor que os alcance.

### Integrated Dynamics

As pontes do Integrated Dynamics só carregam quando o Integrated Dynamics está instalado.

```json
{
  "bridge": "integrateddynamics:mechanical_squeezer",
  "add": [
    { "input": "minecraft:cobblestone", "outputs": [ { "item": "minecraft:gravel", "chance": 0.5 }, { "item": "minecraft:flint" } ], "fluid": "water", "amount": 250, "duration": 20 }
  ]
}
```

| Ponte                                        | Chaves                                                                                               |
| -------------------------------------------- | ---------------------------------------------------------------------------------------------------- |
| `integrateddynamics:drying_basin`            | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?` |
| `integrateddynamics:mechanical_drying_basin` | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?` |
| `integrateddynamics:mechanical_squeezer`     | `input`, `outputs?`, `fluid?`, `amount?`, `duration?`                                                |
| `integrateddynamics:squeezer`                | `input`, `outputs?`, `fluid?`, `amount?`                                                             |

Nos espremedores, `input` é um item ou um nome de minério com `#` no início. Nas bacias de secagem, `input` é só um item.

Cada bacia de secagem precisa de `input` ou `input_fluid`, e de `output` ou `output_fluid`. `input_amount` é obrigatório com `input_fluid`, e `output_amount` com `output_fluid`. Cada quantidade é um número inteiro de 1 para cima.

`outputs` em um espremedor aceita até 3 objetos. Cada um tem um `item` obrigatório e um `chance` opcional, padrão 1, de 0 a 1. Um espremedor precisa de `outputs`, `fluid`, ou ambos. `fluid` é o fluido de saída, e `amount` é obrigatório com ele, como um número inteiro de 1 para cima.

`duration` é um número inteiro de 0 para cima, padrão 10, no espremedor mecânico e nas duas bacias de secagem. O espremedor básico não tem a chave `duration`, e as suas receitas guardam uma duração de 0.

Cada entrada recusada é registrada no log com o motivo e pulada.

Os seletores de remoção são `input` e `output`, e casam só com itens. A saída de um espremedor casa com os seus itens de saída. A saída de uma bacia de secagem casa com o seu primeiro item de saída. Os lados de fluido não são lidos, então nenhum seletor de remoção casa com um fluido.

### LazyAE2

As pontes do LazyAE2 só carregam quando o mod `threng` está instalado.

```json
{
  "bridge": "lazyae2:energizer",
  "add": [
    { "input": "minecraft:iron_ingot", "energy": 1000, "output": "minecraft:gold_ingot" }
  ]
}
```

| Ponte                | Chaves                               |
| -------------------- | ------------------------------------ |
| `lazyae2:aggregator` | `inputs`, `output`                   |
| `lazyae2:centrifuge` | `input`, `output`                    |
| `lazyae2:energizer`  | `input`, `output`, `energy`          |
| `lazyae2:etcher`     | `input`, `top?`, `bottom?`, `output` |

No aggregator, `inputs` aceita de uma a três entradas, cada uma um item ou um nome `#oredict`, e qualquer outra quantidade é recusada. No etcher, `input` é o slot do meio. `top` e `bottom` são opcionais, e um slot ausente casa só com um slot vazio. No energizer, `energy` é obrigatório e aceita um número inteiro de 1 a 2147483647.

Um nome `#` sem itens no dicionário de minérios é recusado. Remover por `input` ou `output` casa com a entrada da receita. Restaurar adiciona a entrada de volta no fim da lista de receitas, não no lugar antigo.

### LightningCraft

As pontes do LightningCraft só carregam quando o LightningCraft está instalado.

```json
{
  "bridge": "lightningcraft:infusion",
  "add": [
    { "center": "minecraft:diamond", "inputs": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "output": "minecraft:emerald", "le": 500, "nbt_sensitive": false }
  ]
}
```

| Ponte                           | Chaves                                                 |
| ------------------------------- | ------------------------------------------------------ |
| `lightningcraft:crusher`        | `input`, `output`                                      |
| `lightningcraft:infusion`       | `center`, `inputs?`, `output`, `le?`, `nbt_sensitive?` |
| `lightningcraft:transformation` | `inputs`, `output`                                     |

No crusher, `input` aceita um item ou um nome `#ore`, e cada stack que ele casa entra em uma só receita.

Na transformação, `inputs` aceita uma ou mais entradas, cada uma um item ou nome `#ore`. Cada combinação das escolhas gera uma receita. Uma lista vazia é recusada.

Na infusão, `center` aceita um item ou nome `#ore`, e cada stack que casa gera uma receita. Cada stack do centro precisa ter tamanho 1, ou a entrada inteira é recusada. `inputs` é opcional e aceita até quatro entradas, cada uma um item ou nome `#ore`. Cada combinação gera uma receita, e uma quinta entrada é recusada. Se omitido, a receita não tem entradas. `le` tem padrão 0 e aceita um número inteiro de 0 a 2147483647. `nbt_sensitive` aceita true ou false. Se omitido, a receita é sensível a NBT quando o centro ou qualquer stack de entrada tem dados NBT.

Remover por `input` no crusher e na infusão casa com os stacks de entrada, e na infusão isso inclui o centro. Na transformação, remover por `input` casa com cada stack da lista de entradas da receita.

### Magneticraft

As pontes do Magneticraft só carregam quando o Magneticraft está instalado.

```json
{
  "bridge": "magneticraft:grinder",
  "add": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel", "secondary": "minecraft:flint", "chance": 0.25, "ticks": 200 }
  ]
}
```

| Ponte                            | Chaves                                                                    |
| -------------------------------- | ------------------------------------------------------------------------- |
| `magneticraft:crushing_table`    | `input`, `output`                                                         |
| `magneticraft:gasification_unit` | `input`, `output?`, `fluidOutput?`, `duration`, `minTemperature?`         |
| `magneticraft:grinder`           | `input`, `output`, `secondary?`, `chance?`, `ticks`                       |
| `magneticraft:hydraulic_press`   | `input`, `output`, `ticks`, `mode?`                                       |
| `magneticraft:oil_heater`        | `fluidInput`, `fluidOutput`, `duration`, `minTemperature?`                |
| `magneticraft:refinery`          | `fluidInput`, `fluidOutput`, `fluidOutput2?`, `fluidOutput3?`, `duration` |
| `magneticraft:sieve`             | `input`, `outputs`, `duration`                                            |
| `magneticraft:sluice_box`        | `input`, `outputs`                                                        |
| `magneticraft:thermopile`        | `state`, `temperature?`, `conductivity?`                                  |

`input` nas máquinas de itens é um item, ou um nome de minério com `#` no início. Um nome de minério usa só o primeiro item que o dicionário de minérios lista para ele, e um nome de minério sem itens é recusado. O thermopile não tem `input`; ele lê `state`.

`duration` e `ticks` são obrigatórios, acima de 0 e até 1.0E9. `minTemperature`, `temperature` e `conductivity` são opcionais, padrão 0, e aceitam qualquer valor de -1.0E9 a 1.0E9.

`chance` no grinder é opcional, padrão 0, de 0 a 1. Um `chance` em uma saída de sieve ou sluice box é opcional, padrão 1.0, acima de 0 e até 1.

`mode` na prensa hidráulica é opcional, padrão `light`. Aceita `light`, `medium` ou `heavy`, em qualquer caixa. Qualquer outro texto é recusado.

`state` no thermopile é um bloco como `modid:name` ou `modid:name:meta`.

Chaves de fluido aceitam um nome de fluido registrado, seguido opcionalmente de um espaço e uma quantidade. A quantidade tem padrão 1000. Um nome com prefixo `modid:` volta para o nome depois dos dois-pontos quando o nome completo não é um fluido.

`outputs` no sieve aceita de 1 a 3 entradas, cada uma com um `item` e um `chance` opcional. No sluice box aceita uma ou mais entradas. Uma unidade de gasificação precisa de `output`, `fluidOutput`, ou ambos.

Cada entrada recusada é registrada no log com o motivo e pulada. Metadados curinga não são expandidos.

Os seletores de remoção são `input` e `output`, lidos dos getters da própria máquina. A prensa hidráulica também aceita `#mode:light`, `#mode:medium` ou `#mode:heavy` em `input`. Remover uma entrada de thermopile pelo texto do estado do bloco não foi testado.

### Mystical Agriculture

A ponte do Mystical Agriculture só carrega quando o Mystical Agriculture está instalado.

```json
{
  "bridge": "mysticalagriculture:reprocessor",
  "add": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel" }
  ]
}
```

| Ponte                             | Chaves            |
| --------------------------------- | ----------------- |
| `mysticalagriculture:reprocessor` | `output`, `input` |

`output` é um item e `input` é um item ou um nome `#` de minério. `input` precisa casar com pelo menos um item. Uma receita é adicionada para cada stack que ele casa, cada uma com contagem de entrada 1. Um `input` ausente, ilegível ou vazio é registrado no log e a entrada não é adicionada.

### Nature's Aura

As pontes do Nature's Aura só carregam quando o Nature's Aura está instalado.

```json
{
  "bridge": "naturesaura:altar",
  "add": [
    { "name": "mypack:cobble_altar", "input": "minecraft:cobblestone", "output": "minecraft:stone", "catalyst": "minecraft:gold_ingot", "aura": 500, "time": 100 }
  ]
}
```

| Ponte                  | Chaves                                                                                                                                                         |
| ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `naturesaura:altar`    | `name?` (texto), `input` (item ou #ore), `output` (item), `catalyst?` (item ou #ore), `aura` (número inteiro, 1 ou mais), `time` (número inteiro, 1 ou mais)   |
| `naturesaura:offering` | `name?` (texto), `input` (item ou #ore), `catalyst` (item ou #ore), `output` (item)                                                                            |
| `naturesaura:ritual`   | `name?` (texto), `sapling` (item ou #ore), `output` (item), `time` (número inteiro, 1 ou mais), `input` (lista de 1 a 8 itens ou #ore)                         |
| `naturesaura:spawning` | `name?` (texto), `entity` (id de entidade), `aura` (número inteiro, 1 ou mais), `time` (número inteiro, 1 ou mais), `input` (lista de 1 ou mais itens ou #ore) |

A chave `name` é texto opcional. Quando ela está ausente ou em branco, o adaptador escreve `rdpl:<machine>_<hex>`, contando de `ffff` para baixo, e usa o primeiro id que não está no mapa de receitas ativo. Um nome dado vai para a receita como escrito, e o adaptador não adiciona namespace, então escreva o namespace você mesmo.

`altar` e `offering` recebem um ingrediente em `input`. `altar` não tem catalisador quando `catalyst` está ausente. `offering` exige `catalyst`. `ritual` recebe o seu sapling em `sapling` e os seus ingredientes na lista `input`, de até 8. `spawning` recebe a sua lista `input` sem limite superior, e `entity` precisa ser um id de entidade registrado.

Os números inteiros vão de 1 a 2147483647 para `aura` e `time`. Um valor que não é inteiro, ou está fora dessa faixa, é recusado. Outras recusas: uma chave obrigatória ausente ou que não é texto, uma lista `input` vazia, um item ou entidade desconhecidos, e um nome de minério sem itens. Uma chave desconhecida é registrada como aviso e ignorada.

Uma entrada de remoção seleciona a receita pela sua saída ou por `#naturesaura:<name>`. A saída é a saída da receita, e `spawning` expõe o id da entidade no lugar dela. `altar` e `offering` também expõem o seu catalisador como `#catalyst:<id>` ou `#catalyst:<id>:<meta>`, com o meta omitido para um casamento curinga. `ritual` expõe o seu sapling da mesma forma, como `#sapling:<id>` ou `#sapling:<id>:<meta>`, e os seus ingredientes como uma lista de entrada. O catalisador e o sapling não são entradas de item, então só os seus tokens os selecionam. Os tokens vêm das stacks que o ingrediente casa.

Cada recarregamento desfaz as mudanças da ponte e aplica o pacote de novo.

### PneumaticCraft

As pontes do PneumaticCraft só carregam quando o PneumaticCraft está instalado.

```json
{
  "bridge": "pneumaticcraft:thermopneumatic",
  "add": [
    { "input": "minecraft:iron_ingot", "fluid_input": "water 1000", "fluid_output": "lava 1000", "pressure": 2.5, "required_temperature": -20 }
  ]
}
```

| Ponte                                                              | Chaves                                                                                                        |
| ------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------- |
| `pneumaticcraft:amadron_periodic`, `pneumaticcraft:amadron_static` | `input?`, `fluid_input?`, `output?`, `fluid_output?`                                                          |
| `pneumaticcraft:assembly_drill`, `pneumaticcraft:assembly_laser`   | `input`, `output`                                                                                             |
| `pneumaticcraft:explosion`                                         | `input`, `output`, `loss_rate?`                                                                               |
| `pneumaticcraft:heat_frame_cooling`                                | `input`, `output`                                                                                             |
| `pneumaticcraft:liquid_fuel`                                       | `fluid_input`, `pressure`                                                                                     |
| `pneumaticcraft:plastic_mixer`                                     | `fluid_input`, `output`, `meta?`, `required_temperature?`, `allow_melting?`, `allow_solidifying?`, `use_dye?` |
| `pneumaticcraft:pressure_chamber`                                  | `inputs`, `pressure`, `outputs`                                                                               |
| `pneumaticcraft:refinery`                                          | `temperature?`, `input`, `outputs`                                                                            |
| `pneumaticcraft:thermopneumatic`                                   | `input?`, `fluid_input`, `fluid_output`, `pressure?`, `required_temperature?`                                 |
| `pneumaticcraft:xp_fluid`                                          | `fluid_input`, `ratio`                                                                                        |

Uma chave de fluido aceita um nome de registro, seguido opcionalmente de um espaço e uma quantidade. Sem quantidade o fluido é 1000. Um nome desconhecido, uma quantidade que não é um número inteiro, ou mais de duas partes é recusado. O `fluid_input` de `liquid_fuel` e `xp_fluid` aceita só o nome, então uma quantidade ali é recusada.

Nas pontes do Amadron, `input` aceita um item ou nome `#ore`, e `fluid_input` aceita um fluido. `output` aceita um item, e `fluid_output` aceita um fluido. Se `input` e `fluid_input` forem dados, `input` é usado. Se `output` e `fluid_output` forem dados, `fluid_output` é usado. Cada stack que casa de uma entrada `#ore` adiciona uma oferta. Uma oferta periódica que já está na lista não é adicionada de novo. As ofertas que uma ponte adiciona são escritas nos arquivos de config do Amadron do PneumaticCraft quando o servidor para, e podem sobreviver a um recarregamento, como acontece com o GroovyScript.

Na ponte thermopneumatic, `input` é opcional. Sem ele, a receita tem entrada de item vazia. `input` aceita um item ou um nome `#ore`, e cada stack que casa adiciona uma receita. `pressure` e `required_temperature` têm padrão 0 e aceitam valores negativos.

O `pressure` da câmara de pressão é obrigatório e aceita valores negativos. O `required_temperature` do misturador de plástico tem padrão 0, aceita qualquer número inteiro, e aceita valores negativos. Valores que não são números, ou que são NaN ou infinitos, são recusados.

No misturador de plástico, `meta` tem padrão 0 e aceita um número inteiro de -1 a 32767. `allow_melting` e `allow_solidifying` têm padrão false, e pelo menos um deles precisa ser true, ou a entrada é recusada. `use_dye` tem padrão false.

Na ponte de explosão, `loss_rate` tem padrão 0 e aceita um número inteiro de 0 a 2147483647. O `input` aceita um item ou nome `#ore`, e cada stack que casa adiciona uma receita.

Nas pontes de montagem, cada stack que casa de uma entrada `#ore` adiciona uma receita. O programa é fixo pela máquina, então a broca e o laser têm cada um a sua própria lista. A cadeia de montagem é recalculada depois de cada mudança.

Nas pontes de resfriamento do quadro de calor e da câmara de pressão, um ingrediente é um item, um nome `#ore`, ou um objeto com `ore` e `amount`. `amount` tem padrão 1 e aceita um número inteiro de 1 ou mais. Um nome de minério que o dicionário de minérios não conhece é recusado. Na câmara de pressão, `inputs` precisa de um ou mais ingredientes, e `outputs` precisa de um ou mais itens.

Na ponte de combustível líquido, `pressure` é obrigatório e aceita um número inteiro de 1 a 2147483647. Na ponte de fluido de XP, `ratio` aceita a mesma faixa e é obrigatório. Um fluido que já está na tabela tem o seu valor substituído.

Na ponte da refinaria, `temperature` tem padrão 373. `outputs` precisa ter dois a quatro fluidos, e um ou cinco ou mais faz a adição falhar. `input` e cada item de `outputs` são um nome de fluido com quantidade opcional em milibaldes depois de um espaço, como `oil 10`.

As chaves de remoção são os casamentos simples de `input` e `output`. Restaurar devolve uma oferta removida do Amadron ao seu índice antigo.

### Primal Tech

As pontes do Primal Tech só carregam quando o Primal Tech está instalado.

```json
{
  "bridge": "primaltech:wooden_basin",
  "add": [
    { "inputs": ["minecraft:dirt", "minecraft:sand"], "fluid": "water", "amount": 500, "output": "minecraft:clay_ball" }
  ]
}
```

| Ponte                     | Chaves                                                                                                                               |
| ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| `primaltech:clay_kiln`    | `input` (item ou #ore), `output` (item), `cookTime?` (número inteiro, 0 a 1000000)                                                   |
| `primaltech:stone_anvil`  | `input` (item ou #ore), `output` (item)                                                                                              |
| `primaltech:water_saw`    | `input` (item ou #ore), `output` (item), `choppingTime?` (número inteiro, 0 a 1000000)                                               |
| `primaltech:wooden_basin` | `inputs` (lista de 1 a 4 itens ou #ore), `fluid` (nome de fluido registrado), `amount?` (número inteiro, 1 ou mais), `output` (item) |

Essas pontes não recebem `name`, e as suas receitas não carregam nome.

`cookTime` em `clay_kiln` e `choppingTime` em `water_saw` têm padrão 0 quando ausentes. `stone_anvil` não tem chave de tempo, então um `cookTime` ali é uma chave desconhecida, registrada e ignorada. Cada uma dessas três pontes registra uma receita para cada stack que a sua entrada casa, então um nome de minério registra uma receita para cada stack desse minério.

Em `wooden_basin`, `amount` tem padrão 1 e vai de 1 a 2147483647. Cada slot de `inputs` guarda um item ou um nome de minério. Um slot de item expande para cada stack que ele casa, e um nome de minério continua sendo um nome por slot. Os slots se combinam como produto, então a ponte registra uma receita para cada combinação.

Recusas: uma chave obrigatória ausente ou que não é texto, um item desconhecido, um nome de minério sem itens, um tempo ou quantidade fora da faixa ou que não é inteiro, um `fluid` ausente ou não registrado, uma lista `inputs` fora de 1 a 4 itens, e uma saída desconhecida. Uma chave desconhecida é registrada como aviso e ignorada.

Uma entrada de remoção seleciona pela entrada e saída da receita. Em `wooden_basin`, as stacks de entrada e o fluido também ficam expostos. Uma receita removida volta ao seu lugar antigo na lista quando a ponte a restaura.

Cada recarregamento desfaz as mudanças da ponte e aplica o pacote de novo.

### ProdigyTech

As pontes do ProdigyTech só carregam quando o ProdigyTech está instalado.

```json
{
  "bridge": "prodigytech:solderer",
  "add": [
    { "pattern": "minecraft:iron_ingot", "input": "minecraft:gold_ingot", "output": "minecraft:gold_nugget", "gold": 2, "time": 100 }
  ]
}
```

| Ponte                                                            | Chaves                                                       |
| ---------------------------------------------------------------- | ------------------------------------------------------------ |
| `prodigytech:atomic_reshaper`                                    | `input`, `outputs`, `weights?`, `time?`, `primordium`        |
| `prodigytech:dampener`, `prodigytech:explosive`                  | `input`, `power`                                             |
| `prodigytech:explosion_furnace`                                  | `input`, `reagent?`, `output`, `power`, `craft_per_reagent?` |
| `prodigytech:heat_sawmill`, `prodigytech:ore_refinery`           | `input`, `output`, `time?`, `secondary?`, `chance?`          |
| `prodigytech:magnetic_reassembler`, `prodigytech:rotary_grinder` | `input`, `output`, `time?`                                   |
| `prodigytech:primordialis_reactor`                               | `input`                                                      |
| `prodigytech:solderer`                                           | `pattern`, `input?`, `output`, `gold`, `time?`               |
| `prodigytech:zorra_bow`, `prodigytech:zorra_sword`               | `enchantment`, `level`                                       |

As chaves `input`, `pattern` e `reagent` aceitam um item como `mod:item`, um nome `#ore`, `ore:name`, ou um nome de minério simples. Um nome simples só conta como nome de minério quando não tem dois-pontos e o dicionário de minérios o tem. Cada stack que casa de um nome de minério adiciona uma receita.

Em `explosive`, `dampener` e `primordialis_reactor`, uma `input` de item precisa ter tamanho de stack 1. Um texto de item com quantidade acima de 1 é recusado. Um nome de minério não carrega quantidade.

Nas máquinas simples, `time` tem padrão o valor da config do ProdigyTech para aquela máquina, e aceita um número inteiro de 1 ou mais. No heat sawmill e no ore refinery, `secondary` é um item e o padrão é nenhum, e `chance` tem padrão 1 e precisa ser um número de 0 a 1. Essas duas chaves são recusadas nas outras máquinas simples.

No atomic reshaper, `outputs` precisa de um ou mais itens. `weights` é opcional e, quando dado, precisa ter um número inteiro de 1 ou mais para cada saída. Sem `weights`, cada saída tem peso 1. `primordium` é obrigatório e aceita um número inteiro de 1 a 100 vezes o máximo do atomic reshaper na config do ProdigyTech. `time` tem padrão o valor da config.

Na explosion furnace, `power` é obrigatório e aceita um número inteiro de 1 ou mais. `craft_per_reagent` tem padrão 1 e aceita um número inteiro de 1 ou mais. A chave antiga `craftPerReagent` é recusada. Sem `reagent`, cada entrada adiciona uma receita sem reagente. Com `reagent`, cada reagente adiciona a sua própria receita.

Em `explosive` e `dampener`, `power` é obrigatório e aceita qualquer número inteiro. Cada fonte de `input` é adicionada como aditivo.

No solderer, `pattern` aceita um item ou nome de minério, e cada stack que casa é um padrão. `input` é opcional e aceita um item ou nome de minério. Cada stack que casa é um aditivo. Sem `input`, a receita não tem aditivo. `gold` é obrigatório e aceita um número inteiro de 1 até o máximo de ouro do solderer na config do ProdigyTech. `time` tem padrão o valor da config. O solderer e a explosion furnace não verificam o tamanho da stack.

No solderer, os seletores de remoção em `input` são `#additive:<modid:item>` e `#additive:<modid:item>:<meta>`, que casam receitas pela sua stack de aditivo, e `#no_additive`, que casa receitas sem aditivo. A stack de padrão e de aditivo continuam casando como antes.

Nas pontes Zorra, `enchantment` é um nome de registro como `minecraft:sharpness`, e um nome não registrado é recusado. `level` é obrigatório e aceita um número inteiro de 1 a 32767. Remover por `input` casa com o nome de registro do encantamento.

Além de input e output simples, os únicos seletores de remoção são os tokens do solderer acima.

### ProjectE

As pontes do ProjectE só carregam quando o ProjectE está instalado.

```json
{
  "bridge": "projecte:entity_randomizer_mobs",
  "add": [
    { "entity": "minecraft:zombie" }
  ]
}
```

| Ponte                                                                     | Chaves                    |
| ------------------------------------------------------------------------- | ------------------------- |
| `projecte:entity_randomizer_mobs`, `projecte:entity_randomizer_peacefuls` | `entity`                  |
| `projecte:world_transmutation`                                            | `input`, `output`, `alt?` |

A ponte de mobs adiciona à lista de mobs do randomizador, e a ponte de pacíficos adiciona à sua lista de pacíficos. Cada uma recebe um `entity`, um id de entidade como `minecraft:zombie`; um id desconhecido é registrado e a entrada é pulada.

A ponte de transmutação do mundo aceita estados de bloco em `input`, `output` e `alt`, escritos como um nome de bloco com propriedades opcionais entre colchetes, como em `minecraft:stone[variant=granite]`. `output` é o que um uso comum produz, e `alt`, que pode ser omitido, é o que um uso agachado produz.

Uma entrada do randomizador é removida pelo seu id de registro de entidade, escrito com uma cerquilha (#) na frente, como `"input": "#minecraft:zombie"` na ponte de mobs ou `"input": "#minecraft:pig"` na ponte de pacíficos.

### Random Things

As pontes do Random Things só carregam quando o Random Things está instalado.

```json
{
  "bridge": "randomthings:anvil",
  "add": [
    { "first": "minecraft:iron_ingot", "second": "minecraft:redstone", "output": "minecraft:dirt", "cost": 5 }
  ]
}
```

| Ponte                  | Chaves                              |
| ---------------------- | ----------------------------------- |
| `randomthings:anvil`   | `first`, `second`, `output`, `cost` |
| `randomthings:imbuing` | `main`, `inputs`, `output`          |

`randomthings:anvil` aceita `first` e `second` como itens ou nomes de minério, e `output` como um item. `cost` é obrigatório e um número inteiro de 1 para cima. Uma receita é adicionada para cada par de stacks casado por `first` e `second`.

`randomthings:imbuing` aceita `main` como um item ou nome de minério, `inputs` como uma lista de exatamente 3 itens ou nomes de minério distintos, e `output` como um item. Uma lista que não tem exatamente 3 entradas distintas é recusada. Uma receita é adicionada para cada combinação das stacks casadas de `main` e das três entradas.

### Roots

As pontes do Roots só carregam quando o Roots está instalado.

```json
{
  "bridge": "roots:mortar",
  "add": [
    { "name": "grit", "output": "minecraft:sand", "inputs": ["minecraft:gravel"], "red1": 0.5, "generate": true }
  ]
}
```

| Ponte                       | Chaves                                                                                                                                                                                                                                              |
| --------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `roots:animal_harvest`      | `name?` (texto), `entity` (id de entidade viva)                                                                                                                                                                                                     |
| `roots:animal_harvest_fish` | `name?` (texto), `output` (item), `weight` (número inteiro, 1 ou mais)                                                                                                                                                                              |
| `roots:bark_carving`        | `name?` (texto), `input` (item de bloco), `output` (item)                                                                                                                                                                                           |
| `roots:chrysopoeia`         | `name?` (texto), `input` (item), `output` (item)                                                                                                                                                                                                    |
| `roots:fey_crafter`         | `name?` (texto), `output` (item), `xp?` (número inteiro, 0 ou mais), `inputs` (exatamente 5 itens ou #ore)                                                                                                                                          |
| `roots:flower_generation`   | `name?` (texto), `flower` (estado de bloco), `allowedSoils?` (de 0 a 64 itens ou #ore)                                                                                                                                                              |
| `roots:life_essence`        | `entity` (id de entidade viva)                                                                                                                                                                                                                      |
| `roots:modifiers`           | `modifier?` (id de modificador), `spell?` (nome de magia), `disable_all?` (true ou false); exatamente um dos três                                                                                                                                   |
| `roots:mortar`              | `name?` (texto), `output` (item), `inputs` (de 1 a 5 itens ou #ore), `red1?`, `green1?`, `blue1?`, `red2?`, `green2?`, `blue2?` (decimal, de 0 a 1), `generate?` (true ou false)                                                                    |
| `roots:moss`                | `input` (item de bloco), `output` (item de bloco)                                                                                                                                                                                                   |
| `roots:pacifist`            | `name?` (texto), `entity` (id de entidade)                                                                                                                                                                                                          |
| `roots:pyre`                | `name?` (texto), `output` (item), `xp?` (número inteiro, 0 ou mais), `inputs` (exatamente 5 itens ou #ore), `burnTime?` (número inteiro, 0 ou mais)                                                                                                 |
| `roots:rituals`             | `ritual?` (nome de ritual), `recipe?` (exatamente 5 itens ou #ore), `disabled?` (true ou false), `properties?` (objeto), `disable_all?` (true ou false); `disable_all` fica sozinho                                                                 |
| `roots:runic_shear_block`   | `name?` (texto), `state` (estado de bloco), `replacement` (estado de bloco), `output` (item), `display?` (item)                                                                                                                                     |
| `roots:runic_shear_entity`  | `name?` (texto), `entity` (id de entidade viva), `output` (item), `cooldown?` (número inteiro, 0 ou mais)                                                                                                                                           |
| `roots:spells`              | `spell?` (nome de magia), `recipe?` (de 1 a 5 itens ou #ore), `disabled?` (true ou false), `properties?` (objeto), `sound?` (objeto), `costs?` (objeto), `clear_costs?` (true ou false), `disable_all?` (true ou false); `disable_all` fica sozinho |
| `roots:summon_creature`     | `name?` (texto), `entity` (id de entidade viva), `inputs` (de 1 a 10 itens ou #ore)                                                                                                                                                                 |
| `roots:transmutation`       | `name?` (texto), `start` (estado de bloco), `state?` (estado de bloco), `output?` (item); exatamente um entre `state` e `output`                                                                                                                    |

Cada ponte aceita `name` como texto. Um nome sem dois-pontos vai para o namespace `roots`, então `grit` vira `roots:grit`. Um nome com dois-pontos é usado como escrito. Sem `name`, o adaptador escreve `roots:rdpl_<machine>_<N>`, onde N é o primeiro número a partir de 1 cujo id não está no mapa de receitas ativo. Um nome vazio ou que não é texto é recusado. As pontes `modifiers`, `life_essence`, `moss`, `rituals` e `spells` não têm a chave `name`.

As chaves opcionais têm estes padrões. `xp` é 0. `allowedSoils` é uma lista vazia. As cores do mortar, de `red1` a `blue2`, são 1.0. `generate` é true. `burnTime` é 200. `cooldown` é 0. Em `sound`, `enabled` é true e `volume` é 1.0. As outras chaves opcionais não têm padrão: quando uma delas está ausente, nada muda.

Faixas: `weight` vai de 1 a 2147483647. `xp`, `burnTime` e `cooldown` vão de 0 a 2147483647. As cores do mortar vão de 0 a 1. `allowedSoils` tem de 0 a 64 itens. `inputs` tem de 1 a 10 no `summon_creature`, de 1 a 5 no `mortar`, e exatamente 5 no `fey_crafter` e no `pyre`. `recipe` tem de 1 a 5 em `spells` e exatamente 5 em `rituals`. Um número que deveria ser inteiro e não é, é recusado.

Com `generate` true e uma entrada, `mortar` registra cinco receitas, `<name>_1` a `<name>_5`, cada uma com tantas cópias da entrada quanto esse número, e com a quantidade de saída vezes esse número. Qualquer outra quantidade de entradas, ou `generate` false, registra uma receita com o `name`. Remover o nome base remove as cinco. O nome gerado considera um base como ocupado quando `<name>_1` existe.

Uma entrada é recusada, registrada no log e pulada quando uma chave obrigatória está ausente ou com o tipo errado, um número está fora da faixa ou não é inteiro, um item, estado de bloco, entidade, modificador, magia ou erva é desconhecido, uma entidade não é viva onde a tabela diz que é viva, uma lista tem a contagem errada, `disable_all` ou `clear_costs` não é true ou false, `generate` não é true ou false, `sound` não é um objeto, `costs` não é um objeto ou cita uma erva desconhecida, `modifiers` não tem exatamente uma das suas chaves, `transmutation` tem os dois ou nenhum de `state` e `output`, ou um `runic_shear_block` não tem `display` e nenhum item casa com o seu estado. O Roots recusa um nome, classe ou conjunto de ingredientes duplicado de summon creature como uma adição que falhou. Uma chave desconhecida é registrada como aviso e ignorada.

Um id de modificador sem dois-pontos é lido como `roots:<id>`. Um nome de magia sem dois-pontos é lido como `roots:spell_<name>`, a menos que já comece com `spell_`. `spell` em `modifiers` desativa todos os modificadores que a magia lista. `disable_all` com true em `modifiers` desativa todos os modificadores registrados. Em `spells`, `disable_all` com true desativa todas as magias, e em `rituals` todos os rituais, que também recebem uma receita vazia. Com false, não faz nada. Em `spells`, `clear_costs` com true esvazia a tabela de custos antes de `costs` ser aplicado, e `costs` mapeia um nome de erva para uma quantidade, com o `roots:` inicial removido do nome. `properties` é um objeto de nome de propriedade para valor; uma propriedade desconhecida ou um valor que não cabe é registrado e pulado. Custos de modificador não têm forma JSON.

Uma entrada de remoção casa com o que cada ponte expõe. O nome da receita é um deles em todas as pontes, exceto `life_essence`, `moss`, `modifiers`, `spells` e `rituals`. `mortar` também expõe o seu nome base, o nome sem `_1` a `_5`. `runic_shear_block`, `runic_shear_entity` e `transmutation` removem por nome como `#<name>`. Outros valores expostos são o nome da classe da entidade e o id da entidade em `animal_harvest` e `pacifist`, o id da entidade em `life_essence` e `runic_shear_entity`, as listas de ingredientes em `fey_crafter`, `pyre`, `mortar` e `summon_creature`, o id do modificador em `modifiers`, as stacks de entrada e saída em `moss`, os solos e o nome do bloco de flor em `flower_generation`, e o item de exibição e os itens que casam em `runic_shear_block`. `spells` e `rituals` não expõem entrada nem saída, então uma entrada de remoção não consegue selecionar nenhum deles.

Cada recarregamento desfaz as mudanças da ponte e aplica o pacote de novo. `pacifist` e `summon_creature` reconstroem os seus mapas de classe do Roots depois de cada mudança, `moss` reconstrói os seus mapas de bloco, `runic_shear_entity` limpa as receitas de entidade geradas pelo Roots, e `animal_harvest` atualiza o cache do Roots.

### Rustic

As pontes do Rustic só carregam quando o Rustic está instalado.

```json
{
  "bridge": "rustic:alchemy",
  "add": [
    { "inputs": ["minecraft:gold_ingot"], "output": "minecraft:gold_nugget", "fluid": "water", "amount": 125, "time": 400, "advanced": false }
  ]
}
```

| Ponte                      | Chaves                                                                                            |
| -------------------------- | ------------------------------------------------------------------------------------------------- |
| `rustic:alchemy`           | `inputs`, `output?`, `effect?`, `fluid?`, `amount?`, `time?`, `advanced?`, `modifier?`, `bottle?` |
| `rustic:brewing_barrel`    | `output`, `input`                                                                                 |
| `rustic:crushing_tub`      | `input`, `fluid`, `amount`, `byproduct?`                                                          |
| `rustic:evaporating_basin` | `fluid`, `amount`, `output`, `time?`                                                              |

`rustic:alchemy` aceita `inputs` como uma lista de um ou mais itens ou nomes de minério, com no máximo 2 entradas quando `advanced` é false e no máximo 3 quando é true. Exatamente um entre `output` e `effect` é obrigatório. Um objeto `effect` tem `id` (um id de poção registrado), `duration` e `amplifier`, e o resultado é um elixir do Rustic com esse efeito. Um `modifier` precisa de `advanced` true, e um `modifier` ou `bottle` que não é um item ou nome de minério é recusado. `fluid` tem padrão `water`; `amount` tem padrão 125 e precisa ser um número inteiro de 1 para cima. `time` tem padrão 400 e precisa ser um número inteiro de 1 para cima. Quantos de cada entrada a receita consome vem da contagem daquela entrada, então `minecraft:gold_ingot 0*2` consome dois; um nome de minério consome um. `advanced` tem padrão false.

`rustic:crushing_tub` aceita `input` como um item ou nome de minério, e `fluid` é obrigatório e não tem padrão. `amount` é obrigatório, um número inteiro de 1 para cima. `byproduct` é um item opcional. Uma receita é adicionada para cada stack que a entrada casa.

`rustic:evaporating_basin` aceita `fluid` (o fluido de entrada, obrigatório) e `amount` (obrigatório, um número inteiro de 1 para cima). `output` é um item. `time` é um número inteiro de 1 para cima e tem padrão a `amount` do fluido.

`rustic:brewing_barrel` é lido pela ponte de classe genérica, não por um adaptador, então os padrões e recusas dela não estão descritos aqui.

### Silent's Gems

A ponte do Silent's Gems só carrega quando o Silent's Gems está instalado.

```json
{
  "bridge": "silentgems:chaos_altar",
  "add": [
    { "input": "minecraft:diamond", "output": "minecraft:emerald", "cost": 10, "catalyst": "minecraft:nether_star" }
  ]
}
```

| Ponte                    | Chaves                                 |
| ------------------------ | -------------------------------------- |
| `silentgems:chaos_altar` | `output`, `cost`, `catalyst?`, `input` |

`output` é um item. `cost` é obrigatório e um número inteiro de 1 para cima. `catalyst` é um item opcional. `input` é um item ou nome de minério, e uma receita é adicionada para cada stack que ele casa. Um `input` ausente, ilegível ou vazio é registrado no log e a entrada não é adicionada.

Uma receita com catalisador também responde aos seletores de remoção `#catalyst:<id>` e `#catalyst:<id>:<meta>`, onde `<id>` é o nome de registro do item catalisador e `<meta>` o seu valor de metadado.

### Tech Reborn

As pontes do Tech Reborn só carregam quando o Tech Reborn está instalado.

```json
{
  "bridge": "techreborn:alloy_smelter",
  "add": [
    { "input": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "output": ["minecraft:dirt"], "time": 200, "perTick": 20 }
  ]
}
```

| Ponte                                                                                                                                                                                                                                                                                      | Chaves                                                                                                        |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------- |
| `techreborn:alloy_smelter`, `techreborn:assembling_machine`, `techreborn:centrifuge`, `techreborn:chemical_reactor`, `techreborn:compressor`, `techreborn:extractor`, `techreborn:grinder`, `techreborn:plate_bending_machine`, `techreborn:solid_canning_machine`, `techreborn:wire_mill` | `input`, `output`, `time`, `perTick` (números inteiros)                                                       |
| `techreborn:implosion_compressor`, `techreborn:vacuum_freezer`                                                                                                                                                                                                                             | `input`, `output`, `time?`, `perTick?`                                                                        |
| `techreborn:blast_furnace`                                                                                                                                                                                                                                                                 | `input`, `output`, `time?`, `perTick?`, `neededHeat?`                                                         |
| `techreborn:distillation_tower`, `techreborn:industrial_electrolyzer`                                                                                                                                                                                                                      | `input`, `output`, `time?`, `perTick?`, `oreDict?`                                                            |
| `techreborn:industrial_grinder`, `techreborn:industrial_sawmill`                                                                                                                                                                                                                           | `input`, `output`, `fluidInput`, `time?`, `perTick?`, `oreDict?`                                              |
| `techreborn:scrapbox`                                                                                                                                                                                                                                                                      | `output`, `time?`, `perTick?`                                                                                 |
| `techreborn:fluid_replicator`                                                                                                                                                                                                                                                              | `fluidOutput`, `matter?`, `time?`, `perTick?`                                                                 |
| `techreborn:fusion_reactor`                                                                                                                                                                                                                                                                | `input`, `output`, `start?`, `time?`, `perTick?`, `size?`                                                     |
| `techreborn:fuel_diesel_generator`, `techreborn:fuel_gas_turbine`, `techreborn:fuel_plasma_generator`, `techreborn:fuel_semi_fluid_generator`, `techreborn:fuel_thermal_generator`                                                                                                         | `fluidInput`, `energy`, `perTick` (números acima de zero)                                                     |
| `techreborn:rolling_machine`                                                                                                                                                                                                                                                               | `pattern` e `key`, ou `ingredients` (uma grade de criação), `output` (uma stack), `mirrored?` (true ou false) |

As listas de `input` e `output` seguem estas contagens. Para alloy_smelter, assembling_machine, chemical_reactor e solid_canning_machine, `input` tem exatamente 2 entradas e `output` 1. Para centrifuge, `input` tem de 1 a 2 entradas e `output` de 1 a 4. Para compressor, extractor, grinder, plate_bending_machine e wire_mill, ambos têm 1 entrada (`output` 1). Para as máquinas do estilo antigo, `input` tem de 1 a 2 entradas em blast_furnace, distillation_tower, implosion_compressor e industrial_electrolyzer, e 1 entrada em industrial_grinder, industrial_sawmill e vacuum_freezer; scrapbox não tem `input`. `output` tem de 1 a 2 entradas em blast_furnace e implosion_compressor, de 1 a 4 em distillation_tower, industrial_electrolyzer e industrial_grinder, de 1 a 3 em industrial_sawmill, e 1 em vacuum_freezer e scrapbox. Uma lista fora da sua contagem é recusada.

Itens em `input` e `output` são lidos como textos de item. No primeiro grupo, um texto de `input` também pode começar com `fluid:`, o que faz uma entrada de fluido; um texto com `#` é um nome de minério com um `*count` opcional, e a contagem precisa ser acima de zero. Um nome de minério sem itens é recusado. Um texto de fluido é um nome de fluido registrado com um `*amount` opcional, e um fluido desconhecido é recusado. Quando um nome de fluido puro não resolve, ele é tentado de novo no namespace `techreborn:`, em toda chave que aceita texto de fluido.

`time` e `perTick` no primeiro grupo são números inteiros obrigatórios de 1 para cima. Nas máquinas do estilo antigo, `time` tem padrão 0 e `perTick` também 0, exceto blast_furnace, onde `perTick` tem padrão 128. `neededHeat` tem padrão 0. `oreDict` é booleano e tem padrão false. `fluidInput` é obrigatório em industrial_grinder e industrial_sawmill; um texto de fluido sem `*amount` recebe 1000.

`fluidOutput` em fluid_replicator é obrigatório e aceita o mesmo texto de fluido, com 1000 como quantidade quando nenhuma é dada. `matter`, `time` e `perTick` têm padrão 0 e são números inteiros de 0 para cima.

Em fusion_reactor, `input` lista exatamente 2 entradas (topo e base), e `output` é um item. `start`, `time` e `perTick` têm padrão 0, e `size` tem padrão 0 com faixa de 0 a 50. Uma receita é adicionada para cada par de stacks de topo e base que casam.

Os geradores de combustível aceitam `fluidInput` (obrigatório, 1000 como quantidade quando nenhum `*amount` é dado), `energy` e `perTick`. Os dois números são obrigatórios, podem ser decimais e precisam ser acima de zero. Eles não têm `output` e não têm entradas de item.

Uma chave que o adaptador não lê é recusada.

A máquina de laminação aceita as chaves de mesa de criação compartilhadas: `pattern` e `key` para uma receita com formato, ou `ingredients` para uma sem formato, além de `output` e `mirrored`. A receita não tem nível, e `mirrored` tem padrão false. Cada receita é colocada como `rdpl:rolling_<n>`, onde `n` começa na quantidade de receitas que a máquina já tem e sobe além de qualquer nome em uso. Remova uma receita de laminação pelo nome com uma entrada de remoção `#<name>`, por exemplo `#rdpl:rolling_0`. Uma receita removida sem nome guardado é colocada de volta como receita nova quando a ponte é restaurada.

### Thaumcraft

As pontes do Thaumcraft só carregam quando o Thaumcraft está instalado.

```json
{
  "bridge": "thaumcraft:arcane_shaped",
  "add": [
    { "output": "minecraft:diamond", "pattern": ["AB", "BA"], "key": { "A": "minecraft:iron_ingot", "B": "minecraft:stick" }, "vis": 10, "crystals": { "ignis": 5 }, "research": "EXAMPLE", "name": "example_recipe" }
  ]
}
```

| Ponte                           | Chaves                                                                                                  |
| ------------------------------- | ------------------------------------------------------------------------------------------------------- |
| `thaumcraft:arcane_shaped`      | `output`, `pattern`, `mirrored?`, `key?`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`         |
| `thaumcraft:arcane_shapeless`   | `output`, `inputs`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`                               |
| `thaumcraft:aspect`             | `tag`, `chatColor?`, `blend?`, `components?`, `image?`                                                  |
| `thaumcraft:crucible`           | `output`, `catalyst`, `aspects`, `research?`, `name?`                                                   |
| `thaumcraft:dust_trigger_block` | `research`, `block`, `output`                                                                           |
| `thaumcraft:dust_trigger_ore`   | `research`, `ore`, `output`                                                                             |
| `thaumcraft:entity_aspects`     | `entity`, `strip?`, `aspects?`                                                                          |
| `thaumcraft:infusion`           | `output`, `instability?`, `aspects?`, `main`, `inputs`, `research?`, `name?`                            |
| `thaumcraft:loot_bag_common`    | `item`, `weight`                                                                                        |
| `thaumcraft:loot_bag_rare`      | `item`, `weight`                                                                                        |
| `thaumcraft:loot_bag_uncommon`  | `item`, `weight`                                                                                        |
| `thaumcraft:object_aspects`     | `object`, `strip?`, `aspects?`                                                                          |
| `thaumcraft:research_category`  | `key`, `researchKey?`, `formula?`, `icon`, `background`, `background2?`, `location?`                    |
| `thaumcraft:scannable`          | `item?`, `block?`, `entity?`, `material?`, `enchantment?`, `potion?`, `inherited?`, `nbt?`, `research?` |
| `thaumcraft:smelting_bonus`     | `input`, `output`, `chance?`                                                                            |
| `thaumcraft:warp`               | `item`, `amount`                                                                                        |

Quantidades de aspecto em `aspects`, `crystals` e `formula` são objetos de nome de aspecto para número inteiro. Quantidades de cristal e de infusão são de pelo menos 1. Em `entity_aspects` e `object_aspects`, uma quantidade de 0 remove esse aspecto.

Nas pontes arcanas, `vis` é um número inteiro de zero para cima e tem padrão 0. `crystals` é opcional. `research` tem padrão uma chave de pesquisa vazia. `mirrored` tem padrão false em `arcane_shaped`; `arcane_shapeless` não tem a chave `mirrored`.

`replace` é opcional nas pontes arcanas. Um valor de `output` remove cada receita do mesmo tipo de ponte com o mesmo item de saída, então shaped só substitui shaped, e um valor de `name` remove a receita com o `name` dado. Qualquer outro valor é recusado, e `name` como valor precisa de um `name` na entrada. Um `name` dado que já está registrado é recusado. Um nome sem dois-pontos vai para o namespace `rdpl`. Sem nome, a receita é `rdpl:arcane_shaped_<namespace>_<path>` ou `rdpl:arcane_shapeless_<namespace>_<path>` do item de saída, com `_2`, `_3` e assim por diante enquanto o nome estiver em uso. A remoção também casa com o nome de registro de uma receita, escrito como `#<registry name>`.

Um texto de item pode levar SNBT depois do meta, como `mod:item meta {snbt}`. Isso funciona nas entradas de `key` e em `inputs`. Um nome de minério (que começa com `#`) não pode levar SNBT e é recusado.

Em `aspect`, `tag` é o nome do aspecto, em minúsculas, e não pode já estar registrado. `chatColor` é um número inteiro de 0 a 16777215 (0xFFFFFF) e tem padrão 0. `blend` é um número inteiro de zero para cima e tem padrão 1. `components` nomeia exatamente dois aspectos ou é omitido. `image` é um caminho de recurso. Um tipo de aspecto novo sobrevive a um recarregamento.

Em `crucible`, `catalyst` é um item ou nome de minério. `aspects` é obrigatório e precisa ser um objeto não vazio de quantidades de aspecto. `research` tem padrão vazio. `name` é opcional. Sem nome, a receita usa o nome de exibição do seu item de saída como chave, sem namespace `rdpl`, então duas receitas de crucible com o mesmo nome de saída se sobrescrevem. Um nome já ocupado por uma receita de outro tipo é recusado.

Nas pontes dust trigger, `research`, `block` ou `ore` e `output` são obrigatórios. `ore` aceita um nome de minério. A remoção lê só a saída.

Nas pontes de loot bag, `item` e `weight` são obrigatórios. `weight` é um número inteiro. Cada bolsa tem a sua própria lista, e a remoção lê só o item.

Em `entity_aspects`, `entity` é obrigatório e precisa ser um id de entidade registrado. `strip` tem padrão false; quando é true, os aspectos existentes da entidade são limpos antes de `aspects` ser aplicado. `aspects` pode ser omitido só com `strip`, já que o arquivo recusa uma entrada sem nenhum dos dois. Dar a uma entidade que não foi escaneada uma quantidade de 0 adiciona uma tag com quantidade 0. A remoção aceita o nome da entidade ou o seu id de registro.

Em `object_aspects`, `object` é um item ou nome de minério que casa com pelo menos um item, e os aspectos se aplicam a cada item que casa. Um objeto que não casa com nenhum item é recusado. `strip` e `aspects` funcionam como em `entity_aspects`.

Em `infusion`, `output`, `main` e `inputs` são obrigatórios. `main` é um item ou nome de minério, e `inputs` é uma lista não vazia de itens ou nomes de minério. `instability` é um número inteiro que tem padrão 0; um valor negativo vira 0. `aspects` é opcional. `research` tem padrão vazio. Um `name` dado recebe o namespace `rdpl` quando não tem dois-pontos; sem ele, a receita é `rdpl:<namespace>_<path>` da saída, com `_2` e assim por diante enquanto o nome estiver em uso. Um nome ocupado por uma receita de outro tipo é recusado. A remoção pode nomear o item principal ou qualquer entrada listada.

`research_category` aceita uma categoria ou uma `location`. Uma categoria precisa de `key`, `icon` e `background`, e pode ter `researchKey` (padrão vazio), `formula` (quantidades de aspecto) e `background2` como sobreposição. Uma `location` é um caminho de recurso que fica sozinho, sem outra chave na entrada; ela registra uma localização de pesquisa e relê a pesquisa. Uma localização de pesquisa sobrevive a um recarregamento.

`scannable` aceita exatamente um entre `item`, `block`, `entity`, `material`, `enchantment` ou `potion`. `item` é uma stack de item. `block`, `entity`, `enchantment` e `potion` são ids registrados, e `material` é um nome de material; um nome de material desconhecido é recusado. `entity` e `material` precisam de uma chave `research`. `enchantment` e `potion` recusam uma chave `research`, já que a pesquisa deles vem dos nomes. `item` aceita um `research` opcional, e assim também `block`, em que um valor em branco usa o nome de registro do bloco. `inherited` e `nbt` são só para `entity`; `inherited` tem padrão false, e `nbt` é um objeto de nome de tag para texto, `true` ou `false`, ou um número inteiro. Um `true` ou `false` casa com uma tag byte, e um número inteiro com uma tag int, então tags de outros tipos nunca casam. A remoção casa um item pela sua stack e uma entidade pelo seu id de registro.

Em `smelting_bonus`, `input` é um item ou nome de minério (começando com `#`) que tenha itens; uma lista separada por `|` é recusada. `output` é um item. `chance` é um número que tem padrão 0.33; um número negativo vira 0.33. A remoção casa `input` com a entrada e `output` com a saída.

Em `warp`, `item` é uma stack de item e `amount` é um número inteiro de zero para cima; o warp é somado àquele item e meta. A remoção casa o item e o seu meta.

### Tinkers' Complement

As pontes do Tinkers' Complement só carregam quando o Tinkers' Complement está instalado.

```json
{
  "bridge": "tcomplement:high_oven_mixing",
  "add": [
    { "input": "water", "input_amount": 500, "output": "iron", "output_amount": 500, "time": 100, "oxidizer": "minecraft:coal", "oxidizer_chance": 10 }
  ]
}
```

| Ponte                           | Chaves                                                                                                                                                                       |
| ------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tcomplement:high_oven`         | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                         |
| `tcomplement:high_oven_fuel`    | `input`, `time?`, `rate?`                                                                                                                                                    |
| `tcomplement:high_oven_heating` | `input`, `output`, `temperature?`, `time?`                                                                                                                                   |
| `tcomplement:high_oven_mixing`  | `input`, `input_amount`, `output`, `output_amount`, `temperature?`, `time?`, `oxidizer?`, `oxidizer_chance?`, `reducer?`, `reducer_chance?`, `purifier?`, `purifier_chance?` |
| `tcomplement:melter`            | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                         |
| `tcomplement:melter_blacklist`  | `input`                                                                                                                                                                      |

`input` no melter, no high oven e na blacklist é um item ou um nome de minério com `#` no início. Um nome de minério casa com cada item que o dicionário de minérios lista para ele. `input` na ponte de combustível é o mesmo tipo de item ou nome de minério.

`amount` no melter e no high oven é um número inteiro de 1 para cima e é obrigatório. `output` ali é um nome de fluido.

Na ponte de aquecimento, `input` e `output` são textos de fluido, um nome com quantidade opcional. A quantidade tem padrão 1000.

`temperature` é opcional, padrão 0, que é guardado como 300. Um valor dado é guardado como o valor mais 300, então aceita -299 para cima. No melter e no high oven, um resultado guardado abaixo de 1 é recusado.

`time` é opcional, um número inteiro de 1 para cima. Quando é dado, `time` decide a temperatura, calculada a partir da temperatura do fluido de saída, e `temperature` não é lida. Na ponte de mistura, a temperatura calculada usa a mais quente entre os fluidos de entrada e de saída. O adaptador não aplica verificação de abaixo de 1 nas pontes de aquecimento ou de mistura.

`time` e `rate` na ponte de combustível são números inteiros de 1 para cima, cada um com padrão 1.

`input_amount` e `output_amount` na ponte de mistura são números inteiros de 1 para cima e são obrigatórios. `input` e `output` ali são nomes de fluido.

A ponte de mistura precisa de pelo menos um entre `oxidizer`, `reducer` ou `purifier`. Cada um aceita um item ou um nome de minério. Sua chave `_chance` é um número inteiro de 0 a 100, padrão 0.

Cada entrada recusada é registrada no log com o motivo e pulada.

Os seletores de remoção são `input` e `output`. O melter e o high oven casam com os seus itens de entrada e o nome do fluido de saída. A ponte de aquecimento casa com os seus nomes de fluido. As pontes de combustível e de blacklist casam só com `input`. A ponte de mistura casa com o seu fluido de entrada, os seus itens aditivos e o seu fluido de saída.

A ponte de mistura também aceita `#oxidizer:<modid:item>[:meta]`, `#reducer:<modid:item>[:meta]` e `#purifier:<modid:item>[:meta]` em `input`. A parte `:meta` é omitida para metadado curinga.

Remover ou restaurar uma receita de mistura que esta ponte adicionou também tira os seus casamentos de aditivo da reserva global de aditivos, ou os devolve a ela. Uma remoção do pacote de uma receita base de mistura não mexe na reserva.

### Woot

As pontes do Woot só carregam quando o Woot está instalado.

```json
{
  "bridge": "woot:anvil",
  "add": [
    { "inputs": ["minecraft:iron_ingot"], "base": "minecraft:anvil", "output": "minecraft:diamond", "preserveBase": false }
  ]
}
```

Uma configuração global em `woot:mob_config` não tem `name` nem `tag`, e a receita padrão de spawn em `woot:spawning` é marcada com `default`:

```json
{ "bridge": "woot:mob_config", "add": [ { "key": "spawn_ticks", "value": 100 } ] }
```

```json
{ "bridge": "woot:spawning", "add": [ { "default": true, "items": ["minecraft:gold_ingot"], "fluids": ["water 1000"] } ] }
```

| Ponte             | Chaves                                           |
| ----------------- | ------------------------------------------------ |
| `woot:anvil`      | `output`, `base`, `inputs`, `preserveBase?`      |
| `woot:drops`      | `name`, `tag?`, `output`, `chance`, `size`       |
| `woot:mob_config` | `name?`, `tag?`, `value`, `key`                  |
| `woot:policy`     | `list`, `value`, `tag?`                          |
| `woot:spawning`   | `default?`, `name?`, `tag?`, `items?`, `fluids?` |

`preserveBase` tem padrão false. `inputs` é uma lista de um ou mais itens ou nomes de minério; a primeira stack que casa de cada um é usada. `base` precisa ter tamanho de stack 1. A remoção casa com o item base. Ingredientes não são removíveis pela sua entrada.

`name` é um nome de registro de entidade e é obrigatório em `drops`. `tag` é opcional. Em `drops`, `chance` e `size` são, cada um, uma lista de exatamente quatro números inteiros de zero para cima, e qualquer outro formato é recusado. A remoção casa com o nome do mob.

Em `mob_config`, `key` é um nome de chave de config do Woot em qualquer caixa; ele é comparado em maiúsculas e precisa ser uma chave de config conhecida do Woot, ou a entrada é recusada. `value` é um número inteiro. Com um `name`, a entrada define o valor daquele mob, e `name` é então obrigatório. Sem `name` e sem `tag`, ela define o valor global da chave. As entradas de remoção de uma entrada casam com a sua chave completa guardada e, quando ela tem dois-pontos, com a parte antes do último dois-pontos e com a parte depois dele. Tire uma configuração global do pacote e recarregue, e o valor próprio do Woot volta, ou a chave é descartada se o mod não tinha nenhum. Quando duas entradas definem uma mesma chave, o valor original só volta quando as duas saem.

`list` em `policy` precisa ser um de `entity_mod_blacklist`, `entity_blacklist`, `item_mod_blacklist`, `item_blacklist`, `entity_whitelist` ou `generate_only_list`; qualquer outro nome é recusado, e a recusa lista os seis nomes. `value` é obrigatório. Nas duas blacklists de mod é um id de mod, em `item_blacklist` é um item, e nas listas de entidade e em `generate_only_list` é um nome de entidade, com `tag` opcional. A remoção casa com o valor, e `output` nomeia a lista, então uma saída limita uma remoção a uma lista.

`items` aceita até 6 itens ou nomes de minério e `fluids` aceita até 6 fluidos, e cada lista é recusada acima de 6. Um fluido é escrito como o seu nome com uma quantidade opcional; a quantidade tem padrão 1000 e precisa ser um número. Um fluido desconhecido é recusado, e um texto de item que não casa com nenhum item é recusado. Uma receita por mob precisa de `name`, com `tag` opcional. Com `default` true, `name` e `tag` são recusados, e os itens e fluidos são adicionados à receita padrão de spawn do Woot. Tire essa entrada e recarregue, e a receita padrão volta ao que tinha antes; o Woot a entrega vazia. A remoção de uma receita por mob casa com o nome do mob, com qualquer stack de item da receita, ou com qualquer um dos seus fluidos.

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
| `names`                     | não         | lista                  | nenhum   | Nomes de receitas a segurar. Um `*` no fim corresponde a todo nome que começa com aquele texto, como `thermalfoundation:*`. `*` sozinho casa com toda receita                                                                                                                                                                                                                                                                                                       |
| `namespaces`                | não         | lista                  | nenhum   | Toda receita desses namespaces.                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `outputs`                   | não         | lista de nomes de item | nenhum   | Toda receita que cria um desses itens. Um nome que começa com `#` é um nome de dicionário de minérios e casa com toda receita cujo resultado está nele.                                                                                                                                                                                                                                                                                                             |
| `inputs`                    | não         | lista de nomes de item | nenhum   | Toda receita com um ingrediente em que um desses itens encaixa. Um nome que começa com `#` é um nome de dicionário de minérios.                                                                                                                                                                                                                                                                                                                                     |
| `groups`                    | não         | lista de texto         | nenhum   | Toda receita cujo texto `group` está entre estes.                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `regex`                     | não         | lista de texto         | nenhum   | Uma expressão regular Java que casa com qualquer parte do nome da receita (encontrada, não uma correspondência inteira; ancore com `^` e `$`)                                                                                                                                                                                                                                                                                                                       |
| `match`                     | não         | `any` ou `all`         | `any`    | `any`: uma receita é bloqueada quando qualquer chave listada casa. `all`: só quando todas as chaves listadas casam; dentro de uma chave, basta qualquer um dos valores dela. Qualquer outro valor registra uma linha no log e não seleciona nada, então o arquivo é ignorado                                                                                                                                                                                        |
| `types`                     | não         | lista                  | nenhum   | Na 1.12.2 nomeia tipos de receita: `minecraft:crafting` (com e sem forma), `minecraft:smelting`, um id de ponte como `ie:crusher`, ou um glob como `ie:*`. Com `match` definido como `any`, seleciona tipos inteiros; com `all`, restringe as outras chaves aos tipos listados                                                                                                                                                                                      |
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
| `message`                   | não         | texto ou `card:<id>`   | nenhum   | Mostrado acima da barra de atalhos a um jogador cuja criação esta trava bloqueia. `card:<id>` mostra esse cartão no lugar. No máximo uma vez a cada 2 segundos por jogador e arquivo. Uma trava sem ele bloqueia em silêncio, como antes                                                                                                                                                                                                                            |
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

| Chave             | Obrigatória | Valor                                  | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ----------------- | ----------- | -------------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | não         | lista de strings                       | nenhum  | Ids de mods, namespaces de pacote ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `recipes`         | sim         | objeto                                 | nenhum  | As receitas de criação que a regra cobre, com as mesmas chaves e `match` de [Remoções de receitas](#remoções-de-receitas). Um arquivo que não seleciona receita nenhuma é ignorado e o log avisa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `when`            | não         | objeto                                 | nenhum  | O que quem cria precisa atender, com todas as chaves listadas: as mesmas condições de jogador de [Bloqueios de receitas](#bloqueios-de-receitas) (`tag`, `objective` com `scoreAtLeast`, `gate` e as demais), mais `advancement` e `dimensions` (um nome como `minecraft:the_nether`, ou uma lista; basta um deles)                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `includeScripted` | não         | booleano                               | `false` | `true`: este arquivo também alcança receitas que scripts adicionam tarde. `false`: deixa elas de lado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `result`          | não         | objeto                                 | nenhum  | Alterações no resultado: `count` (1 ou mais, nunca acima do limite da pilha), `copy` (uma lista de `damage`, `enchantments`, `name`, `nbt`) com `from` (o ingrediente de onde vêm: `armor`, `tool`, `weapon`, `book`, um item ou um nome de dicionário de minérios `#`, como na transferência), e `set` (NBT em texto mesclado ao resultado)                                                                                                                                                                                                                                                                                                                                                                                           |
| `remainders`      | não         | objeto                                 | nenhum  | O que um ingrediente deixa na grade: cada chave é um nome de item ou um nome de dicionário de minérios `#`, cada valor é o item deixado para trás, ou uma lista de entradas com um `ingredient`, um item `returns` e um `slot`, `mode`, `amount`, `damage` e `nbt` opcionais, como descreve a tabela depois das regras. `slot` é o índice da grade a partir de 0, linha por linha, o mesmo índice de slot do inventário de criação: 0 a 8 na mesa de criação e 0 a 3 na grade 2x2 do inventário, então o slot 5 não existe ali. A entrada então vale só para esse slot. Sem `slot`, vale para todo slot. Um slot fora da grade que está sendo criada registra uma linha no log com o nome da regra e o slot, e essa entrada é ignorada |
| `ingredients`     | não         | lista de objetos                       | nenhum  | O que a grade precisa ter para a receita casar. Cada entrada precisa de pelo menos uma pilha que case, e todas devem valer. Caso contrário a receita não casa para ninguém, inclusive automação, e nenhum texto de `deny` aparece. As chaves de cada entrada estão na tabela depois das regras                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `hideInViewer`    | não         | booleano                               | `false` | `true`: as receitas que este arquivo abrange ficam ocultas no JEI e no HEI para um jogador cujo `when` falha, e voltam quando ele é cumprido. `false`: continuam listadas. Um `script` em `when` não pode ser avaliado antes de uma criação, então não oculta nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `hide`            | não         | booleano                               | `false` | `true`: o mesmo, e os itens que essas receitas produzem também ficam ocultos, no JEI, no HEI e nas abas criativas. `false`: os itens continuam listados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `tooltip`         | não         | texto                                  | nenhum  | Uma linha acrescentada à dica de um item que este arquivo seleciona por `outputs`, enquanto o jogador está fora de `dimensions` ou não atende ao time ou a um placar que o cliente conhece. As outras chaves de `when` não mostram nenhuma linha                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `deny`            | não         | texto                                  | nenhum  | Mostrado acima da barra de atalhos a um jogador cujo `when` falha, no máximo uma vez a cada 2 segundos por jogador e arquivo. `card:<id>` mostra essa carta no lugar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `script`          | não         | texto                                  | nenhum  | Texto de script inline no lugar de `scriptFile`, nunca os dois. É executado e devolve do mesmo jeito que `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `args`            | não         | objeto                                 | nenhum  | Os valores que o script lê como `args`. Um valor que não é um objeto é registrado no log e ignorado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `include`         | não         | `scripts/<nome>.js` ou uma lista deles | nenhum  | Arquivos de script que rodam antes, no mesmo escopo do script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `scriptFile`      | não         | `scripts/<nome>.js`                    | nenhum  | Um script executado para um jogador que atende a `when`. Ele vê `rdpl`, `player`, `result` (uma cópia da pilha de resultado) e `inputs` (as pilhas da grade, uma lista de cópias). Devolver uma pilha de itens a torna o resultado, devolver `"cancel"` deixa o espaço de resultado vazio, e qualquer outra coisa mantém o resultado e registra um erro                                                                                                                                                                                                                                                                                                                                                                                |

Uma regra pode ter só um script ao lado de `recipes`, sem nenhuma outra chave. Um `when` aceita as mesmas chaves de script, e um script de regra de criação que devolve `"cancel"` recusa a criação. O contrato completo do script está em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

Um jogador que não atende a `when` vê o espaço de resultado vazio numa receita correspondente, na bancada de trabalho e na grade 2x2 do inventário, e `deny` aparece; quem atende cria como de costume. A receita é envolvida, então um clique normal e um clique com shift dão o mesmo resultado, e um cliente vanilla vê isso pela atualização do slot. Uma receita que nenhuma regra seleciona fica intacta. Quando várias regras selecionam uma receita, elas se aplicam na ordem dos arquivos, e a primeira cujo `when` falha encerra a verificação. Criar pela grade de outro mod, pelo JEI e por automação recebe o resultado e os restos alterados, mas não `when`, `deny` nem o script. Uma mesa de criação modded que não usa a atualização de grade vanilla também pula `when`, `deny` e o script, então ela cria a receita para qualquer um. As regras são lidas enquanto o jogo monta as receitas na inicialização. Uma regra editada vale no `/rdplserver reload` para receitas que já tinham regra quando o jogo carregou; uma receita que não tinha nenhuma precisa da opção de config `reload.recipes` ou de um reinício, e `config` `recipes.swaps` definido como `false` desliga a pasta. O log resume isso: `Gave N crafting recipe(s) a craft rule`.

Cada entrada da lista `remainders` recebe estas chaves.

```json
{
  "remainders": [
    { "ingredient": "minecraft:iron_sword", "returns": "self", "mode": "damage", "damage": 2 },
    { "ingredient": "minecraft:stick", "returns": "minecraft:coal", "mode": "fixed", "amount": 1 },
    { "ingredient": "minecraft:water_bucket", "returns": "minecraft:bucket", "slot": 1, "nbt": "{Tag:1b}" }
  ]
}
```

| Chave        | Obrigatória     | Valor                                              | Padrão  | O que faz                                                                                                                                                                                                                                                                  |
| ------------ | --------------- | -------------------------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ingredient` | sim             | nome de item ou nome `#` de dicionário de minérios | nenhum  | O ingrediente ao qual a entrada se aplica                                                                                                                                                                                                                                  |
| `returns`    | no modo `fixed` | nome de item, `self` ou `none`                     | nenhum  | O que fica na grade: um item, `self` para reusar o ingrediente, ou `none` para nada                                                                                                                                                                                        |
| `slot`       | não             | int, 0 ou mais                                     | nenhum  | O slot da grade, como na linha `remainders` da tabela de regras. Sem ele, todo slot                                                                                                                                                                                        |
| `mode`       | não             | `fixed`, `reuse`, `damage`, `none` ou `destroy`    | `fixed` | `fixed` deixa `returns` como está. `reuse` devolve o ingrediente. `damage` devolve ele com `damage` descontado da durabilidade, e o item quebra depois do último uso. `none` e `destroy` não deixam nada. Um modo desconhecido registra um erro no log e vale como `fixed` |
| `amount`     | não             | int, 1 ou mais                                     | `1`     | Quantos ficam                                                                                                                                                                                                                                                              |
| `damage`     | não             | int, 0 ou mais                                     | `1`     | Quanta durabilidade cada criação gasta, no modo `damage`                                                                                                                                                                                                                   |
| `nbt`        | não             | texto SNBT                                         | nenhum  | Mesclado ao que fica                                                                                                                                                                                                                                                       |

Cada entrada de `ingredients` recebe estas chaves.

```json
{
  "ingredients": [
    { "ingredient": "mypack:rune_blade", "slot": 4, "damaged": false, "tag": "{RuneMark:1b}", "count": 1 },
    { "ingredient": "minecraft:water_bucket", "slot": 1, "contains": "water" },
    { "ingredient": "minecraft:coal", "count": 2, "consume": 2 }
  ]
}
```

| Chave        | Obrigatória | Valor                                                   | Padrão   | O que faz                                                                     |
| ------------ | ----------- | ------------------------------------------------------- | -------- | ----------------------------------------------------------------------------- |
| `ingredient` | sim         | nome de item, nome `#` de dicionário de minérios ou `*` | nenhum   | O item que o slot da grade precisa ter, `*` para qualquer item                |
| `slot`       | não         | int, 0 ou mais                                          | nenhum   | O slot da grade, como em `remainders`                                         |
| `damaged`    | não         | booleano                                                | `false`  | `true`: só um item danificado conta                                           |
| `anyDamage`  | não         | booleano                                                | `false`  | `true`: o dano do item não importa                                            |
| `tag`        | não         | texto SNBT                                              | nenhum   | NBT que o item precisa ter                                                    |
| `contains`   | não         | nome de fluido                                          | nenhum   | Um fluido que o item precisa conter                                           |
| `count`      | não         | int, 0 ou mais                                          | `0`      | O menor tamanho de pilha que conta                                            |
| `consume`    | não         | int, 1 ou mais                                          | `1`      | Quantos são consumidos pela criação                                           |
| `nbtMatch`   | não         | `subset` ou `exact`                                     | `subset` | Como `tag` é comparado com o NBT do item, como subconjunto ou casamento exato |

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

Um gerador pode montar os seus arquivos com um script em vez de um molde. O script roda uma vez por correspondência e lê como `match`, com as chaves que os marcadores usam, então `{ingot.name}` é `match.name`. Ele devolve os caminhos e o JSON deles, e `args` e `include` funcionam como em qualquer definição. Um gerador que só usa script grava apenas pastas de assets, e `files` pode ser omitido:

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

`/rdplserver reload` roda os geradores de novo, logo após a varredura do pacote. Uma mudança na saída de `items/`, `blocks/`, `recipes/`, `furnace/` ou `oredict/` precisa de um reinício, e a linha de log `Generators reload: <n> file(s) differ from startup, restart needed` diz quantos arquivos. Outros dados e os assets recarregam ao vivo. Duas linhas em `logs/rdpl.log` mostram o que rodou: `Generators <pass> pass: <n> file(s) from <m> generator(s), <k> skipped` e `Generators <file id>: for_each.recipes matched <n>`.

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

| Chave         | Obrigatória                      | Valor                 | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------- | -------------------------------- | --------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`        | sim, exceto se `food` for `true` | nome de item          | nenhum  | O item, ou o item de um bloco. `:meta` depois do nome escolhe uma variante, `:*` escolhe todas, `#nome` casa com todo item desse nome de dicionário de minérios e `*` casa com todo item. Só uma entrada em `items` o aceita, e uma entrada mais exata nunca esconde uma geral: toda entrada que casa acrescenta as suas linhas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `food`        | não                              | booleano              | `false` | `true`: a entrada casa com todo item de comida, e `item` pode então ser omitido. `false`: só `item` escolhe os itens                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `potion`      | não                              | nome de tipo de poção | nenhum  | Só uma entrada de `items`: as linhas aparecem só numa pilha deste tipo de poção, como `minecraft:strong_healing` ou `minecraft:water`, assim uma garrafa de poção, de respingo ou persistente pode ter linhas por tipo. Omitido, a entrada casa com o que o seu `item` casar. Um nome que não é um tipo de poção pula a entrada e a registra no log                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `enchantment` | sim                              | nome de encantamento  | nenhum  | O encantamento que recebe as linhas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `lines`       | sim                              | lista de textos       | nenhum  | Chaves de idioma ou texto simples, em ordem. Uma entrada de `items` com `clear` ou `regex` pode omitir isso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `shift`       | não                              | booleano              | `false` | `true`: as linhas só aparecem enquanto o jogador segura Shift, então um item pode trazer uma dica curta e o resto sob demanda. `false`: elas sempre aparecem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `position`    | não                              | int, 0 ou mais        | nenhum  | Onde as linhas vão. `0` as põe logo abaixo do nome do item, ou logo abaixo do nome do encantamento numa entrada de encantamento; `1` as põe uma linha mais abaixo. Um número além do fim da dica adiciona as linhas no fim. Omitido, as linhas de item vão por último e as de encantamento vão logo depois do nome. Um número negativo é registrado no log e a entrada é pulada                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `replace`     | não                              | booleano              | `false` | `true`: a primeira linha da entrada toma o lugar da linha que já está em `position`, e as linhas seguintes são adicionadas depois dela. `false`: as linhas são adicionadas sem remover nada. Precisa de `position`: sem ele o log avisa e as linhas são adicionadas no fim. Nada é substituído quando `position` está além do fim da dica                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `when`        | não                              | objeto                | nenhum  | Mostra as linhas só enquanto as verificações valerem. `tag`: tags de estágio, como em [Bloqueios de receitas](#bloqueios-de-receitas). `data`: uma verificação ou uma lista, como em [Dados sincronizados](05-creatures-and-hazards-1.md#dados-sincronizados). `worn`: um item que o jogador que olha veste num slot de armadura ou, com Baubles, num slot de Baubles. `holds`: um item em qualquer das mãos, e um nome de item sozinho também funciona. `advancement`: um id de avanço que o jogador completou. Também `biomes`, `dimension`, as chaves de relógio, `season`, `environments`, `gameMode`, `team`, `notTeam`, `anyTeam` e `dietAtLeast`. Todas as chaves dadas precisam valer, e um item de `worn` ou `holds` aceita `:meta` e `:*` como `item`. Qualquer outra chave é registrada no log e a entrada é pulada |
| `clear`       | não                              | booleano              | `false` | Só uma entrada de `items`. `true`: toda linha da dica, menos o nome do item, é descartada antes, e depois as linhas da entrada são adicionadas como de costume                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `regex`       | não                              | texto                 | nenhum  | Só uma entrada de `items`. Uma expressão regular (sintaxe Java). Toda linha em que ela acha uma correspondência é descartada, nunca o nome do item. Com `replace` em `true`, as linhas da entrada tomam o lugar da primeira linha que casa, e nada é adicionado quando nenhuma linha casa. `position` não é necessário com `regex`. Um padrão inválido é registrado no log com o arquivo, o item e o padrão, e a chave é ignorada                                                                                                                                                                                                                                                                                                                                                                                              |

**Condições que o cliente não consegue testar.** Um `when` que tenha `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, `objective` com `scoreAtLeast`, `luckAtLeast` ou `luckAtMost` não é testável no cliente, então essa entrada é pulada com um erro.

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

- O nome do arquivo é o código do idioma, então `de_de.lang` só muda o alemão. Uma pasta com arquivos de idioma e sem `gate.json` é ignorada, com um aviso. Uma chave do `gate.json` diferente de `requires` é registrada no log como aviso, e o log lista os gates que valem na inicialização.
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

Um slot `worn` faz efeito num item num slot de Baubles, quando quem o veste acerta ou é ferido: `protection` reduz o dano que quem veste recebe (os pontos de todos os encantamentos vestidos somam no máximo 20, cada ponto 4 por cento, como no vanilla), `damage` soma ao que quem veste causa em combate corpo a corpo, e `apply_effect` dá a sua poção em `attack` ou `hurt`. Sem Baubles não faz nada. Um anel vestido que protege contra o fogo e serve em qualquer item:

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

Decide o que um dispensador faz com um item. Um arquivo tem um objeto ou uma lista de objetos.

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:sapling:1" },
  { "item": ["mypack:dust", "#dustIron"], "action": "none", "requires": ["mypack"] },
  { "food": true, "when": { "dimensionIs": "overworld" }, "scriptFile": "scripts/feed.js" }
]
```

| Chave                                     | Tipo            | Padrão                  | O que faz                                                                                                                                                                                                                                                                                                                                           |
| ----------------------------------------- | --------------- | ----------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | texto ou lista  | nenhum                  | O item que o dispensador trata, como `namespace:name`. Cada um é `namespace:name` (todos os metas), `namespace:name:meta` ou `#` e um nome de dicionário de minérios. `*` não é aceito. Um item desconhecido registra uma linha no log com o nome do arquivo e o id, e a entrada é ignorada.                                                        |
| `food`                                    | booleano        | `false`                 | `true`: só itens de comida casam, e sem `item` todo item de comida casa.                                                                                                                                                                                                                                                                            |
| `action`                                  | texto           | nenhum                  | Uma das ações abaixo. Uma desconhecida registra uma linha com o nome do arquivo e pula a entrada. Pode ser omitida quando há um script.                                                                                                                                                                                                             |
| `when`                                    | objeto          | nenhum                  | As chaves do [When](08-game-modes.md#quando) de um cartão, verificadas no dispensador. Quando ele falha, a próxima regra do item é tentada e depois o comportamento que o item tinha antes.                                                                                                                                                         |
| `script`, `scriptFile`, `args`, `include` | como de costume | nenhum                  | [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). O script vê `world`, `pos`, `facing` (um nome), `stack` e `rdpl`. Um valor verdadeiro significa que ele tratou o item e deve diminuir a pilha por conta própria. `false` ou `null` executa `action`. Um script que falha não muda nada e registra uma linha no log. |
| `block`                                   | id de bloco     | o bloco próprio do item | Só `place`. O bloco colocado na frente do dispensador, como `namespace:name` ou `namespace:name:meta`. Um bloco desconhecido pula a entrada.                                                                                                                                                                                                        |
| `entity`                                  | id de entidade  | nenhum                  | Só `shoot`, obrigatório. A entidade criada na frente do dispensador. Um id desconhecido, ou nenhum, pula a entrada.                                                                                                                                                                                                                                 |
| `speed`                                   | número          | `1.1`                   | Só `shoot`. Quão rápido a entidade sai do dispensador.                                                                                                                                                                                                                                                                                              |
| `inaccuracy`                              | número          | `6.0`                   | Só `shoot`. Quanto o tiro pode desviar do reto à frente. `0` voa reto.                                                                                                                                                                                                                                                                              |
| `requires`                                | lista           | nenhum                  | Ids de pacote que precisam estar todos carregados para a entrada valer.                                                                                                                                                                                                                                                                             |

| Ação    | O que o dispensador faz                                                                                                                                          |
| ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `drop`  | Solta um item, como o vanilla faz para um item que não tem comportamento.                                                                                        |
| `place` | Coloca o bloco na frente dele se aquele espaço for substituível, como o ar, e usa um item. Senão, solta o item.                                                  |
| `shoot` | Cria a entidade na frente dele, seguindo o sentido para onde o dispensador está virado, e usa um item.                                                           |
| `fluid` | Coloca na frente dele o fluido que o item guarda, como um balde cheio, e deixa o recipiente vazio no slot. Sem fluido, ou sem espaço substituível, solta o item. |
| `none`  | Não faz nada e mantém a pilha. O dispensador toca o seu som de falha.                                                                                            |

O comportamento da entrada substitui o que o item tinha, inclusive o comportamento próprio de um item do pacote. Quando duas entradas casam com a mesma pilha, a lida por último é tentada primeiro. Uma regra cujo script devolve `false` ou `null` e não tem `action` passa para a próxima regra, e depois para o comportamento que o item tinha antes. Cada recarregamento devolve antes os comportamentos do jogo, então tirar um arquivo restaura os originais.

## Conversões de pistão

*criação, saque e comércio*

`<namespace>/piston_conversions/*.json`

O nome do arquivo no caminho aparece só no log e nada mais o lê, então vários arquivos se acumulam.

Transforma um bloco em outro quando um pistão o empurra: o bloco anda um passo e pousa como o novo bloco. Uma entrada também pode transformar um item largado em outro quando um bloco empurrado se move para o espaço dele. Um arquivo tem um objeto ou uma lista de objetos, cada um com `block` ou `item`.

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2", "minHarvestLevel": 0, "maxPerPush": 1 },
  { "item": "minecraft:reeds", "becomes": { "item": "minecraft:paper" }, "requires": ["mypack"] }
]
```

| Chave                                     | Tipo                  | Padrão | O que faz                                                                                                                                                                                                                                                                                 |
| ----------------------------------------- | --------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | id de bloco           | nenhum | O bloco que um empurrão converte. `namespace:name` cobre todo tipo desse bloco; `namespace:name:meta` cobre só esse meta. Um bloco desconhecido registra uma linha no log e pula a entrada. Dê `block` ou `item`, nunca os dois.                                                          |
| `item`                                    | id de item            | nenhum | O item largado que um empurrão converte, como `namespace:name`, `namespace:name:meta` ou `namespace:name:*` para todo meta.                                                                                                                                                               |
| `becomes`                                 | id de bloco ou objeto | nenhum | Obrigatório. Para um `block`, em que o bloco pousa, como `namespace:name` ou `namespace:name:meta`. Para um `item`, um objeto com as chaves `item` e `count` de [Conversões de explosão](#conversões-de-explosão). Um bloco desconhecido, ou nenhum, registra uma linha e pula a entrada. |
| `minHarvestLevel`                         | número                | nenhum | Só entradas de `block`. O bloco empurrado precisa exigir pelo menos este nível de colheita.                                                                                                                                                                                               |
| `maxPerPush`                              | número                | `0`    | O máximo de conversões que esta entrada faz em um empurrão. `0` é sem limite.                                                                                                                                                                                                             |
| `when`                                    | objeto                | nenhum | As chaves do [When](08-game-modes.md#quando) de um cartão, verificadas onde o bloco empurrado pousa.                                                                                                                                                                                      |
| `script`, `scriptFile`, `args`, `include` | como de costume       | nenhum | [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). Um valor verdadeiro converte; `false` ou uma falha deixa as coisas como estão, e uma falha registra uma linha no log.                                                                                     |
| `requires`                                | lista                 | nenhum | Ids de pacote que precisam estar todos carregados para a entrada valer.                                                                                                                                                                                                                   |

Entradas de `item` e entradas com `maxPerPush`, `when` ou um script rodam só no servidor, então um cliente vê o bloco antigo se mover e o novo quando pousa.

Só um empurrão converte: um pistão pegajoso puxando um bloco de volta o deixa como está. Uma regra com meta vence uma regra para o bloco inteiro, e quando duas entradas nomeiam o mesmo bloco, vale a lida por último. Blocos que o pistão quebra em vez de mover, como flores, não são convertidos, e um item largado só é convertido por uma entrada `item`. O bloco mostra o novo visual enquanto se move, e um mundo salvo no meio de um empurrão guarda o bloco novo. Em um servidor cujos jogadores não têm o pacote, eles veem o bloco antigo se mover e o novo quando pousa. Cada recarregamento começa sem regras, então tirar um arquivo desfaz a conversão. Um carregamento registra `Loaded N piston conversion(s)`.

## Conversões de itens no mundo

*criação, saque e comércio*

`<namespace>/item_in_fluid/*.json`, `<namespace>/burn_conversions/*.json`

O nome do arquivo no caminho aparece só no log e nada mais o lê, então vários arquivos se acumulam.

Um item largado vira outro item, depois de ficar um tempo em um fluido ou no momento em que pega fogo. Cada arquivo tem uma conversão.

Um arquivo `item_in_fluid`:

```json
{ "item": "minecraft:sand", "fluid": "water", "becomes": { "item": "minecraft:clay_ball", "count": 2 }, "ticks": 40 }
```

Um arquivo `item_in_fluid` com várias entradas:

```json
{
  "inputs": [
    { "item": "minecraft:sand", "count": 4 },
    { "item": "minecraft:bucket", "consume": false }
  ],
  "fluid": "lava",
  "fluidConsume": true,
  "ticks": 1,
  "becomes": { "block": "minecraft:glass" }
}
```

Um arquivo `burn_conversions`:

```json
{ "item": "minecraft:log:*", "becomes": { "item": "minecraft:coal:1" }, "ticks": 40, "requires": ["mypack"] }
```

| Chave                                     | Tipo            | Padrão     | O que faz                                                                                                                                                                                                                                                                       |
| ----------------------------------------- | --------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | id de item      | nenhum     | O item largado que converte, como `namespace:name`, `namespace:name:meta`, ou `namespace:name:*` para todo meta. Um item desconhecido registra uma linha no log com o nome do arquivo e o id, e o arquivo é ignorado. Obrigatório, a menos que `inputs` seja informado.         |
| `inputs`                                  | lista           | nenhum     | Só `item_in_fluid`, no lugar de `item`. Objetos com `item`, `count` (`1`) e `consume` (`true`: os itens são consumidos; `false`: só precisam estar ali). Todos devem estar no mesmo espaço de bloco.                                                                            |
| `fluid`                                   | nome de fluido  | nenhum     | Só `item_in_fluid`, obrigatório. O fluido em que o item precisa estar: `water`, `lava`, o nome de um fluido do Forge ou o id do bloco dele. Fluido parado e corrente contam igual. Um nome que não casa com nenhum fluido colocável ignora o arquivo.                           |
| `fluidConsume`                            | booleano        | `false`    | Só `item_in_fluid`. `true`: o bloco de fluido é removido pela conversão.                                                                                                                                                                                                        |
| `ticks`                                   | número          | `20` / `0` | Em `item_in_fluid`, quantos ticks do jogo (20 por segundo) o item precisa ficar no fluido; sair do fluido recomeça a contagem. Em `burn_conversions`, por quanto tempo o item precisa levar dano de fogo antes de converter, `0` de imediato; ele não sofre dano enquanto isso. |
| `becomes`                                 | objeto          | nenhum     | Obrigatório. Em que o item se transforma, com as chaves abaixo.                                                                                                                                                                                                                 |
| `when`                                    | objeto          | nenhum     | As chaves do [When](08-game-modes.md#quando) de um cartão, verificadas onde o item está.                                                                                                                                                                                        |
| `script`, `scriptFile`, `args`, `include` | como de costume | nenhum     | [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). O script vê o item largado como `entity`. Um valor verdadeiro converte; `false` ou uma falha o deixa como está, e uma falha registra uma linha no log.                                          |
| `requires`                                | lista           | nenhum     | Ids de pacote que precisam estar todos carregados para o arquivo valer.                                                                                                                                                                                                         |

| Chave de `becomes` | Tipo        | Padrão | O que faz                                                                                                                                    |
| ------------------ | ----------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`             | id de item  | nenhum | O resultado, como `namespace:name` ou `namespace:name:meta`, com NBT entre chaves depois dele, se precisar. Opcional com `block` ou `fluid`. |
| `count`            | número      | `1`    | Quantos resultados cada item de entrada, ou cada conjunto de `inputs`, dá.                                                                   |
| `block`            | id de bloco | nenhum | Só `item_in_fluid`. O bloco que ocupa o lugar do fluido. Não junto com `fluid`.                                                              |
| `fluid`            | fluido      | nenhum | Só `item_in_fluid`. O fluido que ocupa o lugar do fluido original. Não junto com `block`.                                                    |

Com `block`, `fluid` ou `fluidConsume`, uma conversão acontece por vez e consome um de cada entrada, ou `count` de cada uma em `inputs`.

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

| Chave                                     | Tipo                  | Padrão | O que faz                                                                                                                                                                                                                                                      |
| ----------------------------------------- | --------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | id de bloco           | nenhum | Um bloco que a explosão quebraria. `namespace:name` cobre todo tipo desse bloco; `namespace:name:meta` cobre só esse meta. Um bloco desconhecido registra uma linha no log e pula a entrada. Dê `block` ou `item`, nunca os dois.                              |
| `item`                                    | id de item            | nenhum | Um item largado que a explosão pega, como `namespace:name`, `namespace:name:meta` ou `namespace:name:*` para todo meta. Um item desconhecido registra uma linha no log e pula a entrada.                                                                       |
| `becomes`                                 | id de bloco ou objeto | nenhum | Obrigatório. Para um `block`, o bloco que fica no lugar, como `namespace:name` ou `namespace:name:meta`. Para um `item`, um objeto com as chaves abaixo.                                                                                                       |
| `chance`                                  | número                | `1.0`  | De 0 a 1. A chance de cada bloco apanhado ou pilha largada converter.                                                                                                                                                                                          |
| `when`                                    | objeto                | nenhum | As chaves do [When](08-game-modes.md#quando) de um cartão, verificadas no bloco ou item.                                                                                                                                                                       |
| `script`, `scriptFile`, `args`, `include` | como de costume       | nenhum | [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). Um valor verdadeiro converte; `false` ou uma falha deixa as coisas como estão, e uma falha registra uma linha no log. O script de uma entrada de item vê o item como `entity`. |
| `requires`                                | lista                 | nenhum | Ids de pacote que precisam estar todos carregados para a entrada valer.                                                                                                                                                                                        |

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

Qualquer tabela de saque também pode usar a condição de script e a função de script do próprio RDPL, em um pool injetado ou em qualquer outro lugar.

A condição `rdpl:script` recebe as chaves de um [When](08-game-modes.md#quando) de cartão e as chaves de script, escritas direto na condição. O jogador é quem matou; senão, o mob saqueado é avaliado; senão, a posição. Um erro conta como falso.

```json
{ "condition": "rdpl:script", "tag": "guard", "scriptFile": "scripts/rare_drop.js" }
```

A função `rdpl:script` roda um script na pilha largada. Ele vê `item`, `entity` (o mob saqueado), `player` (quem matou), `pos` e `rdpl`. Uma pilha de item que ele devolve substitui o drop; `false`, `null` ou uma falha o mantém. Precisa de `script` ou `scriptFile`.

```json
{ "function": "rdpl:script", "scriptFile": "scripts/polish.js", "args": { "value": 5 } }
```

Ambos aceitam [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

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
| `script`, `scriptFile`, `args`, `include`                                                                      | não                           | como de costume                                                              | nenhum   | Um script para o arquivo inteiro, rodado depois das remoções e adições: [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição)                                                                                                                                           |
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
