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

Um pacote tem duas raízes, as mesmas duas de um pacote vanilla. `assets/` guarda o que o cliente desenha e ouve: modelos, blockstates, texturas, ficheiros de idioma, sons e os textos da introdução. `data/` guarda tudo o resto: todas as definições que este mod lê e os ficheiros de dados do vanilla que um pacote substitui. Todos os caminhos neste guia são escritos a partir do namespace, por isso `<namespace>/blocks/*.json` é `data/mypack/blocks/ruby_ore.json` no disco para um pacote cujo namespace é `mypack`, e `<namespace>/models/` é `assets/mypack/models/`. Cada secção repete o seu próprio caminho por baixo do título.

Em `data/`:

| Caminho                                      | O que contém                                                                                                                                                                                                                                        |
| -------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `<namespace>/blocks/*.json`                  | Definições de blocos. [Blocos](03-blocks-and-items-1.md#blocos)                                                                                                                                                                                     |
| `<namespace>/curioslots/*.json`              | Tipos de ranhura do Curios em que um item pode ser usado. [Tipos de ranhura do Curios](03-blocks-and-items-1.md#tipos-de-ranhura-do-curios)                                                                                                         |
| `<namespace>/items/*.json`                   | Definições de itens. [Itens](03-blocks-and-items-1.md#itens)                                                                                                                                                                                        |
| `<namespace>/fluids/*.json`                  | Fluidos, com um bloco e um balde. [Fluidos](03-blocks-and-items-2.md#fluidos)                                                                                                                                                                       |
| `<namespace>/fluid_rules/*.json`             | Reações na água e na lava vanilla. [Regras sobre água e lava](03-blocks-and-items-2.md#regras-sobre-água-e-lava)                                                                                                                                    |
| `<namespace>/materials/*.json`               | Materiais de ferramentas e armaduras. [Materiais, separadores, sons, tags](03-blocks-and-items-2.md#materiais-separadores-sons-tags)                                                                                                                |
| `<namespace>/tabs/*.json`                    | Separadores criativos. [Materiais, separadores, sons, tags](03-blocks-and-items-2.md#materiais-separadores-sons-tags)                                                                                                                               |
| `<namespace>/sounds/*.json`                  | Eventos de som. [Materiais, separadores, sons, tags](03-blocks-and-items-2.md#materiais-separadores-sons-tags)                                                                                                                                      |
| `<namespace>/biomes/*.json`                  | Definições de biomas. [Biomas](06-the-world.md#biomas)                                                                                                                                                                                              |
| `<namespace>/worldgen/*.json`                | O que é gerado, e onde. [Entradas de worldgen](07-generating-the-world.md#entradas-de-worldgen)                                                                                                                                                     |
| `<namespace>/caveregions/*.json`             | Regiões com nome pintadas sobre o subsolo. [Regiões de cavernas](06-the-world.md#regiões-de-cavernas)                                                                                                                                               |
| `<namespace>/dimensions/*.json`              | Definições de dimensões. [Dimensões](06-the-world.md#dimensões)                                                                                                                                                                                     |
| `<namespace>/worldtemplates/*.json`          | As definições de um mundo inteiro num só ficheiro. [Modelos de mundo](06-the-world.md#modelos-de-mundo)                                                                                                                                             |
| `<namespace>/worldintro/*.json`              | Páginas mostradas quando um jogador entra no mundo. [Introdução do mundo](08-game-modes.md#introdução-do-mundo)                                                                                                                                     |
| `<namespace>/gates/*.json`                   | Condições de portais e dimensões. [Portais e passagens](06-the-world.md#portais-e-passagens)                                                                                                                                                        |
| `<namespace>/gamerules/*.json`               | Regras do jogo para mundos novos. [Regras do jogo](06-the-world.md#regras-do-jogo)                                                                                                                                                                  |
| `<namespace>/teams/*.json`                   | Lados na tabela de pontuação do vanilla, e o que se junta a eles. [Equipas](08-game-modes.md#equipas)                                                                                                                                               |
| `<namespace>/scoring/*.json`                 | Objetivos, pontos e como termina uma partida. [Pontuação](08-game-modes.md#pontuação)                                                                                                                                                               |
| `<namespace>/raids/*.json`                   | Vagas que atacam uma aldeia quando um jogador leva um presságio até ela. [Invasões](08-game-modes.md#invasões)                                                                                                                                      |
| `<namespace>/entities/*.json`                | Variantes de entidades criadas a partir de entidades que já existem. [Variantes de entidades](05-creatures-and-hazards.md#variantes-de-entidades)                                                                                                   |
| `<namespace>/hardness/*.json`                | Tempo de mineração e multiplicadores de explosão para grupos de blocos. [Grupos de dureza](03-blocks-and-items-2.md#grupos-de-dureza)                                                                                                               |
| `<namespace>/affixes/*.json`                 | Bónus de atributo aleatórios e engastes que um item sorteia na primeira vez que um jogador o segura. [Afixos e engastes](04-crafting-loot-and-trade.md#afixos-e-engastes)                                                                           |
| `<namespace>/gems/*.json`                    | Itens que uma bigorna encaixa num engaste por um bónus de atributo. [Afixos e engastes](04-crafting-loot-and-trade.md#afixos-e-engastes)                                                                                                            |
| `<namespace>/anvils/*.json`                  | Encantamentos que uma bigorna coloca num item com nome, um progresso que ele desbloqueia e um bloqueio até lá. [Trabalho na bigorna](04-crafting-loot-and-trade.md#trabalho-na-bigorna)                                                             |
| `<namespace>/enchanting/*.json`              | O que a mesa de encantamentos oferece, pede e tira: por encantamento, por item e no total. [Mesa de encantamentos](04-crafting-loot-and-trade.md#mesa-de-encantamentos)                                                                             |
| `<namespace>/sleeping/*.json`                | Se uma cama define o ponto de spawn, quantos jogadores têm de dormir para saltar a noite e as linhas ditas quando os jogadores adormecem, acordam e chega a manhã. [Dormir](04-crafting-loot-and-trade.md#dormir)                                   |
| `<namespace>/cards/*.json`                   | Cartas no ecrã mostradas por um acionador, e as mensagens que este mod diz por si. [Cartas](08-game-modes.md#cartas)                                                                                                                                |
| `<namespace>/dialogs/*.json`                 | Conversa ramificada com uma variante de entidade: nós de texto e respostas que seguem, executam uma função ou mostram uma carta. [Diálogos](08-game-modes.md#diálogos)                                                                              |
| `<namespace>/dice/*.json`                    | Dados do pacote com faces ponderadas, baralhos de cartas, quem ouve um lançamento e a redação dos resultados. [Dados e baralhos](08-game-modes.md#dados-e-baralhos)                                                                                 |
| `<namespace>/games/*.json`                   | Jogos de tabuleiro jogados com mobs como peças: o tabuleiro, as peças e como se movem, e o que paga um resultado. [Jogos de tabuleiro](08-game-modes.md#jogos-de-tabuleiro)                                                                         |
| `<namespace>/ranks/*.json`                   | Faixas aleatórias que um mob pode sortear ao surgir: vida extra, dano, efeitos, itens largados e uma etiqueta de nome. [Níveis de mobs](05-creatures-and-hazards.md#níveis-de-mobs)                                                                 |
| `<namespace>/hearts/*.json`                  | Corações extra que um jogador ganha com progressos, uma dieta variada ou a pontuação de uma equipa, guardados com o jogador, e as formas de os perder de novo. [Recompensas de vida máxima](05-creatures-and-hazards.md#recompensas-de-vida-máxima) |
| `<namespace>/orders/*.json`                  | Tarefas que as variantes de entidades fazem para um jogador num baú. [Ordens de trabalho](05-creatures-and-hazards.md#ordens-de-trabalho)                                                                                                           |
| `<namespace>/exposures/*.json`               | Perigos que expõem jogadores perto de blocos com nome, a transportar itens com nome ou em dimensões, biomas, estruturas, regiões de cavernas ou alturas com nome. [Exposições](05-creatures-and-hazards.md#exposições)                              |
| `<namespace>/overrides/<target>/<name>.json` | Propriedades de blocos, itens e tipos de poção existentes, alteradas no local. [Substituições de propriedades](03-blocks-and-items-2.md#substituições-de-propriedades)                                                                              |
| `<namespace>/villages/*.json`                | Parcelas que uma cidade ou aldeia pode construir. [Parcelas de aldeias](07-generating-the-world.md#parcelas-de-aldeias)                                                                                                                             |
| `<namespace>/pathintersects/*.json`          | Desenhos pintados onde as estradas da aldeia se cruzam. [Estradas de aldeias](09-control-1.md#estradas-de-aldeias)                                                                                                                                  |
| `<namespace>/structuremaps/*.json`           | Modelos compostos num só edifício grande sobre uma grelha. [Mapas de estruturas](07-generating-the-world.md#mapas-de-estruturas)                                                                                                                    |
| `<namespace>/citymaps/*.json`                | Uma planta de ruas desenhada a partir da qual uma cidade é traçada em vez de sorteada. [Mapas de disposição de cidades](07-generating-the-world.md#mapas-de-disposição-de-cidades)                                                                  |
| `<namespace>/portalframes/*.json`            | Molduras que um jogador pode construir e acender. [Molduras de portais](06-the-world.md#molduras-de-portais)                                                                                                                                        |
| `<namespace>/blastplaster/*.json`            | O que o Blast Plaster faz depois de uma explosão, por dimensão. [Integração com o Blast Plaster](10-other-mods.md#integração-com-o-blast-plaster)                                                                                                   |
| `<namespace>/structures/*.nbt`               | Modelos, para rebentos, `imprint` e substituições de mods. [O que podes substituir](02-how-packs-work.md#o-que-podes-substituir)                                                                                                                    |
| `<namespace>/recipes/*.json`                 | Receitas de fabrico, adicionadas ou substituídas. [O que podes substituir](02-how-packs-work.md#o-que-podes-substituir)                                                                                                                             |
| `<namespace>/recipe_removals/*.json`         | Receitas eliminadas por nome, namespace ou resultado. [O que podes substituir](02-how-packs-work.md#o-que-podes-substituir)                                                                                                                         |
| `<namespace>/recipe_swaps/*.json`            | Um item trocado por outro em receitas de fabrico e de cozedura. [Trocas de receitas](04-crafting-loot-and-trade.md#trocas-de-receitas)                                                                                                              |
| `<namespace>/zones/*.json`                   | Áreas fixas onde os jogadores não podem partir, colocar, usar, abrir nem voar. [Regras de zona](08-game-modes.md#regras-de-zona)                                                                                                                    |
| `<namespace>/schedules/*.json`               | Uma função executada num temporizador, uma vez ou em repetição, como o servidor. [Agendamentos](05-creatures-and-hazards.md#agendamentos)                                                                                                           |
| `<namespace>/commands/*.json`                | Comandos de barra próprios, com argumentos tipados, que executam uma função ou um script. [Comandos do pacote](11-reference.md#comandos-do-pacote)                                                                                                  |
| `<namespace>/syncdata/*.json`                | Valores com nome guardados para cada jogador e para o mundo, definidos e mostrados por cartas, diálogos, comandos e scripts. [Dados sincronizados](05-creatures-and-hazards.md#dados-sincronizados)                                                 |
| `<namespace>/command_guards/*.json`          | Bloqueia outro comando aos jogadores até se cumprir uma condição. [Guardas de comandos](11-reference.md#guardas-de-comandos)                                                                                                                        |
| `<namespace>/scripts/events/*.json`          | Um script executado quando dispara um evento do jogo, como um bloco colocado ou um jogador a entrar. [Scripts](09-control-1.md#scripts)                                                                                                             |
| `<namespace>/scripts/registries/*.json`      | Um script executado enquanto o jogo regista coisas, para adicionar objetos a um registo. [Scripts de registo](09-control-1.md#scripts-de-registo)                                                                                                   |
| `<namespace>/item_locks/*.json`              | Itens ocultos nas listas do jogador até ele obter um progresso. [Bloqueios de itens](04-crafting-loot-and-trade.md#bloqueios-de-itens)                                                                                                              |
| `<namespace>/weights/*.json`                 | Pesos de itens, um limite de carga e escalões de sobrecarga. [Pesos de itens](04-crafting-loot-and-trade.md#pesos-de-itens)                                                                                                                         |
| `<namespace>/recipe_locks/*.json`            | Receitas que continuam fechadas até o jogador obter um progresso. [Bloqueios de receitas](04-crafting-loot-and-trade.md#bloqueios-de-receitas)                                                                                                      |
| `<namespace>/craft_rules/*.json`             | O que certas receitas de fabrico com nome fabricam e deixam na grelha, e quem as pode fabricar. [Regras de fabrico](04-crafting-loot-and-trade.md#regras-de-fabrico)                                                                                |
| `<namespace>/for_each/*.json`                | Geradores que escrevem ficheiros do pacote a partir de um modelo, uma vez por correspondência. [Geradores](04-crafting-loot-and-trade.md#geradores)                                                                                                 |
| `<namespace>/spawn_locks/*.json`             | Mobs que não surgem até se cumprirem as condições. [Bloqueios de spawn](05-creatures-and-hazards.md#bloqueios-de-spawn)                                                                                                                             |
| `<namespace>/spawn_swaps/*.json`             | Mobs que surgem como outra coisa, e cópias extra ao lado deles. [Substituições ao nascer](05-creatures-and-hazards.md#substituições-ao-nascer)                                                                                                      |
| `<namespace>/hurt_rules/*.json`              | Mobs que atacam outros mobs são cancelados ou executam uma função. [Regras de dano](05-creatures-and-hazards.md#regras-de-dano)                                                                                                                     |
| `<namespace>/disabled/*.json`                | Blocos e itens retirados de jogo. [Blocos e itens desativados](04-crafting-loot-and-trade.md#blocos-e-itens-desativados)                                                                                                                            |
| `<namespace>/furnace/*.json`                 | Receitas de fornalha adicionadas e removidas. [Receitas de fornalha e combustíveis](04-crafting-loot-and-trade.md#receitas-de-fornalha-e-combustíveis)                                                                                              |
| `<namespace>/tooltips/*.json`                | Linhas extra de dica de ferramenta. [Dicas de ferramenta](04-crafting-loot-and-trade.md#dicas-de-ferramenta)                                                                                                                                        |
| `<namespace>/fuels/*.json`                   | Tempos de queima. [Receitas de fornalha e combustíveis](04-crafting-loot-and-trade.md#receitas-de-fornalha-e-combustíveis)                                                                                                                          |
| `<namespace>/brewing/*.json`                 | Receitas do suporte para poções. [Poções, tipos de poção e preparação](04-crafting-loot-and-trade.md#poções-tipos-de-poção-e-preparação)                                                                                                            |
| `<namespace>/potions/*.json`                 | Efeitos de poções. [Poções, tipos de poção e preparação](04-crafting-loot-and-trade.md#poções-tipos-de-poção-e-preparação)                                                                                                                          |
| `<namespace>/potion_types/*.json`            | Poções engarrafadas criadas a partir desses efeitos. [Poções, tipos de poção e preparação](04-crafting-loot-and-trade.md#poções-tipos-de-poção-e-preparação)                                                                                        |
| `<namespace>/enchantments/*.json`            | Encantamentos personalizados. [Encantamentos](04-crafting-loot-and-trade.md#encantamentos)                                                                                                                                                          |
| `<namespace>/villagers/*.json`               | Profissões de aldeões. [Aldeões e trocas](04-crafting-loot-and-trade.md#aldeões-e-trocas)                                                                                                                                                           |
| `<namespace>/trades/*.json`                  | O que as profissões compram e vendem. [Aldeões e trocas](04-crafting-loot-and-trade.md#aldeões-e-trocas)                                                                                                                                            |
| `<namespace>/loot_tables/*.json`             | Tabelas de saque, substituídas. [O que podes substituir](02-how-packs-work.md#o-que-podes-substituir)                                                                                                                                               |
| `<namespace>/loot_injections/*.json`         | Um grupo acrescentado a uma tabela que já existe. [O que podes substituir](02-how-packs-work.md#o-que-podes-substituir)                                                                                                                             |
| `<namespace>/loot_removals/*.json`           | Entradas retiradas de uma tabela que já existe, ou a tabela inteira esvaziada. [O que podes substituir](02-how-packs-work.md#o-que-podes-substituir)                                                                                                |
| `<namespace>/block_drops/*.json`             | Itens largados extra ou de substituição para blocos que um pacote não possui. [Itens largados por blocos](04-crafting-loot-and-trade.md#itens-largados-por-blocos)                                                                                  |
| `<namespace>/harvests/*.json`                | Culturas colhidas e replantadas com o botão direito. [Colheita com o botão direito](04-crafting-loot-and-trade.md#colheita-com-o-botão-direito)                                                                                                     |
| `<namespace>/veins/*.json`                   | Grupos de blocos que uma ferramenta minera de uma vez, com limite e custo de fome. [Mineração de filões](04-crafting-loot-and-trade.md#mineração-de-filões)                                                                                         |
| `<namespace>/carries/*.json`                 | Blocos e mobs que um jogador agachado apanha e volta a pousar. [Transportar](04-crafting-loot-and-trade.md#transportar)                                                                                                                             |
| `<namespace>/breeding/*.json`                | Alimentos que fazem criar e atraem animais. [Alimentos de reprodução](05-creatures-and-hazards.md#alimentos-de-reprodução)                                                                                                                          |
| `<namespace>/mob_drops/*.json`               | Itens tirados ou acrescentados ao que mobs nomeados largam. [Saques de mobs](04-crafting-loot-and-trade.md#saques-de-mobs)                                                                                                                          |
| `<namespace>/player_loot/*.json`             | Uma tabela de saque lançada quando um jogador morre. [Saque de jogadores](04-crafting-loot-and-trade.md#saque-de-jogadores)                                                                                                                         |
| `<namespace>/soulbound/*.json`               | Itens que ficam com o jogador após a morte. [Itens vinculados à alma](04-crafting-loot-and-trade.md#itens-vinculados-à-alma)                                                                                                                        |
| `<namespace>/diets/*.json`                   | Regras que fazem um alimento repetido alimentar menos e uma dieta variada alimentar mais. [Variedade alimentar](04-crafting-loot-and-trade.md#variedade-alimentar)                                                                                  |
| `<namespace>/columns/*.json`                 | Sequências de blocos que caem e partem juntamente com os blocos acima do bloco partido pelo jogador. [Colunas que caem](04-crafting-loot-and-trade.md#colunas-que-caem)                                                                             |
| `<namespace>/leaf_decay/*.json`              | As folhas ao lado de um bloco que muda decompõem-se após um intervalo curto. [Decomposição das folhas](04-crafting-loot-and-trade.md#decomposição-das-folhas)                                                                                       |
| `<namespace>/tree_growth/*.json`             | Os rebentos do vanilla e de outros mods fazem crescer as suas árvores alguns blocos de cada vez. [Regras de crescimento das árvores](04-crafting-loot-and-trade.md#regras-de-crescimento-das-árvores)                                               |
| `<namespace>/flower_spreads/*.json`          | Flores extra colocadas à volta da relva ou de outro bloco quando se usa pó de osso nele. [Propagação de flores](04-crafting-loot-and-trade.md#propagação-de-flores)                                                                                 |
| `<namespace>/paired_doors/*.json`            | A porta ao lado da sua vizinha espelhada abre e fecha com ela. [Portas emparelhadas](04-crafting-loot-and-trade.md#portas-emparelhadas)                                                                                                             |
| `<namespace>/piston_conversions/*.json`      | Blocos que se transformam noutro bloco quando um pistão os empurra. [Conversões de pistão](04-crafting-loot-and-trade.md#conversões-de-pistão)                                                                                                      |
| `<namespace>/item_in_fluid/*.json`           | Itens largados que se transformam noutro item depois de ficarem num fluido. [Conversões de itens no mundo](04-crafting-loot-and-trade.md#conversões-de-itens-no-mundo)                                                                              |
| `<namespace>/burn_conversions/*.json`        | Itens largados que se transformam noutro item quando ardem. [Conversões de itens no mundo](04-crafting-loot-and-trade.md#conversões-de-itens-no-mundo)                                                                                              |
| `<namespace>/dispenser_behaviors/*.json`     | O que um dispensador faz com um item. [Comportamentos do dispensador](04-crafting-loot-and-trade.md#comportamentos-do-dispensador)                                                                                                                  |
| `<namespace>/explosion_conversions/*.json`   | Blocos e itens largados que uma explosão transforma noutra coisa. [Conversões de explosões](04-crafting-loot-and-trade.md#conversões-de-explosões)                                                                                                  |
| `<namespace>/wandering_traders/*.json`       | Trocas acrescentadas ao comerciante ambulante ou removidas dele. [Comerciante ambulante](04-crafting-loot-and-trade.md#comerciante-ambulante)                                                                                                       |
| `<namespace>/compostables/*.json`            | Itens que um compostor aceita, e a probabilidade de cada um subir o nível dele. [Compostáveis](03-blocks-and-items-2.md#compostáveis)                                                                                                               |
| `<namespace>/grass_seeds/*.json`             | As sementes que partir erva pode deixar cair. [Sementes da erva](03-blocks-and-items-2.md#sementes-da-erva)                                                                                                                                         |
| `<namespace>/advancements/*.json`            | Progressos. [O que podes substituir](02-how-packs-work.md#o-que-podes-substituir)                                                                                                                                                                   |
| `<namespace>/functions/*.mcfunction`         | Ficheiros de funções. [O que podes substituir](02-how-packs-work.md#o-que-podes-substituir)                                                                                                                                                         |
| `<namespace>/tags/<kind>/*.json`             | Tags, no formato do próprio jogo. [Materiais, separadores, sons, tags](03-blocks-and-items-2.md#materiais-separadores-sons-tags)                                                                                                                    |
| `<namespace>/registry_remap/*.json`          | Nomes antigos mapeados para os novos. [Renomeações de registo](02-how-packs-work.md#renomeações-de-registo)                                                                                                                                         |

Em `assets/`:

| Caminho                                                                                         | O que contém                                                                                                                           |
| ----------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `<namespace>/models/`, `<namespace>/blockstates/`, `<namespace>/textures/`, `<namespace>/lang/` | As pastas de recursos habituais. [Modelos, blockstates e texturas](03-blocks-and-items-1.md#modelos-blockstates-e-texturas)            |
| `<namespace>/langgates/<name>/`                                                                 | Entradas de idioma carregadas só enquanto uma condição se verifica. [Portas de idioma](04-crafting-loot-and-trade.md#portas-de-idioma) |
| `<namespace>/sounds.json`                                                                       | O índice de sons que o jogo lê, ao lado das definições de `sounds/` em `data/`                                                         |
| `<namespace>/texts/*.txt`                                                                       | Ficheiros de texto simples, usados pela introdução do mundo. [Introdução do mundo](08-game-modes.md#introdução-do-mundo)               |

A **1.21.1** dá às pastas de dados do vanilla nomes no singular: `loot_table/`, `recipe/`, `advancement/`, `function/`, `structure/`, `tags/item/`, `tags/block/`. Um pacote pode usar qualquer uma das grafias; os nomes no plural acima são lidos como os seus gémeos no singular, por isso um só pacote serve as duas versões.

## Ler as tabelas

*primeiros passos*

Todos os ficheiros são JSON padrão. Uma entrada de worldgen representativa:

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

As tabelas de chaves deste documento indicam se uma chave é obrigatória, o que contém e qual é a predefinição quando é omitida. Os valores não reconhecidos são registados e substituídos pela predefinição; não fazem o jogo falhar. Tipos de valor usados ao longo do documento:

| Quando uma tabela diz                                         | Escreves                                                                                                                                                                                            |
| ------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| número inteiro                                                | `8`                                                                                                                                                                                                 |
| número inteiro, ticks                                         | `100` (20 ticks = 1 segundo)                                                                                                                                                                        |
| número inteiro ou intervalo                                   | `8`, ou `{ "min": 4, "max": 12 }` para sortear entre os dois                                                                                                                                        |
| 0 a 15, 1 a 100 e semelhantes                                 | um inteiro dentro desses limites                                                                                                                                                                    |
| número decimal                                                | `0.5`                                                                                                                                                                                               |
| booleano                                                      | `true` ou `false`                                                                                                                                                                                   |
| texto                                                         | `"palavras entre aspas"`                                                                                                                                                                            |
| nome de bloco, nome de item                                   | `"minecraft:stone"`. Um estado de bloco é o nome com `properties` ao lado: `{ "block": "minecraft:oak_log", "properties": { "axis": "x" } }`                                                        |
| `namespace:name`                                              | `"mypack:ruby_ore"`                                                                                                                                                                                 |
| nome de bioma, nome de som, nome de separador                 | a mesma forma `namespace:name` entre aspas                                                                                                                                                          |
| id de dimensão                                                | `"minecraft:overworld"`, `"minecraft:the_nether"`, `"minecraft:the_end"` ou o `"mypack:verdant"` próprio de um pacote. Os números da 1.12.2 `0`, `-1` e `1` continuam a ser aceites como essas três |
| cor hexadecimal                                               | seis dígitos hexadecimais, `"A0C8FF"`, `#` opcional                                                                                                                                                 |
| caminho de textura                                            | `"mypack:block/ruby_ore"`                                                                                                                                                                           |
| lista de inteiros                                             | `[4, 12]`                                                                                                                                                                                           |
| lista de nomes de blocos                                      | `["minecraft:stone", "minecraft:andesite"]`                                                                                                                                                         |
| lista de nomes de biomas                                      | `["minecraft:windswept_hills", "mypack:ruby_hills"]`                                                                                                                                                |
| lista de tipos de bioma                                       | `["mountain", "forest"]`, as palavras de tipo listadas em [Listas de valores](11-reference.md#listas-de-valores), cada uma a representar uma tag de bioma                                           |
| lista de ids de mods ou namespaces de pacotes                 | `["quark", "mypack"]`                                                                                                                                                                               |
| lista de objetos                                              | `[{ "potion": "minecraft:strength", "amplifier": 1 }]`, chaves segundo a tabela própria desse objeto                                                                                                |
| objeto                                                        | `{ "type": "cluster" }`, chaves segundo a sua própria tabela                                                                                                                                        |
| objeto de papel para bioma, de nome de variante para variante | as chaves são o primeiro elemento, os valores o segundo: `{ "ocean": "mypack:ruby_ocean" }`                                                                                                         |

A maioria das definições aceita também `requires`, uma lista de ids de mods ou namespaces de pacotes que têm de estar presentes, sem o que o ficheiro é ignorado.

## A única regra

*primeiros passos*

Abre o jar, encontra o ficheiro que queres alterar e copia o seu caminho a partir de `assets` ou `data`:

```
assets/minecraft/textures/block/iron_ore.png                 (no jar do Minecraft)
rdploader/assets/minecraft/textures/block/iron_ore.png       (a tua substituição)

data/minecraft/loot_tables/blocks/iron_ore.json              (no jar do Minecraft)
rdploader/data/minecraft/loot_tables/blocks/iron_ore.json    (a tua substituição)
```

O caminho a seguir a `assets` ou `data` é sempre idêntico ao caminho dentro do jar. Nada é renomeado nem movido.

## Organizar pacotes

*primeiros passos*

Os ficheiros soltos funcionam em `rdploader/assets/<namespace>/` e `rdploader/data/<namespace>/`. Agrupar também funciona, como zip. Uma pasta em `rdploader` nunca é um pacote: é ignorada com um aviso no registo, por isso comprime um pacote em zip antes de o colocares lá. Ao comprimir, seleciona o conteúdo e comprime-o, não a pasta que o contém: um zip cujo nível superior é uma pasta a envolver `assets` ou `data` é ignorado, e o registo di-lo.

```
rdploader/assets/minecraft/textures/block/iron_ore.png
rdploader/MyTextures.zip
```

**Pacotes na pasta errada.** No arranque, antes de ler `rdploader`, o RDPL percorre a pasta `resourcepacks` do jogo e a pasta `datapacks` de cada mundo (num servidor dedicado, o mundo que o `level-name` indica) e move para `rdploader` todos os zips de pacotes RDPL que encontra. Um zip é um pacote RDPL quando contém ficheiros de definição do RDPL, como `data/<namespace>/blocks/` ou, num pacote da 1.12.2, `assets/<namespace>/blocks/`. Um pacote de recursos ou de dados simples fica onde está. Um zip cujo nome `rdploader` já contém é deixado onde está, e o mesmo acontece com um pacote RDPL numa pasta; ambos geram um aviso. Cada movimento é escrito em `logs/rdpl.log`. O jogo retira por si um pacote movido da lista de pacotes de recursos ou dos pacotes de dados do mundo, e o RDPL carrega-o a partir de `rdploader` daí em diante.

**Prioridade.** Quando dois pacotes contêm o mesmo ficheiro, prefixa os nomes com `RDPL` e um número; os números mais altos carregam depois e ganham:

```
rdploader/RDPL0 BaseTextures.zip
rdploader/RDPL1 SeasonalTextures.zip
rdploader/RDPL9 ModFixes.zip
```

Não diferencia maiúsculas de minúsculas; um espaço, hífen ou sublinhado a seguir ao número é opcional; o prefixo fica oculto no nome apresentado. Um pacote sem prefixo carrega primeiro e perde para qualquer pacote numerado. A prioridade também ordena as entradas de worldgen, o que importa quando um pacote coloca blocos que outro substitui.

**Dentro de um mesmo pacote.** Os namespaces carregam por ordem alfabética; dentro de cada um, primeiro os ficheiros da pasta de versão, depois os do resto do pacote e por fim os que o RDPL converte de um pacote feito para outra versão do jogo, ordenados por caminho. Dois ficheiros nunca partilham o mesmo caminho, pelo que a maior parte do conteúdo não pode entrar em conflito dentro de um mesmo pacote. O que é nomeado dentro do ficheiro pode: equipas e objetivos de pontuação mantêm a primeira definição e registam um erro, ao passo que os dados, os baralhos, as regras do jogo, as regras de colheita, as definições do Blast Plaster e as renomeações de registo mantêm a última. Um jogo é nomeado apenas pelo caminho, pelo que o mesmo caminho em dois namespaces mantém o primeiro.

**Desativar um pacote** acrescentando `.disabled` ao nome.

**Um zip para todas as versões.** Um zip pode conter uma pasta `versions/<version>/` para cada versão do Minecraft que serve: `versions/1.12.2/`, `versions/1.20.1/`, `versions/1.21.1/` e, na 26.x, a versão exata em que corre, `versions/26.1.2/`, `versions/26.2/`, `versions/26.3/` ou `versions/26.4.1/`. Cada uma está organizada como a raiz de um pacote para essa versão, `pack.mcmeta` incluído. Um ficheiro na pasta da versão em execução é lido no lugar do ficheiro da raiz que ele representa, no caminho que esta versão lê: na 1.20.1, `assets/mypack/blocks/ruby_ore.json` de uma raiz 1.12.2 é substituído por `versions/1.20.1/data/mypack/blocks/ruby_ore.json`, e o seu `assets/mypack/textures/blocks/ruby_ore.png` por `versions/1.20.1/assets/mypack/textures/block/ruby_ore.png`; na 1.21.1 e na 26.x as pastas de dados do vanilla recebem nomes no singular, por isso um ficheiro `recipes/` da raiz é substituído por um em `recipe/`. A raiz é partilhada por todas as versões, e a pasta de outra versão nunca é lida. Depois de a pasta da versão em execução existir, escrita pela conversão ou pelo autor do pacote, a raiz deixa de ser convertida: os ficheiros da raiz que esta versão lê tal como estão, como os sons, continuam a carregar, e todo o ficheiro da raiz escrito para outra versão que tivesse de ser movido ou reescrito é ignorado, por isso o que o substitui vai na pasta da versão. Coloca na raiz o que todas as versões leem da mesma forma e numa pasta de versão apenas o que difere, e um só zip carrega nas quatro.

**Os pacotes convertem-se entre versões.** Carregar um pacote escrito para outra linha converte-o da primeira vez, da mesma forma, escrevendo o que mudou na sua própria pasta `versions/<version>/` como acima; isto acontece automaticamente no carregamento, incluindo o carregamento que um `/rdpl reload` ou um `/rdplserver reload` desencadeia, nunca por um comando próprio. Todos os pares de versões convertem nos dois sentidos, por isso um pacote da 1.12.2, 1.20.1, 1.21.1 ou 26.x carrega em qualquer uma das outras. Um pacote da 26.3 carrega também em todas as linhas, lido pelo formato da 26.2 nas mais antigas, e um pacote mais antigo carrega na 26.3. Um pacote da 26.4.1 carrega também em todas as linhas, lido pelo formato da 26.3 nas mais antigas, e um pacote mais antigo carrega na 26.4.1. O que um lado tem e o outro não consegue guardar é descartado, e o registo nomeia cada descarte: ao descer da 26.3, entre outros, as funções de densidade de depuração, a exclusão de aquíferos e o nível de superfície próprios de um pacote e os comandos que a 26.2 não tem; ao subir para a 26.3, o `depth` e o `offset` de um alvo de spawn e as chaves de filões de minério do noise router; ao descer da 26.4.1, entre outros, o teste `saddle` num predicado de entidade, a largura de um tronco e o componente de comportamento de dispensação; ao subir para a 26.4.1, a temperatura de um fluido e o tamanho da sua densidade. [Chaves que não foram mantidas](11-reference.md#chaves-que-não-foram-mantidas) lista-os a todos.

Um `pack.mcmeta` na raiz do zip é bem-vindo mas não é necessário: o mod apresenta cada pacote ao jogo sob uma entrada própria, com o formato de pacote que o jogo espera, por isso um pacote nunca fica desatualizado por causa de um número de formato. Coloca um `pack.png` ao lado dele para dar um ícone à entrada da pasta. Sem ele, a entrada mostra o ícone do RDPL.

### Pastas entre parênteses

```
assets/mypack/blocks/(ores)/ruby_ore.json    registers mypack:ruby_ore
assets/mypack/textures/(ores)/ruby.png       is found as textures/ruby.png
```

Uma pasta com o nome entre parênteses ordena os ficheiros sem alterar os ids. É retirada do caminho do id ou da pesquisa em qualquer caminho abaixo de `assets/` ou `data/`, e também acima do namespace.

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

Os mesmos níveis aplicam-se aos pacotes de dados. Um pacote marcado com `N` fica por baixo dos pacotes de dados que um mundo traz na sua própria pasta `datapacks`, e um marcado com `O` fica por cima deles.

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

| Chave do ficheiro | Tipo   | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ----------------- | ------ | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `defaultPacks`    | lista  | vazio        | Pacotes ativados na primeira vez que o jogo arranca sem nada selecionado. O RDPL regista em `rdploader/config/packlist.seen` que já verificou.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `reloadFailures`  | número | 0            | Após este número de recarregamentos de recursos falhados numa sessão, a seleção passa a ser `defaultPacks` em vez de ficar vazia. 0 mantém o comportamento do jogo. Na 26.1.2, um pack cujo shader principal não compila faz o cliente falhar no arranque, antes de qualquer alternativa poder correr; é um erro do vanilla que a 26.2 corrigiu. Escolher esse pack no ecrã recupera o jogo em todas as versões. Se os packs mantidos após um recarregamento falhado também falharem, as regras que os mantêm ativos param nessa sessão, e o jogo termina no ecrã-título sem nenhum pack partido; os recarregamentos falhados repetem-se a cada reinício enquanto o pack continuar obrigatório. |
| `packs`           | objeto | vazio        | Definições por id de pacote, abaixo.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |

| Chave do pacote | Tipo                     | Predefinição | O que faz                                                                                                                                                                                                              |
| --------------- | ------------------------ | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `title`         | texto ou chave de idioma | -            | Substitui o nome que a lista mostra.                                                                                                                                                                                   |
| `description`   | texto ou chave de idioma | -            | Substitui a descrição que a lista mostra.                                                                                                                                                                              |
| `compatible`    | true ou false            | `false`      | `true`: Sem aviso de incompatibilidade, e o jogo nunca retira o pacote da seleção por causa do formato. `false`: Aparece o aviso de incompatibilidade, e o jogo pode retirar o pacote da seleção por causa do formato. |
| `hidden`        | true ou false            | `false`      | `true`: O pacote fica ativado e não aparece na lista. Isto também o torna obrigatório. `false`: O pacote aparece na lista e pode ser ativado ou desativado.                                                            |
| `required`      | true ou false            | `false`      | `true`: O pacote está sempre ativado e não pode ser desativado. `false`: O pacote pode ser ativado ou desativado.                                                                                                      |
| `position`      | `top` ou `bottom`        | -            | Onde o pacote fica quando é ativado. Com `fixedPosition`, onde permanece.                                                                                                                                              |
| `fixedPosition` | true ou false            | `false`      | `true`: O pacote não pode ser movido nem ultrapassado. Isto também o torna obrigatório, dado que o jogo não guarda nenhum pacote fixo. `false`: O pacote pode ser movido e ultrapassado como qualquer outro.           |

Os pacotes do RDPL e os do jogo ficam sempre ativados; `required: false` não desativa nenhum. Na 1.12.2, `vanilla` aceita apenas `title`, `description` e `hidden`, porque o pacote do jogo não é uma escolha listada aí. A posição dos pacotes do RDPL é decidida apenas pelos níveis `N` e `O`, por isso `position` em `RDPL` ou `RDPL (overriding)` não faz nada e é registado como erro.

---

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](00-resource-data-pack-loader.md) · [Seguinte →](02-how-packs-work.md)
