[Índice](../../HOWTO.md#português-brasil) · [← Anterior](10-other-mods.md)

# Referência

## Listas de valores

*referência*

Estes são os nomes que o analisador aceita onde quer que as tabelas acima digam "um dos materiais" e assim por diante. Tudo o que não for reconhecido é registrado no log e substituído pelo padrão.

### Nomes aceitos

*listas de valores*

**Materiais de bloco.** `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`.

**Tipos de som.** `wood`, `ground`, `plant`, `stone`, `metal`, `glass`, `cloth`, `sand`, `snow`, `ladder`, `anvil`, `slime`.

**Cores de mapa.** `air`, `grass`, `sand`, `cloth`, `tnt`, `ice`, `iron`, `foliage`, `snow`, `clay`, `dirt`, `stone`, `water`, `wood`, `quartz`, `adobe`, `magenta`, `light_blue`, `yellow`, `lime`, `pink`, `gray`, `silver`, `cyan`, `purple`, `blue`, `brown`, `green`, `red`, `black`, `gold`, `diamond`, `lapis`, `emerald`, `obsidian`, `netherrack`.

**Camadas de renderização.** `solid`, `cutout`, `cutout_mipped`, `translucent`. Deixado vazio, o bloco escolhe uma que combine com seu tipo.

**Raridades.** `common`, `uncommon`, `rare`, `epic`.

**Partículas de tocha.** `none`, `flame`, `colored`. `colored` usa `particleColor`.

**Classes de ferramenta.** `pickaxe`, `axe`, `shovel`, `sword`.

**Espaços de armadura.** `head` ou `helmet`, `chest` ou `chestplate`, `legs` ou `leggings`, `feet` ou `boots`.

**Tons.** `biome`, `none`, ou uma cor hex de seis dígitos. As cores em qualquer lugar de uma definição são em hexadecimal, com ou sem um `#` na frente.

**Seletores de item.** Onde uma lista aceita nomes de item (um arquivo de desativação ou de bloqueio, o `inputs` de um arquivo de receita, uma lista de dica), `"@tab:<rótulo>"` vale por todo item da aba criativa com esse rótulo, como `"@tab:buildingBlocks"` ou `"@tab:tools"`. O rótulo diferencia maiúsculas de minúsculas. Um rótulo desconhecido registra um erro no log com o seletor e os rótulos conhecidos, e não seleciona nada.

**Comportamentos** para `behavesAs`. `till`, `path`, `bush`, `animals`.

**Tipos de planta** para `plantTypes`. `plains`, `desert`, `beach`, `cave`, `water`, `nether`, `crop`.

**Estruturas** para um modelo de mundo, e para as listas do próprio grupo `structures`. `villages`, `mineshafts`, `strongholds`, `temples`, `monuments`, `mansions`, `netherbridges`, `endcities`, `caves`, `ravines`, e `reccomplex`, que desliga tudo o que o Recurrent Complex gera por conta própria — suas estruturas naturais e seus substitutos de decoração — deixando intocado o que já existe no mundo. Mais oito nomeiam o que a etapa de povoamento coloca e não um gerador de estruturas: `dungeons`, `waterlakes`, `lavalakes`, `netherlava`, `fire`, `glowstone`, `ice` e `animals`.

**Tipos de criatura** para spawns e taxas de bioma. `creature`, `monster`, `ambient`, `water_creature`.

**Papéis** para os `roles` de um modelo de mundo. `ocean`, `river`, `beach`, `mushroom`, `swamp`, `hills`, `mountain`, `jungle`, `forest`, `savanna`, `sandy`, `mesa`, `snowy`, `wasteland`, `plains`, `water`. Cada um nomeia um bioma que cumpre esse papel depois que o bloqueio removeu os que o teriam cumprido.

**Tipos de minério** para `oreTypes`. `COAL`, `IRON`, `GOLD`, `REDSTONE`, `DIAMOND`, `LAPIS`, `EMERALD`, `QUARTZ`, `DIRT`, `GRAVEL`, `DIORITE`, `GRANITE`, `ANDESITE`, `SILVERFISH`, `CUSTOM`.

### Entradas de lista de biomas

*listas de valores*

Cada entrada de `biomeNames`, `biomeWhitelist` e `flatBedrockBiomes` é um nome simples ou um destes objetos.

```json
["minecraft:mesa", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}]
```

| Forma                    | Casa com                                                                                        |
| ------------------------ | ----------------------------------------------------------------------------------------------- |
| `"name"`                 | Um nome amigável, um nome completo do registro, um caminho simples ou um tipo de dicionário `#` |
| `{"regex": "<pattern>"}` | Biomas cujo nome completo do registro, como `minecraft:ocean`, casa com o padrão inteiro        |
| `{"and": [<entries>]}`   | Biomas que casam com todas as entradas dentro dele                                              |
| `{"or": [<entries>]}`    | Biomas que casam com pelo menos uma das entradas dentro dele                                    |

### Configurações do mundo

*listas de valores*

As chaves de `terrain` abaixo, reunidas no bloco `settings` de um modelo de mundo:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldName": "Ruby World",
    "worldSpawn": "0,72,0",
    "worldBorder": 4096,
    "worldTime": 6000,
    "weatherCeiling": ["0=128"],
    "cloudHeight": ["0=384"]
  }
}
```

| Configuração     | Tipo                   | Padrão | O que faz                                                                                                                                                                                                                            |
| ---------------- | ---------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `worldName`      | texto                  | vazio  | Preenche previamente a caixa de nome da tela de criação de mundo, e a pasta do save decorre dela. Só preenche a caixa enquanto ela ainda contém o padrão do jogo, e, ao contrário da seed e do modo de jogo, não é reaplicado depois |
| `worldSpawn`     | `x,z` ou `x,y,z`       | vazio  | Onde todo mundo novo surge, aplicado apenas na criação. Sem y, usa-se a superfície no nível do solo do tipo de mundo                                                                                                                 |
| `worldBorder`    | int, blocos            | `0`    | O diâmetro da borda dado a todo mundo novo, o valor que `/worldborder set` aceita. `0` deixa a borda em paz                                                                                                                          |
| `worldTime`      | int, ticks             | `-1`   | A hora do dia em que o overworld fica travado, em ticks, o número que /time set aceita, então 18000 é meia-noite. O relógio para e nunca anda, em mundos novos e existentes. `-1` deixa o tempo correr                               |
| `weatherCeiling` | lista de `dimension=y` | nenhum | O maior y que a chuva e a neve alcançam. Um número sozinho cobre todas as dimensões                                                                                                                                                  |
| `cloudHeight`    | lista de `dimension=y` | nenhum | O y em que as nuvens são desenhadas. Um número sozinho cobre todas as dimensões, e vazio mantém a altura do próprio jogo                                                                                                             |

**`worldName`** (grupo `terrain`) preenche previamente a caixa de nome da tela de criação de mundo; a pasta do save decorre dela como de costume. Só preenche a caixa enquanto ela ainda contém o padrão do jogo, então um nome digitado pelo jogador nunca é sobrescrito, e, ao contrário da seed e do modo de jogo, não é reaplicado depois — o que estiver na caixa na criação é o nome.

**`worldSpawn`** (grupo `terrain`): `x,z` ou `x,y,z`. Aplicado apenas na criação. Sem y, usa-se a superfície no nível do solo do tipo de mundo. Entradas não inteiras são reportadas e ignoradas. Relevante sobretudo no superplano: a busca de spawn do vanilla procura grama ao nível do mar, nunca a encontra em uma pilha de camadas e pode vagar por centenas de blocos — `worldSpawn` a fixa.

**`worldBorder`** (grupo `terrain`): diâmetro da borda em blocos, o valor que `/worldborder set` aceita. Aplicado na criação; `0` (padrão) deixa a borda em paz; ainda pode ser movida por comando depois. `worldBorderLimit` na config limita o que um pacote pode pedir — um pacote que pede mais é recusado e registrado no log, não limitado, de modo que um pacote não pode impor a um servidor uma borda com a qual o operador não concordou.

**`worldTime`** (grupo `terrain`): um valor em ticks como `/time set` aceita (`18000` meia-noite, `6000` meio-dia). Trava o relógio do overworld; tudo o que lê a hora do dia (spawn de mobs, dormir) vê o valor travado. `-1` (padrão) deixa o tempo correr. O análogo no overworld do `fixedTime` de uma dimensão customizada, e independente de `doDaylightCycle`.

**`cloudHeight`** (grupo `terrain`): o y em que as nuvens são desenhadas. Um número sozinho cobre todas as dimensões; linhas `dimension=y` (`0=384`) sobrescrevem por dimensão. É o que um pacote com construções altas define para que o horizonte fique sob as nuvens e não as atravesse, e em um mundo rubic é um y absoluto, então um teto elevado é o lugar para colocar as nuvens acima. Vazio (padrão) mantém a altura do próprio jogo, 128 no overworld, deslocada para cima com `terrainOffset` em um mundo rubic.

**`weatherCeiling`** (grupo `terrain`): o maior y que a chuva e a neve alcançam. Um número sozinho cobre todas as dimensões; linhas `dimension=y` (`0=128`) sobrescrevem por dimensão. Acima dele a chuva não cai, a neve não se acumula, caldeirões não enchem, raios não caem e nenhuma precipitação é desenhada; abaixo dele o clima não muda. Vazio (padrão) significa sem teto. O gelo depende da temperatura e não da precipitação, então ainda se forma acima da linha.

### Física do mundo

*listas de valores*

**Física do mundo** — quatro chaves de `terrain`, cada uma um multiplicador do vanilla (`1.0` = inalterado), cada uma aceitando um valor sozinho para todas as dimensões ou sobrescritas `dimension=value`:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldGravity": ["0.17", "0=1.0"],
    "worldFallDamage": ["0.17"],
    "worldJumpStrength": ["1.0"],
    "worldTerminalVelocity": ["1.0"]
  }
}
```

| Configuração            | Escala                                                                                                                                   | Observações                                                                                                                                                              |
| ----------------------- | ---------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `worldGravity`          | A aceleração de queda de jogadores, mobs, itens largados, blocos em queda, flechas, entidades arremessadas, TNT e esferas de experiência | `0.17` é parecido com o da Lua; os arcos de salto e os alcances de projéteis acompanham automaticamente                                                                  |
| `worldFallDamage`       | Dano de queda                                                                                                                            | Uma dimensão de baixa gravidade geralmente quer isto ajustado junto                                                                                                      |
| `worldJumpStrength`     | Velocidade do salto                                                                                                                      | Escala a força do pulo do mesmo jeito. Ela multiplica a velocidade do pulo, então a altura cresce mais rápido que o valor: 1.5 aproximadamente dobra a altura de um pulo |
| `worldTerminalVelocity` | Velocidade máxima de queda, como parcela do limite vanilla                                                                               | O voo com elytra não é tocado                                                                                                                                            |

Todas as quatro vazias (padrão) mantêm a física vanilla. Nas dimensões do Galacticraft, a chave de gravidade escala a gravidade do próprio Galacticraft.

### Junções do mundo

*listas de valores*

**Junções do mundo** — empilham dimensões na vertical: ao sair de um mundo pelo piso ou pelo teto, a entidade chega à dimensão abaixo ou acima, nas mesmas coordenadas x e z.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldBelow": ["0=-1"],
    "worldAbove": ["-1=0"],
    "worldSeamEntities": true,
    "worldSeamBedrock": false
  }
}
```

| Configuração        | Valor                                                            | Padrão  | O que faz                                                                                                          |
| ------------------- | ---------------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------ |
| `worldBelow`        | linhas `dimension=target`, ou um id puro para todas as dimensões | nenhum  | Dimensão em que se entra ao cair além do piso do mundo                                                             |
| `worldAbove`        | o mesmo                                                          | nenhum  | Dimensão em que se entra ao subir além do topo gerado, ou seja, o teto do Nether, e não o seu limite de construção |
| `worldSeamEntities` | booleano                                                         | `true`  | `true`: itens, mobs e outras entidades atravessam. `false`: apenas os jogadores atravessam                         |
| `worldSeamBedrock`  | booleano                                                         | `false` | `true`: mantém a bedrock no limite da junção. `false`: o limite não gera nenhuma, e a passagem pode ser escavada   |

Com as duas listas vazias (o padrão), todos os mundos permanecem fechados. A camada de blocos mais externa de um mundo é a sua porta: entrar na camada inferior leva você para baixo, entrar na camada superior leva você de volta para cima. As chegadas ocorrem longe dela, três camadas para dentro ao descer e uma ao subir, para que nada volte direto. Ao descer, as camadas acima do ponto de chegada também são abertas até a porta, de modo que a entrada continue visível de baixo e sirva de caminho de volta.

Quebre um bloco numa camada de porta e o mundo do outro lado aparece através dele: o céu da dimensão abaixo surge sob o piso, e o céu da dimensão acima surge sobre o teto. Isso é desenhado apenas no cliente, dentro da distância de renderização, e não altera nada no mundo em si. A inércia é preservada na travessia.

As travessias de um jogador são lembradas. Descer marca o buraco, e voltar a subir perto dele leva você ao lugar onde esse buraco o deixou da última vez, de modo que um poço usado com frequência sempre devolve você ao mesmo ponto conhecido, em vez de a um lugar novo. O primeiro retorno calcula a chegada: esse ponto, se houver chão sob ele; senão, o espaço de pé mais próximo, avançando para fora a partir da junção uma altura por vez; e, por fim, um nicho aberto na borda ao lado do buraco, já que um poço cavado reto para baixo ainda não tem saliência própria. Subir num lugar sem nenhum buraco seu por perto simplesmente cria uma nova chegada ali. Chegar de baixo sem nenhum ponto onde ficar de pé por perto recorre à superfície daquela coluna. Pés e cabeça são liberados se o ponto estiver dentro de rocha, quebrando esses blocos de forma adequada para que eles caiam, recipientes inclusos.

As cadeias se empilham dando a cada dimensão as suas próprias linhas, e cavaleiros e montarias atravessam separadamente.

As passagens se aplicam a jogadores. Um jogador que não desbloqueou o destino recebe a mensagem de recusa da passagem e é recolocado no último chão em que esteve, ou numa saliência perto da junção; as junções não colocam blocos, então um poço trancado não pode ser explorado caindo por ele. Itens e mobs não têm passagem própria: com `worldSeamEntities` como `true` eles atravessam independentemente de quem os perdeu, e com `false` eles caem por um piso aberto e se perdem como em qualquer buraco. `worldSeamBedrock` sela o piso, e um pacote que mantém sua bedrock fornece a passagem por conta própria, geralmente com uma [substituição de propriedades](03-blocks-and-items-2.md#substituições-de-propriedades) que dá a `minecraft:bedrock` uma `hardness` positiva. Os chunks gerados antes da junção mantêm a bedrock que já têm.

**Mundos Rubic** — `rubicWorld`, `worldMinHeight`, `worldMaxHeight`, `rubicWorldDimensions`, `rubicWorldDimensionsAreBlacklist` e `terrainOffset` também são chaves de `terrain`: veja [Mundos Rubic](06-the-world-2.md#mundos-rubic).

## Chaves de atalho, HUD e eventos do cliente

*referência*

As chaves dos quatro arquivos de pacote que rodam no cliente. Cada seção tem suas regras em [Arquivos de atalho](09-control-1.md#arquivos-de-atalho), [Arquivos de HUD](09-control-1.md#arquivos-de-hud), [Eventos do cliente](09-control-1.md#eventos-do-cliente) e [Arquivos de visualizador de receitas](10-other-mods.md#arquivos-de-visualizador-de-receitas).

### Chaves de atalho

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| Chave      | Obrigatória | Valor              | Padrão | O que faz                                                              |
| ---------- | ----------- | ------------------ | ------ | ---------------------------------------------------------------------- |
| `requires` | não         | lista de textos    | nenhum | Mods, namespaces ou opções `config:` que precisam estar presentes      |
| `key`      | sim         | nome da tecla      | nenhum | A tecla apertada, como `key.keyboard.g`                                |
| `name`     | sim         | texto              | nenhum | O rótulo na tela de controles; uma chave de idioma é traduzida         |
| `category` | não         | texto              | `RDPL` | O grupo da tela de controles                                           |
| `runs`     | não         | texto              | nenhum | Iniciado para o jogador num aperto                                     |
| `cooldown` | não         | int, ticks         | `0`    | O menor tempo entre dois apertos                                       |
| `command`  | não         | nome em minúsculas | nenhum | Um comando do pacote para a mesma ação; precisa de um `runs` de função |

### Chaves de HUD

```json
{ "anchor": "top_right", "offset": [-8, 8], "show": { "synced": "mana", "above": 0 }, "parts": [ { "type": "text", "text": "{mana} / {mana_max}" } ] }
```

| Onde     | Chave                                 | Valor                                                                                              | Padrão               | O que faz                                                         |
| -------- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | ----------------------------------------------------------------- |
| arquivo  | `requires`                            | lista de textos                                                                                    | nenhum               | Mods, namespaces ou opções `config:` que precisam estar presentes |
| arquivo  | `anchor`                              | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom`, `bottom_right` | `top_left`           | Onde a linha fica                                                 |
| arquivo  | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | Move a linha a partir da âncora, em pixels                        |
| arquivo  | `show`                                | objeto                                                                                             | sempre               | Quando a linha aparece                                            |
| arquivo  | `parts`                               | lista                                                                                              | nenhum               | As partes, desenhadas da esquerda para a direita                  |
| exibição | `synced`                              | nome de valor sincronizado                                                                         | nenhum               | O valor sincronizado que as chaves abaixo testam                  |
| exibição | `is`, `isNot`                         | texto, número ou verdadeiro/falso                                                                  | nenhum               | Igual a, ou diferente de                                          |
| exibição | `atLeast`, `atMost`, `above`, `below` | número                                                                                             | nenhum               | Limites numéricos; `above` e `below` são estritos                 |
| exibição | `set`                                 | booleano                                                                                           | `true`               | `false` mostra só enquanto o valor não está definido              |
| exibição | `data`                                | uma verificação ou uma lista                                                                       | nenhum               | Verificações como em dados sincronizados                          |
| exibição | `stage`, `notStage`                   | nome de estágio ou lista                                                                           | nenhum               | Mostrado com, ou sem, estes estágios                              |
| exibição | `holds`                               | id de item, tag `#` ou `*`                                                                         | nenhum               | Mostrado enquanto uma mão segura um item que case                 |
| exibição | `screen`                              | `none`, `any`, ou nome de classe de tela                                                           | `any`                | Qual tela pode estar aberta                                       |
| parte    | `type`                                | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line`                                     | nenhum               | A parte a desenhar                                                |
| parte    | `text`                                | texto com `{name}`                                                                                 | vazio                | Texto de uma parte de texto                                       |
| parte    | `texture`                             | `namespace:path`                                                                                   | nenhum               | Imagem de um ícone, ou de um retângulo                            |
| parte    | `item`                                | id de item                                                                                         | nenhum               | Item de uma parte de item                                         |
| parte    | `value`, `max`                        | número ou `{name}`                                                                                 | `0`, `100`           | Preenchimento da barra, em relação a `max`                        |
| parte    | `color`                               | cor hexadecimal                                                                                    | `#FFFFFF`            | Cor da barra, do retângulo ou da linha                            |
| parte    | `back`                                | cor hexadecimal                                                                                    | `#000000`            | Fundo de uma barra                                                |
| parte    | `from`, `to`                          | cores hexadecimais para gradiente                                                                  | `#FFFFFF`, `#000000` | Início e fim de um gradiente                                      |
| parte    | `to`                                  | `[x, y]` para linha                                                                                | nenhum               | Ponto final de uma linha, relativo à parte                        |
| parte    | `direction`                           | `vertical` ou `horizontal`                                                                         | `vertical`           | Direção do gradiente                                              |
| parte    | `width`, `height`                     | pixels inteiros                                                                                    | por tipo             | Tamanho da parte                                                  |
| parte    | `x`, `y`, `alpha`                     | pixels inteiros; 0 a 1                                                                             | `0`, `1`             | Ajuste e nível de transparência                                   |

### Chaves de evento do cliente

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note.pling" }
```

| Chave        | Obrigatória                | Valor                                                                                                                                                  | Padrão    | O que faz                                                            |
| ------------ | -------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ | --------- | -------------------------------------------------------------------- |
| `requires`   | não                        | lista de textos                                                                                                                                        | nenhum    | Mods, namespaces ou opções `config:` que precisam estar presentes    |
| `event`      | sim                        | `client_start`, `client_login`, `client_logout`, `client_tick`, `debug_text`, `block_highlight`, `tooltip`, `screen_open`, `key_press`, `client_event` | nenhum    | O tipo                                                               |
| `every`      | não                        | int, ticks, no mínimo 1                                                                                                                                | `20`      | Só para `client_tick`                                                |
| `filter`     | não                        | `dimension`; também `item` para `tooltip`, `block` e `item` para `block_highlight`                                                                     | todos     | Quais eventos contam                                                 |
| `when`       | não                        | objeto                                                                                                                                                 | nenhum    | Condições que o cliente consegue testar; as demais recusam a entrada |
| `show`       | não                        | lista de ids de HUD                                                                                                                                    | nenhum    | Elementos do HUD a mostrar                                           |
| `hide`       | não                        | lista de ids de HUD                                                                                                                                    | nenhum    | Elementos do HUD a esconder                                          |
| `sound`      | não                        | id de evento de som                                                                                                                                    | nenhum    | Som a tocar                                                          |
| `volume`     | não                        | número                                                                                                                                                 | `1.0`     | Volume do som                                                        |
| `pitch`      | não                        | número                                                                                                                                                 | `1.0`     | Tom do som                                                           |
| `line`       | `debug_text` obrigatória   | texto com `{name}`                                                                                                                                     | nenhum    | Linha F3 acrescentada                                                |
| `side`       | não                        | `left` ou `right`                                                                                                                                      | `left`    | Coluna F3 da linha                                                   |
| `color`      | não                        | cor hexadecimal                                                                                                                                        | `#000000` | Cor da caixa de `block_highlight`                                    |
| `alpha`      | não                        | 0 a 1                                                                                                                                                  | `0.4`     | Transparência da caixa de `block_highlight`                          |
| `script`     | não                        | texto                                                                                                                                                  | nenhum    | JavaScript inline, não com `scriptFile`                              |
| `scriptFile` | não                        | caminho em `scripts/`, terminando em `.js`                                                                                                             | nenhum    | Arquivo de script do mesmo namespace                                 |
| `key`        | `key_press` obrigatória    | id de atalho                                                                                                                                           | nenhum    | Atalho que a entrada escuta                                          |
| `class`      | `client_event` obrigatória | nome completo da classe de evento                                                                                                                      | nenhum    | Classe de evento a escutar                                           |
| `bus`        | não                        | `forge`, `terrain_gen`, `ore_gen`                                                                                                                      | `forge`   | Barramento da classe, só `client_event`                              |
| `subclasses` | não                        | booleano                                                                                                                                               | `false`   | Roda também para classes que estendem `class`                        |

Chaves de `when` do evento do cliente que o cliente não consegue ler recusam a entrada: `environments`, `season`, `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, e as chaves de equipe, placar e dieta. Um `when` com um `script` também é recusado. `hud_draw` é uma parte de script de um arquivo de HUD, não um tipo aqui, e `screen_close` é recusado no carregamento. Scripts: [Eventos do cliente](09-control-1.md#eventos-do-cliente).

### Chaves de visualização

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"] }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| Chave          | Obrigatória | Valor                                                          | Padrão | O que faz                                                                                                   |
| -------------- | ----------- | -------------------------------------------------------------- | ------ | ----------------------------------------------------------------------------------------------------------- |
| `requires`     | não         | lista de textos                                                | nenhum | Mods, namespaces ou opções `config:` que precisam estar presentes                                           |
| `info`         | não         | lista de objetos com `items` e `text`                          | nenhum | Uma página de descrição no JEI para os itens listados; `text` é uma chave de idioma                         |
| `hide_recipes` | não         | seletor de receitas, mais `types` como ids de categoria do JEI | nenhum | Esconde as receitas de criação que o seletor pega, e cada categoria em `types`                              |
| `add_items`    | não         | lista de ids de item, `{nbt}` permitido                        | nenhum | Pilhas de itens acrescentadas à lista de itens do JEI; uma que difere apenas pelo NBT precisa de `subtypes` |
| `hide_items`   | não         | lista de nomes de bloco e item, `#minério` permitido           | nenhum | Itens escondidos da lista de itens do JEI                                                                   |
| `hide_fluids`  | não         | lista de nomes de fluido                                       | nenhum | Fluidos escondidos da lista de ingredientes do JEI                                                          |
| `subtypes`     | não         | objeto, id de item para lista de chaves NBT                    | nenhum | Chaves NBT que fazem pilhas de um item contarem como entradas diferentes                                    |
| `catalysts`    | não         | lista de objetos com `category` e `items`                      | nenhum | Itens mostrados como catalisador de uma categoria do JEI                                                    |
| `groups`       | não         | lista de objetos                                               | nenhum | Sem suporte no JEI: registrado no log uma vez e não mostrado                                                |

## Lista de pastas

*referência*

Todas as pastas, com o caminho completo e um link para a seção que as descreve, estão em [Onde os arquivos ficam](01-getting-started.md#onde-os-arquivos-ficam).

## Comandos

*referência*

### Seus próprios comandos

*comandos*

`/rdpl` roda na sua própria máquina e não exige permissões, porque tudo o que ele toca é seu. Um reload reexamina a pasta que você possui, reaplica as suas [substituições de propriedades](03-blocks-and-items-2.md#substituições-de-propriedades) à sua própria cópia dos blocos e itens e atualiza os seus próprios recursos; ele não alcança nenhum servidor, então a cópia do servidor é recarregada com `/rdplserver reload`. No modo single player as duas são a mesma máquina, então `/rdpl reload` também recarrega as tabelas de saque, os avanços e as funções do servidor integrado, como o reload do próprio vanilla. Funciona em qualquer servidor, tenha ele o mod ou não.

| Comando                                                                                       | Nível         | O que faz                                                                                                                                                                                                                                |
| --------------------------------------------------------------------------------------------- | ------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                  | nenhum        | Todos os pacotes carregados, a prioridade de cada um e o que contêm. Clique num pacote para procurar um arquivo nele                                                                                                                     |
| `/rdpl which <namespace:path>`                                                                | nenhum        | Qual pacote fornece um determinado arquivo e quais pacotes ele sobrepõe                                                                                                                                                                  |
| `/rdpl reload`                                                                                | nenhum        | Reexamina a pasta, reaplica as substituições de propriedades e atualiza os seus próprios recursos. Não alcança servidor nenhum, então a cópia do servidor é recarregada com `/rdplserver reload`; receitas precisam de reinício          |
| `/rdpl reload <group>`                                                                        | nenhum        | Recarrega apenas um tipo: `textures`, `models`, `languages`, `sounds` ou `shaders`                                                                                                                                                       |
| `/rdpl unused`                                                                                | nenhum        | Arquivos nos seus pacotes que nada pediu até agora, geralmente um erro de digitação num caminho                                                                                                                                          |
| `/rdpl config unused`                                                                         | nenhum        | Arquivos de opções em `rdploader/config` que nenhum pacote instalado define mais                                                                                                                                                         |
| `/rdpl config prune`                                                                          | nenhum        | Exclui esses arquivos                                                                                                                                                                                                                    |
| `/rdpl pixelmap <namespace:path>`                                                             | nenhum        | No que um [mapa de pixels](03-blocks-and-items-1.md#texturas-escritas-como-mapas-de-pixels) resultou, caractere por caractere                                                                                                            |
| `/rdpl biome list`                                                                            | nenhum        | Todos os biomas que podem gerar e o id de cada um                                                                                                                                                                                        |
| `/rdpl biome list all`                                                                        | nenhum        | O mesmo, incluindo os biomas que nada pode gerar                                                                                                                                                                                         |
| `/rdpl biome here`                                                                            | nenhum        | O bioma em que você está                                                                                                                                                                                                                 |
| `/rdpl dumpregistry`                                                                          | o do servidor | Encaminhado. Grava cada id de bloco e item, com metas e NBT padrão, em `rdpl-registry.txt` na pasta do servidor                                                                                                                          |
| `/rdpl biome find <name>`                                                                     | o do servidor | Encaminhado. Repassado a `/rdplserver biome find`, o único lado que conhece a seed                                                                                                                                                       |
| `/rdpl team`                                                                                  | nenhum        | As equipes que um pacote formou, cada uma na sua cor, em qual você está e quem lidera cada uma                                                                                                                                           |
| `/rdpl team join [name]`                                                                      | nenhum        | Entra numa equipe. Só são oferecidas as equipes que um pacote deixa abertas; uma equipe de mobs não é uma em que se possa entrar. Sem o nome, você é colocado na equipe com menos jogadores entre as que aceitam jogadores por `balance` |
| `/rdpl team leave`                                                                            | nenhum        | Sai da equipe em que você está                                                                                                                                                                                                           |
| `/rdpl team vote <player>`                                                                    | nenhum        | Vota em quem lidera a sua equipe, onde o pacote escolhe o líder por votação. Um empate deixa a equipe sem líder                                                                                                                          |
| `/rdpl team claim`                                                                            | nenhum        | Assume a liderança da sua equipe, onde o pacote permite reivindicá-la e ninguém na equipe a detém                                                                                                                                        |
| `/rdpl round start`                                                                           | nenhum        | Inicia a rodada, onde o pacote a mantém num lobby (`opens.by`). Para o líder de uma equipe ou um operador                                                                                                                                |
| `/rdpl round reset`                                                                           | nenhum        | Reinicia a rodada em andamento, ou convoca uma votação para isso, conforme o `reset` do pacote permitir. Para o líder de uma equipe, um jogador de uma equipe que o pacote deixa convocar votações, ou um operador                       |
| `/rdpl round vote yes`, `no`                                                                  | nenhum        | Vota numa votação em andamento para reiniciar a rodada. Para um jogador que esteja numa equipe                                                                                                                                           |
| `/rdpl team members [side]`                                                                   | nenhum        | Vinculado. Os jogadores de cada lado, ou só do lado nomeado                                                                                                                                                                              |
| `/rdpl team join <side> <player>`                                                             | o do servidor | Vinculado. Coloca um jogador em um lado na hora, disparando `team_join`. Para operador                                                                                                                                                   |
| `/rdpl round end`                                                                             | o do servidor | Vinculado. Encerra a rodada em andamento pelo fim normal, disparando `round_end`. Para operador                                                                                                                                          |
| `/rdpl round scores`                                                                          | nenhum        | Vinculado. A pontuação de cada lado nesta rodada                                                                                                                                                                                         |
| `/rdpl intro [player] [now]`                                                                  | nenhum        | Vinculado. Reexibe a introdução na próxima entrada, ou com `now` na hora. Outro jogador exige operador                                                                                                                                   |
| `/rdpl oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `game` | o do servidor | Encaminhado. Repassado palavra por palavra a `/rdplserver`, que decide; veja a tabela abaixo                                                                                                                                             |

**Quais subcomandos do servidor são encaminhados, e por que os demais não são.** Um subcomando do servidor recebe repasse exatamente quando o cliente não tem significado próprio para aquele nome: `oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `team` e `game` só podem significar o do servidor, então `/rdpl` os repassa. Os seis que o cliente também tem, `reload`, `list`, `which`, `unused`, `config` e `biome`, mantêm o seu próprio sentido de seus pacotes e do seu cliente, e encaminhá-los tiraria isso deles. `biome find` é a única parte de um nome compartilhado que pertence ao servidor de qualquer forma, já que só o servidor conhece a seed do mundo, então só essa forma é repassada, enquanto `biome list` e `biome here` ficam com você. Isso também resolve a permissão: quem decide é a própria verificação de operador do servidor, e um cliente não pode burlá-la nem receber uma resposta forjada.

**`/rdpl` também alcança o comando do servidor.** Tudo o que `/rdpl` não trata por conta própria, `oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `team` e `game`, é repassado direto a `/rdplserver` e oferecido no preenchimento com Tab, de modo que há um único comando para digitar no single player. Ele é repassado palavra por palavra e o servidor decide como sempre decidiria, permissões inclusas, então nada se abre ao digitar o nome mais curto. Os subcomandos que ambos têm, `reload`, `list`, `which`, `unused`, `biome` e `config`, ficam com `/rdpl` e significam os pacotes do próprio cliente. `biome find` é a única exceção dentro de um nome compartilhado: só o servidor conhece a seed do mundo, então essa forma é repassada, enquanto `biome list` e `biome here` respondem a partir do seu próprio cliente.

**Edição no dia a dia:** `/rdpl reload textures` é muito mais rápido que F3+T num modpack grande. F3+T continua funcionando e recarrega tudo. Use `/rdpl reload` simples quando você *adicionar* ou *excluir* um arquivo, já que isso muda o que a pasta contém.

### Comandos de servidor

*comandos*

Num servidor dedicado, `/rdplserver` faz o mesmo para a cópia da pasta do próprio servidor. A coluna Nível é o nível de permissão de que um remetente precisa: `3` é operador, `2` admite também blocos de comando, `0` é qualquer jogador e `4` fica acima de operador e não alcança ninguém. Apenas `intro`, `team`, `card`, `data` e as três formas de `goto` estão abertas abaixo de operador, e `goto` é a que um pacote pode mover.

#### Pacotes e arquivos

*comandos de servidor*

| Comando                                                                       | Nível | O que faz                                                                                                                                                                                                                                                                                                                                   |
| ----------------------------------------------------------------------------- | ----- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver reload`                                                          | 3     | Reexamina a pasta do servidor e recarrega as pastas da tabela abaixo                                                                                                                                                                                                                                                                        |
| `/rdplserver list`                                                            | 3     | Todos os pacotes que o servidor carregou, a prioridade de cada um e o que contêm                                                                                                                                                                                                                                                            |
| `/rdplserver which <namespace:path>`                                          | 3     | Qual pacote fornece um determinado arquivo e quais pacotes ele sobrepõe                                                                                                                                                                                                                                                                     |
| `/rdplserver unused`                                                          | 3     | Arquivos nos pacotes do servidor que nada pediu                                                                                                                                                                                                                                                                                             |
| `/rdplserver config unused`                                                   | 3     | Arquivos de opções em `rdploader/config` que nenhum pacote instalado define mais                                                                                                                                                                                                                                                            |
| `/rdplserver config prune`                                                    | 3     | Exclui esses arquivos                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver dumpregistry`                                                    | 3     | Grava cada id de bloco e item, com metas, variantes e NBT padrão, em `rdpl-registry.txt` na pasta do servidor e responde com o caminho e as contagens                                                                                                                                                                                       |
| `/rdplserver weight [player]`                                                 | 3     | Mostra o peso carregado do jogador, o limite, o nível e a velocidade de movimento, ou informa que os pesos de itens estão desativados                                                                                                                                                                                                       |
| `/rdplserver weight held`                                                     | 3     | Mostra o peso do item na sua mão principal: o de cada um, o da pilha inteira e o do item sozinho quando ele é um contêiner que conta o seu conteúdo                                                                                                                                                                                         |
| `/rdplserver locks [player]`                                                  | 3     | Mostra quais grupos de [bloqueio de item](04-crafting-loot-and-trade.md#bloqueios-de-itens) estão abertos para o jogador e quantas receitas os [bloqueios de receita](04-crafting-loot-and-trade.md#bloqueios-de-receitas) bloqueiam para ele (as dez primeiras, pelo nome). Informa isso quando nenhum bloqueio está definido              |
| `/rdplserver ender <player> list`                                             | 3     | Lista os slots do [baú do ender](03-blocks-and-items-1.md#contêineres) do jogador, online ou não                                                                                                                                                                                                                                            |
| `/rdplserver ender <player> give`                                             | 3     | Move a pilha de itens da sua mão principal para o baú do ender do jogador, juntando primeiro às pilhas iguais, e informa isso quando não há espaço                                                                                                                                                                                          |
| `/rdplserver ender <player> take <slot>`                                      | 3     | Move a pilha desse slot (contando a partir de 1) para o seu inventário; o que não cabe fica no slot                                                                                                                                                                                                                                         |
| `/rdplserver ender <player> clear [slot]`                                     | 3     | Esvazia esse slot, ou o baú inteiro sem um slot                                                                                                                                                                                                                                                                                             |
| `/rdplserver scriptdata list world`                                           | 3     | Lista as chaves dos [dados de script](09-control-1.md#scripts) do mundo. Informa isso quando estão vazios                                                                                                                                                                                                                                   |
| `/rdplserver scriptdata list player <player>`                                 | 3     | Lista as chaves dos dados de script desse jogador online                                                                                                                                                                                                                                                                                    |
| `/rdplserver scriptdata list team <team>`                                     | 3     | Lista as chaves dos dados de script dessa equipe. A equipe precisa ser uma que um pacote define                                                                                                                                                                                                                                             |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`    | 3     | Mostra o valor de uma chave: texto, um número ou verdadeiro ou falso. Recusado quando a chave não está definida                                                                                                                                                                                                                             |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>` | 3     | Remove uma chave. Recusado quando a chave não está definida                                                                                                                                                                                                                                                                                 |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`        | 3     | Remove todas as chaves desse escopo                                                                                                                                                                                                                                                                                                         |
| `/rdplserver diet <player> [get]`                                             | 3     | Mostra quantos alimentos diferentes o jogador tem na memória de dieta e quantos alimentos ele já comeu. Recusado quando nenhum pacote define uma [dieta](04-crafting-loot-and-trade.md#variedade-de-comida)                                                                                                                                 |
| `/rdplserver diet <player> reset`                                             | 3     | Limpa os alimentos comidos pelo jogador, devolvendo-os ao estado inicial, e depois mostra as novas contagens                                                                                                                                                                                                                                |
| `/rdplserver hearts <player> [get]`                                           | 3     | Mostra os corações atuais do jogador e a vida máxima                                                                                                                                                                                                                                                                                        |
| `/rdplserver hearts <player> reset`                                           | 3     | Devolve os contadores de corações do jogador aos corações iniciais, como faz um reset de rodada: os contadores de perda ficam, o resto é zerado. Depois mostra os novos corações                                                                                                                                                            |
| `/rdplserver exposure <player> [get]`                                         | 3     | Mostra cada [exposição](05-creatures-and-hazards-2.md#exposições) com o nível atual do jogador e o nível mais alto dele. Recusado quando nenhum pacote define uma exposição                                                                                                                                                                 |
| `/rdplserver exposure <player> reset`                                         | 3     | Limpa todos os níveis de exposição e temporizadores de dano do jogador. Um jogador que ainda estiver parado na fonte recebe o nível de volta na próxima varredura                                                                                                                                                                           |
| `/rdplserver schedule list`                                                   | 3     | Lista cada [agendamento](05-creatures-and-hazards-1.md#agendamentos) com o seu id, a função que ele executa e quando roda da próxima vez: em quantos ticks; depois, todo dia, para um agendamento `at`; ou nunca mais, para um agendamento de uma vez só que já rodou. O id é o `id` do arquivo, ou o nome do arquivo quando ele não tem um |
| `/rdplserver schedule run <id>`                                               | 3     | Executa agora a função desse agendamento como o servidor, quaisquer que sejam as suas condições, e deixa o seu temporizador como estava                                                                                                                                                                                                     |

`/rdplserver reload` reexamina a pasta primeiro, depois recarrega as pastas desta tabela, e adiciona, remove e reajusta o nível de [comandos de pacote](#comandos-do-pacote). Todo o resto é lido uma vez quando o servidor inicia, então uma mudança nele exige reinício. As pastas de receitas estão nesse segundo grupo: `recipes`, `recipe_swaps`, `craft_rules` e `recipe_removals` são aplicadas enquanto o jogo monta as receitas na inicialização, e um reload não executa isso de novo. `recipe_locks` é a única pasta de receitas que recarrega.

| Pastas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | Recarrega com `/rdplserver reload`                                                                                                                                                                              |
| -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancements`, `loot_tables`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | Sim, o jogo recarrega as próprias cópias                                                                                                                                                                        |
| `config`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Sim, lido na reexaminação                                                                                                                                                                                       |
| `teams`, `scoring`, `dice`, `games`, `cards`, `dialogs`, `hearts`, `diets`, `scripts`, `syncdata`, `zones`, `hurt_rules`, `schedules`, `spawn_locks`, `spawn_swaps`, `item_locks`, `recipe_locks`, `weights`, `overrides`, `entity_overrides`, `brewing`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Sim, cada uma é carregada de novo pelo reload                                                                                                                                                                   |
| `loot_injections`, `loot_removals`, `block_drops`, `player_loot`, `soulbound`, `columns`, `veins`, `paired_doors`, `carries`, `harvests`, `flower_spreads`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | Sim, cada uma é lida de novo depois da reexaminação                                                                                                                                                             |
| `blocks`, `items`, `fluids`, `fluid_rules`, `materials`, `tabs`, `sounds`, `potions`, `potion_types`, `enchantments`, `recipes`, `recipe_swaps`, `craft_rules`, `recipe_removals`, `furnace`, `fuels`, `functions`, `worldgen`, `worldtemplates`, `gates`, `exposures`, `caveregions`, `dimensions`, `celestial`, `portalframes`, `worldintro`, `structures`, `villages`, `structuremaps`, `citymaps`, `pathintersects`, `dungeons`, `dungeonthemes`, `blastplaster`, `gamerules`, `raids`, `biomes`, `entities`, `villagers`, `trades`, `tooltips`, `oredict`, `langgates`, `registry_remap`, `disabled`, `hardness`, `mob_drops`, `anvils`, `affixes`, `gems`, `enchanting`, `sleeping`, `leaf_decay`, `orders`, `ranks`, `commands`, `command_guards` | Não, são lidas na inicialização e exigem reinício                                                                                                                                                               |
| `for_each`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | Sim, os geradores rodam de novo. Uma mudança nos arquivos `items`, `blocks`, `recipes`, `furnace` ou `oredict` que eles escrevem precisa de reinício; veja [Geradores](04-crafting-loot-and-trade.md#geradores) |

#### Mundo e geração

*comandos de servidor*

| Comando                                   | Nível | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ----------------------------------------- | ----- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver oregen`                      | 3     | Totais acumulados da geração de minérios que foi bloqueada, por mod e tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver generators`                  | 3     | Totais acumulados dos geradores de mundo que foram bloqueados, por mod e tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver biome`                       | 3     | Todos os biomas que podem gerar no servidor                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver biome list [all]`            | 3     | O mesmo com o id de cada bioma, e `all` inclui aqueles que nada pode gerar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver biome here`                  | 3     | O bioma em que você está, depois a região de caverna (ou `none`) e as estruturas ali. O console não está em lugar nenhum, então dali ele pede um jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver biome here <player>`         | 3     | O bioma, a região de caverna e as estruturas onde esse jogador está, que é a forma que o console e um script querem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver biome find <name>`           | 3     | O lugar mais próximo onde um bioma gera, sem gerar chunks para procurar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver dimensions`                  | 3     | Todas as dimensões, incluindo as que os pacotes adicionaram, cada uma com uma segunda linha das suas características (gravidade, dano de queda, gravidade da flecha, duração do dia, chuva, neve), seus ambientes e o que está em uso, sua estação e dia, e se o arquivo dela sobrepõe uma dimensão existente ou se a dimensão é do próprio pacote                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver vein <entry> [radius]`       | 3     | Onde uma entrada de worldgen do tipo `vein` tem os seus veios semeados dentro desse número de chunks (de 1 a 64, padrão 8) do lugar onde é executado, as mais próximas primeiro, quer esses chunks já existam ou não. `/rdpl vein` encaminha para ele                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3     | Sem `grow`, mostra a árvore em crescimento naquela base ou muda, ou em qualquer bloco que a árvore colocou: a sua regra ou muda, a forma sorteada com o giro e o espelho, o passo atual de quantos no total, altura e largura da forma final, fase, modo, progresso até o próximo passo, idade, o último motivo de não ter crescido, quantos blocos ela tem e quantos perdeu, e quantos troncos estão soltos do tronco (0 quando está firme). Uma árvore derrubada diz quantas folhas ainda tem para soltar. Diz `no tree at x y z` quando não há nenhuma. `grow n` (1 por padrão, no máximo 64) roda n passos de uma vez, primeiro os estágios da muda, sem teste de chance, luz ou condição; o espaço continua sendo verificado. Numa muda que casa com `trees` e ainda não tem árvore, o primeiro `grow` a começa |

#### Comandos de passagens

*comandos de servidor*

| Comando                                   | Nível | O que faz                             |
| ----------------------------------------- | ----- | ------------------------------------- |
| `/rdplserver gate list`                   | 3     | Todas as passagens e se estão abertas |
| `/rdplserver gate check <player>`         | 3     | Quais passagens um jogador atravessou |
| `/rdplserver gate grant <player> <gate>`  | 3     | Abre uma passagem para um jogador     |
| `/rdplserver gate revoke <player> <gate>` | 3     | Fecha uma novamente                   |

#### Comandos de dados sincronizados

*comandos de servidor*

`<target>` é `world`, ou um jogador: um nome, ou um seletor que escolhe um jogador. `<team>` é o nome de uma equipe do placar. `<name>` é o nome do valor. Cada comando responde no chat, e uma definição que as regras recusam avisa isso ali e no log.

| Comando                                                  | Nível | O que faz                                                                                                                                                                               |
| -------------------------------------------------------- | ----- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`           | 2     | Define um valor declarado, do tipo com que foi declarado. O texto pode ter espaços                                                                                                      |
| `/rdplserver data set <target> <name> <type> <value>`    | 2     | Define um valor informando o seu tipo, `text`, `number` ou `bool`. Um nome sem arquivo precisa do tipo, e um com arquivo precisa do próprio tipo. Um bool é `true`, `false`, `1` ou `0` |
| `/rdplserver data add <target> <name> <amount>`          | 2     | Soma um número a um valor numérico, partindo do padrão ou de 0. Um valor que não é número é recusado                                                                                    |
| `/rdplserver data remove <target> <name>`                | 2     | Remove o valor, para que o padrão, ou nada, volte a aparecer                                                                                                                            |
| `/rdplserver data get <target> <name>`                   | 2     | Diz o que uma leitura devolve: para um jogador o próprio valor, depois o da equipe, depois o do mundo, depois o padrão; para o mundo o seu valor, depois o padrão                       |
| `/rdplserver data list [target]`                         | 2     | Lista os valores definidos para um alvo, o mundo quando omitido. Os padrões não são listados                                                                                            |
| `/rdplserver data team <team> set <name> <value>`        | 2     | Define um valor declarado para uma equipe, do tipo com que foi declarado. Uma equipe que não existe é recusada                                                                          |
| `/rdplserver data team <team> set <name> <type> <value>` | 2     | Define um valor de equipe informando o tipo, como para um jogador                                                                                                                       |
| `/rdplserver data team <team> add <name> <amount>`       | 2     | Soma um número ao valor numérico da equipe, partindo do padrão ou de 0                                                                                                                  |
| `/rdplserver data team <team> remove <name>`             | 2     | Remove o valor da equipe, e então voltam a aparecer para os membros o valor do mundo, o padrão ou nada. Funciona para uma equipe que não existe mais                                    |
| `/rdplserver data team <team> get <name>`                | 2     | Diz o valor próprio da equipe, depois o padrão                                                                                                                                          |
| `/rdplserver data team <team> list`                      | 2     | Lista os valores definidos para uma equipe. Os padrões não são listados                                                                                                                 |

#### Comandos de rota

*comandos de servidor*

| Comando                                                          | Nível | O que faz                                                                                                                                                                                                                     |
| ---------------------------------------------------------------- | ----- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver portway list <player>`                              | 2     | As paradas da lista de um jogador                                                                                                                                                                                             |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`     | 2     | Adiciona a rota naquela posição à lista que o `scope` indica: a lista global para uma rota global, a lista da equipe do jogador para uma de `team`, caso contrário a do próprio jogador. Sem a dimensão, vale a de quem envia |
| `/rdplserver portway forget <player> <x> <y> <z> [dimension]`    | 2     | Remove uma parada da lista de um jogador                                                                                                                                                                                      |
| `/rdplserver portway forget <player> all`                        | 2     | Esvazia a lista de um jogador                                                                                                                                                                                                 |
| `/rdplserver portway forget <player> network <name>`             | 2     | Remove as paradas de uma rede                                                                                                                                                                                                 |
| `/rdplserver portway global list`                                | 2     | As paradas que todo jogador conhece, os portways com `global` definido                                                                                                                                                        |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`      | 2     | Remove uma parada da lista global compartilhada; `all` e `network <name>` funcionam no lugar da posição                                                                                                                       |
| `/rdplserver portway team <name> list`                           | 2     | As paradas que uma equipe compartilha                                                                                                                                                                                         |
| `/rdplserver portway team <name> forget <x> <y> <z> [dimension]` | 2     | Remove uma parada da lista de uma equipe; `all` e `network <name>` funcionam no lugar da posição                                                                                                                              |
| `/rdplserver portway send <player> <x> <y> <z> [dimension]`      | 2     | Envia um jogador à rota daquela posição, com o transporte, os sons, as partículas e o cartão de chegada, e sem a passagem, o preço nem a espera                                                                               |
| `/rdplserver portway cooldown <player> <seconds>`                | 2     | Define quanto um jogador precisa esperar antes da próxima viagem. `0` a apaga                                                                                                                                                 |

#### Comandos de pré-geração

*comandos de servidor*

| Comando                               | Nível | O que faz                                                                                                                                |
| ------------------------------------- | ----- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>`         | 3     | Gera todos os chunks dentro desse número de chunks do lugar onde é executado. Veja [Pré-geração](07-generating-the-world.md#pré-geração) |
| `/rdplserver pregen <radius> relight` | 3     | Executa apenas a passada de iluminação sobre terreno que já existe                                                                       |
| `/rdplserver pregen status`           | 3     | Em que ponto uma execução está                                                                                                           |
| `/rdplserver pregen stop`             | 3     | Encerra a execução                                                                                                                       |

#### Jogadores, equipes e rodadas

*comandos de servidor*

| Comando                                                                                  | Nível | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ---------------------------------------------------------------------------------------- | ----- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver intro [player] [now]`                                                       | 0     | Faz a introdução do mundo tocar de novo na próxima entrada, ou com `now` toca na hora, do jeito que a chamada de script `rdpl.playIntro()` faz. Sem jogador, é você, e qualquer jogador pode executar. Nomear outro jogador exige nível 3. `now` não faz nada para um jogador em cliente vanilla, para quem já está lendo a introdução, ou para quem não tem página                                                                                                                                                                                                           |
| `/rdplserver sneak [on\|off]`                                                            | 0     | Liga ou desliga o crescimento ao agachar para você onde o ambiente tem `growth.sneak.toggle` (sem palavra nenhuma não muda nada); em qualquer outro lugar só informa que o efeito está desligado. Qualquer jogador pode executar                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver team`, `team join [name]`, `team leave`, `team vote <player>`, `team claim` | 0     | O mesmo que as formas de `/rdpl team` acima, que são repassadas a estas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver round start`                                                                | 0     | O mesmo que `/rdpl round start`, que é repassado a ele                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver round reset`, `round vote yes`, `round vote no`                             | 0     | O mesmo que as formas de `/rdpl round` acima, que são repassadas a estas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver card <rule> [players]`                                                      | 2     | Mostra uma [regra de carta](08-game-modes.md#cartas) aos jogadores indicados, ou a você mesmo, pelo id ou nome de arquivo. `when`, `repeat` e `cooldown` são ignorados                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver card <rule> [players] key=value...`                                         | 2     | Como o comando acima, e cada `key=value` substitui `{key}` no título e nas linhas da carta. Palavras depois de um par sem `=` pertencem ao valor dele                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver talk <number>`                                                              | 0     | Escolhe uma resposta pelo número no diálogo aberto. As respostas clicáveis de um cliente vanilla o executam. [Diálogos](08-game-modes.md#diálogos)                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver talk open <players> <dialog> <npc>`                                         | 2     | Abre um diálogo para os jogadores indicados, com a entidade indicada como interlocutor, pelo id do diálogo ou pelo nome do arquivo. O interlocutor precisa estar no mesmo mundo e a no máximo 8 blocos. [Diálogos](08-game-modes.md#diálogos)                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver team members [side]`                                                        | 0     | Os jogadores de cada lado, ou só do lado nomeado, na cor do lado. Um lado sem ninguém informa isso. O mesmo que `/rdpl team members`, para o qual este comando é repassado                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver team join <side> <player>`                                                  | 3     | Coloca esse jogador no lado agora, pelo mesmo join que o `team join` próprio de um jogador usa, então `team_join` dispara. Entra na hora mesmo com uma rodada em andamento. Recusado para um lado desconhecido ou que um pacote deixa fechado                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver team set <player> [side]`                                                   | 3     | Coloca esse jogador no lado agora, pelo mesmo join de `team join <side> <player>`, então `team_leave` dispara para o lado que ele deixa e `team_join` para o novo. Sem lado, o jogador vai para o menor lado que equilibra. Recusado para um lado desconhecido ou que um pacote deixa fechado                                                                                                                                                                                                                                                                                 |
| `/rdplserver team remove <player>`                                                       | 3     | Tira esse jogador do lado dele, então `team_leave` dispara. Avisa quando o jogador não está em lado nenhum                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver round end`                                                                  | 3     | Encerra a rodada em andamento pelo fim normal, então as pontuações são concedidas, os resultados aparecem e `round_end` dispara. Recusado quando nenhuma rodada está em andamento, ou o lobby tem uma                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver round scores`                                                               | 0     | A pontuação de cada lado nesta rodada, uma linha por lado na cor dele, listando cada objetivo de pontuação da rodada. O mesmo que `/rdpl round scores`, para o qual este é repassado                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver raid list`                                                                  | 3     | Todas as invasões em andamento em qualquer dimensão: a sua invasão, o tipo de alvo, a dimensão, a posição e a onda                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver raid stop [raid\|player]`                                                   | 3     | Para as invasões em andamento: sem nada nomeado, todas; com uma invasão nomeada, as dessa invasão; com um jogador nomeado, as invasões nesse jogador ou na base dele. Uma invasão parada termina sem vitória nem derrota                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver raid <invasão> [jogador ou x y z]`                                          | 3     | Inicia a [invasão](08-game-modes.md#invasões) indicada em um jogador, em uma posição ou, sem nenhum dos dois, em você, sem vila. É recusado enquanto outra invasão estiver em andamento dentro de `reach`                                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver raid <invasão> base [jogador]`                                              | 3     | Inicia a [invasão](08-game-modes.md#invasões) indicada na base de um jogador ou, sem jogador, na sua própria base, conforme [Invasões em bases e jogadores](08-game-modes.md#invasões-em-bases-e-jogadores) descreve. É recusada quando nenhuma base se qualifica ou quando já há uma invasão em andamento na base desse jogador                                                                                                                                                                                                                                              |
| `/rdplserver raid <invasão> player <jogador>`                                            | 3     | Inicia a [invasão](08-game-modes.md#invasões) indicada no jogador, onde quer que ele esteja. É recusada quando já há uma invasão em andamento nesse jogador                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver environment [<dimensão> <nome>]`                                            | 2     | Passa uma dimensão para um dos seus [ambientes](06-the-world-1.md#ambientes), ou devolve a aparência própria dela com `default`. Sozinho, lista cada dimensão que tem ambientes e o que cada uma está usando                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver season <dimension> [name]`                                                  | 2     | Mostra a [estação](06-the-world-1.md#estações) atual da dimensão, com o dia e o lugar dela no ano. Com um nome, move o relógio da dimensão para o primeiro dia dessa estação: uma dimensão em `ownDay` muda só a contagem de dias dela, uma em `worldTime` move a contagem de dias do overworld e, com isso, todas as dimensões nesse relógio, e uma em `totalTime` é recusada, já que esse tempo não pode ser definido. `/rdplserver environment` sem argumentos também termina cada linha com a estação e o dia da dimensão. A troca de ambiente acontece em até um segundo |
| `/rdplserver portal list <player>`                                                       | 2     | O portal que o jogador lembra de cada dimensão, e os portais de cada dimensão carregada que o jogador acendeu                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2     | Faz o jogador esquecer o portal lembrado dessa dimensão, ou de todas as dimensões sem argumento ou com `all`, para que a próxima travessia encontre ou construa um do zero. O jogador precisa estar online                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver reset`                                                                      | 3     | Devolve o mapa ao estado em que o fim de uma rodada o deixa: todos ficam retidos, as entidades são varridas, as pontuações zeradas, `resetRuns` executado, os jogadores levados a `resetSendsTo` e liberados, e uma rodada se abre com a contagem inicial, como as configurações de reset em [Pré-geração](07-generating-the-world.md#pré-geração) descrevem. Não é repassado a partir de `/rdpl`                                                                                                                                                                             |
| `/rdplserver ownership sweep [dimension]`                                                | 3     | Carrega cada chunk salvo, um por tick, para que a liberação ou remoção dos blocos de lados extintos alcance chunks que ninguém visita. Sem dimensão, percorre todas as dimensões e depois recontabiliza quantos blocos cada dono tem, esquecendo os donos extintos que não tenham nenhum; com uma dimensão, percorre somente ela e não recontabiliza nada. Um reinício continua de onde parou                                                                                                                                                                                 |
| `/rdplserver ownership status`                                                           | 3     | Até onde a varredura chegou                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver ownership cancel`                                                           | 3     | Interrompe a varredura                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver claim`                                                                      | 0     | Reivindica o chunk onde você está, para a sua equipe ou para você mesmo, conforme indicar `claimWho`. Precisa de `command` em `methods`; o nível é `commandLevel`                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver claim <radius>`                                                             | 0     | Reivindica todos os chunks livres em um quadrado de tantos chunks ao seu redor, até `commandRadius`. Chunks já ocupados são pulados e contados na resposta, e o comando inteiro é recusado se o quadrado ultrapassar o limite                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver claim for <team or player>`                                                 | 2     | Reivindica o chunk onde você está para outra equipe ou outro jogador, pulando o limite, `mustTouch`, `minDistance` e `spawnRadius`. Precisa de `opLevel` além do nível do comando                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver unclaim`                                                                    | 0     | Libera o chunk onde você está, se for seu. Operadores podem liberar desse modo o chunk de outro dono                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver unclaim <radius>`                                                           | 0     | Libera os seus chunks em um quadrado de tantos chunks ao seu redor                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver unclaim all`                                                                | 0     | Libera todos os chunks que a sua equipe, ou você, possui                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver claims`                                                                     | 0     | Lista as suas reivindicações por dimensão e chunk, agrupadas em sequências, com a contagem e o limite                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver claims <team or player>`                                                    | 2     | Lista as reivindicações de outro dono. Precisa de `opLevel`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |

#### Indo a lugares

*comandos de servidor*

| Comando                             | Nível                | O que faz                                                                                                                                                                                                                                                                      |
| ----------------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver goto <structure>`      | `gotoLevel`, `3`     | Leva você à mais próxima que ninguém visitou ainda, procurando sem gerar o terreno pelo caminho                                                                                                                                                                                |
| `/rdplserver goto <structure> next` | `gotoNextLevel`, `3` | Leva você adiante à mais próxima a que você ainda não foi levado nesta sessão, tenha ela sido visitada antes ou não                                                                                                                                                            |
| `/rdplserver goto <structure> back` | `gotoBackLevel`, `3` | Leva você à anterior a ela, voltando pelos lugares para onde esta sessão enviou você                                                                                                                                                                                           |
| `/rdplserver goto <biome>`          | `gotoLevel`, `3`     | Leva você ao lugar mais próximo desse bioma, indicado pelo ID, como `minecraft:river`, e deixa você na superfície; `next` e `back` funcionam como para uma estrutura. Um bloco de comando ou o console sempre pode executar qualquer `goto`, não importa o que os níveis digam |

#### Jogos

*comandos de servidor*

| Comando                                                    | Nível          | O que faz                                                                                                                                                                 |
| ---------------------------------------------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver game coin`                                    | 0              | Jogar uma moeda. Cara conta como 1, coroa como 0                                                                                                                          |
| `/rdplserver game die <sides>`                             | 0              | Rolar um dado de 2 a 1000 lados                                                                                                                                           |
| `/rdplserver game die <name>`                              | 0              | Rolar um [dado do pacote](08-game-modes.md#dados-e-baralhos) pelos seus pesos                                                                                             |
| `/rdplserver game dice <roll>`                             | 0              | Rolar até 100 dados e somá-los, como `2d6`, `d20` ou `3d8-2`. Cada dado é mostrado                                                                                        |
| `/rdplserver game advantage [roll]`, `disadvantage [roll]` | 0              | Rolar duas vezes e ficar com o total maior, ou o menor. Sem indicação, a rolagem é `1d20`                                                                                 |
| `/rdplserver game pick player`                             | 0              | Sortear um jogador conectado                                                                                                                                              |
| `/rdplserver game pick team [team]`                        | 0              | Sortear uma equipe do placar, ou um membro conectado da equipe nomeada                                                                                                    |
| `/rdplserver game deck draw <name>`                        | 0              | Tirar uma carta do que resta de um baralho do pacote                                                                                                                      |
| `/rdplserver game deck left <name>`                        | 0              | Quantas cartas restam no baralho                                                                                                                                          |
| `/rdplserver game deck shuffle <name>`                     | 2              | Devolver todas as cartas                                                                                                                                                  |
| `/rdplserver game teamroll [roll]`                         | 0              | Todos do lado do remetente rolam e o maior vence, com empate sorteado. Sem equipes, o remetente rola sozinho                                                              |
| `/rdplserver game tiebreak [objective]`                    | 2              | Sortear um dos lados empatados no topo de um objetivo: o nomeado, senão o primeiro objetivo de pontuação com `tiebreak`, senão o primeiro                                 |
| `/rdplserver game board list`                              | 0              | Cada tabuleiro do mundo, com o seu jogo, a sua posição e o seu estado                                                                                                     |
| `/rdplserver game board start <game> <board> [x y z]`      | 2              | Montar um tabuleiro onde está quem enviou, ou na posição dada, e colocar as suas peças                                                                                    |
| `/rdplserver game board end <board>`                       | 2              | Remover um tabuleiro e as suas peças                                                                                                                                      |
| `/rdplserver game board show <board>`                      | 0              | A posição em letras, fileira por fileira, com quem tem cada lado, o seu tempo e de quem é a vez                                                                           |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0              | Mover uma peça por nomes de casa, como `e2 e4`, com a peça em que uma promoção se torna                                                                                   |
| `/rdplserver game board resign <board>`                    | 0              | Abandonar a partida                                                                                                                                                       |
| `/rdplserver game board draw <board>`                      | 0              | Oferecer empate, ou aceitar a oferta do outro lado                                                                                                                        |
| `/rdplserver game board takeback <board>`                  | 0              | Pedir para desfazer o último lance, ou concordar com o pedido do outro lado                                                                                               |
| `/rdplserver game board ai <board> <side> <level>`         | 2              | Fazer o computador jogar um lado num nível de 1 a 4, ou devolvê-lo com 0                                                                                                  |
| `/rdplserver game last [count]`                            | 0              | As últimas rolagens, a mais recente primeiro: 10, ou a quantidade dada até 50                                                                                             |
| `/rdplserver game pass`                                    | 0              | Encerra mais cedo a vez do lado de quem envia quando um arquivo de pontuação joga por turnos. De um bloco de comando ou do console, encerra a vez de quem estiver jogando |
| `/rdplserver game <roll> store <objective>`                | como a rolagem | Escreve o número da rolagem na pontuação própria de quem envia nesse objetivo                                                                                             |
| `/rdplserver game <roll> audience <who>`                   | como a rolagem | Muda quem fica sabendo da rolagem, como listado abaixo                                                                                                                    |

Qualquer rolagem pode terminar com `store <objective>`, que grava o seu número na pontuação do próprio remetente nesse objetivo, e com `audience <quem>`, que substitui o padrão do pacote: `self`, `team` (o lado do remetente, ou só o remetente sem equipes), `all`, `radius <blocos>` (jogadores no mesmo mundo dentro dessa distância) ou `silent`, que só grava. `/rdpl game` é repassado a ele.

### Quem pode usar goto

*comandos*

**Abrindo o `goto`.** Toda parte de `/rdplserver` exige um operador, nível 3, exceto `intro` e `team`, que são comandos do próprio jogador e sempre de nível 0, e `card`, que é de nível 2 para que um bloco de comando possa mostrar uma carta, e `game`, cujas partes têm [níveis próprios](#quem-pode-usar-game). As três formas de `goto` são a única coisa que um pacote decide: cada uma tem um nível de permissão próprio que um pacote ou a config pode reduzir, separadamente das outras duas e do restante do comando.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gotoLevel": 3,
    "gotoNextLevel": 2,
    "gotoBackLevel": 3,
    "gotoPlaceLevels": ["Crypt=2", "Stronghold=0", "Mansion=4"],
    "locateLevel": 3
  }
}
```

`locateLevel` fica no mesmo grupo e decide quem pode executar o `/locate` vanilla. O padrão `2` é o do vanilla, então nada muda até que um pack o defina. `0` libera para qualquer jogador, `3` deixa só para operadores e `4` limita aos operadores de nível 4.

| Configuração      | O que controla                    |
| ----------------- | --------------------------------- |
| `locateLevel`     | O `/locate` vanilla               |
| `gotoLevel`       | `goto <structure>`                |
| `gotoNextLevel`   | `goto <structure> next`           |
| `gotoBackLevel`   | `goto <structure> back`           |
| `gotoPlaceLevels` | Um lugar nomeado, nas três formas |

O valor é o nível de permissão de que um remetente precisa. `3` (operador) é o padrão. `2` admite também moderadores, e `0` o abre a qualquer jogador. Um bloco de comando ou o console sempre pode executar `goto`, não importa o que os níveis digam, de modo que um pacote possa pôr um salto num botão ou numa placa de pressão sem expor o restante de `/rdplserver`. As três configurações são independentes: por exemplo, `next` aberto a moderadores para um passeio por vilas enquanto `back` continua só para operadores.

Como `intro` está aberto a todos, qualquer jogador alcança o próprio `/rdplserver`, então todos os outros subcomandos verificam por conta própria se há um operador e recusam com uma mensagem. O preenchimento com Tab acompanha: um não operador recebe `intro`, `team` onde um pacote forma uma equipe e também `goto` quando um nível permite que ele o use.

`gotoPlaceLevels` substitui as três configurações para lugares individuais, como entradas `name=level`, como no exemplo acima. O nome é o que você digitaria depois de `goto`: um do vanilla, como `Village` ou `Mansion`, ou um nome registrado com `locateAs` numa entrada `imprint`. A correspondência ignora maiúsculas e minúsculas. Um nível `4` fica acima de operador e fecha esse lugar para todos — a maneira de esconder um lugar enquanto o resto de `goto` está aberto. As rotas não são lugares para `goto`: a viagem entre rotas segue as chaves próprias da rota, e `gotoPlaceLevels` não se aplica a ela.

Uma entrada define um nível para as três formas daquele lugar. Um lugar não listado recorre às três configurações acima, e um nome não registrado nunca corresponde.

O preenchimento com Tab segue as mesmas regras, então depois de `goto` o remetente só recebe os lugares para onde ele realmente pode ser levado.

Elas ficam no grupo `commands`, então `control.commands` na config decide se um pacote pode defini-las, e `off` ali mantém tudo no nível de operador, não importa o que um pacote peça.

### Quem pode usar game

*comandos*

Cada parte de `game` tem o seu próprio nível: 0 para cada rolagem, e 2 para `deck shuffle`, `tiebreak`, `board start`, `board end` e `board ai`. `gameLevels` muda qualquer um deles, como entradas `parte=nível`, onde a parte é o que vem depois de `game`.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gameLevels": ["coin=0", "deck draw=0", "deck shuffle=3", "tiebreak=4"]
  }
}
```

| Configuração | O que rege                                                                                                                                                                                                     |
| ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `gameLevels` | Uma parte de `game`: `coin`, `die`, `dice`, `advantage`, `disadvantage`, `pick`, `deck draw`, `deck shuffle`, `deck left`, `teamroll`, `tiebreak`, `last`, `pass` ou `board` com a sua ação, como `board move` |

A escala é a de `goto`, e `4` fecha uma parte para todos. O preenchimento com Tab oferece só as partes que um remetente pode usar. `gameLevels` fica no grupo `commands` junto às configurações de `goto`.

### Comandos do pacote

*comandos*

`<namespace>/commands/*.json`

Você escolhe o nome do arquivo, e vários arquivos se acumulam. Um arquivo acrescenta um comando de barra que qualquer pessoa autorizada por `permission` pode digitar, com argumentos tipados, e executa uma função quando ele é usado. A função roda como o jogador que digitou o comando, com nível de permissão 2 para os comandos dentro dela e sem saída no chat, ou como o servidor quando o comando vem do console ou de um bloco de comando. Os comandos são adicionados quando o servidor inicia, e `/rdplserver reload` os adiciona, altera e remove depois disso, então um arquivo novo, alterado ou apagado precisa só de um reload. Um comando cujo arquivo sumiu responde `The command /<name> is no longer defined by any pack`.

```json
{
  "name": "giveruby",
  "permission": 2,
  "args": [
    { "name": "who", "type": "player", "optional": true },
    { "name": "count", "type": "int", "optional": true, "default": "1" },
    { "name": "note", "type": "text", "optional": true }
  ],
  "runs": "mypack:giveruby"
}
```

e a função `mypack/functions/giveruby.mcfunction`:

```
give $(who) mypack:ruby $(count)
say Gave $(count) ruby to $(who): $(note)
```

| Chave        | Obrigatória                           | Valor                | Padrão            | O que faz                                                                                                                                                                                         |
| ------------ | ------------------------------------- | -------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | não                                   | texto                | o nome do arquivo | A palavra digitada depois da barra: letras minúsculas, dígitos e sublinhados. Qualquer outra coisa é registrada no log e o arquivo é ignorado. Também é ignorado um nome que outro comando já usa |
| `runs`       | uma de `runs`, `script`, `scriptFile` | id de função         | nenhum            | A função a executar. Um arquivo sem nenhum dos três é ignorado e o log informa isso. Uma função que nenhum pacote fornece é registrada no log cada vez que o comando é usado                      |
| `permission` | não                                   | int `0` a `4`        | `2`               | O nível de permissão necessário. `0` deixa todo jogador usar, `2` também admite blocos de comando, `3` é um operador. Um número fora de `0` a `4` é registrado no log e `2` é usado               |
| `args`       | não                                   | lista de objetos     | nenhum            | Os argumentos, na ordem em que são digitados. Veja abaixo                                                                                                                                         |
| `requires`   | não                                   | lista de ids de mods | nenhum            | O arquivo é pulado a menos que todos estejam carregados. As entradas `config:` e `file:` funcionam como em todos os outros lugares                                                                |
| `script`     | uma de `runs`, `script`, `scriptFile` | texto                | nenhum            | JavaScript em linha a executar no lugar de uma função.                                                                                                                                            |
| `scriptFile` | uma de `runs`, `script`, `scriptFile` | caminho              | nenhum            | Um caminho dentro de `scripts/` no mesmo namespace, terminando em `.js`.                                                                                                                          |

Um arquivo de comando precisa de exatamente um de `runs`, `script` e `scriptFile`. Um arquivo sem nenhum deles é ignorado, e também o que tiver mais de um, e o log informa isso. Um comando de script recebe cada argumento como uma variável de mesmo nome: um número inteiro para `int`, um número decimal para `number`, texto para o resto, e nada quando o argumento foi deixado de fora ou não é um número. Nenhum argumento pode se chamar `rdpl` ou `sender`, porque o script recebe esses dois também. `sender.reply(text)` responde a quem usou o comando, `sender.getName()` é o nome dele, `sender.isPlayer()` diz se é um jogador e `sender.player()` é esse jogador, ou nada. Um script que falha, não compila ou passa do limite faz o comando responder `The command /<name> failed; the server log names the script`, e o script não é desligado.

```json
{
  "name": "greet",
  "permission": 0,
  "args": [{ "name": "who", "type": "player", "optional": true }],
  "scriptFile": "scripts/greet.js"
}
```

```js
sender.reply("Hello " + who);
```

Cada argumento:

| Chave      | Obrigatória | Valor                                       | Padrão   | O que faz                                                                                                                                                                                                                                                                                                                          |
| ---------- | ----------- | ------------------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`     | sim         | texto                                       |          | O nome que a função usa, `$(name)`, em letras minúsculas, dígitos e sublinhados. Um argumento sem um nome utilizável, ou um segundo com o mesmo nome, é registrado no log e deixado de fora                                                                                                                                        |
| `type`     | não         | `player`, `int`, `number`, `string`, `text` | `string` | `player` é o nome de um jogador que está online, completado com Tab. `int` é um número inteiro e `number` qualquer número. `string` é uma palavra. `text` é o resto da linha, com espaços, e só pode ser o último argumento, senão o log avisa e ele vira um `string`. Um tipo desconhecido é registrado no log e `string` é usado |
| `optional` | não         | booleano                                    | `false`  | `true`: o jogador pode deixar de fora. Um argumento obrigatório escrito depois de um opcional é registrado no log e também fica opcional                                                                                                                                                                                           |
| `default`  | não         | texto                                       | vazio    | O que a função recebe quando um argumento opcional é deixado de fora. Um argumento `player` deixado de fora é o jogador que digitou o comando, ou uma mensagem de uso incorreto para o console, e ignora `default`                                                                                                                 |

Digitar poucos argumentos, ou muitos quando o último não é `text`, mostra a linha de uso, como `/giveruby [who] [count] [note]`, com os argumentos obrigatórios entre colchetes angulares e os opcionais entre colchetes. Um valor `string` ou `text` que começa com `@` ou contém um dos caracteres `{ } " \` ou uma quebra de linha é recusado com a linha de uso, para que um jogador não consiga encaixar um seletor ou texto extra de comando na função. Um `number` é passado escrito em dígitos simples. Antes de a função rodar, cada `$(name)` nela é substituído pelo valor do argumento, linha por linha, e uma linha que começa com `$` perde esse `$`. Um `$(name)` para o qual o comando não tem argumento fica como está escrito, e o log o indica quando os comandos são carregados. Uma função que deixa de ser interpretada depois que os valores entram é registrada no log e nada é executado.

### Guardas de comando

*comandos*

`<namespace>/command_guards/*.json`

Você escolhe o nome do arquivo, só a pasta é lida, e vários arquivos se acumulam. Uma guarda impede um jogador de usar um comando, vindo do jogo ou de outro mod, enquanto uma condição vale. Ela é lida na inicialização e de novo por `/rdplserver reload`.

```json
{
  "guard": "home",
  "unless": { "advancement": "mypack:first_camp" },
  "message": "Build a camp before you use /home"
}
```

| Chave     | Obrigatória | Valor                    | Padrão                         | O que faz                                                                                                                                                                                                                 |
| --------- | ----------- | ------------------------ | ------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `guard`   | sim         | nome do comando          |                                | O comando a parar, escrito sem a barra, como `home` ou `tp`. Um alias do comando também conta. Um arquivo sem nome é ignorado. `rdpl` e `rdplserver` não podem ser protegidos e o arquivo é ignorado com uma linha no log |
| `when`    | não         | objeto                   | sempre                         | A guarda para o comando só enquanto estas condições valerem. As mesmas chaves do [Quando](08-game-modes.md#quando) de uma carta                                                                                           |
| `unless`  | não         | objeto                   | nenhum                         | A guarda deixa o comando passar enquanto estas condições valerem, e o para caso contrário. As mesmas chaves de `when`                                                                                                     |
| `message` | não         | chave de idioma ou texto | o erro de permissão do vanilla | Mostrada em vermelho ao jogador que é parado. Texto sem espaço e que contém um ponto é lido como chave de idioma; qualquer outro é mostrado como está                                                                     |

Um comando é parado quando `when` vale, ou não foi dado, e `unless` não vale, ou não foi dado. Um arquivo sem nenhuma das duas chaves para o comando para todos, e o log avisa sobre isso. Um `when` ou `unless` vazio é registrado no log e ignorado. As guardas valem só para jogadores: o console e os blocos de comando nunca são parados, e o log registra cada parada com o arquivo, o comando e o jogador. A primeira guarda que para um comando é a única que fala. Em `unless`, informe a condição que o jogador precisa cumprir para usar o comando; em `when`, a condição sob a qual ele fica fechado.

## Bom saber

*referência*

- CraftTweaker e GroovyScript rodam depois do RDPL, então as alterações deles ainda prevalecem.
- As receitas só carregam na inicialização, então mudanças em receitas exigem uma reinicialização, e não um reload.
- Funções salvas na própria pasta de dados de um mundo ainda prevalecem sobre uma função de um pacote, e o mesmo vale para os avanços desse mundo.
- Uma estrutura que já foi gerada permanece carregada até você sair do mundo.
- A diferença entre maiúsculas e minúsculas nos nomes de arquivo importa. Se a capitalização do seu arquivo não corresponder ao que o jogo pediu, o RDPL ainda o carrega, mas avisa você, porque no Linux ele não seria encontrado de forma alguma. `warnOnCaseMismatch`, na categoria `packs` da config, desliga o aviso.
- Coloque um `pack.png` em `rdploader` para dar um ícone ao pacote. Sem ele, é mostrado o ícone do RDPL.
- A pasta pode ser movida ou renomeada com a opção `rootDirectory` em `config/mct_resourcedatapackloader_mixin.cfg`. Um caminho absoluto também funciona, e é preciso reiniciar.
- Blockstates que citam um modelo vanilla puro herdam também as texturas do vanilla. Modelos pai como `cube_all` e `cross` pegam suas texturas do blockstate e funcionam bem.
- `forge_marker: 1` não oferece suporte a multipart, então os blockstates de trepadeiras precisam ser multipart vanilla simples, com as texturas embutidas no modelo.
- A tela de carregamento do Forge é desenhada em cores escuras, com o logotipo deste mod no lugar do do Forge. `darkSplash` na categoria `client` da config restaura as cores do próprio Forge; cores definidas à mão em `config/splash.properties` são deixadas como estão de qualquer forma, e é preciso reiniciar.

## Quando algo não funciona

*referência*

**Verifique `logs/rdpl.log` primeiro.** Tudo o que o RDPL faz vai para lá, e não para o log principal. Avanços, tabelas de saque, receitas, funções, estruturas e cada peça de conteúdo são registrados com o pacote de onde vieram, e qualquer coisa malformada é registrada com o motivo.

**Erros são informados aos operadores.** Quando um pacote causa um erro ao carregar ou rodar (um arquivo que não pode ser interpretado, um script que falha, uma receita ou tabela de saque malformada), cada operador online (nível de permissão 2 ou superior) recebe uma linha no chat: "%s teve erros, confira o rdpl.log para mais informações". Um operador offline recebe a mensagem na próxima vez que entrar. Cada pacote é informado uma vez por recarregamento, e a mesma linha vai para `logs/latest.log` logo depois que o servidor inicia. A linha diz qual pacote olhar; o `rdpl.log` diz o que está errado.

**Texturas e outros recursos são diferentes.** São pedidos com frequência demais para serem registrados um a um, então `/rdpl unused` lista os arquivos nos seus pacotes que nada pediu. Execute-o depois que o jogo terminar de carregar. Um arquivo com o caminho certo sempre é pedido, então qualquer coisa listada geralmente é um erro de digitação, mas lembre que alguns arquivos só carregam quando são necessários, como idiomas diferentes do que você joga.

**Um zip sem um diretório `assets` dentro dele é ignorado,** e o mesmo vale para qualquer pasta em `rdploader`, e o log informa isso.

**`/rdpl which minecraft:textures/blocks/stone.png`** diz exatamente qual pacote está fornecendo um arquivo e o que ele está sobrepondo.

**Para ver o que cada pacote fornece,** defina `logContents` como `true` na categoria `packs` da config. O log passa a nomear cada pacote encontrado e quantos arquivos de cada tipo ele fornece. Vem como `false` por padrão.

**Um pedido de arquivo com `#` no nome** costuma indicar uma variável de textura de um modelo que nada preencheu. `traceUnresolvedVariables`, na mesma categoria, registra um stack trace na primeira vez que um desses é pedido, nomeando quem o pediu. Vem como `false` por padrão.

**Se você suspeita das otimizações de geração,** defina `disableOptimizations`, na categoria `worldgen` da config, como `true` para que todas as otimizações de pré-geração e de geração sejam suspensas, e assim você vê se alguma delas é a causa. Vem como `false` por padrão e exige reinício.

## Bônus: ajustes do vanilla

*referência*

Pequenas mudanças no comportamento do vanilla, cada uma ligada na categoria de configuração `tweaks`.

| Opção                  | Padrão  | O que faz                                                                                                                                    |
| ---------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `promptLeafDecay`      | `true`  | `true`: folhas que perdem a sua árvore decaem em um segundo, em vez de esperar por random ticks. `false`: as folhas esperam por random ticks |
| `lenientPaths`         | `true`  | `true`: caminhos de grama podem ser feitos sob um bloco e permanecem quando um é colocado acima. `false`: vale a regra do vanilla            |
| `unbreakableSpawners`  | `false` | `true`: spawners de mobs não podem ser minerados nem explodidos. `false`: podem ser minerados e explodidos como de costume                   |
| `modernChestPlacement` | `true`  | `true`: os baús se unem como a partir da 1.13. `false`: os baús mantêm a colocação da 1.12.2                                                 |

Mais opções ficam na categoria `content`, e não em `tweaks`:

| Opção                        | Padrão | O que faz                                                                                                                                        |
| ---------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `cactusMaxHeight`            | `3`    | Altura que o cacto vanilla atinge                                                                                                                |
| `caneMaxHeight`              | `3`    | Altura que a cana-de-açúcar vanilla atinge                                                                                                       |
| `fluidRules`                 | `true` | `true`: lê `fluid_rules/*.json`, que ligam reações à água e à lava vanilla. `false`: esses arquivos não são lidos                                |
| `fluidReactionsPerChunk`     | `16`   | Pontos de reação que um chunk pode gastar por tick. Uma troca de bloco custa 1, uma função 4 e uma explosão 16                                   |
| `fluidReactionsPerDimension` | `256`  | Pontos de reação que uma dimensão pode gastar por tick, somando todos os seus chunks                                                             |
| `fluidWatched`               | `4096` | Máximo de contatos de fluido em observação por dimensão, para reações contidas pelo orçamento ou marcadas para reverificar a um intervalo        |
| `shovelPaths`                | `true` | `true`: uma pá transforma blocos marcados com `behavesAs` path em caminho, e agachar reverte um. `false`: uma pá não faz caminhos a partir deles |
| `shovelPathBecomes`          | vazio  | Em que uma pá transforma esses blocos, como nome de bloco. Vazio usa o caminho de grama                                                          |
| `shovelPathReverts`          | vazio  | Em que agachar com uma pá transforma um caminho de volta, como nome de bloco. Vazio usa terra                                                    |
| `hoeTilling`                 | `true` | `true`: uma enxada ara blocos marcados com `behavesAs` till. `false`: uma enxada não os ara                                                      |
| `hoeTillsInto`               | vazio  | Em que uma enxada transforma esses blocos, como nome de bloco. Vazio usa terra arada                                                             |

Mais duas ficam em outras categorias:

| Opção                   | Padrão  | O que faz                                                                                                                                                                                                                                                                                                               |
| ----------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hideRecipeBookButton`  | `false` | Na categoria `client`. `true` remove o botão do livro de receitas das telas do inventário e da mesa de trabalho e mantém o painel do livro de receitas fechado, mesmo que tenha ficado aberto. `false`: o botão continua ali                                                                                            |
| `loadingScreenPercent`  | `true`  | Na categoria `client`. `true` acrescenta a porcentagem da área de spawn à tela de carregamento do mundo, para que um primeiro carregamento lento mostre progresso em vez de um "Building terrain" parado. `false`: nenhuma porcentagem é mostrada                                                                       |
| `fixTinkersModelErrors` | `false` | Na categoria `compat`. `true` silencia os erros "Could not load material model" e "Could not load multimodel" que o Tinkers' Construct e o Construct's Armory registram para cada ferramenta, peça e item de armadura. Não muda qual modelo é usado e exige reinício. `false`: os erros são registrados como de costume |

**Estes cedem lugar ao Universal Tweaks**, que altera os mesmos blocos do vanilla. Veja [Universal Tweaks](10-other-mods.md#universal-tweaks) para saber exatamente quando.

**Nada disto alcança um pacote.** Estas opções só mudam o próprio cacto, a cana, as folhas e os caminhos do Minecraft. Um bloco que o seu pacote define com `"type": "cane"` traz a sua própria seção `growth` e cresce até a altura que você definiu, seja o que for que mais esteja instalado. `lenientPaths` também remove a mesma restrição dos blocos de pacote que usam `behavesAs`, o que o Universal Tweaks não toca, então essa metade permanece ligada de qualquer forma.

### Spawners inquebráveis

*bônus: ajustes do vanilla*

`unbreakableSpawners` dá ao bloco de spawner de mobs os números da bedrock, uma dureza inquebrável e uma resistência a explosões que nada supera. Um jogador não pode minerar um, por melhor que seja a picareta, e nem creepers, TNT ou uma entidade de pacote que `explodes` conseguem destruir um. O modo criativo ainda os remove, exatamente como ainda remove a bedrock, de modo que o autor de um pacote nunca fique trancado fora da própria construção. É preciso reiniciar, já que os valores são definidos uma única vez quando o jogo termina de carregar.

**É o bloco, não o spawner.** Não existe um interruptor por spawner. A opção altera o próprio `minecraft:mob_spawner`, então alcança todos os spawners do mundo de uma vez: as quatro estruturas vanilla que colocam um, qualquer um que um mod coloque e qualquer um que os seus próprios pacotes coloquem.

Este último caso é a resposta para uma estrutura personalizada. Um spawner dentro de um dos seus templates `.nbt`, colocado por uma entrada `imprint`, é um bloco de spawner de mobs comum com a sua própria tile entity, então fica coberto no instante em que a opção fica `true`. Construa a estrutura com um spawner dentro da maneira usual, defina o que ele gera nos dados de tile entity do template, defina `unbreakableSpawners` como `true`, e o da sua masmorra fica tão inquebrável quanto o do vanilla. Nada vai no pacote para isso, e não há como proteger apenas os seus deixando os demais do mundo quebráveis.

### Posicionamento de baús

*bônus: ajustes do vanilla*

`modernChestPlacement` coloca baús e baús armadilhados como a 1.13 e posteriores fazem.

- Um baú se une a um baú simples diretamente à sua esquerda ou direita, e somente quando ambos estão voltados para o mesmo lado. Um baú à frente ou atrás de outro nunca se une a ele.
- Agachar mantém o novo baú simples, a menos que se clique no lado de um baú simples: então ele se une a esse baú e se vira para o mesmo lado.
- Um baú pode ficar ao lado de um baú duplo, onde permanece simples, de modo que uma fileira de baús ao longo de uma parede é possível.

Cada baú lembra o seu par, então o que foi colocado continua pareado ou simples depois de recarregar o mundo, um funil ou cano enche apenas o baú que toca, e quebrar uma metade deixa a outra simples. Baús colocados antes de a opção ser definida como `true`, ou pela worldgen e por estruturas, se unem como a 1.12 sempre fez. Um cliente sem RDPL ainda desenha dois baús simples que se tocam como um baú duplo, embora os abra separadamente.

## Bônus: correção de conflito de plugins do JEI

*referência*

Alguns mods consultam o registro de receitas do JEI antes que os mods que o fornecem tenham terminado de inicializar, o que inunda os logs com centenas de erros inofensivos, mas ruidosos, e pode quebrar silenciosamente a integração de um mod com o JEI. O RDPL detecta isso automaticamente e corrige a ordem de notificação. Funciona com o Just Enough Items e com o Had Enough Items. Se nenhum dos dois estiver instalado, nada acontece.

## Bônus: menos erros na inicialização

*referência*

- Receitas que referenciam um item que nenhum mod realmente registrou, geralmente conteúdo desativado na configuração própria de um mod, são ignoradas em vez de lançar um erro de análise. A contagem é registrada uma vez. (`skipMissingItems`)
- Avanços que recompensam uma receita que um script removeu desde então ainda carregam, em vez de falhar. Eles apenas nunca desbloqueiam essa receita, e o conjunto todo é resumido numa única linha. (`tolerateMissingInAdvancements`)

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](10-other-mods.md)
