[Índice](../../HOWTO.md#português-portugal) · [← Anterior](07-generating-the-world.md) · [Seguinte →](09-control-1.md)

# Modos de jogo

## Introdução do mundo

*modos de jogo*

`<namespace>/worldintro/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida. Todas as introduções que um pacote inclui são executadas, pela ordem do pacote.

Mostra uma sequência de páginas quando um jogador entra no mundo, antes de assumir o controlo. Texto a deslizar sobre uma imagem, um cartão de título, uma apresentação de diapositivos, ou os três seguidos.

```json
{
  "once": true,
  "music": "minecraft:music.credits",
  "requires": ["mypack"],
  "pages": [
    {
      "background": "mypack:textures/gui/sunrise.png",
      "text": "mypack:texts/opening.txt",
      "mode": "scroll",
      "time": 14.0,
      "direction": "up",
      "textScale": 3.0,
      "settle": true
    },
    {
      "backgrounds": [
        "mypack:textures/gui/logo_a.png",
        "mypack:textures/gui/logo_b.png"
      ],
      "interval": 4.0,
      "text": "mypack:texts/title.txt",
      "mode": "static",
      "textScale": 2.0
    }
  ]
}
```

| Chave      | Obrigatório | Valor                                         | Predefinição | O que faz                                                                                                                                                                                                  |
| ---------- | ----------- | --------------------------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pages`    | sim         | lista de páginas                              | nenhum       | Mostradas por ordem. Um ficheiro sem páginas é recusado com um erro                                                                                                                                        |
| `once`     | não         | booleano                                      | `false`      | `true`: executa uma vez por jogador e por mundo, em vez de em cada entrada. `false`: executa em cada entrada                                                                                               |
| `music`    | não         | nome de evento de som                         | nenhum       | Uma faixa para toda a sequência, iniciada com a primeira página                                                                                                                                            |
| `when`     | não         | condições de carta, como em [Quando](#quando) | nenhum       | Só os jogadores para quem as condições se verificam veem o ficheiro. Um jogador para quem não se verificam nunca vê as suas páginas ou música, e não fica marcado como tendo visto a sua introdução `once` |
| `requires` | não         | lista de ids de mods ou namespaces de pacotes | nenhum       | A introdução é ignorada, a menos que todos estejam presentes                                                                                                                                               |

Um ficheiro com `when` só aparece aos jogadores para quem as suas condições se verificam. Este é para jogadores com a etiqueta de fase `newcomer`:

```json
{
  "pages": [{ "text": "mypack:texts/welcome.txt" }],
  "when": { "tag": ["newcomer"] }
}
```

### Páginas

*introdução do mundo*

Cada entrada em `pages`:

| Chave         | Obrigatório | Valor                           | Predefinição                | O que faz                                                                                                                                                                                                                     |
| ------------- | ----------- | ------------------------------- | --------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mode`        | não         | `scroll` ou `static`            | `scroll`                    | Texto que se move, ou texto que fica parado até o jogador avançar                                                                                                                                                             |
| `text`        | não         | caminho para um ficheiro `.txt` | nenhum                      | As palavras. Deixa-o de fora numa página só de imagens                                                                                                                                                                        |
| `background`  | não         | caminho de textura              | o fundo de terra em mosaico | Um fundo                                                                                                                                                                                                                      |
| `backgrounds` | não         | lista de caminhos de textura    | nenhum                      | Vários, em ciclo. Acrescenta-se a `background` se indicares ambos                                                                                                                                                             |
| `interval`    | não         | segundos                        | `5.0`                       | Durante quanto tempo cada fundo se mantém, quando há mais do que um                                                                                                                                                           |
| `time`        | não         | segundos                        | calculado a partir do texto | Quanto dura uma página com texto a deslizar, do princípio ao fim. Numa página parada, ou na última página de qualquer tipo, é o tempo até a página avançar sozinha, e sem ele esperam pelo botão                              |
| `direction`   | não         | `up` ou `down`                  | `up`                        | Em que sentido viaja o texto a deslizar                                                                                                                                                                                       |
| `textScale`   | não         | número                          | `1.0`                       | Multiplica o tamanho da fonte. Uma página `static` quebra o texto à largura do ecrã, menos uma margem de cada lado, e quando ainda assim ficaria por baixo dos botões o texto é desenhado mais pequeno, até metade, até caber |
| `settle`      | não         | booleano                        | `false`                     | `true`: termina com a última linha centrada em vez de sair totalmente do ecrã. `false`: a última linha sai totalmente do ecrã                                                                                                 |

### Texto e temporização

*introdução do mundo*

Os ficheiros de texto ficam em `<namespace>/texts/*.txt`. Texto simples, um parágrafo por linha, e as linhas em branco mantêm-se como linhas em branco. Um ficheiro `.md` é lido da mesma forma, e ambos os tipos aceitam a formatação abaixo. `PLAYERNAME` é substituído pelo nome do jogador, a mesma substituição que o poema do End do jogo base usa.

`time` define quanto dura a página, pelo que a mesma página demora o mesmo tempo quer tenha uma linha, quer vinte. Ajusta a velocidade de leitura pela quantidade de texto que pões na página. Se omitires `time`, a página corre à mesma velocidade que os créditos do jogo base, em que mais texto demora simplesmente mais tempo.

### Formatação de texto

*introdução do mundo*

Os textos da introdução aceitam Markdown. Um ficheiro sem marcas aparece exatamente como texto simples.

```
# The Long Night
## Chapter one
Welcome, **PLAYERNAME**. The *old roads* are ~~open~~ closed; type `/spawn` to go back.
- Find the **lighthouse**
- Keep the fire lit; a long item wraps under its own text, not under the bullet
  - A nested item
1. Gather wood
2. Build the gate
> The keeper wrote this before the storm.
---
![The lighthouse](mypack:textures/gui/lighthouse.png)
See [the map](https://example.com/map) for the way, and \*this\* stays plain.
```

| Marca           | Escreve-se como                                         | Aparece como                                                                                                                                                                                                                                                                                    |
| --------------- | ------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Título          | `# `, `## `, `### ` no início de uma linha              | A negrito e maior: duas vezes, uma vez e meia e uma vez e um quarto o tamanho do texto, alinhado como o texto do corpo                                                                                                                                                                          |
| Negrito         | `**text**`                                              | O corte a negrito da fonte                                                                                                                                                                                                                                                                      |
| Itálico         | `*text*`                                                | O corte itálico da fonte                                                                                                                                                                                                                                                                        |
| Negrito itálico | `***text***`                                            | O corte a negrito, inclinado                                                                                                                                                                                                                                                                    |
| Rasurado        | `~~text~~`                                              | Riscado                                                                                                                                                                                                                                                                                         |
| Código          | `` `text` ``                                            | Tingido de azul-água                                                                                                                                                                                                                                                                            |
| Ligação         | `[text](url)`                                           | Só o texto, sublinhado; não é clicável                                                                                                                                                                                                                                                          |
| Rúnico          | `{runic}text{/runic}`                                   | O texto na cifra rúnica, `resourcedatapackloader:rdpl_runic`, enquanto o resto da linha mantém a sua fonte; o negrito e o itálico lá dentro usam os cortes a negrito e itálico da cifra. Funciona em títulos, itens de lista e citações, e um `{runic}` por fechar aparece tal como foi escrito |
| Marcador        | `- ` ou `* ` no início de uma linha                     | Um marcador, com as linhas quebradas recuadas sob o texto; dois espaços antes da marca aninham-no um nível                                                                                                                                                                                      |
| Numerada        | `1. ` no início de uma linha                            | O número como foi escrito, recuado da mesma forma                                                                                                                                                                                                                                               |
| Citação         | `> ` no início de uma linha                             | Recuada e esbatida                                                                                                                                                                                                                                                                              |
| Linha           | `---` numa linha própria                                | Uma linha horizontal ao longo da largura do texto                                                                                                                                                                                                                                               |
| Imagem          | `![alt](namespace:textures/....png)` numa linha própria | A imagem, reduzida à largura do texto e mantendo a forma; o texto alternativo aparece se não puder ser lida                                                                                                                                                                                     |
| Escape          | `\` antes de uma marca, p. ex. `\*`                     | A marca como um carácter simples                                                                                                                                                                                                                                                                |

As tabelas e os blocos de código delimitados (entre linhas ```) são desenhados como texto simples, com as marcas incluídas. O tempo calculado de uma página com texto a deslizar e o ajuste de uma página parada contam ambos a altura disposta, imagens incluídas. Os títulos e as linhas das cartas, as mensagens Says e as notas de boas-vindas e de retenção aceitam as marcas em linha, do negrito ao rúnico, uma linha de cada vez.

### Como se joga

*introdução do mundo*

Uma página com texto a deslizar passa à seguinte quando o seu tempo termina. A última página nunca avança sozinha, espera. Em baixo estão **Página seguinte** e **Saltar tudo**, ou um único **Continuar para o mundo** na última página. Escape faz o mesmo que Saltar tudo. As páginas paradas centram todas as linhas. As páginas com texto a deslizar mantêm-se numa coluna fixa, como nos créditos.

Num jogo de um jogador, o mundo fica em pausa por trás da introdução, para que nada se aproxime do jogador enquanto lê. A única exceção é o terreno que ainda está a ser criado quando a introdução abre: nesse caso a criação continua por trás das páginas, e o jogador fica retido como espetador até continuar para o mundo, mesmo que a execução termine primeiro. Num servidor o mundo continua a correr, e um cliente sem modificações nunca vê a introdução e entra normalmente. A saudação de boas-vindas espera até as páginas serem fechadas, para não se perder atrás delas.

`once` fica guardado nos dados do jogador e sobrevive à morte. `/rdplserver intro` limpa-o para quem o executa, pelo que a introdução volta a ser mostrada na próxima vez que entrar. Não volta a ser mostrada no momento, o que impede que seja uma forma de regressar à sequência de entrada a meio de um jogo.

Os fundos são esticados para preencher a janela, pelo que uma imagem 16:9 serve para uma janela 16:9 e uma imagem quadrada fica achatada. Recorta a imagem à forma certa em vez de contares com o ajuste. `music` aceita qualquer evento de som registado, do jogo base ou um que o teu pacote acrescente através de `sounds`. Não repete, pelo que uma faixa curta acaba e deixa silêncio atrás de si.

Se mais do que um pacote incluir uma introdução, as suas páginas correm uma a seguir à outra pela ordem dos pacotes, em vez de uma ganhar às outras. Restringe-as com `requires` se quiseres apenas uma.

## Equipas

*modos de jogo*

`<namespace>/teams/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Cada ficheiro é um lado.

Um lado é uma equipa real no quadro de pontuação do próprio jogo, pelo que `/scoreboard teams list` a vê, mantém os seus membros quando o mundo é guardado e recarregado, e um cliente sem este mod mostra as cores e as placas de nome como em qualquer equipa do jogo base. A pertença é por nome, pelo que tudo o que tenha um nome ou um UUID pode estar de um lado: um jogador, um zombie, um aldeão, um suporte para armaduras.

Um lado só é posto em campo onde um pacote o pede: sem nenhuma pasta `teams`, o mod não acrescenta nenhuma equipa, não escuta nada e não oferece o comando. Um operador de servidor que edite um ficheiro pode executar `/rdpl reload` para pôr a alteração em campo no mundo em execução sem reiniciar.

```json
{
  "name": "red",
  "displayName": "Red Team",
  "color": "red",
  "friendlyFire": false,
  "joinable": false,
  "prefix": "[R] ",
  "suffix": " *",
  "scoreboard": true,
  "mobFriendlyFire": false,
  "seeFriendlyInvisibles": true,
  "nameTags": "hideForOtherTeams",
  "deathMessages": "always",
  "collision": "pushOtherTeams",
  "spawnBox": [0, 60, 0, 16, 80, 16],
  "balance": true,
  "spawn": "23,64,10",
  "lead": "first",
  "leadOn": "kaboom",
  "leadIs": "Steve",
  "leadSays": "You lead the red side",
  "entities": ["mypack:zombie_a", "mypack:sapper_a"],
  "picks": 0,
  "picksFrom": ["players"],
  "gives": ["minecraft:iron_pickaxe", { "item": "minecraft:bread", "count": 8 }],
  "standIn": { "entity": "mypack:herobrine", "at": "23,31,0" },
  "leadRuns": "mypack:lead_chosen",
  "down": { "seconds": 30, "reviveSeconds": 5, "bleedOutAs": "cause" }
}
```

### O lado

*equipas*

| Definição     | Tipo     | Predefinição       | O que faz                                                                                                                                                                                                                                                 |
| ------------- | -------- | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | texto    | o nome do ficheiro | O nome da equipa no quadro de pontuação, 1 a 16 caracteres. É o que `/scoreboard` e os outros ficheiros usam                                                                                                                                              |
| `displayName` | texto    | o nome             | O que é mostrado aos jogadores em vez do nome                                                                                                                                                                                                             |
| `color`       | texto    | `white`            | Uma das dezasseis cores de texto. Tinge a placa de nome e é por ela que se regem os espaços da barra lateral por equipa                                                                                                                                   |
| `prefix`      | texto    | vazio              | Posto à frente do nome de um membro, depois da cor                                                                                                                                                                                                        |
| `suffix`      | texto    | vazio              | Posto depois do nome de um membro                                                                                                                                                                                                                         |
| `scoreboard`  | booleano | `true`             | `true`: o lado existe como equipa no quadro de pontuação do jogo. `false`: não põe nenhuma equipa em campo: os seus mobs usam antes a cor do lado no nome, nada os impede de lutar entre si, e não lhe caem pontos, já que a pontuação é feita por equipa |

### Combate e visibilidade

*equipas*

| Definição               | Tipo     | Predefinição   | O que faz                                                                                                                                               |
| ----------------------- | -------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `friendlyFire`          | booleano | `false`        | `true`: os membros podem magoar-se uns aos outros. `false`: não se podem magoar. É também a predefinição de `mobFriendlyFire`                           |
| `mobFriendlyFire`       | booleano | `friendlyFire` | `true`: os mobs de um lado podem magoar o seu próprio lado com explosões e TNT lançada, o que o jogo sozinho nunca impede. `false`: o lado fica poupado |
| `seeFriendlyInvisibles` | booleano | `true`         | `true`: os membros veem-se uns aos outros quando invisíveis. `false`: não se veem                                                                       |
| `nameTags`              | texto    | `always`       | `always`, `never`, `hideForOtherTeams` ou `hideForOwnTeam`                                                                                              |
| `deathMessages`         | texto    | `always`       | As mesmas quatro palavras, para quem é informado quando um membro morre                                                                                 |
| `collision`             | texto    | `always`       | `always`, `never`, `pushOtherTeams` ou `pushOwnTeam`                                                                                                    |

### Quem entra

*equipas*

| Definição       | Tipo     | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| --------------- | -------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`      | lista    | vazio        | Ids de entidade cujas aparições entram todas neste lado, como `minecraft:zombie` ou uma tua                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `players`       | lista    | vazio        | Nomes de jogadores que entram neste lado ao iniciarem sessão                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `spawnBox`      | lista    | nenhum       | Seis números inteiros, x y z a x y z. Tudo o que aparecer lá dentro entra, e os cantos podem ser dados por qualquer ordem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `joinable`      | booleano | `true`       | `true`: um jogador pode entrar com `/rdpl team join`. `false`: nenhum jogador pode, o que serve um lado só para mobs                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `balance`       | booleano | `false`      | `true`: `/rdpl team join` sem nome pode pôr aqui um jogador. Entre os lados que o permitem, é escolhido o que tiver menos jogadores. `false`: nunca põe aqui um jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `picks`         | número   | `0`          | Quantos membros este lado sorteia ao acaso. Em cada ronda aberta, o lado deixa o seu último sorteado voltar para onde estava e sorteia de novo a partir de tudo o que `picksFrom` indica; entre sorteios, um início de sessão ou uma aparição desse conjunto preenche logo um lugar vazio. Um jogador entre todos, num lado só dele, é para isso que serve                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `picksFrom`     | lista    | vazio        | De onde se faz o sorteio: `players` para todos os que estão online, e ids de entidade para cada mob vivo desse tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `standIn`       | objeto   | nenhum       | Um mob que ocupa o lado enquanto nenhum jogador está nele: `{ "entity": "mypack:herobrine", "at": "23,31,0" }` mantém vivo um mob dessa entidade nesse local, invocando-o quando falta, e remove-o no momento em que um jogador entra no lado, pelo que um jogo decorre contra a IA até um jogador assumir o papel. Verificado a cada cinco segundos; o local tem de estar em terreno carregado. Num jogo com lobby (`opens.by: leader`), um substituto só é invocado enquanto o lobby espera e quando a ronda abre, pelo que um que caia fica ausente durante o resto da ronda e até ao fim dela, até todos voltarem ao lobby; sem lobby, um substituto caído não é substituído enquanto decorre uma ronda que termina em `ends.lastStanding`. `at` é `x,y,z` na Superfície, ou `dim:x,y,z` para outra dimensão, como `-1:0,64,0` |
| `adoptsOutside` | boolean  | `false`      | `true`: um membro colocado deste lado fora do RDPL, por `/scoreboard teams join` ou por uma função, é detetado em menos de um segundo e tratado como se tivesse entrado pelo RDPL: recebe os `gives` do lado, ocupa o seu lugar para um `first` líder e é avisado se for líder. Os membros que já estão do lado quando o mundo carrega não recebem nada outra vez. `false`: só uma entrada pelo RDPL faz isto                                                                                                                                                                                                                                                                                                                                                                                                                      |

Há três formas de entrar, e um lado pode usar todas. `entities` indica ids de entidade, e tudo desse tipo entra ao aparecer, que é como um pacote dá lados aos mobs sem lhes tocar. `spawnBox` reivindica um canto do mundo, e tudo o que aparecer lá dentro entra, o que serve numa arena onde os dois lados usam o mesmo mob. `players` indica jogadores diretamente. Para além destas, um jogador pode entrar com `/rdpl team join <name>`, a menos que o lado defina `joinable` como falso, e sair com `/rdpl team leave`.

### Kit inicial e spawn

*equipas*

| Definição | Tipo  | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                   |
| --------- | ----- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `gives`   | lista | vazio        | Itens postos no inventário de um jogador quando entra no lado, cada um um nome de item ou um objeto com `item`, `count` e `unbreakable`, este último a fazer um item que nunca se gasta. Vão para qualquer espaço livre e são largados aos pés do jogador quando não há nenhum. Entregues de novo depois de uma reposição que limpe os inventários (`resetClearsInventory`) |
| `spawn`   | texto | nenhum       | `x,y,z`, ou `dim:x,y,z` para outra dimensão, como `-1:0,64,0` (um `x,y,z` simples é a Superfície), onde os jogadores do lado são postos quando uma ronda abre, para que cada lado comece no seu próprio terreno; sem ele, ficam onde a reposição ou o lobby os deixou                                                                                                       |

### O líder

*equipas*

`leadRuns` também aceita a forma de objeto. O seu `runs` indica a função, e `scriptFile` ou `script`, `args` e `include` ficam ao lado dele no mesmo objeto. A função executa primeiro, depois o script. Os membros de script estão descritos em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

```json
{
  "leadRuns": {
    "runs": "mypack:lead_chosen",
    "scriptFile": "scripts/lead_chosen.js",
    "args": { "side": "red" }
  }
}
```

| Definição  | Tipo  | Predefinição                       | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ---------- | ----- | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `lead`     | texto | `none`                             | Como é escolhido o líder do lado: `none`, `first` para quem entrou mais cedo no lado entre os que estão online, pelo que passa pela ordem de entrada enquanto um está ausente e volta com ele; são informados quando chegam, depois da introdução e de qualquer retenção, e outra vez quando passa para eles, `topScore` para quem tiver a pontuação mais alta no objetivo que `leadOn` indica, `appointed` para o jogador que `leadIs` indica, `vote` para quem os membros votarem, ou `claim` para quem o reclamar primeiro. Um líder é uma etiqueta e uma cor e nada mais: não concede nenhum poder, pelo que um líder que sai da sessão não estraga nada |
| `leadOn`   | texto | vazio                              | Com `topScore`, o objetivo pelo qual os membros são classificados. É calculado de novo sempre que é lido, pelo que acompanha a pontuação                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `leadIs`   | texto | vazio                              | Com `appointed`, o jogador que lidera                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `leadSays` | texto | `You are the current round leader` | Dito a um jogador quando o cargo de líder passa para ele: quando chega a um lado que lidera, quando o reclama, ou quando um líder `first` passa para ele, caso em que indica quem saiu. `{side}` é o nome de apresentação do lado; vazio não diz nada                                                                                                                                                                                                                                                                                                                                                                                                        |
| `leadRuns` | texto | vazio                              | Uma função, `namespace:path`, executada uma vez de cada vez que o cargo de líder passa para um jogador: o primeiro líder, e cada passagem seguinte. Corre como o líder, na sua posição, com a permissão que tem uma função recompensada por um progresso, pelo que `@s` é o líder. Verificada a cada segundo; para um líder offline, corre-se quando estiver online a seguir. Um reinício decide o líder de novo                                                                                                                                                                                                                                             |

### Ficar caído

*equipas*

| Definição       | Tipo                    | Predefinição                                                                    | O que faz                                                                                                                                                                                                                                                                                                                                               |
| --------------- | ----------------------- | ------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seconds`       | número                  | `0`                                                                             | Quanto tempo, em segundos, um jogador deste lado fica caído antes de sangrar até à morte. `0`, ou a falta do objeto `down`, desativa o recurso: os jogadores do lado morrem como de costume e nada é escutado. Sangrar até à morte é uma morte a sério, pelo que a pontuação, a eliminação e o saque acontecem nesse momento e não quando o jogador cai |
| `reviveSeconds` | número                  | `5`                                                                             | Durante quanto tempo um colega que não esteja caído tem de ficar a menos de 2 blocos do jogador caído, agachado, para o reanimar. O progresso recomeça se deixar de se agachar ou se afastar                                                                                                                                                            |
| `says`          | texto                   | `You are down and bleed out in {seconds} seconds unless a teammate revives you` | Dito ao jogador quando cai. `{seconds}` é o tempo até sangrar até à morte. Vazio não diz nada                                                                                                                                                                                                                                                           |
| `bleedOutAs`    | `outOfWorld` ou `cause` | `outOfWorld`                                                                    | Como um jogador morre quando o tempo acaba. `outOfWorld` é o sangramento simples. `cause` mata com o dano que o derrubou, para que a mensagem de morte, os drops e qualquer script `player_death` vejam o agressor e o tipo de dano originais. A causa fica só em memória                                                                               |
| `revivedSays`   | texto                   | `You were revived`                                                              | Dito ao jogador quando um colega o reanima. Vazio não diz nada                                                                                                                                                                                                                                                                                          |

Um membro de um lado com `down` cai em vez de morrer: fica com 1 ponto de vida, não se consegue mexer nem saltar (é retirado de qualquer montada e devolvido ao sítio onde caiu se se mover, e a Lentidão no máximo mostra isso), brilha, não sofre dano algum além do vazio, de `/kill` e da hemorragia, e não consegue atacar, usar itens nem clicar em blocos ou entidades. O vazio e `/kill` matam de imediato um jogador que não está caído, e a hemorragia conta como uma morte causada pelo inimigo que o derrubou. Um jogador reanimado volta com metade da vida máxima. Os jogadores sem lado morrem como de costume e os mobs não são afetados. O estado fica apenas na memória: um jogador que sai do jogo caído morre, e um servidor que para enquanto alguém está caído traz essa pessoa de volta com 1 ponto de vida e sem os efeitos. As mensagens aparecem como os cartões `rdpl:downed` e `rdpl:revived`

Quando uma ronda termina ou é reposta, todos os caídos são libertados de imediato: os efeitos desaparecem e voltam com a vida cheia.

### Blocos próprios

*equipas*

Um bloco colocado por um jogador pode pertencer ao lado do jogador ou ao próprio jogador. Os blocos próprios são a base sobre a qual assentam as reivindicações e as invasões; por si só, não mudam nada que o jogador veja. As chaves vão em `settings` de um modelo de mundo, e `control.ownership` na configuração decide se são lidas ([A camada de controlo](09-control-1.md#a-camada-de-controlo)).

```json
{
  "settings": {
    "blocks": ["minecraft:chest", "mypack:*"],
    "who": "teamOrPlayer",
    "onDissolve": "release"
  }
}
```

| Definição          | Tipo   | Predefinição | O que faz                                                                                                                                                                                                                         |
| ------------------ | ------ | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`           | lista  | vazio        | Blocos que pertencem a quem os coloca: `modid:name`, `modid:*` para todos os blocos de um mod, ou `*` para todos os blocos. Comparados pelo nome, nunca pelo meta. Vazio não possui nada e a função não faz trabalho nenhum       |
| `who`              | texto  | `team`       | `team` só torna um bloco propriedade do lado quando quem o colocou está num lado, e entrega-o ao lado; `teamOrPlayer` dá o bloco a quem o colocou, se este não estiver em lado nenhum; `player` entrega-o sempre a quem o colocou |
| `onJoinTeam`       | texto  | `keep`       | Os blocos próprios de um jogador quando este entra num lado: `keep` deixa-os com o jogador, `move` entrega-os ao lado                                                                                                             |
| `onDissolve`       | texto  | `keep`       | Os blocos de um lado quando este é removido do marcador: `keep` deixa-os com o lado extinto, por isso não pertencem a ninguém; `release` retira a propriedade; `remove` tira os blocos do mundo                                   |
| `removeAs`         | texto  | `drop`       | Com `remove`: `drop` parte os blocos com os seus drops, `vanish` transforma-os em ar                                                                                                                                              |
| `dissolvePerTick`  | número | `64`         | Blocos próprios libertados ou removidos a cada tick, todos os chunks em conjunto, incluindo a varredura (1 a 100000)                                                                                                              |
| `checkTicks`       | número | `20`         | Com que frequência, em ticks, o marcador é verificado à procura de lados removidos (1 a 1200)                                                                                                                                     |
| `teamSource`       | texto  | `scoreboard` | De onde vem cada lado: `scoreboard` usa as equipas do marcador; `ftb` usa a equipa FTBLib do jogador. `ftb` precisa do FTBLib; sem ele, usa-se o marcador e regista-se uma linha no arranque do servidor                          |
| `onFtbTeamDeleted` | texto  | `follow`     | Lido só com `teamSource` `ftb`: o que acontece aos blocos de uma party FTB eliminada. `follow` faz o que `onDissolve` faz; `keep`, `release` e `remove` aceitam os mesmos valores de `onDissolve`, apenas para as parties FTB     |

Um bloco mantém-se próprio apenas enquanto o mesmo bloco continuar ali. Um bloco que seja partido, destruído por uma explosão, substituído, empurrado por um pistão ou alterado por um comando perde o dono. Quando um lado desaparece, os seus blocos são libertados ou removidos chunk a chunk, à medida que os chunks são carregados, por isso os blocos em chunks que ninguém visita esperam até serem carregados; `/rdplserver ownership sweep` percorre todos os chunks guardados e conclui o trabalho.

### Chunks reclamados

*equipas*

Uma equipa ou um jogador pode reclamar chunks de terreno. Um chunk reclamado fica com o seu dono até ser libertado, e as proteções abaixo decidem o que os outros podem fazer dentro dele. Com `methods` vazio, nada pode ser reclamado e nada disto faz trabalho. As chaves vão em `settings` de um modelo de mundo, e `control.claims` na configuração decide se são lidas ([A camada de controlo](09-control-1.md#a-camada-de-controlo)). Um reclamo protege todos os blocos dentro dele, próprios ou não; os blocos próprios são seguidos à parte.

```json
{
  "settings": {
    "methods": ["command", "item"],
    "claimWho": "team",
    "limitMode": "perMember",
    "limitPerMember": 4,
    "protectBreak": true,
    "protectPlace": true,
    "protectPvp": true,
    "message": true,
    "claimOnDissolve": "release",
    "ftbPolicy": "independent",
    "ftbAllies": "ally",
    "ftbClaimsOnRdpl": "deny",
    "dissolveOnFtbLand": "skip",
    "fakePlayers": "owner",
    "fakePlayerBlocks": "none"
  }
}
```

| Definição                | Tipo     | Predefinição  | O que faz                                                                                                                                                                                                                                                                                                                     |
| ------------------------ | -------- | ------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `methods`                | lista    | vazio         | Como se pode fazer um reclamo: `command` para as formas de `/rdplserver claim`, `item` para o item de reclamo, `block` para o bloco de reclamo. Qualquer combinação. Vazio significa que nada pode ser reclamado                                                                                                              |
| `claimWho`               | texto    | `team`        | De quem é o reclamo. `team` o dá à equipa de quem reclama e exige uma equipa; `teamOrPlayer` dá o reclamo a quem reclama sem equipa, a si próprio; `player` dá-o sempre a quem reclama                                                                                                                                        |
| `commandRadius`          | número   | `3`           | O máximo de chunks, em cada direção, que `/rdplserver claim <radius>` pode tomar (0 a 64)                                                                                                                                                                                                                                     |
| `commandLevel`           | número   | `0`           | O nível de permissão que os comandos claim, unclaim e claims exigem. 0 é para todos (0 a 4)                                                                                                                                                                                                                                   |
| `opLevel`                | número   | `2`           | O nível de permissão que pode agir sobre reclamos de outro dono, e salta os limites abaixo em `claim for` (0 a 4)                                                                                                                                                                                                             |
| `item`                   | texto    | vazio         | O item de reclamo, como `modid:name`. Vazio significa nenhum item de reclamo                                                                                                                                                                                                                                                  |
| `itemConsume`            | booleano | `false`       | `true`: cada chunk reclamado gasta um item de reclamo, e libertar um chunk não devolve nenhum. `false`: reclamar não gasta item nenhum                                                                                                                                                                                        |
| `block`                  | texto    | vazio         | O bloco de reclamo, como `modid:name`. Vazio significa nenhum bloco de reclamo                                                                                                                                                                                                                                                |
| `blockRadius`            | número   | `0`           | Quantos chunks, em cada direção, ocupa um bloco de reclamo colocado. 0 é só o seu próprio chunk (0 a 64)                                                                                                                                                                                                                      |
| `blockOverlap`           | texto    | `refuse`      | O que um bloco de reclamo faz quando o seu quadrado encontra um chunk de outro dono. `refuse` cancela a colocação; `skip` toma só os chunks livres                                                                                                                                                                            |
| `claimCheckTicks`        | número   | `100`         | Com que frequência, em ticks, os blocos de reclamo carregados são verificados quanto a terem sido partidos ou movidos (1 a 1200)                                                                                                                                                                                              |
| `limitMode`              | texto    | `flat`        | `flat` dá a todos `limit`; `perMember` dá `limitPerMember` por cada membro da equipa; `score` lê o objetivo do marcador `limitScore`                                                                                                                                                                                          |
| `limit`                  | número   | `16`          | O máximo de chunks que cada reclamante pode ter no modo `flat`. 0 significa nenhum reclamo para esse dono                                                                                                                                                                                                                     |
| `limitPerMember`         | número   | `4`           | Os chunks que cada membro da equipa soma no modo `perMember`. Um jogador é um membro                                                                                                                                                                                                                                          |
| `limitScore`             | texto    | vazio         | O objetivo que guarda o limite de cada reclamante no modo `score`. O limite de uma equipa é a soma das pontuações dos seus membros                                                                                                                                                                                            |
| `mustTouch`              | booleano | `false`       | `true`: um novo chunk tem de partilhar uma aresta com um chunk que o dono já tem, exceto o primeiro reclamo do dono. `false`: um novo chunk pode ficar isolado                                                                                                                                                                |
| `minDistance`            | número   | `0`           | O mínimo de chunks que um novo reclamo mantém entre si e o reclamo de outro dono. 0 permite tocar-se                                                                                                                                                                                                                          |
| `spawnRadius`            | número   | `0`           | Nenhum reclamo a menos deste número de chunks do ponto de spawn da dimensão (0 a 64)                                                                                                                                                                                                                                          |
| `dimensions`             | lista    | vazio         | As dimensões onde os reclamos funcionam, por id ou `namespace:name` de um ficheiro de dimensão do pack. Vazio significa todas as dimensões                                                                                                                                                                                    |
| `dimensionsAreBlacklist` | booleano | `false`       | `true`: os reclamos não funcionam em `dimensions`. `false`: funcionam só nelas                                                                                                                                                                                                                                                |
| `orphanAccess`           | texto    | `locked`      | Terreno cujo dono já não existe. `locked` deixa todos de fora, exceto operadores; `open` deixa entrar todos e ignora as proteções ali, mantendo o chunk ocupado                                                                                                                                                               |
| `fakePlayers`            | texto    | `deny`        | Se jogadores falsos, como máquinas, podem agir em reclamos de outros. `deny` impede; `allow` permite; `owner` deixa passar apenas o que traz o UUID de um membro do dono do reclamo (uma máquina colocada por um membro, como o FTB faz), e trava os restantes. Um jogador falso é um sem ligação ou um `FakePlayer` do Forge |
| `fakePlayerBlocks`       | texto    | `source`      | Quem é dono de um bloco colocado por um jogador falso, quando as etiquetas de propriedade marcam blocos: `source` segue a origem da equipa, por isso um jogador falso com o UUID de um membro atribui o bloco a um grupo do FTB mas não a uma equipa do marcador; `none` deixa todos esses blocos sem dono                    |
| `ftbAllies`              | texto    | `none`        | Lido com `teamSource` `ftb`: `none` deixa entrar só os membros do dono; `ally` inclui também os aliados definidos pelo grupo do FTB (o predefinido do FTB para editar e interagir é aliado). Os aliados podem usar e construir, mas não libertar                                                                              |
| `ftbClaimsOnRdpl`        | texto    | `allow`       | Se o comando de reclamar chunks do FTB Utilities pode reclamar um chunk que uma reivindicação do RDPL retém ou ainda está a limpar: `allow` deixa a decisão ao FTB; `deny` cancela o reclamo do FTB e diz ao jogador `Este chunk é retido por uma reivindicação do RDPL`. Os reclamos administrativos do FTB não são travados |
| `dissolveOnFtbLand`      | texto    | `purge`       | Com `claimOnDissolve` `remove`: `purge` limpa um chunk libertado mesmo que o FTB Utilities o tenha reclamado depois; `skip` deixa de limpar um chunk que o FTB retém e não toca nos blocos dele                                                                                                                               |
| `denyMessage`            | booleano | `true`        | `true`: um jogador travado por um reclamo é avisado, no máximo uma vez por segundo. `false`: não é avisado                                                                                                                                                                                                                    |
| `protectBreak`           | booleano | `false`       | `true`: os outros não podem partir blocos, nem atingir molduras de item, quadros e suportes de armadura, num reclamo. `false`: podem                                                                                                                                                                                          |
| `protectPlace`           | booleano | `false`       | `true`: os outros não podem colocar blocos, nem encher baldes, num reclamo. `false`: podem                                                                                                                                                                                                                                    |
| `protectUse`             | booleano | `false`       | `true`: os outros não podem usar os blocos que `useBlocks` indica, a menos que `useExceptions` o permita, nem abrir o inventário de uma entidade num reclamo. `false`: podem                                                                                                                                                  |
| `useBlocks`              | lista    | `*`           | Os blocos que `protectUse` impede os outros de usar, como `modid:name`, `modid:*`, ou `*` para todos os blocos                                                                                                                                                                                                                |
| `useExceptions`          | lista    | vazio         | Os blocos que `protectUse` deixa os outros usar na mesma, escritos como `useBlocks`                                                                                                                                                                                                                                           |
| `protectExplosions`      | booleano | `false`       | `true`: as explosões não destroem blocos num reclamo. `false`: destroem                                                                                                                                                                                                                                                       |
| `protectMobGriefing`     | booleano | `false`       | `true`: um mob parado num reclamo não pode alterar os seus blocos, como um enderman a levar um ou um zombie a partir uma porta. `false`: pode                                                                                                                                                                                 |
| `protectFluids`          | booleano | `false`       | `true`: os fluidos não entram num reclamo a partir de terreno detido por outro. `false`: entram                                                                                                                                                                                                                               |
| `protectPistons`         | booleano | `false`       | `true`: os pistões não podem empurrar blocos para dentro ou para fora de um reclamo a partir de fora. `false`: podem                                                                                                                                                                                                          |
| `protectFire`            | booleano | `false`       | `true`: o fogo não se propaga para dentro de um reclamo a partir de fora, nem queima os seus blocos. `false`: propaga-se e queima                                                                                                                                                                                             |
| `mobGriefingAt`          | texto    | `mob`         | Onde `protectMobGriefing` olha. `mob`: no bloco onde o mob está. `block`: no bloco em que trabalha, como faz um mob que escava ou um assaltante que parte uma porta. `either`: em ambos. O trabalho na bigorna e as recolhas de itens pelos mobs seguem a mesma regra                                                         |
| `mobGriefingOwners`      | booleano | `false`       | `true`: um mob cuja equipa do scoreboard é dona do reclamo pode continuar a alterar os seus blocos. `false`: os mobs do próprio dono são recusados como quaisquer outros                                                                                                                                                      |
| `protectGrowth`          | booleano | `false`       | `true`: uma árvore que cresce a partir de uma regra `tree_growth` salta todos os blocos que cairiam num reclamo de outra pessoa, ou que uma regra `place` de zona recusa. `false`: as árvores crescem para qualquer reclamo                                                                                                   |
| `protectMobSpawning`     | booleano | `false`       | `true`: mobs hostis não nascem num reclamo. Um spawner só é contido quando `gateSpawners` é `true`. `false`: nascem como antes                                                                                                                                                                                                |
| `gateSpawners`           | booleano | `false`       | `true`: os spawners obedecem às condições de nascimento, aos bloqueios de nascimento e também a `protectMobSpawning`. `false`: um spawner ignora-os                                                                                                                                                                           |
| `protectPvp`             | booleano | `false`       | `true`: os jogadores não se podem ferir uns aos outros num reclamo. Os membros do dono não são isentos entre si. `false`: podem                                                                                                                                                                                               |
| `protectStorageMobs`     | booleano | `false`       | `true`: os outros não podem abrir o armazenamento de um mob num reclamo com um clique furtivo, nem despejar-lhe um balde. Os membros do dono e os operadores passam. `false`: os outros podem                                                                                                                                 |
| `message`                | booleano | `false`       | `true`: um jogador que atravessa a aresta de um reclamo é avisado de quem é o terreno. `false`: não é avisado                                                                                                                                                                                                                 |
| `messageWilderness`      | booleano | `false`       | `true`: um jogador que passa de um reclamo para terreno não reclamado também é avisado disso. `false`: não é avisado                                                                                                                                                                                                          |
| `claimOnDissolve`        | texto    | `keep`        | O que acontece aos reclamos de um dono dissolvido. `keep` os deixa com o dono extinto; `release` os torna livres; `remove` retoma o terreno e desfaz o que nele foi construído                                                                                                                                                |
| `restore`                | booleano | `false`       | `true`: com `remove`, um chunk é primeiro restaurado a partir da cópia original, onde a cópia cobre. `false`: a cópia não é usada                                                                                                                                                                                             |
| `regenerate`             | booleano | `false`       | `true`: com `remove`, um chunk que o restauro não cobre é regenerado a partir da semente do mundo. `false`: não é regenerado                                                                                                                                                                                                  |
| `restorePerTick`         | número   | `1`           | Quantas secções são restauradas ou regeneradas a cada tick, todos os chunks em conjunto (1 ou mais)                                                                                                                                                                                                                           |
| `movePlayers`            | booleano | `true`        | `true`: os jogadores dentro de um chunk prestes a ser restaurado ou regenerado são retirados de lá antes. `false`: ficam onde estão                                                                                                                                                                                           |
| `entities`               | texto    | `keep`        | O que acontece às entidades num chunk restaurado ou regenerado. `keep` as deixa; `remove` retira todas as entidades que não sejam jogadores                                                                                                                                                                                   |
| `ftbPolicy`              | texto    | `independent` | Como os reclamos ficam ao lado dos reclamos do FTB Utilities: `independent` os ignora; `yield` deixa os chunks do FTB ao FTB; `exclusive` recusa reclamos do RDPL enquanto houver reclamos do FTB ativos                                                                                                                      |

**Reclamar.** `command` lista as formas de `/rdplserver claim`, e só quando está em `methods`. `item` reclama o chunk onde é usado, ou o chunk em que o jogador está quando usado no ar, e agachar-se com ele liberta. `block` reclama o chunk de um bloco de reclamo colocado, ou cada chunk de um quadrado de `blockRadius` à volta dele, e partir o bloco liberta exatamente os chunks que criou. Qualquer membro de uma equipa pode reclamar e libertar por ela, já que as equipas do marcador não têm líder.

**Limites.** Um novo reclamo é verificado por esta ordem, e a primeira verificação que falha dá a sua única mensagem: dimensão, raio de spawn, ocupado por outro dono, um chunk ainda a ser limpo, o limite, `mustTouch`, `minDistance`. Os operadores que reclamam com `claim for` saltam o limite, `mustTouch`, `minDistance` e `spawnRadius`. Um limite de 0 significa nenhum reclamo para esse dono.

**Proteção.** Um membro do dono do reclamo passa, e também um operador com `opLevel` ou superior. Cada chave `protect*` é um manipulador próprio do evento do jogo, com prioridade normal, por isso uma recusa do FTB Utilities chega primeiro e só aparece uma mensagem. `protectPlace` cobre também as formas com entidades de colocar e de usar baldes, e `protectStorageMobs` é um manipulador próprio que não precisa de nenhum dos outros; `protectUse` cobre também molduras de itens, suportes de armadura e foguetes do pack, e `protectBreak` impede também que os outros acertem num foguete do pack; `protectPlace` impede também que os outros coloquem um item de foguete numa plataforma de aterragem. Funis, distribuidores e outras máquinas que movem itens sem jogador não são travados, nem um mod que altera blocos por uma chamada direta. Os mobs de fora de um reclamo que nele entrem à força não são cobertos por `protectMobGriefing`.

**Mensagens de entrada e saída.** Com `message`, um jogador que atravessa a aresta de um reclamo para outro dono vê na barra de ação `Entering <owner>'s land` ou `Leaving <owner>'s land`, a verde para um membro, a vermelho para os outros e a amarelo para terreno sem dono. `messageWilderness` acrescenta `Wilderness` quando um jogador passa de um reclamo para terreno não reclamado. Teletransportes e renascimentos contam como travessia na verificação seguinte.

**Dissolução.** Quando uma equipa é retirada do marcador, ou um grupo FTB é eliminado com `onFtbTeamDeleted`, `claimOnDissolve` decide os seus reclamos. `keep` os mantém sob o dono extinto, por isso `orphanAccess` decide quem pode entrar. `release` os liberta de imediato, e os blocos próprios do terreno seguem `onDissolve`. `remove` os liberta de imediato e depois trabalha chunk a chunk, por ordem: restauro, se `restore` estiver a `true` e a cópia original cobrir o chunk; regeneração, se `regenerate` estiver a `true`; caso contrário, só os blocos próprios são retirados, como diz `removeAs`. A restauração lê a cópia original guardada em `rdpl-pristine/<world>` ao lado da gravação. A regeneração refaz a forma do terreno só a partir da semente, sem árvores, minérios ou estruturas, por isso um resultado fiel exige um restauro numa área pré-gerada. Restauro e regeneração substituem todos os blocos do chunk, seja quem for que os colocou. O trabalho é feito aos poucos: um chunk entra na fila quando carrega, as secções de `restorePerTick` são feitas a cada tick, e um chunk com um jogador lá dentro espera, a menos que `movePlayers` leve o jogador ao sítio seguro mais próximo fora de todos os chunks pendentes. `entities` decide se os mobs, itens e veículos de um chunk restaurado ficam.

**FTB Utilities.** `ftbPolicy` é lida à parte, e os reclamos do RDPL e os do FTB Utilities são registos separados. `independent` (o predefinito) ignora os reclamos do FTB. `yield` recusa um reclamo sobre um chunk que o FTB detém e deixa a proteção ali ao FTB, por isso um reclamo feito antes de o FTB tomar o chunk deixa de proteger enquanto o FTB o tiver. `exclusive` recusa todo o reclamo do RDPL, indica ao jogador o comando de reclamo do FTB, e desliga a proteção do RDPL enquanto houver reclamos do FTB ativos. Sem reclamos do FTB ativos, `yield` e `exclusive` agem como `independent`, e uma linha é registada no arranque do servidor. Em modo `yield`, as mensagens de entrada e saída ignoram os terrenos que o FTB retém. Com `teamSource` `ftb`, os limites `perMember` e `score` contam os membros do grupo do FTB, e `claim for` e `claims` aceitam o ID ou o título de um grupo.

#### The One Probe e Hwyla

Com o The One Probe ou o Hwyla instalado, olhar para um bloco mostra o seu reclamo e a sua dureza. Nada é definido num pack: cada linha aparece só quando o pack usa a funcionalidade por trás dela, e o texto vem do ficheiro de idioma.

| Linha               | Mostrada quando                                    | O que diz                                                                                                |
| ------------------- | -------------------------------------------------- | -------------------------------------------------------------------------------------------------------- |
| `Claimed by <name>` | `methods` nas definições do reclamo não está vazio | A equipa ou jogador que é dono do reclamo que cobre o bloco, tal como o `claimWho` o indica              |
| `Unclaimed`         | `methods` não está vazio                           | Nenhum reclamo cobre o bloco, ou o reclamo cede ao FTB Utilities ali                                     |
| `Hardness <number>` | há uma definição de dureza carregada               | A dureza do bloco vezes o multiplicador de mineração da definição correspondente para o jogador que olha |
| `Unbreakable`       | há uma definição de dureza carregada               | A dureza própria do bloco é inferior a 0                                                                 |

O The One Probe mostra todas as linhas para todos os blocos. O Hwyla lê o reclamo do servidor, que só pede para blocos que têm uma entidade de bloco, pelo que um bloco simples mostra a sua dureza mas nenhuma linha de reclamo.

### Regras de zona

*equipas*

`<namespace>/zones/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, há uma zona por ficheiro, e vários ficheiros somam-se. Uma zona é uma área fixa de uma dimensão onde os jogadores não podem partir, colocar, usar ou abrir certas coisas, nem voar. É uma regra estática e não precisa de reclamação.

```json
{
  "id": "rift_rules",
  "where": { "dimension": "ftb:rift", "box": [-256, -64, -207, 192, 320, 256], "claim": false },
  "except": { "creative": true, "tag": "builder" },
  "break": { "allow": ["#minecraft:logs"] },
  "place": { "deny": "all", "on": ["#mypack:altar_base"] },
  "use": { "deny": ["minecraft:ender_pearl"] },
  "open": { "allow": ["minecraft:chest"] },
  "fly": false,
  "message": "mypack.rift.nope"
}
```

`enter` e `leave` aceitam a forma de objeto, com `runs` e os membros de script ao lado, e a função executa primeiro, depois o script. `when` aceita um membro `script` ao lado das suas chaves JSON: a zona aplica-se enquanto o script devolver verdadeiro. Um script `when` que falha conta como falso, por isso a zona não se aplica, e o registo indica-o. Os membros de script estão descritos em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

```json
{
  "id": "gate_rules",
  "where": { "dimension": "minecraft:overworld", "box": [100, 0, 100, 140, 255, 140] },
  "when": { "scriptFile": "scripts/gate_open.js" },
  "enter": { "runs": "mypack:gate_enter", "scriptFile": "scripts/gate_enter.js", "args": { "gate": "north" } },
  "leave": { "scriptFile": "scripts/gate_leave.js", "include": ["scripts/common.js"] }
}
```

Um segundo ficheiro de zona, que mantém ferramentas e dano fora de uma caixa para toda a gente, exceto para jogadores em modo criativo. Os jogadores em modo criativo podem continuar a usar enxadas e a ferir animais ali:

```json
{
  "id": "farm_guard",
  "where": { "dimension": "minecraft:overworld", "box": [100, 0, 100, 140, 255, 140] },
  "except": { "creative": true },
  "denyToolActions": ["hoe_till", "axe_strip", "shovel_flatten"],
  "damage": { "entities": ["minecraft:cow", "minecraft:pig", "#creature"], "unlessAttackerInside": true },
  "open": { "allow": ["minecraft:chest"], "close": true }
}
```

| Chave             | Obrigatória | Valor          | Padrão             | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ----------------- | ----------- | -------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`              | não         | texto          | o nome do ficheiro | O nome que o log usa para a zona                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `where`           | não         | objeto         | o mundo inteiro    | Onde fica a zona. Um jogador está na zona quando todos os âmbitos indicados correspondem. Ver abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `except`          | não         | objeto         | ninguém            | Os jogadores que a zona deixa em paz. Ver abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `break`           | não         | objeto         | sem regra          | Que blocos um jogador pode partir. Ver abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `place`           | não         | objeto         | sem regra          | Que blocos um jogador pode colocar, e em cima de que podem estar. Ver abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `use`             | não         | objeto         | sem regra          | Que itens um jogador pode usar com clique direito                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `open`            | não         | objeto         | sem regra          | Que contentores um jogador pode abrir                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `denyToolActions` | não         | texto ou lista | nenhum             | Ações de ferramenta recusadas dentro da zona. No 1.12.2, `hoe_till` (uma enxada que transforma terra, relva ou um caminho de relva em terra lavrada) e `shovel_flatten` (uma pá que transforma um bloco de relva num caminho) funcionam. `axe_strip` é registado no log como `denies axe_strip, which 1.12.2 cannot do since logs cannot be stripped; ignoring that entry`, porque no 1.12.2 os troncos não podem ser descascados. Os nomes não distinguem maiúsculas. O bloco trabalhado tem de estar dentro da zona, e o jogador recusado vê a `message` da zona. Um valor que não é nem texto nem lista, uma entrada que não é texto, e um nome que não é nenhum dos três são cada um registados no log e ignorados |
| `damage`          | não         | objeto         | nenhum             | Protege seres vivos de dano dentro da zona. Ver abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `mobs`            | não         | objeto         | nenhum             | `{"deny": [ids ou tipos]}`: os seres vivos destes ids, ou tipos como `#monster`, são removidos assim que nascem ou são invocados dentro da zona, e os nascimentos naturais aí são recusados. Os mobs já no mundo ficam. Os jogadores e `except` não contam                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `fly`             | não         | booleano       | `true`             | `false`: uma vez por segundo, um jogador dentro da zona que esteja a voar é trazido ao chão e perde a capacidade de voar, a menos que esteja em modo criativo ou espetador, caso em que só o voo para                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `message`         | não         | texto          | `rdpl.zone.denied` | Uma chave de lang mostrada acima da barra de atalhos ao jogador recusado, no máximo a cada dois segundos. A predefinição diz `Não podes fazer isso aqui`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |

| Chave de `where` | Valor                       | O que faz                                                                                                                                          |
| ---------------- | --------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`      | nome de dimensão            | Só esta dimensão, escrita como em todo o lado no RDPL: um número, ou o nome com ou sem o seu namespace. Omitido: todas as dimensões                |
| `dimensions`     | lista de nomes de dimensões | Só estas dimensões, com o mesmo nome. Se omitido: todas as dimensões. Com `dimension` também, ambos têm de corresponder                            |
| `environments`   | lista de nomes              | Só onde um destes ambientes está ativo no bloco, como em [Ambientes](06-the-world-1.md#ambientes). Se omitido: qualquer um                         |
| `seasons`        | lista de nomes              | Só enquanto a dimensão está numa destas estações. Se omitido: qualquer uma                                                                         |
| `biomes`         | lista de nomes              | Só nestes biomas, com os nomes usados em todo o lado, e `#nome` para um tipo de bioma. Se omitido: qualquer um                                     |
| `structures`     | lista de nomes              | Só a menos de 32 blocos de uma destas estruturas, com os nomes como em `structures` de uma carta. Se omitido: qualquer uma                         |
| `team`           | lista de nomes de equipas   | Só para jogadores numa destas equipas do scoreboard. Uma zona com `team` não se aplica a dano sem atacante jogador. Se omitido: todos os jogadores |
| `box`            | seis números de blocos      | `[x1, y1, z1, x2, y2, z2]`, dois cantos opostos em qualquer ordem, ambos incluídos. O bloco trabalhado tem de estar dentro. Omitido: sem limite    |
| `claim`          | booleano                    | `true`: só dentro dos chunks reclamados em [Chunks reclamados](#chunks-reclamados). `false` ou omitido: as reclamações não contam                  |

| Chave de `except` | Valor                     | O que faz                                                                                                                                                                                  |
| ----------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `creative`        | booleano                  | `true`: os jogadores em modo criativo são ignorados                                                                                                                                        |
| `tag`             | texto                     | Os jogadores com esta tag de scoreboard, definida com `/tag`, são ignorados                                                                                                                |
| `team`            | lista de nomes de equipas | Os jogadores numa destas equipas do scoreboard são ignorados                                                                                                                               |
| `standing`        | objeto                    | Os jogadores que a cumprem são ignorados. Aceita as mesmas chaves do standing de um portão: `team`, `notTeam`, `anyTeam`, `tag`, `objective` com `scoreAtLeast`, `scoreOf` e `dietAtLeast` |

`break`, `place`, `use` e `open` aceitam cada uma destas chaves. Todas são opcionais, e uma regra sem nenhuma delas é ignorada e o log avisa.

| Chave      | Valor                 | O que faz                                                                                                                                                                                        |
| ---------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `allow`    | lista de ids ou nomes | Só estes são permitidos, tudo o resto é recusado                                                                                                                                                 |
| `deny`     | lista, ou `"all"`     | Estes são recusados. `"all"` recusa tudo                                                                                                                                                         |
| `on`       | lista de ids ou nomes | Só em `place`: um bloco só pode ser colocado quando o bloco por baixo é um destes. Aplica-se por cima de `allow` e `deny`, por isso uma colocação que as outras chaves recusam continua recusada |
| `close`    | booleano              | Só em `open`: também fecha um contentor que já está aberto. Predefinição `false`. Ver abaixo                                                                                                     |
| `entities` | booleano              | Só em `open` e `break`: a regra também julga as entidades pelo seu id, como `minecraft:chest_minecart`, com `modid:*` para um namespace. Por omissão `false`. Ver abaixo                         |

Uma entrada é um id de bloco ou item como `minecraft:chest`, um id com valor de dano como `minecraft:log:2`, um id que termina em `*` para um namespace inteiro como `minecraft:*`, ou `#nome` para um nome do dicionário de minérios, já que o 1.12.2 não tem tags. Um nome do dicionário de minérios que nada regista é registado no log como erro e não corresponde a nada. `break`, `place` e `open` correspondem a blocos, `use` corresponde ao item na mão do jogador, e `on` corresponde ao bloco por baixo.

**`open`** identifica os contentores pelo bloco do contentor que foi clicado, já que o 1.12.2 não tem nomes de contentores, e o log avisa quando uma zona tem uma regra `open`. A regra aplica-se só a um bloco que guarda itens (um baú, uma fornalha, um funil), a uma mesa de trabalho ou a uma bigorna. Qualquer outro bloco nunca é recusado por `open`, seja o que for que `allow` liste. Um bloco de passagem do pack conta como um que guarda itens, por isso uma lista `open` também o para. Um clique recusado não faz nada, por isso o contentor nunca abre.

**`entities`** faz a regra julgar as entidades tal como os blocos, e com esta chave omitida ou `false` as entidades nunca são julgadas. Em `open`, um clique direito numa entidade que guarda itens (um mob com armazenamento, um foguete, uma vagoneta com baú, um cavalo) é recusado quando a lista recusa o seu id de entidade, e a mesma recusa impede que um clique furtivo abra um mob de armazenamento e que um balde seja despejado nele. Em `break`, bater em qualquer entidade é recusado quando a lista recusa o seu id, que é a forma de uma zona manter os foguetes e a carga seguros. `allow` lista os ids que continuam permitidos, `deny` os ids recusados, e `"all"` recusa todas as entidades. A `message` da zona é mostrada ao jogador.

**`use`** recusa só o item. Um clique direito sobre um bloco com um item recusado continua a acionar o bloco, como carregar num botão. O bloco sob o clique não faz parte da regra.

**`damage`** recusa dano aos seres vivos listados enquanto estão dentro da zona, seja onde for que esteja o atacante. O bloco onde a entidade está é o testado contra `where`. Uma entrada de `entities` é um id de entidade como `minecraft:pig`, com ou sem o namespace `minecraft:`, ou um tipo: `#monster`, `#creature`, `#ambient`, `#water_creature` ou `#skeleton`. O dano que passa pelo modo criativo, como o vazio ou `/kill`, nunca é recusado. Um jogador que ataca e corresponde a `except` nunca é recusado, por isso uma zona que exclui os jogadores criativos mantém os seus ataques a funcionar. Um atacante recusado que é jogador vê a `message` da zona; os outros atacantes são parados sem mensagem. Um `damage` que não é objeto, um `entities` que não é lista, um tipo que não é um dos cinco, uma entrada que não é texto, ou uma lista `entities` sem nada utilizável é registado no log e o `damage` é ignorado.

| Chave de `damage`      | Obrigatória | Valor                | Padrão  | O que faz                                                                                                      |
| ---------------------- | ----------- | -------------------- | ------- | -------------------------------------------------------------------------------------------------------------- |
| `entities`             | sim         | lista de ids e tipos | nenhum  | As criaturas que a zona protege                                                                                |
| `unlessAttackerInside` | não         | booleano             | `false` | `true`: o dano de um atacante que também está dentro da zona é permitido, e só o dano vindo de fora é recusado |
| `allowNoAttacker`      | não         | booleano             | `false` | `true`: o dano sem atacante, como uma queda, fogo ou lava, é permitido. `false`: também é recusado             |

Um valor de `unlessAttackerInside` ou `allowNoAttacker` que não seja `true` ou `false` é registado no log e conta como `false`.

**`close`** faz com que `open` julgue mais do que o bloco que foi clicado. Com ele, um contentor que um jogador abriu clicando num bloco fora da zona é fechado logo a seguir, enquanto o jogador está dentro da zona, se a regra `open` recusar esse bloco. O jogador vê a `message` da zona. Sem ele, só conta o bloco clicado. `close` só é lido em `open` e conta como `false` a menos que seja `true` ou `false`, caso contrário é registado no log. Fecha contentores abertos por um clique num bloco, não os abertos de outra forma.

Um ficheiro de zona sem nenhuma das chaves `break`, `place`, `use`, `open`, `damage`, `mobs`, `denyToolActions` ou `fly: false` é ignorado, e o log diz isso. Um `where.box` com um número de valores diferente de seis é registado no log como `gives a box of N numbers, it needs 6 (x1, y1, z1, x2, y2, z2), ignoring the zone`, e a zona não é carregada.

**Quem está na zona.** `break`, `place` e `open` olham para o bloco que é partido, colocado ou clicado, por isso um jogador de fora não consegue trabalhar blocos dentro da zona, e um jogador de dentro pode trabalhar blocos de fora. `use` sobre um bloco funciona da mesma forma, enquanto `use` no ar e `fly` olham para o bloco em que o jogador está. Uma zona sem `where` abrange todos no mundo. Os jogadores que correspondem a `except` nunca são recusados nem trazidos ao chão.

**Voo.** `fly: false` só desliga o voo. Um jogador que sai da zona mantém o voo desligado até que outra coisa o volte a dar, como o modo criativo ou um comando.

Sem ficheiros, nada fica restrito. O log escreve `Loaded N zone(s)` quando os ficheiros carregam, e `/rdplserver reload` volta a carregá-los.

## Pontuação

*modos de jogo*

`<namespace>/scoring/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Cada ficheiro é um objetivo.

Um objetivo é um objetivo real no quadro de pontuação do próprio jogo, pelo que `/scoreboard players list` o lê e ele mantém as suas pontuações quando o mundo é guardado e recarregado. `criterion` é o que o jogo conta sozinho: `dummy` para uma pontuação que só este pacote move, ou `deathCount`, `playerKillCount`, `totalKillCount`, `health`, ou qualquer nome `stat.` ou `achievement.` que o jogo conheça.

```json
{
  "name": "kaboom",
  "displayName": "Kills",
  "criterion": "dummy",
  "render": "integer",
  "individuals": true,
  "carries": false,
  "awardsTo": "wins",
  "display": "sidebar",
  "teamTotals": true,
  "tiebreak": true,
  "points": {
    "kill": { "mypack:zombie_a": 1, "mypack:zombie_b": 1 },
    "death": -1,
    "revive": 2,
    "raid": true,
    "order": true,
    "ownKill": -1
  },
  "opens": {
    "by": "leader",
    "lobby": "0,64,0",
    "says": "Waiting for {leader} to start the round",
    "leaderSays": "Type /rdpl round start",
    "lobbyJoins": true,
    "joinsSays": "Round is in progress, you can join after it ends"
  },
  "ends": {
    "afterMinutes": 10,
    "atScore": 50,
    "afterRounds": 5,
    "lastStanding": true,
    "outSays": "You are out until the round ends",
    "locksTeams": true,
    "resets": true,
    "intermissionSeconds": 10,
    "intermissionSays": "Round cooldown {seconds}",
    "startsSays": "Round starting in {seconds}"
  },
  "results": {
    "card": true,
    "title": "Final standings",
    "icon": "minecraft:tnt",
    "seconds": 15,
    "image": "mypack:textures/gui/result.png",
    "background": "1E2630"
  }
}
```

### O objetivo

*pontuação*

| Definição     | Tipo     | Predefinição          | O que faz                                                                                                                                                                                                                                                                                                                            |
| ------------- | -------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`        | texto    | o nome do ficheiro    | O nome do objetivo no quadro de pontuação, 1 a 16 caracteres                                                                                                                                                                                                                                                                         |
| `displayName` | texto    | o nome                | O que é mostrado aos jogadores em vez do nome                                                                                                                                                                                                                                                                                        |
| `criterion`   | texto    | `dummy`               | O que o jogo conta sozinho. Um desconhecido é recusado com uma linha a dizê-lo                                                                                                                                                                                                                                                       |
| `display`     | texto    | vazio                 | `sidebar`, `list`, `belowName` ou `sidebar.team.<color>`. Vazio não o mostra em lado nenhum; não há nenhum ecrã de quadro de pontuação para abrir                                                                                                                                                                                    |
| `render`      | texto    | o do próprio critério | `integer` ou `hearts`                                                                                                                                                                                                                                                                                                                |
| `teamTotals`  | booleano | `true`                | `true`: os pontos caem numa linha com o nome da equipa do membro. `false`: não caem                                                                                                                                                                                                                                                  |
| `individuals` | booleano | `false`               | `true`: os pontos caem também numa linha para o próprio membro. `false`: não caem                                                                                                                                                                                                                                                    |
| `carries`     | booleano | `false`               | `true`: o objetivo sobrevive a uma reposição do mapa em vez de ser apagado com ela. Uma contagem de vitórias por ronda numa partida é um exemplo. `false`: é apagado na reposição                                                                                                                                                    |
| `awardsTo`    | texto    | vazio                 | Outro objetivo a que este entrega um ponto quando termina, ao lado que liderou. Classificações empatadas não entregam nada                                                                                                                                                                                                           |
| `tiebreak`    | booleano | `false`               | `true`: uma ronda que termina empatada no topo sorteia um dos lados empatados com o aleatório do mundo, regista o sorteio e atribui-lhe o prémio como de costume. Uma partida, um objetivo sem `awardsTo`, sorteia da mesma maneira e indica o lado sorteado no topo dos seus resultados. `false`: um topo empatado fica como empate |

### Pontos

*pontuação*

| Definição           | Tipo           | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                  |
| ------------------- | -------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `points.kill`       | objeto         | vazio        | Id de entidade para pontos, creditados ao lado do matador. `minecraft:player` pontua a morte de um jogador; `entity@rank`, como `minecraft:zombie@brute`, pontua só um mob desse nível                                                                                                                                                     |
| `points.kill` keys  | texto          | nenhum       | Além de `id` e `id@rank`, uma chave pode ser um tipo (`#monster`, `#creature`, `#ambient` ou `#water_creature`), que pontua qualquer mob desse tipo, ou `*`, que pontua qualquer entidade. Um abate usa a chave mais específica que se aplica: `id@rank`, depois `id`, depois o tipo, depois `*`. Se omitido, só os ids e os ranks pontuam |
| `points.dimensions` | lista          | todas        | Ids das dimensões que pontuam. Os pontos de um abate, morte, reanimação, invasão ou ordem de trabalho só contam quando acontecem numa delas. Se omitido ou vazio, todas as dimensões pontuam                                                                                                                                               |
| `points.death`      | número inteiro | `0`          | Pontos sempre que um membro morre, seja como for que morreu. Pode ser negativo                                                                                                                                                                                                                                                             |
| `points.revive`     | número inteiro | `0`          | Pontos para o membro que reanima um colega caído, creditados a quem reanima. Podem ser negativos                                                                                                                                                                                                                                           |
| `points.raid`       | booleano       | `false`      | `true`: recebe os `points` de cada [invasão](#invasões) ganha: cada jogador ao alcance recebe essa quantia na linha do seu lado e, com `individuals`, também na sua própria. `false`: as invasões não dão pontos                                                                                                                           |
| `points.order`      | booleano       | `false`      | `true`: recolhe os `points` de cada [ordem de trabalho](05-creatures-and-hazards-2.md#ordens-de-trabalho) cumprida: cada jogador recompensado recebe essa quantidade na linha do seu lado e, com `individuals`, na própria. `false`: as ordens de trabalho não dão pontos                                                                  |
| `points.ownKill`    | número inteiro | `0`          | Pontos por uma morte provocada ao próprio lado do matador, no lugar do valor de `kill`. 0 não pontua nada por ela; um número negativo é uma penalização                                                                                                                                                                                    |

`points` é o que este mod acrescenta ao que o jogo conta, alimentado no mesmo objetivo para que `/scoreboard` continue a lê-lo. `kill` vale tantos pontos por id de entidade morta, creditados ao lado do matador; `death` vale tantos sempre que um membro de um lado morre, e pode ser negativo. Com `teamTotals`, os pontos caem numa linha com o nome da equipa, o que permite à barra lateral mostrar quatro lados em vez de uma linha por cada mob. `individuals` acrescenta também uma linha por membro, e vem com `false` por predefinição porque uma linha por UUID de mob parece ruído.

### Como termina uma ronda

*pontuação*

| Definição           | Tipo           | Predefinição                       | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ------------------- | -------------- | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `ends.atScore`      | número inteiro | `0`                                | A partida termina no momento em que um lado atinge este valor. 0 nunca termina por pontuação                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `ends.watchesBoard` | booleano       | `false`                            | `true`: o objetivo é lido uma vez por segundo, por isso uma pontuação subida por `/scoreboard`, por uma função, por `setScore` ou por um critério também termina a partida em `atScore`. `false`: só os pontos que este mod credita são verificados                                                                                                                                                                                                                                                                                                                                                                                                    |
| `ends.afterMinutes` | número inteiro | `0`                                | A partida termina passados tantos minutos. 0 nunca termina por tempo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `ends.afterRounds`  | número inteiro | `0`                                | Para um objetivo a que outro `awardsTo`: a partida termina quando tiverem sido atribuídas tantas rondas ao todo, seja quem for que as tenha ganho. 0 nunca termina por rondas                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `ends.lastStanding` | booleano       | `false`                            | `true`: a ronda termina quando só resta um lado de pé. Os lados em jogo são os que têm um jogador ou um mob vivo quando a ronda abre, dois no mínimo; um jogador que morre fica fora, de volta como espetador até a ronda acabar, e um lado cujos jogadores estão todos fora ou desaparecidos e cujos mobs estão todos mortos caiu. O lado que fica de pé ganha a ronda, e `awardsTo` regista-a para esse lado seja qual for a pontuação. Com `resets` e `opens.by: leader`, o jogo volta então ao lobby. O `standIn` de um lado não é invocado outra vez enquanto uma ronda assim decorre. `false`: a ronda não termina quando só resta um lado de pé |
| `ends.outSays`      | texto          | `You are out until the round ends` | O que é dito a um jogador eliminado. Vazio não diz nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `ends.locksTeams`   | booleano       | `true`                             | `true`: entrar num lado enquanto decorre uma ronda fica à espera de que a ronda acabe, para que ninguém caia a meio numa ronda com pontuação. `false`: um jogador pode entrar num lado a meio da ronda e cair numa ronda com pontuação                                                                                                                                                                                                                                                                                                                                                                                                                 |

`ends` termina a partida, no momento em que um lado atinge `atScore` ou quando passaram `afterMinutes`. As classificações são então mostradas, ordenadas pelo próprio jogo: como chat, ou como carta se `results` pedir uma. Um jogador sem este mod recebe as mesmas classificações em linhas de chat, para que ninguém fique sem resultado. Com `resets`, esse fim é o de uma ronda: as classificações ficam durante `intermissionSeconds` enquanto uma contagem decrescente corre na barra de ação, o mapa repõe-se nas boas-vindas, e a ronda seguinte abre depois de uma contagem de cinco segundos. `awardsTo` entrega a ronda ao lado que liderou, num objetivo que `carries` através da reposição. Um objetivo transportado pode terminar por si (`atScore` para uma melhor de vários, `afterRounds` para um número fixo) e a sua classificação é limpa na reposição seguinte, pelo que abre uma partida nova.

### Barra de chefe da ronda

*pontuação*

```json
{
  "name": "kaboom",
  "criterion": "dummy",
  "ends": { "afterMinutes": 10 },
  "bossBar": {
    "name": "Kaboom",
    "color": "blue",
    "style": "notched_10",
    "background": { "texture": "mymod:textures/gui/boss_back.png", "width": 182, "height": 19, "x": 0, "y": 0 }
  }
}
```

| Definição            | Tipo   | Predefinição                | O que faz                                                                                                                                                                                                                                                               |
| -------------------- | ------ | --------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bossBar`            | objeto | nenhum                      | Mostra uma barra de chefe a todos os jogadores enquanto a ronda decorre                                                                                                                                                                                                 |
| `bossBar.name`       | texto  | o `displayName` do objetivo | O título da barra                                                                                                                                                                                                                                                       |
| `bossBar.color`      | texto  | `purple`                    | `pink`, `blue`, `red`, `green`, `yellow`, `purple` ou `white`                                                                                                                                                                                                           |
| `bossBar.style`      | texto  | `progress`                  | `progress`, `notched_6`, `notched_10`, `notched_12` ou `notched_20`                                                                                                                                                                                                     |
| `bossBar.background` | objeto | nenhum                      | Uma textura desenhada atrás da barra e do título: `texture` (`namespace:caminho.png`, obrigatória), `width` e `height` (predefinição 182 e a altura da linha da barra), `x` e `y` (deslocamento a partir do canto superior esquerdo da linha do título, predefinição 0) |

A barra aparece quando a ronda começa e desaparece quando termina. Com `ends.afterMinutes`, esvazia à medida que o tempo passa. Caso contrário, com `ends.atScore`, enche à medida que o lado na frente se aproxima dessa pontuação. Sem nenhum dos dois, fica cheia. Um `color` ou `style` desconhecido é registado no log e usa-se a predefinição.

### Entre rondas

*pontuação*

| Definição                  | Tipo           | Predefinição                  | O que faz                                                                                                                                                                                 |
| -------------------------- | -------------- | ----------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ends.resets`              | booleano       | `false`                       | `true`: terminar a ronda repõe o mapa, como descrevem `resetSays` e as outras definições de reposição, e depois abre uma ronda nova. `false`: o mapa não é reposto quando a ronda termina |
| `ends.intermissionSeconds` | número inteiro | `10`                          | Durante quanto tempo as classificações ficam entre o fim e a reposição                                                                                                                    |
| `ends.intermissionSays`    | texto          | `Round cooldown {seconds}`    | Mostrado na barra de ação a cada segundo do intervalo depois de uma ronda terminar, com `{seconds}` a contar decrescentemente até à reposição. Vazio não mostra nada                      |
| `ends.startsSays`          | texto          | `Round starting in {seconds}` | Mostrado na barra de ação durante a contagem de cinco segundos que abre a ronda seguinte depois da reposição, com `{seconds}` a contar decrescentemente. Vazio não mostra nada            |

### O lobby

*pontuação*

As definições do objeto `opens` decidem quando uma ronda começa e onde os jogadores a esperam.

| Definição          | Tipo     | Predefinição                                       | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ------------------ | -------- | -------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `opens.by`         | texto    | `auto`                                             | `auto` abre a ronda seguinte por si, cinco segundos depois da reposição. `leader` mantém o jogo num lobby: depois da reposição, e quando o mundo carrega pela primeira vez, nada é pontuado e nenhum relógio corre, os lados podem ser livremente integrados e abandonados, e a ronda só abre quando o líder de um lado, ou um operador, executa `/rdpl round start`, e não enquanto alguém ainda estiver a ler a introdução do mundo; depois corre a contagem de cinco segundos, fazem-se os sorteios e cada lado é posto no seu `spawn`. Enquanto o mundo espera, até a contagem de cinco segundos terminar, os jogadores ficam onde estão e não podem partir, colocar, usar, bater ou largar nada nem sofrem dano, sendo-lhes mostrada a linha de espera quando tentam, e todos os outros seres vivos ficam parados: sem IA, sem movimento. Os comandos continuam a funcionar, pelo que se pode entrar nos lados e iniciar a ronda |
| `opens.says`       | texto    | `Waiting for {leader} to start the round`          | Mostrada de repente a meio do ecrã, como as boas-vindas, a cada jogador que não lidera: quando chega ao lobby depois da introdução, depois de as boas-vindas terem sido mostradas; quando o lobby volta a abrir depois de uma ronda; sempre que muda, quando um líder chega ou sai; e quando tentam algo que o lobby recusa. `{leader}` são os líderes de todos os lados, ou `a leader` enquanto ninguém lidera. Vazio não mostra nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `opens.leaderSays` | texto    | `Type /rdpl round start`                           | Mostrada da mesma forma e nos mesmos momentos a um jogador que lidera um lado, no lugar de `opens.says`. Vazio não mostra nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `opens.lobby`      | texto    | nenhum                                             | `x,y,z` na Superfície, ou `dimension:x,y,z` noutro mundo, como `-1:0,64,0`, onde todos esperam enquanto o lobby se mantém: cada jogador, e cada mob vivo de um lado, é posto num anel à volta desse ponto, cada um virado para o meio, pelo que ficam a olhar uns para os outros. A cada um é dado um arco tão largo como ele próprio mais dois blocos, para nenhum se sobrepor a outro, e o anel cresce à medida que chegam mais; é disposto de novo sempre que alguém entra ou sai. A altura é o piso em que estão, encontrado até três blocos para cima ou para baixo. Jogadores e mobs passam diretamente para esse mundo e de volta, sem portal construído. Quando a ronda abre, os jogadores vão para o `spawn` do seu lado, e um mob que ainda esteja de pé é devolvido ao sítio onde estava, no seu próprio mundo                                                                                                             |
| `opens.lobbyJoins` | booleano | `false`                                            | `true`: põe no lobby, como espetador, um jogador que inicia sessão a meio de uma ronda até ela terminar, em vez de onde terminou a sessão. Precisa de `opens.lobby`. `false`: o jogador volta a onde terminou a sessão                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `opens.joinsSays`  | texto    | `Round is in progress, you can join after it ends` | O que lhes é dito. Vazio não diz nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

### Repor uma ronda

*pontuação*

```json
{
  "name": "wall",
  "opens": { "by": "leader" },
  "ends": { "lastStanding": true, "resets": true },
  "reset": {
    "lead": "now",
    "players": "vote",
    "teams": ["miners", "raiders"],
    "passPercent": 51,
    "voteSeconds": 30,
    "cooldownSeconds": 60,
    "leadSays": "{player} reset the round",
    "voteSays": "{player} calls a vote to reset the round: /rdpl round vote yes or no, {seconds} seconds",
    "tallySays": "Reset the round? {yes} yes, {no} no, {seconds}",
    "passSays": "The vote passed, so the round is reset",
    "failSays": "The vote failed, so the round goes on"
  }
}
```

| Definição               | Tipo           | Predefinição                                                                              | O que faz                                                                                                                                                                                                                                                                                                                                 |
| ----------------------- | -------------- | ----------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `reset.lead`            | texto          | `none`                                                                                    | O que `/rdpl round reset` faz pelo líder de um lado enquanto uma ronda decorre. `now` termina a ronda de imediato e repõe o mapa; `vote` convoca antes uma votação; `none` não dá ao líder voto próprio, pelo que o líder convoca uma votação como qualquer outro jogador onde `players` o permitir. Um operador repõe sempre de imediato |
| `reset.players`         | texto          | `none`                                                                                    | `vote` deixa um jogador de qualquer lado convocar uma votação com `/rdpl round reset`. `none` deixa a reposição ao líder                                                                                                                                                                                                                  |
| `reset.teams`           | lista          | vazio                                                                                     | Os lados cujos jogadores podem convocar uma votação. Vazio é todos os lados                                                                                                                                                                                                                                                               |
| `reset.passPercent`     | número inteiro | `51`                                                                                      | A parte dos votantes, de 1 a 100, que tem de votar sim para a ronda ser reposta. `51` é mais de metade, `100` é todos                                                                                                                                                                                                                     |
| `reset.voteSeconds`     | número inteiro | `30`                                                                                      | Durante quanto tempo corre uma votação, cinco segundos no mínimo. Fecha mais cedo assim que o resultado é certo                                                                                                                                                                                                                           |
| `reset.cooldownSeconds` | número inteiro | `60`                                                                                      | Quanto tempo depois de uma votação falhada antes de se poder convocar outra. Um líder com `now` não é travado por isto                                                                                                                                                                                                                    |
| `reset.leadSays`        | texto          | `{player} reset the round`                                                                | Dito a todos quando a ronda é reposta de imediato, sendo `{player}` quem a repôs. Vazio não diz nada                                                                                                                                                                                                                                      |
| `reset.voteSays`        | texto          | `{player} calls a vote to reset the round: /rdpl round vote yes or no, {seconds} seconds` | Dito a todos quando se convoca uma votação, sendo `{player}` quem a convocou. Vazio não diz nada                                                                                                                                                                                                                                          |
| `reset.tallySays`       | texto          | `Reset the round? {yes} yes, {no} no, {seconds}`                                          | Mostrada na barra de ação a cada segundo de uma votação, com `{seconds}` a contar decrescentemente. Vazio não mostra nada                                                                                                                                                                                                                 |
| `reset.passSays`        | texto          | `The vote passed, so the round is reset`                                                  | Dito a todos quando uma votação passa. Vazio não diz nada                                                                                                                                                                                                                                                                                 |
| `reset.failSays`        | texto          | `The vote failed, so the round goes on`                                                   | Dito a todos quando uma votação falha. Vazio não diz nada                                                                                                                                                                                                                                                                                 |

Os corações ganhos pelo ficheiro de corações de um pack normalmente sobrevivem a uma reposição. Define `keepOnRound` como `false` no ficheiro de corações ([Recompensas de vida máxima](05-creatures-and-hazards-1.md#recompensas-de-vida-máxima)) e as contagens ganhas e os contadores de comidas consumidas de cada jogador online voltam a 0 quando a ronda é reposta e de novo quando a ronda seguinte começa.

Uma reposição interrompe a ronda onde ela está. As classificações são mostradas sob `The round was reset`, ninguém recebe a ronda, o intervalo conta decrescentemente e o mapa repõe-se como se a ronda tivesse terminado com `ends.resets`, de volta ao lobby onde `opens.by` é `leader`. Funciona quer a ronda terminasse ou não por si, mas não no lobby, durante a contagem que abre uma ronda, nem quando uma ronda já acabou e a sua reposição está a caminho; uma votação que ainda decorra nessa altura é descartada.

Todos os jogadores online de um lado votam, seja qual for o lado em que estão, com `/rdpl round vote yes` ou `no`, e podem mudar o voto enquanto a votação decorre. Quem convoca a votação votou sim, e um jogador que não tenha votado quando o tempo acaba conta como não. Num pacote com lados, um jogador sem lado nem convoca nem vota; num pacote sem lados, todos os jogadores online o fazem. É usado o primeiro ficheiro de pontuação cujo `reset` deixa alguém repor.

### Resultados

*pontuação*

| Definição            | Tipo           | Predefinição               | O que faz                                                                                    |
| -------------------- | -------------- | -------------------------- | -------------------------------------------------------------------------------------------- |
| `results.card`       | booleano       | `false`                    | `true`: mostra as classificações como carta em vez de chat. `false`: são mostradas como chat |
| `results.title`      | texto          | o nome e `results`         | O título da carta                                                                            |
| `results.icon`       | texto          | vazio                      | Um item desenhado na carta, p. ex. `minecraft:tnt`                                           |
| `results.image`      | texto          | vazio                      | Uma imagem desenhada na carta em vez de um item                                              |
| `results.background` | texto          | um cinzento-ardósia escuro | A cor de fundo da carta                                                                      |
| `results.seconds`    | número inteiro | `8`                        | Durante quanto tempo a carta fica, pelo menos um segundo                                     |

### Por turnos

*pontuação*

```json
{
  "name": "duel",
  "displayName": "Duel",
  "turns": {
    "order": "lowestFirst",
    "seconds": 45,
    "gapSeconds": 3,
    "held": "frozen",
    "endsAtScore": 10,
    "cycles": 5,
    "mobTypes": ["minecraft:zombie"],
    "mobTags": ["pawn"],
    "starts": ["mypack:your_turn"],
    "ends": ["mypack:turn_over"]
  }
}
```

| Definição           | Tipo           | Predefinição | O que faz                                                                                                                                                                                                                                                                                                           |
| ------------------- | -------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `turns.order`       | texto          | `fixed`      | Quem joga quando, decidido no início de cada ciclo. `fixed` mantém a ordem em que os lados foram vistos pela primeira vez, `random` baralha em cada ciclo, `lowestFirst` começa com a pontuação mais baixa neste objetivo, e `lastWinner` começa com o lado que ganhou a última ronda, os restantes pela ordem fixa |
| `turns.seconds`     | número inteiro | `60`         | Quanto dura um turno, pelo menos um segundo                                                                                                                                                                                                                                                                         |
| `turns.gapSeconds`  | número inteiro | `3`          | Uma pausa entre turnos, enquanto todos os lados esperam. 0 segue logo em frente                                                                                                                                                                                                                                     |
| `turns.held`        | texto          | `frozen`     | Como um jogador espera pela sua vez: `frozen` deixa-o parado e impede-o de bater, escavar, construir, usar ou largar, como o lobby faz; `spectator` ou `adventure` põe-no nesse modo de jogo até à sua vez e devolve-lhe o seu                                                                                      |
| `turns.endsAtScore` | número inteiro | `0`          | Os turnos terminam, e a ronda com eles, quando um lado atinge este valor no objetivo. 0 nunca termina por pontuação                                                                                                                                                                                                 |
| `turns.cycles`      | número inteiro | `0`          | Os turnos terminam, e a ronda com eles, após este número de ciclos, sendo um ciclo um turno para cada lado em jogo. 0 corre até outra coisa terminar a ronda                                                                                                                                                        |
| `turns.starts`      | lista          | vazio        | IDs de cartas mostradas aos jogadores de um grupo quando o seu turno começa. Ver [Cartas](#cartas)                                                                                                                                                                                                                  |
| `turns.ends`        | lista          | vazio        | IDs de cartas mostradas aos jogadores de um grupo quando o seu turno acaba                                                                                                                                                                                                                                          |
| `turns.mobTags`     | lista          | vazio        | Tags de scoreboard que trazem para os turnos um mob sem equipa, um grupo por tag                                                                                                                                                                                                                                    |
| `turns.skipDead`    | booleano       | `false`      | `true`: um lado cujo jogador está morto é saltado nos turnos até ele renascer, em vez de manter o turno. `false`: só um jogador derrubado ou em espetador é saltado                                                                                                                                                 |
| `turns.mobTypes`    | lista          | vazio        | IDs de entidades que trazem para os turnos um mob sem equipa, um grupo por id. As peças de um jogo de tabuleiro nunca são contadas como mobs                                                                                                                                                                        |

`turns` faz os lados jogarem por turnos enquanto uma ronda decorre. Cada equipa é um lado; sem equipas, cada jogador é um lado próprio, e um mob numa equipa vai com ela. Enquanto um lado tem o seu turno, todos os outros lados esperam: os seus jogadores como `held` determina, os seus mobs congelados no lugar como o lobby os mantém. Um lado sem ninguém em jogo, ou com todos os jogadores eliminados, é saltado.

Cada turno é anunciado no chat, e o seu relógio conta decrescentemente na barra de ação. O lado a quem pertence o turno recebe um aviso no chat, com um sinal sonoro, aos 10 segundos finais e outra vez aos 3. `/rdplserver game pass`, ou um clique direito com um item que tenha `passesTurn`, termina um turno mais cedo: um jogador só passa o turno do seu próprio lado, e um bloco de comandos ou a consola passa o de quem estiver a jogar.

Terminar por `endsAtScore` ou `cycles` termina a ronda como qualquer outro fim: as classificações são mostradas, `awardsTo` e `tiebreak` aplicam-se, e `ends.resets` repõe o mapa. Apenas o primeiro ficheiro de pontuação com `turns` tem turnos. O texto são as chaves `turn`, `turnclock`, `turnwarn`, `turnout`, `turnpass`, `turngap`, `notturn` e `noturns`, que o `says` de um ficheiro de dados (dice) pode alterar.

## Invasões

*modos de jogo*

`<namespace>/raids/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Cada ficheiro é uma invasão.

Uma invasão é o que o jogo tem a partir da 1.14, construído sobre as aldeias que a 1.12.2 já mantém. Começa quando um jogador com o efeito `omen` está dentro de uma aldeia: o efeito é retirado, e surge uma barra de chefe para todos os jogadores a menos de `reach` do centro da aldeia. Passados `waveDelay` ticks, a primeira vaga chega num anel à volta da aldeia e avança em direção ao centro, atacando jogadores, aldeões e golems de ferro pelo caminho. Os atacantes nunca se magoam nem se escolhem como alvo uns aos outros, pelo que uma flecha ou um golpe perdido entre dois deles não faz nada. A barra mostra a vida que resta à vaga, e conta os atacantes quando restam dois ou menos. Quando uma vaga acaba, a seguinte espera `waveDelay` ticks. Quando a última vaga acaba e nada voltou durante dois segundos, a invasão é ganha; quando todos os aldeões estão mortos ou a própria aldeia desapareceu depois de ter chegado uma vaga, é perdida. Seja como for, a barra di-lo durante trinta segundos, e a função correspondente corre como cada jogador ao alcance.

Uma invasão em curso é guardada com o mundo, e os seus atacantes retomam a marcha depois de um recarregamento. Termina sem desfecho em modo pacífico, passados `timeout` ticks, ou quando nenhum ponto à volta da aldeia pode receber uma vaga. Uma aldeia só conta depois de um aldeão ter encontrado as suas portas, pelo que uma invasão precisa de uma aldeia que o jogo tenha detetado. Um [ambiente](06-the-world-1.md#ambientes) também pode iniciar invasões por um relógio e alterar as suas vagas e pontos.

Enquanto uma vaga está na aldeia, os seus aldeões correm para dentro de casa até à porta mais próxima que a aldeia conhece e lá ficam. Os atacantes derrubam as portas de madeira que lhes barram o caminho para os alcançar, doze segundos por porta, na dificuldade normal e difícil enquanto `mobGriefing` está a `true`; as portas de ferro aguentam. Um bloco do tipo `bell` é um sino de aldeia onde quer que esteja, e toca como descrito em [Sinos](03-blocks-and-items-1.md#sinos); o `bell` da invasão indica qualquer outro bloco a tocar como tal. Todos os sinos da aldeia tocam quando chega uma vaga, e um bloco indicado também toca quando um jogador o usa: os aldeões a menos de 48 blocos escondem-se durante quinze segundos e os atacantes a menos de 48 blocos brilham durante três. Nada gera um sino. Um pacote que queira um define o bloco, põe-no numa estrutura NBT e coloca essa estrutura na aldeia, como terreno ou como substituição do poço, para que o sino fique onde vivem os aldeões.

```json
{
  "omen": "mypack:bad_omen",
  "bossBar": { "name": "Raid", "color": "red", "style": "notched_10" },
  "waveDelay": 300,
  "spawnDistance": 32,
  "sound": "mypack:raid_horn",
  "wins": "mypack:raid_won",
  "loses": "mypack:raid_lost",
  "points": 10,
  "loot": "mypack:raid_reward",
  "anywhere": true,
  "reach": 96,
  "timeout": 48000,
  "bell": "mypack:village_bell",
  "starts": "mypack:raid_begins",
  "onWave": "mypack:raid_wave_cheer",
  "waveLoot": "mypack:wave_reward",
  "when": { "gameMode": "survival" },
  "waves": [
    [ { "entity": "minecraft:vindication_illager", "count": 2 }, { "entity": "mypack:raider", "count": { "min": 1, "max": 3 } } ],
    [ { "entity": "minecraft:evocation_illager" }, { "entity": "minecraft:vindication_illager", "count": 4 } ]
  ]
}
```

### A invasão

*invasões*

`starts`, `onWave`, `wins` e `loses` aceitam a forma de objeto: `runs` indica a função, e `scriptFile` ou `script`, `args` e `include` ficam ao lado dela. A função executa primeiro, depois o script. Os membros de script estão descritos em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

```json
{
  "starts": { "runs": "mypack:raid_begins", "scriptFile": "scripts/raid_begins.js", "args": { "tier": 2 } },
  "wins": { "scriptFile": "scripts/raid_won.js", "include": ["scripts/raid_common.js"] }
}
```

| Definição       | Tipo                   | Predefinição        | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| --------------- | ---------------------- | ------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`      | lista de strings       | nenhum              | Ids de mods, namespaces de pack ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                                                                                                                                                                                                  |
| `omen`          | nome de efeito         | nenhum, obrigatório | O efeito que inicia a invasão quando o seu portador está dentro de uma aldeia. Serve qualquer efeito registado, incluindo uma poção do próprio pacote                                                                                                                                                                                                                                                                                                       |
| `name`          | texto                  | `Raid`              | O título da barra de chefe                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `color`         | texto                  | `red`               | A cor da barra: `pink`, `blue`, `red`, `green`, `yellow`, `purple` ou `white`                                                                                                                                                                                                                                                                                                                                                                               |
| `bossBar`       | objeto                 | nenhum              | A barra de chefe: `name`, `color`, `style` e `background`, como no `bossBar` de uma criatura. Um `name` ou `color` omitido recorre ao `name` e `color` acima, e um `style` omitido é `notched_10`                                                                                                                                                                                                                                                           |
| `waves`         | lista de vagas         | nenhum, obrigatório | Cada vaga é uma lista de grupos, e as vagas vêm por ordem                                                                                                                                                                                                                                                                                                                                                                                                   |
| `anywhere`      | booleano               | `false`             | `true`: o presságio também inicia esta invasão num jogador que não está perto de nenhuma aldeia, com o jogador ao centro. Essa invasão, e a iniciada com `/rdplserver raid`, não precisa de aldeia: não pode ser perdida, só termina em vitória ou após `timeout`, e toca todos os sinos a menos de 32 blocos do centro. Os pontos e o saque são pagos como em qualquer outra invasão. `false`: o presságio só inicia invasões onde há uma aldeia por perto |
| `waveDelay`     | número inteiro         | `300`               | Ticks antes da primeira vaga, e entre o fim de uma vaga e a seguinte                                                                                                                                                                                                                                                                                                                                                                                        |
| `spawnDistance` | número inteiro         | `32`                | A que distância do centro da aldeia chega uma vaga. As primeiras tentativas são ao dobro desta distância, depois a esta, depois dentro da aldeia                                                                                                                                                                                                                                                                                                            |
| `reach`         | número inteiro         | `96`                | Os jogadores a esta distância, em blocos, do centro veem a barra, e a função final corre como eles. Um atacante que se afaste dezasseis blocos para além dela abandona a invasão                                                                                                                                                                                                                                                                            |
| `timeout`       | número inteiro         | `48000`             | Ticks após os quais uma invasão por acabar termina sem desfecho. `0` nunca o termina                                                                                                                                                                                                                                                                                                                                                                        |
| `sound`         | nome de som            | nenhum              | Tocado a cada jogador ao alcance, do lado de onde vem a vaga, quando cada vaga chega                                                                                                                                                                                                                                                                                                                                                                        |
| `wins`          | função                 | nenhum              | Corre como cada jogador ao alcance quando a invasão é ganha                                                                                                                                                                                                                                                                                                                                                                                                 |
| `loses`         | função                 | nenhum              | Corre como cada jogador ao alcance quando a invasão é perdida                                                                                                                                                                                                                                                                                                                                                                                               |
| `points`        | número inteiro         | `0`                 | Pontos creditados a cada jogador ao alcance quando a invasão é ganha, em cada objetivo que tenha `points.raid` a `true`. Uma derrota não paga nada                                                                                                                                                                                                                                                                                                          |
| `loot`          | tabela de saque        | nenhum              | Uma tabela de saque sorteada uma vez para cada jogador ao alcance quando a invasão é ganha. Os itens vão para o inventário dele, ou caem-lhe aos pés se estiver cheio                                                                                                                                                                                                                                                                                       |
| `bell`          | nome de bloco ou lista | nenhum              | Outros blocos que tocam como um sino, quando um jogador os usa e sempre que chega uma vaga. Um bloco do tipo `bell` toca sem ser indicado. Coloca-o na aldeia através de uma estrutura NBT, já que nada o gera                                                                                                                                                                                                                                              |
| `starts`        | função                 | nenhum              | Corre como cada jogador ao alcance quando a invasão começa                                                                                                                                                                                                                                                                                                                                                                                                  |
| `onWave`        | função                 | nenhum              | Executa-se como cada jogador ao alcance sempre que chega uma onda                                                                                                                                                                                                                                                                                                                                                                                           |
| `waveLoot`      | tabela de saque        | nenhum              | Uma tabela de saque sorteada uma vez para cada jogador ao alcance sempre que chega uma onda. Os itens vão para o inventário, ou caem aos pés quando estiver cheio                                                                                                                                                                                                                                                                                           |
| `when`          | objeto                 | nenhum              | As condições de [Quando](#quando), verificadas para cada jogador quando uma invasão começa só para ele. Uma invasão cujo `when` falha para um jogador não começa para ele. Uma invasão iniciada por `/rdplserver raid` ignora `when`                                                                                                                                                                                                                        |

### Um grupo

*invasões*

| Definição | Tipo                                 | Predefinição        | O que faz                                                                                    |
| --------- | ------------------------------------ | ------------------- | -------------------------------------------------------------------------------------------- |
| `entity`  | nome de entidade                     | nenhum, obrigatório | O que vem. Uma variante de entidade mantém todo o seu próprio comportamento e ganha a marcha |
| `count`   | número inteiro ou `{ "min", "max" }` | `1`                 | Quantos vêm                                                                                  |

### Invasões a bases e jogadores

*invasões*

Uma invasão pode atingir o que um jogador construiu, ou o próprio jogador, e não apenas uma aldeia. A lista `target` indica os tipos por ordem de prioridade: o primeiro tipo que encontra um alvo inicia a invasão, e `anywhere` continua a ser tentada por último. Um ficheiro de invasão que não lista `base` ou `player` ignora o objeto `base` e comporta-se como antes.

Uma base é encontrada pelo que o jogador fez, e não apenas pelas claims. O jogo guarda, por mundo, um registo de camas e pontos de spawn definidos, baús e outros contentores com nove slots ou mais abertos, blocos colocados por jogadores e tempo passado, por coluna de chunks. Colunas de chunks vizinhas que pontuam em conjunto formam um cluster, e o cluster com a cama ou o maior tempo do dono é a base dele. A pontuação é a soma dos pesos abaixo, somados em todo o cluster, pelo que uma cama da primeira noite sozinha (20) fica abaixo do `minScore` predefinido de 40. Os blocos colocados só contam num chunk onde o jogador dormiu, abriu um baú ou esteve um minuto. Onde uma claim cobre a base, seja de claims RDPL ou FTB, a base conta como reclamada: uma claim RDPL indica também o dono e acrescenta pontos `claim` por cada chunk reclamado, até 100 chunks, enquanto uma claim FTB apenas marca a base como reclamada e quem a construiu continua a ser o dono. Uma base com claims RDPL é encontrada mesmo quando não foi registado mais nada. Só a base de um dono, ou de um membro da equipa ou da claim dele, pode ser alvo de invasão, a menos que `share` esteja a `true`.

Uma invasão a base usa o centro e o raio da base em vez da aldeia: os invasores chegam em anéis no raio da base mais duas vezes `spawnDistance` e mais `spawnDistance`, os sinos dentro do anel do raio, e `reach` continua a decidir quem vê a barra. Uma invasão `player` centra-se no jogador no início e, com `follow`, move-se atrás dele. Uma segunda invasão nunca começa sobre um dono cuja invasão já está em curso, nem dentro do raio da base mais 32 blocos de outra invasão.

A invasão é ganha como qualquer outra, quando a última vaga desaparece. É perdida quando nenhum defensor está dentro de `reach` durante `loseGrace` ticks depois de a primeira vaga ter chegado. Defensores são o dono online e os membros online da equipa ou da claim do dono, na dimensão da base, e o jogador alvo de uma invasão `player`. Os aldeões não contam. Uma invasão perdida executa `loses` e mostra o cartão de invasão perdida a cada defensor online nessa dimensão, mesmo quando nenhum está dentro de `reach`. Só uma invasão ganha paga `points` e `loot` e executa `wins`, e paga os defensores dentro de `reach`, ou cada jogador dentro de `reach` com `rewardAll`. Quando o dono sai, `onLogoff` decide: a invasão fica, com os invasores parados, e para sem desfecho após `logoffGrace` ticks, ou continua, ou para de imediato. Um defensor que regresse dentro da tolerância retoma-a. Sair da dimensão conta como estar ausente.

Os invasores atacam primeiro os defensores e, com `hostileToAll`, qualquer outro jogador que vejam. Derrubam as portas de madeira não reclamadas como numa invasão a aldeia, doze segundos cada, enquanto `mobGriefing` estiver a `true`; as portas de ferro resistem. Uma porta em terreno reclamado fica protegida, a menos que `breakClaimed` seja `allow` e a claim pertença ao dono da invasão; as portas FTB ficam protegidas em qualquer caso. Os outros blocos, alçapões incluídos, só partem se estiverem listados em `breakable`, e um alçapão aberto é atravessado.

```json
{
  "omen": "mypack:bad_omen",
  "target": ["base", "player", "village"],
  "waves": [ [ { "entity": "minecraft:vindication_illager", "count": 3 } ] ],
  "base": {
    "claims": "any",
    "minScore": 60,
    "fullScore": 200,
    "radius": 48,
    "weights": { "bed": 20, "chest": 3, "placed": 0.05, "minutes": 0.5 },
    "chance": 0.5,
    "rollEvery": 6000,
    "cooldown": 72000,
    "loss": "defenders",
    "loseGrace": 600,
    "onLogoff": "pause",
    "logoffGrace": 1200,
    "breakClaimed": "protect",
    "breakable": ["minecraft:trapdoor"]
  }
}
```

As formas de comando são `/rdplserver raid <raid>` e `/rdplserver raid <raid> <player>`, que seguem a lista `target` para esse jogador, `/rdplserver raid <raid> base [player]` e `/rdplserver raid <raid> player <player>`, que forçam o tipo, e `/rdplserver raid <raid> <x> <y> <z>`, uma invasão em torno desse ponto. As mensagens são `rdpl.command.raidstarted` (começa no centro), `raidnotarget` (a lista `target` não encontrou nada para o jogador), `raidnobase` (nenhuma base ou jogador invadível para o tipo forçado), `raidownerbusy` (já está uma invasão em curso na base desse dono) e `raidbusy` (outra invasão está em curso perto do ponto).

### Chaves do alvo da invasão

*invasões*

| Definição | Tipo           | Predefinição           | O que faz                                                                                                                                           |
| --------- | -------------- | ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `target`  | lista de texto | `["village"]`          | Os tipos a tentar por ordem: `village`, `base` ou `player`. Um nome que não seja nenhum destes é descartado, e uma lista vazia equivale a `village` |
| `base`    | objeto         | todas as predefinições | As regras das invasões `base` e `player`, abaixo. Lido apenas quando `target` nomeia uma delas                                                      |

### Chaves da base

*invasões*

| Definição         | Tipo                     | Predefinição | O que faz                                                                                                                                                                    |
| ----------------- | ------------------------ | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `claims`          | texto                    | `any`        | Quais as bases que podem ser alvo: `any`, `unclaimed` ou `claimed`                                                                                                           |
| `minScore`        | número, 0 ou mais        | `40`         | Uma base com pontuação inferior não pode ser alvo, e um alvo `base` não produz nada                                                                                          |
| `fullScore`       | número, 0 ou mais        | `0`          | A pontuação a partir da qual se usa a lista inteira de vagas. Uma pontuação inferior reduz o número de invasores na mesma proporção, até pelo menos um. `0` desliga a escala |
| `radius`          | int, 16 a 128            | `48`         | O alcance da base em blocos. Um cluster grande pode torná-lo maior                                                                                                           |
| `weights`         | objeto                   | abaixo       | Os pontos que cada sinal dá à pontuação                                                                                                                                      |
| `weights.bed`     | número, 0 ou mais        | `20`         | Uma cama no cluster                                                                                                                                                          |
| `weights.spawn`   | número, 0 ou mais        | `10`         | Um ponto de spawn no cluster. Uma cama definida como spawn dá as duas                                                                                                        |
| `weights.chest`   | número, 0 ou mais        | `3`          | Cada contentor aberto com nove slots ou mais, até 8 por coluna de chunks                                                                                                     |
| `weights.placed`  | número, 0 ou mais        | `0.05`       | Cada bloco colocado por um jogador, até 4000 por coluna de chunks                                                                                                            |
| `weights.minutes` | número, 0 ou mais        | `0.5`        | Cada minuto que um jogador passou ali, até 60 por coluna de chunks. Os jogadores em modo criativo ou espetador não contam, ver `creative`                                    |
| `weights.claim`   | número, 0 ou mais        | `10`         | Cada chunk que o dono reclamou com claims RDPL, até 100. Um peso `0` desliga este sinal                                                                                      |
| `decayDays`       | número, 0 ou mais        | `0`          | Dias em que o que uma coluna de chunks registou se desfaz até zero. `0` nunca se desfaz                                                                                      |
| `cellFloor`       | número                   | `1`          | Uma coluna de chunks com esta pontuação ou inferior nunca entra num cluster                                                                                                  |
| `cellCap`         | int, 100 ou mais         | `20000`      | Quantas colunas de chunks o registo guarda. No limite, as mais antigas e de menor pontuação são descartadas                                                                  |
| `creative`        | booleano                 | `false`      | `true`: o tempo passado por jogadores em modo criativo conta. `false`: não conta                                                                                             |
| `chance`          | número, 0 a 1            | `1`          | A probabilidade de que um relógio de invasão do [ambiente](06-the-world-1.md#ambientes) inicie a invasão quando ela é devida. Um presságio ou um comando inicia-a sempre     |
| `rollEvery`       | int, 20 ou mais          | `6000`       | Ticks até que um jogador cuja rolagem falhou seja rolado de novo                                                                                                             |
| `cooldown`        | int, 0 ou mais           | `0`          | Ticks depois de uma invasão terminar num dono antes de outra poder começar nele. `0` é nenhum                                                                                |
| `onlineOnly`      | booleano                 | `true`       | `true`: uma invasão só começa enquanto o dono ou um membro estiver online. `false`: uma invasão começa, esteja o dono ou um membro online ou não                             |
| `share`           | booleano                 | `false`      | Quando `false`, um jogador só pode invadir uma base que possui ou de que é membro. Quando `true`, a base encontrada perto dele é invadida, seja quem for o dono              |
| `loss`            | texto                    | `defenders`  | `defenders` perde a invasão quando nenhum defensor está ao alcance durante `loseGrace`. `none` nunca a perde, pelo que só termina com vitória ou com `timeout`               |
| `loseGrace`       | int, 20 ou mais          | `600`        | Ticks sem defensor ao alcance, depois da primeira vaga, antes de a invasão ser perdida                                                                                       |
| `rewardAll`       | booleano                 | `false`      | `true`: `points` e `loot` vão para todo o jogador ao alcance, e não só para os defensores. `false`: vão só para os defensores                                                |
| `onLogoff`        | texto                    | `pause`      | Quando nenhum defensor está online: `pause` mantém a invasão por `logoffGrace`, `continue` deixa-a correr, `end` para-a de imediato. Uma paragem paga e não executa nada     |
| `logoffGrace`     | int, 20 ou mais          | `1200`       | Ticks que uma invasão em pausa espera por um defensor antes de parar                                                                                                         |
| `follow`          | booleano                 | `true`       | `true`: para uma invasão `player`, o centro da invasão move-se atrás do jogador. `false`: o centro fica onde foi definido                                                    |
| `hostileToAll`    | booleano                 | `true`       | `true`: os invasores atacam também os jogadores que não são defensores, quando os veem. `false`: atacam só os defensores                                                     |
| `insideSpawn`     | booleano                 | `false`      | `true`: acrescenta uma última tentativa de gerar uma vaga no centro quando os dois anéis não encontram lugar. `false`: não se faz essa última tentativa                      |
| `breakClaimed`    | texto                    | `protect`    | `protect` deixa as portas em terreno reclamado de pé. `allow` deixa os invasores partê-las onde a claim é do dono da invasão, sempre sujeito a `mobGriefing`                 |
| `breakable`       | lista de nomes de blocos | nenhum       | Blocos que os invasores partem além das portas de madeira. Um alçapão aberto não é partido. Um nome que nada regista é descartado                                            |

---

## Cartas

*modos de jogo*

`<namespace>/cards/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Cada ficheiro é uma regra, e o seu id é `<namespace>:<file name>`. Uma regra espera por um acionador, verifica o seu `when` e mostra uma carta ao seu público; também pode executar uma função. Nada precisa de estar no cliente: um jogador sem o mod recebe uma carta de canto como linhas de chat e uma carta central como título.

Cada mensagem que este mod diz por si é uma regra integrada, listada abaixo. Um pacote altera uma escrevendo um ficheiro com esse id, `rdpl/cards/<name>.json`, que não precisa de acionador: o que deixar de fora fica como está hoje, e `{text}` representa a mensagem que o mod teria dito. Um pacote que não escreva nenhuma vê cada mensagem como antes.

```json
{
  "trigger": "biome_enter",
  "biomes": ["minecraft:desert", "#SANDY"],
  "title": "The Dry Lands",
  "lines": ["Day {day}, {player}.", "Water is scarce from here on."],
  "style": "center",
  "image": "mypack:textures/gui/desert_card.png",
  "color": "3A2A10",
  "ticks": 120,
  "when": {
    "timeFrom": 0,
    "timeTo": 12000,
    "dayAtLeast": 3,
    "advancement": "minecraft:story/mine_stone",
    "gameMode": "survival",
    "team": "miners",
    "objective": "kills",
    "scoreAtLeast": 5
  },
  "repeat": "once_per_player",
  "audience": "dimension",
  "runs": "mypack:desert_entered"
}
```

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "icon": "minecraft:ender_eye",
  "cooldown": 30
}
```

O segundo ficheiro, guardado como `rdpl/cards/gate_blocked.json`, transforma a linha vermelha da barra de ação que uma passagem fechada mostra numa carta com um ícone e uma segunda linha, e mostra-a no máximo uma vez a cada trinta segundos.

```json
{
  "trigger": "first_join",
  "title": "Ruby World",
  "lines": ["Welcome, {player}."],
  "style": "center",
  "background": false,
  "font": "mypack:runes"
}
```

O terceiro saúda um jogador na primeira entrada com uma carta central sem painel por trás, só com o seu texto e a sombra do texto, desenhados na fonte própria do pacote.

### Acionadores

*cartas*

`<namespace>/cards/*.json`

```json
{
  "trigger": "login",
  "title": "Welcome back, {player}",
  "sound": "minecraft:entity.player.levelup",
  "runs": "mypack:login_news"
}
```

```json
{
  "trigger": "command",
  "title": "{player} found {item}",
  "lines": ["Worth {value} coins."]
}
```

```json
{
  "trigger": "consume",
  "item": "minecraft:golden_apple",
  "title": "Tastes like a king's lunch"
}
```

```json
{
  "trigger": "gate_refused",
  "gate": "mypack:ember",
  "title": "The ember gate stays shut"
}
```

`login` dispara a cada entrada, `first_join` só na primeira. O comando `/rdplserver card mypack:found Steve item=Ruby value=50` mostra a segunda carta com `{item}` e `{value}` preenchidos a partir dos pares `key=value`.

| Acionador            | Requer                      | Dispara quando                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| -------------------- | --------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `command`            | nada                        | `/rdplserver card <rule> [players]` é executado. O comando ignora `when`, `repeat` e `cooldown`, e continua a executar `runs`. Qualquer regra pode ser mostrada assim, seja qual for o seu acionador                                                                                                                                                                                                                                                                             |
| `first_join`         | nada                        | Um jogador entra no mundo pela primeira vez                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `login`              | nada                        | Um jogador entra no mundo, sempre e não só na primeira vez. `runs` executa-se como para qualquer outro acionador                                                                                                                                                                                                                                                                                                                                                                 |
| `dimension_enter`    | `dimension`                 | Um jogador chega a essa dimensão                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `biome_enter`        | `biomes`                    | Um jogador entra num desses biomas vindo de outro sítio                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `structure_enter`    | `structures`                | Um jogador entra numa dessas estruturas, ou num lote de aldeia `plot:<id>`, vindo de fora                                                                                                                                                                                                                                                                                                                                                                                        |
| `cave_region_enter`  | `caveRegions`               | Um jogador entra numa dessas regiões de cavernas vindo de fora                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `advancement`        | `advancement`               | Um jogador obtém esse progresso                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `time_of_day`        | `time`                      | O relógio do dia passa esse tick, `0` a `23999` na mesma escala de `time.windows`, ajustada ao `dayLength` da dimensão, enquanto há jogadores na dimensão. Uma dimensão com `fixedTime` nunca o dispara. Um relógio alterado por um comando ou por uma cama não conta                                                                                                                                                                                                            |
| `day`                | nada, ou `day`              | Começa um novo dia na dimensão; com `day`, só esse dia                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `craft`              | `item`                      | Um jogador fabrica esse item                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `pickup`             | `item`                      | Um jogador apanha esse item                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `consume`            | `item`                      | Um jogador termina de usar esse item, como comer, beber ou acabar uma poção                                                                                                                                                                                                                                                                                                                                                                                                      |
| `use`                | `item`                      | Um jogador clica com o botão direito com esse item na mão, no ar ou num bloco. Um clique num bloco pode disparar duas vezes, uma para o bloco e outra para o item                                                                                                                                                                                                                                                                                                                |
| `smelt`              | `item`                      | Um jogador tira esse item de uma fornalha                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `toss`               | `item`                      | Um jogador larga esse item                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `harvest`            | nada, ou `item`             | Um jogador colhe uma planta madura com o clique direito, ver [Colheita com o botão direito](04-crafting-loot-and-trade.md#colheita-com-o-botão-direito). Com `item`, só o item dessa planta, como `minecraft:wheat`                                                                                                                                                                                                                                                              |
| `trade`              | nada, ou `item`             | Um jogador completa uma troca com um aldeão. Com `item`, só uma troca que dá esse item                                                                                                                                                                                                                                                                                                                                                                                           |
| `eat`                | nada, ou `item`             | Um jogador termina de comer. Com `item`, só essa comida                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `carry`              | nada, ou `item`             | Um jogador pega num bloco ou mob com as regras de transporte, ou pousa-o. `change` diz qual: `enter` (o padrão) para pegar, `leave` para pousar, `both` para qualquer um. Com `item`, só um bloco desse item; um mob transportado não tem nenhum                                                                                                                                                                                                                                 |
| `player_hurt_entity` | nada, ou `entity`, `rank`   | Um jogador fere uma entidade viva, mostrado a esse jogador. Com `entity`, só essa entidade ou tipo; com `rank`, só um mob desse rank. Dispara a cada ataque que não é bloqueado pela invulnerabilidade, por isso usa `cooldown` ou `repeat` para o impedir de se repetir                                                                                                                                                                                                         |
| `entity_hurt_player` | nada, ou `entity`, `rank`   | Uma entidade fere um jogador, mostrado ao jogador ferido. `entity` e `rank` descrevem o atacante. As mesmas regras sobre repetição aplicam-se                                                                                                                                                                                                                                                                                                                                    |
| `kill`               | `entity` ou `entities`      | Um jogador mata uma dessas entidades, ou a `count`-ésima delas. `killedBy` não é lido para este gatilho. `damageType` e `rank` restringem-no, e `at` escolhe onde `when` é julgado                                                                                                                                                                                                                                                                                               |
| `raid_won`           | nada, ou `raid`             | Uma invasão é vencida, uma vez por cada jogador ao alcance. Com `raid`, só essa invasão o dispara                                                                                                                                                                                                                                                                                                                                                                                |
| `raid_lost`          | nada, ou `raid`             | Uma invasão é perdida, uma vez por cada jogador ao alcance. Com `raid`, só essa invasão o dispara                                                                                                                                                                                                                                                                                                                                                                                |
| `raid_start`         | nada, ou `raid`             | Uma invasão começa, uma vez por cada jogador ao alcance. Com `raid`, só essa invasão a dispara                                                                                                                                                                                                                                                                                                                                                                                   |
| `raid_wave`          | nada, ou `raid`             | Chega uma onda de uma invasão, uma vez por cada jogador ao alcance. Com `raid`, só essa invasão a dispara                                                                                                                                                                                                                                                                                                                                                                        |
| `dialog_pick`        | nada, ou `dialog`           | Um jogador escolhe uma resposta num diálogo, mostrado a esse jogador. Com `dialog`, só uma escolha nesse diálogo a dispara                                                                                                                                                                                                                                                                                                                                                       |
| `data_change`        | nada, ou `data`             | Um valor sincronizado muda, mostrado a cada jogador online que ele atinge: esse jogador para um valor de jogador, os membros online de uma equipa para um valor de equipa, e todos os jogadores online para o do mundo. Com `data`, só uma mudança desse valor a dispara. Dispara no fim do tick em que a mudança é feita, depois do resto do trabalho desse tick, por isso uma regra cujo `sets` muda o valor que vigia dispara de novo no tick seguinte, nunca dentro do mesmo |
| `respawn`            | nada                        | Um jogador renasce depois de morrer                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `death`              | nada, ou `killedBy`, `rank` | Um jogador morre. Com `killedBy`, só uma morte causada por uma dessas entidades; com `rank`, só uma causada por um mob desse nível                                                                                                                                                                                                                                                                                                                                               |
| `y_level`            | `below` ou `above`          | Um jogador desce abaixo dessa altura ou sobe acima dela                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `play_time`          | `minutes`                   | O tempo de um jogador no mundo atinge esse número de minutos, contado a partir do fecho da introdução do mundo, ou da entrada quando não lhe é mostrada nenhuma introdução                                                                                                                                                                                                                                                                                                       |
| `roll`               | nada, ou `roll`             | Um jogador lança com `/rdplserver game` ou com um item com `rolls`. Com `roll`, só esse lançamento a dispara, e `atLeast` e `atMost` limitam o total                                                                                                                                                                                                                                                                                                                             |
| `order_done`         | nada, ou `order`            | Uma ordem de trabalho é cumprida, uma vez para cada jogador que recompensa. Com `order`, só uma ordem com essa palavra de `sign` a dispara                                                                                                                                                                                                                                                                                                                                       |
| `downed`             | nada                        | Um membro de um lado com `down` fica caído em vez de morrer                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `revived`            | nada                        | Um colega reanima um jogador caído. O cartão vai para o jogador reanimado                                                                                                                                                                                                                                                                                                                                                                                                        |
| `score`              | `objective`                 | A pontuação de um jogador nesse objetivo atinge `score`                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `portway_activate`   | nada                        | Um jogador ativa uma rota clicando nela com o botão direito. `portway` ou `network` limita-o a uma                                                                                                                                                                                                                                                                                                                                                                               |
| `portway_travel`     | nada                        | Uma viagem passou todas as verificações e está prestes a acontecer, antes de o jogador se mover                                                                                                                                                                                                                                                                                                                                                                                  |
| `portway_arrive`     | nada                        | Um jogador chegou por uma rota                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `portway_refused`    | nada                        | Uma rota ou um item de viagem manda um jogador de volta. `reason` diz o motivo                                                                                                                                                                                                                                                                                                                                                                                                   |
| `portway_paid`       | nada                        | Uma viagem cobrou um preço que não era zero                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `portway_forget`     | nada                        | Uma paragem sai da lista de um jogador, porque ele a esqueceu, um comando a removeu ou a rota desapareceu                                                                                                                                                                                                                                                                                                                                                                        |
| `portway_bind`       | nada                        | Um jogador liga um item de viagem a uma rota                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `rocket_launch`      | nada, ou `entity`           | Um foguete (Galacticraft, Extra Planets ou GalaxySpace) parte para o espaço uma vez: um voo de controlador de lançamento (para outra dimensão ou para a mesma) que nenhum portão, verificação de nível ou script impediu, ou um voo para o mapa de planetas. Mostrado a cada jogador a bordo; um foguete sem ninguém não mostra nada. Com `entity`, só esse foguete                                                                                                              |
| `rocket_land`        | nada, ou `entity`           | Um foguete (Galacticraft, ExtraPlanets ou GalaxySpace) desce a uma plataforma de aterragem depois de um voo, mostrado a cada jogador a bordo. Um foguete que só é colocado numa plataforma ou carregado com o mundo não a dispara                                                                                                                                                                                                                                                |
| `portal_lit`         | nada, ou `portal`           | Um jogador acende uma moldura de portal de dimensão com o seu isqueiro. `portal` limita-o ao bloco de portal com esse id. Acender com fluido não tem jogador, por isso não mostra carta                                                                                                                                                                                                                                                                                          |
| `portal_travel`      | nada, ou `portal`           | Um jogador está prestes a atravessar um bloco de portal de dimensão, antes de a dimensão mudar                                                                                                                                                                                                                                                                                                                                                                                   |
| `gate_unlock`        | nada, ou `gate`             | Um portão abre para um jogador, por uma carta, um comando, um item ou um script. `gate` limita-o a um portão, pela chave ou pelo nome do ficheiro                                                                                                                                                                                                                                                                                                                                |
| `gate_refused`       | nada, ou `gate`             | Um portão manda um jogador de volta                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `gate_spent`         | nada, ou `gate`             | O tempo disponível de um jogador num portão esgota-se, ou ele tenta entrar depois de esgotado. Ver `stayMinutes`                                                                                                                                                                                                                                                                                                                                                                 |
| `hearts_change`      | nada, `reward` ou `loss`    | Uma recompensa ou perda de corações é dada a um jogador. `reward` corresponde ao `id` da entrada, `loss` é `true` numa perda e `false` numa recompensa                                                                                                                                                                                                                                                                                                                           |
| `exposure_level`     | nada, ou `exposure`         | O nível de um jogador num perigo muda, para cima ou para baixo. Com `exposure`, só esse perigo; com `level`, só uma mudança que chegue a esse nível. A primeira verificação depois da entrada nunca a dispara                                                                                                                                                                                                                                                                    |
| `round_start`        | nada                        | Uma ronda começa, depois da contagem: uma vez para cada jogador, ou uma vez para a `audience`. Vale tanto depois de uma reposição como de `/rdplserver round start`                                                                                                                                                                                                                                                                                                              |
| `round_end`          | nada                        | Uma ronda acaba, por qualquer motivo, depois de a classificação ser fixada: uma vez por cada jogador online, ou uma vez para a `audience`. `objective` limita-a à ronda de um ficheiro de pontuação. `{winner}` tem o nome apresentado do lado ou do jogador que está sozinho no topo do objetivo desse ficheiro, e fica vazio quando a pontuação máxima está empatada (um empate pelo `tiebreak` não o preenche), quando ninguém pontuou, ou quando a ronda foi reposta         |
| `team_joined`        | nada, ou `team`             | Um jogador entra numa equipa do pacote, por escolha (incluindo um sorteio), por votação ou por comando. `team` limita-o a um id de equipa. `{team}` e `{teamName}` têm a equipa em que entrou                                                                                                                                                                                                                                                                                    |
| `team_left`          | nada, ou `team`             | Um jogador sai de uma equipa, passa para outra, ou é libertado de uma equipa sorteada quando o sorteio é refeito. `team` limita-o à equipa de que saiu. `{team}` e `{teamName}` têm a equipa de que saiu                                                                                                                                                                                                                                                                         |
| `turn_start`         | nada, `group` ou `team`     | Um turno começa, mostrado a cada jogador do grupo a quem cabe a vez. `group` limita-o a um grupo (um id de equipa, uma tag de mob ou um id de entidade de mob), `team` aos jogadores de uma equipa do quadro de pontuação                                                                                                                                                                                                                                                        |
| `board_won`          | nada, ou `game`             | Um jogo de tabuleiro acaba com um vencedor, mostrado a cada jogador online que tem o lado vencedor. Com `game`, só esse ficheiro de jogo o dispara                                                                                                                                                                                                                                                                                                                               |
| `board_lost`         | nada, ou `game`             | Um jogo de tabuleiro acaba com um vencedor, mostrado a cada jogador online que tem o lado perdedor. Com `game`, só esse ficheiro de jogo o dispara                                                                                                                                                                                                                                                                                                                               |
| `board_drawn`        | nada, ou `game`             | Um jogo de tabuleiro acaba empatado, mostrado a cada jogador online que tem qualquer dos lados. Com `game`, só esse ficheiro de jogo o dispara                                                                                                                                                                                                                                                                                                                                   |
| `board_move`         | nada, ou `game`             | Uma jogada é feita num jogo de tabuleiro, mostrada a cada jogador online que tem o lado que jogou. Uma jogada do computador não mostra a ninguém. Com `game`, só esse ficheiro de jogo o dispara                                                                                                                                                                                                                                                                                 |
| `turn_end`           | nada, `group` ou `team`     | Um turno acaba, quer se esgotasse, tenha sido passado ou tenha deixado o grupo vazio, mostrado a cada jogador do grupo a quem cabia a vez. Filtra como `turn_start`                                                                                                                                                                                                                                                                                                              |
| `environment_change` | nada, ou `environment`      | Um ambiente é ativado numa dimensão, por um comando ou uma estação, ou `default` volta: uma vez por cada jogador lá, ou uma vez para a `audience`. Com `environment`, só esse ambiente. Com `change` definido como `leave`, dispara quando um ambiente é desativado em vez disso, e `both` dispara em qualquer dos casos. Carregar um mundo guardado nunca a dispara                                                                                                             |
| `structure_respawn`  | nada, ou `structures`       | Uma estrutura que renasce é reposta. Mostrado a cada jogador a menos de `radius` blocos da sua origem, `32` por omissão. Com `structures`, só essas estruturas, pela chave                                                                                                                                                                                                                                                                                                       |
| `worn`               | `when.worn`                 | Não um momento mas um medidor: enquanto um jogador veste o item de `when.worn`, a carta volta a ser mostrada a esse jogador a cada `every` ticks. Ver abaixo. Uma regra sem `when.worn` é ignorada e o log diz isso                                                                                                                                                                                                                                                              |

Uma carta `hearts_change` dispara depois de ser dada uma recompensa ou perda de corações:

```json
{
  "trigger": "hearts_change",
  "reward": "nether_brave",
  "loss": false,
  "title": "A stronger heart"
}
```

Uma carta `rocket_land` dispara quando um foguete desce a uma plataforma:

```json
{
  "trigger": "rocket_land",
  "entity": "galacticraftcore:rocket_t1",
  "title": "Welcome back to the ground"
}
```

Os níveis de perigo são lidos a cada análise, por isso uma carta `exposure_level` dispara dentro do `scanInterval` do perigo depois da mudança.

O bioma, a estrutura, a altura, o tempo de jogo e a pontuação são verificados uma vez por segundo para cada jogador, e disparam na passagem de fora para dentro, nunca na primeira verificação depois de uma entrada. Uma regra `time_of_day` ou `day` cujo público não seja `player` dispara uma vez para a dimensão em vez de uma vez para cada jogador nela.

Uma carta que dispara enquanto um jogador ainda tem a introdução do mundo aberta espera e é mostrada quando a introdução fecha, seja qual for o seu acionador, incluindo o de `command`. É descartada se o jogador sair antes disso.

Uma regra `worn` é um medidor ao vivo, para uma barra de durabilidade ou uma linha de estado. A cada `every` ticks, olha para cada jogador e, para quem veste o item de `when.worn`, mostra a carta só a esse jogador, seja qual for o `audience`. Não mostra enquanto o jogador tiver a introdução do mundo aberta. O resto de `when` e `dimension` ainda têm de se cumprir. `repeat` e `cooldown` não têm significado num medidor, e o log avisa quando estão definidos; `sets` e `runs` são executados em cada atualização. Vestir quer dizer ter o item numa ranhura de armadura, ou numa ranhura de Baubles quando o Baubles está instalado. O texto da carta pode usar `{worn}`, o nome do item, `{percent}`, a durabilidade que resta de 0 a 100, `{left}`, as utilizações que restam, `{max}`, a durabilidade total, e `{bar}`, um indicador de dez caracteres `|` para o que resta e `.` para o que foi gasto. Um item sem durabilidade mostra 100 por cento, 0 em `{left}` e `{max}`, e uma barra cheia. Com `style` `bar`, a linha substitui-se a si própria na barra de ação.

```json
{
  "trigger": "worn",
  "when": { "worn": "minecraft:iron_helmet" },
  "every": 40,
  "style": "bar",
  "lines": ["{worn} {bar} {percent}%"]
}
```

### Definições dos acionadores

*cartas*

`<namespace>/cards/*.json`

```json
{
  "trigger": "score",
  "dimension": "the_nether",
  "structures": ["Fortress", "plot:mypack:smithy"],
  "radius": 48,
  "advancement": "minecraft:story/mine_stone",
  "item": "minecraft:diamond_sword",
  "entity": "minecraft:zombie",
  "entities": ["#monster", "team:Red", "tag:boss"],
  "killedBy": ["minecraft:skeleton", "tag:boss"],
  "includeVariants": true,
  "at": "victim",
  "damageType": ["arrow", "fireworks"],
  "count": 5,
  "rank": "brute",
  "raid": "mypack:siege",
  "below": 20,
  "above": 80,
  "time": 6000,
  "day": 3,
  "minutes": 30,
  "roll": "2d6",
  "order": "Mine",
  "exposure": "radiation",
  "level": 2,
  "atLeast": 10,
  "atMost": 12,
  "objective": "kills",
  "score": 5,
  "every": 40,
  "requires": ["mypack"]
}
```

| Definição            | Tipo                                          | Predefinição        | O que faz                                                                                                                                                                                                                                                                                                                                                                                               |
| -------------------- | --------------------------------------------- | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `trigger`            | texto                                         | nenhum, obrigatório | Um dos acionadores acima. Uma regra integrada não leva nenhum                                                                                                                                                                                                                                                                                                                                           |
| `dimension`          | texto                                         | nenhum              | Um id de dimensão como `-1`, ou o seu nome como `the_nether`. Para `dimension_enter` é a dimensão em que se entra; para todos os outros acionadores limita a regra aos jogadores nessa dimensão                                                                                                                                                                                                         |
| `biomes`             | lista                                         | nenhum              | Nomes de biomas como `minecraft:desert`, ou `#TYPE` para um tipo de bioma do Forge como `#SNOWY`                                                                                                                                                                                                                                                                                                        |
| `structures`         | lista                                         | nenhum              | `Village`, `Temple`, `Mansion`, `Monument`, `Mineshaft`, `Stronghold`, `Fortress` ou `EndCity`, ou o nome de uma estrutura que um pacote coloca através de `structures`, que conta dentro de `radius` do sítio onde foi colocada. `plot:<id>` é uma parcela de aldeia de um pacote, como `plot:mypack:smithy`, e conta enquanto o jogador está sobre a área ocupada por essa parcela, sem usar `radius` |
| `radius`             | número inteiro                                | `32`                | A que distância conta como dentro de uma estrutura própria de um pacote                                                                                                                                                                                                                                                                                                                                 |
| `caveRegions`        | lista                                         | nenhum              | Nomes de regiões de gruta, como `mypack:glowdeep`, para `cave_region_enter`. Um nome sem namespace usa o da própria regra                                                                                                                                                                                                                                                                               |
| `advancement`        | texto                                         | nenhum              | O id do progresso                                                                                                                                                                                                                                                                                                                                                                                       |
| `item`               | texto                                         | nenhum              | O item, escrito como noutros pontos de um pacote, como `minecraft:diamond_sword`                                                                                                                                                                                                                                                                                                                        |
| `entity`             | texto                                         | nenhum              | O id da entidade, como `minecraft:zombie`. Para `rocket_launch` e `rocket_land` é o id de entidade do foguete, como `galacticraftcore:rocket_t1`. Para `player_hurt_entity` e `entity_hurt_player` é opcional e aceita também `#monster`, `#creature`, `#ambient` e `#water_creature`                                                                                                                   |
| `count`              | número inteiro                                | `1`                 | Para `kill`: quantas mortes são precisas. A contagem recomeça depois de a regra disparar                                                                                                                                                                                                                                                                                                                |
| `rank`               | texto                                         | nenhum              | Para `kill`, `player_hurt_entity` e `entity_hurt_player`: só conta um mob que sorteou este nível. Um nome simples recebe o namespace da carta                                                                                                                                                                                                                                                           |
| `entities`           | lista                                         | nenhum              | Para `kill`: mais entidades, somadas a `entity`. Cada uma é um id, um tipo (`#monster`, `#creature`, `#ambient`, `#water_creature`), `team:<team>` para um membro de uma equipa do quadro de pontuação, ou `tag:<tag>` para uma entidade com essa tag de comando. `entity` aceita as mesmas formas. Uma regra cujo `entity` e `entities` não dão nada utilizável é ignorada, e o log regista-o          |
| `killedBy`           | texto ou lista                                | nenhum              | Para `death`: o agressor tem de ser um destes, escrito como `entities`. Uma regra que o nomeie mas não dê nada utilizável é ignorada, e o registo diz isso                                                                                                                                                                                                                                              |
| `includeVariants`    | booleano                                      | `false`             | `true`: uma variante de entidade conta como a entidade vanilla ou de mod em que se baseia, em `entity`, `entities` e `killedBy`. `false`: só conta o id exato                                                                                                                                                                                                                                           |
| `at`                 | texto                                         | `killer`            | Para `kill`: `killer` avalia `when` onde o jogador está, `victim` onde o mob morreu                                                                                                                                                                                                                                                                                                                     |
| `damageType`         | texto ou lista                                | nenhum              | Para `kill`: só conta uma morte por um destes nomes de fonte de dano, como `arrow` ou `fireworks`                                                                                                                                                                                                                                                                                                       |
| `raid`               | texto                                         | nenhum              | Para `raid_won` e `raid_lost`: a chave de registo da invasão. Vazio significa qualquer invasão                                                                                                                                                                                                                                                                                                          |
| `below`, `above`     | número inteiro                                | nenhum              | Para `y_level`: a altura abaixo ou acima da qual se passa                                                                                                                                                                                                                                                                                                                                               |
| `time`               | número inteiro                                | `0`                 | Para `time_of_day`: o tick do dia                                                                                                                                                                                                                                                                                                                                                                       |
| `day`                | número inteiro                                | nenhum              | Para `day`: o único dia em que dispara. Sem ele, todos os dias                                                                                                                                                                                                                                                                                                                                          |
| `minutes`            | número inteiro                                | nenhum              | Para `play_time`                                                                                                                                                                                                                                                                                                                                                                                        |
| `roll`               | texto                                         | nenhum              | Para `roll`: `coin`, uma notação como `2d6` (`d6` e `1d6` são iguais) ou o nome de um dado ou baralho de um pacote. Sem ele, todo o lançamento dispara a regra                                                                                                                                                                                                                                          |
| `drew`               | texto                                         | nenhum              | Para `roll`: o texto da carta que uma compra do baralho tem de ter tirado, exatamente como o baralho a lista. Sem ele, qualquer carta, e qualquer lançamento que não seja uma compra do baralho, dispara a regra. Com ele, só a compra dessa carta o faz                                                                                                                                                |
| `order`              | texto                                         | nenhum              | Para `order_done`: a palavra de `sign` da ordem. Sem ela, toda a ordem cumprida dispara a regra                                                                                                                                                                                                                                                                                                         |
| `reward`             | texto                                         | nenhum              | Para `hearts_change`: o `id` da recompensa ou perda de corações. Sem ele, cada concessão dispara a regra                                                                                                                                                                                                                                                                                                |
| `loss`               | true ou false                                 | nenhum              | Para `hearts_change`: `true` dispara só numa perda, `false` só numa recompensa. Sem ele, disparam as duas                                                                                                                                                                                                                                                                                               |
| `exposure`           | texto                                         | nenhum              | Para `exposure_level`: o nome do ficheiro do perigo em `exposures`. Sem ele, todo o perigo dispara a regra                                                                                                                                                                                                                                                                                              |
| `level`              | número inteiro                                | nenhum              | Para `exposure_level`: dispara só quando o nível do jogador passa a ser este; `0` significa que já não está exposto. Sem ele, toda a mudança dispara                                                                                                                                                                                                                                                    |
| `environment`        | texto                                         | nenhum              | Para `environment_change`: o nome do ambiente que foi ativado, como `night`, ou `default`. Sem ele, todo o ambiente que é ativado dispara a regra                                                                                                                                                                                                                                                       |
| `change`             | texto                                         | `enter`             | Para `environment_change`: `enter` dispara quando um ambiente se liga, `leave` quando se desliga, `both` em qualquer dos casos                                                                                                                                                                                                                                                                          |
| `atLeast`, `atMost`  | número inteiro                                | nenhum              | Para `roll`: o menor e o maior total que dispara a regra. Uma moeda conta 1 para cara e 0 para coroa; um dado ou baralho de um pacote, a posição do resultado no seu ficheiro, a partir de 1                                                                                                                                                                                                            |
| `scoreOf`            | texto                                         | `player`            | Para `score`: `team` lê a linha da equipa do jogador em vez da linha do próprio jogador                                                                                                                                                                                                                                                                                                                 |
| `objective`, `score` | texto, inteiro                                | nenhum, `1`         | Para `score`: o objetivo e o valor a atingir. Para `round_end`, só `objective` limita a regra a um ficheiro de pontuação                                                                                                                                                                                                                                                                                |
| `every`              | número inteiro, ticks                         | `40`                | Para `worn`: ticks entre atualizações do medidor. Um valor que não seja múltiplo de 20 é arredondado para o seguinte, e o log diz isso. O mínimo é `20`                                                                                                                                                                                                                                                 |
| `portway`            | texto                                         | nenhum              | Nos gatilhos `portway_*`: o id de bloco da rota, como `mypack:northgate`. Sem ele, qualquer rota                                                                                                                                                                                                                                                                                                        |
| `portal`             | texto                                         | nenhum              | Para `portal_lit` e `portal_travel`: o id do bloco do portal, como `mypack:ember_portal`. Sem ele, qualquer portal                                                                                                                                                                                                                                                                                      |
| `gate`               | texto                                         | nenhum              | Para `gate_unlock`, `gate_refused` e `gate_spent`: a chave do portão, como `mypack:ember`, ou o seu nome de ficheiro. Sem ele, qualquer portão                                                                                                                                                                                                                                                          |
| `group`              | texto                                         | nenhum              | Para `turn_start` e `turn_end`: o grupo de turno, um id de equipa, uma tag de mob ou um id de entidade de mob. Sem ele, cada grupo dispara a regra                                                                                                                                                                                                                                                      |
| `game`               | texto                                         | nenhum              | Para `board_won`, `board_lost`, `board_drawn` e `board_move`: o nome do ficheiro do jogo, como `chess`. Sem ele, todos os jogos disparam a regra                                                                                                                                                                                                                                                        |
| `team`               | texto                                         | nenhum              | Para `team_joined` e `team_left`: o id da equipa. Para `turn_start` e `turn_end`: a equipa do quadro de pontuação em que o jogador tem de estar. Sem ela, qualquer equipa                                                                                                                                                                                                                               |
| `network`            | texto                                         | nenhum              | Nos gatilhos `portway_*`: a rede da rota. Sem ela, qualquer rede                                                                                                                                                                                                                                                                                                                                        |
| `reason`             | texto                                         | nenhum              | Em `portway_refused`: `gate`, `dimension`, `cost`, `cooldown`, `nowhere`, `network`, `travel` ou `item`. Em `portway_forget`: `gone`, `player` ou `command`. Sem ele, qualquer motivo                                                                                                                                                                                                                   |
| `requires`           | lista de ids de mods ou namespaces de pacotes | nenhum              | O ficheiro é ignorado, a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                              |

### Quando

*cartas*

`when` contém condições que têm de ser todas verdadeiras no momento em que o acionador dispara.

```json
{ "when": { "season": ["winter", "spring"], "dimension": "rdpl:overworldlike", "worn": "mypack:miner_helmet", "data": { "name": "quest.stage", "atLeast": 2 } } }
```

```json
{ "when": { "dimensionIs": ["the_nether"], "structures": ["Fortress"], "gate": ["nether_pass"], "tag": ["scout"], "noTag": ["banned"], "holds": { "item": "minecraft:torch", "count": 4 } } }
```

| Definição                   | Tipo            | O que verifica                                                                                                                                                                                                                                                                                                           |
| --------------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `biomes`                    | lista           | O jogador está num destes biomas, escritos como para o acionador                                                                                                                                                                                                                                                         |
| `environments`              | lista           | Um destes ambientes está ativo na dimensão do jogador, `default` incluído                                                                                                                                                                                                                                                |
| `season`                    | lista           | A dimensão está numa destas estações pelo relógio das estações, mesmo que um ambiente tenha sido trocado à mão. O nome de uma estação é o primeiro nome de ambiente de uma entrada de `order` das estações                                                                                                               |
| `dimension`                 | texto           | A dimensão cuja estação `season` lê, um nome do registo de dimensões como `rdpl:overworldlike`. Sem ele, vale a dimensão do jogador                                                                                                                                                                                      |
| `dimensionIs`               | lista           | O jogador está numa destas dimensões, cada uma um id de dimensão como `-1` ou um nome como `the_nether`. `dimension` escolhe só o relógio das estações, por isso isto é o teste de onde o jogador está                                                                                                                   |
| `structures`, `radius`      | lista, inteiro  | O jogador está dentro de uma destas estruturas, escrita como na definição `structures` de uma carta. `radius` (por omissão `32`) é a distância que conta como estar dentro de uma estrutura própria de um pacote                                                                                                         |
| `caveRegions`               | lista           | O jogador está numa destas regiões de gruta, como `mypack:glowdeep`. Um nome sem namespace usa o do ficheiro                                                                                                                                                                                                             |
| `gate`                      | lista           | Todos os portões indicados, pela chave ou pelo nome de ficheiro, estão abertos para o jogador. Um portão que não existe conta como fechado                                                                                                                                                                               |
| `tag`                       | lista           | O jogador tem todas estas tags, definidas com `/tag`                                                                                                                                                                                                                                                                     |
| `noTag`                     | lista           | O jogador não tem nenhuma destas tags do quadro de pontuação                                                                                                                                                                                                                                                             |
| `holds`                     | objeto          | O jogador tem o item em qualquer das mãos: `{ "item": "minecraft:diamond", "count": 2 }`. `item` escreve-se como noutro sítio de um pacote, `count` tem por defeito `1` e é quantos o monte precisa                                                                                                                      |
| `timeFrom`, `timeTo`        | número inteiro  | O relógio do dia está dentro desta janela, que pode passar da meia-noite, como `13000` a `1000`. O relógio segue o `dayLength` e o `fixedTime` da dimensão                                                                                                                                                               |
| `dayAtLeast`                | número inteiro  | O número do dia é pelo menos este                                                                                                                                                                                                                                                                                        |
| `advancement`               | texto           | O jogador tem este progresso                                                                                                                                                                                                                                                                                             |
| `portway`, `network`        | texto           | O jogador tem uma rota com esse id de bloco, ou dessa rede, na lista ou entre as globais. Qualquer um dos dois pode ser omitido                                                                                                                                                                                          |
| `via`                       | texto           | Só para uma regra `dimension_enter`: a forma como o jogador lá chegou, `rocket`, `portal`, `portway` ou `command`. Uma mudança de dimensão que mais nada reclama, como `/tp`, conta como `command`. Uma chegada por sobrevivência ao GalaxySpace em Barnarda C também conta como `rocket`. Sem ele, conta qualquer forma |
| `gameMode`                  | texto           | O jogador está neste modo de jogo: `survival`, `creative`, `adventure` ou `spectator`                                                                                                                                                                                                                                    |
| `notTeam`                   | texto ou lista  | O jogador não está em nenhuma destas equipas do quadro de pontuação                                                                                                                                                                                                                                                      |
| `anyTeam`                   | booleano        | `true`: o jogador está em alguma equipa do quadro de pontuação                                                                                                                                                                                                                                                           |
| `team`                      | texto ou lista  | O jogador está nesta equipa do quadro de pontuação, ou numa delas no caso de uma lista                                                                                                                                                                                                                                   |
| `dietAtLeast`               | inteiro         | As refeições lembradas do jogador têm pelo menos esse número de comidas diferentes, ou, com `dietCount` `lifetime`, todos os alimentos que o jogador já comeu (precisa de um ficheiro de Variedade alimentar)                                                                                                            |
| `dietCount`                 | texto           | `memory` (valor por defeito) ou `lifetime`: o que `dietAtLeast` conta                                                                                                                                                                                                                                                    |
| `scoreOf`                   | texto           | `player` (por defeito) ou `team`: de quem é a linha do objetivo que `scoreAtLeast` lê                                                                                                                                                                                                                                    |
| `objective`, `scoreAtLeast` | texto, inteiro  | A pontuação do jogador no objetivo é pelo menos esta                                                                                                                                                                                                                                                                     |
| `worn`                      | texto           | O jogador veste este item numa ranhura de armadura, ou numa ranhura de Baubles quando o Baubles está instalado. Escrito como item noutro sítio do pacote, como `minecraft:iron_helmet`. O acionador `worn` precisa dele                                                                                                  |
| `data`                      | objeto ou lista | Cada uma destas verificações de valores sincronizados tem de passar. Ver [Dados sincronizados](05-creatures-and-hazards-1.md#dados-sincronizados)                                                                                                                                                                        |

### A carta

*cartas*

`<namespace>/cards/*.json`

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "points": { "objective": "duel", "amount": 2 },
  "sound": "minecraft:block.note.chime"
}
```

Uma carta aceita os membros de script ao lado do seu `runs`, no mesmo objeto: `scriptFile` ou `script`, `args` e `include`. Um script de carta que devolve `"cancel"` interrompe a carta, e a sua função não executa, porque numa carta o script corre antes da função. O `when` da carta também aceita um membro `script`. Os membros de script estão descritos em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "runs": "mypack:gate_card",
  "scriptFile": "scripts/gate_card.js",
  "args": { "tier": 2 },
  "when": { "scriptFile": "scripts/gate_card_when.js" }
}
```

| Definição    | Tipo           | Predefinição     | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------ | -------------- | ---------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `title`      | texto          | nenhum           | A primeira linha, desenhada maior numa carta central                                                                                                                                                                                                                                                                                                                                                                                                              |
| `lines`      | lista          | nenhum           | Até dezasseis linhas. Uma regra precisa de um título ou de linhas, exceto uma integrada. `{player}`, `{dim}`, `{biome}`, `{day}`, `{team}` (o id da equipa do jogador no quadro de pontuação), `{teamName}` (o nome apresentado dela), `{score:<objective>}` (a pontuação do jogador, 0 sem nenhuma) e `{winner}` (o vencedor da ronda, vazio fora de `round_end`) são preenchidos; `{text}` é a mensagem integrada, e numa linha própria dá todas as linhas dela |
| `style`      | texto          | `corner`         | `corner` é a carta no canto inferior direito que `saysCard` mostra; `center` é uma carta no meio do ecrã; `chat` são linhas de chat; `bar` é a barra de ação                                                                                                                                                                                                                                                                                                      |
| `icon`       | texto          | `saysIcon`       | Um item desenhado numa carta de canto. Vazio não desenha nenhum                                                                                                                                                                                                                                                                                                                                                                                                   |
| `color`      | texto          | `saysColor`      | A cor de fundo da carta em hexadecimal                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `image`      | texto          | `saysImage`      | Um PNG dos assets de cliente do pacote, esticado sobre a carta como fundo                                                                                                                                                                                                                                                                                                                                                                                         |
| `background` | booleano       | `saysBackground` | `true`: desenha o painel, a borda e a faixa de cor. `false`: retira o painel, a borda e a faixa de cor; o texto mantém a sombra, e uma `image` continua a desenhar-se                                                                                                                                                                                                                                                                                             |
| `font`       | texto          | `saysFont`       | A fonte em que o texto da carta é desenhado, como `namespace:name`. Vazio usa a fonte do RDPL                                                                                                                                                                                                                                                                                                                                                                     |
| `sound`      | texto          | nenhum           | Um ID de evento sonoro, como `minecraft:entity.player.levelup`, reproduzido a cada jogador a quem a carta é mostrada. Vazio não toca nenhum                                                                                                                                                                                                                                                                                                                       |
| `ticks`      | número inteiro | `0`              | Quanto tempo a carta fica, incluindo o esbatimento. `0` mantém o `160` normal                                                                                                                                                                                                                                                                                                                                                                                     |
| `audience`   | texto          | `player`         | Quem a vê: `player`, `everyone`, `dimension` (todos na dimensão do jogador) ou `team` (a equipa do quadro de pontuação do jogador)                                                                                                                                                                                                                                                                                                                                |
| `repeat`     | texto          | `always`         | `always`, `once_per_player`, `once_per_world`, `once_per_session` (outra vez depois de o jogador voltar a iniciar sessão) ou `once_per_team` (uma vez por cada equipa do quadro de pontuação; um jogador sem equipa conta como a sua própria)                                                                                                                                                                                                                     |
| `cooldown`   | número inteiro | `0`              | Segundos antes de a regra voltar a disparar para o mesmo jogador                                                                                                                                                                                                                                                                                                                                                                                                  |
| `runs`       | texto          | nenhum           | Uma função executada como o jogador quando a regra dispara                                                                                                                                                                                                                                                                                                                                                                                                        |
| `sets`       | objeto         | nenhum           | Valores sincronizados a definir para o jogador a quem a regra dispara, como `name: value`. Ver [Dados sincronizados](05-creatures-and-hazards-1.md#dados-sincronizados)                                                                                                                                                                                                                                                                                           |
| `worldSets`  | objeto         | nenhum           | Valores sincronizados a definir para o mundo inteiro, na mesma forma                                                                                                                                                                                                                                                                                                                                                                                              |
| `teamSets`   | objeto         | nenhum           | Valores sincronizados a definir para a equipa do jogador para quem a regra dispara, na mesma forma                                                                                                                                                                                                                                                                                                                                                                |
| `points`     | objeto         | nenhum           | `objective` e `amount` (por omissão `1`): cada vez que a regra dispara, o jogador recebe `amount` no objetivo desse ficheiro de pontuação, como acontece com uma morte, por isso se aplicam os totais de equipa, `endsAtScore` e uma ronda terminada. Um objetivo que nenhum ficheiro de pontuação mantém não paga nada                                                                                                                                           |
| `loot`       | texto          | nenhum           | Uma tabela de loot é sorteada para o jogador a quem a carta é mostrada, cada vez que dispara. Vazia não sorteia nada                                                                                                                                                                                                                                                                                                                                              |
| `dialog`     | texto          | nenhum           | Para uma regra `dialog_pick`, um id de diálogo: só uma escolha nesse diálogo a dispara                                                                                                                                                                                                                                                                                                                                                                            |
| `data`       | texto          | nenhum           | Para uma regra `data_change`, um nome de valor sincronizado: só uma mudança desse valor a dispara. Um nome que não é válido ignora a regra                                                                                                                                                                                                                                                                                                                        |

Uma carta de canto vai para o chat quando `saysCard` está `false`. O que foi mostrado a um jogador fica guardado com o jogador, pelo que sobrevive à morte e à passagem entre dimensões; `once_per_world` fica guardado com o mundo.

`sets`, `teamSets` e `worldSets` são aplicados quando a regra dispara, depois de as suas condições passarem e antes de a carta ser construída, por isso o próprio texto da carta já mostra os valores novos. `title` e `lines` podem mostrar um valor sincronizado com `{data:name|fallback}`, ver [Dados sincronizados](05-creatures-and-hazards-1.md#dados-sincronizados).

A fonte do RDPL, `resourcedatapackloader:rdpl`, é a predefinição para todo o texto: cartas, mensagens Says, notas de boas-vindas e de retenção, a introdução do mundo, e os próprios menus, chat, HUD e dicas do jogo. Os seus cortes a negrito e itálico são `resourcedatapackloader:rdpl_bold` e `resourcedatapackloader:rdpl_italic`. As letras da mesa de feitiços mantêm-se as do jogo.

O RDPL inclui estas fontes e caracteres. O `font` de uma carta, nota ou introdução pode indicar uma fonte do RDPL pelo seu nome curto, ou pelo seu id completo:

| Nome                                                  | O que desenha                                                                                                                                                                                                                |
| ----------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl` (ou `resourcedatapackloader:rdpl`)             | A fonte do RDPL, com cirílico (U+0400 a U+04FF) e o alfabeto rúnico (U+16A0 a U+16F8)                                                                                                                                        |
| `rdpl_runic` (ou `resourcedatapackloader:rdpl_runic`) | Uma cifra de runas: as letras A a Z e a a z desenham-se como runas, e todos os outros caracteres desenham-se na fonte do RDPL. Uma passagem a negrito desenha-se em `rdpl_runic_bold` e uma a itálico em `rdpl_runic_italic` |
| Runas, U+16A0 a U+16F8                                | Escritas como os próprios caracteres rúnicos (ᚠ ᚢ ᚦ ᚨ ᚱ ᚲ), em qualquer texto que a fonte do RDPL desenhe, incluindo o chat; as passagens a negrito e itálico mantêm o seu corte                                             |

Uma fonte de carta é um PNG em `assets/<namespace>/textures/font/<name>.png`, uma grelha de 16 por 16 glifos disposta como o `ascii.png` do próprio jogo, e a carta é dimensionada pelas larguras dos glifos lidas dele. Um `<name>_cyrillic.png` ao lado, a mesma grelha com Unicode U+0400 a U+04FF, desenha cirílico; sem ele, o cirílico vem das páginas do próprio jogo. Um `<name>_runes.png`, a mesma grelha com U+1600 a U+16FF, desenha runas da mesma forma. As versões 1.20.1 e 1.21.1 leem em vez disso uma definição de fonte em `assets/<namespace>/font/<name>.json`, cujo fornecedor `bitmap` pode apontar para o mesmo PNG, pelo que um pacote que inclua os dois ficheiros desenha as mesmas letras nas três versões. `minecraft:default` indica a fonte do jogo. Uma fonte que nenhum pacote tenha recorre à fonte do jogo, com um aviso em `rdpl.log`.

Um pacote altera a fonte do RDPL incluindo o seu próprio `assets/resourcedatapackloader/textures/font/rdpl.png` (e `rdpl_bold.png`, `rdpl_italic.png` e as suas folhas `_cyrillic.png` e `_runes.png`), que a substitui em todo o lado, incluindo o texto do jogo. Um pacote que inclua `assets/minecraft/textures/font/ascii.png`, por exemplo uma cópia da original, dá ao texto do próprio jogo essa fonte, com cirílico e runas das páginas do jogo; o texto do próprio RDPL mantém a fonte do RDPL, a menos que `saysFont` seja `minecraft:default`.

Os títulos e as linhas das cartas, as mensagens Says e as notas de boas-vindas e de retenção aceitam as marcas em linha da tabela em Introdução do mundo, Formatação de texto: negrito, itálico, negrito itálico, rasurado, código, ligações e passagens rúnicas. Uma passagem a negrito desenha-se no corte `_bold` da fonte e uma a itálico no seu corte `_italic`; para uma fonte sem esse corte, a passagem usa o estilo negrito ou itálico do jogo, e a carta é dimensionada pelas passagens tal como são desenhadas. Os jogadores sem o mod recebem as mesmas marcas como formatação de chat, e uma passagem rúnica como as suas letras simples.

### Regras integradas

*cartas*

| Id                       | A mensagem                                                                                   | O texto vem de                                                                                                                         |
| ------------------------ | -------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:gate_unlocked`     | Uma passagem abre                                                                            | `unlockedMessage` em [Passagens](06-the-world-2.md#passagens)                                                                          |
| `rdpl:gate_blocked`      | Uma passagem fechada faz um jogador recuar, na barra de ação                                 | `blockedMessage` em [Passagens](06-the-world-2.md#passagens)                                                                           |
| `rdpl:gate_stay`         | O tempo que resta na dimensão de uma passagem, na barra de ação                              | `stayMessage` em [Passagens](06-the-world-2.md#passagens)                                                                              |
| `rdpl:gate_expired`      | O orçamento de tempo de uma passagem acabou, ou um jogador é mandado de volta por causa dele | `onExpire.message` em [Passagens](06-the-world-2.md#passagens)                                                                         |
| `rdpl:gate_loot_left`    | Itens marcados ficam para trás quando um jogador sai da dimensão de uma passagem             | `dropOnLeave.message` em [Passagens](06-the-world-2.md#passagens)                                                                      |
| `rdpl:team_joined`       | Um jogador entra num lado                                                                    | o `displayName` do lado                                                                                                                |
| `rdpl:team_lead`         | O cargo de líder de um lado passa para um jogador                                            | `leadSays` em [Equipas](#equipas)                                                                                                      |
| `rdpl:team_picked`       | Um jogador é sorteado para um lado                                                           | o `displayName` do lado                                                                                                                |
| `rdpl:team_round_ended`  | A ronda terminou, pelo que um jogador é movido para um lado                                  | o `displayName` do lado                                                                                                                |
| `rdpl:downed`            | Um jogador cai em vez de morrer                                                              | `down.says` em [Equipas](#equipas)                                                                                                     |
| `rdpl:revived`           | Um colega reanima um jogador caído                                                           | `down.revivedSays` em [Equipas](#equipas)                                                                                              |
| `rdpl:lobby_joins`       | Um jogador que inicia sessão a meio de uma ronda é enviado para o lobby                      | `opens.joinsSays` em [O lobby](#o-lobby)                                                                                               |
| `rdpl:lobby_note`        | A linha do lobby a meio do ecrã                                                              | `opens.says`, `opens.leaderSays` em [O lobby](#o-lobby)                                                                                |
| `rdpl:scoring_results`   | As classificações no fim de uma ronda, para cada jogador                                     | `results.card`, `results.title`, `results.icon`, `results.image`, `results.background`, `results.seconds` em [Resultados](#resultados) |
| `rdpl:scoring_out`       | Um jogador eliminado                                                                         | `ends.outSays` em [Como termina uma ronda](#como-termina-uma-ronda)                                                                    |
| `rdpl:reset_lead`        | O líder repõe a ronda                                                                        | `reset.leadSays` em [Repor uma ronda](#repor-uma-ronda)                                                                                |
| `rdpl:reset_vote`        | Convoca-se uma votação de reposição                                                          | `reset.voteSays`                                                                                                                       |
| `rdpl:reset_pass`        | A votação passa                                                                              | `reset.passSays`                                                                                                                       |
| `rdpl:reset_fail`        | A votação falha                                                                              | `reset.failSays`                                                                                                                       |
| `rdpl:anvil_waits`       | O trabalho de uma bigorna espera por um progresso                                            | [Trabalho na bigorna](04-crafting-loot-and-trade.md#trabalho-na-bigorna)                                                               |
| `rdpl:threat`            | A faixa de ameaça de um jogador muda                                                         | `threatSays`                                                                                                                           |
| `rdpl:prospect`          | Cada linha que uma descoberta de prospeção comunica                                          | a descoberta                                                                                                                           |
| `rdpl:prospect_none`     | A prospeção não encontrou nada                                                               | o ficheiro de idioma                                                                                                                   |
| `rdpl:portway_activated` | Um jogador adiciona uma rota à lista, na barra de ação                                       | o ficheiro de idioma                                                                                                                   |
| `rdpl:portway_refused`   | Uma rota manda um jogador de volta, na barra de ação                                         | o ficheiro de idioma                                                                                                                   |
| `rdpl:portway_forgot`    | Uma paragem sai da lista de um jogador, na barra de ação                                     | o ficheiro de idioma                                                                                                                   |
| `rdpl:board_result`      | Um jogo de tabuleiro termina                                                                 | o ficheiro de idioma                                                                                                                   |
| `rdpl:pregen_ended`      | A pré-geração termina ou para                                                                | `pregenFinishedSays`, `pregenStoppedSays` em [Pré-geração](07-generating-the-world.md#pré-geração)                                     |
| `rdpl:retrogen_done`     | Uma passagem de retrogen alcançou todos os chunks em fila                                    | `Caught up N existing chunk(s)`, que não vem de uma definição, em [Retrogen](07-generating-the-world.md#retrogen)                      |
| `rdpl:pregen_running`    | A linha de progresso que um jogador vê ao entrar durante a pré-geração                       | `pregenRunningSays`                                                                                                                    |

`welcomeSays` não é uma regra e mantém o seu logótipo; uma regra `first_join` ou `dimension_enter` acrescenta-se a ela. As contagens decrescentes e as contagens de votos na barra de ação de uma ronda ficam como as suas definições as fazem.

## Diálogos

*modos de jogo*

`<namespace>/dialogs/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Cada ficheiro é um diálogo, e o seu id é `<namespace>:<file name>`. Uma variante de entidade abre um diálogo através da chave `dialog`: um clique direito nessa entidade passa a mostrar o nó `start` do diálogo, em vez do que a entidade faz normalmente com um clique direito, como o ecrã de troca de um aldeão.

```json
{
  "start": "hello",
  "title": "{npc}",
  "icon": "minecraft:emerald",
  "color": "3A2A10",
  "font": "mypack:runes",
  "nodes": {
    "hello": {
      "lines": ["Welcome, {player}.", "What brings you to {biome}?"],
      "replies": [
        { "text": "Who are you?", "goto": "who" },
        { "text": "I want work.", "runs": "mypack:give_work", "card": "mypack:work_card" },
        { "text": "Adventure only.", "when": { "gameMode": "adventure" } },
        { "text": "Goodbye." }
      ]
    },
    "who": { "title": "The Guide", "lines": ["I keep the road."], "replies": [{ "text": "Back.", "goto": "hello" }] }
  }
}
```

A primeira resposta vai para o nó `who`, que tem um `title` próprio e uma resposta para voltar. A segunda executa uma função e mostra uma carta. A terceira fica oculta, a menos que o jogador esteja no modo aventura, e a última não tem `goto`, por isso termina a conversa. Um painel mais alto do que o ecrã desloca-se com a roda do rato ou com a barra de deslocamento à direita.

### Chaves do diálogo

*diálogos*

```json
{
  "start": "hello",
  "starts": [
    { "node": "returning", "when": { "advancement": "mypack:met_guide" } }
  ],
  "opens": "mypack:guide_talk_begins",
  "closes": "mypack:guide_talk_ends",
  "nodes": {
    "hello": {
      "lines": ["Welcome, {player}."],
      "replies": [
        { "text": "Trade a ruby for a map.", "takes": { "item": "mypack:ruby", "count": 1 }, "loot": "mypack:map_reward", "goto": "hello" },
        { "text": "Goodbye." }
      ]
    },
    "returning": { "lines": ["Back again?"], "replies": [{ "text": "Goodbye." }] }
  }
}
```

A conversa abre em `returning` para um jogador que tem o progresso, e em `hello` para todos os outros. `opens` executa-se quando a conversa abre, depois de escolhido o nó inicial, e `closes` executa-se quando ela acaba. A resposta que leva um rubi fica oculta a um jogador sem um, e uma escolha tira o rubi e só depois sorteia o loot do mapa.

`opens` e `closes` aceitam a forma de objeto, com `runs` e os membros de script ao lado. Uma resposta aceita os membros de script de forma simples, ao lado do seu `runs`. Um script de resposta que devolve `"cancel"` recusa a escolha e volta a desenhar o nó, e a sua função não executa. O `when` de um início e o `when` de uma resposta também aceitam um membro `script`. Os membros de script estão descritos em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

```json
{
  "start": "hello",
  "opens": { "runs": "mypack:talk_opened", "scriptFile": "scripts/talk_opened.js" },
  "closes": { "scriptFile": "scripts/talk_closed.js", "args": { "npc": "smith" } }
}
```

Uma resposta num nó pode levar o seu próprio script da mesma forma:

```json
{ "text": "I want work.", "runs": "mypack:give_work", "scriptFile": "scripts/work_pick.js", "args": { "pay": 5 } }
```

| Definição         | Tipo                                          | Predefinição        | O que faz                                                                                                                                                                                                                                                                            |
| ----------------- | --------------------------------------------- | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `start`           | texto                                         | nenhum, obrigatório | O nome do nó em que uma conversa começa. Um diálogo cujo `start` não é um dos seus nós é descartado                                                                                                                                                                                  |
| `nodes`           | objeto                                        | nenhum, obrigatório | Os nós, cada um com o seu nome. No máximo 64                                                                                                                                                                                                                                         |
| `title`           | texto                                         | o nome da variante  | A primeira linha do painel. `{npc}` é o nome da entidade                                                                                                                                                                                                                             |
| `icon`            | texto                                         | `saysIcon`          | Como numa carta, vê [A carta](#a-carta)                                                                                                                                                                                                                                              |
| `color`           | texto                                         | `saysColor`         | Como numa carta, vê [A carta](#a-carta)                                                                                                                                                                                                                                              |
| `image`           | texto                                         | `saysImage`         | Como numa carta, vê [A carta](#a-carta)                                                                                                                                                                                                                                              |
| `background`      | booleano                                      | `saysBackground`    | `true`: como numa carta, vê [A carta](#a-carta). `false`: não se desenha painel, borda nem faixa de cor                                                                                                                                                                              |
| `font`            | texto                                         | `saysFont`          | Como numa carta, vê [A carta](#a-carta)                                                                                                                                                                                                                                              |
| `titleColor`      | texto                                         | `FFFFFF`            | A cor do título, como valor hexadecimal                                                                                                                                                                                                                                              |
| `textColor`       | texto                                         | `E8E8E8`            | A cor das linhas abaixo do título, como valor hexadecimal                                                                                                                                                                                                                            |
| `replyColor`      | texto                                         | `FFFFFF`            | A cor das respostas, como valor hexadecimal                                                                                                                                                                                                                                          |
| `hoverColor`      | texto                                         | `FFFF55`            | A cor da resposta sob o cursor, como valor hexadecimal                                                                                                                                                                                                                               |
| `hoverBackground` | texto                                         | `FFFFFF`            | A cor da faixa atrás da resposta sob o cursor, como valor hexadecimal. É desenhada com 25 % de opacidade                                                                                                                                                                             |
| `history`         | booleano                                      | `true`              | `true`: mantém os botões `<` e `>` que recuam pelas linhas já mostradas nesta conversa. `false`: remove-os                                                                                                                                                                           |
| `starts`          | lista de objetos                              | nenhum              | Cada entrada é `{ "node", "when" }`, sendo o `when` como em [Quando](#quando). A primeira entrada cujo `when` se verifique, ou que não tenha nenhum, escolhe o nó onde a conversa abre. `node` tem de nomear um dos nós. Se nenhuma entrada se verificar, a conversa abre em `start` |
| `opens`           | função                                        | nenhum              | Executa-se como o jogador quando a conversa abre, depois de escolhido o nó inicial                                                                                                                                                                                                   |
| `closes`          | função                                        | nenhum              | Executa-se como o jogador quando a conversa acaba, seja como for que acabe                                                                                                                                                                                                           |
| `requires`        | lista de ids de mods ou namespaces de pacotes | nenhum              | O ficheiro é ignorado, a menos que todos estejam presentes                                                                                                                                                                                                                           |

### Chaves do nó

*diálogos*

| Definição | Tipo  | Predefinição        | O que faz                                                                                                              |
| --------- | ----- | ------------------- | ---------------------------------------------------------------------------------------------------------------------- |
| `title`   | texto | o título do diálogo | Substitui o `title` do diálogo enquanto este nó é mostrado                                                             |
| `lines`   | lista | nenhum              | Até dezasseis linhas. `{player}`, `{npc}`, `{dim}`, `{biome}` e `{day}` são preenchidos                                |
| `replies` | lista | nenhum              | Até oito respostas, mostradas numa lista numerada. Um nó sem respostas só mostra as suas linhas, e a conversa acaba aí |

### Chaves da resposta

*diálogos*

| Definição   | Tipo     | Predefinição        | O que faz                                                                                                                                                                                                                                                                                                                                            |
| ----------- | -------- | ------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `text`      | texto    | nenhum, obrigatório | A resposta como o jogador a lê. Uma resposta sem `text` é descartada                                                                                                                                                                                                                                                                                 |
| `goto`      | texto    | nenhum              | O nó para onde seguir, pelo nome. Uma resposta cujo `goto` não nomeia nenhum nó é descartada                                                                                                                                                                                                                                                         |
| `card`      | texto    | nenhum              | O id de uma regra de [Cartas](#cartas), mostrada quando a resposta é escolhida. O seu `when`, `repeat` e `cooldown` são ignorados, e o seu `runs` continua a ser executado                                                                                                                                                                           |
| `runs`      | texto    | nenhum              | Uma função executada como o jogador quando a resposta é escolhida. É assim que uma resposta executa comandos                                                                                                                                                                                                                                         |
| `when`      | objeto   | nenhum              | As condições de [Quando](#quando). Uma resposta que não as cumpre fica oculta                                                                                                                                                                                                                                                                        |
| `close`     | booleano | `true` sem `goto`   | `true`: termina a conversa depois da escolha. Não faz nada quando `goto` está definido. `false`: a conversa não termina depois da escolha                                                                                                                                                                                                            |
| `trade`     | booleano | `false`             | `true`: abre as trocas do próprio interlocutor depois da escolha e termina a conversa, por isso `goto` é ignorado. Um interlocutor que não é comerciante ou já está a negociar não abre nada, e a conversa termina na mesma. `false`: não abre trocas, e `goto` não é ignorado                                                                       |
| `sets`      | objeto   | nenhum              | Valores sincronizados a definir para o jogador que escolheu, como `name: value`. Ver [Dados sincronizados](05-creatures-and-hazards-1.md#dados-sincronizados)                                                                                                                                                                                        |
| `takes`     | objeto   | nenhum              | Um item que a resposta retira, como `{ "item", "count" }`, sendo `count` por defeito 1. A resposta fica oculta a um jogador que não o tenha. Numa escolha, o jogador é verificado outra vez, e o nó é desenhado de novo se não o tiver; caso contrário, o item é retirado. Um item que não nomeie nada utilizável salta a resposta e regista um erro |
| `loot`      | texto    | nenhum              | Uma tabela de loot sorteada para o jogador que escolheu, depois de `runs` e `card` da escolha                                                                                                                                                                                                                                                        |
| `worldSets` | objeto   | nenhum              | Valores sincronizados a definir para o mundo inteiro, na mesma forma                                                                                                                                                                                                                                                                                 |
| `teamSets`  | objeto   | nenhum              | Valores sincronizados a definir para a equipa do jogador para quem a regra dispara, na mesma forma                                                                                                                                                                                                                                                   |

Uma escolha executa primeiro `runs`, depois mostra `card` e a seguir vai para `goto` ou termina a conversa. Um diálogo não guarda estado próprio: não é guardado, e uma conversa que foi fechada, ou cortada quando o jogador saiu do jogo, não pode ser retomada. Um ramo que precise de se lembrar de algo define uma pontuação ou uma etiqueta na sua função.

Uma escolha define primeiro `sets`, `teamSets` e `worldSets`, depois executa `runs`. O `title` de um diálogo, o `title` e as `lines` de um nó, e o `text` de uma resposta podem mostrar um valor sincronizado com `{data:name|fallback}`, e o `when` de uma resposta pode testar um deles com `data`, ver [Dados sincronizados](05-creatures-and-hazards-1.md#dados-sincronizados). Um nó mostra os valores tal como estão quando é desenhado, por isso uma resposta que define um valor e vai para outro nó mostra lá o valor novo.

Um cliente com o mod mostra um diálogo como um painel perto da borda inferior do ecrã, com uma linha para cada resposta. Clica numa linha ou prime o número dela, de 1 a 8; Esc ou a tecla do inventário fecha a conversa. Um cliente vanilla recebe o mesmo texto como linhas de chat, em que cada resposta é um `[n]` clicável que executa `/rdplserver talk n`. O servidor só aceita uma escolha enquanto a entidade estiver viva e a, no máximo, 8 blocos do jogador, e ignora um número que o nó atual não tem; o ecrã fecha-se sozinho quando o jogador se afasta mais de 8 blocos. Um `start` em falta, uma resposta sem `text` e um `goto` desconhecido são registados no log e descartam o diálogo ou a resposta; uma variante de entidade cujo `dialog` nenhum pacote fornece é registada e fica sem diálogo.

## Dados e baralhos

*modos de jogo*

`<namespace>/dice/*.json`

O nome do ficheiro é à tua escolha, e vários ficheiros somam-se. Um ficheiro indica dados cujas faces têm pesos, baralhos de cartas que se tiram sem reposição, quem ouve um lançamento por predefinição e o texto dos resultados. Os lançamentos fazem-se com [`/rdplserver game`](11-reference.md#jogos) e com qualquer item que tenha [`rolls`](03-blocks-and-items-2.md#chaves-de-ficheiro-de-itens).

```json
{
  "audience": "all",
  "dice": {
    "fate": { "plus": 1, "blank": 2, "minus": 1 }
  },
  "decks": {
    "mobs": ["Creeper", "Zombie", "Skeleton", "Enderman"]
  },
  "says": {
    "pickplayer": "{player} picks {result}",
    "pickteam": "{player} picks the team {result}",
    "heads": "Heads",
    "tails": "Tails",
    "lastnone": "Nobody has rolled yet",
    "nobody": "Nobody is here to hear it",
    "notallowed": "You may not do that",
    "usage": "Use: /rdplserver game coin",
    "die": "{player} rolls {dice}d{sides}: {result}",
    "packdie": "{player} rolls the {die}: {result}",
    "dice": "{player} rolls {dice}: {rolls} makes {result}",
    "advantage": "{player} rolls {dice} with advantage: {first}, {second}, so {result}",
    "disadvantage": "{player} rolls {dice} with disadvantage: {first}, {second}, so {result}",
    "pickmember": "{player} picks {result} from {team}",
    "draw": "{player} draws {result} from {deck}, {left} left",
    "reshuffled": "{player} reshuffles {deck} and draws {result}, {left} left",
    "shuffle": "{player} shuffles {deck}, {left} cards",
    "left": "{left} cards left in {deck}",
    "empty": "{deck} is empty",
    "nodeck": "There is no deck called {deck}",
    "teamroll": "{member} rolls {dice}: {result}",
    "teamrollwin": "The team roll comes to {result}, {score} points",
    "tiebreak": "{objective} is tied between {sides}: {result} wins",
    "notie": "{objective} is not tied",
    "noobjective": "There is no objective called {objective}",
    "turn": "{group} to move, {seconds} seconds",
    "turnclock": "{group}: {seconds} seconds",
    "turnwarn": "{group}: only {seconds} seconds left",
    "turnout": "{group} ran out of time",
    "turnpass": "{group} passes",
    "turngap": "Next turn in {seconds} seconds",
    "notturn": "It is not your turn",
    "noturns": "Turns are not running",
    "badsides": "{sides} is not a number of sides",
    "badroll": "{roll} is not a roll",
    "badaudience": "{audience} is not an audience",
    "nodie": "There is no die called {name}",
    "noteam": "There is no team called {team}",
    "coin": "{player} tosses the old coin: {result}"
  }
}
```

Um baralho na sua forma de objeto pode agir sobre a carta que tira. `runs` dá ao texto de uma carta uma função para executar como o jogador que a tirou, e `loot` dá-lhe uma tabela de loot cujos itens vão para esse jogador. Uma carta sem entrada, e um baralho sem estas chaves, só imprime a sua linha de chat como antes. Um texto que não é uma das cartas do baralho fica registado no log e é deixado de fora. Executado a partir da consola ou de um bloco de comandos, a função corre como o servidor e não se dá loot.

```json
{
  "decks": {
    "fortune": {
      "cards": ["Gold", "Curse", "Nothing"],
      "runs": { "Curse": "mypack:bad_luck" },
      "loot": { "Gold": "mypack:fortune_gold" }
    }
  }
}
```

Os valores `runs` por carta de um baralho aceitam a forma de objeto, para que a função de uma carta leve os seus próprios membros de script ao lado de `runs`. A função executa primeiro, depois o script. Os membros de script estão descritos em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

```json
{
  "decks": {
    "fortune": {
      "cards": ["Gold", "Curse"],
      "runs": { "Curse": { "runs": "mypack:bad_luck", "scriptFile": "scripts/curse.js", "args": { "power": 2 } } }
    }
  }
}
```

| Chave do baralho | Tipo                       | Predefinição | O que faz                                                                                                                                          |
| ---------------- | -------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `runs`           | objeto de texto para texto | vazio        | Texto de carta para a função que corre quando a carta é tirada, depois do loot. O jogador que tira a carta é aquele como quem a função é executada |
| `loot`           | objeto de texto para texto | vazio        | Texto de carta para a tabela de loot sorteada para o inventário do jogador que tira a carta quando esta é tirada, antes de a função correr         |

Uma carta `roll` pode fazer corresponder uma carta tirada com `drew`, e um script pode ouvir cada lançamento com `dice_roll`.

| Chave      | Tipo             | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                |
| ---------- | ---------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | lista de strings | nenhum       | Ids de mods, namespaces de pacotes ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                                                                            |
| `audience` | texto            | `all`        | Quem ouve um lançamento que não indica o seu próprio público: `self`, `team`, `all`, `radius <blocos>` ou `silent`. Vale o primeiro pacote que o define; um posterior é assinalado no registo                                                                                                                                            |
| `dice`     | objeto           | vazio        | Nome do dado para um objeto de face e peso. Uma face de peso 2 sai duas vezes mais do que uma de peso 1. Os pesos são números inteiros a partir de 1                                                                                                                                                                                     |
| `decks`    | objeto           | vazio        | Nome do baralho para a sua lista de cartas, ou para um objeto `{ "cards": [...], "reshuffle": false }`. `reshuffle` é `true`, se não for definido: tirar de um baralho vazio volta a baralhar todas as cartas e tira. Com `false`, o baralho fica vazio até `game deck shuffle`. A forma de objeto aceita também `runs` e `loot`, abaixo |
| `says`     | objeto           | vazio        | Chave de texto para o texto usado no lugar do texto do próprio mod, em todos os idiomas. As chaves e os respetivos marcadores estão abaixo                                                                                                                                                                                               |

Um nome de dado ou de baralho pertence ao primeiro pacote que o carrega. Outro pacote que use o mesmo nome, ou o nome `coin`, fica de fora, com um erro no registo. Um dado de pacote lança-se com `game die <name>` e mostra a sua face; guardado como pontuação, conta como a posição da face no ficheiro, a começar em 1.

Um baralho é uma pilha que vai diminuindo. `game deck draw <name>` tira uma carta ao acaso do que resta, e nada volta até que o baralho vazio se volte a baralhar sozinho na tirada seguinte, ou até `game deck shuffle <name>` devolver todas as cartas. A pilha é guardada com o mundo, por isso reiniciar não a volta a baralhar.

Cada lançamento usa o aleatório do próprio mundo e fica escrito no registo, com quem o fez, o que fez e o que saiu. `game last` mostra os mais recentes. Os resultados saem como linhas de chat normais, montadas no servidor, pelo que um jogador sem o mod também as lê. A notação de dados lê-se como a quantidade, `d`, os lados e um modificador opcional: `3d8-2` são três dados de oito lados somados, menos 2, e `d20` é um dado de vinte lados. O chat e o registo escrevem o lançamento por extenso, como em "Boss lança 3 dados de oito lados, menos 2: [2, 6, 7] = 13", e `{dice}` guarda esse texto.

Um item pode guardar o que lança, e uma carta pode responder a um lançamento. O item abaixo lança `2d6` quando é usado, avisa o público e grava o total como pontuação de quem o segura no objetivo `dice_total`. A carta aparece quando alguém lança `2d6` e obtém 10 ou mais, e executa uma função que pode ler essa pontuação.

```json
{
  "type": "basic",
  "rolls": "2d6",
  "rollStore": "dice_total",
  "cooldown": 20,
  "variants": { "dice_pair": { "meta": 0 } }
}
```

```json
{
  "trigger": "roll",
  "roll": "2d6",
  "atLeast": 10,
  "title": "Um lance de sorte",
  "lines": ["{player} obteve um número alto."],
  "runs": "mypack:lucky_throw"
}
```

Tanto `/rdplserver game` como o lançamento de um item disparam a carta, depois de a pontuação ser gravada. Um lançamento feito pela consola ou por um bloco de comandos não tem jogador, por isso não dispara nenhuma carta. Sem `rollStore` e `roll`, o item e a carta comportam-se como antes.

| Chave de texto                                                | Marcadores                                                            |
| ------------------------------------------------------------- | --------------------------------------------------------------------- |
| `coin`, `pickplayer`, `pickteam`                              | `{player}`, `{result}`                                                |
| `heads`, `tails`, `lastnone`, `nobody`, `notallowed`, `usage` | nenhum                                                                |
| `die`                                                         | `{player}`, `{dice}`, `{sides}`, `{result}`                           |
| `packdie`                                                     | `{player}`, `{die}`, `{result}`                                       |
| `dice`                                                        | `{player}`, `{dice}`, `{rolls}`, `{result}`                           |
| `advantage`, `disadvantage`                                   | `{player}`, `{dice}`, `{first}`, `{second}`, `{result}`               |
| `pickmember`                                                  | `{player}`, `{team}`, `{result}`                                      |
| `draw`, `reshuffled`                                          | `{player}`, `{deck}`, `{result}`, `{left}`                            |
| `shuffle`                                                     | `{player}`, `{deck}`, `{left}`                                        |
| `left`, `empty`, `nodeck`                                     | `{deck}`, e `{left}` em `left`                                        |
| `teamroll`                                                    | `{member}`, `{dice}`, `{result}`                                      |
| `teamrollwin`                                                 | `{result}`, `{score}`                                                 |
| `tiebreak`                                                    | `{objective}`, `{sides}`, `{result}`                                  |
| `notie`, `noobjective`                                        | `{objective}`                                                         |
| `turn`, `turnclock`, `turnwarn`                               | `{group}`, `{seconds}`                                                |
| `turnout`, `turnpass`                                         | `{group}`                                                             |
| `turngap`                                                     | `{seconds}`                                                           |
| `notturn`, `noturns`                                          | nenhum                                                                |
| `badsides`, `badroll`, `badaudience`, `nodie`, `noteam`       | `{sides}`, `{roll}`, `{audience}`, `{name}`, `{team}`, por esta ordem |

O texto do próprio mod está nos seus ficheiros de idioma como `rdpl.game.<key>`, pelo que um pacote de recursos também o pode alterar idioma a idioma.

## Jogos de tabuleiro

*modos de jogo*

`<namespace>/games/*.json`

Um ficheiro é um jogo de tabuleiro, identificado pelo nome do ficheiro. Define o tabuleiro, os dois lados, as peças e a forma como se movem, a posição inicial e o que paga um resultado. `game board start <game> <board>` monta um tabuleiro onde está quem o envia, ou na posição indicada: as casas ficam um bloco abaixo, as colunas seguem para este e as filas para sul, e cada peça é um mob escolhido pelo pacote, imóvel, silencioso e invulnerável, com o nome do seu lado. Uma peça capturada fica ao lado do tabuleiro.

```json
{
  "name": "Chess",
  "board": { "files": 8, "ranks": 8, "light": "minecraft:quartz_block", "dark": "minecraft:coal_block" },
  "quiet": false,
  "sides": [
    { "name": "White", "color": "white" },
    { "name": "Black", "color": "dark_gray" }
  ],
  "pieces": {
    "pawn": {
      "letter": "p", "value": 1, "mobs": ["minecraft:snowman", "minecraft:zombie"],
      "moves": [
        { "steps": [[0, 1]], "captures": "never", "firstRange": 2 },
        { "steps": [[-1, 1], [1, 1]], "captures": "only" }
      ],
      "enPassant": true, "promotes": ["queen", "rook", "bishop", "knight"]
    },
    "knight": {
      "letter": "n", "value": 3, "mobs": ["minecraft:horse", "minecraft:skeleton_horse"],
      "moves": [{ "steps": [[1, 2], [2, 1], [2, -1], [1, -2], [-1, -2], [-2, -1], [-2, 1], [-1, 2]] }]
    },
    "bishop": {
      "letter": "b", "value": 3, "mobs": ["minecraft:villager", "minecraft:witch"],
      "moves": [{ "steps": [[1, 1], [1, -1], [-1, -1], [-1, 1]], "slides": true }]
    },
    "rook": {
      "letter": "r", "value": 5, "mobs": ["minecraft:villager_golem", "minecraft:wither_skeleton"],
      "moves": [{ "steps": [[1, 0], [0, 1], [-1, 0], [0, -1]], "slides": true }]
    },
    "queen": {
      "letter": "q", "value": 9, "mobs": ["minecraft:polar_bear", "minecraft:blaze"],
      "moves": [{ "steps": [[1, 0], [0, 1], [-1, 0], [0, -1], [1, 1], [1, -1], [-1, -1], [-1, 1]], "slides": true }]
    },
    "king": {
      "letter": "k", "value": 0, "royal": true, "castles": "rook", "mobs": ["minecraft:evocation_illager", "minecraft:vindication_illager"],
      "moves": [{ "steps": [[1, 0], [0, 1], [-1, 0], [0, -1], [1, 1], [1, -1], [-1, -1], [-1, 1]] }]
    }
  },
  "setup": ["RNBQKBNR", "PPPPPPPP", "........", "........", "........", "........", "pppppppp", "rnbqkbnr"],
  "rules": { "quietDraw": 100, "repeatDraw": 3, "respectsClaims": true, "fakePlayers": false, "reach": 12 },
  "seat": { "advancement": "mypack:chess_club" },
  "clock": { "minutes": 10, "addSeconds": 2 },
  "ai": 2,
  "result": { "objective": "boardwins", "win": 3, "draw": 1, "loss": -1, "wins": "mypack:chess_won", "loses": "mypack:chess_lost", "draws": "mypack:chess_drawn", "loot": "mypack:chess_prize" }
}
```

As chaves de resultado `wins`, `loses` e `draws` aceitam a forma de objeto, com `runs` e os membros de script ao lado. A função executa primeiro, depois o script. Os membros de script estão descritos em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

```json
{
  "result": { "objective": "boardwins", "win": 3, "draw": 1, "loss": -1, "wins": { "runs": "mypack:chess_won", "scriptFile": "scripts/chess_won.js" } }
}
```

| Chave                | Tipo                | Predefinição       | O que faz                                                                                                                                                                                                                                                                                                                       |
| -------------------- | ------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`           | lista de strings    | nenhum             | Ids de mods, namespaces de pacotes ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                                                                   |
| `name`               | texto               | o nome do ficheiro | O nome mostrado no chat e no resultado                                                                                                                                                                                                                                                                                          |
| `board`              | objeto              | 8 por 8            | `files` e `ranks`, de 2 a 16 cada, e os estados de bloco `light` e `dark` colocados sob as casas. Se faltarem, o chão fica como está                                                                                                                                                                                            |
| `sides`              | lista               | `White`, `Black`   | Dois objetos de `name` e `color`, uma cor de chat. O primeiro lado joga primeiro e monta-se com as letras maiúsculas                                                                                                                                                                                                            |
| `pieces`             | objeto              | nenhum             | Nome da peça para um objeto com as chaves de peça abaixo                                                                                                                                                                                                                                                                        |
| `setup`              | lista               | nenhum             | Um texto por fila, começando na fila 1. A letra de uma peça coloca-a, maiúscula para o primeiro lado e minúscula para o segundo, e `.` deixa a casa vazia                                                                                                                                                                       |
| `rules`              | objeto              | nenhum             | `mustCapture`, `chainCaptures`, `quietDraw`, `repeatDraw`, `respectsClaims`, `fakePlayers` e `reach`, abaixo                                                                                                                                                                                                                    |
| `clock`              | objeto              | nenhum             | `minutes` para cada lado e `addSeconds` acrescentados depois de cada jogada. O lado a quem o tempo acaba perde                                                                                                                                                                                                                  |
| `ai`                 | número              | `2`                | O nível do computador, de 1 a 4, para um lado que ninguém ocupa                                                                                                                                                                                                                                                                 |
| `result`             | objeto              | nenhum             | O `objective` pago quando o jogo termina, com os pontos `win`, `draw` e `loss`, 1, 0 e 0 se faltarem                                                                                                                                                                                                                            |
| `result.paysSelf`    | verdadeiro ou falso | `true`             | `true`: um jogador que tenha os dois lados é pago pelos dois. `false`: nada é pago quando um jogador tem os dois lados                                                                                                                                                                                                          |
| `result.paysClosed`  | verdadeiro ou falso | `true`             | `true`: os pontos são pagos enquanto a pontuação está fechada, como numa espera no lobby. `false`: nada é pago enquanto a pontuação está fechada. Os pontos nunca são pagos numa ronda que já acabou                                                                                                                            |
| `result.paysMembers` | verdadeiro ou falso | `false`            | `true`: os pontos vão para cada membro online da equipa do titular, como dizem `individuals` e `teamTotals` do objetivo. `false`: é paga a linha do próprio titular                                                                                                                                                             |
| `result.wins`        | texto               | nenhum             | Uma função executada para cada jogador online que detém o lado vencedor, quando um jogo termina com um vencedor. Não é executada para um jogador que detém os dois lados enquanto `paysSelf` for `false`                                                                                                                        |
| `result.loses`       | texto               | nenhum             | Uma função executada para cada jogador online que detém o lado perdedor, quando um jogo termina com um vencedor. A mesma regra vale para um jogador que detém os dois lados                                                                                                                                                     |
| `result.draws`       | texto               | nenhum             | Uma função executada como cada jogador online que tenha um dos lados, quando um jogo acaba empatado. A mesma regra vale para um jogador que tenha os dois lados                                                                                                                                                                 |
| `result.loot`        | texto               | nenhum             | Uma tabela de loot sorteada para cada jogador online que detém o lado vencedor, com as pilhas a irem para o inventário do jogador. Nada é sorteado em caso de empate                                                                                                                                                            |
| `seat`               | objeto              | nenhum             | Uma condição `when`, como numa carta, que um jogador tem de cumprir para ocupar um lugar livre. Um jogador que não a cumpra é recusado com uma linha de chat e não ocupa o lugar. Um lugar já ocupado não volta a ser verificado                                                                                                |
| `quiet`              | verdadeiro ou falso | `false`            | `true`: retira do chat as linhas de jogada, de peça escolhida e de xeque. As recusas e o resultado continuam a ser enviados, e cada jogada continua escrita em `logs/rdpl.log`. `false`: as linhas também vão para o chat. As recusas e o resultado continuam a ser enviados, e cada jogada continua escrita em `logs/rdpl.log` |

| Chave de peça | Tipo                | O que faz                                                                                                                                                                                                                                                                                                                                                        |
| ------------- | ------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `letter`      | texto               | A letra usada em `setup` e em `game board show`                                                                                                                                                                                                                                                                                                                  |
| `value`       | número              | O seu valor para o computador                                                                                                                                                                                                                                                                                                                                    |
| `mobs`        | lista               | O mob de cada lado, primeiro o primeiro lado. `mob` indica um para ambos                                                                                                                                                                                                                                                                                         |
| `moves`       | lista               | Passos como objetos: `steps`, uma lista de deslocamentos `[file, rank]` vistos a partir do lado da própria peça; `slides`, para continuar até algo bloquear; `captures`, `both` (o predefinido), `never`, `only` ou `hop`, que salta uma peça do outro lado para a casa vazia atrás dela e captura-a; e `firstRange`, quantos passos pode dar na primeira jogada |
| `royal`       | verdadeiro ou falso | `true`: o lado perde quando esta peça leva xeque-mate, e nenhuma jogada a pode deixar atacada. `false`: a peça não é real, e o xeque-mate não termina o jogo por ela. Sem peça real, perde o lado que fica sem jogadas                                                                                                                                           |
| `enPassant`   | verdadeiro ou falso | `true`: pode capturar uma peça que acabou de avançar duas casas para lá dela. `false`: essa captura não existe                                                                                                                                                                                                                                                   |
| `castles`     | texto               | Uma peça parceira: esta peça move-se duas casas na direção de uma parceira que ainda não se moveu, a qual salta por cima dela                                                                                                                                                                                                                                    |
| `promotes`    | lista               | Em que se pode transformar na última fila. Usa-se a primeira, a não ser que a jogada indique outra                                                                                                                                                                                                                                                               |

| Regra            | O que faz                                                                                                                                                                                                                                                                                                                    |
| ---------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mustCapture`    | Um lado que pode capturar tem de capturar                                                                                                                                                                                                                                                                                    |
| `chainCaptures`  | Depois de um salto que captura, a mesma peça continua a capturar enquanto puder                                                                                                                                                                                                                                              |
| `quietDraw`      | Quantas jogadas seguidas, contando os dois lados, podem passar sem uma captura nem uma jogada de uma peça que possa ser promovida antes de o jogo empatar. 0 nunca empata                                                                                                                                                    |
| `respectsClaims` | `true`: um jogador precisa da permissão da reivindicação na casa (o bloco da casa para um clique na casa ou numa peça, a casa de partida para `game board move`) para escolher, mover ou ocupar um lugar; um jogador recusado recebe uma linha de chat. `false` (o valor por defeito): as reivindicações não são verificadas |
| `fakePlayers`    | `false`: um jogador falso, como uma máquina ou um deployer, é recusado em cada clique e jogada. `true` (o padrão): joga como qualquer outro                                                                                                                                                                                  |
| `reach`          | Quantos blocos de distância da posição inicial do tabuleiro pode estar um jogador, na dimensão do tabuleiro, para clicar numa peça ou casa ou usar `game board move`. 0 (o padrão) não define limite                                                                                                                         |
| `repeatDraw`     | O jogo empata quando a mesma posição, com o mesmo lado a jogar, surge este número de vezes; 3 é a tripla repetição do xadrez. Só contam as posições desde a última captura ou jogada de uma peça que possa ser promovida. 0 nunca empata                                                                                     |

Um lado pertence ao primeiro jogador que clicar com o botão direito numa das suas peças, ou à equipa do scoreboard desse jogador, se estiver numa, de modo que qualquer membro a possa depois jogar. Um lado que ninguém ocupa é jogado pelo computador assim que o outro lado é ocupado, ou de imediato quando `game board ai` define um nível para ele; o computador pensa fora da thread do servidor, e a sua jogada é feita nela. Clica com o botão direito numa peça para ver para onde pode ir e, depois, clica com o botão direito numa casa ou numa peça do outro lado para a mover para lá. `game board move` faz o mesmo por nomes de casas, como `e2 e4`, com um nome de peça no fim para uma promoção. Quando uma jogada promove e `promotes` indica mais do que uma peça, o jogador escolhe uma entre opções clicáveis no chat; joga-se a primeira se não houver escolha em 10 segundos ou se o jogador clicar no tabuleiro. O computador escolhe a que considera melhor. Uma peça que captura golpeia primeiro a capturada, com um movimento de braço, um clarão de dano e um som de pancada, mas sem dano, e a peça capturada vai depois para a sua fila ao lado do tabuleiro.

`game board resign` desiste do jogo. `game board draw` propõe um empate, que o outro lado aceita com o mesmo comando; o computador recusa quando está melhor. `game board takeback` pede para anular a última jogada de quem pede, e o outro lado concorda com o mesmo comando; contra o computador, anula-se de imediato.

Um tabuleiro é guardado nos dados guardados do mundo como a sua lista de jogadas. Quando o mundo carrega ou o pacote é recarregado, a posição é refeita a partir dessa lista, as peças são repostas de acordo com ela e qualquer peça mais antiga do tabuleiro é removida.

No fim, `result` paga ao detentor de cada lado no seu objetivo, como linha de jogador ou de equipa. O resultado vai para os jogadores perto do tabuleiro e para os que ocupam um lado, como a carta `rdpl:board_result` quando um ficheiro de cartas define esse id, e como linha de chat caso contrário. O texto está nos ficheiros de idioma do mod como `rdpl.game.board.<key>`.

---

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](07-generating-the-world.md) · [Seguinte →](09-control-1.md)
