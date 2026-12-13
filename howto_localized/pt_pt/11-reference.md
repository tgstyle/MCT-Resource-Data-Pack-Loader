[Índice](../../HOWTO.md#português-portugal) · [← Anterior](10-other-mods.md)

# Referência

## Listas de valores

*referência*

Estes são os nomes que o analisador aceita sempre que as tabelas acima dizem "um dos materiais", e assim por diante. Tudo o que não for reconhecido é registado e substituído pela predefinição.

### Nomes aceites

*listas de valores*

**Materiais de bloco.** `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`.

**Tipos de som.** `wood`, `ground`, `plant`, `stone`, `metal`, `glass`, `cloth`, `sand`, `snow`, `ladder`, `anvil`, `slime`.

**Cores de mapa.** `air`, `grass`, `sand`, `cloth`, `tnt`, `ice`, `iron`, `foliage`, `snow`, `clay`, `dirt`, `stone`, `water`, `wood`, `quartz`, `adobe`, `magenta`, `light_blue`, `yellow`, `lime`, `pink`, `gray`, `silver`, `cyan`, `purple`, `blue`, `brown`, `green`, `red`, `black`, `gold`, `diamond`, `lapis`, `emerald`, `obsidian`, `netherrack`.

**Camadas de renderização.** `solid`, `cutout`, `cutout_mipped`, `translucent`. Deixado vazio, o bloco escolhe uma adequada ao seu tipo.

**Raridades.** `common`, `uncommon`, `rare`, `epic`.

**Partículas de tocha.** `none`, `flame`, `colored`. `colored` usa `particleColor`.

**Classes de ferramenta.** `pickaxe`, `axe`, `shovel`, `sword`.

**Ranhuras de armadura.** `head` ou `helmet`, `chest` ou `chestplate`, `legs` ou `leggings`, `feet` ou `boots`.

**Tonalidades.** `biome`, `none`, ou uma cor hexadecimal de seis dígitos. As cores em qualquer parte de uma definição são hexadecimais, com ou sem `#` à frente.

**Seletores de item.** Onde uma lista aceita nomes de item (um ficheiro de desativação ou de bloqueio, o `inputs` de um ficheiro de receita, uma lista de dicas), `"@tab:<label>"` representa todos os itens do separador do modo criativo com esse nome, como `"@tab:buildingBlocks"` ou `"@tab:tools"`. O nome é sensível a maiúsculas. Um nome de separador desconhecido regista um erro no log, com o seletor e os nomes conhecidos, e não seleciona nada.

**Comportamentos** para `behavesAs`. `till`, `path`, `bush`, `animals`.

**Tipos de planta** para `plantTypes`. `plains`, `desert`, `beach`, `cave`, `water`, `nether`, `crop`.

**Estruturas** para um modelo de mundo, e para as listas próprias do grupo `structures`. `villages`, `mineshafts`, `strongholds`, `temples`, `monuments`, `mansions`, `netherbridges`, `endcities`, `caves`, `ravines`, e `reccomplex`, que desliga tudo o que o Recurrent Complex gera por si, as suas estruturas naturais e os seus substitutos de decoração, deixando intacto o que já existe no mundo. Mais oito nomeiam o que o passo de povoamento coloca e não um gerador de estruturas: `dungeons`, `waterlakes`, `lavalakes`, `netherlava`, `fire`, `glowstone`, `ice` e `animals`.

**Tipos de criatura** para os spawns e taxas de bioma. `creature`, `monster`, `ambient`, `water_creature`.

**Papéis** para os `roles` de um modelo de mundo. `ocean`, `river`, `beach`, `mushroom`, `swamp`, `hills`, `mountain`, `jungle`, `forest`, `savanna`, `sandy`, `mesa`, `snowy`, `wasteland`, `plains`, `water`. Cada um indica um bioma que preenche esse papel depois de o bloqueio ter removido os que o teriam feito.

**Tipos de minério** para `oreTypes`. `COAL`, `IRON`, `GOLD`, `REDSTONE`, `DIAMOND`, `LAPIS`, `EMERALD`, `QUARTZ`, `DIRT`, `GRAVEL`, `DIORITE`, `GRANITE`, `ANDESITE`, `SILVERFISH`, `CUSTOM`.

### Entradas de lista de biomas

*listas de valores*

Cada entrada de `biomeNames`, `biomeWhitelist` e `flatBedrockBiomes` é um nome simples ou um destes objetos.

```json
["minecraft:mesa", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}]
```

| Forma                    | Corresponde a                                                                                  |
| ------------------------ | ---------------------------------------------------------------------------------------------- |
| `"name"`                 | Um nome amigável, um nome completo do registo, um caminho simples ou um tipo `#` do dicionário |
| `{"regex": "<pattern>"}` | Biomas cujo nome completo do registo, como `minecraft:ocean`, corresponde ao padrão inteiro    |
| `{"and": [<entries>]}`   | Biomas a que todas as entradas lá dentro correspondem                                          |
| `{"or": [<entries>]}`    | Biomas a que pelo menos uma entrada lá dentro corresponde                                      |

### Definições do mundo

*listas de valores*

As chaves de `terrain` abaixo, juntas no bloco `settings` de um modelo de mundo:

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

| Definição        | Tipo                   | Predefinição | O que faz                                                                                                                                                                                                                                                |
| ---------------- | ---------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldName`      | texto                  | vazio        | Preenche previamente a caixa de nome do ecrã de criação do mundo, e a pasta do mundo guardado decorre daí. Só preenche a caixa enquanto esta ainda tem o valor predefinido do jogo e, ao contrário da semente e do modo de jogo, não é reaplicado depois |
| `worldSpawn`     | `x,z` ou `x,y,z`       | vazio        | Onde cada mundo novo surge, aplicado apenas na criação. Sem um y, é usada a superfície ao nível do solo do tipo de mundo                                                                                                                                 |
| `worldBorder`    | número inteiro, blocos | `0`          | O diâmetro da fronteira que cada mundo novo recebe, o valor que `/worldborder set` aceita. `0` deixa a fronteira em paz                                                                                                                                  |
| `worldTime`      | número inteiro, ticks  | `-1`         | A hora do dia a que a Superfície fica bloqueada, em ticks, o valor que /time set aceita, pelo que 18000 é meia-noite. O relógio fica parado e nunca avança, em mundos novos e existentes. `-1` deixa o tempo correr                                      |
| `weatherCeiling` | lista de `dimension=y` | nenhum       | O y mais alto que a chuva e a neve alcançam. Um número sozinho abrange todas as dimensões                                                                                                                                                                |
| `cloudHeight`    | lista de `dimension=y` | nenhum       | O y a que as nuvens são desenhadas. Um número sozinho abrange todas as dimensões, e vazio mantém a altura do próprio jogo                                                                                                                                |

**`worldName`** (grupo `terrain`) preenche previamente a caixa de nome do ecrã de criação do mundo; a pasta do mundo guardado decorre daí como habitualmente. Só preenche a caixa enquanto esta ainda tem o valor predefinido do jogo, pelo que um nome digitado por um jogador nunca é sobrescrito e, ao contrário da semente e do modo de jogo, não é reaplicado depois: o que estiver na caixa na criação é o nome.

**`worldSpawn`** (grupo `terrain`): `x,z` ou `x,y,z`. Aplicado apenas na criação. Sem um y, é usada a superfície ao nível do solo do tipo de mundo. As entradas que não sejam inteiros são comunicadas e ignoradas. Relevante sobretudo em superplano: a pesquisa de spawn do vanilla procura relva ao nível do mar, nunca a encontra numa pilha de camadas, e pode vaguear centenas de blocos; `worldSpawn` fixa-o.

**`worldBorder`** (grupo `terrain`): diâmetro da fronteira em blocos, o valor que `/worldborder set` aceita. Aplicado na criação; `0` (predefinição) deixa a fronteira em paz; pode continuar a ser movida por comando depois. `worldBorderLimit` na config limita o que um pacote pode pedir: um pacote que peça mais é recusado e registado, não limitado, de modo que um pacote não pode dar a um servidor uma fronteira com que o operador não concordou.

**`worldTime`** (grupo `terrain`): um valor em ticks como `/time set` aceita (`18000` meia-noite, `6000` meio-dia). Bloqueia o relógio da Superfície; tudo o que lê a hora do dia (spawn de mobs, dormir) vê o valor bloqueado. `-1` (predefinição) deixa o tempo a correr. O equivalente na Superfície ao `fixedTime` de uma dimensão personalizada, e independente de `doDaylightCycle`.

**`cloudHeight`** (grupo `terrain`): o y a que as nuvens são desenhadas. Um número sozinho abrange todas as dimensões; as linhas `dimension=y` (`0=384`) substituem por dimensão. É o que um pacote com edifícios altos define para que o horizonte urbano fique sob as nuvens e não através delas, e num mundo rubic é um y absoluto, por isso um teto elevado é o sítio acima do qual pôr as nuvens. Vazio (predefinição) mantém a altura do próprio jogo, 128 na Superfície, deslocada para cima com `terrainOffset` num mundo rubic.

**`weatherCeiling`** (grupo `terrain`): o y mais alto que a chuva e a neve alcançam. Um número sozinho abrange todas as dimensões; as linhas `dimension=y` (`0=128`) substituem por dimensão. Acima dele a chuva não cai, a neve não assenta, os caldeirões não enchem, os relâmpagos não caem e nenhuma precipitação é desenhada; abaixo dele o tempo não muda. Vazio (predefinição) significa sem teto. O gelo é temperatura e não precipitação, por isso continua a formar-se acima da linha.

### Física do mundo

*listas de valores*

**Física do mundo**: quatro chaves de `terrain`, cada uma um multiplicador do vanilla (`1.0` = inalterado), cada uma aceitando um valor sozinho para todas as dimensões ou substituições `dimension=value`:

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

| Definição               | Escala                                                                                                                  | Notas                                                                                                                                                                               |
| ----------------------- | ----------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldGravity`          | Aceleração de queda de jogadores, mobs, itens largados, blocos em queda, flechas, entidades lançadas, TNT e orbes de XP | `0.17` é semelhante à Lua; os arcos de salto e os alcances de projéteis acompanham automaticamente                                                                                  |
| `worldFallDamage`       | Dano de queda                                                                                                           | Uma dimensão de baixa gravidade costuma querer isto ajustado                                                                                                                        |
| `worldJumpStrength`     | Velocidade de salto                                                                                                     | Escala a força do salto da mesma maneira. Multiplica a velocidade do salto, pelo que a altura cresce mais depressa do que o valor: 1.5 aproximadamente duplica a altura de um salto |
| `worldTerminalVelocity` | Velocidade máxima de queda, como parte do limite do vanilla                                                             | O voo com élitros não é tocado                                                                                                                                                      |

Todas as quatro vazias (predefinição) mantêm a física do vanilla. Nas dimensões do Galacticraft a chave de gravidade escala a gravidade do próprio Galacticraft.

### Junções do mundo

*listas de valores*

**Junções do mundo**: empilham dimensões na vertical: sair de um mundo pelo chão ou pelo teto entrega a entidade na dimensão de baixo ou de cima, no mesmo x e z.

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

| Definição           | Valor                                                               | Predefinição | O que faz                                                                                                                        |
| ------------------- | ------------------------------------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------- |
| `worldBelow`        | linhas `dimension=target`, ou um id sozinho para todas as dimensões | nenhum       | Dimensão em que se entra ao cair além do chão do mundo                                                                           |
| `worldAbove`        | o mesmo                                                             | nenhum       | Dimensão em que se entra ao subir além do topo gerado, isto é, o teto do Nether e não o seu limite de construção                 |
| `worldSeamEntities` | booleano                                                            | `true`       | `true`: os itens, mobs e outras entidades atravessam. `false`: só os jogadores atravessam                                        |
| `worldSeamBedrock`  | booleano                                                            | `false`      | `true`: manter a rocha-mãe no limite de uma junção. `false`: o limite não gera nenhuma, de modo que a passagem pode ser escavada |

Ambas as listas vazias (a predefinição) mantêm todos os mundos fechados. A camada de blocos mais exterior de um mundo é a sua porta: entrar na camada de baixo leva-te para baixo, entrar na camada de cima leva-te de volta para cima. As chegadas aterram afastadas dela, três camadas para dentro ao descer e uma ao subir, para que nada volte logo para trás. Descer também abre as camadas acima da chegada até à porta, de modo que o caminho de entrada fica visível de baixo e serve de caminho de regresso.

Parte um bloco numa camada da porta e o mundo do outro lado aparece através dela: o céu da dimensão de baixo surge sob o chão, e o céu da de cima surge sobre o teto. Isto é desenhado apenas no cliente, dentro da distância de renderização, e não altera nada no próprio mundo. O momento é transportado.

As travessias de um jogador são lembradas. Descer marca o buraco, e voltar a subir perto dele aterra-te onde esse buraco te deixou da última vez, de modo que um poço que uses muitas vezes te devolve sempre ao mesmo sítio conhecido em vez de um novo. O primeiro regresso calcula o aterrar: esse sítio se tiver terreno por baixo, caso contrário o espaço para estar de pé mais próximo, avançando para fora a partir da junção uma altura de cada vez, e caso contrário um bolso cortado na borda mesmo ao lado do buraco, já que um poço escavado a direito ainda não tem saliência própria. Subir onde não há nenhum buraco teu por perto cria simplesmente ali um novo aterrar. Chegar de baixo sem nada onde ficar de pé nas proximidades recua para a superfície dessa coluna. Os pés e a cabeça são desimpedidos se o sítio estiver dentro de rocha, partindo esses blocos como deve ser para que larguem os seus itens, contentores incluídos.

As cadeias empilham-se dando a cada dimensão as suas próprias linhas, e os cavaleiros e as montadas atravessam em separado.

As passagens aplicam-se aos jogadores. Um jogador que não desbloqueou o destino recebe a mensagem de recusa da passagem e é recolocado no último chão em que esteve, ou numa saliência perto da junção; as junções não colocam blocos, de modo que um poço bloqueado não pode ser explorado caindo por ele. Os itens e os mobs não trazem passagem própria: com `worldSeamEntities` a `true` atravessam seja quem for que os perdeu, e a `false` caem por um chão aberto e perdem-se como em qualquer buraco. `worldSeamBedrock` sela antes o chão, e um pacote que mantém a sua rocha-mãe fornece ele próprio a passagem, normalmente uma [substituição de propriedades](03-blocks-and-items-2.md#substituições-de-propriedades) que dá a `minecraft:bedrock` uma `hardness` positiva. Os chunks gerados antes da junção mantêm a rocha-mãe que já têm.

**Mundos Rubic**: `rubicWorld`, `worldMinHeight`, `worldMaxHeight`, `rubicWorldDimensions`, `rubicWorldDimensionsAreBlacklist` e `terrainOffset` são também chaves de `terrain`: ver [Mundos Rubic](06-the-world-2.md#mundos-rubic).

## Teclas de atalho, HUD e eventos do cliente

*referência*

As chaves dos quatro ficheiros de pacote que correm no cliente. Cada secção tem as suas próprias regras em [Ficheiros de atalhos](09-control-1.md#ficheiros-de-atalhos), [Ficheiros de HUD](09-control-1.md#ficheiros-de-hud), [Eventos do cliente](09-control-1.md#eventos-do-cliente) e [Ficheiros de visualizador do JEI](10-other-mods.md#ficheiros-de-visualizador-do-jei).

### Chaves de atalho

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| Chave      | Obrigatório | Valor              | Predefinição | O que faz                                                              |
| ---------- | ----------- | ------------------ | ------------ | ---------------------------------------------------------------------- |
| `requires` | não         | lista de textos    | nenhum       | Mods, namespaces ou opções `config:` que têm de estar presentes        |
| `key`      | sim         | nome de tecla      | nenhum       | A tecla carregada, como `key.keyboard.g`                               |
| `name`     | sim         | texto              | nenhum       | O rótulo no ecrã de controlos; uma chave de língua é traduzida         |
| `category` | não         | texto              | `RDPL`       | O grupo do ecrã de controlos                                           |
| `runs`     | não         | texto              | nenhum       | Executa-se para o jogador a cada carregamento                          |
| `cooldown` | não         | inteiro de ticks   | `0`          | O tempo mínimo entre dois carregamentos                                |
| `command`  | não         | nome em minúsculas | nenhum       | Um comando do pacote para a mesma ação; precisa de um `runs` de função |

### Chaves de HUD

```json
{ "anchor": "top_right", "offset": [-8, 8], "show": { "synced": "mana", "above": 0 }, "parts": [ { "type": "text", "text": "{mana} / {mana_max}" } ] }
```

| Onde     | Chave                                 | Valor                                                                                              | Predefinição         | O que faz                                                       |
| -------- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | --------------------------------------------------------------- |
| ficheiro | `requires`                            | lista de textos                                                                                    | nenhum               | Mods, namespaces ou opções `config:` que têm de estar presentes |
| ficheiro | `anchor`                              | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom`, `bottom_right` | `top_left`           | Onde a linha fica                                               |
| ficheiro | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | Afasta a linha do seu ponto de ancoragem, em pixels             |
| ficheiro | `show`                                | objeto                                                                                             | sempre               | Quando a linha se mostra                                        |
| ficheiro | `parts`                               | lista                                                                                              | nenhum               | As partes, desenhadas da esquerda para a direita                |
| mostrar  | `synced`                              | nome de valor sincronizado                                                                         | nenhum               | O valor sincronizado que as chaves abaixo testam                |
| mostrar  | `is`, `isNot`                         | texto, número ou verdadeiro/falso                                                                  | nenhum               | Igual a, ou diferente de                                        |
| mostrar  | `atLeast`, `atMost`, `above`, `below` | número                                                                                             | nenhum               | Limites numéricos; `above` e `below` são estritos               |
| mostrar  | `set`                                 | booleano                                                                                           | `true`               | `false` mostra só enquanto o valor não estiver definido         |
| mostrar  | `data`                                | uma verificação ou uma lista                                                                       | nenhum               | Verificações como nos dados sincronizados                       |
| mostrar  | `stage`, `notStage`                   | nome de fase ou lista                                                                              | nenhum               | Mostrada com, ou sem, estas fases                               |
| mostrar  | `holds`                               | id de item, tag `#` ou `*`                                                                         | nenhum               | Mostrada enquanto uma das mãos tiver um item que corresponda    |
| mostrar  | `screen`                              | `none`, `any`, ou nome de classe de ecrã                                                           | qualquer             | Que ecrã pode estar aberto                                      |
| parte    | `type`                                | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line`                                     | nenhum               | A parte a desenhar                                              |
| parte    | `text`                                | texto com `{name}`                                                                                 | vazio                | Texto de uma parte de texto                                     |
| parte    | `texture`                             | `namespace:caminho`                                                                                | nenhum               | Imagem de um `icon`, ou de um `rectangle`                       |
| parte    | `item`                                | id de item                                                                                         | nenhum               | Item de uma parte `item`                                        |
| parte    | `value`, `max`                        | número ou `{name}`                                                                                 | `0`, `100`           | Preenchimento da barra, em relação a `max`                      |
| parte    | `color`                               | cor hexadecimal                                                                                    | `#FFFFFF`            | Cor da barra, do retângulo ou da linha                          |
| parte    | `back`                                | cor hexadecimal                                                                                    | `#000000`            | Fundo de uma barra                                              |
| parte    | `from`, `to`                          | cores hexadecimais para um gradiente                                                               | `#FFFFFF`, `#000000` | Início e fim de um gradiente                                    |
| parte    | `to`                                  | `[x, y]` para uma linha                                                                            | nenhum               | Ponto final de uma linha, relativo à parte                      |
| parte    | `direction`                           | `vertical` ou `horizontal`                                                                         | `vertical`           | Sentido de um gradiente                                         |
| parte    | `width`, `height`                     | pixels inteiros                                                                                    | por tipo             | Tamanho da parte                                                |
| parte    | `x`, `y`, `alpha`                     | pixels inteiros; 0 a 1                                                                             | `0`, `1`             | Deslocamento e nível de transparência                           |

### Chaves de evento do cliente

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note.pling" }
```

| Chave        | Obrigatório                 | Valor                                                                                                                                                  | Predefinição | O que faz                                                            |
| ------------ | --------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------ | -------------------------------------------------------------------- |
| `requires`   | não                         | lista de textos                                                                                                                                        | nenhum       | Mods, namespaces ou opções `config:` que têm de estar presentes      |
| `event`      | sim                         | `client_start`, `client_login`, `client_logout`, `client_tick`, `debug_text`, `block_highlight`, `tooltip`, `screen_open`, `key_press`, `client_event` | nenhum       | O tipo                                                               |
| `every`      | não                         | ticks inteiros, pelo menos 1                                                                                                                           | `20`         | Só para `client_tick`                                                |
| `filter`     | não                         | `dimension`; também `item` para `tooltip`, `block` e `item` para `block_highlight`                                                                     | todos        | Que eventos contam                                                   |
| `when`       | não                         | objeto                                                                                                                                                 | nenhum       | Condições que o cliente consegue testar; as outras recusam a entrada |
| `show`       | não                         | lista de ids de ficheiros de HUD                                                                                                                       | nenhum       | Elementos do HUD a mostrar                                           |
| `hide`       | não                         | lista de ids de ficheiros de HUD                                                                                                                       | nenhum       | Elementos do HUD a esconder                                          |
| `sound`      | não                         | id de evento sonoro                                                                                                                                    | nenhum       | Som a tocar                                                          |
| `volume`     | não                         | número                                                                                                                                                 | `1.0`        | Volume do som                                                        |
| `pitch`      | não                         | número                                                                                                                                                 | `1.0`        | Altura do som                                                        |
| `line`       | obrigatório em `debug_text` | texto com `{name}`                                                                                                                                     | nenhum       | Linha de F3 acrescentada                                             |
| `side`       | não                         | `left` ou `right`                                                                                                                                      | `left`       | Coluna do F3 para a linha                                            |
| `color`      | não                         | cor hexadecimal                                                                                                                                        | `#000000`    | Cor da caixa em `block_highlight`                                    |
| `alpha`      | não                         | 0 a 1                                                                                                                                                  | `0.4`        | Nível de transparência da caixa em `block_highlight`                 |
| `script`     | não                         | texto                                                                                                                                                  | nenhum       | JavaScript inline, não com `scriptFile`                              |
| `scriptFile` | não                         | caminho em `scripts/`, a terminar em `.js`                                                                                                             | nenhum       | Ficheiro de script do mesmo namespace                                |
| `key`        | `key_press` obrigatório     | id de atalho                                                                                                                                           | nenhum       | Atalho que a entrada escuta                                          |
| `class`      | `client_event` obrigatório  | nome completo da classe de evento                                                                                                                      | nenhum       | Classe de evento a escutar                                           |
| `bus`        | não                         | `forge`, `terrain_gen`, `ore_gen`                                                                                                                      | `forge`      | Barramento da classe, só `client_event`                              |
| `subclasses` | não                         | booleano                                                                                                                                               | `false`      | Também corre para as classes que estendem `class`                    |

As chaves de `when` que o cliente não consegue ler recusam a entrada de evento do cliente: `environments`, `season`, `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, e as chaves de equipa, pontuação e dieta. Um `when` com `script` também é recusado. `hud_draw` é uma parte de tipo `script` de um ficheiro de HUD, não um tipo aqui, e `screen_close` é recusado ao carregar. Scripts: [Eventos do cliente](09-control-1.md#eventos-do-cliente).

### Chaves do visualizador

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"] }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| Chave          | Obrigatório | Valor                                                          | Predefinição | O que faz                                                                                               |
| -------------- | ----------- | -------------------------------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------- |
| `requires`     | não         | lista de textos                                                | nenhum       | Mods, namespaces ou opções `config:` que têm de estar presentes                                         |
| `info`         | não         | lista de objetos com `items` e `text`                          | nenhum       | Uma página de descrição no JEI para os itens indicados; `text` é uma chave de idioma                    |
| `hide_recipes` | não         | seletor de receitas, mais `types` com ids de categorias do JEI | nenhum       | Esconde as receitas de fabrico que o seletor escolhe, e cada categoria em `types`                       |
| `add_items`    | não         | lista de ids de itens, `{nbt}` permitido                       | nenhum       | Pilhas de itens acrescentadas à lista de itens do JEI; uma que difira só pelo NBT precisa de `subtypes` |
| `hide_items`   | não         | lista de nomes de blocos e itens, `#minério` permitido         | nenhum       | Itens escondidos da lista de itens do JEI                                                               |
| `hide_fluids`  | não         | lista de nomes de fluidos                                      | nenhum       | Fluidos escondidos da lista de ingredientes do JEI                                                      |
| `subtypes`     | não         | objeto, id do item para lista de chaves NBT                    | nenhum       | Chaves NBT que fazem as pilhas de um item contar como entradas diferentes                               |
| `catalysts`    | não         | lista de objetos com `category` e `items`                      | nenhum       | Itens mostrados como catalisador de uma categoria do JEI                                                |
| `groups`       | não         | lista de objetos                                               | nenhum       | Não suportado no JEI: registado no log uma vez e não mostrado                                           |

## Lista de pastas

*referência*

Todas as pastas, com o seu caminho completo e uma ligação para a secção que as descreve, estão em [Onde ficam os ficheiros](01-getting-started.md#onde-ficam-os-ficheiros).

## Comandos

*referência*

### Os teus próprios comandos

*comandos*

`/rdpl` corre na tua própria máquina e não precisa de permissões, porque tudo o que toca é teu. Um reload volta a examinar a pasta que possuis, volta a aplicar as tuas [substituições de propriedades](03-blocks-and-items-2.md#substituições-de-propriedades) à tua própria cópia dos blocos e itens, e atualiza os teus próprios recursos; não chega a nenhum servidor, por isso a cópia do servidor é recarregada com `/rdplserver reload`. Em modo de um jogador as duas são uma só máquina, pelo que `/rdpl reload` também recarrega as tabelas de saque, os progressos e as funções do servidor integrado, tal como o reload do próprio vanilla. Funciona em qualquer servidor, tenha ou não o mod.

| Comando                                                                                       | Nível         | O que faz                                                                                                                                                                                                                                                   |
| --------------------------------------------------------------------------------------------- | ------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                  | nenhum        | Todos os pacotes carregados, a sua prioridade e o que contêm. Clica num pacote para procurar um ficheiro nele                                                                                                                                               |
| `/rdpl which <namespace:path>`                                                                | nenhum        | Que pacote fornece um dado ficheiro, e que pacotes ele esconde                                                                                                                                                                                              |
| `/rdpl reload`                                                                                | nenhum        | Volta a examinar a pasta, volta a aplicar as tuas substituições de propriedades e atualiza os teus próprios recursos. Não chega a nenhum servidor, por isso a cópia do servidor é recarregada com `/rdplserver reload`; as receitas precisam de um reinício |
| `/rdpl reload <group>`                                                                        | nenhum        | Recarrega apenas um tipo, `textures`, `models`, `languages`, `sounds` ou `shaders`                                                                                                                                                                          |
| `/rdpl unused`                                                                                | nenhum        | Ficheiros nos teus pacotes que nada pediu ainda, normalmente um erro de digitação num caminho                                                                                                                                                               |
| `/rdpl config unused`                                                                         | nenhum        | Ficheiros de opções em `rdploader/config` que nenhum pacote instalado define já                                                                                                                                                                             |
| `/rdpl config prune`                                                                          | nenhum        | Apaga esses ficheiros                                                                                                                                                                                                                                       |
| `/rdpl pixelmap <namespace:path>`                                                             | nenhum        | No que um [mapa de píxeis](03-blocks-and-items-1.md#texturas-escritas-como-mapas-de-píxeis) resultou, carácter a carácter                                                                                                                                   |
| `/rdpl biome list`                                                                            | nenhum        | Todos os biomas que podem ser gerados, e o seu id                                                                                                                                                                                                           |
| `/rdpl biome list all`                                                                        | nenhum        | O mesmo, incluindo os biomas que nada pode gerar                                                                                                                                                                                                            |
| `/rdpl biome here`                                                                            | nenhum        | O bioma em que estás                                                                                                                                                                                                                                        |
| `/rdpl dumpregistry`                                                                          | o do servidor | Ligado. Escreve cada id de bloco e item, com metas e NBT predefinido, em `rdpl-registry.txt` na pasta do servidor                                                                                                                                           |
| `/rdpl biome find <name>`                                                                     | o do servidor | Ligado. Passado a `/rdplserver biome find`, o único lado que conhece a semente                                                                                                                                                                              |
| `/rdpl team`                                                                                  | nenhum        | As equipas que um pacote pôs em campo, cada uma na sua própria cor, a que pertences e quem lidera cada uma                                                                                                                                                  |
| `/rdpl team join [name]`                                                                      | nenhum        | Entra numa equipa. Só são oferecidas as equipas que um pacote deixa abertas; uma equipa de mobs não é uma em que se possa entrar. Omite o nome para seres colocado na equipa com menos jogadores entre as que aceitam jogadores por `balance`               |
| `/rdpl team leave`                                                                            | nenhum        | Sai da equipa em que estás                                                                                                                                                                                                                                  |
| `/rdpl team vote <player>`                                                                    | nenhum        | Vota em quem lidera a tua equipa, onde o pacote escolhe o seu líder por votação. Um empate deixa ninguém a liderar                                                                                                                                          |
| `/rdpl team claim`                                                                            | nenhum        | Toma a liderança da tua equipa, onde o pacote permite que seja reclamada e ninguém na equipa a detém                                                                                                                                                        |
| `/rdpl round start`                                                                           | nenhum        | Inicia a ronda, onde o pacote a mantém num lobby (`opens.by`). Para o líder de uma equipa, ou um operador                                                                                                                                                   |
| `/rdpl round reset`                                                                           | nenhum        | Repõe a ronda em curso, ou convoca uma votação para isso, conforme o `reset` do pacote permite. Para o líder de uma equipa, um jogador numa equipa que o pacote deixe convocar uma votação, ou um operador                                                  |
| `/rdpl round vote yes`, `no`                                                                  | nenhum        | Vota numa votação em curso para repor a ronda. Para um jogador numa equipa                                                                                                                                                                                  |
| `/rdpl team members [side]`                                                                   | nenhum        | Ligado. Os jogadores de cada lado, ou do lado indicado                                                                                                                                                                                                      |
| `/rdpl team join <side> <player>`                                                             | o do servidor | Ligado. Põe um jogador num lado de imediato, disparando `team_join`. Para um operador                                                                                                                                                                       |
| `/rdpl round end`                                                                             | o do servidor | Ligado. Termina a ronda em curso pelo fim normal, disparando `round_end`. Para um operador                                                                                                                                                                  |
| `/rdpl round scores`                                                                          | nenhum        | Ligado. A pontuação de cada lado nesta ronda                                                                                                                                                                                                                |
| `/rdpl intro [player] [now]`                                                                  | nenhum        | Ligado. Repete a introdução na próxima entrada, ou com `now` de imediato. Outro jogador precisa de um operador                                                                                                                                              |
| `/rdpl oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `game` | o do servidor | Ligado. Passado palavra por palavra a `/rdplserver`, que decide, por isso vê a tabela abaixo                                                                                                                                                                |

**Que subcomandos do servidor estão ligados, e porque não estão os restantes.** Um subcomando do servidor recebe uma passagem exatamente quando o cliente não tem significado próprio para esse nome: `oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `team` e `game` só podem significar o do servidor, pelo que `/rdpl` os entrega ao servidor. Os seis que o cliente também tem, `reload`, `list`, `which`, `unused`, `config` e `biome`, mantêm o seu próprio significado sobre os teus pacotes e o teu cliente, e reencaminhá-los tirava-lhes isso. `biome find` é a única parte de um nome partilhado que pertence de qualquer modo ao servidor, uma vez que só o servidor conhece a semente do mundo, por isso essa forma é passada enquanto `biome list` e `biome here` ficam contigo. Isso também resolve a permissão: a verificação de operador do próprio servidor decide, e um cliente não a pode contornar nem receber uma resposta fabricada.

**`/rdpl` chega também ao comando do servidor.** Tudo o que `/rdpl` não trata por si, `oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `team` e `game`, é passado diretamente a `/rdplserver` e oferecido no completar com tab, de modo que há um só comando a escrever em modo de um jogador. É passado palavra por palavra e o servidor decide como sempre decidiu, permissões incluídas, por isso nada se abre ao escrever o nome mais curto. Os subcomandos que ambos têm, `reload`, `list`, `which`, `unused`, `biome` e `config`, ficam com `/rdpl` e significam os pacotes do próprio cliente. `biome find` é a única exceção dentro de um nome partilhado: só o servidor conhece a semente do mundo, por isso essa forma é passada enquanto `biome list` e `biome here` respondem a partir do teu próprio cliente.

**Edição do dia a dia:** `/rdpl reload textures` é muito mais rápido do que F3+T num modpack grande. F3+T continua a funcionar e recarrega tudo. Usa `/rdpl reload` simples quando *acrescentas* ou *apagas* um ficheiro, uma vez que isso altera o que a pasta contém.

### Comandos do servidor

*comandos*

Num servidor dedicado, `/rdplserver` faz o mesmo para a cópia da pasta do próprio servidor. A coluna Nível é o nível de permissão de que um remetente precisa: `3` é um operador, `2` admite também blocos de comandos, `0` é qualquer jogador, e `4` está acima de operador e não chega a ninguém. Só `intro`, `team`, `card`, `data` e as três formas de `goto` estão abertos abaixo de operador, e `goto` é a que um pacote pode mover.

#### Pacotes e ficheiros

*comandos do servidor*

| Comando                                                                       | Nível | O que faz                                                                                                                                                                                                                                                                                                                             |
| ----------------------------------------------------------------------------- | ----- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver reload`                                                          | 3     | Volta a examinar a pasta do servidor e recarrega as pastas da tabela abaixo                                                                                                                                                                                                                                                           |
| `/rdplserver list`                                                            | 3     | Todos os pacotes que o servidor carregou, a sua prioridade e o que contêm                                                                                                                                                                                                                                                             |
| `/rdplserver which <namespace:path>`                                          | 3     | Que pacote fornece um dado ficheiro, e que pacotes ele esconde                                                                                                                                                                                                                                                                        |
| `/rdplserver unused`                                                          | 3     | Ficheiros nos pacotes do servidor que nada pediu                                                                                                                                                                                                                                                                                      |
| `/rdplserver config unused`                                                   | 3     | Ficheiros de opções em `rdploader/config` que nenhum pacote instalado define já                                                                                                                                                                                                                                                       |
| `/rdplserver config prune`                                                    | 3     | Apaga esses ficheiros                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver dumpregistry`                                                    | 3     | Escreve cada id de bloco e item, com metas, variantes e NBT predefinido, em `rdpl-registry.txt` na pasta do servidor e responde com o caminho e as contagens                                                                                                                                                                          |
| `/rdplserver weight [player]`                                                 | 3     | Mostra o peso transportado do jogador, o limite, o escalão e a velocidade de movimento, ou diz que os pesos de itens estão desligados                                                                                                                                                                                                 |
| `/rdplserver weight held`                                                     | 3     | Mostra o peso do item na mão principal: de cada um, do monte inteiro, e do item sozinho quando é um recipiente que conta o seu conteúdo                                                                                                                                                                                               |
| `/rdplserver locks [player]`                                                  | 3     | Mostra que grupos de [bloqueio de item](04-crafting-loot-and-trade.md#bloqueios-de-itens) estão abertos para o jogador e quantas receitas os [bloqueios de receita](04-crafting-loot-and-trade.md#bloqueios-de-receitas) lhe tapam (as primeiras dez pelo nome). Diz isso quando não há bloqueios definidos                           |
| `/rdplserver ender <player> list`                                             | 3     | Lista os espaços do [armazenamento ender](03-blocks-and-items-1.md#contentores) do jogador, online ou não                                                                                                                                                                                                                             |
| `/rdplserver ender <player> give`                                             | 3     | Move a pilha de itens na tua mão principal para o armazenamento ender do jogador, juntando primeiro às pilhas iguais, e diz isso quando não há espaço                                                                                                                                                                                 |
| `/rdplserver ender <player> take <slot>`                                      | 3     | Move a pilha desse espaço (contando a partir de 1) para o teu inventário; o que não couber fica no espaço                                                                                                                                                                                                                             |
| `/rdplserver ender <player> clear [slot]`                                     | 3     | Esvazia esse espaço, ou todo o armazenamento ender se não se indicar um espaço                                                                                                                                                                                                                                                        |
| `/rdplserver scriptdata list world`                                           | 3     | Lista as chaves dos [dados de script](09-control-1.md#scripts) do mundo. Diz isso quando estão vazios                                                                                                                                                                                                                                 |
| `/rdplserver scriptdata list player <player>`                                 | 3     | Lista as chaves dos dados de script desse jogador online                                                                                                                                                                                                                                                                              |
| `/rdplserver scriptdata list team <team>`                                     | 3     | Lista as chaves dos dados de script dessa equipa. A equipa tem de ser uma que um pacote defina                                                                                                                                                                                                                                        |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`    | 3     | Mostra o valor de uma chave: texto, um número, ou true ou false. Recusado quando a chave não está definida                                                                                                                                                                                                                            |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>` | 3     | Remove uma chave. Recusado quando a chave não está definida                                                                                                                                                                                                                                                                           |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`        | 3     | Remove cada chave desse âmbito                                                                                                                                                                                                                                                                                                        |
| `/rdplserver diet <player> [get]`                                             | 3     | Mostra quantos alimentos diferentes o jogador tem na memória de dieta e quantos alimentos já comeu. Recusado quando nenhum pacote define uma [dieta](04-crafting-loot-and-trade.md#variedade-alimentar)                                                                                                                               |
| `/rdplserver diet <player> reset`                                             | 3     | Limpa os alimentos comidos pelo jogador e repõe-nos no estado inicial, depois mostra as novas contagens                                                                                                                                                                                                                               |
| `/rdplserver hearts <player> [get]`                                           | 3     | Mostra os corações atuais do jogador e a vida máxima                                                                                                                                                                                                                                                                                  |
| `/rdplserver hearts <player> reset`                                           | 3     | Repõe os contadores de corações do jogador nos corações iniciais, como faz uma reposição de ronda: os contadores de perdas ficam, o resto é limpo. Depois mostra os novos corações                                                                                                                                                    |
| `/rdplserver exposure <player> [get]`                                         | 3     | Mostra cada [exposição](05-creatures-and-hazards-2.md#exposições) com o nível atual do jogador e o seu nível mais alto. Recusado quando nenhum pacote define uma exposição                                                                                                                                                            |
| `/rdplserver exposure <player> reset`                                         | 3     | Limpa todos os níveis de exposição e temporizadores de dano do jogador. Um jogador que ainda esteja na fonte recebe o nível de volta na análise seguinte                                                                                                                                                                              |
| `/rdplserver schedule list`                                                   | 3     | Lista cada [agendamento](05-creatures-and-hazards-1.md#agendamentos) com o seu id, a função que executa e quando corre a seguir: em quantos ticks, depois diariamente para um agendamento `at`, ou nunca mais para um agendamento de uma só vez que já correu. O id é o `id` do ficheiro, ou o nome do ficheiro quando não tem nenhum |
| `/rdplserver schedule run <id>`                                               | 3     | Executa a função desse agendamento agora, como o servidor, sejam quais forem as suas condições, e deixa o temporizador como estava                                                                                                                                                                                                    |

`/rdplserver reload` volta a examinar a pasta primeiro, depois recarrega as pastas desta tabela, e acrescenta, remove e reajusta os níveis dos [comandos de pacote](#comandos-do-pacote). Tudo o resto é lido uma vez quando o servidor arranca, por isso uma alteração precisa de um reinício. As pastas de receitas estão neste segundo grupo: `recipes`, `recipe_swaps`, `craft_rules` e `recipe_removals` são aplicadas enquanto o jogo constrói as receitas ao arrancar, e um recarregamento não volta a fazer isso. `recipe_locks` é a única pasta de receitas que recarrega.

| Pastas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | Recarrega com `/rdplserver reload`                                                                                                                                                                                    |
| -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancements`, `loot_tables`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | Sim, o jogo recarrega as suas próprias cópias                                                                                                                                                                         |
| `config`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Sim, lido na análise                                                                                                                                                                                                  |
| `teams`, `scoring`, `dice`, `games`, `cards`, `dialogs`, `hearts`, `diets`, `scripts`, `syncdata`, `zones`, `hurt_rules`, `schedules`, `spawn_locks`, `spawn_swaps`, `item_locks`, `recipe_locks`, `weights`, `overrides`, `entity_overrides`, `brewing`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Sim, cada um é carregado de novo pelo recarregamento                                                                                                                                                                  |
| `loot_injections`, `loot_removals`, `block_drops`, `player_loot`, `soulbound`, `columns`, `veins`, `paired_doors`, `carries`, `harvests`, `flower_spreads`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | Sim, cada um é lido de novo depois da análise                                                                                                                                                                         |
| `blocks`, `items`, `fluids`, `fluid_rules`, `materials`, `tabs`, `sounds`, `potions`, `potion_types`, `enchantments`, `recipes`, `recipe_swaps`, `craft_rules`, `recipe_removals`, `furnace`, `fuels`, `functions`, `worldgen`, `worldtemplates`, `gates`, `exposures`, `caveregions`, `dimensions`, `celestial`, `portalframes`, `worldintro`, `structures`, `villages`, `structuremaps`, `citymaps`, `pathintersects`, `dungeons`, `dungeonthemes`, `blastplaster`, `gamerules`, `raids`, `biomes`, `entities`, `villagers`, `trades`, `tooltips`, `oredict`, `langgates`, `registry_remap`, `disabled`, `hardness`, `mob_drops`, `anvils`, `affixes`, `gems`, `enchanting`, `sleeping`, `leaf_decay`, `orders`, `ranks`, `commands`, `command_guards` | Não, são lidos no arranque e precisam de um reinício                                                                                                                                                                  |
| `for_each`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | Sim, os geradores correm de novo. Uma alteração aos ficheiros `items`, `blocks`, `recipes`, `furnace` ou `oredict` que eles escrevem precisa de um reinício; ver [Geradores](04-crafting-loot-and-trade.md#geradores) |

#### Mundo e geração

*comandos do servidor*

| Comando                                   | Nível | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ----------------------------------------- | ----- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver oregen`                      | 3     | Totais acumulados da geração de minérios que foi bloqueada, por mod e tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver generators`                  | 3     | Totais acumulados dos geradores de mundo que foram bloqueados, por mod e tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver biome`                       | 3     | Todos os biomas que podem ser gerados no servidor                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver biome list [all]`            | 3     | O mesmo com o id de cada bioma, e `all` inclui os que nada pode gerar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver biome here`                  | 3     | O bioma em que estás, depois a região de caverna (ou `none`) e as estruturas aí. A consola não está em lado nenhum, por isso daí pede um jogador em vez disso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver biome here <player>`         | 3     | O bioma, a região de caverna e as estruturas nesse jogador, que é a forma que a consola e um script querem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver biome find <name>`           | 3     | O local mais próximo onde um bioma é gerado, sem gerar chunks para procurar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver dimensions`                  | 3     | Todas as dimensões, incluindo as que os pacotes acrescentaram, cada uma com uma segunda linha das suas características (gravidade, dano de queda, gravidade das flechas, duração do dia, chuva, neve), os seus ambientes e o que está em uso, a sua estação e dia, e se o ficheiro sobrepõe uma dimensão existente ou se a dimensão é do próprio pacote                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver vein <entry> [radius]`       | 3     | Onde uma entrada de worldgen da forma `vein` tem os seus filões semeados dentro desse número de chunks (1 a 64, predefinição 8) de onde é executada, os mais próximos primeiro, existam esses chunks ou não. `/rdpl vein` reencaminha para ele                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3     | Sem `grow`, mostra a árvore em crescimento nessa base ou nesse rebento, ou em qualquer bloco que essa árvore colocou: a sua regra ou rebento, a forma escolhida com a sua rotação e espelho, o passo atual face ao total, altura e largura da forma final, fase, modo, progresso até ao próximo passo, idade, o último motivo por que não cresceu, quantos blocos possui e perdeu, e quantos troncos estão soltos do tronco (0 quando está firme). Uma árvore derrubada diz quantas folhas ainda tem de libertar. Diz `no tree at x y z` quando não há nenhuma. `grow n` (1 por predefinição, no máximo 64) dá n passos de uma vez, primeiro as fases do rebento, sem teste de probabilidade, luz ou condições; o espaço continua a ser verificado. Num rebento correspondente com `trees` e ainda sem árvore, o primeiro `grow` inicia-a |

#### Comandos das passagens

*comandos do servidor*

| Comando                                   | Nível | O que faz                             |
| ----------------------------------------- | ----- | ------------------------------------- |
| `/rdplserver gate list`                   | 3     | Todas as passagens e se estão abertas |
| `/rdplserver gate check <player>`         | 3     | Que passagens um jogador transpôs     |
| `/rdplserver gate grant <player> <gate>`  | 3     | Abre uma passagem para um jogador     |
| `/rdplserver gate revoke <player> <gate>` | 3     | Fecha-a de novo                       |

#### Comandos de dados sincronizados

*comandos do servidor*

`<target>` é `world`, ou um jogador: um nome, ou um seletor que escolhe um jogador. `<team>` é um nome de equipa do scoreboard. `<name>` é o nome do valor. Cada comando responde no chat, e uma definição que as regras recusam diz isso ali e no registo.

| Comando                                                  | Nível | O que faz                                                                                                                                                                                    |
| -------------------------------------------------------- | ----- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`           | 2     | Define um valor declarado, do tipo com que foi declarado. O texto pode ter espaços                                                                                                           |
| `/rdplserver data set <target> <name> <type> <value>`    | 2     | Define um valor indicando o seu tipo, `text`, `number` ou `bool`. Um nome sem ficheiro precisa do tipo, e um com ficheiro precisa do seu próprio tipo. Um bool é `true`, `false`, `1` ou `0` |
| `/rdplserver data add <target> <name> <amount>`          | 2     | Soma um número a um valor numérico, a partir da sua predefinição ou de 0. Um valor que não é um número é recusado                                                                            |
| `/rdplserver data remove <target> <name>`                | 2     | Remove o valor, pelo que volta a aparecer a predefinição, ou nada                                                                                                                            |
| `/rdplserver data get <target> <name>`                   | 2     | Diz o que uma leitura dá: para um jogador o seu valor, depois o da equipa, depois o do mundo, depois a predefinição; para o mundo o seu valor, depois a predefinição                         |
| `/rdplserver data list [target]`                         | 2     | Lista os valores definidos para um alvo, o mundo se for omitido. As predefinições não são listadas                                                                                           |
| `/rdplserver data team <team> set <name> <value>`        | 2     | Define um valor declarado para uma equipa, do tipo com que foi declarado. Uma equipa que não existe é recusada                                                                               |
| `/rdplserver data team <team> set <name> <type> <value>` | 2     | Define um valor de equipa indicando o seu tipo, como para um jogador                                                                                                                         |
| `/rdplserver data team <team> add <name> <amount>`       | 2     | Soma um número ao valor numérico da equipa, a partir da sua predefinição ou de 0                                                                                                             |
| `/rdplserver data team <team> remove <name>`             | 2     | Remove o valor da equipa, para que o valor do mundo, a sua predefinição, ou nada, volte a aparecer para os seus membros. Funciona para uma equipa que já não existe                          |
| `/rdplserver data team <team> get <name>`                | 2     | Diz o valor próprio da equipa, depois a predefinição                                                                                                                                         |
| `/rdplserver data team <team> list`                      | 2     | Lista os valores definidos para uma equipa. As predefinições não são listadas                                                                                                                |

#### Comandos de rota

*comandos do servidor*

| Comando                                                          | Nível | O que faz                                                                                                                                                                                                                     |
| ---------------------------------------------------------------- | ----- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver portway list <player>`                              | 2     | As paragens da lista de um jogador                                                                                                                                                                                            |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`     | 2     | Adiciona a rota nessa posição à lista que o `scope` indica: a lista global para uma rota global, a lista da equipa do jogador para uma rota `team`, caso contrário a do próprio jogador. Sem a dimensão, vale a de quem envia |
| `/rdplserver portway forget <player> <x> <y> <z> [dimension]`    | 2     | Remove uma paragem da lista de um jogador                                                                                                                                                                                     |
| `/rdplserver portway forget <player> all`                        | 2     | Esvazia a lista de um jogador                                                                                                                                                                                                 |
| `/rdplserver portway forget <player> network <name>`             | 2     | Remove as paragens de uma rede                                                                                                                                                                                                |
| `/rdplserver portway global list`                                | 2     | As paragens que todos os jogadores conhecem, os portways com `global` definido                                                                                                                                                |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`      | 2     | Remove uma paragem da lista global partilhada; `all` e `network <name>` funcionam no lugar da posição                                                                                                                         |
| `/rdplserver portway team <name> list`                           | 2     | As paragens que uma equipa partilha                                                                                                                                                                                           |
| `/rdplserver portway team <name> forget <x> <y> <z> [dimension]` | 2     | Remove uma paragem da lista de uma equipa; `all` e `network <name>` funcionam no lugar da posição                                                                                                                             |
| `/rdplserver portway send <player> <x> <y> <z> [dimension]`      | 2     | Envia um jogador para a rota dessa posição, com o transporte, os sons, as partículas e o cartão de chegada, e sem a passagem, o preço nem a espera                                                                            |
| `/rdplserver portway cooldown <player> <seconds>`                | 2     | Define quanto tempo um jogador tem de esperar antes da próxima viagem. `0` apaga-a                                                                                                                                            |

#### Comandos de pré-geração

*comandos de servidor*

| Comando                               | Nível | O que faz                                                                                                                               |
| ------------------------------------- | ----- | --------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>`         | 3     | Gera todos os chunks dentro desse número de chunks do local onde é executado. Ver [Pré-geração](07-generating-the-world.md#pré-geração) |
| `/rdplserver pregen <radius> relight` | 3     | Executa apenas a passagem de iluminação sobre terreno que já existe                                                                     |
| `/rdplserver pregen status`           | 3     | Em que ponto vai uma execução                                                                                                           |
| `/rdplserver pregen stop`             | 3     | Termina a execução                                                                                                                      |

#### Jogadores, equipas e rondas

*comandos de servidor*

| Comando                                                                                  | Nível | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ---------------------------------------------------------------------------------------- | ----- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver intro [player] [now]`                                                       | 0     | Deixa a introdução do mundo tocar de novo na próxima entrada, ou com `now` toca-a de imediato, do mesmo modo que a chamada de script `rdpl.playIntro()`. Sem jogador é a tua, e qualquer jogador a pode executar. Indicar outro jogador exige nível 3. `now` não faz nada para um jogador num cliente vanilla, para um que já esteja a ler a introdução, ou para um sem página                                                                                                                                                                                                         |
| `/rdplserver sneak [on\|off]`                                                            | 0     | Liga ou desliga o crescimento ao agachar para ti onde o ambiente tem `growth.sneak.toggle` (sem palavra nenhuma não muda nada); noutro sítio só diz que o efeito está desligado. Qualquer jogador o pode executar                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver team`, `team join [name]`, `team leave`, `team vote <player>`, `team claim` | 0     | O mesmo que as formas de `/rdpl team` acima, que são reencaminhadas para estas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver round start`                                                                | 0     | O mesmo que `/rdpl round start`, que é reencaminhado para este                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver round reset`, `round vote yes`, `round vote no`                             | 0     | O mesmo que as formas de `/rdpl round` acima, que são reencaminhadas para estas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver card <rule> [players]`                                                      | 2     | Mostra uma [regra de carta](08-game-modes.md#cartas) aos jogadores indicados, ou a ti próprio, pelo id ou nome de ficheiro. `when`, `repeat` e `cooldown` são ignorados                                                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver card <rule> [players] key=value...`                                         | 2     | Como o comando acima, e cada `key=value` substitui `{key}` no título e nas linhas da carta. As palavras depois de um par sem `=` pertencem ao seu valor                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver talk <number>`                                                              | 0     | Escolhe uma resposta pelo número no diálogo aberto. As respostas clicáveis de um cliente vanilla executam-no. [Diálogos](08-game-modes.md#diálogos)                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver talk open <players> <dialog> <npc>`                                         | 2     | Abre um diálogo aos jogadores indicados, com a entidade indicada como interlocutor, pelo id do diálogo ou pelo nome do ficheiro. O interlocutor tem de estar no mesmo mundo e a um máximo de 8 blocos. [Diálogos](08-game-modes.md#diálogos)                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver team members [side]`                                                        | 0     | Os jogadores de cada lado, ou do lado indicado, na cor do lado. Um lado sem ninguém diz isso. O mesmo que `/rdpl team members`, para o qual é passado                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver team join <side> <player>`                                                  | 3     | Põe esse jogador no lado já, pela mesma entrada que o `team join` do próprio jogador usa, para que `team_join` dispare. Entra de imediato mesmo enquanto uma ronda decorre. Recusado para um lado desconhecido ou um que um pacote deixe fechado                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver team set <player> [side]`                                                   | 3     | Põe esse jogador no lado já, pela mesma entrada que `team join <side> <player>`, para que `team_leave` dispare para o lado que deixa e `team_join` para o novo. Sem lado, o jogador vai para o lado mais pequeno que equilibra. Recusado para um lado desconhecido ou um que um pacote deixe fechado                                                                                                                                                                                                                                                                                   |
| `/rdplserver team remove <player>`                                                       | 3     | Tira esse jogador do seu lado, para que `team_leave` dispare. Diz isso quando o jogador não está em lado nenhum                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver round end`                                                                  | 3     | Termina a ronda em curso pelo fim normal, para que as pontuações sejam atribuídas, os resultados sejam mostrados e `round_end` dispare. Recusado quando não há nenhuma ronda em curso, ou o lobby tem uma                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver round scores`                                                               | 0     | A pontuação de cada lado nesta ronda, uma linha por lado na sua cor, listando cada objetivo de pontuação da ronda. O mesmo que `/rdpl round scores`, para o qual é passado                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver raid list`                                                                  | 3     | Cada ataque em curso em qualquer dimensão: o seu ataque, tipo de alvo, dimensão, posição e onda                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver raid stop [raid\|player]`                                                   | 3     | Para os ataques em curso; sem nada indicado, todos; com um ataque indicado, os desse ataque; com um jogador indicado, os ataques a esse jogador ou à sua base. Um ataque parado termina sem vitória nem derrota                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver raid <invasão> [jogador ou x y z]`                                          | 3     | Inicia a [invasão](08-game-modes.md#invasões) indicada num jogador, numa posição ou, sem nenhum dos dois, em si, sem aldeia. É recusado enquanto houver outra invasão em curso dentro de `reach`                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver raid <invasão> base [jogador]`                                              | 3     | Inicia a invasão indicada na base de um jogador ou, sem nenhum, na sua, como descreve [Invasões a bases e jogadores](08-game-modes.md#invasões-a-bases-e-jogadores). É recusado quando nenhuma base qualifica ou já há uma invasão em curso na base desse jogador                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver raid <invasão> player <jogador>`                                            | 3     | Inicia a invasão indicada nesse jogador, onde quer que esteja. É recusado enquanto houver uma invasão em curso nesse jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver environment [<dimensão> <nome>]`                                            | 2     | Muda uma dimensão para um dos seus [ambientes](06-the-world-1.md#ambientes), ou devolve-lhe o seu próprio aspeto com `default`. Sozinho, lista cada dimensão que tem ambientes e o que cada uma está a usar                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver season <dimension> [name]`                                                  | 2     | Mostra a [estação](06-the-world-1.md#estações) atual da dimensão, com o seu dia e o seu lugar no ano. Com um nome, move o relógio da dimensão para o primeiro dia dessa estação: uma dimensão em `ownDay` muda só a sua própria contagem de dias, uma em `worldTime` move a contagem de dias do overworld e assim todas as dimensões nesse relógio, e uma em `totalTime` é recusada, já que esse tempo não pode ser definido. `/rdplserver environment` sem argumentos também termina cada linha com a estação e o dia da dimensão. A mudança de ambiente segue em menos de um segundo |
| `/rdplserver portal list <player>`                                                       | 2     | O portal que o jogador recorda para cada dimensão, e os portais de cada dimensão carregada que o jogador acendeu                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2     | Faz o jogador esquecer o portal recordado dessa dimensão, ou de todas as dimensões sem argumento ou com `all`, para que a próxima travessia encontre ou construa um de raiz. O jogador tem de estar online                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver reset`                                                                      | 3     | Repõe o mapa como o fim de uma ronda o deixa: todos ficam retidos, as entidades são varridas, as pontuações são apagadas, `resetRuns` é executado, os jogadores são levados para `resetSendsTo` e libertados, e abre-se uma ronda com a contagem inicial, como as definições de reposição em [Pré-geração](07-generating-the-world.md#pré-geração) descrevem. Não é reencaminhado a partir de `/rdpl`                                                                                                                                                                                  |
| `/rdplserver ownership sweep [dimension]`                                                | 3     | Carrega cada chunk guardado, um por tick, para que a libertação ou remoção dos blocos dos lados extintos chegue também a chunks que ninguém visita. Sem dimensão, percorre todas as dimensões e depois recontabiliza quantos blocos tem cada dono, esquecendo os donos extintos que não tenham nenhum; com uma dimensão, percorre apenas essa e não recontabiliza nada. Um reinício retoma de onde parou                                                                                                                                                                               |
| `/rdplserver ownership status`                                                           | 3     | Até onde chegou a varredura                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver ownership cancel`                                                           | 3     | Interrompe a varredura                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver claim`                                                                      | 0     | Reclama o chunk onde estás, para a tua equipa ou para ti, conforme indicar `claimWho`. Precisa de `command` em `methods`; o nível é `commandLevel`                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver claim <radius>`                                                             | 0     | Reclama todos os chunks livres num quadrado de tantos chunks à tua volta, até `commandRadius`. Os chunks ocupados são saltados e contados na resposta, e o comando inteiro é recusado se o quadrado ultrapassar o limite                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver claim for <team or player>`                                                 | 2     | Reclama o chunk onde estás para outra equipa ou outro jogador, saltando o limite, `mustTouch`, `minDistance` e `spawnRadius`. Precisa de `opLevel` além do nível do comando                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver unclaim`                                                                    | 0     | Liberta o chunk onde estás, se for teu. Os operadores podem libertar desta forma o chunk de outro dono                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver unclaim <radius>`                                                           | 0     | Liberta os teus chunks num quadrado de tantos chunks à tua volta                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver unclaim all`                                                                | 0     | Liberta todos os chunks que a tua equipa, ou tu, detém                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver claims`                                                                     | 0     | Lista os teus reclamos por dimensão e chunk, agrupados em sequências, com a contagem e o limite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver claims <team or player>`                                                    | 2     | Lista os reclamos de outro dono. Precisa de `opLevel`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |

#### Ir a sítios

*comandos de servidor*

| Comando                             | Nível                | O que faz                                                                                                                                                                                                                                                                |
| ----------------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver goto <structure>`      | `gotoLevel`, `3`     | Leva-te à mais próxima onde ninguém foi ainda, procurando sem gerar o terreno pelo caminho                                                                                                                                                                               |
| `/rdplserver goto <structure> next` | `gotoNextLevel`, `3` | Leva-te em frente até à mais próxima a que ainda não foste levado nesta sessão, tenha sido visitada antes ou não                                                                                                                                                         |
| `/rdplserver goto <structure> back` | `gotoBackLevel`, `3` | Leva-te à anterior, recuando pelos sítios para onde esta sessão te enviou                                                                                                                                                                                                |
| `/rdplserver goto <biome>`          | `gotoLevel`, `3`     | Leva-te ao sítio mais próximo desse bioma, indicado pelo id, como `minecraft:river`, e deixa-te à superfície; `next` e `back` funcionam como para uma estrutura. Um bloco de comandos ou a consola podem sempre executar qualquer `goto`, digam o que disserem os níveis |

#### Jogos

*comandos de servidor*

| Comando                                                    | Nível                 | O que faz                                                                                                                                                                                 |
| ---------------------------------------------------------- | --------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver game coin`                                    | 0                     | Lançar uma moeda. Cara conta como 1, coroa como 0                                                                                                                                         |
| `/rdplserver game die <sides>`                             | 0                     | Lançar um dado de 2 a 1000 faces                                                                                                                                                          |
| `/rdplserver game die <name>`                              | 0                     | Lançar um [dado do pacote](08-game-modes.md#dados-e-baralhos) segundo os seus pesos                                                                                                       |
| `/rdplserver game dice <roll>`                             | 0                     | Lançar até 100 dados e somá-los, como `2d6`, `d20` ou `3d8-2`. Cada dado é mostrado                                                                                                       |
| `/rdplserver game advantage [roll]`, `disadvantage [roll]` | 0                     | Lançar duas vezes e ficar com o total mais alto, ou o mais baixo. O lançamento é `1d20` quando omitido                                                                                    |
| `/rdplserver game pick player`                             | 0                     | Escolher ao acaso um jogador ligado                                                                                                                                                       |
| `/rdplserver game pick team [team]`                        | 0                     | Escolher ao acaso uma equipa do quadro de pontuação, ou um membro ligado da equipa indicada                                                                                               |
| `/rdplserver game deck draw <name>`                        | 0                     | Tirar uma carta do que resta de um baralho do pacote                                                                                                                                      |
| `/rdplserver game deck left <name>`                        | 0                     | Quantas cartas restam no baralho                                                                                                                                                          |
| `/rdplserver game deck shuffle <name>`                     | 2                     | Voltar a pôr todas as cartas                                                                                                                                                              |
| `/rdplserver game teamroll [roll]`                         | 0                     | Todos os do lado de quem envia lançam e vence o mais alto, com empate decidido à sorte. Sem equipas, quem envia lança sozinho                                                             |
| `/rdplserver game tiebreak [objective]`                    | 2                     | Sortear um dos lados empatados no topo de um objetivo: o indicado, senão o primeiro objetivo de pontuação com `tiebreak`, senão o primeiro                                                |
| `/rdplserver game board list`                              | 0                     | Todos os tabuleiros do mundo, com o seu jogo, posição e estado                                                                                                                            |
| `/rdplserver game board start <game> <board> [x y z]`      | 2                     | Montar um tabuleiro onde quem envia está, ou na posição indicada, e colocar as suas peças                                                                                                 |
| `/rdplserver game board end <board>`                       | 2                     | Remover um tabuleiro e as suas peças                                                                                                                                                      |
| `/rdplserver game board show <board>`                      | 0                     | A posição em letras, fila a fila, com quem tem cada lado, o seu tempo e de quem é a vez                                                                                                   |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0                     | Mover uma peça por nomes de casas, como `e2 e4`, com a peça em que uma promoção se transforma                                                                                             |
| `/rdplserver game board resign <board>`                    | 0                     | Desistir da partida                                                                                                                                                                       |
| `/rdplserver game board draw <board>`                      | 0                     | Oferecer empate, ou aceitar a oferta do outro lado                                                                                                                                        |
| `/rdplserver game board takeback <board>`                  | 0                     | Pedir para desfazer a última jogada, ou concordar com o pedido do outro lado                                                                                                              |
| `/rdplserver game board ai <board> <side> <level>`         | 2                     | Pôr o computador a jogar um lado num nível de 1 a 4, ou devolvê-lo com 0                                                                                                                  |
| `/rdplserver game last [count]`                            | 0                     | Os últimos lançamentos, do mais recente para o mais antigo: 10, ou a quantidade indicada até 50                                                                                           |
| `/rdplserver game pass`                                    | 0                     | Termina antes do tempo a vez do lado de quem envia quando um ficheiro de pontuação joga por turnos. A partir de um bloco de comandos ou da consola, termina a vez de quem estiver a jogar |
| `/rdplserver game <roll> store <objective>`                | conforme o lançamento | Escreve o número do lançamento na pontuação de quem envia nesse objetivo                                                                                                                  |
| `/rdplserver game <roll> audience <who>`                   | conforme o lançamento | Altera quem é informado do lançamento, como listado abaixo                                                                                                                                |

Qualquer lançamento pode terminar com `store <objective>`, que grava o seu número na pontuação de quem envia nesse objetivo, e `audience <who>`, que substitui a predefinição do pacote: `self`, `team` (o lado de quem envia, ou só quem envia sem equipas), `all`, `radius <blocks>` (jogadores no mesmo mundo dentro dessa distância) ou `silent`, que apenas grava. `/rdpl game` é reencaminhado para ele.

### Quem pode usar goto

*comandos*

**Abrir o `goto`.** Todas as partes de `/rdplserver` exigem um operador, nível 3, exceto `intro` e `team`, que são comandos do próprio jogador e sempre de nível 0, e `card`, que é de nível 2 para que um bloco de comandos possa mostrar uma carta, e `game`, cujas partes têm [níveis próprios](#quem-pode-usar-game). As três formas de `goto` são a única coisa que um pacote decide: cada uma tem um nível de permissão próprio que um pacote ou a config pode baixar, separadamente das outras duas e do resto do comando.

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

`locateLevel` está no mesmo grupo e decide quem pode executar o `/locate` vanilla. O valor por omissão `2` é o do vanilla, por isso nada muda até um pack o definir. `0` abre-o a qualquer jogador, `3` deixa-o só para operadores e `4` limita-o aos operadores de nível 4.

| Definição         | O que controla                     |
| ----------------- | ---------------------------------- |
| `locateLevel`     | O `/locate` vanilla                |
| `gotoLevel`       | `goto <structure>`                 |
| `gotoNextLevel`   | `goto <structure> next`            |
| `gotoBackLevel`   | `goto <structure> back`            |
| `gotoPlaceLevels` | Um sítio indicado, nas três formas |

O valor é o nível de permissão de que quem envia precisa. `3` (operador) é a predefinição. `2` admite também moderadores, e `0` abre-o a qualquer jogador. Um bloco de comandos ou a consola podem sempre executar `goto`, digam o que disserem os níveis, pelo que um pacote pode pôr um salto num botão ou numa placa de pressão sem expor o resto de `/rdplserver`. As três definições são independentes: por exemplo, `next` aberto a moderadores para uma visita a aldeias, enquanto `back` continua apenas para operadores.

Como `intro` está aberto a todos, qualquer jogador chega ao próprio `/rdplserver`, pelo que todos os outros subcomandos verificam por conta própria se é um operador e recusam com uma mensagem. O preenchimento automático com Tab acompanha: um não operador recebe `intro`, `team` onde um pacote organiza uma equipa, e também `goto` quando um nível lho permite usar.

`gotoPlaceLevels` substitui as três definições para sítios individuais, como entradas `name=level`, como no exemplo acima. O nome é o que escreverias depois de `goto`: um do vanilla, como `Village` ou `Mansion`, ou um nome registado com `locateAs` numa entrada `imprint`. A correspondência ignora maiúsculas e minúsculas. Um nível `4` fica acima de operador e fecha esse sítio a todos, o que serve para esconder um sítio enquanto o resto de `goto` está aberto. As rotas não são sítios para `goto`: a viagem entre rotas segue as chaves próprias da rota, e `gotoPlaceLevels` não se aplica a ela.

Uma entrada define um nível para as três formas desse sítio. Um sítio que não conste da lista recorre às três definições acima, e um nome não registado nunca corresponde.

O preenchimento automático com Tab segue as mesmas regras, pelo que, depois de `goto`, quem envia só recebe os sítios para onde pode realmente ser levado.

Estas ficam no grupo `commands`, pelo que `control.commands` na config decide se um pacote as pode definir, e `off` aí mantém tudo no nível de operador, seja o que for que um pacote peça.

### Quem pode usar game

*comandos*

Cada parte de `game` tem um nível próprio: 0 para cada lançamento, e 2 para `deck shuffle`, `tiebreak`, `board start`, `board end` e `board ai`. `gameLevels` altera qualquer um deles, como entradas `part=level`, em que a parte é o que vem depois de `game`.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gameLevels": ["coin=0", "deck draw=0", "deck shuffle=3", "tiebreak=4"]
  }
}
```

| Definição    | O que controla                                                                                                                                                                                               |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `gameLevels` | Uma parte de `game`: `coin`, `die`, `dice`, `advantage`, `disadvantage`, `pick`, `deck draw`, `deck shuffle`, `deck left`, `teamroll`, `tiebreak`, `last`, `pass` ou `board` e a sua ação, como `board move` |

A escala é a que `goto` usa, e `4` fecha uma parte a todos. O preenchimento automático com Tab oferece apenas as partes que quem envia pode executar. `gameLevels` fica no grupo `commands`, junto às definições de `goto`.

### Comandos do pacote

*comandos*

`<namespace>/commands/*.json`

O nome do ficheiro é à tua escolha e vários ficheiros acumulam-se. Um ficheiro acrescenta um comando de barra que qualquer pessoa autorizada por `permission` pode escrever, com argumentos tipados, e que executa uma função quando é usado. A função corre como o jogador que escreveu o comando, com nível de permissão 2 para os comandos dentro dela e sem saída no chat, ou como o servidor quando o comando vem da consola ou de um bloco de comandos. Os comandos são adicionados quando o servidor arranca, e `/rdplserver reload` adiciona, altera e remove-os depois disso, por isso um ficheiro novo, alterado ou apagado precisa apenas de um recarregamento. Um comando cujo ficheiro desapareceu responde `The command /<name> is no longer defined by any pack`.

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

| Chave        | Obrigatório                          | Valor                | Predefinição       | O que faz                                                                                                                                                                           |
| ------------ | ------------------------------------ | -------------------- | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | não                                  | texto                | o nome do ficheiro | A palavra escrita depois da barra: letras minúsculas, algarismos e underscores. Qualquer outra coisa é registada e o ficheiro ignorado. Também o é um nome que outro comando já usa |
| `runs`       | um de `runs`, `script`, `scriptFile` | id de função         | nenhum             | A função a executar. Um ficheiro sem nenhuma das três é ignorado e o registo diz isso. Uma função que nenhum pacote fornece é registada sempre que o comando é usado                |
| `permission` | não                                  | inteiro de `0` a `4` | `2`                | O nível de permissão necessário. `0` deixa usar a todos os jogadores, `2` admite também blocos de comandos, `3` é um operador. Um número fora de `0` a `4` é registado e usa-se `2` |
| `args`       | não                                  | lista de objetos     | nenhum             | Os argumentos, pela ordem em que são escritos. Ver abaixo                                                                                                                           |
| `requires`   | não                                  | lista de ids de mods | nenhum             | O ficheiro é saltado a menos que todos estejam carregados. As entradas `config:` e `file:` funcionam como em todo o lado                                                            |
| `script`     | um de `runs`, `script`, `scriptFile` | texto                | nenhum             | JavaScript inline a executar em vez de uma função                                                                                                                                   |
| `scriptFile` | um de `runs`, `script`, `scriptFile` | caminho              | nenhum             | Um caminho dentro de `scripts/` no mesmo namespace, a terminar em `.js`                                                                                                             |

Um ficheiro de comando precisa de exatamente um de `runs`, `script` e `scriptFile`. Um ficheiro sem nenhum é ignorado, e também o é um com mais do que um, e o registo diz isso. Um comando de script recebe cada argumento como uma variável com o mesmo nome: um número inteiro para `int`, um número decimal para `number`, texto para os restantes, e nada quando o argumento foi deixado de fora ou não é um número. Nenhum argumento pode chamar-se `rdpl` ou `sender`, porque o script recebe esses dois também. `sender.reply(text)` responde a quem usou o comando, `sender.getName()` é o nome dele, `sender.isPlayer()` diz se é um jogador e `sender.player()` é esse jogador, ou nada. Um script que falha, não compila ou passa do limite faz o comando responder `The command /<name> failed; the server log names the script`, e o script não é desligado.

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

| Chave      | Obrigatório | Valor                                       | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                           |
| ---------- | ----------- | ------------------------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`     | sim         | texto                                       |              | O nome que a função usa, `$(name)`, em letras minúsculas, algarismos e underscores. Um argumento sem um nome utilizável, ou um segundo com o mesmo nome, é registado e deixado de fora                                                                                                                                              |
| `type`     | não         | `player`, `int`, `number`, `string`, `text` | `string`     | `player` é o nome de um jogador que está online, completado com Tab. `int` é um número inteiro e `number` qualquer número. `string` é uma palavra. `text` é o resto da linha, com espaços, e só pode ser o último argumento, senão o registo diz isso e passa a ser um `string`. Um tipo desconhecido é registado e usa-se `string` |
| `optional` | não         | booleano                                    | `false`      | `true`: o jogador pode deixá-lo de fora. Um argumento obrigatório escrito depois de um opcional é registado e passa a opcional também                                                                                                                                                                                               |
| `default`  | não         | texto                                       | vazio        | O que a função recebe quando um argumento opcional é deixado de fora. Um argumento `player` deixado de fora é o jogador que escreveu o comando, ou uma mensagem de uso errado na consola, e ignora `default`                                                                                                                        |

Escrever poucos argumentos, ou demasiados quando o último não é `text`, mostra a linha de uso, como `/giveruby [who] [count] [note]`, com os argumentos obrigatórios entre ângulos e os opcionais entre parênteses retos. Um valor `string` ou `text` que começa por `@` ou contém um de `{ } " \` ou uma quebra de linha é recusado com a linha de uso, para que um jogador não possa meter um seletor ou texto de comando extra na função. Um `number` é passado escrito em algarismos simples. Antes de a função correr, cada `$(name)` nela é substituído pelo valor do argumento, linha a linha, e uma linha que começa por `$` perde esse `$`. Um `$(name)` para o qual o comando não tem argumento fica como está escrito, e o registo indica-o quando os comandos carregam. Uma função que deixa de ser analisável depois de entrarem os valores é registada e nada é executado.

### Guardas de comandos

*comandos*

`<namespace>/command_guards/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Uma guarda impede um jogador de usar um comando, quer do jogo quer de outro mod, enquanto uma condição se verifica. É lida no arranque e de novo com `/rdplserver reload`.

```json
{
  "guard": "home",
  "unless": { "advancement": "mypack:first_camp" },
  "message": "Build a camp before you use /home"
}
```

| Chave     | Obrigatório | Valor                  | Predefinição                               | O que faz                                                                                                                                                                                                                        |
| --------- | ----------- | ---------------------- | ------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `guard`   | sim         | nome do comando        |                                            | O comando a parar, escrito sem a barra, como `home` ou `tp`. Um alias do comando também conta. Um ficheiro sem nome é ignorado. `rdpl` e `rdplserver` não podem ser protegidos, e o ficheiro é ignorado com uma linha no registo |
| `when`    | não         | objeto                 | sempre                                     | A guarda para o comando só enquanto estas condições se verificam. As mesmas chaves que [Quando](08-game-modes.md#quando) numa carta                                                                                              |
| `unless`  | não         | objeto                 | nenhum                                     | A guarda deixa o comando passar enquanto estas condições se verificam, e para-o caso contrário. As mesmas chaves que `when`                                                                                                      |
| `message` | não         | chave de lang ou texto | a mensagem de erro de permissão do vanilla | Mostrada a vermelho ao jogador parado. Um texto sem espaços que contém um ponto é lido como chave de lang, qualquer outra coisa é mostrada tal como está                                                                         |

Um comando é parado quando `when` se verifica, ou não é dado, e `unless` não se verifica, ou não é dado. Um ficheiro sem nenhuma das duas chaves para o comando para todos, e o registo avisa disso. Um `when` ou `unless` vazio é registado e ignorado. As guardas aplicam-se só a jogadores: a consola e os blocos de comandos nunca são parados, e o registo regista cada paragem com o ficheiro, o comando e o jogador. A primeira guarda que para um comando é a única que fala. Em `unless`, indica a condição que o jogador tem de cumprir para usar o comando; em `when`, a condição sob a qual ele fica fechado.

## Bom saber

*referência*

- O CraftTweaker e o GroovyScript executam-se depois do RDPL, pelo que as suas alterações continuam a prevalecer.
- As receitas só carregam no arranque, pelo que as alterações a receitas exigem um reinício e não um reload.
- As funções guardadas na pasta de dados do próprio mundo continuam a prevalecer sobre uma função de um pacote, e o mesmo vale para os progressos desse mundo.
- Uma estrutura que já foi gerada permanece carregada até saíres do mundo.
- A diferença entre maiúsculas e minúsculas nos nomes de ficheiros importa. Se a capitalização do teu ficheiro não corresponder ao que o jogo pediu, o RDPL carrega-o na mesma, mas avisa-te, porque no Linux não seria encontrado de todo. `warnOnCaseMismatch`, na categoria `packs` da config, desliga o aviso.
- Coloca um `pack.png` em `rdploader` para dar um ícone ao pacote. Sem ele, é mostrado o ícone do RDPL.
- A pasta pode ser movida ou renomeada com a opção `rootDirectory` em `config/mct_resourcedatapackloader_mixin.cfg`. Um caminho absoluto também funciona, e é necessário reiniciar.
- Os blockstates que citam um modelo vanilla simples herdam também as texturas do vanilla. Modelos pai como `cube_all` e `cross` obtêm as suas texturas do blockstate e funcionam bem.
- `forge_marker: 1` não suporta multipart, pelo que os blockstates de trepadeiras têm de ser multipart vanilla simples, com as texturas incorporadas no modelo.
- O ecrã de carregamento do Forge é desenhado em cores escuras, com o logótipo deste mod no lugar do do Forge. `darkSplash`, na categoria `client` da config, repõe as cores do próprio Forge; as cores definidas à mão em `config/splash.properties` ficam como estão de qualquer forma, e é necessário reiniciar.

## Quando algo não funciona

*referência*

**Verifica primeiro `logs/rdpl.log`.** Tudo o que o RDPL faz vai para aí, e não para o log principal. Progressos, tabelas de saque, receitas, funções, estruturas e cada elemento de conteúdo são registados com o pacote de onde vieram, e qualquer coisa malformada é registada com o motivo.

**Os erros são comunicados aos operadores.** Quando um pacote causa um erro ao carregar ou ao correr (um ficheiro que não se consegue interpretar, um script que falha, uma receita ou tabela de saque mal formada), cada operador ligado (nível de permissão 2 ou superior) recebe uma linha no chat: "%s teve erros, consulte o rdpl.log para mais informações". Um operador que esteja desligado recebe-a da próxima vez que entrar. Cada pacote é comunicado uma vez por recarregamento, e a mesma linha vai para `logs/latest.log` pouco depois de o servidor arrancar. A linha indica qual o pacote a verificar; o `rdpl.log` diz o que está errado.

**As texturas e outros recursos são diferentes.** São pedidos com demasiada frequência para serem registados um a um, pelo que `/rdpl unused` lista os ficheiros dos teus pacotes que nada pediu. Executa-o depois de o jogo terminar de carregar. Um ficheiro com o caminho certo é sempre pedido, pelo que o que aparecer listado é normalmente um erro de escrita, mas tem em conta que alguns ficheiros só carregam quando são necessários, como os idiomas diferentes daquele em que jogas.

**Um zip sem um diretório `assets` no seu interior é ignorado,** e o mesmo vale para qualquer pasta em `rdploader`, e o log indica-o.

**`/rdpl which minecraft:textures/blocks/stone.png`** diz-te exatamente que pacote está a fornecer um ficheiro e o que está a sobrepor.

**Para ver o que cada pacote fornece,** põe `logContents` a `true` na categoria `packs` da config. O log passa a nomear cada pacote encontrado e quantos ficheiros de cada tipo fornece. Vem com `false` por predefinição.

**Um pedido de ficheiro com `#` no nome** costuma indicar uma variável de textura num modelo que nada preencheu. `traceUnresolvedVariables`, na mesma categoria, regista um stack trace na primeira vez que um desses é pedido, nomeando quem o pediu. Vem com `false` por predefinição.

**Se suspeitas das otimizações de geração,** `disableOptimizations`, na categoria `worldgen` da config, a `true`, desativa todas as otimizações de pré-geração e de geração, para veres se alguma delas é a causa. Vem com `false` por predefinição e exige reinício.

## Extra: ajustes do vanilla

*referência*

Pequenas alterações ao comportamento do vanilla, cada uma a `true` na categoria de config `tweaks`.

| Opção                  | Predefinição | O que faz                                                                                                                                         |
| ---------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `promptLeafDecay`      | `true`       | `true`: as folhas que perdem a sua árvore decaem em um segundo, em vez de esperarem por random ticks. `false`: as folhas esperam por random ticks |
| `lenientPaths`         | `true`       | `true`: os caminhos de relva podem ser feitos sob um bloco e mantêm-se quando se coloca um por cima. `false`: aplica-se a regra do vanilla        |
| `unbreakableSpawners`  | `false`      | `true`: os geradores de criaturas não podem ser minerados nem explodidos. `false`: podem ser minerados e explodidos como habitualmente            |
| `modernChestPlacement` | `true`       | `true`: os baús juntam-se como a partir da 1.13. `false`: os baús mantêm a colocação da 1.12.2                                                    |

Há mais opções na categoria `content`, e não em `tweaks`:

| Opção                        | Predefinição | O que faz                                                                                                                                              |
| ---------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `cactusMaxHeight`            | `3`          | Altura que o cacto vanilla atinge                                                                                                                      |
| `caneMaxHeight`              | `3`          | Altura que a cana-de-açúcar vanilla atinge                                                                                                             |
| `fluidRules`                 | `true`       | `true`: lê `fluid_rules/*.json`, que ligam reações à água e à lava vanilla. `false`: esses ficheiros não são lidos                                     |
| `fluidReactionsPerChunk`     | `16`         | Pontos de reação que um chunk pode gastar por tick. Uma alteração de bloco custa 1, uma função 4 e uma explosão 16                                     |
| `fluidReactionsPerDimension` | `256`        | Pontos de reação que uma dimensão pode gastar por tick, somando todos os seus chunks                                                                   |
| `fluidWatched`               | `4096`       | Máximo de contactos de fluido em vigilância por dimensão, para reações retidas pelo orçamento ou marcadas para verificar de novo num intervalo         |
| `shovelPaths`                | `true`       | `true`: uma pá transforma os blocos marcados com `behavesAs` path num caminho, e agachar-se reverte-o. `false`: uma pá não faz caminhos a partir deles |
| `shovelPathBecomes`          | vazio        | Em que uma pá transforma esses blocos, como nome de bloco. Vazio usa o caminho de relva                                                                |
| `shovelPathReverts`          | vazio        | Em que agachar-se com uma pá transforma um caminho de volta, como nome de bloco. Vazio usa terra                                                       |
| `hoeTilling`                 | `true`       | `true`: uma enxada lavra os blocos marcados com `behavesAs` till. `false`: uma enxada não os lavra                                                     |
| `hoeTillsInto`               | vazio        | Em que uma enxada transforma esses blocos, como nome de bloco. Vazio usa terra de cultivo                                                              |

Há mais duas noutras categorias:

| Opção                   | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                      |
| ----------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `hideRecipeBookButton`  | `false`      | Na categoria `client`. `true`: remove o botão do livro de receitas dos ecrãs do inventário e da mesa de trabalho e mantém o painel do livro de receitas fechado, mesmo que tenha ficado aberto. `false`: o botão fica                                                                                                          |
| `loadingScreenPercent`  | `true`       | Na categoria `client`. `true`: acrescenta a percentagem da área de spawn ao ecrã de carregamento do mundo, para que um primeiro carregamento lento mostre progresso em vez de um "Building terrain" parado. `false`: não aparece percentagem                                                                                   |
| `fixTinkersModelErrors` | `false`      | Na categoria `compat`. `true`: silencia os erros "Could not load material model" e "Could not load multimodel" que o Tinkers' Construct e o Construct's Armory registam para cada ferramenta, peça e elemento de armadura. Não altera o modelo utilizado e exige reinício. `false`: os erros são registados como habitualmente |

**Estas cedem ao Universal Tweaks**, que altera os mesmos blocos do vanilla. Ver [Universal Tweaks](10-other-mods.md#universal-tweaks) para saber exatamente quando.

**Nada disto chega a um pacote.** Estas opções só alteram o cacto, a cana, as folhas e os caminhos do próprio Minecraft. Um bloco que o teu pacote define com `"type": "cane"` traz a sua própria secção `growth` e cresce até à altura que lhe deste, seja o que for que esteja instalado. `lenientPaths` também retira a mesma restrição aos blocos de pacote que usam `behavesAs`, o que o Universal Tweaks não toca, pelo que essa metade fica ligada de qualquer forma.

### Spawners inquebráveis

*extra: ajustes do vanilla*

`unbreakableSpawners` dá ao bloco de gerador de criaturas os valores da bedrock, uma dureza inquebrável e uma resistência a explosões que nada supera. Um jogador não pode minerar um, por melhor que seja a picareta, e nem creepers, TNT, nem uma entidade de pacote que `explodes` o conseguem destruir. O modo criativo continua a removê-los, tal como continua a remover a bedrock, para que o autor de um pacote nunca fique impedido de mexer na sua própria construção. Exige reinício, já que os valores são definidos uma só vez quando o jogo termina de carregar.

**É o bloco, não o gerador de criaturas.** Não existe um interruptor por gerador de criaturas. A opção altera o próprio `minecraft:mob_spawner`, pelo que alcança todos os geradores de criaturas do mundo de uma só vez: as quatro estruturas vanilla que colocam um, qualquer um que um mod coloque e qualquer um que os teus próprios pacotes coloquem.

Este último caso é a resposta para uma estrutura personalizada. Um gerador de criaturas dentro de um dos teus modelos `.nbt`, colocado por uma entrada `imprint`, é um bloco de gerador de criaturas comum com a sua própria entidade de bloco, pelo que fica coberto no momento em que a opção fica a `true`. Constrói a estrutura com um gerador de criaturas lá dentro da forma habitual, define o que ele gera nos dados da entidade de bloco do modelo, põe `unbreakableSpawners` a `true`, e o da tua masmorra fica tão inquebrável como o do vanilla. Nada tem de ir no pacote para isto, e não há maneira de proteger apenas os teus deixando os restantes do mundo quebráveis.

### Colocação de baús

*extra: ajustes do vanilla*

`modernChestPlacement` coloca baús e baús armadilhados como a 1.13 e posteriores.

- Um baú junta-se a um baú simples diretamente à sua esquerda ou direita, e apenas quando ambos estão virados para o mesmo lado. Um baú à frente ou atrás de outro nunca se junta a ele.
- Agachar-se mantém o novo baú simples, a menos que se clique no lado de um baú simples: nesse caso, junta-se a esse baú e vira-se para o mesmo lado.
- Um baú pode ficar ao lado de um baú duplo, onde se mantém simples, pelo que é possível uma fila de baús ao longo de uma parede.

Cada baú recorda o seu par, pelo que o que foi colocado continua emparelhado ou simples depois de um reload, um funil ou cano enche apenas o baú que toca, e partir uma metade deixa a outra simples. Os baús colocados antes de a opção estar a `true`, ou pela worldgen e por estruturas, juntam-se como a 1.12 sempre fez. Um cliente sem RDPL continua a desenhar dois baús simples que se tocam como um baú duplo, embora os abra em separado.

## Extra: correção de conflitos de plugins do JEI

*referência*

Alguns mods consultam o registo de receitas do JEI antes de os mods que o fornecem terem terminado de inicializar, o que inunda os logs com centenas de erros inofensivos, mas ruidosos, e pode quebrar silenciosamente a integração de um mod com o JEI. O RDPL deteta isto automaticamente e corrige a ordem de notificação. Funciona com o Just Enough Items e com o Had Enough Items. Se nenhum dos dois estiver instalado, não acontece nada.

## Extra: menos erros no arranque

*referência*

- As receitas que referenciam um item que nenhum mod registou realmente, normalmente conteúdo desativado na config do próprio mod, são ignoradas em vez de lançarem um erro de análise. A contagem é registada uma vez. (`skipMissingItems`)
- Os progressos que recompensam uma receita entretanto removida por um script continuam a carregar, em vez de falharem. Apenas nunca desbloqueiam essa receita, e o conjunto todo é resumido numa só linha. (`tolerateMissingInAdvancements`)

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](10-other-mods.md)
