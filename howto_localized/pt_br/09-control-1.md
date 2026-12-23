[Índice](../../HOWTO.md#português-brasil) · [← Anterior](08-game-modes.md) · [Próximo →](09-control-2.md)

# Controle

## Scripts

Um script só roda quando um JSON do pack o nomeia, com `scriptFile` (um arquivo `.js` dentro do pack) ou `script` (JavaScript escrito direto no JSON). Um arquivo `.js` que nenhum JSON nomeia nunca roda. Os scripts são JavaScript ES6, executados em modo interpretado pelo motor Rhino embutido no mod. Esta seção começa com um passo a passo de um script funcionando. A referência vem depois: os eventos, o objeto `rdpl`, os valores que um script recebe, quais recursos de JavaScript funcionam e para onde vão os erros.

### Ligando os scripts

Um pack com uma entrada válida em um arquivo `scripts/events/*.json` roda os seus scripts assim que o pack carrega, e `/rdplserver reload` os carrega de novo. Nenhuma configuração do jogo desliga scripts de evento, scripts de item ou `rdpl`, e o log nunca diz que um script foi pulado porque os scripts estão desligados.

Scripts de registro são a única exceção. Eles rodam enquanto o jogo carrega, então a categoria `content` precisa de `load` ligado (o padrão) e `vanillaClients` desligado (o padrão). Se qualquer um dos dois for alterado, scripts de registro nunca rodam e o log não diz nada. Com os dois nos padrões, uma entrada cujo registro nenhum mod fornece é registrada no log como `no mod provides the registry '<name>', ignoring it`.

Portanto, um script instalado que não faz nada não foi desligado. Confira o JSON do pack e o log (veja [Onde os erros vão](#onde-os-erros-vão)).

### Seu primeiro script

Este pack mostra o que um baú continha. Quando um jogador quebra um baú, a barra de ação mostra quantos lingotes de ouro havia dentro. O pack é um zip em `rdploader/`, com esta estrutura:

```
ShrineScripts.zip
  pack.mcmeta
  assets/shrine/scripts/events/break_chest.json
  assets/shrine/scripts/chest_broken.js
```

`pack.mcmeta` é o usual:

```json
{
  "pack": {
    "pack_format": 3,
    "description": "My first script"
  }
}
```

`assets/shrine/scripts/events/break_chest.json` nomeia o evento, filtra para baús e aponta para o arquivo do script:

```json
{
  "event": "block_break",
  "filter": { "block": "minecraft:chest" },
  "scriptFile": "scripts/chest_broken.js"
}
```

`assets/shrine/scripts/chest_broken.js`:

```js
var x = pos.getX();
var y = pos.getY();
var z = pos.getZ();
var gold = rdpl.world.scanAt(x, y, z, "minecraft:gold_ingot");
var handler = rdpl.world.capability(x, y, z, "items");
rdpl.actionbar("Chest held " + gold + " gold ingots, item handler: " + (handler !== null));
```

O script recebe `pos` (a posição do bloco quebrado) e `rdpl` porque `block_break` os entrega, como lista a tabela de tipos de evento. `rdpl.world.scanAt` conta os lingotes de ouro no contêiner naquela posição, e `rdpl.actionbar` mostra texto para o jogador que quebrou o bloco.

Para testar:

1. Coloque o zip em `rdploader/` e inicie um mundo, ou rode `/rdplserver reload` em um mundo que já esteja aberto.
2. Coloque um baú, ponha alguns lingotes de ouro nele e quebre-o.
3. A barra de ação mostra `Chest held 3 gold ingots, item handler: true`, com a sua contagem.

Se nada acontecer, abra `logs/rdpl.log` na pasta do jogo. O log cita o arquivo e pula a entrada quando há erro de digitação em uma chave, um evento desconhecido, ou um `scriptFile` que não começa com `scripts/` e não termina em `.js`. Um script que lança um erro é registrado como `Script shrine:scripts/chest_broken.js failed: ...`, com o número da linha.

### Mais exemplos

Todos estes estão no pack RDPLExampleScripts, em `assets/shrine/`, exceto os dois últimos.

Um `script` inline mantém um script curto no JSON, sem arquivo `.js`. O último valor do script decide: terminar com o texto `'cancel'` cancela o evento. Esta entrada recusa um golpe em uma ovelha quando o jogador segura um graveto, e põe o graveto em recarga de dois segundos:

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

Toda execução começa com variáveis novas, então um script que precisa lembrar de algo o guarda com `rdpl.data()`. `scripts/login.js`, rodado por uma entrada `player_login`, conta as visitas de um jogador:

```json
{
  "event": "player_login",
  "scriptFile": "scripts/login.js"
}
```

```js
rdpl.runCommand("scoreboard objectives add shrine dummy");
var seen = rdpl.data(rdpl.player);
var visits = (seen.has("visits") ? seen.get("visits") : 0) + 1;
seen.set("visits", visits);
rdpl.actionbar("Shrine pack: visit " + visits + (rdpl.hasStage("shrine_blessed") ? ", blessed" : ", not blessed"));
```

`rdpl.memory()` é o outro lugar para guardar algo entre execuções, e o único que os scripts compartilham. Ele devolve um mapa para o servidor inteiro, que todo script lê e grava com `get(key)`, `set(key, value)`, `has(key)`, `remove(key)` e `keys()`. Ao contrário de `rdpl.data()`, ele guarda qualquer valor como foi dado, uma função inclusive, então um script pode guardar uma função auxiliar e outro chamá-la. Nunca é salvo: `/rdplserver reload` e o desligamento do servidor o esvaziam, então um script que encontra uma chave ausente a define de novo.

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName()));
```

Um pacote que só quer entregar itens a um jogador ao entrar não precisa de entrada de evento. Um arquivo em `starting_items/` entrega os itens quando um jogador entra no jogo:

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| Chave              | Tipo     | Padrão  | Significado                                                                                                                                                                                                                                                                                                                                                   |
| ------------------ | -------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `replaceInventory` | booleano | `false` | `true`: o inventário do jogador é esvaziado antes de os itens serem dados                                                                                                                                                                                                                                                                                     |
| `items`            | lista    | nenhum  | As pilhas a entregar. Cada entrada tem um `item` (como `minecraft:bread`, com meta ou NBT como em outros lugares), um `count` de 1 ou mais, padrão 1, e um `slot` opcional: um número de 0 a 40, ou `head`, `chest`, `legs`, `feet` ou `offhand`. Um espaço ocupado cai para a entrega normal, e um valor ruim registra um erro e usa o primeiro espaço livre |
| `once`             | booleano | `true`  | `true`: cada jogador recebe os itens no primeiro login depois que o arquivo aparece, e nunca mais. `false`: todo login entrega os itens                                                                                                                                                                                                                       |

A flag `once` é guardada por jogador, sob o nome do pacote e do arquivo, então um arquivo acrescentado depois entrega os itens a jogadores que já entraram. O que não cabe no inventário cai aos pés do jogador. Uma entrada sem item, ou com um item desconhecido, é registrada no log com o nome do arquivo e a entrada, e ignorada.

`rdpl.schedule` roda uma função depois. `scripts/altar_placed.js` roda quando um jogador coloca um bloco de ouro no overworld, lê e grava os dados do mundo, do jogador e de uma equipe, gera uma ovelha e mostra uma segunda mensagem na barra de ação cinco segundos depois:

```json
{
  "event": "block_place",
  "filter": { "dimension": "overworld", "block": "minecraft:gold_block" },
  "scriptFile": "scripts/altar_placed.js"
}
```

```js
if (rdpl.player) {
  var store = rdpl.data();
  var altars = (store.has("altars") ? store.get("altars") : 0) + 1;
  store.set("altars", altars);
  rdpl.data(rdpl.player).set("last_altar", pos.getX() + "," + pos.getY() + "," + pos.getZ());
  rdpl.teamData("shrine").set("founded", true);
  rdpl.addStage("shrine_builder");
  rdpl.world.summon("minecraft:sheep", pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, "{Color:11b}");
  rdpl.world.placeStructure("minecraft:igloo/igloo_top", pos.getX() + 3, pos.getY(), pos.getZ());
  rdpl.runCommand("playsound minecraft:entity.player.levelup master @s");
  rdpl.card("shrine:altar", "count=" + altars);
  rdpl.schedule(100, function () { rdpl.actionbar("The altar glows"); });
}
```

Um script `loot_drop` muda o que um mob larga por meio de `drops`. Este tira a carne podre dos drops de um zumbi e adiciona uma esmeralda:

```json
{
  "event": "loot_drop",
  "filter": { "entity": "minecraft:zombie" },
  "scriptFile": "scripts/zombie_drops.js"
}
```

```js
for (var i = drops.size() - 1; i >= 0; i--) {
  if (String(drops.stack(i).getItem().getRegistryName()) === "minecraft:rotten_flesh") {
    drops.remove(i);
  }
}
drops.add("minecraft:emerald", 1);
```

O laço conta de trás para frente, para que remover uma pilha não desloque as que ainda faltam verificar.

Um script `loot_roll` funciona sobre o resultado de qualquer tabela de saque, não só a de um mob. Este adiciona uma esmeralda a cada sorteio da tabela de baús de um pacote:

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "script": "drops.add('minecraft:emerald', 1);"
}
```

Um script de registro adiciona um item enquanto o jogo carrega. A entrada dele fica em `scripts/registries/`, não em `scripts/events/`:

```json
{
  "registry": "minecraft:items",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Food = java("net.minecraft.item.ItemFood");
registry.register("shrine:script_food", new Food(4, 0.3, false));
```

O nome precisa estar no namespace do próprio pack, aqui `shrine`. O item ainda precisa de um modelo, uma textura e uma entrada de idioma para aparecer direito no jogo.

### Quais JavaScript funcionam

O motor é o Rhino, no nível de linguagem ES6, rodando em modo interpretado. Estes funcionam:

- `var`, `let` e `const`, com `let` e `const` limitados ao seu bloco
- funções seta, parâmetros padrão, e o spread e o rest `...`
- template literals, como `` `Visit ${visits}` ``
- desestruturação de arrays e objetos, em declarações e em parâmetros
- `for...of`, geradores com `function*`, e `Symbol`
- `Map`, `Set`, `WeakMap` e `WeakSet`
- `JSON.parse` e `JSON.stringify`, e `Math`, incluindo o operador `**`
- `??`, `??=` e `?.`
- métodos de string como `includes`, `startsWith`, `repeat` e `at`, métodos de array como `includes`, `at` e `flatMap`, e `Object.assign` e `Object.fromEntries`

Estes não funcionam:

- `class`. É uma palavra reservada que o parser rejeita, então um script que a usa não compila. Use uma função e um objeto no lugar.
- `async` e `await`, e `import` e `export`.
- `Packages` em qualquer script. Use `java(className)` no lugar (veja [O que um script pode alcançar](#o-que-um-script-pode-alcançar)).
- Nomes de navegador e de Node, como `console`, `setTimeout` e `require`. Um script não os recebe. Use `rdpl.schedule` para esperar, e o log para relatar.

Toda execução começa com um conjunto novo de variáveis: um `var` definido em uma execução some na seguinte. Guarde o que precisa durar em `rdpl.data()`. Uma execução para depois de 50 ms, e uma pilha de chamadas com mais de 200 níveis falha.

### Os valores que um script recebe

Cada evento entrega ao script os seus próprios valores (veja a tabela de tipos de evento). São objetos do próprio jogo, então um script chama os nomes de método do MCP de 1.12.2, como `pos.getX()` e `player.getName()`. O RDPL mapeia os nomes legíveis para os membros ofuscados do jogo; um método que a tabela abaixo não lista pode ser usado quando tem um nome MCP legível. Um método que recebe um tipo do jogo como argumento, como um `DamageSource`, não pode ser chamado de um script de evento, já que um script não consegue construir um.

```js
var below = pos.down();
var id = String(state.getBlock().getRegistryName());
if (id === "minecraft:gold_block" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos` (uma posição de bloco):

| Membro                                   | O que entrega                      |
| ---------------------------------------- | ---------------------------------- |
| `getX()`, `getY()`, `getZ()`             | As coordenadas, como números       |
| `up()`, `down()`                         | A posição um bloco acima ou abaixo |
| `north()`, `south()`, `east()`, `west()` | A posição um bloco para o lado     |
| `add(x, y, z)`                           | A posição deslocada por esse valor |

`state` (um estado de bloco):

| Membro                         | O que entrega                              |
| ------------------------------ | ------------------------------------------ |
| `getBlock()`                   | O bloco                                    |
| `getBlock().getRegistryName()` | O id do bloco, como `minecraft:gold_block` |
| `getMaterial()`                | O material do bloco                        |
| `isFullCube()`                 | Verdadeiro para um cubo cheio              |

`entity` e `player` (um jogador é uma entidade com mais):

| Membro                                       | O que entrega                                           |
| -------------------------------------------- | ------------------------------------------------------- |
| `getName()`                                  | O nome do jogador, ou o nome do mob                     |
| `getEntityId()`, `getUniqueID()`             | O id numérico, e o UUID (chame `toString()` nele)       |
| `getPosition()`                              | A posição de bloco em que ele está                      |
| `posX`, `posY`, `posZ`                       | A posição exata, como campos                            |
| `isDead`                                     | Verdadeiro quando foi removido                          |
| `isBurning()`, `isSneaking()`, `isInWater()` | Verdadeiro enquanto está em chamas, agachado ou na água |
| `getHealth()`, `getMaxHealth()`              | Vida de uma entidade viva, um mob ou um jogador         |
| `setHealth(value)`                           | Define a vida de uma entidade viva                      |
| `getHeldItemMainhand()`                      | A pilha na mão principal                                |
| `getEntityWorld()`                           | O mundo em que ele está                                 |
| `getDisplayName()` (jogador)                 | O nome como aparece no chat                             |
| `getFoodStats().getFoodLevel()` (jogador)    | O nível de fome do jogador                              |
| `isCreative()` (jogador)                     | Verdadeiro no modo criativo                             |
| `addExperienceLevel(n)` (jogador)            | Dá ao jogador n níveis de experiência                   |
| `getTags()` (jogador)                        | As tags do jogador, incluindo as que `addStage` define  |

Uma pilha de itens, como `player.getHeldItemMainhand()` ou `drops.stack(0)`, tem estes métodos: `getCount()` devolve a quantidade de itens, `isEmpty()` é verdadeiro para uma pilha vazia, `getItem().getRegistryName()` devolve o id do item, e `getDisplayName()` devolve o nome dele.

Valores simples:

| Nome         | Em eventos                                            | O que é                                                                                                                                                                 |
| ------------ | ----------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`, `loot_drop`                            | A entidade que causou o dano, ou nada para queda, fogo e similares. Verifique antes de usar                                                                             |
| `damageType` | `entity_hurt`, `loot_drop`                            | Texto, como `player`, `mob`, `fall`, `lava` ou `drown`                                                                                                                  |
| `amount`     | `entity_hurt`                                         | O dano, como número                                                                                                                                                     |
| `from`, `to` | `dimension_change`, `entity_travel`, `portway_travel` | Números de dimensão, `0` para o overworld, `-1` para o Nether, `1` para o End. Para `portway_travel` são os ids dos blocos de portway, e `from` fica vazio para um item |
| `from`, `to` | `entity_phase`                                        | Números de fase, `0` para a base e `1` para a primeira fase                                                                                                             |
| `tick`       | `server_tick`, `entity_tick`                          | O tempo do mundo: o do overworld para `server_tick`                                                                                                                     |
| `event`      | `mod_event`                                           | O objeto do evento da classe nomeada em `class`; os seus métodos legíveis funcionam                                                                                     |
| `drops`      | `loot_drop`, `loot_roll`, `block_break`               | A lista de drops, veja abaixo da tabela de tipos de evento                                                                                                              |
| `hurt`       | `entity_hurt`                                         | O objeto de dano, veja abaixo da tabela de tipos de evento                                                                                                              |
| `swept`      | `map_reset`                                           | O número de entidades que o reset removeu                                                                                                                               |
| `gate`       | `gate_open`, `gate_unlock`, `gate_refused`            | A chave do portão                                                                                                                                                       |
| `portal`     | `portal_lit`, `portal_travel`                         | O id do bloco de portal                                                                                                                                                 |
| `portway`    | `portway_activate`, `portway_travel`                  | O id do bloco do portway                                                                                                                                                |
| `network`    | `portway_activate`, `portway_travel`                  | A rede do portway                                                                                                                                                       |
| `container`  | `container_open`                                      | O id do bloco do contêiner                                                                                                                                              |
| `board`      | `board_move`, `board_end`                             | O nome do tabuleiro, como `game board start` o definiu                                                                                                                  |
| `game`       | `board_move`, `board_end`                             | O nome do arquivo do jogo, como `chess`                                                                                                                                 |
| `side`       | `board_move`                                          | O nome do lado que moveu                                                                                                                                                |
| `piece`      | `board_move`                                          | O nome da peça que moveu                                                                                                                                                |
| `winner`     | `board_end`                                           | O nome do lado vencedor, ou `draw`                                                                                                                                      |
| `reason`     | `board_end`                                           | Como o jogo terminou, como `checkmate`, `resign` ou `time`                                                                                                              |
| `table`      | `loot_roll`                                           | O id da tabela de saque que foi sorteada, como `minecraft:chests/simple_dungeon`                                                                                        |
| `targetType` | `loot_roll`                                           | A finalidade da tabela: `chest`, `block`, `entity`, `fishing` ou `other`, tirada do início do seu caminho                                                               |
| `card`       | `card_show`                                           | A chave da regra da carta                                                                                                                                               |
| `dimension`  | `entity_tick`                                         | O número da dimensão em que a entidade está, `0` para o overworld                                                                                                       |
| `shooter`    | `projectile_hit`                                      | A entidade que disparou o projétil, ou `null` quando não tem nenhuma                                                                                                    |
| `target`     | `projectile_hit`                                      | A entidade que o projétil atingiu, ou `null` quando ele atingiu um bloco                                                                                                |
| `hit`        | `projectile_hit`                                      | `"entity"` ou `"block"`, o que o projétil atingiu                                                                                                                       |
| `facing`     | `block_interact`, item scripts                        | A face como texto: `down`, `up`, `north`, `south`, `west` ou `east`                                                                                                     |

`rdpl.level` é o mundo do servidor. `rdpl.level.getBlockState(pos)` devolve um estado de bloco, `rdpl.level.getTotalWorldTime()` devolve o tempo do mundo, e `rdpl.level.getMoonPhase()` devolve a fase da lua, de 0 a 7, sendo `0` a lua cheia e `4` a lua nova, os mesmos números que `moonPhases` usa nas condições de spawn.

### Onde os erros vão

Toda mensagem de script vai para `logs/rdpl.log` na pasta do jogo. Um script que falha nunca derruba o jogo nem para os outros scripts. Os nomes nas linhas são `<namespace>:<path>` para um arquivo, como `shrine:scripts/chest_broken.js`, e `<entry file id>#<number>` para um script inline.

| Caso                                               | Linha                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| -------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Arquivo nomeado mas ausente                        | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| Erro de compilação (um erro de digitação, `class`) | `Script <name> did not compile: <message>`, e o script é pulado até o próximo recarregamento                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| Erro de execução                                   | `Script <name> failed: <message>`, depois a pilha do script com os números de linha                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| Passou do tempo limite                             | `Script <name> took longer than 50 ms, stopped`, com 50 ms, a menos que `timeLimitMs` indique outro valor                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| Desligado                                          | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`, escrito quando um script falha ou passa do tempo três vezes seguidas. Uma execução limpa reinicia a contagem. `<side>` é `server` ou `client`. No servidor, a configuração `disableOnError` diz quais tipos fazem isso: vazia quer dizer todos, exceto `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` e `player_login`. Um script de cliente sempre faz isso e só é registrado no log |
| Classe Java ausente                                | `Script <name> failed: The class <name> was not found`, quando `java(className)` nomeia uma classe que não existe                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| Classe não utilizável neste lado                   | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`, quando a classe nomeia outra classe que um servidor dedicado não tem, como código só de cliente                                                                                                                                                                                                                                                                                                                                          |
| Não é uma interface                                | `Script <name> failed: rdpl.implement: <interface> is not an interface`, quando `rdpl.implement` nomeia uma classe que não é uma interface                                                                                                                                                                                                                                                                                                                                                                                                          |
| Interface ausente                                  | `Script <name> failed: rdpl.implement: the interface <interface> was not found`, quando `rdpl.implement` nomeia uma classe que não existe                                                                                                                                                                                                                                                                                                                                                                                                           |
| Método implementado sem função                     | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`, quando uma chamada chega a um método que a tabela não tem e a interface não tem padrão para ele                                                                                                                                                                                                                                                                                                                              |
| Método implementado fora da thread do servidor     | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`, e a chamada devolve o valor zero                                                                                                                                                                                                                                                                                                                                                                                                  |
| Método implementado devolve tipo errado            | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`, e a chamada devolve o valor zero                                                                                                                                                                                                                                                                                                                                                                                                     |
| Uma função agendada falha                          | `Script scheduled function of <name> took longer than 50 ms, stopped`, ou `Script scheduled function of <name> failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                                                   |
| Funções agendadas demais                           | `Script scheduler: too many scheduled script functions, dropped`, registrada uma vez. Depois disso, `rdpl.schedule` descarta as funções seguintes sem linha no log até a fila esvaziar                                                                                                                                                                                                                                                                                                                                                              |
| Um script tem funções agendadas demais             | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`, registrada uma vez por script até a fila esvaziar. `N` é `maxScheduledPerScript`, e as seguintes são descartadas sem linha no log                                                                                                                                                                                                                                                                                                                                      |
| Acima do orçamento do tick                         | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`, registrada uma vez por tick. `N` é `tickBudgetMs`. Uma execução de script que começaria depois disso é pulada até o próximo tick, e as funções agendadas vencidas esperam na fila                                                                                                                                                                                                                                                                                   |
| Passou de `errorLogLimit`                          | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`, uma vez por script, no primeiro erro depois de `N`. `N` é `errorLogLimit`                                                                                                                                                                                                                                                                                                                                                                             |
| Um script `when` falha ou passa do tempo limite    | `Entry <id> is held back: its when script <name> failed` para regras de receita, ou `The when script <name> failed, so the entry it gates is held back` para cartas, zonas e eventos. A entrada é pulada e o resto do pack roda                                                                                                                                                                                                                                                                                                                     |
| Entrada não carrega                                | `<file id>: <reason>, ignoring it`, com os motivos listados nas tabelas de eventos e de registro                                                                                                                                                                                                                                                                                                                                                                                                                                                    |

Um script que não compilou continua pulado até `/rdplserver reload`; corrija o arquivo e recarregue. `Packages` em um script não é uma recusa: o nome simplesmente não existe, e o log diz `Script <name> failed:` com um erro de referência sobre ele.

### Eventos de script

`<namespace>/scripts/events/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam. Cada arquivo é uma entrada: o evento a escutar, um filtro opcional, e o script a rodar quando o evento dispara.

```json
{
  "event": "block_place",
  "filter": { "block": "#ftb:trophies" },
  "scriptFile": "scripts/trophy_altar.js"
}
```

```json
{
  "event": "raid_wave",
  "filter": { "raid": "mypack:night_raid" },
  "script": "rdpl.runCommand('say Wave ' + wave + ' of ' + waves + ' is coming');"
}
```

```json
{
  "event": "board_end",
  "filter": { "game": "chess" },
  "script": "rdpl.runCommand('say ' + board + ' ended, ' + winner + ' won');"
}
```

```json
{
  "event": "item_use",
  "filter": { "item": "minecraft:clock" },
  "when": { "advancement": "mypack:timekeeper", "dimension": "minecraft:overworld" },
  "runs": "mypack:clock/tell_time",
  "cancel": true,
  "deny": "You do not know how to read this yet"
}
```

| Chave         | Obrigatória                    | Valor                                                | Padrão                                     | O que faz                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------- | ------------------------------ | ---------------------------------------------------- | ------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`    | não                            | lista de textos                                      | nenhum                                     | IDs de mods, namespaces de pacotes ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                                                                                                                                                               |
| `event`       | sim                            | um tipo de evento                                    | nenhum                                     | O evento a escutar, da tabela abaixo                                                                                                                                                                                                                                                                                                                                                                          |
| `every`       | não                            | int, ticks                                           | `1`; `20` em `player_tick` e `server_tick` | Roda só nos ticks em que o tempo do mundo é múltiplo deste. Checado antes de o script rodar. Abaixo de 1 é registrado no log e a entrada é pulada                                                                                                                                                                                                                                                             |
| `filter`      | não                            | objeto                                               | todos                                      | Restringe o evento aos que casam. Checado antes de o script rodar, veja as chaves de filtro abaixo                                                                                                                                                                                                                                                                                                            |
| `script`      | não                            | texto                                                | nenhum                                     | JavaScript inline a rodar                                                                                                                                                                                                                                                                                                                                                                                     |
| `scriptFile`  | não                            | caminho                                              | nenhum                                     | Um caminho sob `scripts/` no mesmo namespace, terminando em `.js`                                                                                                                                                                                                                                                                                                                                             |
| `class`       | só `mod_event`                 | texto                                                | nenhum                                     | O nome completo da classe de evento que uma entrada `mod_event` escuta. Veja abaixo                                                                                                                                                                                                                                                                                                                           |
| `bus`         | só `mod_event`                 | texto                                                | `forge`                                    | O barramento de eventos em que a classe é postada: `forge`, `terrain_gen` ou `ore_gen`. Veja abaixo                                                                                                                                                                                                                                                                                                           |
| `subclasses`  | só `mod_event`                 | booleano                                             | `false`                                    | `true` também roda a entrada para toda classe de evento que estende `class`                                                                                                                                                                                                                                                                                                                                   |
| `hook`        | só `mod_event`                 | objeto                                               | nenhum                                     | Escuta por meio de um método de outro mod em vez de um evento do Forge. Ocupa o lugar de `class`; veja Hooks fora do barramento do carregador abaixo                                                                                                                                                                                                                                                          |
| `when`        | não                            | objeto                                               | nenhum                                     | As condições que todo outro arquivo aceita, como o `when` de uma conversa: `advancement`, `dimension`, `scoreAtLeast` com `objective`, `team`, `data`, `gate` e as demais. Checado para o jogador do evento; um evento sem jogador nunca passa em um `when`                                                                                                                                                   |
| `runs`        | não                            | texto                                                | nenhum                                     | Iniciado para o jogador: `mypack:nome` roda uma função, `card:<id>` mostra uma carta, `dialog:<id>` abre uma conversa, `command:<linha>` roda um comando, inclusive um comando do pacote. `runsFor` e `runsAs` mudam para quem ele é iniciado. Sem jogador, uma função roda na posição do evento; uma carta ou conversa é recusada ao carregar, a menos que `runsFor` seja `everyone`, `dimension` ou `claim` |
| `runsFor`     | não                            | `player`, `team`, `dimension`, `everyone` ou `claim` | `player`                                   | Para quem `runs` é iniciado. Precisa de um `runs` válido; um valor ruim ou um `runs` ausente pula a entrada. Um evento sem jogador precisa de `everyone`, `dimension` ou `claim` para mostrar uma carta ou conversa, nunca `team`. Um jogador sem time conta como um time de um só                                                                                                                            |
| `runsAs`      | não                            | `player` ou `entity`                                 | `player`                                   | Como `runs` é iniciado. Precisa de um `runs` válido; um valor ruim ou um `runs` ausente pula a entrada                                                                                                                                                                                                                                                                                                        |
| `cancel`      | não                            | bool                                                 | `false`                                    | Interrompe o evento onde ele pode ser interrompido. Listado por evento abaixo; em um que não pode ser interrompido, é registrado no log e ignorado                                                                                                                                                                                                                                                            |
| `deny`        | não                            | texto                                                | nenhum                                     | Mostrado ao jogador quando `when` falha, como uma linha na barra de mensagens, ou uma carta como `card:<id>`. Mostrado no máximo a cada dois segundos por entrada                                                                                                                                                                                                                                             |
| `denyCancels` | não                            | booleano                                             | `false`                                    | Um `when` que falha cancela o evento. Precisa de `when` e de um evento que possa ser cancelado                                                                                                                                                                                                                                                                                                                |
| `saveHealth`  | não                            | número maior que `0`                                 | nenhum                                     | Em `entity_death` com `cancel` ou `denyCancels`, a vida com que a entidade salva fica                                                                                                                                                                                                                                                                                                                         |
| `priority`    | `mod_event` apenas com `class` | `highest`, `high`, `normal`, `low` ou `lowest`       | `low`                                      | A prioridade em que o evento é escutado                                                                                                                                                                                                                                                                                                                                                                       |

Uma entrada com `script` e `scriptFile` juntos é pulada e registrada como erro no log. Uma entrada precisa de pelo menos um entre `runs`, `cancel` e um script; sem nenhum deles, ela é pulada e registrada no log. Quando `when` falha, `runs`, `cancel` e o script são todos pulados, e uma entrada com `denyCancels` cancela o evento. Um script `when` que falha, passa do tempo limite ou não compila conta como falso, então a entrada é pulada do mesmo jeito e o log diz qual é o script.

Uma entrada `detector_change`, em `assets/<namespace>/scripts/events/`:

```json
{
  "event": "detector_change",
  "filter": { "detector": "gate_sensor", "dimension": "overworld" },
  "runs": "function mypack:gate_toggled"
}
```

Chaves de filtro:

| Chave         | Valor                                                                | Casa com                                                                                                                                 |
| ------------- | -------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`   | id de dimensão, ou uma lista deles                                   | A dimensão em que o evento acontece                                                                                                      |
| `block`       | id de bloco, ou uma forma com `#`                                    | O bloco colocado ou quebrado                                                                                                             |
| `detector`    | nome de detector, ou uma lista deles                                 | O nome `detector` do bloco que mudou                                                                                                     |
| `entity`      | id de entidade                                                       | A entidade a que o evento se refere                                                                                                      |
| `item`        | id de item, ou uma forma com `#`                                     | O item na mão principal do jogador, do atacante ou de quem colocou, veja abaixo                                                          |
| `biomes`      | nome de bioma, ou uma lista deles                                    | O bioma na posição do evento, com o nome como em `biomes` de uma regra de carta                                                          |
| `raid`        | id de raide, ou uma lista deles                                      | A raide a que o evento se refere, para `raid_start`, `raid_wave` e `raid_end`. Um nome sem namespace pega o namespace do arquivo do pack |
| `caveRegions` | chave de região de caverna, ou uma lista delas                       | A região de caverna na posição do evento. Uma chave sem namespace pega o namespace do arquivo do pack                                    |
| `game`        | nome de arquivo de jogo, ou uma lista deles                          | O jogo de tabuleiro a que o evento se refere, em `board_move` e `board_end`, com o nome que o arquivo do jogo tem, como `chess`          |
| `command`     | nome de comando                                                      | O nome do comando, em `command_run`                                                                                                      |
| `advancement` | id de conquista                                                      | O id da conquista, em `advancement`                                                                                                      |
| `button`      | `left` ou `right`                                                    | O botão do mouse, em `block_click`                                                                                                       |
| `keybind`     | id de atalho, como `mypack:board`                                    | A tecla apertada, em `key_press`. Veja Arquivos de atalho                                                                                |
| `stage`       | nome de estágio, ou uma lista deles                                  | O estágio que mudou, em `stage_change`                                                                                                   |
| `change`      | `added` ou `removed`                                                 | Se o estágio foi adicionado ou removido, em `stage_change`                                                                               |
| `food`        | `true`                                                               | O item é qualquer comida. Funciona onde quer que `item` funcione                                                                         |
| `kinds`       | `living`, `projectile`, `arrow` ou `nonliving`, ou uma lista deles   | O tipo de entidade, só para `entity_spawn`. Sem ele, só `living` casa, e mobs do pacote contam como vivos                                |
| `team`        | nome de time, ou uma lista deles                                     | O time do jogador ou da entidade a que o evento se refere                                                                                |
| `claim`       | nome de jogador ou de time, ou uma lista deles                       | O dono da claim na posição do evento                                                                                                     |
| `structure`   | nome de estrutura, ou uma lista deles                                | A estrutura na posição do evento                                                                                                         |
| `season`      | nome de estação, ou uma lista deles                                  | A estação atual                                                                                                                          |
| `gate`        | chave de passagem, ou uma lista delas                                | A passagem, para os eventos `gate_`                                                                                                      |
| `portal`      | id de bloco, ou uma lista deles                                      | O bloco de portal, para `portal_lit` e `portal_travel`                                                                                   |
| `portway`     | id de bloco, ou uma lista deles                                      | O bloco de portway, para os eventos `portway_`                                                                                           |
| `network`     | nome de rede, ou uma lista delas                                     | A rede, para `portway_refused` e `portway_arrive`                                                                                        |
| `container`   | id de bloco, ou uma lista deles                                      | O bloco de contêiner, para `container_open` e `container_close`                                                                          |
| `table`       | id de tabela de loot, ou uma lista delas                             | A tabela de loot, para `loot_roll`                                                                                                       |
| `targetType`  | `chest`, `block`, `entity`, `fishing` ou `other`, ou uma lista deles | O tipo de tabela de loot, para `loot_roll`                                                                                               |
| `zone`        | nome de zona, ou uma lista delas                                     | A zona, para `zone_denied`                                                                                                               |
| `lock`        | nome de trava, ou uma lista delas                                    | A trava de item, para `item_lock_hit`                                                                                                    |
| `group`       | nome de grupo, ou uma lista deles                                    | O grupo de turnos, para `turn_start` e `turn_end`                                                                                        |
| `data`        | chave de dados, ou uma lista delas                                   | Os dados que mudaram, para `data_change`                                                                                                 |

Um evento sem bloco nunca casa com um filtro `block`, então uma entrada `entity_hurt`, `entity_spawn`, `entity_despawn` ou `player_login` com a chave `block` nunca roda.

O filtro `item` verifica estas mãos:

- `entity_hurt`: a mão principal do atacante, que pode ser um mob.
- `block_break` e `player_login`: a mão principal do jogador.
- `block_place`: a mão com que o jogador colocou o bloco. Quando quem colocou não é um jogador, a mão principal de quem colocou.
- `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss` e `trade`: a pilha de itens do evento, a usada, criada, pega, jogada ou recebida na troca. `block_harvest` e `weight_tier`: a mão principal do jogador.

Todo tipo de evento recebe `pos`, `entity`, `player` e `item` além dos valores abaixo, para que um script nunca precise saber para qual evento ele roda. `pos` é a posição do evento (a origem do mundo para `server_tick` e `map_reset`). `entity` é a entidade a que o evento se refere, ou `null`. `player` é essa entidade quando ela é um jogador; caso contrário, é o jogador por trás do evento, como o atacante ou quem matou, ou `null`. `item` é a pilha que o filtro `item` verifica, que fica vazia quando não há nenhuma. Os valores abaixo são os que um evento adiciona ou nomeia para si. Um `mod_event` recebe os mesmos quatro do seu evento.

Tipos de evento:

| Evento               | Quando dispara                                                                                                                                                                                                                                                                             | Valores que o script recebe                                                                                                                              | `"cancel"` funciona                        |
| -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------ |
| `block_place`        | Um bloco é colocado                                                                                                                                                                                                                                                                        | `rdpl`, `pos`, `state`, `entity` (quem colocou)                                                                                                          | Sim                                        |
| `block_break`        | Um jogador quebra um bloco                                                                                                                                                                                                                                                                 | `rdpl`, `pos`, `state`, `player`                                                                                                                         | Sim                                        |
| `entity_hurt`        | Qualquer entidade viva, jogadores inclusive, está prestes a levar dano                                                                                                                                                                                                                     | `rdpl`, `entity`, `attacker`, `damageType`, `amount`                                                                                                     | Sim                                        |
| `entity_spawn`       | Um mob entra no mundo pela primeira vez. Jogadores não disparam este evento                                                                                                                                                                                                                | `rdpl`, `entity`                                                                                                                                         | Sim, e a entidade nunca aparece            |
| `entity_despawn`     | Um mob desaparece, ou a remoção temporizada de uma variante de entidade o termina                                                                                                                                                                                                          | `rdpl`, `entity`                                                                                                                                         | Sim                                        |
| `player_login`       | Um jogador entra                                                                                                                                                                                                                                                                           | `rdpl`, `player`                                                                                                                                         | Não                                        |
| `player_tick`        | A cada `every` ticks, para cada jogador, depois do tick                                                                                                                                                                                                                                    | `rdpl`, `player`, `pos`                                                                                                                                  | Não                                        |
| `server_tick`        | A cada `every` ticks, uma vez, depois do tick                                                                                                                                                                                                                                              | `rdpl` (a overworld), `tick` (o tempo do mundo)                                                                                                          | Não                                        |
| `dimension_change`   | Um jogador chegou a outra dimensão                                                                                                                                                                                                                                                         | `rdpl`, `player`, `from`, `to` (números de dimensão)                                                                                                     | Não                                        |
| `loot_drop`          | Um mob morreu e os seus drops estão para aparecer (`"cancel"` os limpa)                                                                                                                                                                                                                    | `rdpl`, `entity`, `attacker`, `damageType`, `drops`                                                                                                      | Sim                                        |
| `loot_roll`          | Uma tabela de saque foi sorteada e os seus drops estão para aparecer: um baú, um bloco, um mob ou uma pesca (`"cancel"` os limpa)                                                                                                                                                          | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                                        | Sim, e limpa os drops                      |
| `entity_travel`      | Uma entidade está prestes a ir para outra dimensão                                                                                                                                                                                                                                         | `rdpl`, `entity`, `from`, `to` (números de dimensão)                                                                                                     | Sim, e a entidade fica onde está           |
| `rocket_launch`      | Um foguete (Galacticraft, Extra Planets ou GalaxySpace) decola para o espaço: por um controlador de lançamento, depois que os portões e a checagem de tier passaram (`"cancel"` o faz voltar), ou para o mapa de planetas (`to` é a sua dimensão atual, cancel ignorado)                   | `rdpl`, `entity` (o foguete), `rocket` (o mesmo), `player` (um passageiro, vazio para um foguete sem tripulação), `from`, `to`                           | Sim, e o foguete volta                     |
| `rocket_land`        | Um foguete (Galacticraft, ExtraPlanets ou GalaxySpace) pousou em uma plataforma de pouso depois de um voo                                                                                                                                                                                  | `rdpl`, `entity` (o foguete), `player` (um passageiro, vazio se não tripulado), `to` (a dimensão em que pousou)                                          | Não                                        |
| `mod_event`          | O evento nomeado por `class` dispara no servidor                                                                                                                                                                                                                                           | `rdpl`, `event`, `player`                                                                                                                                | Sim, quando esse evento pode ser cancelado |
| `pregen_done`        | Uma pré-geração terminou. Uma interrompida não dispara o evento                                                                                                                                                                                                                            | `rdpl`                                                                                                                                                   | Não                                        |
| `map_reset`          | Um reset de mapa terminou                                                                                                                                                                                                                                                                  | `rdpl`, `swept`                                                                                                                                          | Não                                        |
| `firework_burst`     | Um foguete de um item com `firework` detona                                                                                                                                                                                                                                                | `rdpl`, `firework`, `pos`                                                                                                                                | Não                                        |
| `bell_ring`          | Um sino de um pack está prestes a tocar, por um clique, um projétil ou redstone (`"cancel"` impede o toque)                                                                                                                                                                                | `rdpl`, `pos`, `state`, `player` (nenhum quando nenhum jogador o tocou)                                                                                  | Sim, e o sino fica mudo                    |
| `portal_lit`         | Uma moldura de portal de dimensão é acesa, pelo seu acendedor ou por um fluido                                                                                                                                                                                                             | `rdpl`, `pos` (o primeiro bloco do portal), `player` (nenhum para um fluido), `portal`                                                                   | Não                                        |
| `portal_travel`      | Um jogador atravessa um bloco de portal de dimensão                                                                                                                                                                                                                                        | `rdpl`, `pos`, `player`, `portal`                                                                                                                        | Não                                        |
| `gate_unlock`        | Um portão abre para um jogador, no mesmo momento que `gate_open`                                                                                                                                                                                                                           | `rdpl`, `player`, `gate`                                                                                                                                 | Não                                        |
| `gate_refused`       | Um portão manda um jogador de volta                                                                                                                                                                                                                                                        | `rdpl`, `player`, `gate`                                                                                                                                 | Não                                        |
| `portway_activate`   | Um jogador ativa um portway clicando nele com o botão direito                                                                                                                                                                                                                              | `rdpl`, `pos`, `player`, `portway`, `network`                                                                                                            | Não                                        |
| `portway_travel`     | Uma viagem por portway passou por todas as checagens e está prestes a acontecer                                                                                                                                                                                                            | `rdpl`, `player`, `from` (o portway de onde sai, vazio para um item), `to` (o destino), `portway` (o destino), `network`                                 | Sim, a viagem é recusada                   |
| `board_move`         | Um lance foi feito em um jogo de tabuleiro, por um jogador ou pelo computador                                                                                                                                                                                                              | `rdpl`, `pos`, `player` (o primeiro titular online do lado que moveu, vazio quando o computador moveu), `board`, `game`, `side`, `from`, `to`, `piece`   | Não                                        |
| `board_end`          | Um jogo de tabuleiro terminou, por um resultado, uma desistência, um acordo ou o relógio. Encerrar um tabuleiro com `game board end` não dispara o evento                                                                                                                                  | `rdpl`, `pos`, `board`, `game`, `winner` (o nome de um lado, ou `draw`), `reason`                                                                        | Não                                        |
| `container_open`     | Um jogador abre um bloco de contêiner de pack                                                                                                                                                                                                                                              | `rdpl`, `pos`, `player`, `container`                                                                                                                     | Não                                        |
| `gate_open`          | Um portão abre para um jogador                                                                                                                                                                                                                                                             | `rdpl`, `player`, `gate`                                                                                                                                 | Não                                        |
| `card_show`          | Uma regra de carta mostrou a sua carta para um jogador                                                                                                                                                                                                                                     | `rdpl`, `player`, `card`                                                                                                                                 | Não                                        |
| `hearts_change`      | Uma recompensa ou perda de corações foi concedida a um jogador                                                                                                                                                                                                                             | `rdpl`, `player`, `reward` (o `id` da entrada), `loss`                                                                                                   | Não                                        |
| `player_downed`      | Um jogador cai em vez de morrer, veja Going down                                                                                                                                                                                                                                           | `rdpl`, `player`, `by` (a entidade que deu o golpe, ou vazio)                                                                                            | Não                                        |
| `player_revived`     | Um jogador caído é reanimado por um colega de equipe                                                                                                                                                                                                                                       | `rdpl`, `player`, `by` (quem reanimou)                                                                                                                   | Não                                        |
| `exposure_level`     | O nível de um jogador em um perigo muda, para cima ou para baixo                                                                                                                                                                                                                           | `rdpl`, `player`, `hazard`, `from`, `to`                                                                                                                 | Não                                        |
| `order_done`         | Uma ordem de trabalho foi cumprida, uma vez para cada jogador que ela recompensa                                                                                                                                                                                                           | `rdpl`, `player`, `sign` (a palavra `sign` da ordem)                                                                                                     | Não                                        |
| `round_start`        | Uma rodada abre, depois que as equipes são posicionadas                                                                                                                                                                                                                                    | `rdpl`                                                                                                                                                   | Não                                        |
| `round_end`          | Uma rodada termina, seja por tempo, placar, um vencedor ou um reset                                                                                                                                                                                                                        | `rdpl`, `objective` (o objetivo encerrado), `winner` (a equipe vencedora ou o nome exibido do jogador, vazio quando não há nenhum)                       | Não                                        |
| `team_join`          | Um jogador entra em uma equipe, por um comando, uma carta, uma escolha ou um sorteio                                                                                                                                                                                                       | `rdpl`, `player`, `team` (o nome da equipe), `teamName` (o nome exibido)                                                                                 | Não                                        |
| `team_leave`         | Um jogador sai de uma equipe, inclusive ao passar para outra                                                                                                                                                                                                                               | `rdpl`, `player`, `team` (o nome da equipe), `teamName` (o nome exibido)                                                                                 | Não                                        |
| `intro_done`         | Um jogador terminou a introdução do mundo                                                                                                                                                                                                                                                  | `rdpl`, `player`                                                                                                                                         | Não                                        |
| `player_logout`      | Um jogador sai                                                                                                                                                                                                                                                                             | `rdpl`, `player`                                                                                                                                         | Não                                        |
| `player_respawn`     | Um jogador acabou de renascer                                                                                                                                                                                                                                                              | `rdpl`, `player`                                                                                                                                         | Não                                        |
| `player_death`       | Um jogador está morrendo                                                                                                                                                                                                                                                                   | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                               | Não                                        |
| `entity_death`       | Uma entidade viva que não é jogador está morrendo                                                                                                                                                                                                                                          | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                               | Não                                        |
| `entity_phase`       | Uma variante de entidade passa para outra fase de vida ou volta à base, veja Fases. Não dispara para um jogador                                                                                                                                                                            | `rdpl`, `entity`, `from`, `to` (números de fase, `0` para a base)                                                                                        | Não                                        |
| `entity_tick`        | A cada `every` ticks (20) para cada entidade carregada que não seja um jogador. Filtros: `entity`, `dimension`, `biomes`, `caveRegions`                                                                                                                                                    | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                                             | Não                                        |
| `projectile_hit`     | Uma flecha, bola de fogo ou item arremessado atinge uma entidade ou um bloco. `entity` é o projétil, então o filtro `entity` o nomeia, como em `minecraft:arrow`. Filtros: `entity`, `dimension`, `biomes`                                                                                 | `rdpl`, `entity` (o projétil), `shooter`, `target`, `hit` (`"entity"` ou `"block"`), `pos`, `player` (quando um jogador o disparou)                      | Sim, e o impacto é interrompido            |
| `block_interact`     | Um jogador clica com o botão direito em um bloco                                                                                                                                                                                                                                           | `rdpl`, `pos`, `state`, `player`, `facing`, `hand`                                                                                                       | Sim                                        |
| `item_use`           | Um jogador clica com o botão direito com um item, no ar ou em um bloco. Um clique em um bloco pode disparar o evento para o bloco e de novo para o item                                                                                                                                    | `rdpl`, `pos` (nulo para um clique no ar), `player`, `item`, `hand`, e `state` quando um bloco foi clicado                                               | Sim                                        |
| `block_click`        | Um jogador clica com o botão esquerdo ou direito em um bloco (`"cancel"` o interrompe)                                                                                                                                                                                                     | `rdpl`, `pos`, `state`, `player`, `hand`, `button`                                                                                                       | Sim                                        |
| `entity_interact`    | Um jogador clica com o botão direito em uma entidade (`"cancel"` interrompe o clique)                                                                                                                                                                                                      | `rdpl`, `entity`, `player`, `hand`                                                                                                                       | Sim                                        |
| `chat`               | Um jogador envia uma mensagem no chat. Um script que devolve o texto `"cancel"` cancela a mensagem; qualquer outro texto que ele devolva substitui a mensagem                                                                                                                              | `rdpl`, `player`, `message`                                                                                                                              | Sim                                        |
| `command_run`        | Um comando está prestes a rodar (`"cancel"` o interrompe)                                                                                                                                                                                                                                  | `rdpl`, `command`, `args`, `sender`, `player` (quando um jogador o enviou)                                                                               | Sim                                        |
| `explosion`          | Uma explosão está prestes a quebrar blocos. `"cancel"` mantém os blocos; as entidades continuam sendo atingidas                                                                                                                                                                            | `rdpl`, `pos`, `blocks`, `entity`                                                                                                                        | Sim                                        |
| `advancement`        | Um jogador ganha uma conquista                                                                                                                                                                                                                                                             | `rdpl`, `player`, `id`                                                                                                                                   | Não                                        |
| `container_close`    | Um jogador fecha um bloco de contêiner do pacote                                                                                                                                                                                                                                           | `rdpl`, `pos`, `player`, `container`                                                                                                                     | Não                                        |
| `inventory_change`   | Um slot do inventário de um jogador muda. Enquanto uma janela como um baú está aberta, a mudança é registrada quando ela fecha                                                                                                                                                             | `rdpl`, `player`, `slot`, `item`                                                                                                                         | Não                                        |
| `server_started`     | O servidor foi iniciado                                                                                                                                                                                                                                                                    | `rdpl` (a overworld)                                                                                                                                     | Não                                        |
| `server_stopping`    | O servidor está prestes a parar                                                                                                                                                                                                                                                            | `rdpl` (a overworld)                                                                                                                                     | Não                                        |
| `level_tick`         | A cada `every` ticks (20), em cada dimensão                                                                                                                                                                                                                                                | `rdpl`, `tick`, `dimension`                                                                                                                              | Não                                        |
| `block_random_tick`  | Um bloco recebe um tick aleatório                                                                                                                                                                                                                                                          | `rdpl`, `pos`, `state`                                                                                                                                   | Não                                        |
| `detector_change`    | Um bloco do pacote com a chave `detector` vê a energia de redstone ligar ou desligar. Filtros: `detector`, `dimension`, `block`, `biomes`, `caveRegions`                                                                                                                                   | `rdpl`, `pos`, `state`, `detector`, `powered`                                                                                                            | Não                                        |
| `block_fall_start`   | Um bloco começa a cair                                                                                                                                                                                                                                                                     | `rdpl`, `pos`, `state`, `entity`                                                                                                                         | Não                                        |
| `block_fall_end`     | Um bloco que cai pousa e é colocado no ponto de pouso. Não dispara quando o bloco se quebra em vez de pousar                                                                                                                                                                               | `rdpl`, `pos`, `state`, `entity`                                                                                                                         | Não                                        |
| `block_pick`         | Um jogador no modo criativo escolhe um bloco com o botão do meio                                                                                                                                                                                                                           | `rdpl`, `pos`, `state`, `item`, `player`                                                                                                                 | Não                                        |
| `item_consume`       | Um jogador termina de usar um item, como comer ou beber                                                                                                                                                                                                                                    | `rdpl`, `player`, `item`, `phase` (`"start"` ou `"finish"`)                                                                                              | Sim, em `start`                            |
| `item_craft`         | Um jogador tira um item fabricado ou fundido de uma grade de criação ou de uma fornalha                                                                                                                                                                                                    | `rdpl`, `player`, `item`, `source` (`"craft"` ou `"smelt"`)                                                                                              | Não                                        |
| `item_pickup`        | Um jogador pega um item largado                                                                                                                                                                                                                                                            | `rdpl`, `player`, `item`, `phase` (`"before"` ou `"after"`)                                                                                              | Sim, em `before`                           |
| `item_toss`          | Um jogador larga um item                                                                                                                                                                                                                                                                   | `rdpl`, `player`, `item`                                                                                                                                 | Sim                                        |
| `block_harvest`      | Um jogador colhe uma plantação madura com clique direito, veja Colheita com clique direito                                                                                                                                                                                                 | `rdpl`, `pos`, `state` (a plantação antes de ser colhida), `player`, `fortune`, `replant`                                                                | Não                                        |
| `trade`              | Um jogador completa uma troca com um aldeão                                                                                                                                                                                                                                                | `rdpl`, `entity` (o aldeão), `player`, `item` (o que o jogador recebeu), `bought`, `boughtSecond`, `sold` (pilhas de itens da troca)                     | Não                                        |
| `weight_tier`        | O peso carregado de um jogador passa para outra faixa da regra de pesos de itens, ou sai de todas as faixas                                                                                                                                                                                | `rdpl`, `player`, `from`, `to` (números das faixas contados a partir de `0`, `-1` para nenhuma faixa)                                                    | Não                                        |
| `structure_place`    | Uma estrutura de um pacote é escrita no mundo: um mapa de estrutura, uma masmorra ou um lote de vila. Dispara uma vez para cada estrutura, no chunk que contém a origem dela, e roda enquanto o mundo é gerado                                                                             | `rdpl`, `pos` (a origem da estrutura), `id` (a chave da estrutura), `dimension`                                                                          | Não                                        |
| `structure_respawn`  | Uma estrutura que reaparece foi reiniciada (sua regra `respawn` rodou)                                                                                                                                                                                                                     | `rdpl`, `pos` (a origem da estrutura), `id` (a chave da estrutura), `dimension`                                                                          | Não                                        |
| `raid_start`         | Um ataque começa, sem jogador                                                                                                                                                                                                                                                              | `rdpl`, `raid` (o id do ataque), `waves` (quantas ondas ele tem)                                                                                         | Não                                        |
| `raid_wave`          | Uma onda de um ataque chega, sem jogador                                                                                                                                                                                                                                                   | `rdpl`, `raid`, `wave` (a onda que chegou), `waves`                                                                                                      | Não                                        |
| `raid_end`           | Um ataque termina, vencido ou perdido, sem jogador                                                                                                                                                                                                                                         | `rdpl`, `raid`, `wave`, `waves`, `won` (`true` para uma vitória)                                                                                         | Não                                        |
| `dialog_pick`        | Um jogador escolhe uma resposta, depois que os `sets`, `runs`, `card` e `loot` dela rodaram, antes de a conversa passar para o próximo nó                                                                                                                                                  | `rdpl`, `dialog`, `node`, `reply` (o número escolhido), `text` (o texto da resposta)                                                                     | Não                                        |
| `dialog_end`         | Uma conversa termina, depois que a função `closes` dela roda                                                                                                                                                                                                                               | `rdpl`, `dialog`, `node`                                                                                                                                 | Não                                        |
| `environment_change` | Um ambiente liga ou desliga em uma dimensão, por comando ou por estação. Carregar um mundo salvo nunca o dispara                                                                                                                                                                           | `rdpl`, `dimension`, `environment` (o primeiro ambiente que ligou, ou vazio), `entered` e `left` (listas de nomes), `pos` (o ponto de spawn da dimensão) | Não                                        |
| `dice_roll`          | Uma rolagem de `/rdplserver game` ou de um item que `rolls` é anunciada, depois das regras de carta dela                                                                                                                                                                                   | `rdpl`, `pos`, `player` (nenhum para o console ou um bloco de comando), `what`, `total`                                                                  | Não                                        |
| `key_press`          | Um jogador aperta um atalho de um pacote, depois que o `runs` do atalho começou. O `cooldown` do atalho é checado antes, então um aperto durante ele não dispara nada. Veja Arquivos de atalho                                                                                             | `rdpl`, `player`, `keybind` (o id do atalho)                                                                                                             | Não                                        |
| `stage_change`       | Um estágio é adicionado a um jogador ou removido dele, por um comando, um script ou outro mod, nos estágios de tag do pacote ou no GameStages quando ele está presente. Dispara uma vez para cada mudança real: adicionar um estágio que o jogador já tem não dispara nada                 | `rdpl`, `player`, `stage` (o nome do estágio), `change` (`"added"` ou `"removed"`), `added` (`true` para um estágio adicionado)                          | Não                                        |
| `air_click`          | Um jogador clica com o botão esquerdo no vazio: o braço balança sem bloco nem entidade atingidos. Dispara só para a mão principal, nunca quando o mesmo tick atingiu uma entidade ou um bloco, nunca quando o servidor encontra um bloco no alcance do jogador, e nunca para um espectador | `rdpl`, `player`, `hand`, `button` (`"left"`)                                                                                                            | Não                                        |
| `claim_enter`        | Um jogador entra em uma claim                                                                                                                                                                                                                                                              | `rdpl`, `player`, `claim`                                                                                                                                | Não                                        |
| `claim_leave`        | Um jogador sai de uma claim                                                                                                                                                                                                                                                                | `rdpl`, `player`, `claim`                                                                                                                                | Não                                        |
| `claim_denied`       | Uma claim impede um jogador                                                                                                                                                                                                                                                                | `rdpl`, `player`, `claim`                                                                                                                                | Não                                        |
| `zone_denied`        | Uma regra de zona impede um jogador. Filtros: `zone`                                                                                                                                                                                                                                       | `rdpl`, `player`, `zone`                                                                                                                                 | Não                                        |
| `item_lock_hit`      | Uma trava de item impede um jogador. Filtros: `lock`                                                                                                                                                                                                                                       | `rdpl`, `player`, `lock`, `item` (a pilha travada)                                                                                                       | Não                                        |
| `carry_pickup`       | Um jogador pega um bloco para carregá-lo                                                                                                                                                                                                                                                   | `rdpl`, `player`, `item` (o bloco)                                                                                                                       | Não                                        |
| `carry_putdown`      | Um jogador coloca no chão um bloco que carregava                                                                                                                                                                                                                                           | `rdpl`, `player`, `item` (o bloco)                                                                                                                       | Não                                        |
| `soulbound_keep`     | Um jogador mantém um item vinculado à alma                                                                                                                                                                                                                                                 | `rdpl`, `player`, `slot`, `item`                                                                                                                         | Não                                        |
| `sleep_start`        | Um jogador vai dormir                                                                                                                                                                                                                                                                      | `rdpl`, `player`                                                                                                                                         | Não                                        |
| `sleep_end`          | Um jogador acorda                                                                                                                                                                                                                                                                          | `rdpl`, `player`                                                                                                                                         | Não                                        |
| `first_join`         | Um jogador entra pela primeira vez                                                                                                                                                                                                                                                         | `rdpl`, `player`                                                                                                                                         | Não                                        |
| `data_change`        | Um valor de dados muda. Filtros: `data`                                                                                                                                                                                                                                                    | `rdpl`, `player`, `data`                                                                                                                                 | Não                                        |
| `gate_spent`         | Uma passagem é gasta. Filtros: `gate`                                                                                                                                                                                                                                                      | `rdpl`, `player`, `gate`                                                                                                                                 | Não                                        |
| `biome_enter`        | Um jogador entra em um bioma                                                                                                                                                                                                                                                               | `rdpl`, `player`, `biome`                                                                                                                                | Não                                        |
| `structure_enter`    | Um jogador entra em uma estrutura                                                                                                                                                                                                                                                          | `rdpl`, `player`, `structure`                                                                                                                            | Não                                        |
| `cave_region_enter`  | Um jogador entra em uma região de caverna                                                                                                                                                                                                                                                  | `rdpl`, `player`, `region`                                                                                                                               | Não                                        |
| `portway_refused`    | Uma viagem por portway é recusada. Filtros: `portway`, `network`                                                                                                                                                                                                                           | `rdpl`, `player`, `portway`, `network`, `reason`                                                                                                         | Não                                        |
| `portway_arrive`     | Um jogador chega por um portway. Filtros: `portway`, `network`                                                                                                                                                                                                                             | `rdpl`, `player`, `portway`, `network`, `reason`                                                                                                         | Não                                        |
| `turn_start`         | Um turno começa, sem jogador. Filtros: `group`                                                                                                                                                                                                                                             | `rdpl`, `group`                                                                                                                                          | Não                                        |
| `turn_end`           | Um turno termina, sem jogador. Filtros: `group`                                                                                                                                                                                                                                            | `rdpl`, `group`                                                                                                                                          | Não                                        |
| `season_change`      | A estação muda, sem jogador                                                                                                                                                                                                                                                                | `rdpl`, `season`, `from`, `to`                                                                                                                           | Não                                        |
| `craft_denied`       | Um jogador é impedido de fabricar                                                                                                                                                                                                                                                          | `rdpl`, `player`, `rule`, `output`                                                                                                                       | Não                                        |

Um script cujo valor final é o texto `"cancel"` cancela o evento, nos eventos que a tabela marca. `item_consume` e `item_pickup` são a exceção: cada um dispara duas vezes, distinguidas por `phase`. Uma entrada com `cancel` ou `denyCancels` roda em `start` ou `before`, e toda outra entrada roda em `finish` ou `after`, então um script que só devolve `"cancel"` não cancela esses dois. Se uma regra de zona ou outro mod já cancelou um evento, nenhum script o vê. `entity_despawn` não dispara para mortes, descarregamento de chunks nem `/kill`.

Todo evento que tem chaves de filtro lê `dimension`, `biomes`, `caveRegions`, `structure`, `season` e `claim`, e também `team` e `rank` quando um jogador ou uma entidade pode estar envolvido. Há duas exceções:

- `level_tick`, `environment_change` e `season_change` leem apenas `dimension` e `season`.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` e os eventos `pack:` não leem nenhum.

`rank` recebe a chave de uma definição de faixa, ou uma lista de chaves, e casa quando a entidade do evento tem uma dessas faixas. Uma chave sem namespace assume o namespace do arquivo do pacote em que está o filtro. Eventos cuja entidade não tem faixa nunca casam com um filtro de `rank`. `rdpl.rank(entity)` dá a um script a mesma chave como texto, ou uma string vazia para uma entidade sem faixa. A faixa de um mob é sorteada quando ele entra no mundo, e `entity_spawn` roda depois disso, então `rdpl.rank(entity)` já responde em um script de `entity_spawn`.

Se o filtro tem uma chave que o evento não lê, a entrada é pulada, e o log diz `the <event> event does not read the filter key '<key>', skipping the entry`.

Mais sobre estes eventos:

- `entity` aceita ids e os tipos `#monster`, `#creature`, `#ambient`, `#water_creature` e `#skeleton`.
- Em `loot_drop`, `entity` é o mob que morreu e `item` é o item que o seu assassino segura. Em `entity_travel`, `entity` é a entidade que viaja.
- `loot_roll` dispara uma vez para cada sorteio de uma tabela de saque, depois que os drops de itens desativados são removidos. Dispara para toda tabela de saque, a de morte de um mob inclusive, então a morte de um mob dispara `loot_drop` e `loot_roll`. `entity` é o mob a que a tabela pertence, e fica vazio para um baú. `player` é o jogador que matou o mob ou abriu o baú, e fica vazio quando nenhum jogador causou o sorteio, como com um funil ou um comando. `pos` é a posição do mob, senão a do jogador, senão a origem do mundo.
- `table` e `targetType` aceitam um valor ou uma lista. `table` casa com o id completo (`shrine:chests/vault`) ou com o id sem o seu namespace (`chests/vault`). `targetType` é `chest` para um caminho que começa com `chests/`, `block` para `blocks/`, `entity` para `entities/`, `fishing` para `gameplay/fishing` e `other` para qualquer outro caminho.
- Um script `loot_roll` não dispara de novo para um sorteio que os seus próprios comandos causam.
- `player_tick` e `server_tick` rodam a cada 20 ticks, a menos que `every` diga outra coisa.
- `server_tick` roda uma vez para o servidor, no relógio da overworld, e não tem jogador.
- `detector_change` dispara no fim do tick do mundo, depois que o estado `powered` do bloco mudou. `state` é o estado do detector depois da troca e `powered` é o novo valor. Ele não tem jogador e não pode ser cancelado, então uma carta ou conversa em `runs` precisa de um `runsFor` de `everyone`, `dimension` ou `claim`. Um detector colocado ao lado de energia não dispara pela energia que ele já tinha.

Um script de um dos tipos de evento novos que falha ou passa do limite de tempo é desligado até o próximo recarregamento, e o log diz `Script <name> is turned off until the next reload`. Scripts dos outros eventos continuam rodando.

Os tipos novos:

```json
{
  "event": "entity_death",
  "filter": { "entity": "#monster", "dimension": "0" },
  "script": "rdpl.actionbar('A monster died at ' + pos.getX() + ' ' + pos.getZ());"
}
```

```json
{
  "event": "rocket_launch",
  "filter": { "dimension": "0", "entity": "galacticraftcore:rocket_t1" },
  "script": "to == 5 ? 'cancel' : 'go';"
}
```

- `map_reset` dispara uma vez, na overworld, quando um reset de mapa termina; `swept` é o número de entidades que o reset removeu. Não tem `entity` nem `player`.
- `gate_open` dispara quando um portão abre para um jogador, o que também acontece quando uma carta ou um comando o abre; `gate` é a chave do portão. `gate_unlock` dispara no mesmo momento; `gate_refused` dispara sempre que um portão faz um jogador voltar, vindo de um portal, de uma passagem ou de uma melhoria de contêiner.
- `portal_lit` e `portal_travel` nomeiam o bloco de portal em `portal`, `portway_activate` e `portway_travel` o bloco de passagem em `portway` e a `network` dele; `portway_travel` também define `from` como a passagem de onde sai, vazio para um item, e `to` como a que ele leva; e `container_open` o bloco de contêiner em `container`. Cada um lê as chaves de filtro `dimension`, `entity`, `item`, `rank`, `biomes` e `caveRegions`, mais a chave do próprio nome: `gate` para `gate_open`, `gate_unlock` e `gate_refused`, `portal`, `portway` ou `container`. O valor é um id, um caminho simples como `ember_portal`, ou uma lista deles.

```json
{
  "event": "container_open",
  "filter": { "container": "mypack:vault" },
  "script": "if (!rdpl.gate('mypack:ember').open()) { rdpl.actionbar('The vault is sealed'); 'cancel'; }"
}
```

- `firework_burst` dispara quando um foguete de um item com `firework` explode; `firework` é o nome do item e `pos` a posição do bloco da explosão. Não tem `player`.
- `card_show` dispara depois que uma regra de carta mostrou a carta a um jogador; `card` é a chave da regra.
- `board_move` dispara depois que uma jogada é feita, antes de um jogo que ela encerra ser fechado; `from` e `to` são as casas em texto, como `e2`; `player` é o primeiro jogador online que tem o lado que jogou, e fica vazio quando o computador jogou. `board_end` dispara quando o resultado é definido; não tem `player`. Ambos colocam `pos` na posição inicial do tabuleiro.
- `bell_ring` dispara no servidor logo antes de o sino de um pacote tocar, seja porque um jogador clicou nele, um projétil o atingiu ou um redstone o energizou. `pos` e `state` são os do sino, `player` é o jogador que clicou nele e fica vazio para projétil ou redstone, e `"cancel"` deixa o sino mudo. Ele lê o filtro `block`, além de `dimension`.
- Um `projectile_hit` cancelado deixa o projétil voando: ele não é removido, não causa dano e não fica preso. A entrada roda uma vez para cada entidade ou bloco que o projétil atravessa, e os ticks seguintes dentro do mesmo alvo são cancelados sem rodar a entrada de novo. Uma parede grossa faz a entrada rodar uma vez para cada bloco que o projétil cruza.

```json
{
  "event": "bell_ring",
  "filter": { "block": "mypack:town_bell" },
  "script": "'cancel';"
}
```

- `hearts_change` dispara depois que uma recompensa ou perda de corações foi concedida e os corações foram aplicados; `reward` é o `id` da entrada e `loss` é `true` para uma perda. Ele lê as chaves de filtro `dimension`, `entity`, `item`, `rank`, `biomes` e `caveRegions`, assim como `player_downed`, `player_revived` e `exposure_level`.
- `player_downed` dispara depois das regras de carta de um jogador que caiu; `by` é a entidade que deu o golpe, vazio quando não houve nenhuma. `player_revived` dispara depois que um companheiro de equipe reviveu um jogador; `by` é quem reviveu.
- `exposure_level` dispara depois das cartas quando o nível de um jogador em um perigo muda; `hazard` é o nome do arquivo do perigo, `from` e `to` são os níveis antigo e novo, e `0` significa sem exposição. Não dispara na primeira leitura depois que um jogador entra.
- `round_start` dispara uma vez, na overworld, quando uma rodada abre, antes das cartas de `round_start`. `round_end` dispara uma vez, na overworld, quando o objetivo de uma rodada termina, antes das cartas de `round_end`; `objective` é o nome do objetivo e `winner` o nome exibido do vencedor, vazio quando a rodada não tem nenhum. Nenhum dos dois tem `entity` nem `player`, e nenhum lê uma chave de filtro.
- `team_join` e `team_leave` disparam depois das cartas `team_joined` e `team_left`, para um jogador que está online; `team` é o nome da equipe e `teamName` o nome pelo qual ela aparece. Mudar de uma equipe para outra dispara `team_leave` e depois `team_join`. `intro_done` dispara depois que um jogador termina a introdução do mundo, uma vez por exibição. Os três leem as chaves de filtro `dimension`, `entity`, `item`, `rank`, `biomes` e `caveRegions`.

```json
{
  "event": "hearts_change",
  "script": "if (reward == 'brave' && !loss) { rdpl.actionbar('Hearts now ' + rdpl.hearts()); }"
}
```

- `dice_roll` dispara para toda rolagem que nomeia o que foi rolado: `coin`, uma notação como `2d6`, um dado do pacote ou um baralho. `what` é esse nome, com a notação escrita por extenso do jeito que a chave de carta `roll` a lê, e `total` é o número a que a rolagem chegou (um baralho dá a posição da carta tirada no baralho, contando a partir de 1). Rolagens que escolhem um jogador, uma equipe ou o vencedor de um desempate não disparam nada. Ele lê `dimension`, `entity`, `item` e `rank`.
- `order_done` dispara quando uma ordem de trabalho é cumprida, uma vez para cada jogador que ela recompensa, depois das próprias recompensas da ordem; `sign` é a palavra `sign` da ordem, vazia quando ela não tem uma.
- `player_logout` dispara quando um jogador sai do servidor. `player_respawn` dispara depois que um jogador renasceu ou voltou do End.
- `player_death` dispara quando um jogador morre e `entity_death` quando qualquer outra entidade viva morre, ambos antes dos drops. Eles têm `attacker` e `damageType`, como `entity_hurt`. `"cancel"` interrompe um `entity_death`, com `saveHealth` definindo a vida com que a entidade fica, e não faz nada para `player_death`. `entity` é a que morreu.
- `block_interact` dispara no servidor quando um jogador clica com o botão direito em um bloco, uma vez por mão. Tem `state`, `facing` (a face clicada, como texto) e `hand`, e `"cancel"` cancela o clique. Ele lê o filtro `block`, além de `dimension`, `entity` e `item`.
- `entity_hurt` também recebe `hurt`. `hurt.getAmount()` é o dano e `hurt.setAmount(value)` o troca por um número igual ou maior que zero. Ambos são o dano antes da armadura, então armadura e encantamentos ainda reduzem o que a entidade realmente sofre; zero cancela o dano do golpe.
- `loot_drop` limpa todos os drops do mob quando o script devolve `"cancel"`.
- `block_break` recebe `drops`, um objeto com `drops.clear()`, que remove todos os drops do bloco, e `drops.add(item, count)`, que adiciona uma pilha de no máximo 32 a cada quebra. Ele só muda os drops quando o bloco solta itens e a quebra não foi cancelada.

`drops`, em `loot_drop`, é a lista de drops do mob. `drops.size()` devolve o número de pilhas, `drops.stack(index)` devolve a pilha de um índice, `drops.remove(index)` remove uma pilha, `drops.clear()` remove todas, e `drops.add(item, count)` adiciona uma pilha que aparece onde o mob morreu. Um script pode adicionar no máximo 32 pilhas por morte. Adicionar mais interrompe o script com `A loot_drop script can add at most 32 stacks`. Um item desconhecido ou uma quantidade abaixo de 1 o interrompe com `Unknown item`. Ambos são erros de script como quaisquer outros.

`drops`, em `loot_roll`, é a lista que a tabela sorteou, e tem os mesmos métodos. O limite de 32 pilhas vale por sorteio, e o erro diz `A loot_roll script can add at most 32 stacks`.

`mod_event` deixa um script escutar um evento de outro mod, ou de um evento do próprio jogo, pelo nome da classe. Coloque o nome completo da classe em `class`. O log informa e ignora a entrada nestes casos:

- `class` falta: `a mod_event needs a class`.
- A classe não existe: `the class <name> was not found`.
- A classe não é uma classe de evento que pode ser escutada: `the class <name> is not a Forge event`.
- `bus` nomeia um barramento desconhecido: `the bus <bus> is not known, use one of forge, terrain_gen, ore_gen, ignoring it`.
- A classe é abstrata e `subclasses` não é `true`: `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`.

O Forge posta a maioria dos eventos no barramento `forge`, que é o padrão. Alguns eventos de geração de mundo em `net.minecraftforge.event.terraingen` ficam em barramentos próprios. Em `terrain_gen`: `InitNoiseGensEvent`, `InitMapGenEvent`, `PopulateChunkEvent$Populate`, `DecorateBiomeEvent$Decorate`, `SaplingGrowTreeEvent`, `WorldTypeEvent$BiomeSize`, `WorldTypeEvent$InitBiomeGens`, `BiomeEvent$GetVillageBlockID` e `BiomeEvent$CreateDecorator`. Em `ore_gen`: `OreGenEvent$Pre`, `OreGenEvent$Post` e `OreGenEvent$GenerateMinable`. Os demais eventos desse pacote, como `PopulateChunkEvent$Pre` e `DecorateBiomeEvent$Post`, continuam em `forge`. Uma entrada cuja classe é postada em outro barramento que não o seu `bus` é mantida, e o log avisa `<name> is posted on the <its bus> bus, never on the <bus> bus, so this entry never runs; set "bus": "<its bus>"`. Toda entrada mantida registra a linha `mod_event hears <name> on the <bus> bus`, para que o log mostre o que cada entrada escuta.

Só conta essa classe exata, a menos que `subclasses` seja `true`. Com ele, um evento de qualquer classe que estende `class` também dispara o script, e a linha do log termina com `, and every event that extends it`. O script roda só na thread do servidor, no mundo da entidade ou do evento, ou na overworld quando o evento não tem nenhum dos dois. Um evento da mesma classe que o próprio script causa não o roda de novo. O script recebe `rdpl`, `event` (o objeto do evento) e `player` (o jogador a que o evento se refere, ou `null`). Para uma atualização de bigorna (`net.minecraftforge.event.AnvilUpdateEvent`), esse é o jogador na bigorna, e o script roda na dimensão desse jogador. Para um evento de nível de encantamento (`net.minecraftforge.event.enchanting.EnchantmentLevelSetEvent`), o script roda na dimensão da mesa, `pos` é a mesa, e `player` é o jogador mais próximo a até 8 blocos dela, ou `null`. O `filter` de um `mod_event` aceita `dimension`, e `rank` para a entidade a que o evento se refere. `every` e as outras chaves funcionam como em qualquer evento. Um resultado `"cancel"` cancela o evento, se ele puder ser cancelado.

#### Hooks fora do barramento do carregador

Alguns mods mantêm o próprio barramento de eventos e nunca publicam no Forge. Uma entrada `mod_event` com `hook` em vez de `class` registra um ouvinte nesse barramento, por meio de um método que o mod oferece para isso, e roda o script toda vez que o mod chama o ouvinte.

```json
{
  "event": "mod_event",
  "hook": { "class": "mymod.api.MyBus", "field": "INSTANCE", "method": "register" },
  "script": "rdpl.runCommand('say ' + args[0]);"
}
```

| Chave    | Obrigatória | Valor | O que faz                                                                                                                                                                  |
| -------- | ----------- | ----- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `class`  | sim         | texto | O nome completo da classe que tem o método, ou a classe que tem `field`                                                                                                    |
| `field`  | não         | texto | Um campo estático de `class` cujo valor é o objeto em que o método é chamado. Omita quando o método é estático                                                             |
| `method` | sim         | texto | O método que recebe o ouvinte. Deve receber exatamente um parâmetro, e esse parâmetro deve ser uma interface. Dê o nome de um entre vários overloads como `register(Type)` |

A entrada usa `hook` ou `class`, nunca os dois, e `hook` só é lido em um `mod_event`. `every`, `filter` com `dimension` e `rank`, e as demais chaves funcionam como em qualquer `mod_event`. O script recebe `args`, a lista dos argumentos que o mod passou ao ouvinte, e `rdpl`. Ele também recebe `player` quando um dos argumentos é um jogador. Um resultado `"cancel"` só é devolvido ao mod quando o método do ouvinte devolve um booleano.

Quando o mod chama o ouvinte na thread do servidor, o script roda na hora. Uma chamada vinda da thread principal do cliente é descartada. Uma chamada de qualquer outra thread enquanto um servidor roda entra em uma fila de 256, que o próximo tick do servidor começa a executar, e o mod recebe o valor zero na hora. Quando a fila está cheia, as novas chamadas são descartadas. Sem servidor rodando, a chamada é descartada.

Uma classe que ainda não foi carregada, ou um campo que ainda não tem valor antes de o servidor iniciar, não é erro: a entrada espera e é tentada mais uma vez quando o servidor inicia. Em um recarregamento depois que o servidor já iniciou, o mesmo caso é recusado na hora. Um recarregamento não registra um segundo ouvinte para um hook que já tem um.

| Caso                                        | Linha                                                                                                          |
| ------------------------------------------- | -------------------------------------------------------------------------------------------------------------- |
| Não está pronto antes de o servidor iniciar | `<id>: mod_event hook <key> is not ready yet, trying again when the server has started`                        |
| Ouvinte registrado, só na primeira vez      | `<id>: mod_event hook registered one listener through <key>`                                                   |
| Entrada carregada, a cada carregamento      | `<id>: mod_event hook <key> runs its script when the mod calls the listener`                                   |
| Classe ausente                              | `<id>: hook class <class> was not found, ignoring it`                                                          |
| Campo ausente                               | `<id>: hook field <field> was not found in <class>, ignoring it`                                               |
| Campo ilegível                              | `<id>: hook field <field> could not be read: <error>, ignoring it`                                             |
| Campo vazio                                 | `<id>: hook field <field> of <class> has no value, ignoring it`                                                |
| Método ausente                              | `<id>: hook method <method> was not found in <class>, ignoring it`                                             |
| Vários overloads                            | `<id>: hook method <method> has <n> overloads in <class>, name one as <method>(Type), ignoring it`             |
| Não estático, sem campo                     | `<id>: hook method <method> is not static and the hook names no field, ignoring it`                            |
| Contagem de parâmetros errada               | `<id>: hook method <method> must take exactly one parameter, it takes <n>, ignoring it`                        |
| Parâmetro não é interface                   | `<id>: hook refused: <class>.<method> takes <type>, which is not an interface, ignoring it`                    |
| A chamada do mod falhou                     | `<id>: the mod_event hook call <key> failed: <error>`                                                          |
| `hook` em outro tipo de evento              | `<id>: hook is only read for a mod_event, ignoring the entry`                                                  |
| `hook` e `class` juntos                     | `<id>: a mod_event takes a class or a hook, not both, ignoring it`                                             |
| `class` ou `method` ausente                 | `<id>: a hook needs a class and a method, ignoring it`                                                         |
| Fila cheia                                  | `Script hooks: 256 calls are already waiting for the server thread, dropping the new ones`, uma vez por rajada |

Nessas linhas, `<id>` é o namespace do pacote e o arquivo da entrada, e `<key>` é a classe, o campo, se houver, e o método escritos como `class.field#method`, como `mymod.api.MyBus.INSTANCE#register`.

#### Mensagens de um cliente

Um script de cliente envia uma mensagem ao servidor com `rdpl.send(nome, valores)`, e uma entrada de evento de script chamada `pack:<nome>` com `"from": "client"` a recebe. O servidor só escuta o que a entrada aceita.

```json
{
  "event": "pack:mypack:cast",
  "from": "client",
  "accepts": { "spell": ["fire", "ice"], "power": { "min": 1, "max": 5 }, "note": { "length": 40 } },
  "every": 10,
  "script": "rdpl.actionbar(player.getName() + ' cast ' + message.spell + ' at ' + message.power);"
}
```

No cliente, `rdpl.send("mypack:cast", { spell: "fire", power: 3, note: "go" })` a envia. O nome é `<namespace>:<path>` em minúsculas, e o `event` da entrada é `pack:` seguido desse nome.

| Chave     | Obrigatória     | Valor                | Padrão   | O que faz                                                                                                                                                                                                                                                                                                                                                                                                            |
| --------- | --------------- | -------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`    | não             | `server` ou `client` | `server` | `client` faz a entrada ouvir mensagens de clientes, e só essas: um evento `pack:` que um script do servidor emite nunca chega a ela. Só é lido para um evento `pack:`. Qualquer outro valor é registrado no log e a entrada é ignorada                                                                                                                                                                               |
| `accepts` | `from` `client` | objeto               | nenhum   | Os valores que a mensagem pode conter, uma regra por nome. Uma lista são os textos ou números permitidos. `{ "min": 1, "max": 5 }` é um número nesse intervalo. `{ "length": 40 }` é um texto com no máximo essa quantidade de caracteres. Cada valor nomeado precisa estar presente, e qualquer outro valor descarta a mensagem inteira. Só é lido para uma entrada `from` `client`, e sem ele a entrada é ignorada |
| `every`   | não             | ticks inteiros       | `1`      | Para uma entrada `from` `client`, o menor tempo entre duas mensagens desse nome de um mesmo jogador. Uma mensagem antes disso é descartada, sem registro no log                                                                                                                                                                                                                                                      |

A entrada de script roda no servidor para o jogador que enviou. Ela recebe `rdpl`, `player`, `pos` (o bloco em que o jogador está) e `message`, um objeto com os valores verificados. Eles nunca são espalhados pelos outros nomes, então um cliente não pode sobrescrever `rdpl` ou `player`. Os `runs`, `when`, `cancel` e `deny` da entrada funcionam como em qualquer outra entrada.

Uma mensagem tem um objeto simples de texto, números e `true` ou `false`, de no máximo 2048 bytes de JSON, sob um nome de até 96 caracteres. `rdpl.send` recusa um nome inválido, um valor aninhado ou texto demais como erro de script e não envia nada. O servidor descarta uma mensagem sem entrada correspondente, uma que as regras de `accepts` não aprovam, ou uma malformada ou grande demais. Um descarte é registrado uma vez por nome e motivo até o próximo recarregamento:

`Client message '<name>' from <player> dropped: <reason>`

em que o motivo é `no entry`, `not accepted` ou `malformed`. Uma entrada com `from` desconhecido, um `from` `client` sem `accepts` ou um nome que não é `pack:`, ou um `accepts` em uma entrada que não é `from` `client`, é registrada no log e ignorada. Uma regra ruim em `accepts` também faz a entrada ser ignorada.

### Arquivos de atalho

`<namespace>/keybinds/*.json` (cliente RDPL)

O nome do arquivo fica a seu critério, só a pasta importa, e vários arquivos se somam. Cada arquivo declara uma tecla. O cliente a adiciona à tela de controles, no grupo `category`.

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

Quando o jogador aperta a tecla, o cliente envia ao servidor só o id do atalho. O servidor então inicia o `runs` para esse jogador, se houver um, e dispara qualquer entrada `key_press` de script do atalho. Os dois esperam o `cooldown`, contado em ticks e checado no cliente e no servidor. O cliente só consegue dizer qual tecla declarada foi apertada, então um atalho não precisa de script no cliente nem de uma lista de valores aceitos.

O id do atalho é o namespace e o nome do arquivo sem `.json`, como `mypack:board`. Uma entrada `key_press` o nomeia com a chave de filtro `keybind`.

`command` dá aos clientes vanilla a mesma ação por meio de um comando do pacote: rodá-lo faz o que um aperto faz, com o mesmo cooldown, a mesma função e a mesma entrada `key_press`.

Um atalho é um recurso do cliente RDPL, como uma textura, então um cliente vanilla não recebe a tecla. Na 1.12.2, um atalho adicionado por um recarregamento de recursos aparece sem precisar reiniciar.

| Chave      | Obrigatória | Valor              | Padrão | O que faz                                                                                                                                                                                                                             |
| ---------- | ----------- | ------------------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | sim         | nome da tecla      | nenhum | Uma tecla que o jogo conhece, como `key.keyboard.g`. Um nome desconhecido é registrado no log e a tecla não é registrada                                                                                                              |
| `name`     | sim         | texto              | nenhum | O rótulo na tela de controles. Uma chave de idioma como `key.mypack.board` é traduzida ali; um texto simples aparece como escrito. Um nome com dois-pontos, ou um que outro atalho já usa, é registrado no log e o arquivo é ignorado |
| `category` | não         | texto              | `RDPL` | O grupo em que a tecla fica na tela de controles                                                                                                                                                                                      |
| `runs`     | não         | texto              | nenhum | Iniciado para o jogador num aperto, nas formas que o `runs` de um evento de script aceita: uma função, `card:<id>`, `dialog:<id>` ou `command:<linha>`                                                                                |
| `cooldown` | não         | int, ticks         | `0`    | O menor tempo entre dois apertos desta tecla. Um valor abaixo de `0` conta como `0`                                                                                                                                                   |
| `command`  | não         | nome em minúsculas | nenhum | Um comando do pacote com este nome, feito de letras minúsculas, dígitos e sublinhados. Precisa de um `runs` que seja uma função. Senão, o comando é registrado no log e descartado, e o atalho continua funcionando                   |
| `when`     | não         | objeto             | nenhum | As condições que todo outro arquivo aceita, como no `when` de uma conversa, verificadas no cliente antes de o aperto ser enviado. Também aceita `script` ou `scriptFile` com um resultado verdadeiro                                  |
| `requires` | não         | lista de textos    | nenhum | Ids de mods, namespaces de pacote ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                        |

Um arquivo sem `key` ou sem `name` é registrado no log e ignorado.

Um `when`, ou um `script` que devolve um resultado falso, é verificado no cliente antes de o aperto ser enviado, e uma condição não atendida não envia nada. Um `when` com uma chave só de servidor faz o arquivo inteiro ser ignorado. Um recarregamento com uma tecla padrão ou categoria alterada mantém a troca de tecla que o jogador fez. Uma tecla renomeada ou removida continua listada, mas não faz nada até um reinício. Um `name` duplicado é recusado com um erro.

### Arquivos de nome de mod

`<namespace>/mod_names/*.json` (cliente RDPL)

O nome do arquivo fica a seu critério, só a pasta é lida, e vários arquivos se somam. Cada arquivo renomeia um mod carregado: a sua entrada na lista de mods do Forge, e a linha de nome do mod que o JEI e o HWYLA mostram nas dicas dos itens, que lê o mesmo nome.

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| Chave         | Obrigatória  | Valor           | Padrão | O que faz                                                                                                      |
| ------------- | ------------ | --------------- | ------ | -------------------------------------------------------------------------------------------------------------- |
| `mod`         | sim          | id de mod       | nenhum | O mod a renomear. Um arquivo sem `mod` é registrado no log e ignorado                                          |
| `name`        | uma das duas | texto           | nenhum | O novo nome do mod                                                                                             |
| `description` | uma das duas | texto           | nenhum | A nova descrição do mod na lista de mods                                                                       |
| `requires`    | não          | lista de textos | nenhum | Ids de mods, namespaces de pacote ou opções `config:` que precisam estar presentes, como em qualquer definição |

Um arquivo precisa de pelo menos um de `name` e `description`. Um mod que não está carregado é ignorado com uma linha no log, e quando dois arquivos nomeiam o mesmo mod, o último substitui o anterior. Arquivos de nome de mod são um recurso do cliente RDPL, então ficam desligados quando a opção `vanillaClients` da configuração do servidor está ligada.

### Arquivos de HUD

`<namespace>/hud/*.json` (cliente RDPL)

O nome do arquivo fica a seu critério, só a pasta importa, e vários arquivos se somam. Cada arquivo desenha uma linha de partes no HUD do jogo. O cliente a desenha a partir dos valores sincronizados que o servidor envia, então um script do servidor que define um valor sincronizado move a barra. Nenhum script roda no cliente para isso, a menos que uma parte seja do tipo `script`, veja [Scripts de HUD](#scripts-de-hud).

```json
{
  "anchor": "top_right", "offset": [-8, 8],
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "icon", "texture": "mypack:textures/gui/mana.png" },
    { "type": "bar", "value": "{mana}", "max": "{mana_max}", "color": "#3366FF", "width": 80 },
    { "type": "text", "text": "{mana} / {mana_max}" }
  ]
}
```

As partes ficam numa linha só, da esquerda para a direita, com um pequeno espaço entre elas. Um `line` não ocupa espaço nessa linha. O `x` e o `y` de cada parte a movem a partir do seu lugar. O `offset` do arquivo move a linha inteira a partir da sua âncora. Uma parte que não serve é registrada no log e pulada, e um arquivo sem nenhuma parte utilizável é registrado e ignorado.

Em `value` e `max`, um `{name}` que é o valor inteiro lê o número sincronizado de mesmo nome. Em `text`, `{name}` é trocado pelo valor sincronizado, e `{name|reserva}` mostra a reserva enquanto nada estiver definido.

Estes valores são embutidos, e uma parte os lê pelo nome em `value`, `max` e `text`, como um valor sincronizado. As chaves `show` do arquivo não os veem:

| Nome            | Valor                                                                                                         |
| --------------- | ------------------------------------------------------------------------------------------------------------- |
| `weight`        | O peso carregado, pela regra de pesos de itens, como a barra de peso o conta                                  |
| `weight_max`    | O limite de peso do jogador, com os bônus incluídos                                                           |
| `season`        | O nome da estação atual, como texto                                                                           |
| `day`           | A contagem de dias do mundo                                                                                   |
| `hunger`        | O nível de comida do jogador, de 0 a 20                                                                       |
| `screen_width`  | A largura da tela em pixels na escala da GUI                                                                  |
| `screen_height` | A altura da tela em pixels na escala da GUI                                                                   |
| `mouse_x`       | A posição horizontal do mouse em pixels na escala da GUI. Sem tela aberta, o mouse lê o centro da tela        |
| `mouse_y`       | A posição vertical do mouse em pixels na escala da GUI, contada do topo. Sem tela aberta, lê o centro da tela |

Um valor sincronizado com o mesmo nome nunca aparece: o embutido vence.

Chaves do arquivo:

| Chave      | Obrigatória | Valor                                                                                                | Padrão          | O que faz                                                                                               |
| ---------- | ----------- | ---------------------------------------------------------------------------------------------------- | --------------- | ------------------------------------------------------------------------------------------------------- |
| `requires` | não         | lista de textos                                                                                      | nenhum          | Ids de mods, namespaces de pacote ou opções `config:` que precisam estar presentes                      |
| `anchor`   | não         | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` ou `bottom_right` | `top_left`      | Onde a linha fica na tela. Qualquer outro valor é registrado no log e o arquivo é ignorado              |
| `offset`   | não         | `[x, y]`, dois números inteiros                                                                      | `[0, 0]`        | Move a linha a partir da âncora, em pixels. Outra quantidade é registrada no log e o arquivo é ignorado |
| `show`     | não         | objeto                                                                                               | sempre mostrado | Quando a linha aparece, com as chaves de exibição abaixo                                                |
| `parts`    | sim         | lista de objetos                                                                                     | nenhum          | As partes, desenhadas da esquerda para a direita. Veja as chaves de parte abaixo                        |

Chaves de exibição. Sem `show` a linha é sempre mostrada, e cada chave é testada quando a linha é desenhada:

| Chave      | Obrigatória | Valor                                    | Padrão | O que faz                                                                                                                                                 |
| ---------- | ----------- | ---------------------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `synced`   | não         | nome de valor sincronizado               | nenhum | O valor sincronizado que as chaves abaixo testam. Sem `synced` elas não testam nada                                                                       |
| `is`       | não         | texto, número ou verdadeiro/falso        | nenhum | Com `synced`: o valor precisa ser igual a este                                                                                                            |
| `isNot`    | não         | texto, número ou verdadeiro/falso        | nenhum | Com `synced`: o valor não pode ser igual a este                                                                                                           |
| `atLeast`  | não         | número                                   | nenhum | Com `synced`: o valor precisa ser um número igual ou acima deste                                                                                          |
| `atMost`   | não         | número                                   | nenhum | Com `synced`: o valor precisa ser um número igual ou abaixo deste                                                                                         |
| `above`    | não         | número                                   | nenhum | Com `synced`: o valor precisa ser um número estritamente acima deste                                                                                      |
| `below`    | não         | número                                   | nenhum | Com `synced`: o valor precisa ser um número estritamente abaixo deste                                                                                     |
| `set`      | não         | booleano                                 | `true` | Com `synced`: `true` exige o valor definido, inclusive por um padrão. `false` mostra a linha só enquanto o valor não estiver definido                     |
| `data`     | não         | uma verificação, ou uma lista delas      | nenhum | Verificações como na seção de dados sincronizados; todas precisam valer                                                                                   |
| `stage`    | não         | nome de estágio, ou uma lista            | nenhum | Mostrado só enquanto o cliente tiver todos os estágios listados                                                                                           |
| `notStage` | não         | nome de estágio, ou uma lista            | nenhum | Escondido enquanto o cliente tiver qualquer um dos estágios listados                                                                                      |
| `holds`    | não         | id de item, tag `#`, ou `*`              | nenhum | Mostrado só enquanto a mão principal ou a secundária segura um item que combine                                                                           |
| `screen`   | não         | `none`, `any`, ou nome de classe de tela | `any`  | `none` mostra só sem tela aberta, `any` só com uma tela aberta. Um nome de classe, como `GuiInventory`, casa com essa tela, sem diferenciar maiúsculas    |
| `when`     | não         | objeto                                   | nenhum | Condições como em [Eventos do cliente](#eventos-do-cliente). Uma chave só de servidor registra um erro e é ignorada, e as outras chaves continuam valendo |

Chaves de parte. Toda parte recebe `type` (obrigatória), `x`, `y` (números inteiros, padrão `0`) e `alpha` (de 0 a 1, padrão `1`):

| Chave       | Usada por                                | Valor                                                                      | Padrão                                                        | O que faz                                                                                                                          |
| ----------- | ---------------------------------------- | -------------------------------------------------------------------------- | ------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | toda parte                               | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line` ou `script` | nenhum                                                        | Qual parte desenhar. Outro valor é registrado no log e a parte é pulada. Uma parte `script` também recebe `script` ou `scriptFile` |
| `text`      | `text`                                   | texto com `{name}` ou `{name\|reserva}`                                    | vazio                                                         | O texto desenhado. A largura é medida pelo próprio texto                                                                           |
| `texture`   | `icon` obrigatória, `rectangle` opcional | caminho de textura, `namespace:path`                                       | nenhum                                                        | A imagem desenhada. Um ícone sem textura é registrado no log e pulado. Um retângulo com uma desenha a imagem em vez da cor         |
| `item`      | `item` obrigatória                       | id de item                                                                 | nenhum                                                        | O item desenhado. Uma parte sem item é registrada no log e pulada                                                                  |
| `value`     | `bar`                                    | número, ou `{name}` para um número sincronizado                            | `0`                                                           | Quanto a barra está cheia, em relação a `max`                                                                                      |
| `max`       | `bar`                                    | número, ou `{name}` para um número sincronizado                            | `100`                                                         | O valor que enche a barra                                                                                                          |
| `color`     | `bar`, `rectangle`, `line`               | cor hexadecimal                                                            | `#FFFFFF`                                                     | O preenchimento de uma barra, a cor de um retângulo ou de uma linha                                                                |
| `back`      | `bar`                                    | cor hexadecimal                                                            | `#000000`                                                     | O fundo atrás de uma barra                                                                                                         |
| `from`      | `gradient`                               | cor hexadecimal                                                            | `#FFFFFF`                                                     | A cor inicial de um gradiente                                                                                                      |
| `to`        | `gradient`; `line` obrigatória           | cor hexadecimal para gradiente; `[x, y]` para linha                        | `#000000` para gradiente                                      | Numa linha, o ponto final, relativo ao lugar da parte                                                                              |
| `direction` | `gradient`                               | `vertical` ou `horizontal`                                                 | `vertical`                                                    | O sentido em que o gradiente corre. Qualquer outro valor é lido como `vertical`                                                    |
| `width`     | toda parte menos texto                   | número inteiro de pixels                                                   | barra `80`; ícone, item, retângulo, gradiente `16`; linha `1` | A largura da parte                                                                                                                 |
| `height`    | toda parte menos texto e linha           | número inteiro de pixels                                                   | barra `8`; as outras `16`                                     | A altura da parte                                                                                                                  |

Uma cor hexadecimal aceita a mesma forma que em qualquer outro lugar de uma definição, com ou sem o `#` no início.

### Eventos do cliente

`assets/<namespace>/scripts/client/*.json` (cliente RDPL)

O nome do arquivo fica a seu critério, só a pasta importa, e vários arquivos se somam. Um evento do cliente roda no cliente. Cada entrada nomeia um tipo de evento e pelo menos uma ação: mostrar ou esconder elementos do HUD, tocar um som, adicionar uma linha de depuração, definir a cor do contorno de um bloco ou rodar um script. Uma entrada sem nenhuma dessas é registrada no log e ignorada. Um evento do cliente não tem `runs` nem `cooldown` e não envia nada ao servidor por conta própria; para um aperto use um atalho, e para uma mensagem o `rdpl.send` de um script.

```json
{ "event": "client_tick", "every": 10, "when": { "dimension": "minecraft:overworld" }, "hide": ["mypack:mana"] }
```

```json
{ "event": "debug_text", "line": "Mana {mana} / {mana_max}", "side": "right" }
```

```json
{ "event": "tooltip", "filter": { "item": "minecraft:clock" }, "scriptFile": "scripts/clock_tip.js" }
```

```json
{ "event": "client_event", "class": "net.minecraftforge.client.event.GuiScreenEvent$InitGuiEvent$Post", "script": "rdpl.actionbar('Opened ' + event.getGui().getClass().getSimpleName());" }
```

| Tipo              | Dispara                                                                                                                                                       |
| ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `client_start`    | Uma vez, no primeiro tick do cliente depois que o jogo começa. Não tem jogador, então uma entrada com `when` nunca roda                                       |
| `client_login`    | Cada vez que o cliente entra num mundo                                                                                                                        |
| `client_logout`   | Quando o cliente sai de um mundo. Não tem jogador, então uma entrada com `when` nunca roda                                                                    |
| `client_tick`     | A cada `every` ticks do cliente, para o jogador. `every` padrão é `20` e precisa ser pelo menos `1`                                                           |
| `debug_text`      | Cada vez que a tela F3 é montada, enquanto as informações de depuração aparecem. Sua `line` é acrescentada à esquerda, ou à direita com `side`                |
| `block_highlight` | Cada vez que o contorno de um bloco está prestes a ser desenhado. A entrada desenha uma caixa na sua `color`, com o seu `alpha`, no lugar do contorno vanilla |
| `tooltip`         | Cada vez que uma dica de item é montada, depois das linhas de dica do próprio pacote. Só o seu script roda                                                    |
| `screen_open`     | Antes de uma tela abrir, nunca ao fechar uma tela. `"cancel"` impede a tela de abrir                                                                          |
| `key_press`       | Quando a tecla de um arquivo de atalho é apertada, como o servidor a ouve. A entrada nomeia o atalho em `key`                                                 |
| `client_event`    | Quando um evento do Forge da classe em `class` é postado no cliente, enquanto há um jogador                                                                   |

`hud_draw` não é um tipo próprio: é uma parte de script de um arquivo de HUD, veja [Scripts de HUD](#scripts-de-hud). `screen_close` é recusado no carregamento com `not available on this version yet`.

Um evento do cliente aceita um `filter` com `dimension`. O evento `tooltip` acrescenta `item` e `food`, e `block_highlight` acrescenta `block`, `item` e `food`. `every` só conta em `client_tick`; em qualquer outro tipo ele é registrado no log e ignorado.

Chaves do evento do cliente:

| Chave        | Obrigatória                | Valor                                          | Padrão    | O que faz                                                                                                                    |
| ------------ | -------------------------- | ---------------------------------------------- | --------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | não                        | lista de textos                                | nenhum    | Ids de mods, namespaces de pacote ou opções `config:` que precisam estar presentes                                           |
| `event`      | sim                        | um dos tipos acima                             | nenhum    | O tipo do evento. Um tipo desconhecido ou ausente é registrado no log e a entrada é ignorada                                 |
| `every`      | não                        | int, ticks, no mínimo 1                        | `20`      | Ticks do cliente entre execuções, só para `client_tick`                                                                      |
| `filter`     | não                        | objeto                                         | todos     | As chaves de filtro acima                                                                                                    |
| `when`       | não                        | objeto                                         | nenhum    | Condições que o cliente consegue testar. Uma chave que ele não consegue ler recusa a entrada, e o log diz qual (veja abaixo) |
| `show`       | não                        | lista de ids de arquivo de HUD                 | nenhum    | Mostra de novo estes elementos do HUD, como `mypack:mana`                                                                    |
| `hide`       | não                        | lista de ids de arquivo de HUD                 | nenhum    | Esconde estes elementos do HUD até que um `show` do mesmo id rode                                                            |
| `sound`      | não                        | id de evento de som                            | nenhum    | Toca este som. Um id não registrado é registrado no log uma vez e não toca nada                                              |
| `volume`     | não                        | número                                         | `1.0`     | O volume do som                                                                                                              |
| `pitch`      | não                        | número                                         | `1.0`     | O tom do som                                                                                                                 |
| `line`       | `debug_text` obrigatória   | texto com marcadores `{name}`                  | nenhum    | A linha F3 acrescentada. Só permitida em `debug_text`, e obrigatória ali                                                     |
| `side`       | não                        | `left` ou `right`                              | `left`    | Em qual coluna do F3 a linha vai. Só para `debug_text`                                                                       |
| `color`      | não                        | cor hexadecimal                                | `#000000` | A cor da caixa. Só para `block_highlight`                                                                                    |
| `alpha`      | não                        | número de 0 a 1                                | `0.4`     | O nível de transparência da caixa. Só para `block_highlight`                                                                 |
| `script`     | não                        | texto                                          | nenhum    | JavaScript inline para rodar, veja [Scripts de cliente](#scripts-de-cliente). Não com `scriptFile`                           |
| `scriptFile` | não                        | caminho                                        | nenhum    | Um caminho em `scripts/` no mesmo namespace, terminando em `.js`                                                             |
| `key`        | `key_press` obrigatória    | id de atalho                                   | nenhum    | O atalho que a entrada escuta, como `mypack:board`. Só para `key_press`                                                      |
| `class`      | `client_event` obrigatória | texto                                          | nenhum    | O nome completo da classe de evento a escutar, como em um `mod_event`. Só para `client_event`                                |
| `priority`   | não                        | `highest`, `high`, `normal`, `low` ou `lowest` | `low`     | A prioridade em que o evento é escutado. Só para `client_event`                                                              |
| `bus`        | não                        | `forge`, `terrain_gen` ou `ore_gen`            | `forge`   | O barramento de eventos em que a classe é postada. Só para `client_event`                                                    |
| `subclasses` | não                        | booleano                                       | `false`   | `true` também roda a entrada para cada classe de evento que estende `class`. Só para `client_event`                          |

O cliente consegue testar `biomes`, `dimension`, as chaves de relógio, `season`, `environments`, `advancement`, `gameMode`, `worn`, `holds`, `data`, as tags de estágio, `team`, `notTeam`, `anyTeam` e `dietAtLeast`. Não consegue testar `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, nem `objective` com `scoreAtLeast`, `luckAtLeast` ou `luckAtMost`, e uma entrada que usa uma dessas é pulada com um erro. Essa entrada é registrada no log como `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`. Use as demais chaves de `when` como no servidor. Um `when` com um `script` também é recusado: `a client event cannot use a when script, ignoring the entry`.

#### Scripts de cliente

Uma entrada de cliente com `script` ou `scriptFile` o roda na thread do cliente a cada vez que o evento dispara, depois que o `filter` e o `when` da entrada passam. O script recebe o [objeto rdpl do cliente](#o-objeto-rdpl-do-cliente), `player` (também `null` onde indicado) e os valores do seu tipo:

| Tipo                                                           | O script também recebe                                                                                                                                                        | Um resultado `"cancel"`                                                      |
| -------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------- |
| `client_start`, `client_login`, `client_logout`, `client_tick` | Nada além disso. `client_start` e `client_logout` não têm jogador, então `player` é `null`                                                                                    | Pula o `show`, `hide` e `sound` da própria entrada                           |
| `tooltip`                                                      | `item` (a pilha), `lines` (as linhas da dica, como uma lista que o script edita no lugar), `advanced` (verdadeiro com F3+H ligado). `filter.item` escolhe o item              | Nada                                                                         |
| `screen_open`                                                  | `screen` (o nome simples da classe da nova tela, como `GuiInventory`) e `title` (o nome do contêiner, em uma tela de contêiner, senão vazio)                                  | A tela não abre, e as entradas seguintes não rodam                           |
| `key_press`                                                    | `key` (o id do atalho)                                                                                                                                                        | Pula o `show`, `hide` e `sound` da própria entrada                           |
| `debug_text`                                                   | `left` e `right`, as listas de linhas que o pacote acrescenta às colunas do F3. Elas guardam só as linhas do próprio pacote, as linhas `line` primeiro, também sob o BetterF3 | Nada                                                                         |
| `block_highlight`                                              | `pos` e `state` do bloco observado                                                                                                                                            | Esconde a caixa. Sem isso, a caixa que a entrada desenharia mesmo assim fica |
| `client_event`                                                 | `event`, o objeto do evento. A entrada é pulada enquanto não há jogador                                                                                                       | Cancela o evento quando ele pode ser cancelado                               |

Um script com o `show`, `hide` ou `sound` da entrada roda primeiro, e essas ações seguem, a menos que ele tenha devolvido `"cancel"`.

#### Scripts de HUD

Uma parte de arquivo de HUD do tipo `script` desenha com código. O `show` da linha ainda decide se ela é desenhada, e uma parte `script` não ocupa espaço na linha.

```json
{
  "anchor": "top_left",
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "script", "script": "draw.bar(4, 4, width, 6, rdpl.synced('mana'), rdpl.synced('mana_max'), '#3366FF', '#000000'); draw.text('Mana', 4, 14, '#FFFFFF');" }
  ]
}
```

Uma parte `script` recebe `script` ou `scriptFile`. Uma entrada `hud_draw` em `scripts/client` é recusada no carregamento. O script recebe `width` e `height` (o tamanho da tela) e `draw`, que funciona só durante essa execução e é um erro de script depois dela:

| Chamada                                                  | O que desenha                                                           |
| -------------------------------------------------------- | ----------------------------------------------------------------------- |
| `draw.text(text, x, y, color)`                           | O texto naquele lugar, em uma cor hexadecimal                           |
| `draw.bar(x, y, width, height, value, max, color, back)` | Uma barra preenchida `value` de `max` em `color`, sobre um fundo `back` |
| `draw.icon(texture, x, y, width, height)`                | A imagem de um caminho de textura, `namespace:path`                     |
| `draw.item(item, x, y)`                                  | O item daquele id, 16 pixels                                            |
| `draw.rect(x, y, width, height, color, alpha)`           | Um retângulo preenchido, com `alpha` de 0 a 1                           |

As chamadas seguem a ordem, então uma posterior desenha sobre uma anterior. `x` e `y` são pixels a partir do canto superior esquerdo da tela, não do `anchor` do arquivo.

### Scripts de registro

`<namespace>/scripts/registries/*.json`

Você escolhe o nome do arquivo, só a pasta é lida, e vários arquivos se acumulam. Um script de registro adiciona objetos a um registro do jogo enquanto o jogo carrega, o que um pacote não consegue fazer de outro modo. Ele precisa da categoria `content` com `load` ligado e `vanillaClients` desligado, o mesmo que blocos e itens.

```json
{
  "registry": "minecraft:items",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Food = java("net.minecraft.item.ItemFood");
registry.register("mypack:script_food", new Food(4, 0.3, false));
```

| Chave        | Obrigatória  | Valor            | Padrão | O que faz                                                                                                       |
| ------------ | ------------ | ---------------- | ------ | --------------------------------------------------------------------------------------------------------------- |
| `requires`   | não          | lista de textos  | nenhum | IDs de mods, namespaces de pacotes ou opções `config:` que precisam estar presentes, como em qualquer definição |
| `registry`   | sim          | nome do registro | nenhum | O registro ao qual adicionar, nomeado como o Forge o nomeia, como `minecraft:items` ou `minecraft:blocks`       |
| `script`     | uma das duas | texto            | nenhum | JavaScript em linha a executar                                                                                  |
| `scriptFile` | uma das duas | caminho          | nenhum | Um caminho dentro de `scripts/` no mesmo namespace, terminando em `.js`                                         |

O script roda uma vez, quando esse registro abre para registro, depois que todos os mods registraram os seus objetos. Ele recebe dois valores:

- `registry` tem um método, `register(name, object)`, que adiciona `object` sob `name`.
- `java(className)` devolve uma classe Java pelo seu nome completo, para que o script possa montar o objeto. Todo tipo de script recebe isso, não só os scripts de registro. Uma classe que não existe falha com `The class <name> was not found`.

O script não recebe `rdpl`, porque ainda não existe mundo.

`register` registra no log e não registra o objeto, e o script continua rodando, nestes casos:

- O objeto não é o tipo que o registro guarda: `is not a <type>, not registering it`.
- O nome não está no namespace do pacote: `is not in the pack namespace <namespace>, not registering it`.
- O nome já está em uso: `is already registered in <registry>, skipping it`.
- O próprio registro rejeita o objeto: `could not be registered`.

Um sucesso registra `Script <name> registered <id> in <registry>`.

A própria entrada é registrada no log e ignorada nestes casos:

- `registry` falta: `needs a registry`.
- Não tem script: `needs script or scriptFile`.
- Nenhum mod fornece o registro: `no mod provides the registry '<name>', ignoring it`.

Um script de registro que falha ou passa do limite de tempo é desligado até o próximo recarregamento. Um objeto registrado assim tem só o que o script lhe deu, então um bloco ou item ainda precisa do seu próprio modelo, textura e entradas de idioma.

### Scripts em qualquer definição

Muitas definições aceitam um script ao lado da sua chave de função, sempre com as mesmas quatro chaves de script:

- `script`: o script como texto, escrito em linha.
- `scriptFile`: o caminho de um arquivo `.js` em `scripts/`, como `"scriptFile": "scripts/greet.js"`. Informe `script` ou `scriptFile`, não os dois.
- `args`: um objeto de valores que o script lê como `args`. Um script pode servir a muitas entradas, cada uma com os seus próprios valores.
- `include`: uma lista de caminhos `.js` executada antes, no mesmo escopo, para que as suas funções estejam disponíveis para o script. Um arquivo ausente registra `Script <id> not found` uma vez.

As chaves vêm em duas formas. Na forma de objeto, uma chave que recebe um id de função também aceita um objeto com `runs` e as chaves de script:

```json
{
  "wins": {
    "runs": "mypack:give_reward",
    "scriptFile": "scripts/reward.js",
    "args": { "tier": 2 },
    "include": ["scripts/common.js"]
  }
}
```

Na forma plana, o objeto já tem a sua chave de função, `runs` (para a expiração de uma passagem, `function`), e as quatro chaves de script ficam ao lado dela, no mesmo objeto:

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| Lugar                            | Chaves                                       | Forma  |
| -------------------------------- | -------------------------------------------- | ------ |
| Diálogo                          | `opens`, `closes`                            | Objeto |
| Ordem de trabalho                | `wins`                                       | Objeto |
| Configurações do modelo de mundo | `pregenRuns`, `resetRuns`                    | Objeto |
| Invasão                          | `starts`, `onWave`, `wins`, `loses`          | Objeto |
| Equipe                           | `leadRuns`                                   | Objeto |
| Resultado de jogo de tabuleiro   | `wins`, `loses`, `draws`                     | Objeto |
| Baralho, uma entrada por carta   | `runs`                                       | Objeto |
| Exposição                        | `onClear`, e o `onEnter` de um nível         | Objeto |
| Reação de fluido                 | `function`                                   | Objeto |
| Regra de zona                    | `enter`, `leave`                             | Objeto |
| Fogos de artifício               | `detonate`                                   | Objeto |
| Arquivo de faixa de mob          | `runs`                                       | Plana  |
| Arquivo de regra de dano         | `runs`                                       | Plana  |
| Arquivo de troca de spawn        | `runs`                                       | Plana  |
| Arquivo de agenda                | `runs`                                       | Plana  |
| Nível de variedade de comida     | `runs`                                       | Plana  |
| Entrada de fase de entidade      | `runs` e `leaveRuns`, um script para os dois | Plana  |
| Carta                            | `runs`                                       | Plana  |
| Resposta de diálogo              | `runs`                                       | Plana  |
| Regra de drop de bloco           | `runs`                                       | Plana  |
| Entrada de drop de mob           | `runs`                                       | Plana  |
| Expiração de passagem            | `function`, dentro de `onExpire`             | Plana  |
| Comando do pacote                | `runs`                                       | Plana  |

Quando uma função e um script são dados, a função roda primeiro, depois o script. Uma carta, uma resposta de diálogo e uma expiração de passagem são a exceção: ali o script roda primeiro, e quando ele devolve `"cancel"` a função não roda.

Um `when` de carta, passagem, zona, regra de craft, início ou resposta de diálogo, regra de drop de bloco, drop de mob ou loot de jogador também aceita um membro `script`, ao lado das suas chaves JSON. O script devolve verdadeiro ou falso, e a condição vale só quando ele devolve verdadeiro. Em um drop de mob, `when` julga o mob, que o script vê como `entity`.

Um script que devolve `"cancel"` cancela o evento onde o seu gatilho pode ser cancelado: uma regra de dano (sem dano), uma expiração de passagem (o jogador fica pelo resto dessa estadia), uma carta, uma resposta de diálogo (recusada, e o nó é desenhado de novo), um script de drop de bloco ou de mob (os drops são limpos), e uma regra de craft (o craft é recusado).

Um script que falha conta como nenhuma mudança, então um script quebrado nunca quebra a definição ao redor dele. Cada falha registra um erro com o stack trace do script, até o `errorLogLimit` definido na configuração do mod; depois disso, os erros do script não são registrados até o próximo recarregamento. Um recarregamento limpa `memory`, as funções agendadas e os scripts compilados juntos.

### Onde ficam os arquivos de script

Tudo o que é de script fica na pasta `scripts/` do pack. As entradas de evento ficam em `scripts/events/`. Um arquivo `.js` pode ficar em qualquer lugar sob `scripts/`, e `scriptFile` o nomeia pelo seu caminho no pack, então `"scriptFile": "scripts/trophy_altar.js"` lê `<namespace>/scripts/trophy_altar.js`. Um item nomeia o seu script do mesmo jeito, com `script` ou `scriptFile` (veja [Itens](03-blocks-and-items-2.md#itens)), e o mesmo vale para um comando do pacote (veja [Comandos do pacote](11-reference.md#comandos-do-pacote)).

Um script de item roda no servidor quando um jogador clica com o botão direito usando o item. Ele recebe `rdpl`, `item` (a pilha na mão que clicou), `hand` (o texto `MAIN_HAND` ou `OFF_HAND`), `player`, `pos` (o bloco clicado, ou o bloco em que o jogador está para um clique no ar) e `facing` (a face clicada, ou a direção para onde o jogador olha em um clique no ar, como texto, por exemplo `north` ou `up`). Um resultado `"cancel"` só pula o `cooldown` do item. O clique com o botão direito acontece mesmo assim.

Um script de comando recebe `rdpl`, `sender` (veja [Comandos do pacote](11-reference.md#comandos-do-pacote) para os seus métodos) e uma variável para cada argumento.

Entradas de script de cliente ficam em `scripts/client/`, e os seus arquivos `.js` ficam em `scripts/`, como os outros, nomeados por `scriptFile` do mesmo jeito. Quem os lê é o cliente, não o servidor, e eles fazem parte de [Eventos do cliente](#eventos-do-cliente). Um arquivo de HUD também pode nomear um script para uma parte, veja [Scripts de HUD](#scripts-de-hud). F3+T recarrega os scripts: ele reescaneia os packs, limpa os scripts compilados, as contagens de falha, o `memory()` do cliente e as funções agendadas, e lê os arquivos de novo.

### O objeto rdpl

Um script fala com o jogo pelo `rdpl`. Estes são os seus membros:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
if (rdpl.world.biome(pos.getX(), pos.getY(), pos.getZ()) == "minecraft:desert" && rdpl.season(0) == "summer") { rdpl.actionbar("The sand burns"); }
rdpl.actionbar("Carrying " + rdpl.weight(player) + " of " + rdpl.weightLimit(player));
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| Membro                                                           | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ---------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                                         | O jogador, ou `null` quando o evento não tem um                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `level`                                                          | O mundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `runCommand(command)`                                            | Roda um comando como o jogador, ou no spawn do mundo quando não há jogador, no nível de permissão que `scriptLevel` na config define (2 por padrão). Devolve true em caso de sucesso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `give(item, count)`                                              | Dá ao jogador uma quantidade de um item                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `actionbar(text)`                                                | Mostra texto na barra de ação do jogador. Não faz nada quando não há jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `cooldown(item, time)`                                           | Põe o item em recarga para o jogador, pelo tempo dado: um número de ticks ou um texto como `"500ms"` ou `"1.5s"` (veja `schedule`). Não faz nada quando não há jogador. Um item desconhecido, ou um tempo que não seja número nem esse tipo de texto, gera um erro de script, com ou sem jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `card(id, "key=value", ...)`                                     | Lança uma carta com os argumentos dados. Devolve false para um id de carta desconhecido ou quando não há jogador, e true nos outros casos. Um argumento que não seja `key=value` é ignorado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `schedule(time, function)`                                       | Roda a função depois desse tempo, e nunca antes de 1 tick. O tempo é um número de ticks, ou um texto com um número e `ms` ou `s`, como `"500ms"` ou `"0.3s"`, que pode ser decimal. Texto conta 20 ticks por segundo e arredonda para cima, então `"3s"` são 60 ticks, `"500ms"` são 10, `"0.3s"` são 6 e `"1ms"` é 1. Qualquer outro texto, como `"junk"`, é um erro de script, `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`, e nada é agendado. No máximo 1000 funções podem esperar ao mesmo tempo, e as seguintes são descartadas. Um recarregamento ou o descarregamento da overworld limpa a fila. Uma função agendada por um evento com jogador é descartada se esse jogador estiver offline quando chegar a hora de ela rodar                                                    |
| `data()`, `data(player)`, `teamData(name)`                       | Um armazenamento salvo com `get`, `set`, `has` e `remove`. Guarda textos, números, booleanos, objetos, arrays, pilhas de itens e compostos NBT, e fica no save do mundo. `get` devolve um objeto ou um array como uma cópia nova, então altere e use `set` de novo para manter a mudança; uma pilha volta como pilha de item. `set` gera um erro de script, cita a chave e mantém o valor antigo quando o valor tem uma função ou qualquer outro objeto Java, um objeto com a chave `rdpl_type`, um objeto que contém a si mesmo, mais de 16 níveis de aninhamento, ou mais de 64 KB ao salvar. Um número é salvo como número, nunca como byte. `data()` é o armazenamento do mundo, `data(player)` o do jogador, `teamData(name)` o de uma equipe. `data()` e `teamData` devolvem `null` quando o mundo não tem armazenamento, e `data(player)` gera um erro de script quando não há jogador |
| `stack(item, count)`, `stack(item, count, meta)`, `stack(saved)` | Cria uma pilha de itens a partir de um id como `minecraft:diamond` e uma quantidade, com um valor de metadados como terceiro argumento, ou a partir de um composto que o `save()` de uma pilha devolveu. Um item desconhecido, uma quantidade abaixo de 1 ou um composto salvo vazio geram um erro de script. A pilha tem todos os métodos de uma pilha de item, e o seu próprio `save()` devolve o seu composto NBT, que `stack(saved)` transforma de volta na mesma pilha                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `clearData(scope)`                                               | Esvazia um armazenamento salvo. O escopo é `"world"`, `"player"` para o jogador para quem o script roda, ou `"team:<name>"`. Qualquer outro escopo lança um erro de script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `sync(name, value)`                                              | Define um valor sincronizado para o jogador, ou para o mundo quando o evento não tem jogador. O valor precisa ser um texto, um número ou um booleano, ou a chamada gera um erro de script. Retorna true quando o valor é definido, e false quando as regras de sincronização o recusam, com o motivo no log                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `syncTo(player, name, value)`                                    | O mesmo que `sync`, para outro jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `syncAll(name, value)`                                           | O mesmo que `sync`, para o mundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `unsync(name)`                                                   | Remove o valor do jogador, ou o do mundo quando o evento não tem jogador. Retorna true quando havia um valor para remover                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `unsyncFor(player, name)`                                        | Igual a `unsync`, para outro jogador. Devolve true quando havia um valor para remover                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `unsyncAll(name)`                                                | Igual a `unsync`, para o mundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `syncedFor(player, name)`                                        | Igual a `synced`, para outro jogador: o valor próprio dele, depois o da equipe, depois o do mundo, depois o padrão. Devolve `null` quando nenhum está definido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `synced(name)`                                                   | Devolve o valor como uma leitura o vê: o valor do próprio jogador, depois o da equipe dele, depois o do mundo, depois o padrão. Quando o evento não tem jogador, o valor do mundo e depois o padrão. Devolve `null` quando nenhum está definido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)`             | Verifica, adiciona ou remove um estágio: um estágio do GameStages ou uma tag do jogador, conforme o provedor de estágios escolhido pelo pacote (veja [Opções de pacotes](02-how-packs-work.md#opções-de-pacotes)). Sem jogador, `hasStage` devolve false e as outras duas não fazem nada. Tags que um pacote define sobrevivem à morte (o GameStages mantém as suas quando está instalado)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `score(objective)`, `setScore(objective, value)`                 | Lê ou define a pontuação do jogador em um objetivo do placar. Sem jogador, `score` devolve 0 e `setScore` não faz nada. `setScore` gera um erro de script para um objetivo desconhecido, com ou sem jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `team()`                                                         | O nome da equipe do jogador, ou uma string vazia quando ele não tem equipe ou não há jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `teamMembers()`                                                  | Uma lista somente de leitura dos jogadores online no time do jogador. Vazia sem jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `joinTeam(name)`                                                 | Coloca o jogador na equipe com esse nome do pacote, como faz a entrada própria da equipe, de modo que as cartas `team_joined` e `team_left` e os eventos `team_join` e `team_leave` disparem. Devolve false para um nome que nenhum pacote define ou quando não há jogador, e true nos outros casos                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `teamScore(objective)`                                           | A pontuação da equipe do jogador em um objetivo de placar. Devolve 0 para um objetivo desconhecido, um jogador sem equipe ou sem jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `addScore(objective, points)`                                    | Credita pontos ao jogador em um objetivo de pontuação do arquivo `scores` de um pacote, do mesmo jeito que um abate ou uma carta faz, de modo que `individuals`, `teamTotals`, `ends` e as dimensões da regra se apliquem, e uma rodada que atinge a pontuação termina. Não faz nada para um objetivo que nenhum pacote pontua, depois que a rodada acabou, ou sem jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `roundRunning()`                                                 | Verdadeiro enquanto uma rodada está em andamento e encerra e trava as equipes dela; falso entre rodadas e quando nenhuma rodada faz isso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `rank(entity)`                                                   | A chave da faixa de mob que a entidade sorteou, como `mypack:elite`, ou uma string vazia quando ela não tem nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `dialog(id)`                                                     | Abre a conversa com esse id para o jogador, sem interlocutor. Devolve false para um id de conversa desconhecido ou quando não há jogador, e true nos outros casos                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `run(kind, id, args)`                                            | Inicia uma carta, diálogo, passagem, comando, rodada ou zona para o jogador. `args` é um objeto de pares `key` e `value` que uma carta recebe; os outros tipos o ignoram. Devolve falso, e registra o motivo, quando o pacote não guarda esse id ou quando um jogador é necessário e falta. Qualquer outro tipo registra `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `loot(table)`                                                    | Sorteia a tabela de loot com esse id, como `minecraft:chests/simple_dungeon`, na posição do jogador (o spawn do mundo sem jogador), e devolve as pilhas como uma lista                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `def(kind, id)`                                                  | A definição JSON carregada de um tipo, como `cards` ou `dialogs`, só para leitura. O objeto é congelado, então altere uma cópia. Devolve `undefined`, e registra o motivo, para um tipo desconhecido, um arquivo ausente ou inválido, ou quando nenhum script está rodando                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `emit(name, values)`                                             | Dispara o evento de script `pack:<name>` para as entradas de `scripts/events` que o nomeiam, com `values` como os seus bindings. Devolve verdadeiro quando uma delas cancela, falso caso contrário                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `isDisabled(itemId)`                                             | Verdadeiro quando [Blocos e itens desativados](04-crafting-loot-and-trade.md#blocos-e-itens-desativados) desativa o item na dimensão em que o script roda. Recebe um id como `minecraft:wool` ou `minecraft:wool:5`; um id que nenhum item tem é registrado no log e devolve false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `hearts()`                                                       | Os corações do jogador pelas regras de corações, como `10`; `0` sem jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `grantHearts(id)`                                                | Concede ao jogador a recompensa ou perda de corações com esse `id`, ignorando o `when` dela. Verdadeiro quando foi concedida; false quando não existe essa entrada, quando ela é uma entrada `while_met` ou quando o limite dela foi atingido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `gate(name)`                                                     | O portão com essa chave ou nome de arquivo, ou um erro de script quando não existe nenhum. Seu `open()` é true quando o portão deixa passar o jogador do evento; `grant(player)` abre para um jogador e `revoke(player)` o fecha de novo, como fazem `/rdplserver gate grant` e `revoke`. `grant` devolve false para um portão de equipe quando o jogador não tem equipe                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `hasAdvancement(id)`                                             | Verdadeiro quando o jogador tem o avanço                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `weight(player)`                                                 | O peso carregado do jogador pela regra de pesos de itens, do jeito que a barra de peso o conta. 0 quando nenhum peso está definido, ou para um jogador que a regra não conta, como alguém no modo criativo, a menos que `creative` esteja definido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `weightLimit(player)`                                            | O limite de peso do jogador, com os bônus incluídos. 0 quando nenhum peso está definido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `world.scan(player, match)`                                      | Conta os itens que casam no inventário do jogador e nas caixas de shulker nele. `match` é um id de item, uma forma com `#`, ou uma função que recebe cada pilha                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `world.scanAt(x, y, z, match)`                                   | A mesma contagem, para o bloco de contêiner nessa posição. 0 em uma área protegida onde o jogador não pode construir, com `respectClaims` ligado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `world.capability(x, y, z, type)`                                | Devolve o manipulador do bloco nessa posição para `type`, que é `"items"`, `"fluids"` ou `"energy"`. Pergunta primeiro ao bloco sem lado, depois com cada um dos seis lados. `"items"` também aceita qualquer bloco de inventário simples. Devolve `null` quando o bloco não está carregado, não tem esse manipulador, está em uma área protegida onde o jogador não pode construir com `respectClaims` ligado, ou quando `type` é outra coisa                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `world.scanAt(who, match)`                                       | A mesma contagem, para o armazenamento de itens de uma entidade. `who` é a entidade ou o UUID dela como texto. Devolve 0 quando a entidade não está carregada ou não tem armazenamento                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `world.capability(who, type)`                                    | O mesmo que a forma com posição, para o armazenamento de uma entidade: `who` é a entidade ou o UUID dela como texto, e `type` é `"items"`, `"fluids"` ou `"energy"`. Devolve `null` quando a entidade não está carregada ou não tem armazenamento desse tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `world.biome(x, y, z)`                                           | O id do bioma na posição, como `minecraft:plains`. Devolve `null` quando a posição não está carregada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `world.caveRegion(x, y, z)`                                      | A chave da região de caverna na posição, como `mypack:crystal`. Devolve `null` fora de qualquer região de caverna ou quando a posição não está carregada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `claimAt(pos)`                                                   | O nome do dono da claim naquela posição, ou uma string vazia                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `world.nearest(kind, x, y, z)`                                   | A estrutura mais próxima desse tipo, como um objeto com `x`, `y` e `z`, ou `null`. `kind` é o nome de uma estrutura que o RDPL colocou, os mesmos nomes que `/rdpl goto` aceita. Ele só lê os lugares que o RDPL já registrou, então nunca procura no mundo; estruturas do vanilla são encontradas com `/locate`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `world.inStructure(x, y, z, id)`                                 | Verdadeiro quando a posição está dentro da estrutura, ou a até 32 blocos de uma colocada. `id` é um nome de estrutura do vanilla ou um nome de estrutura colocada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `world.dimension()`                                              | Uma visão somente leitura dos traços da dimensão do mundo, com `beds`, `respawn`, `respawnDimension`, `spawning`, `nether`, `dayLength`, `environments` (os nomes dos ambientes ativos) e `season` (o nome da estação, ou `null`). Uma dimensão sem definição informa os valores do vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `playIntro()`                                                    | Toca a introdução do mundo para o jogador, com os arquivos cujos `when` e `requires` valem para ele, mesmo um com `once` que ele já viu. Verdadeiro quando começa. Falso sem jogador, quando o jogador já está lendo uma introdução, em um cliente vanilla, ou quando nenhum arquivo se aplica                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `environment(dimension)`                                         | Os nomes dos ambientes ativos do id de dimensão, como `["default", "storm"]`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `season(dimension)`                                              | O nome da estação atual do id de dimensão, ou `null` quando ela não tem estações                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `world.placeStructure(template, x, y, z)`                        | Coloca um modelo de estrutura na posição. Devolve false quando não existe esse modelo ou, com `respectClaims` ligado, quando qualquer parte dele fica em uma área protegida onde o jogador não pode construir                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `world.summon(id, x, y, z, nbt)`                                 | Gera uma entidade na posição, com NBT opcional. NBT inválido gera um erro de script (`Bad entity NBT`), e a chamada devolve false quando a entidade não pôde ser criada ou, com `respectClaims` ligado, quando a posição está em um terreno reivindicado onde o jogador não pode construir. Com NBT vazio, um mob também recebe a mesma configuração inicial de um spawn natural                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |

#### O objeto rdpl do cliente

Um script de cliente recebe um `rdpl` menor. Os membros do servidor `data`, `runCommand`, `give`, `summon` e `sync`, e o restante da tabela acima, não existem ali, e chamar um deles é um erro de script que o nomeia.

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note.pling"); });
```

| Membro                              | O que faz                                                                                                                                                                             |
| ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`, `level`                   | O jogador e o mundo do próprio cliente, só para leitura. `player` é `null` em `client_start` e `client_logout`                                                                        |
| `synced(name)`                      | O valor sincronizado que o servidor enviou a este cliente, ou `null` quando nenhum está definido                                                                                      |
| `memory()`                          | Um mapa guardado para o cliente inteiro, compartilhado por todos os scripts de cliente. Um recarregamento e a saída de um mundo o esvaziam                                            |
| `chat(text)`                        | Escreve uma linha no chat que só este jogador vê                                                                                                                                      |
| `stage(tag)`                        | Verdadeiro quando o cliente tem aquele estágio, senão falso                                                                                                                           |
| `season()`                          | O nome da estação que o servidor enviou por último a este cliente                                                                                                                     |
| `weight()`                          | O peso carregado que o servidor enviou por último a este cliente                                                                                                                      |
| `keyDown(key)`                      | Verdadeiro enquanto aquela tecla está segurada, pelo nome que um arquivo de atalho usa, como `key.keyboard.left.shift`. Um nome desconhecido dá falso                                 |
| `actionbar(text)`                   | Mostra um texto na barra de ação                                                                                                                                                      |
| `toast(title, text)`                | Mostra um toast com esse título e texto                                                                                                                                               |
| `sound(id)`                         | Toca o evento de som no volume máximo e tom normal. Um id não registrado é registrado no log e não toca nada                                                                          |
| `send(name, values)`                | Envia uma mensagem ao servidor, veja [Mensagens de um cliente](#mensagens-de-um-cliente)                                                                                              |
| `schedule(ticks, function)`         | Roda a função depois desse tanto de ticks do cliente, e nunca antes de 1. Aceita os mesmos tempos que o `schedule` do servidor. Um recarregamento e a saída de um mundo limpam a fila |
| `implement(interfaceName, methods)` | O mesmo que no servidor, para uma classe Java que espera um ouvinte. A chamada roda na thread do cliente, sob o limite de 5 ms                                                        |

`java(className)` também existe, como no servidor. As chamadas de desenho não estão em `rdpl`: um script de HUD as recebe como `draw`, veja [Scripts de HUD](#scripts-de-hud).

### O que um script pode alcançar

Todo script recebe `java(className)`: um script de evento, um script de item, uma função de comando, uma função agendada, um script de registro e um script `calls`. Ele devolve a classe com esse nome completo, como `net.minecraft.item.ItemFood`, para que o script possa chamar os seus métodos estáticos ou criar um objeto com `new`. Ele pode carregar qualquer classe do classpath do jogo, sem lista de permissões, e nenhuma classe é recusada, incluindo `java.lang.Runtime` e objetos de reflexão. Se a classe ainda não estiver carregada, a chamada a carrega e inicializa. Um nome que não é uma classe falha com `The class <name> was not found`. Uma classe que precisa de outra classe que este lado não tem, como um servidor que usa uma classe cujos métodos citam tipos só de cliente, falha com `The class <name> cannot be used on this side`, citando a classe que falta, e o servidor continua rodando. `Packages` não existe em nenhum script.

`rdpl.implement(interfaceName, methods)` devolve um objeto Java que implementa a interface com esse nome completo, para que um script possa entregar um ouvinte a uma classe Java que espera um. `methods` é um objeto cujas propriedades de função são os métodos da interface, como `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`. Uma chamada ao objeto roda a função correspondente na thread do servidor, sob o mesmo limite de tempo e orçamento de tick de qualquer outra execução de script. Os argumentos chegam à função como valores de script, e o resultado dela é convertido para o tipo de retorno do método. Um método que o objeto não tem roda o método padrão da interface, quando ela tem um; caso contrário devolve o valor zero do seu tipo de retorno (0, false ou null) e registra uma linha. `equals`, `hashCode` e `toString` atuam sobre o próprio objeto. Uma chamada de qualquer thread que não seja a do servidor não roda o script, devolve o valor zero e registra uma linha. Uma função que gera exceção é registrada como qualquer falha de script, e a chamada devolve o valor zero.

### Limites

- Uma execução para depois de 50 ms, e o erro registrado nomeia o script. O motor verifica o relógio a cada 10000 instruções, então uma execução pode passar um pouco do limite.
- Um `try`/`catch` não consegue manter uma execução viva além desse limite.
- Os erros são registrados com o caminho do script no pack e nunca derrubam o jogo.
- `every` e os filtros são checados antes de um script rodar, então eventos que não casam custam quase nada.
- Os scripts são compilados uma vez e guardados em cache até `/rdplserver reload`.
- Um script de cliente para depois de 5 ms por execução. Não há configuração para isso, e a mesma verificação do relógio a cada 10000 instruções se aplica, então ele pode passar um pouco do limite.
- Um script que falha ou roda tempo demais três vezes seguidas é desligado até o próximo recarregamento. Uma execução limpa reinicia a contagem, e as falhas contam contra o script, então um script `tooltip` que falha a cada passagem do mouse fica desligado após três passagens. No servidor, `disableOnError` decide quais tipos fazem isso.
- Um script de cliente que é desligado, ou que falha, só é registrado em `logs/rdpl.log` na pasta de execução do cliente. Ninguém é avisado no chat.
- Uma mensagem enviada com `rdpl.send` tem no máximo 2048 bytes de JSON sob um nome de até 96 caracteres, e o servidor aceita uma por jogador a cada `every` ticks. Veja [Mensagens de um cliente](#mensagens-de-um-cliente).

### Configurações de script

*scripts*

Ficam na categoria `scripts` da config, e `scriptLevel` em `commands`. `commandLevels` não fica na config: ele vai no bloco `settings` de um [modelo de mundo](06-the-world-1.md#modelos-de-mundo).

```json
{
  "scripts": {
    "disableOnError": ["player_tick", "item_use"],
    "errorLogLimit": 20,
    "timeLimitMs": 50,
    "tickBudgetMs": 10,
    "maxScheduledPerScript": 200,
    "respectClaims": true
  },
  "commands": {
    "scriptLevel": 2
  }
}
```

| Chave                   | Valor                               | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ----------------------- | ----------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | lista de tipos de evento, ou `none` | vazio   | Os tipos que desligam um script até o próximo reload quando ele falha ou roda por tempo demais. Vazio mantém o padrão: todos os tipos, exceto `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` e `player_login`. `none` não desliga script algum. Uma lista substitui o conjunto padrão                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `errorLogLimit`         | número inteiro, `0` para sem limite | `0`     | Quantos erros o log registra para um script. Ao atingir o limite, uma linha diz que o script registrou esse tanto, e os erros seguintes não são registrados até o próximo reload                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `timeLimitMs`           | milissegundos, no mínimo 1          | `50`    | Quanto tempo uma execução de script pode levar antes de ser interrompida                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `tickBudgetMs`          | milissegundos, `0` para sem limite  | `0`     | O máximo que todos os scripts juntos podem usar em um tick do servidor. Uma execução de script que começaria depois disso espera o próximo tick, e as funções agendadas vencidas esperam na fila por ele                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `maxScheduledPerScript` | número inteiro, `0` para sem limite | `0`     | Quantas funções agendadas um script pode ter esperando ao mesmo tempo. As excedentes são descartadas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `respectClaims`         | `true` or `false`                   | `false` | `true`: `placeStructure`, `summon`, a forma com posição de `capability` e de `scanAt` recusam um ponto dentro de um claim em que o jogador do script não pode construir. Sem jogador, qualquer claim recusa. `false` ignora os claims                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `stopOnCancel`          | `true` ou `false`                   | `true`  | `true`: uma entrada `mod_event` ou de hook para no primeiro cancelamento do seu evento. `false`: as demais entradas ainda rodam. Todo outro evento sempre para no primeiro cancelamento                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `commands.scriptLevel`  | `0` a `4`                           | `2`     | O nível de permissão com que `rdpl.runCommand` executa o comando. `2` deixa rodar o que um bloco de comando pode, `4` qualquer coisa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `commandLevels`         | lista de `name=level`               | vazio   | Definido no bloco `settings` de um [modelo de mundo](06-the-world-1.md#modelos-de-mundo), como `["gate=3", "weight own=0", "talk open=2"]`. O nível de permissão de cada parte de `/rdplserver`, uma entrada `name=level` por parte, na escala que `goto` usa: `4` fecha uma parte para todos, `3` para operador, `2` também para bloco de comando, `0` para qualquer um. Uma parte que não está listada mantém o próprio nível: `2` para `card`, `data`, `portway`, `environment`, `season`, `portal` e `talk open`, `0` para `intro`, `team`, `round`, `game`, `sneak`, `talk` e `weight own`, que é o simples `/rdplserver weight` lendo o seu próprio peso, a configuração `commandLevel` de claims para `claim`, `unclaim` e `claims`, e `3` para todas as outras. `goto` e `game` mantêm `gotoLevel` e `gameLevels`. O autocompletar oferece só as partes que quem envia pode executar |

## A camada de controle

*controle*

Tudo que interrompe ou altera a geração é agrupado, e cada grupo tem uma chave na categoria `control` da config com três valores:

| Valor     | O que significa                                                            |
| --------- | -------------------------------------------------------------------------- |
| `default` | O pacote decide. Os padrões deste mod preenchem o que ele deixa de fora    |
| `global`  | As configurações do pacote são ignoradas e os padrões deste mod são usados |
| `off`     | O grupo é desativado por completo e nenhum pacote pode ativá-lo            |

Os grupos são `ores`, `biomes`, `generators`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands` e `server`.

As configurações se resolvem **bioma → modelo de mundo → padrão**. A config decide só quem vence; as próprias configurações vão no bloco `settings` de um modelo de mundo. Versões mais antigas também as leem da config: um valor deixado lá é ignorado, então mova-o para um modelo de mundo:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "monsterCap": 40,
    "flatBedrock": true,
    "worldGameMode": "creative",
    "oreWhitelist": ["minecraft", "mypack"],
    "pregenOnNewWorld": 63
  }
}
```

Com o controle de um grupo em `default` elas vencem, em `global` são ignoradas e os padrões são usados, e em `off` o grupo inteiro não faz nada, não importa o que qualquer pacote diga.

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](08-game-modes.md) · [Próximo →](09-control-2.md)
