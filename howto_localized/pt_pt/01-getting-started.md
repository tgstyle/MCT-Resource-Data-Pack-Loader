[Índice](../../HOWTO.md#português-portugal) · [← Anterior](00-resource-data-pack-loader.md) · [Seguinte →](02-how-packs-work.md)

# Primeiros passos

## O que é

*primeiros passos*

O Resource Data Pack Loader (RDPL) lê uma única pasta, `rdploader`, e faz três trabalhos:

- **Substituições.** Um ficheiro na pasta substitui aquele que o jogo ou um mod teria carregado. Sem interruptor, sem configuração por mundo, nada para os jogadores ativarem.
- **Conteúdo novo.** As definições em JSON registam blocos, itens, fluidos, biomas, dimensões, poções e aldeões. Sem Java, sem jar.
- **Controlo.** Bloqueia a geração de minérios, biomas, estruturas ou receitas, achata a rocha-mãe, define taxas de spawn, esvazia a Superfície, define os valores predefinidos do mundo.

## Onde ficam os ficheiros

*primeiros passos*

Todos os caminhos deste guia estão escritos a partir de `assets/`, pelo que `<namespace>/blocks/*.json` corresponde a `assets/mypack/blocks/ruby_ore.json` no disco, para um pacote cujo namespace é `mypack`. Cada secção repete o seu próprio caminho por baixo do título, com uma nota sobre o que esse caminho passa a ser.

| Caminho                                                                                         | O que contém                                                                                                                                                                                                                                          |
| ----------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `<namespace>/blocks/*.json`                                                                     | Definições de blocos. [Blocos](03-blocks-and-items-1.md#blocos)                                                                                                                                                                                       |
| `<namespace>/items/*.json`                                                                      | Definições de itens. [Itens](03-blocks-and-items-2.md#itens)                                                                                                                                                                                          |
| `<namespace>/fluids/*.json`                                                                     | Fluidos, com um bloco e um balde. [Fluidos](03-blocks-and-items-2.md#fluidos)                                                                                                                                                                         |
| `<namespace>/fluid_rules/*.json`                                                                | Reações na água e na lava vanilla. [Regras sobre água e lava](03-blocks-and-items-2.md#regras-sobre-água-e-lava)                                                                                                                                      |
| `<namespace>/materials/*.json`                                                                  | Materiais de ferramentas e armaduras. [Materiais, separadores, sons, dicionário de minérios](03-blocks-and-items-2.md#materiais-separadores-sons-dicionário-de-minérios)                                                                              |
| `<namespace>/tabs/*.json`                                                                       | Separadores criativos. [Materiais, separadores, sons, dicionário de minérios](03-blocks-and-items-2.md#materiais-separadores-sons-dicionário-de-minérios)                                                                                             |
| `<namespace>/sounds/*.json`                                                                     | Eventos de som. [Materiais, separadores, sons, dicionário de minérios](03-blocks-and-items-2.md#materiais-separadores-sons-dicionário-de-minérios)                                                                                                    |
| `<namespace>/oredict/*.json`                                                                    | Nomes do dicionário de minérios. [Materiais, separadores, sons, dicionário de minérios](03-blocks-and-items-2.md#materiais-separadores-sons-dicionário-de-minérios)                                                                                   |
| `<namespace>/biomes/*.json`                                                                     | Definições de biomas. [Biomas](06-the-world-1.md#biomas)                                                                                                                                                                                              |
| `<namespace>/worldgen/*.json`                                                                   | O que é gerado e onde. [Entradas de worldgen](07-generating-the-world.md#entradas-de-worldgen)                                                                                                                                                        |
| `<namespace>/caveregions/*.json`                                                                | Regiões com nome pintadas sobre o subsolo. [Regiões de cavernas](06-the-world-2.md#regiões-de-cavernas)                                                                                                                                               |
| `<namespace>/dimensions/*.json`                                                                 | Definições de dimensões. [Dimensões](06-the-world-1.md#dimensões)                                                                                                                                                                                     |
| `<namespace>/celestial/*.json`                                                                  | Sistemas estelares e corpos para o mapa do Galacticraft. [Corpos do Galacticraft](06-the-world-1.md#corpos-do-galacticraft)                                                                                                                           |
| `<namespace>/worldtemplates/*.json`                                                             | As definições de um mundo inteiro num só ficheiro. [Modelos de mundo](06-the-world-1.md#modelos-de-mundo)                                                                                                                                             |
| `<namespace>/worldintro/*.json`                                                                 | Páginas mostradas quando um jogador entra no mundo. [Introdução do mundo](08-game-modes.md#introdução-do-mundo)                                                                                                                                       |
| `<namespace>/gates/*.json`                                                                      | Condições para portais e dimensões. [Portais e passagens](06-the-world-2.md#portais-e-passagens)                                                                                                                                                      |
| `<namespace>/gamerules/*.json`                                                                  | Regras do jogo para mundos novos. [Regras do jogo](06-the-world-1.md#regras-do-jogo)                                                                                                                                                                  |
| `<namespace>/teams/*.json`                                                                      | Lados na tabela de pontuação do vanilla e o que se junta a eles. [Equipas](08-game-modes.md#equipas)                                                                                                                                                  |
| `<namespace>/scoring/*.json`                                                                    | Objetivos, pontos e como termina um jogo. [Pontuação](08-game-modes.md#pontuação)                                                                                                                                                                     |
| `<namespace>/raids/*.json`                                                                      | Vagas que atacam uma aldeia quando um jogador leva um presságio até ela. [Invasões](08-game-modes.md#invasões)                                                                                                                                        |
| `<namespace>/entities/*.json`                                                                   | Variantes de entidades criadas a partir de entidades que já existem. [Variantes de entidades](05-creatures-and-hazards-1.md#variantes-de-entidades)                                                                                                   |
| `<namespace>/hardness/*.json`                                                                   | Tempo de mineração e multiplicadores de explosão para grupos de blocos. [Grupos de dureza](03-blocks-and-items-2.md#grupos-de-dureza)                                                                                                                 |
| `<namespace>/ranks/*.json`                                                                      | Faixas aleatórias que um mob pode sortear ao surgir: vida extra, dano, efeitos, itens largados e uma etiqueta de nome. [Níveis de mobs](05-creatures-and-hazards-1.md#níveis-de-mobs)                                                                 |
| `<namespace>/hearts/*.json`                                                                     | Corações extra que um jogador ganha com progressos, uma dieta variada ou a pontuação de uma equipa, guardados com o jogador, e as formas de os perder de novo. [Recompensas de vida máxima](05-creatures-and-hazards-1.md#recompensas-de-vida-máxima) |
| `<namespace>/orders/*.json`                                                                     | Tarefas que as variantes de entidades fazem para um jogador junto a um baú. [Ordens de trabalho](05-creatures-and-hazards-2.md#ordens-de-trabalho)                                                                                                    |
| `<namespace>/exposures/*.json`                                                                  | Perigos que expõem jogadores perto de blocos com nome, a transportar itens com nome ou em dimensões, biomas, estruturas, regiões de cavernas ou alturas com nome. [Exposições](05-creatures-and-hazards-2.md#exposições)                              |
| `<namespace>/enchanting/*.json`                                                                 | O que a mesa de encantamentos oferece, pede e tira: por encantamento, por item e no total. [Mesa de encantamentos](04-crafting-loot-and-trade.md#mesa-de-encantamentos)                                                                               |
| `<namespace>/sleeping/*.json`                                                                   | Se uma cama define o ponto de spawn, quantos jogadores têm de dormir para saltar a noite e as linhas ditas quando os jogadores adormecem, acordam e chega a manhã. [Dormir](04-crafting-loot-and-trade.md#dormir)                                     |
| `<namespace>/overrides/<target>/<name>.json`                                                    | Propriedades de blocos, itens e tipos de poção existentes, alteradas no local. [Substituições de propriedades](03-blocks-and-items-2.md#substituições-de-propriedades)                                                                                |
| `<namespace>/villages/*.json`                                                                   | Parcelas que as aldeias podem construir. [Parcelas de aldeias](07-generating-the-world.md#parcelas-de-aldeias)                                                                                                                                        |
| `<namespace>/pathintersects/*.json`                                                             | Desenhos pintados onde as estradas das aldeias se cruzam. [Estradas de aldeias](09-control-2.md#estradas-de-aldeias)                                                                                                                                  |
| `<namespace>/structuremaps/*.json`                                                              | Modelos compostos num único edifício grande numa grelha. [Mapas de estruturas](07-generating-the-world.md#mapas-de-estruturas)                                                                                                                        |
| `<namespace>/citymaps/*.json`                                                                   | Uma planta de ruas desenhada a partir da qual uma aldeia é disposta em vez de crescer. [Mapas de disposição de cidades](07-generating-the-world.md#mapas-de-disposição-de-cidades)                                                                    |
| `<namespace>/portalframes/*.json`                                                               | Molduras que um jogador pode construir e acender. [Molduras de portais](06-the-world-2.md#molduras-de-portais)                                                                                                                                        |
| `<namespace>/blastplaster/*.json`                                                               | O que o Blast Plaster faz após uma explosão, por dimensão. [Integração com o Blast Plaster](10-other-mods.md#integração-com-o-blast-plaster)                                                                                                          |
| `<namespace>/structures/*.nbt`                                                                  | Modelos, para rebentos, `imprint` e substituições de mods. [O que podes substituir](02-how-packs-work.md#o-que-podes-substituir)                                                                                                                      |
| `<namespace>/recipes/*.json`                                                                    | Receitas de fabrico, adicionadas ou substituídas. [O que podes substituir](02-how-packs-work.md#o-que-podes-substituir)                                                                                                                               |
| `<namespace>/recipe_removals/*.json`                                                            | Receitas eliminadas por nome, namespace ou resultado. [O que podes substituir](02-how-packs-work.md#o-que-podes-substituir)                                                                                                                           |
| `<namespace>/recipe_swaps/*.json`                                                               | Um item trocado por outro em receitas de fabrico e de cozedura. [Trocas de receitas](04-crafting-loot-and-trade.md#trocas-de-receitas)                                                                                                                |
| `<namespace>/recipe_bridges/*.json`                                                             | Como o RDPL chega à lista de receitas de máquina de outro mod. [Receitas de máquinas](04-crafting-loot-and-trade.md#receitas-de-máquinas)                                                                                                             |
| `<namespace>/machine_recipes/*.json`                                                            | Receitas de máquina acrescentadas ou removidas através de uma ponte. [Receitas de máquinas](04-crafting-loot-and-trade.md#receitas-de-máquinas)                                                                                                       |
| `<namespace>/tinker_materials/*.json`                                                           | Materiais acrescentados ao Tinkers' Construct. [Materiais do Tinkers' Construct](10-other-mods.md#materiais-do-tinkers-construct)                                                                                                                     |
| `<namespace>/infusion_types/*.json`                                                             | Tipos de infusão acrescentados ao Mekanism. [Tipos de infusão do Mekanism](10-other-mods.md#tipos-de-infusão-do-mekanism)                                                                                                                             |
| `<namespace>/recipe_locks/*.json`                                                               | Receitas que continuam fechadas até o jogador obter um progresso. [Bloqueios de receitas](04-crafting-loot-and-trade.md#bloqueios-de-receitas)                                                                                                        |
| `<namespace>/craft_rules/*.json`                                                                | O que certas receitas de fabrico com nome fabricam e deixam na grelha, e quem as pode fabricar. [Regras de fabrico](04-crafting-loot-and-trade.md#regras-de-fabrico)                                                                                  |
| `<namespace>/for_each/*.json`                                                                   | Geradores que escrevem ficheiros de um pacote a partir de um modelo, uma vez por correspondência. [Geradores](04-crafting-loot-and-trade.md#geradores)                                                                                                |
| `<namespace>/spawn_locks/*.json`                                                                | Mobs que não surgem até se cumprirem as condições. [Bloqueios de spawn](05-creatures-and-hazards-1.md#bloqueios-de-spawn)                                                                                                                             |
| `<namespace>/spawn_swaps/*.json`                                                                | Mobs que surgem são trocados por outros, com cópias extra. [Trocas de spawn](05-creatures-and-hazards-1.md#trocas-de-spawn)                                                                                                                           |
| `<namespace>/hurt_rules/*.json`                                                                 | Mobs que atacam outros mobs são cancelados ou executam uma função. [Regras de dano](05-creatures-and-hazards-1.md#regras-de-dano)                                                                                                                     |
| `<namespace>/zones/*.json`                                                                      | Áreas fixas onde os jogadores não podem partir, colocar, usar, abrir nem voar. [Regras de zona](08-game-modes.md#regras-de-zona)                                                                                                                      |
| `<namespace>/schedules/*.json`                                                                  | Uma função executada num temporizador, uma vez ou em repetição, como o servidor. [Agendamentos](05-creatures-and-hazards-1.md#agendamentos)                                                                                                           |
| `<namespace>/scripts/events/*.json`                                                             | Um script executado quando dispara um evento do jogo, como um bloco colocado ou um jogador a entrar. [Scripts](09-control-1.md#scripts)                                                                                                               |
| `<namespace>/scripts/registries/*.json`                                                         | Um script executado enquanto o jogo regista coisas, para adicionar objetos a um registo. [Scripts de registos](09-control-1.md#scripts-de-registos)                                                                                                   |
| `<namespace>/commands/*.json`                                                                   | Comandos que um pacote adiciona, executados por uma função ou um script. [Comandos do pacote](11-reference.md#comandos-do-pacote)                                                                                                                     |
| `<namespace>/syncdata/*.json`                                                                   | Valores com nome guardados para cada jogador e para o mundo, definidos e mostrados por cartas, diálogos, comandos e scripts. [Dados sincronizados](05-creatures-and-hazards-1.md#dados-sincronizados)                                                 |
| `<namespace>/command_guards/*.json`                                                             | Bloqueia outro comando aos jogadores até se cumprir uma condição. [Guardas de comandos](11-reference.md#guardas-de-comandos)                                                                                                                          |
| `<namespace>/item_locks/*.json`                                                                 | Itens ocultos nas listas do jogador até ele obter um progresso. [Bloqueios de itens](04-crafting-loot-and-trade.md#bloqueios-de-itens)                                                                                                                |
| `<namespace>/weights/*.json`                                                                    | Pesos de itens, um limite de carga e escalões de sobrecarga. [Pesos de itens](04-crafting-loot-and-trade.md#pesos-de-itens)                                                                                                                           |
| `<namespace>/disabled/*.json`                                                                   | Blocos e itens retirados de jogo. [Blocos e itens desativados](04-crafting-loot-and-trade.md#blocos-e-itens-desativados)                                                                                                                              |
| `<namespace>/furnace/*.json`                                                                    | Receitas de fornalha adicionadas e removidas. [Receitas de fornalha e combustíveis](04-crafting-loot-and-trade.md#receitas-de-fornalha-e-combustíveis)                                                                                                |
| `<namespace>/tooltips/*.json`                                                                   | Linhas extra de dica de ferramenta. [Dicas de ferramenta](04-crafting-loot-and-trade.md#dicas-de-ferramenta)                                                                                                                                          |
| `<namespace>/fuels/*.json`                                                                      | Tempos de queima. [Receitas de fornalha e combustíveis](04-crafting-loot-and-trade.md#receitas-de-fornalha-e-combustíveis)                                                                                                                            |
| `<namespace>/brewing/*.json`                                                                    | Receitas da bancada de poções. [Poções, tipos de poção e preparação](04-crafting-loot-and-trade.md#poções-tipos-de-poção-e-preparação)                                                                                                                |
| `<namespace>/potions/*.json`                                                                    | Efeitos de poções. [Poções, tipos de poção e preparação](04-crafting-loot-and-trade.md#poções-tipos-de-poção-e-preparação)                                                                                                                            |
| `<namespace>/potion_types/*.json`                                                               | Poções engarrafadas criadas a partir desses efeitos. [Poções, tipos de poção e preparação](04-crafting-loot-and-trade.md#poções-tipos-de-poção-e-preparação)                                                                                          |
| `<namespace>/enchantments/*.json`                                                               | Encantamentos personalizados. [Encantamentos](04-crafting-loot-and-trade.md#encantamentos)                                                                                                                                                            |
| `<namespace>/villagers/*.json`                                                                  | Profissões de aldeões. [Aldeões e trocas](04-crafting-loot-and-trade.md#aldeões-e-trocas)                                                                                                                                                             |
| `<namespace>/trades/*.json`                                                                     | O que as carreiras compram e vendem. [Aldeões e trocas](04-crafting-loot-and-trade.md#aldeões-e-trocas)                                                                                                                                               |
| `<namespace>/loot_tables/*.json`                                                                | Tabelas de saque, substituídas. [O que podes substituir](02-how-packs-work.md#o-que-podes-substituir)                                                                                                                                                 |
| `<namespace>/loot_injections/*.json`                                                            | Grupos acrescentados a tabelas que já existem, escolhidos por tabela, namespace, padrão ou tipo. [Injeções de saque](04-crafting-loot-and-trade.md#injeções-de-saque)                                                                                 |
| `<namespace>/loot_removals/*.json`                                                              | Entradas retiradas ou alteradas numa tabela que já existe, ou a tabela inteira esvaziada. [Remoções de saque](04-crafting-loot-and-trade.md#remoções-de-saque)                                                                                        |
| `<namespace>/block_drops/*.json`                                                                | Itens largados adicionais ou de substituição para blocos que um pacote não possui. [Itens largados por blocos](04-crafting-loot-and-trade.md#itens-largados-por-blocos)                                                                               |
| `<namespace>/breeding/*.json`                                                                   | Alimentos extra em que os animais se reproduzem. [Alimentos de reprodução](04-crafting-loot-and-trade.md#alimentos-de-reprodução)                                                                                                                     |
| `<namespace>/mob_drops/*.json`                                                                  | Itens retirados do que um mob larga, e pilhas acrescentadas a ele. [Itens largados por mobs](04-crafting-loot-and-trade.md#itens-largados-por-mobs)                                                                                                   |
| `<namespace>/anvils/*.json`                                                                     | Encantamentos que uma bigorna aplica a um item com nome, um progresso que ele desbloqueia e um bloqueio até lá. [Trabalho na bigorna](04-crafting-loot-and-trade.md#trabalho-na-bigorna)                                                              |
| `<namespace>/affixes/*.json`                                                                    | Bónus de atributo aleatórios e engastes que um item sorteia na primeira vez que um jogador o segura. [Afixos e engastes](04-crafting-loot-and-trade.md#afixos-e-engastes)                                                                             |
| `<namespace>/gems/*.json`                                                                       | Itens que uma bigorna encaixa num engaste por um bónus de atributo. [Afixos e engastes](04-crafting-loot-and-trade.md#afixos-e-engastes)                                                                                                              |
| `<namespace>/cards/*.json`                                                                      | Cartas no ecrã mostradas por um acionador e as mensagens que este mod diz por si próprio. [Cartas](08-game-modes.md#cartas)                                                                                                                           |
| `<namespace>/dialogs/*.json`                                                                    | Conversa ramificada com uma variante de entidade: nós de texto e respostas que seguem, executam uma função ou mostram uma carta. [Diálogos](08-game-modes.md#diálogos)                                                                                |
| `<namespace>/dice/*.json`                                                                       | Dados do pacote com faces ponderadas, baralhos de cartas, quem ouve um lançamento e o texto dos resultados. [Dados e baralhos](08-game-modes.md#dados-e-baralhos)                                                                                     |
| `<namespace>/games/*.json`                                                                      | Jogos de tabuleiro jogados com mobs como peças: o tabuleiro, as peças e como se movem, e o que paga um resultado. [Jogos de tabuleiro](08-game-modes.md#jogos-de-tabuleiro)                                                                           |
| `<namespace>/veins/*.json`                                                                      | Grupos de blocos que uma ferramenta minera de uma vez, com limite e custo de fome. [Mineração de filões](04-crafting-loot-and-trade.md#mineração-de-filões)                                                                                           |
| `<namespace>/harvests/*.json`                                                                   | Culturas colhidas e replantadas com o botão direito. [Colheita com o botão direito](04-crafting-loot-and-trade.md#colheita-com-o-botão-direito)                                                                                                       |
| `<namespace>/carries/*.json`                                                                    | Blocos e mobs que um jogador agachado apanha e volta a pousar. [Transportar](04-crafting-loot-and-trade.md#transportar)                                                                                                                               |
| `<namespace>/player_loot/*.json`                                                                | Uma tabela de saque lançada quando um jogador morre. [Saque de jogadores](04-crafting-loot-and-trade.md#saque-de-jogadores)                                                                                                                           |
| `<namespace>/soulbound/*.json`                                                                  | Itens que ficam com o jogador após a morte. [Itens vinculados à alma](04-crafting-loot-and-trade.md#itens-vinculados-à-alma)                                                                                                                          |
| `<namespace>/diets/*.json`                                                                      | Regras que fazem um alimento repetido alimentar menos e uma dieta variada alimentar mais. [Variedade alimentar](04-crafting-loot-and-trade.md#variedade-alimentar)                                                                                    |
| `<namespace>/columns/*.json`                                                                    | Sequências de blocos que caem e partem juntamente com os blocos acima do bloco partido pelo jogador. [Colunas que caem](04-crafting-loot-and-trade.md#colunas-que-caem)                                                                               |
| `<namespace>/leaf_decay/*.json`                                                                 | As folhas à volta de um tronco removido decompõem-se num temporizador curto. [Decomposição das folhas](04-crafting-loot-and-trade.md#decomposição-das-folhas)                                                                                         |
| `<namespace>/tree_growth/*.json`                                                                | Os rebentos do vanilla e de outros mods fazem crescer as suas árvores alguns blocos de cada vez. [Regras de crescimento das árvores](04-crafting-loot-and-trade.md#regras-de-crescimento-das-árvores)                                                 |
| `<namespace>/flower_spreads/*.json`                                                             | Flores extra colocadas à volta da relva ou de outro bloco quando se usa pó de osso nele. [Propagação de flores](04-crafting-loot-and-trade.md#propagação-de-flores)                                                                                   |
| `<namespace>/paired_doors/*.json`                                                               | Uma porta ao lado da sua vizinha espelhada abre e fecha com ela. [Portas emparelhadas](04-crafting-loot-and-trade.md#portas-emparelhadas)                                                                                                             |
| `<namespace>/grass_seeds/*.json`                                                                | Sementes adicionadas ou retiradas do que a erva alta deixa cair ao ser partida. [Sementes de erva](03-blocks-and-items-2.md#sementes-de-erva)                                                                                                         |
| `<namespace>/dispenser_behaviors/*.json`                                                        | O que um dispensador faz com um item: largar, colocar, disparar, verter ou nada. [Comportamentos do dispensador](04-crafting-loot-and-trade.md#comportamentos-do-dispensador)                                                                         |
| `<namespace>/piston_conversions/*.json`                                                         | Blocos que se transformam noutros blocos quando um pistão os empurra. [Conversões de pistão](04-crafting-loot-and-trade.md#conversões-de-pistão)                                                                                                      |
| `<namespace>/item_in_fluid/*.json`                                                              | Itens largados que se transformam noutros depois de ficarem num fluido. [Conversões de itens no mundo](04-crafting-loot-and-trade.md#conversões-de-itens-no-mundo)                                                                                    |
| `<namespace>/burn_conversions/*.json`                                                           | Itens largados que se transformam noutros em vez de arder no fogo ou na lava. [Conversões de itens no mundo](04-crafting-loot-and-trade.md#conversões-de-itens-no-mundo)                                                                              |
| `<namespace>/explosion_conversions/*.json`                                                      | Blocos e itens largados que uma explosão transforma noutros em vez de os destruir. [Conversões de explosões](04-crafting-loot-and-trade.md#conversões-de-explosões)                                                                                   |
| `<namespace>/advancements/*.json`                                                               | Progressos. [O que podes substituir](02-how-packs-work.md#o-que-podes-substituir)                                                                                                                                                                     |
| `<namespace>/functions/*.mcfunction`                                                            | Ficheiros de funções. [O que podes substituir](02-how-packs-work.md#o-que-podes-substituir)                                                                                                                                                           |
| `<namespace>/registry_remap/*.json`                                                             | Nomes antigos mapeados para novos. [Renomeações de registo](02-how-packs-work.md#renomeações-de-registo)                                                                                                                                              |
| `<namespace>/texts/*.txt`                                                                       | Ficheiros de texto simples, usados pela introdução do mundo. [Introdução do mundo](08-game-modes.md#introdução-do-mundo)                                                                                                                              |
| `<namespace>/langgates/<name>/gate.json`                                                        | Entradas de idioma que um pacote só carrega enquanto os seus requisitos se cumprem. [Passagens de idioma](04-crafting-loot-and-trade.md#passagens-de-idioma)                                                                                          |
| `<namespace>/models/`, `<namespace>/blockstates/`, `<namespace>/textures/`, `<namespace>/lang/` | As pastas de recursos habituais. [Modelos, blockstates e texturas](03-blocks-and-items-1.md#modelos-blockstates-e-texturas)                                                                                                                           |

## Ler as tabelas

*primeiros passos*

Todos os ficheiros são JSON padrão. Uma entrada de worldgen representativa:

```json
{
  "blocks": [
    { "block": "minecraft:wool", "weight": 80, "properties": { "color": "magenta" } },
    { "block": "mypack:ruby_ore", "weight": 20 }
  ],
  "size": { "min": 4, "max": 12 },
  "attempts": 12,
  "maxTemperature": 0.5,
  "sparse": true,
  "replace": ["minecraft:stone", "minecraft:andesite"],
  "dimensions": [0, -1]
}
```

As tabelas de chaves deste documento indicam se uma chave é obrigatória, o que contém e qual é a predefinição quando é omitida. Os valores não reconhecidos são registados e substituídos pela predefinição; não fazem o jogo falhar. Tipos de valor usados ao longo do documento:

| Quando uma tabela diz                                          | Escreves                                                                                                  |
| -------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------- |
| número inteiro                                                 | `8`                                                                                                       |
| número inteiro, ticks                                          | `100` (20 ticks = 1 segundo)                                                                              |
| número inteiro ou intervalo                                    | `8`, ou `{ "min": 4, "max": 12 }` para sortear entre eles                                                 |
| 0 a 15, 1 a 100 e semelhantes                                  | um inteiro dentro desses limites                                                                          |
| número decimal                                                 | `0.5`                                                                                                     |
| booleano                                                       | `true` ou `false`                                                                                         |
| texto                                                          | `"palavras entre aspas"`                                                                                  |
| nome de bloco, nome de item                                    | `"minecraft:stone"`, com os metadados como terceira parte: `"minecraft:stone:3"`                          |
| `namespace:name`                                               | `"mypack:ruby_ore"`                                                                                       |
| nome de bioma, nome de som, nome de separador                  | a mesma forma `namespace:name` entre aspas                                                                |
| cor hexadecimal                                                | seis dígitos hexadecimais, `"A0C8FF"`, `#` opcional                                                       |
| caminho de textura                                             | `"mypack:blocks/ruby_ore"`                                                                                |
| lista de inteiros                                              | `[0, -1]`                                                                                                 |
| lista de nomes de blocos                                       | `["minecraft:stone", "minecraft:andesite"]`                                                               |
| lista de nomes de biomas                                       | `["minecraft:extreme_hills", "mypack:ruby_hills"]`                                                        |
| lista de tipos do dicionário                                   | `["MOUNTAIN", "FOREST"]`                                                                                  |
| lista de ids de mods ou namespaces de pacotes                  | `["quark", "mypack"]`                                                                                     |
| lista de objetos                                               | `[{ "potion": "minecraft:strength", "amplifier": 1 }]`, com as chaves conforme a tabela do próprio objeto |
| objeto                                                         | `{ "type": "cluster" }`, com as chaves conforme a sua própria tabela                                      |
| objeto de função para bioma, de nome de variante para variante | as chaves são o primeiro elemento, os valores o segundo: `{ "ocean": "mypack:ruby_ocean" }`               |

A maioria das definições aceita também `requires`, uma lista de ids de mods ou namespaces de pacotes que têm de estar presentes, sem o que o ficheiro é ignorado.

## A única regra

*primeiros passos*

Abre o jar, encontra o ficheiro que queres alterar e copia o respetivo caminho a partir de `assets`:

```
assets/minecraft/textures/blocks/iron_ore.png        (no jar do Minecraft)
rdploader/assets/minecraft/textures/blocks/iron_ore.png    (a tua substituição)
```

O caminho a seguir a `assets` é sempre idêntico ao caminho dentro do jar. Nada é renomeado ou movido.

## Organizar pacotes

*primeiros passos*

Os ficheiros soltos funcionam em `rdploader/assets/<namespace>/`. O agrupamento também funciona, como zip. Uma pasta em `rdploader` nunca é um pacote: é ignorada com um aviso no registo, por isso comprime um pacote em zip antes de o colocares ali.

```
rdploader/assets/minecraft/textures/blocks/iron_ore.png
rdploader/MyTextures.zip
```

**Pacotes na pasta errada.** No arranque, antes de ler `rdploader`, o RDPL percorre a pasta `resourcepacks` do jogo e move para `rdploader` todos os zips de pacotes RDPL que encontra. Um zip é um pacote RDPL quando contém ficheiros de definição do RDPL, como `assets/<namespace>/blocks/` ou, num pacote moderno, `data/<namespace>/blocks/`. Um pacote de recursos simples fica onde está. Um zip cujo nome já exista em `rdploader` é deixado no lugar, tal como um pacote RDPL numa pasta; ambos recebem um aviso. Cada movimento é escrito em `logs/rdpl.log`. Um pacote movido deixa de aparecer na lista de pacotes de recursos, e o RDPL carrega-o a partir de `rdploader` daí em diante.

**Prioridade.** Quando dois pacotes contêm o mesmo ficheiro, prefixa os nomes com `RDPL` e um número; os números mais altos carregam depois e ganham:

```
rdploader/RDPL0 BaseTextures.zip
rdploader/RDPL1 SeasonalTextures.zip
rdploader/RDPL9 ModFixes.zip
```

Não diferencia maiúsculas de minúsculas; um espaço, hífen ou sublinhado a seguir ao número é opcional; o prefixo fica oculto no nome apresentado. Um pacote sem prefixo carrega primeiro e perde para qualquer pacote numerado. A prioridade também ordena as entradas de worldgen, o que importa quando um pacote coloca blocos que outro substitui.

**Dentro de um mesmo pacote.** Os namespaces carregam por ordem alfabética; dentro de cada um, primeiro os ficheiros da pasta da versão e depois os do resto do pacote, ordenados por caminho. Dois ficheiros nunca partilham o mesmo caminho, por isso a maior parte do conteúdo não pode colidir dentro de um pacote. O que é nomeado dentro do ficheiro pode: equipas e objetivos de pontuação mantêm a primeira definição e registam um erro, enquanto dados, baralhos, regras do jogo, separadores criativos, regras de colheita, definições do Blast Plaster e renomeações de registo mantêm a última. Um jogo é nomeado apenas pelo seu caminho, por isso o mesmo caminho em dois namespaces mantém o primeiro.

**Desativar um pacote** acrescentando `.disabled` ao nome.

**Um zip para todas as versões.** Um zip pode conter uma pasta `versions/<version>/` para cada versão do Minecraft que serve: `versions/1.12.2/`, `versions/1.20.1/`, `versions/1.21.1/` e, na 26.x, a versão exata em que corre, `versions/26.1.2/`, `versions/26.2/` ou `versions/26.3/`. Cada uma está organizada como a raiz de um pacote dessa versão, `pack.mcmeta` incluído. Um ficheiro na pasta da versão em execução é lido no lugar do ficheiro da raiz que ele representa, no caminho que esta versão lê: na 1.20.1, `assets/mypack/blocks/ruby_ore.json` de uma raiz 1.12.2 é substituído por `versions/1.20.1/data/mypack/blocks/ruby_ore.json`, e o seu `assets/mypack/textures/blocks/ruby_ore.png` por `versions/1.20.1/assets/mypack/textures/block/ruby_ore.png`; na 1.21.1 e na 26.x as pastas de dados do vanilla recebem nomes no singular, por isso um ficheiro `recipes/` da raiz é substituído por um em `recipe/`. A raiz é partilhada por todas as versões, e a pasta de outra versão nunca é lida. Depois de a pasta da versão em execução existir, escrita pela conversão ou pelo autor do pacote, a raiz deixa de ser convertida: os ficheiros da raiz que esta versão lê tal como estão, como os sons, continuam a carregar, e todo o ficheiro da raiz escrito para outra versão que tivesse de ser movido ou reescrito é ignorado, por isso o que o substitui vai na pasta da versão. Coloca na raiz o que todas as versões leem da mesma forma e numa pasta de versão apenas o que difere, e um só zip carrega nas quatro.

**Os pacotes convertem-se entre versões.** Ao carregar um pacote escrito para outra linha, o RDPL converte-o na primeira vez, da mesma forma, escrevendo o que mudou na sua própria pasta `versions/<version>/`, como acima; isto acontece automaticamente no carregamento, incluindo o que um `/rdpl reload` ou `/rdplserver reload` desencadeia, nunca através de um comando próprio. Cada par de versões converte nos dois sentidos, por isso um pacote 1.12.2, 1.20.1, 1.21.1 ou 26.x carrega em qualquer uma das outras. Um pacote 26.3 também carrega em todas as linhas, lido através do formato 26.2 nas mais antigas, e um pacote mais antigo carrega na 26.3. O que um lado tem e o outro não consegue guardar é descartado, e o registo nomeia cada descarte: ao descer da 26.3, entre outros, as funções de densidade de depuração, a exclusão de aquífero e o nível de superfície próprios de um pacote, e os comandos que a 26.2 não tem; ao subir para a 26.3, o `depth` e o `offset` de um alvo de spawn e as chaves de veios de minério do router de ruído. Na 1.12.2, o worldgen vanilla de um pacote moderno, como os seus biomas, características e definições de ruído, e a sua pasta `neoforge` também ficam de fora, uma vez que a 1.12.2 não tem equivalente para nenhum deles.

### Pastas entre parênteses

```
assets/mypack/blocks/(ores)/ruby_ore.json    registers mypack:ruby_ore
assets/mypack/textures/(ores)/ruby.png       is found as textures/ruby.png
```

Uma pasta com o nome entre parênteses ordena os ficheiros sem alterar os ids. É retirada do caminho do id ou da pesquisa em qualquer caminho abaixo de `assets/`, e também acima do namespace.

| Caso                                     | O que acontece                                                                                                                                                                                                                       |
| ---------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `(ores)`                                 | Retirada do caminho                                                                                                                                                                                                                  |
| `(ores`, `a(b)`, `()`, `(a)(b)`          | Uma pasta normal que fica no caminho, com um aviso no log; os ids que não admitem parênteses deitam fora o ficheiro                                                                                                                  |
| Um ficheiro chamado `(ruby).json`        | Só contam as pastas, por isso o nome fica                                                                                                                                                                                            |
| Dois ficheiros que caem no mesmo caminho | É registado um erro e fica o primeiro. Os ficheiros ordenam-se pelo caminho escrito, e `(` vem antes de algarismos, letras, `_`, `-` e `.`, por isso `blocks/(ores)/x.json` tem prioridade sobre `blocks/x.json` e `(a)` sobre `(b)` |
| Um pacote sem `pack_format`              | O formato lê-se dos nomes das pastas, por isso as pastas que mostram o formato ficam fora dos parênteses                                                                                                                             |

## Pacotes de recursos: quem ganha

*primeiros passos*

Por predefinição, os ficheiros do RDPL ficam acima dos pacotes de recursos que um jogador seleciona, por isso um pacote de recursos não os pode substituir. Acrescenta `O` ou `N` a seguir ao prefixo `RDPL` para decidir por pacote:

```
rdploader/RDPLO Branding        ganha sempre; os pacotes de recursos não lhe podem tocar
rdploader/RDPLN BaseTextures    um pacote de recursos pode substituí-lo
rdploader/RDPL1O Seasonal       prioridade e substituição combinadas
```

Os pacotes sem letra seguem a opção de config `overrideResourcePacks`. O `/rdpl list` assinala os pacotes que substituem. A letra tem de terminar o prefixo (seguida de espaço, hífen, sublinhado ou de nada), pelo que `RDPLOverhaul` é um pacote chamado `Overhaul`, não uma indicação `O`.

### A lista de pacotes

Um ficheiro em `assets/<namespace>/packlist/` decide como a lista de pacotes de recursos do jogo trata cada pacote de recursos do cliente, incluindo os do RDPL. Sem ficheiro, a lista comporta-se como sempre se comportou.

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

Um pacote é designado pelo seu id: o nome do ficheiro em `resourcepacks`, com ou sem `file/`, depois `RDPL` e `RDPL (overriding)` para os do RDPL, e `vanilla` para o do jogo. Os pacotes fundem-se na ordem dos pacotes, pelo que um pacote posterior prevalece por chave e por id, e um `defaultPacks` posterior substitui o anterior por completo. As alterações aplicam-se no próximo arranque do jogo.

| Chave do ficheiro | Tipo   | Predefinição | O que faz                                                                                                                                                           |
| ----------------- | ------ | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `defaultPacks`    | lista  | vazio        | Pacotes ativados na primeira vez que o jogo arranca sem nada selecionado. O RDPL regista em `rdploader/config/packlist.seen` que já verificou.                      |
| `reloadFailures`  | número | 0            | Após este número de recarregamentos de recursos falhados numa sessão, a seleção passa a ser `defaultPacks` em vez de ficar vazia. 0 mantém o comportamento do jogo. |
| `packs`           | objeto | vazio        | Definições por id de pacote, abaixo.                                                                                                                                |

| Chave do pacote | Tipo                     | Predefinição | O que faz                                                                                                                                                                                                                          |
| --------------- | ------------------------ | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `title`         | texto ou chave de idioma | -            | Substitui o nome que a lista mostra.                                                                                                                                                                                               |
| `description`   | texto ou chave de idioma | -            | Substitui a descrição que a lista mostra.                                                                                                                                                                                          |
| `compatible`    | true ou false            | `false`      | `true`: Sem aviso de incompatibilidade, e o jogo nunca retira o pacote da seleção por causa do formato. `false`: Aparece o aviso de incompatibilidade, e o jogo pode retirar o pacote da seleção por causa do formato.             |
| `hidden`        | true ou false            | false        | `true`: o pacote fica ativado e não aparece na lista. Isto também o torna obrigatório. `false`: o pacote aparece na lista e pode ser ativado e desativado.                                                                         |
| `required`      | true ou false            | `false`      | `true`: O pacote está sempre ativado e não pode ser desativado. `false`: O pacote pode ser ativado ou desativado.                                                                                                                  |
| `position`      | `top` ou `bottom`        | -            | Onde o pacote fica quando é ativado. Com `fixedPosition`, onde permanece.                                                                                                                                                          |
| `fixedPosition` | true ou false            | `false`      | `true`: O pacote não pode ser movido nem ultrapassado. Isto também o torna obrigatório, dado que o jogo não guarda nenhum pacote fixo. `false`: O pacote pode ser movido e ultrapassado, e `position` apenas define onde ele fica. |

Os pacotes do RDPL e os do jogo ficam sempre ativados; `required: false` não desativa nenhum. Na 1.12.2, `vanilla` aceita apenas `title`, `description` e `hidden`, porque o pacote do jogo não é uma escolha listada aí. A posição dos pacotes do RDPL é decidida apenas pelos níveis `N` e `O`, por isso `position` em `RDPL` ou `RDPL (overriding)` não faz nada e é registado como erro.

---

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](00-resource-data-pack-loader.md) · [Seguinte →](02-how-packs-work.md)
