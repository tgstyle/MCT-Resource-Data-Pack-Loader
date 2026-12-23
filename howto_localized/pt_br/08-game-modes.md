[Índice](../../HOWTO.md#português-brasil) · [← Anterior](07-generating-the-world.md) · [Próximo →](09-control-1.md)

# Modos de jogo

## Introdução do mundo

*modos de jogo*

`<namespace>/worldintro/*.json`

O nome do arquivo é você quem escolhe, apenas a pasta é lida. Toda introdução que um pacote distribui é executada, na ordem dos pacotes.

Mostra uma sequência de páginas quando um jogador entra no mundo, antes de assumir o controle. Texto rolando sobre uma imagem, uma carta de título, uma apresentação de slides, ou os três em sequência.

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

| Chave      | Obrigatória | Valor                                         | Padrão  | O que faz                                                                                                                                                                           |
| ---------- | ----------- | --------------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pages`    | sim         | lista de páginas                              | nenhum  | Exibidas em ordem. Um arquivo sem páginas é recusado com um erro                                                                                                                    |
| `once`     | não         | booleano                                      | `false` | `true`: executar uma vez por jogador por mundo, em vez de a cada entrada. `false`: executar a cada entrada                                                                          |
| `music`    | não         | nome de evento de som                         | nenhum  | Uma faixa para a sequência inteira, iniciada com a primeira página                                                                                                                  |
| `when`     | não         | condições de carta, como em [When](#quando)   | nenhum  | Só veem o arquivo os jogadores para quem ele vale. Um jogador para quem ele não vale nunca vê suas páginas ou músicas, e não fica marcado como tendo visto a introdução `once` dele |
| `requires` | não         | lista de ids de mods ou namespaces de pacotes | nenhum  | A introdução é ignorada, a menos que todos estejam presentes                                                                                                                        |

Um arquivo com `when` aparece apenas para os jogadores para quem suas condições valem. Este é para jogadores com a tag de estágio `newcomer`:

```json
{
  "pages": [{ "text": "mypack:texts/welcome.txt" }],
  "when": { "tag": ["newcomer"] }
}
```

### Páginas

*introdução do mundo*

Cada entrada em `pages`:

| Chave         | Obrigatória | Valor                          | Padrão                      | O que faz                                                                                                                                                                                                              |
| ------------- | ----------- | ------------------------------ | --------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mode`        | não         | `scroll` ou `static`           | `scroll`                    | Texto que se move, ou texto que fica parado até o jogador avançar                                                                                                                                                      |
| `text`        | não         | caminho para um arquivo `.txt` | nenhum                      | As palavras. Omita para uma página que seja só imagens                                                                                                                                                                 |
| `background`  | não         | caminho de textura             | o fundo de terra em mosaico | Um fundo                                                                                                                                                                                                               |
| `backgrounds` | não         | lista de caminhos de textura   | nenhum                      | Vários, em ciclo. Soma-se a `background` se você der os dois                                                                                                                                                           |
| `interval`    | não         | segundos                       | `5.0`                       | Por quanto tempo cada fundo é mantido, quando há mais de um                                                                                                                                                            |
| `time`        | não         | segundos                       | calculado a partir do texto | Quanto tempo uma página rolante leva, do início ao fim. Em uma página parada, ou na última página de qualquer tipo, é quanto tempo até a página avançar sozinha, e sem ele elas esperam o botão                        |
| `direction`   | não         | `up` ou `down`                 | `up`                        | Em que sentido o texto rolante se move                                                                                                                                                                                 |
| `textScale`   | não         | número                         | `1.0`                       | Multiplica o tamanho da fonte. Uma página `static` quebra seu texto na largura da tela, menos uma margem de cada lado, e quando ainda passaria por baixo dos botões o texto é desenhado menor, até a metade, até caber |
| `settle`      | não         | booleano                       | `false`                     | `true`: terminar com a última linha centralizada. `false`: a última linha sai totalmente da tela                                                                                                                       |

### Texto e tempo

*introdução do mundo*

Os arquivos de texto ficam em `<namespace>/texts/*.txt`. É texto simples, um parágrafo por linha, e as linhas em branco permanecem como linhas em branco. Um arquivo `.md` é lido da mesma forma, e os dois tipos aceitam a formatação abaixo. `PLAYERNAME` é trocado pelo nome do jogador, a mesma substituição que o poema final do vanilla usa.

`time` define quanto tempo a página dura, de modo que a mesma página leva o mesmo tempo tenha ela uma linha ou vinte. Ajuste a velocidade de leitura pela quantidade de conteúdo na página. Se você omitir `time`, a página corre na mesma velocidade dos créditos do vanilla, em que mais texto simplesmente leva mais tempo.

### Formatação de texto

*introdução do mundo*

Os textos de introdução aceitam Markdown. Um arquivo sem marcações aparece exatamente como texto simples.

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

| Marca           | Escrita como                                              | Aparece como                                                                                                                                                                                                                                                                                   |
| --------------- | --------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Título          | `# `, `## `, `### ` no início de uma linha                | Negrito e maior: duas vezes, uma vez e meia e uma vez e um quarto o tamanho do texto, alinhado como o texto do corpo                                                                                                                                                                           |
| Negrito         | `**text**`                                                | O estilo negrito da fonte                                                                                                                                                                                                                                                                      |
| Itálico         | `*text*`                                                  | O estilo itálico da fonte                                                                                                                                                                                                                                                                      |
| Negrito itálico | `***text***`                                              | O estilo negrito, inclinado                                                                                                                                                                                                                                                                    |
| Tachado         | `~~text~~`                                                | Riscado                                                                                                                                                                                                                                                                                        |
| Código          | `` `text` ``                                              | Tingido de ciano                                                                                                                                                                                                                                                                               |
| Link            | `[text](url)`                                             | Apenas o texto, sublinhado; não é clicável                                                                                                                                                                                                                                                     |
| Rúnico          | `{runic}text{/runic}`                                     | O texto na cifra de runas, `resourcedatapackloader:rdpl_runic`, enquanto o resto da linha mantém a sua fonte; negrito e itálico dentro dele usam os estilos negrito e itálico da cifra. Funciona em títulos, itens de lista e citações, e um `{runic}` sem fechamento aparece como foi escrito |
| Marcador        | `- ` ou `* ` no início de uma linha                       | Um marcador, com as linhas quebradas recuadas sob o texto; dois espaços antes da marca o aninham em um nível                                                                                                                                                                                   |
| Numerado        | `1. ` no início de uma linha                              | O número como escrito, recuado da mesma forma                                                                                                                                                                                                                                                  |
| Citação         | `> ` no início de uma linha                               | Recuada e esmaecida                                                                                                                                                                                                                                                                            |
| Linha           | `---` em uma linha própria                                | Uma linha horizontal ao longo da largura do texto                                                                                                                                                                                                                                              |
| Imagem          | `![alt](namespace:textures/....png)` em uma linha própria | A imagem, reduzida à largura do texto e mantendo a proporção; o texto alternativo aparece se ela não puder ser lida                                                                                                                                                                            |
| Escape          | `\` antes de uma marca, p. ex. `\*`                       | A marca como um caractere comum                                                                                                                                                                                                                                                                |

Tabelas e blocos de código delimitados (entre linhas ```) são desenhados como texto simples, marcas incluídas. O tempo calculado de uma página com rolagem e o ajuste de tamanho de uma página fixa consideram ambos a altura já diagramada, imagens incluídas. Títulos e linhas de cartas, mensagens de Says e as notas de boas-vindas e de espera aceitam as marcas em linha, do negrito ao rúnico, uma linha cada.

### Como se joga

*introdução do mundo*

Uma página com rolagem passa para a próxima quando o seu tempo acaba. A última página nunca avança sozinha, ela espera. Na parte inferior ficam **Próxima página** e **Pular tudo**, ou um único **Continuar para o mundo** na última página. Esc faz o mesmo que Pular tudo. Páginas estáticas centralizam todas as linhas. Páginas com rolagem mantêm uma coluna fixa, como os créditos fazem.

No modo um jogador, o mundo fica pausado atrás da introdução, de modo que nada se aproxima do jogador enquanto ele lê. A única exceção é o terreno que ainda está sendo criado quando a introdução abre: nesse caso a criação continua atrás das páginas, e o jogador fica retido como espectador até continuar para o mundo, mesmo que a execução termine antes. Em um servidor o mundo continua rodando, e um cliente vanilla nunca vê a introdução e entra normalmente. A saudação de boas-vindas espera até que as páginas sejam fechadas, para não se perder atrás delas.

`once` é lembrado nos dados salvos do jogador e sobrevive à morte. `/rdplserver intro` o limpa para quem executa o comando, de modo que a introdução toca de novo na próxima vez que a pessoa entrar. Ela não é reexibida na hora, o que impede que seja um caminho de volta à sequência de entrada no meio de uma partida.

Os fundos são esticados para preencher a janela, então uma imagem 16:9 combina com uma janela 16:9 e uma quadrada fica achatada. Recorte a imagem no formato certo em vez de confiar no ajuste. `music` aceita qualquer evento de som registrado, do vanilla ou um que o seu próprio pacote adicione por meio de `sounds`. Ele não se repete, então uma faixa curta termina e deixa silêncio atrás de si.

Se mais de um pacote incluir uma introdução, as páginas deles correm em sequência na ordem dos pacotes, em vez de uma única vencer. Restrinja-as com `requires` se quiser apenas uma.

## Equipes

*modos de jogo*

`<namespace>/teams/*.json`

O nome do arquivo é você quem escolhe, apenas a pasta é lida, e vários arquivos se acumulam. Cada arquivo é um lado.

Um lado é uma equipe real no placar do próprio jogo, então `/scoreboard teams list` a enxerga, ela mantém seus membros após salvar e recarregar, e um cliente sem este mod mostra as cores e as plaquetas de nome como em qualquer equipe vanilla. A filiação é por nome, então qualquer coisa que tenha um nome ou um UUID pode estar em um lado: um jogador, um zumbi, um aldeão, um suporte de armadura.

Um lado só entra em campo onde um pacote pede um: sem nenhuma pasta `teams` em lugar algum, o mod não adiciona equipe, não escuta nada e não oferece o comando. Um operador de servidor que edita um arquivo pode executar `/rdpl reload` para pôr a mudança em campo no mundo em execução sem reiniciar.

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

*equipes*

| Configuração  | Tipo     | Padrão            | O que faz                                                                                                                                                                                                                             |
| ------------- | -------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | texto    | o nome do arquivo | O nome da equipe no placar, de 1 a 16 caracteres. É o que `/scoreboard` e os outros arquivos usam                                                                                                                                     |
| `displayName` | texto    | o nome            | O que os jogadores veem no lugar do nome                                                                                                                                                                                              |
| `color`       | texto    | `white`           | Uma das dezesseis cores de texto. Ela tinge a plaqueta de nome e é por ela que os espaços da barra lateral por equipe se guiam                                                                                                        |
| `prefix`      | texto    | vazio             | Colocado antes do nome de um membro, depois da cor                                                                                                                                                                                    |
| `suffix`      | texto    | vazio             | Colocado depois do nome de um membro                                                                                                                                                                                                  |
| `scoreboard`  | booleano | `true`            | `true`: o lado existe como equipe no placar do jogo. `false`: não coloca equipe alguma em campo: seus mobs levam a cor do lado no nome, nada os impede de lutar entre si, e nenhum ponto cai nela, já que a pontuação vai pela equipe |

### Combate e visibilidade

*equipes*

| Configuração            | Tipo     | Padrão         | O que faz                                                                                                                                           |
| ----------------------- | -------- | -------------- | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `friendlyFire`          | booleano | `false`        | `true`: os membros podem se machucar. `false`: não podem. Também é o padrão de `mobFriendlyFire`                                                    |
| `mobFriendlyFire`       | booleano | `friendlyFire` | `true`: os mobs de um lado podem ferir o próprio lado com explosões e TNT arremessado, o que o jogo sozinho nunca impede. `false`: o lado é poupado |
| `seeFriendlyInvisibles` | booleano | `true`         | `true`: os membros se enxergam enquanto invisíveis. `false`: não se enxergam                                                                        |
| `nameTags`              | texto    | `always`       | `always`, `never`, `hideForOtherTeams` ou `hideForOwnTeam`                                                                                          |
| `deathMessages`         | texto    | `always`       | As mesmas quatro palavras, para quem é avisado quando um membro morre                                                                               |
| `collision`             | texto    | `always`       | `always`, `never`, `pushOtherTeams` ou `pushOwnTeam`                                                                                                |

### Quem entra

*equipes*

| Configuração    | Tipo     | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| --------------- | -------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `entities`      | lista    | vazio   | IDs de entidades cujos spawns todos entram neste lado, como `minecraft:zombie` ou uma das suas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `players`       | lista    | vazio   | Nomes de jogadores que entram neste lado ao fazer login                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `spawnBox`      | lista    | nenhum  | Seis números inteiros, x y z até x y z. Tudo que nascer lá dentro entra, e os cantos podem ser dados em qualquer ordem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `joinable`      | booleano | `true`  | `true`: um jogador pode entrar com `/rdpl team join`. `false`: nenhum jogador pode, o que serve a um lado só de mobs                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `balance`       | booleano | `false` | `true`: `/rdpl team join` sem nome pode colocar um jogador aqui. Entre os lados que o permitem, é escolhido o que tem menos jogadores. `false`: nunca coloca um jogador aqui                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `picks`         | número   | `0`     | Quantos membros este lado sorteia. A cada rodada aberta, o lado deixa o último sorteado voltar para onde estava e sorteia de novo entre tudo que `picksFrom` nomeia; entre os sorteios, um login ou um spawn desse conjunto preenche de imediato uma vaga vazia. Um jogador entre todos, em um lado só dele, é para isso que serve                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `picksFrom`     | lista    | vazio   | De onde o sorteio é feito: `players` para todos os que estão online, e IDs de entidades para todo mob vivo desse tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `standIn`       | objeto   | nenhum  | Um mob que ocupa o lado enquanto nenhum jogador está nele: `{ "entity": "mypack:herobrine", "at": "23,31,0" }` mantém vivo um exemplar dessa entidade naquele ponto, invocando-o quando falta, e o remove no instante em que um jogador entra no lado, de modo que a partida é jogada contra a IA até que um jogador assuma o papel. Verificado a cada cinco segundos; o ponto precisa estar em terreno carregado. Em um jogo com lobby (`opens.by: leader`), um substituto só é invocado enquanto o lobby espera e quando a rodada abre, então um que cai permanece ausente pelo resto da rodada e do seu fim, até que todos voltem ao lobby; sem lobby, um substituto caído não é reposto enquanto roda uma rodada que termina em `ends.lastStanding`. `at` é `x,y,z` no overworld, ou `dim:x,y,z` para outra dimensão, como `-1:0,64,0` |
| `adoptsOutside` | boolean  | `false` | `true`: um membro colocado deste lado fora do RDPL, por `/scoreboard teams join` ou por uma função, é notado em menos de um segundo e tratado como se tivesse entrado pelo RDPL: recebe o `gives` do lado, ocupa o lugar dele para um líder `first` e é avisado se liderar. Membros que já estavam deste lado quando o mundo carrega não recebem nada de novo. `false`: só uma entrada pelo RDPL faz isso                                                                                                                                                                                                                                                                                                                                                                                                                                  |

Há três formas de entrar, e um lado pode usar todas. `entities` nomeia IDs de entidades, e qualquer coisa desse tipo entra ao nascer, que é como um pacote dá lados aos mobs sem mexer neles. `spawnBox` reivindica um canto do mundo, e tudo que nascer lá dentro entra, o que serve a uma arena em que os dois lados usam o mesmo mob. `players` nomeia jogadores diretamente. Além disso, um jogador pode entrar com `/rdpl team join <name>`, a menos que o lado defina `joinable` como false, e sair com `/rdpl team leave`.

### Kit inicial e spawn

*equipes*

| Configuração | Tipo  | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                                             |
| ------------ | ----- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `gives`      | lista | vazio  | Itens colocados no inventário de um jogador ao entrar no lado, cada um um nome de item ou um objeto com `item`, `count` e `unbreakable`, este último para um item que nunca se desgasta. Vão para qualquer espaço livre e são largados aos pés do jogador quando não há nenhum. Entregues de novo após uma redefinição que limpa inventários (`resetClearsInventory`) |
| `spawn`      | texto | nenhum | `x,y,z`, ou `dim:x,y,z` para outra dimensão, como `-1:0,64,0` (um `x,y,z` simples é o overworld), onde os jogadores do lado são postos quando uma rodada abre, para que cada lado comece no seu próprio terreno; sem isso, eles ficam onde a redefinição ou o lobby os deixou                                                                                         |

### O líder

*equipes*

`leadRuns` também aceita a forma de objeto. Seu `runs` nomeia a função, e `scriptFile` ou `script`, `args` e `include` ficam ao lado dele no mesmo objeto. A função roda primeiro, depois o script. Os membros de script estão descritos em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

```json
{
  "leadRuns": {
    "runs": "mypack:lead_chosen",
    "scriptFile": "scripts/lead_chosen.js",
    "args": { "side": "red" }
  }
}
```

| Configuração | Tipo  | Padrão                             | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------ | ----- | ---------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `lead`       | texto | `none`                             | Como o líder do lado é escolhido: `none`, `first` para quem entrou no lado há mais tempo entre os que estão online, de modo que passa pela ordem de entrada enquanto um está ausente e volta com ele; eles são avisados ao chegar, depois da introdução e de qualquer espera, e de novo quando passa para eles, `topScore` para quem está mais alto no objetivo que `leadOn` nomeia, `appointed` para o jogador que `leadIs` nomeia, `vote` para quem os membros votarem, ou `claim` para quem o reivindicar primeiro. Um líder é um rótulo e uma cor e nada mais: não concede poder algum, então um líder que sai não quebra nada |
| `leadOn`     | texto | vazio                              | Com `topScore`, o objetivo pelo qual os membros são classificados. É recalculado a cada vez que é lido, então acompanha a pontuação                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `leadIs`     | texto | vazio                              | Com `appointed`, o jogador que lidera                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `leadSays`   | texto | `You are the current round leader` | Dito a um jogador quando a liderança chega a ele: ao chegar a um lado que ele lidera, ao reivindicá-la, ou quando uma liderança `first` passa para ele, caso em que informa quem saiu. `{side}` é o nome de exibição do lado; vazio não diz nada                                                                                                                                                                                                                                                                                                                                                                                   |
| `leadRuns`   | texto | vazio                              | Uma função, `namespace:path`, executada uma vez a cada vez que a liderança passa a um jogador: a primeira liderança e cada repasse depois dela. Roda como o líder, na posição dele, com a permissão que uma função recompensada por um avanço tem, de modo que `@s` é o líder. Verificada a cada segundo; para um líder que está offline, roda quando ele estiver online de novo. Uma reinicialização decide a liderança do zero                                                                                                                                                                                                   |

### Ficar caído

*equipes*

| Configuração    | Tipo                    | Padrão                                                                          | O que faz                                                                                                                                                                                                                                                                                                                                                  |
| --------------- | ----------------------- | ------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seconds`       | número                  | `0`                                                                             | Quanto tempo, em segundos, um jogador deste lado fica caído antes de sangrar até a morte. `0`, ou a ausência do objeto `down`, desliga o recurso: os jogadores do lado morrem como de costume e nada é escutado. Sangrar até a morte é uma morte de verdade, então pontuação, eliminação e itens caídos acontecem nesse momento e não quando o jogador cai |
| `reviveSeconds` | número                  | `5`                                                                             | Por quanto tempo um colega que não esteja caído precisa ficar a até 2 blocos do jogador caído, agachado, para reanimá-lo. O progresso recomeça se ele parar de se agachar ou se afastar                                                                                                                                                                    |
| `says`          | texto                   | `You are down and bleed out in {seconds} seconds unless a teammate revives you` | Dito ao jogador quando ele cai. `{seconds}` é o tempo até sangrar até a morte. Vazio não diz nada                                                                                                                                                                                                                                                          |
| `bleedOutAs`    | `outOfWorld` or `cause` | `outOfWorld`                                                                    | Como um jogador morre quando o tempo acaba. `outOfWorld` é o sangramento comum. `cause` mata com o dano que o derrubou, então a mensagem de morte, os drops e qualquer script `player_death` veem o assassino e o tipo de dano originais. A causa só fica guardada na memória                                                                              |
| `revivedSays`   | texto                   | `You were revived`                                                              | Dito ao jogador quando um colega o reanima. Vazio não diz nada                                                                                                                                                                                                                                                                                             |

Um membro de um lado com `down` cai em vez de morrer: fica com 1 ponto de vida, não consegue se mover nem pular (ele é tirado de qualquer montaria e devolvido ao lugar onde caiu se se mover, e a Lentidão no máximo mostra isso), brilha, não sofre dano algum além do vazio, de `/kill` e da sangria, e não consegue atacar, usar itens nem clicar em blocos ou entidades. O vazio e `/kill` matam na hora um jogador que não está caído, e a sangria conta como uma morte causada pelo inimigo que o derrubou. Um jogador reanimado volta com metade da vida máxima. Jogadores sem lado morrem como de costume e os mobs não são afetados. O estado fica só na memória: um jogador que sai do jogo caído morre, e um servidor que para enquanto alguém está caído o traz de volta com 1 ponto de vida e sem os efeitos. As mensagens aparecem como os cartões `rdpl:downed` e `rdpl:revived`

Quando uma rodada termina ou é reiniciada, todos os caídos são liberados na hora: os efeitos somem e eles voltam com a vida cheia.

### Blocos próprios

*equipes*

Um bloco colocado por um jogador pode pertencer ao lado do jogador ou ao próprio jogador. Blocos próprios são a base sobre a qual reivindicações e invasões são construídas; por si sós, não mudam nada que o jogador veja. As chaves vão em `settings` de um modelo de mundo, e `control.ownership` na configuração decide se elas são lidas ([A camada de controle](09-control-1.md#a-camada-de-controle)).

```json
{
  "settings": {
    "blocks": ["minecraft:chest", "mypack:*"],
    "who": "teamOrPlayer",
    "onDissolve": "release"
  }
}
```

| Configuração       | Tipo   | Padrão       | O que faz                                                                                                                                                                                                                       |
| ------------------ | ------ | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`           | lista  | vazio        | Blocos que pertencem a quem os coloca: `modid:name`, `modid:*` para todo bloco de um mod, ou `*` para todo bloco. Comparados pelo nome, nunca pelo meta. Vazio não possui nada, e a função não faz trabalho algum               |
| `who`              | texto  | `team`       | `team` só torna um bloco próprio quando quem o colocou está em um lado, e o entrega ao lado; `teamOrPlayer` dá o bloco a quem o colocou, se não estiver em lado algum; `player` sempre o entrega a quem o colocou               |
| `onJoinTeam`       | texto  | `keep`       | Os blocos próprios de um jogador quando ele entra em um lado: `keep` os deixa com o jogador, `move` os entrega ao lado                                                                                                          |
| `onDissolve`       | texto  | `keep`       | Os blocos de um lado quando ele é removido do placar: `keep` os deixa com o lado extinto, então não pertencem a ninguém; `release` tira a propriedade; `remove` tira os blocos do mundo                                         |
| `removeAs`         | texto  | `drop`       | Com `remove`: `drop` quebra os blocos com os seus drops, `vanish` os transforma em ar                                                                                                                                           |
| `dissolvePerTick`  | número | `64`         | Blocos próprios liberados ou removidos a cada tick, todos os chunks juntos, incluindo a varredura (1 a 100000)                                                                                                                  |
| `checkTicks`       | número | `20`         | De quantos em quantos ticks o placar é verificado em busca de lados removidos (1 a 1200)                                                                                                                                        |
| `teamSource`       | texto  | `scoreboard` | De onde vem cada lado: `scoreboard` usa as equipes do placar; `ftb` usa a equipe FTBLib do jogador. `ftb` precisa do FTBLib; sem ele, o placar é usado e uma linha é registrada no início do servidor                           |
| `onFtbTeamDeleted` | texto  | `follow`     | Lido só com `teamSource` `ftb`: o que acontece com os blocos de uma party FTB excluída. `follow` faz o que `onDissolve` faz; `keep`, `release` e `remove` aceitam os mesmos valores de `onDissolve`, apenas para as parties FTB |

Um bloco continua próprio apenas enquanto o mesmo bloco estiver ali. Um bloco que é quebrado, explodido, substituído, empurrado por um pistão ou alterado por um comando perde o dono. Quando um lado deixa de existir, os seus blocos são liberados ou removidos um chunk por vez, conforme os chunks são carregados; por isso, blocos em chunks que ninguém visita esperam até serem carregados. `/rdplserver ownership sweep` percorre todos os chunks salvos e termina o trabalho.

### Chunks reivindicados

*equipes*

Uma equipe ou um jogador pode reivindicar chunks de terreno. Um chunk reivindicado permanece com o seu dono até ser liberado, e as proteções abaixo decidem o que os outros podem fazer nele. Com `methods` vazio, nada pode ser reivindicado e nada disso funciona. As chaves ficam em `settings` de um template de mundo, e `control.claims` na configuração decide se elas são lidas ([A camada de controle](09-control-1.md#a-camada-de-controle)). Uma reivindicação protege todos os blocos dentro dela, próprios ou não; os blocos próprios são rastreados à parte.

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

| Configuração             | Tipo     | Padrão        | O que faz                                                                                                                                                                                                                                                                                                                                             |
| ------------------------ | -------- | ------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `methods`                | lista    | vazio         | Como uma reivindicação pode ser feita: `command` para as formas de `/rdplserver claim`, `item` para o item de reivindicação, `block` para o bloco de reivindicação. Qualquer combinação. Vazio significa que nada pode ser reivindicado                                                                                                               |
| `claimWho`               | texto    | `team`        | De quem é a reivindicação. `team` a entrega à equipe de quem reivindica e exige uma equipe; `teamOrPlayer` dá a reivindicação a quem reivindica sem equipe, para si mesmo; `player` sempre a entrega a quem reivindica                                                                                                                                |
| `commandRadius`          | número   | `3`           | O máximo de chunks, em cada direção, que `/rdplserver claim <radius>` pode pegar (0 a 64)                                                                                                                                                                                                                                                             |
| `commandLevel`           | número   | `0`           | O nível de permissão que os comandos claim, unclaim e claims exigem. 0 é para todos (0 a 4)                                                                                                                                                                                                                                                           |
| `opLevel`                | número   | `2`           | O nível de permissão que pode agir sobre reivindicações de outro dono, e ignora os limites abaixo em `claim for` (0 a 4)                                                                                                                                                                                                                              |
| `item`                   | texto    | vazio         | O item de reivindicação, como `modid:name`. Vazio significa nenhum item de reivindicação                                                                                                                                                                                                                                                              |
| `itemConsume`            | booleano | `false`       | `true`: cada chunk reivindicado consome um item de reivindicação, e liberar um chunk não devolve nenhum. `false`: reivindicar não custa nada                                                                                                                                                                                                          |
| `block`                  | texto    | vazio         | O bloco de reivindicação, como `modid:name`. Vazio significa nenhum bloco de reivindicação                                                                                                                                                                                                                                                            |
| `blockRadius`            | número   | `0`           | Quantos chunks, em cada direção, um bloco de reivindicação colocado ocupa. 0 é só o seu próprio chunk (0 a 64)                                                                                                                                                                                                                                        |
| `blockOverlap`           | texto    | `refuse`      | O que um bloco de reivindicação faz quando o seu quadrado encontra um chunk de outro dono. `refuse` cancela a colocação; `skip` pega só os chunks livres                                                                                                                                                                                              |
| `claimCheckTicks`        | número   | `100`         | De quantos em quantos ticks os blocos de reivindicação carregados são verificados quanto a terem sido quebrados ou movidos (1 a 1200)                                                                                                                                                                                                                 |
| `limitMode`              | texto    | `flat`        | `flat` dá a todos `limit`; `perMember` dá `limitPerMember` por membro da equipe; `score` lê o objetivo do placar `limitScore`                                                                                                                                                                                                                         |
| `limit`                  | número   | `16`          | O máximo de chunks que cada reivindicante pode ter no modo `flat`. 0 significa nenhuma reivindicação para esse dono                                                                                                                                                                                                                                   |
| `limitPerMember`         | número   | `4`           | Os chunks que cada membro da equipe soma no modo `perMember`. Um jogador é um membro                                                                                                                                                                                                                                                                  |
| `limitScore`             | texto    | vazio         | O objetivo que guarda o limite de cada reivindicante no modo `score`. O limite de uma equipe é a soma das pontuações dos seus membros                                                                                                                                                                                                                 |
| `mustTouch`              | booleano | `false`       | `true`: um novo chunk precisa encostar na borda de um chunk que o dono já tem, exceto a primeira reivindicação do dono. `false`: um novo chunk não precisa encostar nas terras do dono                                                                                                                                                                |
| `minDistance`            | número   | `0`           | O mínimo de chunks que uma nova reivindicação mantém entre ela e a reivindicação de outro dono. 0 permite encostar                                                                                                                                                                                                                                    |
| `spawnRadius`            | número   | `0`           | Nenhuma reivindicação dentro deste número de chunks do ponto de spawn da dimensão (0 a 64)                                                                                                                                                                                                                                                            |
| `dimensions`             | lista    | vazio         | Dimensões em que as reivindicações funcionam, pelo id ou pelo `namespace:name` de um arquivo de dimensão do pacote. Vazio significa todas as dimensões                                                                                                                                                                                                |
| `dimensionsAreBlacklist` | booleano | `false`       | `true`: as reivindicações não funcionam em `dimensions`. `false`: funcionam somente nelas                                                                                                                                                                                                                                                             |
| `orphanAccess`           | texto    | `locked`      | Terreno cujo dono não existe mais. `locked` mantém todos fora, exceto operadores; `open` deixa todos entrarem e ignora as proteções ali, enquanto o chunk continua ocupado                                                                                                                                                                            |
| `fakePlayers`            | texto    | `deny`        | Se jogadores falsos, como máquinas, podem agir em reivindicações de outros. `deny` os impede; `allow` os permite; `owner` permite apenas o que carrega o UUID de um membro do dono da reivindicação (uma máquina colocada por um membro, como faz o FTB), e impede os demais. Um jogador falso é aquele sem conexão ou um `FakePlayer` do Forge       |
| `fakePlayerBlocks`       | texto    | `source`      | Quem é o dono de um bloco colocado por um jogador falso, quando as tags de propriedade marcam blocos: `source` segue a fonte da equipe, então um jogador falso com o UUID de um membro marca o bloco para um grupo do FTB, mas não para uma equipe do placar; `none` deixa todos esses blocos sem dono                                                |
| `ftbAllies`              | texto    | `none`        | Lido com `teamSource` `ftb`: `none` deixa entrar só os membros do dono; `ally` também inclui os aliados definidos pelo grupo do FTB (o padrão do FTB para editar e interagir é aliado). Aliados podem usar e construir, mas não liberar                                                                                                               |
| `ftbClaimsOnRdpl`        | texto    | `allow`       | Se o comando de reivindicar chunks do FTB Utilities pode reivindicar um chunk que uma reivindicação do RDPL mantém ou ainda está limpando: `allow` deixa a decisão com o FTB; `deny` cancela a reivindicação do FTB e diz ao jogador `Este chunk é mantido por uma reivindicação do RDPL`. As reivindicações de administrador do FTB não são barradas |
| `dissolveOnFtbLand`      | texto    | `purge`       | Com `claimOnDissolve` `remove`: `purge` limpa um chunk liberado mesmo que o FTB Utilities o tenha reivindicado depois; `skip` deixa de limpar um chunk que o FTB detém e não mexe nos blocos dele                                                                                                                                                     |
| `denyMessage`            | booleano | `true`        | `true`: um jogador barrado por uma reivindicação recebe um aviso, no máximo uma vez por segundo. `false`: não é avisado                                                                                                                                                                                                                               |
| `protectBreak`           | booleano | `false`       | `true`: outros não podem quebrar blocos, nem acertar molduras de item, quadros e suportes de armadura, em uma reivindicação. `false`: outros podem                                                                                                                                                                                                    |
| `protectPlace`           | booleano | `false`       | `true`: outros não podem colocar blocos, nem encher baldes, em uma reivindicação. `false`: outros podem                                                                                                                                                                                                                                               |
| `protectUse`             | booleano | `false`       | `true`: outros não podem usar os blocos que `useBlocks` indica, a menos que `useExceptions` permita, nem abrir o inventário de uma entidade em uma reivindicação. `false`: outros podem                                                                                                                                                               |
| `useBlocks`              | lista    | `*`           | Os blocos que `protectUse` impede os outros de usar, como `modid:name`, `modid:*`, ou `*` para todos os blocos                                                                                                                                                                                                                                        |
| `useExceptions`          | lista    | vazio         | Os blocos que `protectUse` permite aos outros usar mesmo assim, escritos como `useBlocks`                                                                                                                                                                                                                                                             |
| `protectExplosions`      | booleano | `false`       | `true`: explosões não destroem blocos em uma reivindicação. `false`: explosões destroem blocos em uma reivindicação                                                                                                                                                                                                                                   |
| `protectMobGriefing`     | booleano | `false`       | `true`: um mob parado em uma reivindicação não pode alterar os seus blocos, como um enderman pegando um ou um zumbi quebrando uma porta. `false`: pode                                                                                                                                                                                                |
| `protectFluids`          | booleano | `false`       | `true`: fluidos não entram em uma reivindicação vindos de terreno de outra pessoa. `false`: entram                                                                                                                                                                                                                                                    |
| `protectPistons`         | booleano | `false`       | `true`: pistões não podem empurrar blocos para dentro ou para fora de uma reivindicação, a partir de fora dela. `false`: podem                                                                                                                                                                                                                        |
| `protectFire`            | booleano | `false`       | `true`: o fogo não se espalha para dentro de uma reivindicação vindo de fora, nem queima os seus blocos. `false`: o fogo se espalha para dentro de uma reivindicação vindo de fora e pode queimar os seus blocos                                                                                                                                      |
| `mobGriefingAt`          | texto    | `mob`         | Onde `protectMobGriefing` olha. `mob`: no bloco em que o mob está. `block`: no bloco em que ele atua, como um mob que escava ou um invasor que quebra uma porta. `either`: nos dois. Trabalho em bigorna e itens recolhidos por mobs seguem a mesma regra                                                                                             |
| `mobGriefingOwners`      | boolean  | `false`       | `true`: um mob cuja equipe do placar é dona da reivindicação ainda pode alterar os seus blocos. `false`: os mobs do próprio dono são recusados como qualquer outro                                                                                                                                                                                    |
| `protectGrowth`          | boolean  | `false`       | `true`: uma árvore que cresce a partir de uma regra `tree_growth` pula todo bloco que cairia em uma reivindicação de outra pessoa, ou que uma regra `place` de zona recusa. `false`: árvores crescem em qualquer reivindicação                                                                                                                        |
| `protectMobSpawning`     | boolean  | `false`       | `true`: mobs hostis não nascem em uma reivindicação. Um spawner só é contido quando `gateSpawners` é `true`. `false`: eles nascem como antes                                                                                                                                                                                                          |
| `gateSpawners`           | boolean  | `false`       | `true`: spawners obedecem às condições de nascimento, às travas de nascimento e também a `protectMobSpawning`. `false`: um spawner os ignora                                                                                                                                                                                                          |
| `protectPvp`             | booleano | `false`       | `true`: jogadores não podem se machucar em uma reivindicação. Membros do dono não são isentos entre si. `false`: jogadores podem se machucar em uma reivindicação                                                                                                                                                                                     |
| `protectStorageMobs`     | boolean  | `false`       | `true`: outros não podem abrir o armazenamento de um mob em uma reivindicação clicando nele agachado, nem despejar um balde nele. Membros do dono e operadores passam. `false`: outros podem                                                                                                                                                          |
| `message`                | booleano | `false`       | `true`: um jogador que cruza a borda de uma reivindicação é avisado de quem é o terreno. `false`: nenhuma mensagem é mostrada                                                                                                                                                                                                                         |
| `messageWilderness`      | booleano | `false`       | `true`: um jogador que sai de uma reivindicação para terreno não reivindicado também é avisado disso. `false`: nenhuma mensagem é mostrada                                                                                                                                                                                                            |
| `claimOnDissolve`        | texto    | `keep`        | O que acontece com as reivindicações de um dono dissolvido. `keep` as deixa com o dono extinto; `release` as torna livres; `remove` tira o terreno de volta e desfaz o que foi construído nele                                                                                                                                                        |
| `restore`                | booleano | `false`       | `true`: com `remove`, um chunk é primeiro restaurado a partir da cópia original, onde a cópia cobre. `false`: não é restaurado a partir da cópia                                                                                                                                                                                                      |
| `regenerate`             | booleano | `false`       | `true`: com `remove`, um chunk que a restauração não cobre é regenerado a partir da semente do mundo. `false`: nenhum chunk é regenerado                                                                                                                                                                                                              |
| `restorePerTick`         | número   | `1`           | Quantas seções são restauradas ou regeneradas a cada tick, todos os chunks juntos (1 ou mais)                                                                                                                                                                                                                                                         |
| `movePlayers`            | booleano | `true`        | `true`: jogadores dentro de um chunk prestes a ser restaurado ou regenerado são tirados de lá antes. `false`: não são tirados de lá                                                                                                                                                                                                                   |
| `entities`               | texto    | `keep`        | O que acontece com as entidades em um chunk restaurado ou regenerado. `keep` as deixa; `remove` tira todas as entidades que não são jogadores                                                                                                                                                                                                         |
| `ftbPolicy`              | texto    | `independent` | Como as reivindicações ficam ao lado das reivindicações do FTB Utilities: `independent` as ignora; `yield` deixa os chunks do FTB com o FTB; `exclusive` recusa reivindicações do RDPL enquanto houver reivindicações do FTB ativas                                                                                                                   |

**Reivindicar.** `command` lista as formas de `/rdplserver claim`, e só quando ele está em `methods`. `item` reivindica o chunk em que é usado, ou o chunk em que o jogador está quando usado no ar, e agachar-se com ele libera. `block` reivindica o chunk de um bloco de reivindicação colocado, ou cada chunk de um quadrado de `blockRadius` ao redor dele, e quebrar o bloco libera exatamente os chunks que ele criou. Qualquer membro de uma equipe pode reivindicar e liberar por ela, já que equipes do placar não têm líder.

**Limites.** Uma nova reivindicação é verificada nesta ordem, e a primeira verificação que falha dá a sua única mensagem: dimensão, raio de spawn, ocupado por outro dono, um chunk ainda sendo limpo, o limite, `mustTouch`, `minDistance`. Operadores que reivindicam com `claim for` pulam o limite, `mustTouch`, `minDistance` e `spawnRadius`. Um limite de 0 significa nenhuma reivindicação para esse dono.

**Proteção.** Um membro do dono da reivindicação passa, assim como um operador no nível `opLevel` ou acima. Cada chave `protect*` é um manipulador próprio do evento do jogo, em prioridade normal, então uma negação do FTB Utilities vem primeiro e só uma mensagem aparece. `protectPlace` também cobre as formas de entidade de colocar e de usar balde; `protectStorageMobs` é um manipulador próprio e não depende de nenhum dos outros; `protectUse` também cobre molduras de item, suportes de armadura e foguetes de pacote, e `protectBreak` também impede que outros acertem um foguete de pacote; `protectPlace` também impede que outros coloquem um item de foguete em uma plataforma de pouso. Funis, dispensadores e outras máquinas que movem itens sem um jogador não são barrados, nem um mod que altera blocos por uma chamada direta. Mobs de fora de uma reivindicação que invadem uma não são cobertos por `protectMobGriefing`.

**Mensagens de entrada e saída.** Com `message`, um jogador que cruza a borda de uma reivindicação para um dono diferente vê na barra de ação `Entering <owner>'s land` ou `Leaving <owner>'s land`, em verde para um membro, vermelho para os outros e amarelo para terreno sem dono. `messageWilderness` acrescenta `Wilderness` quando um jogador passa de uma reivindicação para terreno não reivindicado. Teletransportes e renascimentos contam como cruzamento na verificação seguinte.

**Dissolução.** Quando uma equipe é removida do placar, ou uma party FTB é excluída com `onFtbTeamDeleted`, `claimOnDissolve` decide as suas reivindicações. `keep` as deixa retidas sob o dono extinto, então `orphanAccess` decide quem pode entrar. `release` as desfaz de imediato, e os blocos próprios do terreno seguem `onDissolve`. `remove` as desfaz de imediato e depois trabalha chunk por chunk, em ordem: restauração, se `restore` estiver `true` e a cópia original cobrir o chunk; regeneração, se `regenerate` estiver `true`; caso contrário, só os blocos próprios são retirados, como diz `removeAs`. A restauração lê a cópia original guardada em `rdpl-pristine/<world>` ao lado do salvamento. A regeneração refaz a forma do terreno só a partir da semente, sem árvores, minérios ou estruturas, então um resultado fiel exige uma restauração em uma área pré-gerada. Restauração e regeneração substituem cada bloco do chunk, seja quem for que o colocou. O trabalho é feito aos poucos: um chunk entra na fila quando carrega, as seções de `restorePerTick` são feitas a cada tick, e um chunk com um jogador dentro espera, a menos que `movePlayers` leve o jogador ao lugar seguro mais próximo fora de todos os chunks pendentes. `entities` decide se os mobs, itens e veículos de um chunk restaurado permanecem.

**FTB Utilities.** `ftbPolicy` é lida à parte, e as reivindicações do RDPL e as do FTB Utilities são registros separados. `independent` (o padrão) ignora as reivindicações do FTB. `yield` recusa uma reivindicação sobre um chunk que o FTB detém e deixa a proteção ali com o FTB, então uma reivindicação feita antes de o FTB tomar o chunk deixa de proteger enquanto o FTB o mantiver. `exclusive` recusa toda reivindicação do RDPL, aponta o jogador para o comando de reivindicação do FTB, e desliga a proteção do RDPL enquanto houver reivindicações do FTB ativas. Sem reivindicações do FTB ativas, `yield` e `exclusive` agem como `independent`, e uma linha é registrada no início do servidor. Em modo `yield`, as mensagens de entrada e saída ignoram os terrenos que o FTB detém. Com `teamSource` `ftb`, os limites `perMember` e `score` contam os membros do grupo do FTB, e `claim for` e `claims` aceitam o ID ou o título de um grupo.

#### The One Probe e Hwyla

Com The One Probe ou Hwyla instalado, olhar para um bloco mostra a sua reivindicação e a sua dureza. Nada é definido em um pacote: cada linha aparece só quando o pacote usa o recurso por trás dela, e o texto vem do arquivo de idioma.

| Linha               | Mostrada quando                                             | O que diz                                                                                                |
| ------------------- | ----------------------------------------------------------- | -------------------------------------------------------------------------------------------------------- |
| `Claimed by <name>` | `methods` nas configurações da reivindicação não está vazio | A equipe ou jogador dono da reivindicação que cobre o bloco, como `claimWho` a nomeia                    |
| `Unclaimed`         | `methods` não está vazio                                    | Nenhuma reivindicação cobre o bloco, ou a reivindicação cede à FTB Utilities ali                         |
| `Hardness <number>` | uma definição de dureza está carregada                      | A dureza do bloco vezes o multiplicador de mineração da definição correspondente para o jogador que olha |
| `Unbreakable`       | uma definição de dureza está carregada                      | A dureza própria do bloco está abaixo de 0                                                               |

O The One Probe mostra todas as linhas para todos os blocos. O Hwyla lê a reivindicação do servidor, que só é consultado para blocos que têm entidade de bloco, então um bloco comum mostra a sua dureza, mas nenhuma linha de reivindicação.

### Regras de zona

*equipes*

`<namespace>/zones/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, uma zona por arquivo, e vários arquivos se acumulam. Uma zona é uma área fixa de uma dimensão em que os jogadores não podem quebrar, colocar, usar ou abrir certas coisas, nem voar. É uma regra estática e não precisa de reivindicação.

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

`enter` e `leave` aceitam a forma de objeto, com `runs` e os membros de script ao lado dele, e a função roda primeiro, depois o script. `when` aceita um membro `script` junto das suas chaves JSON: a zona se aplica enquanto o script devolver verdadeiro. Um script `when` que falha conta como falso, então a zona não se aplica, e o log diz qual é o script. Os membros de script estão descritos em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

```json
{
  "id": "gate_rules",
  "where": { "dimension": "minecraft:overworld", "box": [100, 0, 100, 140, 255, 140] },
  "when": { "scriptFile": "scripts/gate_open.js" },
  "enter": { "runs": "mypack:gate_enter", "scriptFile": "scripts/gate_enter.js", "args": { "gate": "north" } },
  "leave": { "scriptFile": "scripts/gate_leave.js", "include": ["scripts/common.js"] }
}
```

Um segundo arquivo de zona, que mantém ferramentas e dano fora de uma caixa para todos, exceto jogadores no modo criativo. Jogadores no modo criativo ainda podem arar e machucar animais ali:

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

| Chave             | Obrigatória | Valor          | Padrão             | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ----------------- | ----------- | -------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`              | não         | texto          | o nome do arquivo  | O nome que o log usa para a zona                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `where`           | não         | objeto         | o mundo inteiro    | Onde fica a zona. Um jogador está na zona quando todos os escopos informados casam. Veja abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `except`          | não         | objeto         | ninguém            | Os jogadores que a zona deixa em paz. Veja abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `break`           | não         | objeto         | nenhuma regra      | Quais blocos um jogador pode quebrar. Veja abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `place`           | não         | objeto         | nenhuma regra      | Quais blocos um jogador pode colocar, e em cima de quais pode ficar. Veja abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `use`             | não         | objeto         | nenhuma regra      | Quais itens um jogador pode usar com um clique direito                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `open`            | não         | objeto         | nenhuma regra      | Quais contêineres um jogador pode abrir                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `denyToolActions` | não         | texto ou lista | nenhum             | Ações de ferramenta recusadas dentro da zona. No 1.12.2 funcionam `hoe_till` (uma enxada transformando terra, grama ou caminho de grama em terra arada) e `shovel_flatten` (uma pá transformando um bloco de grama em caminho). `axe_strip` é registrado no log como `denies axe_strip, which 1.12.2 cannot do since logs cannot be stripped; ignoring that entry`, porque toras do 1.12.2 não podem ser descascadas. Os nomes não diferenciam maiúsculas de minúsculas. O bloco trabalhado precisa estar dentro da zona, e o jogador recusado vê a `message` da zona. Um valor que não é texto nem lista, uma entrada que não é texto e um nome que não é nenhum dos três são cada um registrado no log e ignorado |
| `damage`          | não         | objeto         | nenhum             | Protege seres vivos de dano dentro da zona. Veja abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `mobs`            | não         | objeto         | nenhum             | `{"deny": [ids or kinds]}`: seres vivos desses ids, ou tipos como `#monster`, são removidos assim que nascem ou são invocados dentro da zona, e nascimentos naturais ali são recusados. Mobs que já estão no mundo permanecem. Jogadores e `except` não importam                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `fly`             | não         | booleano       | `true`             | `false`: uma vez por segundo, um jogador dentro da zona que esteja voando é trazido ao chão e perde a capacidade de voar, a menos que esteja no modo criativo ou espectador, caso em que só o voo para                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `message`         | não         | texto          | `rdpl.zone.denied` | Uma chave de idioma mostrada acima da barra de itens ao jogador recusado, no máximo a cada dois segundos. O padrão diz `Você não pode fazer isso aqui`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |

| Chave de `where` | Valor                      | O que faz                                                                                                                                        |
| ---------------- | -------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `dimension`      | nome de dimensão           | Só esta dimensão, escrita como em todo o RDPL: um número, ou o nome com ou sem o seu namespace. Omitida: todas as dimensões                      |
| `dimensions`     | lista de nomes de dimensão | Apenas essas dimensões, nomeadas do mesmo jeito. Omitido: todas as dimensões. Com `dimension` também, os dois precisam bater                     |
| `environments`   | lista de nomes             | Apenas onde um destes ambientes está ativo no bloco, como em [Environments](06-the-world-1.md#ambientes). Omitido: qualquer um                   |
| `seasons`        | lista de nomes             | Apenas enquanto a dimensão está em uma destas estações. Omitido: qualquer uma                                                                    |
| `biomes`         | lista de nomes             | Apenas nestes biomas, nomeados como em todo lugar, com `#name` para um tipo de bioma. Omitido: qualquer um                                       |
| `structures`     | lista de nomes             | Apenas a até 32 blocos de uma destas estruturas, nomeadas como em `structures` de uma carta. Omitido: qualquer uma                               |
| `team`           | lista de nomes de equipe   | Apenas para jogadores em uma destas equipes do placar. Uma zona com `team` não se aplica a dano sem atacante jogador. Omitido: todo jogador      |
| `box`            | seis números de bloco      | `[x1, y1, z1, x2, y2, z2]`, dois cantos opostos em qualquer ordem, ambos incluídos. O bloco trabalhado precisa estar dentro. Omitido: sem limite |
| `claim`          | booleano                   | `true`: só dentro dos chunks reivindicados em [Chunks reivindicados](#chunks-reivindicados). `false` ou omitido: as reivindicações não importam  |

| Chave de `except` | Valor                    | O que faz                                                                                                                                                                                |
| ----------------- | ------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `creative`        | booleano                 | `true`: jogadores no modo criativo são pulados                                                                                                                                           |
| `tag`             | texto                    | Jogadores com esta tag de placar, definida com `/tag`, são pulados                                                                                                                       |
| `team`            | lista de nomes de equipe | Jogadores em uma destas equipes do placar são ignorados                                                                                                                                  |
| `standing`        | objeto                   | Jogadores que atendem a ele são ignorados. Usa as mesmas chaves do standing de um portão: `team`, `notTeam`, `anyTeam`, `tag`, `objective` com `scoreAtLeast`, `scoreOf` e `dietAtLeast` |

`break`, `place`, `use` e `open` aceitam cada uma destas chaves. Todas são opcionais, e uma regra sem nenhuma delas é ignorada e o log avisa.

| Chave      | Valor                 | O que faz                                                                                                                                                                                  |
| ---------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `allow`    | lista de ids ou nomes | Só estes são permitidos, todo o resto é recusado                                                                                                                                           |
| `deny`     | lista, ou `"all"`     | Estes são recusados. `"all"` recusa tudo                                                                                                                                                   |
| `on`       | lista de ids ou nomes | Só em `place`: um bloco só pode ser colocado quando o bloco embaixo dele é um destes. Vale em cima de `allow` e `deny`, então uma colocação que as outras chaves recusam continua recusada |
| `close`    | booleano              | `open` apenas: também fecha um contêiner que já está aberto. Padrão `false`. Veja abaixo                                                                                                   |
| `entities` | boolean               | Apenas em `open` e `break`: a regra também julga entidades pelo id de entidade, como `minecraft:chest_minecart`, com `modid:*` para um namespace. Padrão `false`. Veja abaixo              |

Uma entrada é um id de bloco ou item, como `minecraft:chest`, um id com valor de dano, como `minecraft:log:2`, um id que termina em `*` para um namespace inteiro, como `minecraft:*`, ou `#nome` para um nome do dicionário de minérios, já que o 1.12.2 não tem tags. Um nome de dicionário de minérios que nada registra é registrado no log como erro e não casa com nada. `break`, `place` e `open` casam com blocos, `use` casa com o item na mão do jogador, e `on` casa com o bloco de baixo.

**`open`** identifica os contêineres pelo bloco do contêiner clicado, já que o 1.12.2 não tem nomes de contêiner, e o log avisa quando uma zona tem uma regra `open`. A regra só vale para um bloco que guarda itens (um baú, uma fornalha, um funil), uma bancada de trabalho ou uma bigorna. Qualquer outro bloco nunca é recusado por `open`, seja o que for que `allow` liste. Um bloco portway de pacote conta como um que guarda itens, então uma lista `open` também o barra. Um clique recusado não faz nada, então o contêiner nunca abre.

**`entities`** faz a regra julgar entidades assim como blocos, e com ele omitido ou `false` as entidades nunca são julgadas. Em `open`, um clique direito em uma entidade que guarda itens (um mob com armazenamento, um foguete, um vagonete de baú, um cavalo) é recusado quando a lista recusa o id dessa entidade, e a mesma recusa impede que um clique agachado abra um mob de armazenamento e que um balde despeje nele. Em `break`, bater em qualquer entidade é recusado quando a lista recusa o id dela, que é como uma zona mantém foguetes e carga seguros. `allow` lista os ids que continuam permitidos, `deny` os ids que são recusados, e `"all"` recusa toda entidade. A `message` da zona é mostrada ao jogador.

**`use`** recusa só o item. Um clique direito num bloco com um item recusado ainda aciona o bloco, como apertar um botão. O bloco sob o clique não faz parte da regra.

**`damage`** recusa dano aos seres vivos listados enquanto eles estão dentro da zona, não importa onde esteja o atacante. O bloco da própria entidade é o que é testado contra `where`. Uma entrada em `entities` é um id de entidade como `minecraft:pig`, com ou sem o namespace `minecraft:`, ou um tipo: `#monster`, `#creature`, `#ambient`, `#water_creature` ou `#skeleton`. Dano que passa pelo modo criativo, como o vazio ou `/kill`, nunca é recusado. Um jogador que ataca e casa com `except` nunca é recusado, então uma zona que exclui jogadores criativos mantém os ataques deles funcionando. Um atacante recusado que é jogador vê a `message` da zona; outros atacantes são barrados sem mensagem. Um `damage` que não é objeto, um `entities` que não é lista, um tipo que não é um dos cinco, uma entrada que não é texto, ou uma lista `entities` sem nada utilizável são registrados no log e o `damage` é ignorado.

| Chave `damage`         | Obrigatória | Valor                 | Padrão  | O que faz                                                                                                    |
| ---------------------- | ----------- | --------------------- | ------- | ------------------------------------------------------------------------------------------------------------ |
| `entities`             | sim         | lista de ids ou tipos | nenhum  | Os seres vivos que a zona protege                                                                            |
| `unlessAttackerInside` | não         | booleano              | `false` | `true`: dano de um atacante que também está dentro da zona é permitido, e só o dano vindo de fora é recusado |
| `allowNoAttacker`      | não         | booleano              | `false` | `true`: dano sem atacante, como uma queda, fogo ou lava, é permitido. `false`: também é recusado             |

Um valor de `unlessAttackerInside` ou `allowNoAttacker` que não seja `true` ou `false` é registrado no log e conta como `false`.

**`close`** faz `open` julgar mais do que o bloco clicado. Com ele, um contêiner que um jogador abriu clicando num bloco fora da zona é fechado de novo na hora, enquanto o jogador está dentro da zona, se a regra `open` recusa esse bloco. O jogador vê a `message` da zona. Sem ele, só o bloco clicado decide. `close` é lido só em `open` e conta como `false`, a menos que seja `true` ou `false`, o que é registrado no log de outro modo. Ele fecha contêineres abertos clicando num bloco, não os abertos de outra forma.

Um arquivo de zona sem nenhuma das chaves `break`, `place`, `use`, `open`, `damage`, `mobs`, `denyToolActions` ou `fly: false` é ignorado, e o log diz isso. Um `where.box` com número de valores diferente de seis é registrado no log como `gives a box of N numbers, it needs 6 (x1, y1, z1, x2, y2, z2), ignoring the zone`, e a zona não é carregada.

**Quem está na zona.** `break`, `place` e `open` olham o bloco que é quebrado, colocado ou clicado, então um jogador de fora não pode trabalhar blocos dentro da zona, e um jogador de dentro pode trabalhar blocos de fora. `use` num bloco funciona do mesmo jeito, enquanto `use` no ar e `fly` olham o bloco em que o jogador está. Uma zona sem `where` cobre todos no mundo. Jogadores que casam com `except` nunca são recusados nem trazidos ao chão.

**Voo.** `fly: false` só desliga o voo. Um jogador que sai da zona continua com o voo desligado até que outra coisa o conceda de novo, como o modo criativo ou um comando.

Sem um arquivo, nada é restrito. O log mostra `Loaded N zone(s)` quando os arquivos carregam, e `/rdplserver reload` os carrega de novo.

## Pontuação

*modos de jogo*

`<namespace>/scoring/*.json`

O nome do arquivo é você quem escolhe, apenas a pasta é lida, e vários arquivos se acumulam. Cada arquivo é um objetivo.

Um objetivo é um objetivo real no placar do próprio jogo, então `/scoreboard players list` o lê e ele mantém suas pontuações após salvar. `criterion` é o que o jogo conta por conta própria: `dummy` para uma pontuação que só este pacote move, ou `deathCount`, `playerKillCount`, `totalKillCount`, `health`, ou qualquer nome `stat.` ou `achievement.` que o jogo conheça.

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

| Configuração  | Tipo     | Padrão                | O que faz                                                                                                                                                                                                                                                                                                             |
| ------------- | -------- | --------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | texto    | o nome do arquivo     | O nome do objetivo no placar, de 1 a 16 caracteres                                                                                                                                                                                                                                                                    |
| `displayName` | texto    | o nome                | O que os jogadores veem no lugar do nome                                                                                                                                                                                                                                                                              |
| `criterion`   | texto    | `dummy`               | O que o jogo conta por conta própria. Um desconhecido é recusado com uma linha avisando                                                                                                                                                                                                                               |
| `display`     | texto    | vazio                 | `sidebar`, `list`, `belowName` ou `sidebar.team.<color>`. Vazio não o mostra em lugar nenhum; não há tela de placar para abrir                                                                                                                                                                                        |
| `render`      | texto    | o próprio do critério | `integer` ou `hearts`                                                                                                                                                                                                                                                                                                 |
| `teamTotals`  | booleano | `true`                | `true`: os pontos caem em uma linha com o nome da equipe do membro. `false`: nenhum ponto cai nessa linha                                                                                                                                                                                                             |
| `individuals` | booleano | `false`               | `true`: os pontos também caem em uma linha para o próprio membro. `false`: não caem                                                                                                                                                                                                                                   |
| `carries`     | booleano | `false`               | `true`: o objetivo sobrevive a uma redefinição do mapa em vez de ser apagado com ele. Um placar de vitórias por rodada de uma partida é um exemplo. `false`: o objetivo é apagado com o mapa                                                                                                                          |
| `awardsTo`    | texto    | vazio                 | Outro objetivo ao qual este concede um ponto quando termina, ao lado que liderou. Uma classificação empatada não concede nada                                                                                                                                                                                         |
| `tiebreak`    | booleano | `false`               | `true`: uma rodada que termina empatada no topo sorteia um dos lados empatados com o acaso do mundo, registra o sorteio e o premia como de costume. Uma partida, um objetivo sem `awardsTo`, sorteia do mesmo jeito e nomeia o lado sorteado no topo dos resultados. `false`: uma rodada empatada não nomeia vencedor |

### Pontos

*pontuação*

| Configuração        | Tipo     | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                    |
| ------------------- | -------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `points.kill`       | objeto   | vazio   | ID de entidade para pontos, creditados ao lado de quem matou. `minecraft:player` pontua a morte de um jogador; `entity@rank`, como `minecraft:zombie@brute`, pontua só a de um mob desse nível                                                                                                                               |
| `points.kill` keys  | texto    | nenhum  | Além de `id` e `id@rank`, uma chave pode ser um tipo (`#monster`, `#creature`, `#ambient` ou `#water_creature`), que pontua qualquer mob desse tipo, ou `*`, que pontua qualquer entidade. Um abate usa a chave mais específica que cabe: `id@rank`, depois `id`, depois o tipo, depois `*`. Omitido, só ids e ranks pontuam |
| `points.dimensions` | lista    | todas   | IDs de dimensão que pontuam. Pontos de um abate, morte, reanimação, invasão ou ordem de trabalho só contam quando acontecem em uma delas. Omitido ou vazio, toda dimensão pontua                                                                                                                                             |
| `points.death`      | int      | `0`     | Pontos sempre que um membro morre, seja qual for a causa. Pode ser negativo                                                                                                                                                                                                                                                  |
| `points.revive`     | int      | `0`     | Pontos para o membro que reanima um colega caído, creditados a quem reanima. Podem ser negativos                                                                                                                                                                                                                             |
| `points.raid`       | booleano | `false` | `true`: recebe os `points` de cada [invasão](#invasões) vencida: cada jogador ao alcance ganha essa quantia na linha do seu lado e, com `individuals`, também na sua própria. `false`: invasões não dão pontos                                                                                                               |
| `points.order`      | booleano | `false` | `true`: recolhe os `points` de cada [ordem de trabalho](05-creatures-and-hazards-2.md#ordens-de-trabalho) cumprida: cada jogador recompensado recebe essa quantidade na linha do seu lado e, com `individuals`, na própria. `false`: ordens de trabalho não dão pontos                                                       |
| `points.ownKill`    | int      | `0`     | Pontos por uma morte causada a um membro do próprio lado de quem matou, no lugar do valor de `kill`. 0 não pontua nada por ela; um número negativo é uma penalidade                                                                                                                                                          |

`points` é o que este mod acrescenta ao que o jogo conta, alimentado no mesmo objetivo para que `/scoreboard` ainda o leia. `kill` vale tantos pontos por ID de entidade morta, creditados ao lado de quem matou; `death` vale tantos sempre que um membro de um lado morre, e pode ser negativo. Com `teamTotals` os pontos vão para uma linha com o nome da equipe, o que permite à barra lateral mostrar quatro lados em vez de uma linha para cada mob. `individuals` acrescenta também uma linha por membro, e vem como `false` por padrão porque uma linha por UUID de mob parece ruído.

### Como uma rodada termina

*pontuação*

| Configuração        | Tipo     | Padrão                             | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------------- | -------- | ---------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ends.atScore`      | int      | `0`                                | A partida termina no instante em que um lado atinge este valor. 0 nunca termina por pontuação                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `ends.watchesBoard` | boolean  | `false`                            | `true`: o objetivo é lido uma vez por segundo, então uma pontuação aumentada por `/scoreboard`, uma função, `setScore` ou um critério também encerra a partida em `atScore`. `false`: só os pontos que este mod credita são verificados                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `ends.afterMinutes` | int      | `0`                                | A partida termina após este número de minutos. 0 nunca termina por tempo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `ends.afterRounds`  | int      | `0`                                | Para um objetivo ao qual outro faz `awardsTo`: a partida termina quando este número de rodadas tiver sido concedido no total, quem quer que as tenha levado. 0 nunca termina por rodadas                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `ends.lastStanding` | booleano | `false`                            | `true`: a rodada termina quando resta apenas um lado de pé. Os lados em jogo são os que têm um jogador ou um mob vivo quando a rodada abre, dois no mínimo; um jogador que morre está fora, de volta como espectador até a rodada acabar, e um lado cujos jogadores estão todos fora ou ausentes e cujos mobs estão todos mortos caiu. O lado que resta de pé leva a rodada, e `awardsTo` a registra para esse lado, seja qual for a pontuação. Com `resets` e `opens.by: leader` o jogo então volta ao lobby. O `standIn` de um lado não é invocado de novo enquanto uma rodada assim roda. `false`: a rodada não termina quando resta um só lado de pé |
| `ends.outSays`      | texto    | `You are out until the round ends` | O que se diz a um jogador eliminado. Vazio não diz nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `ends.locksTeams`   | booleano | `true`                             | `true`: entrar em um lado enquanto uma rodada está em andamento espera até que a rodada acabe, para que ninguém caia no meio de uma rodada pontuada. `false`: um jogador pode entrar em um lado no meio da rodada e cair numa rodada já pontuada                                                                                                                                                                                                                                                                                                                                                                                                         |

`ends` encerra a partida, seja no instante em que um lado atinge `atScore` ou quando `afterMinutes` tiverem passado. A classificação é então exibida, ordenada pelo próprio jogo: como chat, ou como uma carta se `results` pedir uma. Um jogador sem este mod recebe a mesma classificação como linhas de chat, para que ninguém fique sem resultado. Com `resets`, esse fim é o de uma rodada: a classificação permanece por `intermissionSeconds` enquanto uma contagem regressiva corre na barra de ação, o mapa é redefinido para as boas-vindas, e a próxima rodada abre após uma contagem de cinco segundos. `awardsTo` entrega a rodada ao lado que liderou, em um objetivo que `carries` atravessa a redefinição. Um objetivo carregado pode terminar por conta própria -- `atScore` para uma melhor de N, `afterRounds` para uma contagem fixa -- e a sua classificação é limpa na redefinição seguinte, de modo que uma nova partida abre.

### Barra de chefe da rodada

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

| Configuração         | Tipo   | Padrão                      | O que faz                                                                                                                                                                                                                                                   |
| -------------------- | ------ | --------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bossBar`            | objeto | nenhum                      | Mostra uma barra de chefe a todos os jogadores enquanto a rodada acontece                                                                                                                                                                                   |
| `bossBar.name`       | texto  | o `displayName` do objetivo | O título da barra                                                                                                                                                                                                                                           |
| `bossBar.color`      | texto  | `purple`                    | `pink`, `blue`, `red`, `green`, `yellow`, `purple` ou `white`                                                                                                                                                                                               |
| `bossBar.style`      | texto  | `progress`                  | `progress`, `notched_6`, `notched_10`, `notched_12` ou `notched_20`                                                                                                                                                                                         |
| `bossBar.background` | objeto | nenhum                      | Uma textura desenhada atrás da barra e do título: `texture` (`namespace:caminho.png`, obrigatória), `width` e `height` (padrão 182 e a altura da linha da barra), `x` e `y` (deslocamento a partir do canto superior esquerdo da linha do título, padrão 0) |

A barra aparece quando a rodada começa e some quando ela termina. Com `ends.afterMinutes`, esvazia conforme o tempo passa. Caso contrário, com `ends.atScore`, enche conforme o lado na frente se aproxima dessa pontuação. Sem nenhum dos dois, fica cheia. Um `color` ou `style` desconhecido é registrado no log e o padrão é usado.

### Entre rodadas

*pontuação*

| Configuração               | Tipo     | Padrão                        | O que faz                                                                                                                                                                                              |
| -------------------------- | -------- | ----------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `ends.resets`              | booleano | `false`                       | `true`: terminar a rodada redefine o mapa, como `resetSays` e as outras configurações de redefinição descrevem, e então uma nova rodada abre. `false`: o mapa não é redefinido quando a rodada termina |
| `ends.intermissionSeconds` | int      | `10`                          | Quanto tempo a classificação permanece entre o fim e a redefinição                                                                                                                                     |
| `ends.intermissionSays`    | texto    | `Round cooldown {seconds}`    | Exibido na barra de ação a cada segundo do intervalo após o fim de uma rodada, com `{seconds}` em contagem regressiva até a redefinição. Vazio não mostra nada                                         |
| `ends.startsSays`          | texto    | `Round starting in {seconds}` | Exibido na barra de ação durante a contagem de cinco segundos que abre a próxima rodada após a redefinição, com `{seconds}` em contagem regressiva. Vazio não mostra nada                              |

### O lobby

*pontuação*

As configurações do objeto `opens` definem quando uma rodada começa e onde os jogadores esperam por ela.

| Configuração       | Tipo     | Padrão                                             | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------------ | -------- | -------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `opens.by`         | texto    | `auto`                                             | `auto` abre a próxima rodada por conta própria, cinco segundos após a redefinição. `leader` mantém o jogo em um lobby: após a redefinição, e quando o mundo carrega pela primeira vez, nada é pontuado e nenhum relógio corre, os lados podem ser livremente escolhidos e deixados, e a rodada só abre quando o líder de um lado, ou um operador, executa `/rdpl round start`, e não enquanto alguém ainda estiver lendo a introdução do mundo; então corre a contagem de cinco segundos, os sorteios são feitos, e cada lado é posto no seu `spawn`. Enquanto o mundo espera, até o fim da contagem de cinco segundos, os jogadores ficam onde estão e não podem quebrar, colocar, usar, bater nem largar nada e não sofrem dano, vendo a linha de espera quando tentam, e todo outro ser vivo fica parado: sem IA, sem movimento. Os comandos continuam funcionando, então os lados podem ser escolhidos e a rodada iniciada |
| `opens.says`       | texto    | `Waiting for {leader} to start the round`          | Exibido no meio da tela, como as boas-vindas, a cada jogador que não lidera: ao chegar ao lobby depois da introdução, depois de exibidas as boas-vindas; quando o lobby abre de novo após uma rodada; sempre que muda, quando um líder chega ou sai; e quando tentam algo que o lobby recusa. `{leader}` são os líderes de todos os lados, ou `a leader` enquanto ninguém lidera. Vazio não mostra nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `opens.leaderSays` | texto    | `Type /rdpl round start`                           | Exibido da mesma forma e nos mesmos momentos a um jogador que lidera um lado, no lugar de `opens.says`. Vazio não mostra nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `opens.lobby`      | texto    | nenhum                                             | `x,y,z` no overworld, ou `dimension:x,y,z` em outro mundo, como `-1:0,64,0`, onde todos esperam enquanto o lobby se mantém: todo jogador, e todo mob vivo de um lado, é posto em um anel ao redor desse ponto, cada um voltado para o centro, de modo que ficam se encarando. A cada um é dado um arco tão largo quanto ele mais dois blocos, para que nenhum se sobreponha a outro, e o anel cresce conforme mais chegam; ele é refeito sempre que alguém entra ou sai. A altura é o piso em que estão, encontrado a até três blocos para cima ou para baixo. Jogadores e mobs passam para esse mundo e voltam diretamente, sem portal construído. Quando a rodada abre, os jogadores vão para o `spawn` do seu lado, e um mob que ainda está de pé é devolvido ao lugar onde estava, no seu próprio mundo                                                                                                                    |
| `opens.lobbyJoins` | booleano | `false`                                            | `true`: coloca no lobby, como espectador, o jogador que entra no meio de uma rodada até ela terminar, em vez de onde ele saiu. `false`: ele volta para onde saiu. Requer `opens.lobby`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `opens.joinsSays`  | texto    | `Round is in progress, you can join after it ends` | O que se diz a ele. Vazio não diz nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |

### Redefinindo uma rodada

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

| Configuração            | Tipo  | Padrão                                                                                    | O que faz                                                                                                                                                                                                                                                                                                                          |
| ----------------------- | ----- | ----------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `reset.lead`            | texto | `none`                                                                                    | O que `/rdpl round reset` faz pelo líder de um lado enquanto uma rodada roda. `now` encerra a rodada de imediato e redefine o mapa; `vote` convoca uma votação; `none` não dá ao líder voz própria, então o líder convoca uma votação como qualquer outro jogador onde `players` permitir. Um operador sempre redefine de imediato |
| `reset.players`         | texto | `none`                                                                                    | `vote` permite que um jogador de qualquer lado convoque uma votação com `/rdpl round reset`. `none` deixa a redefinição para o líder                                                                                                                                                                                               |
| `reset.teams`           | lista | vazio                                                                                     | Os lados cujos jogadores podem convocar uma votação. Vazio é todos os lados                                                                                                                                                                                                                                                        |
| `reset.passPercent`     | int   | `51`                                                                                      | A parcela dos votantes, de 1 a 100, que precisa votar sim para a rodada ser redefinida. `51` é mais da metade, `100` é todos                                                                                                                                                                                                       |
| `reset.voteSeconds`     | int   | `30`                                                                                      | Quanto tempo uma votação dura, cinco segundos no mínimo. Ela se encerra antes no instante em que o resultado é certo                                                                                                                                                                                                               |
| `reset.cooldownSeconds` | int   | `60`                                                                                      | Quanto tempo após uma votação fracassada até que outra possa ser convocada. Um líder com `now` não é contido por isso                                                                                                                                                                                                              |
| `reset.leadSays`        | texto | `{player} reset the round`                                                                | Dito a todos quando a rodada é redefinida de imediato, sendo `{player}` quem a redefiniu. Vazio não diz nada                                                                                                                                                                                                                       |
| `reset.voteSays`        | texto | `{player} calls a vote to reset the round: /rdpl round vote yes or no, {seconds} seconds` | Dito a todos quando uma votação é convocada, sendo `{player}` quem a convocou. Vazio não diz nada                                                                                                                                                                                                                                  |
| `reset.tallySays`       | texto | `Reset the round? {yes} yes, {no} no, {seconds}`                                          | Exibido na barra de ação a cada segundo de uma votação, com `{seconds}` em contagem regressiva. Vazio não mostra nada                                                                                                                                                                                                              |
| `reset.passSays`        | texto | `The vote passed, so the round is reset`                                                  | Dito a todos quando uma votação passa. Vazio não diz nada                                                                                                                                                                                                                                                                          |
| `reset.failSays`        | texto | `The vote failed, so the round goes on`                                                   | Dito a todos quando uma votação fracassa. Vazio não diz nada                                                                                                                                                                                                                                                                       |

Corações ganhos pelo arquivo de corações de um pacote normalmente sobrevivem a uma redefinição. Defina `keepOnRound` como `false` no arquivo de corações ([Recompensas de vida máxima](05-creatures-and-hazards-1.md#recompensas-de-vida-máxima)) e as contagens ganhas e as comidas consumidas de cada jogador online voltam a 0 quando a rodada é redefinida e de novo quando a próxima rodada começa.

Uma redefinição interrompe a rodada onde ela está. A classificação é exibida sob `The round was reset`, ninguém recebe a rodada, o intervalo faz a contagem regressiva, e o mapa é redefinido como se a rodada tivesse terminado com `ends.resets`, de volta ao lobby onde `opens.by` é `leader`. Funciona quer a rodada fosse terminar por conta própria ou não, mas não no lobby, durante a contagem que abre uma rodada, nem depois que uma rodada acabou e a sua redefinição está a caminho; uma votação ainda em andamento nesse momento é descartada.

Todo jogador online em um lado vota, seja qual for o lado, com `/rdpl round vote yes` ou `no`, e pode mudar o voto enquanto ela corre. Quem convoca a votação já votou sim, e um jogador que não votou quando o tempo acaba conta como não. Em um pacote com lados, um jogador sem lado nenhum não convoca nem vota; em um pacote sem lados, todo jogador online o faz. Vale o primeiro arquivo de pontuação cujo `reset` permita a alguém redefinir.

### Resultados

*pontuação*

| Configuração         | Tipo     | Padrão             | O que faz                                                                                   |
| -------------------- | -------- | ------------------ | ------------------------------------------------------------------------------------------- |
| `results.card`       | booleano | `false`            | `true`: exibe a classificação como uma carta em vez de chat. `false`: ela aparece como chat |
| `results.title`      | texto    | o nome e `results` | O título da carta                                                                           |
| `results.icon`       | texto    | vazio              | Um item desenhado na carta, p. ex. `minecraft:tnt`                                          |
| `results.image`      | texto    | vazio              | Uma imagem desenhada na carta no lugar de um item                                           |
| `results.background` | texto    | uma ardósia escura | A cor de fundo da carta                                                                     |
| `results.seconds`    | int      | `8`                | Quanto tempo a carta permanece, no mínimo um segundo                                        |

### Turnos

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

| Configuração        | Tipo    | Padrão   | O que faz                                                                                                                                                                                                                                                                                              |
| ------------------- | ------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `turns.order`       | texto   | `fixed`  | Quem joga quando, definido no início de cada ciclo. `fixed` mantém a ordem em que os lados foram vistos pela primeira vez, `random` embaralha a cada ciclo, `lowestFirst` começa pela menor pontuação neste objetivo e `lastWinner` começa pelo lado que venceu a última rodada, o resto na ordem fixa |
| `turns.seconds`     | int     | `60`     | Quanto dura um turno, no mínimo um segundo                                                                                                                                                                                                                                                             |
| `turns.gapSeconds`  | int     | `3`      | Uma pausa entre turnos, enquanto todos os lados esperam. 0 segue direto                                                                                                                                                                                                                                |
| `turns.held`        | texto   | `frozen` | Como um jogador espera a sua vez: `frozen` o deixa parado e o impede de bater, cavar, construir, usar ou largar, como faz o lobby; `spectator` ou `adventure` o põe nesse modo de jogo até a sua vez e depois devolve o dele                                                                           |
| `turns.endsAtScore` | int     | `0`      | Os turnos acabam, e a rodada com eles, assim que um lado chega a esta pontuação no objetivo. 0 nunca acaba por pontuação                                                                                                                                                                               |
| `turns.cycles`      | int     | `0`      | Os turnos acabam, e a rodada com eles, depois deste número de ciclos, sendo um ciclo um turno para cada lado em jogo. 0 segue até que outra coisa encerre a rodada                                                                                                                                     |
| `turns.starts`      | lista   | vazio    | IDs de carta mostrados aos jogadores de um grupo quando o turno dele começa. Veja [Cartas](#cartas)                                                                                                                                                                                                    |
| `turns.ends`        | lista   | vazio    | IDs de carta mostrados aos jogadores de um grupo quando o turno dele termina                                                                                                                                                                                                                           |
| `turns.mobTags`     | lista   | vazio    | Tags de placar que trazem para os turnos um mob sem equipe, um grupo por tag                                                                                                                                                                                                                           |
| `turns.skipDead`    | boolean | `false`  | `true`: um lado cujo jogador está morto é pulado nos turnos até que ele reapareça, em vez de manter o turno. `false`: só um jogador derrubado ou em espectador é pulado                                                                                                                                |
| `turns.mobTypes`    | lista   | vazio    | IDs de entidade que trazem para os turnos um mob sem equipe, um grupo por ID. Peças de jogo de tabuleiro nunca são contadas como mobs                                                                                                                                                                  |

`turns` faz os lados jogarem por turnos enquanto uma rodada corre. Cada equipe é um lado; sem equipes, cada jogador é um lado próprio, e um mob de uma equipe joga com ele. Enquanto um lado tem a vez, todos os outros esperam: os jogadores como `held` manda, os mobs congelados do jeito que o lobby os segura. Um lado sem ninguém em jogo, ou com todos os jogadores eliminados, é pulado.

Cada turno é anunciado no chat, e o relógio dele conta na barra de ação. O lado da vez é avisado no chat com um som quando faltam 10 segundos e de novo aos 3. `/rdplserver game pass`, ou um clique direito com um item que tenha `passesTurn`, encerra um turno mais cedo: um jogador só passa a vez do próprio lado, e um bloco de comando ou o console passa a de quem estiver jogando.

Acabar por `endsAtScore` ou `cycles` encerra a rodada como qualquer outro fim: a classificação aparece, `awardsTo` e `tiebreak` valem, e `ends.resets` reinicia o mapa. Só o primeiro arquivo de pontuação com `turns` joga por turnos. Os textos são as chaves `turn`, `turnclock`, `turnwarn`, `turnout`, `turnpass`, `turngap`, `notturn` e `noturns`, que o `says` de um arquivo de dados pode mudar.

## Invasões

*modos de jogo*

`<namespace>/raids/*.json`

O nome do arquivo é você quem escolhe, apenas a pasta é lida, e vários arquivos se acumulam. Cada arquivo é uma invasão.

Uma invasão é a que o jogo tem a partir da 1.14, construída sobre as vilas que a 1.12.2 já mantém. Ela começa quando um jogador com o efeito `omen` está dentro de uma vila: o efeito é retirado, e uma barra de chefe aparece para todo jogador a até `reach` do centro da vila. Após `waveDelay` ticks a primeira onda chega em um anel ao redor da vila e avança em direção ao centro, atacando jogadores, aldeões e golens de ferro pelo caminho. Os invasores nunca ferem nem miram uns aos outros, então uma flecha ou golpe perdido entre dois deles não faz nada. A barra mostra a vida que a onda ainda tem, e conta os invasores quando restam dois ou menos. Quando uma onda acaba, a próxima espera `waveDelay` ticks. Quando a última onda acaba e nada volta por dois segundos, a invasão está vencida; quando todo aldeão está morto ou a própria vila desapareceu depois que uma onda veio, ela está perdida. De qualquer forma, a barra avisa por trinta segundos, e a função correspondente roda como cada jogador ao alcance.

Uma invasão em andamento é salva com o mundo, e os seus invasores retomam a marcha após um recarregamento. Ela termina sem desfecho em modo pacífico, após `timeout` ticks, ou quando nenhum ponto ao redor da vila comporta uma onda. Uma vila só conta depois que um aldeão encontrou as suas portas, então uma invasão precisa de uma vila que o jogo tenha notado. Um [ambiente](06-the-world-1.md#ambientes) também pode iniciar invasões por um relógio e mudar suas ondas e pontos.

Enquanto uma onda está sobre a vila, os seus aldeões correm para dentro até a porta mais próxima que a vila conhece e ficam lá. Os invasores derrubam as portas de madeira no caminho para chegar a eles, doze segundos por porta, nas dificuldades normal e difícil enquanto `mobGriefing` está `true`; portas de ferro resistem. Um bloco do tipo `bell` é um sino de vila onde quer que esteja, e toca como [Sinos](03-blocks-and-items-1.md#sinos) descreve; o `bell` da invasão nomeia qualquer outro bloco para tocar como um. Todo sino da vila toca quando uma onda chega, e um bloco nomeado também toca quando um jogador o usa: aldeões a até 48 blocos se escondem por quinze segundos e invasores a até 48 blocos brilham por três. Nada gera um sino. Um pacote que queira um define o bloco, o coloca em uma estrutura NBT e posiciona essa estrutura na vila, como um terreno ou como a substituição do poço, de modo que o sino fique onde os aldeões vivem.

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

`starts`, `onWave`, `wins` e `loses` aceitam a forma de objeto: `runs` nomeia a função, e `scriptFile` ou `script`, `args` e `include` ficam ao lado dele. A função roda primeiro, depois o script. Os membros de script estão descritos em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

```json
{
  "starts": { "runs": "mypack:raid_begins", "scriptFile": "scripts/raid_begins.js", "args": { "tier": 2 } },
  "wins": { "scriptFile": "scripts/raid_won.js", "include": ["scripts/raid_common.js"] }
}
```

| Configuração    | Tipo                   | Padrão              | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                            |
| --------------- | ---------------------- | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`      | lista de strings       | nenhum              | IDs de mod, namespaces de pacote ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                                                                                                                                                                                        |
| `omen`          | nome de efeito         | nenhum, obrigatório | O efeito que inicia a invasão quando quem o tem está dentro de uma vila. Qualquer efeito registrado serve, inclusive uma poção do próprio pacote                                                                                                                                                                                                                                                                                     |
| `name`          | texto                  | `Raid`              | O título da barra de chefe                                                                                                                                                                                                                                                                                                                                                                                                           |
| `color`         | texto                  | `red`               | A cor da barra: `pink`, `blue`, `red`, `green`, `yellow`, `purple` ou `white`                                                                                                                                                                                                                                                                                                                                                        |
| `bossBar`       | objeto                 | nenhum              | A barra de chefe: `name`, `color`, `style` e `background`, como o `bossBar` de uma criatura. Um `name` ou `color` omitido recorre ao `name` e ao `color` acima, e um `style` omitido é `notched_10`                                                                                                                                                                                                                                  |
| `waves`         | lista de ondas         | nenhum, obrigatório | Cada onda é uma lista de grupos, e as ondas vêm em ordem                                                                                                                                                                                                                                                                                                                                                                             |
| `anywhere`      | booleano               | `false`             | `true`: o presságio também inicia esta invasão em um jogador que não está perto de nenhuma vila, com o jogador no centro. Essa invasão, e a iniciada com `/rdplserver raid`, não precisa de vila: não pode ser perdida, só termina em vitória ou após `timeout`, e toca todos os sinos a até 32 blocos do centro. Pontos e saque são pagos como em qualquer outra invasão. `false`: o presságio inicia invasões só perto de uma vila |
| `waveDelay`     | int                    | `300`               | Ticks antes da primeira onda, e entre o fim de uma onda e a próxima                                                                                                                                                                                                                                                                                                                                                                  |
| `spawnDistance` | int                    | `32`                | A que distância do centro da vila uma onda chega. As primeiras tentativas são ao dobro disso, depois a esta distância, depois dentro da vila                                                                                                                                                                                                                                                                                         |
| `reach`         | int                    | `96`                | Jogadores a até este número de blocos do centro veem a barra, e a função final roda como eles. Um invasor que se afasta dezesseis blocos além disso sai da invasão                                                                                                                                                                                                                                                                   |
| `timeout`       | int                    | `48000`             | Ticks após os quais uma invasão inacabada termina sem desfecho. `0` nunca a encerra                                                                                                                                                                                                                                                                                                                                                  |
| `sound`         | nome de som            | nenhum              | Tocado a todo jogador ao alcance, do lado de onde a onda vem, quando cada onda chega                                                                                                                                                                                                                                                                                                                                                 |
| `wins`          | função                 | nenhum              | Roda como cada jogador ao alcance quando a invasão é vencida                                                                                                                                                                                                                                                                                                                                                                         |
| `loses`         | função                 | nenhum              | Roda como cada jogador ao alcance quando a invasão é perdida                                                                                                                                                                                                                                                                                                                                                                         |
| `points`        | int                    | `0`                 | Pontos creditados a cada jogador ao alcance quando a invasão é vencida, em cada objetivo que tenha `points.raid` definido como `true`. Uma derrota não paga nada                                                                                                                                                                                                                                                                     |
| `loot`          | tabela de saque        | nenhum              | Uma tabela de saque sorteada uma vez para cada jogador ao alcance quando a invasão é vencida. Os itens vão para o inventário dele, ou caem aos seus pés se estiver cheio                                                                                                                                                                                                                                                             |
| `bell`          | nome de bloco ou lista | nenhum              | Outros blocos que tocam como um sino, quando um jogador os usa e sempre que uma onda chega. Um bloco do tipo `bell` toca sem ser nomeado. Posicione-o na vila por meio de uma estrutura NBT, já que nada o gera                                                                                                                                                                                                                      |
| `starts`        | função                 | nenhum              | Roda como cada jogador ao alcance quando a invasão começa                                                                                                                                                                                                                                                                                                                                                                            |
| `onWave`        | função                 | nenhum              | Roda como cada jogador ao alcance toda vez que uma onda chega                                                                                                                                                                                                                                                                                                                                                                        |
| `waveLoot`      | tabela de saque        | nenhum              | Uma tabela de saque sorteada uma vez para cada jogador ao alcance a cada onda que chega. Os itens vão para o inventário dele, ou caem aos seus pés quando estiver cheio                                                                                                                                                                                                                                                              |
| `when`          | objeto                 | nenhum              | As condições de [When](#quando), verificadas para cada jogador quando uma invasão começa sozinha nele. Uma invasão cujo `when` falha para um jogador não começa nele. Uma invasão iniciada por `/rdplserver raid` ignora `when`                                                                                                                                                                                                      |

### Um grupo

*invasões*

| Configuração | Tipo                      | Padrão              | O que faz                                                                            |
| ------------ | ------------------------- | ------------------- | ------------------------------------------------------------------------------------ |
| `entity`     | nome de entidade          | nenhum, obrigatório | O que vem. Uma variante de entidade mantém todo o seu comportamento e ganha a marcha |
| `count`      | int ou `{ "min", "max" }` | `1`                 | Quantos vêm                                                                          |

### Invasões em bases e jogadores

*invasões*

Uma invasão pode atingir o que um jogador construiu, ou o próprio jogador, e não apenas uma vila. A lista `target` nomeia os tipos em ordem de prioridade: o primeiro tipo que encontra um alvo inicia a invasão, e `anywhere` ainda é tentada por último. Um arquivo de invasão que não lista `base` ou `player` ignora o objeto `base` e se comporta como antes.

Uma base é encontrada pelo que o jogador fez, e não apenas pelas claims. O jogo mantém, por mundo, um registro de camas e pontos de spawn definidos, baús e outros contêineres com nove slots ou mais abertos, blocos colocados por jogadores e tempo gasto, por coluna de chunks. Colunas de chunks vizinhas que pontuam juntas formam um cluster, e o cluster com a cama ou o maior tempo do dono é a base dele. A pontuação é a soma dos pesos abaixo, somada sobre o cluster, então uma cama da primeira noite sozinha (20) fica abaixo do `minScore` padrão de 40. Blocos colocados só contam em um chunk onde o jogador dormiu, abriu um baú ou ficou um minuto. Onde uma claim cobre a base, seja de claims RDPL ou FTB, a base conta como reivindicada: uma claim RDPL também identifica o dono e soma pontos `claim` por chunk reivindicado, até 100 chunks, enquanto uma claim FTB apenas marca a base como reivindicada e quem a construiu continua sendo o dono. Uma base com claims RDPL é encontrada mesmo quando nada mais foi registrado. Somente a base de um dono, ou de um membro da equipe ou da claim dele, pode ser invadida, a menos que `share` esteja ativo.

Uma invasão em base usa o centro e o raio da base no lugar da vila: os invasores chegam em anéis no raio da base mais duas vezes `spawnDistance` e mais `spawnDistance`, os sinos dentro do anel do raio, e `reach` continua decidindo quem vê a barra. Uma invasão `player` se centra no jogador no início e, com `follow`, se move atrás dele. Uma segunda invasão nunca começa sobre um dono cuja invasão já está em andamento, nem dentro do raio da base mais 32 blocos de outra invasão.

A invasão é vencida como qualquer outra, quando a última onda some. Ela é perdida quando nenhum defensor está dentro de `reach` por `loseGrace` ticks depois que a primeira onda chegou. Defensores são o dono online e os membros online da equipe ou da claim do dono, na dimensão da base, e o jogador alvo de uma invasão `player`. Aldeões não contam. Uma invasão perdida executa `loses` e mostra o cartão de invasão perdida a cada defensor online naquela dimensão, mesmo quando nenhum está dentro de `reach`. Só uma invasão vencida paga `points` e `loot` e executa `wins`, e paga os defensores dentro de `reach`, ou todo jogador dentro de `reach` com `rewardAll`. Quando o dono sai, `onLogoff` decide: a invasão fica, com os invasores parados, e para sem desfecho após `logoffGrace` ticks, ou continua rodando, ou para na hora. Um defensor que volta dentro da tolerância a retoma. Sair da dimensão conta como estar ausente.

Os invasores atacam primeiro os defensores e, com `hostileToAll`, qualquer outro jogador que vejam. Derrubam portas de madeira não reivindicadas como em uma invasão de vila, doze segundos cada, enquanto `mobGriefing` estiver `true`; portas de ferro resistem. Uma porta em terreno reivindicado continua protegida, a menos que `breakClaimed` seja `allow` e a claim pertença ao dono da invasão; portas FTB continuam protegidas de qualquer forma. Outros blocos, alçapões inclusos, quebram só se listados em `breakable`, e um alçapão aberto é atravessado.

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

As formas de comando são `/rdplserver raid <raid>` e `/rdplserver raid <raid> <player>`, que seguem a lista `target` para aquele jogador, `/rdplserver raid <raid> base [player]` e `/rdplserver raid <raid> player <player>`, que forçam o tipo, e `/rdplserver raid <raid> <x> <y> <z>`, uma invasão em torno desse ponto. As mensagens são `rdpl.command.raidstarted` (começa no centro), `raidnotarget` (a lista `target` não encontrou nada para o jogador), `raidnobase` (nenhuma base ou jogador invadível para o tipo forçado), `raidownerbusy` (já há uma invasão em andamento na base daquele dono) e `raidbusy` (outra invasão está em andamento perto do ponto).

### Chaves de alvo da invasão

*invasões*

| Configuração | Tipo           | Padrão           | O que faz                                                                                                                                          |
| ------------ | -------------- | ---------------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `target`     | lista de texto | `["village"]`    | Os tipos a tentar em ordem: `village`, `base` ou `player`. Um nome que não seja nenhum destes é descartado, e uma lista vazia equivale a `village` |
| `base`       | objeto         | todos os padrões | As regras das invasões `base` e `player`, abaixo. Lido apenas quando `target` nomeia uma delas                                                     |

### Chaves da base

*invasões*

| Configuração      | Tipo                     | Padrão      | O que faz                                                                                                                                                             |
| ----------------- | ------------------------ | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `claims`          | texto                    | `any`       | Quais bases podem ser invadidas: `any`, `unclaimed` ou `claimed`                                                                                                      |
| `minScore`        | número, 0 ou mais        | `40`        | Uma base com pontuação menor não pode ser invadida, e um alvo `base` não produz nada                                                                                  |
| `fullScore`       | número, 0 ou mais        | `0`         | A pontuação em que a lista inteira de ondas é usada. Uma pontuação menor reduz o número de invasores na mesma proporção, até pelo menos um. `0` desliga a escala      |
| `radius`          | int, 16 a 128            | `48`        | O alcance da base em blocos. Um cluster grande pode torná-lo maior                                                                                                    |
| `weights`         | objeto                   | abaixo      | Os pontos que cada sinal dá à pontuação                                                                                                                               |
| `weights.bed`     | número, 0 ou mais        | `20`        | Uma cama no cluster                                                                                                                                                   |
| `weights.spawn`   | número, 0 ou mais        | `10`        | Um ponto de spawn no cluster. Uma cama definida como spawn dá os dois                                                                                                 |
| `weights.chest`   | número, 0 ou mais        | `3`         | Cada contêiner aberto com nove slots ou mais, até 8 por coluna de chunks                                                                                              |
| `weights.placed`  | número, 0 ou mais        | `0.05`      | Cada bloco colocado por um jogador, até 4000 por coluna de chunks                                                                                                     |
| `weights.minutes` | número, 0 ou mais        | `0.5`       | Cada minuto que um jogador passou ali, até 60 por coluna de chunks. Jogadores no modo criativo ou espectador não contam, veja `creative`                              |
| `weights.claim`   | número, 0 ou mais        | `10`        | Cada chunk que o dono reivindicou com claims RDPL, até 100. Um peso `0` desliga este sinal                                                                            |
| `decayDays`       | número, 0 ou mais        | `0`         | Dias em que o que uma coluna de chunks registrou se desfaz até zero. `0` nunca se desfaz                                                                              |
| `cellFloor`       | número                   | `1`         | Uma coluna de chunks com esta pontuação ou menos nunca entra em um cluster                                                                                            |
| `cellCap`         | int, 100 ou mais         | `20000`     | Quantas colunas de chunks o registro guarda. No limite, as mais antigas e de menor pontuação são descartadas                                                          |
| `creative`        | booleano                 | `false`     | `true`: o tempo gasto por jogadores no modo criativo conta. `false`: não conta                                                                                        |
| `chance`          | número, 0 a 1            | `1`         | A chance de que um relógio de invasão do [ambiente](06-the-world-1.md#ambientes) inicie a invasão quando ela vence. Um presságio ou um comando sempre a inicia        |
| `rollEvery`       | int, 20 ou mais          | `6000`      | Ticks até que um jogador cuja rolagem falhou seja rolado de novo                                                                                                      |
| `cooldown`        | int, 0 ou mais           | `0`         | Ticks depois que uma invasão termina em um dono antes que outra possa começar nele. `0` é nenhum                                                                      |
| `onlineOnly`      | booleano                 | `true`      | `true`: uma invasão só começa enquanto o dono ou um membro estiver online. `false`: uma invasão começa estando ou não alguém online                                   |
| `share`           | booleano                 | `false`     | Quando `false`, um jogador só pode invadir uma base que possui ou da qual é membro. Quando `true`, a base encontrada perto dele é invadida, seja quem for o dono      |
| `loss`            | texto                    | `defenders` | `defenders` perde a invasão quando nenhum defensor está ao alcance por `loseGrace`. `none` nunca a perde, então ela termina só com vitória ou com `timeout`           |
| `loseGrace`       | int, 20 ou mais          | `600`       | Ticks sem defensor ao alcance, depois da primeira onda, antes que a invasão seja perdida                                                                              |
| `rewardAll`       | booleano                 | `false`     | `true`: `points` e `loot` vão a todo jogador ao alcance, e não só aos defensores. `false`: vão só aos defensores                                                      |
| `onLogoff`        | texto                    | `pause`     | Quando nenhum defensor está online: `pause` segura a invasão por `logoffGrace`, `continue` a mantém rodando, `end` a para na hora. Uma parada paga e não executa nada |
| `logoffGrace`     | int, 20 ou mais          | `1200`      | Ticks que uma invasão pausada espera por um defensor antes de parar                                                                                                   |
| `follow`          | booleano                 | `true`      | `true`: para uma invasão `player`, o centro da invasão se move atrás do jogador. `false`: o centro fica onde foi definido                                             |
| `hostileToAll`    | booleano                 | `true`      | `true`: os invasores também atacam jogadores que não são defensores, quando os veem. `false`: os invasores atacam só os defensores                                    |
| `insideSpawn`     | booleano                 | `false`     | `true`: adiciona uma última tentativa de gerar uma onda no centro quando os dois anéis não acham lugar. `false`: essa tentativa não é feita                           |
| `breakClaimed`    | texto                    | `protect`   | `protect` deixa as portas em terreno reivindicado de pé. `allow` deixa os invasores quebrá-las onde a claim é do dono da invasão, ainda sujeito a `mobGriefing`       |
| `breakable`       | lista de nomes de blocos | nenhum      | Blocos que os invasores quebram além das portas de madeira. Um alçapão aberto não é quebrado. Um nome que nada registra é descartado                                  |

---

## Cartas

*modos de jogo*

`<namespace>/cards/*.json`

O nome do arquivo é você quem escolhe, apenas a pasta é lida, e vários arquivos se acumulam. Cada arquivo é uma regra, e o seu id é `<namespace>:<file name>`. Uma regra espera um gatilho, verifica o seu `when` e mostra uma carta ao seu público; ela pode também executar uma função. Nada precisa estar no cliente: um jogador sem o mod recebe uma carta de canto como linhas de chat e uma carta central como um título.

Toda mensagem que este mod diz por conta própria é uma regra integrada, listada abaixo. Um pacote muda uma escrevendo um arquivo com esse id, `rdpl/cards/<name>.json`, que não precisa de gatilho: o que ele deixar de fora permanece como é hoje, e `{text}` representa a mensagem que o mod teria dito. Um pacote que não escreve nenhuma delas vê todas as mensagens como antes.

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

O segundo arquivo, salvo como `rdpl/cards/gate_blocked.json`, transforma a linha vermelha da barra de ação que uma passagem fechada mostra em uma carta com um ícone e uma segunda linha, e a mostra no máximo uma vez a cada trinta segundos.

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

O terceiro saúda um jogador na primeira entrada com uma carta central sem painel por trás, apenas o seu texto e a sombra do texto, desenhados na fonte própria do pacote.

### Gatilhos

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

`login` dispara a cada login, `first_join` só no primeiro. O comando `/rdplserver card mypack:found Steve item=Ruby value=50` mostra a segunda carta, com `{item}` e `{value}` preenchidos a partir dos pares `key=value`.

| Gatilho              | Precisa de                  | Dispara quando                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| -------------------- | --------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `command`            | nada                        | `/rdplserver card <rule> [players]` é executado. O comando ignora `when`, `repeat` e `cooldown`, e ainda executa `runs`. Qualquer regra pode ser mostrada assim, seja qual for o seu gatilho                                                                                                                                                                                                                                                                                                  |
| `first_join`         | nada                        | Um jogador entra no mundo pela primeira vez                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `login`              | nenhum                      | Um jogador entra no jogo, sempre e não só na primeira vez. `runs` roda como para qualquer outro gatilho                                                                                                                                                                                                                                                                                                                                                                                       |
| `dimension_enter`    | `dimension`                 | Um jogador chega a essa dimensão                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `biome_enter`        | `biomes`                    | Um jogador entra em um desses biomas vindo de outro lugar                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `structure_enter`    | `structures`                | Um jogador entra em uma dessas estruturas, ou em um lote de vila `plot:<id>`, vindo de fora dela                                                                                                                                                                                                                                                                                                                                                                                              |
| `cave_region_enter`  | `caveRegions`               | Um jogador entra em uma dessas regiões de caverna vindo de fora dela                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `advancement`        | `advancement`               | Um jogador obtém esse avanço                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `time_of_day`        | `time`                      | O relógio do dia passa por esse tick, `0` a `23999` na mesma escala de `time.windows`, ajustada ao `dayLength` da dimensão, enquanto há jogadores na dimensão. Uma dimensão com `fixedTime` nunca o dispara. Um relógio ajustado por comando ou por uma cama não conta                                                                                                                                                                                                                        |
| `day`                | nada, ou `day`              | Um novo dia começa na dimensão; com `day`, apenas esse dia                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `craft`              | `item`                      | Um jogador fabrica esse item                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `pickup`             | `item`                      | Um jogador pega esse item                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `consume`            | `item`                      | Um jogador termina de usar esse item, como comer, beber ou terminar uma poção                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `use`                | `item`                      | Um jogador clica com o botão direito com esse item na mão, no ar ou em um bloco. Um clique em um bloco pode disparar duas vezes, uma para o bloco e outra para o item                                                                                                                                                                                                                                                                                                                         |
| `smelt`              | `item`                      | Um jogador retira esse item de uma fornalha                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `toss`               | `item`                      | Um jogador larga esse item                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `harvest`            | nada, ou `item`             | Um jogador colhe uma plantação madura com clique direito, veja Colheita com clique direito. Com `item`, só o item dessa plantação, como `minecraft:wheat`                                                                                                                                                                                                                                                                                                                                     |
| `trade`              | nada, ou `item`             | Um jogador completa uma troca com um aldeão. Com `item`, só uma troca que entrega esse item                                                                                                                                                                                                                                                                                                                                                                                                   |
| `eat`                | nada, ou `item`             | Um jogador termina de comer um alimento. Com `item`, só esse alimento                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `carry`              | nada, ou `item`             | Um jogador pega um bloco ou mob com as regras de transporte, ou o coloca no chão. `change` diz qual: `enter` (o padrão) para pegar, `leave` para colocar no chão, `both` para ambos. Com `item`, só um bloco desse item; um mob carregado não tem nenhum                                                                                                                                                                                                                                      |
| `player_hurt_entity` | nada, ou `entity`, `rank`   | Um jogador fere uma entidade viva, mostrado a esse jogador. Com `entity`, só essa entidade ou tipo; com `rank`, só um mob desse rank. Dispara a cada ataque que não é bloqueado por invulnerabilidade, então use `cooldown` ou `repeat` para evitar que se repita                                                                                                                                                                                                                             |
| `entity_hurt_player` | nada, ou `entity`, `rank`   | Uma entidade fere um jogador, mostrado ao jogador ferido. `entity` e `rank` descrevem o atacante. Valem as mesmas regras sobre repetição                                                                                                                                                                                                                                                                                                                                                      |
| `kill`               | `entity` ou `entities`      | Um jogador mata uma dessas entidades, ou a `count`ª delas. `killedBy` não é lido para ela. `damageType` e `rank` a restringem, e `at` escolhe onde `when` é julgado                                                                                                                                                                                                                                                                                                                           |
| `raid_won`           | nada, ou `raid`             | Uma invasão é vencida, uma vez para cada jogador ao alcance. Com `raid`, só essa invasão o dispara                                                                                                                                                                                                                                                                                                                                                                                            |
| `raid_lost`          | nada, ou `raid`             | Uma invasão é perdida, uma vez para cada jogador ao alcance. Com `raid`, só essa invasão o dispara                                                                                                                                                                                                                                                                                                                                                                                            |
| `raid_start`         | nada, ou `raid`             | Uma invasão começa, uma vez para cada jogador ao alcance. Com `raid`, só essa invasão a dispara                                                                                                                                                                                                                                                                                                                                                                                               |
| `raid_wave`          | nada, ou `raid`             | Uma onda de uma invasão chega, uma vez para cada jogador ao alcance. Com `raid`, só essa invasão a dispara                                                                                                                                                                                                                                                                                                                                                                                    |
| `dialog_pick`        | nada, ou `dialog`           | Um jogador escolhe uma resposta em um diálogo, mostrado a esse jogador. Com `dialog`, só uma escolha nesse diálogo a dispara                                                                                                                                                                                                                                                                                                                                                                  |
| `data_change`        | nada, ou `data`             | Um valor sincronizado muda, mostrado a cada jogador online que ele alcança: esse jogador, para o valor de um jogador; os membros online de uma equipe, para o valor de uma equipe; todo jogador online, para o valor do mundo. Com `data`, só uma mudança desse valor a dispara. Dispara no tick seguinte à mudança, então uma regra cujo `sets` muda o valor que ela observa dispara de novo no tick seguinte, nunca no mesmo                                                                |
| `respawn`            | nada                        | Um jogador renasce após morrer                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `death`              | nada, ou `killedBy`, `rank` | Um jogador morre. Com `killedBy`, só uma morte causada por uma dessas entidades; com `rank`, só uma causada por um mob desse nível                                                                                                                                                                                                                                                                                                                                                            |
| `y_level`            | `below` ou `above`          | Um jogador desce abaixo ou sobe acima dessa altura                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `play_time`          | `minutes`                   | O tempo de um jogador no mundo atinge esse número de minutos, contado a partir do fechamento da introdução do mundo, ou da entrada quando nenhuma introdução é mostrada a ele                                                                                                                                                                                                                                                                                                                 |
| `roll`               | nada, ou `roll`             | Um jogador rola com `/rdplserver game` ou com um item com `rolls`. Com `roll`, só essa rolagem a dispara, e `atLeast` e `atMost` limitam o total                                                                                                                                                                                                                                                                                                                                              |
| `order_done`         | nada, ou `order`            | Uma ordem de trabalho é cumprida, uma vez para cada jogador que ela recompensa. Com `order`, só uma ordem com essa palavra de `sign` a dispara                                                                                                                                                                                                                                                                                                                                                |
| `downed`             | nada                        | Um membro de um lado com `down` fica caído em vez de morrer                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `revived`            | nada                        | Um colega reanima um jogador caído. O cartão vai para o jogador reanimado                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `score`              | `objective`                 | A pontuação de um jogador nesse objetivo atinge `score`                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `portway_activate`   | nada                        | Um jogador ativa uma rota clicando nela com o botão direito. `portway` ou `network` a limita a uma                                                                                                                                                                                                                                                                                                                                                                                            |
| `portway_travel`     | nada                        | Uma viagem passou por todas as verificações e está prestes a acontecer, antes de o jogador se mover                                                                                                                                                                                                                                                                                                                                                                                           |
| `portway_arrive`     | nada                        | Um jogador chegou por uma rota                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `portway_refused`    | nada                        | Uma rota ou um item de viagem manda um jogador de volta. `reason` diz o motivo                                                                                                                                                                                                                                                                                                                                                                                                                |
| `portway_paid`       | nada                        | Uma viagem cobrou um preço que não era zero                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `portway_forget`     | nada                        | Uma parada sai da lista de um jogador, porque ele a esqueceu, um comando a removeu ou a rota sumiu                                                                                                                                                                                                                                                                                                                                                                                            |
| `portway_bind`       | nada                        | Um jogador liga um item de viagem a uma rota                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `rocket_launch`      | nada, ou `entity`           | Um foguete (Galacticraft, Extra Planets ou GalaxySpace) decola para o espaço uma vez: um voo do controlador de lançamento (para outra dimensão ou a mesma) que nenhum portão, verificação de tier ou script barrou, ou um voo para o mapa de planetas. Mostrado a cada jogador a bordo; um foguete sem tripulação não mostra nada. Com `entity`, só esse foguete                                                                                                                              |
| `rocket_land`        | nada, ou `entity`           | Um foguete (Galacticraft, ExtraPlanets ou GalaxySpace) desce em uma plataforma de pouso depois de um voo, mostrado a cada jogador a bordo. Um foguete apenas colocado em uma plataforma ou carregado com o mundo não o dispara                                                                                                                                                                                                                                                                |
| `portal_lit`         | nada, ou `portal`           | Um jogador acende uma moldura de portal de dimensão com o seu isqueiro. `portal` limita a regra ao bloco de portal com esse id. Acender por fluido não tem jogador, então não mostra carta                                                                                                                                                                                                                                                                                                    |
| `portal_travel`      | nada, ou `portal`           | Um jogador está prestes a atravessar um bloco de portal de dimensão, antes que a dimensão mude                                                                                                                                                                                                                                                                                                                                                                                                |
| `gate_unlock`        | nada, ou `gate`             | Um portão se abre para um jogador, por uma carta, um comando, um item ou um script. `gate` limita a um portão, pela chave ou pelo nome do arquivo                                                                                                                                                                                                                                                                                                                                             |
| `gate_refused`       | nada, ou `gate`             | Um portão devolve um jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `gate_spent`         | nada, ou `gate`             | O tempo de permanência de um jogador em um portão se esgota, ou ele tenta entrar depois que isso aconteceu. Veja `stayMinutes`                                                                                                                                                                                                                                                                                                                                                                |
| `hearts_change`      | nada, `reward` ou `loss`    | Uma recompensa ou perda de corações é concedida a um jogador. `reward` corresponde ao `id` da entrada, `loss` é `true` para uma perda e `false` para uma recompensa                                                                                                                                                                                                                                                                                                                           |
| `exposure_level`     | nada, ou `exposure`         | O nível de um jogador em um perigo muda, para cima ou para baixo. Com `exposure`, só esse perigo; com `level`, só uma mudança que chegue a esse nível. A primeira verificação após a entrada nunca a dispara                                                                                                                                                                                                                                                                                  |
| `round_start`        | nada                        | Uma rodada começa, depois da contagem: uma vez para cada jogador, ou uma vez para a `audience`. Vale tanto depois de uma redefinição quanto de `/rdplserver round start`                                                                                                                                                                                                                                                                                                                      |
| `round_end`          | nada                        | Uma rodada termina, por qualquer motivo, depois que a sua classificação é definida: uma vez para cada jogador online, ou uma vez para a `audience`. `objective` limita a regra à rodada de um único arquivo de placar. `{winner}` guarda o nome de exibição do lado ou do jogador sozinho no topo do objetivo desse arquivo de placar, e fica vazio quando a maior pontuação está empatada (um empate de `tiebreak` não o preenche), quando ninguém pontuou ou quando a rodada foi reiniciada |
| `team_joined`        | nada, ou `team`             | Um jogador entra em uma equipe do pacote, por escolha (inclusive sorteio), votação ou comando. `team` limita a um id de equipe. `{team}` e `{teamName}` guardam a equipe em que entrou                                                                                                                                                                                                                                                                                                        |
| `team_left`          | nada, ou `team`             | Um jogador deixa uma equipe, passa para outra ou é liberado de uma equipe sorteada quando o sorteio é refeito. `team` limita à equipe deixada. `{team}` e `{teamName}` guardam a equipe deixada                                                                                                                                                                                                                                                                                               |
| `turn_start`         | nada, `group` ou `team`     | Um turno começa, mostrado a cada jogador do grupo cuja vez é. `group` limita a um grupo (um id de equipe, uma tag de mob ou um id de entidade de mob), `team` a jogadores de uma equipe do placar                                                                                                                                                                                                                                                                                             |
| `board_won`          | nada, ou `game`             | Um jogo de tabuleiro termina com um vencedor, mostrado a cada jogador online que está do lado vencedor. Com `game`, só esse arquivo de jogo o dispara                                                                                                                                                                                                                                                                                                                                         |
| `board_lost`         | nada, ou `game`             | Um jogo de tabuleiro termina com um vencedor, mostrado a cada jogador online que está do lado perdedor. Com `game`, só esse arquivo de jogo o dispara                                                                                                                                                                                                                                                                                                                                         |
| `board_drawn`        | nada, ou `game`             | Um jogo de tabuleiro termina empatado, mostrado a cada jogador online de qualquer um dos lados. Com `game`, só esse arquivo de jogo o dispara                                                                                                                                                                                                                                                                                                                                                 |
| `board_move`         | nada, ou `game`             | Uma jogada é feita em um jogo de tabuleiro, mostrada a cada jogador online que está do lado que jogou. Uma jogada do computador não mostra para ninguém. Com `game`, só esse arquivo de jogo o dispara                                                                                                                                                                                                                                                                                        |
| `turn_end`           | nada, `group` ou `team`     | Um turno termina, seja porque o tempo acabou, foi passado ou deixou o grupo vazio, mostrado a cada jogador do grupo cuja vez era. Filtra como `turn_start`                                                                                                                                                                                                                                                                                                                                    |
| `environment_change` | nada, ou `environment`      | Um ambiente é ativado em uma dimensão, por um comando ou uma estação, ou `default` volta: uma vez para cada jogador lá, ou uma vez para a `audience`. Com `environment`, só esse ambiente. Com `when` definido como `leave`, dispara quando um ambiente é desativado, e `both` dispara em qualquer um dos dois casos. Carregar um mundo salvo nunca o dispara                                                                                                                                 |
| `structure_respawn`  | nada, ou `structures`       | Uma estrutura que renasce é reiniciada. Mostrada a cada jogador a até `radius` blocos da sua origem, `32` por padrão. Com `structures`, só essas estruturas, pela chave                                                                                                                                                                                                                                                                                                                       |
| `worn`               | `when.worn`                 | Não é um momento, mas um medidor: enquanto um jogador veste o item de `when.worn`, a carta é mostrada de novo a ele a cada `every` ticks. Veja abaixo. Uma regra sem `when.worn` é pulada, e o log avisa                                                                                                                                                                                                                                                                                      |

Uma carta `hearts_change` dispara depois que uma recompensa ou perda de corações é concedida:

```json
{
  "trigger": "hearts_change",
  "reward": "nether_brave",
  "loss": false,
  "title": "A stronger heart"
}
```

Uma carta `rocket_land` dispara quando um foguete desce em uma plataforma:

```json
{
  "trigger": "rocket_land",
  "entity": "galacticraftcore:rocket_t1",
  "title": "Welcome back to the ground"
}
```

Os níveis de perigo são lidos a cada varredura, então uma carta de `exposure_level` dispara dentro do `scanInterval` do perigo após a mudança.

Bioma, estrutura, altura, tempo de jogo e pontuação são verificados uma vez por segundo para cada jogador, e disparam na mudança de fora para dentro, nunca na primeira verificação após uma entrada. Uma regra `time_of_day` ou `day` cujo público não seja `player` dispara uma vez para a dimensão, em vez de uma vez para cada jogador nela.

Uma carta que dispara enquanto um jogador ainda tem a introdução do mundo aberta espera e é mostrada quando a introdução fecha, seja qual for o seu gatilho, inclusive o `command`. Ela é descartada se o jogador sair antes disso.

Uma regra `worn` é um medidor ao vivo, para uma barra de durabilidade ou uma linha de estado. A cada `every` ticks ela olha cada jogador e, para quem veste o item de `when.worn`, mostra a carta só para esse jogador, qualquer que seja o `audience`. Ela não aparece enquanto o jogador tem a introdução do mundo aberta. O resto de `when` e `dimension` ainda precisa valer. `repeat` e `cooldown` não têm sentido para um medidor, e o log avisa quando são definidos; `sets` e `runs` rodam a cada atualização. Vestido quer dizer em um slot de armadura, ou em um slot de Baubles quando o Baubles está instalado. O texto da carta pode usar `{worn}`, o nome do item, `{percent}`, a durabilidade restante de 0 a 100, `{left}`, os usos restantes, `{max}`, a durabilidade total, e `{bar}`, um medidor de dez caracteres `|` para o que resta e `.` para o que foi usado. Um item sem durabilidade mostra 100 por cento, 0 em `{left}` e `{max}`, e uma barra cheia. Com `style` `bar`, a linha se substitui na barra de ação.

```json
{
  "trigger": "worn",
  "when": { "worn": "minecraft:iron_helmet" },
  "every": 40,
  "style": "bar",
  "lines": ["{worn} {bar} {percent}%"]
}
```

### Configurações de gatilhos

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

| Configuração         | Tipo                                          | Padrão              | O que faz                                                                                                                                                                                                                                                                                                                                                                             |
| -------------------- | --------------------------------------------- | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `trigger`            | texto                                         | nenhum, obrigatório | Um dos gatilhos acima. Uma regra integrada não usa nenhum                                                                                                                                                                                                                                                                                                                             |
| `dimension`          | texto                                         | nenhum              | Um id de dimensão como `-1`, ou o seu nome como `the_nether`. Para `dimension_enter` é a dimensão em que se entra; para todos os outros gatilhos limita a regra aos jogadores nessa dimensão                                                                                                                                                                                          |
| `biomes`             | lista                                         | nenhum              | Nomes de biomas como `minecraft:desert`, ou `#TYPE` para um tipo de bioma do Forge como `#SNOWY`                                                                                                                                                                                                                                                                                      |
| `structures`         | lista                                         | nenhum              | `Village`, `Temple`, `Mansion`, `Monument`, `Mineshaft`, `Stronghold`, `Fortress` ou `EndCity`, ou o nome de uma estrutura que um pacote posiciona por meio de `structures`, que conta dentro de `radius` de onde foi posicionada. `plot:<id>` é um lote de vila de um pacote, como `plot:mypack:smithy`, e conta enquanto o jogador está sobre a área desse lote, sem usar `radius`  |
| `radius`             | int                                           | `32`                | Que proximidade conta como dentro de uma estrutura do próprio pacote                                                                                                                                                                                                                                                                                                                  |
| `caveRegions`        | lista                                         | nenhum              | Nomes de regiões de caverna como `mypack:glowdeep`, para `cave_region_enter`. Um nome sem namespace recebe o da própria regra                                                                                                                                                                                                                                                         |
| `advancement`        | texto                                         | nenhum              | O id do avanço                                                                                                                                                                                                                                                                                                                                                                        |
| `item`               | texto                                         | nenhum              | O item, escrito como em outros lugares de um pacote, como `minecraft:diamond_sword`                                                                                                                                                                                                                                                                                                   |
| `entity`             | texto                                         | nenhum              | O id da entidade, como `minecraft:zombie`. Para `rocket_launch` e `rocket_land` é o id da entidade do foguete, como `galacticraftcore:rocket_t1`. Para `player_hurt_entity` e `entity_hurt_player` é opcional e também aceita `#monster`, `#creature`, `#ambient` e `#water_creature`                                                                                                 |
| `count`              | int                                           | `1`                 | Para `kill`: quantas mortes são necessárias. A contagem recomeça depois que a regra dispara                                                                                                                                                                                                                                                                                           |
| `rank`               | texto                                         | nenhum              | Para `kill`, `player_hurt_entity` e `entity_hurt_player`: só conta um mob que tirou este nível de mob. Um nome simples recebe o namespace da carta                                                                                                                                                                                                                                    |
| `entities`           | lista                                         | nenhum              | Para `kill`: mais entidades, somadas a `entity`. Cada uma é um id, um tipo (`#monster`, `#creature`, `#ambient`, `#water_creature`), `team:<team>` para um membro de uma equipe do placar, ou `tag:<tag>` para uma entidade com essa tag de comando. `entity` aceita as mesmas formas. Uma regra cujos `entity` e `entities` não dão nada utilizável é ignorada, e o log informa isso |
| `killedBy`           | texto ou lista                                | nenhum              | Para `death`: o assassino precisa ser um destes, escrito como `entities`. Uma regra que o cita mas não dá nada utilizável é ignorada e o log avisa                                                                                                                                                                                                                                    |
| `includeVariants`    | boolean                                       | `false`             | `true`: uma variante de entidade conta como a entidade vanilla ou de mod em que se baseia, em `entity`, `entities` e `killedBy`. `false`: só conta o id exato                                                                                                                                                                                                                         |
| `at`                 | texto                                         | `killer`            | Para `kill`: `killer` avalia `when` onde o jogador está, `victim` onde o mob morreu                                                                                                                                                                                                                                                                                                   |
| `damageType`         | texto ou lista                                | nenhum              | Para `kill`: só conta uma morte causada por um destes nomes de fonte de dano, como `arrow` ou `fireworks`                                                                                                                                                                                                                                                                             |
| `raid`               | texto                                         | nenhum              | Para `raid_won` e `raid_lost`: a chave de registro da invasão. Vazio significa qualquer invasão                                                                                                                                                                                                                                                                                       |
| `below`, `above`     | int                                           | nenhum              | Para `y_level`: a altura abaixo ou acima da qual ir                                                                                                                                                                                                                                                                                                                                   |
| `time`               | int                                           | `0`                 | Para `time_of_day`: o tick do dia                                                                                                                                                                                                                                                                                                                                                     |
| `day`                | int                                           | nenhum              | Para `day`: o único dia em que disparar. Sem ele, todo dia                                                                                                                                                                                                                                                                                                                            |
| `minutes`            | int                                           | nenhum              | Para `play_time`                                                                                                                                                                                                                                                                                                                                                                      |
| `roll`               | texto                                         | nenhum              | Para `roll`: `coin`, uma notação como `2d6` (`d6` e `1d6` são iguais) ou o nome de um dado ou baralho de um pacote. Sem ele, toda rolagem dispara a regra                                                                                                                                                                                                                             |
| `drew`               | texto                                         | nenhum              | Para `roll`: o texto da carta que a compra do baralho precisa ter tirado, exatamente como o baralho a lista. Sem ele, qualquer carta, e qualquer rolagem que não seja compra de baralho, dispara a regra. Com ele, só a compra dessa carta dispara                                                                                                                                    |
| `order`              | texto                                         | nenhum              | Para `order_done`: a palavra de `sign` da ordem. Sem ela, toda ordem cumprida dispara a regra                                                                                                                                                                                                                                                                                         |
| `reward`             | texto                                         | nenhum              | Para `hearts_change`: o `id` da recompensa ou perda de corações. Sem ele, toda concessão dispara a regra                                                                                                                                                                                                                                                                              |
| `loss`               | true ou false                                 | nenhum              | Para `hearts_change`: `true` dispara só para uma perda, `false` só para uma recompensa. Sem ele, os dois disparam                                                                                                                                                                                                                                                                     |
| `exposure`           | texto                                         | nenhum              | Para `exposure_level`: o nome do arquivo do perigo em `exposures`. Sem ele, todo perigo dispara a regra                                                                                                                                                                                                                                                                               |
| `level`              | int                                           | nenhum              | Para `exposure_level`: dispara só quando o nível do jogador passa a ser este; `0` significa que ele não está mais exposto. Sem ele, toda mudança dispara                                                                                                                                                                                                                              |
| `environment`        | texto                                         | nenhum              | Para `environment_change`: o nome do ambiente que foi ativado, como `night`, ou `default`. Sem ele, todo ambiente que é ativado dispara a regra                                                                                                                                                                                                                                       |
| `change`             | texto                                         | `enter`             | Para `environment_change`: `enter` dispara quando um ambiente liga, `leave` quando um desliga, `both` em qualquer dos dois casos                                                                                                                                                                                                                                                      |
| `atLeast`, `atMost`  | int                                           | nenhum              | Para `roll`: o menor e o maior total que dispara a regra. Uma moeda conta 1 para cara e 0 para coroa; um dado ou baralho de um pacote, a posição do resultado no seu arquivo, a partir de 1                                                                                                                                                                                           |
| `scoreOf`            | texto                                         | `player`            | Para `score`: `team` lê a linha da equipe do jogador em vez da linha própria dele                                                                                                                                                                                                                                                                                                     |
| `objective`, `score` | texto, int                                    | nenhum, `1`         | Para `score`: o objetivo e o valor a atingir. Para `round_end`, só `objective` limita a regra a um arquivo de placar                                                                                                                                                                                                                                                                  |
| `every`              | int, ticks                                    | `40`                | Para `worn`: ticks entre as atualizações do medidor. Um valor que não é múltiplo de 20 é arredondado para cima, até o próximo, e o log avisa. O menor é `20`                                                                                                                                                                                                                          |
| `portway`            | texto                                         | nenhum              | Nos gatilhos `portway_*`: o id de bloco da rota, como `mypack:northgate`. Sem ele, qualquer rota                                                                                                                                                                                                                                                                                      |
| `portal`             | texto                                         | nenhum              | Para `portal_lit` e `portal_travel`: o id do bloco do portal, como `mypack:ember_portal`. Sem ele, qualquer portal                                                                                                                                                                                                                                                                    |
| `gate`               | texto                                         | nenhum              | Para `gate_unlock`, `gate_refused` e `gate_spent`: a chave do portão, como `mypack:ember`, ou o nome do seu arquivo. Sem ele, qualquer portão                                                                                                                                                                                                                                         |
| `group`              | texto                                         | nenhum              | Para `turn_start` e `turn_end`: o grupo do turno, um id de equipe, uma tag de mob ou um id de entidade de mob. Sem ele, todo grupo dispara a regra                                                                                                                                                                                                                                    |
| `game`               | texto                                         | nenhum              | Para `board_won`, `board_lost`, `board_drawn` e `board_move`: o nome do arquivo do jogo, como `chess`. Sem ele, todo jogo dispara a regra                                                                                                                                                                                                                                             |
| `team`               | texto                                         | nenhum              | Para `team_joined` e `team_left`: o id da equipe. Para `turn_start` e `turn_end`: a equipe do placar em que o jogador precisa estar. Sem ela, qualquer equipe                                                                                                                                                                                                                         |
| `network`            | texto                                         | nenhum              | Nos gatilhos `portway_*`: a rede da rota. Sem ela, qualquer rede                                                                                                                                                                                                                                                                                                                      |
| `reason`             | texto                                         | nenhum              | Em `portway_refused`: `gate`, `dimension`, `cost`, `cooldown`, `nowhere`, `network`, `travel` ou `item`. Em `portway_forget`: `gone`, `player` ou `command`. Sem ele, qualquer motivo                                                                                                                                                                                                 |
| `requires`           | lista de ids de mods ou namespaces de pacotes | nenhum              | O arquivo é ignorado a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                              |

### Quando

*cartas*

`when` contém condições que devem ser todas verdadeiras no momento em que o gatilho dispara.

```json
{ "when": { "season": ["winter", "spring"], "dimension": "rdpl:overworldlike", "worn": "mypack:miner_helmet", "data": { "name": "quest.stage", "atLeast": 2 } } }
```

```json
{ "when": { "dimensionIs": ["the_nether"], "structures": ["Fortress"], "gate": ["nether_pass"], "tag": ["scout"], "noTag": ["banned"], "holds": { "item": "minecraft:torch", "count": 4 } } }
```

| Configuração                | Tipo            | O que verifica                                                                                                                                                                                                                                                                                                     |
| --------------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `biomes`                    | lista           | O jogador está em um destes biomas, escritos como no gatilho                                                                                                                                                                                                                                                       |
| `environments`              | lista           | Um destes ambientes está ativo na dimensão do jogador, `default` incluído                                                                                                                                                                                                                                          |
| `season`                    | lista           | A dimensão está em uma destas estações pelo relógio das estações, mesmo que um ambiente tenha sido trocado à mão. O nome de uma estação é o primeiro nome de ambiente de uma entrada de `order` das estações                                                                                                       |
| `dimension`                 | texto           | A dimensão cuja estação `season` lê, um nome do registro de dimensões como `rdpl:overworldlike`. Sem ele, vale a dimensão do jogador                                                                                                                                                                               |
| `dimensionIs`               | lista           | O jogador está em uma destas dimensões, cada uma um id de dimensão como `-1` ou um nome como `the_nether`. `dimension` só escolhe o relógio de estações, então este é o teste de onde o jogador está                                                                                                               |
| `structures`, `radius`      | lista, int      | O jogador está dentro de uma destas estruturas, escrita como na configuração `structures` de uma carta. `radius` (padrão `32`) é o quão perto conta como estar dentro da estrutura própria de um pacote                                                                                                            |
| `caveRegions`               | lista           | O jogador está em uma destas regiões de caverna, como `mypack:glowdeep`. Um nome sem namespace recebe o do próprio arquivo                                                                                                                                                                                         |
| `gate`                      | lista           | Todo portão citado, pela chave ou pelo nome do arquivo, está aberto para o jogador. Um portão que não existe conta como fechado                                                                                                                                                                                    |
| `tag`                       | lista           | O jogador tem todas estas tags de placar, como definidas com `/tag`                                                                                                                                                                                                                                                |
| `noTag`                     | lista           | O jogador não tem nenhuma destas tags de placar                                                                                                                                                                                                                                                                    |
| `holds`                     | objeto          | O jogador segura o item em qualquer das mãos: `{ "item": "minecraft:diamond", "count": 2 }`. `item` é escrito como em qualquer outro lugar do pacote, `count` tem padrão `1` e é quantos a pilha precisa ter                                                                                                       |
| `timeFrom`, `timeTo`        | int             | O relógio do dia está dentro desta janela, que pode passar da meia-noite, como `13000` a `1000`. O relógio segue o `dayLength` e o `fixedTime` da dimensão                                                                                                                                                         |
| `dayAtLeast`                | int             | O número do dia é pelo menos este                                                                                                                                                                                                                                                                                  |
| `advancement`               | texto           | O jogador tem este avanço                                                                                                                                                                                                                                                                                          |
| `portway`, `network`        | texto           | O jogador tem uma rota com esse id de bloco, ou dessa rede, na lista ou entre as globais. Qualquer um dos dois pode ser omitido                                                                                                                                                                                    |
| `via`                       | texto           | Só para uma regra `dimension_enter`: como o jogador chegou lá, `rocket`, `portal`, `portway` ou `command`. Uma mudança de dimensão que nada mais reivindica, como `/tp`, conta como `command`. Uma chegada em sobrevivência do GalaxySpace em Barnarda C também conta como `rocket`. Sem ele, qualquer forma conta |
| `gameMode`                  | texto           | O jogador está neste modo de jogo: `survival`, `creative`, `adventure` ou `spectator`                                                                                                                                                                                                                              |
| `notTeam`                   | texto ou lista  | O jogador não está em nenhuma destas equipes de placar                                                                                                                                                                                                                                                             |
| `anyTeam`                   | booleano        | `true`: o jogador está em alguma equipe de placar                                                                                                                                                                                                                                                                  |
| `team`                      | texto           | O jogador está nesta equipe do placar, ou em uma delas para uma lista                                                                                                                                                                                                                                              |
| `dietAtLeast`               | int             | As refeições lembradas do jogador têm pelo menos essa quantidade de comidas diferentes, ou, com `dietCount` `lifetime`, todas as comidas que o jogador já comeu (precisa de um arquivo de Variedade de comida)                                                                                                     |
| `dietCount`                 | texto           | `memory` (padrão) ou `lifetime`: o que `dietAtLeast` conta                                                                                                                                                                                                                                                         |
| `scoreOf`                   | texto           | `player` (padrão) ou `team`: de quem é a linha do objetivo que `scoreAtLeast` lê                                                                                                                                                                                                                                   |
| `objective`, `scoreAtLeast` | texto, int      | A pontuação do jogador no objetivo é pelo menos esta                                                                                                                                                                                                                                                               |
| `worn`                      | texto           | O jogador veste este item em um slot de armadura, ou em um slot de Baubles quando o Baubles está instalado. Escrito como item em outros lugares do pacote, como `minecraft:iron_helmet`. O gatilho `worn` precisa dele                                                                                             |
| `data`                      | objeto ou lista | Todas estas verificações de valor sincronizado valem. Veja [Dados sincronizados](05-creatures-and-hazards-1.md#dados-sincronizados)                                                                                                                                                                                |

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

Uma carta aceita os membros de script ao lado do seu `runs`, no mesmo objeto: `scriptFile` ou `script`, `args` e `include`. Um script de carta que devolve `"cancel"` interrompe a carta, e sua função não roda, já que na carta o script roda antes da função. O `when` da carta também aceita um membro `script`. Os membros de script estão descritos em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "runs": "mypack:gate_card",
  "scriptFile": "scripts/gate_card.js",
  "args": { "tier": 2 },
  "when": { "scriptFile": "scripts/gate_card_when.js" }
}
```

| Configuração | Tipo     | Padrão           | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ------------ | -------- | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `title`      | texto    | nenhum           | A primeira linha, desenhada maior em uma carta central                                                                                                                                                                                                                                                                                                                                                                                                          |
| `lines`      | lista    | nenhum           | Até dezesseis linhas. Uma regra precisa de um título ou de linhas, exceto uma integrada. `{player}`, `{dim}`, `{biome}`, `{day}`, `{team}` (o id da equipe do jogador no placar), `{teamName}` (o nome de exibição dela), `{score:<objective>}` (a pontuação do jogador, 0 se não tiver), e `{winner}` (o vencedor da rodada, vazio fora de `round_end`) são preenchidos; `{text}` é a mensagem integrada e, em uma linha própria, fornece todas as linhas dela |
| `style`      | texto    | `corner`         | `corner` é a carta no canto inferior direito que `saysCard` mostra; `center` é uma carta no meio da tela; `chat` são linhas de chat; `bar` é a barra de ação                                                                                                                                                                                                                                                                                                    |
| `icon`       | texto    | `saysIcon`       | Um item desenhado em uma carta de canto. Vazio não desenha nenhum                                                                                                                                                                                                                                                                                                                                                                                               |
| `color`      | texto    | `saysColor`      | A cor de fundo da carta em hexadecimal                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `image`      | texto    | `saysImage`      | Um PNG dos assets de cliente do pacote, esticado sobre a carta como fundo                                                                                                                                                                                                                                                                                                                                                                                       |
| `background` | booleano | `saysBackground` | `true`: desenha o painel, sua borda e a faixa de cor. `false`: remove o painel, sua borda e a faixa de cor; o texto mantém a sombra, e uma `image` ainda é desenhada                                                                                                                                                                                                                                                                                            |
| `font`       | texto    | `saysFont`       | A fonte em que o texto da carta é desenhado, como `namespace:name`. Vazio usa a fonte RDPL                                                                                                                                                                                                                                                                                                                                                                      |
| `sound`      | texto    | nenhum           | Identificador de som, como `minecraft:entity.player.levelup`, tocado para cada jogador a quem a carta é mostrada. Vazio não toca nenhum som                                                                                                                                                                                                                                                                                                                     |
| `ticks`      | int      | `0`              | Quanto tempo a carta permanece, incluindo o esmaecimento. `0` mantém o padrão `160`                                                                                                                                                                                                                                                                                                                                                                             |
| `audience`   | texto    | `player`         | Quem a vê: `player`, `everyone`, `dimension` (todos na dimensão do jogador) ou `team` (a equipe do placar do jogador)                                                                                                                                                                                                                                                                                                                                           |
| `repeat`     | texto    | `always`         | `always`, `once_per_player`, `once_per_world`, `once_per_session` (de novo depois que o jogador entra outra vez) ou `once_per_team` (uma vez para cada equipe do placar; um jogador sem equipe conta como a sua própria)                                                                                                                                                                                                                                        |
| `cooldown`   | int      | `0`              | Segundos antes de a regra disparar de novo para o mesmo jogador                                                                                                                                                                                                                                                                                                                                                                                                 |
| `runs`       | texto    | nenhum           | Uma função executada como o jogador quando a regra dispara                                                                                                                                                                                                                                                                                                                                                                                                      |
| `sets`       | objeto   | nenhum           | Valores sincronizados a definir para o jogador para quem a regra dispara, como `name: value`. Veja [Dados sincronizados](05-creatures-and-hazards-1.md#dados-sincronizados)                                                                                                                                                                                                                                                                                     |
| `worldSets`  | objeto   | nenhum           | Valores sincronizados a definir para o mundo inteiro, na mesma forma                                                                                                                                                                                                                                                                                                                                                                                            |
| `teamSets`   | objeto   | nenhum           | Valores sincronizados a definir para a equipe do jogador para quem a regra dispara, na mesma forma                                                                                                                                                                                                                                                                                                                                                              |
| `points`     | objeto   | nenhum           | `objective` e `amount` (padrão `1`): cada vez que a regra dispara, o jogador recebe `amount` no objetivo desse arquivo de placar, como acontece com um abate, então os totais das equipes, `endsAtScore` e uma rodada terminada se aplicam. Um objetivo que nenhum arquivo de placar mantém não paga nada                                                                                                                                                       |
| `loot`       | texto    | nenhum           | Uma tabela de loot sorteada para o jogador a quem a carta é mostrada, a cada vez que dispara. Vazio não sorteia nada                                                                                                                                                                                                                                                                                                                                            |
| `dialog`     | texto    | nenhum           | Para uma regra `dialog_pick`, um id de diálogo: só uma escolha nesse diálogo a dispara                                                                                                                                                                                                                                                                                                                                                                          |
| `data`       | texto    | nenhum           | Para uma regra `data_change`, um nome de valor sincronizado: só uma mudança desse valor a dispara. Um nome inválido ignora a regra                                                                                                                                                                                                                                                                                                                              |

Uma carta de canto vai para o chat quando `saysCard` for `false`. O que um jogador já viu é guardado com o jogador, de modo que sobrevive à morte e à passagem entre dimensões; `once_per_world` é guardado com o mundo.

`sets`, `teamSets` e `worldSets` são aplicados quando a regra dispara, depois que as suas condições passam e antes de a carta ser montada, então o próprio texto da carta já mostra os novos valores. `title` e `lines` podem mostrar um valor sincronizado com `{data:name|fallback}`, veja [Dados sincronizados](05-creatures-and-hazards-1.md#dados-sincronizados).

A fonte RDPL, `resourcedatapackloader:rdpl`, é a padrão para todo texto: cartas, mensagens de Says, as notas de boas-vindas e de espera, a introdução do mundo, e os menus, o chat, o HUD e as dicas do próprio jogo. Seus estilos negrito e itálico são `resourcedatapackloader:rdpl_bold` e `resourcedatapackloader:rdpl_italic`. As letras da mesa de encantamento continuam as do jogo.

O RDPL inclui estas fontes e caracteres. O `font` de uma carta, nota ou introdução pode nomear uma fonte RDPL pelo seu nome curto ou pelo id completo:

| Nome                                                  | O que desenha                                                                                                                                                                                                         |
| ----------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl` (ou `resourcedatapackloader:rdpl`)             | A fonte RDPL, com cirílico (U+0400 a U+04FF) e o alfabeto rúnico (U+16A0 a U+16F8)                                                                                                                                    |
| `rdpl_runic` (ou `resourcedatapackloader:rdpl_runic`) | Uma cifra de runas: as letras A a Z e a a z são desenhadas como runas, e todo outro caractere é desenhado na fonte RDPL. Um trecho em negrito é desenhado em `rdpl_runic_bold` e um em itálico em `rdpl_runic_italic` |
| Runas, U+16A0 a U+16F8                                | Escritas como os próprios caracteres rúnicos (ᚠ ᚢ ᚦ ᚨ ᚱ ᚲ), em qualquer texto que a fonte RDPL desenhe, chat incluído; trechos em negrito e itálico mantêm o seu estilo                                               |

Uma fonte de carta é um PNG em `assets/<namespace>/textures/font/<name>.png`, uma grade de 16 por 16 glifos disposta como o `ascii.png` do próprio jogo, e a carta é dimensionada pelas larguras de glifo lidas dele. Um `<name>_cyrillic.png` ao lado, a mesma grade contendo Unicode U+0400 a U+04FF, desenha cirílico; sem ele, o cirílico vem das páginas do próprio jogo. Um `<name>_runes.png`, a mesma grade contendo U+1600 a U+16FF, desenha runas da mesma forma. As versões 1.20.1 e 1.21.1 leem em vez disso uma definição de fonte em `assets/<namespace>/font/<name>.json`, cujo provedor `bitmap` pode apontar para o mesmo PNG, de modo que um pacote que inclua os dois arquivos desenha as mesmas letras nas três versões. `minecraft:default` nomeia a fonte do jogo. Uma fonte que nenhum pacote tenha recai na fonte do jogo, com um aviso em `rdpl.log`.

Um pacote muda a fonte RDPL incluindo o seu próprio `assets/resourcedatapackloader/textures/font/rdpl.png` (e `rdpl_bold.png`, `rdpl_italic.png` e as suas folhas `_cyrillic.png` e `_runes.png`), que a substitui em todo lugar, inclusive no texto do jogo. Um pacote que inclua `assets/minecraft/textures/font/ascii.png`, uma cópia da do vanilla por exemplo, dá essa fonte ao texto do próprio jogo, com cirílico e runas das páginas do jogo; o texto do próprio RDPL mantém a fonte RDPL a menos que `saysFont` seja `minecraft:default`.

Títulos e linhas de cartas, mensagens de Says e as notas de boas-vindas e de espera aceitam as marcas em linha da tabela em Introdução do mundo, Formatação de texto: negrito, itálico, negrito itálico, tachado, código, links e trechos rúnicos. Um trecho em negrito é desenhado no estilo `_bold` da fonte e um em itálico no seu estilo `_italic`; para uma fonte sem esse estilo, o trecho recebe o estilo negrito ou itálico do jogo, e a carta é dimensionada pelos trechos como desenhados. Jogadores sem o mod recebem as mesmas marcas como formatação de chat, e um trecho rúnico como as suas letras simples.

### Regras integradas

*cartas*

| Id                       | A mensagem                                                                               | De onde vem o texto                                                                                                                    |
| ------------------------ | ---------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:gate_unlocked`     | Uma passagem abre                                                                        | `unlockedMessage` em [Passagens](06-the-world-2.md#passagens)                                                                          |
| `rdpl:gate_blocked`      | Uma passagem fechada faz um jogador voltar, na barra de ação                             | `blockedMessage` em [Passagens](06-the-world-2.md#passagens)                                                                           |
| `rdpl:gate_stay`         | O tempo que resta na dimensão de uma passagem, na barra de ação                          | `stayMessage` em [Passagens](06-the-world-2.md#passagens)                                                                              |
| `rdpl:gate_expired`      | O orçamento de tempo de uma passagem se esgota, ou um jogador é mandado de volta por ele | `onExpire.message` em [Passagens](06-the-world-2.md#passagens)                                                                         |
| `rdpl:gate_loot_left`    | Itens marcados ficam para trás quando o jogador deixa a dimensão de uma passagem         | `dropOnLeave.message` em [Passagens](06-the-world-2.md#passagens)                                                                      |
| `rdpl:team_joined`       | Um jogador entra em um lado                                                              | o `displayName` do lado                                                                                                                |
| `rdpl:team_lead`         | A liderança de um lado chega a um jogador                                                | `leadSays` em [Equipes](#equipes)                                                                                                      |
| `rdpl:team_picked`       | Um jogador é sorteado para um lado                                                       | o `displayName` do lado                                                                                                                |
| `rdpl:team_round_ended`  | A rodada terminou, então um jogador é movido para um lado                                | o `displayName` do lado                                                                                                                |
| `rdpl:downed`            | Um jogador cai em vez de morrer                                                          | `down.says` em [Equipes](#equipes)                                                                                                     |
| `rdpl:revived`           | Um colega reanima um jogador caído                                                       | `down.revivedSays` em [Equipes](#equipes)                                                                                              |
| `rdpl:lobby_joins`       | Um jogador que entra no meio de uma rodada é enviado ao lobby                            | `opens.joinsSays` em [O lobby](#o-lobby)                                                                                               |
| `rdpl:lobby_note`        | A linha do lobby no meio da tela                                                         | `opens.says`, `opens.leaderSays` em [O lobby](#o-lobby)                                                                                |
| `rdpl:scoring_results`   | A classificação no fim de uma rodada, para cada jogador                                  | `results.card`, `results.title`, `results.icon`, `results.image`, `results.background`, `results.seconds` em [Resultados](#resultados) |
| `rdpl:scoring_out`       | Um jogador eliminado                                                                     | `ends.outSays` em [Como uma rodada termina](#como-uma-rodada-termina)                                                                  |
| `rdpl:reset_lead`        | O líder redefine a rodada                                                                | `reset.leadSays` em [Redefinindo uma rodada](#redefinindo-uma-rodada)                                                                  |
| `rdpl:reset_vote`        | Uma votação de redefinição é convocada                                                   | `reset.voteSays`                                                                                                                       |
| `rdpl:reset_pass`        | A votação passa                                                                          | `reset.passSays`                                                                                                                       |
| `rdpl:reset_fail`        | A votação fracassa                                                                       | `reset.failSays`                                                                                                                       |
| `rdpl:anvil_waits`       | O trabalho de uma bigorna espera por um avanço                                           | [Trabalho na bigorna](04-crafting-loot-and-trade.md#trabalho-na-bigorna)                                                               |
| `rdpl:threat`            | A faixa de ameaça de um jogador muda                                                     | `threatSays`                                                                                                                           |
| `rdpl:prospect`          | Cada linha que uma descoberta de prospecção relata                                       | a descoberta                                                                                                                           |
| `rdpl:prospect_none`     | A prospecção não encontrou nada                                                          | o arquivo de idioma                                                                                                                    |
| `rdpl:portway_activated` | Um jogador adiciona uma rota à lista, na barra de ação                                   | o arquivo de idioma                                                                                                                    |
| `rdpl:portway_refused`   | Uma rota manda um jogador de volta, na barra de ação                                     | o arquivo de idioma                                                                                                                    |
| `rdpl:portway_forgot`    | Uma parada sai da lista de um jogador, na barra de ação                                  | o arquivo de idioma                                                                                                                    |
| `rdpl:board_result`      | Uma partida de tabuleiro termina                                                         | o arquivo de idioma                                                                                                                    |
| `rdpl:pregen_ended`      | A pré-geração termina ou para                                                            | `pregenFinishedSays`, `pregenStoppedSays` em [Pré-geração](07-generating-the-world.md#pré-geração)                                     |
| `rdpl:retrogen_done`     | Uma passada de retrogeração alcançou todos os chunks da fila                             | `Caught up N existing chunk(s)`, não de uma configuração, em [Retrogeração](07-generating-the-world.md#retrogen)                       |
| `rdpl:pregen_running`    | A linha de progresso que um jogador vê ao entrar durante a pré-geração                   | `pregenRunningSays`                                                                                                                    |

`welcomeSays` não é uma regra e mantém o seu logotipo; uma regra `first_join` ou `dimension_enter` se soma a ele. As contagens regressivas e os totais na barra de ação de uma rodada permanecem como as suas configurações os fazem.

## Diálogos

*modos de jogo*

`<namespace>/dialogs/*.json`

O nome do arquivo é de sua escolha, apenas a pasta é lida, e vários arquivos se acumulam. Cada arquivo é um diálogo, e seu id é `<namespace>:<nome do arquivo>`. Uma variante de entidade abre um diálogo pela chave `dialog`: um clique direito nessa entidade passa a mostrar o nó `start` do diálogo, no lugar do que a entidade faz normalmente com um clique direito, como a tela de troca de um aldeão.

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

A primeira resposta vai para o nó `who`, que tem um `title` próprio e uma resposta para voltar. A segunda executa uma função e mostra uma carta. A terceira fica oculta, a menos que o jogador esteja no modo aventura, e a última não tem `goto`, então encerra a conversa. Um painel mais alto que a tela rola com a roda do mouse ou com a barra de rolagem à direita.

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

A conversa começa em `returning` para um jogador que tem o progresso, e em `hello` para todos os outros. `opens` executa quando a conversa começa, depois que o nó inicial é escolhido, e `closes` executa quando ela termina. A resposta que pega um rubi fica oculta para um jogador sem um, e uma escolha pega o rubi e depois sorteia o loot do mapa.

`opens` e `closes` aceitam a forma de objeto, com `runs` e os membros de script ao lado dele. Uma resposta recebe os membros de script direto, ao lado do seu `runs`. Um script de resposta que devolve `"cancel"` recusa a escolha e desenha o nó de novo, e a sua função não roda. O `when` de um início e o `when` de uma resposta também aceitam um membro `script`. Os membros de script estão descritos em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

```json
{
  "start": "hello",
  "opens": { "runs": "mypack:talk_opened", "scriptFile": "scripts/talk_opened.js" },
  "closes": { "scriptFile": "scripts/talk_closed.js", "args": { "npc": "smith" } }
}
```

Uma resposta em um nó pode levar o seu próprio script do mesmo jeito:

```json
{ "text": "I want work.", "runs": "mypack:give_work", "scriptFile": "scripts/work_pick.js", "args": { "pay": 5 } }
```

| Configuração      | Tipo                                          | Padrão              | O que faz                                                                                                                                                                                                                                                      |
| ----------------- | --------------------------------------------- | ------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `start`           | texto                                         | nenhum, obrigatório | O nome do nó em que uma conversa começa. Um diálogo cujo `start` não é um dos seus nós é descartado                                                                                                                                                            |
| `nodes`           | objeto                                        | nenhum, obrigatório | Os nós, cada um com seu próprio nome. No máximo 64                                                                                                                                                                                                             |
| `title`           | texto                                         | o nome da variante  | A primeira linha do painel. `{npc}` é o nome da entidade                                                                                                                                                                                                       |
| `icon`            | texto                                         | `saysIcon`          | Como em uma carta, veja [A carta](#a-carta)                                                                                                                                                                                                                    |
| `color`           | texto                                         | `saysColor`         | Como em uma carta, veja [A carta](#a-carta)                                                                                                                                                                                                                    |
| `image`           | texto                                         | `saysImage`         | Como em uma carta, veja [A carta](#a-carta)                                                                                                                                                                                                                    |
| `background`      | booleano                                      | `saysBackground`    | `true`: como em uma carta, veja [A carta](#a-carta). `false`: nenhum painel, borda ou faixa de cor é desenhado                                                                                                                                                 |
| `font`            | texto                                         | `saysFont`          | Como em uma carta, veja [A carta](#a-carta)                                                                                                                                                                                                                    |
| `titleColor`      | texto                                         | `FFFFFF`            | A cor do título, como valor hexadecimal                                                                                                                                                                                                                        |
| `textColor`       | texto                                         | `E8E8E8`            | A cor das linhas abaixo do título, como valor hexadecimal                                                                                                                                                                                                      |
| `replyColor`      | texto                                         | `FFFFFF`            | A cor das respostas, como valor hexadecimal                                                                                                                                                                                                                    |
| `hoverColor`      | texto                                         | `FFFF55`            | A cor da resposta sob o ponteiro, como valor hexadecimal                                                                                                                                                                                                       |
| `hoverBackground` | texto                                         | `FFFFFF`            | A cor da faixa atrás da resposta sob o ponteiro, como valor hexadecimal. É desenhada com 25 % de opacidade                                                                                                                                                     |
| `history`         | booleano                                      | `true`              | `true`: mantém os botões `<` e `>` que voltam pelas linhas já mostradas nesta conversa. `false`: os remove                                                                                                                                                     |
| `starts`          | lista de objetos                              | nenhum              | Cada entrada é `{ "node", "when" }`, com o `when` como em [Quando](#quando). A primeira entrada cujo `when` vale, ou que não tem `when`, escolhe o nó em que a conversa abre. `node` deve nomear um dos nós. Sem entrada que valha, a conversa abre em `start` |
| `opens`           | função                                        | nenhum              | Executa como o jogador quando a conversa começa, depois que o nó inicial é escolhido                                                                                                                                                                           |
| `closes`          | função                                        | nenhum              | Executa como o jogador quando a conversa termina, de qualquer forma que termine                                                                                                                                                                                |
| `requires`        | lista de ids de mods ou namespaces de pacotes | nenhum              | O arquivo é ignorado a menos que todos estejam presentes                                                                                                                                                                                                       |

### Chaves do nó

*diálogos*

| Configuração | Tipo  | Padrão              | O que faz                                                                                                                   |
| ------------ | ----- | ------------------- | --------------------------------------------------------------------------------------------------------------------------- |
| `title`      | texto | o título do diálogo | Substitui o `title` do diálogo enquanto este nó é mostrado                                                                  |
| `lines`      | lista | nenhum              | Até dezesseis linhas. `{player}`, `{npc}`, `{dim}`, `{biome}` e `{day}` são preenchidos                                     |
| `replies`    | lista | nenhum              | Até oito respostas, mostradas em uma lista numerada. Um nó sem respostas só mostra as suas linhas, e a conversa termina ali |

### Chaves da resposta

*diálogos*

| Configuração | Tipo     | Padrão              | O que faz                                                                                                                                                                                                                                                                                                                                               |
| ------------ | -------- | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `text`       | texto    | nenhum, obrigatório | A resposta como o jogador a lê. Uma resposta sem `text` é descartada                                                                                                                                                                                                                                                                                    |
| `goto`       | texto    | nenhum              | O nó para onde seguir, pelo nome. Uma resposta cujo `goto` não nomeia nenhum nó é descartada                                                                                                                                                                                                                                                            |
| `card`       | texto    | nenhum              | O id de uma regra de [Cartas](#cartas), mostrada quando a resposta é escolhida. Seu `when`, `repeat` e `cooldown` são ignorados, e seu `runs` ainda é executado                                                                                                                                                                                         |
| `runs`       | texto    | nenhum              | Uma função executada como o jogador quando a resposta é escolhida. É assim que uma resposta executa comandos                                                                                                                                                                                                                                            |
| `when`       | objeto   | nenhum              | As condições de [Quando](#quando). Uma resposta que não as cumpre fica oculta                                                                                                                                                                                                                                                                           |
| `close`      | booleano | `true` sem `goto`   | `true`: encerra a conversa depois da escolha. Não faz nada quando `goto` está definido. `false`: a conversa continua aberta depois da escolha                                                                                                                                                                                                           |
| `trade`      | booleano | `false`             | `true`: abre as próprias trocas do interlocutor depois da escolha e encerra a conversa, então `goto` é ignorado. Um interlocutor que não é comerciante ou já está negociando não abre nada, e a conversa termina do mesmo jeito. `false`: nenhuma troca abre, e `goto` não é ignorado                                                                   |
| `sets`       | objeto   | nenhum              | Valores sincronizados a definir para o jogador que escolheu, como `name: value`. Veja [Dados sincronizados](05-creatures-and-hazards-1.md#dados-sincronizados)                                                                                                                                                                                          |
| `takes`      | objeto   | nenhum              | Um item que a resposta consome, como `{ "item", "count" }`, com `count` valendo 1 por padrão. A resposta fica oculta de um jogador que não o tem. Na escolha o jogador é verificado de novo, e o nó é desenhado de novo se ele não o tiver; caso contrário o item é retirado. Um item que não nomeia nada utilizável pula a resposta e registra um erro |
| `loot`       | texto    | nenhum              | Uma tabela de loot sorteada para o jogador que escolheu, depois de `runs` e `card` da escolha                                                                                                                                                                                                                                                           |
| `worldSets`  | objeto   | nenhum              | Valores sincronizados a definir para o mundo inteiro, na mesma forma                                                                                                                                                                                                                                                                                    |
| `teamSets`   | objeto   | nenhum              | Valores sincronizados a definir para a equipe do jogador para quem a regra dispara, na mesma forma                                                                                                                                                                                                                                                      |

Uma escolha executa primeiro `runs`, depois mostra `card` e então vai para `goto` ou encerra a conversa. Um diálogo não guarda estado próprio: ele não é salvo, e uma conversa que foi fechada, ou cortada quando o jogador saiu do jogo, não pode ser retomada. Um ramo que precise lembrar algo define uma pontuação ou uma tag na sua função.

Uma escolha define primeiro `sets`, `teamSets` e `worldSets`, depois executa `runs`. O `title` de um diálogo, o `title` e as `lines` de um nó, e o `text` de uma resposta podem mostrar um valor sincronizado com `{data:name|fallback}`, e o `when` de uma resposta pode testar um deles com `data`, veja [Dados sincronizados](05-creatures-and-hazards-1.md#dados-sincronizados). Um nó mostra os valores como estão quando é desenhado, então uma resposta que define um valor e vai para outro nó mostra o novo valor ali.

Um cliente com o mod mostra um diálogo como um painel perto da borda inferior da tela, com uma linha para cada resposta. Clique em uma linha ou pressione o número dela, de 1 a 8; Esc ou a tecla do inventário fecha a conversa. Um cliente vanilla recebe o mesmo texto como linhas de chat, em que cada resposta é um `[n]` clicável que executa `/rdplserver talk n`. O servidor só aceita uma escolha enquanto a entidade estiver viva e a no máximo 8 blocos do jogador, e ignora um número que o nó atual não tem; a tela se fecha sozinha quando o jogador se afasta mais de 8 blocos. Um `start` ausente, uma resposta sem `text` e um `goto` desconhecido são registrados no log e descartam o diálogo ou a resposta; uma variante de entidade cujo `dialog` nenhum pacote fornece é registrada e fica sem diálogo.

## Dados e baralhos

*modos de jogo*

`<namespace>/dice/*.json`

O nome do arquivo é escolha sua, e vários arquivos se somam. Um arquivo nomeia dados cujas faces têm pesos, baralhos de cartas tiradas sem reposição, quem ouve uma rolagem por padrão e o texto dos resultados. As rolagens são feitas com [`/rdplserver game`](11-reference.md#jogos) e com qualquer item que tenha [`rolls`](03-blocks-and-items-2.md#chaves-de-arquivo-de-itens).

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

Um baralho na sua forma de objeto pode agir sobre a carta que tira. `runs` dá ao texto de uma carta uma função para executar como o jogador que a tirou, e `loot` dá a ela uma tabela de loot cujos itens vão para esse jogador. Uma carta sem entrada, e um baralho sem essas chaves, só imprime a sua linha de chat como antes. Um texto que não é uma das cartas do baralho é registrado no log e deixado de fora. Executada pelo console ou por um bloco de comando, a função roda como o servidor e nenhum loot é dado.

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

Os valores `runs` de cada carta de um baralho aceitam a forma de objeto, então a função de uma carta pode levar os seus próprios membros de script ao lado de `runs`. A função roda primeiro, depois o script. Os membros de script estão descritos em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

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

| Chave do baralho | Tipo                       | Padrão | O que faz                                                                                                                               |
| ---------------- | -------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------- |
| `runs`           | objeto de texto para texto | vazio  | Texto da carta para a função que executa quando a carta é tirada, depois do loot. A função executa como o jogador que a tirou           |
| `loot`           | objeto de texto para texto | vazio  | Texto da carta para a tabela de loot sorteada no inventário do jogador que a tirou, quando a carta é tirada, antes que a função execute |

Uma carta `roll` pode casar uma carta tirada com `drew`, e um script pode escutar todas as rolagens com `dice_roll`.

| Chave      | Tipo             | Padrão | O que faz                                                                                                                                                                                                                                                                                                                           |
| ---------- | ---------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | lista de strings | nenhum | Ids de mods, namespaces de pacotes ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                                                                                     |
| `audience` | texto            | `all`  | Quem ouve uma rolagem que não nomeia a sua: `self`, `team`, `all`, `radius <blocos>` ou `silent`. Vale o primeiro pacote que a define; um posterior é registrado no log                                                                                                                                                             |
| `dice`     | objeto           | vazio  | Nome do dado para um objeto de face e peso. Uma face de peso 2 sai duas vezes mais que uma de peso 1. Os pesos são números inteiros a partir de 1                                                                                                                                                                                   |
| `decks`    | objeto           | vazio  | Nome do baralho para a sua lista de cartas, ou para um objeto `{ "cards": [...], "reshuffle": false }`. `reshuffle` é `true` se não for definido: tirar de um baralho vazio embaralha todas as cartas e tira. Com `false` o baralho continua vazio até `game deck shuffle`. A forma de objeto também aceita `runs` e `loot`, abaixo |
| `says`     | objeto           | vazio  | Chave de redação para o texto usado no lugar da redação própria do mod, em todos os idiomas. As chaves e os seus marcadores estão abaixo                                                                                                                                                                                            |

Um nome de dado ou de baralho pertence ao primeiro pacote que o carrega. Outro pacote com o mesmo nome, ou com o nome `coin`, fica de fora com um erro no log. Um dado do pacote rola com `game die <name>` e mostra a sua face; guardado como pontuação, conta como a posição da face no arquivo, a partir de 1.

Um baralho é uma pilha que vai acabando. `game deck draw <name>` tira uma carta ao acaso do que resta, e nada volta até que o baralho vazio se embaralhe sozinho na próxima carta ou `game deck shuffle <name>` devolva todas as cartas. A pilha é salva com o mundo, então reiniciar não a embaralha.

Cada rolagem usa o acaso do próprio mundo e é gravada no log com quem a fez, o que foi feito e o que saiu. `game last` mostra as mais recentes. Os resultados saem como linhas de chat comuns montadas no servidor, então um jogador sem o mod também as lê. A notação de dados é lida como quantidade, `d`, lados e um modificador opcional: `3d8-2` são três dados de oito lados somados, menos 2, e `d20` é um dado de vinte lados. O chat e o log escrevem a rolagem por extenso, como "Boss rola 3 dados de oito lados, menos 2: [2, 6, 7] = 13", e `{dice}` guarda essa redação.

Um item pode guardar o que rola, e uma carta pode responder a uma rolagem. O item abaixo rola `2d6` quando é usado, avisa o público e grava o total como pontuação de quem o segura no objetivo `dice_total`. A carta aparece quando alguém rola `2d6` e tira 10 ou mais, e executa uma função que pode ler essa pontuação.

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
  "lines": ["{player} tirou um número alto."],
  "runs": "mypack:lucky_throw"
}
```

Tanto `/rdplserver game` quanto a rolagem de um item disparam a carta, depois que a pontuação é gravada. Uma rolagem feita pelo console ou por um bloco de comando não tem jogador, então não dispara nenhuma carta. Sem `rollStore` e `roll`, o item e a carta se comportam como antes.

| Chave de redação                                              | Marcadores                                                         |
| ------------------------------------------------------------- | ------------------------------------------------------------------ |
| `coin`, `pickplayer`, `pickteam`                              | `{player}`, `{result}`                                             |
| `heads`, `tails`, `lastnone`, `nobody`, `notallowed`, `usage` | nenhum                                                             |
| `die`                                                         | `{player}`, `{dice}`, `{sides}`, `{result}`                        |
| `packdie`                                                     | `{player}`, `{die}`, `{result}`                                    |
| `dice`                                                        | `{player}`, `{dice}`, `{rolls}`, `{result}`                        |
| `advantage`, `disadvantage`                                   | `{player}`, `{dice}`, `{first}`, `{second}`, `{result}`            |
| `pickmember`                                                  | `{player}`, `{team}`, `{result}`                                   |
| `draw`, `reshuffled`                                          | `{player}`, `{deck}`, `{result}`, `{left}`                         |
| `shuffle`                                                     | `{player}`, `{deck}`, `{left}`                                     |
| `left`, `empty`, `nodeck`                                     | `{deck}`, e `{left}` em `left`                                     |
| `teamroll`                                                    | `{member}`, `{dice}`, `{result}`                                   |
| `teamrollwin`                                                 | `{result}`, `{score}`                                              |
| `tiebreak`                                                    | `{objective}`, `{sides}`, `{result}`                               |
| `notie`, `noobjective`                                        | `{objective}`                                                      |
| `turn`, `turnclock`, `turnwarn`                               | `{group}`, `{seconds}`                                             |
| `turnout`, `turnpass`                                         | `{group}`                                                          |
| `turngap`                                                     | `{seconds}`                                                        |
| `notturn`, `noturns`                                          | nenhum                                                             |
| `badsides`, `badroll`, `badaudience`, `nodie`, `noteam`       | `{sides}`, `{roll}`, `{audience}`, `{name}`, `{team}`, nessa ordem |

O texto próprio do mod fica nos seus arquivos de idioma como `rdpl.game.<key>`, então um pacote de recursos também pode mudá-lo idioma por idioma.

## Jogos de tabuleiro

*modos de jogo*

`<namespace>/games/*.json`

Um arquivo é um jogo de tabuleiro, identificado pelo nome do arquivo. Ele define o tabuleiro, os dois lados, as peças e como se movem, a posição inicial e o que um resultado paga. `game board start <game> <board>` monta um tabuleiro onde está quem enviou, ou na posição dada: as casas ficam um bloco abaixo, as colunas correm para o leste e as fileiras para o sul, e cada peça é uma criatura escolhida pelo pacote, parada, muda e invulnerável, com o nome do seu lado. Uma peça capturada fica ao lado do tabuleiro.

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

As chaves de resultado `wins`, `loses` e `draws` aceitam a forma de objeto, com `runs` e os membros de script ao lado dele. A função roda primeiro, depois o script. Os membros de script estão descritos em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

```json
{
  "result": { "objective": "boardwins", "win": 3, "draw": 1, "loss": -1, "wins": { "runs": "mypack:chess_won", "scriptFile": "scripts/chess_won.js" } }
}
```

| Chave                | Tipo                | Padrão            | O que faz                                                                                                                                                                                                                                                                                                                          |
| -------------------- | ------------------- | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`           | lista de strings    | nenhum            | Ids de mod, namespaces de pack ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                                                                                        |
| `name`               | texto               | o nome do arquivo | O nome mostrado no chat e no resultado                                                                                                                                                                                                                                                                                             |
| `board`              | objeto              | 8 por 8           | `files` e `ranks`, de 2 a 16 cada, e os estados de bloco `light` e `dark` postos sob as casas. Se faltarem, o chão fica como está                                                                                                                                                                                                  |
| `sides`              | lista               | `White`, `Black`  | Dois objetos de `name` e `color`, uma cor de chat. O primeiro lado joga primeiro e se monta com as letras maiúsculas                                                                                                                                                                                                               |
| `pieces`             | objeto              | nenhum            | Nome da peça para um objeto com as chaves de peça abaixo                                                                                                                                                                                                                                                                           |
| `setup`              | lista               | nenhum            | Um texto por fileira, a fileira 1 primeiro. A letra de uma peça a coloca, maiúscula para o primeiro lado e minúscula para o segundo, e `.` deixa a casa vazia                                                                                                                                                                      |
| `rules`              | objeto              | nenhum            | `mustCapture`, `chainCaptures`, `quietDraw`, `repeatDraw`, `respectsClaims`, `fakePlayers` e `reach`, abaixo                                                                                                                                                                                                                       |
| `clock`              | objeto              | nenhum            | `minutes` para cada lado e `addSeconds` somados depois de cada lance. O lado cujo tempo acaba perde                                                                                                                                                                                                                                |
| `ai`                 | número              | `2`               | O nível do computador, de 1 a 4, para um lado que ninguém tem                                                                                                                                                                                                                                                                      |
| `result`             | objeto              | nenhum            | O `objective` pago quando a partida acaba, com os pontos `win`, `draw` e `loss`, 1, 0 e 0 se faltarem                                                                                                                                                                                                                              |
| `result.paysSelf`    | verdadeiro ou falso | `true`            | `true`: um jogador que tem os dois lados é pago pelos dois. `false`: nada é pago quando um jogador tem os dois lados                                                                                                                                                                                                               |
| `result.paysClosed`  | verdadeiro ou falso | `true`            | `true`: os pontos são pagos enquanto a pontuação está fechada, como durante a espera no lobby. `false`: nada é pago enquanto a pontuação está fechada. Pontos nunca são pagos numa rodada que já terminou                                                                                                                          |
| `result.paysMembers` | verdadeiro ou falso | `false`           | `true`: os pontos vão para cada membro online da equipe do dono, conforme dizem `individuals` e `teamTotals` do objetivo. `false`: só a linha do próprio dono é paga                                                                                                                                                               |
| `result.wins`        | texto               | nenhum            | Uma função executada para cada jogador online que tem o lado vencedor, quando um jogo termina com um vencedor. Não é executada para um jogador que tem os dois lados enquanto `paysSelf` for `false`                                                                                                                               |
| `result.loses`       | texto               | nenhum            | Uma função executada para cada jogador online que tem o lado perdedor, quando um jogo termina com um vencedor. Mesma regra para um jogador que tem os dois lados                                                                                                                                                                   |
| `result.draws`       | texto               | nenhum            | Uma função executada como cada jogador online que tem qualquer um dos lados, quando a partida termina empatada. Mesma regra para um jogador que tem os dois lados                                                                                                                                                                  |
| `result.loot`        | texto               | nenhum            | Uma tabela de loot sorteada para cada jogador online que tem o lado vencedor, com as pilhas indo para o inventário do jogador. Nada é sorteado em caso de empate                                                                                                                                                                   |
| `seat`               | objeto              | nenhum            | Uma condição `when`, como em uma carta, que o jogador precisa cumprir para ocupar um lugar livre. Quem não a cumpre é recusado com uma linha no chat e não ocupa o lugar. Um lugar que já está ocupado não é perguntado de novo                                                                                                    |
| `quiet`              | verdadeiro ou falso | `false`           | `true`: tira do chat as linhas de lances, de peça escolhida e de xeque. As recusas e o resultado continuam sendo enviados, e cada lance continua registrado em `logs/rdpl.log`. `false`: as linhas também vão para o chat. As recusas e o resultado continuam sendo enviados, e cada lance continua registrado em `logs/rdpl.log`. |

| Chave de peça | Tipo                | O que faz                                                                                                                                                                                                                                                                                                                                  |
| ------------- | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `letter`      | texto               | A letra usada em `setup` e em `game board show`                                                                                                                                                                                                                                                                                            |
| `value`       | número              | Quanto ela vale para o computador                                                                                                                                                                                                                                                                                                          |
| `mobs`        | lista               | A criatura de cada lado, o primeiro lado primeiro. `mob` dá uma para os dois                                                                                                                                                                                                                                                               |
| `moves`       | lista               | Passos como objetos: `steps`, uma lista de deslocamentos `[file, rank]` vistos do próprio lado; `slides`, para seguir até algo bloquear; `captures`, `both` (o padrão), `never`, `only` ou `hop`, que salta uma peça do outro lado para a casa vazia atrás dela e a captura; e `firstRange`, quantos passos ela pode dar no primeiro lance |
| `royal`       | verdadeiro ou falso | `true`: o lado perde quando esta peça leva xeque-mate, e nenhum lance pode deixá-la atacada. `false`: a peça não é real, e o xeque-mate não encerra o jogo por meio dela. Sem peça real, perde o lado que fica sem lances                                                                                                                  |
| `enPassant`   | verdadeiro ou falso | `true`: pode capturar uma peça que acabou de passar duas casas ao seu lado. `false`: não pode capturar en passant                                                                                                                                                                                                                          |
| `castles`     | texto               | Uma peça parceira: esta peça anda duas casas na direção de uma parceira que não se moveu, que salta por cima dela                                                                                                                                                                                                                          |
| `promotes`    | lista               | No que ela pode virar na última fileira. A primeira é usada, a não ser que o lance nomeie outra                                                                                                                                                                                                                                            |

| Regra            | O que faz                                                                                                                                                                                                                                                                                      |
| ---------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mustCapture`    | Um lado que pode capturar tem de capturar                                                                                                                                                                                                                                                      |
| `chainCaptures`  | Depois de um salto que captura, a mesma peça segue capturando enquanto puder                                                                                                                                                                                                                   |
| `quietDraw`      | Quantos lances seguidos, contando os dois lados, podem passar sem captura nem lance de uma peça que pode ser promovida antes que a partida empate. 0 nunca empata                                                                                                                              |
| `respectsClaims` | `true`: o jogador precisa da permissão do claim na casa (o bloco da casa, para um clique na casa ou numa peça, e a casa de origem para `game board move`) para escolher, mover ou ocupar um lugar; um jogador recusado recebe uma linha no chat. `false` (o padrão): os claims não são pedidos |
| `fakePlayers`    | `false`: um jogador falso, como uma máquina ou um deployer, é recusado em todo clique e movimento. `true` (o padrão): joga como qualquer outro                                                                                                                                                 |
| `reach`          | Quantos blocos do ponto inicial do tabuleiro um jogador pode estar, na dimensão do tabuleiro, para clicar em uma peça ou casa ou usar `game board move`. 0 (o padrão) não define limite                                                                                                        |
| `repeatDraw`     | A partida empata quando a mesma posição, com o mesmo lado a jogar, surge esse número de vezes; 3 é a tripla repetição do xadrez. Só contam as posições desde a última captura ou lance de uma peça que pode ser promovida. 0 nunca empata                                                      |

Um lado pertence ao primeiro jogador que clica com o botão direito numa das suas peças, ou à equipe do placar dele, se estiver em uma, de modo que qualquer membro pode jogá-lo depois. Um lado que ninguém tem é jogado pelo computador assim que o outro lado é assumido por alguém, ou na hora quando `game board ai` define um nível para ele; o computador pensa fora da thread do servidor, e o seu lance é feito nela. Um clique direito numa peça mostra para onde ela pode ir, e então um clique direito numa casa ou numa peça do outro lado a move para lá. `game board move` faz o mesmo com nomes de casa, como `e2 e4`, com um nome de peça no fim para uma promoção. Quando um lance promove e `promotes` lista mais de uma peça, o jogador escolhe entre opções clicáveis no chat; sem escolha em 10 segundos, ou se ele clicar no tabuleiro, vale a primeira. O computador escolhe a que julga melhor. Uma peça que captura golpeia primeiro a capturada, com um golpe, um lampejo vermelho e um som de impacto, mas sem dano, e a peça capturada vai então para a sua fila ao lado do tabuleiro.

`game board resign` abandona a partida. `game board draw` oferece empate, que o outro lado aceita com o mesmo comando; o computador recusa quando está melhor. `game board takeback` pede para desfazer o último lance de quem pede, e o outro lado concorda com o mesmo comando; contra o computador ele é desfeito na hora.

Um tabuleiro é guardado nos dados salvos do mundo como a sua lista de lances. Quando o mundo carrega ou o pacote é recarregado, a posição é refeita a partir dessa lista, as peças voltam ao lugar para combinar com ela e qualquer peça mais antiga do tabuleiro é removida.

No fim, `result` paga o detentor de cada lado no seu objetivo, como linha de jogador ou de equipe. O resultado vai para os jogadores perto do tabuleiro e para os que têm um lado, como a carta `rdpl:board_result` quando um arquivo de cartas define esse id, e como uma linha de chat caso contrário. O texto fica nos arquivos de idioma do mod como `rdpl.game.board.<key>`.

---

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](07-generating-the-world.md) · [Próximo →](09-control-1.md)
