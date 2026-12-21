[Índice](../../HOWTO.md#português-portugal) · [← Anterior](08-game-modes.md) · [Seguinte →](09-control-2.md)

# Controlo

## Scripts

Um script corre só quando um JSON do pacote o indica, com `scriptFile` (um ficheiro `.js` do pacote) ou `script` (JavaScript escrito em linha no JSON). Um ficheiro `.js` que nenhum JSON indique nunca corre. Os scripts são JavaScript ES6, executados em modo interpretado pelo motor Rhino incluído no mod. Esta secção começa com um percurso por um script que funciona. A referência segue: os eventos, o objeto `rdpl`, os valores que um script recebe, as funcionalidades de JavaScript que funcionam e para onde vão os erros.

### Ligar os scripts

Um pacote com uma entrada válida num ficheiro `scripts/events/*.json` corre os seus scripts assim que o pacote carrega, e `/rdplserver reload` volta a carregá-los. Nenhuma definição de configuração desliga os scripts de eventos, os scripts de itens nem o `rdpl`, e o log nunca diz que um script foi ignorado porque os scripts estão desativados.

Os scripts de registo são a única exceção. Correm enquanto o jogo carrega, por isso a categoria `content` precisa de `load` ligado (o predefinido) e de `vanillaClients` desligado (o predefinido). Se um dos dois for alterado, os scripts de registo nunca correm e o log não diz nada. Com ambos nos predefinidos, uma entrada cujo registo nenhum mod fornece fica registada como `no mod provides the registry '<name>', ignoring it`.

Por isso, um script instalado que não faz nada não está desligado: verifica o JSON do pacote e o log (ver [Onde vão os erros](#onde-vão-os-erros)).

### O teu primeiro script

Este pacote indica o que um baú continha. Quando um jogador parte um baú, a barra de ação mostra quantos lingotes de ouro havia lá dentro. O pacote é um zip em `rdploader/`, com esta estrutura:

```
ShrineScripts.zip
  pack.mcmeta
  assets/shrine/scripts/events/break_chest.json
  assets/shrine/scripts/chest_broken.js
```

`pack.mcmeta` é o habitual:

```json
{
  "pack": {
    "pack_format": 3,
    "description": "My first script"
  }
}
```

`assets/shrine/scripts/events/break_chest.json` indica o evento, filtra-o para baús e aponta para o ficheiro do script:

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

O script recebe `pos` (a posição do bloco partido) e `rdpl` porque `block_break` os entrega, como indica a tabela de tipos de evento. `rdpl.world.scanAt` conta os lingotes de ouro no contentor nessa posição, e `rdpl.actionbar` mostra texto ao jogador que partiu o bloco.

Para experimentar:

1. Põe o zip em `rdploader/` e inicia um mundo, ou executa `/rdplserver reload` num mundo que já esteja a correr.
2. Coloca um baú, mete-lhe alguns lingotes de ouro e parte-o.
3. A barra de ação mostra `Chest held 3 gold ingots, item handler: true`, com a tua contagem.

Se nada acontecer, abre `logs/rdpl.log` na pasta do jogo. O log indica o ficheiro e ignora a entrada quando esta tem um erro de escrita numa chave, um evento desconhecido ou um `scriptFile` que não começa por `scripts/` e não acaba em `.js`. Um script que falha fica registado como `Script shrine:scripts/chest_broken.js failed: ...`, com o número da linha.

### Mais exemplos

Todos estes estão no pacote RDPLExampleScripts, em `assets/shrine/`, exceto os dois últimos.

Um `script` em linha mantém um script curto no JSON, sem ficheiro `.js`. Se o último valor do script for o texto `'cancel'`, o evento é cancelado. Esta entrada recusa um golpe num carneiro quando o jogador segura um pau, e põe o pau em cooldown de dois segundos:

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

Os dados guardados com `rdpl.data()` permitem que um script se lembre entre execuções, porque cada execução começa com variáveis novas. `scripts/login.js`, executado por uma entrada `player_login`, conta as visitas de um jogador:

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

`rdpl.memory()` é o outro sítio onde guardar algo entre execuções, e o único onde os scripts partilham dados. Devolve um mapa único para o servidor inteiro, que todos os scripts leem e escrevem com `get(key)`, `set(key, value)`, `has(key)`, `remove(key)` e `keys()`. Ao contrário de `rdpl.data()`, guarda qualquer valor tal como é dado, uma função incluída, para que um script possa guardar uma função auxiliar e outro chamá-la. Nunca é gravado: `/rdplserver reload` e a paragem do servidor esvaziam-no, por isso um script que encontre uma chave em falta volta a defini-la.

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName()));
```

Um pacote que só quer entregar itens a um jogador ao entrar não precisa de entrada de evento. Um ficheiro em `starting_items/` dá os seus itens quando um jogador faz login:

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| Chave   | Tipo     | Predefinição | Significado                                                                                                                                                |
| ------- | -------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `items` | lista    | nenhuma      | As pilhas a dar. Cada entrada tem um `item` (como `minecraft:bread`, com meta ou NBT como em qualquer outro lado) e um `count` de 1 ou mais, por omissão 1 |
| `once`  | booleano | `true`       | `true`: cada jogador recebe os itens no primeiro login depois de o ficheiro aparecer, e nunca mais. `false`: cada login os dá                              |

A chave `once` fica guardada por jogador, sob o nome do pacote e do ficheiro, por isso um ficheiro acrescentado mais tarde dá os seus itens a quem já entrou. O que não cabe no inventário cai aos pés do jogador. Uma entrada sem item, ou com um item desconhecido, regista no log o nome do ficheiro e a entrada, e é ignorada.

`rdpl.schedule` executa uma função mais tarde. `scripts/altar_placed.js` corre quando um jogador coloca um bloco de ouro na Superfície. Lê e escreve os dados do mundo, os dados do jogador e os dados de uma equipa, gera um carneiro e mostra uma segunda mensagem na barra de ação cinco segundos depois:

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

Um script `loot_drop` altera o que um mob larga através de `drops`. Este tira a carne podre dos drops de um zombie e acrescenta uma esmeralda:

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

O ciclo conta para trás para que remover uma pilha não desloque as que ainda faltam verificar.

Um script `loot_roll` funciona com o resultado de qualquer tabela de saque, não só com a de um mob. Este acrescenta uma esmeralda a cada jogada da tabela de baús de um pacote:

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "script": "drops.add('minecraft:emerald', 1);"
}
```

Um script de registo acrescenta um item enquanto o jogo carrega. A sua entrada fica em `scripts/registries/`, não em `scripts/events/`:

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

O nome tem de estar no namespace do próprio pacote, aqui `shrine`. O item ainda precisa de um modelo, uma textura e uma entrada de lang para ficar bem no jogo.

### Que JavaScript funciona

O motor é o Rhino, com o nível de linguagem ES6, a correr em modo interpretado. Estes funcionam:

- `var`, `let` e `const`, com `let` e `const` limitados ao seu bloco
- funções em seta, parâmetros predefinidos, e o spread e o rest `...`
- literais de template, como `` `Visit ${visits}` ``
- desestruturação de arrays e objetos, em declarações e em parâmetros
- `for...of`, geradores com `function*`, e `Symbol`
- `Map`, `Set`, `WeakMap` e `WeakSet`
- `JSON.parse` e `JSON.stringify`, e `Math`, incluindo o operador `**`
- `??`, `??=` e `?.`
- métodos de strings como `includes`, `startsWith`, `repeat` e `at`, métodos de arrays como `includes`, `at` e `flatMap`, e `Object.assign` e `Object.fromEntries`

Estes não funcionam:

- `class`. É uma palavra reservada que o analisador rejeita, por isso um script que a use não compila. Usa uma função e um objeto.
- `async` e `await`, e `import` e `export`.
- `Packages` em qualquer script. Usa `java(className)` em vez disso (ver [O que um script pode alcançar](#o-que-um-script-pode-alcançar)).
- Nomes de browser e de Node como `console`, `setTimeout` e `require`. Um script não os recebe. Usa `rdpl.schedule` para esperar, e o log para reportar.

Cada execução começa com um conjunto novo de variáveis: um `var` definido numa execução desaparece na seguinte. Guarda o que tem de durar em `rdpl.data()`. Uma execução para ao fim de cerca de 50 ms (ver [Limites](#limites)), e uma pilha de chamadas com mais de 200 níveis falha.

### Os valores que um script recebe

Cada evento entrega a um script os seus próprios valores (ver a tabela de tipos de evento). São os objetos do próprio jogo, por isso um script chama os nomes de métodos MCP de 1.12.2, como `pos.getX()` e `player.getName()`. O RDPL mapeia os nomes legíveis para os membros ofuscados do jogo; um método que as tabelas abaixo não listam funciona se tiver um nome MCP legível. Um método que recebe um tipo do jogo como argumento, como um `DamageSource`, não pode ser chamado a partir de um script de evento, porque um script não consegue construir um.

```js
var below = pos.down();
var id = String(state.getBlock().getRegistryName());
if (id === "minecraft:gold_block" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos` (uma posição de bloco):

| Membro                                   | O que dá                           |
| ---------------------------------------- | ---------------------------------- |
| `getX()`, `getY()`, `getZ()`             | As coordenadas, como números       |
| `up()`, `down()`                         | A posição um bloco acima ou abaixo |
| `north()`, `south()`, `east()`, `west()` | A posição um bloco para o lado     |
| `add(x, y, z)`                           | A posição deslocada por esse valor |

`state` (um estado de bloco):

| Membro                         | O que dá                                   |
| ------------------------------ | ------------------------------------------ |
| `getBlock()`                   | O bloco                                    |
| `getBlock().getRegistryName()` | O id do bloco, como `minecraft:gold_block` |
| `getMaterial()`                | O material do bloco                        |
| `isFullCube()`                 | Verdadeiro para um cubo completo           |

`entity` e `player` (um jogador é uma entidade com mais):

| Membro                                       | O que dá                                               |
| -------------------------------------------- | ------------------------------------------------------ |
| `getName()`                                  | O nome do jogador ou do mob                            |
| `getEntityId()`, `getUniqueID()`             | O id numérico, e o UUID (chama `toString()` sobre ele) |
| `getPosition()`                              | A posição de bloco em que está                         |
| `posX`, `posY`, `posZ`                       | A sua posição exata, como campos                       |
| `isDead`                                     | Verdadeiro quando foi removida                         |
| `isBurning()`, `isSneaking()`, `isInWater()` | Verdadeiro enquanto está a arder, agachado ou na água  |
| `getHealth()`, `getMaxHealth()`              | Vida de uma entidade viva, de um mob ou de um jogador  |
| `setHealth(value)`                           | Define a vida de uma entidade viva                     |
| `getHeldItemMainhand()`                      | A pilha na mão principal                               |
| `getEntityWorld()`                           | O mundo em que está                                    |
| `getDisplayName()` (jogador)                 | O nome tal como aparece no chat                        |
| `getFoodStats().getFoodLevel()` (jogador)    | O nível de fome do jogador                             |
| `isCreative()` (jogador)                     | Verdadeiro no modo criativo                            |
| `addExperienceLevel(n)` (jogador)            | Dá ao jogador n níveis de experiência                  |
| `getTags()` (jogador)                        | As tags do jogador, incluindo as que `addStage` define |

Uma pilha de itens, como `player.getHeldItemMainhand()` ou `drops.stack(0)`: `getCount()` diz quantos, `isEmpty()` é verdadeiro para uma pilha vazia, `getItem().getRegistryName()` é o id do item, e `getDisplayName()` é o nome dele.

Valores simples:

| Nome         | Nos eventos                                           | O que é                                                                                                                                                            |
| ------------ | ----------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `attacker`   | `entity_hurt`, `loot_drop`                            | A entidade que causou o dano, ou `null` para queda, fogo e similares. Verifica se é `null` antes de usar                                                           |
| `damageType` | `entity_hurt`, `loot_drop`                            | Texto, como `player`, `mob`, `fall`, `lava` ou `drown`                                                                                                             |
| `amount`     | `entity_hurt`                                         | O dano, como número                                                                                                                                                |
| `from`, `to` | `dimension_change`, `entity_travel`, `portway_travel` | Números de dimensão, `0` para a Superfície, `-1` para o Nether, `1` para o End. Em `portway_travel` são os ids dos blocos de portway, e `from` fica vazio num item |
| `from`, `to` | `entity_phase`                                        | Números de fase, `0` para a base e `1` para a primeira fase                                                                                                        |
| `tick`       | `server_tick`, `entity_tick`                          | A hora do mundo da Superfície                                                                                                                                      |
| `event`      | `mod_event`                                           | O objeto do evento da classe indicada em `class`; os seus métodos legíveis funcionam                                                                               |
| `drops`      | `loot_drop`, `loot_roll`, `block_break`               | A lista de drops, ver abaixo da tabela de tipos de evento                                                                                                          |
| `hurt`       | `entity_hurt`                                         | O objeto de dano, ver abaixo da tabela de tipos de evento                                                                                                          |
| `swept`      | `map_reset`                                           | O número de entidades que o reset removeu                                                                                                                          |
| `gate`       | `gate_open`, `gate_unlock`, `gate_refused`            | A chave do portão                                                                                                                                                  |
| `portal`     | `portal_lit`, `portal_travel`                         | O id do bloco do portal                                                                                                                                            |
| `portway`    | `portway_activate`, `portway_travel`                  | O id do bloco do portway                                                                                                                                           |
| `network`    | `portway_activate`, `portway_travel`                  | A rede do portway                                                                                                                                                  |
| `container`  | `container_open`                                      | O id do bloco do contentor                                                                                                                                         |
| `board`      | `board_move`, `board_end`                             | O nome do tabuleiro, tal como `game board start` o definiu                                                                                                         |
| `game`       | `board_move`, `board_end`                             | O nome do ficheiro do jogo, como `chess`                                                                                                                           |
| `side`       | `board_move`                                          | O nome do lado que jogou                                                                                                                                           |
| `piece`      | `board_move`                                          | O nome da peça que se moveu                                                                                                                                        |
| `winner`     | `board_end`                                           | O nome do lado vencedor, ou `draw`                                                                                                                                 |
| `reason`     | `board_end`                                           | Como o jogo terminou, como `checkmate`, `resign` ou `time`                                                                                                         |
| `table`      | `loot_roll`                                           | O id da tabela de saque que foi sorteada, como `minecraft:chests/simple_dungeon`                                                                                   |
| `targetType` | `loot_roll`                                           | Para que serve a tabela: `chest`, `block`, `entity`, `fishing` ou `other`, tirado do início do seu caminho                                                         |
| `card`       | `card_show`                                           | A chave da regra de carta                                                                                                                                          |
| `dimension`  | `entity_tick`                                         | O número da dimensão em que a entidade está, `0` para a Superfície                                                                                                 |
| `shooter`    | `projectile_hit`                                      | A entidade que disparou o projétil, ou `null` quando não tem nenhuma                                                                                               |
| `target`     | `projectile_hit`                                      | A entidade que o projétil atingiu, ou `null` quando atingiu um bloco                                                                                               |
| `hit`        | `projectile_hit`                                      | `"entity"` ou `"block"`, o que o projétil atingiu                                                                                                                  |
| `facing`     | `block_interact`, item scripts                        | A face como texto: `down`, `up`, `north`, `south`, `west` ou `east`                                                                                                |

`rdpl.level` é o mundo do servidor. `rdpl.level.getBlockState(pos)` dá um estado de bloco, `rdpl.level.getTotalWorldTime()` dá a hora do mundo, e `rdpl.level.getMoonPhase()` dá a fase da lua de 0 a 7, sendo `0` a lua cheia e `4` a lua nova, os mesmos números que `moonPhases` usa nas condições de spawn.

### Onde vão os erros

Cada mensagem de script vai para `logs/rdpl.log` na pasta do jogo. Um script que falha nunca derruba o jogo e nunca para os outros scripts. Os nomes nas linhas são `<namespace>:<path>` para um ficheiro, como `shrine:scripts/chest_broken.js`, e `<id do ficheiro de entrada>#<número>` para um script em linha.

| Caso                                             | Linha                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| Ficheiro indicado mas em falta                   | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| Erro de compilação (um erro de escrita, `class`) | `Script <name> did not compile: <message>`, e o script fica ignorado até ao próximo reload                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| Erro de execução                                 | `Script <name> failed: <message>`, depois a pilha do script com números de linha                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| Passado o limite de tempo                        | `Script <name> took longer than 50 ms, stopped`, com 50 ms a não ser que `timeLimitMs` indique outro valor                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| Desligado                                        | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`, escrito quando um script falha ou excede o tempo três vezes seguidas. Uma execução sem erros recomeça a contagem. `<side>` é `server` ou `client`. No servidor, a definição `disableOnError` indica que tipos fazem isto: vazia significa todos os tipos exceto `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` e `player_login`. Um script de cliente faz sempre, e só é registado |
| Classe em falta                                  | `Script <name> failed: The class <name> was not found`, quando `java(className)` indica uma classe que não existe                                                                                                                                                                                                                                                                                                                                                                                                                                |
| Classe não utilizável deste lado                 | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`, quando a classe indica outra classe que um servidor dedicado não tem, como código só de cliente                                                                                                                                                                                                                                                                                                                                       |
| Não é uma interface                              | `Script <name> failed: rdpl.implement: <interface> is not an interface`, quando `rdpl.implement` indica uma classe que não é uma interface                                                                                                                                                                                                                                                                                                                                                                                                       |
| Interface em falta                               | `Script <name> failed: rdpl.implement: the interface <interface> was not found`, quando `rdpl.implement` indica uma classe que não existe                                                                                                                                                                                                                                                                                                                                                                                                        |
| Método implementado sem função                   | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`, quando uma chamada chega a um método que a tabela não tem e a interface não tem valor por omissão para ele                                                                                                                                                                                                                                                                                                                |
| Método implementado fora da thread do servidor   | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`, e a chamada devolve o valor zero                                                                                                                                                                                                                                                                                                                                                                                               |
| Método implementado devolve o tipo errado        | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`, e a chamada devolve o valor zero                                                                                                                                                                                                                                                                                                                                                                                                  |
| Falha uma função agendada                        | `Script scheduled function of <name> took longer than 50 ms, stopped`, ou `Script scheduled function of <name> failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                                                |
| Demasiadas funções agendadas                     | `Script scheduler: too many scheduled script functions, dropped`, registado uma vez. Depois disso, `rdpl.schedule` descarta as funções seguintes sem linha no log até a fila esvaziar                                                                                                                                                                                                                                                                                                                                                            |
| Um script com funções agendadas em excesso       | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`, registado uma vez por script até a fila esvaziar. `N` é `maxScheduledPerScript`, e as seguintes são descartadas sem linha no log                                                                                                                                                                                                                                                                                                                                    |
| Acima do orçamento do tick                       | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`, registado uma vez por tick. `N` é `tickBudgetMs`. Uma execução de script que começaria depois disso é saltada até ao próximo tick, e as funções agendadas devidas esperam na fila                                                                                                                                                                                                                                                                                |
| Passado `errorLogLimit`                          | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`, uma vez por script, no primeiro erro depois de `N`. `N` é `errorLogLimit`                                                                                                                                                                                                                                                                                                                                                                          |
| Um script `when` falha ou atinge o tempo limite  | `Entry <id> is held back: its when script <name> failed` para regras de receita, ou `The when script <name> failed, so the entry it gates is held back` para cartas, zonas e eventos. A entrada é ignorada e o resto do pacote corre                                                                                                                                                                                                                                                                                                             |
| Entrada não carrega                              | `<file id>: <reason>, ignoring it`, com os motivos listados nas tabelas de eventos e de registos                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

Um script que não compilou continua ignorado até `/rdplserver reload`, por isso corrige o ficheiro e recarrega. Usar `Packages` num script não é uma recusa: o nome simplesmente não existe ali, e o log mostra `Script <name> failed:` com um erro de referência para ele.

### Eventos de script

`<namespace>/scripts/events/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros somam-se. Cada ficheiro é uma entrada: o evento a escutar, um filtro opcional e o script a correr quando o evento dispara.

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

| Chave        | Obrigatória        | Valor             | Padrão                                     | O que faz                                                                                                                                                                                                                                                                                    |
| ------------ | ------------------ | ----------------- | ------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | não                | lista de textos   | nenhum                                     | IDs de mods, namespaces de pacotes ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                                |
| `event`      | sim                | um tipo de evento | nenhum                                     | O evento a escutar, da tabela abaixo                                                                                                                                                                                                                                                         |
| `every`      | não                | int, ticks        | `1`; `20` em `player_tick` e `server_tick` | Corre só nos ticks em que a hora do mundo é múltipla disto. Verificado antes de o script correr. Abaixo de 1, o log recebe uma linha de erro e a entrada é ignorada                                                                                                                          |
| `filter`     | não                | objeto            | todos                                      | Restringe o evento aos que correspondem. Verificado antes de o script correr, ver as chaves de filtro abaixo                                                                                                                                                                                 |
| `script`     | não                | texto             | nenhum                                     | JavaScript em linha a executar                                                                                                                                                                                                                                                               |
| `scriptFile` | não                | caminho           | nenhum                                     | Um caminho em `scripts/` no mesmo namespace, que termina em `.js`                                                                                                                                                                                                                            |
| `class`      | apenas `mod_event` | texto             | nenhum                                     | O nome completo da classe de evento que uma entrada `mod_event` escuta. Ver abaixo                                                                                                                                                                                                           |
| `bus`        | apenas `mod_event` | texto             | `forge`                                    | O barramento de eventos em que a classe é disparada: `forge`, `terrain_gen` ou `ore_gen`. Ver abaixo                                                                                                                                                                                         |
| `hook`       | apenas `mod_event` | objeto            | nenhum                                     | Escuta através de um método de outro mod em vez de um evento do Forge. Ocupa o lugar de `class`; ver Ganchos fora do barramento do carregador abaixo                                                                                                                                         |
| `subclasses` | apenas `mod_event` | booleano          | `false`                                    | `true` também corre a entrada para cada classe de evento que estende `class`                                                                                                                                                                                                                 |
| `when`       | não                | objeto            | nenhum                                     | As condições que todos os outros ficheiros têm, como o `when` de um diálogo: `advancement`, `dimension`, `scoreAtLeast` com `objective`, `team`, `data`, `gate` e os restantes. Verificado para o jogador do evento; um evento sem jogador nunca passa num `when`                            |
| `runs`       | não                | texto             | nenhum                                     | Executado como o jogador: `mypack:name` corre uma função, `card:<id>` mostra uma carta, `dialog:<id>` abre um diálogo, `command:<line>` corre um comando, incluindo um comando do pacote. Sem jogador, uma função corre na posição do evento; uma carta ou um diálogo é recusado ao carregar |
| `cancel`     | não                | bool              | `false`                                    | Pára o evento, nos eventos que se podem parar. Listados abaixo, por evento; num evento que não se pode parar, fica no log e é ignorado                                                                                                                                                       |
| `deny`       | não                | texto             | nenhum                                     | Mostrado ao jogador quando `when` falha, como uma linha na barra de mensagens, ou uma carta como `card:<id>`. Mostrado no máximo a cada dois segundos por entrada                                                                                                                            |

Uma entrada com `script` e `scriptFile` ao mesmo tempo é ignorada e fica no log como erro. Uma entrada precisa de pelo menos um de `runs`, `cancel` e um script; caso contrário, é ignorada e fica no log. Quando `when` falha, `runs`, `cancel` e o script são todos ignorados. Um script `when` que falha, excede o tempo limite ou não compila conta como falso, por isso a entrada é ignorada da mesma forma e o log indica-o.

Uma entrada `detector_change`, em `assets/<namespace>/scripts/events/`:

```json
{
  "event": "detector_change",
  "filter": { "detector": "gate_sensor", "dimension": "overworld" },
  "runs": "function mypack:gate_toggled"
}
```

Chaves de filtro:

| Chave         | Valor                                          | Corresponde a                                                                                                                                      |
| ------------- | ---------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`   | id de dimensão, ou uma lista deles             | A dimensão onde o evento acontece                                                                                                                  |
| `block`       | id de bloco, ou uma forma `#`                  | O bloco colocado ou partido                                                                                                                        |
| `detector`    | nome de detetor, ou uma lista deles            | O nome `detector` do bloco que mudou                                                                                                               |
| `entity`      | id de entidade                                 | A entidade a que o evento diz respeito                                                                                                             |
| `item`        | id de item, ou uma forma `#`                   | O item na mão principal do jogador, do atacante ou de quem colocou, ver abaixo                                                                     |
| `biomes`      | nome de bioma, ou uma lista deles              | O bioma na posição do evento, com o nome como no `biomes` de uma regra de carta                                                                    |
| `raid`        | id de raide, ou uma lista deles                | A raide a que o evento diz respeito, para `raid_start`, `raid_wave` e `raid_end`. Um nome sem namespace fica com o namespace do ficheiro do pacote |
| `caveRegions` | chave de região de caverna, ou uma lista delas | A região de caverna na posição do evento. Uma chave sem namespace fica com o namespace do ficheiro do pacote                                       |
| `game`        | nome de ficheiro de jogo, ou uma lista deles   | O jogo de tabuleiro a que o evento diz respeito, em `board_move` e `board_end`, com o nome que o ficheiro do jogo tem, como `chess`                |
| `command`     | nome de comando                                | O nome do comando, para `command_run`                                                                                                              |
| `advancement` | id de progresso                                | O id do progresso, para `advancement`                                                                                                              |
| `button`      | `left` ou `right`                              | O botão do rato, para `block_click`                                                                                                                |
| `keybind`     | id do atalho, como `mypack:board`              | O atalho carregado, para `key_press`. Ver Ficheiros de atalhos                                                                                     |
| `stage`       | nome de fase, ou uma lista                     | A fase que mudou, para `stage_change`                                                                                                              |
| `change`      | `added` ou `removed`                           | Se a fase foi acrescentada ou removida, para `stage_change`                                                                                        |

Um evento sem bloco nunca corresponde a um filtro `block`, por isso uma entrada `entity_hurt`, `entity_spawn`, `entity_despawn` ou `player_login` com uma chave `block` nunca corre.

O filtro `item` verifica estas mãos:

- `entity_hurt`: a mão principal do atacante, que pode ser um mob.
- `block_break` e `player_login`: a mão principal do jogador.
- `block_place`: a mão com que o jogador colocou o bloco. Quando quem coloca não é um jogador, a mão principal de quem coloca.
- `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss` e `trade`: a pilha a que o evento diz respeito, a usada, criada, apanhada, largada ou recebida na troca. `block_harvest` e `weight_tier`: a mão principal do jogador.

Todos os tipos de evento recebem `pos`, `entity`, `player` e `item` além dos valores abaixo, para que um script nunca precise de saber para que evento está a correr. `pos` é a posição do evento (a origem do mundo em `server_tick` e `map_reset`). `entity` é a entidade a que o evento diz respeito, ou `null`. `player` é essa entidade quando é um jogador; caso contrário, é o jogador por trás do evento, como o atacante ou quem matou, ou `null`. `item` é a pilha que o filtro `item` verifica, que fica vazia quando não há nenhuma. Os valores abaixo são os que o evento acrescenta ou nomeia para si. Um `mod_event` recebe os mesmos quatro do seu evento.

Tipos de evento:

| Evento               | Quando dispara                                                                                                                                                                                                                                                                                  | Valores que o script recebe                                                                                                                                 | `"cancel"` funciona                        |
| -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------ |
| `block_place`        | Um bloco é colocado                                                                                                                                                                                                                                                                             | `rdpl`, `pos`, `state`, `entity` (quem coloca)                                                                                                              | Sim                                        |
| `block_break`        | Um jogador parte um bloco                                                                                                                                                                                                                                                                       | `rdpl`, `pos`, `state`, `player`                                                                                                                            | Sim                                        |
| `entity_hurt`        | Qualquer entidade viva, jogadores incluídos, está prestes a sofrer dano. Não dispara para uma entidade invulnerável a esse dano, já morta, ou resistente ao dano de fogo                                                                                                                        | `rdpl`, `entity`, `attacker`, `damageType`, `amount`                                                                                                        | Sim                                        |
| `entity_spawn`       | Um mob entra no mundo pela primeira vez. Os jogadores não disparam este evento                                                                                                                                                                                                                  | `rdpl`, `entity`                                                                                                                                            | Sim, e a entidade nunca aparece            |
| `entity_despawn`     | Um mob desaparece, ou a remoção temporizada de uma variante de entidade a termina                                                                                                                                                                                                               | `rdpl`, `entity`                                                                                                                                            | Não                                        |
| `player_login`       | Um jogador entra                                                                                                                                                                                                                                                                                | `rdpl`, `player`                                                                                                                                            | Não                                        |
| `player_tick`        | A cada `every` ticks, para cada jogador, depois do tick                                                                                                                                                                                                                                         | `rdpl`, `player`, `pos`                                                                                                                                     | Não                                        |
| `server_tick`        | A cada `every` ticks, uma vez, depois do tick                                                                                                                                                                                                                                                   | `rdpl` (a Superfície), `tick` (a hora do mundo)                                                                                                             | Não                                        |
| `dimension_change`   | Um jogador chegou a outra dimensão                                                                                                                                                                                                                                                              | `rdpl`, `player`, `from`, `to` (números de dimensão)                                                                                                        | Não                                        |
| `loot_drop`          | Um mob morreu e os seus drops estão prestes a aparecer (`"cancel"` os limpa)                                                                                                                                                                                                                    | `rdpl`, `entity`, `attacker`, `damageType`, `drops`                                                                                                         | Não                                        |
| `entity_travel`      | Uma entidade está prestes a ir para outra dimensão                                                                                                                                                                                                                                              | `rdpl`, `entity`, `from`, `to` (números de dimensão)                                                                                                        | Sim, e a entidade fica onde está           |
| `rocket_launch`      | Um foguete (Galacticraft, Extra Planets ou GalaxySpace) descola rumo ao espaço: por um controlador de lançamento depois de passarem os portões e a verificação de nível (`"cancel"` faz voltar o foguete para trás), ou para o mapa dos planetas (`to` é a sua dimensão atual, cancel ignorado) | `rdpl`, `entity` (o foguete), `rocket` (o mesmo), `player` (quem vai a bordo, vazio para um foguete sem tripulação), `from`, `to`                           | Sim, e o foguete volta para trás           |
| `rocket_land`        | Um foguete (Galacticraft, ExtraPlanets ou GalaxySpace) aterrou numa plataforma de aterragem depois de um voo                                                                                                                                                                                    | `rdpl`, `entity` (o foguete), `player` (quem vai a bordo, vazio se não tiver tripulação), `to` (a dimensão onde aterrou)                                    | Não                                        |
| `mod_event`          | O evento nomeado por `class` dispara no servidor                                                                                                                                                                                                                                                | `rdpl`, `event`, `player`                                                                                                                                   | Sim, quando esse evento pode ser cancelado |
| `pregen_done`        | Uma pré-geração terminou. Uma que foi parada não dispara o evento                                                                                                                                                                                                                               | `rdpl`                                                                                                                                                      | Não                                        |
| `map_reset`          | Um reset do mapa terminou                                                                                                                                                                                                                                                                       | `rdpl`, `swept`                                                                                                                                             | Não                                        |
| `firework_burst`     | Um foguete de um item com `firework` detona                                                                                                                                                                                                                                                     | `rdpl`, `firework`, `pos`                                                                                                                                   | Não                                        |
| `bell_ring`          | Um bloco de sino de um pacote está prestes a tocar, por um clique, um projétil ou redstone (`"cancel"` impede o toque)                                                                                                                                                                          | `rdpl`, `pos`, `state`, `player` (nenhum quando ninguém o tocou)                                                                                            | Sim, e o sino fica em silêncio             |
| `portal_lit`         | Uma moldura de portal de dimensão é acesa, pelo seu isqueiro ou por um fluido                                                                                                                                                                                                                   | `rdpl`, `pos` (o primeiro bloco do portal), `player` (nenhum para um fluido), `portal`                                                                      | Não                                        |
| `portal_travel`      | Um jogador atravessa um bloco de portal de dimensão                                                                                                                                                                                                                                             | `rdpl`, `pos`, `player`, `portal`                                                                                                                           | Não                                        |
| `gate_unlock`        | Um portão abre para um jogador, em simultâneo com `gate_open`                                                                                                                                                                                                                                   | `rdpl`, `player`, `gate`                                                                                                                                    | Não                                        |
| `gate_refused`       | Um portão faz regressar um jogador                                                                                                                                                                                                                                                              | `rdpl`, `player`, `gate`                                                                                                                                    | Não                                        |
| `portway_activate`   | Um jogador ativa um portway ao clicar nele com o botão direito                                                                                                                                                                                                                                  | `rdpl`, `pos`, `player`, `portway`, `network`                                                                                                               | Não                                        |
| `portway_travel`     | Uma viagem por portway passou todas as verificações e está prestes a acontecer                                                                                                                                                                                                                  | `rdpl`, `player`, `from` (o portway de onde sai, vazio para um item), `to` (o destino), `portway` (o destino), `network`                                    | Sim, a viagem é recusada                   |
| `board_move`         | Foi jogada uma jogada num jogo de tabuleiro, por um jogador ou pelo computador                                                                                                                                                                                                                  | `rdpl`, `pos`, `player` (o primeiro titular online do lado que jogou, vazio quando jogou o computador), `board`, `game`, `side`, `from`, `to`, `piece`      | Não                                        |
| `board_end`          | Um jogo de tabuleiro terminou, por resultado, desistência, acordo ou relógio. Terminar um tabuleiro com `game board end` não dispara o evento                                                                                                                                                   | `rdpl`, `pos`, `board`, `game`, `winner` (o nome de um lado, ou `draw`), `reason`                                                                           | Não                                        |
| `container_open`     | Um jogador abre um bloco de contentor do pacote                                                                                                                                                                                                                                                 | `rdpl`, `pos`, `player`, `container`                                                                                                                        | Não                                        |
| `gate_open`          | Um portão abre para um jogador                                                                                                                                                                                                                                                                  | `rdpl`, `player`, `gate`                                                                                                                                    | Não                                        |
| `card_show`          | Uma regra de carta mostrou a sua carta a um jogador                                                                                                                                                                                                                                             | `rdpl`, `player`, `card`                                                                                                                                    | Não                                        |
| `hearts_change`      | Foi concedida a um jogador uma recompensa ou perda de corações                                                                                                                                                                                                                                  | `rdpl`, `player`, `reward` (o `id` da entrada), `loss`                                                                                                      | Não                                        |
| `player_downed`      | Um jogador cai em vez de morrer, ver [Ficar caído](08-game-modes.md#ficar-caído)                                                                                                                                                                                                                | `rdpl`, `player`, `by` (a entidade que desferiu o golpe, ou vazio)                                                                                          | Não                                        |
| `player_revived`     | Um jogador caído é reanimado por um colega de equipa                                                                                                                                                                                                                                            | `rdpl`, `player`, `by` (quem reanimou)                                                                                                                      | Não                                        |
| `exposure_level`     | O nível de exposição de um jogador a um perigo muda, para cima ou para baixo                                                                                                                                                                                                                    | `rdpl`, `player`, `hazard`, `from`, `to`                                                                                                                    | Não                                        |
| `order_done`         | Uma ordem de trabalho foi cumprida, uma vez por cada jogador que recompensa                                                                                                                                                                                                                     | `rdpl`, `player`, `sign` (a palavra `sign` da ordem)                                                                                                        | Não                                        |
| `round_start`        | Uma ronda abre, depois de as equipas serem colocadas                                                                                                                                                                                                                                            | `rdpl`                                                                                                                                                      | Não                                        |
| `round_end`          | Uma ronda termina, por tempo, pontuação, vencedor ou reset                                                                                                                                                                                                                                      | `rdpl`, `objective` (o objetivo terminado), `winner` (o nome apresentado da equipa ou do jogador vencedor, vazio quando não há)                             | Não                                        |
| `team_join`          | Um jogador entra numa equipa, por um comando, uma carta, uma escolha ou um sorteio                                                                                                                                                                                                              | `rdpl`, `player`, `team` (o nome da equipa), `teamName` (o nome apresentado)                                                                                | Não                                        |
| `team_leave`         | Um jogador sai de uma equipa, incluindo ao passar para outra                                                                                                                                                                                                                                    | `rdpl`, `player`, `team` (o nome da equipa), `teamName` (o nome apresentado)                                                                                | Não                                        |
| `intro_done`         | Um jogador terminou a introdução do mundo                                                                                                                                                                                                                                                       | `rdpl`, `player`                                                                                                                                            | Não                                        |
| `player_logout`      | Um jogador sai                                                                                                                                                                                                                                                                                  | `rdpl`, `player`                                                                                                                                            | Não                                        |
| `player_respawn`     | Um jogador renasceu                                                                                                                                                                                                                                                                             | `rdpl`, `player`                                                                                                                                            | Não                                        |
| `player_death`       | Um jogador está a morrer                                                                                                                                                                                                                                                                        | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                  | Não                                        |
| `entity_death`       | Uma entidade viva que não seja jogador está a morrer                                                                                                                                                                                                                                            | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                  | Não                                        |
| `entity_phase`       | Uma variante de entidade passa para outra fase de vida ou volta à base, ver Fases. Não dispara para um jogador                                                                                                                                                                                  | `rdpl`, `entity`, `from`, `to` (números de fase, `0` para a base)                                                                                           | Não                                        |
| `entity_tick`        | A cada `every` ticks (20) para cada entidade carregada que não seja jogador. Filtros: `entity`, `dimension`, `biomes`, `caveRegions`                                                                                                                                                            | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                                                | Não                                        |
| `projectile_hit`     | Uma seta, bola de fogo ou item lançado atinge uma entidade ou um bloco. `entity` é o projétil, por isso o filtro `entity` indica-o, como `minecraft:arrow`. Filtros: `entity`, `dimension`, `biomes`                                                                                            | `rdpl`, `entity` (o projétil), `shooter`, `target`, `hit` (`"entity"` ou `"block"`), `pos`, `player` (quando um jogador o disparou)                         | Sim, e pára o impacto                      |
| `block_interact`     | Um jogador clica com o botão direito num bloco                                                                                                                                                                                                                                                  | `rdpl`, `pos`, `state`, `player`, `facing`, `hand`                                                                                                          | Sim                                        |
| `item_use`           | Um jogador clica com o botão direito com um item, no ar ou num bloco. Um clique num bloco pode disparar para o bloco e outra vez para o item                                                                                                                                                    | `rdpl`, `pos` (`null` para um clique no ar), `player`, `item`, `hand`, e `state` quando foi clicado um bloco                                                | Sim                                        |
| `block_click`        | Um jogador clica com o botão esquerdo ou direito num bloco (`"cancel"` impede-o)                                                                                                                                                                                                                | `rdpl`, `pos`, `state`, `player`, `hand`, `button`                                                                                                          | Sim                                        |
| `entity_interact`    | Um jogador clica com o botão direito numa entidade (`"cancel"` impede-o)                                                                                                                                                                                                                        | `rdpl`, `entity`, `player`, `hand`                                                                                                                          | Sim                                        |
| `chat`               | Um jogador envia uma mensagem de chat. Um script que devolve o texto `"cancel"` cancela a mensagem; qualquer outro texto que devolva substitui a mensagem                                                                                                                                       | `rdpl`, `player`, `message`                                                                                                                                 | Sim                                        |
| `command_run`        | Um comando está prestes a correr (`"cancel"` impede-o)                                                                                                                                                                                                                                          | `rdpl`, `command`, `args`, `sender`, `player` (quando um jogador o enviou)                                                                                  | Sim                                        |
| `explosion`          | Uma explosão está prestes a partir blocos. `"cancel"` mantém os blocos; as entidades continuam a sofrer dano                                                                                                                                                                                    | `rdpl`, `pos`, `blocks`, `entity`                                                                                                                           | Sim                                        |
| `advancement`        | Um jogador ganha um progresso                                                                                                                                                                                                                                                                   | `rdpl`, `player`, `id`                                                                                                                                      | Não                                        |
| `container_close`    | Um jogador fecha um bloco de contentor do pacote                                                                                                                                                                                                                                                | `rdpl`, `pos`, `player`, `container`                                                                                                                        | Não                                        |
| `inventory_change`   | Uma ranhura do inventário de um jogador muda. Enquanto uma janela, como um baú, está aberta, a mudança é registada quando ela fecha                                                                                                                                                             | `rdpl`, `player`, `slot`, `item`                                                                                                                            | Não                                        |
| `server_started`     | O servidor arrancou                                                                                                                                                                                                                                                                             | `rdpl` (a Superfície)                                                                                                                                       | Não                                        |
| `server_stopping`    | O servidor está prestes a parar                                                                                                                                                                                                                                                                 | `rdpl` (a Superfície)                                                                                                                                       | Não                                        |
| `level_tick`         | A cada `every` ticks (20), em cada dimensão                                                                                                                                                                                                                                                     | `rdpl`, `tick`, `dimension`                                                                                                                                 | Não                                        |
| `block_random_tick`  | Um bloco recebe um tick aleatório                                                                                                                                                                                                                                                               | `rdpl`, `pos`, `state`                                                                                                                                      | Não                                        |
| `detector_change`    | Um bloco com a chave `detector` vê a sua energia de redstone ligar ou desligar. Filtros: `detector`, `dimension`, `block`, `biomes`, `caveRegions`                                                                                                                                              | `rdpl`, `pos`, `state`, `detector`, `powered`                                                                                                               | Não                                        |
| `block_fall_start`   | Um bloco começa a cair                                                                                                                                                                                                                                                                          | `rdpl`, `pos`, `state`, `entity`                                                                                                                            | Não                                        |
| `block_fall_end`     | Um bloco que cai aterra e é colocado no sítio onde aterra. Não dispara quando o bloco parte em vez disso                                                                                                                                                                                        | `rdpl`, `pos`, `state`, `entity`                                                                                                                            | Não                                        |
| `block_pick`         | Um jogador criativo escolhe um bloco com o botão do meio                                                                                                                                                                                                                                        | `rdpl`, `pos`, `state`, `item`, `player`                                                                                                                    | Não                                        |
| `loot_roll`          | Uma tabela de saque foi sorteada e os seus drops estão prestes a aparecer: um baú, um bloco, um mob ou uma pesca. `"cancel"` limpa-os                                                                                                                                                           | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                                           | Sim, e limpa os drops                      |
| `item_consume`       | Um jogador acaba de usar um item, como comer ou beber                                                                                                                                                                                                                                           | `rdpl`, `player`, `item`                                                                                                                                    | Não                                        |
| `item_craft`         | Um jogador tira de uma grelha de fabrico ou de uma fornalha um item fabricado ou fundido                                                                                                                                                                                                        | `rdpl`, `player`, `item`, `source` (`"craft"` ou `"smelt"`)                                                                                                 | Não                                        |
| `item_pickup`        | Um jogador apanha um item largado                                                                                                                                                                                                                                                               | `rdpl`, `player`, `item`                                                                                                                                    | Não                                        |
| `item_toss`          | Um jogador larga um item                                                                                                                                                                                                                                                                        | `rdpl`, `player`, `item`                                                                                                                                    | Não                                        |
| `block_harvest`      | Um jogador colhe uma planta madura com o botão direito, ver Colheita com o botão direito                                                                                                                                                                                                        | `rdpl`, `pos`, `state` (a planta antes de ser colhida), `player`, `fortune`, `replant`                                                                      | Não                                        |
| `trade`              | Um jogador completa uma troca com um aldeão                                                                                                                                                                                                                                                     | `rdpl`, `entity` (o aldeão), `player`, `item` (o que o jogador recebeu), `bought`, `boughtSecond`, `sold` (pilhas de itens da troca)                        | Não                                        |
| `weight_tier`        | O peso transportado por um jogador passa para outro escalão da regra de pesos dos itens, ou sai de todos os escalões                                                                                                                                                                            | `rdpl`, `player`, `from`, `to` (números de escalão contados a partir de `0`, `-1` para nenhum escalão)                                                      | Não                                        |
| `structure_place`    | Uma estrutura de um pacote é escrita no mundo: um mapa de estrutura, uma masmorra ou um lote de aldeia. Dispara uma vez para cada estrutura, no chunk que contém a sua origem, e corre enquanto o mundo é gerado                                                                                | `rdpl`, `pos` (a origem da estrutura), `id` (a chave da estrutura), `dimension`                                                                             | Não                                        |
| `structure_respawn`  | Uma estrutura que renasce foi reposta (correu a sua regra `respawn`)                                                                                                                                                                                                                            | `rdpl`, `pos` (a origem da estrutura), `id` (a chave da estrutura), `dimension`                                                                             | Não                                        |
| `raid_start`         | Um ataque começa, sem nenhum jogador                                                                                                                                                                                                                                                            | `rdpl`, `raid` (o id do ataque), `waves` (quantas ondas tem)                                                                                                | Não                                        |
| `raid_wave`          | Uma onda de um ataque chega, sem nenhum jogador                                                                                                                                                                                                                                                 | `rdpl`, `raid`, `wave` (a onda que chegou), `waves`                                                                                                         | Não                                        |
| `raid_end`           | Um ataque acaba, ganho ou perdido, sem nenhum jogador                                                                                                                                                                                                                                           | `rdpl`, `raid`, `wave`, `waves`, `won` (`true` para uma vitória)                                                                                            | Não                                        |
| `dialog_pick`        | Um jogador escolhe uma resposta, depois de `sets`, `runs`, `card` e `loot`, antes de o diálogo passar ao seu próximo nó                                                                                                                                                                         | `rdpl`, `dialog`, `node`, `reply` (o número escolhido), `text` (o texto da resposta)                                                                        | Não                                        |
| `dialog_end`         | Um diálogo acaba, depois de correr a sua função `closes`                                                                                                                                                                                                                                        | `rdpl`, `dialog`, `node`                                                                                                                                    | Não                                        |
| `environment_change` | Um ambiente liga-se ou desliga-se numa dimensão, por um comando ou por uma estação. Carregar um mundo guardado nunca o dispara                                                                                                                                                                  | `rdpl`, `dimension`, `environment` (o primeiro ambiente que se ligou, ou vazio), `entered` e `left` (listas de nomes), `pos` (o ponto de spawn da dimensão) | Não                                        |
| `dice_roll`          | Um lançamento de `/rdplserver game` ou de um item que `rolls` é anunciado, depois das suas regras de cartas                                                                                                                                                                                     | `rdpl`, `pos`, `player` (nenhum para a consola ou um bloco de comandos), `what`, `total`                                                                    | Não                                        |
| `key_press`          | Um jogador carrega num atalho de um pacote, depois de o `runs` do atalho ter começado. O `cooldown` do atalho aplica-se primeiro, por isso um carregamento dentro dele não dispara nada. Ver Ficheiros de atalhos                                                                               | `rdpl`, `player`, `keybind` (o id do atalho)                                                                                                                | Não                                        |
| `stage_change`       | Uma fase é acrescentada a um jogador ou retirada, por um comando, um script ou outro mod, nas fases de etiqueta de um pacote ou no GameStages quando está presente. Dispara uma vez por cada mudança real: acrescentar uma fase que o jogador já tem não dispara nada                           | `rdpl`, `player`, `stage` (o nome da fase), `change` (`"added"` ou `"removed"`), `added` (`true` para uma fase acrescentada)                                | Não                                        |
| `air_click`          | Um jogador clica com o botão esquerdo no vazio: o braço balança sem bloco nem entidade atingida. Dispara só para a mão principal, nunca quando no mesmo tick atingiu uma entidade ou um bloco, nunca quando o servidor encontra um bloco ao alcance do jogador, e nunca para um espetador       | `rdpl`, `player`, `hand`, `button` (`"left"`)                                                                                                               | Não                                        |

Um script cujo valor final é o texto `"cancel"` cancela o evento onde a tabela diz que funciona. Um evento que uma regra de zona ou outro mod já cancelou nunca chega a um script. `entity_despawn` não dispara para mortes, descarregamentos de chunks nem `/kill`.

`player_tick`, `server_tick`, `dimension_change`, `loot_drop`, `entity_travel` e `mod_event` leem apenas algumas chaves de filtro:

- `player_tick` e `dimension_change` leem `dimension` e `item`.
- `loot_drop`, `entity_travel`, `map_reset`, `card_show`, `order_done`, `player_logout`, `player_respawn`, `player_death`, `entity_death`, `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss`, `trade`, `weight_tier` e `dice_roll` leem `dimension`, `entity`, `item` e `rank`.
- `loot_roll` lê `dimension`, `entity`, `table` e `targetType`.
- `block_interact` e `block_harvest` leem todas as chaves.
- `bell_ring` lê `dimension` e `block`.
- `entity_tick` lê `dimension`, `entity`, `biomes` e `caveRegions`; `projectile_hit` lê `dimension`, `entity` e `biomes`, em que `entity` indica o projétil.
- `structure_place` e `structure_respawn` leem `dimension`, `biomes` e `caveRegions`; `environment_change` lê `dimension`.
- `biomes` e `caveRegions` são também lidas por todos os eventos acima que leem `dimension`, exceto `mod_event`.
- `mod_event` lê `dimension` e `rank`.
- `server_tick` não lê nenhuma.
- `key_press` lê `dimension` e `keybind`.
- `stage_change` lê `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions`, `stage` e `change`.
- `air_click` lê `dimension`, `item`, `biomes` e `caveRegions`.
- `rocket_launch` e `rocket_land` leem `dimension` e `entity`.

`rank` aceita a chave de uma definição de patente, ou uma lista de chaves, e corresponde quando a entidade a que o evento diz respeito tem uma dessas patentes. Uma chave sem espaço de nomes toma o espaço de nomes do ficheiro do pacote onde está o filtro. Os eventos cuja entidade não tem patente nunca correspondem a um filtro com `rank`. `rdpl.rank(entity)` dá a um script a mesma chave como texto, ou uma cadeia vazia para uma entidade sem patente. A patente de um mob é sorteada quando entra no mundo, e `entity_spawn` corre depois disso, por isso `rdpl.rank(entity)` já responde num script de `entity_spawn`.

Se o filtro tiver uma chave que o evento não lê, a entrada é ignorada e o registo diz `the <event> event does not read the filter key '<key>', skipping the entry`.

Mais sobre estes eventos:

- `entity` aceita ids e os tipos `#monster`, `#creature`, `#ambient`, `#water_creature` e `#skeleton`.
- Em `loot_drop`, `entity` é o mob que morreu e `item` é o item que o seu assassino segura. Em `entity_travel`, `entity` é a entidade que viaja.
- `loot_roll` dispara uma vez por cada jogada de uma tabela de saque, depois de os drops de itens desativados serem retirados. Dispara para todas as tabelas de saque, incluindo a de morte de um mob, por isso a morte de um mob dispara `loot_drop` e `loot_roll`. `entity` é o mob a que a tabela pertence, e fica vazio num baú. `player` é o jogador que matou o mob ou abriu o baú, e fica vazio quando nenhum jogador causou a jogada, como com um funil ou um comando. `pos` é a posição do mob, senão a do jogador, senão a origem do mundo.
- `table` e `targetType` aceitam um valor ou uma lista. `table` corresponde ao id completo (`shrine:chests/vault`) ou ao id sem o seu namespace (`chests/vault`). `targetType` é `chest` para um caminho que começa por `chests/`, `block` para `blocks/`, `entity` para `entities/`, `fishing` para `gameplay/fishing` e `other` para qualquer outro caminho.
- Um script `loot_roll` não dispara de novo para uma jogada que os seus próprios comandos causam.
- `player_tick` e `server_tick` correm a cada 20 ticks, a menos que `every` indique outra coisa.
- `server_tick` corre uma vez para o servidor, pelo relógio da Superfície, e não tem jogador.
- `detector_change` dispara no fim do tick do mundo, depois de o estado `powered` do bloco ter mudado. `state` é o estado do detetor depois da mudança e `powered` é o novo valor. Não tem jogador e não pode ser cancelado, por isso um `runs` que precise de jogador é recusado. Um detetor colocado ao lado de energia não dispara pela energia que já tinha.

Um script de um dos novos tipos de evento que falha ou passa do limite de tempo fica desligado até ao próximo reload, e o registo diz `Script <name> is turned off until the next reload`. Os scripts dos outros eventos continuam a correr.

Os novos tipos:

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

- `map_reset` dispara uma vez, na Superfície, quando uma reposição do mapa termina; `swept` é o número de entidades que a reposição removeu. Não tem `entity` nem `player`.
- `gate_open` dispara quando um portão abre para um jogador, o que também acontece quando um cartão ou um comando o abre; `gate` é a chave do portão. `gate_unlock` dispara no mesmo momento; `gate_refused` dispara sempre que um portão devolve um jogador, a partir de um portal, de um portway ou de uma atualização de contentor.
- `portal_lit` e `portal_travel` indicam o bloco de portal em `portal`, `portway_activate` e `portway_travel` o bloco de portway em `portway` e a sua `network`; `portway_travel` define também `from` como o portway de onde sai, vazio para um item, e `to` como aquele para onde viaja; `container_open` indica o bloco de contentor em `container`. Cada um lê as chaves de filtro `dimension`, `entity`, `item`, `rank`, `biomes` e `caveRegions`, mais a chave do seu próprio nome: `gate` para `gate_open`, `gate_unlock` e `gate_refused`, `portal`, `portway` ou `container`. O valor é um id, um caminho simples como `ember_portal`, ou uma lista deles.

```json
{
  "event": "container_open",
  "filter": { "container": "mypack:vault" },
  "script": "if (!rdpl.gate('mypack:ember').open()) { rdpl.actionbar('The vault is sealed'); 'cancel'; }"
}
```

- `firework_burst` dispara quando um foguete de um item com `firework` detona; `firework` é o nome do item e `pos` a posição do bloco da explosão. Não tem `player`.
- `card_show` dispara depois de uma regra de cartas mostrar a sua carta a um jogador; `card` é a chave da regra.
- `board_move` dispara depois de uma jogada ser feita, antes de um jogo que ela termina ser fechado; `from` e `to` são as casas em texto, como `e2`, `player` é o primeiro jogador ligado que tem o lado que jogou, e fica vazio quando jogou o computador. `board_end` dispara quando o resultado é definido; não tem `player`. Ambos põem `pos` na posição inicial do tabuleiro.
- `bell_ring` dispara no servidor logo antes de um sino do pacote tocar, quer um jogador o tenha clicado, um projétil o tenha atingido ou redstone o tenha ativado. `pos` e `state` são os do sino, `player` é o jogador que o clicou e fica vazio para um projétil ou redstone, e `"cancel"` deixa o sino em silêncio. Lê também o filtro `block`, além de `dimension`.
- Um `projectile_hit` cancelado deixa o projétil a voar: não é removido, não causa dano e não fica preso. A entrada corre uma vez por cada entidade ou bloco que o projétil atravessa, e os ticks seguintes dentro do mesmo alvo são cancelados sem a executar de novo. Uma parede espessa faz correr a entrada uma vez por cada bloco que o projétil atravessa.

```json
{
  "event": "bell_ring",
  "filter": { "block": "mypack:town_bell" },
  "script": "'cancel';"
}
```

- `hearts_change` dispara depois de uma recompensa ou perda de corações ser concedida e os corações aplicados; `reward` é o `id` da entrada e `loss` é `true` para uma perda. Lê as chaves de filtro `dimension`, `entity`, `item`, `rank`, `biomes` e `caveRegions`, tal como `player_downed`, `player_revived` e `exposure_level`.
- `player_downed` dispara depois das regras de cartas de um jogador que caiu; `by` é a entidade que deu o golpe, vazio quando não houve nenhuma. `player_revived` dispara depois de um colega reanimar um jogador; `by` é quem o reanimou.
- `exposure_level` dispara depois das cartas quando o nível de um jogador num perigo muda; `hazard` é o nome do ficheiro do perigo, `from` e `to` são os níveis antigo e novo, e `0` significa não exposto. Não dispara na primeira leitura depois de um jogador entrar.
- `round_start` dispara uma vez, na Superfície, quando uma ronda abre, antes das cartas de `round_start`. `round_end` dispara uma vez, na Superfície, quando o objetivo de uma ronda termina, antes das cartas de `round_end`; `objective` é o nome do objetivo e `winner` o nome mostrado do vencedor, vazio quando a ronda não tem nenhum. Nenhum tem `entity` nem `player`, e nenhum lê uma chave de filtro.
- `team_join` e `team_leave` disparam depois das cartas `team_joined` e `team_left`, para um jogador que está ligado; `team` é o nome da equipa e `teamName` o nome por que é mostrada. Mudar de uma equipa para outra dispara `team_leave` e depois `team_join`. `intro_done` dispara depois de um jogador terminar a introdução do mundo, uma vez por exibição. Os três leem as chaves de filtro `dimension`, `entity`, `item`, `rank`, `biomes` e `caveRegions`.

```json
{
  "event": "hearts_change",
  "script": "if (reward == 'brave' && !loss) { rdpl.actionbar('Hearts now ' + rdpl.hearts()); }"
}
```

- `dice_roll` dispara para cada lançamento que nomeia o que foi lançado: `coin`, uma notação como `2d6`, um dado do pacote ou um baralho. `what` é esse nome, com a notação escrita como a chave de carta `roll` a lê, e `total` é o número a que o lançamento chegou (um baralho dá o lugar da carta tirada no baralho, contado a partir de 1). Os lançamentos que escolhem um jogador, uma equipa ou o vencedor de um desempate não disparam nada. Lê `dimension`, `entity`, `item` e `rank`.
- `order_done` dispara quando uma ordem de trabalho é cumprida, uma vez por cada jogador que ela recompensa, depois das recompensas da própria ordem; `sign` é a palavra `sign` da ordem, vazia quando não tem nenhuma.
- `player_logout` dispara quando um jogador sai do servidor. `player_respawn` dispara depois de um jogador renascer ou voltar do End.
- `player_death` dispara quando um jogador morre e `entity_death` quando qualquer outra entidade viva morre, ambos antes dos itens largados. Têm `attacker` e `damageType` como `entity_hurt`, e `"cancel"` não faz nada com eles. `entity` é a que morreu.
- `block_interact` dispara no servidor quando um jogador clica com o botão direito num bloco, uma vez por mão. Tem `state`, `facing` (a face clicada, em texto) e `hand`, e `"cancel"` impede o clique. Lê o filtro `block`, além de `dimension`, `entity` e `item`.
- `entity_hurt` recebe também `hurt`. `hurt.getAmount()` é o dano e `hurt.setAmount(value)` substitui-o por um número igual ou maior que zero. Ambos são o dano antes da armadura, por isso a armadura e os encantamentos continuam a reduzir o que a entidade finalmente sofre; zero cancela o dano do golpe.
- `loot_drop` limpa todos os itens largados pelo mob quando o script devolve `"cancel"`.
- `block_break` recebe `drops`, um objeto com `drops.clear()`, que remove todos os itens largados pelo bloco, e `drops.add(item, count)`, que acrescenta uma pilha de no máximo 32 por quebra. Só altera os itens largados quando o bloco larga itens e a quebra não é cancelada.

`drops`, em `loot_drop`, é a lista do que o mob larga. `drops.size()` conta-os, `drops.stack(index)` é a pilha de itens numa posição, `drops.remove(index)` tira um, `drops.clear()` tira todos, e `drops.add(item, count)` acrescenta uma pilha que aparece onde o mob morreu. Um script pode acrescentar no máximo 32 pilhas por morte. Acrescentar mais para o script com `A loot_drop script can add at most 32 stacks`, e um item desconhecido ou uma quantidade abaixo de 1 para-o com `Unknown item`. Ambos são erros de script, como qualquer outro.

`drops`, em `loot_roll`, é a lista que a tabela sorteou, e tem os mesmos métodos. O limite de 32 pilhas é por jogada, e a mensagem de erro é `A loot_roll script can add at most 32 stacks`.

`mod_event` deixa um script escutar um evento de outro mod, ou de um dos próprios eventos do jogo, pelo nome da sua classe. Põe o nome completo da classe em `class`. O registo indica e ignora a entrada nestes casos:

- `class` falta: `a mod_event needs a class`.
- Não existe nenhuma classe assim: `the class <name> was not found`.
- A classe não é uma classe de evento que possa ser escutada: `the class <name> is not a Forge event`.
- `bus` não é um barramento conhecido: `the bus <bus> is not known, use one of forge, terrain_gen, ore_gen, ignoring it`.
- A classe é abstrata e `subclasses` não é `true`: `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`.

O Forge dispara a maioria dos eventos no barramento `forge`, o predefinido. Alguns eventos de geração do mundo sob `net.minecraftforge.event.terraingen` vão para barramentos próprios. Em `terrain_gen`: `InitNoiseGensEvent`, `InitMapGenEvent`, `PopulateChunkEvent$Populate`, `DecorateBiomeEvent$Decorate`, `SaplingGrowTreeEvent`, `WorldTypeEvent$BiomeSize`, `WorldTypeEvent$InitBiomeGens`, `BiomeEvent$GetVillageBlockID` e `BiomeEvent$CreateDecorator`. Em `ore_gen`: `OreGenEvent$Pre`, `OreGenEvent$Post` e `OreGenEvent$GenerateMinable`. Os outros eventos desse pacote, como `PopulateChunkEvent$Pre` e `DecorateBiomeEvent$Post`, ficam em `forge`. Uma entrada cuja classe é disparada noutro barramento que não o seu `bus` é mantida, e o registo avisa `<name> is posted on the <its bus> bus, never on the <bus> bus, so this entry never runs; set "bus": "<its bus>"`. Cada entrada mantida regista a linha `mod_event hears <name> on the <bus> bus`, para o registo mostrar o que cada entrada escuta.

Só conta essa classe exata, a não ser que `subclasses` seja `true`. Com ele, um evento de qualquer classe que estenda `class` também dispara o script, e a linha do registo acaba em `, and every event that extends it`. O script corre apenas na thread do servidor, no mundo da entidade ou do evento, ou na Superfície quando o evento não tem nenhum dos dois. Um evento da mesma classe que o próprio script causa não o volta a correr. Recebe `rdpl`, `event` (o objeto do evento) e `player` (o jogador a que o evento diz respeito, ou `null`). Para uma atualização de bigorna (`net.minecraftforge.event.AnvilUpdateEvent`) é o jogador junto à bigorna, e o script corre na dimensão desse jogador. Para um evento de nível de encantamento (`net.minecraftforge.event.enchanting.EnchantmentLevelSetEvent`) o script corre na dimensão da mesa de encantamentos, `pos` é a mesa, e `player` é o jogador mais próximo a menos de 8 blocos dela, ou `null`. O `filter` de um `mod_event` aceita `dimension`, e `rank` para a entidade a que o evento diz respeito. `every` e as outras chaves funcionam como em qualquer evento. Um resultado `"cancel"` cancela o evento quando o evento pode ser cancelado.

#### Ganchos fora do barramento do carregador

Alguns mods mantêm o seu próprio barramento de eventos e nunca publicam no Forge. Uma entrada `mod_event` com `hook` em vez de `class` regista um único escutador nesse barramento, através de um método que o mod oferece para isso, e o script corre cada vez que o mod chama o escutador.

```json
{
  "event": "mod_event",
  "hook": { "class": "mymod.api.MyBus", "field": "INSTANCE", "method": "register" },
  "script": "rdpl.runCommand('say ' + args[0]);"
}
```

| Chave    | Obrigatória | Valor | O que faz                                                                                                                                                                             |
| -------- | ----------- | ----- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `class`  | sim         | texto | O nome completo da classe que tem o método, ou a classe que tem `field`                                                                                                               |
| `field`  | não         | texto | Um campo estático de `class` cujo valor é o objeto sobre o qual o método é chamado. Omite-o quando o método é estático                                                                |
| `method` | sim         | texto | O método que recebe o escutador. Tem de receber exatamente um parâmetro, e esse parâmetro tem de ser uma interface. Para escolher uma de várias sobrecargas, escreve `register(Type)` |

A entrada tem `hook` ou `class`, nunca os dois, e `hook` só é lido para um `mod_event`. `every`, `filter` com `dimension` e `rank`, e as outras chaves funcionam como em qualquer `mod_event`. O script recebe `args`, a lista dos argumentos que o mod passou ao escutador, e `rdpl`. Recebe também `player` quando um dos argumentos é um jogador. Um resultado `"cancel"` só é devolvido ao mod quando o método do escutador devolve um booleano.

Quando o mod chama o escutador na thread do servidor, o script corre de imediato. Uma chamada da thread principal do cliente é descartada. Uma chamada de qualquer outra thread enquanto um servidor está a correr entra numa fila de 256, que o tick seguinte do servidor começa a executar, e o mod recebe o valor zero de imediato. Quando a fila está cheia, as novas chamadas são descartadas. Sem servidor a correr, a chamada é descartada.

Uma classe que ainda não está carregada, ou um campo que ainda não tem valor antes de o servidor arrancar, não é um erro: a entrada espera e é tentada mais uma vez quando o servidor arrancar. Num recarregamento depois de o servidor ter arrancado, o mesmo caso é recusado de imediato. Um recarregamento não regista um segundo escutador para um gancho que já tem um.

| Caso                                          | Linha                                                                                                          |
| --------------------------------------------- | -------------------------------------------------------------------------------------------------------------- |
| Ainda não pronto antes de o servidor arrancar | `<id>: mod_event hook <key> is not ready yet, trying again when the server has started`                        |
| Escutador registado, só na primeira vez       | `<id>: mod_event hook registered one listener through <key>`                                                   |
| Entrada carregada, em cada carregamento       | `<id>: mod_event hook <key> runs its script when the mod calls the listener`                                   |
| Classe em falta                               | `<id>: hook class <class> was not found, ignoring it`                                                          |
| Campo em falta                                | `<id>: hook field <field> was not found in <class>, ignoring it`                                               |
| Campo ilegível                                | `<id>: hook field <field> could not be read: <error>, ignoring it`                                             |
| Campo vazio                                   | `<id>: hook field <field> of <class> has no value, ignoring it`                                                |
| Método em falta                               | `<id>: hook method <method> was not found in <class>, ignoring it`                                             |
| Várias sobrecargas                            | `<id>: hook method <method> has <n> overloads in <class>, name one as <method>(Type), ignoring it`             |
| Não estático, sem campo                       | `<id>: hook method <method> is not static and the hook names no field, ignoring it`                            |
| Número de parâmetros errado                   | `<id>: hook method <method> must take exactly one parameter, it takes <n>, ignoring it`                        |
| Parâmetro não é uma interface                 | `<id>: hook refused: <class>.<method> takes <type>, which is not an interface, ignoring it`                    |
| A chamada do mod falhou                       | `<id>: the mod_event hook call <key> failed: <error>`                                                          |
| `hook` noutro tipo de evento                  | `<id>: hook is only read for a mod_event, ignoring the entry`                                                  |
| `hook` e `class` juntos                       | `<id>: a mod_event takes a class or a hook, not both, ignoring it`                                             |
| `class` ou `method` em falta                  | `<id>: a hook needs a class and a method, ignoring it`                                                         |
| Fila cheia                                    | `Script hooks: 256 calls are already waiting for the server thread, dropping the new ones`, uma vez por rajada |

Nestas linhas `<id>` é o namespace do pacote e o ficheiro da entrada, e `<key>` é a classe, o campo se houver, e o método escrito como `class.field#method`, como `mymod.api.MyBus.INSTANCE#register`.

#### Mensagens de um cliente

Um script do cliente envia uma mensagem ao servidor com `rdpl.send(name, values)`, e uma entrada de evento de script chamada `pack:<name>` com `"from": "client"` recebe-a. O servidor só escuta o que a entrada aceita.

```json
{
  "event": "pack:mypack:cast",
  "from": "client",
  "accepts": { "spell": ["fire", "ice"], "power": { "min": 1, "max": 5 }, "note": { "length": 40 } },
  "every": 10,
  "script": "rdpl.actionbar(player.getName() + ' cast ' + message.spell + ' at ' + message.power);"
}
```

No cliente, `rdpl.send("mypack:cast", { spell: "fire", power: 3, note: "go" })` envia-a. O nome é `<namespace>:<path>` em minúsculas, e o `event` da entrada é `pack:` seguido desse nome.

| Chave     | Obrigatória     | Valor                | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                              |
| --------- | --------------- | -------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `from`    | não             | `server` ou `client` | `server`     | `client` faz a entrada ouvir mensagens dos clientes, e só essas: um evento `pack:` que um script do servidor emite nunca lhe chega. Só é lido para um evento `pack:`. Qualquer outro valor é registado e a entrada ignorada                                                                                                                                                                            |
| `accepts` | `from` `client` | objeto               | nenhuma      | Os valores que a mensagem pode ter, uma regra por nome. Uma lista são os textos ou números permitidos. `{ "min": 1, "max": 5 }` é um número nesse intervalo. `{ "length": 40 }` é texto com no máximo esse número de caracteres. Todos os valores nomeados têm de estar lá, e qualquer outro valor descarta a mensagem inteira. Só é lido numa entrada `from` `client`, e a entrada é ignorada sem ele |
| `every`   | não             | inteiro em ticks     | `1`          | Numa entrada `from` `client`, o tempo mínimo entre duas mensagens desse nome de um mesmo jogador. Uma mensagem mais cedo do que isso é descartada, e nada é registado                                                                                                                                                                                                                                  |

A execução do script da entrada corre no servidor para o jogador que enviou. Recebe `rdpl`, `player`, `pos` (o bloco em que o jogador está) e `message`, um objeto com os valores verificados. Nunca são espalhados pelos outros nomes, por isso um cliente não consegue substituir `rdpl` ou `player`. O `runs`, `when`, `cancel` e `deny` da entrada funcionam como em qualquer entrada.

Uma mensagem tem um objeto simples de texto, números e `true` ou `false`, com no máximo 2048 bytes de JSON, sob um nome de no máximo 96 caracteres. `rdpl.send` recusa um nome inválido, um valor aninhado ou texto em excesso como erro de script, e não envia nada. O servidor descarta uma mensagem sem entrada correspondente, uma que não passe as regras de `accepts`, ou uma malformada ou grande demais. Uma mensagem descartada é registada uma vez por nome e motivo até ao próximo reload:

`Client message '<name>' from <player> dropped: <reason>`

em que o motivo é `no entry`, `not accepted` ou `malformed`. Uma entrada com um `from` desconhecido, um `from` `client` sem `accepts`, ou um nome que não é `pack:`, ou um `accepts` numa entrada que não é `from` `client`, é registada e ignorada. Uma regra inválida em `accepts` também ignora a entrada.

### Ficheiros de atalhos

`<namespace>/keybinds/*.json` (cliente RDPL)

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Cada ficheiro declara uma tecla. O cliente acrescenta-a ao ecrã de controlos sob a sua `category`.

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

Quando o jogador carrega na tecla, o cliente envia ao servidor apenas o id do atalho. O servidor inicia então o `runs` para esse jogador, se existir, e dispara as entradas `key_press` do atalho. Ambos respeitam o `cooldown`, contado em ticks e verificado no cliente e no servidor. O cliente só sabe indicar qual das teclas declaradas foi carregada, por isso um atalho não precisa de um script no cliente nem de uma lista de valores aceites.

O id do atalho é o seu namespace e o nome do ficheiro sem `.json`, como `mypack:board`. Uma entrada `key_press` indica-o com a chave de filtro `keybind`.

`command` dá aos clientes vanilla a mesma ação através de um comando do pacote: correr o comando faz o que um carregamento faz, com o mesmo `cooldown`, a mesma função e a mesma entrada `key_press`.

Um atalho é uma funcionalidade do cliente RDPL, como uma textura, por isso um cliente vanilla não recebe a tecla. Em 1.12.2 um atalho acrescentado por um recarregamento de recursos aparece sem reiniciar.

| Chave      | Obrigatório | Valor              | Predefinição | O que faz                                                                                                                                                                                                                         |
| ---------- | ----------- | ------------------ | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | sim         | nome de tecla      | nenhum       | Uma tecla que o jogo conhece, como `key.keyboard.g`. Um nome desconhecido é registado e a tecla não fica registada                                                                                                                |
| `name`     | sim         | texto              | nenhum       | O rótulo no ecrã de controlos. Uma chave de língua como `key.mypack.board` é traduzida aí, e texto simples aparece como está escrito. Um nome com dois pontos, ou um que outro atalho já use, é registado e o ficheiro é ignorado |
| `category` | não         | texto              | `RDPL`       | O grupo em que a tecla fica no ecrã de controlos                                                                                                                                                                                  |
| `runs`     | não         | texto              | nenhum       | Executa-se para o jogador a cada carregamento, nas formas que o `runs` de um evento de script aceita: uma função, `card:<id>`, `dialog:<id>` ou `command:<linha>`                                                                 |
| `cooldown` | não         | inteiro de ticks   | `0`          | O tempo mínimo entre dois carregamentos desta tecla. Um valor abaixo de `0` conta como `0`                                                                                                                                        |
| `command`  | não         | nome em minúsculas | nenhum       | Um comando do pacote com este nome, feito de letras minúsculas, dígitos e sublinhados. Precisa de um `runs` que seja uma função. Caso contrário o comando é registado e descartado, e o atalho continua a funcionar               |
| `requires` | não         | lista de textos    | nenhum       | IDs de mods, namespaces de pacotes ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                     |

Um ficheiro sem `key` ou sem `name` é registado e ignorado.

### Ficheiros de nomes de mod

`<namespace>/mod_names/*.json` (cliente RDPL)

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Cada ficheiro muda o nome de um mod carregado: a sua entrada na lista de mods do Forge, e a linha com o nome do mod que o JEI e o HWYLA mostram nas descrições dos itens, que lê o mesmo nome.

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| Chave         | Obrigatório  | Valor            | Predefinição | O que faz                                                                                                         |
| ------------- | ------------ | ---------------- | ------------ | ----------------------------------------------------------------------------------------------------------------- |
| `mod`         | sim          | id de mod        | nenhum       | O mod a renomear. Um ficheiro sem `mod` é registado e ignorado                                                    |
| `name`        | uma das duas | texto            | nenhum       | O novo nome do mod                                                                                                |
| `description` | uma das duas | texto            | nenhum       | A nova descrição do mod na lista de mods                                                                          |
| `requires`    | não          | lista de cadeias | nenhum       | Ids de mod, espaços de nomes do pacote ou opções `config:` que têm de estar presentes, como em qualquer definição |

Um ficheiro precisa de pelo menos `name` ou `description`. Um mod que não está carregado é ignorado com uma linha no registo, e quando dois ficheiros indicam o mesmo mod, o último substitui o anterior. Os ficheiros de nomes de mod são uma função do cliente RDPL, por isso ficam desligados quando a opção `vanillaClients` da configuração do servidor está ligada.

### Ficheiros de HUD

`<namespace>/hud/*.json` (cliente RDPL)

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Cada ficheiro desenha uma linha de partes no HUD do jogo. O cliente desenha-a a partir de valores sincronizados que o servidor envia, por isso um script do servidor que define um valor sincronizado move a barra. Nenhum script corre no cliente para isto, a não ser que uma parte seja do tipo `script`, ver [Scripts de HUD](#scripts-de-hud).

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

As partes ficam numa linha, da esquerda para a direita, com um pequeno espaço entre elas. Um `line` não ocupa espaço na linha. O `x` e o `y` de cada parte afastam-na do seu sítio. O `offset` do ficheiro afasta a linha inteira do seu ponto de ancoragem. Uma parte que não é utilizável é registada e ignorada, e um ficheiro sem nenhuma parte utilizável é registado e ignorado.

Em `value` e `max`, um `{name}` que seja o valor inteiro lê o número sincronizado com esse nome. Em `text`, `{name}` é substituído pelo valor sincronizado, e `{name|alternativa}` mostra a alternativa enquanto nada estiver definido.

Quatro valores estão integrados, e uma parte lê-os pelo nome em `value`, `max` e `text`, como a um valor sincronizado. As condições `show` do ficheiro não os veem:

| Nome            | Valor                                                                                                                 |
| --------------- | --------------------------------------------------------------------------------------------------------------------- |
| `screen_width`  | A largura do ecrã, em píxeis à escala da GUI                                                                          |
| `screen_height` | A altura do ecrã, em píxeis à escala da GUI                                                                           |
| `mouse_x`       | A posição horizontal do rato, em píxeis à escala da GUI. Sem ecrã aberto, o rato lê o centro do ecrã                  |
| `mouse_y`       | A posição vertical do rato, em píxeis à escala da GUI e contada a partir do topo. Sem ecrã aberto lê o centro do ecrã |

Um valor sincronizado com o mesmo nome nunca aparece: o integrado tem sempre prioridade.

Chaves do ficheiro:

| Chave      | Obrigatório | Valor                                                                                                | Predefinição | O que faz                                                                                                                 |
| ---------- | ----------- | ---------------------------------------------------------------------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------- |
| `requires` | não         | lista de textos                                                                                      | nenhum       | IDs de mods, namespaces de pacotes ou opções `config:` que têm de estar presentes                                         |
| `anchor`   | não         | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` ou `bottom_right` | `top_left`   | Onde a linha fica no ecrã. Qualquer outro valor é registado e o ficheiro é ignorado                                       |
| `offset`   | não         | `[x, y]`, dois números inteiros                                                                      | `[0, 0]`     | Afasta a linha do seu ponto de ancoragem, em pixels. Qualquer outro número de valores é registado e o ficheiro é ignorado |
| `show`     | não         | objeto                                                                                               | sempre       | Quando a linha se mostra, com as chaves de `show` abaixo                                                                  |
| `parts`    | sim         | lista de objetos                                                                                     | nenhum       | As partes, desenhadas da esquerda para a direita. Ver as chaves de parte abaixo                                           |

Chaves de `show`. Sem `show` a linha está sempre visível, e cada chave é testada quando a linha é desenhada:

| Chave      | Obrigatório | Valor                                       | Predefinição | O que faz                                                                                                                                                         |
| ---------- | ----------- | ------------------------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `synced`   | não         | nome de valor sincronizado                  | nenhum       | O valor sincronizado que as chaves abaixo testam. Sem `synced` não testam nada                                                                                    |
| `is`       | não         | texto, número ou verdadeiro/falso           | nenhum       | Com `synced`: o valor tem de ser igual a isto                                                                                                                     |
| `isNot`    | não         | texto, número ou verdadeiro/falso           | nenhum       | Com `synced`: o valor não pode ser igual a isto                                                                                                                   |
| `atLeast`  | não         | número                                      | nenhum       | Com `synced`: o valor tem de ser um número, igual ou acima disto                                                                                                  |
| `atMost`   | não         | número                                      | nenhum       | Com `synced`: o valor tem de ser um número, igual ou abaixo disto                                                                                                 |
| `above`    | não         | número                                      | nenhum       | Com `synced`: o valor tem de ser um número estritamente acima disto                                                                                               |
| `below`    | não         | número                                      | nenhum       | Com `synced`: o valor tem de ser um número estritamente abaixo disto                                                                                              |
| `set`      | não         | booleano                                    | `true`       | Com `synced`: `true` exige que o valor esteja definido, também por uma predefinição. `false` mostra a linha só enquanto o valor não estiver definido              |
| `data`     | não         | uma verificação ou uma lista delas          | nenhum       | Verificações como na secção de dados sincronizados, todas têm de se cumprir                                                                                       |
| `stage`    | não         | nome de fase, ou uma lista                  | nenhum       | Mostrada só enquanto o cliente tiver todas as fases indicadas                                                                                                     |
| `notStage` | não         | nome de fase, ou uma lista                  | nenhum       | Escondida enquanto o cliente tiver qualquer das fases indicadas                                                                                                   |
| `holds`    | não         | id de item, tag `#`, ou `*`                 | nenhum       | Mostrada só enquanto a mão principal ou a secundária tiver um item que corresponda                                                                                |
| `screen`   | não         | `none`, `any`, ou um nome de classe de ecrã | qualquer     | `none` mostra só sem ecrã aberto, `any` só enquanto um estiver aberto. Um nome de classe, como `GuiInventory`, corresponde a esse ecrã, sem distinguir maiúsculas |

Chaves de parte. Cada parte tem `type` (obrigatório), `x`, `y` (números inteiros, predefinição `0`) e `alpha` (0 a 1, predefinição `1`):

| Chave       | Usada por                                | Valor                                                                      | Predefinição                                                         | O que faz                                                                                                                          |
| ----------- | ---------------------------------------- | -------------------------------------------------------------------------- | -------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | todas as partes                          | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line` ou `script` | nenhum                                                               | Que parte desenhar. Qualquer outro valor é registado e a parte ignorada. Uma parte `script` aceita também `script` ou `scriptFile` |
| `text`      | `text`                                   | texto com `{name}` ou `{name\|alternativa}`                                | vazio                                                                | O texto desenhado. A sua largura é medida a partir do texto                                                                        |
| `texture`   | `icon` obrigatório, `rectangle` opcional | caminho de textura, `namespace:caminho`                                    | nenhum                                                               | A imagem desenhada. Um `icon` sem textura é registado e ignorado. Um `rectangle` com uma desenha a imagem em vez da sua cor        |
| `item`      | `item` obrigatório                       | id de item                                                                 | nenhum                                                               | O item desenhado. Uma parte `item` sem item é registada e ignorada                                                                 |
| `value`     | `bar`                                    | número, ou `{name}` para um número sincronizado                            | `0`                                                                  | Quão cheia está a barra, em relação a `max`                                                                                        |
| `max`       | `bar`                                    | número, ou `{name}` para um número sincronizado                            | `100`                                                                | O valor que enche a barra                                                                                                          |
| `color`     | `bar`, `rectangle`, `line`               | cor hexadecimal                                                            | `#FFFFFF`                                                            | O preenchimento de uma barra, a cor de um retângulo ou de uma linha                                                                |
| `back`      | `bar`                                    | cor hexadecimal                                                            | `#000000`                                                            | O fundo atrás de uma barra                                                                                                         |
| `from`      | `gradient`                               | cor hexadecimal                                                            | `#FFFFFF`                                                            | A cor inicial de um gradiente                                                                                                      |
| `to`        | `gradient`; `line` obrigatório           | cor hexadecimal para um gradiente; `[x, y]` para uma linha                 | `#000000` para um gradiente                                          | Numa linha, o ponto final, relativo ao lugar da parte                                                                              |
| `direction` | `gradient`                               | `vertical` ou `horizontal`                                                 | `vertical`                                                           | O sentido em que o gradiente corre. Qualquer outro valor é lido como `vertical`                                                    |
| `width`     | todas menos `text`                       | número inteiro de pixels                                                   | barra `80`; `icon`, `item`, `rectangle`, `gradient` `16`; `line` `1` | A largura da parte                                                                                                                 |
| `height`    | todas menos `text` e `line`              | número inteiro de pixels                                                   | barra `8`; as outras `16`                                            | A altura da parte                                                                                                                  |

Uma cor hexadecimal tem a mesma forma que em qualquer outro sítio de uma definição, com ou sem `#` à frente.

### Eventos do cliente

`assets/<namespace>/scripts/client/*.json` (cliente RDPL)

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Um evento do cliente corre no cliente. Cada entrada nomeia um tipo de evento e pelo menos uma ação: mostrar ou esconder elementos do HUD, tocar um som, acrescentar uma linha de depuração, definir a cor de realce de um bloco ou correr um script. Uma entrada sem nenhuma dessas é registada e ignorada. Um evento do cliente não envia nada ao servidor e não tem `runs` nem `cooldown`; para um carregamento usa-se um atalho, e para uma mensagem o `rdpl.send` de um script do cliente.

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

| Tipo              | Quando dispara                                                                                                                                            |
| ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `client_start`    | Uma vez, no primeiro tick do cliente depois de o jogo arrancar. Não tem jogador, por isso uma entrada com `when` nunca corre                              |
| `client_login`    | Sempre que o cliente entra num mundo                                                                                                                      |
| `client_logout`   | Quando o cliente sai de um mundo. Não tem jogador, por isso uma entrada com `when` nunca corre                                                            |
| `client_tick`     | A cada `every` ticks do cliente, para o jogador. `every` tem por predefinição `20` e tem de ser pelo menos `1`                                            |
| `debug_text`      | Sempre que o ecrã F3 é construído, enquanto a informação de depuração se mostra. A sua `line` é acrescentada à esquerda, ou à direita com `side`          |
| `block_highlight` | Sempre que o contorno de um bloco está prestes a ser desenhado. A entrada desenha uma caixa na sua `color` com o seu `alpha` no lugar do contorno vanilla |
| `tooltip`         | Sempre que a descrição de um item é construída, depois das linhas de descrição do próprio pacote. Só o seu script corre                                   |
| `screen_open`     | Antes de um ecrã abrir, nunca para um ecrã que fecha. `"cancel"` impede o ecrã de abrir                                                                   |
| `key_press`       | Quando a tecla de um ficheiro de atalhos é carregada, como o servidor a ouve. A entrada indica o atalho em `key`                                          |
| `client_event`    | Quando um evento Forge da classe em `class` é publicado no cliente, enquanto há um jogador                                                                |

`hud_draw` não é um tipo próprio: é uma parte de script de um ficheiro de HUD, ver [Scripts de HUD](#scripts-de-hud). `screen_close` é recusado ao carregar com `not available on this version yet`.

Um evento do cliente aceita um `filter` com `dimension`, `item` para `tooltip`, e `block` e `item` para `block_highlight`. `every` só conta em `client_tick`; em qualquer outro tipo é registado e ignorado.

Chaves do evento do cliente:

| Chave        | Obrigatório                 | Valor                               | Predefinição | O que faz                                                                                                                         |
| ------------ | --------------------------- | ----------------------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | não                         | lista de textos                     | nenhum       | IDs de mods, namespaces de pacotes ou opções `config:` que têm de estar presentes                                                 |
| `event`      | sim                         | um dos tipos acima                  | nenhum       | O tipo de evento. Um tipo desconhecido ou em falta é registado e a entrada ignorada                                               |
| `every`      | não                         | ticks inteiros, pelo menos 1        | `20`         | Ticks do cliente entre execuções, só para `client_tick`                                                                           |
| `filter`     | não                         | objeto                              | todos        | As chaves de filtro acima                                                                                                         |
| `when`       | não                         | objeto                              | nenhum       | Condições que o cliente consegue testar. Uma chave que não consegue ler recusa a entrada, e o registo indica a chave (ver abaixo) |
| `show`       | não                         | lista de ids de ficheiros de HUD    | nenhum       | Volta a mostrar estes elementos do HUD, como `mypack:mana`                                                                        |
| `hide`       | não                         | lista de ids de ficheiros de HUD    | nenhum       | Esconde estes elementos do HUD até correr um `show` para o mesmo id                                                               |
| `sound`      | não                         | id de evento sonoro                 | nenhum       | Toca este som. Um id que não existe fica no log uma vez e não toca nada                                                           |
| `volume`     | não                         | número                              | `1.0`        | O volume do som                                                                                                                   |
| `pitch`      | não                         | número                              | `1.0`        | A altura do som                                                                                                                   |
| `line`       | obrigatório em `debug_text` | texto com marcadores `{name}`       | nenhum       | A linha de F3 acrescentada. Só permitida em `debug_text`, e obrigatória aí                                                        |
| `side`       | não                         | `left` ou `right`                   | `left`       | Em que coluna do F3 a linha entra. Só para `debug_text`                                                                           |
| `color`      | não                         | cor hexadecimal                     | `#000000`    | A cor da caixa. Só para `block_highlight`                                                                                         |
| `alpha`      | não                         | número de 0 a 1                     | `0.4`        | O nível de transparência da caixa. Só para `block_highlight`                                                                      |
| `script`     | não                         | texto                               | nenhum       | JavaScript inline a executar, ver [Scripts do cliente](#scripts-do-cliente). Não com `scriptFile`                                 |
| `scriptFile` | não                         | caminho                             | nenhum       | Um caminho dentro de `scripts/` no mesmo namespace, a terminar em `.js`                                                           |
| `key`        | `key_press` obrigatório     | id de atalho                        | nenhum       | O atalho que a entrada escuta, como `mypack:board`. Só para `key_press`                                                           |
| `class`      | `client_event` obrigatório  | texto                               | nenhum       | O nome completo da classe de evento a escutar, como num `mod_event`. Só para `client_event`                                       |
| `bus`        | não                         | `forge`, `terrain_gen` ou `ore_gen` | `forge`      | O barramento de eventos onde a classe é publicada. Só para `client_event`                                                         |
| `subclasses` | não                         | booleano                            | `false`      | `true` também corre a entrada para cada classe de evento que estende `class`. Só para `client_event`                              |

Cada chave de `when` que o cliente não consegue ler recusa a entrada, e o registo indica-a: `environments`, `season`, `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, e as chaves de equipa, pontuação e dieta. Essa entrada fica registada como `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`. Usa as restantes chaves de `when` como no servidor. Um `when` com `script` também é recusado: `a client event cannot use a when script, ignoring the entry`.

#### Scripts do cliente

Uma entrada do cliente com `script` ou `scriptFile` corre-o na thread do cliente sempre que o evento dispara, depois de passarem o `filter` e o `when` da entrada. O script recebe o [objeto rdpl do cliente](#o-objeto-rdpl-do-cliente), `player` (também `null` onde indicado) e os valores do seu tipo:

| Tipo                                                           | O script recebe também                                                                                                                                                    | Um resultado `"cancel"`                                                            |
| -------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------- |
| `client_start`, `client_login`, `client_logout`, `client_tick` | Nada mais. `client_start` e `client_logout` não têm jogador, por isso `player` é `null`                                                                                   | Salta o `show`, `hide` e `sound` da própria entrada                                |
| `tooltip`                                                      | `item` (a stack), `lines` (as linhas da descrição, numa lista que o script edita no próprio lugar), `advanced` (verdadeiro com F3+H ligado). `filter.item` escolhe o item | Nada                                                                               |
| `screen_open`                                                  | `screen` (o nome simples da classe do novo ecrã, como `GuiInventory`) e `title` (o nome do contentor num ecrã de contentor, senão vazio)                                  | O ecrã não abre, e as entradas seguintes não correm                                |
| `key_press`                                                    | `key` (o id do atalho)                                                                                                                                                    | Salta o `show`, `hide` e `sound` da própria entrada                                |
| `debug_text`                                                   | `left` e `right`, as listas de linhas que o pacote acrescenta às colunas do F3. Têm só as linhas do próprio pacote, primeiro as linhas `line`, também sob BetterF3        | Nada                                                                               |
| `block_highlight`                                              | `pos` e `state` do bloco observado                                                                                                                                        | Esconde a caixa. Sem isso, a caixa que a entrada desenharia de qualquer forma fica |
| `client_event`                                                 | `event`, o objeto do evento. A entrada é saltada enquanto não houver jogador                                                                                              | Cancela o evento quando é possível cancelá-lo                                      |

Um script de uma entrada com `show`, `hide` ou `sound` corre primeiro, e essas ações seguem-se, a não ser que ele devolva `"cancel"`.

#### Scripts de HUD

Uma parte do tipo `script` de um ficheiro de HUD desenha com código. O `show` da linha continua a decidir se ela é desenhada, e uma parte `script` não ocupa espaço na linha.

```json
{
  "anchor": "top_left",
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "script", "script": "draw.bar(4, 4, width, 6, rdpl.synced('mana'), rdpl.synced('mana_max'), '#3366FF', '#000000'); draw.text('Mana', 4, 14, '#FFFFFF');" }
  ]
}
```

Uma parte `script` aceita `script` ou `scriptFile`. Uma entrada `hud_draw` em `scripts/client` é recusada ao carregar. O script recebe `width` e `height` (o tamanho do ecrã) e `draw`, que só funciona durante essa execução e é um erro de script depois dela:

| Chamada                                                  | O que desenha                                                           |
| -------------------------------------------------------- | ----------------------------------------------------------------------- |
| `draw.text(text, x, y, color)`                           | O texto nesse sítio, numa cor hexadecimal                               |
| `draw.bar(x, y, width, height, value, max, color, back)` | Uma barra preenchida `value` de `max` em `color`, sobre um fundo `back` |
| `draw.icon(texture, x, y, width, height)`                | A imagem de um caminho de textura, `namespace:path`                     |
| `draw.item(item, x, y)`                                  | O item desse id, com 16 pixels                                          |
| `draw.rect(x, y, width, height, color, alpha)`           | Um retângulo preenchido, com `alpha` de 0 a 1                           |

As chamadas são feitas por ordem, por isso uma posterior desenha por cima de uma anterior. `x` e `y` são pixels a partir do canto superior esquerdo do ecrã, não do `anchor` do ficheiro.

### Scripts de registos

`<namespace>/scripts/registries/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Um script de registo acrescenta objetos a um registo do jogo enquanto o jogo carrega, o que um pacote de outra forma não consegue fazer. A categoria `content` precisa de `load` ligado e `vanillaClients` desligado, tal como os blocos e os itens.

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

| Chave        | Obrigatório | Valor           | Predefinição | O que faz                                                                                                     |
| ------------ | ----------- | --------------- | ------------ | ------------------------------------------------------------------------------------------------------------- |
| `requires`   | não         | lista de textos | nenhum       | IDs de mods, namespaces de pacotes ou opções `config:` que têm de estar presentes, como em qualquer definição |
| `registry`   | sim         | nome do registo | nenhum       | O registo a que acrescentar, escrito como o Forge o nomeia, como `minecraft:items` ou `minecraft:blocks`      |
| `script`     | um dos dois | texto           | nenhum       | JavaScript inline a executar                                                                                  |
| `scriptFile` | um dos dois | caminho         | nenhum       | Um caminho dentro de `scripts/` no mesmo namespace, a terminar em `.js`                                       |

O script corre uma vez, quando esse registo abre para registo, depois de todos os mods terem registado os seus objetos. Recebe dois valores:

- `registry` tem um método, `register(name, object)`, que acrescenta `object` com o nome `name`.
- `java(className)` devolve uma classe Java pelo seu nome completo, para que o script possa construir o objeto. Todos os tipos de script o recebem, não só os scripts de registo. Uma classe que não existe falha com `The class <name> was not found`.

O script não recebe `rdpl`, porque ainda não existe nenhum mundo.

`register` escreve uma linha no log e não regista o objeto, e o script continua a correr, nestes casos:

- O objeto não é do tipo que o registo guarda: `is not a <type>, not registering it`.
- O nome não está no namespace do próprio pacote: `is not in the pack namespace <namespace>, not registering it`.
- O nome já está ocupado: `is already registered in <registry>, skipping it`.
- O próprio registo rejeita o objeto: `could not be registered`.

Um sucesso regista `Script <name> registered <id> in <registry>`.

A própria entrada é registada no log e ignorada nestes casos:

- `registry` falta: `needs a registry`.
- Não tem script: `needs script or scriptFile`.
- Nenhum mod fornece o registo: `no mod provides the registry '<name>', ignoring it`.

Um script de registo que falha ou passa do limite de tempo fica desligado até ao próximo reload. Um objeto registado desta forma tem apenas o que o script lhe deu, por isso um bloco ou item ainda precisa do seu próprio modelo, textura e entradas de lang.

### Scripts em qualquer definição

Muitas definições aceitam um script ao lado da sua chave de função, com as mesmas quatro chaves de script em todas as situações:

- `script`: o script como texto, escrito em linha.
- `scriptFile`: o caminho de um ficheiro `.js` em `scripts/`, como `"scriptFile": "scripts/greet.js"`. Indica `script` ou `scriptFile`, nunca os dois.
- `args`: um objeto com os valores que o script lê como `args`. Um script pode servir muitas entradas, cada uma com os seus próprios valores.
- `include`: uma lista de caminhos `.js` que correm primeiro, no mesmo âmbito, para que as suas funções existam no script. Um ficheiro em falta regista `Script <id> not found` uma vez.

As chaves aparecem em duas formas. Na forma de objeto, uma chave que aceita um id de função aceita também um objeto com `runs` e as chaves de script:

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

Na forma plana, o objeto já tem a sua chave de função, `runs` (para a expiração de um portão, `function`), e as quatro chaves de script ficam ao lado dela nesse mesmo objeto:

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| Local                                     | Chaves                                     | Forma  |
| ----------------------------------------- | ------------------------------------------ | ------ |
| Diálogo                                   | `opens`, `closes`                          | Objeto |
| Ordem de trabalho                         | `wins`                                     | Objeto |
| Definições do modelo de mundo             | `pregenRuns`, `resetRuns`                  | Objeto |
| Ataque                                    | `starts`, `onWave`, `wins`, `loses`        | Objeto |
| Equipa                                    | `leadRuns`                                 | Objeto |
| Resultado do jogo de tabuleiro            | `wins`, `loses`, `draws`                   | Objeto |
| Baralho, uma entrada por carta            | `runs`                                     | Objeto |
| Exposição                                 | `onClear`, e o `onEnter` de um nível       | Objeto |
| Reação de fluido                          | `function`                                 | Objeto |
| Regra de zona                             | `enter`, `leave`                           | Objeto |
| Fogo de artifício                         | `detonate`                                 | Objeto |
| Ficheiro de patente de mob                | `runs`                                     | Plana  |
| Ficheiro de regra de dano                 | `runs`                                     | Plana  |
| Ficheiro de troca de spawn                | `runs`                                     | Plana  |
| Ficheiro de agendamento                   | `runs`                                     | Plana  |
| Escalão de variedade de comida            | `runs`                                     | Plana  |
| Entrada de fase de entidade               | `runs` e `leaveRuns`, um script para ambos | Plana  |
| Carta                                     | `runs`                                     | Plana  |
| Resposta de diálogo                       | `runs`                                     | Plana  |
| Regra de queda de bloco                   | `runs`                                     | Plana  |
| Entrada de queda de mob                   | `runs`                                     | Plana  |
| Expiração do portão, dentro de `onExpire` | `function`                                 | Plana  |
| Comando do pacote                         | `runs`                                     | Plana  |

Quando uma função e um script são indicados, a função corre primeiro e depois o script. Uma carta, uma resposta de diálogo e a expiração de um portão são a exceção: aí o script corre primeiro e, quando devolve `"cancel"`, a função não corre.

Um `when` de uma carta, de um portão, de uma zona, de uma regra de receita, do início ou de uma resposta de diálogo, de uma regra de queda de bloco, de uma entrada de queda de mob ou de um saque do jogador também aceita um membro `script`, ao lado das suas chaves JSON. O script devolve verdadeiro ou falso, e a condição só se cumpre quando devolve verdadeiro. Numa queda de mob, `when` avalia o mob, que o script vê como `entity`.

Um script que devolve `"cancel"` cancela o evento onde o seu disparo pode ser cancelado: uma regra de dano (sem dano), a expiração de um portão (o jogador fica pelo resto dessa estadia), uma carta, uma resposta de diálogo (recusada, e o nó volta a ser desenhado), um script de queda de bloco ou de mob (as quedas são limpas) e uma regra de receita (a criação é recusada).

Um script que falha conta como nenhuma alteração, por isso um script avariado nunca estraga a definição à sua volta. Cada falha regista um erro com a pilha de chamadas do script, até ao `errorLogLimit` definido na configuração do mod; depois disso, os erros do script deixam de ser registados até ao próximo reload. Um reload limpa `memory`, as funções agendadas e os scripts compilados, tudo ao mesmo tempo.

### Onde ficam os ficheiros de script

Todos os ficheiros de script ficam na pasta `scripts/` do pacote. As entradas de evento ficam em `scripts/events/`. Um ficheiro `.js` pode ficar em qualquer sítio dentro de `scripts/`, e é indicado pelo seu caminho no pacote, por isso `"scriptFile": "scripts/trophy_altar.js"` lê `<namespace>/scripts/trophy_altar.js`. Um item indica o seu script da mesma forma, com `script` ou `scriptFile` (ver [Itens](03-blocks-and-items-2.md#itens)), e o mesmo faz um comando do pacote (ver [Comandos do pacote](11-reference.md#comandos-do-pacote)).

Um script de item corre no servidor quando um jogador clica com o botão direito com o item. Recebe `rdpl`, `item` (a pilha na mão que clicou), `hand` (o texto `MAIN_HAND` ou `OFF_HAND`), `player`, `pos` (o bloco clicado, ou o bloco em que o jogador está dentro para um clique no ar) e `facing` (a face clicada, ou para onde o jogador olha num clique no ar, em texto como `north` ou `up`). Um resultado `"cancel"` só salta o `cooldown` do item. O clique com o botão direito acontece na mesma.

Um script de comando recebe `rdpl`, `sender` (ver [Comandos do pacote](11-reference.md#comandos-do-pacote) para os seus métodos) e uma variável por cada argumento.

As entradas de script do cliente ficam em `scripts/client/`, e os seus ficheiros `.js` ficam em `scripts/` como os outros, indicados por `scriptFile` da mesma forma. São lidos pelo cliente, não pelo servidor, e fazem parte dos [Eventos do cliente](#eventos-do-cliente). Um ficheiro de HUD pode também indicar um script para uma parte, ver [Scripts de HUD](#scripts-de-hud). F3+T recarrega-os: volta a ler os pacotes, limpa os scripts compilados, as contagens de falhas, o `memory()` do cliente e as funções agendadas, e lê os ficheiros outra vez.

### O objeto rdpl

Um script chega ao jogo através de `rdpl`. Os seus membros:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
if (rdpl.world.biome(pos.getX(), pos.getY(), pos.getZ()) == "minecraft:desert" && rdpl.season(0) == "summer") { rdpl.actionbar("The sand burns"); }
rdpl.actionbar("Carrying " + rdpl.weight(player) + " of " + rdpl.weightLimit(player));
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| Membro                                                           | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ---------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                                         | O jogador, ou `null` quando o evento não tem nenhum                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `level`                                                          | O mundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `runCommand(command)`                                            | Executa um comando como o jogador, ou no spawn do mundo quando não há jogador, com o nível de permissão que `scriptLevel` define na configuração (2 por predefinição). Devolve true em caso de sucesso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `give(item, count)`                                              | Dá ao jogador uma quantidade de um item                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `actionbar(text)`                                                | Mostra texto na barra de ação do jogador. Não faz nada quando não há jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `cooldown(item, time)`                                           | Põe o item em cooldown para o jogador, durante esse tempo: um número de ticks ou texto como `"500ms"` ou `"1.5s"` (ver `schedule`). Não faz nada quando não há jogador. Um item desconhecido, ou um tempo que não seja um número nem esse tipo de texto, lança um erro de script, com ou sem jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `card(id, "key=value", ...)`                                     | Mostra uma carta com os argumentos dados. Devolve false para um id de carta desconhecido ou quando não há jogador, e true nos outros casos. Um argumento que não seja `key=value` é ignorado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `schedule(time, function)`                                       | Executa a função depois desse tempo, e nunca antes de 1 tick. O tempo é um número de ticks, ou texto com um número e `ms` ou `s`, como `"500ms"` ou `"0.3s"`, que pode ter decimais. O texto conta 20 ticks por segundo e arredonda para cima, por isso `"3s"` são 60 ticks, `"500ms"` são 10, `"0.3s"` são 6 e `"1ms"` é 1. Qualquer outro texto, como `"junk"`, é um erro de script, `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`, e nada é agendado. No máximo 1000 funções podem esperar ao mesmo tempo, e as seguintes são descartadas. Um reload ou o descarregamento da Superfície limpa a fila. Uma função agendada por um evento com jogador é descartada se esse jogador estiver offline quando chegar a hora |
| `data()`, `data(player)`, `teamData(name)`                       | Um armazenamento guardado com `get`, `set`, `has` e `remove`. Guarda texto, números, verdadeiro ou falso, objetos, listas, pilhas de itens e compostos NBT, e fica no save do mundo. `get` devolve um objeto ou uma lista como cópia nova, por isso altera-a e volta a fazer `set` para guardar a alteração; uma pilha volta como pilha de itens. `set` lança um erro de script, indica a chave e mantém o valor antigo quando o valor tem uma função ou outro objeto Java, um objeto com a chave `rdpl_type`, um objeto que se contém a si próprio, mais de 16 níveis de aninhamento, ou mais de 64 KB ao gravar. Um número é guardado como número, nunca como byte. `data()` é o do mundo, `data(player)` o do jogador, `teamData(name)` o de uma equipa                                                                   |
| `stack(item, count)`, `stack(item, count, meta)`, `stack(saved)` | Cria uma pilha de itens a partir de um id como `minecraft:diamond` e de uma quantidade, com um valor de metadados como terceiro argumento, ou a partir de um composto que o `save()` de uma pilha devolveu. Um item desconhecido, uma quantidade abaixo de 1 ou um composto guardado vazio lançam um erro de script. A pilha tem todos os métodos de uma pilha de itens, e o seu próprio `save()` devolve o composto NBT, que `stack(saved)` converte de volta na mesma pilha                                                                                                                                                                                                                                                                                                                                                |
| `clearData(scope)`                                               | Esvazia um armazenamento guardado. O âmbito é `"world"`, `"player"` para o jogador a que o script se aplica, ou `"team:<name>"`. Qualquer outro âmbito lança um erro de script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `sync(name, value)`                                              | Define um valor sincronizado para o jogador, ou para o mundo quando o evento não tem jogador. O valor é texto, um número ou verdadeiro/falso. Devolve true quando fica definido e false quando as regras o recusam, o que o registo diz. Qualquer outro valor lança um erro de script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `syncTo(player, name, value)`                                    | O mesmo para outro jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `syncAll(name, value)`                                           | O mesmo para o mundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `unsync(name)`                                                   | Remove o valor do jogador, ou o do mundo quando o evento não tem jogador. Devolve true quando havia um                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `unsyncFor(player, name)`                                        | O mesmo que `unsync`, para outro jogador. Devolve true quando havia um valor para remover                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `unsyncAll(name)`                                                | O mesmo que `unsync`, para o mundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `syncedFor(player, name)`                                        | O mesmo que `synced`, para outro jogador: o valor próprio dele, depois o da sua equipa, depois o do mundo, depois a predefinição. Devolve `null` quando nenhum está definido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `synced(name)`                                                   | Devolve o valor como uma leitura o vê: o do próprio jogador, depois o da equipa dele, depois o do mundo, depois a predefinição. Quando o evento não tem jogador, o do mundo e depois a predefinição. Devolve `null` quando nenhum está definido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)`             | Verifica, adiciona ou remove uma fase: uma fase do GameStages ou uma tag no jogador, conforme o fornecedor de fases que o pacote escolheu (ver [Opções de pacotes](02-how-packs-work.md#opções-de-pacotes)). Sem jogador, `hasStage` devolve false e as outras duas não fazem nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `score(objective)`, `setScore(objective, value)`                 | Lê ou define a pontuação do jogador num objetivo do scoreboard. Sem jogador, `score` devolve 0 e `setScore` não faz nada. `setScore` lança um erro de script para um objetivo desconhecido, com ou sem jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `team()`                                                         | O nome da equipa do jogador, ou uma cadeia vazia quando o jogador não tem nenhuma ou não há jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `joinTeam(name)`                                                 | Coloca o jogador na equipa com esse nome do pacote, como faz a entrada própria da equipa, por isso disparam as cartas `team_joined` e `team_left` e os eventos `team_join` e `team_leave`. Devolve false para um nome que nenhum pacote define ou quando não há jogador, e true nos restantes casos                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `teamScore(objective)`                                           | A pontuação da equipa do jogador num objetivo de pontuação. Devolve 0 para um objetivo desconhecido, um jogador sem equipa ou sem jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `addScore(objective, points)`                                    | Credita pontos ao jogador num objetivo de pontuação do ficheiro `scores` de um pacote, como faz um abate ou uma carta, por isso `individuals`, `teamTotals`, `ends` e as dimensões da regra se aplicam, e uma ronda que atinge a pontuação termina. Não faz nada para um objetivo que nenhum pacote pontua, depois de a ronda terminar, ou sem jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `roundRunning()`                                                 | Verdadeiro enquanto decorre uma ronda que termina e bloqueia as suas equipas; falso entre rondas e quando nenhuma o faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `rank(entity)`                                                   | A chave da patente de mob que a entidade sorteou, como `mypack:elite`, ou uma cadeia vazia quando não tem nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `dialog(id)`                                                     | Abre para o jogador o diálogo com esse id, sem falante. Devolve false para um id de diálogo desconhecido ou quando não há jogador, e true nos restantes casos                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `run(kind, id, args)`                                            | Inicia para o jogador uma carta, um diálogo, um portão, um comando, uma ronda ou uma zona. `args` é um objeto de pares `key` e `value` que uma carta recebe; os outros tipos ignoram-no. Devolve false, e regista porquê, quando o pacote não guarda esse id ou quando falta um jogador necessário. Qualquer outro tipo regista `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`                                                                                                                                                                                                                                                                                                                                                                              |
| `loot(table)`                                                    | Sorteia a tabela de saque com esse id, como `minecraft:chests/simple_dungeon`, na posição do jogador (o spawn do mundo sem jogador), e devolve as pilhas como lista                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `def(kind, id)`                                                  | O JSON carregado de uma definição desse tipo, como `cards` ou `dialogs`, só de leitura. O objeto fica congelado, por isso altere uma cópia. Dá `undefined`, e regista porquê, para um tipo desconhecido, um ficheiro em falta ou inválido, ou quando nenhum script está a correr                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `emit(name, values)`                                             | Dispara o evento de script `pack:<name>` para as entradas de `scripts/events` que o indicam, com `values` como as suas ligações. Devolve true quando uma delas cancela, false nos outros casos                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `isDisabled(itemId)`                                             | Verdadeiro quando [Blocos e itens desativados](04-crafting-loot-and-trade.md#blocos-e-itens-desativados) desativa o item na dimensão em que o script corre. Recebe um id como `minecraft:wool` ou `minecraft:wool:5`; um id que nenhum item tem fica no registo e dá false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `hearts()`                                                       | Os corações do jogador segundo as regras de corações, como `10`; `0` sem jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `grantHearts(id)`                                                | Concede ao jogador a recompensa ou perda de corações com esse `id`, ignorando o seu `when`. Verdadeiro quando foi concedida; falso quando não há essa entrada, quando é uma entrada `while_met` ou quando o seu limite foi atingido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `gate(name)`                                                     | O portão com essa chave ou nome de ficheiro, ou um erro de script quando não existe nenhum. O seu `open()` é true quando o portão deixa entrar o jogador do evento; `grant(player)` abre-o para um jogador e `revoke(player)` volta a fechá-lo, como fazem `/rdplserver gate grant` e `revoke`. `grant` devolve false para um portão de equipa quando o jogador não tem equipa                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `hasAdvancement(id)`                                             | Verdadeiro quando o jogador tem o progresso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `weight(player)`                                                 | O peso transportado pelo jogador segundo a regra de pesos dos itens, tal como a barra de peso o conta. 0 quando não há pesos definidos, ou para um jogador que a regra não conta, como um em modo criativo, a menos que `creative` esteja definido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `weightLimit(player)`                                            | O limite de peso do jogador, com os bónus incluídos. 0 quando não há pesos definidos                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `world.scan(player, match)`                                      | Conta os itens correspondentes no inventário do jogador e nas caixas shulker que lá estão. `match` é um id de item, uma forma `#`, ou uma função que recebe cada pilha                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `world.scanAt(x, y, z, match)`                                   | O mesmo, para o bloco de contentor nessa posição. 0 num terreno reclamado onde o jogador não pode construir, enquanto `respectClaims` estiver ativo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `world.capability(x, y, z, type)`                                | Devolve o handler do bloco nessa posição para `type`, que é `"items"`, `"fluids"` ou `"energy"`. Pede primeiro ao bloco sem lado, depois com cada um dos seis lados. `"items"` aceita também qualquer bloco de inventário simples. Devolve `null` quando o bloco não está carregado, não tem esse handler, está num terreno reclamado onde o jogador não pode construir enquanto `respectClaims` estiver ativo, ou quando `type` é outra coisa                                                                                                                                                                                                                                                                                                                                                                               |
| `world.scanAt(who, match)`                                       | O mesmo, para o armazenamento de itens de uma entidade. `who` é a entidade ou o seu UUID em texto. Devolve 0 quando a entidade não está carregada ou não tem armazenamento                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `world.capability(who, type)`                                    | O mesmo que a forma com posição, para o armazenamento de uma entidade: `who` é a entidade ou o seu UUID em texto, e `type` é `"items"`, `"fluids"` ou `"energy"`. Devolve `null` quando a entidade não está carregada ou não tem armazenamento desse tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `world.biome(x, y, z)`                                           | O id do bioma nessa posição, como `minecraft:plains`. Devolve `null` quando a posição não está carregada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `world.caveRegion(x, y, z)`                                      | A chave da região de cavernas nessa posição, como `mypack:crystal`. Devolve `null` fora de qualquer região de cavernas ou quando a posição não está carregada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `world.nearest(kind, x, y, z)`                                   | A estrutura mais próxima desse tipo, como um objeto com `x`, `y` e `z`, ou `null`. `kind` é o nome de uma estrutura que o RDPL colocou, os mesmos nomes que `/rdpl goto` aceita. Só lê os locais que o RDPL já registou, por isso nunca procura no mundo; as estruturas vanilla encontram-se com `/locate`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `world.inStructure(x, y, z, id)`                                 | Verdadeiro quando a posição está dentro da estrutura, ou a menos de 32 blocos de uma colocada. `id` é um nome de estrutura vanilla ou um nome de estrutura colocada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `world.dimension()`                                              | Uma vista só de leitura dos traços da dimensão do mundo, com `beds`, `respawn`, `respawnDimension`, `spawning`, `nether`, `dayLength`, `environments` (os nomes dos ambientes ativos) e `season` (o nome da estação, ou `null`). Uma dimensão sem definição devolve os valores vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `playIntro()`                                                    | Reproduz a introdução do mundo para o jogador, com os ficheiros cujos `when` e `requires` se verificam para ele, mesmo um com `once` que ele já tenha visto. Devolve true quando começa. Devolve false sem jogador, quando o jogador já está a ler uma introdução, num cliente vanilla, ou quando nenhum ficheiro se aplica                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environment(dimension)`                                         | Os nomes dos ambientes ativos do id da dimensão, como `["default", "storm"]`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `season(dimension)`                                              | O nome da estação atual do id da dimensão, ou `null` quando não tem estações                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `world.placeStructure(template, x, y, z)`                        | Coloca um modelo de estrutura na posição. Devolve false quando não existe esse modelo, ou, com `respectClaims` ativo, quando alguma parte dele fica numa área reclamada onde o jogador não pode construir                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `world.summon(id, x, y, z, nbt)`                                 | Gera uma entidade na posição, com NBT opcional. NBT inválido lança um erro de script (`Bad entity NBT`), e a chamada devolve false quando a entidade não pode ser criada, ou, com `respectClaims` ativo, quando a posição está numa área reclamada onde o jogador não pode construir. Com NBT vazio, um mob recebe também a mesma configuração inicial de spawn que um spawn natural                                                                                                                                                                                                                                                                                                                                                                                                                                         |

#### O objeto rdpl do cliente

Um script do cliente recebe um `rdpl` mais pequeno. Os membros do servidor `data`, `runCommand`, `give`, `summon` e `sync`, e o resto da tabela acima, não existem ali, e chamar um deles é um erro de script que o indica.

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note.pling"); });
```

| Membro                              | O que faz                                                                                                                                                                               |
| ----------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`, `level`                   | O próprio jogador e mundo do cliente, só para leitura. `player` é `null` para `client_start` e `client_logout`                                                                          |
| `synced(name)`                      | O valor sincronizado que o servidor enviou a este cliente, ou `null` quando nenhum está definido                                                                                        |
| `memory()`                          | Um mapa mantido para todo o cliente, partilhado por todos os scripts do cliente. Um recarregamento e a saída de um mundo esvaziam-no                                                    |
| `keyDown(key)`                      | Verdadeiro enquanto essa tecla estiver premida, pelo nome que um ficheiro de atalhos usa, como `key.keyboard.left.shift`. Um nome desconhecido dá false                                 |
| `actionbar(text)`                   | Mostra texto na barra de ações                                                                                                                                                          |
| `toast(title, text)`                | Mostra um toast com esse título e texto                                                                                                                                                 |
| `sound(id)`                         | Toca o evento sonoro em volume máximo e tom normal. Um id não registado é registado e não toca nada                                                                                     |
| `send(name, values)`                | Envia uma mensagem ao servidor, ver [Mensagens de um cliente](#mensagens-de-um-cliente)                                                                                                 |
| `schedule(ticks, function)`         | Corre a função depois desse número de ticks do cliente, e nunca antes de 1. Aceita os mesmos tempos que o `schedule` do servidor. Um recarregamento e a saída de um mundo limpam a fila |
| `implement(interfaceName, methods)` | O mesmo que no servidor, para uma classe Java que espera um escutador. A chamada corre na thread do cliente, sob o limite de 5 ms                                                       |

`java(className)` existe também, como no servidor. As chamadas de desenho não estão em `rdpl`: um script de HUD recebe-as como `draw`, ver [Scripts de HUD](#scripts-de-hud).

### O que um script pode alcançar

Todos os scripts recebem `java(className)`: um script de evento, um script de item, um script de função de comando, uma função agendada, um script de registo e um script de `calls`. Devolve a classe com esse nome completo, como `net.minecraft.item.ItemFood`, para que o script possa chamar os seus métodos estáticos ou construir um objeto com `new`. Pode carregar qualquer classe do classpath do jogo, sem lista de permissões, e nenhuma classe é recusada, incluindo `java.lang.Runtime` e os objetos de reflexão. Se a classe ainda não estiver carregada, a chamada carrega-a e inicializa-a. Um nome que não é uma classe falha com `The class <name> was not found`. Uma classe que depende de outra que este lado não tem, como uma classe cujos métodos usam tipos só de cliente num servidor, falha com `The class <name> cannot be used on this side`, que nomeia a classe em falta, e o servidor continua a correr. `Packages` não existe em nenhum script.

`rdpl.implement(interfaceName, methods)` devolve um objeto Java que implementa a interface com esse nome completo, para que um script possa entregar um escutador a uma classe Java que o espera. `methods` é um objeto cujas propriedades de função são os métodos da interface, como `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`. Uma chamada para o objeto executa a função correspondente na thread do servidor, com o mesmo limite de tempo e de ticks que qualquer outra execução de script. Os argumentos chegam à função como valores de script, e o resultado dela é convertido para o tipo de devolução do método. Um método que o objeto não tem executa o método por omissão da interface, quando o tem, e caso contrário devolve o valor zero do seu tipo (0, false ou null) e regista uma linha. `equals`, `hashCode` e `toString` atuam sobre o próprio objeto. Uma chamada de qualquer thread que não seja a do servidor não executa o script, devolve o valor zero e regista uma linha. Uma função que lança um erro é registada como qualquer falha de script, e a chamada devolve o valor zero.

### Limites

- Uma execução para ao fim de 50 ms, e a linha de erro no log indica o script. O motor verifica o relógio a cada 10000 instruções, por isso uma execução pode ultrapassar um pouco o limite.
- Um `try`/`catch` não consegue manter uma execução viva para lá desse limite.
- Os erros são registados com o caminho do script no pacote. Nunca derrubam o jogo.
- `every` e os filtros são verificados antes de um script correr, por isso os eventos que não correspondem custam quase nada.
- Os scripts são compilados uma vez e ficam em cache até `/rdplserver reload`.
- Um script de cliente para ao fim de 5 ms por execução. Não há definição para isso, e aplica-se a mesma verificação do relógio a cada 10000 instruções, por isso pode ultrapassar um pouco o limite.
- Um script que falha ou demora demasiado três vezes seguidas fica desligado até ao próximo reload. Uma execução sem erros recomeça a contagem, e as falhas contam contra o script, por isso um script `tooltip` que falha em cada passagem do rato fica desligado após três passagens. No servidor, `disableOnError` indica que tipos fazem isto.
- Um script de cliente que fica desligado, ou que falha, só é registado em `logs/rdpl.log` na pasta de execução do cliente. Ninguém é avisado no chat.
- Uma mensagem enviada com `rdpl.send` tem no máximo 2048 bytes de JSON, sob um nome de no máximo 96 caracteres, e o servidor aceita uma por jogador a cada `every` ticks. Ver [Mensagens de um cliente](#mensagens-de-um-cliente).

### Configurações do script

*scripts*

Estas ficam na categoria `scripts` da configuração, e `scriptLevel` em `commands`. `commandLevels` não está na configuração: vai nos `settings` de um [modelo de mundo](06-the-world-1.md#modelos-de-mundo).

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

| Chave                   | Valor                               | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ----------------------- | ----------------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | lista de tipos de evento, ou `none` | vazio        | Os tipos que desligam um script até ao próximo reload quando ele falha ou corre demasiado tempo. Vazio mantém a predefinição: todos os tipos exceto `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` e `player_login`. `none` não desliga nenhum script. Uma lista substitui o conjunto predefinido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `errorLogLimit`         | número inteiro, `0` para sem limite | `0`          | Quantos erros o registo indica para um script. No limite, uma linha diz que o script registou esse número, e os erros seguintes não são registados até ao próximo reload                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `timeLimitMs`           | milissegundos, pelo menos 1         | `50`         | Quanto tempo pode demorar uma execução de um script antes de ser parada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `tickBudgetMs`          | milissegundos, `0` para sem limite  | `0`          | O máximo que todos os scripts juntos podem usar num tick do servidor. Uma execução de script que começasse depois disso espera pelo tick seguinte, e as funções agendadas que já devem correr esperam na fila por ele                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `maxScheduledPerScript` | número inteiro, `0` para sem limite | `0`          | Quantas funções agendadas um script pode ter à espera de uma vez. As que excederem são descartadas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `respectClaims`         | `true` ou `false`                   | `false`      | `true`: `placeStructure`, `summon`, a forma de posição de `capability` e de `scanAt` recusam um ponto dentro de uma reivindicação onde o jogador do script não pode construir. Sem jogador, qualquer reivindicação recusa. `false` ignora as reivindicações                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `commands.scriptLevel`  | `0` a `4`                           | `2`          | O nível de permissão com que `rdpl.runCommand` executa o seu comando. `2` deixa executar o que um bloco de comandos pode, `4` qualquer coisa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `commandLevels`         | lista de `name=level`               | vazio        | Definido nos `settings` de um modelo de mundo, como `["gate=3", "weight own=0", "talk open=2"]`. O nível de permissão de cada parte de `/rdplserver`, uma entrada `name=level` por parte, na escala que `goto` usa: `4` fecha uma parte a todos, `3` a um operador, `2` também a um bloco de comandos, `0` a qualquer pessoa. Uma parte não indicada mantém o seu próprio nível: `2` para `card`, `data`, `portway`, `environment`, `season`, `portal` e `talk open`, `0` para `intro`, `team`, `round`, `game`, `sneak`, `talk` e `weight own`, que é apenas `/rdplserver weight` a ler o teu próprio peso, a definição `commandLevel` das reivindicações para `claim`, `unclaim` e `claims`, e `3` para todas as outras. `goto` e `game` mantêm `gotoLevel` e `gameLevels`. O autocompletar oferece apenas as partes que um remetente pode executar |

## A camada de controlo

*controlo*

Tudo o que interrompe ou altera a geração está agrupado, e cada grupo tem uma chave na categoria `control` da config, com três valores:

| Valor     | O que significa                                                                    |
| --------- | ---------------------------------------------------------------------------------- |
| `default` | O pacote decide. As predefinições do próprio mod preenchem o que ele deixa de fora |
| `global`  | As definições do pacote são ignoradas e usam-se as predefinições do próprio mod    |
| `off`     | O grupo fica totalmente desativado e nenhum pacote o pode ativar                   |

Os grupos são `ores`, `biomes`, `generators`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands` e `server`.

As definições resolvem-se **bioma → modelo de mundo → predefinição**. A configuração decide apenas quem ganha; as definições em si vão no bloco `settings` de um modelo de mundo. As versões anteriores também as liam da configuração: um valor que lá fique é ignorado, por isso passa-o para um modelo de mundo:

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

Com o controlo de um grupo em `default`, estas prevalecem; em `global`, são ignoradas e usam-se as predefinições; e em `off`, o grupo inteiro não faz nada, diga o que disser qualquer pacote.

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](08-game-modes.md) · [Seguinte →](09-control-2.md)
