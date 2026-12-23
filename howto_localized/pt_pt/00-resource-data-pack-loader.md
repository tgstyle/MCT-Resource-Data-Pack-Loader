[Índice](../../HOWTO.md#português-portugal) · [Seguinte →](01-getting-started.md)

# Resource Data Pack Loader

**Uma pasta que substitui tudo o que o Minecraft ou um mod fornece, define conteúdo novo a partir de JSON e controla o que é gerado, em todos os mundos, em clientes e servidores, sem nada para os jogadores ativarem.**

Quinze exemplos funcionais. Coloca qualquer um deles diretamente em `rdploader` e vê como cada ficheiro está escrito.

- [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip) cobre a maioria das funcionalidades, blocos, itens, biomas, uma dimensão, um modelo de mundo e todas as formas de worldgen.
- [RDPLExampleOrePackVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleOrePackVoid.zip) transforma a Superfície num vazio, com worldgen suspensa no ar, uma forma por faixa de altura, para que cada uma seja fácil de ver isoladamente.
- [RDPLExampleVeinShapes.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapes.zip) coloca três filões de minério numa Superfície normal, um por padrão de filão (simples, em faixas e em tubo), cada um com níveis rico, normal e pobre e alguns blocos marcadores à superfície, por cima, para orientar a prospeção.
- [RDPLExampleVeinShapesVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapesVoid.zip) suspende os mesmos três padrões de filão num vazio, para que cada forma possa ser vista por inteiro.
- [RDPLExampleDeepWorld.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleDeepWorld.zip) transforma a Superfície num mundo rubic com 256 blocos de mundo gerado abaixo do vanilla e 128 acima dele: a mistura de pedra profunda, cavernas de ruído modernas, ravinas, filões de minério em faixas, três regiões de cavernas para descer e ilhas flutuantes no alto, recortadas pelo mesmo ruído.
- [RDPLExampleContainers.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleContainers.zip) adiciona blocos e itens transportáveis que guardam um inventário, em todos os tamanhos, de três ranhuras até ao maior permitido, com uma tabela de saque, o modelo do baú tingido a partir da folha vanilla, todas as texturas desenhadas como mapas de píxeis e duas bolsas que podem ser usadas no Baubles.
- [RDPLExampleMegaCity32.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity32.zip) cria um mundo superplano com uma única aldeia deliberadamente enorme, crescida até mil parcelas e fixada na origem, com as ruas decoradas como estradas de betão, passeios, linhas centrais tracejadas e candeeiros, esgotos sob as ruas, duas linhas de metro com estações por baixo delas e uma linha férrea a atravessar a cidade, e os edifícios compostos a partir de mapas de estruturas em quatro tamanhos e três fachadas, em vez de casas vanilla.
- [RDPLExampleMegaCity64.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity64.zip) é essa mesma cidade num mundo rubic com o teto em 512 e as nuvens elevadas para 384, de modo que as torres se erguem 256 blocos acima da rua, e cada bairro sorteia uma profundidade de bloco de 16, 32 ou 64, para que uma grelha grossa se misture com uma fina. A cidade não tem limite: cada bairro do mundo é uma cidade por si só, e as ruas continuam para onde quer que vás.
- [RDPLExampleCityCustomMap.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleCityCustomMap.zip) desenha essa mesma cidade a partir de um mapa de cidade, em vez de a sortear: uma grelha de caracteres com 48 blocos por célula, com uma paleta que dá nome a ruas, praças, vielas e escolhas ponderadas de edifícios, de modo que a planta dos quarteirões é traçada à mão.
- [MCTKamikazeDemo.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/MCTKamikazeDemo.zip) coloca quatro fações umas contra as outras numa arena de rocha-mãe sob noite permanente: cada lado é uma equipa real da tabela de pontuação do vanilla à qual os seus mobs se juntam ao aparecer, um lado pontua por cada mob de outro lado que mata, uma ronda termina numa carta ao fim de dois minutos e três rondas formam um jogo.
- [RDPLExampleRaid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleRaid.zip) monta um mundo plano em redor de uma aldeia cujo poço é um pavilhão com um sino e dá ao jogador um Mau Presságio ao entrar: cinco vagas de illagers vanilla, uma bruxa e os Saqueadores, Capitães da Invasão, Lançadores de Machado e Devastadores do próprio pacote, o presságio e o Herói da Aldeia como efeitos do próprio pacote com ícones em mapa de píxeis, uma bebida que traz o presságio de volta e as funções que terminam a invasão.
- [RDPLExampleGalacticraft.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGalacticraft.zip) requer o Galacticraft e coloca um sistema estelar próprio no mapa estelar, com um planeta alcançado por um foguetão de nível 2 que tem céu, gravidade, duração do dia, meteorologia e atmosfera próprios, um planeta para apenas observar e nunca aterrar e, com o GalaxySpace, um planeta de gelo em torno de Tau Ceti.
- [RDPLExampleGameHall.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGameHall.zip) transforma um mundo plano numa sala de jogos: dados ponderados do próprio pacote, um baralho de mobs que se baralha sozinho e um baralho da sorte que fica vazio até ser baralhado, um Copo de Dados que lança 2d6 com um clique direito, um Duelo de dados por turnos contra a Casa que resolve um empate com um sorteio de desempate, e xadrez e damas jogados com mobs contra o computador.
- [RDPLExampleColony.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleColony.zip) constrói sozinho um estaleiro de trabalho quando fechas a introdução e põe aldeões a executar todo o tipo de ordem de trabalho: um mineiro cujo alcance cresce com a picareta, um lenhador que guarda o que corta, um agricultor que mantém um stock permanente de trigo e um carregador que transporta pedregulho, cada ordem aberta por uma placa, uma ferramenta, uma contratação ou um baú de stock.
- [RDPLExampleScripts.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleScripts.zip) mostra todas as formas de script num pequeno santuário: entradas de evento com scripts em linha e em ficheiro para os seis eventos, cada filtro, `every`, eventos que um script cancela, dois itens que executam um script ao serem usados, e quase tudo o que o `rdpl` alcança, desde dados guardados e fases até pontuações, cartas e uma estrutura.
---

## Índice

**Primeiros passos**
- [O que é](01-getting-started.md#o-que-é)
- [Onde ficam os ficheiros](01-getting-started.md#onde-ficam-os-ficheiros)
- [Ler as tabelas](01-getting-started.md#ler-as-tabelas)
- [A única regra](01-getting-started.md#a-única-regra)
- [Organizar pacotes](01-getting-started.md#organizar-pacotes)
  - [Pastas entre parênteses](01-getting-started.md#pastas-entre-parênteses)
- [Pacotes de recursos: quem ganha](01-getting-started.md#pacotes-de-recursos-quem-ganha)
  - [A lista de pacotes](01-getting-started.md#a-lista-de-pacotes)

**Como funcionam os pacotes**
- [Como funcionam as definições](02-how-packs-work.md#como-funcionam-as-definições)
- [O que podes substituir](02-how-packs-work.md#o-que-podes-substituir)
- [Pacotes do lado do servidor](02-how-packs-work.md#pacotes-do-lado-do-servidor)
- [Renomeações de registo](02-how-packs-work.md#renomeações-de-registo)
- [API de mods](02-how-packs-work.md#api-de-mods)
- [Pacotes escritos para 1.20.1, 1.21.1 e 26.x](02-how-packs-work.md#pacotes-escritos-para-1201-1211-e-26x)

**Blocos e itens**
- [Blocos](03-blocks-and-items-1.md#blocos)
- [Plantas altas](03-blocks-and-items-1.md#plantas-altas)
- [Contentores](03-blocks-and-items-1.md#contentores)
- [Sinos](03-blocks-and-items-1.md#sinos)
- [Rotas](03-blocks-and-items-1.md#rotas)
- [Modelos, blockstates e texturas](03-blocks-and-items-1.md#modelos-blockstates-e-texturas)
- [Blockstates por tipo](03-blocks-and-items-1.md#blockstates-por-tipo)
- [Fazer o vanilla tratar bem o teu bloco](03-blocks-and-items-1.md#fazer-o-vanilla-tratar-bem-o-teu-bloco)
- [Itens](03-blocks-and-items-2.md#itens)
  - [Itens derivados](03-blocks-and-items-2.md#itens-derivados)
- [Fogos de artifício](03-blocks-and-items-2.md#fogos-de-artifício)
- [Fluidos](03-blocks-and-items-2.md#fluidos)
- [Materiais, separadores, sons, dicionário de minérios](03-blocks-and-items-2.md#materiais-separadores-sons-dicionário-de-minérios)
- [Substituições de propriedades](03-blocks-and-items-2.md#substituições-de-propriedades)
- [Grupos de dureza](03-blocks-and-items-2.md#grupos-de-dureza)
- [Sementes de erva](03-blocks-and-items-2.md#sementes-de-erva)

**Fabrico, saque e comércio**
- [Blocos e itens desativados](04-crafting-loot-and-trade.md#blocos-e-itens-desativados)
- [Bloqueios de itens](04-crafting-loot-and-trade.md#bloqueios-de-itens)
- [Pesos de itens](04-crafting-loot-and-trade.md#pesos-de-itens)
- [Receitas de fornalha e combustíveis](04-crafting-loot-and-trade.md#receitas-de-fornalha-e-combustíveis)
- [Remoções de receitas](04-crafting-loot-and-trade.md#remoções-de-receitas)
- [Trocas de receitas](04-crafting-loot-and-trade.md#trocas-de-receitas)
- [Receitas de máquinas](04-crafting-loot-and-trade.md#receitas-de-máquinas)
- [Bloqueios de receitas](04-crafting-loot-and-trade.md#bloqueios-de-receitas)
- [Regras de fabrico](04-crafting-loot-and-trade.md#regras-de-fabrico)
- [Geradores](04-crafting-loot-and-trade.md#geradores)
- [Dicas de ferramenta](04-crafting-loot-and-trade.md#dicas-de-ferramenta)
- [Passagens de idioma](04-crafting-loot-and-trade.md#passagens-de-idioma)
- [Poções, tipos de poção e preparação](04-crafting-loot-and-trade.md#poções-tipos-de-poção-e-preparação)
- [Encantamentos](04-crafting-loot-and-trade.md#encantamentos)
- [Trabalho na bigorna](04-crafting-loot-and-trade.md#trabalho-na-bigorna)
- [Afixos e engastes](04-crafting-loot-and-trade.md#afixos-e-engastes)
- [Mesa de encantamentos](04-crafting-loot-and-trade.md#mesa-de-encantamentos)
- [Dormir](04-crafting-loot-and-trade.md#dormir)
- [Itens largados por blocos](04-crafting-loot-and-trade.md#itens-largados-por-blocos)
- [Alimentos de reprodução](04-crafting-loot-and-trade.md#alimentos-de-reprodução)
- [Colheita com o botão direito](04-crafting-loot-and-trade.md#colheita-com-o-botão-direito)
- [Mineração de filões](04-crafting-loot-and-trade.md#mineração-de-filões)
- [Colunas que caem](04-crafting-loot-and-trade.md#colunas-que-caem)
- [Decomposição das folhas](04-crafting-loot-and-trade.md#decomposição-das-folhas)
- [Regras de crescimento das árvores](04-crafting-loot-and-trade.md#regras-de-crescimento-das-árvores)
- [Propagação de flores](04-crafting-loot-and-trade.md#propagação-de-flores)
- [Transportar](04-crafting-loot-and-trade.md#transportar)
- [Portas emparelhadas](04-crafting-loot-and-trade.md#portas-emparelhadas)
- [Comportamentos do dispensador](04-crafting-loot-and-trade.md#comportamentos-do-dispensador)
- [Conversões de pistão](04-crafting-loot-and-trade.md#conversões-de-pistão)
- [Conversões de itens no mundo](04-crafting-loot-and-trade.md#conversões-de-itens-no-mundo)
- [Conversões de explosões](04-crafting-loot-and-trade.md#conversões-de-explosões)
- [Injeções de saque](04-crafting-loot-and-trade.md#injeções-de-saque)
- [Remoções de saque](04-crafting-loot-and-trade.md#remoções-de-saque)
- [Nomes modernos de tabelas de saque](04-crafting-loot-and-trade.md#nomes-modernos-de-tabelas-de-saque)
- [Itens largados por mobs](04-crafting-loot-and-trade.md#itens-largados-por-mobs)
- [Saque de jogadores](04-crafting-loot-and-trade.md#saque-de-jogadores)
- [Itens vinculados à alma](04-crafting-loot-and-trade.md#itens-vinculados-à-alma)
- [Variedade alimentar](04-crafting-loot-and-trade.md#variedade-alimentar)
- [Aldeões e trocas](04-crafting-loot-and-trade.md#aldeões-e-trocas)

**Criaturas e perigos**
- [Variantes de entidades](05-creatures-and-hazards-1.md#variantes-de-entidades)
- [Alterar um mob existente](05-creatures-and-hazards-1.md#alterar-um-mob-existente)
- [Tipos de entidades](05-creatures-and-hazards-1.md#tipos-de-entidades)
- [Níveis de mobs](05-creatures-and-hazards-1.md#níveis-de-mobs)
- [Recompensas de vida máxima](05-creatures-and-hazards-1.md#recompensas-de-vida-máxima)
- [Ordens de trabalho](05-creatures-and-hazards-2.md#ordens-de-trabalho)
- [Exposições](05-creatures-and-hazards-2.md#exposições)

**O mundo**
- [Modelos de mundo](06-the-world-1.md#modelos-de-mundo)
- [Regras do jogo](06-the-world-1.md#regras-do-jogo)
- [Biomas](06-the-world-1.md#biomas)
- [Dimensões](06-the-world-1.md#dimensões)
- [Corpos do Galacticraft](06-the-world-1.md#corpos-do-galacticraft)
- [Portais e passagens](06-the-world-2.md#portais-e-passagens)
- [Mundos Rubic](06-the-world-2.md#mundos-rubic)
- [O mundo profundo](06-the-world-2.md#o-mundo-profundo)
- [Regiões de cavernas](06-the-world-2.md#regiões-de-cavernas)

**Gerar o mundo**
- [Entradas de worldgen](07-generating-the-world.md#entradas-de-worldgen)
- [Formas](07-generating-the-world.md#formas)
- [Dispersões](07-generating-the-world.md#dispersões)
- [Mapas de estruturas](07-generating-the-world.md#mapas-de-estruturas)
- [Estruturas que reaparecem](07-generating-the-world.md#estruturas-que-reaparecem)
- [Masmorras procedurais](07-generating-the-world.md#masmorras-procedurais)
- [Parcelas de aldeias](07-generating-the-world.md#parcelas-de-aldeias)
- [Mapas de disposição de cidades](07-generating-the-world.md#mapas-de-disposição-de-cidades)
- [Cidade contínua](07-generating-the-world.md#cidade-contínua)
- [Retrogen](07-generating-the-world.md#retrogen)
- [Pré-geração](07-generating-the-world.md#pré-geração)

**Modos de jogo**
- [Introdução do mundo](08-game-modes.md#introdução-do-mundo)
- [Equipas](08-game-modes.md#equipas)
- [Pontuação](08-game-modes.md#pontuação)
- [Invasões](08-game-modes.md#invasões)
- [Cartas](08-game-modes.md#cartas)
- [Diálogos](08-game-modes.md#diálogos)
- [Dados e baralhos](08-game-modes.md#dados-e-baralhos)
- [Jogos de tabuleiro](08-game-modes.md#jogos-de-tabuleiro)

**Controlo**
- [Scripts](09-control-1.md#scripts)
- [A camada de controlo](09-control-1.md#a-camada-de-controlo)
- [O que faz cada grupo](09-control-2.md#o-que-faz-cada-grupo)

**Outros mods**
- [Universal Tweaks](10-other-mods.md#universal-tweaks)
- [Mo' Villages](10-other-mods.md#mo-villages)
- [CoFH World](10-other-mods.md#cofh-world)
- [Lost Cities](10-other-mods.md#lost-cities)
- [Integração com o Blast Plaster](10-other-mods.md#integração-com-o-blast-plaster)
- [Materiais do Tinkers' Construct](10-other-mods.md#materiais-do-tinkers-construct)
- [Tipos de infusão do Mekanism](10-other-mods.md#tipos-de-infusão-do-mekanism)
- [Mods de túmulos](10-other-mods.md#mods-de-túmulos)
- [Ficheiros de visualizador do JEI](10-other-mods.md#ficheiros-de-visualizador-do-jei)

**Referência**
- [Listas de valores](11-reference.md#listas-de-valores)
- [Teclas de atalho, HUD e eventos do cliente](11-reference.md#teclas-de-atalho-hud-e-eventos-do-cliente)
- [Pontes de receitas](11-reference.md#pontes-de-receitas)
- [Lista de pastas](11-reference.md#lista-de-pastas)
- [Comandos](11-reference.md#comandos)
- [Bom saber](11-reference.md#bom-saber)
- [Quando algo não funciona](11-reference.md#quando-algo-não-funciona)
- [Extra: ajustes do vanilla](11-reference.md#extra-ajustes-do-vanilla)
- [Extra: correção de conflitos de plugins do JEI](11-reference.md#extra-correção-de-conflitos-de-plugins-do-jei)
- [Extra: menos erros no arranque](11-reference.md#extra-menos-erros-no-arranque)

---

[Índice](../../HOWTO.md#português-portugal) · [Seguinte →](01-getting-started.md)
