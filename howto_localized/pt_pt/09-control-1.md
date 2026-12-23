[Índice](../../HOWTO.md#português-portugal) · [← Anterior](08-game-modes.md) · [Seguinte →](09-control-2.md)

# Controlo

## Scripts

Um script só corre quando um JSON do pacote o indica. O JSON dá `scriptFile` (um ficheiro `.js` do pacote) ou `script` (JavaScript escrito em linha no JSON). Um ficheiro `.js` que nenhum JSON indica nunca corre.

Os scripts são JavaScript ES6, corridos pelo motor Rhino incluído no mod, em modo interpretado.

Esta secção começa com um percurso por um script a funcionar. A referência segue: os eventos, o objeto `rdpl`, os valores que um script recebe, que funcionalidades de JavaScript funcionam e para onde vão os erros.

### Ligar os scripts

Não há interruptor. Um pacote com um ficheiro `scripts/events/*.json` que tenha uma entrada válida corre os seus scripts assim que o pacote carrega, e `/rdplserver reload` volta a carregá-los. Nenhuma opção do ficheiro de configuração desliga os scripts de evento, os scripts de itens ou o `rdpl`, e o log nunca diz que um script foi saltado porque o scripting está desligado.

Os scripts de registo são a única exceção. Correm enquanto o jogo carrega, por isso a categoria `content` precisa de `load` ligado e `vanillaClients` desligado (são os dois predefinidos). Se um dos dois for alterado, os scripts de registo nunca correm, e o log não o diz. Com os predefinidos, uma entrada cujo registo nenhum mod fornece fica registada como `no mod provides the registry '<name>', ignoring it`.

Por isso, um script instalado que não faz nada nunca ficou desligado. Verifica o JSON do pacote e o log (ver [Para onde vão os erros](#para-onde-vão-os-erros)).

### O teu primeiro script

Este pacote mostra o que um baú continha quando um jogador o parte. A barra de ações mostra quantos lingotes de ouro havia lá dentro. O pacote é um zip em `rdploader/`, com esta estrutura:

```
ShrineScripts.zip
  pack.mcmeta
  data/shrine/scripts/events/break_chest.json
  data/shrine/scripts/chest_broken.js
```

`pack.mcmeta` é o habitual:

```json
{
  "pack": {
    "pack_format": 48,
    "description": "My first script"
  }
}
```

`data/shrine/scripts/events/break_chest.json` indica o evento, filtra-o para baús e aponta para o ficheiro do script:

```json
{
  "event": "block_break",
  "filter": { "block": "minecraft:chest" },
  "scriptFile": "scripts/chest_broken.js"
}
```

`data/shrine/scripts/chest_broken.js`:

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

1. Põe o zip em `rdploader/` e arranca um mundo, ou corre `/rdplserver reload` num mundo que já esteja a correr.
2. Coloca um baú, põe-lhe uns lingotes de ouro e parte-o.
3. A barra de ações mostra `Chest held 3 gold ingots, item handler: true`, com a tua contagem.

Se nada acontecer, abre `logs/rdpl.log` na pasta do jogo. Estas entradas são saltadas, e o log indica o ficheiro:

- um erro de escrita numa chave
- um evento desconhecido
- um `scriptFile` que não começa por `scripts/` nem termina em `.js`

Um script que lança um erro fica registado como `Script shrine:scripts/chest_broken.js failed: ...` com o número da linha.

### Mais exemplos

Todos estes estão no pacote RDPLExampleScripts, em `data/shrine/`, exceto os dois últimos.

Um `script` em linha guarda um script curto no JSON, sem ficheiro `.js`. Se o último valor do script for a string `'cancel'`, o evento é cancelado. Esta entrada cancela um golpe num carneiro quando o jogador segura um pau, e põe o pau em cooldown durante dois segundos:

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

Cada execução começa com variáveis novas, por isso um script que tenha de se lembrar de algo entre execuções guarda isso com `rdpl.data()`. `scripts/login.js`, corrido por uma entrada `player_login`, conta as visitas de um jogador:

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

Um pacote que só quer dar itens ao jogador ao entrar não precisa de entrada de evento. Um ficheiro em `starting_items/` dá os seus itens quando um jogador entra:

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| Chave              | Tipo     | Predefinição | Significado                                                                                                                                                                                                                                                                                                                                               |
| ------------------ | -------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `replaceInventory` | booleano | `false`      | `true`: o inventário do jogador é esvaziado antes de os itens serem dados                                                                                                                                                                                                                                                                                 |
| `items`            | lista    | nenhuma      | As pilhas a dar. Cada entrada tem um `item` (como `minecraft:bread`, com dados extra como noutros sítios), uma `count` de 1 ou mais, predefinida 1, e um `slot` opcional: um número de 0 a 40, ou `head`, `chest`, `legs`, `feet` ou `offhand`. Um slot ocupado recorre à entrega normal, e um valor inválido regista um erro e usa o primeiro slot livre |
| `once`             | booleano | `true`       | `true`: cada jogador recebe os itens no primeiro login depois de o ficheiro aparecer, e nunca mais. `false`: todos os logins dão os itens                                                                                                                                                                                                                 |

O valor de `once` fica guardada por jogador, sob o nome do pacote e do ficheiro, por isso um ficheiro acrescentado mais tarde dá os seus itens aos jogadores que já tinham entrado. O que não cabe no inventário cai aos pés do jogador. Uma entrada sem `item`, ou com um item desconhecido, é registada com o nome do ficheiro e a entrada, e ignorada.

`rdpl.schedule` corre uma função mais tarde. `scripts/altar_placed.js` corre quando um jogador coloca um bloco de ouro na Superfície. Usa os dados do mundo, os dados do jogador e os dados de uma equipa, gera um carneiro e mostra uma segunda mensagem na barra de ações cinco segundos depois:

```json
{
  "event": "block_place",
  "filter": { "dimension": "minecraft:overworld", "block": "minecraft:gold_block" },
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
  rdpl.world.placeStructure("minecraft:igloo/top", pos.getX() + 3, pos.getY(), pos.getZ());
  rdpl.runCommand("playsound minecraft:entity.player.levelup master @s");
  rdpl.card("shrine:altar", "count=" + altars);
  rdpl.schedule(100, function () { rdpl.actionbar("The altar glows"); });
}
```

Um script `loot_drop` muda as larguezas de um mob através de `drops`. Este tira a carne podre das larguezas de um zombie e acrescenta uma esmeralda:

```json
{
  "event": "loot_drop",
  "filter": { "entity": "minecraft:zombie" },
  "scriptFile": "scripts/zombie_drops.js"
}
```

```js
for (var i = drops.size() - 1; i >= 0; i--) {
  var id = String(drops.stack(i).getItem().builtInRegistryHolder().key().location());
  if (id === "minecraft:rotten_flesh") {
    drops.remove(i);
  }
}
drops.add("minecraft:emerald", 1);
```

O ciclo conta de trás para a frente, para que remover uma pilha não desloque as que ainda falta verificar.

Um script `loot_roll` atua sobre o resultado de qualquer tabela de saque, não só o de um mob. Este acrescenta uma esmeralda a cada sorteio da tabela de baús do pacote, `data/shrine/loot_table/chests/vault.json`, a partir do script `data/shrine/scripts/vault_roll.js`:

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "scriptFile": "scripts/vault_roll.js"
}
```

```js
drops.add("minecraft:emerald", 1);
```

Um script de registo acrescenta um item enquanto o jogo carrega. A sua entrada fica em `scripts/registries/`, não em `scripts/events/`:

```json
{
  "registry": "minecraft:item",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Item = java("net.minecraft.world.item.Item");
var Props = java("net.minecraft.world.item.Item$Properties");
var Food = java("net.minecraft.world.food.FoodProperties$Builder");
var food = new Food().nutrition(4).saturationModifier(0.3).build();
registry.register("shrine:script_food", new Item(new Props().food(food)));
```

O nome registado tem de estar no namespace do próprio pacote, aqui `shrine`. O item também precisa de um modelo, de uma textura e de uma entrada de idioma para ficar bem no jogo.

### Que JavaScript funciona

O motor é o Rhino, definido para o nível de linguagem ES6, a correr em modo interpretado. Estes funcionam:

- `var`, `let` e `const`, com `let` e `const` limitados ao seu bloco
- funções de seta, parâmetros predefinidos, e o espalhamento e o resto `...`
- template literals, como `` `Visit ${visits}` ``
- desestruturação de arrays e objetos, em declarações e em parâmetros
- `for...of`, geradores com `function*`, e `Symbol`
- `Map`, `Set`, `WeakMap` e `WeakSet`
- `JSON.parse` e `JSON.stringify`, e `Math`, incluindo o operador `**`
- `??`, `??=` e `?.`
- métodos de string como `includes`, `startsWith`, `repeat` e `at`, métodos de array como `includes`, `at` e `flatMap`, e `Object.assign` e `Object.fromEntries`

Estes não funcionam:

- `class`. É uma palavra reservada que o analisador rejeita, por isso um script que a use não compila. Usa uma função e um objeto.
- `async` e `await`, e `import` e `export`.
- `Packages` em qualquer script. Usa `java(className)` no lugar (ver [O que um script pode alcançar](#o-que-um-script-pode-alcançar)).
- Nomes de browser e de Node como `console`, `setTimeout` e `require`. Um script não os recebe. Usa `rdpl.schedule` para esperar, e o log para reportar.

Cada execução começa com um conjunto novo de variáveis: um `var` definido numa execução desaparece na seguinte. Guarda o que tem de durar em `rdpl.data()`.

Dois limites aplicam-se a todas as execuções (ver [Limites](#limites)):

- uma execução para ao fim de cerca de 50 ms
- uma pilha de chamadas com mais de 200 níveis falha

### Os valores que um script recebe

Cada evento entrega a um script os seus próprios valores (ver a tabela de tipos de evento). São os objetos do próprio jogo, por isso um script chama-lhes pelos nomes de métodos Mojang, como `pos.getX()` e `player.getScoreboardName()`. O jogo já corre com esses nomes, por isso não é preciso nenhum mapeamento. Um método público que as tabelas abaixo não listam também funciona pelo nome Mojang.

Duas coisas a saber:

- um script de evento não consegue chamar um método que recebe um tipo do jogo como argumento, como um `DamageSource`, porque um script não consegue construir um
- um nome, um nome de exibição ou um nome de item é um componente de texto; chama `getString()` nele para texto simples

```js
var below = pos.below();
var id = String(state.getBlock().builtInRegistryHolder().key().location());
if (id === "minecraft:gold_block" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos` (uma posição de bloco):

| Membro                                   | O que devolve                      |
| ---------------------------------------- | ---------------------------------- |
| `getX()`, `getY()`, `getZ()`             | As coordenadas, como números       |
| `above()`, `below()`                     | A posição um bloco acima ou abaixo |
| `north()`, `south()`, `east()`, `west()` | A posição um bloco para o lado     |
| `offset(x, y, z)`                        | A posição deslocada por esse valor |

`state` (um estado de bloco):

| Membro                                                | O que devolve                              |
| ----------------------------------------------------- | ------------------------------------------ |
| `getBlock()`                                          | O bloco                                    |
| `getBlock().builtInRegistryHolder().key().location()` | O id do bloco, como `minecraft:gold_block` |
| `isAir()`                                             | Verdadeiro para ar                         |

`entity` e `player` (um jogador é uma entidade com mais):

| Membro                                       | O que devolve                                                         |
| -------------------------------------------- | --------------------------------------------------------------------- |
| `getName()`                                  | O nome como componente de texto; chama `getString()` para o texto     |
| `getScoreboardName()`                        | O nome que as pontuações, tags e comandos usam, como texto            |
| `getId()`, `getUUID()`                       | O id numérico, e o UUID (chama `toString()` nele)                     |
| `blockPosition()`                            | A posição de bloco em que está                                        |
| `getX()`, `getY()`, `getZ()`                 | A sua posição exata, como números                                     |
| `isRemoved()`                                | Verdadeiro quando foi removida                                        |
| `isOnFire()`, `isCrouching()`, `isInWater()` | Verdadeiro enquanto a entidade estiver em chamas, agachada ou na água |
| `getHealth()`, `getMaxHealth()`              | A vida atual e a máxima de uma entidade viva (um mob ou um jogador)   |
| `setHealth(value)`                           | Define a vida de uma entidade viva                                    |
| `getMainHandItem()`                          | A pilha na mão principal                                              |
| `level()`                                    | O mundo em que está                                                   |
| `getDisplayName()`                           | O nome como aparece no chat, como componente de texto                 |
| `getFoodData().getFoodLevel()` (jogador)     | O valor de fome do jogador                                            |
| `isCreative()` (jogador)                     | Verdadeiro no modo criativo                                           |
| `giveExperienceLevels(n)` (jogador)          | Dá níveis                                                             |
| `getTags()`                                  | As tags da entidade, incluindo as que `addStage` define               |

Uma pilha de itens, como `player.getMainHandItem()` ou `drops.stack(0)`, tem estes membros:

- `getCount()` devolve quantos itens há na pilha
- `isEmpty()` devolve `true` para uma pilha vazia
- `getItem().builtInRegistryHolder().key().location()` devolve o id do item
- `getDisplayName()` devolve o nome do item como componente de texto

Valores simples:

| Nome         | Em eventos                          | O que é                                                                                                                                                                                                                                                                                   |
| ------------ | ----------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`, `loot_drop`          | A entidade que causou o dano, ou nada em quedas, fogo e casos parecidos. Verifica antes de usar                                                                                                                                                                                           |
| `damageType` | `entity_hurt`, `loot_drop`          | Texto, o id da mensagem do tipo de dano, como `player`, `mob`, `fall`, `lava` ou `drown`                                                                                                                                                                                                  |
| `amount`     | `entity_hurt`                       | O dano, como número                                                                                                                                                                                                                                                                       |
| `from`, `to` | `dimension_change`, `entity_travel` | Nomes de dimensão como texto, como `minecraft:overworld` ou `minecraft:the_nether`                                                                                                                                                                                                        |
| `tick`       | `server_tick`, `entity_tick`        | O tempo do mundo: o da Superfície para `server_tick`                                                                                                                                                                                                                                      |
| `event`      | `mod_event`                         | O objeto do evento da classe nomeada em `class`; os seus métodos públicos funcionam                                                                                                                                                                                                       |
| `drops`      | `loot_drop`, `loot_roll`            | A lista de itens largados, ver abaixo da tabela de tipos de evento                                                                                                                                                                                                                        |
| `table`      | `loot_roll`                         | O id da tabela de saque que foi lançada, como `minecraft:chests/simple_dungeon`                                                                                                                                                                                                           |
| `dimension`  | `entity_tick`                       | O id da dimensão em que a entidade está, como `minecraft:overworld`                                                                                                                                                                                                                       |
| `shooter`    | `projectile_hit`                    | A entidade que disparou o projétil, ou `null` quando não tem nenhuma                                                                                                                                                                                                                      |
| `target`     | `projectile_hit`                    | A entidade que o projétil atingiu, ou `null` quando atingiu um bloco                                                                                                                                                                                                                      |
| `hit`        | `projectile_hit`                    | `"entity"` ou `"block"`, o que o projétil atingiu                                                                                                                                                                                                                                         |
| `targetType` | `loot_roll`                         | Para que serve a tabela, tirado do início do seu caminho, ver abaixo                                                                                                                                                                                                                      |
| `hurt`       | `entity_hurt`                       | O objeto de dano. `hurt.getAmount()` é o dano e `hurt.setAmount(value)` substitui-o por um número igual ou maior que zero. Ambos são o dano antes da armadura, por isso a armadura e os encantamentos continuam a reduzir o que a entidade finalmente sofre; zero cancela o dano do golpe |
| `swept`      | `map_reset`                         | O número de entidades que o reset removeu                                                                                                                                                                                                                                                 |
| `board`      | `board_move`, `board_end`           | O nome do tabuleiro, tal como `game board start` o definiu                                                                                                                                                                                                                                |
| `game`       | `board_move`, `board_end`           | O nome do ficheiro do jogo, como `chess`                                                                                                                                                                                                                                                  |
| `side`       | `board_move`                        | O nome do lado que jogou                                                                                                                                                                                                                                                                  |
| `piece`      | `board_move`                        | O nome da peça que se moveu                                                                                                                                                                                                                                                               |
| `winner`     | `board_end`                         | O nome do lado vencedor, ou `draw`                                                                                                                                                                                                                                                        |
| `reason`     | `board_end`                         | Como o jogo terminou, como `checkmate`, `resign` ou `time`                                                                                                                                                                                                                                |
| `card`       | `card_show`                         | A chave da regra de carta                                                                                                                                                                                                                                                                 |
| `facing`     | `block_interact`, item scripts      | A face como texto: `down`, `up`, `north`, `south`, `west` ou `east`                                                                                                                                                                                                                       |

`rdpl.level` é o mundo do servidor. `rdpl.level.getBlockState(pos)` dá um estado de bloco, e `rdpl.level.getGameTime()` dá a hora de jogo.

### Para onde vão os erros

Cada mensagem de script vai para `logs/rdpl.log` na pasta do jogo. Um script que falha nunca derruba o jogo e nunca para os outros scripts. Nas linhas do log, um ficheiro de script tem o nome `<namespace>:<path>`, como `shrine:scripts/chest_broken.js`, e um script em linha tem o nome `<entry file id>#<number>`.

| Caso                                             | Linha                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| Ficheiro indicado em falta                       | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| Erro de compilação (um erro de escrita, `class`) | `Script <name> did not compile: <message>`, e o script é saltado até ao próximo reload                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| Erro de execução                                 | `Script <name> failed: <message>`, seguido da pilha do script com números de linha                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| Passado o limite de tempo                        | `Script <name> took longer than 50 ms, stopped`, com 50 ms a não ser que `timeLimitMs` indique outro valor, e 5 ms para um script do cliente                                                                                                                                                                                                                                                                                                                                                                                                     |
| Demasiadas funções agendadas                     | `Script scheduler: too many scheduled script functions, dropped`, uma vez; depois disso `rdpl.schedule` larga as funções seguintes sem linha, até um reload                                                                                                                                                                                                                                                                                                                                                                                      |
| Um script com funções agendadas em excesso       | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`, registado uma vez por script até a fila esvaziar. `N` é `maxScheduledPerScript`, e as seguintes são descartadas sem linha no log                                                                                                                                                                                                                                                                                                                                    |
| Acima do orçamento do tick                       | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`, registado uma vez por tick. `N` é `tickBudgetMs`. Uma execução de script que começaria depois disso é saltada até ao próximo tick, e as funções agendadas devidas esperam na fila                                                                                                                                                                                                                                                                                |
| Passado `errorLogLimit`                          | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`, uma vez por script, no primeiro erro depois de `N`. `N` é `errorLogLimit`                                                                                                                                                                                                                                                                                                                                                                          |
| Desligado                                        | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`, escrito quando um script falha ou excede o tempo três vezes seguidas. Uma execução sem erros recomeça a contagem. `<side>` é `server` ou `client`. No servidor, a definição `disableOnError` indica que tipos fazem isto: vazia significa todos os tipos exceto `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` e `player_login`. Um script de cliente faz sempre, e só é registado |
| Classe em falta                                  | `Script <name> failed: The class <name> was not found`, quando `java(className)` indica uma classe que não existe                                                                                                                                                                                                                                                                                                                                                                                                                                |
| Classe não utilizável deste lado                 | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`, quando a classe precisa de outra classe que um servidor dedicado não tem                                                                                                                                                                                                                                                                                                                                                              |
| Não é uma interface                              | `Script <name> failed: rdpl.implement: <interface> is not an interface`, quando `rdpl.implement` indica uma classe que não é uma interface                                                                                                                                                                                                                                                                                                                                                                                                       |
| Interface em falta                               | `Script <name> failed: rdpl.implement: the interface <interface> was not found`, quando `rdpl.implement` indica uma classe que não existe                                                                                                                                                                                                                                                                                                                                                                                                        |
| Método implementado sem função                   | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`, quando uma chamada chega a um método que a tabela não tem e a interface não tem valor por omissão para ele                                                                                                                                                                                                                                                                                                                |
| Método implementado fora da thread do servidor   | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`, e a chamada devolve o valor zero                                                                                                                                                                                                                                                                                                                                                                                               |
| Método implementado devolve o tipo errado        | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`, e a chamada devolve o valor zero                                                                                                                                                                                                                                                                                                                                                                                                  |
| Falha uma função agendada                        | `Script scheduled function took longer than 50 ms, stopped`, ou `Script scheduled function failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| Um script `when` falha ou atinge o tempo limite  | `Entry <id> is held back: its when script <name> failed` para regras de receita, ou `The when script <name> failed, so the entry it gates is held back` para cartas, zonas e eventos. A entrada é ignorada e o resto do pacote corre                                                                                                                                                                                                                                                                                                             |
| A entrada não carrega                            | `<file id>: <reason>, ignoring it`, com os motivos listados sob as tabelas de eventos e de registos                                                                                                                                                                                                                                                                                                                                                                                                                                              |

Um script que não compilou fica em falha até `/rdplserver reload`. Corrige o ficheiro e depois recarrega.

Usar `Packages` num script não é uma recusa. O nome não existe ali, por isso o log mostra `Script <name> failed:` com um erro de referência para o nome.

### Eventos de script

`data/<namespace>/scripts/events/*.json`

O nome dos ficheiros é à tua escolha. O RDPL lê todos os ficheiros da pasta, e as entradas somam-se. Cada ficheiro é uma entrada: o evento a escutar, um filtro opcional e o script a correr quando o evento dispara.

```json
{
  "event": "block_place",
  "filter": { "block": "#ftb:trophies" },
  "scriptFile": "scripts/trophy_altar.js"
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

| Chave         | Obrigatória                    | Valor                                                | Predefinição                               | O que faz                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------- | ------------------------------ | ---------------------------------------------------- | ------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`    | não                            | lista de textos                                      | nenhum                                     | IDs de mods, namespaces de pacotes ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                                                                                                                                                 |
| `event`       | sim                            | um tipo de evento                                    | nenhum                                     | O evento a escutar, da tabela abaixo                                                                                                                                                                                                                                                                                                                                                                          |
| `every`       | não                            | int, ticks                                           | `1`; `20` em `player_tick` e `server_tick` | Corre só nos ticks em que a hora do mundo é múltipla disto. Verificado antes de o script correr. Abaixo de 1, o log recebe uma linha de erro e a entrada é ignorada                                                                                                                                                                                                                                           |
| `filter`      | não                            | objeto                                               | todos                                      | Restringe o evento aos que correspondem. Verificado antes de o script correr, ver as chaves de filtro abaixo                                                                                                                                                                                                                                                                                                  |
| `script`      | não                            | texto                                                | nenhum                                     | JavaScript em linha a executar                                                                                                                                                                                                                                                                                                                                                                                |
| `scriptFile`  | não                            | caminho                                              | nenhum                                     | Um caminho em `scripts/` no mesmo namespace, que termina em `.js`                                                                                                                                                                                                                                                                                                                                             |
| `class`       | apenas `mod_event`             | texto                                                | nenhum                                     | O nome completo da classe de evento que uma entrada `mod_event` escuta. Ver abaixo                                                                                                                                                                                                                                                                                                                            |
| `bus`         | apenas `mod_event`             | texto                                                | `forge`                                    | O barramento de eventos em que a classe é disparada. Só `forge` é aceite nesta versão                                                                                                                                                                                                                                                                                                                         |
| `subclasses`  | apenas `mod_event`             | booleano                                             | `false`                                    | `true` também corre a entrada para cada classe de evento que estende `class`                                                                                                                                                                                                                                                                                                                                  |
| `hook`        | apenas `mod_event`             | objeto                                               | nenhum                                     | Escuta através de um método de outro mod em vez de um evento do NeoForge. Substitui `class`; ver Ganchos fora do barramento do loader abaixo                                                                                                                                                                                                                                                                  |
| `when`        | não                            | objeto                                               | nenhum                                     | As condições que todos os outros ficheiros têm, como o `when` de um diálogo: `advancement`, `dimension`, `scoreAtLeast` com `objective`, `team`, `data`, `gate` e os restantes. Verificado para o jogador do evento; um evento sem jogador nunca passa num `when`                                                                                                                                             |
| `runs`        | não                            | texto                                                | nenhum                                     | Iniciado para o jogador: `mypack:name` corre uma função, `card:<id>` mostra uma carta, `dialog:<id>` abre um diálogo, `command:<line>` corre um comando, incluindo um comando do pacote. `runsFor` e `runsAs` mudam para quem é iniciado. Sem jogador, uma função corre na posição do evento; uma carta ou um diálogo é recusado ao carregar, a não ser que `runsFor` seja `everyone`, `dimension` ou `claim` |
| `runsFor`     | não                            | `player`, `team`, `dimension`, `everyone` ou `claim` | `player`                                   | Para quem `runs` é iniciado. Precisa de um `runs` válido; um valor errado ou um `runs` em falta ignora a entrada. Um evento sem jogador precisa de `everyone`, `dimension` ou `claim` para mostrar uma carta ou um diálogo, nunca `team`. Um jogador sem equipa conta como uma equipa de um só                                                                                                                |
| `runsAs`      | não                            | `player` ou `entity`                                 | `player`                                   | Como `runs` é iniciado. Precisa de um `runs` válido; um valor errado ou um `runs` em falta ignora a entrada                                                                                                                                                                                                                                                                                                   |
| `cancel`      | não                            | booleano                                             | `false`                                    | Cancela o evento onde isso é possível. Listado abaixo, por evento; num evento que não se pode cancelar, a entrada é ignorada e o registo avisa                                                                                                                                                                                                                                                                |
| `deny`        | não                            | texto                                                | nenhum                                     | Mostrado ao jogador quando `when` falha, como uma linha na barra de mensagens, ou uma carta como `card:<id>`. Mostrado no máximo a cada dois segundos por entrada                                                                                                                                                                                                                                             |
| `denyCancels` | não                            | bool                                                 | `false`                                    | Um `when` falhado cancela o evento. Precisa de `when` e de um evento que possa ser cancelado                                                                                                                                                                                                                                                                                                                  |
| `saveHealth`  | não                            | número acima de `0`                                  | nenhum                                     | Em `entity_death` com `cancel` ou `denyCancels`, a vida que fica à entidade salva                                                                                                                                                                                                                                                                                                                             |
| `priority`    | `mod_event` apenas com `class` | `highest`, `high`, `normal`, `low` ou `lowest`       | `low`                                      | A prioridade com que o evento é ouvido                                                                                                                                                                                                                                                                                                                                                                        |

Uma entrada com `script` e `scriptFile` ao mesmo tempo é ignorada e fica no log como erro. Uma entrada precisa de pelo menos um de `runs`, `cancel` ou um script; caso contrário, é ignorada e fica no log. Quando `when` falha, `runs`, `cancel` e o script são todos ignorados, e uma entrada com `denyCancels` cancela o evento. Um script `when` que falha, excede o tempo limite ou não compila conta como falso, por isso a entrada é ignorada da mesma forma e o log identifica-a.

Uma entrada `detector_change`, em `assets/<namespace>/scripts/events/`:

```json
{
  "event": "detector_change",
  "filter": { "detector": "gate_sensor", "dimension": "overworld" },
  "runs": "function mypack:gate_toggled"
}
```

Chaves de filtro:

| Chave         | Valor                                                                 | Corresponde a                                                                                                                                   |
| ------------- | --------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`   | id de dimensão, ou uma lista deles                                    | A dimensão onde o evento acontece                                                                                                               |
| `block`       | id de bloco, ou uma forma `#`                                         | O bloco colocado ou partido                                                                                                                     |
| `detector`    | nome de detetor, ou uma lista deles                                   | O nome `detector` do bloco que mudou                                                                                                            |
| `entity`      | id de entidade                                                        | A entidade a que o evento diz respeito                                                                                                          |
| `item`        | id de item, ou uma forma `#`                                          | O item na mão principal do jogador, do atacante ou de quem coloca, ver abaixo                                                                   |
| `biomes`      | nome de bioma, ou uma lista deles                                     | O bioma na posição do evento, com o nome que tem numa regra de carta em `biomes`                                                                |
| `raid`        | id de ataque, ou uma lista deles                                      | O ataque a que o evento diz respeito, para `raid_start`, `raid_wave` e `raid_end`. Um nome sem namespace toma o namespace do ficheiro do pacote |
| `caveRegions` | chave de região de caverna, ou uma lista delas                        | A região de caverna na posição do evento. Uma chave sem namespace toma o namespace do ficheiro do pacote                                        |
| `rank`        | chave de patente, ou uma lista delas                                  | A patente que a entidade do evento tem, ver abaixo. Uma chave sem namespace toma o namespace do ficheiro do pacote                              |
| `gate`        | nome de portão, ou uma lista deles                                    | O portão a que o evento diz respeito, para os eventos `gate_`                                                                                   |
| `portal`      | nome de portal, ou uma lista deles                                    | O portal a que o evento diz respeito, para `portal_lit` e `portal_travel`                                                                       |
| `portway`     | nome de portway, ou uma lista deles                                   | O portway a que o evento diz respeito, para os eventos `portway_`                                                                               |
| `container`   | nome de contentor, ou uma lista deles                                 | O contentor do pacote a que o evento diz respeito, para `container_open` e `container_close`                                                    |
| `game`        | nome de ficheiro de jogo, ou uma lista deles                          | O jogo de tabuleiro a que o evento diz respeito, em `board_move` e `board_end`, com o nome que o ficheiro do jogo tem, como `chess`             |
| `command`     | nome de comando                                                       | O nome do comando, para `command_run`                                                                                                           |
| `advancement` | id de progresso                                                       | O id do progresso, para `advancement`                                                                                                           |
| `button`      | `left` ou `right`                                                     | O botão do rato, para `block_click`                                                                                                             |
| `keybind`     | id do atalho, como `mypack:board`                                     | O atalho carregado, para `key_press`. Ver Ficheiros de atalhos                                                                                  |
| `stage`       | nome de fase, ou uma lista                                            | A fase que mudou, para `stage_change`                                                                                                           |
| `change`      | `added` ou `removed`                                                  | Se a fase foi acrescentada ou removida, para `stage_change`                                                                                     |
| `food`        | `true`                                                                | O item é qualquer comida. Funciona onde `item` funciona                                                                                         |
| `kinds`       | `living`, `projectile`, `arrow` ou `nonliving`, ou uma lista destes   | O tipo de entidade, só para `entity_spawn`. Sem ele só `living` corresponde, e os mobs do pacote contam como vivos                              |
| `team`        | nome de equipa, ou uma lista destes                                   | A equipa do jogador ou da entidade a que o evento diz respeito                                                                                  |
| `claim`       | nome de jogador ou equipa, ou uma lista destes                        | O dono do claim na posição do evento                                                                                                            |
| `structure`   | nome de estrutura, ou uma lista destes                                | A estrutura na posição do evento                                                                                                                |
| `season`      | nome de estação, ou uma lista destes                                  | A estação atual                                                                                                                                 |
| `network`     | nome de rede, ou uma lista destas                                     | A rede, para `portway_refused` e `portway_arrive`                                                                                               |
| `table`       | id de tabela de loot, ou uma lista destas                             | A tabela de loot, para `loot_roll`                                                                                                              |
| `targetType`  | `chest`, `block`, `entity`, `fishing` ou `other`, ou uma lista destes | O tipo de tabela de loot, para `loot_roll`                                                                                                      |
| `zone`        | nome de zona, ou uma lista destas                                     | A zona, para `zone_denied`                                                                                                                      |
| `lock`        | nome de fecho, ou uma lista destes                                    | O fecho do item, para `item_lock_hit`                                                                                                           |
| `group`       | nome de grupo, ou uma lista destes                                    | O grupo de turnos, para `turn_start` e `turn_end`                                                                                               |
| `data`        | chave de dados, ou uma lista destas                                   | Os dados que mudaram, para `data_change`                                                                                                        |

Um evento sem bloco nunca corresponde a um filtro `block`. Uma entrada `entity_hurt`, `entity_spawn`, `entity_despawn` ou `player_login` com a chave `block` nunca corre.

O filtro `item` verifica estas mãos:

- `entity_hurt` e `loot_drop`: a mão principal do atacante, que pode ser um mob.
- `block_break`, `player_login`, `block_harvest` e `weight_tier`: a mão principal do jogador.
- `block_place`: a mão com que o jogador colocou o bloco. Quando quem coloca não é um jogador, a mão principal de quem coloca.
- `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss` e `trade`: a pilha a que o evento diz respeito, a usada, fabricada, apanhada, largada ou recebida na troca.

Todos os tipos de evento recebem `pos`, `entity`, `player` e `item` além dos valores abaixo, por isso um script nunca precisa de saber para que evento corre. `pos` é a posição do evento (a origem do mundo em `server_tick` e `map_reset`). `entity` é a entidade a que o evento diz respeito, ou `null`. `player` é essa entidade quando é um jogador, senão o jogador por trás do evento, como o atacante ou quem matou, ou `null`. `item` é a pilha que o filtro `item` verifica, que fica vazia quando não há nenhuma. Os valores abaixo são os que um evento acrescenta ou nomeia por si. Um `mod_event` recebe os mesmos quatro do seu evento.

Tipos de evento:

| Evento               | Quando dispara                                                                                                                                                                                                                                                                            | Valores que o script recebe                                                                                                                                 | `"cancel"` funciona                        |
| -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------ |
| `block_place`        | Um bloco é colocado                                                                                                                                                                                                                                                                       | `rdpl`, `pos`, `state`, `entity` (quem coloca)                                                                                                              | Sim                                        |
| `block_break`        | Um jogador parte um bloco                                                                                                                                                                                                                                                                 | `rdpl`, `pos`, `state`, `player`                                                                                                                            | Sim                                        |
| `entity_hurt`        | Qualquer entidade viva, jogadores incluídos, está prestes a sofrer dano; não uma que lhe seja invulnerável, já esteja morta ou seja resistente a dano de fogo                                                                                                                             | `rdpl`, `entity`, `attacker`, `damageType`, `amount`, `hurt`                                                                                                | Sim                                        |
| `entity_spawn`       | Um mob entra no mundo pela primeira vez (não jogadores)                                                                                                                                                                                                                                   | `rdpl`, `entity`                                                                                                                                            | Sim, e a entidade nunca aparece            |
| `entity_despawn`     | Um mob desaparece, ou a remoção temporizada de uma variante de entidade a termina                                                                                                                                                                                                         | `rdpl`, `entity`                                                                                                                                            | Não                                        |
| `entity_tick`        | A cada `every` ticks (20) para cada entidade carregada que não seja jogador. Filtros: `entity`, `dimension`, `biomes`, `caveRegions`                                                                                                                                                      | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                                                | Não                                        |
| `projectile_hit`     | Uma seta, bola de fogo ou item lançado atinge uma entidade ou um bloco. `entity` é o projétil, por isso o filtro `entity` indica-o, como `minecraft:arrow`. Filtros: `entity`, `dimension`, `biomes`                                                                                      | `rdpl`, `entity` (o projétil), `shooter`, `target`, `hit` (`"entity"` ou `"block"`), `pos`, `player` (quando um jogador o disparou)                         | Sim, e o impacto para                      |
| `player_login`       | Um jogador entra                                                                                                                                                                                                                                                                          | `rdpl`, `player`                                                                                                                                            | Não                                        |
| `player_tick`        | A cada `every` ticks, para cada jogador, depois do tick                                                                                                                                                                                                                                   | `rdpl`, `player`, `pos`                                                                                                                                     | Não                                        |
| `server_tick`        | A cada `every` ticks, uma vez, depois do tick                                                                                                                                                                                                                                             | `rdpl` (a Superfície), `tick` (a hora do mundo)                                                                                                             | Não                                        |
| `dimension_change`   | Um jogador chegou a outra dimensão                                                                                                                                                                                                                                                        | `rdpl`, `player`, `from`, `to` (nomes de dimensão, como `minecraft:the_nether`)                                                                             | Não                                        |
| `loot_roll`          | Uma tabela de saque é lançada e os seus itens largados estão prestes a surgir, para um baú, bloco, mob, pesca, presente, troca ou escavação. `"cancel"` limpa-os                                                                                                                          | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                                           | Sim, e limpa os itens largados             |
| `loot_drop`          | Um mob morreu e os itens que larga estão prestes a aparecer (`"cancel"` limpa-os)                                                                                                                                                                                                         | `rdpl`, `entity`, `attacker`, `damageType` (o id de mensagem do tipo de dano), `drops`                                                                      | Sim                                        |
| `entity_travel`      | Uma entidade está prestes a ir para outra dimensão                                                                                                                                                                                                                                        | `rdpl`, `entity`, `from`, `to` (nomes de dimensão, como `minecraft:the_nether`)                                                                             | Sim, e a entidade fica onde está           |
| `mod_event`          | O evento nomeado por `class` dispara no servidor                                                                                                                                                                                                                                          | `rdpl`, `event`, `player`                                                                                                                                   | Sim, quando esse evento pode ser cancelado |
| `pregen_done`        | Uma pré-geração terminou. Uma que foi parada não dispara o evento                                                                                                                                                                                                                         | `rdpl`                                                                                                                                                      | Não                                        |
| `map_reset`          | Um reset do mapa terminou                                                                                                                                                                                                                                                                 | `rdpl`, `swept`                                                                                                                                             | Não                                        |
| `firework_burst`     | Um foguete de um item com `firework` detona                                                                                                                                                                                                                                               | `rdpl`, `firework`, `pos`                                                                                                                                   | Não                                        |
| `bell_ring`          | Um bloco de sino de um pacote está prestes a tocar, por um clique, um projétil ou redstone (`"cancel"` impede o toque)                                                                                                                                                                    | `rdpl`, `pos`, `state`, `player` (nenhum quando ninguém o tocou)                                                                                            | Sim, e o sino fica em silêncio             |
| `portal_lit`         | Uma moldura de portal de dimensão é acesa, pelo seu isqueiro ou por um fluido                                                                                                                                                                                                             | `rdpl`, `pos` (o primeiro bloco do portal), `player` (nenhum para um fluido), `portal`                                                                      | Não                                        |
| `portal_travel`      | Um jogador atravessa um bloco de portal de dimensão                                                                                                                                                                                                                                       | `rdpl`, `pos`, `player`, `portal`                                                                                                                           | Não                                        |
| `gate_unlock`        | Um portão abre para um jogador, em simultâneo com `gate_open`                                                                                                                                                                                                                             | `rdpl`, `player`, `gate`                                                                                                                                    | Não                                        |
| `gate_refused`       | Um portão faz regressar um jogador                                                                                                                                                                                                                                                        | `rdpl`, `player`, `gate`                                                                                                                                    | Não                                        |
| `portway_activate`   | Um jogador ativa um portway ao clicar nele com o botão direito                                                                                                                                                                                                                            | `rdpl`, `pos`, `player`, `portway`, `network`                                                                                                               | Não                                        |
| `portway_travel`     | Uma viagem por portway passou todas as verificações e está prestes a acontecer                                                                                                                                                                                                            | `rdpl`, `player`, `from` (o portway de onde sai, vazio para um item), `to` (o destino), `portway` (o destino), `network`                                    | Sim, a viagem é recusada                   |
| `board_move`         | Foi jogada uma jogada num jogo de tabuleiro, por um jogador ou pelo computador                                                                                                                                                                                                            | `rdpl`, `pos`, `player` (o primeiro titular online do lado que jogou, vazio quando jogou o computador), `board`, `game`, `side`, `from`, `to`, `piece`      | Não                                        |
| `board_end`          | Um jogo de tabuleiro terminou, por resultado, desistência, acordo ou relógio. Terminar um tabuleiro com `game board end` não dispara o evento                                                                                                                                             | `rdpl`, `pos`, `board`, `game`, `winner` (o nome de um lado, ou `draw`), `reason`                                                                           | Não                                        |
| `container_open`     | Um jogador abre um bloco de contentor do pacote                                                                                                                                                                                                                                           | `rdpl`, `pos`, `player`, `container`                                                                                                                        | Não                                        |
| `gate_open`          | Um portão abre para um jogador                                                                                                                                                                                                                                                            | `rdpl`, `player`, `gate`                                                                                                                                    | Não                                        |
| `card_show`          | Uma regra de carta mostrou a sua carta a um jogador                                                                                                                                                                                                                                       | `rdpl`, `player`, `card`                                                                                                                                    | Não                                        |
| `hearts_change`      | Foi concedida a um jogador uma recompensa ou perda de corações                                                                                                                                                                                                                            | `rdpl`, `player`, `reward` (o `id` da entrada), `loss`                                                                                                      | Não                                        |
| `player_downed`      | Um jogador cai em vez de morrer, ver [Ficar caído](08-game-modes.md#ficar-caído)                                                                                                                                                                                                          | `rdpl`, `player`, `by` (a entidade que desferiu o golpe, ou vazio)                                                                                          | Não                                        |
| `player_revived`     | Um jogador caído é reanimado por um colega de equipa                                                                                                                                                                                                                                      | `rdpl`, `player`, `by` (quem reanimou)                                                                                                                      | Não                                        |
| `exposure_level`     | O nível de exposição de um jogador a um perigo muda, para cima ou para baixo                                                                                                                                                                                                              | `rdpl`, `player`, `hazard`, `from`, `to`                                                                                                                    | Não                                        |
| `order_done`         | Uma ordem de trabalho foi cumprida, uma vez por cada jogador que recompensa                                                                                                                                                                                                               | `rdpl`, `player`, `sign` (a palavra `sign` da ordem)                                                                                                        | Não                                        |
| `round_start`        | Uma ronda abre, depois de as equipas serem colocadas                                                                                                                                                                                                                                      | `rdpl`                                                                                                                                                      | Não                                        |
| `round_end`          | Uma ronda termina, por tempo, pontuação, vencedor ou reset                                                                                                                                                                                                                                | `rdpl`, `objective` (o objetivo terminado), `winner` (o nome apresentado da equipa ou do jogador vencedor, vazio quando não há)                             | Não                                        |
| `team_join`          | Um jogador entra numa equipa, por um comando, uma carta, uma escolha ou um sorteio                                                                                                                                                                                                        | `rdpl`, `player`, `team` (o nome da equipa), `teamName` (o nome apresentado)                                                                                | Não                                        |
| `team_leave`         | Um jogador sai de uma equipa, incluindo ao passar para outra                                                                                                                                                                                                                              | `rdpl`, `player`, `team` (o nome da equipa), `teamName` (o nome apresentado)                                                                                | Não                                        |
| `intro_done`         | Um jogador terminou a introdução do mundo                                                                                                                                                                                                                                                 | `rdpl`, `player`                                                                                                                                            | Não                                        |
| `player_logout`      | Um jogador sai                                                                                                                                                                                                                                                                            | `rdpl`, `player`                                                                                                                                            | Não                                        |
| `player_respawn`     | Um jogador renasceu                                                                                                                                                                                                                                                                       | `rdpl`, `player`                                                                                                                                            | Não                                        |
| `player_death`       | Um jogador está a morrer                                                                                                                                                                                                                                                                  | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                  | Não                                        |
| `entity_death`       | Uma entidade viva que não seja jogador está a morrer                                                                                                                                                                                                                                      | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                  | Não                                        |
| `entity_phase`       | Uma variante de entidade passa para outra fase de vida ou volta à base, ver Fases. Não dispara para um jogador                                                                                                                                                                            | `rdpl`, `entity`, `from`, `to` (números de fase, `0` para a base)                                                                                           | Não                                        |
| `block_interact`     | Um jogador clica com o botão direito num bloco                                                                                                                                                                                                                                            | `rdpl`, `pos`, `state`, `player`, `facing`, `hand`                                                                                                          | Sim                                        |
| `item_use`           | Um jogador clica com o botão direito com um item, no ar ou num bloco. Um clique num bloco pode disparar para o bloco e outra vez para o item                                                                                                                                              | `rdpl`, `pos` (`null` para um clique no ar), `player`, `item`, `hand`, e `state` quando foi clicado um bloco                                                | Sim                                        |
| `block_click`        | Um jogador clica com o botão esquerdo ou direito num bloco (`"cancel"` impede-o)                                                                                                                                                                                                          | `rdpl`, `pos`, `state`, `player`, `hand`, `button`                                                                                                          | Sim                                        |
| `entity_interact`    | Um jogador clica com o botão direito numa entidade (`"cancel"` impede-o)                                                                                                                                                                                                                  | `rdpl`, `entity`, `player`, `hand`                                                                                                                          | Sim                                        |
| `chat`               | Um jogador envia uma mensagem de chat. Um script que devolve o texto `"cancel"` cancela a mensagem; qualquer outro texto que devolva substitui a mensagem                                                                                                                                 | `rdpl`, `player`, `message`                                                                                                                                 | Sim                                        |
| `command_run`        | Um comando está prestes a correr (`"cancel"` impede-o)                                                                                                                                                                                                                                    | `rdpl`, `command`, `args`, `sender`, `player` (quando um jogador o enviou)                                                                                  | Sim                                        |
| `explosion`          | Uma explosão está prestes a partir blocos. `"cancel"` mantém os blocos; as entidades continuam a sofrer dano                                                                                                                                                                              | `rdpl`, `pos`, `blocks`, `entity`                                                                                                                           | Sim                                        |
| `advancement`        | Um jogador ganha um progresso                                                                                                                                                                                                                                                             | `rdpl`, `player`, `id`                                                                                                                                      | Não                                        |
| `container_close`    | Um jogador fecha um bloco de contentor do pacote                                                                                                                                                                                                                                          | `rdpl`, `pos`, `player`, `container`                                                                                                                        | Não                                        |
| `inventory_change`   | Uma ranhura do inventário de um jogador muda. Enquanto uma janela, como um baú, está aberta, a mudança é registada quando ela fecha                                                                                                                                                       | `rdpl`, `player`, `slot`, `item`                                                                                                                            | Não                                        |
| `server_started`     | O servidor arrancou                                                                                                                                                                                                                                                                       | `rdpl` (a Superfície)                                                                                                                                       | Não                                        |
| `server_stopping`    | O servidor está prestes a parar                                                                                                                                                                                                                                                           | `rdpl` (a Superfície)                                                                                                                                       | Não                                        |
| `level_tick`         | A cada `every` ticks (20), em cada dimensão                                                                                                                                                                                                                                               | `rdpl`, `tick`, `dimension`                                                                                                                                 | Não                                        |
| `block_random_tick`  | Um bloco recebe um tick aleatório                                                                                                                                                                                                                                                         | `rdpl`, `pos`, `state`                                                                                                                                      | Não                                        |
| `detector_change`    | Um bloco com a chave `detector` vê a sua energia de redstone ligar ou desligar. Filtros: `detector`, `dimension`, `block`, `biomes`, `caveRegions`                                                                                                                                        | `rdpl`, `pos`, `state`, `detector`, `powered`                                                                                                               | Não                                        |
| `block_fall_start`   | Um bloco começa a cair                                                                                                                                                                                                                                                                    | `rdpl`, `pos`, `state`, `entity`                                                                                                                            | Não                                        |
| `block_fall_end`     | Um bloco que cai aterra e é colocado no sítio onde aterra. Não dispara quando o bloco parte em vez disso                                                                                                                                                                                  | `rdpl`, `pos`, `state`, `entity`                                                                                                                            | Não                                        |
| `block_pick`         | Um jogador criativo escolhe um bloco com o botão do meio                                                                                                                                                                                                                                  | `rdpl`, `pos`, `state`, `item`, `player`                                                                                                                    | Não                                        |
| `item_consume`       | Um jogador acaba de usar um item, como comer ou beber                                                                                                                                                                                                                                     | `rdpl`, `player`, `item`, `phase` (`"start"` ou `"finish"`)                                                                                                 | Sim, em `start`                            |
| `item_craft`         | Um jogador tira de uma grelha de fabrico ou de uma fornalha um item fabricado ou fundido                                                                                                                                                                                                  | `rdpl`, `player`, `item`, `source` (`"craft"` ou `"smelt"`)                                                                                                 | Não                                        |
| `item_pickup`        | Um jogador apanha um item largado                                                                                                                                                                                                                                                         | `rdpl`, `player`, `item`, `phase` (`"before"` ou `"after"`)                                                                                                 | Sim, em `before`                           |
| `item_toss`          | Um jogador larga um item                                                                                                                                                                                                                                                                  | `rdpl`, `player`, `item`                                                                                                                                    | Sim                                        |
| `block_harvest`      | Um jogador colhe uma planta madura com o botão direito, ver Colheita com o botão direito                                                                                                                                                                                                  | `rdpl`, `pos`, `state` (a planta antes de ser colhida), `player`, `fortune`, `replant`                                                                      | Não                                        |
| `trade`              | Um jogador completa uma troca com um aldeão                                                                                                                                                                                                                                               | `rdpl`, `entity` (o aldeão), `player`, `item` (o que o jogador recebeu), `bought`, `boughtSecond`, `sold` (pilhas de itens da troca)                        | Não                                        |
| `weight_tier`        | O peso transportado por um jogador passa para outro escalão da regra de pesos dos itens, ou sai de todos os escalões                                                                                                                                                                      | `rdpl`, `player`, `from`, `to` (números de escalão contados a partir de `0`, `-1` para nenhum escalão)                                                      | Não                                        |
| `structure_place`    | Uma estrutura de um pacote é escrita no mundo: um mapa de estrutura, uma masmorra ou um lote de aldeia. Dispara uma vez para cada estrutura, no chunk que contém a sua origem, e corre enquanto o mundo é gerado                                                                          | `rdpl`, `pos` (a origem da estrutura), `id` (a chave da estrutura), `dimension`                                                                             | Não                                        |
| `structure_respawn`  | Uma estrutura que renasce foi reposta (correu a sua regra `respawn`)                                                                                                                                                                                                                      | `rdpl`, `pos` (a origem da estrutura), `id` (a chave da estrutura), `dimension`                                                                             | Não                                        |
| `raid_start`         | Um ataque começa, sem nenhum jogador                                                                                                                                                                                                                                                      | `rdpl`, `raid` (o id do ataque), `waves` (quantas ondas tem)                                                                                                | Não                                        |
| `raid_wave`          | Uma onda de um ataque chega, sem nenhum jogador                                                                                                                                                                                                                                           | `rdpl`, `raid`, `wave` (a onda que chegou), `waves`                                                                                                         | Não                                        |
| `raid_end`           | Um ataque acaba, ganho ou perdido, sem nenhum jogador                                                                                                                                                                                                                                     | `rdpl`, `raid`, `wave`, `waves`, `won` (`true` para uma vitória)                                                                                            | Não                                        |
| `dialog_pick`        | Um jogador escolhe uma resposta, depois de `sets`, `runs`, `card` e `loot`, antes de o diálogo passar ao seu próximo nó                                                                                                                                                                   | `rdpl`, `dialog`, `node`, `reply` (o número escolhido), `text` (o texto da resposta)                                                                        | Não                                        |
| `dialog_end`         | Um diálogo acaba, depois de correr a sua função `closes`                                                                                                                                                                                                                                  | `rdpl`, `dialog`, `node`                                                                                                                                    | Não                                        |
| `environment_change` | Um ambiente liga-se ou desliga-se numa dimensão, por um comando ou por uma estação. Carregar um mundo guardado nunca o dispara                                                                                                                                                            | `rdpl`, `dimension`, `environment` (o primeiro ambiente que se ligou, ou vazio), `entered` e `left` (listas de nomes), `pos` (o ponto de spawn da dimensão) | Não                                        |
| `dice_roll`          | Um lançamento de `/rdplserver game` ou de um item que `rolls` é anunciado, depois das suas regras de cartas                                                                                                                                                                               | `rdpl`, `pos`, `player` (nenhum para a consola ou um bloco de comandos), `what`, `total`                                                                    | Não                                        |
| `key_press`          | Um jogador carrega num atalho de um pacote, depois de o `runs` do atalho ter começado. O `cooldown` do atalho aplica-se primeiro, por isso um carregamento dentro dele não dispara nada. Ver Ficheiros de atalhos                                                                         | `rdpl`, `player`, `keybind` (o id do atalho)                                                                                                                | Não                                        |
| `stage_change`       | Uma fase é acrescentada a um jogador ou retirada, por um comando, um script ou outro mod, nas fases de etiqueta de um pacote. Dispara uma vez por cada mudança real: acrescentar uma fase que o jogador já tem não dispara nada                                                           | `rdpl`, `player`, `stage` (o nome da fase), `change` (`"added"` ou `"removed"`), `added` (`true` para uma fase acrescentada)                                | Não                                        |
| `air_click`          | Um jogador clica com o botão esquerdo no vazio: o braço balança sem bloco nem entidade atingida. Dispara só para a mão principal, nunca quando no mesmo tick atingiu uma entidade ou um bloco, nunca quando o servidor encontra um bloco ao alcance do jogador, e nunca para um espetador | `rdpl`, `player`, `hand`, `button` (`"left"`)                                                                                                               | Não                                        |
| `claim_enter`        | Um jogador entra num claim                                                                                                                                                                                                                                                                | `rdpl`, `player`, `claim`                                                                                                                                   | Não                                        |
| `claim_leave`        | Um jogador sai de um claim                                                                                                                                                                                                                                                                | `rdpl`, `player`, `claim`                                                                                                                                   | Não                                        |
| `claim_denied`       | Um claim impede um jogador                                                                                                                                                                                                                                                                | `rdpl`, `player`, `claim`                                                                                                                                   | Não                                        |
| `zone_denied`        | Uma regra de zona impede um jogador. Filtros: `zone`                                                                                                                                                                                                                                      | `rdpl`, `player`, `zone`                                                                                                                                    | Não                                        |
| `item_lock_hit`      | Um bloqueio de item impede um jogador. Filtros: `lock`                                                                                                                                                                                                                                    | `rdpl`, `player`, `lock`, `item` (a pilha bloqueada)                                                                                                        | Não                                        |
| `carry_pickup`       | Um jogador pega num bloco para o transportar                                                                                                                                                                                                                                              | `rdpl`, `player`, `item` (o bloco)                                                                                                                          | Não                                        |
| `carry_putdown`      | Um jogador pousa um bloco que transportava                                                                                                                                                                                                                                                | `rdpl`, `player`, `item` (o bloco)                                                                                                                          | Não                                        |
| `soulbound_keep`     | Um jogador mantém um item vinculado à alma                                                                                                                                                                                                                                                | `rdpl`, `player`, `slot`, `item`                                                                                                                            | Não                                        |
| `sleep_start`        | Um jogador vai dormir                                                                                                                                                                                                                                                                     | `rdpl`, `player`                                                                                                                                            | Não                                        |
| `sleep_end`          | Um jogador acorda                                                                                                                                                                                                                                                                         | `rdpl`, `player`                                                                                                                                            | Não                                        |
| `first_join`         | Um jogador entra pela primeira vez                                                                                                                                                                                                                                                        | `rdpl`, `player`                                                                                                                                            | Não                                        |
| `data_change`        | Um valor de dados muda. Filtros: `data`                                                                                                                                                                                                                                                   | `rdpl`, `player`, `data`                                                                                                                                    | Não                                        |
| `gate_spent`         | Uma passagem é gasta. Filtros: `gate`                                                                                                                                                                                                                                                     | `rdpl`, `player`, `gate`                                                                                                                                    | Não                                        |
| `biome_enter`        | Um jogador entra num bioma                                                                                                                                                                                                                                                                | `rdpl`, `player`, `biome`                                                                                                                                   | Não                                        |
| `structure_enter`    | Um jogador entra numa estrutura                                                                                                                                                                                                                                                           | `rdpl`, `player`, `structure`                                                                                                                               | Não                                        |
| `cave_region_enter`  | Um jogador entra numa região de caverna                                                                                                                                                                                                                                                   | `rdpl`, `player`, `region`                                                                                                                                  | Não                                        |
| `portway_refused`    | Uma viagem portway é recusada. Filtros: `portway`, `network`                                                                                                                                                                                                                              | `rdpl`, `player`, `portway`, `network`, `reason`                                                                                                            | Não                                        |
| `portway_arrive`     | Um jogador chega por um portway. Filtros: `portway`, `network`                                                                                                                                                                                                                            | `rdpl`, `player`, `portway`, `network`, `reason`                                                                                                            | Não                                        |
| `turn_start`         | Um turno começa, sem jogador. Filtros: `group`                                                                                                                                                                                                                                            | `rdpl`, `group`                                                                                                                                             | Não                                        |
| `turn_end`           | Um turno termina, sem jogador. Filtros: `group`                                                                                                                                                                                                                                           | `rdpl`, `group`                                                                                                                                             | Não                                        |
| `season_change`      | A estação muda, sem jogador                                                                                                                                                                                                                                                               | `rdpl`, `season`, `from`, `to`                                                                                                                              | Não                                        |
| `craft_denied`       | Um jogador é impedido de fabricar                                                                                                                                                                                                                                                         | `rdpl`, `player`, `rule`, `output`                                                                                                                          | Não                                        |

Um script cancela o evento quando o seu valor final é o texto `"cancel"`, em todos os eventos em que a tabela indica que `"cancel"` funciona. `item_consume` e `item_pickup` são a exceção: cada um dispara duas vezes, distinguidas por `phase`. Uma entrada com `cancel` ou `denyCancels` corre em `start` ou `before`, e todas as outras entradas em `finish` ou `after`, por isso um script que apenas devolva `"cancel"` não cancela estes dois. Um evento que uma regra de zona ou outro mod já cancelou nunca chega a um script. `entity_despawn` não dispara para mortes, descarregamentos de chunks nem `/kill`, nem quando o Peaceful remove um mob.

Todo o evento que tem chaves de filtro lê `dimension`, `biomes`, `caveRegions`, `structure`, `season` e `claim`, e também `team` e `rank` quando pode estar envolvido um jogador ou uma entidade. Há duas exceções:

- `level_tick`, `environment_change` e `season_change` lêem apenas `dimension` e `season`.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` e os eventos `pack:` não lêem nenhum.

Os tipos novos leem só algumas chaves de filtro:

- `player_tick`, `dimension_change`, `chat` e `inventory_change` leem `dimension`, `item`, `biomes` e `caveRegions`.
- `loot_drop`, `entity_travel`, `map_reset`, `pregen_done`, `card_show`, `order_done`, `dialog_pick`, `dialog_end`, `hearts_change`, `player_downed`, `player_revived`, `exposure_level`, `player_logout`, `player_respawn`, `player_death`, `entity_death`, `entity_phase`, `entity_interact`, `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss`, `trade`, `weight_tier`, `team_join`, `team_leave`, `intro_done`, `dice_roll`, `claim_enter`, `claim_leave`, `claim_denied`, `carry_pickup`, `carry_putdown`, `soulbound_keep`, `sleep_start`, `sleep_end`, `biome_enter`, `structure_enter`, `cave_region_enter`, `first_join` e `craft_denied` leem `dimension`, `entity`, `item`, `rank`, `biomes` e `caveRegions`.
- `gate_spent` lê `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions` e `gate`. `zone_denied` lê o mesmo com `zone`, `item_lock_hit` com `lock`, `data_change` com `data`, e `portway_refused` e `portway_arrive` com `portway` e `network`.
- `turn_start` e `turn_end` leem `dimension` e `group`; `season_change` lê `dimension` e `season`.
- `loot_roll` lê `dimension`, `entity`, `table` e `targetType`.
- `block_interact`, `block_harvest`, `block_place`, `block_break`, `entity_hurt`, `entity_spawn` e `entity_despawn` leem todas as chaves.
- `block_click` lê `dimension`, `block`, `item`, `biomes`, `caveRegions` e `button`.
- `block_random_tick`, `block_fall_start` e `block_fall_end` leem `dimension`, `block`, `biomes` e `caveRegions`; `block_pick` lê `dimension`, `block`, `item` e `biomes`.
- `bell_ring` lê `dimension` e `block`.
- `entity_tick` e `explosion` leem `dimension`, `entity`, `biomes` e `caveRegions`; `projectile_hit` lê `dimension`, `entity` e `biomes`, em que `entity` indica o projétil.
- `structure_place`, `structure_respawn` e `firework_burst` leem `dimension`, `biomes` e `caveRegions`; `environment_change` e `level_tick` leem `dimension`.
- `raid_start`, `raid_wave` e `raid_end` leem `dimension` e `raid`.
- `gate_open`, `gate_unlock` e `gate_refused` leem `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions` e `gate`. `portal_lit` e `portal_travel` leem o mesmo com `portal`, `portway_activate` e `portway_travel` com `portway`, e `container_open` com `container`. `container_close` lê só `container`.
- `board_move` e `board_end` leem `dimension` e `game`; `command_run` lê `dimension` e `command`; `advancement` lê `dimension` e `advancement`.
- `mod_event` lê `dimension` e `rank`.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` e os eventos de script que um pacote nomeia por si não leem chaves de filtro.
- `key_press` lê `dimension` e `keybind`.
- `stage_change` lê `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions`, `stage` e `change`.
- `air_click` lê `dimension`, `item`, `biomes` e `caveRegions`.

`rank` aceita a chave de uma definição de patente, ou uma lista de chaves, e corresponde quando a entidade a que o evento diz respeito tem uma dessas patentes. Uma chave sem namespace toma o namespace do ficheiro do pacote em que está o filtro. Os eventos cuja entidade não tem patente nunca correspondem a um filtro com `rank`. `rdpl.rank(entity)` dá a um script a mesma chave como texto, ou um texto vazio para uma entidade sem patente.

Se uma entrada usar uma chave de filtro que o seu evento não lê, a entrada é saltada, e o log diz `the <event> event does not read the filter key '<key>', skipping the entry`.

O filtro `entity` aceita ids de entidade, os tipos `#monster`, `#creature`, `#ambient`, `#water_creature` e `#skeleton` (todas as variantes de esqueleto), e uma tag de tipo de entidade com namespace, como `#minecraft:skeletons`. Em `loot_drop`, `entity` é o mob que morreu e `item` é o que o seu assassino tem na mão. Em `entity_travel`, `entity` é quem viaja.

Outros detalhes destes tipos:

- `player_tick` e `server_tick` correm a cada 20 ticks, a menos que `every` diga outra coisa.
- Um `projectile_hit` cancelado deixa o projétil a voar: não é removido, não causa dano e não se prende. A entrada corre uma vez por cada entidade ou bloco que o projétil atravessa, e os ticks seguintes dentro do mesmo alvo são cancelados sem a correr outra vez. Uma parede grossa corre-a uma vez por cada bloco que o projétil atravessa.
- `server_tick` corre uma vez para o servidor, e não uma vez por jogador, pelo relógio do Overworld, e não tem jogador.
- `detector_change` dispara no fim do tick do mundo, depois de o estado `powered` do bloco mudar. `state` é o estado do detetor depois da viragem e `powered` é o novo valor. Não tem jogador e não pode ser cancelado, por isso uma carta ou um diálogo em `runs` precisa de um `runsFor` de `everyone`, `dimension` ou `claim`. Um detetor colocado ao lado de energia não dispara pela energia que já tinha.

Se um script de um tipo novo (`player_tick`, `server_tick`, `dimension_change`, `loot_drop`, `entity_travel`, `mod_event`) lançar um erro ou passar do limite de tempo, fica desligado até ao próximo reload, e o log diz `Script <name> is turned off until the next reload`. Os scripts dos tipos antigos continuam a correr.

`drops`, em `loot_drop`, é a lista do que o mob larga:

- `drops.size()` devolve quantas pilhas há
- `drops.stack(index)` devolve a pilha de itens nesse índice
- `drops.remove(index)` tira essa pilha
- `drops.clear()` tira todas as pilhas
- `drops.add(item, count)` acrescenta uma pilha que aparece onde o mob morreu

Um script pode acrescentar no máximo 32 pilhas por morte. Acrescentar mais para o script com o erro `A loot_drop script can add at most 32 stacks`. Um item desconhecido ou uma quantidade abaixo de 1 para-o com `Unknown item`.

`drops`, em `loot_roll`, é a lista que a tabela lançou, e tem os mesmos métodos. O limite de 32 pilhas é por lançamento, e o erro diz `A loot_roll script can add at most 32 stacks`.

`targetType` é `chest`, `block`, `entity`, `fishing`, `gift`, `barter` ou `archaeology`, tirado do início do caminho da tabela lançada. Uma tabela com outro caminho tem o tipo `other`.

`mod_event` deixa um script escutar um evento de outro mod, ou um dos próprios eventos do jogo. Põe o nome completo da classe do evento em `class`. Só conta essa classe exata, a não ser que `subclasses` seja `true`. Com ele, um evento de qualquer classe que estenda `class` também dispara o script, e a linha do registo acaba em `, and every event that extends it`. O script recebe `rdpl`, `event` (o objeto do evento) e `player` (o jogador a que o evento diz respeito, ou `null`). `every` e as outras chaves funcionam como em qualquer evento. Um resultado `"cancel"` cancela o evento quando esse evento pode ser cancelado.

A entrada é ignorada, e o log diz porquê, nestes casos:

- `class` em falta (`a mod_event needs a class`)
- não existe nenhuma classe assim (`the class <name> was not found`)
- a classe não é uma classe de evento que possa ser escutada (`the class <name> is not a Forge event`)
- `bus` não é um barramento conhecido (`the bus <bus> is not known, use one of forge, ignoring it`)
- a classe é abstrata e `subclasses` não é `true` (`the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`)

Todo o evento que um script pode escutar é disparado no barramento `forge`. Uma classe disparada no barramento do mod (uma que implementa `IModBusEvent`, como `ModConfigEvent$Loading`) dispara enquanto o jogo carrega, antes de os pacotes serem lidos, por isso o registo avisa `<name> is posted on the mod bus, never on the forge bus, so this entry never runs`. Cada entrada mantida regista a linha `mod_event hears <name> on the forge bus`, para o registo mostrar o que cada entrada escuta.

Um script `mod_event` corre só na thread do servidor. Corre no mundo da entidade ou do mundo do evento, ou na Superfície quando o evento não tem nenhum dos dois. Um evento da mesma classe que o próprio script causa não o volta a correr.

#### Ganchos fora do barramento do loader

Alguns mods mantêm o seu próprio barramento de eventos e nunca publicam no NeoForge. Uma entrada `mod_event` com `hook` em vez de `class` regista um único escutador nesse barramento, através de um método que o mod oferece para isso, e o script corre cada vez que o mod chama o escutador.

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
  "script": "rdpl.actionbar(player.getName().getString() + ' cast ' + message.spell + ' at ' + message.power);"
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

`data/<namespace>/keybinds/*.json` (cliente RDPL)

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Cada ficheiro declara uma tecla. O cliente acrescenta-a ao ecrã de controlos sob a sua `category`.

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

Quando o jogador carrega na tecla, o cliente envia ao servidor apenas o id do atalho. O servidor inicia então o `runs` para esse jogador, se existir, e dispara as entradas `key_press` do atalho. Ambos respeitam o `cooldown`, contado em ticks e verificado no cliente e no servidor. O cliente só sabe indicar qual das teclas declaradas foi carregada, por isso um atalho não precisa de um script no cliente nem de uma lista de valores aceites.

O id do atalho é o seu namespace e o nome do ficheiro sem `.json`, como `mypack:board`. Uma entrada `key_press` indica-o com a chave de filtro `keybind`.

`command` dá aos clientes vanilla a mesma ação através de um comando do pacote: correr o comando faz o que um carregamento faz, com o mesmo `cooldown`, a mesma função e a mesma entrada `key_press`. O comando aparece depois de `/reload` ou de um reinício, não só com `/rdplserver reload`.

Um atalho é uma funcionalidade do cliente RDPL, como uma textura, por isso um cliente vanilla não recebe a tecla. Um ficheiro de atalhos acrescentado ou removido enquanto o jogo corre precisa de um reinício.

| Chave      | Obrigatório | Valor              | Predefinição | O que faz                                                                                                                                                                                                                         |
| ---------- | ----------- | ------------------ | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | sim         | nome de tecla      | nenhum       | Um nome de tecla do vanilla, como `key.keyboard.g` ou `key.mouse.left`; os botões do rato também funcionam. Um nome desconhecido é registado e a tecla não fica registada                                                         |
| `name`     | sim         | texto              | nenhum       | O rótulo no ecrã de controlos. Uma chave de língua como `key.mypack.board` é traduzida aí, e texto simples aparece como está escrito. Um nome com dois pontos, ou um que outro atalho já use, é registado e o ficheiro é ignorado |
| `category` | não         | texto              | `RDPL`       | O grupo em que a tecla fica no ecrã de controlos                                                                                                                                                                                  |
| `runs`     | não         | texto              | nenhum       | Executa-se para o jogador a cada carregamento, nas formas que o `runs` de um evento de script aceita: uma função, `card:<id>`, `dialog:<id>` ou `command:<linha>`                                                                 |
| `cooldown` | não         | inteiro de ticks   | `0`          | O menor tempo entre dois carregamentos desta tecla. Um valor abaixo de `0` conta como `0`                                                                                                                                         |
| `command`  | não         | nome em minúsculas | nenhum       | Um comando do pacote com este nome, feito de letras minúsculas, dígitos e sublinhados. Precisa de um `runs` que seja uma função. Caso contrário o comando é registado e descartado, e o atalho continua a funcionar               |
| `when`     | não         | objeto             | nenhum       | As condições que todos os outros ficheiros aceitam, como no `when` de um diálogo, verificadas no cliente antes de o premir ser enviado. Aceita também `script` ou `scriptFile` com um resultado verdadeiro                        |
| `requires` | não         | lista de textos    | nenhum       | IDs de mods, namespaces de pacotes ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                     |

Um ficheiro sem `key` ou sem `name` é registado e ignorado.

Um `when`, ou um `script` que devolva um resultado falso, é verificado no cliente antes de o premir ser enviado, e uma condição não cumprida não envia nada. Um `when` com uma chave só de servidor faz com que o ficheiro inteiro seja ignorado. Um recarregamento com uma tecla ou categoria padrão alterada mantém a reatribuição própria do jogador. Um atalho renomeado ou removido continua listado, mas não faz nada até um reinício. Um `name` duplicado é recusado com um erro.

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

`data/<namespace>/hud/*.json` (cliente RDPL)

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

Estes valores estão integrados, e uma parte lê-os pelo nome em `value`, `max` e `text`, como a um valor sincronizado. As condições `show` do ficheiro não os veem:

| Nome            | Valor                                                                                                                 |
| --------------- | --------------------------------------------------------------------------------------------------------------------- |
| `weight`        | O peso transportado, segundo a regra de pesos dos itens, como a barra de peso o conta                                 |
| `weight_max`    | O limite de peso do jogador, bónus incluídos                                                                          |
| `season`        | O nome da estação atual, como texto                                                                                   |
| `day`           | A contagem de dias do mundo                                                                                           |
| `hunger`        | O nível de comida do jogador, de 0 a 20                                                                               |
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

| Chave      | Obrigatório | Valor                                       | Predefinição | O que faz                                                                                                                                                            |
| ---------- | ----------- | ------------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `synced`   | não         | nome de valor sincronizado                  | nenhum       | O valor sincronizado que as chaves abaixo testam. Sem `synced` não testam nada                                                                                       |
| `is`       | não         | texto, número ou verdadeiro/falso           | nenhum       | Com `synced`: o valor tem de ser igual a isto                                                                                                                        |
| `isNot`    | não         | texto, número ou verdadeiro/falso           | nenhum       | Com `synced`: o valor não pode ser igual a isto                                                                                                                      |
| `atLeast`  | não         | número                                      | nenhum       | Com `synced`: o valor tem de ser um número, igual ou acima disto                                                                                                     |
| `atMost`   | não         | número                                      | nenhum       | Com `synced`: o valor tem de ser um número, igual ou abaixo disto                                                                                                    |
| `above`    | não         | número                                      | nenhum       | Com `synced`: o valor tem de ser um número estritamente acima disto                                                                                                  |
| `below`    | não         | número                                      | nenhum       | Com `synced`: o valor tem de ser um número estritamente abaixo disto                                                                                                 |
| `set`      | não         | booleano                                    | `true`       | Com `synced`: `true` precisa de o valor estar definido, também por uma predefinição. `false` mostra a linha só enquanto o valor não estiver definido                 |
| `data`     | não         | uma verificação ou uma lista delas          | nenhum       | Verificações como na secção de dados sincronizados, todas têm de se cumprir                                                                                          |
| `stage`    | não         | nome de fase, ou uma lista                  | nenhum       | Mostrada só enquanto o cliente tiver todas as fases indicadas                                                                                                        |
| `notStage` | não         | nome de fase, ou uma lista                  | nenhum       | Escondida enquanto o cliente tiver qualquer das fases indicadas                                                                                                      |
| `holds`    | não         | id de item, tag `#`, ou `*`                 | nenhum       | Mostrada só enquanto a mão principal ou a secundária tiver um item que corresponda                                                                                   |
| `screen`   | não         | `none`, `any`, ou um nome de classe de ecrã | qualquer     | `none` mostra só sem ecrã aberto, `any` só enquanto um estiver aberto. Um nome de classe, como `InventoryScreen`, corresponde a esse ecrã, sem distinguir maiúsculas |
| `when`     | não         | objeto                                      | nenhum       | Condições como em [Eventos do cliente](#eventos-do-cliente). Uma chave só de servidor regista um erro e é ignorada, e as outras chaves continuam a contar            |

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

`data/<namespace>/scripts/client/*.json` (cliente RDPL)

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Um evento do cliente corre no cliente. Cada entrada nomeia um tipo de evento e pelo menos uma ação: mostrar ou esconder elementos do HUD, tocar um som na categoria UI, acrescentar uma linha de depuração ou definir a cor de realce de um bloco. Uma entrada sem nenhuma dessas é registada e ignorada. Um evento do cliente não envia nada ao servidor e não tem `runs` nem `cooldown`; para um carregamento usa-se um atalho, e para uma mensagem o `rdpl.send` de um script do cliente.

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
{ "event": "client_event", "class": "net.neoforged.neoforge.client.event.ScreenEvent$Init$Post", "script": "rdpl.actionbar('Opened ' + event.getScreen().getClass().getSimpleName());" }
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
| `client_event`    | Quando um evento NeoForge da classe em `class` é publicado no cliente, enquanto há um jogador                                                             |

`hud_draw` não é um tipo próprio: é uma parte de script de um ficheiro de HUD, ver [Scripts de HUD](#scripts-de-hud). `screen_close` é recusado ao carregar com `not available on this version yet`.

Um evento do cliente aceita um `filter` com `dimension`. O evento `tooltip` acrescenta `item` e `food`, e `block_highlight` acrescenta `block`, `item` e `food`. `every` só conta em `client_tick`; em qualquer outro tipo é registado e ignorado.

Chaves do evento do cliente:

| Chave        | Obrigatório                 | Valor                                          | Predefinição | O que faz                                                                                                                                       |
| ------------ | --------------------------- | ---------------------------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | não                         | lista de textos                                | nenhum       | IDs de mods, namespaces de pacotes ou opções `config:` que têm de estar presentes                                                               |
| `event`      | sim                         | um dos tipos acima                             | nenhum       | O tipo de evento. Um tipo desconhecido ou em falta é registado e a entrada ignorada                                                             |
| `every`      | não                         | ticks inteiros, pelo menos 1                   | `20`         | Ticks do cliente entre execuções, só para `client_tick`                                                                                         |
| `filter`     | não                         | objeto                                         | todos        | As chaves de filtro acima                                                                                                                       |
| `when`       | não                         | objeto                                         | nenhum       | Condições que o cliente consegue testar. Uma chave que não consegue ler recusa a entrada, e o registo indica a chave (ver abaixo)               |
| `show`       | não                         | lista de ids de ficheiros de HUD               | nenhum       | Volta a mostrar estes elementos do HUD, como `mypack:mana`                                                                                      |
| `hide`       | não                         | lista de ids de ficheiros de HUD               | nenhum       | Esconde estes elementos do HUD até correr um `show` para o mesmo id                                                                             |
| `sound`      | não                         | id de evento sonoro                            | nenhum       | Toca este som na categoria UI, sem posição. Um id não registado é registado uma vez e não toca nada                                             |
| `volume`     | não                         | número                                         | `1.0`        | O volume do som                                                                                                                                 |
| `pitch`      | não                         | número                                         | `1.0`        | A altura do som                                                                                                                                 |
| `line`       | obrigatório em `debug_text` | texto com marcadores `{name}`                  | nenhum       | A linha de F3 acrescentada. Só permitida em `debug_text`, e obrigatória aí                                                                      |
| `side`       | não                         | `left` ou `right`                              | `left`       | Em que coluna do F3 a linha entra. Só para `debug_text`                                                                                         |
| `color`      | não                         | cor hexadecimal                                | `#000000`    | A cor da caixa. Só para `block_highlight`                                                                                                       |
| `alpha`      | não                         | número de 0 a 1                                | `0.4`        | O nível de transparência da caixa. Só para `block_highlight`                                                                                    |
| `script`     | não                         | texto                                          | nenhum       | JavaScript inline a executar, ver [Scripts do cliente](#scripts-do-cliente). Não com `scriptFile`                                               |
| `scriptFile` | não                         | caminho                                        | nenhum       | Um caminho dentro de `scripts/` no mesmo namespace, a terminar em `.js`                                                                         |
| `key`        | `key_press` obrigatório     | id de atalho                                   | nenhum       | O atalho que a entrada escuta, como `mypack:board`. Só para `key_press`                                                                         |
| `class`      | `client_event` obrigatório  | texto                                          | nenhum       | O nome completo da classe de evento a escutar, como num `mod_event`. Só para `client_event`                                                     |
| `priority`   | não                         | `highest`, `high`, `normal`, `low` ou `lowest` | `low`        | A prioridade com que o evento é ouvido. Só para `client_event`                                                                                  |
| `bus`        | não                         | `forge`                                        | `forge`      | O barramento de eventos onde a classe é publicada. Só `forge` é aceite, qualquer outro é registado e a entrada ignorada. Só para `client_event` |
| `subclasses` | não                         | booleano                                       | `false`      | `true` também corre a entrada para cada classe de evento que estende `class`. Só para `client_event`                                            |

O cliente consegue testar biomes, dimension, as chaves de relógio, season, environments, advancement, gameMode, worn, holds, data, tags de fase, team, notTeam, anyTeam e dietAtLeast. Não consegue testar structures, caveRegions, gate, portway, network, via, nem objective com scoreAtLeast, luckAtLeast ou luckAtMost, e uma entrada que use alguma delas é ignorada com um erro. Essa entrada fica registada no log como `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`. Usa as restantes chaves de `when` como no servidor. Um `when` com `script` também é recusado: `a client event cannot use a when script, ignoring the entry`.

#### Scripts do cliente

Uma entrada do cliente com `script` ou `scriptFile` corre-o na thread do cliente sempre que o evento dispara, depois de passarem o `filter` e o `when` da entrada. O script recebe o [objeto rdpl do cliente](#o-objeto-rdpl-do-cliente), `player` (também `null` onde indicado) e os valores do seu tipo:

| Tipo                                                           | O script recebe também                                                                                                                                                    | Um resultado `"cancel"`                                                            |
| -------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------- |
| `client_start`, `client_login`, `client_logout`, `client_tick` | Nada mais. `client_start` e `client_logout` não têm jogador, por isso `player` é `null`                                                                                   | Salta o `show`, `hide` e `sound` da própria entrada                                |
| `tooltip`                                                      | `item` (a stack), `lines` (as linhas da descrição, numa lista que o script edita no próprio lugar), `advanced` (verdadeiro com F3+H ligado). `filter.item` escolhe o item | Nada                                                                               |
| `screen_open`                                                  | `screen` (o nome simples da classe do novo ecrã, como `InventoryScreen`) e `title` (o texto que o `getTitle()` do ecrã devolve, que pode estar vazio)                     | O ecrã não abre, e as entradas seguintes não correm                                |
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

`data/<namespace>/scripts/registries/*.json`

O nome dos ficheiros é à tua escolha. O RDPL lê todos os ficheiros da pasta, e as entradas somam-se. Um script de registo acrescenta objetos a um dos registos incorporados do jogo enquanto o jogo carrega, o que um pacote de outra forma não consegue fazer. Tal como os blocos e os itens, precisa de a categoria `content` ter `load` ligado e `vanillaClients` desligado.

```json
{
  "registry": "minecraft:item",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var I = java("net.minecraft.world.item.Item");
var P = java("net.minecraft.world.item.Item$Properties");
registry.register("mypack:script_item", new I(new P()));
```

| Chave        | Obrigatório | Valor           | Predefinição | O que faz                                                                                                                                 |
| ------------ | ----------- | --------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `registry`   | sim         | nome de registo | nenhum       | O registo a que acrescentar, como `minecraft:item` ou `minecraft:block`. Só se pode acrescentar aos registos incorporados do próprio jogo |
| `script`     | um dos dois | texto           | nenhum       | JavaScript inline a executar                                                                                                              |
| `scriptFile` | um dos dois | caminho         | nenhum       | Um caminho dentro de `scripts/` no mesmo namespace, a terminar em `.js`                                                                   |

O script corre uma vez, quando esse registo abre para registo, depois de todos os mods terem registado os seus. Recebe duas coisas:

- `registry` tem um método, `register(name, object)`, que acrescenta `object` com o nome `name`
- `java(className)` devolve uma classe Java pelo seu nome completo, para que o script possa construir o objeto. Todos os tipos de script o recebem, não só os de registo. Uma classe que não existe falha com `The class <name> was not found`

O script não recebe `rdpl`, porque ainda não existe nenhum mundo.

`register` recusa o objeto e regista no log, e o script continua, nestes casos:

- o objeto não é do tipo que o registo guarda (`is not a <type>, not registering it`)
- o nome não é um id válido (`could not be registered: not a valid name`)
- o nome não está no namespace do próprio pacote (`is not in the pack namespace <namespace>, not registering it`)
- o nome já está ocupado (`is already registered in <registry>, skipping it`)
- o próprio registo rejeita o objeto (`could not be registered`)

Um sucesso regista `Script <name> registered <id> in <registry>`.

A própria entrada é registada e ignorada nestes casos:

- `registry` em falta (`needs a registry`)
- a entrada não tem script (`needs script or scriptFile`)
- o registo não é um a que os scripts possam acrescentar (`the registry '<name>' is not a registry that scripts can add to, ignoring it`)
- nenhum mod fornece o registo (`no mod provides the registry '<name>', ignoring it`)

Um script de registo que lança um erro ou passa do limite fica desligado até ao próximo reload.

Um objeto registado assim tem só o que o script lhe deu. Um bloco ou item ainda precisa do seu próprio modelo, textura e entradas de idioma.

### Scripts em qualquer definição

Muitas definições aceitam um script ao lado da sua chave de função, sempre com as mesmas quatro chaves de script:

- `script`: o script como texto, escrito em linha.
- `scriptFile`: o caminho de um ficheiro `.js` em `scripts/`, como `"scriptFile": "scripts/greet.js"`. Use `script` ou `scriptFile`, não ambos.
- `args`: um objeto com valores que o script lê como `args`. Um script pode servir muitas entradas, cada uma com os seus próprios valores.
- `include`: uma lista de caminhos `.js` executados primeiro, no mesmo âmbito, para que as funções deles existam para o script. Um caminho em falta regista `Script <id> not found` uma vez.

As chaves vêm em duas formas. Na forma de objeto, uma chave que aceita um id de função também aceita um objeto com `runs` e as chaves de script:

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

Na forma plana, o objeto já tem a sua chave de função, `runs` (para a expiração de um portão, `function`), e as quatro chaves de script ficam ao lado dela no mesmo objeto:

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| Lugar                              | Chaves                                     | Forma  |
| ---------------------------------- | ------------------------------------------ | ------ |
| Diálogo                            | `opens`, `closes`                          | Objeto |
| Ordem de trabalho                  | `wins`                                     | Objeto |
| Definições do modelo de mundo      | `pregenRuns`, `resetRuns`                  | Objeto |
| Raide                              | `starts`, `onWave`, `wins`, `loses`        | Objeto |
| Equipa                             | `leadRuns`                                 | Objeto |
| Resultado de jogo de tabuleiro     | `wins`, `loses`, `draws`                   | Objeto |
| Baralho, uma entrada por carta     | `runs`                                     | Objeto |
| Exposição                          | `onClear`, e o `onEnter` de um nível       | Objeto |
| Reação de fluido                   | `function`                                 | Objeto |
| Regra de zona                      | `enter`, `leave`                           | Objeto |
| Fogo de artifício                  | `detonate`                                 | Objeto |
| Ficheiro de nível de mob           | `runs`                                     | Plana  |
| Ficheiro de regra de dano          | `runs`                                     | Plana  |
| Ficheiro de troca de spawn         | `runs`                                     | Plana  |
| Ficheiro de agendamento            | `runs`                                     | Plana  |
| Nível de variedade de comida       | `runs`                                     | Plana  |
| Entrada de fase de entidade        | `runs` e `leaveRuns`, um script para ambos | Plana  |
| Carta                              | `runs`                                     | Plana  |
| Resposta de diálogo                | `runs`                                     | Plana  |
| Regra de itens largados por blocos | `runs`                                     | Plana  |
| Entrada de itens largados por mobs | `runs`                                     | Plana  |
| Expiração de portão                | `function`, dentro de `onExpire`           | Plana  |
| Comando do pack                    | `runs`                                     | Plana  |

Quando são dados uma função e um script, a função corre primeiro, depois o script. Uma carta, uma resposta de diálogo e uma expiração de portão são a exceção: aí o script corre primeiro, e quando devolve `"cancel"` a função não corre.

Um `when` de uma carta, portão, zona, regra de criação, início ou resposta de diálogo, item largado por bloco, item largado por mob ou saque de jogador também aceita um membro `script`, ao lado das suas chaves JSON. O script devolve verdadeiro ou falso, e a condição só se cumpre quando devolve verdadeiro. Num item largado por mob, `when` avalia o mob, que o script vê como `entity`.

Um script que devolve `"cancel"` cancela o evento onde o seu gatilho pode ser cancelado: uma regra de dano (sem dano), uma expiração de portão (o jogador fica pelo resto dessa estadia), uma carta, uma resposta de diálogo (recusada, e o nó é desenhado de novo), um script de item largado por bloco ou por mob (os itens largados são limpos) e uma regra de criação (a criação é recusada).

Um script que falha conta como sem alteração, por isso um script avariado nunca estraga a definição à sua volta. Cada falha regista um erro com o stack trace do script, até ao `errorLogLimit` definido na configuração do mod; depois disso, os erros do script não são registados até ao próximo reload. Um reload limpa `memory`, as funções agendadas e os scripts compilados em conjunto.

### Onde ficam os ficheiros de script

Todos os ficheiros de scripting ficam dentro da pasta `scripts/` do pacote. As entradas de evento ficam em `scripts/events/`, e as de registo em `scripts/registries/`. Um ficheiro `.js` pode ficar em qualquer sítio dentro de `scripts/`. Um script é indicado pelo seu caminho no pacote, por isso `"scriptFile": "scripts/trophy_altar.js"` lê `data/<namespace>/scripts/trophy_altar.js`.

Os itens, os ficheiros de reescrita de receitas e os comandos do pacote indicam os seus scripts da mesma forma, com `script` ou `scriptFile`:

- itens (ver [Itens](03-blocks-and-items-1.md#itens))
- ficheiros de reescrita de receitas (ver [Trocas de receitas](04-crafting-loot-and-trade.md#trocas-de-receitas))
- comandos do pacote (ver [Comandos](09-control-2.md#comandos))

Um script de item corre no servidor quando um jogador clica com o botão direito no item. Recebe `rdpl`, `item` (a pilha nessa mão) e `hand` (o texto `MAIN_HAND` ou `OFF_HAND`). Um resultado `"cancel"` só salta o `cooldown` do item. O clique com o botão direito em si não é cancelado.

Um script de comando recebe `rdpl`, `sender` (ver [Comandos](09-control-2.md#comandos) para os seus métodos) e uma variável para cada argumento.

As entradas de script do cliente ficam em `scripts/client/`, e os seus ficheiros `.js` ficam em `scripts/` como os outros, indicados por `scriptFile` da mesma forma. São lidos pelo cliente, não pelo servidor, e fazem parte dos [Eventos do cliente](#eventos-do-cliente). Um ficheiro de HUD pode também indicar um script para uma parte, ver [Scripts de HUD](#scripts-de-hud). F3+T recarrega-os: volta a ler os pacotes, limpa os scripts compilados, as contagens de falhas, o `memory()` do cliente e as funções agendadas, e lê os ficheiros outra vez.

### O objeto rdpl

Um script chega ao jogo através de `rdpl`. Os seus membros:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| Membro                                               | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ---------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                             | O jogador, ou nada quando o evento não tem um                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `level`                                              | O mundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `runCommand(command)`                                | Executa um comando como o jogador, com nível de permissão 2, ou no spawn do mundo quando não há jogador. Devolve `true` em caso de sucesso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `give(item, count)`                                  | Dá ao jogador `count` do item                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `actionbar(text)`                                    | Mostra texto na barra de ações do jogador. Não faz nada quando não há jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `cooldown(item, time)`                               | Põe o item em cooldown para o jogador, durante esse tempo: um número de ticks ou texto como `"500ms"` ou `"1.5s"` (ver `schedule`). Não faz nada quando não há jogador. Um item desconhecido, ou um tempo que não seja um número nem esse tipo de texto, lança um erro de script, com ou sem jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `card(id, "key=value", ...)`                         | Mostra uma carta, com os seus argumentos. Devolve `false` para um id de carta desconhecido ou quando não há jogador, e `true` nos outros casos. Um argumento que não seja `key=value` é descartado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `schedule(time, function)`                           | Executa a função depois desse tempo, e nunca antes de 1 tick. O tempo é um número de ticks, ou texto com um número e `ms` ou `s`, como `"500ms"` ou `"0.3s"`, que pode ter decimais. O texto conta 20 ticks por segundo e arredonda para cima, por isso `"3s"` são 60 ticks, `"500ms"` são 10, `"0.3s"` são 6 e `"1ms"` é 1. Qualquer outro texto, como `"junk"`, é um erro de script, `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`, e nada é agendado. No máximo 1000 funções podem esperar ao mesmo tempo, e as que passem disso são descartadas. A fila é limpa ao recarregar e quando o servidor para. Uma função agendada por um evento com jogador é descartada se esse jogador estiver offline quando chegar a hora                                                                            |
| `data()`, `data(player)`, `teamData(name)`           | Um armazenamento guardado com `get`, `set`, `has` e `remove`. Guarda texto, números, `true`/`false`, objetos, listas, pilhas de itens e compostos NBT, e fica guardado no save do mundo. `get` devolve um objeto ou uma lista como cópia nova, por isso altera-a e volta a fazer `set` para guardar a alteração; uma pilha volta como pilha de itens. `set` lança um erro de script, indica a chave e mantém o valor antigo quando o valor tem uma função ou outro objeto Java, um objeto com a chave `rdpl_type`, um objeto que se contém a si próprio, mais de 16 níveis de aninhamento, ou mais de 64 KB ao gravar. Um número é guardado como número, nunca como byte. `data()` é o do mundo, `data(player)` o do jogador, e `teamData(name)` o de uma equipa. `data()` e `teamData` devolvem `null` quando o mundo não tem armazenamento. `data(player)` lança um erro de script quando não há jogador |
| `stack(item, count)`, `stack(saved)`                 | Cria uma pilha de itens a partir de um id como `minecraft:diamond` e de uma quantidade, ou a partir de um composto de pilha de itens guardado com `data()`. Um item desconhecido, uma quantidade abaixo de 1 ou um composto guardado vazio lançam um erro de script. Não existe `stack(item, count, meta)` nesta versão, porque os itens não têm metadados: indica o próprio item, como `minecraft:white_wool`. A pilha tem todos os métodos de uma pilha de itens                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `clearData(scope)`                                   | Esvazia um armazenamento guardado. O âmbito é `"world"`, `"player"` para o jogador a que o script se aplica, ou `"team:<name>"`. Qualquer outro âmbito lança um erro de script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `sync(name, value)`                                  | Define um valor sincronizado para o jogador, ou para o mundo quando o evento não tem jogador. O valor é texto, um número ou `true`/`false`; qualquer outro valor lança um erro de script. Devolve `true` quando o valor fica definido e `false` quando as regras o recusam, e o log diz porquê                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `syncTo(player, name, value)`                        | O mesmo que `sync`, para outro jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `syncAll(name, value)`                               | O mesmo que `sync`, para o mundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `unsync(name)`                                       | Remove o valor do jogador, ou o do mundo quando o evento não tem jogador. Devolve `true` quando havia um valor para remover                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `synced(name)`                                       | O valor que uma leitura devolve: o do próprio jogador, senão o do mundo, senão a predefinição. Quando o evento não tem jogador, o do mundo, senão a predefinição. Devolve `null` quando nenhum está definido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)` | Verifica, adiciona ou remove uma fase, que nesta versão é sempre uma tag no jogador (ver [Opções de pacotes](02-how-packs-work.md#opções-de-pacotes)). Sem jogador, `hasStage` devolve `false` e as outras duas não fazem nada. As tags que um pacote define mantêm-se após a morte                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `teamMembers()`                                      | Uma lista só de leitura dos jogadores online na equipa do jogador. Vazia sem jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `score(objective)`, `setScore(objective, value)`     | Lê ou define a pontuação do jogador num objetivo do scoreboard. Sem jogador, `score` devolve 0 e `setScore` não faz nada. `setScore` lança um erro de script para um objetivo desconhecido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `addScore(objective, points)`                        | Credita pontos ao jogador num objetivo de pontuação do ficheiro `scores` de um pacote, como faz um abate ou uma carta, por isso `individuals`, `teamTotals`, `ends` e as dimensões da regra se aplicam, e uma ronda que atinge a pontuação termina. Não faz nada para um objetivo que nenhum pacote pontua, depois de a ronda terminar, ou sem jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `hasAdvancement(id)`                                 | Verdadeiro quando o jogador tem o progresso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `rank(entity)`                                       | A chave da patente de mob que a entidade sorteou, como `mypack:elite`, ou uma cadeia vazia quando não tem nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `hearts()`                                           | Os corações do jogador segundo as regras de corações, como `10`; `0` sem jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `weight(player)`                                     | O peso transportado pelo jogador segundo a regra de pesos dos itens, tal como a barra de peso o conta. 0 quando não há pesos definidos, ou para um jogador que a regra não conta, como um em modo criativo, a menos que `creative` esteja definido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `world.scan(player, match)`                          | Conta os itens correspondentes no inventário do jogador e nas caixas shulker que lá estão. `match` é um id de item, uma forma `#`, ou uma função que recebe cada pilha                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `world.scanAt(x, y, z, match)`                       | O mesmo que `world.scan`, para um bloco de contentor nessa posição                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `world.scanAt(who, match)`                           | O mesmo, para o armazenamento de itens de uma entidade. `who` é a entidade ou o seu UUID em texto. Devolve 0 quando a entidade não está carregada ou não tem armazenamento                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `world.capability(x, y, z, type)`                    | O handler do bloco nessa posição, consultado sem lado, para `"items"`, `"fluids"` ou `"energy"` (as capacidades de bloco do NeoForge `ItemHandler`, `FluidHandler` e `EnergyStorage`). Devolve `null` quando o bloco não está carregado, não tem entidade de bloco, ou o tipo é outro qualquer                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `world.biome(x, y, z)`                               | O id do bioma nessa posição, como `minecraft:plains`. Devolve `null` quando a posição não está carregada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `world.nearest(kind, x, y, z)`                       | A estrutura mais próxima desse tipo, como um objeto com `x`, `y` e `z`, ou `null`. `kind` é o nome de uma estrutura que o RDPL colocou, os mesmos nomes que `/rdpl goto` aceita. Só lê os locais que o RDPL já registou, por isso nunca procura no mundo; as estruturas vanilla encontram-se com `/locate`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `world.dimension()`                                  | Uma vista só de leitura dos traços da dimensão do mundo, com `beds`, `respawn`, `respawnDimension`, `spawning`, `nether`, `dayLength`, `environments` (os nomes dos ambientes ativos) e `season` (o nome da estação, ou `null`). Uma dimensão sem definição devolve os valores vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environment(dimension)`                             | Os nomes dos ambientes ativos do id da dimensão, como `["default", "storm"]`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `season(dimension)`                                  | O nome da estação atual do id da dimensão, ou `null` quando não tem estações                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `claimAt(pos)`                                       | O nome do dono do claim nessa posição, ou um texto vazio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `world.placeStructure(template, x, y, z)`            | Coloca um modelo de estrutura na posição. Devolve `false` quando não existe esse modelo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `world.summon(id, x, y, z, nbt)`                     | Gera uma entidade na posição, com NBT opcional. NBT inválido lança um erro de script (`Bad entity NBT`). Devolve `false` quando a entidade não pode ser criada. Com NBT vazio, um mob recebe também a configuração de spawn que o comando `/summon` lhe dá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `run(kind, id, args)`                                | Inicia uma carta, um diálogo, um portão, um comando, uma ronda ou uma zona para o jogador. `args` é um objeto de pares `key` e `value` que uma carta recebe; os outros tipos ignoram-no. Devolve false, e regista porquê, quando o pacote não guarda esse id ou falta um jogador necessário. Qualquer outro tipo regista `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `loot(table)`                                        | Sorteia a tabela de saque com esse id, como `minecraft:chests/simple_dungeon`, na posição do jogador (o spawn do mundo sem jogador), e devolve as pilhas como uma lista                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `def(kind, id)`                                      | O JSON carregado de uma definição desse tipo, como `cards` ou `dialogs`, só para leitura. O objeto fica congelado, por isso altere uma cópia. Devolve `undefined`, e regista porquê, para um tipo desconhecido, um ficheiro em falta ou inválido, ou quando nenhum script está a correr                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `emit(name, values)`                                 | Dispara o evento de script `pack:<name>` para as entradas de `scripts/events` que o indicam, com `values` como as suas variáveis. Devolve true quando uma delas cancela, false no caso contrário                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |

#### O objeto rdpl do cliente

Um script do cliente recebe um `rdpl` mais pequeno. Os membros do servidor `data`, `runCommand`, `give`, `summon` e `sync`, e o resto da tabela acima, não existem ali, e chamar um deles é um erro de script que o indica.

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note_block.pling"); });
```

| Membro                              | O que faz                                                                                                                                                                               |
| ----------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`, `level`                   | O próprio jogador e mundo do cliente, só para leitura. `player` é `null` para `client_start` e `client_logout`                                                                          |
| `synced(name)`                      | O valor sincronizado que o servidor enviou a este cliente, ou `null` quando nenhum está definido                                                                                        |
| `memory()`                          | Um mapa mantido para todo o cliente, partilhado por todos os scripts do cliente. Um recarregamento e a saída de um mundo esvaziam-no                                                    |
| `chat(text)`                        | Escreve uma linha no chat que só este jogador vê                                                                                                                                        |
| `stage(tag)`                        | Verdadeiro quando o cliente tem essa fase, senão falso                                                                                                                                  |
| `season()`                          | O nome da estação que o servidor enviou por último a este cliente                                                                                                                       |
| `weight()`                          | O peso transportado que o servidor enviou por último a este cliente                                                                                                                     |
| `keyDown(key)`                      | Verdadeiro enquanto essa tecla estiver premida, pelo nome que um ficheiro de atalhos usa, como `key.keyboard.left.shift`. Um nome desconhecido dá false                                 |
| `actionbar(text)`                   | Mostra texto na barra de ações                                                                                                                                                          |
| `toast(title, text)`                | Mostra um toast com esse título e texto                                                                                                                                                 |
| `sound(id)`                         | Toca o evento sonoro em volume máximo e tom normal. Um id não registado é registado e não toca nada                                                                                     |
| `send(name, values)`                | Envia uma mensagem ao servidor, ver [Mensagens de um cliente](#mensagens-de-um-cliente)                                                                                                 |
| `schedule(ticks, function)`         | Corre a função depois desse número de ticks do cliente, e nunca antes de 1. Aceita os mesmos tempos que o `schedule` do servidor. Um recarregamento e a saída de um mundo limpam a fila |
| `implement(interfaceName, methods)` | O mesmo que no servidor, para uma classe Java que espera um escutador. A chamada corre na thread do cliente, sob o limite de 5 ms                                                       |

`java(className)` existe também, como no servidor. As chamadas de desenho não estão em `rdpl`: um script de HUD recebe-as como `draw`, ver [Scripts de HUD](#scripts-de-hud).

### O que um script pode alcançar

Um script de evento, um script de item e uma função agendada só podem usar estes:

- o objeto `rdpl`
- os valores que o evento lhes entrega (ver a tabela de tipos de evento)
- o que os métodos desses objetos devolvem

Todos os scripts recebem `java(className)`: um script de evento, um script de item, um script de função de comando, uma função agendada, um script de registo e um script de `calls`. Devolve a classe com esse nome completo, como `net.minecraft.world.item.Item`, para que o script possa chamar os seus métodos estáticos ou construir um objeto com `new`. Pode carregar qualquer classe do classpath do jogo, sem lista de permissões, e nenhuma classe é recusada, incluindo `java.lang.Runtime` e os objetos de reflexão. Se a classe ainda não estiver carregada, a chamada carrega-a e inicializa-a. Um nome que não é uma classe falha com `The class <name> was not found`. Uma classe que precisa de outra classe que este lado não tem, como um servidor que usa uma classe cujos métodos indicam tipos só de cliente, falha com `The class <name> cannot be used on this side`, indicando a classe em falta, e o servidor continua a correr. `Packages` não existe em nenhum script.

`rdpl.implement(interfaceName, methods)` devolve um objeto Java que implementa a interface com esse nome completo, para que um script possa entregar um escutador a uma classe Java que o espera. `methods` é um objeto cujas propriedades de função são os métodos da interface, como `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`. Uma chamada para o objeto executa a função correspondente na thread do servidor, com o mesmo limite de tempo e de ticks que qualquer outra execução de script. Os argumentos chegam à função como valores de script, e o resultado dela é convertido para o tipo de devolução do método. Um método que o objeto não tem executa o método por omissão da interface, quando o tem, e caso contrário devolve o valor zero do seu tipo (0, false ou null) e regista uma linha. `equals`, `hashCode` e `toString` atuam sobre o próprio objeto. Uma chamada de qualquer thread que não seja a do servidor não executa o script, devolve o valor zero e regista uma linha. Uma função que lança um erro é registada como qualquer falha de script, e a chamada devolve o valor zero.

### Limites

- Uma execução para ao fim de 50 ms, e o erro no log indica o script. O relógio é verificado a cada 10000 instruções, por isso a paragem é aproximada e uma execução pode passar um pouco do limite.
- Um `try`/`catch` não consegue manter uma execução viva para lá desse limite.
- Os erros são registados com o caminho do script no pacote e nunca derrubam o jogo.
- `every` e os filtros são verificados antes de um script correr, o que mantém o custo baixo.
- Os scripts são compilados uma vez e ficam em cache até `/rdplserver reload`.
- Um script de cliente para ao fim de 5 ms por execução. Não há definição para isso, e aplica-se a mesma verificação do relógio a cada 10000 instruções, por isso pode ultrapassar um pouco o limite.
- Um script que falha ou demora demasiado três vezes seguidas fica desligado até ao próximo reload. Uma execução sem erros recomeça a contagem, e as falhas contam contra o script, por isso um script `tooltip` que falha em cada passagem do rato fica desligado após três passagens. No servidor, `disableOnError` indica que tipos fazem isto.
- Um script de cliente que fica desligado, ou que falha, só é registado em `logs/rdpl.log` na pasta de execução do cliente. Ninguém é avisado no chat.
- Uma mensagem enviada com `rdpl.send` tem no máximo 2048 bytes de JSON, sob um nome de no máximo 96 caracteres, e o servidor aceita uma por jogador a cada `every` ticks. Ver [Mensagens de um cliente](#mensagens-de-um-cliente).

Estes limites são definidos na categoria `scripts` do config:

```json
{
  "scripts": {
    "disableOnError": ["player_tick", "item_use"],
    "errorLogLimit": 20,
    "timeLimitMs": 50,
    "tickBudgetMs": 10,
    "maxScheduledPerScript": 200,
    "respectClaims": true
  }
}
```

| Chave                   | Tipo                                | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                        |
| ----------------------- | ----------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | lista de tipos de evento, ou `none` | vazio        | Os tipos que desligam um script até ao próximo reload quando ele falha ou corre demasiado tempo. Vazio mantém a predefinição: todos os tipos exceto `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` e `player_login`. `none` não desliga nenhum script. Uma lista substitui o conjunto predefinido |
| `errorLogLimit`         | número inteiro, `0` para sem limite | `0`          | Quantos erros o registo indica para um script. No limite, uma linha diz que o script registou esse número, e os erros seguintes não são registados até ao próximo reload                                                                                                                                                         |
| `timeLimitMs`           | milissegundos, pelo menos 1         | `50`         | Quanto tempo pode demorar uma execução de um script antes de ser parada                                                                                                                                                                                                                                                          |
| `tickBudgetMs`          | milissegundos, `0` para sem limite  | `0`          | O máximo que todos os scripts juntos podem usar num tick do servidor. Uma execução de script que começasse depois disso espera pelo tick seguinte, e as funções agendadas que já devem correr esperam na fila por ele                                                                                                            |
| `maxScheduledPerScript` | número inteiro, `0` para sem limite | `0`          | Quantas funções agendadas um script pode ter à espera de uma vez. As que excederem são descartadas                                                                                                                                                                                                                               |
| `respectClaims`         | `true` ou `false`                   | `false`      | `true`: `placeStructure`, `summon`, a forma de posição de `capability` e de `scanAt` recusam um ponto dentro de uma reivindicação onde o jogador do script não pode construir. Sem jogador, qualquer reivindicação recusa. `false` ignora as reivindicações                                                                      |
| `stopOnCancel`          | `true` ou `false`                   | `true`       | `true`: uma entrada de `mod_event` ou de hook para o seu evento para no primeiro cancelamento. `false`: as restantes entradas continuam a correr. Todos os outros eventos param sempre no primeiro cancelamento                                                                                                                  |

## A camada de controlo

*controlo*

Tudo o que interrompe ou altera a geração está agrupado, e cada grupo tem uma chave na categoria `control` da config, com três valores:

| Valor     | O que significa                                                                    |
| --------- | ---------------------------------------------------------------------------------- |
| `default` | O pacote decide. As predefinições do próprio mod preenchem o que ele deixa de fora |
| `global`  | As definições do pacote são ignoradas e usam-se as predefinições do próprio mod    |
| `off`     | O grupo fica totalmente desativado e nenhum pacote o pode ativar                   |

Os grupos são `ores`, `generators`, `biomes`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands` e `server`.

As definições resolvem-se por **secção de bioma → modelo de mundo → predefinição**. A config decide apenas quem ganha; as próprias definições vão no bloco `settings` de um modelo de mundo. As versões anteriores também as liam da config: um valor deixado aí é ignorado, por isso move-o para um modelo de mundo:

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

Com o controlo de um grupo em `default`, estas prevalecem; em `global`, são ignoradas e usam-se as predefinições; e em `off`, o grupo inteiro não faz nada, diga o que disser qualquer pacote. Uma chave que um modelo indique e que nada leia é avisada uma vez no registo, e o mesmo acontece com uma chave numa secção `biomes` que não seja uma definição de aldeia.

O ficheiro de config é `config/resourcedatapackloader-common.toml`. Cada chave abaixo marcada **só na config** tem lá o mesmo nome, na sua categoria, e uma lista escreve-se como a lista TOML que o formato de config do jogo usa.

## O que faz cada grupo

*controlo*

Todas as definições abaixo são lidas através do seu grupo, pelo que a chave `control` do grupo decide se o valor de um pacote é lido. Uma definição que um pacote pode definir aparece no bloco `settings` de um modelo de mundo com o mesmo nome; uma marcada como **só na config** é lida apenas da config, e um pacote que a escreva é avisado e ignorado.

### Minérios

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockOres": true,
    "logBlockedOres": true,
    "oreWhitelist": ["minecraft", "mypack"],
    "prospectItems": ["minecraft:compass=iron_vein|coal_seam", "mypack:dowsing_rod=*,12"],
    "prospectItemsAreBlacklist": false,
    "prospectDrops": false,
    "prospectSlow": 2,
    "prospectWear": 2,
    "oreTypes": ["COAL", "IRON"],
    "oreTypesAreBlacklist": true,
    "blockOreDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "blockOreDimensionsAreBlacklist": false
  }
}
```

`control.ores` decide este grupo. Bloqueio da geração de minérios por mod e por tipo de minério.

| Definição                        | Tipo                     | Predefinição    | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| -------------------------------- | ------------------------ | --------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | booleano                 | `false`         | `true`: impede todos os mods, e o próprio Minecraft, de gerarem minérios. Só os mods em oreWhitelist continuam a gerar. Um minério é uma característica colocada construída sobre a característica de minério ou de minério disperso do jogo, aquelas para as quais a 1.12.2 lançava o seu evento de minério, o que abrange os minérios do Minecraft e da maioria dos mods, terra, gravilha e os tipos de pedra. As entradas de worldgen do próprio pacote nunca são bloqueadas, nem por isto nem por oreTypes. `false`: os minérios são gerados como de costume |
| `logBlockedOres`                 | booleano                 | `true`          | `true`: regista, da primeira vez, cada mod e tipo de minério que é barrado. `false`: nada é registado                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `oreWhitelist`                   | lista de ids de mods     | `["minecraft"]` | Os mods que ainda podem gerar minério enquanto `blockOres` está `true`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `prospectItems`                  | lista                    | vazio           | Itens que prospetam entradas de worldgen em forma de filão quando um jogador agachado parte um bloco com um deles, como item=entrada\|entrada[,raio em chunks] ou item=*[,raio], p. ex. minecraft:compass=iron_vein\|coal_seam ou mypack:rod=*,12. A leitura indica o minério e uma direção da bússola                                                                                                                                                                                                                                                           |
| `prospectItemsAreBlacklist`      | booleano                 | `false`         | `true`: a lista de cada item são as entradas que ele não lê. `false`: a lista de cada item são as entradas que ele lê                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `prospectDrops`                  | booleano                 | `false`         | `true`: um bloco partido em modo de prospeção continua a largar itens e a dar experiência. `false`: a amostra é gasta                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `prospectSlow`                   | número inteiro, 1 a 100  | `2`             | Quantas vezes mais tempo leva um jogador agachado, com um item marcado, a partir um bloco. `1` é a velocidade normal                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `prospectWear`                   | número inteiro, 2 a 1000 | `2`             | Quantas vezes o desgaste normal custa à ferramenta uma quebra de prospeção. `2`, o dobro, é o mínimo permitido, e um item sem durabilidade não paga nada                                                                                                                                                                                                                                                                                                                                                                                                         |
| `oreTypes`                       | lista                    | vazio           | Tipos de minério a que isto se aplica, quem quer que os gere e diga a whitelist o que disser. Tipos conhecidos: COAL, IRON, COPPER, GOLD, REDSTONE, DIAMOND, LAPIS, EMERALD, QUARTZ, DIRT, GRAVEL, DIORITE, GRANITE, ANDESITE, TUFF, CLAY, SILVERFISH, CUSTOM para qualquer outro minério                                                                                                                                                                                                                                                                        |
| `oreTypesAreBlacklist`           | booleano                 | `true`          | `true`: os tipos em `oreTypes` são os bloqueados. `false`: só esses tipos se geram                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `blockOreDimensions`             | lista                    | vazio           | As dimensões a que se aplica o bloqueio de minérios; vazio significa todas. Uma dimensão fora do âmbito não é tocada de todo, pelo que os minérios de outro mod se geram lá enquanto a Superfície continua bloqueada                                                                                                                                                                                                                                                                                                                                             |
| `blockOreDimensionsAreBlacklist` | booleano                 | `false`         | `true`: as dimensões listadas são as deixadas em paz. `false`: o bloqueio aplica-se só às dimensões listadas                                                                                                                                                                                                                                                                                                                                                                                                                                                     |

### Biomas

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "logBlockedBiomes": true,
    "blockBiomes": true,
    "biomeWhitelist": ["minecraft", "mypack"],
    "biomeNames": ["minecraft:badlands", "minecraft:wooded_badlands"],
    "biomeNamesAreBlacklist": true,
    "blockBiomeDimensions": ["minecraft:overworld"],
    "blockBiomeDimensionsAreBlacklist": false
  }
}
```

`control.biomes` decide este grupo. Bloqueio de biomas por mod e por nome, e do que os substitui.

| Definição                          | Tipo                 | Predefinição              | O que faz                                                                                                                                                                                                                                                                                                                                                                                      |
| ---------------------------------- | -------------------- | ------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `logBlockedBiomes`                 | booleano             | `true`                    | `true`: regista uma contagem por mod dos biomas que foram bloqueados. `false`: nenhuma contagem é registada                                                                                                                                                                                                                                                                                    |
| `blockBiomes`                      | booleano             | `false`                   | `true`: impede todos os biomas de se gerarem, exceto os dos mods em biomeWhitelist. Os biomas bloqueados tornam-se o bioma vazio, ou o que os roles e o fallback do modelo de mundo indicarem. Bloquear todos os biomas enquanto o modelo de mundo é vazio, sem roles e com uma predefinição vazia, faz das voidWorldDimensions um mundo vazio. `false`: os biomas são gerados como de costume |
| `biomeWhitelist`                   | lista de ids de mods | `["minecraft"]`           | Os mods cujos biomas continuam a gerar-se enquanto `blockBiomes` está `true`. Um bioma de pacote usa o namespace do pacote                                                                                                                                                                                                                                                                     |
| `biomeNames`                       | lista                | vazio                     | Biomas a que isto se aplica, por id como minecraft:birch_forest ou pelo nome que o jogo mostra, como Floresta de Bétulas. Como blacklist, são bloqueados seja quem for o seu dono. Como whitelist, um bioma listado continua a precisar de que o seu mod esteja em biomeWhitelist enquanto blockBiomes está `true`                                                                             |
| `biomeNamesAreBlacklist`           | booleano             | `true`                    | `true`: os nomes em `biomeNames` são bloqueados. `false`: só esses nomes se geram                                                                                                                                                                                                                                                                                                              |
| `blockBiomeDimensions`             | lista                | `["minecraft:overworld"]` | As dimensões a que se aplica o bloqueio de biomas. Vazio significa todas                                                                                                                                                                                                                                                                                                                       |
| `blockBiomeDimensionsAreBlacklist` | booleano             | `false`                   | `true`: o bloqueio ignora as dimensões listadas. `false`: aplica-se apenas a elas                                                                                                                                                                                                                                                                                                              |

`biomeNames`, `biomeWhitelist` e `flatBedrockBiomes` aceitam também entradas de padrão e combinadas, além de nomes simples. Isto bloqueia os badlands e todos os biomas cujo nome de registo acaba em `ocean`, e todos os biomas com `ocean` no nome que sejam o deep ocean ou o cold ocean:

```json
{
  "settings": {
    "biomeNames": [
      "minecraft:badlands",
      {"regex": "minecraft:.*ocean"},
      {"and": [{"regex": ".*ocean.*"}, {"or": ["minecraft:deep_ocean", "minecraft:cold_ocean"]}]}
    ],
    "biomeNamesAreBlacklist": true
  }
}
```

| Entrada                  | Corresponde a                                                                                                                                                      |
| ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `"name"`                 | Um nome amigável ou um nome de registo completo, em qualquer tipo de letra                                                                                         |
| `"#tag"`                 | Biomas numa tag de bioma como `#minecraft:is_ocean`, ou uma palavra de tipo de bioma como `#ocean`. Não em `biomeWhitelist`                                        |
| `{"regex": "<pattern>"}` | Biomas cujo nome de registo completo, como `minecraft:deep_ocean`, corresponde ao padrão inteiro. Em `biomeWhitelist` a entrada testa o bioma, não o id do seu mod |
| `{"and": [<entries>]}`   | Biomas a que todas as entradas dentro correspondem                                                                                                                 |
| `{"or": [<entries>]}`    | Biomas a que pelo menos uma entrada dentro corresponde                                                                                                             |

Uma entrada dentro de `and` ou `or` é um nome simples ou outro objeto. Um padrão que não é uma regex válida é registado com o ficheiro, a lista e o padrão, e a sua entrada é ignorada. Um padrão que não corresponde a nenhum bioma registado também é registado. Ver a página de referência para a tabela completa.

#### Características e lagos por bioma

*o que faz cada grupo*

**Uma entrada de bioma pode retirar características do mundo e acrescentar um lago.** O objeto `biomes` dentro de `settings` aceita uma entrada por bioma, pelo seu id ou por um nome amigável. `remove_features` lista as características que deixam de se gerar nos biomas que a entrada nomeia. `lakes` acrescenta um lago de um bloco escolhido nesses biomas.

```json
{
  "settings": {
    "biomes": {
      "minecraft:plains": {
        "remove_features": ["minecraft:trees_plains", "minecraft:flower_plains"],
        "lakes": { "block": "minecraft:lava", "chance": 6 }
      }
    }
  }
}
```

| Chave             | Tipo           | Predefinição | O que faz                                                                                                                                                                                                                                      |
| ----------------- | -------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `remove_features` | lista de ids   | nenhum       | Características colocadas que deixam de se gerar nos biomas que a entrada nomeia, por id como `minecraft:trees_plains`. Um id a que nenhuma característica colocada do jogo, de um mod ou de um pacote responda é registado uma vez e ignorado |
| `lakes`           | objeto         | nenhum       | Acrescenta um lago de `block` nos biomas que a entrada nomeia, como uma característica colocada própria. Um lago de lava fica debaixo da terra, e um lago de qualquer outro bloco à superfície                                                 |
| `lakes.block`     | id de bloco    | nenhum       | O bloco com que o lago é cheio, `minecraft:water`, `minecraft:lava` ou qualquer outro bloco. Obrigatório                                                                                                                                       |
| `lakes.chance`    | número inteiro | `4`          | Um chunk em cada tantos recebe um lago. `1` é todos os chunks. Um valor que não seja um número inteiro de 1 ou mais é registado e usa-se `4`                                                                                                   |

### Geradores

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockWorldGenerators": true,
    "generatorWhitelist": ["minecraft", "mypack"],
    "blockedGenerators": ["tconstruct"],
    "blockGeneratorDimensions": ["minecraft:overworld"],
    "blockGeneratorDimensionsAreBlacklist": false,
    "generatorTypes": ["ores", "lakes"],
    "generatorTypesAreBlacklist": true,
    "generatorTypeMap": ["mymod=ores", "sky_island=structures"],
    "logBlockedGenerators": true
  }
}
```

`control.generators` decide este grupo. Bloqueio da geração de mundo de outros mods por mod e pelo que produz. Um gerador é uma característica colocada, pertencente ao namespace do seu id; as características do próprio Minecraft, as deste mod e as entradas de worldgen de um pacote nunca são bloqueadas.

| Definição                              | Tipo                                 | Predefinição              | O que faz                                                                                                                                                                                                                                                                                             |
| -------------------------------------- | ------------------------------------ | ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | booleano                             | `false`                   | `true`: impede todos os mods de gerarem através das suas próprias características colocadas, que é como os mods acrescentam ilhas de slime, cristais de caverna e coisas assim. Só os mods em generatorWhitelist continuam a gerar. `false`: os geradores funcionam como de costume                   |
| `generatorWhitelist`                   | lista de ids de mods                 | `["minecraft"]`           | Os mods que ainda podem gerar enquanto `blockWorldGenerators` está `true`                                                                                                                                                                                                                             |
| `blockedGenerators`                    | lista de ids de mods ou partes de id | vazio                     | Geradores individuais bloqueados à partida, diga a whitelist o que disser, por id de mod ou por parte do id de uma característica colocada                                                                                                                                                            |
| `blockGeneratorDimensions`             | lista                                | `["minecraft:overworld"]` | As dimensões a que se aplica o bloqueio de geradores. Vazio significa todas                                                                                                                                                                                                                           |
| `blockGeneratorDimensionsAreBlacklist` | booleano                             | `false`                   | `true`: o bloqueio ignora as dimensões listadas. `false`: aplica-se apenas a elas                                                                                                                                                                                                                     |
| `generatorTypes`                       | lista                                | vazio                     | Tipos a que isto se aplica, seja quem for o dono do gerador e diga a whitelist o que disser: `ores`, `structures`, `flora`, `lakes`, `terrain`, ou `unknown` para os que nada reconheceu. O tipo vem de palavras no id da característica, pelo que `crystal_ore` é ores e `slime_island` é structures |
| `generatorTypesAreBlacklist`           | booleano                             | `true`                    | `true`: os tipos em `generatorTypes` são os bloqueados. `false`: só esses tipos se geram                                                                                                                                                                                                              |
| `generatorTypeMap`                     | lista de `pattern=type`              | vazio                     | Tipos para geradores que o id não descreve, sendo o padrão um id de mod ou parte do id de uma característica, p. ex. mymod=ores. As entradas mapeadas são verificadas antes das palavras integradas, pelo que também corrigem uma que as palavras leiam mal                                           |
| `logBlockedGenerators`                 | booleano                             | `true`                    | `true`: regista cada gerador com o tipo que recebeu da primeira vez que é bloqueado. `/rdplserver generators` mostra os totais acumulados por mod e tipo. `false`: nada é registado                                                                                                                   |

### Substituições

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockReplacements": ["minecraft:andesite=minecraft:stone", "minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]"],
    "blockReplacementDimensions": ["minecraft:overworld"],
    "blockReplacementDimensionsAreBlacklist": false,
    "blockReplacementMinHeight": -64,
    "blockReplacementMaxHeight": 128,
    "blockReplacementKey": "cleanup_v1",
    "logBlockReplacements": true
  }
}
```

`control.replacements` decide este grupo. Substituição de blocos em chunks que já existem.

| Definição                                | Tipo                         | Predefinição | O que faz                                                                                                                                                                                                                                                               |
| ---------------------------------------- | ---------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | lista                        | vazio        | Blocos trocados nos chunks à medida que carregam, escritos como bloco=bloco com um estado opcional de cada lado, como minecraft:andesite=minecraft:stone ou minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]. Cada chunk é processado uma vez, os novos incluídos |
| `blockReplacementDimensions`             | lista                        | vazio        | As dimensões a que isto se aplica. Vazio significa todas                                                                                                                                                                                                                |
| `blockReplacementDimensionsAreBlacklist` | booleano                     | `false`      | `true`: a substituição ignora as dimensões listadas. `false`: aplica-se apenas a elas                                                                                                                                                                                   |
| `blockReplacementMinHeight`              | número inteiro, -2032 a 2031 | `-64`        | O y mais baixo que examina                                                                                                                                                                                                                                              |
| `blockReplacementMaxHeight`              | número inteiro, -2032 a 2031 | `319`        | O y mais alto que examina                                                                                                                                                                                                                                               |
| `blockReplacementKey`                    | texto                        | `0000`       | Altera-a e todos os chunks passam outra vez pela substituição                                                                                                                                                                                                           |
| `logBlockReplacements`                   | booleano                     | `true`       | `true`: regista da primeira vez cada substituição feita, e um total quando um mundo se atualiza. `false`: nada é registado                                                                                                                                              |

### Aldeias e cidades

*o que faz cada grupo*

`control.villages` decide este grupo. As ruas de cidades e aldeias que um pacote traça: a sua forma, decoração, pontes, túneis, linhas férreas, parcelas e praça.

#### Estradas de aldeias

*aldeias e cidades*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathBlock": "minecraft:stone_bricks",
    "villagePathExtraWidth": 1,
    "villageBlockSizes": ["32=3", "64=1"],
    "villageCitySpacing": 4,
    "villagePathAlleyBlock": "minecraft:gravel",
    "villagePathAlleyChance": 25,
    "villagePathMinimumWidth": 0,
    "villagePathFlatRun": 6,
    "villagePlotsLeast": 12,
    "villagePlotsMost": 30,
    "villagePlotsBackRow": true,
    "villageTieStreets": true,
    "villageLayout": "mypack:downtown",
    "villagePathCenterBlock": "minecraft:quartz_block",
    "villagePathCenterDash": 2,
    "villagePathLineBlock": "minecraft:smooth_stone_slab",
    "villagePathSidewalkBlock": "minecraft:stone_bricks",
    "villagePathSidewalkWidth": 2,
    "villagePathLampBlock": "minecraft:iron_bars",
    "villagePathLampHeight": 3,
    "villagePathLampTopBlock": "minecraft:player_head",
    "villagePathLampSideBlock": "",
    "villagePathLampStructure": "",
    "villageWellStructure": ["mypack:plaza_spire=3", "mypack:fountain=1", "empty=1"],
    "villagePathDeadEnds": ["barrier", "sidewalk"],
    "villagePathIntersects": ["mypack:crosswalk"]
  }
}
```

**Misturar blocos.** Algumas definições de bloco aceitam uma mistura em vez de um só bloco: blocos separados por vírgulas, cada um seguido de um espaço e de um peso, como em `"minecraft:stone_bricks 3, minecraft:cobblestone 1"`. Um bloco sem peso conta uma vez. Cada bloco colocado sorteia a mistura a partir da semente do mundo e do seu sítio, pelo que o mesmo mundo constrói sempre o mesmo padrão. As definições que aceitam uma mistura são `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock` e `villageSewerMossBlock`. Todas as outras definições de bloco usam sempre o primeiro bloco de uma mistura.

| Definição                  | Tipo                      | Predefinição           | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| -------------------------- | ------------------------- | ---------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`         | texto                     | vazio                  | A superfície da estrada quando terrainAdaptation traça estradas de cidade. Vazio mantém o bloco que o bioma usaria: arenito sobre areia, terracota sobre badlands, caminho de terra sobre terra                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathExtraWidth`    | número inteiro, 0 ou mais | `0`                    | Blocos extra de largura de estrada de cada lado para lá dos 3 habituais, quando terrainAdaptation traça as estradas. Alarga as próprias ruas, pelo que os quarteirões entre elas recuam das estradas largas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villageBlockSizes`        | lista de `size=weight`    | vazio                  | A profundidade dos quarteirões entre as ruas paralelas de uma cidade, sorteada uma vez por bairro a partir da posição da sua praça. Vazio dimensiona cada quarteirão para a maior parcela que o pacote inclui                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villageCitySpacing`       | número inteiro, 0 a 256   | `16`                   | A que distância uns dos outros os bairros de cidade são semeados, em bairros dimensionados a partir das parcelas (o dobro da maior parcela, mais uma praça e uma rua de cada lado, arredondado para 16 blocos, no mínimo 96): um bairro em cada quadrado deste tamanho tem uma cidade, e em 1 todos os bairros são uma, uma praça com o poço ao centro e ruas que saem dela e se juntam às do bairro seguinte. 0 não semeia nenhuma. Quando o pacote não o define, `structureSpacing` villages=chunks define-o, com pelo menos 9 chunks. Um quadrado funda a sua cidade no seu bairro mais plano, com no máximo 10 blocos do ponto mais alto ao mais baixo, num bioma de aldeia (`structureBiomes` villages= escolhe-os), e não onde pudesse começar uma mansão da floresta; `structureSeparation`, `structureMinDistanceFromSpawn` e `structureMost` villages= mantêm as cidades afastadas como mantinham as aldeias, e `structureAt` villages=x,z funda cidades apenas onde as fixa. Uma cidade só cresce sobre bairros ao alcance do seu primeiro poço cujo terreno suba no máximo 6 blocos e se mantenha acima da linha de água, e uma cidade com duas ou menos parcelas e poços não é construída |
| `villagePathAlleyBlock`    | bloco                     | vazio                  | A superfície de uma viela, uma estrada demasiado estreita para levar linhas e passeios. Uma viela corre entre os passeios das ruas que encontra e não leva nenhum próprio, e não se pinta nenhuma passadeira onde encontra uma rua. Vazio traça as vielas com o bloco da estrada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathAlleyChance`   | número inteiro, 0 ou mais | `0`                    | A probabilidade percentual de uma rua ser traçada como viela em vez de à sua largura total. 0 não traça vielas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePathMinimumWidth`  | número inteiro, 0 ou mais | `0`                    | A rua mais estreita permitida. Uma rua que seria traçada mais estreita do que isto não é traçada de todo, e o bairro organiza-se à volta da lacuna. 0 nunca recusa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathFlatRun`       | número inteiro, 0 ou mais | `6`                    | As ruas mantêm cada inclinação durante pelo menos este número de blocos antes de mudar, ancoradas às coordenadas do mundo para que os segmentos concordem entre peças. 0 ou 1 deixa uma rua mudar a cada bloco                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePlotsLeast`        | número inteiro, 0 ou mais | `0`                    | A quantas parcelas uma cidade cresce: acrescentam-se bairros, anel a anel à volta do seu centro, até conterem pelo menos este número, nunca mais do que villagePlotsMost. 0 traça apenas o bairro central                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePlotsMost`         | número inteiro, 0 ou mais | `0`                    | O máximo de parcelas que uma cidade pode conter: o crescimento pára antes do bairro que o ultrapassaria e nenhum bairro assenta mais, e um bairro que o atinja deixa de fora as vielas a que nenhuma parcela dá frente. 0 não define limite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePlotsBackRow`      | booleano                  | `true`                 | `true`: depois de a aldeia ter crescido, uma segunda passagem assenta uma parcela diretamente atrás de cada parcela que dá frente para uma rua, virada para ela, com o mesmo sorteio e o mesmo teste de espaço, de modo que o interior de um quarteirão entre duas ruas fica construído em vez de ficar vazio. `false`: não corre essa segunda passagem, e o interior fica vazio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villageTieStreets`        | booleano                  | `true`                 | `true`: um bairro que não consegue prolongar as suas ruas até à aldeia existente recebe uma rua de ligação reta traçada até à rua mais próxima com que se alinha. `false`: esse bairro é desfeito                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villageLayout`            | texto                     | vazio                  | Um mapa de cidade traçado em vez de planear o bairro, indicado como mypack:downtown e lido da pasta citymaps desse pacote. Vazio planeia o bairro como de costume                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathCenterBlock`   | bloco                     | vazio                  | Uma linha central ao longo do meio da estrada. Vazio não desenha nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathCenterDash`    | número inteiro, 0 ou mais | `0`                    | Tracejado dessa linha: N blocos de linha, depois um de estrada. Ancorado às coordenadas do mundo, pelo que os traços de uma peça de estrada continuam na seguinte. `0` mantém-na contínua                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathLineBlock`     | bloco                     | vazio                  | Linhas de borda entre a estrada e o passeio. Vazio não desenha nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathSidewalkBlock` | bloco                     | vazio                  | Passeios, traçados ao nível da estrada fora das linhas de borda. Vazio não traça nenhum                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathSidewalkWidth` | número inteiro, 0 ou mais | `2`                    | Que largura tem cada passeio, depois de `villagePathSidewalkBlock` estar definido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathLampBlock`     | texto                     | `minecraft:oak_fence`  | O bloco de que é construído um candeeiro ao longo de uma rua, empilhado com villagePathLampHeight de altura sobre o lancil. Uma rua ou viela tem um em cada ponta, um onde outra rua a encontra e um a cada 7 a 12 blocos entre eles, no seu lado mais baixo e no outro apenas onde este não tem espaço, e um cul-de-sac rodeia o seu rebordo com eles. Nenhum fica numa ponte, num túnel ou a menos de dois blocos de uma porta. Vazio não põe candeeiros                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villagePathLampHeight`    | número inteiro, 1 ou mais | `3`                    | Quantos blocos de altura tem o poste antes da cabeça                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathLampTopBlock`  | bloco                     | `minecraft:black_wool` | A cabeça no topo do poste. Vazio deixa-o descoberto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathLampSideBlock` | bloco                     | `minecraft:torch`      | A luz pendurada de cada lado da cabeça, virada para fora. Vazio não pendura nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathLampStructure` | texto                     | vazio                  | Um ficheiro de estrutura colocado como o candeeiro inteiro em vez de empilhar os três blocos do candeeiro, indicado como `mypack:street_lamp` e lido da pasta `structures` desse pacote. É centrado no sítio do candeeiro com a sua camada mais baixa sobre o lancil, e os blocos que traça ficam retidos para que mais nada os substitua. Vazio empilha os blocos                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villageWellStructure`     | lista                     | vazio                  | Ficheiros de estrutura colocados como peça central de cada praça, uma entrada ponderada por linha escrita nome=peso como mypack:plaza_spire=3, sorteada uma vez por praça. É centrada num quadrado de seis blocos limpo e com o piso feito de villagePathBlock, com a sua camada mais baixa nesse piso. Vazio, a parte vazia, ou uma estrutura que não possa ser carregada constrói aí o poço do próprio jogo. Uma entrada que não esteja escrita nome=peso é deixada de fora                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathDeadEnds`      | lista                     | vazio                  | Como se fecha uma rua sem saída, uma entrada por linha, sorteada por ponta: sidewalk pavimenta a fila final com o bloco do passeio e barrier ergue villagePathBridgeBarrierBlock ao longo dela com villagePathBridgeBarrierHeight de altura; qualquer outra entrada é ignorada. Fecham apenas uma ponta que não desenvolveu um cul-de-sac, um estilo cujo bloco não está definido sai do sorteio, e uma ponta de viela aceita apenas barrier. Vazio deixa essas pontas abertas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePathIntersects`    | lista                     | vazio                  | Desenhos pintados nos entroncamentos, indicados por chave de registo a partir de `<namespace>/pathintersects/` de um pacote. Uma entrada pinta todos os entroncamentos da mesma maneira; várias são escolhidas por entroncamento, por peso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |

**Desenhos de entroncamento.** `villagePathIntersects` indica ficheiros que um pacote inclui, cada um um pequeno desenho do que pintar onde as estradas se encontram, desenhado como filas de caracteres isolados, um carácter por bloco.

`<namespace>/pathintersects/*.json`

O caminho do ficheiro é a chave de registo do desenho, que `villagePathIntersects` depois indica.

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:yellow_wool" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| Chave    | Valor                               | Predefinição       | O que faz                                                                                                                                                                                                                                                                          |
| -------- | ----------------------------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`   | texto                               | o nome do ficheiro | Uma etiqueta para o desenho. Não altera a forma como o desenho é pintado                                                                                                                                                                                                           |
| `weight` | número inteiro, 1 ou mais           | `1`                | Parte dos entroncamentos que este desenho ganha quando se listam vários                                                                                                                                                                                                            |
| `legend` | objeto de um carácter para um bloco | nenhum             | Os caracteres que as filas podem usar para além dos papéis abaixo. Um carácter que já seja um papel é recusado com uma linha no registo                                                                                                                                            |
| `mouth`  | lista de textos                     | nenhum             | Filas pintadas em cada acesso, fora da estrada que cruza. A primeira fila é a mais próxima do entroncamento e as restantes seguem para fora. Os caracteres correm ao longo da largura da estrada e repetem-se onde uma fila é mais curta do que a estrada é larga                  |
| `corner` | lista de textos                     | nenhum             | Filas pintadas dentro do próprio entroncamento. A primeira fila é a mais próxima do bordo da estrada que cruza, e dentro de uma fila o primeiro carácter é o mais próximo do bordo da própria estrada, seguindo para dentro. Uma célula que o desenho não alcance é deixada em paz |

Cinco caracteres são papéis e não blocos, pelo que acompanham o que quer que a estrada já tenha como decoração: `r` é a superfície da estrada, `l` a linha de borda, `s` o passeio, `.` deixa o bloco exatamente como estava, e `c` está reservado e pinta a superfície da estrada. Um papel cujo bloco o pacote nunca definiu recorre à superfície da estrada, e qualquer outro carácter é procurado na `legend`, recorrendo também à superfície da estrada. Um desenho sem `mouth` nem `corner` é descartado com uma linha no registo.

O desenho que um entroncamento recebe é calculado a partir da semente do mundo e da posição do próprio entroncamento, de modo que o mesmo mundo pinta sempre os mesmos entroncamentos. Um desenho só é pintado onde três ou mais ruas se encontram, num entroncamento ou na praça de um poço; duas ruas que se encontram resultam num cotovelo simples.

#### Pontes e cais de aldeias

*aldeias e cidades*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathSupportBlock": "minecraft:gravel",
    "villagePathBridgeBlock": "minecraft:oak_planks",
    "villagePathBridgeSidewalkBlock": "minecraft:oak_planks",
    "villagePathBridgeBarrierBlock": "minecraft:oak_fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeDrop": 3,
    "villagePathVergeBlock": "",
    "villagePathVergeWaterBlock": "minecraft:oak_planks",
    "villagePathBridgeFrameBlock": "minecraft:stone_bricks",
    "villagePathBridgeFrameTopBlock": "minecraft:smooth_stone_slab",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathPierCargo": ["minecraft:chest=3", "mypack:crate=2,3", "empty=4"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo"
  }
}
```

| Definição                        | Tipo                      | Predefinição                               | O que faz                                                                                                                                                                                                                                                                                                                                                                                                     |
| -------------------------------- | ------------------------- | ------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | texto                     | vazio                                      | A própria superfície onde o solo é rocha nua, e os pilares e pernas sob uma rua sobre a água. Vazio mantém a gravilha do vanilla, arenito nas cidades do deserto                                                                                                                                                                                                                                              |
| `villagePathBridgeBlock`         | texto                     | vazio                                      | O bloco com que uma rua ou um cais atravessa a água. Vazio faz o tabuleiro com tábuas da madeira da aldeia: acácia numa aldeia de savana, abeto numa aldeia de taiga, carvalho nas restantes                                                                                                                                                                                                                  |
| `villagePathBridgeSidewalkBlock` | bloco                     | vazio                                      | Faz o tabuleiro do passeio onde uma estrada atravessa a água. Vazio leva o bloco de passeio normal por cima                                                                                                                                                                                                                                                                                                   |
| `villagePathBridgeBarrierBlock`  | bloco                     | vazio                                      | Barreiras empilhadas ao longo dos dois bordos do tabuleiro de uma ponte. Nenhuma fica onde o tabuleiro assenta no chão. Vazio não constrói nenhuma                                                                                                                                                                                                                                                            |
| `villagePathBridgeBarrierHeight` | número inteiro, 1 ou mais | `1`                                        | Quantos blocos de altura têm essas barreiras                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathBridgeDrop`          | número inteiro, 0 ou mais | `0`                                        | A que distância do solo tem de ficar o nível de uma estrada antes de o vão por baixo ser coberto por uma ponte em vez de preenchido maciço. `0` mantém as estradas no solo: só passam pontes sobre a água. `3` é a regra que um viaduto ferroviário segue. Isto move o nível, não apenas a decoração                                                                                                          |
| `villagePathVergeBlock`          | texto                     | vazio                                      | O bloco com que se enche o solo ao lado de uma rua e sob uma parcela onde a cidade tem de fazer terra: os sulcos entre parcelas e o aterro até uma rua através de uma lacuna, que é antes revestido com villagePathBridgeBlock onde a rua aí é uma ponte. Vazio segue o solo em que está, areia, terracota, gravilha ou terra com relva por cima onde seria terra                                             |
| `villagePathVergeWaterBlock`     | bloco                     | `minecraft:oak_planks`                     | Aquilo em que esse aterro se torna onde está sobre a água, para que uma berma levada para um lago não seja uma coluna de terra. Reveste também um degrau de pedra deixado sobre a água                                                                                                                                                                                                                        |
| `villagePathBridgeFrameBlock`    | bloco                     | vazio                                      | Um pórtico sobre uma ponte longa: um poste de cada lado do tabuleiro e uma viga no topo. Cada pórtico leva um pilar até ao chão sob o tabuleiro, e não se ergue nenhum candeeiro na fila em que ele está. Vazio não constrói nenhum                                                                                                                                                                           |
| `villagePathBridgeFrameTopBlock` | bloco                     | vazio                                      | A viga no topo desse pórtico. Vazio usa `villagePathBridgeFrameBlock`                                                                                                                                                                                                                                                                                                                                         |
| `villagePathBridgeFrameHeight`   | número inteiro, 1 ou mais | `4`                                        | Quantos blocos de espaço livre o pórtico deixa sobre o tabuleiro, ficando a viga um bloco acima disso                                                                                                                                                                                                                                                                                                         |
| `villagePathBridgeFrameRun`      | número inteiro, 1 ou mais | `24`                                       | A quantas filas de distância ficam os pórticos quando uma ponte é longa o bastante para vários. São distribuídos simetricamente à volta do meio do troço em ponte                                                                                                                                                                                                                                             |
| `villagePathBridgeFrameLeast`    | número inteiro, 1 ou mais | `24`                                       | O troço em ponte mais curto que chega a receber um pórtico. Uma ponte mais curta fica simples                                                                                                                                                                                                                                                                                                                 |
| `villagePathPiers`               | lista                     | vazio                                      | Estilos de cais para uma rua sem saída sobre a água: a cauda em ponte torna-se um cais em vez de uma ponte para lado nenhum. Os estilos são railed, pilings e boardwalk; várias entradas sorteiam uma por cais. Vazio deixa essa cauda como uma ponte simples                                                                                                                                                 |
| `villagePathPierCargo`           | lista                     | vazio                                      | Carga posta ao longo do interior das grades de um cais, como entradas block=weight, block=weight,height para a empilhar, ou empty=weight para a parte deixada livre. Um bloco pode levar o seu estado entre parênteses retos, e um com facing vira-se para o meio do cais. Uma altura que não seja de 1 a 8 empilha um bloco. Cada uma das outras filas sorteia a lista em cada lado. Vazio deixa os cais nus |
| `villagePathPierLoot`            | texto                     | `resourcedatapackloader:chests/pier_cargo` | A tabela de saque de que se enchem os blocos de carga com inventário, sorteada da primeira vez que um é aberto. Um pacote pode substituir a tabela integrada trazendo a sua própria tabela de saque com esse nome. Vazio deixa-os vazios                                                                                                                                                                      |

#### Túneis de aldeias

*aldeias e cidades*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathTunnelBlock": "minecraft:stone_bricks",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:sea_lantern",
    "villagePathTunnelLightRun": 8
  }
}
```

| Definição                     | Tipo                      | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                            |
| ----------------------------- | ------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | texto                     | vazio        | O bloco com que uma rua é revestida onde atravessa uma colina em vez de a cortar a céu aberto: as paredes de cada lado da perfuração e o teto sobre ela. Vazio não perfura túneis e deixa a rua subir a colina                                                                                                                                                       |
| `villagePathTunnelDepth`      | número inteiro, 1 ou mais | `10`         | Quanto solo tem de haver sobre a superfície da estrada antes de um troço ser perfurado em vez de cortado. Uma elevação enterrada tão fundo durante doze filas ou mais é mantida nivelada e perfurada, com as suas aproximações mais rasas cortadas a céu aberto; uma lomba mais curta é cortada como antes. Só conta quando `villagePathTunnelBlock` indica um bloco |
| `villagePathTunnelLightBlock` | bloco                     | vazio        | Uma luz embutida no teto do túnel ao longo da sua linha central. Vazio não ilumina nada                                                                                                                                                                                                                                                                              |
| `villagePathTunnelLightRun`   | número inteiro, 1 ou mais | `8`          | A quantos blocos de distância ficam essas luzes. Ancoradas às coordenadas do mundo, pelo que as luzes de uma peça de estrada continuam na seguinte; um túnel demasiado curto para alcançar um desses pontos é iluminado uma vez, a meio                                                                                                                              |

#### Esgotos de aldeias

*aldeias e cidades*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSewerBlock": "minecraft:stone_bricks",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:chiseled_stone_bricks",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:iron_trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 30,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true
  }
}
```

| Definição                  | Tipo                      | Predefinição      | O que faz                                                                                                                                                                                                                                                                                                                                                                       |
| -------------------------- | ------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | nome de bloco             | vazio             | O bloco com que um esgoto é revestido sob as ruas e vielas de uma aldeia: o seu piso, as suas duas paredes e o seu teto. Vazio não escava esgotos                                                                                                                                                                                                                               |
| `villageSewerDepth`        | número inteiro, 4 ou mais | `8`               | A que profundidade sob a superfície da própria rua fica o piso do esgoto. O esgoto segue a rua sob a qual corre, pelo que uma rua que sobe leva um esgoto que sobe. Precisa de `villageSewerBlock`                                                                                                                                                                              |
| `villageSewerHeight`       | número inteiro, 2 ou mais | `3`               | Quantos blocos de espaço livre há sobre o passadiço                                                                                                                                                                                                                                                                                                                             |
| `villageSewerWidth`        | número inteiro, 3 ou mais | `5`               | Que largura tem o esgoto, contada de lado a lado incluindo as suas duas paredes. Um número par é arredondado para cima, para que o canal fique no meio                                                                                                                                                                                                                          |
| `villageSewerWaterBlock`   | nome de bloco             | `minecraft:water` | O que enche o canal ao longo do meio. Vazio deixa o canal seco                                                                                                                                                                                                                                                                                                                  |
| `villageSewerWalkBlock`    | nome de bloco             | vazio             | Com que se reveste a superfície dos passadiços de cada lado do canal. Vazio anda sobre o bloco de revestimento                                                                                                                                                                                                                                                                  |
| `villageSewerLightBlock`   | nome de bloco             | vazio             | O bloco posto no teto sobre o canal como luz. Vazio não ilumina nada                                                                                                                                                                                                                                                                                                            |
| `villageSewerLightRun`     | número inteiro, 1 ou mais | `8`               | A quantos blocos de distância ficam essas luzes. Ancoradas às coordenadas do mundo, pelo que as luzes de uma peça de estrada continuam na seguinte                                                                                                                                                                                                                              |
| `villageSewerLadderBlock`  | texto                     | vazio             | O bloco pelo qual se sobe um poço de acesso, posto ao longo do poço desde a rua até ao teto do esgoto. Vazio deixa o poço aberto                                                                                                                                                                                                                                                |
| `villageSewerCoverBlock`   | nome de bloco             | vazio             | O bloco que cobre uma boca de esgoto, posto rente ao chão numa rua este-oeste sempre que uma rua ou viela a encontra, e na praça onde essa rua cruza o anel do esgoto. Um alçapão de madeira é a escolha habitual: um de ferro recebe sinal de redstone e nenhum jogador o consegue abrir à mão, o que lhes fecha o esgoto. Vazio deixa a boca do poço aberta                   |
| `villageSewerMossBlock`    | nome de bloco             | vazio             | Um segundo bloco misturado no revestimento aqui e ali, pedra com musgo no meio de pedra lisa, por exemplo. Vazio reveste o esgoto com um só bloco de ponta a ponta                                                                                                                                                                                                              |
| `villageSewerMossChance`   | 0 a 100                   | `25`              | Que percentagem dos blocos do revestimento sai como esse segundo bloco. Sorteada por posição de bloco a partir da semente do mundo, pelo que o mesmo esgoto sai sempre igual                                                                                                                                                                                                    |
| `villageSewerVineBlock`    | nome de bloco             | vazio             | Um bloco pendurado no lado de dentro das paredes do esgoto aqui e ali, trepadeiras, por exemplo. Agarra-se a qualquer parede contra a qual esteja. Vazio não pendura nada                                                                                                                                                                                                       |
| `villageSewerVineChance`   | 0 a 100                   | `20`              | Que percentagem das células ao lado de uma parede o leva. Sorteada por posição de bloco a partir da semente do mundo, pelo que o mesmo esgoto fica sempre igual                                                                                                                                                                                                                 |
| `villageSewerWellEntrance` | booleano                  | `true`            | `true`: um anel de esgoto sob o anel da praça à volta do poço, com o esgoto de cada rua a passar por ele, e uma boca de esgoto na praça a descer até ao anel em cada lado onde uma rua este-oeste o cruza, de modo que os esgotos formam um sistema ligado com uma entrada no centro da cidade. `false`: o esgoto de cada rua acaba no poço e a praça não tem maneira de descer |

**Esgotos.** Indicar `villageSewerBlock` escava um esgoto sob cada rua e viela, `villageSewerDepth` blocos abaixo da superfície da própria rua. Não é uma rede própria: segue as ruas, pelo que para onde elas vão o esgoto vai, sobe onde elas sobem, e dois esgotos encontram-se sob um cruzamento porque as ruas por cima deles se encontram; onde uma rua ou viela acaba contra outra, o seu esgoto continua por baixo dessa para se juntar a ela. Um cul-de-sac e um troço levado numa ponte não levam nenhum. A secção é um piso revestido, um canal ao longo do meio cheio de `villageSewerWaterBlock`, um passadiço de cada lado com a superfície de `villageSewerWalkBlock`, `villageSewerHeight` blocos de espaço livre e um teto revestido, com `villageSewerWidth` de largura de lado a lado incluindo as duas paredes, e `villageSewerLightBlock` põe uma luz no teto sobre o canal a cada `villageSewerLightRun` blocos. Onde uma perfuração de metro passa pela profundidade do esgoto, sob a rua ou ao lado dela, o esgoto é fechado maciço por uma parede ao atravessá-la e qualquer via aí é deixada em paz. O esgoto de uma rua pára no anel à volta do poço quando `villageSewerWellEntrance` é `true`, e no próprio poço quando é `false`. Um esgoto nunca sobe o bastante para perturbar a rua por cima dele, e um troço sem espaço entre a rua e o piso do mundo é saltado em vez de espremido.

#### Linhas ferroviárias de aldeias

*aldeias e cidades*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailSpacing": 48,
    "villageRailDirection": "ew",
    "villageRailWidth": 3,
    "villageRailBlock": "minecraft:rail",
    "villageRailTrackSeat": "auto",
    "villageRailBedBlock": "minecraft:gravel",
    "villageRailTieBlock": "minecraft:spruce_planks",
    "villageRailTieRun": 2,
    "villageRailTracks": 2,
    "villageRailTrackGap": 2,
    "villageRailShoulderBlock": "minecraft:gravel",
    "villageRailShoulderWidth": 1,
    "villageRailPowerBlock": "minecraft:powered_rail",
    "villageRailPowerBase": "minecraft:redstone_block",
    "villageRailPowerRun": 16,
    "villageRailClimb": 8,
    "villageRailTail": 48,
    "villageRailSupportBlock": "minecraft:oak_log",
    "villageRailDeckBlock": "minecraft:oak_planks",
    "villageRailBarrierBlock": "minecraft:oak_fence",
    "villageRailBridgeFrameBlock": "minecraft:stone_bricks",
    "villageRailBridgeFrameTopBlock": "minecraft:smooth_stone_slab",
    "villageRailBridgeFrameHeight": 4,
    "villageRailBridgeFrameRun": 24,
    "villageRailBridgeFrameLeast": 24,
    "villageRailTunnelBlock": "minecraft:stone_bricks",
    "villageRailTunnelDepth": 6,
    "villageRailTunnelLightBlock": "minecraft:glowstone",
    "villageRailTunnelLightRun": 8
  }
}
```

| Definição                        | Tipo                      | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                            |
| -------------------------------- | ------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageRailLines`               | número inteiro, 0 ou mais | `0`          | Quantas linhas ferroviárias atravessam uma cidade, traçadas antes de qualquer rua para que a cidade cresça à volta delas, cada uma a percorrer todo o comprimento da cidade. Com villageCitySpacing 1, cada bairro é uma cidade e leva as suas. 0 não traça nenhuma                                                                                                                  |
| `villageRailSpacing`             | número inteiro, 1 ou mais | `48`         | O mínimo de blocos de terreno livre entre o leito de uma linha ferroviária e o da seguinte da mesma cidade. 1 traça-as a um bloco de distância, que é como um pacote constrói um pátio de linhas paralelas                                                                                                                                                                           |
| `villageRailDirection`           | texto                     | `any`        | Em que sentido correm as linhas: `ew` de este para oeste, `ns` de norte para sul, `any` sorteia por cidade. `e`, `w`, `n` e `s` leem-se da mesma maneira                                                                                                                                                                                                                             |
| `villageRailWidth`               | número inteiro, 3 ou mais | `3`          | O mínimo que o leito tem. `3` leva uma via ao meio e `5` leva duas; um leito a que se pedem mais vias do que cabem alarga-se para as comportar                                                                                                                                                                                                                                       |
| `villageRailBlock`               | bloco                     | vazio        | A via. Vazio assenta carris do vanilla, sobre os quais circulam as vagonetas; qualquer outro bloco é assente tal como está                                                                                                                                                                                                                                                           |
| `villageRailTrackSeat`           | `auto`, `on` ou `in`      | `auto`       | Onde assenta a via. `auto` assenta um bloco de carril sobre o leito e embute qualquer outro bloco rente à superfície do leito; `on` assenta-o sempre sobre o leito; `in` embute-o sempre no leito. Uma via embutida no leito é como um pacote dá a uma via o aspeto de blocos de ferro ou lajes em vez de carris de vagoneta, e uma passagem de nível corre então rente ao pavimento |
| `villageRailBedBlock`            | bloco                     | vazio        | O leito sob a via. Vazio assenta gravilha                                                                                                                                                                                                                                                                                                                                            |
| `villageRailTieBlock`            | texto                     | vazio        | A travessa posta atravessada no leito a cada villageRailTieRun filas. Vazio põe tábuas de carvalho                                                                                                                                                                                                                                                                                   |
| `villageRailTieRun`              | número inteiro, 1 ou mais | `2`          | A quantas filas de distância ficam as travessas                                                                                                                                                                                                                                                                                                                                      |
| `villageRailTracks`              | número inteiro, 0 ou mais | `0`          | Quantas vias leva o mesmo leito, lado a lado e a `villageRailTrackGap` de distância. **O leito alarga-se para as comportar todas**, pelo que três vias partilham um leito em vez de se tornarem três linhas. `0` põe uma via num leito com menos de cinco de largura e duas num mais largo                                                                                           |
| `villageRailTrackGap`            | número inteiro, 2 ou mais | `2`          | A quantos blocos de distância ficam as vias num leito, de centro a centro. `2`, o mínimo permitido, deixa um bloco de leito entre elas, o que impede que se curvem uma para a outra como fazem os carris encostados                                                                                                                                                                  |
| `villageRailShoulderBlock`       | bloco                     | vazio        | Reveste as colunas mais exteriores do leito, um caminho de manutenção ao lado da via e a resposta da ferrovia ao passeio de uma estrada. Vazio não assenta nenhum                                                                                                                                                                                                                    |
| `villageRailShoulderWidth`       | número inteiro, 0 ou mais | `1`          | Quantas colunas de largura tem essa margem de cada lado, acrescentadas fora de `villageRailWidth`. Precisa de `villageRailShoulderBlock`                                                                                                                                                                                                                                             |
| `villageRailPowerBlock`          | bloco                     | vazio        | A via elétrica embutida na linha a cada `villageRailPowerRun` filas. Vazio usa um carril elétrico do vanilla; um bloco que não seja um carril é simplesmente assente aí                                                                                                                                                                                                              |
| `villageRailPowerBase`           | bloco                     | vazio        | O que fica sob uma via elétrica para a alimentar. Vazio usa um bloco de redstone                                                                                                                                                                                                                                                                                                     |
| `villageRailPowerRun`            | número inteiro, 0 ou mais | `0`          | A cada tantas filas, um carril elétrico sobre um bloco de redstone é embutido numa via de carris do vanilla, para que uma vagoneta continue a rolar. `0` não eletrifica nenhuma, e qualquer via que não seja de carris do vanilla ignora-o                                                                                                                                           |
| `villageRailClimb`               | número inteiro, 1 ou mais | `8`          | Quantas filas a linha corre nivelada por cada bloco que sobe ou desce. `1` inclina-a tão a pique como uma estrada                                                                                                                                                                                                                                                                    |
| `villageRailTail`                | número inteiro, 0 ou mais | `48`         | Até onde uma linha ferroviária continua para lá do último bairro da cidade em cada ponta                                                                                                                                                                                                                                                                                             |
| `villageRailSupportBlock`        | texto                     | vazio        | O bloco dos postes sob um viaduto, onde a linha passa sobre água ou um desnível. Vazio usa troncos de carvalho                                                                                                                                                                                                                                                                       |
| `villageRailDeckBlock`           | texto                     | vazio        | O tabuleiro sobre o qual um viaduto leva o leito. Vazio usa tábuas de carvalho                                                                                                                                                                                                                                                                                                       |
| `villageRailBarrierBlock`        | bloco                     | vazio        | Barreiras ao longo dos dois bordos do tabuleiro de um viaduto. Vazio não ergue nenhuma                                                                                                                                                                                                                                                                                               |
| `villageRailBridgeFrameBlock`    | bloco                     | vazio        | Um pórtico sobre um viaduto longo: um poste de cada lado do tabuleiro e uma viga por cima. Todas as filas que levam um levam também os seus pilares de apoio até ao leito. Vazio não constrói nenhum                                                                                                                                                                                 |
| `villageRailBridgeFrameTopBlock` | bloco                     | vazio        | A viga no topo desse pórtico. Vazio usa `villageRailBridgeFrameBlock`                                                                                                                                                                                                                                                                                                                |
| `villageRailBridgeFrameHeight`   | número inteiro, 2 ou mais | `4`          | Quantos blocos de espaço livre o pórtico deixa sobre o tabuleiro, ficando a viga um bloco acima disso                                                                                                                                                                                                                                                                                |
| `villageRailBridgeFrameRun`      | número inteiro, 2 ou mais | `24`         | A quantas filas de distância ficam os pórticos quando um viaduto é longo o bastante para vários                                                                                                                                                                                                                                                                                      |
| `villageRailBridgeFrameLeast`    | número inteiro, 2 ou mais | `24`         | O viaduto mais curto que chega a receber um pórtico. Um viaduto mais curto fica simples                                                                                                                                                                                                                                                                                              |
| `villageRailTunnelBlock`         | texto                     | vazio        | O bloco com que uma linha ferroviária é revestida onde atravessa uma colina em vez de a subir. Vazio não perfura túneis                                                                                                                                                                                                                                                              |
| `villageRailTunnelDepth`         | número inteiro, 1 ou mais | `6`          | Quanto solo tem de haver sobre o leito antes de um troço ser perfurado em vez de cortado. Precisa de `villageRailTunnelBlock`                                                                                                                                                                                                                                                        |
| `villageRailTunnelLightBlock`    | bloco                     | vazio        | Uma luz embutida no teto de um túnel ferroviário ao longo da sua linha central. Vazio não ilumina                                                                                                                                                                                                                                                                                    |
| `villageRailTunnelLightRun`      | número inteiro, 1 ou mais | `8`          | A quantos blocos de distância ficam essas luzes do túnel, ancoradas às coordenadas do mundo para que as peças concordem                                                                                                                                                                                                                                                              |

**Por onde vai uma linha.** As linhas correm paralelas, no eixo que `villageRailDirection` indica, e são espaçadas a partir do primeiro poço da cidade, uma de cada vez, primeiro de um lado e depois do outro, cada uma mantendo pelo menos `villageRailSpacing` blocos de terreno entre o seu leito e o da linha seguinte. Uma ferrovia começa longe da praça e das parcelas à sua volta e desvia-se para o lado sempre que correria ao longo de uma rua; um metro começa na fila do poço e desliza para a rua mais próxima dentro de `villageSubwaySpacing`, pelo que corre sob uma estrada. Uma linha é traçada antes das parcelas, pelo que nenhuma parcela fica sobre via aberta, e corre todo o comprimento da cidade e mais `villageRailTail` para lá do seu último bairro em cada ponta, parando sete blocos antes de qualquer outra cidade que lhe fique no caminho. Cada bairro por onde passa traça o seu próprio troço, tenha a cidade crescido aí ou não.

**Inclinação.** Uma ferrovia não sobe como uma rua. O seu leito segue o terreno suavizado ao longo de um troço longo e muda de nível um bloco no máximo a cada `villageRailClimb` filas; um metro segue o terreno `villageSubwayDepth` abaixo dele, e uma linha que não consegue manter essa profundidade em lado nenhum do seu percurso, tendo em conta os seis blocos de espaço de que o seu revestimento precisa acima do piso do mundo, não é traçada de todo. Onde o terreno desce mais de três blocos, ou a água o cobre, a linha corre sobre um viaduto: um tabuleiro de `villageRailDeckBlock` com a via sobre ele ou nele e sem travessas nem margem, sobre postes de `villageRailSupportBlock` sob os dois bordos a cada quatro filas, descendo cada poste até ao terreno firme em no máximo 24 blocos. Onde o terreno sobe, a linha é cortada a céu aberto, ou perfurada com `villageRailTunnelBlock` quando o terreno sobre o leito atinge `villageRailTunnelDepth` de profundidade durante doze filas ou mais; a perfuração continua enquanto um bloco de terreno ainda a cobrir. Um corte aberto com água a três blocos ou menos é murado com o revestimento do túnel até à água, e o terreno ao lado do leito é aterrado onde desce. Mantêm-se quatro blocos livres sobre o leito ao longo de toda a linha. Um viaduto fica a uma só altura de ponta a ponta, e o leito de cada lado dele faz rampa para chegar a essa altura; onde manter um viaduto nivelado e a taxa de subida divergem, ganha o nível e a rampa a seu lado pode mudar mais cedo do que `villageRailClimb` diz. Um viaduto de `villageRailBridgeFrameLeast` filas ou mais leva pórticos quando `villageRailBridgeFrameBlock` indica um bloco, a `villageRailBridgeFrameRun` filas de distância e distribuídos simetricamente à volta do meio do viaduto, e cada fila que leva um leva também os seus postes de apoio. Uma fila onde uma rua cruza a linha fica sem pórtico.

**Cruzamentos.** Uma rua cruza uma linha em linha reta. Num cruzamento a linha é mantida nivelada através da rua e uma fila para lá dela de cada lado, e a rua é nivelada pela linha, nunca o contrário, fazendo rampa até esse nível com a sua própria inclinação. O pavimento mantém a superfície e a via corre sobre ele um bloco acima, ou rente a ele quando `villageRailTrackSeat` embute a via no leito, de modo que uma vagoneta atravessa a rua e um aldeão atravessa a via. Uma linha perfurada sob uma rua que esteja seis blocos ou mais acima dela não é cruzada de todo: a rua mantém o seu próprio nível e passa por cima do túnel. Essa altura é lida do terreno da rua suavizado para subir no máximo um bloco por fila, antes de qualquer cruzamento, poço ou ferrovia o fixar.

**Degraus de porta.** O degrau diante de cada porta de uma parcela é aterrado com terra onde o terreno desce, e um degrau de pedra deixado sobre a água é revestido com `villagePathVergeWaterBlock`.

**Via.** Com `villageRailBlock` vazio, a via é carril do vanilla virado ao longo da linha, e `villageRailPowerRun` põe um carril elétrico, ligado, sobre um bloco de redstone a cada tantas filas para que uma vagoneta percorra a linha toda; uma via embutida no leito não leva carris elétricos. Um pacote que queira blocos de ferro, barras ou outra coisa qualquer indica-os em vez disso: um bloco com eixo, um tronco, por exemplo, é virado ao longo da linha, e qualquer outro é assente tal como está. Qualquer bloco de linha férrea, metro, estação e esgoto pode levar o seu estado entre parênteses retos, e Misturar blocos, acima, indica as definições de que se sorteia uma mistura ponderada bloco a bloco.

#### Metros de aldeias

*aldeias e cidades*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSubwayLines": 0,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "any",
    "villageSubwayWidth": 5,
    "villageSubwayBlock": "",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:spruce_planks",
    "villageSubwayTieRun": 2,
    "villageSubwayTracks": 2,
    "villageSubwayTrackGap": 2,
    "villageSubwayShoulderBlock": "",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stone_bricks",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwaySurfaces": 25
  }
}
```

| Definição                       | Tipo                      | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                |
| ------------------------------- | ------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageSubwayLines`            | número inteiro, 0 ou mais | `0`          | Quantas linhas ferroviárias subterrâneas escava uma cidade. 0 não escava nenhuma e não sorteia nada, pelo que a cidade é traçada exatamente como seria sem elas                                                                                                                                                          |
| `villageSubwayDepth`            | número inteiro, 6 ou mais | `24`         | A que profundidade sob a superfície fica o leito. A linha tem o seu nível dado pelo terreno por cima dela, pelo que segue o terreno a essa profundidade em vez de correr nivelada                                                                                                                                        |
| `villageSubwaySpacing`          | número inteiro, 1 ou mais | `64`         | A que distância umas das outras se mantêm as linhas de metro de uma cidade                                                                                                                                                                                                                                               |
| `villageSubwayDirection`        | texto                     | `any`        | Em que sentido correm as linhas de metro: ew de este para oeste, ns de norte para sul, ou any para sortear por cidade                                                                                                                                                                                                    |
| `villageSubwayWidth`            | número inteiro, 3 ou mais | `3`          | Que largura tem o leito, antes das margens                                                                                                                                                                                                                                                                               |
| `villageSubwayBlock`            | bloco                     | vazio        | O bloco da via. Vazio traça carril do vanilla                                                                                                                                                                                                                                                                            |
| `villageSubwayTrackSeat`        | texto                     | `auto`       | Se a via assenta sobre o leito, nele, ou `auto` para deixar o bloco decidir                                                                                                                                                                                                                                              |
| `villageSubwayBedBlock`         | bloco                     | vazio        | O bloco de que é feito o leito. Vazio usa gravilha                                                                                                                                                                                                                                                                       |
| `villageSubwayTieBlock`         | bloco                     | vazio        | O bloco posto atravessado no leito como travessas. Vazio usa tábuas                                                                                                                                                                                                                                                      |
| `villageSubwayTieRun`           | número inteiro, 1 ou mais | `2`          | A quantos blocos de distância ficam as travessas                                                                                                                                                                                                                                                                         |
| `villageSubwayTracks`           | número inteiro, 0 ou mais | `0`          | Quantas vias paralelas leva o leito. 0 leva tantas quantas a largura permitir                                                                                                                                                                                                                                            |
| `villageSubwayTrackGap`         | número inteiro, 2 ou mais | `2`          | A que distância ficam as vias paralelas                                                                                                                                                                                                                                                                                  |
| `villageSubwayShoulderBlock`    | bloco                     | vazio        | O bloco de cada lado do leito. Vazio não deixa margem                                                                                                                                                                                                                                                                    |
| `villageSubwayShoulderWidth`    | número inteiro, 0 ou mais | `1`          | Que largura tem essa margem                                                                                                                                                                                                                                                                                              |
| `villageSubwayPowerBlock`       | bloco                     | vazio        | O bloco da via elétrica. Vazio usa o carril elétrico do vanilla                                                                                                                                                                                                                                                          |
| `villageSubwayPowerBase`        | bloco                     | vazio        | O bloco posto sob uma via elétrica para a alimentar. Vazio usa um bloco de redstone                                                                                                                                                                                                                                      |
| `villageSubwayPowerRun`         | número inteiro, 0 ou mais | `0`          | A quantos blocos de distância ficam as vias elétricas. 0 não põe nenhuma                                                                                                                                                                                                                                                 |
| `villageSubwayTunnelBlock`      | texto                     | vazio        | O bloco com que a perfuração é revestida: as paredes de cada lado e o teto sobre ela. Vazio escava a perfuração e as suas estações sem revestimento                                                                                                                                                                      |
| `villageSubwayTunnelLightBlock` | bloco                     | vazio        | O bloco posto no teto do túnel como luz. Vazio não ilumina nada                                                                                                                                                                                                                                                          |
| `villageSubwayTunnelLightRun`   | número inteiro, 1 ou mais | `8`          | A quantos blocos de distância ficam essas luzes, ancoradas às coordenadas do mundo para que as peças concordem                                                                                                                                                                                                           |
| `villageSubwayClimb`            | número inteiro, 1 ou mais | `8`          | Quantos blocos corre uma linha antes de poder subir ou descer um bloco                                                                                                                                                                                                                                                   |
| `villageSubwayTail`             | número inteiro, 0 ou mais | `48`         | Até onde, para lá das peças da própria cidade, corre uma linha antes de parar                                                                                                                                                                                                                                            |
| `villageSubwaySurfaces`         | número inteiro, 0 a 100   | `25`         | A probabilidade em cem de uma linha de metro subir à superfície numa ponta e continuar daí como uma ferrovia vulgar, túnel atrás e via aberta à frente. A subida leva villageSubwayClimb filas por bloco, pelo que uma linha funda gasta um longo troço a subir. 0 mantém cada metro enterrado em todo o seu comprimento |

**Subir à superfície.** `villageSubwaySurfaces` é a probabilidade em cem de uma linha, em vez de ficar enterrada de ponta a ponta, subir à superfície numa ponta e continuar daí como uma ferrovia vulgar: túnel atrás, via aberta à frente. A subida obedece a `villageSubwayClimb`, um bloco por esse número de filas, pelo que uma linha com `villageSubwayDepth` de profundidade gasta a profundidade vezes a subida em filas só na rampa e precisa de um bom troço para lá dela para merecer o nome; uma linha sem espaço para ambos fica simplesmente no subsolo. A subida começa não mais perto do que a ponta mais afastada das ruas sob as quais a linha corre, pelo que sai para lá das ruas da cidade em vez de por entre elas, e uma parcela que esteja no troço que sobe dá-lhe passagem. As estações são reclamadas depois de a subida estar decidida e mantêm-se fora da rampa. Com `villageSubwayTunnelBlock` vazio, a perfuração, as suas estações e as suas escadas são escavadas sem revestimento.

#### Estações de metro

*aldeias e cidades*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSubwayStationLength": 16,
    "villageSubwayStationRun": 0,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:mossy_stone_bricks",
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:oak_log",
    "villageSubwayBenchLength": 5,
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayStationFoot": 4,
    "villageSubwayStationRepeat": 12
  }
}
```

| Definição                    | Tipo                      | Predefinição           | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ---------------------------- | ------------------------- | ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | número inteiro, 0 ou mais | `0`                    | Quantos blocos de comprimento tem a câmara de uma estação, centrada na fila onde a linha passa mais perto do poço. 0 não constrói estação nenhuma                                                                                                                                                                                                                                                                                                                                                   |
| `villageSubwayStationRun`    | número inteiro, 0 ou mais | `0`                    | A quantos blocos de distância ficam as estações seguintes ao longo de uma linha, para lá da que está mais perto do primeiro poço da cidade. 0 constrói apenas a do poço                                                                                                                                                                                                                                                                                                                             |
| `villageSubwayPlatformWidth` | número inteiro, 0 ou mais | `3`                    | Quanto a câmara se abre para cada lado do leito para formar uma plataforma                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villageSubwayPlatformBlock` | bloco                     | vazio                  | O bloco com que o piso da plataforma é feito. Vazio usa o revestimento do túnel                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villageSubwayRailingBlock`  | bloco                     | `minecraft:iron_bars`  | O bloco colocado como guarda à volta do topo das escadas de uma estação, onde se abrem na rua, para que ninguém caia no poço. Vazio deixa o topo sem guarda                                                                                                                                                                                                                                                                                                                                         |
| `villageSubwayBenchBlock`    | bloco                     | `minecraft:oak_stairs` | O assento dos bancos colocados na plataforma de uma estação e ao lado do topo das suas escadas. Um bloco de escadas é virado de costas para a linha e lê-se como um banco; qualquer bloco serve. Vazio deixa os bancos de fora                                                                                                                                                                                                                                                                      |
| `villageSubwayBenchEndBlock` | bloco                     | `minecraft:oak_log`    | Os braços em cada extremo de um banco de estação. Vazio deixa o assento a descoberto nas duas pontas                                                                                                                                                                                                                                                                                                                                                                                                |
| `villageSubwayBenchLength`   | número inteiro, 0 a 32    | `5`                    | Que comprimento tem um banco de estação, braços incluídos. `0` deixa os bancos de fora                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villageSubwayStation`       | texto                     | vazio                  | Uma estrutura da pasta structures de um pacote, usada como estação: o seu poço, as suas escadas e a sua entrada a partir da rua. Constrói uma à mão num mundo, guarda-a com um Bloco de Estrutura e copia o ficheiro para o pacote: as suas células sólidas são colocadas e as suas células de ar são escavadas, pelo que a forma é a própria construção e não uma descrição dela. Vazio não constrói estação nenhuma, e um nome que não possa ser carregado regista um erro e não constrói nenhuma |
| `villageSubwayStationFoot`   | número inteiro, 0 a 64    | `4`                    | Quantas camadas no pé de uma construção de estação são colocadas uma só vez, antes da parte que se repete. O piso e a porta para a plataforma ficam aqui                                                                                                                                                                                                                                                                                                                                            |
| `villageSubwayStationRepeat` | número inteiro, 0 a 64    | `12`                   | Quantas camadas de uma construção de estação se repetem, de modo que uma só construção serve para qualquer profundidade: o poço cresce por cópias inteiras desta faixa e o corredor absorve o que sobra. Tem de ser uma volta inteira das escadas, senão os lanços não se unem. `0` nunca faz a construção crescer                                                                                                                                                                                  |

**Estações.** Uma linha de metro só recebe estações quando `villageSubwayStation` indica uma construção que carrega: com ele vazio não há câmara, nem escadas, nem entrada, e um nome que não possa ser carregado regista um erro e não constrói nenhuma. Com uma construção indicada, uma linha recebe uma estação na fila do primeiro poço da cidade, depois de `villageSubwayStationLength` e `villageSubwayPlatformWidth` estarem definidos, e outras a cada `villageSubwayStationRun` blocos ao longo dela. Cada uma desloca-se até 48 blocos para cada lado à procura de um sítio para a sua construção ao lado de uma rua que corra ao longo da linha em todo o comprimento desse sítio, fora de qualquer rua, poço e praça, e a pelo menos o comprimento da estação mais sete de uma estação já reservada; uma parcela que esteja nesse sítio dá-lhe passagem, e uma estação sem tal sítio fica de fora. Uma linha que não tem estação não abre câmara, por isso nunca tem uma sem entrada. A câmara é mantida nivelada em todo o seu comprimento: o leito aberto `villageSubwayPlatformWidth` para cada lado, com piso de `villageSubwayPlatformBlock`, com paredes e teto no revestimento do túnel, iluminada pelos próprios `villageSubwayTunnelLightBlock` e `villageSubwayTunnelLightRun` do túnel, e fechada por paredes de lado a lado nas duas pontas. Da plataforma, um corredor segue até à construção da estação, que sobe até à rua ao lado da estrada, nunca por baixo dela; a construção emerge ao nível da rua mais próxima num raio de oito blocos, o nível que essa rua mantém no solo e não o de qualquer tabuleiro ou rampa erguido sobre ela, ou à altura do solo onde não há rua, e fica de fora quando a cidade é construída onde esse nível está a menos de três blocos acima da plataforma, onde a construção não consegue fazer a subida mesmo crescida, ou onde o seu corredor até à plataforma passaria dos 32 blocos; o registo diz qual. O terreno entre essa rua e a construção é levado à mesma altura, aterrado onde desce e desimpedido por cima, de modo que a estação se entra a partir da estrada. Um banco de `villageSubwayBenchBlock` com braços de `villageSubwayBenchEndBlock`, com `villageSubwayBenchLength` de comprimento, fica na plataforma.

**Construir a estação à mão.** `villageSubwayStation` indica um ficheiro de estrutura usado como estação, que é a forma de um pacote trazer uma forma que alguém construiu em vez de uma descrita nas definições. Constrói-a num mundo, guarda-a com um Bloco de Estrutura (com um tamanho que cubra toda a estação, ar incluído, e com «Incluir entidades» ativado), copia o ficheiro da pasta `generated/<namespace>/structures/` do mundo para a pasta `<namespace>/structures/` do pacote e coloca-a com o pacote. Usa ar, não Vazio Estrutural, onde a estação esteja aberta: os seus blocos são colocados como foram construídos, as células de esponja passam a ser o revestimento do túnel, as suas células de ar são escavadas, e tudo o que estiver nela, uma vagoneta ou um suporte de armadura, vem consigo. É assente a partir do canto do sítio da estação. Uma só construção serve para qualquer profundidade porque o meio dela se repete: `villageSubwayStationFoot` camadas são colocadas uma só vez em baixo, com o piso e a porta para a plataforma, e depois cópias inteiras das `villageSubwayStationRepeat` camadas seguintes empilham-se até a construção chegar à rua. Essa faixa tem de ser uma volta inteira das escadas, senão os lanços não se encontram onde duas cópias se unem. Um corredor com dois blocos de altura segue da porta até à plataforma, voltando ao longo da câmara onde a descida é demasiado longa para ir em linha reta; o terreno por cima da construção é desimpedido oito blocos acima, uma guarda de `villageSubwayRailingBlock` cerca a abertura ao nível da rua e um banco fica ao lado. Uma construção que não possa ser carregada não constrói estação nenhuma e regista um erro; uma estação que a sua construção não consiga levar até à rua fica de fora quando a cidade é planeada, sem câmara, e regista o motivo. A construção traz a sua própria abertura para a rua.

#### Ligações ferroviárias

*aldeias e cidades*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailLinks": true,
    "villageRailLinkLeast": 128,
    "villageRailLinkMost": 1024,
    "villageRailLinkBridgeMost": 96,
    "villageRailLinkTunnelMost": 192,
    "villageRailLinkStation": "both",
    "villageRailLinkStationLength": 16,
    "villageRailLinkPlatformWidth": 3,
    "villageRailLinkPlatformBlock": "minecraft:stone_bricks"
  }
}
```

| Definição                      | Tipo                      | Predefinição | O que faz                                                                                                                                                                                                                 |
| ------------------------------ | ------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | true ou false             | `false`      | `true`: liga cidades vizinhas cujas primeiras linhas se defrontam através de uma fronteira. `false`: não há essas ligações. Precisa de `villageRailLines`, ou de `villageSubwayLines` num pacote sem linhas de superfície |
| `villageRailLinkLeast`         | número inteiro, 0 ou mais | `128`        | A ligação mais curta que é traçada, ramal mais tronco mais ramal, em blocos                                                                                                                                               |
| `villageRailLinkMost`          | número inteiro, 0 ou mais | `1024`       | A ligação mais longa que é traçada, ramal mais tronco mais ramal, em blocos                                                                                                                                               |
| `villageRailLinkBridgeMost`    | número inteiro, 0 ou mais | `96`         | A ponte mais longa de que uma ligação pode precisar. Uma ligação sobre água mais larga ou um desnível mais fundo não é traçada                                                                                            |
| `villageRailLinkTunnelMost`    | número inteiro, 0 ou mais | `192`        | O túnel mais longo de que uma ligação pode precisar onde `villageRailTunnelBlock` fura túneis. Uma ligação que tivesse de furar mais longe não é traçada                                                                  |
| `villageRailLinkStation`       | texto                     | `both`       | A estação em cada ramal imediatamente antes do tronco: `both` coloca uma plataforma de cada lado da linha, `one` uma única plataforma à esquerda de um comboio que chega ao tronco, `none` não constrói nenhuma           |
| `villageRailLinkStationLength` | número inteiro, 0 ou mais | `16`         | Quantas filas de comprimento têm as plataformas da estação. `0` não constrói estações                                                                                                                                     |
| `villageRailLinkPlatformWidth` | número inteiro, 0 ou mais | `3`          | Quantos blocos de largura tem cada plataforma                                                                                                                                                                             |
| `villageRailLinkPlatformBlock` | bloco                     | vazio        | O bloco de que as plataformas são feitas. Vazio usa tijolos de pedra                                                                                                                                                      |

**O que é uma ligação.** As ligações ferroviárias unem cidades vizinhas numa só rede. As cidades são fundadas uma por célula da grelha de cidades (`villageCitySpacing`), e uma ligação segue ao longo da fronteira entre duas células: a primeira linha de cada cidade prolonga-se para lá da sua cauda como um ramal, em linha reta até à fronteira, e encontra um tronco traçado ao longo da fronteira em ângulo reto. O tronco vai de um ramal ao outro e nunca passa de nenhum deles. Precisa de `villageRailLines`, ou de `villageSubwayLines` num pacote sem linhas de superfície, e está desativada por predefinição.

**Que cidades se ligam.** Duas cidades só se ligam quando estão em células vizinhas, as suas primeiras linhas correm no eixo que atravessa a fronteira entre elas, e a ligação inteira, medida de poço a poço ao longo da via, fica entre `villageRailLinkLeast` e `villageRailLinkMost` blocos. Cada parte da decisão é calculada a partir da semente e dos locais das duas cidades, pelo que o resultado é o mesmo seja qual for a cidade ou o chunk criado primeiro. Uma ligação que não pode ser construída por inteiro não é traçada de todo, nunca fica meio construída: uma que precisasse de uma ponte ou de um túnel mais longo do que as definições permitem, passasse do limite do mundo, desse contra uma mansão da floresta, deixasse duas cidades mais próximas do que `structureSeparation` permite, ou levasse uma junção para demasiado perto de um canto das células. Um tronco só é traçado para uma cidade que foi realmente fundada: quando um limite como `structureMost` trava a vizinha, ou ela fica pequena demais para se manter, nem metade do tronco nem o ramal para lá da cauda da própria cidade é construído. As cidades fixadas ligam-se da mesma maneira, uma por célula; uma célula com duas fixações não liga nenhuma. As outras cidades mantêm-se afastadas do ramal e do tronco de uma ligação à medida que crescem, como se mantêm afastadas umas das outras.

**Nivelamento.** Os ramais e os troncos são linhas ferroviárias e são nivelados, com pontes, túneis e cruzamentos exatamente como uma linha de cidade, com `villageRailClimb` e as definições de viaduto e de túnel acima. Onde um ramal encontra o tronco, ambos ficam ao mesmo nível, e a estação ao lado também.

**O entroncamento.** Um ramal junta-se apenas à via próxima do tronco. Essa via é interrompida onde o meio do ramal a encontra, a via esquerda do ramal curva-se para a esquerda para dentro dela e a direita curva-se para a direita, e a via distante segue em frente. Com duas vias, o tronco no alto e o ramal a vir de baixo:

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` é leito e `o` é via. Onde os dois ramais chegariam a poucos blocos um do outro, a primeira linha da segunda cidade desloca-se para ficar alinhada com a primeira, e os dois encontram-se num cruzamento: cada ramal funde-se apenas na sua própria via próxima, exatamente como acima, as duas vias do tronco são interrompidas no centro do ramal, e nenhum carril cruza outro:

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

Um tronco de via única não tem uma segunda via para dar ao outro ramal, por isso uma ligação cujos ramais se encontrariam de frente sobre uma via única não é assente. Com uma via única, a via do ramal curva-se para dentro da via do tronco para a esquerda, e a via do tronco para lá dessa curva termina contra ela. As curvas são definidas com as suas formas fixas, de modo que o carril do vanilla faz a curva onde o entroncamento está desenhado e em mais nenhum sítio.

**Estações.** As últimas filas de um ramal antes do entroncamento são uma estação: plataformas de `villageRailLinkPlatformBlock` niveladas com o carril, com guarda ao longo do bordo exterior usando `villageSubwayRailingBlock`, e um banco de `villageSubwayBenchBlock` a meio de cada plataforma.

**Metros.** Num pacote só com linhas de metro, a ligação leva a primeira linha de metro de uma cidade. A linha sobe do solo em direção ao tronco, com a rampa de `villageSubwayDepth` vezes `villageSubwayClimb` filas de comprimento, e chega à estação e ao entroncamento à superfície; uma cidade deste tipo liga-se apenas por um lado, o da ligação mais curta, e o tronco é uma ferrovia de superfície construída a partir das definições `villageRail`. Onde um ramal não tem espaço para essa rampa e para a sua estação, o tronco desce ao metro: a ligação inteira, ramais e tronco, fica subterrânea a `villageSubwayDepth`, é construída a partir das definições `villageSubway` e encontra-se no mesmo entroncamento, sem estação.

#### Decoração de aldeias

*aldeias e cidades*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| Definição             | Tipo                   | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| --------------------- | ---------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | lista                  | vazio        | Decoração espalhada ao longo das ruas da cidade, como pares nome=peso que indicam worldgen de um pacote, mypack:street_flowers=2. O nome empty é a parte dos pontos deixados vazios, e uma entrada que não esteja escrita nome=peso fica de fora. A cada villageDecorSpacing blocos de berma de cada lado de uma rua, três por predefinição, sorteia-se a lista, no solo ali por mais alto que esteja, mas não num túnel, debaixo de uma parcela, numa praça nem a menos de dois blocos de uma porta. Vazio não espalha nada |
| `villageDecorSpacing` | número inteiro, 1 a 16 | `3`          | O intervalo entre os pontos de decoração ao longo de cada lado de uma rua, em blocos. Limitado entre 1 e 16. Um modelo mais largo do que o espaçamento pode apertar o vizinho                                                                                                                                                                                                                                                                                                                                                |

### Estruturas

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureSpacing": ["temples=24", "monuments=40", "mineshafts=200"],
    "structureSeparation": ["monuments=12"],
    "structureMost": ["villages=100"],
    "structureSpawners": ["dungeons=minecraft:zombie,minecraft:husk"],
    "structureMinDistanceFromSpawn": ["strongholds=1000"],
    "structureBiomes": ["temples=minecraft:desert,SANDY"],
    "structureBiomesAreBlacklist": ["temples=false"],
    "structureSpawns": ["temples=minecraft:witch:1:1:1", "monuments="],
    "structureAt": ["villages=1000,-500"],
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"],
    "terrainAdaptation": true,
    "villagePieces": ["mypack:smithy", "minecraft:village/plains/houses/plains_small_house_1"],
    "villagePiecesAreBlacklist": true,
    "villageBlocks": ["minecraft:cobblestone=mypack:ruby_brick", "minecraft:cobblestone=minecraft:mossy_cobblestone,20", "minecraft:oak_planks=minecraft:sandstone,100,under=minecraft:sand"]
  }
}
```

`control.structures` decide este grupo. Estruturas vanilla desativadas, o seu espaçamento, separação, distância ao spawn, biomas, spawns, fixações e adaptação do terreno.

| Definição                       | Tipo                                           | Predefinição                                                                     | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ------------------------------- | ---------------------------------------------- | -------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | lista                                          | vazio                                                                            | A distância a que as estruturas vanilla são semeadas, em chunks, como entradas estrutura=chunks: os nomes da 1.12.2 temples, monuments, mansions, mineshafts, strongholds, netherbridges, endcities e villages, ou qualquer id de conjunto de estruturas, como pillager_outposts. Em mineshafts o número é um chunk em tantos; em strongholds é a distância entre anéis. As fortalezas do Nether mantêm a sua própria grelha, que o espaçamento de netherbridges não alcança                                                                                                                                                                                                                                                                                                                                                                                    |
| `structureSeparation`           | lista                                          | vazio                                                                            | A menor distância permitida entre duas de uma estrutura, em chunks, como entradas estrutura=chunks; em strongholds é a dispersão do anel. Temples, mineshafts e netherbridges mantêm a sua própria separação, que isto não alcança. Em monuments, uma separação igual ao espaçamento é reduzida a uma unidade abaixo do espaçamento, e o registo avisa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `structureMost`                 | lista                                          | vazio                                                                            | O máximo de aldeias que uma dimensão pode ter, como villages=contagem (por exemplo villages=100); as outras estruturas não têm limite: depois de fundadas tantas, nenhum chunk funda outra, exceto os chunks fixados com structureAt. 0 ou uma entrada ausente não define limite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `structureSpawners`             | lista de `structure=entity`                    | vazio                                                                            | O que o gerador de criaturas dentro de uma estrutura vanilla gera, separado por vírgulas para uma escolha aleatória por gerador de criaturas. Os quatro que colocam um são dungeons, mineshafts, fortalezas do Nether e strongholds                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `structureMinDistanceFromSpawn` | lista                                          | vazio                                                                            | A que distância do spawn do mundo começa uma estrutura, em blocos, como entradas estrutura=blocos. Medida a partir do ponto de spawn do mundo; enquanto um mundo novo ainda está a escolher o seu, a partir do worldSpawn do pacote, quando definido, ou da origem do mundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `structureBiomes`               | lista                                          | vazio                                                                            | Onde uma estrutura pode gerar-se, como entradas estrutura=bioma,bioma com ids de biomas, os nomes que o jogo mostra, como Floresta de Bétulas, nomes vanilla simples, como desert, ou tipos de bioma, como SANDY                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `structureBiomesAreBlacklist`   | lista de `structure=true` ou `structure=false` | vazio                                                                            | O sentido da lista de biomas de cada estrutura                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `structureSpawns`               | lista                                          | vazio                                                                            | Os mobs que uma estrutura gera seja qual for o bioma, como entradas estrutura=namespace:entidade:peso:mínimo:máximo, separadas por vírgulas. A lista substitui por inteiro a lista de mobs da própria estrutura, seja de que tipo for cada mob; uma lista vazia depois do = não gera nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `structureAt`                   | lista de `structure=x,z`                       | vazio                                                                            | Fixa uma estrutura num ponto exato. Ver [Estruturas em locais exatos](07-generating-the-world.md#estruturas-em-locais-exatos)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `structureAdaptation`           | lista                                          | mansions `beard_thin`; todas as outras estruturas mantêm a sua adaptação vanilla | Como o terreno se adapta a uma estrutura, como entradas estrutura=modo com os modos none, bury, beard_thin, beard_box e encapsulate                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `terrainAdaptation`             | booleano                                       | `false`                                                                          | `true`: coloca as ruas de cidade próprias do RDPL, assentes no terreno em vez de sobre estacas em cada depressão, e lê com elas as opções villagePath e villageRail. Altera o terreno, pelo que um mundo criado com isto a `true` difere de um criado sem isso. As cidades são semeadas conforme villageCitySpacing define, e a 0 não há nenhuma. `false`: as ruas assentam sobre estacas em cada depressão, e o terreno fica como está                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePieces`                 | lista                                          | vazio                                                                            | Parcelas de aldeia indicadas aqui, uma por linha, pelo id completo de um ficheiro de villages como mypack:smithy, pelo nome simples, ou pelo nome da estrutura que uma parcela de modelo constrói. Enquanto villagePiecesAreBlacklist estiver a `true`, uma estrutura indicada aqui fica também vazia onde quer que o jogo a carregue, incluindo as casas de aldeia do próprio jogo, como minecraft:village/plains/houses/plains_small_house_1                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePiecesAreBlacklist`     | booleano                                       | `true`                                                                           | `true`: as parcelas em villagePieces ficam bloqueadas. `false`: só essas parcelas são construídas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villageBlocks`                 | lista                                          | vazio                                                                            | Blocos com que as parcelas de aldeia são construídas, como pares original=substituto, minecraft:cobblestone=mypack:ruby_brick. Cada lado pode levar um estado entre parênteses retos, com o qual o original tem então de coincidir exatamente. Um par pode acrescentar uma probabilidade em 100, minecraft:cobblestone=minecraft:mossy_cobblestone,20, calculada a partir da semente do mundo no sítio onde o bloco é colocado, at=bloco para valer só onde esse bloco está, e under=bloco só por cima dele. Os pares sem probabilidade nem condição aplicam-se primeiro, de modo que um par condicional pode desgastar o resultado deles. Rege as quintas e as casas de aldeia do próprio jogo que uma cidade constrói; as ruas, os poços, os candeeiros e as estruturas das tuas parcelas de modelo nunca são regidos. Vazio deixa cada bloco como é colocado |

### Spawn

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "surfaceDayMonsterRate": 0.0,
    "surfaceNightMonsterRate": 1.0,
    "undergroundDayMonsterRate": 1.0,
    "undergroundNightMonsterRate": 1.0,
    "monsterCap": 40,
    "creatureCap": 10,
    "ambientCap": 15,
    "waterCreatureCap": 5,
    "monsterSpawnLight": 0,
    "skyAnimals": true,
    "threatItems": ["minecraft:diamond_sword=5,1", "minecraft:diamond=1,16,batch"],
    "threatLevels": [10, 25, 50],
    "threatMost": -1,
    "threatSpawnRate": 2.0,
    "threatNotice": 16.0,
    "threatSays": ["1=Something out there has taken notice of you.", "0=The world loses interest in you."]
  }
}
```

`control.spawning` decide este grupo. Limites de spawn de mobs, taxas de spawn de hostis e o limite de luz.

| Definição                     | Tipo                        | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ----------------------------- | --------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surfaceDayMonsterRate`       | número decimal, 0.0 a 4.0   | `1.0`        | Multiplicador do spawn de hostis à superfície durante o dia, sendo `1.0` o vanilla, de modo que o spawn à superfície à luz do dia possa ser desligado sem tocar nas cavernas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `surfaceNightMonsterRate`     | número decimal, 0.0 a 4.0   | `1.0`        | O mesmo para a superfície à noite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `undergroundDayMonsterRate`   | número decimal, 0.0 a 4.0   | `1.0`        | O mesmo no subsolo durante o dia                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `undergroundNightMonsterRate` | número decimal, 0.0 a 4.0   | `1.0`        | O mesmo no subsolo à noite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `monsterCap`                  | número inteiro, -1 a 1000   | `-1`         | Quantos hostis podem estar carregados ao mesmo tempo. O vanilla é 70, e `-1` não lhe toca                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `creatureCap`                 | número inteiro, -1 a 1000   | `-1`         | O mesmo para animais passivos. O vanilla é 10                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `ambientCap`                  | número inteiro, -1 a 1000   | `-1`         | O mesmo para morcegos e semelhantes. O vanilla é 15                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `waterCreatureCap`            | número inteiro, -1 a 1000   | `-1`         | O mesmo para lulas. O vanilla é 5                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `monsterSpawnLight`           | número inteiro, -1 a 15     | `-1`         | A luz de bloco mais forte em que um mob hostil ainda pode fazer spawn, além das verificações do vanilla. -1 mantém apenas a regra do vanilla. Os geradores de criaturas não são afetados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `skyAnimals`                  | booleano                    | `true`       | `true`: os mobs que não são monstros fazem spawn naturalmente na terra do céu acima do terreno vanilla, sobretudo nas ilhas flutuantes. `false` mantém animais, morcegos e todos os outros mobs que não são monstros no solo em baixo. Os geradores de criaturas não são afetados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `threatItems`                 | lista                       | vazio        | Itens que aumentam o nível de ameaça de um jogador, como entradas item=nível,quantidade com um ,each ou ,batch opcional no fim, por exemplo minecraft:diamond_sword=5,1 ou minecraft:diamond=1,16,batch. Each, a predefinição, soma o nível por cada um que se tenha, contando no máximo a quantidade deles; batch soma o nível uma vez por cada conjunto completo de quantidade que se tenha. Uma quantidade acima do tamanho da pilha do item é cortada ao tamanho da pilha. Qualquer entidade carregada que tenha itens é um portador: o inventário principal, a armadura e a mão secundária de um jogador, uma pilha largada, qualquer coisa com inventário de itens, como uma mula com baú ou uma vagoneta com baú, e os itens segurados e a armadura de outros mobs. Vazio desliga o nível de ameaça. |
| `threatLevels`                | lista                       | vazio        | As pontuações que entram em cada faixa, por ordem crescente, de modo que `10, 25, 50` faz três faixas. Vazio desliga o nível de ameaça                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `threatMost`                  | número inteiro, -1 a 100000 | `-1`         | Limita a pontuação. `-1` deixa-a sem limite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `threatSpawnRate`             | número decimal, 0.0 a 8.0   | `1.0`        | Multiplica o spawn de hostis num raio de 128 blocos de um portador na faixa mais alta, além das outras taxas, com as faixas mais baixas a receber uma parte proporcional                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `threatNotice`                | número decimal, 0.0 a 64.0  | `0.0`        | A quantos blocos mais longe os mobs hostis, incluindo os do vanilla, veem um portador na faixa mais alta, de novo repartido pelas faixas mais baixas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `threatSays`                  | lista de `band=message`     | vazio        | As linhas mostradas a amarelo quando a faixa do próprio jogador muda, sendo a faixa `0` a linha para quando volta a descer abaixo da primeira faixa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |

### Rocha-mãe

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "flatBedrock": true,
    "flatBedrockDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "flatBedrockDimensionsAreBlacklist": false,
    "bedrockLayers": 1,
    "flatBedrockBiomes": ["minecraft:plains"],
    "flatBedrockBiomesAreBlacklist": true,
    "flatBedrockRoof": true,
    "flatBedrockFiller": "minecraft:cobblestone",
    "flatBedrockFillers": ["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"],
    "flatBedrockBiomeTypes": ["minecraft:is_ocean"],
    "flatBedrockRetrogen": true,
    "flatBedrockRetrogenKey": "0001"
  }
}
```

`control.bedrock` decide este grupo. Rocha-mãe plana e as suas listas de dimensões e biomas.

| Definição                           | Tipo                       | Predefinição                                                                             | O que faz                                                                                                                                                                                                                                    |
| ----------------------------------- | -------------------------- | ---------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | booleano                   | `false`                                                                                  | `true`: substitui a rocha-mãe irregular no fundo do mundo por camadas planas. Só chunks novos, a menos que `flatBedrockRetrogen` esteja a `true`. `false`: a rocha-mãe fica irregular                                                        |
| `flatBedrockDimensions`             | lista                      | `["minecraft:overworld"]`                                                                | As dimensões em que se aplana, por id. Vazio significa todas. Uma dimensão que outro mod define num ficheiro de dimensão também funciona por id; uma criada em código regista um aviso e é deixada em paz                                    |
| `flatBedrockDimensionsAreBlacklist` | booleano                   | `false`                                                                                  | `true`: o aplanamento ignora as dimensões listadas. `false`: aplica-se só a elas                                                                                                                                                             |
| `bedrockLayers`                     | número inteiro, 1 a 5      | `1`                                                                                      | Quantas camadas de rocha-mãe ficam                                                                                                                                                                                                           |
| `flatBedrockBiomes`                 | lista de nomes de biomas   | vazio                                                                                    | Os biomas em que se aplana, por nome visível ou de registo. Vazio significa todos os biomas                                                                                                                                                  |
| `flatBedrockBiomesAreBlacklist`     | booleano                   | `false`                                                                                  | `true`: o aplanamento ignora os biomas listados. `false`: aplica-se só a eles                                                                                                                                                                |
| `flatBedrockRoof`                   | booleano                   | `false`                                                                                  | `true`: aplana também o teto de rocha-mãe, onde uma dimensão o tem, como o teto do Nether. `false`: o teto fica como está                                                                                                                    |
| `flatBedrockFiller`                 | bloco                      | vazio                                                                                    | O que substitui a rocha-mãe retirada. Vazio escolhe por dimensão: pedra, netherrack, pedra do End                                                                                                                                            |
| `flatBedrockFillers`                | lista de `dimension=block` | `["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"]` | Um enchimento por dimensão, que substitui `flatBedrockFiller` para as dimensões indicadas                                                                                                                                                    |
| `flatBedrockBiomeTypes`             | lista                      | vazio                                                                                    | Tipos de bioma em que se aplana a rocha-mãe, a par de flatBedrockBiomes, por tag de bioma como minecraft:is_ocean ou por nome de tipo da 1.12.2 como OCEAN. flatBedrockBiomesAreBlacklist também os abrange                                  |
| `flatBedrockRetrogen`               | booleano                   | `false`                                                                                  | `true`: aplana também a rocha-mãe dos chunks que já existem. Cada chunk é feito uma vez e fica a sabê-lo, e não pode ser desfeito: o padrão original não fica registado em lado nenhum. `false`: os chunks existentes mantêm a sua rocha-mãe |
| `flatBedrockRetrogenKey`            | texto                      | `0000`                                                                                   | Altera-o para tornar todos os chunks outra vez elegíveis para o aplanamento da rocha-mãe                                                                                                                                                     |

### Ticks lentos ao longe

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "slowDistantEntities": true,
    "slowedKinds": ["items", "experience", "projectiles"],
    "slowDistance": 192,
    "slowRate": 4,
    "neverSlowed": ["minecraft:armor_stand"],
    "slowRecheck": 20
  }
}
```

`control.entities` decide este grupo. O ritmo mais lento das entidades longe de todos os jogadores.

| Definição             | Tipo                      | Predefinição              | O que faz                                                                                                                                                                                                                                                                                                                                                                                             |
| --------------------- | ------------------------- | ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | booleano                  | `true`                    | `true`: faz tick das entidades longe de todos os jogadores com menos frequência. Nada fica alguma vez sem tick, apenas com tick a um ritmo mais lento. `false`: cada entidade faz tick à velocidade normal                                                                                                                                                                                            |
| `slowedKinds`         | lista                     | `["items", "experience"]` | Que tipos recebem menos ticks: items, experience, projectiles, sendo estes últimos flechas, tridentes, bolas de neve, ovos, poções, frascos de encantamento e pérolas de ender lançados, e o cuspo da lama. Tudo o que pensa por si é sempre abrandado, sem ser indicado aqui: escolhe o que fazer a seguir com menos frequência, e continua a mover-se a cada tick. As máquinas nunca são abrandadas |
| `slowDistance`        | número inteiro, 64 a 4096 | `192`                     | A que distância do jogador mais próximo, em blocos, antes de um chunk ser abrandado. O jogo deixa de informar um jogador sobre a maioria das entidades para lá de 64, pelo que nada abaixo disso                                                                                                                                                                                                      |
| `slowRate`            | número inteiro, 1 a 20    | `4`                       | Um tick em cada tantos é dado a um chunk abrandado. 1 não abranda nada, 20 é uma vez por segundo                                                                                                                                                                                                                                                                                                      |
| `neverSlowed`         | lista                     | vazio                     | Entidades deixadas em paz por mais longe que estejam, como namespace:name                                                                                                                                                                                                                                                                                                                             |
| `slowRecheck`         | número inteiro, 1 a 100   | `20`                      | Com que frequência, em ticks, a distância ao jogador mais próximo é calculada de novo. Cada jogador conta por si, pelo que alguém sozinho e longe continua a ter o seu próprio espaço sossegado à volta                                                                                                                                                                                               |

### Terreno, retenções e o que o mod diz

*o que faz cada grupo*

`control.chunks` decide este grupo. O raio de chunks de spawn, a pré-geração, o retrogen e a reposição, as linhas de boas-vindas, o cartão de mensagens e os toasts do jogo.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "retrogen": false,
    "adoptExistingChunks": false,
    "saysCard": true,
    "saysIcon": "minecraft:compass",
    "saysColor": "1E2630",
    "saysImage": "rubyworld:textures/gui/card.png",
    "saysBackground": true,
    "saysFont": "rubyworld:runes",
    "toasts": true,
    "hiddenToasts": ["periodic_notification"],
    "pregenOnNewWorld": 63,
    "pregenToBorder": false,
    "pregenAllDimensions": false,
    "pregenResume": true,
    "pregenChunksInFlight": 32,
    "pregenBackup": false,
    "resetClearsEntities": true,
    "resetClearsScores": true,
    "resetClearsInventory": false,
    "resetClearsExperience": false,
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["minecraft:overworld=64"],
    "welcomeSays": ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"],
    "pregenDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "pregenDimensionsWhenEntered": ["minecraft:the_end"],
    "pregenRunningSays": "Building your world, %d%% done",
    "pregenFinishedSays": "Your world is ready",
    "pregenStoppedSays": "World building stopped",
    "pregenSpectatingSays": "Spectating until the world is ready",
    "pregenLogo": "center",
    "pregenBackupSays": "Pack requested world backup",
    "resetSays": "Pack requested map reset",
    "resetSendsTo": "spawn",
    "resetRuns": "rubyworld:rebuild_arena"
  }
}
```

`config/resourcedatapackloader-common.toml`

```toml
[worldgen]
retrogen = false
adoptExistingChunks = false

[chunks]
saysCard = true
saysIcon = "minecraft:compass"
saysColor = "1E2630"
saysImage = "rubyworld:textures/gui/card.png"
saysBackground = true
saysFont = "rubyworld:runes"
toasts = true
hiddenToasts = ["periodic_notification"]
pregenOnNewWorld = 63
pregenToBorder = false
pregenAllDimensions = false
pregenResume = true
pregenChunksInFlight = 32
pregenBackup = false
resetClearsEntities = true
resetClearsScores = true
resetClearsInventory = false
resetClearsExperience = false
spawnChunkRadius = 128
spawnChunkRadii = ["minecraft:overworld=64"]
welcomeSays = ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"]
pregenBorderLimit = 8192
pregenDimensions = ["minecraft:overworld", "minecraft:the_nether"]
pregenDimensionsWhenEntered = ["minecraft:the_end"]
pregenRunningSays = "Building your world, %d%% done"
pregenFinishedSays = "Your world is ready"
pregenStoppedSays = "World building stopped"
pregenSpectatingSays = "Spectating until the world is ready"
pregenLogo = "center"
pregenBackupSays = "Pack requested world backup"
resetSays = "Pack requested map reset"
resetSendsTo = "spawn"
resetRuns = "rubyworld:rebuild_arena"
```

| Definição                     | Tipo                        | Predefinição                             | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ----------------------------- | --------------------------- | ---------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `retrogen`                    | booleano                    | `false`                                  | `true`: atualiza os chunks existentes com as entradas de worldgen com \"retrogen\": true. `false`: os chunks que já existem são deixados em paz. Os chunks são marcados à medida que são gerados em qualquer dos casos, pelo que pôr isto a `true` mais tarde só toca nos chunks mais antigos do que o pacote                                                                                                                                                                                                                                                                                                                                    |
| `adoptExistingChunks`         | booleano                    | `false`                                  | `true`: trata os chunks que já existem como se este pacote os tivesse gerado, marcando-os em vez de os deixar para retrogen. `false`: são deixados para retrogen. Põe isto a `true` ao substituir um mod que já gerou o mesmo minério, para que o retrogen nunca o duplique. As entradas de worldgen acrescentadas mais tarde continuam a fazer retrogen para dentro deles                                                                                                                                                                                                                                                                       |
| `saysCard`                    | booleano                    | `false`                                  | `true`: mostra as linhas que este mod diz, as boas-vindas, a nota de criação de terreno que um jogador que entra a meio da execução recebe e o fim da execução (o progresso em curso fica na barra de ação), e as linhas de ameaça, como um cartão no canto inferior direito em vez de no chat. O cartão desliza para dentro, fica oito segundos e desvanece, e aparece também por cima de um ecrã aberto. `false`: ficam no chat                                                                                                                                                                                                                |
| `saysIcon`                    | texto                       | vazio                                    | Um item desenhado no cartão, por exemplo minecraft:compass. Vazio não desenha nenhum                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `saysColor`                   | texto                       | vazio                                    | A cor de fundo do cartão em hexadecimal, por exemplo 1E2630. Vazio usa um cinzento-ardósia escuro                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `saysImage`                   | texto                       | vazio                                    | Um PNG dos recursos de cliente do pacote esticado sobre o cartão como fundo, por exemplo rubyworld:textures/gui/card.png, desenhado por cima da cor. Vazio não desenha nenhum                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `saysBackground`              | booleano                    | `true`                                   | `true`: desenha o painel do cartão, o contorno e a faixa de cor, e o fundo escuro por trás das boas-vindas e das notas de retenção. `false` deixa só o texto, que mantém a sombra, e saysImage se estiver definido                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `saysFont`                    | texto                       | vazio                                    | Um tipo de letra para o texto do cartão, indicado como namespace:name, por exemplo rubyworld:runes para o assets/rubyworld/font/runes.json do pacote. Vazio usa o tipo de letra do RDPL                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `toasts`                      | booleano                    | `false`                                  | `true`: mostra os toasts do jogo, as janelas no canto superior direito para progressos, receitas desbloqueadas, dicas do tutorial e avisos do sistema, incluindo os toasts de outros mods. `false`: não mostra nenhum. Tem efeito no próximo mundo ou servidor em que entrares. Um modelo de mundo pode listar os tipos a mostrar em vez disso                                                                                                                                                                                                                                                                                                   |
| `hiddenToasts`                | lista                       | `["unsecure_server_warning"]`            | Toasts que nunca são mostrados, mesmo quando `toasts` mostra o seu tipo. Um toast de sistema é indicado pelo seu id em minúsculas e qualquer outro toast pelo nome completo da classe, também os de mods. A lista do servidor chega a cada jogador quando entra, e `unsecure_server_warning` aparece antes de a lista chegar, por isso a lista de cada jogador decide esse aviso. Tem efeito no próximo mundo ou servidor em que entrares. Um modelo de mundo define a mesma lista como `hiddenToasts`                                                                                                                                           |
| `pregenOnNewWorld`            | número inteiro, 0 a 8192    | `0`                                      | Até que distância à volta do spawn, em chunks, um mundo tem o seu terreno criado antes de alguém o jogar. O jogo cria 12 chunks à volta do spawn por si, pelo que 12 é o mínimo e 0 significa esse mínimo e não nada: o terreno que o jogo ia criar de qualquer modo é adotado e iluminado numa passagem organizada em vez de chegar a conta-gotas. Aumenta-o para chegar mais longe do que o jogo                                                                                                                                                                                                                                               |
| `pregenToBorder`              | booleano                    | `false`                                  | `true`: um mundo novo tem o seu terreno criado até ao limite do mundo em vez de um número fixo de chunks, centrado no limite e não no spawn. Um mundo cujo limite nunca foi aproximado não tem limite a alcançar e é ignorado. `false`: é criado um número fixo de chunks, centrado no spawn                                                                                                                                                                                                                                                                                                                                                     |
| `pregenAllDimensions`         | booleano                    | `false`                                  | `true`: cria o terreno de todas as dimensões que o servidor tem, incluindo as de mods, primeiro a Superfície e as restantes por ordem de id, em vez de só as de pregenDimensions. As indicadas em pregenDimensionsWhenEntered continuam a ficar para o primeiro visitante. `false`: só as dimensões em pregenDimensions são criadas                                                                                                                                                                                                                                                                                                              |
| `pregenResume`                | booleano                    | `false`                                  | `true`: uma execução que foi parada ou interrompida retoma de onde ficou da próxima vez que o mundo for carregado, em vez de recomeçar. `false`: a execução recomeça do zero                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `pregenChunksInFlight`        | número inteiro, 1 a 512     | `32`                                     | Quantos chunks uma execução de criação de terreno pede ao jogo de uma vez. Mais mantém as threads de geração mais ocupadas e o servidor menos responsivo para quem está retido a assistir                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `pregenBackup`                | booleano                    | `false`                                  | `true`: copia o mundo para uma cópia de segurança intacta quando a pré-geração termina, enquanto os jogadores ainda estão retidos. A cópia é o que uma reposição restauraria, e uma cópia cujos pacotes já não coincidem é deitada fora e refeita. `false`: nenhuma cópia é feita                                                                                                                                                                                                                                                                                                                                                                |
| `resetClearsEntities`         | booleano                    | `true`                                   | `true`: remove todas as entidades que não sejam jogadores quando o mapa é reposto. `false`: as entidades ficam como estão                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `resetClearsScores`           | booleano                    | `true`                                   | `true`: repõe a zero todos os objetivos que o pacote mantém quando o mapa é reposto, de modo que um novo jogo começa do zero. As equipas em si são mantidas. `false`: as pontuações transitam para o jogo seguinte                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `resetClearsInventory`        | booleano                    | `false`                                  | `true`: esvazia o inventário de todos os jogadores, armadura e mão secundária incluídas, quando o mapa é reposto. `false`: os inventários são mantidos                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `resetClearsExperience`       | booleano                    | `false`                                  | `true`: repõe a experiência de todos os jogadores ao nível zero quando o mapa é reposto. `false`: a experiência é mantida                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `spawnChunkRadius`            | número inteiro, 0 a 1024    | `128`                                    | A que distância do ponto de spawn, em blocos, os chunks são mantidos carregados haja ou não um jogador lá, arredondado para chunks inteiros como (blocos + 8) / 16 para cada lado, pelo que 128 mantém 8 chunks para cada lado. Quando um mundo arranca, a Superfície prepara um quadrado 4 chunks mais largo para cada lado antes de o servidor estar pronto, 25 por 25 chunks a 128. 0 não prepara nem mantém nenhum, pelo que a área de spawn é descarregada como qualquer outra. O RDPL mantém os chunks com os seus próprios tickets, pelo que na 1.21.1 a regra de jogo spawnChunkRadius não faz nada enquanto esta chave estiver em vigor |
| `spawnChunkRadii`             | lista                       | vazio                                    | Um raio para a Superfície escrito como dimension=blocos, como em minecraft:overworld=64, que substitui spawnChunkRadius. Só a Superfície tem chunks de spawn, pelo que uma entrada para qualquer outra dimensão não altera nada                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `welcomeSays`                 | lista                       | `[WELCOME]`                              | Linhas de boas-vindas, mostradas a verde em cada início de sessão e depois da pré-geração. Uma entrada simples é a linha para todo o lado; uma entrada dimension=mensagem substitui-a para essa dimensão e dá também as boas-vindas a cada chegada aí, por exemplo minecraft:the_nether=Welcome to the Nether!. Uma mensagem vazia depois do = silencia essa dimensão; uma lista vazia não mostra nada. Deixado nesta predefinição, fala o idioma de cada jogador                                                                                                                                                                                |
| `pregenBorderLimit`           | número inteiro, 1 a 1875000 | `8192`                                   | O ponto mais distante a que um limite pode chegar, em chunks para cada lado, antes de a criação de terreno até ele ser recusada. Serve para impedir que um erro corra durante semanas, não para ser aumentado, e um pacote não o pode definir. Um quadrado de 8192 tem 268 milhões de chunks **Só na config.**                                                                                                                                                                                                                                                                                                                                   |
| `pregenDimensions`            | lista                       | `["minecraft:overworld"]`                | Em que dimensões um mundo novo tem o seu terreno criado, por id, pela ordem indicada, uma após a outra                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `pregenDimensionsWhenEntered` | lista                       | vazio                                    | Dimensões cujo terreno é criado não de início mas na primeira vez que alguém lá põe os pés, com o mesmo alcance, retendo todos da mesma maneira até estar concluído. Uma indicada aqui e em pregenDimensions é simplesmente criada de início                                                                                                                                                                                                                                                                                                                                                                                                     |
| `pregenRunningSays`           | texto                       | `World pregeneration running, %d%% done` | A mensagem de progresso que os jogadores veem enquanto o mundo é gerado, em que %d é a percentagem e um segundo %s a dimensão. Vazio não lhes diz nada. Deixado nesta predefinição, fala o idioma de cada jogador                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `pregenFinishedSays`          | texto                       | `World pregeneration finished`           | A mensagem que os jogadores veem quando a geração termina. Vazio não lhes diz nada. Deixado nesta predefinição, fala o idioma de cada jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `pregenStoppedSays`           | texto                       | `World pregeneration stopped`            | A mensagem que os jogadores veem quando a geração é parada antes do fim. Vazio não lhes diz nada. Deixado nesta predefinição, fala o idioma de cada jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `pregenSpectatingSays`        | texto                       | `Spectating until the world is ready`    | A mensagem a meio do ecrã que os jogadores veem enquanto estão retidos em modo espectador durante a geração do mundo. Vazio não mostra nada. Deixado nesta predefinição, fala o idioma de cada jogador                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `pregenLogo`                  | texto                       | `center`                                 | Onde fica o logótipo quando a pré-geração termina: left, center ou right, acima do texto a meio do ecrã. É sempre mostrado; uma palavra desconhecida é lida como center                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `pregenBackupSays`            | texto                       | `Pack requested world backup`            | A mensagem a meio do ecrã que os jogadores veem enquanto essa cópia de segurança é feita. Vazio não mostra nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `resetSays`                   | texto                       | `Pack requested map reset`               | A linha a meio do ecrã que os jogadores veem enquanto /rdpl reset repõe o mapa. Vazio repõe em silêncio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `resetSendsTo`                | texto                       | `spawn`                                  | Para onde os jogadores são levados por uma reposição: spawn, uma posição como x,y,z, ou dimension:x,y,z para os enviar para outro mundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `resetRuns`                   | texto                       | vazio                                    | Uma função executada depois de uma reposição ter limpo o mapa, indicada como namespace:path. Vazio não executa nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |

### Mundo vazio

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "voidWorld": true,
    "voidWorldDimensions": ["minecraft:overworld"],
    "voidWorldDimensionsAreBlacklist": false,
    "voidPlatformBlock": "minecraft:stone",
    "voidPlatformHeight": 64,
    "voidPlatformSize": 5
  }
}
```

`control.voidWorld` decide este grupo. A geração de mundo vazio e a sua plataforma.

| Definição                         | Tipo                         | Predefinição              | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| --------------------------------- | ---------------------------- | ------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | booleano                     | `false`                   | `true`: gera as dimensões listadas como espaço vazio com uma plataforma no ponto de spawn e nada vivo, através da predefinição gerada para as três do vanilla e através dos ficheiros de dimensão próprios de um pacote; qualquer outra dimensão listada é esvaziada à medida que o seu terreno é criado. A escolha fica guardada com o mundo quando é criado, pelo que pô-la a `true` ou a `false` mais tarde deixa um mundo existente como estava. `false`: as dimensões são geradas como habitualmente |
| `voidWorldDimensions`             | lista                        | `["minecraft:overworld"]` | Que dimensões se tornam vazias, por id. Vazio significa nenhuma, ou todas as dimensões quando voidWorldDimensionsAreBlacklist está a `true`. Uma dimensão que outro mod define num ficheiro de dimensão também funciona por id, através de uma substituição gerada desse ficheiro; uma criada em código regista um aviso e é deixada em paz                                                                                                                                                               |
| `voidWorldDimensionsAreBlacklist` | booleano                     | `false`                   | `true`: as dimensões listadas são as que são deixadas em paz. `false`: só as dimensões listadas ficam vazias                                                                                                                                                                                                                                                                                                                                                                                              |
| `voidPlatformBlock`               | bloco                        | `minecraft:stone`         | Do que é feita a plataforma                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `voidPlatformHeight`              | número inteiro, -2032 a 2031 | `64`                      | O y a que fica a plataforma do mundo vazio                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `voidPlatformSize`                | número inteiro, 1 ou mais    | `9`                       | Que largura tem a plataforma, arredondada para baixo para um número ímpar, de modo que fique centrada no spawn                                                                                                                                                                                                                                                                                                                                                                                            |
| `voidWorld`                       | texto                        | `default`                 | Geração de mundo vazio e a sua plataforma [default\|global\|off]                                                                                                                                                                                                                                                                                                                                                                                                                                          |

### O dragão

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| Definição     | Tipo     | Predefinição | O que faz                                                                                                                                                                                                                       |
| ------------- | -------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | booleano | `true`       | `true`: se tudo isto acontece de todo: o dragão, a sua barra, os cristais, a fonte em que ele está, e o renascimento que um jogador iniciaria com cristais do End. Pertence ao grupo `structures`. `false`: nada disto acontece |

`dragonFight` pertence ao grupo `structures` e decide se tudo isto acontece de todo: o dragão, a sua barra, os cristais, a fonte em que ele está, e o renascimento que um jogador iniciaria com cristais do End. Um End esvaziado deixa-o de fora a menos que um pacote o peça, e um End normal tem-no a menos que um pacote diga o contrário, por isso vale a pena definir `dragonFight` nos dois sentidos.

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](08-game-modes.md) · [Seguinte →](09-control-2.md)
