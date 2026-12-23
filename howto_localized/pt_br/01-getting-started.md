[Índice](../../HOWTO.md#português-brasil) · [← Anterior](00-resource-data-pack-loader.md) · [Próximo →](02-how-packs-work.md)

# Primeiros passos

## O que é

*primeiros passos*

O Resource Data Pack Loader (RDPL) lê uma única pasta, `rdploader`, e faz três trabalhos:

- **Substituições.** Um arquivo na pasta substitui aquele que o jogo ou um mod teria carregado. Sem alternância, sem configuração por mundo, nada para os jogadores ativarem.
- **Conteúdo novo.** Definições em JSON registram blocos, itens, fluidos, biomas, dimensões, poções e aldeões. Sem Java, sem jar.
- **Controle.** Bloqueie a geração de minérios, biomas, estruturas ou receitas, achate a bedrock, defina taxas de spawn, esvazie o overworld, defina os padrões do mundo.

## Onde os arquivos ficam

*primeiros passos*

Um pacote tem duas raízes, as mesmas duas de um pacote vanilla. `assets/` guarda o que o cliente desenha e ouve: modelos, blockstates, texturas, arquivos de idioma, sons e os textos da introdução. `data/` guarda todo o resto: cada definição que este mod lê e os arquivos de dados do vanilla que um pacote substitui. Todo caminho neste guia é escrito a partir do namespace, então `<namespace>/blocks/*.json` é `data/mypack/blocks/ruby_ore.json` no disco para um pacote cujo namespace é `mypack`, e `<namespace>/models/` é `assets/mypack/models/`. Cada seção repete o próprio caminho abaixo do seu título.

Em `data/`:

| Caminho                                      | O que contém                                                                                                                                                                                                                                      |
| -------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `<namespace>/blocks/*.json`                  | Definições de blocos. [Blocos](03-blocks-and-items-1.md#blocos)                                                                                                                                                                                   |
| `<namespace>/curioslots/*.json`              | Tipos de espaço do Curios em que um item pode ser equipado. [Tipos de espaço do Curios](03-blocks-and-items-1.md#tipos-de-espaço-do-curios)                                                                                                       |
| `<namespace>/items/*.json`                   | Definições de itens. [Itens](03-blocks-and-items-1.md#itens)                                                                                                                                                                                      |
| `<namespace>/fluids/*.json`                  | Fluidos, com um bloco e um balde. [Fluidos](03-blocks-and-items-2.md#fluidos)                                                                                                                                                                     |
| `<namespace>/fluid_rules/*.json`             | Reações na água e na lava vanilla. [Regras sobre água e lava](03-blocks-and-items-2.md#regras-sobre-água-e-lava)                                                                                                                                  |
| `<namespace>/materials/*.json`               | Materiais de ferramentas e armaduras. [Materiais, abas, sons, tags](03-blocks-and-items-2.md#materiais-abas-sons-tags)                                                                                                                            |
| `<namespace>/tabs/*.json`                    | Abas criativas. [Materiais, abas, sons, tags](03-blocks-and-items-2.md#materiais-abas-sons-tags)                                                                                                                                                  |
| `<namespace>/sounds/*.json`                  | Eventos de som. [Materiais, abas, sons, tags](03-blocks-and-items-2.md#materiais-abas-sons-tags)                                                                                                                                                  |
| `<namespace>/biomes/*.json`                  | Definições de biomas. [Biomas](06-the-world.md#biomas)                                                                                                                                                                                            |
| `<namespace>/worldgen/*.json`                | O que é gerado e onde. [Entradas de worldgen](07-generating-the-world.md#entradas-de-worldgen)                                                                                                                                                    |
| `<namespace>/caveregions/*.json`             | Regiões nomeadas pintadas sobre o subsolo. [Regiões de cavernas](06-the-world.md#regiões-de-cavernas)                                                                                                                                             |
| `<namespace>/dimensions/*.json`              | Definições de dimensões. [Dimensões](06-the-world.md#dimensões)                                                                                                                                                                                   |
| `<namespace>/worldtemplates/*.json`          | As configurações de um mundo inteiro em um arquivo. [Modelos de mundo](06-the-world.md#modelos-de-mundo)                                                                                                                                          |
| `<namespace>/worldintro/*.json`              | Páginas exibidas quando um jogador entra no mundo. [Introdução do mundo](08-game-modes.md#introdução-do-mundo)                                                                                                                                    |
| `<namespace>/gates/*.json`                   | Condições para portais e dimensões. [Portais e passagens](06-the-world.md#portais-e-passagens)                                                                                                                                                    |
| `<namespace>/gamerules/*.json`               | Regras do jogo para mundos novos. [Regras do jogo](06-the-world.md#regras-do-jogo)                                                                                                                                                                |
| `<namespace>/teams/*.json`                   | Lados no placar do vanilla e o que se junta a eles. [Equipes](08-game-modes.md#equipes)                                                                                                                                                           |
| `<namespace>/scoring/*.json`                 | Objetivos, pontos e como uma partida termina. [Pontuação](08-game-modes.md#pontuação)                                                                                                                                                             |
| `<namespace>/raids/*.json`                   | Ondas que vão atrás de uma vila quando um jogador leva um presságio até ela. [Invasões](08-game-modes.md#invasões)                                                                                                                                |
| `<namespace>/entities/*.json`                | Variantes de entidades construídas sobre entidades que já existem. [Variantes de entidades](05-creatures-and-hazards.md#variantes-de-entidades)                                                                                                   |
| `<namespace>/hardness/*.json`                | Tempo de mineração e multiplicadores de explosão para grupos de blocos. [Grupos de dureza](03-blocks-and-items-2.md#grupos-de-dureza)                                                                                                             |
| `<namespace>/affixes/*.json`                 | Bônus de atributo aleatórios e engastes que um item sorteia na primeira vez que um jogador o segura. [Afixos e engastes](04-crafting-loot-and-trade.md#afixos-e-engastes)                                                                         |
| `<namespace>/gems/*.json`                    | Itens que uma bigorna encaixa em um engaste por um bônus de atributo. [Afixos e engastes](04-crafting-loot-and-trade.md#afixos-e-engastes)                                                                                                        |
| `<namespace>/anvils/*.json`                  | Encantamentos que uma bigorna coloca em um item nomeado, um avanço que ele concede e um bloqueio até lá. [Trabalho na bigorna](04-crafting-loot-and-trade.md#trabalho-na-bigorna)                                                                 |
| `<namespace>/enchanting/*.json`              | O que a mesa de encantamento oferece, pede e tira: por encantamento, por item e no geral. [Mesa de encantamento](04-crafting-loot-and-trade.md#mesa-de-encantamento)                                                                              |
| `<namespace>/sleeping/*.json`                | Se a cama define o ponto de spawn, quantos jogadores precisam dormir para pular a noite e as falas ditas quando os jogadores dormem, acordam e chega a manhã. [Dormir](04-crafting-loot-and-trade.md#dormir)                                      |
| `<namespace>/cards/*.json`                   | Cartas na tela exibidas por um gatilho e as mensagens que este mod diz por conta própria. [Cartas](08-game-modes.md#cartas)                                                                                                                       |
| `<namespace>/dialogs/*.json`                 | Conversa ramificada com uma variante de entidade: nós de texto e respostas que seguem, executam uma função ou mostram uma carta. [Diálogos](08-game-modes.md#diálogos)                                                                            |
| `<namespace>/dice/*.json`                    | Dados do pacote com faces ponderadas, baralhos de cartas, quem ouve uma rolagem e o texto dos resultados. [Dados e baralhos](08-game-modes.md#dados-e-baralhos)                                                                                   |
| `<namespace>/games/*.json`                   | Jogos de tabuleiro com criaturas como peças: o tabuleiro, as peças e como se movem, e o que um resultado paga. [Jogos de tabuleiro](08-game-modes.md#jogos-de-tabuleiro)                                                                          |
| `<namespace>/ranks/*.json`                   | Faixas aleatórias que um mob pode sortear ao surgir: vida extra, dano, efeitos, itens soltos e uma etiqueta de nome. [Níveis de mobs](05-creatures-and-hazards.md#níveis-de-mobs)                                                                 |
| `<namespace>/hearts/*.json`                  | Corações extras que um jogador ganha com avanços, uma dieta variada ou a pontuação de uma equipe, guardados com o jogador, e as formas de perdê-los de novo. [Recompensas de vida máxima](05-creatures-and-hazards.md#recompensas-de-vida-máxima) |
| `<namespace>/orders/*.json`                  | Trabalhos que variantes de entidade fazem para um jogador em um baú. [Ordens de trabalho](05-creatures-and-hazards.md#ordens-de-trabalho)                                                                                                         |
| `<namespace>/exposures/*.json`               | Perigos que expõem jogadores perto de blocos nomeados, carregando itens nomeados ou em dimensões, biomas, estruturas, regiões de cavernas ou alturas nomeados. [Exposições](05-creatures-and-hazards.md#exposições)                               |
| `<namespace>/overrides/<target>/<name>.json` | Propriedades de blocos, itens e tipos de poção existentes, alteradas no lugar. [Substituições de propriedades](03-blocks-and-items-2.md#substituições-de-propriedades)                                                                            |
| `<namespace>/villages/*.json`                | Terrenos que uma cidade ou vila pode construir. [Terrenos de vilas](07-generating-the-world.md#terrenos-de-vilas)                                                                                                                                 |
| `<namespace>/pathintersects/*.json`          | Desenhos pintados onde as estradas das vilas se cruzam. [Estradas de vilas](09-control-1.md#estradas-de-vilas)                                                                                                                                    |
| `<namespace>/structuremaps/*.json`           | Modelos compostos em uma grande construção sobre uma grade. [Mapas de estruturas](07-generating-the-world.md#mapas-de-estruturas)                                                                                                                 |
| `<namespace>/citymaps/*.json`                | Uma planta de ruas desenhada a partir da qual uma cidade é montada, em vez de sortear uma. [Mapas de layout de cidades](07-generating-the-world.md#mapas-de-layout-de-cidades)                                                                    |
| `<namespace>/portalframes/*.json`            | Molduras que um jogador pode construir e acender. [Molduras de portais](06-the-world.md#molduras-de-portais)                                                                                                                                      |
| `<namespace>/blastplaster/*.json`            | O que o Blast Plaster faz depois de uma explosão, por dimensão. [Integração com Blast Plaster](10-other-mods.md#integração-com-blast-plaster)                                                                                                     |
| `<namespace>/structures/*.nbt`               | Modelos, para mudas, `imprint` e substituições de mods. [O que você pode substituir](02-how-packs-work.md#o-que-você-pode-substituir)                                                                                                             |
| `<namespace>/recipes/*.json`                 | Receitas de criação, adicionadas ou substituídas. [O que você pode substituir](02-how-packs-work.md#o-que-você-pode-substituir)                                                                                                                   |
| `<namespace>/recipe_removals/*.json`         | Receitas removidas por nome, namespace ou resultado. [O que você pode substituir](02-how-packs-work.md#o-que-você-pode-substituir)                                                                                                                |
| `<namespace>/recipe_swaps/*.json`            | Um item trocado por outro em receitas de criação e de cozimento. [Trocas de receitas](04-crafting-loot-and-trade.md#trocas-de-receitas)                                                                                                           |
| `<namespace>/zones/*.json`                   | Áreas fixas onde os jogadores não podem quebrar, colocar, usar, abrir ou voar. [Regras de zona](08-game-modes.md#regras-de-zona)                                                                                                                  |
| `<namespace>/schedules/*.json`               | Uma função executada num temporizador, uma vez ou repetidamente, como o servidor. [Agendamentos](05-creatures-and-hazards.md#agendamentos)                                                                                                        |
| `<namespace>/commands/*.json`                | Comandos de barra próprios, com argumentos tipados, que executam uma função ou um script. [Comandos do pacote](11-reference.md#comandos-do-pacote)                                                                                                |
| `<namespace>/syncdata/*.json`                | Valores nomeados guardados para cada jogador e para o mundo, definidos e mostrados por cartas, diálogos, comandos e scripts. [Dados sincronizados](05-creatures-and-hazards.md#dados-sincronizados)                                               |
| `<namespace>/command_guards/*.json`          | Bloqueia outro comando para os jogadores até que uma condição valha. [Guardas de comando](11-reference.md#guardas-de-comando)                                                                                                                     |
| `<namespace>/scripts/events/*.json`          | Um script executado quando um evento do jogo acontece, como um bloco colocado ou um jogador entrando. [Scripts](09-control-1.md#scripts)                                                                                                          |
| `<namespace>/scripts/registries/*.json`      | Um script executado enquanto o jogo registra coisas, para acrescentar objetos a um registro. [Scripts de registro](09-control-1.md#scripts-de-registro)                                                                                           |
| `<namespace>/item_locks/*.json`              | Itens ocultos nas listas do jogador até ele conquistar um avanço. [Bloqueios de itens](04-crafting-loot-and-trade.md#bloqueios-de-itens)                                                                                                          |
| `<namespace>/weights/*.json`                 | Pesos de itens, um limite de carga e níveis de sobrecarga. [Pesos de itens](04-crafting-loot-and-trade.md#pesos-de-itens)                                                                                                                         |
| `<namespace>/recipe_locks/*.json`            | Receitas que continuam fechadas até o jogador conquistar um avanço. [Bloqueios de receitas](04-crafting-loot-and-trade.md#bloqueios-de-receitas)                                                                                                  |
| `<namespace>/craft_rules/*.json`             | O que as receitas de criação indicadas produzem e deixam na grade, e quem pode criá-las. [Regras de criação](04-crafting-loot-and-trade.md#regras-de-criação)                                                                                     |
| `<namespace>/for_each/*.json`                | Geradores que escrevem arquivos do pacote a partir de um molde, uma vez por correspondência. [Geradores](04-crafting-loot-and-trade.md#geradores)                                                                                                 |
| `<namespace>/spawn_locks/*.json`             | Mobs que não surgem até que as condições sejam cumpridas. [Bloqueios de spawn](05-creatures-and-hazards.md#bloqueios-de-spawn)                                                                                                                    |
| `<namespace>/spawn_swaps/*.json`             | Mobs que surgem como outra coisa, e cópias extras ao lado deles. [Substituições no surgimento](05-creatures-and-hazards.md#substituições-no-surgimento)                                                                                           |
| `<namespace>/hurt_rules/*.json`              | Mobs que ferem outros mobs são cancelados ou executam uma função. [Regras de dano](05-creatures-and-hazards.md#regras-de-dano)                                                                                                                    |
| `<namespace>/disabled/*.json`                | Blocos e itens tirados de jogo. [Blocos e itens desativados](04-crafting-loot-and-trade.md#blocos-e-itens-desativados)                                                                                                                            |
| `<namespace>/furnace/*.json`                 | Receitas de fornalha adicionadas e removidas. [Receitas de fornalha e combustíveis](04-crafting-loot-and-trade.md#receitas-de-fornalha-e-combustíveis)                                                                                            |
| `<namespace>/tooltips/*.json`                | Linhas extras de dica de ferramenta. [Dicas de ferramenta](04-crafting-loot-and-trade.md#dicas-de-ferramenta)                                                                                                                                     |
| `<namespace>/fuels/*.json`                   | Tempos de queima. [Receitas de fornalha e combustíveis](04-crafting-loot-and-trade.md#receitas-de-fornalha-e-combustíveis)                                                                                                                        |
| `<namespace>/brewing/*.json`                 | Receitas do suporte de poções. [Poções, tipos de poção e fermentação](04-crafting-loot-and-trade.md#poções-tipos-de-poção-e-fermentação)                                                                                                          |
| `<namespace>/potions/*.json`                 | Efeitos de poções. [Poções, tipos de poção e fermentação](04-crafting-loot-and-trade.md#poções-tipos-de-poção-e-fermentação)                                                                                                                      |
| `<namespace>/potion_types/*.json`            | Poções engarrafadas construídas a partir desses efeitos. [Poções, tipos de poção e fermentação](04-crafting-loot-and-trade.md#poções-tipos-de-poção-e-fermentação)                                                                                |
| `<namespace>/enchantments/*.json`            | Encantamentos personalizados. [Encantamentos](04-crafting-loot-and-trade.md#encantamentos)                                                                                                                                                        |
| `<namespace>/villagers/*.json`               | Profissões de aldeões. [Aldeões e trocas](04-crafting-loot-and-trade.md#aldeões-e-trocas)                                                                                                                                                         |
| `<namespace>/trades/*.json`                  | O que as profissões compram e vendem. [Aldeões e trocas](04-crafting-loot-and-trade.md#aldeões-e-trocas)                                                                                                                                          |
| `<namespace>/loot_tables/*.json`             | Tabelas de saque, substituídas. [O que você pode substituir](02-how-packs-work.md#o-que-você-pode-substituir)                                                                                                                                     |
| `<namespace>/loot_injections/*.json`         | Um grupo adicionado a uma tabela que já existe. [O que você pode substituir](02-how-packs-work.md#o-que-você-pode-substituir)                                                                                                                     |
| `<namespace>/loot_removals/*.json`           | Entradas tiradas de uma tabela que já existe, ou a tabela inteira esvaziada. [O que você pode substituir](02-how-packs-work.md#o-que-você-pode-substituir)                                                                                        |
| `<namespace>/block_drops/*.json`             | Drops extras ou substitutos para blocos que um pacote não possui. [Drops de blocos](04-crafting-loot-and-trade.md#drops-de-blocos)                                                                                                                |
| `<namespace>/harvests/*.json`                | Plantações colhidas e replantadas com o clique direito. [Colheita com clique direito](04-crafting-loot-and-trade.md#colheita-com-clique-direito)                                                                                                  |
| `<namespace>/veins/*.json`                   | Grupos de blocos que uma ferramenta minera de uma vez, com limite e custo de fome. [Mineração de veios](04-crafting-loot-and-trade.md#mineração-de-veios)                                                                                         |
| `<namespace>/carries/*.json`                 | Blocos e mobs que um jogador agachado pega e coloca de volta. [Carregar](04-crafting-loot-and-trade.md#carregar)                                                                                                                                  |
| `<namespace>/breeding/*.json`                | Comidas que fazem os animais se reproduzirem e os atraem. [Comidas de reprodução](05-creatures-and-hazards.md#alimentos-de-reprodução)                                                                                                            |
| `<namespace>/mob_drops/*.json`               | Itens tirados ou acrescentados ao que mobs nomeados largam. [Saques de mobs](04-crafting-loot-and-trade.md#saques-de-mobs)                                                                                                                        |
| `<namespace>/player_loot/*.json`             | Uma tabela de saque sorteada quando um jogador morre. [Saque de jogadores](04-crafting-loot-and-trade.md#saque-de-jogadores)                                                                                                                      |
| `<namespace>/soulbound/*.json`               | Itens que continuam com o jogador após a morte. [Itens vinculados à alma](04-crafting-loot-and-trade.md#itens-vinculados-à-alma)                                                                                                                  |
| `<namespace>/diets/*.json`                   | Regras que fazem uma comida repetida alimentar menos e uma dieta variada alimentar mais. [Variedade de comida](04-crafting-loot-and-trade.md#variedade-de-comida)                                                                                 |
| `<namespace>/columns/*.json`                 | Sequências de blocos que caem e quebram junto com os blocos acima do bloco quebrado pelo jogador. [Colunas que caem](04-crafting-loot-and-trade.md#colunas-que-caem)                                                                              |
| `<namespace>/leaf_decay/*.json`              | Folhas ao lado de um bloco que muda decompõem após um intervalo curto. [Decomposição de folhas](04-crafting-loot-and-trade.md#decomposição-de-folhas)                                                                                             |
| `<namespace>/tree_growth/*.json`             | Mudas do vanilla e de outros mods crescem as suas árvores alguns blocos por vez. [Regras de crescimento de árvores](04-crafting-loot-and-trade.md#regras-de-crescimento-de-árvores)                                                               |
| `<namespace>/flower_spreads/*.json`          | Flores extras colocadas ao redor da grama ou de outro bloco quando se usa farinha de osso nele. [Propagação de flores](04-crafting-loot-and-trade.md#propagação-de-flores)                                                                        |
| `<namespace>/paired_doors/*.json`            | A porta ao lado da sua vizinha espelhada abre e fecha junto com ela. [Portas pareadas](04-crafting-loot-and-trade.md#portas-pareadas)                                                                                                             |
| `<namespace>/piston_conversions/*.json`      | Blocos que se transformam em outro bloco quando um pistão os empurra. [Conversões de pistão](04-crafting-loot-and-trade.md#conversões-de-pistão)                                                                                                  |
| `<namespace>/item_in_fluid/*.json`           | Itens largados que se transformam em outro item depois de ficar num fluido. [Conversões de itens no mundo](04-crafting-loot-and-trade.md#conversões-de-itens-no-mundo)                                                                            |
| `<namespace>/burn_conversions/*.json`        | Itens largados que se transformam em outro item quando pegam fogo. [Conversões de itens no mundo](04-crafting-loot-and-trade.md#conversões-de-itens-no-mundo)                                                                                     |
| `<namespace>/dispenser_behaviors/*.json`     | O que um dispensador faz com um item. [Comportamentos de dispensador](04-crafting-loot-and-trade.md#comportamentos-de-dispensador)                                                                                                                |
| `<namespace>/explosion_conversions/*.json`   | Blocos e itens largados que uma explosão transforma em outra coisa. [Conversões de explosão](04-crafting-loot-and-trade.md#conversões-de-explosão)                                                                                                |
| `<namespace>/wandering_traders/*.json`       | Trocas adicionadas ao comerciante andarilho ou removidas dele. [Comerciante andarilho](04-crafting-loot-and-trade.md#comerciante-andarilho)                                                                                                       |
| `<namespace>/compostables/*.json`            | Itens que um compostor aceita, e a chance de cada um subir o nível dele. [Compostáveis](03-blocks-and-items-2.md#compostáveis)                                                                                                                    |
| `<namespace>/grass_seeds/*.json`             | As sementes que a grama deixa cair quando é quebrada. [Sementes de grama](03-blocks-and-items-2.md#sementes-de-grama)                                                                                                                             |
| `<namespace>/advancements/*.json`            | Avanços. [O que você pode substituir](02-how-packs-work.md#o-que-você-pode-substituir)                                                                                                                                                            |
| `<namespace>/functions/*.mcfunction`         | Arquivos de função. [O que você pode substituir](02-how-packs-work.md#o-que-você-pode-substituir)                                                                                                                                                 |
| `<namespace>/tags/<kind>/*.json`             | Tags, no formato do próprio jogo. [Materiais, abas, sons, tags](03-blocks-and-items-2.md#materiais-abas-sons-tags)                                                                                                                                |
| `<namespace>/registry_remap/*.json`          | Nomes antigos mapeados para novos. [Renomeações de registro](02-how-packs-work.md#renomeações-de-registro)                                                                                                                                        |

Em `assets/`:

| Caminho                                                                                         | O que contém                                                                                                                    |
| ----------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `<namespace>/models/`, `<namespace>/blockstates/`, `<namespace>/textures/`, `<namespace>/lang/` | As pastas de assets de sempre. [Modelos, blockstates e texturas](03-blocks-and-items-1.md#modelos-blockstates-e-texturas)       |
| `<namespace>/langgates/<name>/`                                                                 | Entradas de idioma carregadas só enquanto uma condição vale. [Portas de idioma](04-crafting-loot-and-trade.md#portas-de-idioma) |
| `<namespace>/sounds.json`                                                                       | O índice de sons que o jogo lê, ao lado das definições de `sounds/` em `data/`                                                  |
| `<namespace>/texts/*.txt`                                                                       | Arquivos de texto simples, usados pela introdução do mundo. [Introdução do mundo](08-game-modes.md#introdução-do-mundo)         |

A **1.21.1** nomeia as pastas de dados do vanilla no singular: `loot_table/`, `recipe/`, `advancement/`, `function/`, `structure/`, `tags/item/`, `tags/block/`. Um pacote pode usar qualquer das grafias ali; os nomes no plural acima são lidos como seus gêmeos no singular, então um mesmo pacote serve às duas versões.

## Lendo as tabelas

*primeiros passos*

Todo arquivo é JSON padrão. Uma entrada de worldgen representativa:

```json
{
  "blocks": [
    { "block": "minecraft:magenta_wool", "weight": 80 },
    { "block": "mypack:ruby_ore", "weight": 20 }
  ],
  "size": { "min": 4, "max": 12 },
  "attempts": 12,
  "maxTemperature": 0.5,
  "sparse": true,
  "replace": ["minecraft:stone", "minecraft:andesite"],
  "dimensions": ["minecraft:overworld", "minecraft:the_nether"]
}
```

As tabelas de chaves neste documento informam se uma chave é obrigatória, o que ela guarda e o padrão quando omitida. Valores não reconhecidos são registrados no log e substituídos pelo padrão; não derrubam o jogo. Tipos de valor usados em todo o guia:

| Quando uma tabela diz                                          | Você escreve                                                                                                                                                                                  |
| -------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| int                                                            | `8`                                                                                                                                                                                           |
| int, ticks                                                     | `100` (20 ticks = 1 segundo)                                                                                                                                                                  |
| int ou intervalo                                               | `8`, ou `{ "min": 4, "max": 12 }` para sortear entre eles                                                                                                                                     |
| 0 a 15, 1 a 100 e similares                                    | um int dentro desses limites                                                                                                                                                                  |
| float                                                          | `0.5`                                                                                                                                                                                         |
| booleano                                                       | `true` ou `false`                                                                                                                                                                             |
| texto                                                          | `"palavras entre aspas"`                                                                                                                                                                      |
| nome de bloco, nome de item                                    | `"minecraft:stone"`. Um estado de bloco é o nome com `properties` ao lado: `{ "block": "minecraft:oak_log", "properties": { "axis": "x" } }`                                                  |
| `namespace:name`                                               | `"mypack:ruby_ore"`                                                                                                                                                                           |
| nome de bioma, nome de som, nome de aba                        | a mesma forma `namespace:name` entre aspas                                                                                                                                                    |
| id de dimensão                                                 | `"minecraft:overworld"`, `"minecraft:the_nether"`, `"minecraft:the_end"` ou o próprio `"mypack:verdant"` de um pacote. Os números `0`, `-1` e `1` da 1.12.2 ainda são aceitos como essas três |
| cor hex                                                        | seis dígitos hexadecimais, `"A0C8FF"`, `#` opcional                                                                                                                                           |
| caminho de textura                                             | `"mypack:block/ruby_ore"`                                                                                                                                                                     |
| lista de ints                                                  | `[4, 12]`                                                                                                                                                                                     |
| lista de nomes de blocos                                       | `["minecraft:stone", "minecraft:andesite"]`                                                                                                                                                   |
| lista de nomes de biomas                                       | `["minecraft:windswept_hills", "mypack:ruby_hills"]`                                                                                                                                          |
| lista de tipos de bioma                                        | `["mountain", "forest"]`, as palavras de tipo listadas em [Listas de valores](11-reference.md#listas-de-valores), cada uma representando uma tag de bioma                                     |
| lista de ids de mods ou namespaces de pacotes                  | `["quark", "mypack"]`                                                                                                                                                                         |
| lista de objetos                                               | `[{ "potion": "minecraft:strength", "amplifier": 1 }]`, chaves conforme a tabela do próprio objeto                                                                                            |
| objeto                                                         | `{ "type": "cluster" }`, chaves conforme a sua própria tabela                                                                                                                                 |
| objeto de função para bioma, de nome de variante para variante | as chaves são o primeiro item, os valores o segundo: `{ "ocean": "mypack:ruby_ocean" }`                                                                                                       |

A maioria das definições também aceita `requires`, uma lista de ids de mods ou namespaces de pacotes que precisam estar presentes, ou o arquivo é ignorado.

## A única regra

*primeiros passos*

Abra o jar, encontre o arquivo que você quer alterar e copie o caminho dele de `assets` ou `data` em diante:

```
assets/minecraft/textures/block/iron_ore.png                 (in the Minecraft jar)
rdploader/assets/minecraft/textures/block/iron_ore.png       (your override)

data/minecraft/loot_tables/blocks/iron_ore.json              (in the Minecraft jar)
rdploader/data/minecraft/loot_tables/blocks/iron_ore.json    (your override)
```

O caminho depois de `assets` ou `data` é sempre idêntico ao caminho dentro do jar. Nada é renomeado ou movido.

## Organizando pacotes

*primeiros passos*

Arquivos soltos funcionam em `rdploader/assets/<namespace>/` e `rdploader/data/<namespace>/`. Agrupar também funciona, como um zip. Uma pasta em `rdploader` nunca é um pacote: ela é ignorada com um aviso no log, então compacte o pacote em zip antes de colocá-lo ali. Ao compactar, selecione o conteúdo e compacte isso, não a pasta que o contém: um zip cujo nível superior é uma pasta envolvendo `assets` ou `data` é ignorado, e o log avisa.

```
rdploader/assets/minecraft/textures/block/iron_ore.png
rdploader/MyTextures.zip
```

**Pacotes na pasta errada.** Na inicialização, antes de ler `rdploader`, o RDPL vasculha a pasta `resourcepacks` do jogo e a pasta `datapacks` de cada mundo (em um servidor dedicado, o mundo que `level-name` nomeia) e move para `rdploader` todo zip de pacote RDPL que encontrar. Um zip é um pacote RDPL quando contém arquivos de definição do RDPL, como `data/<namespace>/blocks/` ou, em um pacote da 1.12.2, `assets/<namespace>/blocks/`. Um pacote de recursos ou de dados comum fica onde está. Um zip cujo nome `rdploader` já contém é deixado no lugar, e o mesmo vale para um pacote RDPL em forma de pasta; os dois geram um aviso. Cada movimentação é registrada em `logs/rdpl.log`. O jogo remove sozinho um pacote movido da lista de pacotes de recursos ou dos pacotes de dados do mundo, e o RDPL passa a carregá-lo de `rdploader`.

**Prioridade.** Quando dois pacotes contêm o mesmo arquivo, prefixe os nomes com `RDPL` e um número; números maiores carregam depois e vencem:

```
rdploader/RDPL0 BaseTextures.zip
rdploader/RDPL1 SeasonalTextures.zip
rdploader/RDPL9 ModFixes.zip
```

Sem diferenciar maiúsculas de minúsculas; um espaço, hífen ou sublinhado depois do número é opcional; o prefixo fica oculto no nome exibido. Um pacote sem prefixo carrega primeiro e perde para qualquer pacote numerado. A prioridade também ordena as entradas de worldgen, o que importa quando um pacote assenta blocos que outro substitui.

**Dentro de um mesmo pacote.** Os namespaces carregam em ordem alfabética; dentro de cada um, primeiro os arquivos da pasta de versão, depois os do restante do pacote e por último os que o RDPL converte de um pacote feito para outra versão do jogo, ordenados por caminho. Dois arquivos nunca compartilham o mesmo caminho, então a maior parte do conteúdo não pode entrar em conflito dentro de um mesmo pacote. O que é nomeado dentro do arquivo pode: equipes e objetivos de pontuação mantêm a primeira definição e registram um erro, enquanto dados, baralhos, regras do jogo, regras de colheita, configurações do Blast Plaster e renomeações de registro mantêm a última. Um jogo é nomeado apenas pelo caminho, então o mesmo caminho em dois namespaces mantém o primeiro.

**Desative um pacote** acrescentando `.disabled` ao nome dele.

**Um zip para todas as versões.** Um zip pode trazer uma pasta `versions/<version>/` para cada versão do Minecraft que atende: `versions/1.12.2/`, `versions/1.20.1/`, `versions/1.21.1/` e, na 26.x, a versão exata em que roda, `versions/26.1.2/`, `versions/26.2/`, `versions/26.3/` ou `versions/26.4.1/`. Cada uma é organizada como a raiz de um pacote daquela versão, `pack.mcmeta` incluído. Um arquivo na pasta da versão em execução é lido no lugar do arquivo da raiz que ele representa, no caminho que esta versão lê: na 1.20.1, `assets/mypack/blocks/ruby_ore.json` de uma raiz 1.12.2 é substituído por `versions/1.20.1/data/mypack/blocks/ruby_ore.json`, e o seu `assets/mypack/textures/blocks/ruby_ore.png` por `versions/1.20.1/assets/mypack/textures/block/ruby_ore.png`; na 1.21.1 e na 26.x as pastas de dados do vanilla recebem nomes no singular, então um arquivo `recipes/` da raiz é substituído por um em `recipe/`. A raiz é compartilhada por todas as versões, e a pasta de outra versão nunca é lida. Depois que a pasta da versão em execução existe, escrita pela conversão ou pelo autor do pacote, a raiz deixa de ser convertida: os arquivos da raiz que esta versão lê como estão, como os sons, continuam carregando, e todo arquivo da raiz escrito para outra versão que precisaria ser movido ou reescrito é ignorado, então o que o substitui vai na pasta da versão. Coloque na raiz o que todas as versões leem igual e só o que difere em uma pasta de versão, e um zip carrega nas quatro.

**Pacotes são convertidos entre versões.** Ao carregar um pacote escrito para outra linha, ele é convertido na primeira vez, do mesmo modo, gravando o que mudou na própria pasta `versions/<version>/` como acima; isso acontece automaticamente no carregamento, inclusive no que um `/rdpl reload` ou `/rdplserver reload` dispara, nunca por um comando próprio. Todo par de versões converte nos dois sentidos, então um pacote da 1.12.2, 1.20.1, 1.21.1 ou 26.x carrega em qualquer das outras. Um pacote da 26.3 também carrega em todas as linhas, lido pelo formato da 26.2 nas mais antigas, e um pacote mais antigo carrega na 26.3. Um pacote da 26.4.1 também carrega em todas as linhas, lido pelo formato da 26.3 nas mais antigas, e um pacote mais antigo carrega na 26.4.1. O que um lado tem e o outro não consegue guardar é descartado, e o log nomeia cada descarte: ao descer da 26.3, entre outros, as funções de densidade de depuração, a exclusão de aquífero e o nível de superfície próprios de um pacote e os comandos que a 26.2 não tem; ao subir para a 26.3, o `depth` e o `offset` de um alvo de spawn e as chaves de veios de minério do noise router; ao descer da 26.4.1, entre outros, o teste `saddle` em um predicado de entidade, a largura do tronco e o componente de comportamento de dispensa; ao subir para a 26.4.1, a temperatura de um fluido e o tamanho da sua densidade. [Chaves que não foram mantidas](11-reference.md#chaves-que-não-foram-mantidas) lista todos.

Um `pack.mcmeta` na raiz do zip é bem-vindo, mas não necessário: o mod apresenta todos os pacotes ao jogo sob uma única entrada própria, com o formato de pacote que o jogo espera, então um pacote nunca fica defasado por causa de um número de formato. Coloque um `pack.png` ao lado dele para dar um ícone à entrada da pasta. Sem um, a entrada mostra o ícone do RDPL.

### Pastas entre parênteses

```
assets/mypack/blocks/(ores)/ruby_ore.json    registers mypack:ruby_ore
assets/mypack/textures/(ores)/ruby.png       is found as textures/ruby.png
```

Uma pasta com nome entre parênteses ordena os arquivos sem mudar os ids deles. Ela sai do caminho do id ou da busca em qualquer caminho abaixo de `assets/` ou `data/`, e também acima do namespace.

| Caso                                    | O que acontece                                                                                                                                                                                                                 |
| --------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `(ores)`                                | Sai do caminho                                                                                                                                                                                                                 |
| `(ores`, `a(b)`, `()`, `(a)(b)`         | Uma pasta comum que continua no caminho, com um aviso no log; ids que não aceitam parênteses descartam o arquivo                                                                                                               |
| Um arquivo chamado `(ruby).json`        | Só as pastas contam, então o nome permanece                                                                                                                                                                                    |
| Dois arquivos que caem no mesmo caminho | Um erro é registrado no log e o primeiro é mantido. Os arquivos são ordenados pelo caminho escrito, e `(` vem antes de dígitos, letras, `_`, `-` e `.`, então `blocks/(ores)/x.json` vence `blocks/x.json` e `(a)` vence `(b)` |
| Um pacote sem `pack_format`             | O formato é lido dos nomes das pastas, então mantenha fora dos parênteses as pastas que mostram o formato dele                                                                                                                 |

## Pacotes de recursos: quem vence

*primeiros passos*

Por padrão, os arquivos do RDPL ficam acima dos pacotes de recursos que um jogador seleciona, então um pacote de recursos não pode substituí-los. Acrescente `O` ou `N` depois do prefixo `RDPL` para decidir por pacote:

```
rdploader/RDPLO Branding        always wins; resource packs cannot touch it
rdploader/RDPLN BaseTextures    a resource pack can override it
rdploader/RDPL1O Seasonal       priority and override combined
```

Pacotes sem letra seguem a opção de configuração `overrideResourcePacks`. `/rdpl list` marca os pacotes que substituem. A letra precisa terminar o prefixo (seguida de espaço, hífen, sublinhado ou nada), então `RDPLOverhaul` é um pacote chamado `Overhaul`, não um sinalizador `O`.

Os mesmos níveis valem para pacotes de dados. Um pacote marcado com `N` fica abaixo dos pacotes de dados que um mundo carrega na própria pasta `datapacks`, e um marcado com `O` fica acima deles.

### A lista de pacotes

Um arquivo em `assets/<namespace>/packlist/` define como a lista de pacotes de recursos do jogo trata cada pacote de recursos do cliente, inclusive os do RDPL. Sem um arquivo, a lista se comporta como sempre se comportou.

```json
{
  "defaultPacks": ["Faithful.zip"],
  "reloadFailures": 2,
  "packs": {
    "Faithful.zip": { "title": "Faithful", "description": "Shipped with this pack", "compatible": true, "position": "bottom" },
    "Branding.zip": { "hidden": true },
    "Core.zip": { "required": true, "fixedPosition": true, "position": "top" },
    "RDPL": { "title": "My Pack Content" }
  }
}
```

Um pacote é identificado pelo seu id: o nome do arquivo em `resourcepacks`, com ou sem `file/`, depois `RDPL` e `RDPL (overriding)` para os do RDPL, e `vanilla` para o do jogo. Os pacotes são mesclados na ordem dos pacotes, então um pacote posterior prevalece por chave e por id, e um `defaultPacks` posterior substitui o anterior por inteiro. As mudanças valem na próxima vez que o jogo for iniciado.

| Chave do arquivo | Tipo   | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ---------------- | ------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `defaultPacks`   | lista  | vazio  | Pacotes ativados na primeira vez que o jogo inicia sem nada selecionado. O RDPL registra em `rdploader/config/packlist.seen` que já fez essa verificação.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `reloadFailures` | número | 0      | Depois de tantas falhas no recarregamento de recursos em uma sessão, a seleção passa a ser `defaultPacks` em vez de ficar vazia. 0 mantém o comportamento do jogo. Na 26.1.2, um pack cujo shader principal falha ao compilar derruba o cliente na inicialização, antes que qualquer alternativa possa rodar; é um bug do vanilla que a 26.2 corrigiu. Escolher esse pack na tela recupera o jogo em todas as versões. Se os packs mantidos após um recarregamento com falha também falharem, as regras que os mantêm ligados param naquela sessão, e o jogo termina na tela-título sem nenhum pack quebrado; os recarregamentos com falha se repetem a cada reinício enquanto o pack continuar obrigatório. |
| `packs`          | objeto | vazio  | Configurações por id de pacote, abaixo.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |

| Chave do pacote | Tipo                     | Padrão | O que faz                                                                                                                                                                                                          |
| --------------- | ------------------------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `title`         | texto ou chave de idioma | -      | Substitui o nome que a lista mostra.                                                                                                                                                                               |
| `description`   | texto ou chave de idioma | -      | Substitui a descrição que a lista mostra.                                                                                                                                                                          |
| `compatible`    | true ou false            | false  | `true`: Sem aviso de incompatibilidade, e o jogo nunca tira o pacote da seleção por causa do formato. `false`: Aparece o aviso de incompatibilidade, e o jogo pode tirar o pacote da seleção por causa do formato. |
| `hidden`        | true ou false            | false  | `true`: O pacote continua ativado e não aparece na lista. Isso também o torna obrigatório. `false`: O pacote aparece na lista e pode ser ligado ou desligado.                                                      |
| `required`      | true ou false            | false  | `true`: O pacote fica sempre ativado e não pode ser desligado. `false`: O pacote pode ser ligado ou desligado.                                                                                                     |
| `position`      | `top` ou `bottom`        | -      | Onde o pacote entra quando é ativado. Com `fixedPosition`, onde ele fica.                                                                                                                                          |
| `fixedPosition` | true ou false            | false  | `true`: O pacote não pode ser movido nem ultrapassado. Isso também o torna obrigatório, já que o jogo não salva nenhum pacote fixo. `false`: O pacote pode ser movido e ultrapassado como qualquer outro.          |

Os pacotes do RDPL e os do jogo sempre ficam ativados; `required: false` não desliga nenhum deles. Na 1.12.2, `vanilla` aceita apenas `title`, `description` e `hidden`, pois o pacote do jogo não é uma opção listada ali. A posição dos pacotes do RDPL é decidida apenas pelos níveis `N` e `O`, então `position` em `RDPL` ou `RDPL (overriding)` não faz nada e é registrado como erro.

---

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](00-resource-data-pack-loader.md) · [Próximo →](02-how-packs-work.md)
