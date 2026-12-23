[Índice](../../HOWTO.md#português-brasil) · [← Anterior](10-other-mods.md)

# Referência

## Listas de valores

*referência*

### Nomes aceitos

*listas de valores*

Estes são os nomes que o parser aceita sempre que as tabelas acima dizem "um dos materiais", e assim por diante. Qualquer coisa não reconhecida é registrada no log e substituída pelo padrão.

**Materiais de bloco.** `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`. O jogo em si não tem mais materiais; cada nome faz o que aquele material fazia na 1.12.2: define a cor no mapa, se o bloco exige uma ferramenta para soltar algo, como os pistões o tratam, se a lava o incendeia, se o líquido corrente o leva embora e se um bloco colocado o substitui.

**Tipos de som.** `wood`, `ground`, `plant`, `stone`, `metal`, `glass`, `cloth`, `sand`, `snow`, `ladder`, `anvil`, `slime`.

**Cores de mapa.** `air`, `grass`, `sand`, `cloth`, `tnt`, `ice`, `iron`, `foliage`, `snow`, `clay`, `dirt`, `stone`, `water`, `wood`, `quartz`, `adobe`, `magenta`, `light_blue`, `yellow`, `lime`, `pink`, `gray`, `silver`, `cyan`, `purple`, `blue`, `brown`, `green`, `red`, `black`, `gold`, `diamond`, `lapis`, `emerald`, `obsidian`, `netherrack`.

**Camadas de renderização.** `solid`, `cutout`, `cutout_mipped`, `translucent`. Se ficar vazio, o bloco escolhe uma adequada ao seu tipo.

**Raridades.** `common`, `uncommon`, `rare`, `epic`.

**Partículas de tocha.** `none`, `flame`, `colored`. `colored` usa `particleColor`.

**Classes de ferramenta.** `pickaxe`, `axe`, `shovel`, `hoe`, `sword`.

**Compartimentos de armadura.** `head` ou `helmet`, `chest` ou `chestplate`, `legs` ou `leggings`, `feet` ou `boots`.

**Tonalidades.** `biome`, `none`, ou uma cor hex de seis dígitos. As cores em qualquer parte de uma definição são hexadecimais, com ou sem um `#` na frente.

**Seletores de itens.** Onde uma lista recebe nomes de itens (um arquivo de desativação ou de bloqueio, o `inputs` de um arquivo de receita, uma lista de dicas de ferramenta), `"@tab:<id>"` representa todos os itens da aba criativa com esse id, como `"@tab:building_blocks"` ou `"@tab:minecraft:tools_and_utilities"`. Sem namespace, vale `minecraft`. Uma aba desconhecida registra um erro que cita o seletor e as abas conhecidas, e não seleciona nada.

**Comportamentos** para `behavesAs`. `till`, `path`, `bush`, `animals`.

**Tipos de planta** para `plantTypes`. `plains`, `desert`, `beach`, `cave`, `water`, `nether`, `crop`. Apenas 1.20.1; a 1.21.1 lê a chave e a ignora.

**Tipos de bioma**, as palavras que representam uma tag de bioma sempre que uma tabela diz "lista de tipos de bioma", em `biomeTypes`, nos `types` de um bioma, nos `roles` de um modelo e em uma seção `biomes`: `ocean`, `deepocean`, `beach`, `river`, `mountain`, `mesa`, `hills`, `coniferous`, `jungle`, `forest`, `savanna`, `overworld`, `nether`, `end`, `hot`, `cold`, `sparse`, `dense`, `wet`, `dry`, `spooky`, `dead`, `lush`, `mushroom`, `magical`, `rare`, `plateau`, `modified`, `water`, `desert`, `plains`, `swamp`, `sandy`, `snowy`, `wasteland`, `void`. As palavras vanilla correspondem às tags `minecraft:is_*` e as demais às tags de convenção, `forge:is_*` na 1.20.1 e `c:is_*` na 1.21.1. Uma tag escrita por extenso, `minecraft:is_forest` ou `#minecraft:is_forest`, é tomada como está. Maiúsculas e minúsculas não importam, então o `FOREST` da 1.12.2 ainda é lido.

**Papéis** para os `roles` de um modelo de mundo. Qualquer palavra de tipo de bioma acima: cada uma nomeia um bioma que preenche os biomas que carregam aquela tag depois que o bloqueio os removeu, de modo que `"ocean": "mypack:ruby_ocean"` põe o oceano de rubi onde quer que um oceano tenha sido bloqueado.

**Estruturas** para os `structures` de um modelo de mundo e para as listas do próprio grupo `structures`: os nomes da 1.12.2 `villages`, `mineshafts`, `strongholds`, `temples`, `monuments`, `mansions`, `netherbridges` e `endcities`, ou qualquer conjunto de estruturas que o jogo ou um mod traga, como `pillager_outposts`, `ancient_cities`, `trail_ruins`, `shipwrecks`, `ocean_ruins`, `ruined_portals`, `nether_fossils`, `buried_treasures`, `desert_pyramids`, `jungle_temples`, `igloos`, `swamp_huts`, `woodland_mansions`, `ocean_monuments`, `nether_complexes`, `end_cities`. Um nome da 1.12.2 é lido como os conjuntos que ele representava, então `temples` são as pirâmides, os templos da selva, os iglus e as cabanas de bruxa juntos. Os nomes de populate da 1.12.2 também são lidos, como as partes do mundo desta versão que eles representam: `caves` os escavadores de cavernas (as cavernas de ruído são `noiseCaves`), `ravines` os cânions, `dungeons` as salas de monstros, `lavalakes` os lagos de lava, `netherlava` as fontes de lava abertas do Nether, `fire` as manchas de fogo do Nether, `glowstone` a sua pedra luminosa, `ice` a camada superior congelada e `animals` os animais colocados quando um chunk é criado. `waterlakes` é aceito e não faz nada, já que esta versão não tem lagos de água.

**Tipos de criatura** para spawns e taxas de bioma. `creature`, `monster`, `ambient`, `water`. O spawn de uma variante de entidade também aceita, pelo nome, as outras listas desta versão, como `water_ambient` ou `underground_water_creature`.

**Tipos de minério** para `oreTypes`. `COAL`, `IRON`, `COPPER`, `GOLD`, `REDSTONE`, `DIAMOND`, `LAPIS`, `EMERALD`, `QUARTZ`, `DIRT`, `GRAVEL`, `DIORITE`, `GRANITE`, `ANDESITE`, `TUFF`, `CLAY`, `SILVERFISH`, `CUSTOM` para qualquer outro minério.

**Tipos de dano** para o `immuneTo` de uma variante de entidade, em qualquer caixa e com ou sem sublinhados. Os nomes da 1.12.2, cada um cobrindo o que cobria lá: `inFire` (uma fogueira também), `onFire` (uma bola de fogo que ninguém lançou também), `lava`, `hotFloor`, `inWall` (a borda do mundo também), `cramming`, `drown`, `starve`, `cactus`, `fall`, `flyIntoWall`, `outOfWorld` (`/kill` também), `generic`, `magic`, `indirectMagic`, `wither`, `anvil`, `fallingBlock`, `dragonBreath`, `fireworks`, `lightningBolt`, `thorns`, `arrow`, `fireball`, `thrown`, `mob` para o golpe de uma criatura, a cuspida de uma lhama, o projétil de um shulker ou a caveira de um wither, `player` para o golpe de um jogador, `explosion` para uma explosão que ninguém causou, como a de uma cama, e `explosion.player` para uma explosão que uma criatura ou um jogador causou, um creeper ou TNT aceso. O dano desta versão também tem nomes próprios: `fire` para os dois tipos de queimadura, `lightning`, `void`, `freeze`, `dryOut` e `sweetBerry`. Qualquer outra coisa é lida como id de um tipo de dano, `minecraft:sonic_boom` ou um próprio de um mod.

**Nomes de som** para os `sounds` de uma variante de entidade, o `openSound` de um cofre trancado e o `sound` de um portal: qualquer evento de som registrado, do jogo, de um mod ou um que um pacote adicione por meio de `sounds`. Um nome da 1.12.2 é lido como o nome que esse som tem agora, então `entity.endermen.scream` toca `entity.enderman.scream`, `block.cloth.step` toca `block.wool.step`, `entity.small_slime.squish` toca `entity.slime.squish_small` e `record.cat` toca `music_disc.cat`. As quatro imitações de papagaio que esta versão descartou, do enderman, do urso-polar, do lobo e do zombie pigman, não tocam nada.

### Entradas de lista de biomas

*listas de valores*

Cada entrada de `biomeNames`, `biomeWhitelist` e `flatBedrockBiomes` é um nome simples ou um destes objetos.

```json
["minecraft:badlands", "#minecraft:is_ocean", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#minecraft:is_deep_ocean", "minecraft:cold_ocean"]}]}]
```

| Forma                   | Casa com                                                                                          |
| ----------------------- | ------------------------------------------------------------------------------------------------- |
| `"name"`                | Um nome amigável ou um nome de registro completo                                                  |
| `"#tag"`                | Biomas em uma tag de bioma, como `#minecraft:is_ocean`, ou uma palavra de tipo de bioma, `#ocean` |
| `{"regex": "<padrão>"}` | Biomas cujo nome de registro completo, como `minecraft:ocean`, casa com o padrão inteiro          |
| `{"and": [<entradas>]}` | Biomas que casam com todas as entradas dentro                                                     |
| `{"or": [<entradas>]}`  | Biomas que casam com pelo menos uma entrada dentro                                                |

## Chaves de atalho, HUD e eventos do cliente

*referência*

As chaves dos cinco arquivos de pacote que rodam no cliente. Cada seção tem suas regras em [Arquivos de atalho](09-control-1.md#arquivos-de-atalho), [Arquivos de nome de mod](09-control-1.md#arquivos-de-nome-de-mod), [Arquivos de HUD](09-control-1.md#arquivos-de-hud), [Eventos do cliente](09-control-1.md#eventos-do-cliente) e [Arquivos de visualizador de receitas](10-other-mods.md#arquivos-de-visualizador-de-receitas).

### Chaves de atalho

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| Chave      | Obrigatória | Valor              | Padrão | O que faz                                                                                                                                                                                                                                     |
| ---------- | ----------- | ------------------ | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | não         | lista de textos    | nenhum | Mods, namespaces ou opções `config:` que precisam estar presentes                                                                                                                                                                             |
| `key`      | sim         | nome da tecla      | nenhum | A tecla apertada, como `key.keyboard.g` ou `key.mouse.left`                                                                                                                                                                                   |
| `name`     | sim         | texto              | nenhum | O rótulo na tela de controles; uma chave de idioma é traduzida                                                                                                                                                                                |
| `category` | não         | texto              | `RDPL` | O grupo da tela de controles                                                                                                                                                                                                                  |
| `runs`     | não         | texto              | nenhum | Iniciado para o jogador num aperto                                                                                                                                                                                                            |
| `cooldown` | não         | int, ticks         | `0`    | O menor tempo entre dois apertos                                                                                                                                                                                                              |
| `command`  | não         | nome em minúsculas | nenhum | Um comando do pacote para a mesma ação; precisa de um `runs` de função. Aparece depois de `/reload` ou de uma reinicialização                                                                                                                 |
| `when`     | não         | objeto             | nenhum | Condições que o cliente consegue testar; enquanto não atendidas, um aperto não envia nada. Uma chave que só o servidor consegue testar faz o arquivo inteiro ser ignorado. As mesmas chaves do [Quando](08-game-modes.md#quando) de uma carta |

Um recarregamento aplica uma tecla ou categoria alterada e mantém a tecla que o jogador remapeou. Um atalho novo ou renomeado precisa de reinício. Um atalho removido ou renomeado continua na tela de controles até o jogo reiniciar e não faz nada, e o log avisa disso uma vez.

### Chaves de nome de mod

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| Chave         | Obrigatória  | Valor           | Padrão | O que faz                                                            |
| ------------- | ------------ | --------------- | ------ | -------------------------------------------------------------------- |
| `requires`    | não          | lista de textos | nenhum | Mods, namespaces ou opções `config:` que precisam estar presentes    |
| `mod`         | sim          | id de mod       | nenhum | O mod carregado a renomear; um mod que não está carregado é ignorado |
| `name`        | uma das duas | texto           | nenhum | O novo nome na lista de mods e na linha de dica do JEI e do HWYLA    |
| `description` | uma das duas | texto           | nenhum | A nova descrição na lista de mods                                    |

### Chaves de HUD

```json
{ "anchor": "top_right", "offset": [-8, 8], "show": { "synced": "mana", "above": 0 }, "parts": [ { "type": "text", "text": "{mana} / {mana_max}" } ] }
```

| Onde     | Chave                                 | Valor                                                                                              | Padrão               | O que faz                                                                                                                                          |
| -------- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| arquivo  | `requires`                            | lista de textos                                                                                    | nenhum               | Mods, namespaces ou opções `config:` que precisam estar presentes                                                                                  |
| arquivo  | `anchor`                              | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom`, `bottom_right` | `top_left`           | Onde a linha fica                                                                                                                                  |
| arquivo  | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | Move a linha a partir da âncora, em pixels                                                                                                         |
| arquivo  | `show`                                | objeto                                                                                             | sempre               | Quando a linha aparece                                                                                                                             |
| arquivo  | `parts`                               | lista                                                                                              | nenhum               | As partes, desenhadas da esquerda para a direita                                                                                                   |
| exibição | `synced`                              | nome de valor sincronizado                                                                         | nenhum               | O valor sincronizado que as chaves abaixo testam                                                                                                   |
| exibição | `is`, `isNot`                         | texto, número ou verdadeiro/falso                                                                  | nenhum               | Igual a, ou diferente de                                                                                                                           |
| exibição | `atLeast`, `atMost`, `above`, `below` | número                                                                                             | nenhum               | Limites numéricos; `above` e `below` são estritos                                                                                                  |
| exibição | `set`                                 | booleano                                                                                           | `true`               | `false` mostra só enquanto o valor não está definido                                                                                               |
| exibição | `data`                                | uma verificação ou uma lista                                                                       | nenhum               | Verificações como em dados sincronizados                                                                                                           |
| exibição | `stage`, `notStage`                   | nome de etapa ou lista                                                                             | nenhum               | Mostrado com, ou sem, estas etapas                                                                                                                 |
| exibição | `holds`                               | id de item, tag `#` ou `*`                                                                         | nenhum               | Mostrado enquanto uma mão segura um item que combine                                                                                               |
| exibição | `screen`                              | `none`, `any`, ou nome de classe de tela                                                           | `any`                | Qual tela pode estar aberta                                                                                                                        |
| show     | `when`                                | objeto                                                                                             | nenhum               | As chaves de [Quando](08-game-modes.md#quando) de uma carta que o cliente consegue testar; uma chave só de servidor é registrada no log e ignorada |
| parte    | `type`                                | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line`, `script`                           | nenhum               | A parte a desenhar                                                                                                                                 |
| parte    | `script`, `scriptFile`                | JavaScript, ou um caminho sob `scripts/`                                                           | nenhum               | O que uma parte `script` roda, veja [Scripts de HUD](09-control-1.md#scripts-de-hud)                                                               |
| parte    | `text`                                | texto com `{name}`                                                                                 | vazio                | Texto de uma parte de texto                                                                                                                        |
| parte    | `texture`                             | `namespace:path`                                                                                   | nenhum               | Imagem de um ícone, ou de um retângulo                                                                                                             |
| parte    | `item`                                | id de item                                                                                         | nenhum               | Item de uma parte de item                                                                                                                          |
| parte    | `value`, `max`                        | número ou `{name}`                                                                                 | `0`, `100`           | Preenchimento da barra, em relação a `max`                                                                                                         |
| parte    | `color`                               | cor hexadecimal                                                                                    | `#FFFFFF`            | Cor da barra, do retângulo ou da linha                                                                                                             |
| parte    | `back`                                | cor hexadecimal                                                                                    | `#000000`            | Fundo de uma barra                                                                                                                                 |
| parte    | `from`, `to`                          | cores hexadecimais para gradiente                                                                  | `#FFFFFF`, `#000000` | Início e fim de um gradiente                                                                                                                       |
| parte    | `to`                                  | `[x, y]` para linha                                                                                | nenhum               | Ponto final de uma linha, relativo à parte                                                                                                         |
| parte    | `direction`                           | `vertical` ou `horizontal`                                                                         | `vertical`           | Sentido em que um gradiente corre                                                                                                                  |
| parte    | `width`, `height`                     | pixels inteiros                                                                                    | por tipo             | Tamanho da parte                                                                                                                                   |
| parte    | `x`, `y`, `alpha`                     | pixels inteiros; 0 a 1                                                                             | `0`, `1`             | Ajuste e nível de transparência                                                                                                                    |

Uma parte lê estes nomes embutidos como valores sincronizados: `screen_width`, `screen_height`, `mouse_x`, `mouse_y`, `weight` (o que você carrega), `weight_max`, `season` (texto), `day` e `hunger`. Um valor sincronizado de mesmo nome nunca aparece no lugar deles, e as verificações `synced` e `data` de `show` não veem os embutidos.

### Chaves de evento do cliente

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note_block.pling" }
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
| `sound`      | não                        | id de evento de som                                                                                                                                    | nenhum    | Som a tocar, na categoria UI, sem posição                            |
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
| `bus`        | não                        | `forge`                                                                                                                                                | `forge`   | Barramento da classe, só `client_event`. Só `forge` é aceito         |
| `subclasses` | não                        | booleano                                                                                                                                               | `false`   | Roda também para classes que estendem `class`                        |
| `priority`   | não                        | `highest`, `high`, `normal`, `low`, `lowest`                                                                                                           | `low`     | Onde o ouvinte fica no barramento, só `client_event`                 |

Chaves de `when` do evento do cliente que o cliente não consegue ler recusam a entrada: `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, e as chaves de placar e sorte. Um `when` com um `script` também é recusado. `hud_draw` é uma parte de arquivo de HUD do tipo `script`, não um tipo aqui, e `screen_close` é recusado no carregamento. Scripts: [Eventos do cliente](09-control-1.md#eventos-do-cliente).

### Chaves de visualização

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"], "anyCategory": false }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| Chave            | Obrigatória | Valor                                                                          | Padrão  | O que faz                                                                                                                                                                                                                                                                                |
| ---------------- | ----------- | ------------------------------------------------------------------------------ | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | não         | lista de textos                                                                | nenhum  | Mods, namespaces ou opções `config:` que precisam estar presentes                                                                                                                                                                                                                        |
| `info`           | não         | lista de objetos com `items` e `text`                                          | nenhum  | Uma página de descrição no JEI para os itens listados; `text` é uma chave de idioma. `*` não é aceito em `items`                                                                                                                                                                         |
| `hide_recipes`   | não         | seletor de receitas, mais `types` como ids de categoria do JEI e `anyCategory` | nenhum  | Esconde as receitas de criação que o seletor escolhe, e cada categoria em `types`. `anyCategory`: `true` aplica `inputs` e `outputs` às receitas de toda categoria do JEI, avaliando só pilhas de itens; `names`, `regex`, `namespaces` e `groups` ainda escolhem só receitas de criação |
| `anyCategory`    | não         | `true` ou `false`, dentro de `hide_recipes`                                    | `false` | Veja `hide_recipes`                                                                                                                                                                                                                                                                      |
| `add_items`      | não         | lista de ids de item, `{nbt}` permitido                                        | nenhum  | Pilhas de itens acrescentadas à lista de itens do JEI; uma que difere só por dado personalizado precisa de `subtypes`                                                                                                                                                                    |
| `hide_items`     | não         | lista de nomes de blocos e itens, `#tag` ou `*` permitidos                     | nenhum  | Itens escondidos da lista de itens do JEI; `*` são todos os itens                                                                                                                                                                                                                        |
| `withPlacedForm` | não         | `true` ou `false`                                                              | `false` | `true` também esconde, para cada item em `hide_items`, o item em que ele é colocado                                                                                                                                                                                                      |
| `hide_fluids`    | não         | lista de ids de fluido                                                         | nenhum  | Fluidos escondidos da lista de ingredientes do JEI                                                                                                                                                                                                                                       |
| `subtypes`       | não         | objeto, id de item para lista de chaves de dado personalizado                  | nenhum  | Chaves de dado personalizado que fazem pilhas de um item contarem como entradas diferentes                                                                                                                                                                                               |
| `catalysts`      | não         | lista de objetos com `category` e `items`                                      | nenhum  | Itens mostrados como catalisador de uma categoria do JEI                                                                                                                                                                                                                                 |
| `groups`         | não         | lista de objetos                                                               | nenhum  | Sem suporte no JEI: registrado no log uma vez e não mostrado                                                                                                                                                                                                                             |
| `drops`          | não         | `true` ou `false`                                                              | `false` | `true` adiciona uma página de informações do JEI a cada item que os arquivos `mob_drops` ou `block_drops` dão, listando onde ele cai. O jogador de um servidor dedicado vê as páginas dos pacotes do próprio cliente                                                                     |
| `categories`     | não         | lista de objetos de categoria                                                  | nenhum  | Adiciona categorias próprias ao JEI, veja abaixo                                                                                                                                                                                                                                         |

Uma categoria própria:

```json
{ "categories": [ { "id": "ritual", "title": "mypack.jei.ritual", "icon": "minecraft:torch", "rows": [ { "inputs": ["minecraft:iron_ingot", "minecraft:redstone"], "outputs": ["mypack:rune_blade"], "text": "mypack.jei.ritual.night" } ], "catalysts": ["minecraft:crafting_table"] } ] }
```

| Onde      | Chave       | Obrigatória | Valor                     | Padrão | O que faz                                                                                                         |
| --------- | ----------- | ----------- | ------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------- |
| category  | `id`        | sim         | texto                     | nenhum | Dá nome à categoria, `resourcedatapackloader:viewer_<id>` no JEI; letras minúsculas, dígitos, `/`, `.`, `_` e `-` |
| categoria | `title`     | não         | chave de idioma ou texto  | o id   | O título da aba                                                                                                   |
| categoria | `icon`      | não         | id de item                | nenhum | A imagem da aba                                                                                                   |
| categoria | `rows`      | sim         | lista de objetos de linha | nenhum | Uma receita cada                                                                                                  |
| categoria | `catalysts` | não         | lista de ids de item      | nenhum | Itens mostrados como catalisador da categoria                                                                     |
| linha     | `inputs`    | sim         | de 1 a 9 ids de item      | nenhum | O que entra                                                                                                       |
| linha     | `outputs`   | sim         | de 1 a 9 ids de item      | nenhum | O que sai                                                                                                         |
| linha     | `text`      | não         | chave de idioma ou texto  | nenhum | Uma linha mostrada com a receita                                                                                  |

Uma categoria sem um `id` ou sem uma linha utilizável é pulada, e também é pulada uma linha sem entradas e saídas ou com mais de 9 de qualquer uma delas; o log diz por quê. O JEI também recebe uma categoria para cada tipo de conversão no mundo que um pacote tem, `resourcedatapackloader:item_in_fluid`, `resourcedatapackloader:burn`, `resourcedatapackloader:explosion` e `resourcedatapackloader:piston`, sem precisar de arquivo de visualização. Uma conversão com `when` ou script é marcada como Condicional.

## Lista de pastas

*referência*

Todas as pastas, com o caminho completo e um link para a seção que as descreve, estão em [Onde os arquivos ficam](01-getting-started.md#onde-os-arquivos-ficam).

## Comandos

*referência*

### Seus próprios comandos

*comandos*

`/rdpl` roda na sua própria máquina e não exige permissões, porque tudo o que ele toca é seu. Um reload reexamina a pasta que você possui e atualiza os seus próprios recursos; ele não alcança nenhum servidor, então a cópia do servidor é recarregada com `/rdplserver reload`. No modo de um jogador, as duas são a mesma máquina, então `/rdpl reload` também é o que reaplica as suas [substituições de propriedades](03-blocks-and-items-2.md#substituições-de-propriedades) e reescala as suas equipes.

| Comando                                                                                                    | Nível         | O que faz                                                                                                                                                                                                                                |
| ---------------------------------------------------------------------------------------------------------- | ------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                               | nenhum        | Todo pacote carregado, a sua prioridade e o que ele contém. Clique em um pacote para procurar um arquivo nele                                                                                                                            |
| `/rdpl which <namespace:path>`                                                                             | nenhum        | Qual pacote fornece um dado arquivo, e quais pacotes ele sobrepõe                                                                                                                                                                        |
| `/rdpl reload`                                                                                             | nenhum        | Reexamina a pasta e recarrega tudo, incluindo o reload de recursos do próprio jogo                                                                                                                                                       |
| `/rdpl reload <group>`                                                                                     | nenhum        | Recarrega apenas um tipo: `textures`, `models`, `languages`, `sounds` ou `shaders`                                                                                                                                                       |
| `/rdpl unused`                                                                                             | nenhum        | Arquivos dos seus pacotes que nada requisitou ainda, normalmente um erro de digitação em um caminho                                                                                                                                      |
| `/rdpl config unused`                                                                                      | nenhum        | Arquivos de opções em `rdploader/config` que nenhum pacote instalado define mais                                                                                                                                                         |
| `/rdpl config prune`                                                                                       | nenhum        | Exclui esses arquivos                                                                                                                                                                                                                    |
| `/rdpl pixelmap <namespace:path>`                                                                          | nenhum        | No que um [mapa de pixels](03-blocks-and-items-1.md#texturas-escritas-como-mapas-de-pixels) resultou, caractere por caractere                                                                                                            |
| `/rdpl biome`, `biome list`, `biome list all`                                                              | nenhum        | Todo bioma que pode ser gerado, e o seu id; `all` inclui os que nada pode gerar                                                                                                                                                          |
| `/rdpl biome here`                                                                                         | nenhum        | O bioma em que você está: o seu nome, id e número                                                                                                                                                                                        |
| `/rdpl dumpregistry`                                                                                       | o do servidor | Encaminhado. Grava cada id de bloco e item, com estados de bloco e componentes de dados padrão, em `rdpl-registry.txt` na pasta do servidor                                                                                              |
| `/rdpl biome find <name>`                                                                                  | o do servidor | Vinculado. Repassado palavra por palavra ao `/rdplserver`, que decide, então veja a tabela abaixo                                                                                                                                        |
| `/rdpl team`                                                                                               | nenhum        | As equipes que um pacote formou, cada uma na sua cor, em qual você está e quem lidera cada uma                                                                                                                                           |
| `/rdpl team join [name]`                                                                                   | nenhum        | Entra numa equipe. Só são oferecidas as equipes que um pacote deixa abertas; uma equipe de mobs não é uma em que se possa entrar. Sem o nome, você é colocado na equipe com menos jogadores entre as que aceitam jogadores por `balance` |
| `/rdpl team leave`                                                                                         | nenhum        | Sai da equipe em que você está                                                                                                                                                                                                           |
| `/rdpl team vote <player>`                                                                                 | nenhum        | Vota em quem lidera a sua equipe, onde o pacote escolhe o líder por votação. Um empate deixa a equipe sem líder                                                                                                                          |
| `/rdpl team claim`                                                                                         | nenhum        | Assume a liderança da sua equipe, onde o pacote permite reivindicá-la e ninguém na equipe a detém                                                                                                                                        |
| `/rdpl team members [side]`                                                                                | o do servidor | Vinculado. Os jogadores de cada lado, ou só os do lado informado                                                                                                                                                                         |
| `/rdpl round end`                                                                                          | o do servidor | Vinculado. Encerra a rodada em andamento pelo fim normal, disparando `round_end`. Para operador                                                                                                                                          |
| `/rdpl round scores`                                                                                       | o do servidor | Vinculado. A pontuação de cada lado nesta rodada                                                                                                                                                                                         |
| `/rdpl intro [player] [now]`                                                                               | o do servidor | Vinculado. Repete a introdução na próxima entrada, ou com `now` na hora. Outro jogador precisa de um operador                                                                                                                            |
| `/rdpl locate`, `goto`, `vein`, `gate`, `pregen`, `intro`, `team`, `round`, `dimensions`, `oregen`, `game` | o do servidor | Vinculado. Repassado palavra por palavra ao `/rdplserver`, que decide, então veja a tabela abaixo                                                                                                                                        |

**Quais subcomandos do servidor são vinculados, e por que os demais não são.** `locate`, `goto`, `vein`, `gate`, `pregen`, `intro`, `team`, `round`, `dimensions`, `oregen` e `game` só podem significar os do servidor, já que só o servidor conhece o mundo, os seus jogadores e as suas rodadas, então o `/rdpl` os repassa. No modo de um jogador, o autocompletar depois de um deles oferece o que o `/rdplserver` ofereceria; em um servidor, `goto` oferece os nomes de estruturas vanilla. Os demais, `reload`, `list`, `which`, `unused`, `config`, `pixelmap` e `biome`, mantêm o seu próprio sentido, o dos seus pacotes e do seu cliente. A verificação de permissão do próprio servidor decide um comando vinculado, então um cliente não pode burlá-lo nem receber uma resposta forjada.

**Edição no dia a dia:** F3+T recarrega texturas, modelos e arquivos de idioma, e `/reload` os dados do servidor. Use `/rdpl reload` quando você *adicionar* ou *excluir* um arquivo, já que isso muda o que a pasta contém.

### Comandos de servidor

*comandos*

Em um servidor dedicado, `/rdplserver` faz o mesmo pela cópia da pasta do próprio servidor. A coluna Nível é o nível de permissão de que um remetente precisa: `3` é operador, `2` também admite blocos de comando, `0` é qualquer jogador, e `4` está acima de operador e não alcança ninguém.

#### Pacotes e arquivos

*comandos de servidor*

| Comando                                 | Nível | O que faz                                                                                                                                                              |
| --------------------------------------- | ----- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver reload`                    | 3     | Reexamina a pasta do servidor e recarrega tudo, depois escala as equipes e os objetivos de novo                                                                        |
| `/rdplserver list`                      | 3     | Todo pacote que o servidor carregou, a sua prioridade e o que ele contém                                                                                               |
| `/rdplserver which <namespace:path>`    | 3     | Qual pacote fornece um dado arquivo, e quais pacotes ele sobrepõe                                                                                                      |
| `/rdplserver dumpregistry`              | 3     | Grava cada id de bloco e item, com estados de bloco e componentes de dados padrão, em `rdpl-registry.txt` na pasta do servidor e responde com o caminho e as contagens |
| `/rdplserver unused`                    | 3     | Arquivos dos pacotes do servidor que nada requisitou                                                                                                                   |
| `/rdplserver config unused`             | 3     | Arquivos de opções em `rdploader/config` que nenhum pacote instalado define mais                                                                                       |
| `/rdplserver config prune`              | 3     | Exclui esses arquivos                                                                                                                                                  |
| `/rdplserver pixelmap <namespace:path>` | 3     | No que um mapa de pixels resultou                                                                                                                                      |

`/rdplserver reload` agora também recarrega os bloqueios de spawn e os bloqueios de receitas. `/rdplserver reload` também roda os geradores de novo; veja [Geradores](04-crafting-loot-and-trade.md#geradores).

#### Mundo e geração

*comandos de servidor*

| Comando                                   | Nível | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ----------------------------------------- | ----- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver oregen`                      | 3     | Totais acumulados da geração de minérios que foi bloqueada, por mod e tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver generators`                  | 3     | Totais acumulados dos geradores de mundo que foram bloqueados, por mod e tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver biome list [all]`            | 3     | Todo bioma que pode ser gerado no servidor, com o seu número, id e nome; `all` inclui os que nada pode gerar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver biome`                       | 3     | O bioma em que você está e o que o pacote faz com ele: o seu id, número e nome, se `blockBiomes` é `true` e qual modelo de mundo está ativo, e o solo, o bloco sob ele e a pedra em y 40                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver biome here [player]`         | 3     | O bioma em que você, ou o jogador indicado, está: o seu nome, id e número. O console indica um jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver biome find <name>`           | 3     | O lugar mais próximo em até 6400 blocos onde um bioma com esse id ou nome exibido é gerado: as suas coordenadas e a distância de onde é executado. Avisa quando nenhum está tão perto, ou quando o nome não corresponde a nenhum bioma. `/rdpl biome find` o repassa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver dimensions`                  | 3     | Todas as dimensões, incluindo as que os pacotes adicionaram                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver vein <entry> [radius]`       | 3     | Onde uma entrada de worldgen de formato `vein` tem os seus veios semeados em até esse número de chunks (de 1 a 64, padrão 8) de onde é executado, do mais próximo ao mais distante, existam ou não esses chunks ainda. `/rdpl vein` o repassa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3     | Sem `grow`, mostra a árvore em crescimento naquela base ou muda, ou em qualquer bloco que a árvore colocou: a sua regra ou muda, a forma sorteada com o giro e o espelho, o passo atual de quantos no total, altura e largura da forma final, fase, modo, progresso até o próximo passo, idade, o último motivo de não ter crescido, quantos blocos ela tem e quantos perdeu, e quantos troncos estão soltos do tronco (0 quando está firme). Uma árvore derrubada diz quantas folhas ainda tem para soltar. Diz `no tree at x y z` quando não há nenhuma. `grow n` (1 por padrão, no máximo 64) roda n passos de uma vez, primeiro os estágios da muda, sem teste de chance, luz ou condição; o espaço continua sendo verificado. Numa muda que casa com `trees` e ainda não tem árvore, o primeiro `grow` a começa |

#### Comandos de passagens

*comandos de servidor*

| Comando                                   | Nível | O que faz                                                    |
| ----------------------------------------- | ----- | ------------------------------------------------------------ |
| `/rdplserver gate`, `gate list`           | 3     | Toda passagem, a sua dimensão, o seu escopo e se está aberto |
| `/rdplserver gate check <player>`         | 3     | Quais passagens um jogador atravessou                        |
| `/rdplserver gate grant <player> <gate>`  | 3     | Abre uma passagem para um jogador                            |
| `/rdplserver gate revoke <player> <gate>` | 3     | Fecha-o de novo                                              |

#### Comandos de dados sincronizados

*comandos de servidor*

`<target>` é `world`, ou um jogador: um nome, ou um seletor que escolhe um jogador. `<name>` é o nome do valor. Cada comando responde no chat, e uma definição que as regras recusam avisa isso ali e no log.

| Comando                                               | Nível | O que faz                                                                                                                                                                               |
| ----------------------------------------------------- | ----- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`        | 2     | Define um valor declarado, do tipo com que foi declarado. O texto pode ter espaços                                                                                                      |
| `/rdplserver data set <target> <name> <type> <value>` | 2     | Define um valor informando o seu tipo, `text`, `number` ou `bool`. Um nome sem arquivo precisa do tipo, e um com arquivo precisa do próprio tipo. Um bool é `true`, `false`, `1` ou `0` |
| `/rdplserver data add <target> <name> <amount>`       | 2     | Soma um número a um valor numérico, partindo do padrão ou de 0. Um valor que não é número é recusado                                                                                    |
| `/rdplserver data remove <target> <name>`             | 2     | Remove o valor, para que o padrão, ou nada, volte a aparecer                                                                                                                            |
| `/rdplserver data get <target> <name>`                | 2     | Diz o que uma leitura devolve: para um jogador o próprio valor, depois o do mundo, depois o padrão; para o mundo o seu valor, depois o padrão                                           |
| `/rdplserver data list [target]`                      | 2     | Lista os valores definidos para um alvo, o mundo quando omitido. Os padrões não são listados                                                                                            |
| `/rdplserver data team <team> set <name> <value>`     | 2     | Define um valor declarado para uma equipe, do tipo com que foi declarado. Uma equipe que não existe é recusada                                                                          |

#### Comandos de rota

*comandos de servidor*

| Comando                                                       | Nível | O que faz                                                                                                                                       |
| ------------------------------------------------------------- | ----- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver portway list <player>`                           | 2     | As paradas da lista de um jogador                                                                                                               |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`  | 2     | Adiciona a rota daquela posição à lista de um jogador. Sem a dimensão, vale a de quem envia                                                     |
| `/rdplserver portway forget <player> <x> <y> <z> [dimension]` | 2     | Remove uma parada da lista de um jogador                                                                                                        |
| `/rdplserver portway forget <player> all`                     | 2     | Esvazia a lista de um jogador                                                                                                                   |
| `/rdplserver portway forget <player> network <name>`          | 2     | Remove as paradas de uma rede                                                                                                                   |
| `/rdplserver portway send <player> <x> <y> <z> [dimension]`   | 2     | Envia um jogador à rota daquela posição, com o transporte, os sons, as partículas e o cartão de chegada, e sem a passagem, o custo nem a espera |
| `/rdplserver portway cooldown <player> <seconds>`             | 2     | Define quanto um jogador precisa esperar antes da próxima viagem. `0` a apaga                                                                   |

#### Comandos de pré-geração

*comandos de servidor*

| Comando                       | Nível | O que faz                                                                                                                    |
| ----------------------------- | ----- | ---------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>` | 3     | Cria todo chunk em até esse número de chunks de onde é executado. Veja [Pré-geração](07-generating-the-world.md#pré-geração) |
| `/rdplserver pregen status`   | 3     | Em que ponto uma execução está                                                                                               |
| `/rdplserver pregen stop`     | 3     | Encerra-a                                                                                                                    |

#### Jogadores, equipes e rodadas

*comandos de servidor*

| Comando                                                                                  | Nível | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ---------------------------------------------------------------------------------------- | ----- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver intro [jogador]`, `intro now`, `intro <jogador> now`                        | 0     | Faz a introdução do mundo tocar de novo na próxima entrada, ou, com `now`, toca na hora, do jeito que a chamada de script `rdpl.playIntro()` faz. Sem jogador, é você, e qualquer jogador pode executá-lo. Citar outro jogador exige nível 3. `now` não faz nada para um jogador com cliente vanilla, para quem já está lendo a introdução, ou para quem não tem página. É recusado quando nenhum pacote tem uma introdução |
| `/rdplserver sneak [on\|off]`                                                            | 0     | Liga ou desliga o crescimento ao agachar para você onde o ambiente tem `growth.sneak.toggle` (sem palavra nenhuma não muda nada); em qualquer outro lugar só informa que o efeito está desligado. Qualquer jogador pode executar                                                                                                                                                                                            |
| `/rdplserver team`, `team join [name]`, `team leave`, `team vote <player>`, `team claim` | 0     | Os lados que um pacote escalou e os caminhos para entrar e sair deles, oferecidos só enquanto um pacote escala lados, veja [Equipes](08-game-modes.md#equipes)                                                                                                                                                                                                                                                              |
| `/rdplserver round start`, `round reset`, `round vote yes`, `round vote no`              | 0     | Inicia uma rodada que o pacote mantém em um lobby, reinicia uma rodada em andamento ou convoca uma votação para isso, e vota em uma, conforme a pontuação do pacote permitir, e só um jogador inicia uma; oferecido aos jogadores só enquanto um pacote mantém pontuação, veja [Pontuação](08-game-modes.md#pontuação)                                                                                                      |
| `/rdplserver card <rule> [players]`                                                      | 2     | Mostra uma [regra de carta](08-game-modes.md#cartas) aos jogadores indicados, ou a você mesmo, pelo seu id ou nome de arquivo. `when`, `repeat` e `cooldown` são ignorados                                                                                                                                                                                                                                                  |
| `/rdplserver card <rule> [players] key=value...`                                         | 2     | Como o comando acima, e cada `key=value` substitui `{key}` no título e nas linhas da carta. Palavras depois de um par sem `=` pertencem ao valor dele                                                                                                                                                                                                                                                                       |
| `/rdplserver talk <number>`                                                              | 0     | Escolhe uma resposta pelo número no diálogo aberto. As respostas clicáveis de um cliente vanilla o executam. [Diálogos](08-game-modes.md#diálogos)                                                                                                                                                                                                                                                                          |
| `/rdplserver talk open <targets> <dialog> <npc>`                                         | 2     | Abre um diálogo para os jogadores indicados, com a entidade indicada como interlocutor, pelo id do diálogo ou pelo nome do arquivo. O interlocutor precisa estar no mesmo mundo e a no máximo 8 blocos. [Diálogos](08-game-modes.md#diálogos)                                                                                                                                                                               |
| `/rdplserver raid <invasão> [jogador ou x y z]`                                          | 3     | Inicia a [invasão](08-game-modes.md#invasões) indicada em um jogador, em uma posição ou, sem nenhum dos dois, em você, sem vila. É recusado enquanto outra invasão estiver em andamento dentro de `reach`                                                                                                                                                                                                                   |
| `/rdplserver raid <invasão> base [jogador]`                                              | 3     | Inicia a [invasão](08-game-modes.md#invasões) indicada na base de um jogador ou, sem jogador, na sua própria base, conforme [Invasões em bases e jogadores](08-game-modes.md#invasões-em-bases-e-jogadores) descreve. É recusada quando nenhuma base se qualifica ou quando já há uma invasão em andamento na base desse jogador                                                                                            |
| `/rdplserver raid <invasão> player <jogador>`                                            | 3     | Inicia a [invasão](08-game-modes.md#invasões) indicada no jogador, onde quer que ele esteja. É recusada quando já há uma invasão em andamento nesse jogador                                                                                                                                                                                                                                                                 |
| `/rdplserver season <dimension> [name]`                                                  | 2     | Mostra a [estação](06-the-world-1.md#estações) atual da dimensão, com o seu dia e o seu lugar no ano. Com um nome, move o relógio da dimensão para o primeiro dia dessa estação: uma dimensão em `ownDay` muda só a contagem de dias dela, uma em `worldTime` move a contagem de dias do Overworld e, com isso, todas as dimensões nesse relógio, e uma em `totalTime` é recusada, já que esse relógio não pode ser movido  |
| `/rdplserver team members [side]`                                                        | 0     | Os jogadores de cada lado, ou só os do lado informado, na cor do lado. Um lado sem ninguém informa isso                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver round scores`                                                               | 0     | A pontuação de cada lado nesta rodada, uma linha por lado na cor dele, listando cada objetivo de pontuação da rodada                                                                                                                                                                                                                                                                                                        |
| `/rdplserver locks [player]`                                                             | 3     | Mostra quais grupos de [bloqueio de item](04-crafting-loot-and-trade.md#bloqueios-de-itens) estão abertos para o jogador e quantas receitas os [bloqueios de receita](04-crafting-loot-and-trade.md#bloqueios-de-receitas) bloqueiam para ele (as dez primeiras, pelo nome). Informa isso quando nenhum bloqueio está definido                                                                                              |
| `/rdplserver weight [player]`                                                            | 3     | Mostra o peso carregado do jogador, o limite, a faixa e a velocidade de movimento, ou informa que o peso dos itens está desligado                                                                                                                                                                                                                                                                                           |
| `/rdplserver weight held`                                                                | 3     | Mostra o peso do item na sua mão principal: o de cada um, o da pilha inteira e o do item sozinho quando ele é um contêiner que conta o seu conteúdo                                                                                                                                                                                                                                                                         |
| `/rdplserver scriptdata list world`                                                      | 3     | Lista as chaves dos [dados de script](09-control-1.md#scripts) do mundo. Informa isso quando estão vazios                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver scriptdata list player <player>`                                            | 3     | Lista as chaves dos dados de script desse jogador online                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver scriptdata list team <team>`                                                | 3     | Lista as chaves dos dados de script dessa equipe. A equipe precisa ser uma que um pacote define                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`               | 3     | Mostra o valor de uma chave: texto, um número ou verdadeiro ou falso. Recusado quando a chave não está definida                                                                                                                                                                                                                                                                                                             |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>`            | 3     | Remove uma chave. Recusado quando a chave não está definida                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`                   | 3     | Remove todas as chaves desse escopo                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver diet <player> [get]`                                                        | 3     | Mostra quantos alimentos diferentes o jogador tem na memória de dieta e quantos alimentos ele já comeu. Recusado quando nenhum pacote define uma [dieta](04-crafting-loot-and-trade.md#variedade-de-comida)                                                                                                                                                                                                                 |
| `/rdplserver diet <player> reset`                                                        | 3     | Limpa os alimentos comidos pelo jogador, devolvendo-os ao estado inicial, e depois mostra as novas contagens                                                                                                                                                                                                                                                                                                                |
| `/rdplserver hearts <player> [get]`                                                      | 3     | Mostra os corações atuais do jogador e a vida máxima                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver hearts <player> reset`                                                      | 3     | Devolve os contadores de corações do jogador aos corações iniciais, como faz um reset de rodada: os contadores de perda ficam, o resto é zerado. Depois mostra os novos corações                                                                                                                                                                                                                                            |
| `/rdplserver exposure <player> [get]`                                                    | 3     | Mostra cada [exposição](05-creatures-and-hazards.md#exposições) com o nível atual do jogador e o nível mais alto dele. Recusado quando nenhum pacote define uma exposição                                                                                                                                                                                                                                                   |
| `/rdplserver exposure <player> reset`                                                    | 3     | Limpa todos os níveis de exposição e temporizadores de dano do jogador. Um jogador que ainda estiver parado na fonte recebe o nível de volta na próxima varredura                                                                                                                                                                                                                                                           |
| `/rdplserver schedule list`                                                              | 3     | Lista cada [agendamento](05-creatures-and-hazards.md#agendamentos) com o seu id, a função que ele executa e quando roda da próxima vez: em quantos ticks; depois, todo dia, para um agendamento `at`; ou nunca mais, para um agendamento de uma vez só que já rodou. O id é o `id` do arquivo, ou o nome do arquivo quando ele não tem um                                                                                   |
| `/rdplserver schedule run <id>`                                                          | 3     | Executa agora a função desse agendamento como o servidor, quaisquer que sejam as suas condições, e deixa o seu temporizador como estava                                                                                                                                                                                                                                                                                     |
| `/rdplserver portal list <player>`                                                       | 2     | O portal que o jogador lembra de cada dimensão, e os portais de cada dimensão carregada que o jogador acendeu                                                                                                                                                                                                                                                                                                               |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2     | Faz o jogador esquecer o portal lembrado dessa dimensão, ou de todas as dimensões sem argumento ou com `all`, para que a próxima travessia encontre ou construa um do zero. O jogador precisa estar online                                                                                                                                                                                                                  |
| `/rdplserver portway global list`                                                        | 2     | As paradas que todo jogador conhece, os portways com `global` definido                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`                              | 2     | Remove uma parada da lista global compartilhada; `all` e `network <name>` funcionam no lugar da posição                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver portway team <name> list`                                                   | 2     | As paradas que uma equipe compartilha                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver environment [<dimensão> <nome>]`                                            | 2     | Passa uma dimensão para um dos seus [ambientes](06-the-world-1.md#ambientes), ou devolve a aparência própria dela com `default`. Sozinho, lista cada dimensão que tem ambientes e o que cada uma está usando                                                                                                                                                                                                                |
| `/rdplserver reset`                                                                      | 3     | Devolve o mapa ao estado em que o fim de uma rodada o deixa: todos são retidos, as entidades varridas, as pontuações apagadas, `resetRuns` executados, os jogadores colocados em `resetSendsTo` e liberados, e uma rodada abre com a contagem inicial, como as configurações de reset em [Pré-geração](07-generating-the-world.md#pré-geração) descrevem. Não é repassado pelo `/rdpl`                                      |
| `/rdplserver ownership sweep [dimension]`                                                | 3     | Carrega cada chunk salvo, um por tick, para que a liberação ou remoção dos blocos de lados extintos alcance chunks que ninguém visita. Sem dimensão, percorre todas as dimensões e depois recontabiliza quantos blocos cada dono tem, esquecendo os donos extintos que não tenham nenhum; com uma dimensão, percorre somente ela e não recontabiliza nada. Um reinício continua de onde parou                               |
| `/rdplserver ownership status`                                                           | 3     | Até onde a varredura chegou                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver ownership cancel`                                                           | 3     | Interrompe a varredura                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver claim`                                                                      | 0     | Reivindica o chunk onde você está, para a sua equipe ou para você mesmo, conforme indicar `claimWho`. Precisa de `command` em `methods`; o nível é `commandLevel`                                                                                                                                                                                                                                                           |
| `/rdplserver claim <radius>`                                                             | 0     | Reivindica todos os chunks livres em um quadrado de tantos chunks ao seu redor, até `commandRadius`. Chunks já ocupados são pulados e contados na resposta, e o comando inteiro é recusado se o quadrado ultrapassar o limite                                                                                                                                                                                               |
| `/rdplserver claim for <team or player>`                                                 | 2     | Reivindica o chunk onde você está para outra equipe ou outro jogador, pulando o limite, `mustTouch`, `minDistance` e `spawnRadius`. Precisa de `opLevel` além do nível do comando                                                                                                                                                                                                                                           |
| `/rdplserver unclaim`                                                                    | 0     | Libera o chunk onde você está, se for seu. Operadores podem liberar desse modo o chunk de outro dono                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver unclaim <radius>`                                                           | 0     | Libera os seus chunks em um quadrado de tantos chunks ao seu redor                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver unclaim all`                                                                | 0     | Libera todos os chunks que a sua equipe, ou você, possui                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver claims`                                                                     | 0     | Lista as suas reivindicações por dimensão e chunk, agrupadas em sequências, com a contagem e o limite                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver claims <team or player>`                                                    | 2     | Lista as reivindicações de outro dono. Precisa de `opLevel`                                                                                                                                                                                                                                                                                                                                                                 |

#### Indo a lugares

*comandos de servidor*

| Comando                             | Nível                | O que faz                                                                                                                                                                                                                                                                                                                                   |
| ----------------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver locate <name>`         | 3                    | A estrutura mais próxima que um pacote colocou sob esse nome `locateAs`                                                                                                                                                                                                                                                                     |
| `/rdplserver goto <structure>`      | `gotoLevel`, `3`     | Leva você à mais próxima onde ninguém esteve ainda, procurando sem gerar o terreno no caminho. Um lugar que um pacote registrou com `locateAs` é o mais próximo colocado, visitado ou não. `temple` significa toda feature dispersa: templos do deserto e da selva, cabanas de bruxa e iglus. Recusado enquanto o terreno está sendo criado |
| `/rdplserver goto <structure> next` | `gotoNextLevel`, `3` | Leva você adiante ao mais próximo para onde você ainda não foi levado nesta sessão, tenha sido ele visitado antes ou não. Um que esteja a até oito chunks de você é ignorado; para o lugar de um pacote, é o mais próximo a mais de 128 blocos de distância                                                                                 |
| `/rdplserver goto <structure> back` | `gotoBackLevel`, `3` | Leva você ao anterior, voltando passo a passo pelos lugares para onde esta sessão o enviou                                                                                                                                                                                                                                                  |
| `/rdplserver goto <biome>`          | `gotoLevel`, `3`     | Leva você ao lugar mais próximo desse bioma, indicado pelo ID, como `minecraft:river`, e deixa você na superfície; `next` e `back` funcionam como para uma estrutura. Uma função ou um bloco de comando pode executar qualquer `goto` no nível 2                                                                                            |

#### Jogos

*comandos de servidor*

| Comando                                                    | Nível        | O que faz                                                                                                                                                                 |
| ---------------------------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver game coin`                                    | 0            | Jogar uma moeda. Cara conta como 1, coroa como 0                                                                                                                          |
| `/rdplserver game die <sides>`                             | 0            | Rolar um dado de 2 a 1000 lados                                                                                                                                           |
| `/rdplserver game die <name>`                              | 0            | Rolar um [dado do pacote](08-game-modes.md#dados-e-baralhos) pelos seus pesos                                                                                             |
| `/rdplserver game dice <roll>`                             | 0            | Rolar até 100 dados e somá-los, como `2d6`, `d20` ou `3d8-2`. Cada dado é mostrado                                                                                        |
| `/rdplserver game advantage [roll]`, `disadvantage [roll]` | 0            | Rolar duas vezes e ficar com o total maior, ou o menor. Sem indicação, a rolagem é `1d20`                                                                                 |
| `/rdplserver game pick player`                             | 0            | Sortear um jogador conectado                                                                                                                                              |
| `/rdplserver game pick team [team]`                        | 0            | Sortear uma equipe do placar, ou um membro conectado da equipe nomeada                                                                                                    |
| `/rdplserver game deck draw <name>`                        | 0            | Tirar uma carta do que resta de um baralho do pacote                                                                                                                      |
| `/rdplserver game deck left <name>`                        | 0            | Quantas cartas restam no baralho                                                                                                                                          |
| `/rdplserver game deck shuffle <name>`                     | 2            | Devolver todas as cartas                                                                                                                                                  |
| `/rdplserver game teamroll [roll]`                         | 0            | Todos do lado do remetente rolam e o maior vence, com empate sorteado. Sem equipes, o remetente rola sozinho                                                              |
| `/rdplserver game tiebreak [objective]`                    | 2            | Sortear um dos lados empatados no topo de um objetivo: o nomeado, senão o primeiro objetivo de pontuação com `tiebreak`, senão o primeiro                                 |
| `/rdplserver game board list`                              | 0            | Cada tabuleiro do mundo, com o seu jogo, a sua posição e o seu estado                                                                                                     |
| `/rdplserver game board start <game> <board> [x y z]`      | 2            | Montar um tabuleiro onde está quem enviou, ou na posição dada, e colocar as suas peças                                                                                    |
| `/rdplserver game board end <board>`                       | 2            | Remover um tabuleiro e as suas peças                                                                                                                                      |
| `/rdplserver game board show <board>`                      | 0            | A posição em letras, fileira por fileira, com quem tem cada lado, o seu tempo e de quem é a vez                                                                           |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0            | Mover uma peça por nomes de casa, como `e2 e4`, com a peça em que uma promoção se torna                                                                                   |
| `/rdplserver game board resign <board>`                    | 0            | Abandonar a partida                                                                                                                                                       |
| `/rdplserver game board draw <board>`                      | 0            | Oferecer empate, ou aceitar a oferta do outro lado                                                                                                                        |
| `/rdplserver game board takeback <board>`                  | 0            | Pedir para desfazer o último lance, ou concordar com o pedido do outro lado                                                                                               |
| `/rdplserver game board ai <board> <side> <level>`         | 2            | Fazer o computador jogar um lado num nível de 1 a 4, ou devolvê-lo com 0                                                                                                  |
| `/rdplserver game last [count]`                            | 0            | As últimas rolagens, a mais recente primeiro: 10, ou a quantidade dada até 50                                                                                             |
| `/rdplserver game <roll> store <objective>`                | o da rolagem | Grava o número da rolagem na pontuação própria do remetente nesse objetivo                                                                                                |
| `/rdplserver game <roll> audience <who>`                   | o da rolagem | Substitui o público padrão do pacote para essa rolagem, como descrito abaixo da tabela                                                                                    |
| `/rdplserver ender <player> list`                          | 3            | Lista os slots do [baú do ender](03-blocks-and-items-1.md#contêineres) do jogador, online ou não                                                                          |
| `/rdplserver ender <player> give`                          | 3            | Move a pilha de itens da sua mão principal para o baú do ender do jogador, juntando primeiro às pilhas iguais, e informa isso quando não há espaço                        |
| `/rdplserver ender <player> take <slot>`                   | 3            | Move a pilha desse slot (contando a partir de 1) para o seu inventário; o que não cabe fica no slot                                                                       |
| `/rdplserver ender <player> clear [slot]`                  | 3            | Esvazia esse slot, ou o baú inteiro sem um slot                                                                                                                           |
| `/rdplserver game pass`                                    | 0            | Encerra mais cedo a vez do lado de quem envia quando um arquivo de pontuação joga por turnos. De um bloco de comando ou do console, encerra a vez de quem estiver jogando |

Qualquer rolagem pode terminar com `store <objective>`, que grava o seu número na pontuação do próprio remetente nesse objetivo, e com `audience <quem>`, que substitui o padrão do pacote: `self`, `team` (o lado do remetente, ou só o remetente sem equipes), `all`, `radius <blocos>` (jogadores no mesmo mundo dentro dessa distância) ou `silent`, que só grava. `/rdpl game` é repassado a ele.

### Quem pode usar goto

*comandos*

**Abrindo o `goto`.** Toda parte de `/rdplserver` exige um operador, nível 3, exceto `intro`, `team` e `round`, que qualquer jogador pode executar, como na 1.12.2, e `game`, cujas partes têm [níveis próprios](#quem-pode-usar-game). As três formas de `goto` são a única coisa que um pacote decide: cada uma carrega um nível de permissão próprio que um pacote pode reduzir, separadamente das outras duas e do resto do comando. Um pacote que quer `reset` ao alcance dos jogadores o põe em um bloco de comando ou em uma função, que roda no nível 3.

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

| Configuração      | O que rege                        |
| ----------------- | --------------------------------- |
| `locateLevel`     | O `/locate` vanilla               |
| `gotoLevel`       | `goto <structure>`                |
| `gotoNextLevel`   | `goto <structure> next`           |
| `gotoBackLevel`   | `goto <structure> back`           |
| `gotoPlaceLevels` | Um lugar nomeado, nas três formas |

O valor é o nível de permissão de que um remetente precisa. `3` (operador) é o padrão. `2` também admite blocos de comando, de modo que um pacote pode pôr um salto em um botão ou uma placa de pressão sem expor o resto de `/rdplserver`. `0` o abre a qualquer jogador. As três configurações são independentes: por exemplo, `next` aberto a blocos de comando para um tour por uma vila enquanto `back` continua só para operadores. Um valor abaixo de 0 conta como 0 e um acima de 4 como 4, e a um operador sempre é oferecido o próprio `goto`, digam o que disserem as configurações.

`gotoPlaceLevels` substitui as três configurações para lugares individuais, como entradas `nome=nível`, como no exemplo acima. O nome é o que você digitaria depois de `goto`: um nome vanilla como `village` ou `mansion`, ou um nome registrado com `locateAs` em uma entrada imprint. A comparação ignora maiúsculas e minúsculas. Um nível `4` está acima de operador e fecha esse lugar a todos, o jeito de esconder um lugar enquanto o resto do `goto` está aberto. As rotas não são lugares para `goto`: a viagem entre rotas segue as chaves próprias da rota, e `gotoPlaceLevels` não se aplica a ela.

Uma entrada define um nível para as três formas daquele lugar. Um lugar não listado recorre às três configurações acima, e um nome não registrado nunca corresponde. O autocompletar segue as mesmas regras, então depois de `goto` um remetente só recebe os lugares para onde realmente pode ser levado.

Estas ficam no grupo `commands`, então `control.commands` na config decide se um pacote pode defini-las, e `off` ali mantém tudo no nível de operador, peça o que um pacote pedir.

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

O nome do arquivo é você quem escolhe, e vários arquivos se acumulam. Cada arquivo adiciona um comando de barra que qualquer pessoa autorizada por `permission` pode digitar, com argumentos tipados, e roda uma função quando é usado. A função roda como o jogador que digitou o comando, com nível de permissão 2 para os comandos dentro dela e sem saída no chat, ou como o servidor quando o comando vem do console ou de um bloco de comando. Os comandos são adicionados quando o servidor registra seus comandos.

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
$give $(who) mypack:ruby $(count)
$say Gave $(count) ruby to $(who): $(note)
```

| Chave             | Obrigatória                           | Valor                          | Padrão            | O que faz                                                                                                                                                                                         |
| ----------------- | ------------------------------------- | ------------------------------ | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`            | não                                   | texto                          | o nome do arquivo | A palavra digitada depois da barra: letras minúsculas, dígitos e sublinhados. Qualquer outra coisa é registrada no log e o arquivo é ignorado. Também é ignorado um nome que outro comando já usa |
| `runs`            | uma de `runs`, `script`, `scriptFile` | id de função                   | nenhum            | A função a executar. Um arquivo sem nenhum dos três é ignorado e o log informa isso. Uma função que nenhum pacote fornece é registrada no log cada vez que o comando é usado                      |
| `permission`      | não                                   | int `0` a `4`                  | `2`               | O nível de permissão necessário. `0` deixa todo jogador usar, `2` também admite blocos de comando, `3` é um operador. Um número fora de `0` a `4` é registrado no log e `2` é usado               |
| `args`            | não                                   | lista de objetos               | nenhum            | Os argumentos, na ordem em que são digitados. Veja abaixo                                                                                                                                         |
| `requires`        | não                                   | lista de ids de mods           | nenhum            | O arquivo é pulado a menos que todos estejam carregados. As entradas `config:` e `file:` funcionam como em todos os outros lugares                                                                |
| `script`          | uma de `runs`, `script`, `scriptFile` | texto                          | nenhum            | JavaScript em linha a executar no lugar de uma função                                                                                                                                             |
| `scriptFile`      | uma de `runs`, `script`, `scriptFile` | caminho                        | nenhum            | Um caminho dentro de `scripts/` no mesmo namespace, terminando em `.js`                                                                                                                           |
| `side`            | não                                   | `server` ou `client`           | `server`          | `client` faz um comando que roda no próprio jogo do jogador, veja abaixo                                                                                                                          |
| `show`, `hide`    | não                                   | lista de ids de arquivo de HUD | nenhum            | Só com `side` `client`: elementos de HUD a mostrar ou esconder                                                                                                                                    |
| `sound`           | não                                   | id de evento de som            | nenhum            | Só com `side` `client`: som a tocar                                                                                                                                                               |
| `volume`, `pitch` | não                                   | número                         | `1.0`             | Só com `side` `client`: como o som toca                                                                                                                                                           |

Um arquivo de comando precisa de exatamente um de `runs`, `script` e `scriptFile`, exceto um comando de cliente com `show`, `hide` ou `sound`, que não precisa de nenhum. Fora isso, um arquivo sem nenhum deles é ignorado, e também o que tiver mais de um, e o log diz isso. Um comando de script recebe cada argumento como uma variável de mesmo nome: um número inteiro para `int`, um número decimal para `number`, texto para o resto, e nada quando o argumento foi deixado de fora ou não é um número. Nenhum argumento pode se chamar `rdpl` ou `sender`, porque o script recebe esses dois também. `sender.reply(text)` responde a quem usou o comando, `sender.getName()` é o nome dele, `sender.isPlayer()` diz se é um jogador e `sender.player()` é esse jogador, ou nada. Um script que falha, não compila ou passa do limite faz o comando responder `The command /<name> failed; the server log names the script`, e o script não é desligado.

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

Digitar argumentos a menos, ou a mais quando o último não é `text`, mostra a linha de uso, como `/giveruby [who] [count] [note]`, com argumentos obrigatórios entre colchetes angulares e opcionais entre colchetes. Um valor `string` ou `text` que começa com `@` ou tem um dos caracteres `{ } " \` ou uma quebra de linha é recusado com a linha de uso, então um jogador não consegue enfiar um seletor ou texto de comando extra na função. Um `number` é passado escrito em dígitos simples. Os argumentos são argumentos de comando de verdade, então o jogador os vê enquanto digita, e um valor que não cabe é recusado antes de a função rodar. A função os recebe como macros: escreva cada linha que usa um com `$` no começo, como `$say Welcome $(who)`, e `$(who)` é trocado pelo valor. Uma linha sem `$` roda como está, e `$(name)` fica como foi escrito. Uma função que não é mais válida depois que os valores entram é registrada no log e nada roda.

Um comando de cliente roda no jogo do próprio jogador, então qualquer um pode usá-lo, e `permission` não o limita. Ele não pode usar `runs`. Um que tenha o nome de um comando de servidor some do autocompletar depois de um recarregamento, até o servidor enviar os comandos de novo.

```json
{ "name": "bars", "side": "client", "hide": ["mypack:mana"], "sound": "minecraft:block.note_block.pling" }
```

Com um script, o script roda primeiro, no objeto `rdpl` de script do cliente com `player` e os argumentos, então ele pode usar `rdpl.chat(text)`, `rdpl.stage(tag)`, `rdpl.season()` e `rdpl.weight()`. Um resultado `"cancel"` pula o `show`, o `hide` e o `sound` do arquivo. Um comando de servidor que usa qualquer um de `show`, `hide`, `sound`, `volume` ou `pitch` é registrado no log e ignorado. Com `vanillaClients` não há comandos de cliente.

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

| Chave     | Obrigatória | Valor                    | Padrão                                     | O que faz                                                                                                                                                                                                                 |
| --------- | ----------- | ------------------------ | ------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `guard`   | sim         | nome do comando          |                                            | O comando a parar, escrito sem a barra, como `home` ou `tp`. Um alias do comando também conta. Um arquivo sem nome é ignorado. `rdpl` e `rdplserver` não podem ser protegidos e o arquivo é ignorado com uma linha no log |
| `when`    | não         | objeto                   | sempre                                     | A guarda para o comando só enquanto estas condições valerem. As mesmas chaves do [Quando](08-game-modes.md#quando) de uma carta                                                                                           |
| `unless`  | não         | objeto                   | nenhum                                     | A guarda deixa o comando passar enquanto estas condições valerem, e o para caso contrário. As mesmas chaves de `when`                                                                                                     |
| `message` | não         | chave de idioma ou texto | o texto de comando desconhecido do vanilla | Mostrado em vermelho para o jogador que é parado. Um texto sem espaço que contém ponto é lido como chave de idioma; qualquer outra coisa é mostrada como está                                                             |

Um comando é parado quando `when` vale, ou não foi dado, e `unless` não vale, ou não foi dado. Um arquivo sem nenhuma das duas chaves para o comando para todos, e o log avisa sobre isso. Um `when` ou `unless` vazio é registrado no log e ignorado. As guardas valem só para jogadores: o console e os blocos de comando nunca são parados, e o log registra cada parada com o arquivo, o comando e o jogador. A primeira guarda que para um comando é a única que fala. Em `unless`, informe a condição que o jogador precisa cumprir para usar o comando; em `when`, a condição sob a qual ele fica fechado.

## Bom saber

*referência*

- KubeJS e CraftTweaker rodam depois do RDPL, então as mudanças deles ainda prevalecem.
- Receitas, tabelas de saque, avanços e funções são aqui os próprios arquivos de dados do jogo, então `/reload` aplica uma edição e `/rdpl reload` um arquivo novo.
- Quando dois pacotes usam o mesmo nome para algo, vale o último pacote, e o log diz `<kind> '<name>' from <later> replaces the one from <earlier>, the last pack wins`.
- Uma entrada de script `mod_event` ou `hook` que cancela interrompe as entradas depois dela, como todo outro evento de script faz. `stopOnCancel` na categoria `scripts` da configuração: `false` roda todas e cancela se alguma delas cancelou.
- Uma estrutura que já foi gerada permanece carregada até você sair do mundo.
- Maiúsculas e minúsculas no nome do arquivo importam. Se a capitalização do seu arquivo não coincide com o que o jogo pediu, o RDPL ainda o carrega, mas avisa, porque no Linux ele não seria encontrado.
- Ponha um `pack.png` em `rdploader` para dar um ícone ao pacote. Sem um, ele mostra o ícone do RDPL.
- A pasta pode ser movida ou renomeada com a opção `rootDirectory` em `config/resourcedatapackloader-common.toml`. Um caminho absoluto também funciona, e exige reinicialização.
- Um modelo que nomeia um modelo vanilla completo herda também as texturas do vanilla. Modelos pai como `cube_all` e `cross` pegam as texturas do modelo que os nomeia e funcionam bem.
- A telemetria do jogo fica desativada enquanto `privacy` na categoria `tweaks` estiver `true`, o que é o padrão: nenhum evento de telemetria é enviado ou registrado. Com `privacy` em `false`, o jogo envia telemetria normalmente.
- O toast de aviso de chat seguro fica oculto por padrão por meio de `hiddenToasts`, então entrar em um servidor que não impõe chat seguro não mostra nada. Seu id, `unsecure_server_warning`, aparece antes de a lista do servidor chegar, então a `hiddenToasts` de cada jogador decide esse.
- Uma opção de pacote alterada é lembrada pelo mundo que ela muda; quando a mudança deixa conteúdo que o mundo guarda sem registro, é feito um backup do mundo na pasta `backups` do jogo antes de ele ser aberto de novo, e ele permanece fechado se esse backup falhar.

## Quando algo não funciona

*referência*

**Verifique primeiro o `logs/rdpl.log`.** Tudo o que o RDPL faz vai para lá, e não para o log principal. Avanços, tabelas de saque, receitas, funções, estruturas e todo conteúdo são registrados com o pacote de onde vieram, e qualquer coisa malformada é registrada com o motivo.

**Erros são informados aos operadores.** Quando um pacote causa um erro ao carregar ou rodar (um arquivo que não pode ser interpretado, um script que falha, uma receita ou tabela de saque malformada), cada operador online (nível de permissão 2 ou superior) recebe uma linha no chat: "%s teve erros, confira o rdpl.log para mais informações". Um operador offline recebe a mensagem na próxima vez que entrar. Cada pacote é informado uma vez por recarregamento, e a mesma linha vai para `logs/latest.log` logo depois que o servidor inicia. A linha diz qual pacote olhar; o `rdpl.log` diz o que está errado.

**Texturas e outros assets são diferentes.** Eles são requisitados com frequência demais para serem registrados um a um, então `/rdpl unused` lista os arquivos dos seus pacotes que nada requisitou. Execute-o quando o jogo terminar de carregar. Um arquivo com o caminho certo é sempre requisitado, então o que aparecer na lista costuma ser um erro de digitação, mas lembre-se de que alguns arquivos só carregam quando são necessários, como idiomas diferentes do que você joga.

**Um zip sem um diretório `assets` ou `data` dentro dele é ignorado,** e o mesmo vale para qualquer pasta em `rdploader`, e o log avisa. Um zip cujo nível superior é uma pasta que envolve esses diretórios é ignorado da mesma forma.

**`/rdpl which minecraft:textures/block/stone.png`** diz exatamente qual pacote está servindo um arquivo e o que ele está sobrepondo.

**Um pacote escrito para 1.12.2 é lido pela portagem de compatibilidade.** Veja [Pacotes escritos para 1.12.2](02-how-packs-work.md#pacotes-escritos-para-1122); o log nomeia todo arquivo que ela moveu, omitiu ou não pôde manter.

## Bônus: ajustes do vanilla

*referência*

Pequenas mudanças em como o vanilla se comporta, cada uma ativada na categoria de config `tweaks`.

| Opção                  | Padrão  | O que faz                                                                                                                                                                                                |
| ---------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `promptLeafDecay`      | `true`  | `true`: folhas que perdem a árvore se decompõem em um segundo em vez de esperar por ticks aleatórios. `false`: as folhas esperam por ticks aleatórios, como no vanilla                                   |
| `lenientPaths`         | `true`  | `true`: caminhos podem ser feitos sob um bloco e permanecem ali quando um é colocado por cima. `false`: um caminho vira terra quando um bloco é colocado sobre ele, como no vanilla                      |
| `unbreakableSpawners`  | `false` | `true`: spawners de mobs não podem ser minerados nem explodidos. O modo criativo ainda os remove. Exige reinicialização. `false`: spawners podem ser minerados e explodidos, como no vanilla             |
| `experimentalWarning`  | `false` | `true`: mostra o aviso de configurações experimentais do jogo quando um mundo é criado ou aberto. `false`: o aviso é respondido como se você tivesse clicado em prosseguir                               |
| `privacy`              | `true`  | `true`: desativa a telemetria do jogo; veja [Bom saber](#bom-saber). `false`: a telemetria fica como o jogo a tem                                                                                        |
| `hideRecipeBookButton` | `false` | `true`: remove o botão do livro de receitas das telas do inventário e da bancada de trabalho e mantém o painel fechado ali. `false`: o botão e o painel ficam como o jogo os tem                         |
| `darkSplash`           | `true`  | `true`: tela de carregamento escura com o logo do carregador de pacotes; a opção Logo monocromático do jogo passa a `true` na próxima inicialização. `false`: a tela de carregamento é a do próprio jogo |

Mais oito ficam na categoria `content` e não em `tweaks`:

| Opção                        | Padrão | O que faz                                                                                                                                                             |
| ---------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cactusMaxHeight`            | `3`    | Que altura o cacto vanilla atinge                                                                                                                                     |
| `caneMaxHeight`              | `3`    | Que altura a cana-de-açúcar vanilla atinge                                                                                                                            |
| `fluidRules`                 | `true` | `true`: lê `fluid_rules/*.json`, que ligam reações à água e à lava vanilla. `false`: esses arquivos não são lidos, e nenhuma reação é ligada à água ou à lava vanilla |
| `fluidReactionsPerChunk`     | `16`   | Pontos de reação que um chunk pode gastar por tick. Uma troca de bloco custa 1, uma função 4 e uma explosão 16                                                        |
| `fluidReactionsPerDimension` | `256`  | Pontos de reação que uma dimensão pode gastar por tick, somando todos os seus chunks                                                                                  |
| `fluidWatched`               | `4096` | Máximo de contatos de fluido em observação por dimensão, para reações contidas pelo orçamento ou marcadas para reverificar a um intervalo                             |
| `shovelPaths`                | `true` | `true`: uma pá transforma blocos marcados com `behavesAs` path em caminho, e agachar reverte um. `false`: a pá não faz caminhos                                       |
| `hoeTilling`                 | `true` | `true`: uma enxada ara blocos marcados com `behavesAs` till. `false`: a enxada não os ara                                                                             |

**Nada disto alcança um pacote.** Estas opções só mudam o cacto, a cana, as folhas e os caminhos do próprio Minecraft. Um bloco que o seu pacote define com `"type": "cane"` carrega a sua própria seção `growth` e cresce até a altura que você deu, haja o que houver instalado.

### Spawners inquebráveis

*bônus: ajustes do vanilla*

`unbreakableSpawners` dá ao bloco de spawner de mobs os números da bedrock, uma dureza inquebrável e uma resistência a explosões que nada supera. Um jogador não consegue minerar um por melhor que seja a picareta, e nem creepers, TNT, nem uma entidade de pacote que `explodes` removerão um. O modo criativo ainda os remove, exatamente como ainda remove a bedrock, de modo que um autor de pacote nunca fica trancado fora da própria construção. Exige reinicialização, já que os números do bloco são definidos quando ele é registrado.

**É o bloco, não o spawner.** Não há chave por spawner. A opção muda o próprio `minecraft:spawner`, então alcança todo spawner do mundo de uma vez: as estruturas vanilla que colocam um, qualquer um que um mod coloque e qualquer um que os seus próprios pacotes coloquem. Um spawner dentro de um dos seus modelos `.nbt`, colocado por uma entrada `imprint`, é um bloco de spawner comum com a sua própria block entity, então fica coberto assim que `unbreakableSpawners` é `true`.

## Chaves que não foram mantidas

*referência*

O que um pacote 1.12.2 pode escrever e esta versão não lê, e por quê. Um pacote que escreve uma delas ainda carrega; a chave não faz nada. Uma linha que diz *ainda não portada* foi adicionada à 1.12.2 depois que essa parte foi portada e ainda está por vir. Toda outra linha não pode, ou não precisa, ser mantida neste motor. Uma linha marcada *a partir da 26.3* é o que um pacote 26.3 pode escrever e esta versão não consegue guardar; o log nomeia cada uma quando ela é descartada. A tabela é mantida atualizada conforme as linhas avançam.

`<namespace>/blocks/*.json`

```json
{
  "type": "basic",
  "meta": 0,
  "oreDict": "oreRuby",
  "modelMeta": 0,
  "variants": { "ruby_ore": { "hardness": 3.0 } }
}
```

`<namespace>/biomes/*.json`

```json
{
  "id": 5,
  "baseHeight": 0.2,
  "heightVariation": 0.1
}
```

`<namespace>/dimensions/*.json`

```json
{
  "id": 7,
  "suffix": "_ruby",
  "keepLoaded": true
}
```

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "rubicWorld": true,
    "rubicHeightLimit": 512,
    "regionCacheLimit": 64,
    "deepRavines": true,
    "oreVeins": true,
    "readCofhWorldFiles": true,
    "loadingScreenPercent": true,
    "disableOptimizations": true,
    "fixTinkersModelErrors": true,
    "modernChestPlacement": false
  }
}
```

`<namespace>/entities/*.json`

```json
{
  "entity": "minecraft:cow",
  "galacticraft": true
}
```

`<namespace>/overrides/<target>/<name>.json`

```json
{
  "harvestTool": "shears"
}
```

`<namespace>/villagers/*.json`

```json
{
  "careers": ["farmer"]
}
```

`<namespace>/trades/*.json`

```json
{
  "trades": [
    { "profession": "minecraft:farmer", "career": "farmer", "buy": { "item": "minecraft:wheat" }, "sell": { "item": "minecraft:emerald" } }
  ]
}
```

`<namespace>/gamerules/*.json`

```json
{
  "minecraft:overworld": { "gameLoopFunction": "mypack:tick" }
}
```

`<namespace>/biomes/*.json`

```json
{
  "placement": { "villageSpawn": true }
}
```

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "oreDictionary": true,
    "disableOverrides": false,
    "tolerateMissingInAdvancements": true,
    "terrainWorldTypes": ["default"],
    "terrainWorldTypesAreBlacklist": false,
    "pregenKeepLoaded": true,
    "pregenPauseAbove": 90,
    "pregenMillisPerRound": 50,
    "pregenRelightSays": "Relighting",
    "hurryWritesAbove": 100,
    "rubicWorldDimensions": ["minecraft:overworld"],
    "rubicWorldDimensionsAreBlacklist": false,
    "verticalCubeLoadDistance": 8,
    "cubeGCInterval": 20,
    "cubeGenMillisPerRound": 20,
    "cubesSentPerTick": 25
  }
}
```

| Chave                                                                                                                                                                                                  | Onde                                                                                             | Por quê                                                                                                                                                                                                                                                                                                                                                                                |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`                                                                                                                                                                                                 | blocos, itens, worldgen, drops de blocos                                                         | Os ids não carregam metadados desde a flattening. A portagem passa todo `name:meta` pelos data fixers do jogo e descarta a chave                                                                                                                                                                                                                                                       |
| `oreDict`                                                                                                                                                                                              | blocos, itens, fornalha, combustíveis, filtros de armazenamento de entidades                     | O ore dictionary acabou. A portagem o transforma em `tags` nas tags de convenção, e o de um combustível ou de uma entrada de filtro de armazenamento em `tag`                                                                                                                                                                                                                          |
| `galacticraft`                                                                                                                                                                                         | variantes de entidade                                                                            | Não existe Galacticraft para esta versão. O equivalente para o Ad Astra é o objeto `adastra` de uma variante e o bloco `adastra` de uma dimensão, veja Foguetes do Ad Astra e Planetas do Ad Astra                                                                                                                                                                                     |
| `oreDictionary`                                                                                                                                                                                        | settings                                                                                         | O ore dictionary acabou, então não restam arquivos de ore dictionary para desligar. As tags fazem o seu trabalho, e a portagem as escreve a partir do `oreDict` de um pacote                                                                                                                                                                                                           |
| `modelMeta`                                                                                                                                                                                            | blocos                                                                                           | Os modelos são gerados por variante, então não há metadados para mapeá-los                                                                                                                                                                                                                                                                                                             |
| `disableOverrides`, `tolerateMissingInAdvancements`                                                                                                                                                    | settings                                                                                         | Um pacote de dados substitui uma receita ou um avanço vanilla ao trazer um com o mesmo nome                                                                                                                                                                                                                                                                                            |
| nomes de item `#CONSTANT`                                                                                                                                                                              | receitas                                                                                         | As constantes de receita viviam no `_constants.json` de um mod 1.12.2, que nenhum pacote traz e nenhum mod desta versão tem. Nomeie o item ou a tag que a constante representava                                                                                                                                                                                                       |
| `harvestTool` diferente de `pickaxe`, `axe`, `shovel`, `hoe` e `sword`                                                                                                                                 | substituições de propriedades                                                                    | Aqui as ferramentas mineram por tags de bloco, e só essas cinco têm uma. Uma classe de ferramenta inventada por um mod 1.12.2 não tem tag para escrever, então as ferramentas do bloco são deixadas como estão e o log avisa                                                                                                                                                           |
| `careers`                                                                                                                                                                                              | aldeões                                                                                          | Não há carreiras desde a 1.14, então cada carreira vira um arquivo de aldeão próprio                                                                                                                                                                                                                                                                                                   |
| `career`                                                                                                                                                                                               | trocas, entidades                                                                                | Sem carreiras; nomeie a própria profissão. Uma troca que nomeia uma profissão vanilla da 1.12.2 com a sua carreira vai para a profissão em que essa carreira se transformou                                                                                                                                                                                                            |
| `gameLoopFunction`                                                                                                                                                                                     | game rules                                                                                       | A game rule acabou; a tag de função `#minecraft:tick` executa uma função a cada tick, e a portagem escreve uma                                                                                                                                                                                                                                                                         |
| `id`                                                                                                                                                                                                   | biomas, dimensões                                                                                | Biomas e dimensões são conhecidos pela sua resource location, nunca por um número                                                                                                                                                                                                                                                                                                      |
| `suffix`, `keepLoaded`                                                                                                                                                                                 | dimensões                                                                                        | A pasta de save segue o nome da dimensão. Só o Overworld tem chunks de spawn, então uma dimensão que precisa ficar carregada usa um `forceload`                                                                                                                                                                                                                                        |
| `baseHeight`, `heightVariation`                                                                                                                                                                        | biomas                                                                                           | A altura do terreno pertence às noise settings, não ao bioma                                                                                                                                                                                                                                                                                                                           |
| `placement.villageSpawn`                                                                                                                                                                               | biomas                                                                                           | Os aldeões vêm com a própria estrutura da vila                                                                                                                                                                                                                                                                                                                                         |
| `rubicWorld`, `rubicWorldDimensions`, `rubicWorldDimensionsAreBlacklist`, `verticalCubeLoadDistance`, `cubeGCInterval`, `cubeGenMillisPerRound`, `cubesSentPerTick`                                    | mundos rubic                                                                                     | O mundo rubic era o jeito da 1.12.2 de passar de um mundo de 256 blocos. Aqui o `minHeight` e o `maxHeight` de uma dimensão definem o seu tamanho e o sistema de chunks o transmite                                                                                                                                                                                                    |
| `rubicHeightLimit`                                                                                                                                                                                     | mundos rubic                                                                                     | O teto de altura do mundo rubic se foi com ele; o `minHeight` e o `maxHeight` de uma dimensão definem o seu tamanho, sem um teto separado para elevar                                                                                                                                                                                                                                  |
| `regionCacheLimit`                                                                                                                                                                                     | mundos rubic                                                                                     | O seu cache dos arquivos de região abertos de um mundo rubic se foi com o mundo rubic; o sistema de chunks daqui gerencia os próprios arquivos                                                                                                                                                                                                                                         |
| `deepRavines`, `oreVeins`                                                                                                                                                                              | o mundo profundo                                                                                 | O terreno do próprio motor já corre abaixo de y 0, com ravinas e grandes veios de minério próprios                                                                                                                                                                                                                                                                                     |
| um `fixedBiome` numerado acima de 39 em um `generatorOptions` personalizado                                                                                                                            | settings                                                                                         | Ele nomeia um bioma que esta versão não consegue mapear                                                                                                                                                                                                                                                                                                                                |
| `terrainWorldTypes`, `terrainWorldTypesAreBlacklist`                                                                                                                                                   | settings                                                                                         | Os tipos de mundo são presets de mundo aqui, e um modelo de mundo nomeia as suas próprias                                                                                                                                                                                                                                                                                              |
| `lake` e `dungeon` em um texto superflat                                                                                                                                                               | settings, dimensões                                                                              | O jogo não tem lagos de água desde a 1.18, e só o waterLakeChance do overworld os traz de volta. Masmorras em um mundo plano vêm com `decoration` e não sozinhas                                                                                                                                                                                                                       |
| `inherit` como a fonte de `biomes` de uma dimensão `flat` ou `void`                                                                                                                                    | dimensões                                                                                        | Um gerador plano guarda um único bioma, então tal dimensão usa o que o seu texto superflat nomeia, ou plains                                                                                                                                                                                                                                                                           |
| a dimensão de outro mod criada em código em `flatBedrockDimensions` ou `voidWorldDimensions`                                                                                                           | settings                                                                                         | Bedrock e vazio são gravados no preset de mundo gerado, nos arquivos de dimensão do próprio pacote e, para uma dimensão que outro mod define em um arquivo de dimensão em `data/<namespace>/dimension`, em uma substituição gerada desse arquivo. Uma dimensão que outro mod cria em código fica fora de alcance: o RDPL registra um aviso com o nome dela e deixa o terreno como está |
| o tipo de mundo de um mod, ou `debug_all_block_states`, como `worldType`                                                                                                                               | settings                                                                                         | Os tipos de mundo são presets de mundo agora, e o mundo moldado é construído sobre o padrão do próprio jogo, biomas grandes, amplificado ou ruído plano. Um mundo de depuração não tem terreno para moldar                                                                                                                                                                             |
| `pregenKeepLoaded`, `pregenPauseAbove`, `pregenMillisPerRound`, `pregenRelightSays`, `hurryWritesAbove`                                                                                                | pré-geração                                                                                      | Ajustavam o gravador de chunks e a passada de relight da 1.12.2. O sistema de chunks daqui ilumina o terreno enquanto o cria e grava no seu próprio ritmo                                                                                                                                                                                                                              |
| `readCofhWorldFiles`                                                                                                                                                                                   | settings                                                                                         | O CoFH World e o seu formato de arquivo próprio não existem neste motor. Traduzir esses arquivos para um pacote, como a 1.12.2 já recomendava, continua sendo o caminho                                                                                                                                                                                                                |
| `name:meta` em `villagePathLamp*`                                                                                                                                                                      | vilas                                                                                            | Os ids não carregam metadados, então um bloco de lâmpada é escrito com o seu estado entre colchetes, e dados de bloco entre chaves ainda são lidos                                                                                                                                                                                                                                     |
| `harvestTool` que nomeia `shears` ou uma classe de ferramenta de mod                                                                                                                                   | blocos                                                                                           | Uma ferramenta aqui lê tags de bloco, não um nome de classe, então nada responde a um. Nomeie a tag de bloco própria da ferramenta do mod nas `tags` da variante                                                                                                                                                                                                                       |
| o rótulo de aba de outro mod em `creativeTab`                                                                                                                                                          | blocos, itens, fluidos                                                                           | Uma aba é conhecida pelo seu id agora, então um rótulo solto é lido como uma aba do próprio pacote. Nomeie a aba do mod pelo seu id, como `modid:main`                                                                                                                                                                                                                                 |
| `modernChestPlacement`                                                                                                                                                                                 | ajustes do vanilla                                                                               | O jogo pareia baús assim desde a 1.13: um baú só se junta a um baú simples ao lado quando ambos olham para o mesmo lado, e agachar o mantém simples                                                                                                                                                                                                                                    |
| `loadingScreenPercent`                                                                                                                                                                                 | settings                                                                                         | A própria tela de carregamento de mundo do jogo já mostra quanto da área de spawn está pronta                                                                                                                                                                                                                                                                                          |
| `disableOptimizations`                                                                                                                                                                                 | settings                                                                                         | Desativava as otimizações de pré-geração e geração da 1.12.2, escritas para aquele motor e sem equivalente aqui                                                                                                                                                                                                                                                                        |
| `fixTinkersModelErrors`                                                                                                                                                                                | settings                                                                                         | Silenciava os erros de modelo que as versões 1.12.2 do Tinkers' Construct e do Construct's Armory registravam para toda ferramenta, peça e armadura. A correção alcançava aquelas versões, então não há nada em que ela atue aqui                                                                                                                                                      |
| critérios `achievement.`                                                                                                                                                                               | pontuação, funções                                                                               | As conquistas viraram avanços, que não guardam pontuação para contar. Um critério `stat.` é lido como a estatística em que se transformou                                                                                                                                                                                                                                              |
| `toggledownfall`, `stats`                                                                                                                                                                              | funções                                                                                          | Os comandos acabaram. `weather` nomeia o clima a definir, e `execute store` guarda o resultado de um comando                                                                                                                                                                                                                                                                           |
| `gamerule gameLoopFunction`, e uma game rule inventada por um pacote                                                                                                                                   | funções                                                                                          | O jogo decide quais game rules existem. A portagem transforma o `gameLoopFunction` de um arquivo de game rules na tag `#minecraft:tick`, mas uma linha de comando que o define é mantida para você removê-la                                                                                                                                                                           |
| um nome com o valor de dados `-1` ou `*` que virou vários blocos ou itens                                                                                                                              | funções: `clear`, `testforblock`, `execute ... detect`, `fill ... replace`, `clone ... filtered` | Um teste nomeia agora um só bloco ou item. Nomeie o pretendido, ou uma tag como `#minecraft:wool`                                                                                                                                                                                                                                                                                      |
| um estado de bloco escrito como pares `name=value` que não é o estado completo do bloco na 1.12.2, e um valor de dados em um bloco ou item de outro mod                                                | funções                                                                                          | Os data fixers só conhecem estados completos da 1.12.2, e os metadados de outro mod não têm nome achatado para onde ir                                                                                                                                                                                                                                                                 |
| as partículas `footstep` e `take`, `locate Temple`, `spreadplayers` com mais de um alvo                                                                                                                | funções                                                                                          | As partículas acabaram, um templo agora são quatro estruturas, e `spreadplayers` aceita um só argumento de alvo                                                                                                                                                                                                                                                                        |
| `debug_functions`                                                                                                                                                                                      | noise settings, *a partir da 26.3*                                                               | A 26.2 e anteriores não têm funções de densidade de depuração, então a lista é descartada                                                                                                                                                                                                                                                                                              |
| `exclusion` e `surface_level` em `aquifers`                                                                                                                                                            | noise settings, *a partir da 26.3*                                                               | A 26.2 e anteriores embutem os dois, então os do próprio pacote são descartados                                                                                                                                                                                                                                                                                                        |
| uma entrada `spawn_target` que nomeia qualquer coisa além de um eixo climático do `noise_router`                                                                                                       | noise settings, *a partir da 26.3*                                                               | Um alvo de spawn mais antigo cobre só os cinco eixos climáticos, então essa entrada é descartada                                                                                                                                                                                                                                                                                       |
| veios de minério colocados por meio de `material_rule`                                                                                                                                                 | noise settings, *a partir da 26.3*                                                               | A 26.2 não consegue colocar veios de minério por uma regra de material, então eles são descartados                                                                                                                                                                                                                                                                                     |
| `count`, `thickness`, `weird_thickness_bias` ou `start_vertical_radius_multiplier` próprios de um escavador de cavernas                                                                                | escavadores, *a partir da 26.3*                                                                  | A 26.2 não consegue defini-los, então é usada a forma de caverna vanilla do Overworld ou do Nether                                                                                                                                                                                                                                                                                     |
| `creature_world_gen_spawn_probability` como modificador, e um atributo que se acrescenta ao valor da sua dimensão                                                                                      | biomas, *a partir da 26.3*                                                                       | A 26.2 aceita um valor simples: a chance de spawn padrão é mantida, e o valor do próprio bioma substitui o da dimensão                                                                                                                                                                                                                                                                 |
| deslocamentos x e z diferentes, e `normalize` definido como false                                                                                                                                      | placed features, ruídos, *a partir da 26.3*                                                      | A 26.2 espalha os dois eixos por uma única quantidade, então ambos usam o deslocamento x, e sempre normaliza um ruído                                                                                                                                                                                                                                                                  |
| um tipo de feature que a 26.2 não tem, ou uma feature da 26.3 construída com blocos que ele não tem                                                                                                    | features, biomas, *a partir da 26.3*                                                             | Tal feature não coloca nada, e um bioma omite uma placed feature da 26.3 sem equivalente na 26.2                                                                                                                                                                                                                                                                                       |
| `straw_bed_rule`, e `destroy_on_leave` em uma regra de cama                                                                                                                                            | atributos de ambiente, *a partir da 26.3*                                                        | A 26.2 não tem nenhuma das duas regras, então ambas são descartadas                                                                                                                                                                                                                                                                                                                    |
| um item com quantidade ou componentes entre as decorações de vaso                                                                                                                                      | arquivos de dados, funções, *a partir da 26.3*                                                   | A 26.2 lê um item simples, então a quantidade e os componentes são descartados                                                                                                                                                                                                                                                                                                         |
| `compute`, `posteffect`, `item fill`, `item override` e `execute if slots`, e a animação de `swing`                                                                                                    | funções, *a partir da 26.3*                                                                      | A 26.2 não tem nenhum desses comandos, então a linha é descartada; uma linha `swing` é mantida e balança de forma simples                                                                                                                                                                                                                                                              |
| `shade_direction_override` diferente de `up`, e `trim_overrides`                                                                                                                                       | modelos, assets de equipamento, *a partir da 26.3*                                               | A 26.2 sombreia tal elemento normalmente, e lê paletas de acabamento por equipamento a partir do `override_armor_assets` do material de acabamento                                                                                                                                                                                                                                     |
| componentes em um item preparado, e uma tag ou lista de itens a partir dos quais preparar                                                                                                              | receitas de poção, *a partir da 26.3*                                                            | Uma receita de poção da 26.2 não pode nomear nenhum dos dois: os componentes são descartados, e uma receita que prepara a partir de uma tag ou lista é descartada inteira                                                                                                                                                                                                              |
| um provedor de números para o qual a 26.2 não tem forma, e um fallback diferente de 0                                                                                                                  | tabelas de saque, predicados, modificadores de item, *a partir da 26.3*                          | O provedor vira 0, e uma pontuação ou número armazenado ausente recorre a 0                                                                                                                                                                                                                                                                                                            |
| um teste de condição de bloco diferente de `blocks` e `state`, um conjunto de ids onde a 26.2 lê um, uma tag de predicados ou de modificadores de item, um mapa de explorador para estruturas nomeadas | tabelas de saque, predicados, modificadores de item, *a partir da 26.3*                          | O teste é descartado, só o primeiro id é mantido, uma tag é lida como o único id que nomeia, e o mapa leva a estruturas de tesouro                                                                                                                                                                                                                                                     |

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](10-other-mods.md)
