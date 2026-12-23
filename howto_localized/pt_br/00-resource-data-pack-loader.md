[Índice](../../HOWTO.md#português-brasil) · [Próximo →](01-getting-started.md)

# Resource Data Pack Loader

**Uma pasta que substitui qualquer coisa que o Minecraft ou um mod forneça, define conteúdo novo a partir de JSON e controla o que é gerado, em todos os mundos, em clientes e servidores, sem nada para os jogadores ativarem.**

Catorze exemplos funcionais. Coloque qualquer um deles direto em `rdploader` e veja como cada arquivo é escrito.

- [RDPLExamplePack.zip](../../example/RDPLExamplePack.zip) usa quase todo tipo de arquivo que o loader lê: blocos, itens, um fluido, uma aba criativa, biomas, um modelo de mundo, uma dimensão atrás de um portal, worldgen, uma poção e sua fermentação, um aldeão e suas trocas, receitas, saque, substituições de coisas do vanilla, um som, um avanço e uma função. O readme diz o que conferir no jogo.
- [RDPLExampleOrePackVoid.zip](../../example/RDPLExampleOrePackVoid.zip) transforma o overworld em um vazio, com worldgen suspensa no ar, uma forma por faixa de altura, de modo que cada uma seja fácil de ver isoladamente.
- [RDPLExampleVeinShapes.zip](../../example/RDPLExampleVeinShapes.zip) coloca três veios de minério em um overworld comum, um por padrão de veio (simples, em faixas e em tubo), cada um com camadas rica, normal e pobre e alguns blocos marcadores na superfície acima dele para servir de guia na prospecção.
- [RDPLExampleVeinShapesVoid.zip](../../example/RDPLExampleVeinShapesVoid.zip) suspende os mesmos três padrões de veio em um vazio, para que cada forma possa ser vista por inteiro.
- [RDPLExampleDeepWorld.zip](../../example/RDPLExampleDeepWorld.zip) rebaixa o fundo do overworld para -320, de modo que 256 blocos de mundo gerado ficam abaixo do vanilla: a mistura de pedra profunda, com andesito surgindo aos poucos da ardósia profunda, as próprias cavernas de ruído do jogo até o fundo e três regiões de cavernas para descer, cada uma com sua própria decoração e ambientação.
- [RDPLExampleContainers.zip](../../example/RDPLExampleContainers.zip) adiciona blocos e itens carregáveis que guardam um inventário, em todos os tamanhos, de três espaços até o maior permitido, com uma tabela de saque, o modelo de baú tingido a partir da folha vanilla, todas as texturas desenhadas como mapas de pixels e uma bolsa e uma mochila que podem ser usadas no Curios.
- [RDPLExampleMegaCity32.zip](../../example/RDPLExampleMegaCity32.zip) cria um mundo superplano coberto de ponta a ponta por distritos urbanos, crescido até mil terrenos e fixado na origem, com ruas de concreto, esgotos sob elas, duas linhas de metrô abaixo deles e uma ferrovia atravessando a cidade, e prédios de estrutura com até 123 blocos de altura.
- [RDPLExampleMegaCity64.zip](../../example/RDPLExampleMegaCity64.zip) é essa mesma cidade com o mundo elevado a 512 e as nuvens a 384, árvores nas ruas e torres de estrutura com até 251 blocos de altura em terrenos de 16, 32 e 64 de largura. A cidade não tem fim: cada distrito do mundo é uma cidade por si só, e as ruas continuam aonde quer que você vá.
- [RDPLExampleCityCustomMap.zip](../../example/RDPLExampleCityCustomMap.zip) desenha essa mesma cidade a partir de um mapa de cidade, em vez de sorteá-la: uma grade de caracteres com 48 blocos por célula, com uma paleta que nomeia ruas, praças, vielas e escolhas ponderadas de prédios, de modo que a planta dos quarteirões é traçada à mão.
- [MCTKamikazeDemo.zip](../../example/MCTKamikazeDemo.zip) coloca quatro facções umas contra as outras em uma arena de bedrock sob noite permanente: cada lado é uma equipe real do placar vanilla à qual seus mobs se juntam ao nascer, um lado pontua por cada mob de outro lado que mata, uma rodada termina em uma carta após dois minutos e três rodadas formam uma partida.
- [RDPLExampleRaid.zip](../../example/RDPLExampleRaid.zip) monta um mundo plano em torno de uma das vilas do jogo e dá ao jogador um Mau Presságio ao entrar: cinco ondas de illagers vanilla, uma bruxa e os Pillagers, Capitães da Invasão, Lançadores de Machado e Ravagers do próprio pacote, o presságio e Herói da Vila como efeitos do próprio pacote com ícones em mapa de pixels, o bloco de sino do próprio pacote, uma bebida que traz o presságio de volta e as funções que encerram a invasão.
- [RDPLExampleGameHall.zip](../../example/RDPLExampleGameHall.zip) transforma um mundo plano em um salão de jogos: dados ponderados do próprio pacote, um baralho de mobs que se embaralha sozinho e um baralho da sorte que fica vazio até ser embaralhado, um Copo de Dados que rola 2d6 com um clique direito, um Duelo de dados em turnos contra a Casa que resolve um empate por sorteio, e xadrez e damas jogados com mobs contra o computador.
- [RDPLExampleColony.zip](../../example/RDPLExampleColony.zip) constrói sozinho um pátio de trabalho ao fechar a introdução e põe aldeões para fazer todo tipo de ordem de trabalho: um minerador cujo alcance cresce com a picareta, um lenhador que guarda o que corta, um fazendeiro que mantém um estoque fixo de trigo e um carregador que transporta pedregulho, cada ordem aberta por uma placa, uma ferramenta, uma contratação ou um baú de estoque.
- [RDPLExampleScripts.zip](../../example/RDPLExampleScripts.zip) mostra todas as formas de script em um pequeno santuário: entradas de evento com scripts embutidos e em arquivo para os seis eventos, cada filtro, `every`, eventos que um script cancela, dois itens que executam um script ao usar, e quase tudo o que o `rdpl` alcança, de dados salvos e estágios até pontuações, cartas e uma estrutura.

Este guia é para as versões 1.20.1 e 1.21.1. Elas leem os mesmos pacotes; os poucos pontos em que as duas diferem estão marcados com **1.20.1** e **1.21.1**.

---

## Conteúdo

**Primeiros passos**
- [O que é](01-getting-started.md#o-que-é)
- [Onde os arquivos ficam](01-getting-started.md#onde-os-arquivos-ficam)
- [Lendo as tabelas](01-getting-started.md#lendo-as-tabelas)
- [A única regra](01-getting-started.md#a-única-regra)
- [Organizando pacotes](01-getting-started.md#organizando-pacotes)
  - [Pastas entre parênteses](01-getting-started.md#pastas-entre-parênteses)
- [Pacotes de recursos: quem vence](01-getting-started.md#pacotes-de-recursos-quem-vence)
  - [A lista de pacotes](01-getting-started.md#a-lista-de-pacotes)

**Como os pacotes funcionam**
- [Como as definições funcionam](02-how-packs-work.md#como-as-definições-funcionam)
- [O que você pode substituir](02-how-packs-work.md#o-que-você-pode-substituir)
- [Pacotes do lado do servidor](02-how-packs-work.md#pacotes-do-lado-do-servidor)
- [Renomeações de registro](02-how-packs-work.md#renomeações-de-registro)
- [API de mods](02-how-packs-work.md#api-de-mods)
- [Pacotes escritos para 1.12.2](02-how-packs-work.md#pacotes-escritos-para-1122)

**Blocos e itens**
- [Blocos](03-blocks-and-items-1.md#blocos)
- [Plantas altas](03-blocks-and-items-1.md#plantas-altas)
- [Contêineres](03-blocks-and-items-1.md#contêineres)
- [Tipos de espaço do Curios](03-blocks-and-items-1.md#tipos-de-espaço-do-curios)
- [Sinos](03-blocks-and-items-1.md#sinos)
- [Rotas](03-blocks-and-items-1.md#rotas)
- [Modelos, blockstates e texturas](03-blocks-and-items-1.md#modelos-blockstates-e-texturas)
- [Fazendo o vanilla tratar seu bloco corretamente](03-blocks-and-items-1.md#fazendo-o-vanilla-tratar-seu-bloco-corretamente)
- [Itens](03-blocks-and-items-1.md#itens)
  - [Itens derivados](03-blocks-and-items-1.md#itens-derivados)
- [Fogos de artifício](03-blocks-and-items-1.md#fogos-de-artifício)
- [Fluidos](03-blocks-and-items-2.md#fluidos)
- [Materiais, abas, sons, tags](03-blocks-and-items-2.md#materiais-abas-sons-tags)
- [Substituições de propriedades](03-blocks-and-items-2.md#substituições-de-propriedades)
- [Grupos de dureza](03-blocks-and-items-2.md#grupos-de-dureza)
- [Compostáveis](03-blocks-and-items-2.md#compostáveis)
- [Sementes de grama](03-blocks-and-items-2.md#sementes-de-grama)

**Criação, saque e comércio**
- [Blocos e itens desativados](04-crafting-loot-and-trade.md#blocos-e-itens-desativados)
- [Bloqueios de itens](04-crafting-loot-and-trade.md#bloqueios-de-itens)
- [Pesos de itens](04-crafting-loot-and-trade.md#pesos-de-itens)
- [Receitas de fornalha e combustíveis](04-crafting-loot-and-trade.md#receitas-de-fornalha-e-combustíveis)
- [Remoções de receitas](04-crafting-loot-and-trade.md#remoções-de-receitas)
- [Trocas de receitas](04-crafting-loot-and-trade.md#trocas-de-receitas)
- [Bloqueios de receitas](04-crafting-loot-and-trade.md#bloqueios-de-receitas)
- [Regras de criação](04-crafting-loot-and-trade.md#regras-de-criação)
- [Geradores](04-crafting-loot-and-trade.md#geradores)
- [Dicas de ferramenta](04-crafting-loot-and-trade.md#dicas-de-ferramenta)
- [Entradas de idioma condicionais](04-crafting-loot-and-trade.md#entradas-de-idioma-condicionais)
- [Poções, tipos de poção e fermentação](04-crafting-loot-and-trade.md#poções-tipos-de-poção-e-fermentação)
- [Encantamentos](04-crafting-loot-and-trade.md#encantamentos)
- [Trabalho na bigorna](04-crafting-loot-and-trade.md#trabalho-na-bigorna)
- [Afixos e engastes](04-crafting-loot-and-trade.md#afixos-e-engastes)
- [Mesa de encantamento](04-crafting-loot-and-trade.md#mesa-de-encantamento)
- [Dormir](04-crafting-loot-and-trade.md#dormir)
- [Drops de blocos](04-crafting-loot-and-trade.md#drops-de-blocos)
- [Colheita com clique direito](04-crafting-loot-and-trade.md#colheita-com-clique-direito)
- [Mineração de veios](04-crafting-loot-and-trade.md#mineração-de-veios)
- [Colunas que caem](04-crafting-loot-and-trade.md#colunas-que-caem)
- [Decomposição de folhas](04-crafting-loot-and-trade.md#decomposição-de-folhas)
- [Regras de crescimento de árvores](04-crafting-loot-and-trade.md#regras-de-crescimento-de-árvores)
- [Propagação de flores](04-crafting-loot-and-trade.md#propagação-de-flores)
- [Carregar](04-crafting-loot-and-trade.md#carregar)
- [Portas pareadas](04-crafting-loot-and-trade.md#portas-pareadas)
- [Conversões de pistão](04-crafting-loot-and-trade.md#conversões-de-pistão)
- [Conversões de itens no mundo](04-crafting-loot-and-trade.md#conversões-de-itens-no-mundo)
- [Comportamentos de dispensador](04-crafting-loot-and-trade.md#comportamentos-de-dispensador)
- [Conversões de explosão](04-crafting-loot-and-trade.md#conversões-de-explosão)
- [Injeções de saque](04-crafting-loot-and-trade.md#injeções-de-saque)
- [Remoções de saque](04-crafting-loot-and-trade.md#remoções-de-saque)
- [Funções e condições de saque que o RDPL adiciona](04-crafting-loot-and-trade.md#funções-e-condições-de-saque-que-o-rdpl-adiciona)
- [Alimentos de reprodução](04-crafting-loot-and-trade.md#alimentos-de-reprodução)
- [Drops de mobs](04-crafting-loot-and-trade.md#drops-de-mobs)
- [Saque de jogadores](04-crafting-loot-and-trade.md#saque-de-jogadores)
- [Itens vinculados à alma](04-crafting-loot-and-trade.md#itens-vinculados-à-alma)
- [Variedade de comida](04-crafting-loot-and-trade.md#variedade-de-comida)
- [Aldeões e trocas](04-crafting-loot-and-trade.md#aldeões-e-trocas)
- [Comerciante andarilho](04-crafting-loot-and-trade.md#comerciante-andarilho)

**Criaturas e perigos**
- [Variantes de entidades](05-creatures-and-hazards.md#variantes-de-entidades)
  - [Foguetes do Ad Astra](05-creatures-and-hazards.md#foguetes-do-ad-astra)
- [Alterando um mob existente](05-creatures-and-hazards.md#alterando-um-mob-existente)
- [Tipos de entidades](05-creatures-and-hazards.md#tipos-de-entidades)
- [Níveis de mobs](05-creatures-and-hazards.md#níveis-de-mobs)
- [Recompensas de vida máxima](05-creatures-and-hazards.md#recompensas-de-vida-máxima)
- [Ordens de trabalho](05-creatures-and-hazards.md#ordens-de-trabalho)
- [Exposições](05-creatures-and-hazards.md#exposições)

**O mundo**
- [Modelos de mundo](06-the-world-1.md#modelos-de-mundo)
- [Regras do jogo](06-the-world-1.md#regras-do-jogo)
- [Biomas](06-the-world-1.md#biomas)
- [Dimensões](06-the-world-1.md#dimensões)
  - [Planetas do Ad Astra](06-the-world-1.md#planetas-do-ad-astra)
  - [Sistemas estelares do Ad Astra](06-the-world-1.md#sistemas-estelares-do-ad-astra)
  - [Chaves de mapa (Ad Astra)](06-the-world-1.md#chaves-de-mapa-ad-astra)
  - [Estações espaciais do Ad Astra](06-the-world-1.md#estações-espaciais-do-ad-astra)
- [Portais e passagens](06-the-world-1.md#portais-e-passagens)
- [O mundo profundo](06-the-world-1.md#o-mundo-profundo)
- [Terra do céu](06-the-world-1.md#terra-do-céu)
- [Regiões de cavernas](06-the-world-2.md#regiões-de-cavernas)

**Gerando o mundo**
- [Entradas de worldgen](07-generating-the-world.md#entradas-de-worldgen)
- [Formas](07-generating-the-world.md#formas)
- [Dispersões](07-generating-the-world.md#dispersões)
- [Mapas de estruturas](07-generating-the-world.md#mapas-de-estruturas)
- [Estruturas que reaparecem](07-generating-the-world.md#estruturas-que-reaparecem)
- [Dungeons procedurais](07-generating-the-world.md#dungeons-procedurais)
- [Terrenos de vilas](07-generating-the-world.md#terrenos-de-vilas)
- [Mapas de layout de cidades](07-generating-the-world.md#mapas-de-layout-de-cidades)
- [Cidade contínua](07-generating-the-world.md#cidade-contínua)
- [Retrogen](07-generating-the-world.md#retrogen)
- [Pré-geração](07-generating-the-world.md#pré-geração)

**Modos de jogo**
- [Introdução do mundo](08-game-modes.md#introdução-do-mundo)
- [Equipes](08-game-modes.md#equipes)
- [Pontuação](08-game-modes.md#pontuação)
- [Invasões](08-game-modes.md#invasões)
- [Cartas](08-game-modes.md#cartas)
- [Diálogos](08-game-modes.md#diálogos)
- [Dados e baralhos](08-game-modes.md#dados-e-baralhos)
- [Jogos de tabuleiro](08-game-modes.md#jogos-de-tabuleiro)

**Controle**
- [Scripts](09-control-1.md#scripts)
- [A camada de controle](09-control-1.md#a-camada-de-controle)
- [O que cada grupo faz](09-control-1.md#o-que-cada-grupo-faz)

**Outros mods**
- [Integração com Blast Plaster](10-other-mods.md#integração-com-blast-plaster)
- [Arquivos de visualizador de receitas](10-other-mods.md#arquivos-de-visualizador-de-receitas)

**Referência**
- [Listas de valores](11-reference.md#listas-de-valores)
- [Chaves de atalho, HUD e eventos do cliente](11-reference.md#chaves-de-atalho-hud-e-eventos-do-cliente)
- [Lista de pastas](11-reference.md#lista-de-pastas)
- [Comandos](11-reference.md#comandos)
- [Bom saber](11-reference.md#bom-saber)
- [Quando algo não funciona](11-reference.md#quando-algo-não-funciona)
- [Bônus: ajustes do vanilla](11-reference.md#bônus-ajustes-do-vanilla)
- [Chaves que não foram mantidas](11-reference.md#chaves-que-não-foram-mantidas)

---

[Índice](../../HOWTO.md#português-brasil) · [Próximo →](01-getting-started.md)
