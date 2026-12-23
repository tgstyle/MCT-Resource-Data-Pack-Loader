[Índice](../../HOWTO.md#português-portugal) · [← Anterior](10-other-mods.md)

# Referência

## Listas de valores

*referência*

### Nomes aceites

*listas de valores*

Estes são os nomes que o analisador aceita sempre que as tabelas acima dizem "um dos materiais", e assim por diante. Tudo o que não for reconhecido é registado e substituído pela predefinição.

**Materiais de bloco.** `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`. O próprio jogo já não tem materiais; cada nome faz o que esse material fazia na 1.12.2: define a cor do mapa, se o bloco precisa de uma ferramenta para largar alguma coisa, como os pistões o tratam, se a lava o incendeia, se o líquido que corre o arrasta e se um bloco colocado o substitui.

**Tipos de som.** `wood`, `ground`, `plant`, `stone`, `metal`, `glass`, `cloth`, `sand`, `snow`, `ladder`, `anvil`, `slime`.

**Cores de mapa.** `air`, `grass`, `sand`, `cloth`, `tnt`, `ice`, `iron`, `foliage`, `snow`, `clay`, `dirt`, `stone`, `water`, `wood`, `quartz`, `adobe`, `magenta`, `light_blue`, `yellow`, `lime`, `pink`, `gray`, `silver`, `cyan`, `purple`, `blue`, `brown`, `green`, `red`, `black`, `gold`, `diamond`, `lapis`, `emerald`, `obsidian`, `netherrack`.

**Camadas de renderização.** `solid`, `cutout`, `cutout_mipped`, `translucent`. Deixado vazio, o bloco escolhe uma adequada ao seu tipo.

**Raridades.** `common`, `uncommon`, `rare`, `epic`.

**Partículas de tocha.** `none`, `flame`, `colored`. `colored` usa `particleColor`.

**Classes de ferramenta.** `pickaxe`, `axe`, `shovel`, `hoe`, `sword`.

**Ranhuras de armadura.** `head` ou `helmet`, `chest` ou `chestplate`, `legs` ou `leggings`, `feet` ou `boots`.

**Tonalidades.** `biome`, `none`, ou uma cor hexadecimal de seis dígitos. As cores em qualquer parte de uma definição são hexadecimais, com ou sem `#` à frente.

**Seletores de itens.** Onde quer que uma lista receba nomes de itens (um ficheiro de desativação ou de bloqueio, os `inputs` de um ficheiro de receitas, uma lista de dicas de ferramenta), `"@tab:<id>"` representa todos os itens do separador criativo com esse id, como `"@tab:building_blocks"` ou `"@tab:minecraft:tools_and_utilities"`. Sem namespace, assume-se `minecraft`. Um separador desconhecido regista um erro no log, com o seletor e os separadores conhecidos, e não seleciona nada.

**Comportamentos** para `behavesAs`. `till`, `path`, `bush`, `animals`.

**Tipos de planta** para `plantTypes`. `plains`, `desert`, `beach`, `cave`, `water`, `nether`, `crop`. Só na 1.20.1; a 1.21.1 lê a chave e ignora-a.

**Tipos de bioma**, as palavras que representam uma tag de bioma onde quer que uma tabela diga "lista de tipos de bioma", em `biomeTypes`, nos `types` de um bioma, nos `roles` de um modelo e numa secção `biomes`: `ocean`, `deepocean`, `beach`, `river`, `mountain`, `mesa`, `hills`, `coniferous`, `jungle`, `forest`, `savanna`, `overworld`, `nether`, `end`, `hot`, `cold`, `sparse`, `dense`, `wet`, `dry`, `spooky`, `dead`, `lush`, `mushroom`, `magical`, `rare`, `plateau`, `modified`, `water`, `desert`, `plains`, `swamp`, `sandy`, `snowy`, `wasteland`, `void`. As palavras do vanilla correspondem a tags `minecraft:is_*` e as restantes às tags de convenção, `forge:is_*` na 1.20.1 e `c:is_*` na 1.21.1. Uma tag escrita por extenso, `minecraft:is_forest` ou `#minecraft:is_forest`, é tomada tal como está. Maiúsculas e minúsculas não importam, pelo que o `FOREST` da 1.12.2 continua a ler-se.

**Papéis** para os `roles` de um modelo de mundo. Qualquer palavra de tipo de bioma acima: cada uma indica um bioma que preenche os biomas que têm essa tag depois de o bloqueio os ter removido, pelo que `"ocean": "mypack:ruby_ocean"` põe o oceano de rubi onde quer que um oceano tenha sido bloqueado.

**Estruturas** para as `structures` de um modelo de mundo e para as listas próprias do grupo `structures`: os nomes da 1.12.2 `villages`, `mineshafts`, `strongholds`, `temples`, `monuments`, `mansions`, `netherbridges` e `endcities`, ou qualquer conjunto de estruturas que o jogo ou um mod traga, como `pillager_outposts`, `ancient_cities`, `trail_ruins`, `shipwrecks`, `ocean_ruins`, `ruined_portals`, `nether_fossils`, `buried_treasures`, `desert_pyramids`, `jungle_temples`, `igloos`, `swamp_huts`, `woodland_mansions`, `ocean_monuments`, `nether_complexes`, `end_cities`. Um nome da 1.12.2 é lido como os conjuntos que representava, pelo que `temples` são as pirâmides, os templos da selva, os iglus e as cabanas de pântano em conjunto. Os nomes de populate da 1.12.2 também são lidos, como as partes do mundo desta versão que representam: `caves` os carvers de cavernas (as cavernas de ruído são `noiseCaves`), `ravines` os desfiladeiros, `dungeons` as salas de monstros, `lavalakes` os lagos de lava, `netherlava` as nascentes de lava abertas do Nether, `fire` os focos de fogo do Nether, `glowstone` a sua pedra luminosa, `ice` a camada superior gelada e `animals` os animais colocados quando um chunk é criado. `waterlakes` é aceite e não faz nada, uma vez que esta versão não tem lagos de água.

**Tipos de criatura** para spawns e taxas de bioma. `creature`, `monster`, `ambient`, `water`. O spawn de uma variante de entidade também aceita pelo nome as outras listas desta versão, como `water_ambient` ou `underground_water_creature`.

**Tipos de minério** para `oreTypes`. `COAL`, `IRON`, `COPPER`, `GOLD`, `REDSTONE`, `DIAMOND`, `LAPIS`, `EMERALD`, `QUARTZ`, `DIRT`, `GRAVEL`, `DIORITE`, `GRANITE`, `ANDESITE`, `TUFF`, `CLAY`, `SILVERFISH`, `CUSTOM` para qualquer outro minério.

**Tipos de dano** para o `immuneTo` de uma variante de entidade, em qualquer capitalização e com ou sem sublinhados. Os nomes da 1.12.2, cada um abrangendo o que abrangia aí: `inFire` (uma fogueira também), `onFire` (uma bola de fogo que ninguém disparou também), `lava`, `hotFloor`, `inWall` (o limite do mundo também), `cramming`, `drown`, `starve`, `cactus`, `fall`, `flyIntoWall`, `outOfWorld` (`/kill` também), `generic`, `magic`, `indirectMagic`, `wither`, `anvil`, `fallingBlock`, `dragonBreath`, `fireworks`, `lightningBolt`, `thorns`, `arrow`, `fireball`, `thrown`, `mob` para o golpe de uma criatura, o cuspo de uma lama, a bala de um shulker ou a caveira de um wither, `player` para o golpe de um jogador, `explosion` para uma explosão que ninguém provocou, como uma cama, e `explosion.player` para uma explosão que uma criatura ou um jogador provocou, um creeper ou TNT aceso. O dano próprio desta versão também tem nomes: `fire` para qualquer dos dois tipos de queimadura, `lightning`, `void`, `freeze`, `dryOut` e `sweetBerry`. Qualquer outra coisa é lida como id de tipo de dano, `minecraft:sonic_boom` ou o de um mod.

**Nomes de som** para os `sounds` de uma variante de entidade, o `openSound` de um cofre e o `sound` de um portal: qualquer evento de som registado, do jogo, de um mod ou acrescentado por um pacote através de `sounds`. Um nome da 1.12.2 é lido como o nome que esse som tem agora, pelo que `entity.endermen.scream` toca `entity.enderman.scream`, `block.cloth.step` toca `block.wool.step`, `entity.small_slime.squish` toca `entity.slime.squish_small` e `record.cat` toca `music_disc.cat`. As quatro imitações de papagaio que esta versão deixou cair, do enderman, do urso polar, do lobo e do zombie pigman, não tocam nada.

### Entradas de listas de biomas

*listas de valores*

Cada entrada de `biomeNames`, `biomeWhitelist` e `flatBedrockBiomes` é um nome simples ou um destes objetos.

```json
["minecraft:badlands", "#minecraft:is_ocean", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#minecraft:is_deep_ocean", "minecraft:cold_ocean"]}]}]
```

| Forma                    | Corresponde a                                                                                   |
| ------------------------ | ----------------------------------------------------------------------------------------------- |
| `"name"`                 | Um nome amigável ou um nome de registo completo                                                 |
| `"#tag"`                 | Biomas numa tag de bioma, como `#minecraft:is_ocean`, ou uma palavra de tipo de bioma, `#ocean` |
| `{"regex": "<pattern>"}` | Biomas cujo nome de registo completo, como `minecraft:ocean`, corresponde ao padrão inteiro     |
| `{"and": [<entries>]}`   | Biomas que correspondem a todas as entradas de dentro                                           |
| `{"or": [<entries>]}`    | Biomas que correspondem a pelo menos uma das entradas de dentro                                 |

## Teclas de atalho, HUD e eventos do cliente

*referência*

As chaves dos cinco ficheiros de pacote que correm no cliente. Cada secção tem as suas próprias regras em [Ficheiros de atalhos](09-control-1.md#ficheiros-de-atalhos), [Ficheiros de nomes de mod](09-control-1.md#ficheiros-de-nomes-de-mod), [Ficheiros de HUD](09-control-1.md#ficheiros-de-hud), [Eventos do cliente](09-control-1.md#eventos-do-cliente) e [Ficheiros de visualizador de receitas](10-other-mods.md#ficheiros-de-visualizador-de-receitas).

### Chaves de atalho

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| Chave      | Obrigatório | Valor              | Predefinição | O que faz                                                                                                                                                                                                                                                      |
| ---------- | ----------- | ------------------ | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | não         | lista de textos    | nenhum       | Mods, namespaces ou opções `config:` que têm de estar presentes                                                                                                                                                                                                |
| `key`      | sim         | nome de tecla      | nenhum       | A tecla carregada, como `key.keyboard.g` ou `key.mouse.left`                                                                                                                                                                                                   |
| `name`     | sim         | texto              | nenhum       | O rótulo no ecrã de controlos; uma chave de língua é traduzida                                                                                                                                                                                                 |
| `category` | não         | texto              | `RDPL`       | O grupo do ecrã de controlos                                                                                                                                                                                                                                   |
| `runs`     | não         | texto              | nenhum       | Executa-se para o jogador a cada carregamento                                                                                                                                                                                                                  |
| `cooldown` | não         | inteiro de ticks   | `0`          | O menor tempo entre dois carregamentos                                                                                                                                                                                                                         |
| `command`  | não         | nome em minúsculas | nenhum       | Um comando do pacote para a mesma ação; precisa de um `runs` de função. Aparece depois de `/reload` ou de um reinício                                                                                                                                          |
| `when`     | não         | objeto             | nenhum       | Condições que o cliente consegue testar; enquanto não se cumprirem, uma tecla premida não envia nada. Uma chave que só o servidor pode testar faz com que o ficheiro inteiro seja ignorado. As mesmas chaves do [Quando](08-game-modes.md#quando) de uma carta |

Um recarregamento aplica uma tecla ou categoria alterada e mantém uma tecla que o jogador tenha reatribuído. Um atalho novo ou renomeado precisa de um reinício. Um atalho removido ou renomeado continua no ecrã de controlos até o jogo reiniciar e não faz nada, e o registo indica-o uma vez.

### Chaves de nomes de mod

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| Chave         | Obrigatório  | Valor            | Predefinição | O que faz                                                                |
| ------------- | ------------ | ---------------- | ------------ | ------------------------------------------------------------------------ |
| `requires`    | não          | lista de cadeias | nenhum       | Mods, espaços de nomes ou opções `config:` que têm de estar presentes    |
| `mod`         | sim          | id de mod        | nenhum       | O mod carregado a renomear; um mod que não está carregado é ignorado     |
| `name`        | uma das duas | texto            | nenhum       | O novo nome na lista de mods e na linha do JEI e do HWYLA nas descrições |
| `description` | uma das duas | texto            | nenhum       | A nova descrição na lista de mods                                        |

### Chaves de HUD

```json
{ "anchor": "top_right", "offset": [-8, 8], "show": { "synced": "mana", "above": 0 }, "parts": [ { "type": "text", "text": "{mana} / {mana_max}" } ] }
```

| Onde     | Chave                                 | Valor                                                                                              | Predefinição         | O que faz                                                                                                                                  |
| -------- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| ficheiro | `requires`                            | lista de textos                                                                                    | nenhum               | Mods, namespaces ou opções `config:` que têm de estar presentes                                                                            |
| ficheiro | `anchor`                              | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom`, `bottom_right` | `top_left`           | Onde a linha fica                                                                                                                          |
| ficheiro | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | Afasta a linha do seu ponto de ancoragem, em pixels                                                                                        |
| ficheiro | `show`                                | objeto                                                                                             | sempre               | Quando a linha se mostra                                                                                                                   |
| ficheiro | `parts`                               | lista                                                                                              | nenhum               | As partes, desenhadas da esquerda para a direita                                                                                           |
| mostrar  | `synced`                              | nome de valor sincronizado                                                                         | nenhum               | O valor sincronizado que as chaves abaixo testam                                                                                           |
| mostrar  | `is`, `isNot`                         | texto, número ou verdadeiro/falso                                                                  | nenhum               | Igual a, ou diferente de                                                                                                                   |
| mostrar  | `atLeast`, `atMost`, `above`, `below` | número                                                                                             | nenhum               | Limites numéricos; `above` e `below` são estritos                                                                                          |
| mostrar  | `set`                                 | booleano                                                                                           | `true`               | `false` mostra só enquanto o valor não estiver definido                                                                                    |
| mostrar  | `data`                                | uma verificação ou uma lista                                                                       | nenhum               | Verificações como nos dados sincronizados                                                                                                  |
| mostrar  | `stage`, `notStage`                   | nome de fase ou lista                                                                              | nenhum               | Mostrada com, ou sem, estas fases                                                                                                          |
| mostrar  | `holds`                               | id de item, tag `#` ou `*`                                                                         | nenhum               | Mostrada enquanto uma das mãos tiver um item que corresponda                                                                               |
| mostrar  | `screen`                              | `none`, `any`, ou nome de classe de ecrã                                                           | qualquer             | Que ecrã pode estar aberto                                                                                                                 |
| show     | `when`                                | objeto                                                                                             | nenhum               | As chaves de [Quando](08-game-modes.md#quando) de uma carta que o cliente consegue testar; uma chave só do servidor é registada e ignorada |
| parte    | `type`                                | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line`, `script`                           | nenhum               | A parte a desenhar                                                                                                                         |
| parte    | `script`, `scriptFile`                | JavaScript, ou um caminho em `scripts/`                                                            | nenhum               | O que uma parte `script` corre, ver [Scripts de HUD](09-control-1.md#scripts-de-hud)                                                       |
| parte    | `text`                                | texto com `{name}`                                                                                 | vazio                | Texto de uma parte de texto                                                                                                                |
| parte    | `texture`                             | `namespace:caminho`                                                                                | nenhum               | Imagem de um `icon`, ou de um `rectangle`                                                                                                  |
| parte    | `item`                                | id de item                                                                                         | nenhum               | Item de uma parte `item`                                                                                                                   |
| parte    | `value`, `max`                        | número ou `{name}`                                                                                 | `0`, `100`           | Preenchimento da barra, em relação a `max`                                                                                                 |
| parte    | `color`                               | cor hexadecimal                                                                                    | `#FFFFFF`            | Cor da barra, do retângulo ou da linha                                                                                                     |
| parte    | `back`                                | cor hexadecimal                                                                                    | `#000000`            | Fundo de uma barra                                                                                                                         |
| parte    | `from`, `to`                          | cores hexadecimais para um gradiente                                                               | `#FFFFFF`, `#000000` | Início e fim de um gradiente                                                                                                               |
| parte    | `to`                                  | `[x, y]` para uma linha                                                                            | nenhum               | Ponto final de uma linha, relativo à parte                                                                                                 |
| parte    | `direction`                           | `vertical` ou `horizontal`                                                                         | `vertical`           | Sentido de um gradiente                                                                                                                    |
| parte    | `width`, `height`                     | pixels inteiros                                                                                    | por tipo             | Tamanho da parte                                                                                                                           |
| parte    | `x`, `y`, `alpha`                     | pixels inteiros; 0 a 1                                                                             | `0`, `1`             | Deslocamento e nível de transparência                                                                                                      |

Uma parte lê estes nomes integrados como valores sincronizados: `screen_width`, `screen_height`, `mouse_x`, `mouse_y`, `weight` (o que transporta), `weight_max`, `season` (texto), `day` e `hunger`. Um valor sincronizado com o mesmo nome nunca aparece, e as verificações `synced` e `data` de `show` não veem os integrados.

### Chaves de evento do cliente

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note_block.pling" }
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
| `sound`      | não                         | id de evento sonoro                                                                                                                                    | nenhum       | Som a tocar, na categoria UI, sem posição                            |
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
| `bus`        | não                         | `forge`                                                                                                                                                | `forge`      | Barramento da classe, só `client_event`. Só `forge` é aceite         |
| `subclasses` | não                         | booleano                                                                                                                                               | `false`      | Também corre para as classes que estendem `class`                    |
| `priority`   | não                         | `highest`, `high`, `normal`, `low`, `lowest`                                                                                                           | `low`        | Onde o ouvinte se posiciona no barramento, só para `client_event`    |

As chaves de `when` que o cliente não consegue ler recusam a entrada de evento do cliente: `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, e as chaves de pontuação e sorte. Um `when` com `script` também é recusado. `hud_draw` é uma parte de tipo `script` de um ficheiro de HUD, não um tipo aqui, e `screen_close` é recusado ao carregar. Scripts: [Eventos do cliente](09-control-1.md#eventos-do-cliente).

### Chaves de visualizador

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"], "anyCategory": false }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| Chave            | Obrigatório | Valor                                                                        | Predefinição | O que faz                                                                                                                                                                                                                                                                                                 |
| ---------------- | ----------- | ---------------------------------------------------------------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | não         | lista de textos                                                              | nenhum       | Mods, namespaces ou opções `config:` que têm de estar presentes                                                                                                                                                                                                                                           |
| `info`           | não         | lista de objetos com `items` e `text`                                        | nenhum       | Uma página de descrição no JEI para os itens listados; `text` é uma chave de idioma. `*` não é aceite em `items`                                                                                                                                                                                          |
| `hide_recipes`   | não         | seletor de receitas, mais `types` como ids de categorias JEI e `anyCategory` | nenhum       | Oculta as receitas de fabrico que o seletor escolhe, e cada categoria em `types`. `anyCategory`: `true` aplica `inputs` e `outputs` às receitas de todas as categorias JEI, julgando apenas as pilhas de itens; `names`, `regex`, `namespaces` e `groups` continuam a escolher apenas receitas de fabrico |
| `anyCategory`    | não         | `true` ou `false`, dentro de `hide_recipes`                                  | `false`      | Ver `hide_recipes`                                                                                                                                                                                                                                                                                        |
| `add_items`      | não         | lista de ids de itens, `{nbt}` permitido                                     | nenhum       | Pilhas de itens acrescentadas à lista de itens do JEI; uma que só difere por NBT precisa de `subtypes`                                                                                                                                                                                                    |
| `hide_items`     | não         | lista de nomes de blocos e itens, `#tag` ou `*` permitidos                   | nenhum       | Itens ocultos da lista de itens do JEI; `*` são todos os itens                                                                                                                                                                                                                                            |
| `withPlacedForm` | não         | `true` ou `false`                                                            | `false`      | `true` também esconde, para cada item em `hide_items`, o item em que ele é colocado                                                                                                                                                                                                                       |
| `hide_fluids`    | não         | lista de ids de fluidos                                                      | nenhum       | Fluidos escondidos da lista de ingredientes do JEI                                                                                                                                                                                                                                                        |
| `subtypes`       | não         | objeto, id de item para lista de chaves NBT                                  | nenhum       | Chaves NBT que fazem as pilhas de um item contar como entradas diferentes                                                                                                                                                                                                                                 |
| `catalysts`      | não         | lista de objetos com `category` e `items`                                    | nenhum       | Itens mostrados como catalisadores de uma categoria do JEI                                                                                                                                                                                                                                                |
| `groups`         | não         | lista de objetos                                                             | nenhum       | Não suportado no JEI: registado no log uma vez e não mostrado                                                                                                                                                                                                                                             |
| `drops`          | não         | `true` ou `false`                                                            | `false`      | `true` acrescenta uma página de informação do JEI a cada item que os ficheiros `mob_drops` ou `block_drops` dão, a indicar onde cai. O jogador de um servidor dedicado vê as páginas a partir dos pacotes do seu próprio cliente                                                                          |
| `categories`     | não         | lista de objetos de categoria                                                | nenhum       | Acrescenta categorias do JEI próprias, ver abaixo                                                                                                                                                                                                                                                         |

Uma categoria própria:

```json
{ "categories": [ { "id": "ritual", "title": "mypack.jei.ritual", "icon": "minecraft:torch", "rows": [ { "inputs": ["minecraft:iron_ingot", "minecraft:redstone"], "outputs": ["mypack:rune_blade"], "text": "mypack.jei.ritual.night" } ], "catalysts": ["minecraft:crafting_table"] } ] }
```

| Onde     | Chave       | Obrigatório | Valor                     | Por omissão | O que faz                                                                                                         |
| -------- | ----------- | ----------- | ------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------- |
| category | `id`        | sim         | texto                     | nenhum      | Dá nome à categoria, `resourcedatapackloader:viewer_<id>` no JEI; letras minúsculas, dígitos, `/`, `.`, `_` e `-` |
| category | `title`     | não         | chave de idioma ou texto  | o id        | O título da aba                                                                                                   |
| category | `icon`      | não         | id de item                | nenhum      | A imagem da aba                                                                                                   |
| category | `rows`      | sim         | lista de objetos de linha | nenhum      | Uma receita cada                                                                                                  |
| category | `catalysts` | não         | lista de ids de itens     | nenhum      | Itens mostrados como catalisador da categoria                                                                     |
| row      | `inputs`    | sim         | de 1 a 9 ids de itens     | nenhum      | O que entra                                                                                                       |
| row      | `outputs`   | sim         | de 1 a 9 ids de itens     | nenhum      | O que sai                                                                                                         |
| row      | `text`      | não         | chave de idioma ou texto  | nenhum      | Uma linha mostrada com a receita                                                                                  |

Uma categoria sem `id` ou sem uma linha utilizável é ignorada, e também uma linha sem `inputs` e `outputs` ou com mais de 9 de qualquer um; o log indica o motivo. O JEI também recebe uma categoria para cada tipo de conversão no mundo que um pacote tenha, `resourcedatapackloader:item_in_fluid`, `resourcedatapackloader:burn`, `resourcedatapackloader:explosion` e `resourcedatapackloader:piston`, sem ser preciso nenhum ficheiro de visualizador. Uma conversão com `when` ou script é marcada como Condicional.

## Lista de pastas

*referência*

Todas as pastas, com o seu caminho completo e uma ligação para a secção que as descreve, estão em [Onde ficam os ficheiros](01-getting-started.md#onde-ficam-os-ficheiros).

## Comandos

*referência*

### Os teus próprios comandos

*comandos*

`/rdpl` corre na tua própria máquina e não precisa de permissões, porque tudo o que toca é teu. Um reload volta a analisar a pasta que possuis e atualiza os teus próprios recursos; não chega a nenhum servidor, pelo que a cópia do servidor é recarregada com `/rdplserver reload`. Num jogo de um jogador, as duas são uma só máquina, pelo que `/rdpl reload` é também o que volta a aplicar as tuas [substituições de propriedades](03-blocks-and-items-2.md#substituições-de-propriedades) e a recolocar as tuas equipas.

| Comando                                                                                                    | Nível         | O que faz                                                                                                                                                                                                                                     |
| ---------------------------------------------------------------------------------------------------------- | ------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                               | nenhum        | Todos os pacotes carregados, a sua prioridade e o que contêm. Clica num pacote para procurar um ficheiro nele                                                                                                                                 |
| `/rdpl which <namespace:path>`                                                                             | nenhum        | Que pacote fornece um dado ficheiro, e que pacotes ele sobrepõe                                                                                                                                                                               |
| `/rdpl reload`                                                                                             | nenhum        | Volta a analisar a pasta e recarrega tudo, incluindo o recarregamento de recursos do próprio jogo                                                                                                                                             |
| `/rdpl reload <group>`                                                                                     | nenhum        | Recarrega apenas um tipo, `textures`, `models`, `languages`, `sounds` ou `shaders`                                                                                                                                                            |
| `/rdpl unused`                                                                                             | nenhum        | Ficheiros nos teus pacotes que nada pediu ainda, normalmente um erro de escrita num caminho                                                                                                                                                   |
| `/rdpl config unused`                                                                                      | nenhum        | Ficheiros de opções em `rdploader/config` que nenhum pacote instalado define já                                                                                                                                                               |
| `/rdpl config prune`                                                                                       | nenhum        | Apaga esses ficheiros                                                                                                                                                                                                                         |
| `/rdpl pixelmap <namespace:path>`                                                                          | nenhum        | O que um [mapa de píxeis](03-blocks-and-items-1.md#texturas-escritas-como-mapas-de-píxeis) deu, carácter a carácter                                                                                                                           |
| `/rdpl biome`, `biome list`, `biome list all`                                                              | nenhum        | Todos os biomas que podem gerar-se, e o seu id; `all` inclui aqueles que nada pode gerar                                                                                                                                                      |
| `/rdpl biome here`                                                                                         | nenhum        | O bioma em que estás: o seu nome, id e número                                                                                                                                                                                                 |
| `/rdpl dumpregistry`                                                                                       | o do servidor | Ligado. Escreve cada id de bloco e item, com estados de bloco e NBT predefinido, em `rdpl-registry.txt` na pasta do servidor                                                                                                                  |
| `/rdpl biome find <name>`                                                                                  | o do servidor | Reencaminhado. Passado palavra por palavra para `/rdplserver`, que decide, por isso vê a tabela abaixo                                                                                                                                        |
| `/rdpl team`                                                                                               | nenhum        | As equipas que um pacote pôs em campo, cada uma na sua própria cor, a que pertences e quem lidera cada uma                                                                                                                                    |
| `/rdpl team join [name]`                                                                                   | nenhum        | Entra numa equipa. Só são oferecidas as equipas que um pacote deixa abertas; uma equipa de mobs não é uma em que se possa entrar. Omite o nome para seres colocado na equipa com menos jogadores entre as que aceitam jogadores por `balance` |
| `/rdpl team leave`                                                                                         | nenhum        | Sai da equipa em que estás                                                                                                                                                                                                                    |
| `/rdpl team vote <player>`                                                                                 | nenhum        | Vota em quem lidera a tua equipa, onde o pacote escolhe o seu líder por votação. Um empate deixa ninguém a liderar                                                                                                                            |
| `/rdpl team claim`                                                                                         | nenhum        | Toma a liderança da tua equipa, onde o pacote permite que seja reclamada e ninguém na equipa a detém                                                                                                                                          |
| `/rdpl team members [side]`                                                                                | o do servidor | Ligado. Os jogadores de cada lado, ou do indicado                                                                                                                                                                                             |
| `/rdpl round end`                                                                                          | o do servidor | Ligado. Termina a ronda em curso pelo fim normal, disparando `round_end`. Para um operador                                                                                                                                                    |
| `/rdpl round scores`                                                                                       | o do servidor | Ligado. A pontuação de cada lado nesta ronda                                                                                                                                                                                                  |
| `/rdpl intro [player] [now]`                                                                               | o do servidor | Ligado. Repete a introdução na próxima entrada, ou com `now` de imediato. Outro jogador precisa de um operador                                                                                                                                |
| `/rdpl locate`, `goto`, `vein`, `gate`, `pregen`, `intro`, `team`, `round`, `dimensions`, `oregen`, `game` | o do servidor | Reencaminhado. Passado palavra por palavra para `/rdplserver`, que decide, por isso vê a tabela abaixo                                                                                                                                        |

**Que subcomandos do servidor estão ligados, e porque é que os restantes não estão.** `locate`, `goto`, `vein`, `gate`, `pregen`, `intro`, `team`, `round`, `dimensions`, `oregen` e `game` só podem significar o do servidor, uma vez que só o servidor conhece o mundo, os seus jogadores e as suas rondas, pelo que `/rdpl` os passa. Num jogo de um jogador, o preenchimento com Tab depois de um deles oferece o que `/rdplserver` ofereceria; num servidor, `goto` oferece os nomes de estruturas do vanilla. Os restantes, `reload`, `list`, `which`, `unused`, `config`, `pixelmap` e `biome`, mantêm o seu significado próprio, que diz respeito aos teus pacotes e ao teu cliente. A verificação de permissões do próprio servidor decide um comando ligado, pelo que um cliente não o pode enganar nem receber uma resposta inventada.

**Edição do dia a dia:** F3+T recarrega texturas, modelos e ficheiros de idioma, e `/reload` os dados do servidor. Usa `/rdpl reload` quando *acrescentas* ou *apagas* um ficheiro, uma vez que isso altera o que a pasta contém.

### Comandos do servidor

*comandos*

Num servidor dedicado, `/rdplserver` faz o mesmo para a cópia da pasta do próprio servidor. A coluna Nível é o nível de permissão de que quem envia precisa: `3` é um operador, `2` admite também blocos de comandos, `0` é qualquer jogador, e `4` está acima de operador e não chega a ninguém.

#### Pacotes e ficheiros

*comandos do servidor*

| Comando                                 | Nível | O que faz                                                                                                                                                                  |
| --------------------------------------- | ----- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver reload`                    | 3     | Volta a analisar a pasta do servidor e recarrega tudo, e depois volta a colocar as equipas e os objetivos                                                                  |
| `/rdplserver list`                      | 3     | Todos os pacotes que o servidor carregou, a sua prioridade e o que contêm                                                                                                  |
| `/rdplserver which <namespace:path>`    | 3     | Que pacote fornece um dado ficheiro, e que pacotes ele sobrepõe                                                                                                            |
| `/rdplserver unused`                    | 3     | Ficheiros nos pacotes do servidor que nada pediu                                                                                                                           |
| `/rdplserver config unused`             | 3     | Ficheiros de opções em `rdploader/config` que nenhum pacote instalado define já                                                                                            |
| `/rdplserver config prune`              | 3     | Apaga esses ficheiros                                                                                                                                                      |
| `/rdplserver dumpregistry`              | 3     | Escreve cada id de bloco e item, com estados de bloco e NBT predefinido, em `rdpl-registry.txt` na pasta do servidor e responde com o caminho e as contagens               |
| `/rdplserver dump generated`            | 3     | Escreve cada ficheiro que os [geradores](04-crafting-loot-and-trade.md#geradores) criaram em `rdpl_generated/` na pasta do servidor, e responde com a contagem e o caminho |
| `/rdplserver pixelmap <namespace:path>` | 3     | O que um mapa de píxeis deu                                                                                                                                                |

`/rdplserver reload` agora também recarrega os bloqueios de spawn, os bloqueios de receitas e as [regras de fabrico](04-crafting-loot-and-trade.md#regras-de-fabrico), e volta a correr os [geradores](04-crafting-loot-and-trade.md#geradores).

#### Mundo e geração

*comandos do servidor*

| Comando                                   | Nível | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ----------------------------------------- | ----- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver oregen`                      | 3     | Totais acumulados da geração de minérios que foi bloqueada, por mod e tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver generators`                  | 3     | Totais acumulados dos geradores de mundo que foram bloqueados, por mod e tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver biome list [all]`            | 3     | Todos os biomas que podem gerar-se no servidor, com o seu número, id e nome; `all` inclui aqueles que nada pode gerar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver biome`                       | 3     | O bioma em que estás e o que o pacote faz com ele: o seu id, número e nome, se `blockBiomes` está `true` e que modelo de mundo está ativo, e o solo, o bloco por baixo e a pedra em y 40                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver biome here [player]`         | 3     | O bioma em que tu, ou o jogador indicado, se encontram: o seu nome, id e número. A consola indica um jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver biome find <name>`           | 3     | O sítio mais próximo, num raio de 6400 blocos, onde um bioma que corresponda a esse id ou nome mostrado se gera: as suas coordenadas e a distância a partir de onde é executado. Avisa quando nenhum está tão perto, ou quando o nome não corresponde a nenhum bioma. `/rdpl biome find` reencaminha para ele                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver dimensions`                  | 3     | Todas as dimensões, incluindo as que os pacotes acrescentaram                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver vein <entry> [radius]`       | 3     | Onde uma entrada de worldgen de forma `vein` tem os seus filões semeados num raio desse número de chunks (1 a 64, predefinição 8) de onde é executado, do mais próximo para o mais distante, existam ou não já esses chunks. `/rdpl vein` reencaminha para ele                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3     | Sem `grow`, mostra a árvore em crescimento nessa base ou nesse rebento, ou em qualquer bloco que essa árvore colocou: a sua regra ou rebento, a forma escolhida com a sua rotação e espelho, o passo atual face ao total, altura e largura da forma final, fase, modo, progresso até ao próximo passo, idade, o último motivo por que não cresceu, quantos blocos possui e perdeu, e quantos troncos estão soltos do tronco (0 quando está firme). Uma árvore derrubada diz quantas folhas ainda tem de libertar. Diz `no tree at x y z` quando não há nenhuma. `grow n` (1 por predefinição, no máximo 64) dá n passos de uma vez, primeiro as fases do rebento, sem teste de probabilidade, luz ou condições; o espaço continua a ser verificado. Num rebento correspondente com `trees` e ainda sem árvore, o primeiro `grow` inicia-a |

#### Comandos das passagens

*comandos do servidor*

| Comando                                   | Nível | O que faz                                                         |
| ----------------------------------------- | ----- | ----------------------------------------------------------------- |
| `/rdplserver gate`, `gate list`           | 3     | Todas as passagens, a sua dimensão, o seu âmbito e se está aberta |
| `/rdplserver gate check <player>`         | 3     | Que passagens um jogador atravessou                               |
| `/rdplserver gate grant <player> <gate>`  | 3     | Abre uma passagem para um jogador                                 |
| `/rdplserver gate revoke <player> <gate>` | 3     | Fecha-a outra vez                                                 |

#### Comandos de dados sincronizados

*comandos do servidor*

`<target>` é `world`, ou um jogador: um nome, ou um seletor que escolhe um jogador. `<name>` é o nome do valor. Cada comando responde no chat, e um valor que as regras recusam diz isso aí e no registo.

| Comando                                               | Nível | O que faz                                                                                                                                                                                    |
| ----------------------------------------------------- | ----- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`        | 2     | Define um valor declarado, do tipo com que foi declarado. O texto pode ter espaços                                                                                                           |
| `/rdplserver data set <target> <name> <type> <value>` | 2     | Define um valor indicando o seu tipo, `text`, `number` ou `bool`. Um nome sem ficheiro precisa do tipo, e um com ficheiro precisa do seu próprio tipo. Um bool é `true`, `false`, `1` ou `0` |
| `/rdplserver data add <target> <name> <amount>`       | 2     | Soma um número a um valor numérico, a partir da sua predefinição ou de 0. Um valor que não é um número é recusado                                                                            |
| `/rdplserver data remove <target> <name>`             | 2     | Remove o valor, pelo que volta a aparecer a predefinição, ou nada                                                                                                                            |
| `/rdplserver data get <target> <name>`                | 2     | Diz o que uma leitura dá: para um jogador o seu valor, depois o do mundo, depois a predefinição; para o mundo o seu valor, depois a predefinição                                             |
| `/rdplserver data list [target]`                      | 2     | Lista os valores definidos para um alvo, o mundo se for omitido. As predefinições não são listadas                                                                                           |
| `/rdplserver data team <team> set <name> <value>`     | 2     | Define um valor declarado para uma equipa, do tipo com que foi declarado. Uma equipa que não existe é recusada                                                                               |

#### Comandos de rota

*comandos de servidor*

| Comando                                                       | Nível | O que faz                                                                                                                                          |
| ------------------------------------------------------------- | ----- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver portway list <player>`                           | 2     | As paragens da lista de um jogador                                                                                                                 |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`  | 2     | Adiciona a rota dessa posição à lista de um jogador. Sem a dimensão, vale a de quem envia                                                          |
| `/rdplserver portway forget <player> <x> <y> <z> [dimension]` | 2     | Remove uma paragem da lista de um jogador                                                                                                          |
| `/rdplserver portway forget <player> all`                     | 2     | Esvazia a lista de um jogador                                                                                                                      |
| `/rdplserver portway forget <player> network <name>`          | 2     | Remove as paragens de uma rede                                                                                                                     |
| `/rdplserver portway send <player> <x> <y> <z> [dimension]`   | 2     | Envia um jogador para a rota dessa posição, com o transporte, os sons, as partículas e o cartão de chegada, e sem a passagem, o custo nem a espera |
| `/rdplserver portway cooldown <player> <seconds>`             | 2     | Define quanto tempo um jogador tem de esperar antes da próxima viagem. `0` apaga-a                                                                 |

#### Comandos de pré-geração

*comandos do servidor*

| Comando                       | Nível | O que faz                                                                                                                           |
| ----------------------------- | ----- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>` | 3     | Cria todos os chunks num raio desse número de chunks de onde é executado. Ver [Pré-geração](07-generating-the-world.md#pré-geração) |
| `/rdplserver pregen status`   | 3     | Em que ponto vai uma execução                                                                                                       |
| `/rdplserver pregen stop`     | 3     | Termina-a                                                                                                                           |

#### Jogadores, equipas e rondas

*comandos do servidor*

| Comando                                                                                  | Nível | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ---------------------------------------------------------------------------------------- | ----- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver intro [player]`, `intro now`, `intro <player> now`                          | 0     | Faz a introdução do mundo voltar a passar na próxima entrada, ou, com `now`, passa-a já, do mesmo modo que a chamada de script `rdpl.playIntro()`. Sem jogador indicado, é para ti, e qualquer jogador a pode executar. Indicar outro jogador exige nível 3. `now` não faz nada para um jogador com cliente vanilla, para quem já está a ler a introdução, nem para quem não tem página. É recusada quando nenhum pacote tem introdução |
| `/rdplserver sneak [on\|off]`                                                            | 0     | Liga ou desliga o crescimento ao agachar para ti onde o ambiente tem `growth.sneak.toggle` (sem palavra nenhuma não muda nada); noutro sítio só diz que o efeito está desligado. Qualquer jogador o pode executar                                                                                                                                                                                                                       |
| `/rdplserver team`, `team join [name]`, `team leave`, `team vote <player>`, `team claim` | 0     | Os lados que um pacote colocou e as maneiras de entrar neles e sair deles, oferecido apenas enquanto um pacote coloca lados, ver [Equipas](08-game-modes.md#equipas)                                                                                                                                                                                                                                                                    |
| `/rdplserver round start`, `round reset`, `round vote yes`, `round vote no`              | 0     | Inicia uma ronda que o pacote mantém num lobby, repõe uma ronda em curso ou convoca uma votação para isso, e vota numa, conforme a pontuação do pacote permite, e só um jogador inicia uma; oferecido aos jogadores apenas enquanto um pacote conta pontos, ver [Pontuação](08-game-modes.md#pontuação)                                                                                                                                 |
| `/rdplserver card <rule> [players]`                                                      | 2     | Mostra uma [regra de carta](08-game-modes.md#cartas) aos jogadores indicados, ou a ti próprio, pelo id ou nome de ficheiro. `when`, `repeat` e `cooldown` são ignorados                                                                                                                                                                                                                                                                 |
| `/rdplserver card <rule> [players] key=value...`                                         | 2     | Como o comando acima, e cada `key=value` substitui `{key}` no título e nas linhas da carta. As palavras depois de um par sem `=` pertencem ao seu valor                                                                                                                                                                                                                                                                                 |
| `/rdplserver talk <number>`                                                              | 0     | Escolhe uma resposta pelo número no diálogo aberto. As respostas clicáveis de um cliente vanilla executam-no. [Diálogos](08-game-modes.md#diálogos)                                                                                                                                                                                                                                                                                     |
| `/rdplserver talk open <players> <dialog> <npc>`                                         | 2     | Abre um diálogo aos jogadores indicados, com a entidade indicada como interlocutor, pelo id do diálogo ou pelo nome do ficheiro. O interlocutor tem de estar no mesmo mundo e a um máximo de 8 blocos. [Diálogos](08-game-modes.md#diálogos)                                                                                                                                                                                            |
| `/rdplserver raid <raid> [player or x y z]`                                              | 3     | Inicia a [invasão](08-game-modes.md#invasões) indicada num jogador, numa posição ou, sem nenhum dos dois, em si, sem aldeia. É recusado enquanto houver outra invasão em curso dentro de `reach`                                                                                                                                                                                                                                        |
| `/rdplserver raid <raid> base [player]`                                                  | 3     | Inicia a invasão indicada na base de um jogador ou, sem nenhum, na sua, como descreve [Invasões a bases e jogadores](08-game-modes.md#invasões-a-bases-e-jogadores). É recusado quando nenhuma base qualifica ou já há uma invasão em curso na base desse jogador                                                                                                                                                                       |
| `/rdplserver raid <invasão> player <jogador>`                                            | 3     | Inicia a invasão indicada nesse jogador, onde quer que esteja. É recusado enquanto houver uma invasão em curso nesse jogador                                                                                                                                                                                                                                                                                                            |
| `/rdplserver season <dimension> [name]`                                                  | 2     | Mostra a [estação](06-the-world-1.md#estações) atual da dimensão, com o seu dia e o seu lugar no ano. Com um nome, move o relógio da dimensão para o primeiro dia dessa estação: uma dimensão em `ownDay` muda só a sua própria contagem de dias, uma em `worldTime` move a contagem de dias do overworld e, com ela, cada dimensão nesse relógio, e uma em `totalTime` recusa, porque esse relógio não se pode mover                   |
| `/rdplserver team members [side]`                                                        | 0     | Os jogadores de cada lado, ou do indicado, na cor do lado. Um lado sem ninguém diz isso                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver round scores`                                                               | 0     | A pontuação de cada lado nesta ronda, uma linha por lado na sua cor, com cada objetivo de pontuação da ronda                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver locks [player]`                                                             | 3     | Mostra que grupos de [bloqueio de item](04-crafting-loot-and-trade.md#bloqueios-de-itens) estão abertos para o jogador e quantas receitas os [bloqueios de receita](04-crafting-loot-and-trade.md#bloqueios-de-receitas) lhe tapam (as primeiras dez pelo nome). Diz isso quando não há bloqueios definidos                                                                                                                             |
| `/rdplserver weight [player]`                                                            | 3     | Mostra o peso carregado do jogador, o limite, o escalão e a velocidade de movimento, ou diz que os pesos dos itens estão desligados                                                                                                                                                                                                                                                                                                     |
| `/rdplserver weight held`                                                                | 3     | Mostra o peso do item na mão principal: de cada um, do monte inteiro, e do item sozinho quando é um recipiente que conta o seu conteúdo                                                                                                                                                                                                                                                                                                 |
| `/rdplserver scriptdata list world`                                                      | 3     | Lista as chaves dos [dados de script](09-control-1.md#scripts) do mundo. Diz isso quando estão vazios                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver scriptdata list player <player>`                                            | 3     | Lista as chaves dos dados de script desse jogador online                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver scriptdata list team <team>`                                                | 3     | Lista as chaves dos dados de script dessa equipa. A equipa tem de ser uma que um pacote defina                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`               | 3     | Mostra o valor de uma chave: texto, um número, ou true ou false. Recusado quando a chave não está definida                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>`            | 3     | Remove uma chave. Recusado quando a chave não está definida                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`                   | 3     | Remove cada chave desse âmbito                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver diet <player> [get]`                                                        | 3     | Mostra quantos alimentos diferentes o jogador tem na memória de dieta e quantos alimentos já comeu. Recusado quando nenhum pacote define uma [dieta](04-crafting-loot-and-trade.md#variedade-alimentar)                                                                                                                                                                                                                                 |
| `/rdplserver diet <player> reset`                                                        | 3     | Limpa os alimentos comidos pelo jogador e repõe-nos no estado inicial, depois mostra as novas contagens                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver hearts <player> [get]`                                                      | 3     | Mostra os corações atuais do jogador e a vida máxima                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver hearts <player> reset`                                                      | 3     | Repõe os contadores de corações do jogador nos corações iniciais, como faz uma reposição de ronda: os contadores de perdas ficam, o resto é limpo. Depois mostra os novos corações                                                                                                                                                                                                                                                      |
| `/rdplserver exposure <player> [get]`                                                    | 3     | Mostra cada [exposição](05-creatures-and-hazards.md#exposições) com o nível atual do jogador e o seu nível mais alto. Recusado quando nenhum pacote define uma exposição                                                                                                                                                                                                                                                                |
| `/rdplserver exposure <player> reset`                                                    | 3     | Limpa todos os níveis de exposição e temporizadores de dano do jogador. Um jogador que ainda esteja na fonte recebe o nível de volta na análise seguinte                                                                                                                                                                                                                                                                                |
| `/rdplserver schedule list`                                                              | 3     | Lista cada [agendamento](05-creatures-and-hazards.md#agendamentos) com o seu id, a função que executa e quando corre a seguir: em quantos ticks, depois diariamente para um agendamento `at`, ou nunca mais para um agendamento de uma só vez que já correu. O id é o `id` do ficheiro, ou o nome do ficheiro quando não tem nenhum                                                                                                     |
| `/rdplserver schedule run <id>`                                                          | 3     | Executa a função desse agendamento agora, como o servidor, sejam quais forem as suas condições, e deixa o temporizador como estava                                                                                                                                                                                                                                                                                                      |
| `/rdplserver portal list <player>`                                                       | 2     | O portal que o jogador recorda para cada dimensão, e os portais de cada dimensão carregada que o jogador acendeu                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2     | Faz o jogador esquecer o portal recordado dessa dimensão, ou de todas as dimensões sem argumento ou com `all`, para que a próxima travessia encontre ou construa um de raiz. O jogador tem de estar online                                                                                                                                                                                                                              |
| `/rdplserver portway global list`                                                        | 2     | As paragens que todos os jogadores conhecem, os portways com `global` definido                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`                              | 2     | Remove uma paragem da lista global partilhada; `all` e `network <name>` funcionam no lugar da posição                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver portway team <name> list`                                                   | 2     | As paragens que uma equipa partilha                                                                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver environment [<dimensão> <nome>]`                                            | 2     | Muda uma dimensão para um dos seus [ambientes](06-the-world-1.md#ambientes), ou devolve-lhe o seu próprio aspeto com `default`. Sozinho, lista cada dimensão que tem ambientes e o que cada uma está a usar                                                                                                                                                                                                                             |
| `/rdplserver reset`                                                                      | 3     | Repõe o mapa como o fim de uma ronda o deixa: todos ficam retidos, as entidades são varridas, as pontuações são apagadas, `resetRuns` é executado, os jogadores são levados para `resetSendsTo` e libertados, e abre-se uma ronda com a contagem inicial, como as definições de reposição em [Pré-geração](07-generating-the-world.md#pré-geração) descrevem. Não é reencaminhado a partir de `/rdpl`                                   |
| `/rdplserver ownership sweep [dimension]`                                                | 3     | Carrega cada chunk guardado, um por tick, para que a libertação ou remoção dos blocos dos lados extintos chegue também a chunks que ninguém visita. Sem dimensão, percorre todas as dimensões e depois recontabiliza quantos blocos tem cada dono, esquecendo os donos extintos que não tenham nenhum; com uma dimensão, percorre apenas essa e não recontabiliza nada. Um reinício retoma de onde parou                                |
| `/rdplserver ownership status`                                                           | 3     | Até onde chegou a varredura                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver ownership cancel`                                                           | 3     | Interrompe a varredura                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver claim`                                                                      | 0     | Reclama o chunk onde estás, para a tua equipa ou para ti, conforme indicar `claimWho`. Precisa de `command` em `methods`; o nível é `commandLevel`                                                                                                                                                                                                                                                                                      |
| `/rdplserver claim <radius>`                                                             | 0     | Reclama todos os chunks livres num quadrado de tantos chunks à tua volta, até `commandRadius`. Os chunks ocupados são saltados e contados na resposta, e o comando inteiro é recusado se o quadrado ultrapassar o limite                                                                                                                                                                                                                |
| `/rdplserver claim for <team or player>`                                                 | 2     | Reclama o chunk onde estás para outra equipa ou outro jogador, saltando o limite, `mustTouch`, `minDistance` e `spawnRadius`. Precisa de `opLevel` além do nível do comando                                                                                                                                                                                                                                                             |
| `/rdplserver unclaim`                                                                    | 0     | Liberta o chunk onde estás, se for teu. Os operadores podem libertar desta forma o chunk de outro dono                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver unclaim <radius>`                                                           | 0     | Liberta os teus chunks num quadrado de tantos chunks à tua volta                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver unclaim all`                                                                | 0     | Liberta todos os chunks que a tua equipa, ou tu, detém                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver claims`                                                                     | 0     | Lista os teus reclamos por dimensão e chunk, agrupados em sequências, com a contagem e o limite                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver claims <team or player>`                                                    | 2     | Lista os reclamos de outro dono. Precisa de `opLevel`                                                                                                                                                                                                                                                                                                                                                                                   |

#### Ir a sítios

*comandos do servidor*

| Comando                             | Nível                | O que faz                                                                                                                                                                                                                                                                                                                                            |
| ----------------------------------- | -------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver locate <name>`         | 3                    | A estrutura mais próxima que um pacote colocou com esse nome `locateAs`                                                                                                                                                                                                                                                                              |
| `/rdplserver goto <structure>`      | `gotoLevel`, `3`     | Leva-te à mais próxima onde ninguém foi ainda, procurando sem gerar o terreno pelo caminho. Um sítio que um pacote registou com `locateAs` é o mais próximo colocado, visitado ou não. `temple` significa todas as características dispersas: templos do deserto e da selva, cabanas de bruxa e iglus. Recusado enquanto o terreno está a ser criado |
| `/rdplserver goto <structure> next` | `gotoNextLevel`, `3` | Leva-te à seguinte mais próxima a que ainda não foste levado nesta sessão, tenha sido visitada antes ou não. Uma a menos de oito chunks de ti é saltada; para um sítio de um pacote, é a mais próxima a mais de 128 blocos                                                                                                                           |
| `/rdplserver goto <structure> back` | `gotoBackLevel`, `3` | Leva-te à anterior, recuando pelos sítios para onde foste enviado nesta sessão                                                                                                                                                                                                                                                                       |
| `/rdplserver goto <biome>`          | `gotoLevel`, `3`     | Leva-te ao sítio mais próximo nesse bioma, indicado pelo seu id como `minecraft:river`, aterrando à superfície; `next` e `back` funcionam como para uma estrutura. Uma função ou bloco de comandos pode executar qualquer `goto` no nível 2                                                                                                          |

#### Jogos

*comandos do servidor*

| Comando                                                    | Nível           | O que faz                                                                                                                                                                      |
| ---------------------------------------------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver game coin`                                    | 0               | Lança uma moeda ao ar. Cara conta como 1, coroa como 0                                                                                                                         |
| `/rdplserver game die <sides>`                             | 0               | Lança um dado de 2 a 1000 faces                                                                                                                                                |
| `/rdplserver game die <name>`                              | 0               | Lança um [dado de pacote](08-game-modes.md#dados-e-baralhos) pelos seus pesos                                                                                                  |
| `/rdplserver game dice <roll>`                             | 0               | Lança até 100 dados e soma-os, como `2d6`, `d20` ou `3d8-2`. Cada dado é mostrado                                                                                              |
| `/rdplserver game advantage [roll]`, `disadvantage [roll]` | 0               | Lança duas vezes e fica com o total mais alto, ou o mais baixo. O lançamento é `1d20` quando omitido                                                                           |
| `/rdplserver game pick player`                             | 0               | Escolhe um jogador online ao acaso                                                                                                                                             |
| `/rdplserver game pick team [team]`                        | 0               | Escolhe uma equipa do scoreboard ao acaso, ou um membro online da equipa indicada                                                                                              |
| `/rdplserver game deck draw <name>`                        | 0               | Tira uma carta do que resta de um baralho de pacote                                                                                                                            |
| `/rdplserver game deck left <name>`                        | 0               | Quantas cartas restam no baralho                                                                                                                                               |
| `/rdplserver game deck shuffle <name>`                     | 2               | Volta a pôr todas as cartas                                                                                                                                                    |
| `/rdplserver game teamroll [roll]`                         | 0               | Todos os do lado de quem envia lançam e ganha o mais alto, com desempate por sorteio. Sem equipas, quem envia lança sozinho                                                    |
| `/rdplserver game tiebreak [objective]`                    | 2               | Sorteia um dos lados empatados no topo de um objetivo: o indicado, senão o primeiro objetivo de pontuação com `tiebreak`, senão o primeiro                                     |
| `/rdplserver game board list`                              | 0               | Todos os tabuleiros do mundo, com o seu jogo, posição e estado                                                                                                                 |
| `/rdplserver game board start <game> <board> [x y z]`      | 2               | Monta um tabuleiro onde quem envia está, ou na posição indicada, e coloca as suas peças                                                                                        |
| `/rdplserver game board end <board>`                       | 2               | Remove um tabuleiro e as suas peças                                                                                                                                            |
| `/rdplserver game board show <board>`                      | 0               | A posição em letras, fila a fila, com quem tem cada lado, o seu tempo e de quem é a vez                                                                                        |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0               | Move uma peça por nomes de casas, como `e2 e4`, com a peça em que uma promoção se transforma                                                                                   |
| `/rdplserver game board resign <board>`                    | 0               | Desiste do jogo                                                                                                                                                                |
| `/rdplserver game board draw <board>`                      | 0               | Oferece empate, ou aceita a oferta do outro lado                                                                                                                               |
| `/rdplserver game board takeback <board>`                  | 0               | Pede para desfazer a última jogada, ou concorda com o pedido do outro lado                                                                                                     |
| `/rdplserver game board ai <board> <side> <level>`         | 2               | Faz o computador jogar um lado a um nível de 1 a 4, ou 0 para o devolver                                                                                                       |
| `/rdplserver game last [count]`                            | 0               | Os lançamentos mais recentes, os mais novos primeiro: 10, ou a contagem indicada até 50                                                                                        |
| `/rdplserver game <roll> store <objective>`                | o do lançamento | Grava o número do lançamento na pontuação de quem envia nesse objetivo                                                                                                         |
| `/rdplserver game <roll> audience <who>`                   | o do lançamento | Substitui o público predefinido do pacote para esse lançamento, como descrito abaixo da tabela                                                                                 |
| `/rdplserver ender <player> list`                          | 3               | Lista os espaços do [armazenamento ender](03-blocks-and-items-1.md#contentores) do jogador, online ou não                                                                      |
| `/rdplserver ender <player> give`                          | 3               | Move a pilha de itens na tua mão principal para o armazenamento ender do jogador, juntando primeiro às pilhas iguais, e diz isso quando não há espaço                          |
| `/rdplserver ender <player> take <slot>`                   | 3               | Move a pilha desse espaço (contando a partir de 1) para o teu inventário; o que não couber fica no espaço                                                                      |
| `/rdplserver ender <player> clear [slot]`                  | 3               | Esvazia esse espaço, ou todo o armazenamento ender se não se indicar um espaço                                                                                                 |
| `/rdplserver game pass`                                    | 0               | Termina antecipadamente a vez do lado de quem envia onde um ficheiro de pontuação alterna vezes. A partir de um bloco de comandos ou da consola, termina a vez de quem a tiver |

Qualquer lançamento pode terminar com `store <objective>`, que grava o seu número na pontuação de quem envia nesse objetivo, e `audience <who>`, que substitui a predefinição do pacote: `self`, `team` (o lado de quem envia, ou só quem envia sem equipas), `all`, `radius <blocks>` (jogadores no mesmo mundo dentro dessa distância) ou `silent`, que apenas grava. `/rdpl game` é reencaminhado para ele.

### Quem pode usar goto

*comandos*

**Abrir `goto`.** Cada parte de `/rdplserver` precisa de um operador, nível 3, exceto `intro`, `team` e `round`, que qualquer jogador pode executar, como na 1.12.2, e `game`, cujas partes têm [níveis próprios](#quem-pode-usar-game). As três formas de `goto` são a única coisa que um pacote decide: cada uma tem um nível de permissão próprio que um pacote pode baixar, separadamente das outras duas e do resto do comando. Um pacote que queira `reset` ao alcance dos jogadores põe-no num bloco de comandos ou numa função, que corre no nível 3.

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

O valor é o nível de permissão de que quem envia precisa. `3` (operador) é a predefinição. `2` admite também blocos de comandos, de modo que um pacote pode pôr um salto num botão ou numa placa de pressão sem expor o resto de `/rdplserver`. `0` abre-o a qualquer jogador. As três definições são independentes: por exemplo, `next` aberto a blocos de comandos para uma visita guiada a aldeias enquanto `back` fica só para operadores. Um valor abaixo de 0 conta como 0 e um acima de 4 como 4, e a um operador é sempre oferecido o próprio `goto`, digam as definições o que disserem.

`gotoPlaceLevels` substitui as três definições para sítios individuais, como entradas `name=level`, como no exemplo acima. O nome é o que escreverias depois de `goto`: um do vanilla como `village` ou `mansion`, ou um nome registado com `locateAs` numa entrada `imprint`. A correspondência ignora maiúsculas e minúsculas. Um nível `4` está acima de operador e fecha esse sítio a todos, a maneira de esconder um sítio enquanto o resto de `goto` está aberto. As rotas não são sítios para `goto`: a viagem entre rotas segue as chaves próprias da rota, e `gotoPlaceLevels` não se aplica a ela.

Uma entrada define um nível para as três formas desse sítio. Um sítio não listado recorre às três definições acima, e um nome não registado nunca coincide. O preenchimento com Tab segue as mesmas regras, pelo que depois de `goto` se oferecem a quem envia apenas os sítios para onde pode de facto ser levado.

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

O nome do ficheiro é à tua escolha e vários ficheiros acumulam-se. Cada ficheiro acrescenta um comando de barra que qualquer pessoa autorizada por `permission` pode escrever, com argumentos tipados, e executa uma função quando é usado. A função corre como o jogador que escreveu o comando, com nível de permissão 2 para os comandos dentro dela e sem saída no chat, ou como o servidor quando o comando vem da consola ou de um bloco de comando. Os comandos são acrescentados quando o servidor regista os seus comandos.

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

| Chave             | Obrigatório                          | Valor                            | Predefinição       | O que faz                                                                                                                                                                           |
| ----------------- | ------------------------------------ | -------------------------------- | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`            | não                                  | texto                            | o nome do ficheiro | A palavra escrita depois da barra: letras minúsculas, algarismos e underscores. Qualquer outra coisa é registada e o ficheiro ignorado. Também o é um nome que outro comando já usa |
| `runs`            | um de `runs`, `script`, `scriptFile` | id de função                     | nenhum             | A função a executar. Um ficheiro sem nenhuma das três é ignorado e o registo diz isso. Uma função que nenhum pacote fornece é registada sempre que o comando é usado                |
| `permission`      | não                                  | inteiro de `0` a `4`             | `2`                | O nível de permissão necessário. `0` deixa usar a todos os jogadores, `2` admite também blocos de comandos, `3` é um operador. Um número fora de `0` a `4` é registado e usa-se `2` |
| `args`            | não                                  | lista de objetos                 | nenhum             | Os argumentos, pela ordem em que são escritos. Ver abaixo                                                                                                                           |
| `requires`        | não                                  | lista de ids de mods             | nenhum             | O ficheiro é saltado a menos que todos estejam carregados. As entradas `config:` e `file:` funcionam como em todo o lado                                                            |
| `script`          | um de `runs`, `script`, `scriptFile` | texto                            | nenhum             | JavaScript inline a executar em vez de uma função                                                                                                                                   |
| `scriptFile`      | um de `runs`, `script`, `scriptFile` | caminho                          | nenhum             | Um caminho dentro de `scripts/` no mesmo namespace, a terminar em `.js`                                                                                                             |
| `side`            | não                                  | `server` ou `client`             | `server`           | `client` faz um comando que corre no próprio jogo do jogador, ver abaixo                                                                                                            |
| `show`, `hide`    | não                                  | lista de ids de ficheiros de HUD | nenhum             | Só `side` `client`: elementos de HUD a mostrar ou esconder                                                                                                                          |
| `sound`           | não                                  | id de evento de som              | nenhum             | Só `side` `client`: som a tocar                                                                                                                                                     |
| `volume`, `pitch` | não                                  | número                           | `1.0`              | Só `side` `client`: como o som toca                                                                                                                                                 |

Um ficheiro de comando precisa de exatamente um de `runs`, `script` e `scriptFile`, exceto um comando do cliente com `show`, `hide` ou `sound`, que não precisa de nenhum. Um ficheiro sem nenhum deles é ignorado, e também o é um com mais de um, e o registo diz isso. Um comando de script recebe cada argumento como uma variável com o mesmo nome: um número inteiro para `int`, um número decimal para `number`, texto para os restantes, e nada quando o argumento foi deixado de fora ou não é um número. Nenhum argumento pode chamar-se `rdpl` ou `sender`, porque o script recebe esses dois também. `sender.reply(text)` responde a quem usou o comando, `sender.getName()` é o nome dele, `sender.isPlayer()` diz se é um jogador e `sender.player()` é esse jogador, ou nada. Um script que falha, não compila ou passa do limite faz o comando responder `The command /<name> failed; the server log names the script`, e o script não é desligado.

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

Os argumentos são argumentos de comando reais, por isso o jogador os vê enquanto escreve, e um valor que não encaixa é recusado antes de a função correr. Escrever poucos argumentos, ou demasiados quando o último não é `text`, mostra a linha de uso, como `/giveruby [who] [count] [note]`, com os argumentos obrigatórios entre parênteses angulares e os opcionais entre parênteses retos. Um valor `string` ou `text` que começa por `@` ou tem algum dos caracteres `{ } " \` ou uma quebra de linha é recusado com a linha de uso, para que um jogador não consiga meter um seletor ou texto de comando extra na função. Um `number` é passado escrito em algarismos simples. Antes de a função correr, cada `$(name)` nela é substituído pelo valor do argumento, linha a linha, e uma linha que começa por `$` perde esse `$`. Um `$(name)` para o qual o comando não tem argumento fica como está escrito, e o log indica-o quando os comandos são carregados. Uma função que deixa de ser interpretada depois de entrarem os valores é registada no log e nada corre.

Um comando de cliente corre no jogo do próprio jogador, por isso qualquer pessoa o pode usar e `permission` não o limita. Não pode usar `runs`. Um que partilhe o nome de um comando de servidor deixa de aparecer no preenchimento com Tab depois de um recarregamento, até o servidor voltar a enviar os seus comandos.

```json
{ "name": "bars", "side": "client", "hide": ["mypack:mana"], "sound": "minecraft:block.note_block.pling" }
```

Com um script, o script corre primeiro, no objeto de script `rdpl` do cliente, com `player` e os argumentos, por isso pode usar `rdpl.chat(text)`, `rdpl.stage(tag)`, `rdpl.season()` e `rdpl.weight()`. Um resultado `"cancel"` salta o `show`, o `hide` e o `sound` do ficheiro. Um comando de servidor que use algum de `show`, `hide`, `sound`, `volume` ou `pitch` é registado e ignorado. Com `vanillaClients` não há comandos do cliente.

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

| Chave     | Obrigatório | Valor                    | Predefinição                             | O que faz                                                                                                                                                                                                                        |
| --------- | ----------- | ------------------------ | ---------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `guard`   | sim         | nome do comando          |                                          | O comando a parar, escrito sem a barra, como `home` ou `tp`. Um alias do comando também conta. Um ficheiro sem nome é ignorado. `rdpl` e `rdplserver` não podem ser protegidos, e o ficheiro é ignorado com uma linha no registo |
| `when`    | não         | objeto                   | sempre                                   | A guarda para o comando só enquanto estas condições se verificam. As mesmas chaves que [Quando](08-game-modes.md#quando) numa carta                                                                                              |
| `unless`  | não         | objeto                   | nenhum                                   | A guarda deixa o comando passar enquanto estas condições se verificam, e para-o caso contrário. As mesmas chaves que `when`                                                                                                      |
| `message` | não         | chave de idioma ou texto | texto de comando desconhecido do vanilla | Mostrada a vermelho ao jogador que é parado. Texto sem espaços que tem um ponto é lido como chave de idioma, qualquer outra coisa é mostrada tal como está                                                                       |

Um comando é parado quando `when` se verifica, ou não é dado, e `unless` não se verifica, ou não é dado. Um ficheiro sem nenhuma das duas chaves para o comando para todos, e o registo avisa disso. Um `when` ou `unless` vazio é registado e ignorado. As guardas aplicam-se só a jogadores: a consola e os blocos de comandos nunca são parados, e o registo regista cada paragem com o ficheiro, o comando e o jogador. A primeira guarda que para um comando é a única que fala. Em `unless`, indica a condição que o jogador tem de cumprir para usar o comando; em `when`, a condição sob a qual ele fica fechado.

## Bom saber

*referência*

- O KubeJS e o CraftTweaker correm depois do RDPL, pelo que as suas alterações continuam a prevalecer.
- As receitas, tabelas de saque, progressos e funções são aqui os ficheiros de dados do próprio jogo, pelo que `/reload` apanha uma edição e `/rdpl reload` um ficheiro novo.
- Quando dois pacotes usam o mesmo nome para algo, vence o último pacote, e o registo diz `<kind> '<name>' from <later> replaces the one from <earlier>, the last pack wins`.
- Uma entrada de script `mod_event` ou `hook` que cancela interrompe as entradas seguintes, como faz qualquer outro evento de script. `stopOnCancel` na categoria `scripts` da config: `false` corre-as todas e cancela quando alguma delas cancelou.
- Uma estrutura que já foi gerada permanece carregada até saíres do mundo.
- A capitalização dos nomes de ficheiro importa. Se a capitalização do teu ficheiro não coincide com o que o jogo pediu, o RDPL carrega-o na mesma mas avisa-te, porque no Linux não seria encontrado de todo.
- Coloca um `pack.png` em `rdploader` para dar um ícone ao pacote. Sem ele, é mostrado o ícone do RDPL.
- A pasta pode ser movida ou renomeada com a opção `rootDirectory` em `config/resourcedatapackloader-common.toml`. Um caminho absoluto também funciona, e precisa de um reinício.
- Um modelo que indique um modelo vanilla terminado herda também as texturas do vanilla. Modelos-pai como `cube_all` e `cross` tiram as suas texturas do modelo que os indica e estão bem.
- A telemetria do jogo está desligada enquanto `privacy` na categoria `tweaks` estiver em `true`, o que acontece por predefinição: nenhum evento de telemetria é enviado nem registado. Com `privacy` em `false`, o jogo envia telemetria como faz normalmente.
- O toast de aviso de chat seguro fica escondido por predefinição através de `hiddenToasts`, por isso entrar num servidor que não impõe chat seguro não mostra nada. O seu id, `unsecure_server_warning`, aparece antes de chegar a lista de um servidor, por isso a `hiddenToasts` de cada jogador decide esse aviso.
- Uma opção de pacote alterada é lembrada pelo mundo que ela altera; quando a alteração deixa conteúdo que o mundo contém por registar, é feita uma cópia de segurança do mundo para a pasta `backups` do jogo antes de ser aberto outra vez, e permanece fechado se essa cópia falhar.

## Quando algo não funciona

*referência*

**Verifica primeiro `logs/rdpl.log`.** Tudo o que o RDPL faz vai para aí, e não para o log principal. Progressos, tabelas de saque, receitas, funções, estruturas e cada elemento de conteúdo são registados com o pacote de onde vieram, e qualquer coisa malformada é registada com o motivo.

**Os erros são comunicados aos operadores.** Quando um pacote causa um erro ao carregar ou ao correr (um ficheiro que não se consegue interpretar, um script que falha, uma receita ou tabela de saque mal formada), cada operador ligado (nível de permissão 2 ou superior) recebe uma linha no chat: "%s teve erros, consulte o rdpl.log para mais informações". Um operador que esteja desligado recebe-a da próxima vez que entrar. Cada pacote é comunicado uma vez por recarregamento, e a mesma linha vai para `logs/latest.log` pouco depois de o servidor arrancar. A linha indica qual o pacote a verificar; o `rdpl.log` diz o que está errado.

**As texturas e outros recursos são diferentes.** São pedidos com demasiada frequência para serem registados um a um, pelo que `/rdpl unused` lista os ficheiros dos teus pacotes que nada pediu. Executa-o depois de o jogo terminar de carregar. Um ficheiro com o caminho certo é sempre pedido, pelo que o que aparecer listado é normalmente um erro de escrita, mas tem em conta que alguns ficheiros só carregam quando são necessários, como os idiomas diferentes daquele em que jogas.

**Um zip sem uma pasta `assets` ou `data` lá dentro é ignorado,** e o mesmo acontece a qualquer pasta em `rdploader`, e o registo di-lo. Um zip cujo nível superior é uma só pasta a envolvê-las é ignorado da mesma maneira.

**`/rdpl which minecraft:textures/block/stone.png`** diz-te exatamente que pacote está a servir um ficheiro e o que está a sobrepor.

**Um pacote escrito para a 1.12.2 é lido através da adaptação para esta versão.** Ver [Pacotes escritos para 1.12.2](02-how-packs-work.md#pacotes-escritos-para-1122); o registo indica todos os ficheiros que moveu, deixou de fora ou não conseguiu transportar.

## Extra: ajustes do vanilla

*referência*

Pequenas alterações ao comportamento do vanilla, cada uma ativada na categoria de config `tweaks`.

| Opção                  | Predefinição | O que faz                                                                                                                                                                                                                         |
| ---------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `promptLeafDecay`      | `true`       | `true`: as folhas que perdem a sua árvore desaparecem em menos de um segundo em vez de esperarem por ticks aleatórios. `false`: esperam por ticks aleatórios, como no vanilla                                                     |
| `lenientPaths`         | `true`       | `true`: os caminhos podem ser feitos por baixo de um bloco e ficam lá quando se coloca um por cima. `false`: um caminho com um bloco colocado por cima volta a terra, como no vanilla                                             |
| `unbreakableSpawners`  | `false`      | `true`: os geradores de criaturas não podem ser minerados nem explodidos. O modo criativo continua a removê-los. Precisa de um reinício. `false`: os geradores de criaturas podem ser minerados e explodidos, como no vanilla     |
| `experimentalWarning`  | `false`      | `true`: mostra o aviso de definições experimentais do jogo quando um mundo é criado ou aberto. `false`: o aviso é respondido como se tivesses clicado em continuar                                                                |
| `privacy`              | `true`       | `true`: desliga a telemetria do jogo; ver [Bom saber](#bom-saber). `false`: a telemetria fica por conta do jogo                                                                                                                   |
| `hideRecipeBookButton` | `false`      | `true`: remove o botão do livro de receitas dos ecrãs de inventário e de bancada de trabalho e mantém aí o painel do livro fechado. `false`: o botão e o painel funcionam como de costume                                         |
| `darkSplash`           | `true`       | `true`: ecrã de carregamento escuro com o logótipo do carregador de pacotes; a opção Logótipo Monocromático do jogo passa a `true` no próximo arranque. `false`: o ecrã de carregamento é desenhado como o próprio jogo o desenha |

Mais quatro ficam na categoria `content` em vez de `tweaks`:

| Opção                        | Predefinição | O que faz                                                                                                                                                     |
| ---------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cactusMaxHeight`            | `3`          | Altura que o cacto vanilla atinge                                                                                                                             |
| `caneMaxHeight`              | `3`          | Altura que a cana-de-açúcar vanilla atinge                                                                                                                    |
| `fluidRules`                 | `true`       | `true`: lê `fluid_rules/*.json`, que ligam reações à água e à lava vanilla. `false`: esses ficheiros não são lidos, e a água e a lava vanilla não têm reações |
| `fluidReactionsPerChunk`     | `16`         | Pontos de reação que um chunk pode gastar por tick. Uma alteração de bloco custa 1, uma função 4 e uma explosão 16                                            |
| `fluidReactionsPerDimension` | `256`        | Pontos de reação que uma dimensão pode gastar por tick, somando todos os seus chunks                                                                          |
| `fluidWatched`               | `4096`       | Máximo de contactos de fluido em vigilância por dimensão, para reações retidas pelo orçamento ou marcadas para verificar de novo num intervalo                |
| `shovelPaths`                | `true`       | `true`: uma pá transforma os blocos marcados com `behavesAs` path num caminho, e agachar-se reverte-o. `false`: uma pá não faz caminhos a partir deles        |
| `hoeTilling`                 | `true`       | `true`: uma enxada lavra os blocos marcados com `behavesAs` till. `false`: uma enxada não os lavra                                                            |

**Nada disto chega a um pacote.** Estas opções só alteram o cacto, a cana, as folhas e os caminhos do próprio Minecraft. Um bloco que o teu pacote defina com `"type": "cane"` traz a sua própria secção `growth` e cresce até à altura que lhe deres, o que mais estiver instalado.

### Spawners inquebráveis

*extra: ajustes do vanilla*

`unbreakableSpawners` dá ao bloco de gerador de criaturas os números da rocha-mãe, uma dureza inquebrável e uma resistência a explosões que nada sobrevive. Um jogador não o pode minerar por melhor que seja a picareta, e nem creepers, nem TNT, nem uma entidade de pacote que `explodes` o retirarão. O modo criativo continua a removê-los, exatamente como continua a remover a rocha-mãe, para que o autor de um pacote nunca fique trancado fora da sua própria construção. Precisa de um reinício, uma vez que os números do bloco são definidos quando ele se regista.

**É o bloco, não o gerador de criaturas.** Não há interruptor por gerador de criaturas. A opção altera o próprio `minecraft:spawner`, pelo que chega a todos os geradores de criaturas do mundo de uma vez: as estruturas vanilla que colocam um, qualquer um que um mod coloque, e qualquer um que os teus próprios pacotes coloquem. Um gerador de criaturas dentro de um dos teus modelos `.nbt`, colocado por uma entrada `imprint`, é um bloco de gerador de criaturas vulgar com a sua própria entidade de bloco, pelo que fica coberto no momento em que a opção é `true`.

## Chaves que não foram mantidas

*referência*

O que um pacote da 1.12.2 pode escrever e esta versão não lê, e porquê. Um pacote que escreva uma continua a carregar; a chave não faz nada. Uma linha que diga *ainda não transportada* foi acrescentada à 1.12.2 depois de essa parte ter sido portada e ainda está por chegar. Todas as outras linhas não podem, ou não precisam de, chegar a este motor. A tabela é mantida atualizada à medida que as linhas avançam.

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

| Chave                                                                                                                                                               | Onde                                                                                             | Porquê                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`                                                                                                                                                              | blocos, itens, worldgen, itens largados por blocos                                               | Os ids não levam metadados desde a flattening. A conversão passa cada `name:meta` pelos data fixers do jogo e retira a chave                                                                                                                                                                                                                                                                      |
| `oreDict`                                                                                                                                                           | blocos, itens, fornalha, combustíveis, filtros de armazenamento de entidades                     | O dicionário de minérios desapareceu. A conversão transforma-o em `tags` nas tags de convenção, e o de um combustível ou o de uma entrada de filtro de armazenamento em `tag`                                                                                                                                                                                                                     |
| `galacticraft`                                                                                                                                                      | variantes de entidades                                                                           | Não existe Galacticraft nesta versão. O equivalente para o Ad Astra é o objeto `adastra` de uma variante e o bloco `adastra` de uma dimensão, veja Foguetes do Ad Astra e Planetas do Ad Astra                                                                                                                                                                                                    |
| `oreDictionary`                                                                                                                                                     | definições                                                                                       | O dicionário de minérios desapareceu, pelo que já não há ficheiros de dicionário de minérios para desligar. As tags fazem o seu trabalho, e a conversão escreve-as a partir do `oreDict` de um pacote                                                                                                                                                                                             |
| `modelMeta`                                                                                                                                                         | blocos                                                                                           | Os modelos são gerados por variante, pelo que não há metadados por que os mapear                                                                                                                                                                                                                                                                                                                  |
| `disableOverrides`, `tolerateMissingInAdvancements`                                                                                                                 | definições                                                                                       | Um pacote de dados substitui uma receita ou um progresso do vanilla ao trazer um com o mesmo nome                                                                                                                                                                                                                                                                                                 |
| nomes de item `#CONSTANT`                                                                                                                                           | receitas                                                                                         | As constantes de receitas viviam no `_constants.json` de um mod da 1.12.2, que nenhum pacote traz e nenhum mod desta versão tem. Indica o item ou a tag que a constante representava                                                                                                                                                                                                              |
| `harvestTool` diferente de `pickaxe`, `axe`, `shovel`, `hoe` e `sword`                                                                                              | substituições de propriedades                                                                    | As ferramentas minam aqui por tags de bloco, e só essas cinco têm uma. Uma classe de ferramenta que um mod da 1.12.2 inventou não tem tag para escrever, pelo que as ferramentas do bloco ficam como estão e o registo di-lo                                                                                                                                                                      |
| `careers`                                                                                                                                                           | aldeões                                                                                          | Não há carreiras desde a 1.14, pelo que cada carreira passa a ser um ficheiro de aldeão próprio                                                                                                                                                                                                                                                                                                   |
| `career`                                                                                                                                                            | trocas, entidades                                                                                | Sem carreiras; indica a própria profissão. Uma troca que indique uma profissão vanilla da 1.12.2 com a sua carreira vai para a profissão em que essa carreira se tornou                                                                                                                                                                                                                           |
| `gameLoopFunction`                                                                                                                                                  | regras do jogo                                                                                   | A regra de jogo desapareceu; a tag de função `#minecraft:tick` corre uma função a cada tick, e a conversão escreve uma                                                                                                                                                                                                                                                                            |
| `id`                                                                                                                                                                | biomas, dimensões                                                                                | Os biomas e as dimensões são conhecidos pela sua localização de recurso, nunca por um número                                                                                                                                                                                                                                                                                                      |
| `suffix`, `keepLoaded`                                                                                                                                              | dimensões                                                                                        | A pasta de gravação segue o nome da dimensão. Só a Superfície tem chunks de spawn, pelo que uma dimensão que tenha de se manter carregada recebe um `forceload`                                                                                                                                                                                                                                   |
| `baseHeight`, `heightVariation`                                                                                                                                     | biomas                                                                                           | A altura do terreno pertence às definições de ruído, não ao bioma                                                                                                                                                                                                                                                                                                                                 |
| `placement.villageSpawn`                                                                                                                                            | biomas                                                                                           | Os aldeões vêm com a própria estrutura da aldeia                                                                                                                                                                                                                                                                                                                                                  |
| `rubicWorld`, `rubicWorldDimensions`, `rubicWorldDimensionsAreBlacklist`, `verticalCubeLoadDistance`, `cubeGCInterval`, `cubeGenMillisPerRound`, `cubesSentPerTick` | mundos rubic                                                                                     | O mundo rubic era a maneira da 1.12.2 de passar um mundo de 256 blocos. Aqui o `minHeight` e o `maxHeight` de uma dimensão definem o seu tamanho e o sistema de chunks transmite-o                                                                                                                                                                                                                |
| `rubicHeightLimit`                                                                                                                                                  | mundos rubic                                                                                     | O teto de altura do mundo rubic foi com ele; o `minHeight` e o `maxHeight` de uma dimensão definem antes o seu tamanho, sem teto separado a aumentar                                                                                                                                                                                                                                              |
| `regionCacheLimit`                                                                                                                                                  | mundos rubic                                                                                     | A sua cache dos ficheiros de região abertos de um mundo rubic foi com o mundo rubic; o sistema de chunks aqui gere os seus próprios ficheiros                                                                                                                                                                                                                                                     |
| `deepRavines`, `oreVeins`                                                                                                                                           | o mundo profundo                                                                                 | O terreno do próprio motor já corre abaixo de y 0, com desfiladeiros e grandes filões de minério próprios                                                                                                                                                                                                                                                                                         |
| um `fixedBiome` numerado acima de 39 num `generatorOptions` customized                                                                                              | definições                                                                                       | Indica um bioma que esta versão não consegue mapear                                                                                                                                                                                                                                                                                                                                               |
| `terrainWorldTypes`, `terrainWorldTypesAreBlacklist`                                                                                                                | definições                                                                                       | Os tipos de mundo são aqui predefinições de mundo, e um modelo de mundo indica o seu próprio                                                                                                                                                                                                                                                                                                      |
| `lake` e `dungeon` num texto superplano                                                                                                                             | definições, dimensões                                                                            | O jogo não tem lagos de água desde a 1.18, e só o waterLakeChance da Superfície os traz de volta. As masmorras num mundo plano vêm com `decoration` e não por si                                                                                                                                                                                                                                  |
| `inherit` como origem de `biomes` de uma dimensão `flat` ou `void`                                                                                                  | dimensões                                                                                        | Um gerador plano tem um único bioma, pelo que uma dimensão assim usa o que o seu texto superplano indica, ou plains                                                                                                                                                                                                                                                                               |
| a dimensão definida em código de outro mod em `flatBedrockDimensions` ou `voidWorldDimensions`                                                                      | definições                                                                                       | A rocha-mãe e o vazio são escritos na predefinição de mundo gerada, nos ficheiros de dimensão próprios de um pacote e, para uma dimensão que outro mod define num ficheiro de dimensão em `data/<namespace>/dimension`, numa substituição gerada desse ficheiro. Uma dimensão que outro mod cria em código está fora de alcance: o RDPL regista um aviso a indicá-la e deixa o seu terreno em paz |
| o tipo de mundo de um mod, ou `debug_all_block_states`, como `worldType`                                                                                            | definições                                                                                       | Os tipos de mundo são agora predefinições de mundo, e o mundo moldado é construído sobre o ruído default, large biomes, amplified ou flat do próprio jogo. Um mundo de depuração não tem terreno para moldar                                                                                                                                                                                      |
| `pregenKeepLoaded`, `pregenPauseAbove`, `pregenMillisPerRound`, `pregenRelightSays`, `hurryWritesAbove`                                                             | pré-geração                                                                                      | Afinavam o escritor de chunks e a passagem de reiluminação da 1.12.2. O sistema de chunks aqui ilumina a terra à medida que a cria e grava no seu próprio calendário                                                                                                                                                                                                                              |
| `readCofhWorldFiles`                                                                                                                                                | definições                                                                                       | O CoFH World e o seu formato de ficheiro próprio não existem neste motor. Traduzir esses ficheiros para um pacote, como a 1.12.2 já recomendava, continua a ser o caminho                                                                                                                                                                                                                         |
| `name:meta` em `villagePathLamp*`                                                                                                                                   | aldeias                                                                                          | Os ids não levam metadados, pelo que um bloco de candeeiro é escrito com o seu estado entre parênteses retos, e os dados de bloco entre chavetas continuam a ler-se                                                                                                                                                                                                                               |
| `harvestTool` que indique `shears` ou uma classe de ferramenta de mod                                                                                               | blocos                                                                                           | Uma ferramenta aqui lê tags de bloco, não um nome de classe, pelo que nada responde a um. Indica a tag de bloco da própria ferramenta do mod nas `tags` da variante                                                                                                                                                                                                                               |
| a etiqueta de separador de outro mod em `creativeTab`                                                                                                               | blocos, itens, fluidos                                                                           | Um separador é agora conhecido pelo seu id, pelo que uma etiqueta simples é lida como um separador do próprio pacote. Indica o separador do mod pelo seu id, como `modid:main`                                                                                                                                                                                                                    |
| `modernChestPlacement`                                                                                                                                              | ajustes do vanilla                                                                               | O jogo emparelha baús assim desde a 1.13: um baú só se junta a um baú simples ao lado quando ambos olham para o mesmo lado, e agachar mantém-no simples                                                                                                                                                                                                                                           |
| `loadingScreenPercent`                                                                                                                                              | definições                                                                                       | O próprio ecrã de carregamento de mundo do jogo já mostra quanto da área de spawn está pronto                                                                                                                                                                                                                                                                                                     |
| `disableOptimizations`                                                                                                                                              | definições                                                                                       | Desligava as otimizações de pré-geração e de geração da 1.12.2, que foram escritas para esse motor e não têm equivalente aqui                                                                                                                                                                                                                                                                     |
| `fixTinkersModelErrors`                                                                                                                                             | definições                                                                                       | Silenciava os erros de modelo que as versões 1.12.2 do Tinkers' Construct e do Construct's Armory registavam para cada ferramenta, peça e peça de armadura. A correção chegava ao interior dessas versões, pelo que não há aqui nada em que atuar                                                                                                                                                 |
| critérios `achievement.`                                                                                                                                            | pontuação, funções                                                                               | As conquistas passaram a ser progressos, que não guardam pontuação para contar. Um critério `stat.` é lido como a estatística em que se tornou                                                                                                                                                                                                                                                    |
| `toggledownfall`, `stats`                                                                                                                                           | funções                                                                                          | Os comandos desapareceram. `weather` indica o tempo a definir, e `execute store` guarda o resultado de um comando                                                                                                                                                                                                                                                                                 |
| `gamerule gameLoopFunction`, e uma regra de jogo que um pacote inventou                                                                                             | funções                                                                                          | O jogo decide que regras de jogo existem. A conversão transforma o `gameLoopFunction` de um ficheiro de regras de jogo na tag `#minecraft:tick`, mas uma linha de comando que o defina é mantida para a removeres                                                                                                                                                                                 |
| um nome com o valor de dados `-1` ou `*` que passou a ser vários blocos ou itens                                                                                    | funções: `clear`, `testforblock`, `execute ... detect`, `fill ... replace`, `clone ... filtered` | Um teste indica agora um só bloco ou item. Indica o pretendido, ou uma tag como `#minecraft:wool`                                                                                                                                                                                                                                                                                                 |
| um estado de bloco escrito como pares `name=value` que não é o estado completo do bloco na 1.12.2, e um valor de dados num bloco ou item de outro mod               | funções                                                                                          | Os data fixers só conhecem estados completos da 1.12.2, e os metadados de outro mod não têm nome achatado para onde ir                                                                                                                                                                                                                                                                            |
| as partículas `footstep` e `take`, `locate Temple`, `spreadplayers` com mais de um alvo                                                                             | funções                                                                                          | As partículas desapareceram, um templo são agora quatro estruturas, e `spreadplayers` aceita um só argumento de alvo                                                                                                                                                                                                                                                                              |

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](10-other-mods.md)
