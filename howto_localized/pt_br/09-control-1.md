[Índice](../../HOWTO.md#português-brasil) · [← Anterior](08-game-modes.md) · [Próximo →](09-control-2.md)

# Controle

## Scripts

Um script só roda quando um JSON do pack o nomeia. Use `scriptFile` para um arquivo `.js` do pack, ou `script` para JavaScript escrito inline no JSON. Um arquivo `.js` que nenhum JSON nomeia nunca roda.

Os scripts são JavaScript ES6. O RDPL os executa em modo interpretado, no motor Rhino embutido no mod.

Esta seção começa com um passo a passo de um script funcionando. A referência vem depois: os eventos, o objeto `rdpl`, os valores que um script recebe, quais partes do JavaScript funcionam e para onde vão os erros.

### Ligando os scripts

Um pack que tenha um arquivo `scripts/events/*.json` com uma entrada válida roda os seus scripts assim que o pack carrega, e `/rdplserver reload` os carrega de novo.

Nenhuma opção de configuração desliga scripts de evento, scripts de item ou o `rdpl`, e o log nunca diz que um script foi pulado porque os scripts estão desligados.

Scripts de registro são a única exceção. Eles rodam enquanto o jogo carrega, então precisam que a categoria `content` tenha `load` ligado (o padrão) e `vanillaClients` desligado (o padrão). Com qualquer um dos dois alterado, scripts de registro nunca rodam, e nenhuma linha avisa isso. Com `load` ligado e `vanillaClients` desligado, uma entrada cujo registro nenhum mod fornece é registrada no log como `no mod provides the registry '<name>', ignoring it`.

Um script instalado que não faz nada nunca é desligado por isso: confira o JSON do pack e o log (veja [Onde vão os erros](#onde-vão-os-erros)).

### Seu primeiro script

Este pack informa o que um baú continha. Quando um jogador quebra um baú, a barra de ação mostra quantas barras de ouro havia dentro. O pack é um zip em `rdploader/`, com esta estrutura:

```
ShrineScripts.zip
  pack.mcmeta
  data/shrine/scripts/events/break_chest.json
  data/shrine/scripts/chest_broken.js
```

`pack.mcmeta` é o usual:

```json
{
  "pack": {
    "pack_format": 15,
    "description": "My first script"
  }
}
```

`data/shrine/scripts/events/break_chest.json` nomeia o evento, filtra para baús e aponta para o arquivo de script:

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

O script recebe `pos` (a posição do bloco quebrado) e `rdpl` porque `block_break` os entrega, como lista a tabela de tipos de evento. `rdpl.world.scanAt` conta as barras de ouro no contêiner naquela posição, e `rdpl.actionbar` mostra o texto ao jogador que quebrou o bloco.

Para testar:

1. Coloque o zip em `rdploader/` e inicie um mundo, ou rode `/rdplserver reload` em um mundo que já está aberto.
2. Coloque um baú, ponha algumas barras de ouro nele e quebre-o.
3. A barra de ação mostra `Chest held 3 gold ingots, item handler: true`, com a sua contagem.

Se nada acontecer, abra `logs/rdpl.log` na pasta do jogo. O log nomeia o arquivo e pula a entrada quando ela tem um erro de digitação em uma chave, um evento desconhecido ou um `scriptFile` que não começa com `scripts/` e não termina em `.js`. Um script que lança um erro é registrado como `Script shrine:scripts/chest_broken.js failed: ...`, com o número da linha.

### Mais exemplos

Todos estes estão no pack RDPLExampleScripts, em `data/shrine/`, exceto os dois últimos.

Um `script` inline mantém um script curto no JSON, sem arquivo `.js`. O valor final decide: terminar com o texto `'cancel'` cancela o evento. Esta entrada recusa um golpe em uma ovelha quando o jogador segura um graveto, e põe o graveto em recarga por dois segundos:

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

Toda execução começa com variáveis novas, então um script que precisa lembrar de algo o salva com `rdpl.data()`. `scripts/login.js`, rodado por uma entrada `player_login`, conta as visitas de um jogador:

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
rdpl.actionbar(rdpl.memory().get("greet")(player.getName().getString()));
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

| Chave              | Tipo     | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                             |
| ------------------ | -------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `replaceInventory` | booleano | `false` | `true`: o inventário do jogador é esvaziado antes de os itens serem dados                                                                                                                                                                                                                                                                             |
| `items`            | lista    | nenhum  | As pilhas a dar. Cada entrada tem um `item` (como `minecraft:bread`, com dados extras como em outros lugares), uma `count` de 1 ou mais, padrão 1, e um `slot` opcional: um número de 0 a 40, ou `head`, `chest`, `legs`, `feet` ou `offhand`. Um slot ocupado recorre à entrega normal, e um valor ruim registra um erro e usa o primeiro slot livre |
| `once`             | booleano | `true`  | `true`: cada jogador recebe os itens no primeiro login depois que o arquivo aparece, e nunca mais. `false`: todo login entrega os itens                                                                                                                                                                                                               |

A flag `once` é guardada por jogador, sob o nome do pacote e do arquivo, então um arquivo acrescentado depois entrega os itens a jogadores que já entraram. O que não cabe no inventário cai aos pés do jogador. Uma entrada sem item, ou com um item desconhecido, é registrada no log com o nome do arquivo e a entrada, e ignorada.

`rdpl.schedule` roda uma função depois. `scripts/altar_placed.js` roda quando um jogador coloca um bloco de ouro na overworld, usa os dados do mundo, os dados do jogador e os dados de uma equipe, gera uma ovelha e mostra uma segunda mensagem na barra de ação cinco segundos depois:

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

Um script de `loot_drop` muda o que um mob larga por meio de `drops`. Este tira a carne podre dos drops de um zumbi e adiciona uma esmeralda:

```json
{
  "event": "loot_drop",
  "filter": { "entity": "minecraft:zombie" },
  "scriptFile": "scripts/zombie_drops.js"
}
```

```js
for (var i = drops.size() - 1; i >= 0; i--) {
  if (drops.stack(i).getItem().getDescriptionId() === "item.minecraft.rotten_flesh") {
    drops.remove(i);
  }
}
drops.add("minecraft:emerald", 1);
```

Um script de `loot_roll` age sobre o resultado de qualquer tabela de saque, não só de um mob. Este adiciona uma esmeralda a cada sorteio da tabela de baú do pacote, `data/shrine/loot_tables/chests/vault.json`, pelo script `data/shrine/scripts/vault_roll.js`:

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

O laço conta de trás para frente, para que remover uma pilha não desloque as que ainda faltam verificar.

Um script de registro adiciona um item enquanto o jogo carrega. A sua entrada fica em `scripts/registries/`, não em `scripts/events/`:

```json
{
  "registry": "minecraft:item",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Item = java("net.minecraft.world.item.Item");
var Properties = java("net.minecraft.world.item.Item$Properties");
var Food = java("net.minecraft.world.food.FoodProperties$Builder");
var food = new Food().nutrition(4).saturationMod(0.3).build();
registry.register("shrine:script_food", new Item(new Properties().food(food)));
```

O nome precisa estar no namespace do próprio pack, aqui `shrine`. O item ainda precisa de um modelo, uma textura e uma entrada de idioma para ficar certo no jogo.

### Quais JavaScript funcionam

O motor é o Rhino, configurado para o nível de linguagem ES6, em modo interpretado. Estes funcionam:

- `var`, `let` e `const`, com `let` e `const` restritos ao seu bloco
- funções arrow, parâmetros padrão e o spread e o rest `...`
- template literals, como `` `Visit ${visits}` ``
- desestruturação de arrays e objetos, em declarações e em parâmetros
- `for...of`, geradores com `function*` e `Symbol`
- `Map`, `Set`, `WeakMap` e `WeakSet`
- `JSON.parse` e `JSON.stringify`, e `Math`, incluindo o operador `**`
- `??`, `??=` e `?.`
- métodos de string como `includes`, `startsWith`, `repeat` e `at`, métodos de array como `includes`, `at` e `flatMap`, e `Object.assign` e `Object.fromEntries`

Estes não funcionam:

- `class`. É uma palavra reservada que o parser rejeita, então um script que a usa não compila. Use uma função e um objeto no lugar.
- `async` e `await`, e `import` e `export`.
- `Packages` em qualquer script. Use `java(className)` no lugar (veja [O que um script pode alcançar](#o-que-um-script-pode-alcançar)).
- Nomes de navegador e de Node como `console`, `setTimeout` e `require`. Eles não existem em um script. Use `rdpl.schedule` para esperar, em vez de `setTimeout`.

Toda execução começa com um conjunto novo de variáveis: um `var` definido em uma execução some na seguinte. Guarde o que precisa durar em `rdpl.data()`.

Uma execução para depois de 50 ms (veja [Limites](#limites)). Uma pilha de chamadas com mais de 200 níveis falha.

### Os valores que um script recebe

Cada evento entrega ao script os seus próprios valores (veja a tabela de tipos de evento). São objetos do próprio jogo, então um script os chama pelos nomes de método Mojang, como `pos.getX()` e `player.getScoreboardName()`. O RDPL mapeia esses nomes para os membros ofuscados do jogo.

As tabelas abaixo listam os métodos comuns, mas qualquer método com nome Mojang funciona. A exceção é um método que recebe como argumento um tipo do jogo, como um `DamageSource`. Um script de evento não consegue chamá-lo, porque um script não consegue montar um.

```js
var below = pos.below();
var id = String(state.getBlock());
if (id === "Block{minecraft:gold_block}" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos` (uma posição de bloco):

| Membro                                   | O que devolve                       |
| ---------------------------------------- | ----------------------------------- |
| `getX()`, `getY()`, `getZ()`             | As coordenadas, como números        |
| `above()`, `below()`                     | A posição um bloco acima ou abaixo  |
| `north()`, `south()`, `east()`, `west()` | A posição um bloco ao lado          |
| `offset(x, y, z)`                        | A posição deslocada por essa medida |

`state` (um estado de bloco):

| Membro                          | O que devolve                                                            |
| ------------------------------- | ------------------------------------------------------------------------ |
| `getBlock()`                    | O bloco                                                                  |
| `String(state.getBlock())`      | O id do bloco dentro de `Block{...}`, como `Block{minecraft:gold_block}` |
| `getBlock().getDescriptionId()` | A chave de tradução do bloco, como `block.minecraft.gold_block`          |
| `isAir()`                       | Verdadeiro para um bloco de ar                                           |

`entity` e `player` (um jogador é uma entidade com mais):

| Membro                                          | O que devolve                                                                |
| ----------------------------------------------- | ---------------------------------------------------------------------------- |
| `getName()`                                     | O nome como componente de texto; chame `getString()` nele para texto simples |
| `getScoreboardName()`                           | O nome de um jogador como texto simples, o nome que os placares usam         |
| `getId()`, `getUUID()`                          | O id numérico, e o UUID (chame `toString()` nele)                            |
| `blockPosition()`                               | A posição de bloco em que ele está                                           |
| `getX()`, `getY()`, `getZ()`                    | A sua posição exata, como números                                            |
| `isRemoved()`                                   | Verdadeiro quando foi removido                                               |
| `isOnFire()`, `isShiftKeyDown()`, `isInWater()` | O estado dele                                                                |
| `getHealth()`, `getMaxHealth()`                 | A vida de uma entidade viva, um mob ou um jogador                            |
| `setHealth(value)`                              | Define a vida de uma entidade viva                                           |
| `getMainHandItem()`                             | A pilha na mão principal                                                     |
| `level()`                                       | O mundo em que está                                                          |
| `getDisplayName()`                              | O nome como aparece no chat, como componente de texto                        |
| `getFoodData().getFoodLevel()` (jogador)        | O nível de fome do jogador                                                   |
| `isCreative()` (jogador)                        | Verdadeiro no modo criativo                                                  |
| `giveExperienceLevels(n)` (jogador)             | Dá níveis                                                                    |
| `getTags()`                                     | As tags da entidade, incluindo as que `addStage` define em um jogador        |

Uma pilha de itens, como `player.getMainHandItem()` ou `drops.stack(0)`, tem estes métodos:

- `getCount()` devolve a quantidade de itens na pilha.
- `isEmpty()` devolve verdadeiro quando a pilha não tem item.
- `getItem().getDescriptionId()` devolve a chave de tradução do item, como `item.minecraft.rotten_flesh`.
- `getHoverName()` devolve o nome da pilha como componente de texto.

Valores simples:

| Nome         | Em eventos                          | O que é                                                                                                                                                                                                                                                                |
| ------------ | ----------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`, `loot_drop`          | A entidade que causou o dano, ou nada para queda, fogo e similares. Verifique antes de usar                                                                                                                                                                            |
| `damageType` | `entity_hurt`, `loot_drop`          | Texto, o id da mensagem do tipo de dano, como `player`, `mob`, `fall`, `lava` ou `drown`                                                                                                                                                                               |
| `amount`     | `entity_hurt`                       | O dano, como número                                                                                                                                                                                                                                                    |
| `from`, `to` | `dimension_change`, `entity_travel` | Nomes de dimensão, como `minecraft:overworld` e `minecraft:the_nether`                                                                                                                                                                                                 |
| `tick`       | `server_tick`, `entity_tick`        | O tempo do mundo: o da overworld para `server_tick`                                                                                                                                                                                                                    |
| `event`      | `mod_event`                         | O objeto do evento da classe nomeada em `class`; os seus métodos legíveis funcionam                                                                                                                                                                                    |
| `drops`      | `loot_drop`, `loot_roll`            | A lista de drops, veja abaixo da tabela de tipos de evento                                                                                                                                                                                                             |
| `dimension`  | `entity_tick`                       | O id da dimensão em que a entidade está, como `minecraft:overworld`                                                                                                                                                                                                    |
| `shooter`    | `projectile_hit`                    | A entidade que disparou o projétil, ou `null` quando não tem nenhuma                                                                                                                                                                                                   |
| `target`     | `projectile_hit`                    | A entidade que o projétil atingiu, ou `null` quando ele atingiu um bloco                                                                                                                                                                                               |
| `hit`        | `projectile_hit`                    | `"entity"` ou `"block"`, o que o projétil atingiu                                                                                                                                                                                                                      |
| `table`      | `loot_roll`                         | O id da tabela de saque sorteada, como `minecraft:chests/simple_dungeon`                                                                                                                                                                                               |
| `targetType` | `loot_roll`                         | Para que serve a tabela, tirado do início do seu caminho, veja abaixo                                                                                                                                                                                                  |
| `hurt`       | `entity_hurt`                       | O objeto de dano. `hurt.getAmount()` é o dano e `hurt.setAmount(value)` o troca por um número igual ou maior que zero. Ambos são o dano antes da armadura, então armadura e encantamentos ainda reduzem o que a entidade realmente sofre; zero cancela o dano do golpe |
| `swept`      | `map_reset`                         | O número de entidades que o reset removeu                                                                                                                                                                                                                              |
| `board`      | `board_move`, `board_end`           | O nome do tabuleiro, como `game board start` o definiu                                                                                                                                                                                                                 |
| `game`       | `board_move`, `board_end`           | O nome do arquivo do jogo, como `chess`                                                                                                                                                                                                                                |
| `side`       | `board_move`                        | O nome do lado que moveu                                                                                                                                                                                                                                               |
| `piece`      | `board_move`                        | O nome da peça que moveu                                                                                                                                                                                                                                               |
| `winner`     | `board_end`                         | O nome do lado vencedor, ou `draw`                                                                                                                                                                                                                                     |
| `reason`     | `board_end`                         | Como o jogo terminou, como `checkmate`, `resign` ou `time`                                                                                                                                                                                                             |
| `card`       | `card_show`                         | A chave da regra da carta                                                                                                                                                                                                                                              |
| `facing`     | `block_interact`, item scripts      | A face como texto: `down`, `up`, `north`, `south`, `west` ou `east`                                                                                                                                                                                                    |

`rdpl.level` é o mundo do servidor. `rdpl.level.getBlockState(pos)` devolve um estado de bloco, e `rdpl.level.getGameTime()` devolve o tempo de jogo.

### Onde vão os erros

Toda mensagem de script vai para `logs/rdpl.log` na pasta do jogo. Um script que falha nunca derruba o jogo nem para os outros scripts. Os nomes nas linhas são `<namespace>:<path>` para um arquivo, como `shrine:scripts/chest_broken.js`, e `<entry file id>#<number>` para um script inline.

| Caso                                               | Linha                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| -------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Arquivo nomeado mas ausente                        | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| Erro de compilação (um erro de digitação, `class`) | `Script <name> did not compile: <message>`, e o script é pulado até o próximo recarregamento                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| Erro de execução                                   | `Script <name> failed: <message>`, depois a pilha do script com os números de linha                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| Passou do tempo limite                             | `Script <name> took longer than 50 ms, stopped`, com 50 ms, a menos que `timeLimitMs` indique outro valor, e 5 ms para um script de cliente                                                                                                                                                                                                                                                                                                                                                                                                         |
| Desligado                                          | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`, escrito quando um script falha ou passa do tempo três vezes seguidas. Uma execução limpa reinicia a contagem. `<side>` é `server` ou `client`. No servidor, a configuração `disableOnError` diz quais tipos fazem isso: vazia quer dizer todos, exceto `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` e `player_login`. Um script de cliente sempre faz isso e só é registrado no log |
| Classe Java ausente                                | `Script <name> failed: The class <name> was not found`, quando `java(className)` nomeia uma classe que não existe                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| Classe não usável deste lado                       | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`, quando a classe precisa de outra classe que um servidor dedicado não tem                                                                                                                                                                                                                                                                                                                                                                 |
| Não é uma interface                                | `Script <name> failed: rdpl.implement: <interface> is not an interface`, quando `rdpl.implement` nomeia uma classe que não é interface                                                                                                                                                                                                                                                                                                                                                                                                              |
| Interface ausente                                  | `Script <name> failed: rdpl.implement: the interface <interface> was not found`, quando `rdpl.implement` nomeia uma classe que não existe                                                                                                                                                                                                                                                                                                                                                                                                           |
| Método sem função                                  | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`, quando uma chamada chega a um método que a tabela não tem e a interface não tem padrão para ele                                                                                                                                                                                                                                                                                                                              |
| Método fora da thread do servidor                  | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`, e a chamada devolve o valor zero                                                                                                                                                                                                                                                                                                                                                                                                  |
| Método devolve tipo errado                         | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`, e a chamada devolve o valor zero                                                                                                                                                                                                                                                                                                                                                                                                     |
| Uma função agendada falha                          | `Script scheduled function took longer than 50 ms, stopped`, ou `Script scheduled function failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| Um script `when` falha ou passa do tempo limite    | `Entry <id> is held back: its when script <name> failed` para regras de receita, ou `The when script <name> failed, so the entry it gates is held back` para cartas, zonas e eventos. A entrada é pulada e o resto do pack roda                                                                                                                                                                                                                                                                                                                     |
| Entrada não carrega                                | `<file id>: <reason>, ignoring it`, com os motivos listados nas tabelas de eventos e de registro                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| Funções agendadas demais                           | `Script scheduler: too many scheduled script functions, dropped`, uma vez; depois disso `rdpl.schedule` descarta as funções seguintes sem linha, até o recarregamento                                                                                                                                                                                                                                                                                                                                                                               |
| Um script tem funções agendadas demais             | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`, registrada uma vez por script até a fila esvaziar. `N` é `maxScheduledPerScript`, e as seguintes são descartadas sem linha no log                                                                                                                                                                                                                                                                                                                                      |
| Acima do orçamento do tick                         | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`, registrada uma vez por tick. `N` é `tickBudgetMs`. Uma execução de script que começaria depois disso é pulada até o próximo tick, e as funções agendadas vencidas esperam na fila                                                                                                                                                                                                                                                                                   |
| Passou de `errorLogLimit`                          | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`, uma vez por script, no primeiro erro depois de `N`. `N` é `errorLogLimit`                                                                                                                                                                                                                                                                                                                                                                             |

Um script que não compilou continua com falha até `/rdplserver reload`. Corrija o arquivo e depois recarregue.

Usar `Packages` em um script não é uma recusa. O nome simplesmente não existe ali, então o log mostra `Script <name> failed:` com um erro de referência para ele.

### Eventos de script

`data/<namespace>/scripts/events/*.json`

Você escolhe o nome do arquivo. O RDPL lê todo arquivo JSON da pasta, e as entradas de vários arquivos valem todas. Cada arquivo é uma entrada: o evento a escutar, um filtro opcional e o script a rodar quando o evento dispara.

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

| Chave         | Obrigatória                    | Valor                                                | Padrão                                     | O que faz                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------- | ------------------------------ | ---------------------------------------------------- | ------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`    | não                            | lista de textos                                      | nenhum                                     | IDs de mods, namespaces de pacotes ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                                                                                                                                                               |
| `event`       | sim                            | um tipo de evento                                    | nenhum                                     | O evento a escutar, da tabela abaixo                                                                                                                                                                                                                                                                                                                                                                          |
| `every`       | não                            | int, ticks                                           | `1`; `20` em `player_tick` e `server_tick` | Roda só nos ticks em que o tempo do mundo é múltiplo deste. Checado antes de o script rodar. Abaixo de 1 é registrado no log e a entrada é pulada                                                                                                                                                                                                                                                             |
| `filter`      | não                            | objeto                                               | todos                                      | Restringe o evento aos que casam. Checado antes de o script rodar, veja as chaves de filtro abaixo                                                                                                                                                                                                                                                                                                            |
| `script`      | não                            | texto                                                | nenhum                                     | JavaScript inline a rodar                                                                                                                                                                                                                                                                                                                                                                                     |
| `scriptFile`  | não                            | caminho                                              | nenhum                                     | Um caminho sob `scripts/` no mesmo namespace, terminando em `.js`                                                                                                                                                                                                                                                                                                                                             |
| `class`       | só `mod_event`                 | texto                                                | nenhum                                     | O nome completo da classe de evento que uma entrada `mod_event` escuta. Veja abaixo                                                                                                                                                                                                                                                                                                                           |
| `bus`         | só `mod_event`                 | texto                                                | `forge`                                    | O barramento de eventos em que a classe é postada. Só `forge` é aceito nesta versão                                                                                                                                                                                                                                                                                                                           |
| `subclasses`  | só `mod_event`                 | booleano                                             | `false`                                    | `true` também roda a entrada para toda classe de evento que estende `class`                                                                                                                                                                                                                                                                                                                                   |
| `hook`        | só `mod_event`                 | objeto                                               | nenhum                                     | Escuta por meio de um método de outro mod em vez de um evento do Forge. Ocupa o lugar de `class`; veja Hooks fora do barramento do loader abaixo                                                                                                                                                                                                                                                              |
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

| Chave         | Valor                                                                | Casa com                                                                                                                                   |
| ------------- | -------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `dimension`   | id de dimensão, ou uma lista deles                                   | A dimensão em que o evento acontece                                                                                                        |
| `block`       | id de bloco, ou uma forma com `#`                                    | O bloco colocado ou quebrado                                                                                                               |
| `detector`    | nome de detector, ou uma lista deles                                 | O nome `detector` do bloco que mudou                                                                                                       |
| `entity`      | id de entidade                                                       | A entidade a que o evento se refere                                                                                                        |
| `item`        | id de item, ou uma forma com `#`                                     | O item na mão principal do jogador, do atacante ou de quem colocou, veja abaixo                                                            |
| `biomes`      | nome de bioma, ou uma lista deles                                    | O bioma na posição do evento, com o nome usado no `biomes` de uma regra de carta                                                           |
| `raid`        | id de invasão, ou uma lista deles                                    | A invasão a que o evento se refere, em `raid_start`, `raid_wave` e `raid_end`. Um nome sem namespace pega o namespace do arquivo do pacote |
| `caveRegions` | chave de região de caverna, ou uma lista delas                       | A região de caverna na posição do evento. Uma chave sem namespace pega o namespace do arquivo do pacote                                    |
| `rank`        | chave de rank, ou uma lista delas                                    | O rank que a entidade do evento tem, veja abaixo. Uma chave sem namespace pega o namespace do arquivo do pacote                            |
| `gate`        | nome de portão, ou uma lista deles                                   | O portão a que o evento se refere, nos eventos `gate_`                                                                                     |
| `portal`      | nome de portal, ou uma lista deles                                   | O portal a que o evento se refere, em `portal_lit` e `portal_travel`                                                                       |
| `portway`     | nome de portway, ou uma lista deles                                  | O portway a que o evento se refere, nos eventos `portway_`                                                                                 |
| `container`   | nome de contêiner, ou uma lista deles                                | O contêiner do pacote a que o evento se refere, em `container_open` e `container_close`                                                    |
| `game`        | nome de arquivo de jogo, ou uma lista deles                          | O jogo de tabuleiro a que o evento se refere, em `board_move` e `board_end`, com o nome que o arquivo do jogo tem, como `chess`            |
| `command`     | nome de comando                                                      | O nome do comando, em `command_run`                                                                                                        |
| `advancement` | id de conquista                                                      | O id da conquista, em `advancement`                                                                                                        |
| `button`      | `left` ou `right`                                                    | O botão do mouse, em `block_click`                                                                                                         |
| `keybind`     | id de atalho, como `mypack:board`                                    | A tecla apertada, em `key_press`. Veja Arquivos de atalho                                                                                  |
| `stage`       | nome de estágio, ou uma lista deles                                  | O estágio que mudou, em `stage_change`                                                                                                     |
| `change`      | `added` ou `removed`                                                 | Se o estágio foi adicionado ou removido, em `stage_change`                                                                                 |
| `food`        | `true`                                                               | O item é qualquer comida. Funciona onde quer que `item` funcione                                                                           |
| `kinds`       | `living`, `projectile`, `arrow` ou `nonliving`, ou uma lista deles   | O tipo de entidade, só para `entity_spawn`. Sem ele, só `living` casa, e mobs do pacote contam como vivos                                  |
| `team`        | nome de time, ou uma lista deles                                     | O time do jogador ou da entidade a que o evento se refere                                                                                  |
| `claim`       | nome de jogador ou de time, ou uma lista deles                       | O dono da claim na posição do evento                                                                                                       |
| `structure`   | nome de estrutura, ou uma lista deles                                | A estrutura na posição do evento                                                                                                           |
| `season`      | nome de estação, ou uma lista deles                                  | A estação atual                                                                                                                            |
| `network`     | nome de rede, ou uma lista delas                                     | A rede, para `portway_refused` e `portway_arrive`                                                                                          |
| `table`       | id de tabela de loot, ou uma lista delas                             | A tabela de loot, para `loot_roll`                                                                                                         |
| `targetType`  | `chest`, `block`, `entity`, `fishing` ou `other`, ou uma lista deles | O tipo de tabela de loot, para `loot_roll`                                                                                                 |
| `zone`        | nome de zona, ou uma lista delas                                     | A zona, para `zone_denied`                                                                                                                 |
| `lock`        | nome de trava, ou uma lista delas                                    | A trava de item, para `item_lock_hit`                                                                                                      |
| `group`       | nome de grupo, ou uma lista deles                                    | O grupo de turnos, para `turn_start` e `turn_end`                                                                                          |
| `data`        | chave de dados, ou uma lista delas                                   | Os dados que mudaram, para `data_change`                                                                                                   |

Um evento sem bloco nunca casa com o filtro `block`. Por isso, uma entrada `entity_hurt`, `entity_spawn`, `entity_despawn` ou `player_login` com a chave `block` nunca roda.

O filtro `item` verifica estas mãos:

- `entity_hurt` e `loot_drop`: a mão principal do atacante, que pode ser um mob.
- `block_break`, `player_login`, `block_harvest` e `weight_tier`: a mão principal do jogador.
- `block_place`: a mão com que o jogador colocou o bloco. Quando quem coloca não é um jogador, a mão principal de quem colocou.
- `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss` e `trade`: a pilha a que o evento se refere, a usada, criada, pega, jogada ou recebida na troca.

Todo tipo de evento recebe `pos`, `entity`, `player` e `item` além dos valores abaixo, então um script nunca precisa saber para qual evento roda. `pos` é a posição do evento (a origem do mundo em `server_tick` e `map_reset`). `entity` é a entidade a que o evento se refere, ou `null`. `player` é essa entidade quando ela é um jogador; caso contrário, é o jogador por trás do evento, como o atacante ou quem matou, ou `null`. `item` é a pilha que o filtro `item` verifica, vazia quando não há nenhuma. Os valores abaixo são os que um evento acrescenta ou nomeia por conta própria. Um `mod_event` recebe os mesmos quatro do seu evento.

Tipos de evento:

| Evento               | Quando dispara                                                                                                                                                                                                                                                                             | Valores que o script recebe                                                                                                                              | `"cancel"` funciona                        |
| -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------ |
| `block_place`        | Um bloco é colocado                                                                                                                                                                                                                                                                        | `rdpl`, `pos`, `state`, `entity` (quem colocou)                                                                                                          | Sim                                        |
| `block_break`        | Um jogador quebra um bloco                                                                                                                                                                                                                                                                 | `rdpl`, `pos`, `state`, `player`                                                                                                                         | Sim                                        |
| `entity_hurt`        | Qualquer entidade viva, jogadores inclusive, está prestes a levar dano; exceto uma invulnerável a ele, já morta ou resistente a fogo contra dano de fogo                                                                                                                                   | `rdpl`, `entity`, `attacker`, `damageType`, `amount`, `hurt`                                                                                             | Sim                                        |
| `entity_spawn`       | Um mob entra no mundo pela primeira vez (não jogadores)                                                                                                                                                                                                                                    | `rdpl`, `entity`                                                                                                                                         | Sim, e a entidade nunca aparece            |
| `entity_despawn`     | Um mob desaparece, ou a remoção temporizada de uma variante de entidade o termina                                                                                                                                                                                                          | `rdpl`, `entity`                                                                                                                                         | Sim                                        |
| `entity_tick`        | A cada `every` ticks (20) para cada entidade carregada que não seja um jogador. Filtros: `entity`, `dimension`, `biomes`, `caveRegions`                                                                                                                                                    | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                                             | Não                                        |
| `projectile_hit`     | Uma flecha, bola de fogo ou item arremessado atinge uma entidade ou um bloco. `entity` é o projétil, então o filtro `entity` o nomeia, como em `minecraft:arrow`. Filtros: `entity`, `dimension`, `biomes`                                                                                 | `rdpl`, `entity` (o projétil), `shooter`, `target`, `hit` (`"entity"` ou `"block"`), `pos`, `player` (quando um jogador o disparou)                      | Sim, e o impacto para                      |
| `player_login`       | Um jogador entra                                                                                                                                                                                                                                                                           | `rdpl`, `player`                                                                                                                                         | Não                                        |
| `player_tick`        | A cada `every` ticks, para cada jogador, depois do tick                                                                                                                                                                                                                                    | `rdpl`, `player`, `pos`                                                                                                                                  | Não                                        |
| `server_tick`        | A cada `every` ticks, uma vez, depois do tick                                                                                                                                                                                                                                              | `rdpl` (a overworld), `tick` (o tempo do mundo)                                                                                                          | Não                                        |
| `dimension_change`   | Um jogador chegou a outra dimensão                                                                                                                                                                                                                                                         | `rdpl`, `player`, `from`, `to` (nomes de dimensão, como `minecraft:the_nether`)                                                                          | Não                                        |
| `loot_drop`          | Um mob morreu e seus drops estão prestes a aparecer (`"cancel"` os limpa)                                                                                                                                                                                                                  | `rdpl`, `entity`, `attacker`, `damageType` (o id da mensagem do tipo de dano), `drops`                                                                   | Sim                                        |
| `loot_roll`          | Uma tabela de saque é sorteada e seus drops estão prestes a aparecer, para um baú, bloco, mob, pesca, presente, escambo ou escavação. `"cancel"` os limpa                                                                                                                                  | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                                        | Sim, e limpa os drops                      |
| `entity_travel`      | Uma entidade está prestes a ir para outra dimensão                                                                                                                                                                                                                                         | `rdpl`, `entity`, `from`, `to` (nomes de dimensão, como `minecraft:the_nether`)                                                                          | Sim, e a entidade continua onde está       |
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
| `container_open`     | Um jogador abre um bloco de contêiner do pacote                                                                                                                                                                                                                                            | `rdpl`, `pos`, `player`, `container`                                                                                                                     | Sim                                        |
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
| `entity_death`       | Uma entidade viva que não é jogador está morrendo                                                                                                                                                                                                                                          | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                               | Sim                                        |
| `entity_phase`       | Uma variante de entidade passa para outra fase de vida ou volta à base, veja Fases. Não dispara para um jogador                                                                                                                                                                            | `rdpl`, `entity`, `from`, `to` (números de fase, `0` para a base)                                                                                        | Não                                        |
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
| `block_fall_end`     | Um bloco que cai pousa e é colocado no ponto de pouso. Não dispara quando o bloco quebra em vez disso                                                                                                                                                                                      | `rdpl`, `pos`, `state`, `entity`                                                                                                                         | Não                                        |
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
| `key_press`          | Um jogador aperta um atalho de um pacote, depois que o `runs` do atalho começou. O `cooldown` do atalho vale primeiro, então um aperto dentro dele não dispara nada. Veja Arquivos de atalho                                                                                               | `rdpl`, `player`, `keybind` (o id do atalho)                                                                                                             | Não                                        |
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
| `sleep_start`        | Um jogador tenta usar uma cama, antes das verificações do jogo, então também dispara quando o jogo depois recusa o sono                                                                                                                                                                    | `rdpl`, `player`                                                                                                                                         | Não                                        |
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

Um script cujo valor final é o texto `"cancel"` cancela o evento onde a tabela diz que `"cancel"` funciona. `item_consume` e `item_pickup` são a exceção: cada um dispara duas vezes, distinguidas por `phase`. Uma entrada com `cancel` ou `denyCancels` roda em `start` ou `before`, e todas as outras em `finish` ou `after`, então um script que só retorna `"cancel"` não cancela esses dois. Um evento que uma regra de zona ou outro mod já cancelou nunca chega a um script. `entity_despawn` não dispara para mortes, descarregamento de chunks nem `/kill`, nem quando Peaceful remove um mob.

Todo evento que tem chaves de filtro lê `dimension`, `biomes`, `caveRegions`, `structure`, `season` e `claim`, e também `team` e `rank` quando um jogador ou uma entidade pode estar envolvido. Há duas exceções:

- `level_tick`, `environment_change` e `season_change` leem apenas `dimension` e `season`.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` e os eventos `pack:` não leem nenhum.

Os novos tipos leem só algumas chaves de filtro:

- `player_tick`, `dimension_change`, `chat` e `inventory_change` leem `dimension`, `item`, `biomes` e `caveRegions`.
- `loot_drop`, `entity_travel`, `map_reset`, `pregen_done`, `card_show`, `order_done`, `dialog_pick`, `dialog_end`, `hearts_change`, `player_downed`, `player_revived`, `exposure_level`, `player_logout`, `player_respawn`, `player_death`, `entity_death`, `entity_phase`, `entity_interact`, `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss`, `trade`, `weight_tier`, `team_join`, `team_leave`, `intro_done`, `dice_roll`, `claim_enter`, `claim_leave`, `claim_denied`, `carry_pickup`, `carry_putdown`, `soulbound_keep`, `sleep_start`, `sleep_end`, `biome_enter`, `structure_enter`, `cave_region_enter`, `first_join` e `craft_denied` leem `dimension`, `entity`, `item`, `rank`, `biomes` e `caveRegions`.
- `gate_spent` lê `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions` e `gate`. `zone_denied` lê o mesmo com `zone`, `item_lock_hit` com `lock`, `data_change` com `data`, e `portway_refused` e `portway_arrive` com `portway` e `network`.
- `turn_start` e `turn_end` leem `dimension` e `group`; `season_change` lê `dimension` e `season`.
- `loot_roll` lê `dimension`, `entity`, `table` e `targetType`.
- `block_interact`, `block_harvest`, `block_place`, `block_break`, `entity_hurt`, `entity_spawn` e `entity_despawn` leem todas as chaves.
- `block_click` lê `dimension`, `block`, `item`, `biomes`, `caveRegions` e `button`.
- `block_random_tick`, `block_fall_start` e `block_fall_end` leem `dimension`, `block`, `biomes` e `caveRegions`; `block_pick` lê `dimension`, `block`, `item` e `biomes`.
- `bell_ring` lê `dimension` e `block`.
- `entity_tick` e `explosion` leem `dimension`, `entity`, `biomes` e `caveRegions`; `projectile_hit` lê `dimension`, `entity` e `biomes`, em que `entity` nomeia o projétil.
- `structure_place`, `structure_respawn` e `firework_burst` leem `dimension`, `biomes` e `caveRegions`; `environment_change` e `level_tick` leem `dimension`.
- `raid_start`, `raid_wave` e `raid_end` leem `dimension` e `raid`.
- `gate_open`, `gate_unlock` e `gate_refused` leem `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions` e `gate`. `portal_lit` e `portal_travel` leem o mesmo com `portal`; `portway_activate` e `portway_travel` com `portway`; e `container_open` com `container`. `container_close` lê só `container`.
- `board_move` e `board_end` leem `dimension` e `game`; `command_run` lê `dimension` e `command`; `advancement` lê `dimension` e `advancement`.
- `mod_event` lê `dimension` e `rank`.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` e os eventos de script que um pacote nomeia por conta própria não leem chave de filtro nenhuma.
- `key_press` lê `dimension` e `keybind`.
- `stage_change` lê `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions`, `stage` e `change`.
- `air_click` lê `dimension`, `item`, `biomes` e `caveRegions`.

`rank` aceita a chave de uma definição de rank, ou uma lista de chaves, e casa quando a entidade a que o evento se refere tem um desses ranks. Uma chave sem namespace pega o namespace do arquivo do pacote onde o filtro está. Eventos cuja entidade não tem rank nunca casam com um filtro `rank`. `rdpl.rank(entity)` dá a um script a mesma chave como texto, ou um texto vazio para uma entidade sem rank.

Se o filtro tiver uma chave que o evento não lê, a entrada é pulada, e o log diz `the <event> event does not read the filter key '<key>', skipping the entry`.

Observações sobre as chaves de filtro e o tempo:

- `entity` aceita ids de entidade, os tipos `#monster`, `#creature`, `#ambient` e `#water_creature`, e tags de tipo de entidade com namespace, como `#minecraft:skeletons`.
- Em `loot_drop`, `entity` é o mob que morreu e `item` é o que o seu matador segura. Em `entity_travel`, `entity` é quem viaja.
- `loot_roll` dispara uma vez para cada sorteio de uma tabela de saque, depois que os drops de itens desativados e as entradas que uma remoção de saque tira já sumiram. Ele dispara para toda tabela sorteada pela chamada de tabela de saque do jogo, inclusive a de morte de um mob, então a morte de um mob dispara `loot_drop` e `loot_roll`. `entity` é o mob a que a tabela pertence, e fica vazio para um baú. `player` é o jogador que matou o mob ou abriu o baú, e fica vazio quando nenhum jogador causou o sorteio. `pos` é a posição do mob, senão a do jogador, senão a origem do mundo.
- `table` e `targetType` aceitam um valor ou uma lista. `table` casa com o id completo (`shrine:chests/vault`) ou com o id sem o namespace (`chests/vault`).
- Um script de `loot_roll` não dispara de novo para um sorteio que os seus próprios comandos causam.
- `player_tick` e `server_tick` rodam a cada 20 ticks, a menos que `every` diga outra coisa.
- Um `projectile_hit` cancelado deixa o projétil voando: ele não é removido, não causa dano e não fica preso. A entrada roda uma vez para cada entidade ou bloco que o projétil atravessa, e os ticks seguintes dentro do mesmo alvo são cancelados sem rodar a entrada de novo. Uma parede grossa faz a entrada rodar uma vez para cada bloco que o projétil cruza.
- `server_tick` roda uma vez por intervalo para o servidor inteiro, no relógio da overworld, e não tem jogador.
- `detector_change` dispara no fim do tick do mundo, depois que o estado `powered` do bloco mudou. `state` é o estado do detector depois da virada e `powered` é o novo valor. Ele não tem jogador e não pode ser cancelado, então um cartão ou diálogo em `runs` precisa de um `runsFor` de `everyone`, `dimension` ou `claim`. Um detector colocado ao lado de energia não dispara pela energia que ele já tinha.

Um script de um tipo novo (`player_tick`, `server_tick`, `dimension_change`, `loot_drop`, `entity_travel`, `mod_event`) que falha ou passa do limite de tempo é desligado até o próximo recarregamento, e o log diz `Script <name> is turned off until the next reload`. Scripts dos tipos antigos continuam rodando.

Em um script de `loot_drop`, `drops` é a lista do que o mob larga:

- `drops.size()` devolve o número de pilhas.
- `drops.stack(index)` devolve a pilha de itens naquele índice.
- `drops.remove(index)` remove a pilha naquele índice.
- `drops.clear()` remove todas as pilhas.
- `drops.add(item, count)` adiciona uma pilha que aparece onde o mob morreu.

Um script pode adicionar no máximo 32 pilhas por morte. Adicionar mais lança um erro com a mensagem `A loot_drop script can add at most 32 stacks`. Um item desconhecido ou uma quantidade abaixo de 1 lança um erro com a mensagem `Unknown item`. Os dois interrompem o script como qualquer outro erro de script.

Em `loot_roll`, `drops` é a lista que a tabela sorteou, e ela tem os mesmos métodos. O limite de 32 pilhas vale por sorteio, e o erro diz `A loot_roll script can add at most 32 stacks`.

`targetType` é `chest`, `block`, `entity`, `fishing`, `gift`, `barter` ou `archaeology`, tirado do início do caminho da tabela sorteada. Uma tabela com qualquer outro caminho tem o tipo `other`.

`mod_event` deixa um script escutar um evento de outro mod, ou um evento do próprio jogo, pelo nome da sua classe. Coloque o nome completo da classe em `class`. O RDPL registra o problema no log e ignora a entrada nestes casos:

- `class` faltando: `a mod_event needs a class`
- a classe não existe: `the class <name> was not found`
- a classe não é uma classe de evento que pode ser escutada: `the class <name> is not a Forge event`
- `bus` nomeia um barramento desconhecido: `the bus <bus> is not known, use one of forge, ignoring it`.
- a classe é abstrata e `subclasses` não é `true`: `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`.

Todo evento que um script pode escutar é postado no barramento `forge`. Uma classe postada no barramento de mod (uma que implementa `IModBusEvent`, como `ModConfigEvent$Loading`) dispara enquanto o jogo carrega, antes de os pacotes serem lidos, então o log avisa `<name> is posted on the mod bus, never on the forge bus, so this entry never runs`. Toda entrada mantida registra a linha `mod_event hears <name> on the forge bus`, para que o log mostre o que cada entrada escuta.

Só essa classe exata conta, a menos que `subclasses` seja `true`. Com ele, um evento de qualquer classe que estende `class` também dispara o script, e a linha do log termina com `, and every event that extends it`.

O script roda somente na thread do servidor. Ele roda no mundo da entidade ou do mundo do evento, ou na overworld quando o evento não tem nenhum dos dois. Se o próprio script causar outro evento da mesma classe, esse evento não roda o script de novo.

O script recebe `rdpl`, `event` (o objeto do evento) e `player` (o jogador a quem o evento se refere, ou `null`). `every` e as outras chaves funcionam como em qualquer evento. Um resultado `"cancel"` cancela o evento quando ele pode ser cancelado.

#### Hooks fora do barramento do carregador

Alguns mods mantêm o próprio barramento de eventos e nunca publicam no Forge. Uma entrada `mod_event` com `hook` em vez de `class` registra um ouvinte nesse barramento, por meio de um método que o mod oferece para isso, e roda o script cada vez que o mod chama o ouvinte.

```json
{
  "event": "mod_event",
  "hook": { "class": "mymod.api.MyBus", "field": "INSTANCE", "method": "register" },
  "script": "rdpl.runCommand('say ' + args[0]);"
}
```

| Chave    | Obrigatória | Valor | O que faz                                                                                                                                                               |
| -------- | ----------- | ----- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `class`  | sim         | texto | O nome completo da classe que tem o método, ou da classe que tem `field`                                                                                                |
| `field`  | não         | texto | Um campo estático de `class` cujo valor é o objeto em que o método é chamado. Deixe de fora quando o método é estático                                                  |
| `method` | sim         | texto | O método que recebe o ouvinte. Precisa receber exatamente um parâmetro, e esse parâmetro precisa ser uma interface. Nomeie um de vários overloads como `register(Type)` |

A entrada usa `hook` ou `class`, nunca os dois, e `hook` só é lido em um `mod_event`. `every`, `filter` com `dimension` e `rank`, e as demais chaves funcionam como em qualquer `mod_event`. O script recebe `args`, a lista dos argumentos que o mod passou ao ouvinte, e `rdpl`. Ele também recebe `player` quando um dos argumentos é um jogador. Um resultado `"cancel"` só é devolvido ao mod quando o método do ouvinte devolve um booleano.

Quando o mod chama o ouvinte na thread do servidor, o script roda na hora. Uma chamada da thread principal do cliente é descartada. Uma chamada de qualquer outra thread enquanto um servidor roda entra numa fila de 256, que o próximo tick do servidor roda, e o mod recebe o valor zero de volta na hora. Quando a fila está cheia, as novas chamadas são descartadas. Sem servidor rodando, a chamada é descartada.

Uma classe que ainda não foi carregada, ou um campo que ainda não tem valor antes de o servidor iniciar, não é erro: a entrada espera e é tentada de novo quando o servidor já iniciou. Em um recarregamento depois de o servidor ter iniciado, o mesmo caso é recusado na hora. Um recarregamento não registra um segundo ouvinte para um hook que já tem um.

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

Nas linhas acima, `<id>` é o namespace do pack e o arquivo da entrada, e `<key>` é a classe, o campo se houver, e o método escrito como `class.field#method`, como `mymod.api.MyBus.INSTANCE#register`.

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

`data/<namespace>/keybinds/*.json` (cliente RDPL)

O nome do arquivo é você quem escolhe, só a pasta é lida, e vários arquivos se somam. Cada arquivo declara uma tecla. O cliente a adiciona à tela de controles, no grupo `category`.

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

Quando o jogador aperta a tecla, o cliente envia ao servidor só o id do atalho. O servidor então inicia o `runs` para esse jogador, se houver um, e dispara qualquer entrada `key_press` de script do atalho. Os dois esperam o `cooldown`, contado em ticks e checado no cliente e no servidor. O cliente só consegue dizer qual tecla declarada foi apertada, então um atalho não precisa de script no cliente nem de uma lista de valores aceitos.

O id do atalho é o namespace e o nome do arquivo sem `.json`, como `mypack:board`. Uma entrada `key_press` o nomeia com a chave de filtro `keybind`.

`command` dá aos clientes vanilla a mesma ação por meio de um comando do pacote: rodá-lo faz o que um aperto faz, com o mesmo cooldown, a mesma função e a mesma entrada `key_press`. O comando aparece depois de `/reload` ou de uma reinicialização, não só depois de `/rdplserver reload`.

Um atalho é um recurso do cliente RDPL, como uma textura, então um cliente vanilla não recebe a tecla. Um arquivo de atalho adicionado ou removido enquanto o jogo roda precisa de uma reinicialização.

| Chave      | Obrigatória | Valor              | Padrão | O que faz                                                                                                                                                                                                                             |
| ---------- | ----------- | ------------------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | sim         | nome da tecla      | nenhum | Uma tecla de vanilla, como `key.keyboard.g` ou `key.mouse.left`; botões do mouse também funcionam. Um nome desconhecido é registrado no log e a tecla não é registrada                                                                |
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

`data/<namespace>/hud/*.json` (cliente RDPL)

O nome do arquivo é você quem escolhe, só a pasta é lida, e vários arquivos se somam. Cada arquivo desenha uma linha de partes no HUD do jogo. O cliente a desenha a partir dos valores sincronizados que o servidor envia, então um script do servidor que define um valor sincronizado move a barra. Nenhum script roda no cliente para isso, a menos que uma parte seja do tipo `script`, veja [Scripts de HUD](#scripts-de-hud).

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
| `screen`   | não         | `none`, `any`, ou nome de classe de tela | `any`  | `none` mostra só sem tela aberta, `any` só com uma tela aberta. Um nome de classe, como `InventoryScreen`, casa com essa tela, sem diferenciar maiúsculas |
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

`data/<namespace>/scripts/client/*.json` (cliente RDPL)

O nome do arquivo é você quem escolhe, só a pasta é lida, e vários arquivos se somam. Um evento do cliente roda no cliente. Cada entrada nomeia um tipo de evento e pelo menos uma ação: mostrar ou esconder elementos do HUD, tocar um som, adicionar uma linha de depuração, definir a cor do contorno de um bloco ou rodar um script. Uma entrada sem nenhuma dessas é registrada no log e ignorada. Um evento do cliente não tem `runs` nem `cooldown` e não envia nada ao servidor por conta própria; para um aperto use um atalho, e para uma mensagem o `rdpl.send` de um script.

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
{ "event": "client_event", "class": "net.minecraftforge.client.event.ScreenEvent$Init$Post", "script": "rdpl.actionbar('Opened ' + event.getScreen().getClass().getSimpleName());" }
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

| Chave        | Obrigatória                | Valor                                          | Padrão    | O que faz                                                                                                                                                            |
| ------------ | -------------------------- | ---------------------------------------------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | não                        | lista de textos                                | nenhum    | Ids de mods, namespaces de pacote ou opções `config:` que precisam estar presentes                                                                                   |
| `event`      | sim                        | um dos tipos acima                             | nenhum    | O tipo do evento. Um tipo desconhecido ou ausente é registrado no log e a entrada é ignorada                                                                         |
| `every`      | não                        | int, ticks, no mínimo 1                        | `20`      | Ticks do cliente entre execuções, só para `client_tick`                                                                                                              |
| `filter`     | não                        | objeto                                         | todos     | As chaves de filtro acima                                                                                                                                            |
| `when`       | não                        | objeto                                         | nenhum    | Condições que o cliente consegue testar. Uma chave que ele não consegue ler recusa a entrada, e o log diz qual (veja abaixo)                                         |
| `show`       | não                        | lista de ids de arquivo de HUD                 | nenhum    | Mostra de novo estes elementos do HUD, como `mypack:mana`                                                                                                            |
| `hide`       | não                        | lista de ids de arquivo de HUD                 | nenhum    | Esconde estes elementos do HUD até que um `show` do mesmo id rode                                                                                                    |
| `sound`      | não                        | id de evento de som                            | nenhum    | Toca este som na categoria de interface (UI), sem posição. Um id não registrado é registrado no log uma vez e não toca nada                                          |
| `volume`     | não                        | número                                         | `1.0`     | O volume do som                                                                                                                                                      |
| `pitch`      | não                        | número                                         | `1.0`     | O tom do som                                                                                                                                                         |
| `line`       | `debug_text` obrigatória   | texto com marcadores `{name}`                  | nenhum    | A linha F3 acrescentada. Só permitida em `debug_text`, e obrigatória ali                                                                                             |
| `side`       | não                        | `left` ou `right`                              | `left`    | Em qual coluna do F3 a linha vai. Só para `debug_text`                                                                                                               |
| `color`      | não                        | cor hexadecimal                                | `#000000` | A cor da caixa. Só para `block_highlight`                                                                                                                            |
| `alpha`      | não                        | número de 0 a 1                                | `0.4`     | O nível de transparência da caixa. Só para `block_highlight`                                                                                                         |
| `script`     | não                        | texto                                          | nenhum    | JavaScript inline para rodar, veja [Scripts de cliente](#scripts-de-cliente). Não com `scriptFile`                                                                   |
| `scriptFile` | não                        | caminho                                        | nenhum    | Um caminho em `scripts/` no mesmo namespace, terminando em `.js`                                                                                                     |
| `key`        | `key_press` obrigatória    | id de atalho                                   | nenhum    | O atalho que a entrada escuta, como `mypack:board`. Só para `key_press`                                                                                              |
| `class`      | `client_event` obrigatória | texto                                          | nenhum    | O nome completo da classe de evento a escutar, como em um `mod_event`. Só para `client_event`                                                                        |
| `priority`   | não                        | `highest`, `high`, `normal`, `low` ou `lowest` | `low`     | A prioridade em que o evento é escutado. Só para `client_event`                                                                                                      |
| `bus`        | não                        | `forge`                                        | `forge`   | O barramento de eventos em que a classe é postada. Só `forge` é aceito; qualquer outro barramento é registrado no log e a entrada é ignorada. Só para `client_event` |
| `subclasses` | não                        | booleano                                       | `false`   | `true` também roda a entrada para cada classe de evento que estende `class`. Só para `client_event`                                                                  |

O cliente consegue testar `biomes`, `dimension`, as chaves de relógio, `season`, `environments`, `advancement`, `gameMode`, `worn`, `holds`, `data`, as tags de estágio, `team`, `notTeam`, `anyTeam` e `dietAtLeast`. Não consegue testar `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, nem `objective` com `scoreAtLeast`, `luckAtLeast` ou `luckAtMost`, e uma entrada que usa uma dessas é pulada com um erro. Essa entrada é registrada no log como `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`. Use as demais chaves de `when` como no servidor. Um `when` com um `script` também é recusado: `a client event cannot use a when script, ignoring the entry`.

#### Scripts de cliente

Uma entrada de cliente com `script` ou `scriptFile` o roda na thread do cliente a cada vez que o evento dispara, depois que o `filter` e o `when` da entrada passam. O script recebe o [objeto rdpl do cliente](#o-objeto-rdpl-do-cliente), `player` (também `null` onde indicado) e os valores do seu tipo:

| Tipo                                                           | O script também recebe                                                                                                                                                        | Um resultado `"cancel"`                                                      |
| -------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------- |
| `client_start`, `client_login`, `client_logout`, `client_tick` | Nada além disso. `client_start` e `client_logout` não têm jogador, então `player` é `null`                                                                                    | Pula o `show`, `hide` e `sound` da própria entrada                           |
| `tooltip`                                                      | `item` (a pilha), `lines` (as linhas da dica, como uma lista que o script edita no lugar), `advanced` (verdadeiro com F3+H ligado). `filter.item` escolhe o item              | Nada                                                                         |
| `screen_open`                                                  | `screen` (o nome simples da classe da nova tela, como `InventoryScreen`) e `title` (o texto do título da tela, que pode ficar vazio)                                          | A tela não abre, e as entradas seguintes não rodam                           |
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

`data/<namespace>/scripts/registries/*.json`

O nome do arquivo é você quem escolhe. O RDPL lê todo arquivo JSON da pasta, e as entradas de vários arquivos valem todas. Um script de registro adiciona objetos a um dos registros internos do jogo enquanto o jogo carrega, algo que um pack não consegue fazer de outra forma. Assim como blocos e itens, ele precisa que a categoria `content` tenha `load` ligado e `vanillaClients` desligado.

```json
{
  "registry": "minecraft:item",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Item = java("net.minecraft.world.item.Item");
var Properties = java("net.minecraft.world.item.Item$Properties");
var Food = java("net.minecraft.world.food.FoodProperties$Builder");
var food = new Food().nutrition(4).saturationMod(0.3).build();
registry.register("mypack:script_food", new Item(new Properties().food(food)));
```

| Chave        | Obrigatória  | Valor            | Padrão | O que faz                                                                                                                          |
| ------------ | ------------ | ---------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------- |
| `registry`   | sim          | nome de registro | nenhum | O registro a adicionar, como `minecraft:item` ou `minecraft:block`. Só os registros internos do próprio jogo podem receber adições |
| `script`     | uma das duas | texto            | nenhum | JavaScript em linha a executar                                                                                                     |
| `scriptFile` | uma das duas | caminho          | nenhum | Um caminho dentro de `scripts/` no mesmo namespace, terminando em `.js`                                                            |

O script roda uma vez, quando esse registro abre para registro, depois que todos os mods registraram os seus próprios objetos. Ele recebe duas coisas:

- `registry` tem um método, `register(name, object)`, que adiciona `object` sob `name`.
- `java(className)` devolve uma classe Java pelo seu nome completo, para que o script possa montar o objeto. Todo tipo de script recebe, não só os de registro. Uma classe que não existe falha com `The class <name> was not found`.

O script não recebe `rdpl`, porque ainda não existe mundo.

`register` registra uma mensagem no log e pula o objeto, e o script continua rodando, nestes casos:

- o objeto não é do tipo que o registro guarda: `is not a <type>, not registering it`
- o nome não é um id válido: `could not be registered: not a valid name`
- o nome não está no namespace do próprio pack: `is not in the pack namespace <namespace>, not registering it`
- o nome já está em uso: `is already registered in <registry>, skipping it`
- o próprio registro rejeita o objeto: `could not be registered`

Um sucesso registra no log `Script <name> registered <id> in <registry>`.

O RDPL registra a entrada no log e a ignora nestes casos:

- `registry` faltando: `needs a registry`
- a entrada não tem script: `needs script or scriptFile`
- scripts não podem adicionar a esse registro: `the registry '<name>' is not a registry that scripts can add to, ignoring it`
- nenhum mod fornece o registro: `no mod provides the registry '<name>', ignoring it`

Um script que falha ou passa do limite de tempo é desligado até o próximo recarregamento.

Um objeto registrado desta forma tem só o que o script lhe deu. Um bloco ou item ainda precisa do seu próprio modelo, textura e entradas de idioma.

### Scripts em qualquer definição

Muitas definições aceitam um script ao lado da sua chave de função, sempre com as mesmas quatro chaves de script:

- `script`: o script como texto, escrito inline.
- `scriptFile`: o caminho de um arquivo `.js` sob `scripts/`, como `"scriptFile": "scripts/greet.js"`. Dê `script` ou `scriptFile`, não os dois.
- `args`: um objeto de valores que o script lê como `args`. Um script pode servir a muitas entradas, cada uma com os seus próprios valores.
- `include`: uma lista de caminhos `.js` executados primeiro, no mesmo escopo, para que as funções deles estejam disponíveis ao script. Um caminho que não existe registra `Script <id> not found` uma vez.

As chaves vêm em duas formas. Na forma de objeto, uma chave que recebe um id de função também recebe um objeto com `runs` e as chaves de script:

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

| Lugar                            | Chaves                                       | Forma  |
| -------------------------------- | -------------------------------------------- | ------ |
| Diálogo                          | `opens`, `closes`                            | Objeto |
| Ordem de trabalho                | `wins`                                       | Objeto |
| Configurações de modelo de mundo | `pregenRuns`, `resetRuns`                    | Objeto |
| Raid                             | `starts`, `onWave`, `wins`, `loses`          | Objeto |
| Equipe                           | `leadRuns`                                   | Objeto |
| Resultado de jogo de tabuleiro   | `wins`, `loses`, `draws`                     | Objeto |
| Baralho, uma entrada por carta   | `runs`                                       | Objeto |
| Exposição                        | `onClear`, e o `onEnter` de um nível         | Objeto |
| Reação de fluido                 | `function`                                   | Objeto |
| Regra de zona                    | `enter`, `leave`                             | Objeto |
| Fogo de artifício                | `detonate`                                   | Objeto |
| Arquivo de nível de mob          | `runs`                                       | Plana  |
| Arquivo de regra de dano         | `runs`                                       | Plana  |
| Arquivo de troca de spawn        | `runs`                                       | Plana  |
| Arquivo de agendamento           | `runs`                                       | Plana  |
| Nível de variedade de comida     | `runs`                                       | Plana  |
| Entrada de fase de entidade      | `runs` e `leaveRuns`, um script para os dois | Plana  |
| Carta                            | `runs`                                       | Plana  |
| Resposta de diálogo              | `runs`                                       | Plana  |
| Regra de drop de bloco           | `runs`                                       | Plana  |
| Entrada de drop de mob           | `runs`                                       | Plana  |
| Expiração de portão              | `function`, dentro de `onExpire`             | Plana  |
| Comando de pacote                | `runs`                                       | Plana  |

Quando uma função e um script são dados juntos, a função roda primeiro, depois o script. Uma carta, uma resposta de diálogo e a expiração de um portão são a exceção: ali o script roda primeiro, e quando ele retorna `"cancel"` a função não roda.

Um `when` de uma carta, portão, zona, regra de criação, início ou resposta de diálogo, drop de bloco, drop de mob ou loot de jogador também aceita um membro `script`, ao lado das chaves JSON. O script retorna true ou false, e a condição só vale quando ele retorna true. Para um drop de mob, `when` julga o mob, que o script vê como `entity`.

Um script que retorna `"cancel"` cancela o evento em que o gatilho pode ser cancelado: uma regra de dano (sem dano), a expiração de um portão (o jogador fica pelo resto dessa estadia), uma carta, uma resposta de diálogo (recusada, e o nó é desenhado de novo), um script de drop de bloco ou de drop de mob (os drops são limpos) e uma regra de criação (a criação é recusada).

Um script que falha conta como nenhuma mudança, então um script quebrado nunca quebra a definição ao redor dele. Cada falha registra um erro com o stack trace do script, até o `errorLogLimit` definido na config do mod; depois disso, os erros do script não são registrados até o próximo reload. Um reload limpa `memory`, as funções agendadas e os scripts compilados ao mesmo tempo.

### Onde ficam os arquivos de script

Todos os arquivos de script ficam na pasta `scripts/` do pack. As entradas de evento ficam em `scripts/events/`. Um arquivo `.js` pode ficar em qualquer lugar dentro de `scripts/`, e um valor `scriptFile` é o seu caminho dentro da pasta do namespace: `"scriptFile": "scripts/trophy_altar.js"` lê `<namespace>/scripts/trophy_altar.js`.

Estes também nomeiam um script com `script` ou `scriptFile`, do mesmo jeito:

- um item (veja [Itens](03-blocks-and-items-1.md#itens))
- um arquivo de reescrita de receita (veja [Trocas de receitas](04-crafting-loot-and-trade.md#trocas-de-receitas))
- um comando do pack (veja [Comandos](09-control-2.md#comandos))

Um script de item roda no servidor quando um jogador clica com o botão direito usando o item. Ele recebe `rdpl`, `item` (a pilha naquela mão) e `hand` (o texto `MAIN_HAND` ou `OFF_HAND`). Um resultado `"cancel"` só ignora o `cooldown` do item. O clique com o botão direito em si não é cancelado.

Um script de comando recebe `rdpl`, `sender` (veja [Comandos](09-control-2.md#comandos) para os seus métodos) e uma variável para cada argumento.

Entradas de script de cliente ficam em `scripts/client/`, e os seus arquivos `.js` ficam em `scripts/`, como os outros, nomeados por `scriptFile` do mesmo jeito. Quem os lê é o cliente, não o servidor, e eles fazem parte de [Eventos do cliente](#eventos-do-cliente). Um arquivo de HUD também pode nomear um script para uma parte, veja [Scripts de HUD](#scripts-de-hud). F3+T recarrega os scripts: ele reescaneia os packs, limpa os scripts compilados, as contagens de falha, o `memory()` do cliente e as funções agendadas, e lê os arquivos de novo.

### O objeto rdpl

Um script alcança o jogo pelo `rdpl`. Os membros dele:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| Membro                                               | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ---------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `player`                                             | O jogador, ou `null` quando o evento não tem nenhum                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `level`                                              | O mundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `runCommand(command)`                                | Roda um comando como o jogador, ou no spawn do mundo quando não há jogador, no nível de permissão 2. Retorna true em caso de sucesso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `give(item, count)`                                  | Dá ao jogador uma quantidade de um item                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `actionbar(text)`                                    | Mostra texto na barra de ação do jogador. Não faz nada quando não há jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `cooldown(item, time)`                               | Põe o item em recarga para o jogador pelo tempo dado, um número de ticks ou texto como `"500ms"` ou `"1.5s"` (veja `schedule`). Não faz nada quando não há jogador. Um item desconhecido, ou um tempo que não é número nem esse texto, lança um erro de script, com ou sem jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `card(id, "key=value", ...)`                         | Mostra uma carta ao jogador, com os seus argumentos. Devolve false para um id de carta desconhecido ou quando não há jogador, e true nos outros casos. Um argumento que não seja `key=value` é ignorado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `schedule(time, function)`                           | Roda a função depois desse tempo, e nunca antes de 1 tick. O tempo é um número de ticks, ou texto com um número e `ms` ou `s`, como `"500ms"` ou `"0.3s"`, que pode ser decimal. Texto conta 20 ticks por segundo e arredonda para cima, então `"3s"` são 60 ticks, `"500ms"` são 10, `"0.3s"` são 6 e `"1ms"` é 1. Qualquer outro texto, como `"junk"`, é um erro de script, `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`, e nada é agendado. No máximo 1000 funções podem esperar ao mesmo tempo; as outras são descartadas. Um recarregamento ou a parada do servidor limpa a fila. Uma função agendada por um evento com jogador é descartada se esse jogador estiver offline na hora de rodar                                                                                    |
| `data()`, `data(player)`, `teamData(name)`           | Um armazenamento salvo com `get`, `set`, `has` e `remove`. Guarda texto, números, verdadeiro/falso, objetos, arrays, pilhas de itens e compostos NBT, e fica no save do mundo. `get` devolve um objeto ou um array como uma cópia nova, então altere e use `set` de novo para manter a mudança; uma pilha volta como pilha de item. `set` lança um erro de script, nomeia a chave e mantém o valor antigo quando o valor tem uma função ou qualquer outro objeto Java, um objeto com a chave `rdpl_type`, um objeto que contém a si mesmo, mais de 16 níveis de aninhamento, ou mais de 64 KB quando salvo. Um número é salvo como número, nunca como byte. `data()` é o do mundo, `data(player)` o do jogador, `teamData(name)` o de uma equipe. `data()` e `teamData` devolvem `null` quando o mundo não tem armazenamento. `data(player)` lança um erro de script quando não há jogador |
| `clearData(scope)`                                   | Esvazia um armazenamento salvo. O escopo é `"world"`, `"player"` para o jogador de quem o script roda, ou `"team:<name>"`. Qualquer outro escopo lança um erro de script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `stack(item, count)`, `stack(saved)`                 | Cria uma pilha de itens a partir de um id como `minecraft:diamond` e uma quantidade, ou de um composto de pilha de item salvo, como um composto NBT guardado com `data()`. Um item desconhecido, uma quantidade abaixo de 1 ou um composto salvo vazio lançam um erro de script. Não há `stack(item, count, meta)` nesta versão, já que itens não têm metadados: nomeie o próprio item, como `minecraft:white_wool`. A pilha tem todos os métodos de uma pilha de item                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `sync(name, value)`                                  | Define um valor sincronizado para o jogador, ou para o mundo quando o evento não tem jogador. O valor precisa ser texto, um número ou verdadeiro/falso; qualquer outro valor lança um erro de script. Devolve true quando o valor é definido, e false quando as regras de sincronização o recusam (o log diz por quê)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `syncTo(player, name, value)`                        | O mesmo para outro jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `syncAll(name, value)`                               | O mesmo para o mundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `unsync(name)`                                       | Remove o valor do jogador, ou o do mundo quando o evento não tem jogador. Devolve true quando um valor foi removido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `synced(name)`                                       | Lê um valor sincronizado: o do próprio jogador, depois o do mundo, depois o padrão. Quando o evento não tem jogador, verifica só o valor do mundo e depois o padrão. Devolve `null` quando nenhum está definido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)` | Verifica, adiciona ou remove um estágio: um estágio do GameStages ou uma tag do jogador, conforme o provedor de estágios escolhido pelo pacote (veja [Opções de pacotes](02-how-packs-work.md#opções-de-pacotes)). Sem jogador, `hasStage` devolve false e as outras duas não fazem nada. As tags que um pacote define sobrevivem à morte                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `teamMembers()`                                      | Uma lista somente de leitura dos jogadores online no time do jogador. Vazia sem jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `score(objective)`, `setScore(objective, value)`     | Lê ou define a pontuação do jogador em um objetivo de placar. Sem jogador, `score` devolve 0 e `setScore` não faz nada. `setScore` lança um erro de script para um objetivo desconhecido, com ou sem jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `addScore(objective, points)`                        | Credita pontos ao jogador em um objetivo de pontuação do arquivo `scores` de um pacote, do mesmo jeito que um abate ou uma carta faz, de modo que `individuals`, `teamTotals`, `ends` e as dimensões da regra se apliquem, e uma rodada que atinge a pontuação termina. Não faz nada para um objetivo que nenhum pacote pontua, depois que a rodada acabou, ou sem jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `hasAdvancement(id)`                                 | Verdadeiro quando o jogador tem o avanço                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `rank(entity)`                                       | A chave da faixa de mob que a entidade sorteou, como `mypack:elite`, ou uma string vazia quando ela não tem nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `hearts()`                                           | Os corações do jogador pelas regras de corações, como `10`; `0` sem jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `weight(player)`                                     | O peso carregado do jogador pela regra de pesos de itens, do jeito que a barra de peso o conta. 0 quando nenhum peso está definido, ou para um jogador que a regra não conta, como alguém no modo criativo, a menos que `creative` esteja definido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `world.scan(player, match)`                          | Conta os itens que casam no inventário do jogador e nas caixas de shulker nele. `match` é um id de item, uma forma com `#`, ou uma função que recebe cada pilha                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `world.scanAt(x, y, z, match)`                       | O mesmo, para um bloco de contêiner nessa posição                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `world.scanAt(who, match)`                           | A mesma contagem, para o armazenamento de itens de uma entidade. `who` é a entidade ou o UUID dela como texto. Devolve 0 quando a entidade não está carregada ou não tem armazenamento                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `world.capability(x, y, z, type)`                    | O manipulador do bloco nessa posição para `"items"`, `"fluids"` ou `"energy"`. Primeiro pergunta ao bloco sem lado, depois a cada um dos seis lados. `"items"` também funciona para qualquer bloco de inventário comum. Devolve `null` quando o chunk não está carregado, o bloco não tem esse manipulador, ou `type` é qualquer outra coisa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `world.biome(x, y, z)`                               | O id do bioma na posição, como `minecraft:plains`. Devolve `null` quando a posição não está carregada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `world.nearest(kind, x, y, z)`                       | A estrutura mais próxima desse tipo, como um objeto com `x`, `y` e `z`, ou `null`. `kind` é o nome de uma estrutura que o RDPL colocou, os mesmos nomes que `/rdpl goto` aceita. Ele só lê os lugares que o RDPL já registrou, então nunca procura no mundo; estruturas do vanilla são encontradas com `/locate`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `world.dimension()`                                  | Uma visão somente leitura dos traços da dimensão do mundo, com `beds`, `respawn`, `respawnDimension`, `spawning`, `nether`, `dayLength`, `environments` (os nomes dos ambientes ativos) e `season` (o nome da estação, ou `null`). Uma dimensão sem definição informa os valores do vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `environment(dimension)`                             | Os nomes dos ambientes ativos do id de dimensão, como `["default", "storm"]`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `season(dimension)`                                  | O nome da estação atual do id de dimensão, ou `null` quando ela não tem estações                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `claimAt(pos)`                                       | O nome do dono da claim naquela posição, ou uma string vazia                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `world.placeStructure(template, x, y, z)`            | Coloca um modelo de estrutura na posição. Devolve false quando não existe tal modelo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `world.summon(id, x, y, z, nbt)`                     | Gera uma entidade na posição, com NBT opcional. NBT inválido lança um erro de script (`Bad entity NBT`). Devolve false quando a entidade não pôde ser criada. Com NBT vazio, um mob também recebe a mesma configuração de geração do comando `/summon`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `run(kind, id, args)`                                | Inicia uma carta, diálogo, portão, comando, rodada ou zona para o jogador. `args` é um objeto de pares `key` e `value` que uma carta recebe; os outros tipos o ignoram. Devolve false, e registra o motivo, quando o pack não guarda esse id ou quando é preciso um jogador e não há. Qualquer outro tipo registra `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`, e nada é iniciado                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `loot(table)`                                        | Sorteia a tabela de saque com esse id, como `minecraft:chests/simple_dungeon`, na posição do jogador (o spawn do mundo sem jogador), e devolve as pilhas como uma lista                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `def(kind, id)`                                      | A definição JSON carregada de um tipo, como `cards` ou `dialogs`, só para leitura. O objeto é congelado, então altere uma cópia. Devolve `undefined`, e registra o motivo, para um tipo desconhecido, um arquivo ausente ou inválido, ou quando nenhum script está rodando                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `emit(name, values)`                                 | Dispara o evento de script `pack:<name>` para as entradas de `scripts/events` que o citam, com `values` como os seus bindings. Devolve true quando uma delas cancela, false caso contrário                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

#### O objeto rdpl do cliente

Um script de cliente recebe um `rdpl` menor. Os membros do servidor `data`, `runCommand`, `give`, `summon` e `sync`, e o restante da tabela acima, não existem ali, e chamar um deles é um erro de script que o nomeia.

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note_block.pling"); });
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

Um script de evento, um script de item e uma função agendada recebem estes, além de `java`:

- o objeto `rdpl`
- os valores que o evento fornece (veja a tabela de tipos de evento)
- o que os métodos desses objetos devolvem

Todo script recebe `java(className)`, qualquer que seja o seu tipo. Ele devolve a classe com esse nome completo, como `net.minecraft.world.item.Item`, para que o script possa chamar os métodos estáticos dela ou montar um objeto com `new`. Ele pode carregar qualquer classe do classpath do jogo, sem lista de permissões, e nenhuma classe é recusada, `java.lang.Runtime` e objetos de reflexão inclusive. Se a classe ainda não estiver carregada, a chamada a carrega e inicializa. Um nome que não é uma classe falha com `The class <name> was not found`. Uma classe que precisa de uma classe que este lado não tem, como um servidor usando uma classe cujos métodos citam tipos só do cliente, falha com `The class <name> cannot be used on this side`, nomeando a classe que falta, e o servidor continua rodando. `Packages` não existe em nenhum script.

`rdpl.implement(interfaceName, methods)` devolve um objeto Java que implementa a interface com esse nome completo, para que um script possa entregar um ouvinte a uma classe Java que espera um. `methods` é um objeto cujas propriedades de função são os métodos da interface, como `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`. Uma chamada ao objeto roda a função correspondente na thread do servidor, sob o mesmo limite de tempo e orçamento de tick de qualquer outra execução de script. Os argumentos chegam à função como valores de script, e o resultado dela é convertido para o tipo de retorno do método. Um método que o objeto não tem roda o método padrão da interface, quando ela tem um; caso contrário devolve o valor zero do seu tipo de retorno (0, `false` ou `null`) e registra uma linha. `equals`, `hashCode` e `toString` atuam sobre o próprio objeto. Uma chamada de qualquer thread que não seja a do servidor não roda o script, devolve o valor zero e registra uma linha. Uma função que gera exceção é registrada como qualquer falha de script, e a chamada devolve o valor zero.

### Limites

- Uma execução para depois de 50 ms, e o erro no log nomeia o script. O motor verifica o relógio a cada 10000 instruções, então uma execução pode passar um pouco do limite.
- Um `try`/`catch` não consegue manter uma execução viva além desse limite.
- Os erros são registrados com o caminho do script no pack. Nunca derrubam o jogo.
- `every` e os filtros são checados antes de um script rodar, então uma entrada que não casa custa quase nada.
- Os scripts são compilados uma vez e guardados em cache até `/rdplserver reload`.
- Um script de cliente para depois de 5 ms por execução. Não há configuração para isso, e a mesma verificação do relógio a cada 10000 instruções se aplica, então ele pode passar um pouco do limite.
- Um script que falha ou roda tempo demais três vezes seguidas é desligado até o próximo recarregamento. Uma execução limpa reinicia a contagem, e as falhas contam contra o script, então um script `tooltip` que falha a cada passagem do mouse fica desligado após três passagens. No servidor, `disableOnError` decide quais tipos fazem isso.
- Um script de cliente que é desligado, ou que falha, só é registrado em `logs/rdpl.log` na pasta de execução do cliente. Ninguém é avisado no chat.
- Uma mensagem enviada com `rdpl.send` tem no máximo 2048 bytes de JSON sob um nome de até 96 caracteres, e o servidor aceita uma por jogador a cada `every` ticks. Veja [Mensagens de um cliente](#mensagens-de-um-cliente).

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

| Configuração            | Tipo                                | Padrão  | O que faz                                                                                                                                                                                                                                                                                                            |
| ----------------------- | ----------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | lista de tipos de evento, ou `none` | vazio   | Os tipos que desligam um script até o próximo reload quando ele falha ou roda por tempo demais. Vazio mantém o padrão: todos os tipos, exceto `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` e `player_login`. `none` não desliga script algum. Uma lista substitui o conjunto padrão |
| `errorLogLimit`         | número inteiro, `0` para sem limite | `0`     | Quantos erros o log registra para um script. Ao atingir o limite, uma linha diz que o script registrou esse tanto, e os erros seguintes não são registrados até o próximo reload                                                                                                                                     |
| `timeLimitMs`           | milissegundos, no mínimo 1          | `50`    | Quanto tempo uma execução de script pode levar antes de ser interrompida                                                                                                                                                                                                                                             |
| `tickBudgetMs`          | milissegundos, `0` para sem limite  | `0`     | O máximo que todos os scripts juntos podem usar em um tick do servidor. Uma execução de script que começaria depois disso espera o próximo tick, e as funções agendadas vencidas esperam na fila por ele                                                                                                             |
| `maxScheduledPerScript` | número inteiro, `0` para sem limite | `0`     | Quantas funções agendadas um script pode ter esperando ao mesmo tempo. As excedentes são descartadas                                                                                                                                                                                                                 |
| `respectClaims`         | `true` ou `false`                   | `false` | `true`: `placeStructure`, `summon`, a forma com posição de `capability` e de `scanAt` recusam um ponto dentro de um claim em que o jogador do script não pode construir. Sem jogador, qualquer claim recusa. `false` ignora os claims                                                                                |
| `stopOnCancel`          | `true` ou `false`                   | `true`  | `true`: uma entrada `mod_event` ou de hook para no primeiro cancelamento do seu evento. `false`: as demais entradas ainda rodam. Todo outro evento sempre para no primeiro cancelamento                                                                                                                              |

## A camada de controle

*controle*

Tudo o que interrompe ou altera a geração é agrupado, e cada grupo tem uma chave na categoria `control` da config, com três valores:

| Valor     | O que significa                                                            |
| --------- | -------------------------------------------------------------------------- |
| `default` | O pacote decide. Os padrões deste mod preenchem o que ele deixa de fora    |
| `global`  | As configurações do pacote são ignoradas e os padrões deste mod são usados |
| `off`     | O grupo é totalmente desativado e nenhum pacote pode ativá-lo              |

Os grupos são `ores`, `generators`, `biomes`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands` e `server`.

As configurações são resolvidas em **seção de bioma → modelo de mundo → config**. A config decide apenas quem vence; as próprias configurações vão no bloco `settings` de um modelo de mundo. Versões anteriores também as liam da config: um valor deixado ali é ignorado, então mova-o para um modelo de mundo:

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

Com o controle de um grupo em `default`, elas prevalecem; em `global`, são ignoradas e os padrões são usados; e em `off`, o grupo inteiro não faz nada, não importa o que qualquer pacote diga. Uma chave que um modelo nomeia e que nada lê é avisada uma vez no log, e o mesmo vale para uma chave em uma seção `biomes` que não é uma configuração de vila.

O arquivo de config é `config/resourcedatapackloader-common.toml`. Toda chave abaixo marcada como **apenas config** tem o mesmo nome ali, sob a sua categoria, e uma lista é escrita como a lista TOML que o formato de config do jogo usa.

## O que cada grupo faz

*controle*

Toda configuração abaixo é lida por meio do seu grupo, de modo que a chave `control` do grupo decide se o valor de um pacote é lido. Uma configuração que um pacote pode definir aparece no bloco `settings` de um modelo de mundo com o mesmo nome; uma marcada como **apenas config** é lida somente da config, e um pacote que a escreva recebe um aviso e é ignorado. Os padrões são os da config.

### Minérios

*o que cada grupo faz*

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

| Configuração                     | Tipo                 | Padrão          | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| -------------------------------- | -------------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | booleano             | `false`         | `true`: impede que todo mod, e o próprio Minecraft, gere minérios. Apenas os mods em oreWhitelist ainda geram. Um minério é uma placed feature construída sobre a feature de minério ou de minério disperso do jogo, aquelas para as quais a 1.12.2 disparava seu evento de minério, o que abrange os minérios do Minecraft e da maioria dos mods, terra, cascalho e os tipos de pedra. As entradas de worldgen do próprio pacote nunca são bloqueadas, nem por isto nem por oreTypes. `false`: nenhum minério é bloqueado |
| `logBlockedOres`                 | booleano             | `true`          | `true`: registra no log a primeira vez que cada mod e tipo de minério é barrado. `false`: nada é registrado para isso                                                                                                                                                                                                                                                                                                                                                                                                      |
| `oreWhitelist`                   | lista de ids de mods | `["minecraft"]` | Os mods ainda autorizados a gerar minério enquanto `blockOres` é `true`                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `prospectItems`                  | lista                | vazio           | Itens que prospectam entradas de worldgen em forma de veio quando um jogador agachado quebra um bloco com um deles, como item=entrada\|entrada[,raio em chunks] ou item=*[,raio], p. ex. minecraft:compass=iron_vein\|coal_seam ou mypack:rod=*,12. A leitura nomeia o minério e uma direção da bússola                                                                                                                                                                                                                    |
| `prospectItemsAreBlacklist`      | booleano             | `false`         | `true`: a lista de cada item são as entradas que ele não lê. `false`: a lista de cada item são as entradas que ele lê                                                                                                                                                                                                                                                                                                                                                                                                      |
| `prospectDrops`                  | booleano             | `false`         | `true`: um bloco quebrado no modo de prospecção ainda solta itens e dá experiência. `false`: a amostra é consumida                                                                                                                                                                                                                                                                                                                                                                                                         |
| `prospectSlow`                   | int, 1 a 100         | `2`             | Quantas vezes mais tempo um jogador agachado com um item marcado leva para quebrar um bloco. `1` é a velocidade normal                                                                                                                                                                                                                                                                                                                                                                                                     |
| `prospectWear`                   | int, 2 a 1000        | `2`             | Quantas vezes o desgaste normal uma quebra de prospecção custa à ferramenta. `2`, o dobro, é o mínimo permitido, e um item sem durabilidade não paga nada                                                                                                                                                                                                                                                                                                                                                                  |
| `oreTypes`                       | lista                | vazio           | Tipos de minério a que isto se aplica, quem quer que os gere e o que quer que a whitelist diga. Tipos conhecidos: COAL, IRON, COPPER, GOLD, REDSTONE, DIAMOND, LAPIS, EMERALD, QUARTZ, DIRT, GRAVEL, DIORITE, GRANITE, ANDESITE, TUFF, CLAY, SILVERFISH, CUSTOM para qualquer outro minério                                                                                                                                                                                                                                |
| `oreTypesAreBlacklist`           | booleano             | `true`          | `true`: os tipos em `oreTypes` são os bloqueados. `false`: apenas esses tipos geram                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `blockOreDimensions`             | lista                | vazio           | As dimensões a que o bloqueio de minérios se aplica, vazio significando todas. Uma dimensão fora do escopo não é tocada de modo algum, de forma que os minérios de outro mod geram ali enquanto o overworld permanece bloqueado                                                                                                                                                                                                                                                                                            |
| `blockOreDimensionsAreBlacklist` | booleano             | `false`         | `true`: as dimensões listadas são as deixadas em paz. `false`: só as dimensões listadas são afetadas                                                                                                                                                                                                                                                                                                                                                                                                                       |

### Biomas

*o que cada grupo faz*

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

`control.biomes` decide este grupo. Bloqueio de biomas por mod e por nome, e o que os substitui.

| Configuração                       | Tipo                 | Padrão                    | O que faz                                                                                                                                                                                                                                                                                                                                           |
| ---------------------------------- | -------------------- | ------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `logBlockedBiomes`                 | booleano             | `true`                    | `true`: registra no log uma contagem por mod de quais biomas foram bloqueados. `false`: nada é registrado                                                                                                                                                                                                                                           |
| `blockBiomes`                      | booleano             | `false`                   | `true`: impede que todo bioma gere, exceto os dos mods em biomeWhitelist. Os biomas bloqueados viram o bioma vazio, ou o que os roles e o fallback do modelo de mundo nomearem. Bloquear todo bioma enquanto o modelo de mundo é vazio, sem roles e com padrão vazio, faz das voidWorldDimensions um mundo vazio. `false`: nenhum bioma é bloqueado |
| `biomeWhitelist`                   | lista de ids de mods | `["minecraft"]`           | Os mods cujos biomas ainda geram enquanto `blockBiomes` é `true`. Um bioma de pacote usa o namespace do pacote                                                                                                                                                                                                                                      |
| `biomeNames`                       | lista                | vazio                     | Biomas a que isto se aplica, por id como minecraft:birch_forest ou pelo nome que o jogo mostra, como Floresta de Bétulas. Como blacklist, são bloqueados seja quem for o dono. Como whitelist, um bioma listado ainda precisa que seu mod esteja em biomeWhitelist enquanto blockBiomes é `true`                                                    |
| `biomeNamesAreBlacklist`           | booleano             | `true`                    | `true`: os nomes em `biomeNames` são bloqueados. `false`: apenas esses nomes geram                                                                                                                                                                                                                                                                  |
| `blockBiomeDimensions`             | lista                | `["minecraft:overworld"]` | As dimensões a que o bloqueio de biomas se aplica. Vazio significa todas                                                                                                                                                                                                                                                                            |
| `blockBiomeDimensionsAreBlacklist` | booleano             | `false`                   | `true`: o bloqueio pula as dimensões listadas. `false`: aplica-se apenas a elas                                                                                                                                                                                                                                                                     |

`biomeNames`, `biomeWhitelist` e `flatBedrockBiomes` também aceitam entradas de padrão e combinadas, além de nomes simples. Isto bloqueia o badlands e todo bioma cujo nome de registro termina em `ocean`, e todo bioma com `ocean` no nome que seja o oceano profundo ou o oceano frio:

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

| Entrada                 | Casa com                                                                                                                                                    |
| ----------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"name"`                | Um nome amigável ou um nome de registro completo, em qualquer caixa de letras                                                                               |
| `"#tag"`                | Biomas em uma tag de bioma, como `#minecraft:is_ocean`, ou uma palavra de tipo de bioma, como `#ocean`. Não vale em `biomeWhitelist`                        |
| `{"regex": "<padrão>"}` | Biomas cujo nome de registro completo, como `minecraft:deep_ocean`, casa com o padrão inteiro. Em `biomeWhitelist` a entrada testa o bioma, não o id do mod |
| `{"and": [<entradas>]}` | Biomas que casam com todas as entradas dentro                                                                                                               |
| `{"or": [<entradas>]}`  | Biomas que casam com pelo menos uma entrada dentro                                                                                                          |

Uma entrada dentro de `and` ou `or` é um nome simples ou outro objeto. Um padrão que não é uma expressão regular válida é registrado no log com o arquivo, a lista e o padrão, e a sua entrada é ignorada. Um padrão que não casa com nenhum bioma registrado também é registrado no log. Veja a página de referência para a tabela completa.

#### Características e lagos por bioma

*o que cada grupo faz*

**Uma entrada de bioma pode remover características do mundo e adicionar um lago.** O objeto `biomes` dentro de `settings` recebe uma entrada por bioma, nomeada pelo seu id ou por um nome amigável. `remove_features` lista as características que deixam de gerar nos biomas que a entrada nomeia. `lakes` adiciona neles um lago de um bloco escolhido.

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

| Chave             | Tipo           | Padrão | O que faz                                                                                                                                                                                                                                             |
| ----------------- | -------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `remove_features` | lista de ids   | nenhum | Características colocadas que deixam de gerar nos biomas que a entrada nomeia, por id como `minecraft:trees_plains`. Um id ao qual nenhuma característica colocada do jogo, de um mod ou de um pacote responde é registrado no log uma vez e ignorado |
| `lakes`           | objeto         | nenhum | Adiciona um lago de `block` nos biomas que a entrada nomeia, como uma característica colocada própria. Um lago de lava fica subterrâneo, um lago de qualquer outro bloco fica na superfície                                                           |
| `lakes.block`     | id de bloco    | nenhum | O bloco com que o lago é preenchido, `minecraft:water`, `minecraft:lava` ou qualquer outro bloco. Obrigatório                                                                                                                                         |
| `lakes.chance`    | número inteiro | `4`    | Um chunk em cada tantos ganha um lago. `1` é todo chunk. Um valor que não seja um número inteiro de 1 ou mais é registrado no log e `4` é usado                                                                                                       |

### Geradores

*o que cada grupo faz*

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

`control.generators` decide este grupo. Bloqueio da geração de mundo de outros mods por mod e pelo que ela produz. Um gerador é uma placed feature, pertencente ao namespace do seu id; as features do próprio Minecraft, deste mod e as entradas de worldgen de um pacote nunca são bloqueadas.

| Configuração                           | Tipo                                 | Padrão                    | O que faz                                                                                                                                                                                                                                                                                                |
| -------------------------------------- | ------------------------------------ | ------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | booleano                             | `false`                   | `true`: impede que todo mod gere por meio de suas próprias placed features, que é como os mods adicionam ilhas de slime, cristais de caverna e coisas assim. Apenas os mods em generatorWhitelist ainda geram. `false`: nenhum gerador é bloqueado                                                       |
| `generatorWhitelist`                   | lista de ids de mods                 | `["minecraft"]`           | Os mods ainda autorizados a gerar enquanto `blockWorldGenerators` é `true`                                                                                                                                                                                                                               |
| `blockedGenerators`                    | lista de ids de mods ou partes de id | vazio                     | Geradores individuais bloqueados de vez, o que quer que a whitelist diga, por id de mod ou por parte do id de uma placed feature                                                                                                                                                                         |
| `blockGeneratorDimensions`             | lista                                | `["minecraft:overworld"]` | As dimensões a que o bloqueio de geradores se aplica. Vazio significa todas                                                                                                                                                                                                                              |
| `blockGeneratorDimensionsAreBlacklist` | booleano                             | `false`                   | `true`: o bloqueio pula as dimensões listadas. `false`: aplica-se apenas a elas                                                                                                                                                                                                                          |
| `generatorTypes`                       | lista                                | vazio                     | Tipos a que isto se aplica, quem quer que seja o dono do gerador e o que quer que a whitelist diga: `ores`, `structures`, `flora`, `lakes`, `terrain`, ou `unknown` para os que nada reconheceu. O tipo vem de palavras no id da feature, de modo que `crystal_ore` é ores e `slime_island` é structures |
| `generatorTypesAreBlacklist`           | booleano                             | `true`                    | `true`: os tipos em `generatorTypes` são os bloqueados. `false`: apenas esses tipos geram                                                                                                                                                                                                                |
| `generatorTypeMap`                     | lista de `pattern=type`              | vazio                     | Tipos para geradores que o id não descreve, sendo o padrão um id de mod ou parte do id de uma feature, p. ex. mymod=ores. As entradas mapeadas são verificadas antes das palavras integradas, de modo que também corrigem uma que as palavras leiam de modo errado                                       |
| `logBlockedGenerators`                 | booleano                             | `true`                    | `true`: registra no log cada gerador com o tipo que recebeu na primeira vez que é bloqueado. `/rdplserver generators` mostra os totais acumulados por mod e tipo. `false`: nenhuma linha de log é escrita para ele                                                                                       |

### Substituições

*o que cada grupo faz*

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

| Configuração                             | Tipo              | Padrão  | O que faz                                                                                                                                                                                                                                                           |
| ---------------------------------------- | ----------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | lista             | vazio   | Blocos trocados nos chunks conforme carregam, escritos como bloco=bloco com um estado opcional de cada lado, como minecraft:andesite=minecraft:stone ou minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]. Cada chunk é processado uma vez, os novos inclusive |
| `blockReplacementDimensions`             | lista             | vazio   | As dimensões a que isto se aplica. Vazio significa todas                                                                                                                                                                                                            |
| `blockReplacementDimensionsAreBlacklist` | booleano          | `false` | `true`: a substituição pula as dimensões listadas. `false`: aplica-se apenas a elas                                                                                                                                                                                 |
| `blockReplacementMinHeight`              | int, -2032 a 2031 | `-64`   | O menor y que ela examina                                                                                                                                                                                                                                           |
| `blockReplacementMaxHeight`              | int, -2032 a 2031 | `319`   | O maior y que ela examina                                                                                                                                                                                                                                           |
| `blockReplacementKey`                    | texto             | `0000`  | Altere-a e todo chunk passa pela substituição de novo                                                                                                                                                                                                               |
| `logBlockReplacements`                   | booleano          | `true`  | `true`: registra no log a primeira vez que cada substituição é feita, e um total quando um mundo se atualiza. `false`: nada é registrado para ela                                                                                                                   |

### Vilas e cidades

*o que cada grupo faz*

`control.villages` decide este grupo. As ruas de cidades e vilas que um pacote traça: sua forma, ornamentação, pontes, túneis, trilhos, terrenos e praça.

#### Estradas de vilas

*vilas e cidades*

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

**Misturando blocos.** Algumas configurações de bloco aceitam uma mistura em vez de um único bloco: blocos separados por vírgulas, cada um seguido de um espaço e um peso, como em `"minecraft:stone_bricks 3, minecraft:cobblestone 1"`. Um bloco sem peso conta uma vez. Cada bloco colocado sorteia a mistura a partir da seed do mundo e de sua posição, de modo que o mesmo mundo sempre constrói o mesmo padrão. As configurações que aceitam uma mistura são `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock` e `villageSewerMossBlock`. Toda outra configuração de bloco usa o primeiro bloco de uma mistura em todo lugar.

| Configuração               | Tipo                   | Padrão                 | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| -------------------------- | ---------------------- | ---------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`         | texto                  | vazio                  | A superfície da estrada quando terrainAdaptation traça estradas de cidade. Vazio mantém o bloco que o bioma usaria: arenito sobre areia, terracota sobre badlands, caminho de terra sobre solo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePathExtraWidth`    | int, 0 ou mais         | `0`                    | Blocos extras de largura de estrada de cada lado além dos 3 usuais, quando terrainAdaptation traça as estradas. Alarga as próprias ruas, de modo que os blocos entre elas se afastam das estradas largas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villageBlockSizes`        | lista de `size=weight` | vazio                  | Qual a profundidade dos quarteirões entre as ruas paralelas de uma cidade, sorteada uma vez por distrito a partir da posição de sua praça. Vazio dimensiona todo quarteirão para o maior terreno que o pacote traz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villageCitySpacing`       | int, 0 a 256           | `16`                   | A que distância uns dos outros os distritos de cidade são semeados, em distritos dimensionados a partir dos terrenos (o dobro do maior terreno, mais uma praça e uma rua de cada lado, arredondado para 16 blocos, no mínimo 96): um distrito em cada quadrado desse tamanho abriga uma cidade, e em 1 todo distrito é uma, uma praça com o poço no centro e ruas saindo dela que se unem às do distrito seguinte. 0 não semeia nenhuma. Quando o pacote não o define, `structureSpacing` villages=chunks o define, no mínimo 9 chunks. Um quadrado funda sua cidade em seu distrito mais plano, com no máximo 10 blocos do ponto mais alto ao mais baixo, em um bioma de vila (`structureBiomes` villages= os escolhe), e não onde uma mansão da floresta poderia começar; `structureSeparation`, `structureMinDistanceFromSpawn` e `structureMost` villages= mantêm as cidades afastadas como mantinham as vilas, e `structureAt` villages=x,z funda cidades apenas onde as fixa. Uma cidade cresce apenas sobre distritos ao alcance de seu primeiro poço cujo terreno sobe no máximo 6 blocos e permanece acima do nível da água, e uma cidade de dois terrenos e poços ou menos não é construída |
| `villagePathAlleyBlock`    | bloco                  | vazio                  | A superfície de uma viela, uma estrada estreita demais para levar linhas e calçadas. Uma viela corre entre as calçadas das ruas que ela encontra e não leva nenhuma própria, e nenhuma faixa de pedestres é pintada onde ela encontra uma rua. Vazio traça as vielas com o bloco da estrada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathAlleyChance`   | int, 0 ou mais         | `0`                    | A chance percentual de uma rua ser traçada como viela em vez de em sua largura total. 0 não traça vielas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathMinimumWidth`  | int, 0 ou mais         | `0`                    | A rua mais estreita permitida. Uma rua que seria traçada mais estreita que isto não é traçada de modo algum, e o distrito se organiza em torno da lacuna. 0 nunca recusa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathFlatRun`       | int, 0 ou mais         | `6`                    | As ruas mantêm cada declive por ao menos esta quantidade de blocos antes de degrau, ancoradas às coordenadas do mundo para que os segmentos concordem entre as peças. 0 ou 1 deixa uma rua dar um degrau a cada bloco                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePlotsLeast`        | int, 0 ou mais         | `0`                    | Quantos terrenos uma cidade alcança ao crescer: distritos são acrescentados anel a anel em torno de seu centro até conterem ao menos esta quantidade, nunca mais que villagePlotsMost. 0 traça apenas o distrito central                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePlotsMost`         | int, 0 ou mais         | `0`                    | O máximo de terrenos que uma cidade pode conter: o crescimento para antes do distrito que o ultrapassaria e nenhum distrito acomoda mais, e um distrito que o atinge deixa de fora as vielas que nenhum terreno margeia. 0 não define teto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villagePlotsBackRow`      | booleano               | `true`                 | `true`: depois que a vila cresceu, uma segunda passada acomoda um terreno diretamente atrás de cada terreno que dá para uma rua, voltado para ela, com o mesmo sorteio e o mesmo teste de espaço, de modo que o interior de um quarteirão entre duas ruas é construído em vez de deixado vazio. `false`: o interior de um quarteirão entre duas ruas fica vazio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villageTieStreets`        | booleano               | `true`                 | `true`: um distrito que não consegue estender suas ruas até a vila existente recebe uma rua de ligação reta traçada até a rua mais próxima com que se alinha. `false`: tal distrito é desfeito                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villageLayout`            | texto                  | vazio                  | Um mapa de cidade traçado em vez de planejar o distrito, nomeado como mypack:downtown e lido da pasta citymaps desse pacote. Vazio planeja o distrito como de costume                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathCenterBlock`   | bloco                  | vazio                  | Uma linha central ao longo do meio da estrada. Vazio não desenha nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathCenterDash`    | int, 0 ou mais         | `0`                    | Tracejado dessa linha: N blocos de linha, depois um de estrada. Ancorado às coordenadas do mundo, de modo que os traços de uma peça de estrada continuam na seguinte. `0` a mantém contínua                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathLineBlock`     | bloco                  | vazio                  | Linhas de borda entre a estrada e a calçada. Vazio não desenha nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathSidewalkBlock` | bloco                  | vazio                  | Calçadas, traçadas no nível da estrada fora das linhas de borda. Vazio não traça nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathSidewalkWidth` | int, 0 ou mais         | `2`                    | Qual a largura de cada calçada, uma vez definido `villagePathSidewalkBlock`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathLampBlock`     | texto                  | `minecraft:oak_fence`  | O bloco de que um poste de luz ao longo de uma rua é construído, empilhado com villagePathLampHeight de altura sobre o meio-fio. Uma rua ou viela tem um em cada ponta, um onde outra rua a encontra e um a cada 7 a 12 blocos entre eles, em seu lado mais baixo e no outro apenas onde ele não tem espaço, e um beco sem saída o cerca de postes na borda. Nenhum fica sobre uma ponte, em um túnel ou a menos de dois blocos de uma porta. Vazio não coloca postes de luz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathLampHeight`    | int, 1 ou mais         | `3`                    | Quantos blocos de altura o poste tem antes da cabeça                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathLampTopBlock`  | bloco                  | `minecraft:black_wool` | A cabeça no topo do poste. Vazio a deixa nua                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathLampSideBlock` | bloco                  | `minecraft:torch`      | A luz pendurada de cada lado da cabeça, voltada para fora. Vazio não pendura nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathLampStructure` | texto                  | vazio                  | Um arquivo de estrutura colocado como o poste inteiro, em vez de empilhar os três blocos do poste, nomeado como `mypack:street_lamp` e lido da pasta `structures` desse pacote. Ele é centralizado no ponto do poste com sua camada mais baixa sobre o meio-fio, e os blocos que ele traça são retidos para que nada mais os sobrescreva. Vazio empilha os blocos                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villageWellStructure`     | lista                  | vazio                  | Arquivos de estrutura colocados como peça central de toda praça, uma entrada ponderada por linha escrita nome=peso como mypack:plaza_spire=3, sorteada uma vez por praça. Ela é centralizada em um quadrado de seis blocos limpo e pavimentado com villagePathBlock, com sua camada mais baixa sobre esse piso. Vazio, a parcela vazia, ou uma estrutura que não pode ser carregada constrói ali o poço do próprio jogo. Uma entrada que não esteja escrita nome=peso é deixada de fora                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathDeadEnds`      | lista                  | vazio                  | Como uma rua sem saída é fechada, uma entrada por linha, sorteada por ponta: sidewalk pavimenta a fileira final com o bloco da calçada e barrier coloca villagePathBridgeBarrierBlock ao longo dela com villagePathBridgeBarrierHeight de altura; qualquer outra entrada é ignorada. Elas fecham apenas uma ponta que não formou um beco sem saída, um estilo cujo bloco não está definido sai do sorteio, e uma ponta de viela aceita apenas barrier. Vazio deixa tais pontas abertas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathIntersects`    | lista                  | vazio                  | Desenhos pintados nos cruzamentos, nomeados por chave de registro a partir de `<namespace>/pathintersects/` de um pacote. Uma entrada pinta todo cruzamento igual; várias são escolhidas por cruzamento conforme o peso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |

**Desenhos de cruzamento.** `villagePathIntersects` nomeia arquivos que um pacote traz, cada um um pequeno desenho do que pintar onde as estradas se encontram, traçado como fileiras de caracteres únicos, um caractere por bloco.

`<namespace>/pathintersects/*.json`

O caminho do arquivo é a chave de registro do desenho, que `villagePathIntersects` então nomeia.

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:yellow_wool" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| Chave    | Valor                                | Padrão            | O que faz                                                                                                                                                                                                                                                                                   |
| -------- | ------------------------------------ | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`   | texto                                | o nome do arquivo | Um rótulo para o desenho. Não muda como ele é pintado                                                                                                                                                                                                                                       |
| `weight` | int, 1 ou mais                       | `1`               | Fatia dos cruzamentos que este desenho ganha quando vários são listados                                                                                                                                                                                                                     |
| `legend` | objeto de um caractere para um bloco | nenhum            | Os caracteres que as fileiras podem usar além dos papéis abaixo. Um caractere que já é um papel é recusado com uma linha no log                                                                                                                                                             |
| `mouth`  | lista de textos                      | nenhum            | Fileiras pintadas em cada acesso, fora da estrada que cruza. A primeira fileira é a mais próxima do cruzamento e as demais seguem para fora. Os caracteres correm no sentido da largura da estrada e se repetem onde uma fileira é mais curta que a largura da estrada                      |
| `corner` | lista de textos                      | nenhum            | Fileiras pintadas dentro do próprio cruzamento. A primeira fileira é a mais próxima da borda da estrada que cruza e, dentro de uma fileira, o primeiro caractere é o mais próximo da borda da própria estrada, avançando para dentro. Uma célula que o desenho não alcança é deixada em paz |

Cinco caracteres são papéis e não blocos, então acompanham o que quer que a estrada já tenha como acabamento: `r` é a superfície da estrada, `l` a linha de borda, `s` a calçada, `.` deixa o bloco exatamente como estava, e `c` é reservado e pinta a superfície da estrada. Um papel cujo bloco o pacote nunca definiu recua para a superfície da estrada, e qualquer outro caractere é procurado na `legend`, recuando também para a superfície da estrada. Um desenho sem `mouth` nem `corner` é descartado, com uma linha no log.

Qual desenho um cruzamento recebe é calculado a partir da seed do mundo e da posição do próprio cruzamento, de modo que o mesmo mundo sempre pinta os mesmos cruzamentos. Um desenho só é pintado onde três ou mais ruas se encontram, em um cruzamento ou na praça de um poço; duas ruas que se encontram resultam em um cotovelo simples.

#### Pontes e cais de vilas

*vilas e cidades*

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

| Configuração                     | Tipo           | Padrão                                     | O que faz                                                                                                                                                                                                                                                                                                                                                                                      |
| -------------------------------- | -------------- | ------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | texto          | vazio                                      | A própria superfície onde o solo é rocha nua, e os cais e pernas sob uma rua sobre a água. Vazio mantém o cascalho do vanilla, arenito em cidades do deserto                                                                                                                                                                                                                                   |
| `villagePathBridgeBlock`         | texto          | vazio                                      | O bloco com que uma rua ou cais atravessa a água. Vazio faz o tabuleiro com tábuas da madeira da vila: acácia em uma vila de savana, abeto em uma vila de taiga, carvalho nas demais                                                                                                                                                                                                           |
| `villagePathBridgeSidewalkBlock` | bloco          | vazio                                      | Faz o tabuleiro da calçada onde uma estrada atravessa a água. Vazio estende por cima o bloco de calçada normal                                                                                                                                                                                                                                                                                 |
| `villagePathBridgeBarrierBlock`  | bloco          | vazio                                      | Barreiras empilhadas ao longo das duas bordas do tabuleiro de uma ponte. Nenhuma fica onde o tabuleiro repousa sobre o solo. Vazio não constrói nenhuma                                                                                                                                                                                                                                        |
| `villagePathBridgeBarrierHeight` | int, 1 ou mais | `1`                                        | Quantos blocos de altura essas barreiras têm                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathBridgeDrop`          | int, 0 ou mais | `0`                                        | O quanto o declive de uma estrada precisa estar livre do solo antes que o vão sob ela seja coberto por ponte em vez de preenchido maciço. `0` mantém as estradas no solo: elas atravessam a água com ponte e nada mais. `3` é a regra que um cavalete ferroviário segue. Isto move o declive, não apenas a ornamentação                                                                        |
| `villagePathVergeBlock`          | texto          | vazio                                      | O bloco com que o solo ao lado de uma rua e sob um terreno é preenchido onde a cidade tem de fazer terra: os sulcos entre terrenos e o aterro até uma rua através de uma lacuna, que é revestido com villagePathBridgeBlock em vez disso onde a rua ali é uma ponte. Vazio segue o solo em que está, areia, terracota, cascalho ou terra com grama por cima onde seria terra                   |
| `villagePathVergeWaterBlock`     | bloco          | `minecraft:oak_planks`                     | No que esse aterro se transforma onde está sobre a água, para que uma margem levada para um lago não seja uma coluna de terra. Ela reveste também um degrau de pedra deixado sobre a água                                                                                                                                                                                                      |
| `villagePathBridgeFrameBlock`    | bloco          | vazio                                      | Uma moldura aérea sobre uma ponte longa: um poste de cada lado do tabuleiro e uma viga no topo. Cada moldura leva um pilar até o chão sob o tabuleiro, e nenhum poste de luz é erguido na fileira em que ela está. Vazio não constrói nenhuma                                                                                                                                                  |
| `villagePathBridgeFrameTopBlock` | bloco          | vazio                                      | A viga no topo dessa moldura. Vazio usa `villagePathBridgeFrameBlock`                                                                                                                                                                                                                                                                                                                          |
| `villagePathBridgeFrameHeight`   | int, 1 ou mais | `4`                                        | Quantos blocos de vão livre a moldura deixa sobre o tabuleiro, ficando a viga um bloco acima disso                                                                                                                                                                                                                                                                                             |
| `villagePathBridgeFrameRun`      | int, 1 ou mais | `24`                                       | A quantas fileiras de distância as molduras ficam quando uma ponte é longa o bastante para várias. Elas são distribuídas simetricamente em torno do meio do trecho em ponte                                                                                                                                                                                                                    |
| `villagePathBridgeFrameLeast`    | int, 1 ou mais | `24`                                       | O menor trecho em ponte que recebe uma moldura. Uma ponte mais curta é deixada simples                                                                                                                                                                                                                                                                                                         |
| `villagePathPiers`               | lista          | vazio                                      | Estilos de cais para uma rua sem saída sobre a água: a cauda em ponte vira um cais em vez de uma ponte para lugar nenhum. Os estilos são railed, pilings e boardwalk; várias entradas sorteiam uma por cais. Vazio deixa tal cauda como ponte simples                                                                                                                                          |
| `villagePathPierCargo`           | lista          | vazio                                      | Carga posta ao longo do lado interno das grades de um cais, como entradas bloco=peso, bloco=peso,altura para empilhá-la, ou empty=peso para a parcela deixada livre. Um bloco pode levar seu estado entre colchetes, e um com facing se volta para o meio do cais. Uma altura que não seja de 1 a 8 empilha um bloco. Toda outra fileira sorteia a lista em cada lado. Vazio deixa os cais nus |
| `villagePathPierLoot`            | texto          | `resourcedatapackloader:chests/pier_cargo` | A tabela de saque de que os blocos de carga com inventário são preenchidos, sorteada na primeira vez que um é aberto. Um pacote pode substituir a tabela integrada fornecendo sua própria tabela de saque com esse nome. Vazio os deixa vazios                                                                                                                                                 |

#### Túneis de vilas

*vilas e cidades*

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

| Configuração                  | Tipo           | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                                          |
| ----------------------------- | -------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villagePathTunnelBlock`      | texto          | vazio  | O bloco com que uma rua é revestida onde atravessa um morro em vez de cortá-lo a céu aberto: as paredes de cada lado da perfuração e o teto sobre ela. Vazio não perfura túneis e deixa a rua subir o morro                                                                                                                                                        |
| `villagePathTunnelDepth`      | int, 1 ou mais | `10`   | Quanto solo precisa estar sobre a superfície da estrada antes que um trecho seja perfurado em vez de cortado. Uma elevação enterrada tão fundo por doze fileiras ou mais é mantida nivelada e perfurada, suas aproximações mais rasas cortadas a céu aberto; uma lombada mais curta é cortada como antes. Só conta quando `villagePathTunnelBlock` nomeia um bloco |
| `villagePathTunnelLightBlock` | bloco          | vazio  | Uma luz embutida no teto do túnel ao longo de sua linha central. Vazio não ilumina nada                                                                                                                                                                                                                                                                            |
| `villagePathTunnelLightRun`   | int, 1 ou mais | `8`    | A quantos blocos de distância essas luzes ficam. Ancoradas às coordenadas do mundo, de modo que as luzes de uma peça de estrada continuam na seguinte; um túnel curto demais para alcançar um desses pontos é iluminado uma vez, no meio                                                                                                                           |

#### Esgotos de vilas

*vilas e cidades*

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

| Configuração               | Tipo           | Padrão            | O que faz                                                                                                                                                                                                                                                                                                                                                                    |
| -------------------------- | -------------- | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | nome de bloco  | vazio             | O bloco com que um esgoto é revestido sob as ruas e vielas de uma vila: seu piso, suas duas paredes e seu teto. Vazio não cava esgotos                                                                                                                                                                                                                                       |
| `villageSewerDepth`        | int, 4 ou mais | `8`               | A que profundidade sob a superfície da própria rua fica o piso do esgoto. O esgoto segue a rua sob a qual corre, de modo que uma rua em subida leva um esgoto em subida. Requer `villageSewerBlock`                                                                                                                                                                          |
| `villageSewerHeight`       | int, 2 ou mais | `3`               | Quantos blocos de vão livre há sobre a passarela                                                                                                                                                                                                                                                                                                                             |
| `villageSewerWidth`        | int, 3 ou mais | `5`               | Qual a largura do esgoto, contada de lado a lado incluindo suas duas paredes. Um número par é arredondado para cima, para que o canal fique no meio                                                                                                                                                                                                                          |
| `villageSewerWaterBlock`   | nome de bloco  | `minecraft:water` | O que enche o canal ao longo do meio. Vazio deixa o canal seco                                                                                                                                                                                                                                                                                                               |
| `villageSewerWalkBlock`    | nome de bloco  | vazio             | Com que se reveste a superfície das passarelas de cada lado do canal. Vazio caminha sobre o bloco de revestimento                                                                                                                                                                                                                                                            |
| `villageSewerLightBlock`   | nome de bloco  | vazio             | O bloco embutido no teto sobre o canal como luz. Vazio não ilumina nada                                                                                                                                                                                                                                                                                                      |
| `villageSewerLightRun`     | int, 1 ou mais | `8`               | A quantos blocos de distância essas luzes ficam. Ancoradas às coordenadas do mundo, de modo que as luzes de uma peça de estrada continuam na seguinte                                                                                                                                                                                                                        |
| `villageSewerLadderBlock`  | texto          | vazio             | O bloco pelo qual se sobe um poço de acesso, posto ao longo do poço da rua até o teto do esgoto. Vazio deixa o poço aberto                                                                                                                                                                                                                                                   |
| `villageSewerCoverBlock`   | nome de bloco  | vazio             | O bloco que cobre um bueiro, posto rente em uma rua leste-oeste onde quer que uma rua ou viela a encontre, e na praça onde essa rua cruza o anel do esgoto. Um alçapão de madeira é a escolha usual: um de ferro recebe sinal de redstone e nenhum jogador consegue abri-lo à mão, o que fecha o esgoto para eles. Vazio deixa a boca do poço aberta                         |
| `villageSewerMossBlock`    | nome de bloco  | vazio             | Um segundo bloco misturado ao revestimento aqui e ali, pedra com musgo entre pedra comum, por exemplo. Vazio reveste o esgoto com um único bloco por inteiro                                                                                                                                                                                                                 |
| `villageSewerMossChance`   | 0 a 100        | `25`              | Que porcentagem dos blocos do revestimento sai como esse segundo bloco. Sorteada por posição de bloco a partir da seed do mundo, de modo que o mesmo esgoto sempre sai igual                                                                                                                                                                                                 |
| `villageSewerVineBlock`    | nome de bloco  | vazio             | Um bloco pendurado no lado de dentro das paredes do esgoto aqui e ali, videiras por exemplo. Ele se agarra a qualquer parede contra a qual esteja. Vazio não pendura nada                                                                                                                                                                                                    |
| `villageSewerVineChance`   | 0 a 100        | `20`              | Que porcentagem das células ao lado de uma parede o leva. Sorteada por posição de bloco a partir da seed do mundo, de modo que o mesmo esgoto sempre pende igual                                                                                                                                                                                                             |
| `villageSewerWellEntrance` | booleano       | `true`            | `true`: um anel de esgoto sob o anel da praça em volta do poço, com o esgoto de toda rua passando por ele, e um bueiro na praça descendo até o anel em cada lado onde uma rua leste-oeste o cruza, de modo que os esgotos formam um sistema conectado com uma entrada no centro da cidade. `false`: o esgoto de cada rua termina no poço e a praça não tem acesso para baixo |

**Esgotos.** Nomear `villageSewerBlock` cava um esgoto sob toda rua e viela, `villageSewerDepth` blocos abaixo da superfície da própria rua. Não é uma rede à parte: ele segue as ruas, de modo que para onde elas vão o esgoto vai, sobe onde elas sobem, e dois esgotos se encontram sob um cruzamento porque as ruas acima deles se encontram; onde uma rua ou viela termina contra outra, seu esgoto segue por baixo dessa para se juntar a ela. Um beco sem saída e um trecho levado sobre uma ponte não levam nenhum. A seção é um piso revestido, um canal ao longo do meio cheio de `villageSewerWaterBlock`, uma passarela de cada lado revestida de `villageSewerWalkBlock`, `villageSewerHeight` blocos de vão livre e um teto revestido, com `villageSewerWidth` de largura de lado a lado incluindo as duas paredes, e `villageSewerLightBlock` embute uma luz no teto sobre o canal a cada `villageSewerLightRun` blocos. Onde uma perfuração de metrô passa pela profundidade do esgoto, sob a rua ou ao lado dela, o esgoto é fechado maciço por uma parede ao atravessá-la e qualquer trilho ali é deixado em paz. O esgoto de uma rua para no anel em volta do poço quando `villageSewerWellEntrance` for `true`, e no próprio poço quando for `false`. Um esgoto nunca sobe o suficiente para perturbar a rua acima dele, e um trecho sem espaço entre a rua e o piso do mundo é pulado em vez de espremido.

#### Ferrovias de vilas

*vilas e cidades*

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

| Configuração                     | Tipo                 | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                                                                     |
| -------------------------------- | -------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | int, 0 ou mais       | `0`    | Quantas linhas ferroviárias correm por uma cidade, traçadas antes de qualquer rua para que a cidade cresça em torno delas, cada uma correndo todo o comprimento da cidade. Com villageCitySpacing 1, todo distrito é uma cidade e leva as suas. 0 não traça nenhuma                                                                                                                           |
| `villageRailSpacing`             | int, 1 ou mais       | `48`   | O mínimo de blocos de solo livre entre o leito de uma linha ferroviária e o da seguinte da mesma cidade. 1 as traça a um bloco de distância, que é como um pacote constrói um pátio de linhas paralelas                                                                                                                                                                                       |
| `villageRailDirection`           | texto                | `any`  | Em que sentido as linhas correm: `ew` de leste a oeste, `ns` de norte a sul, `any` sorteia por cidade. `e`, `w`, `n` e `s` são lidos da mesma forma                                                                                                                                                                                                                                           |
| `villageRailWidth`               | int, 3 ou mais       | `3`    | O mínimo que o leito tem. `3` leva uma via no meio e `5` leva duas; um leito para o qual se pedem mais vias do que isso comporta se alarga para abrigá-las                                                                                                                                                                                                                                    |
| `villageRailBlock`               | bloco                | vazio  | A via. Vazio traça trilhos do vanilla, que os carrinhos percorrem; qualquer outro bloco é posto como está                                                                                                                                                                                                                                                                                     |
| `villageRailTrackSeat`           | `auto`, `on` ou `in` | `auto` | Onde a via se assenta. `auto` assenta um bloco de trilho sobre o leito e embute qualquer outro bloco rente na superfície do leito; `on` sempre a põe sobre o leito; `in` sempre a embute no leito. Uma via embutida no leito é como um pacote faz um trilho parecer feito de blocos ou lajes de ferro em vez de trilhos de carrinho, e uma passagem de nível então corre rente pelo pavimento |
| `villageRailBedBlock`            | bloco                | vazio  | O leito sob a via. Vazio põe cascalho                                                                                                                                                                                                                                                                                                                                                         |
| `villageRailTieBlock`            | texto                | vazio  | O dormente posto atravessado no leito a cada villageRailTieRun fileiras. Vazio põe tábuas de carvalho                                                                                                                                                                                                                                                                                         |
| `villageRailTieRun`              | int, 1 ou mais       | `2`    | A quantas fileiras de distância ficam os dormentes                                                                                                                                                                                                                                                                                                                                            |
| `villageRailTracks`              | int, 0 ou mais       | `0`    | Quantas vias o mesmo leito leva, lado a lado e a `villageRailTrackGap` de distância. **O leito se alarga para abrigar todas**, de modo que três vias compartilham um leito em vez de virarem três linhas. `0` põe uma via em um leito com menos de cinco de largura e duas em um mais largo                                                                                                   |
| `villageRailTrackGap`            | int, 2 ou mais       | `2`    | A quantos blocos de distância ficam as vias em um leito, de centro a centro. `2`, o mínimo permitido, deixa um bloco de leito entre elas, o que impede que se curvem uma para a outra como fazem trilhos encostados                                                                                                                                                                           |
| `villageRailShoulderBlock`       | bloco                | vazio  | Reveste as colunas mais externas do leito, um caminho de manutenção ao lado da via e a resposta da ferrovia à calçada de uma estrada. Vazio não põe nenhum                                                                                                                                                                                                                                    |
| `villageRailShoulderWidth`       | int, 0 ou mais       | `1`    | Quantas colunas de largura esse acostamento tem de cada lado, acrescentadas fora de `villageRailWidth`. Requer `villageRailShoulderBlock`                                                                                                                                                                                                                                                     |
| `villageRailPowerBlock`          | bloco                | vazio  | A via energizada embutida na linha a cada `villageRailPowerRun` fileiras. Vazio usa um trilho energizado do vanilla; um bloco que não é trilho é simplesmente posto ali                                                                                                                                                                                                                       |
| `villageRailPowerBase`           | bloco                | vazio  | O que fica sob uma via energizada para alimentá-la. Vazio usa um bloco de redstone                                                                                                                                                                                                                                                                                                            |
| `villageRailPowerRun`            | int, 0 ou mais       | `0`    | A cada tantas fileiras, um trilho energizado sobre um bloco de redstone é embutido em uma via de trilhos do vanilla, para que um carrinho continue rolando. `0` não energiza nenhuma, e qualquer via que não seja de trilhos do vanilla a ignora                                                                                                                                              |
| `villageRailClimb`               | int, 1 ou mais       | `8`    | Quantas fileiras a linha corre nivelada para cada bloco que sobe ou desce. `1` a inclina tão íngreme quanto uma estrada                                                                                                                                                                                                                                                                       |
| `villageRailTail`                | int, 0 ou mais       | `48`   | Até onde uma linha ferroviária segue além do último distrito da cidade em cada ponta                                                                                                                                                                                                                                                                                                          |
| `villageRailSupportBlock`        | texto                | vazio  | O bloco do poste sob um cavalete, onde a linha passa sobre água ou um desnível. Vazio usa troncos de carvalho                                                                                                                                                                                                                                                                                 |
| `villageRailDeckBlock`           | texto                | vazio  | O tabuleiro sobre o qual um cavalete leva o leito. Vazio usa tábuas de carvalho                                                                                                                                                                                                                                                                                                               |
| `villageRailBarrierBlock`        | bloco                | vazio  | Barreiras ao longo das duas bordas do tabuleiro de um cavalete. Vazio não coloca nenhuma                                                                                                                                                                                                                                                                                                      |
| `villageRailBridgeFrameBlock`    | bloco                | vazio  | Uma moldura aérea sobre um cavalete longo: um poste de cada lado do tabuleiro e uma viga no topo. Toda fileira que leva uma leva também seus postes de apoio até o leito. Vazio não constrói nenhuma                                                                                                                                                                                          |
| `villageRailBridgeFrameTopBlock` | bloco                | vazio  | A viga no topo dessa moldura. Vazio usa `villageRailBridgeFrameBlock`                                                                                                                                                                                                                                                                                                                         |
| `villageRailBridgeFrameHeight`   | int, 2 ou mais       | `4`    | Quantos blocos de vão livre a moldura deixa sobre o tabuleiro, ficando a viga um bloco acima disso                                                                                                                                                                                                                                                                                            |
| `villageRailBridgeFrameRun`      | int, 2 ou mais       | `24`   | A quantas fileiras de distância as molduras ficam quando um cavalete é longo o bastante para várias                                                                                                                                                                                                                                                                                           |
| `villageRailBridgeFrameLeast`    | int, 2 ou mais       | `24`   | O menor cavalete que recebe uma moldura. Um cavalete mais curto é deixado simples                                                                                                                                                                                                                                                                                                             |
| `villageRailTunnelBlock`         | texto                | vazio  | O bloco com que uma linha ferroviária é revestida onde atravessa um morro em vez de subi-lo. Vazio não perfura túneis                                                                                                                                                                                                                                                                         |
| `villageRailTunnelDepth`         | int, 1 ou mais       | `6`    | Quanto solo precisa estar sobre o leito antes que um trecho seja perfurado em vez de cortado. Requer `villageRailTunnelBlock`                                                                                                                                                                                                                                                                 |
| `villageRailTunnelLightBlock`    | bloco                | vazio  | Uma luz embutida no teto de um túnel ferroviário ao longo de sua linha central. Vazio não ilumina nada                                                                                                                                                                                                                                                                                        |
| `villageRailTunnelLightRun`      | int, 1 ou mais       | `8`    | A quantos blocos de distância essas luzes do túnel ficam, ancoradas às coordenadas do mundo para que as peças concordem                                                                                                                                                                                                                                                                       |

**Por onde vai uma linha.** As linhas correm paralelas, no eixo que `villageRailDirection` nomeia, e são espaçadas a partir do primeiro poço da cidade, uma após a outra, primeiro de um lado e depois do outro, cada uma mantendo ao menos `villageRailSpacing` blocos de solo entre seu leito e o da linha seguinte. Uma ferrovia começa longe da praça e dos terrenos ao redor dela e se desvia sempre que correria ao longo de uma rua; um metrô começa na fileira do poço e se desloca até a rua mais próxima dentro de `villageSubwaySpacing`, de modo que corre sob uma estrada. Uma linha é traçada antes dos terrenos, de modo que nenhum terreno fica sobre via aberta, e corre todo o comprimento da cidade e por mais `villageRailTail` além de seu último distrito em cada ponta, parando sete blocos antes de qualquer outra cidade em seu caminho. Todo distrito por que passa traça seu próprio trecho, tenha a cidade crescido ali ou não.

**Declive.** Uma ferrovia não sobe como uma rua. Seu leito segue o solo suavizado ao longo de um trecho longo e muda de nível por um bloco no máximo a cada `villageRailClimb` fileiras; um metrô segue o solo `villageSubwayDepth` abaixo dele, e uma linha que não consegue manter essa profundidade em nenhum ponto de seu percurso, sobre os seis blocos de espaço de que seu revestimento precisa acima do piso do mundo, não é traçada de modo algum. Onde o solo cai mais de três blocos, ou a água o cobre, a linha corre sobre um cavalete: um tabuleiro de `villageRailDeckBlock` com a via sobre ele ou embutida nele e sem dormentes nem acostamento, sobre postes de `villageRailSupportBlock` sob as duas bordas a cada quatro fileiras, cada poste descendo até solo firme em no máximo 24 blocos. Onde o solo sobe, a linha é cortada a céu aberto, ou perfurada com `villageRailTunnelBlock` quando o solo sobre o leito atinge `villageRailTunnelDepth` de profundidade por doze fileiras ou mais; a perfuração segue enquanto um bloco de solo ainda a cobrir. Um corte aberto com água a até três blocos dele é murado com o revestimento de túnel até a água, e o solo ao lado do leito é aterrado onde cai. Quatro blocos são mantidos livres sobre o leito ao longo de toda a linha. Um cavalete fica a uma só altura de ponta a ponta, e o leito de cada lado dele faz rampa para alcançar essa altura; onde manter um cavalete nivelado e a taxa de subida divergem, o nível vence e a rampa ao lado pode dar degrau antes do que `villageRailClimb` diz. Um cavalete de `villageRailBridgeFrameLeast` fileiras ou mais leva molduras aéreas quando `villageRailBridgeFrameBlock` nomeia um bloco, a `villageRailBridgeFrameRun` fileiras de distância e distribuídas simetricamente em torno do meio do cavalete, e toda fileira que leva uma leva também seus postes de apoio. Uma fileira onde uma rua cruza a linha é deixada sem moldura.

**Cruzamentos.** Uma rua cruza uma linha em linha reta. Em um cruzamento, a linha é mantida nivelada através da rua e uma fileira além dela de cada lado, e a rua é nivelada pela linha, nunca o contrário, fazendo rampa até esse nível em sua própria inclinação. O pavimento mantém a superfície e a via corre sobre ele um bloco acima, ou rente nele quando `villageRailTrackSeat` embute a via no leito, de modo que um carrinho cruza a rua e um aldeão cruza a via. Uma linha perfurada sob uma rua que está seis blocos ou mais acima dela não é cruzada de modo algum: a rua mantém seu próprio declive e passa por cima do túnel. Essa altura é lida do solo da rua suavizado para subir no máximo um bloco por fileira, antes de qualquer cruzamento, poço ou ferrovia o manter.

**Degraus de porta.** O degrau diante de toda porta de um terreno é aterrado com solo onde o solo cai, e um degrau de pedra deixado sobre a água é revestido com `villagePathVergeWaterBlock`.

**Via.** Com `villageRailBlock` vazio, a via é trilho do vanilla voltado ao longo da linha, e `villageRailPowerRun` põe um trilho energizado, ligado, sobre um bloco de redstone a cada tantas fileiras, para que um carrinho percorra toda a linha; uma via embutida no leito não leva trilhos energizados. Um pacote que queira blocos de ferro, barras ou qualquer outra coisa os nomeia: um bloco com eixo, um tronco por exemplo, é voltado ao longo da linha, e qualquer outro é posto como está. Todo bloco de trilho, metrô, estação e esgoto pode levar seu estado entre colchetes, e Misturando blocos acima nomeia as configurações de que uma mistura ponderada é sorteada bloco a bloco.

#### Metrôs de vilas

*vilas e cidades*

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

| Configuração                    | Tipo           | Padrão | O que faz                                                                                                                                                                                                                                                                                                                  |
| ------------------------------- | -------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayLines`            | int, 0 ou mais | `0`    | Quantas linhas ferroviárias subterrâneas uma cidade cava. 0 não cava nenhuma e não sorteia nada, de modo que a cidade é traçada exatamente como seria sem elas                                                                                                                                                             |
| `villageSubwayDepth`            | int, 6 ou mais | `24`   | A que profundidade sob a superfície fica o leito. A linha é nivelada a partir do solo acima dela, de modo que segue o terreno nessa profundidade em vez de correr nivelada                                                                                                                                                 |
| `villageSubwaySpacing`          | int, 1 ou mais | `64`   | A que distância umas das outras as linhas de metrô de uma cidade são mantidas                                                                                                                                                                                                                                              |
| `villageSubwayDirection`        | texto          | `any`  | Em que sentido as linhas de metrô correm: ew de leste a oeste, ns de norte a sul, ou any para sortear por cidade                                                                                                                                                                                                           |
| `villageSubwayWidth`            | int, 3 ou mais | `3`    | Qual a largura do leito, antes dos acostamentos                                                                                                                                                                                                                                                                            |
| `villageSubwayBlock`            | bloco          | vazio  | O bloco da via. Vazio traça trilho do vanilla                                                                                                                                                                                                                                                                              |
| `villageSubwayTrackSeat`        | texto          | `auto` | Se a via se assenta sobre o leito, nele, ou `auto` para deixar o bloco decidir                                                                                                                                                                                                                                             |
| `villageSubwayBedBlock`         | bloco          | vazio  | O bloco de que o leito é feito. Vazio usa cascalho                                                                                                                                                                                                                                                                         |
| `villageSubwayTieBlock`         | bloco          | vazio  | O bloco posto atravessado no leito como dormentes. Vazio usa tábuas                                                                                                                                                                                                                                                        |
| `villageSubwayTieRun`           | int, 1 ou mais | `2`    | A quantos blocos de distância ficam os dormentes                                                                                                                                                                                                                                                                           |
| `villageSubwayTracks`           | int, 0 ou mais | `0`    | Quantas vias paralelas o leito leva. 0 leva quantas a largura permitir                                                                                                                                                                                                                                                     |
| `villageSubwayTrackGap`         | int, 2 ou mais | `2`    | A que distância ficam as vias paralelas                                                                                                                                                                                                                                                                                    |
| `villageSubwayShoulderBlock`    | bloco          | vazio  | O bloco de cada lado do leito. Vazio não deixa acostamento                                                                                                                                                                                                                                                                 |
| `villageSubwayShoulderWidth`    | int, 0 ou mais | `1`    | Qual a largura desse acostamento                                                                                                                                                                                                                                                                                           |
| `villageSubwayPowerBlock`       | bloco          | vazio  | O bloco da via energizada. Vazio usa o trilho energizado do vanilla                                                                                                                                                                                                                                                        |
| `villageSubwayPowerBase`        | bloco          | vazio  | O bloco posto sob uma via energizada para acioná-la. Vazio usa um bloco de redstone                                                                                                                                                                                                                                        |
| `villageSubwayPowerRun`         | int, 0 ou mais | `0`    | A quantos blocos de distância ficam as vias energizadas. 0 não põe nenhuma                                                                                                                                                                                                                                                 |
| `villageSubwayTunnelBlock`      | texto          | vazio  | O bloco com que a perfuração é revestida: as paredes de cada lado e o teto sobre ela. Vazio cava a perfuração e suas estações sem revestimento                                                                                                                                                                             |
| `villageSubwayTunnelLightBlock` | bloco          | vazio  | O bloco embutido no teto do túnel como luz. Vazio não ilumina nada                                                                                                                                                                                                                                                         |
| `villageSubwayTunnelLightRun`   | int, 1 ou mais | `8`    | A quantos blocos de distância essas luzes ficam, ancoradas às coordenadas do mundo para que as peças concordem                                                                                                                                                                                                             |
| `villageSubwayClimb`            | int, 1 ou mais | `8`    | Quantos blocos uma linha corre antes de poder dar um degrau de um bloco para cima ou para baixo                                                                                                                                                                                                                            |
| `villageSubwayTail`             | int, 0 ou mais | `48`   | Até onde, além das peças da própria cidade, uma linha corre antes de parar                                                                                                                                                                                                                                                 |
| `villageSubwaySurfaces`         | int, 0 a 100   | `25`   | A chance em cem de uma linha de metrô subir à superfície em uma ponta e seguir dali como uma ferrovia comum, túnel atrás e via aberta à frente. A subida leva villageSubwayClimb fileiras por bloco, de modo que uma linha funda gasta um longo trecho para subir. 0 mantém todo metrô enterrado em todo o seu comprimento |

**Saindo à superfície.** `villageSubwaySurfaces` é a chance em cem de uma linha, em vez de permanecer enterrada de ponta a ponta, subir à superfície em uma ponta e seguir dali como uma ferrovia comum: túnel atrás, via aberta à frente. A subida obedece a `villageSubwayClimb`, um bloco por essa quantidade de fileiras, de modo que uma linha de `villageSubwayDepth` de profundidade gasta profundidade vezes subida em fileiras só na rampa e precisa de um bom trecho além dela para merecer o nome; uma linha sem espaço para ambos simplesmente permanece no subsolo. A subida começa a não menos que a ponta mais distante das ruas sob as quais a linha corre, de modo que sai além das ruas da cidade em vez de por entre elas, e um terreno sobre o trecho que sobe lhe dá passagem. As estações são reivindicadas quando a subida está decidida e ficam longe da rampa. Com `villageSubwayTunnelBlock` vazio, a perfuração, suas estações e suas escadas são cavadas sem revestimento.

#### Estações de metrô

*vilas e cidades*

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

| Configuração                 | Tipo           | Padrão                 | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ---------------------------- | -------------- | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageSubwayStationLength` | int, 0 ou mais | `0`                    | Quantos blocos de comprimento tem a câmara de uma estação, centrada na fileira onde a linha passa mais perto do poço. 0 não constrói estação alguma                                                                                                                                                                                                                                                                                                                      |
| `villageSubwayStationRun`    | int, 0 ou mais | `0`                    | A quantos blocos de distância ficam outras estações ao longo de uma linha, além da mais próxima do primeiro poço da cidade. 0 constrói apenas a do poço                                                                                                                                                                                                                                                                                                                  |
| `villageSubwayPlatformWidth` | int, 0 ou mais | `3`                    | O quanto a câmara é aberta de cada lado do leito para formar uma plataforma                                                                                                                                                                                                                                                                                                                                                                                              |
| `villageSubwayPlatformBlock` | bloco          | vazio                  | O bloco com que a plataforma é pavimentada. Vazio a pavimenta com o revestimento do túnel                                                                                                                                                                                                                                                                                                                                                                                |
| `villageSubwayRailingBlock`  | bloco          | `minecraft:iron_bars`  | O bloco posto em grade em volta da cabeça das escadas de uma estação onde elas se abrem na rua, para que ninguém caia no poço. Vazio deixa a cabeça sem grade                                                                                                                                                                                                                                                                                                            |
| `villageSubwayBenchBlock`    | bloco          | `minecraft:oak_stairs` | O assento dos bancos postos na plataforma de uma estação e ao lado da cabeça de suas escadas. Um bloco de escada é voltado para longe da linha e se lê como um banco; qualquer bloco serve. Vazio deixa os bancos de fora                                                                                                                                                                                                                                                |
| `villageSubwayBenchEndBlock` | bloco          | `minecraft:oak_log`    | Os braços em cada ponta de um banco de estação. Vazio deixa o assento nu nas duas pontas                                                                                                                                                                                                                                                                                                                                                                                 |
| `villageSubwayBenchLength`   | int, 0 a 32    | `5`                    | Qual o comprimento de um banco de estação, braços incluídos. `0` deixa os bancos de fora                                                                                                                                                                                                                                                                                                                                                                                 |
| `villageSubwayStation`       | texto          | vazio                  | Uma estrutura da pasta structures de um pacote usada como estação: seu poço, suas escadas e sua entrada pela rua. Construa uma à mão em um mundo, salve-a com um Gerador de Estruturas e copie o arquivo para o pacote: suas células sólidas são postas e suas células de ar são escavadas, de modo que a forma é a construção e não uma descrição dela. Vazio não constrói estação alguma, e um nome que não pode ser carregado registra um erro e não constrói nenhuma |
| `villageSubwayStationFoot`   | int, 0 a 64    | `4`                    | Quantas camadas na base de uma construção de estação são postas uma vez, antes da parte que se repete. O piso e a porta para a plataforma ficam aqui                                                                                                                                                                                                                                                                                                                     |
| `villageSubwayStationRepeat` | int, 0 a 64    | `12`                   | Quantas camadas de uma construção de estação se repetem, de modo que uma construção serve para qualquer profundidade: o poço cresce por cópias inteiras dessa faixa e o corredor absorve o que sobra. Precisa ser uma volta inteira da escada, ou os lances não se encontrarão. `0` nunca faz a construção crescer                                                                                                                                                       |

**Estações.** Uma linha de metrô só recebe estações quando `villageSubwayStation` nomeia uma construção que carrega: com ele vazio não há câmara, nem escadas, nem entrada, e um nome que não pode ser carregado registra um erro e não constrói nenhuma. Com uma construção nomeada, uma linha recebe uma estação na fileira do primeiro poço da cidade, uma vez definidos `villageSubwayStationLength` e `villageSubwayPlatformWidth`, e outras a cada `villageSubwayStationRun` blocos ao longo dela. Cada uma se desloca até 48 blocos para cada lado para achar um lugar para sua construção ao lado de uma rua que corra ao longo da linha por todo o comprimento desse lugar, longe de toda rua, poço e praça, e a ao menos o comprimento da estação mais sete de uma estação já reivindicada; um terreno sobre esse lugar lhe dá passagem, e uma estação sem tal lugar é deixada de fora. Uma linha que não mantém estação não abre câmara, de modo que nunca leva uma sem acesso. A câmara é mantida nivelada ao longo de seu comprimento: o leito aberto `villageSubwayPlatformWidth` de cada lado, pavimentado com `villageSubwayPlatformBlock`, murado e coberto com o revestimento do túnel, iluminado pelos próprios `villageSubwayTunnelLightBlock` e `villageSubwayTunnelLightRun` do túnel, e murado através da perfuração nas duas pontas. Da plataforma, um corredor corre até a construção da estação, que sobe até a rua ao lado da estrada, nunca por baixo dela; a construção sobe no declive da rua mais próxima em até oito blocos, o declive que essa rua mantém no solo e não o de qualquer tabuleiro ou rampa erguido sobre ela, ou na altura do solo onde não há rua, e é deixada de fora quando a cidade é construída onde isso fica a menos de três blocos sobre a plataforma, onde a construção não consegue fazer a subida nem crescida, ou onde seu corredor até a plataforma passaria de 32 blocos; o log diz qual. O solo entre essa rua e a construção é levado à mesma altura, aterrado onde cai e limpo acima, de modo que a estação se acessa pela estrada. Um banco de `villageSubwayBenchBlock` com braços de `villageSubwayBenchEndBlock`, de `villageSubwayBenchLength` de comprimento, fica na plataforma.

**Construindo a estação à mão.** `villageSubwayStation` nomeia um arquivo de estrutura usado como estação, que é como um pacote traz uma forma que alguém construiu em vez de uma descrita em configurações. Construa-a em um mundo, salve-a com um Gerador de Estruturas (de um tamanho que cubra a estação inteira, ar incluído, com Incluir entidades ativado), copie o arquivo da pasta `generated/<namespace>/structures/` do mundo para a pasta `<namespace>/structures/` do pacote e coloque-a com o pacote. Use ar, não Vazio Estrutural, onde a estação for aberta: seus blocos são postos como construídos, as células de esponja viram o revestimento do túnel, suas células de ar são escavadas, e tudo o que estiver nela, um carrinho ou um suporte de armadura, vem junto. Ela é assentada a partir do canto do lugar da estação. Uma construção serve para qualquer profundidade porque o meio dela se repete: `villageSubwayStationFoot` camadas são postas uma vez na base, levando o piso e a porta para a plataforma, e então cópias inteiras das próximas `villageSubwayStationRepeat` camadas se empilham até a construção alcançar a rua. Essa faixa precisa ser uma volta inteira da escada, ou os lances não se encontrarão onde duas cópias se unem. Um corredor de dois blocos de altura corre da porta até a plataforma, voltando ao longo da câmara onde a queda é longa demais para ir em linha reta; o solo sobre a cabeça da construção é limpo oito blocos acima, uma grade de `villageSubwayRailingBlock` cerca a abertura no nível da rua e um banco fica ao lado dela. Uma construção que não pode ser carregada não constrói estação alguma e registra um erro; uma estação que sua construção não consegue levar até a rua é deixada de fora quando a cidade é planejada, sem câmara, e registra o motivo. A construção traz sua própria abertura para a rua.

#### Ligações ferroviárias

*vilas e cidades*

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

| Configuração                   | Tipo           | Padrão  | O que faz                                                                                                                                                                                                                               |
| ------------------------------ | -------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | true/false     | `false` | `true`: liga cidades vizinhas cujas primeiras linhas se encaram através de uma divisa. Requer `villageRailLines`, ou `villageSubwayLines` em um pacote sem linhas de superfície. `false`: nenhuma ligação é feita através de uma divisa |
| `villageRailLinkLeast`         | int, 0 ou mais | `128`   | A menor ligação traçada, ramal mais tronco mais ramal, em blocos                                                                                                                                                                        |
| `villageRailLinkMost`          | int, 0 ou mais | `1024`  | A maior ligação traçada, ramal mais tronco mais ramal, em blocos                                                                                                                                                                        |
| `villageRailLinkBridgeMost`    | int, 0 ou mais | `96`    | A maior ponte de que uma ligação pode precisar. Uma ligação sobre água mais larga ou um desnível mais fundo não é traçada                                                                                                               |
| `villageRailLinkTunnelMost`    | int, 0 ou mais | `192`   | O maior túnel de que uma ligação pode precisar onde `villageRailTunnelBlock` perfura túneis. Uma ligação que perfuraria mais longe não é traçada                                                                                        |
| `villageRailLinkStation`       | texto          | `both`  | A estação em cada ramal logo antes do tronco: `both` põe uma plataforma de cada lado da linha, `one` uma única plataforma à esquerda de um trem que chega ao tronco, `none` não constrói nenhuma                                        |
| `villageRailLinkStationLength` | int, 0 ou mais | `16`    | Quantas fileiras de comprimento têm as plataformas da estação. `0` não constrói estações                                                                                                                                                |
| `villageRailLinkPlatformWidth` | int, 0 ou mais | `3`     | Quantos blocos de largura tem cada plataforma                                                                                                                                                                                           |
| `villageRailLinkPlatformBlock` | bloco          | vazio   | O bloco de que as plataformas são feitas. Vazio usa tijolos de pedra                                                                                                                                                                    |

**O que é uma ligação.** As ligações ferroviárias unem cidades vizinhas em uma só rede. As cidades são fundadas uma por célula da grade de cidades (`villageCitySpacing`), e uma ligação corre ao longo da divisa entre duas células: a primeira linha de cada cidade segue além de sua cauda como um ramal, em linha reta até a divisa, e encontra um tronco traçado ao longo da divisa em ângulo reto. O tronco corre de um ramal ao outro e nunca além de nenhum. Requer `villageRailLines`, ou `villageSubwayLines` em um pacote sem linhas de superfície, e vem com `false` por padrão.

**Quais cidades se ligam.** Duas cidades se ligam apenas quando estão em células vizinhas, suas primeiras linhas correm no eixo que cruza a divisa entre elas, e a ligação inteira, medida de poço a poço ao longo da via, fica entre `villageRailLinkLeast` e `villageRailLinkMost` blocos. Cada parte da decisão é calculada a partir da seed e dos dois locais das cidades, de modo que o resultado é o mesmo qualquer que seja a cidade ou o chunk feito primeiro. Uma ligação que não pode ser construída inteira não é traçada de modo algum, nunca meio construída: uma que precisasse de uma ponte ou túnel mais longo do que as configurações permitem, passasse da borda do mundo, esbarrasse em uma mansão da floresta, deixasse duas cidades mais próximas do que `structureSeparation` permite, ou levasse uma junção perto demais de um canto das células. Um tronco só é traçado em direção a uma cidade que foi realmente fundada: quando um limite como `structureMost` detém a vizinha, ou ela cresce pequena demais para ser mantida, nem metade do tronco nem o ramal além da cauda da própria cidade é construído. Cidades fixadas se ligam da mesma forma, uma por célula; uma célula com duas fixações não liga nenhuma. Outras cidades se mantêm longe do ramal e do tronco de uma ligação conforme crescem, como se mantêm longe umas das outras.

**Declive.** Ramais e troncos são linhas ferroviárias e são nivelados, cobertos por ponte, perfurados e cruzados exatamente como uma linha de cidade, com `villageRailClimb` e as configurações de cavalete e túnel acima. Onde um ramal encontra o tronco, ambos ficam nivelados, e a estação ao lado também.

**A junção.** Um ramal se une apenas à via mais próxima do tronco. Essa via é interrompida onde o meio do ramal a encontra, a via esquerda do ramal se curva para a esquerda nela e a direita se curva para a direita, e a via distante segue reta. Com duas vias, o tronco no alto e o ramal subindo por baixo:

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` é leito e `o` é via. Onde os dois ramais chegariam a poucos blocos um do outro, a primeira linha da segunda cidade se desloca para se alinhar com a primeira, e os dois se encontram em um cruzamento: cada ramal se funde apenas à sua própria via mais próxima exatamente como acima, as duas vias do tronco são interrompidas no centro do ramal, e nenhum trilho cruza outro:

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

Um tronco de via única não tem segunda via para dar ao outro ramal, de modo que uma ligação cujos ramais se encontrariam de frente sobre uma via única não é traçada. Com uma via única, a via do ramal se curva para dentro da via do tronco rumo à esquerda, e a via do tronco além dessa curva termina contra ela. As curvas são postas com suas formas fixas, de modo que o trilho do vanilla só faz curva onde o cruzamento é desenhado e em nenhum outro lugar.

**Estações.** As últimas fileiras de um ramal antes da junção são uma estação: plataformas de `villageRailLinkPlatformBlock` niveladas com o trilho, com grade ao longo da borda externa com `villageSubwayRailingBlock`, com um banco de `villageSubwayBenchBlock` na metade de cada plataforma.

**Metrôs.** Em um pacote apenas com linhas de metrô, a ligação leva a primeira linha de metrô de uma cidade. A linha sobe do solo em direção ao tronco, com a rampa de `villageSubwayDepth` vezes `villageSubwayClimb` fileiras de comprimento, e alcança a estação e a junção na superfície; uma cidade desse tipo se liga por um lado apenas, o da ligação mais curta, e o tronco é uma ferrovia de superfície construída com as configurações `villageRail`. Onde um ramal não tem espaço para essa rampa e sua estação, o tronco desce até o metrô: a ligação inteira, ramais e tronco, permanece subterrânea em `villageSubwayDepth`, é construída com as configurações `villageSubway` e se encontra na mesma junção, sem estação.

#### Decoração de vilas

*vilas e cidades*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| Configuração          | Tipo        | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| --------------------- | ----------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | lista       | vazio  | Decoração espalhada ao longo das ruas da cidade, como pares nome=peso que nomeiam worldgen de um pacote, mypack:street_flowers=2. O nome empty é a parcela de pontos deixados nus, e uma entrada que não esteja escrita nome=peso é deixada de fora. A cada villageDecorSpacing blocos de margem de cada lado de uma rua, três por padrão, sorteia-se a lista, no solo ali por mais alto que esteja, mas não em um túnel, sob um terreno, em uma praça ou a menos de dois blocos de uma porta. Vazio não espalha nada |
| `villageDecorSpacing` | int, 1 a 16 | `3`    | O intervalo entre os pontos de decoração ao longo de cada lado de uma rua, em blocos. Limitado de 1 a 16. Um modelo mais largo que o espaçamento pode invadir o ponto vizinho                                                                                                                                                                                                                                                                                                                                         |

### Estruturas

*o que cada grupo faz*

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

`control.structures` decide este grupo. Estruturas vanilla desativadas, seu espaçamento, separação, distância do spawn, biomas, spawns, fixações e adaptação do terreno.

| Configuração                    | Tipo                                           | Padrão                                                                   | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------------------------- | ---------------------------------------------- | ------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `structureSpacing`              | lista                                          | vazio                                                                    | A distância entre as estruturas vanilla ao serem geradas, em chunks, como entradas estrutura=chunks: os nomes da 1.12.2 temples, monuments, mansions, mineshafts, strongholds, netherbridges, endcities e villages, ou qualquer id de conjunto de estruturas, como pillager_outposts. Em mineshafts o número é um chunk em tantos; em strongholds é a distância entre anéis. As fortalezas do Nether mantêm sua própria grade, que o espaçamento de netherbridges não alcança                                                                                                                                                                                                                                                                                                                                                  |
| `structureSeparation`           | lista                                          | vazio                                                                    | A menor distância permitida entre duas estruturas do mesmo tipo, em chunks, como entradas estrutura=chunks; em strongholds é a largura do anel. Temples, mineshafts e netherbridges mantêm sua própria separação, que isto não alcança. Em monuments, uma separação igual ao espaçamento ou maior é reduzida para uma unidade a menos que o espaçamento, e o log avisa                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `structureMost`                 | lista                                          | vazio                                                                    | O máximo de vilas que uma dimensão pode ter, como villages=quantidade (por exemplo villages=100); outras estruturas não têm limite: depois que essa quantidade é fundada, nenhum chunk funda mais um, exceto os chunks fixados com structureAt. 0 ou uma entrada ausente não define teto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `structureSpawners`             | lista de `structure=entity`                    | vazio                                                                    | O que o gerador de monstros (spawner) dentro de uma estrutura vanilla gera, separado por vírgulas para um sorteio por spawner. Os quatro que colocam um são dungeons, mineshafts, fortalezas do Nether e strongholds                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `structureMinDistanceFromSpawn` | lista                                          | vazio                                                                    | A distância do spawn do mundo em que uma estrutura começa, em blocos, como entradas estrutura=blocos. Medida a partir do ponto de spawn do mundo; enquanto um mundo novo ainda escolhe o seu, a partir do worldSpawn do pacote, se houver, ou da origem do mundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `structureBiomes`               | lista                                          | vazio                                                                    | Onde uma estrutura pode ser gerada, como entradas estrutura=bioma,bioma com ids de bioma, os nomes que o jogo mostra, como Floresta de Bétulas, nomes vanilla simples, como desert, ou tipos de bioma, como SANDY                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `structureBiomesAreBlacklist`   | lista de `structure=true` ou `structure=false` | vazio                                                                    | O sentido da lista de biomas de cada estrutura                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `structureSpawns`               | lista                                          | vazio                                                                    | Os mobs que uma estrutura gera seja qual for o bioma, como entradas estrutura=namespace:entidade:peso:mínimo:máximo, separadas por vírgulas. A lista substitui por inteiro a lista de mobs da própria estrutura, seja qual for o tipo de cada mob; uma lista vazia depois do = não gera nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `structureAt`                   | lista de `structure=x,z`                       | vazio                                                                    | Fixa uma estrutura em um ponto exato. Veja [Estruturas em locais exatos](07-generating-the-world.md#estruturas-em-locais-exatos)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `structureAdaptation`           | lista                                          | mansions `beard_thin`; toda outra estrutura mantém sua adaptação vanilla | Como o terreno se adapta a uma estrutura, como entradas estrutura=modo com os modos none, bury, beard_thin, beard_box e encapsulate                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `terrainAdaptation`             | booleano                                       | `false`                                                                  | `true`: assenta as ruas de cidade próprias do RDPL, encaixadas no terreno em vez de sobre palafitas em cada depressão, e lê com elas as opções villagePath e villageRail. Altera o terreno, portanto um mundo criado com isto `true` difere de um criado sem. As cidades são geradas conforme villageCitySpacing define, e com 0 não há nenhuma. `false`: o RDPL não assenta ruas de cidade próprias                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePieces`                 | lista                                          | vazio                                                                    | Terrenos de vila nomeados aqui, um por linha, pelo id completo de um arquivo de villages, como mypack:smithy, pelo nome simples ou pelo nome da estrutura que um terreno de modelo constrói. Enquanto villagePiecesAreBlacklist for `true`, uma estrutura nomeada aqui também fica vazia onde quer que o jogo a carregue, inclusive as casas de vila do próprio jogo, como minecraft:village/plains/houses/plains_small_house_1                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePiecesAreBlacklist`     | booleano                                       | `true`                                                                   | `true`: os terrenos em villagePieces são bloqueados. `false`: apenas esses terrenos são construídos                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villageBlocks`                 | lista                                          | vazio                                                                    | Blocos com que os terrenos de vila são construídos, como pares original=substituto, minecraft:cobblestone=mypack:ruby_brick. Qualquer lado pode levar um estado entre colchetes, que o original então precisa corresponder exatamente. Um par pode acrescentar uma chance em 100, minecraft:cobblestone=minecraft:mossy_cobblestone,20, sorteada a partir da seed do mundo no ponto onde o bloco é colocado, at=bloco para valer só onde esse bloco está, e under=bloco só sobre ele. Pares sem chance ou condição são aplicados primeiro, de modo que um par condicional pode desgastar o resultado deles. Vale para fazendas e para as casas de vila do próprio jogo que uma cidade constrói; ruas, poços, lampiões e as estruturas dos seus terrenos de modelo nunca são afetados. Vazio deixa cada bloco como foi colocado |

### Spawn

*o que cada grupo faz*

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

| Configuração                  | Tipo                    | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ----------------------------- | ----------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surfaceDayMonsterRate`       | número, 0.0 a 4.0       | `1.0`  | Multiplicador do spawn de hostis na superfície durante o dia, sendo `1.0` o vanilla, de modo que o spawn na superfície à luz do dia possa ser desligado sem mexer nas cavernas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `surfaceNightMonsterRate`     | número, 0.0 a 4.0       | `1.0`  | O mesmo para a superfície à noite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `undergroundDayMonsterRate`   | número, 0.0 a 4.0       | `1.0`  | O mesmo no subsolo durante o dia                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `undergroundNightMonsterRate` | número, 0.0 a 4.0       | `1.0`  | O mesmo no subsolo à noite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `monsterCap`                  | int, -1 a 1000          | `-1`   | Quantos hostis podem estar carregados ao mesmo tempo. O vanilla é 70, e `-1` não mexe nisso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `creatureCap`                 | int, -1 a 1000          | `-1`   | O mesmo para animais passivos. O vanilla é 10                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `ambientCap`                  | int, -1 a 1000          | `-1`   | O mesmo para morcegos e afins. O vanilla é 15                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `waterCreatureCap`            | int, -1 a 1000          | `-1`   | O mesmo para lulas. O vanilla é 5                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `monsterSpawnLight`           | int, -1 a 15            | `-1`   | A luz de bloco mais forte em que um mob hostil ainda pode nascer, além das verificações vanilla. -1 mantém apenas a regra vanilla. Spawners não são afetados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `skyAnimals`                  | booleano                | `true` | `true`: mobs que não são monstros nascem naturalmente na terra do céu acima do terreno do vanilla, as ilhas do céu acima de tudo. `false`: mantém animais, morcegos e qualquer outro mob que não seja monstro no chão lá embaixo. Spawners não são afetados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `threatItems`                 | lista                   | vazio  | Itens que elevam o nível de ameaça de um jogador, como entradas item=nível,quantidade com um ,each ou ,batch opcional no fim, por exemplo minecraft:diamond_sword=5,1 ou minecraft:diamond=1,16,batch. Each, o padrão, soma o nível por cada item carregado, contando no máximo a quantidade informada; batch soma o nível uma vez para cada grupo completo de quantidade itens carregados. Uma quantidade acima do tamanho da pilha do item é reduzida ao tamanho da pilha. Toda entidade carregada que leva itens é portadora: o inventário principal, a armadura e a mão secundária de um jogador, uma pilha largada, qualquer coisa com inventário de itens, como uma mula com baú ou um carrinho com baú, e os itens segurados e a armadura de outros mobs. Vazio desliga o nível de ameaça. |
| `threatLevels`                | lista                   | vazio  | As pontuações em que cada faixa começa, crescentes, de modo que `10, 25, 50` forma três faixas. Vazio desliga o nível de ameaça                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `threatMost`                  | int, -1 a 100000        | `-1`   | Limita a pontuação. `-1` deixa sem limite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `threatSpawnRate`             | número, 0.0 a 8.0       | `1.0`  | Escala o spawn de hostis a até 128 blocos de uma portadora na faixa mais alta, somado às outras taxas, com as faixas mais baixas recebendo uma parte proporcional                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `threatNotice`                | número, 0.0 a 64.0      | `0.0`  | Quantos blocos mais longe os mobs hostis, inclusive os vanilla, enxergam uma portadora na faixa mais alta, também repartidos entre as faixas mais baixas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `threatSays`                  | lista de `band=message` | vazio  | As linhas mostradas em amarelo quando a faixa do próprio jogador muda, sendo a faixa `0` a linha para quando ele volta a ficar abaixo da primeira faixa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |

### Bedrock

*o que cada grupo faz*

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

`control.bedrock` decide este grupo. A bedrock plana e suas listas de dimensões e biomas.

| Configuração                        | Tipo                       | Padrão                                                                                   | O que faz                                                                                                                                                                                                                                   |
| ----------------------------------- | -------------------------- | ---------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | booleano                   | `false`                                                                                  | `true`: substitui a bedrock irregular do fundo do mundo por camadas planas. Só em chunks novos, a menos que `flatBedrockRetrogen` seja `true`. `false`: a bedrock fica irregular                                                            |
| `flatBedrockDimensions`             | lista                      | `["minecraft:overworld"]`                                                                | As dimensões em que aplainar, por id. Vazio significa todas. Uma dimensão que outro mod define em um arquivo de dimensão também funciona por id; uma criada em código registra um aviso e fica como está                                    |
| `flatBedrockDimensionsAreBlacklist` | booleano                   | `false`                                                                                  | `true`: o aplainamento ignora as dimensões listadas. `false`: vale apenas para elas                                                                                                                                                         |
| `bedrockLayers`                     | int, 1 a 5                 | `1`                                                                                      | Quantas camadas de bedrock restam                                                                                                                                                                                                           |
| `flatBedrockBiomes`                 | lista de nomes de bioma    | vazio                                                                                    | Os biomas em que aplainar, pelo nome amigável ou de registro. Vazio significa todos os biomas                                                                                                                                               |
| `flatBedrockBiomesAreBlacklist`     | booleano                   | `false`                                                                                  | `true`: o aplainamento ignora os biomas listados. `false`: vale apenas para eles                                                                                                                                                            |
| `flatBedrockRoof`                   | booleano                   | `false`                                                                                  | `true`: aplaina também o teto de bedrock, onde uma dimensão tem um, como o teto do Nether. `false`: o teto de bedrock continua irregular                                                                                                    |
| `flatBedrockFiller`                 | bloco                      | vazio                                                                                    | O que substitui a bedrock removida. Vazio escolhe por dimensão: pedra, netherrack, pedra do End                                                                                                                                             |
| `flatBedrockFillers`                | lista de `dimension=block` | `["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"]` | Um preenchimento por dimensão, que substitui `flatBedrockFiller` nas dimensões nomeadas                                                                                                                                                     |
| `flatBedrockBiomeTypes`             | lista                      | vazio                                                                                    | Tipos de bioma em que aplainar a bedrock, junto com flatBedrockBiomes, por tag de bioma, como minecraft:is_ocean, ou por nome de tipo da 1.12.2, como OCEAN. flatBedrockBiomesAreBlacklist vale para eles também                            |
| `flatBedrockRetrogen`               | booleano                   | `false`                                                                                  | `true`: aplaina também a bedrock de chunks que já existem. Cada chunk é feito uma vez e guarda essa marca, e não é possível desfazer: o padrão original não é registrado em lugar nenhum. `false`: chunks que já existem mantêm sua bedrock |
| `flatBedrockRetrogenKey`            | texto                      | `0000`                                                                                   | Mude para tornar todos os chunks elegíveis de novo para o aplainamento da bedrock                                                                                                                                                           |

### Ticks lentos à distância

*o que cada grupo faz*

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

| Configuração          | Tipo           | Padrão                    | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                           |
| --------------------- | -------------- | ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | booleano       | `true`                    | `true`: processa com menos frequência os ticks das entidades longe de todos os jogadores. Nada deixa de receber ticks, apenas os recebe em ritmo mais lento. `false`: toda entidade recebe ticks no ritmo normal                                                                                                                                                                                                                    |
| `slowedKinds`         | lista          | `["items", "experience"]` | Quais tipos recebem menos ticks: items, experience, projectiles, sendo estes últimos flechas, tridentes, bolas de neve, ovos, poções, frascos de experiência e pérolas do End arremessados, e a cuspida de lhama. Tudo que pensa por conta própria é sempre desacelerado, sem precisar ser nomeado aqui: escolhe o que fazer em seguida com menos frequência, mas continua se movendo a cada tick. Máquinas nunca são desaceleradas |
| `slowDistance`        | int, 64 a 4096 | `192`                     | A que distância do jogador mais próximo, em blocos, um chunk passa a ser desacelerado. O jogo deixa de informar ao jogador a maioria das entidades além de 64, então nada abaixo disso                                                                                                                                                                                                                                              |
| `slowRate`            | int, 1 a 20    | `4`                       | Um tick em tantos é dado a um chunk desacelerado. 1 é nenhuma desaceleração, 20 é uma vez por segundo                                                                                                                                                                                                                                                                                                                               |
| `neverSlowed`         | lista          | vazio                     | Entidades deixadas em paz por mais longe que estejam, como namespace:nome                                                                                                                                                                                                                                                                                                                                                           |
| `slowRecheck`         | int, 1 a 100   | `20`                      | Com que frequência, em ticks, a distância até o jogador mais próximo é calculada de novo. Cada jogador conta por si, de modo que quem está sozinho e longe ainda tem seu próprio espaço tranquilo ao redor                                                                                                                                                                                                                          |

### Terreno, retenções e o que o mod diz

*o que cada grupo faz*

`control.chunks` decide este grupo. O raio de chunks do spawn, a pré-geração, o retrogen e o reset, as linhas de boas-vindas, a carta de falas (says) e os toasts do jogo.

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

| Configuração                  | Tipo             | Padrão                                   | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ----------------------------- | ---------------- | ---------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`                    | booleano         | `false`                                  | `true`: atualiza chunks existentes com as entradas de worldgen com \"retrogen\": true. `false`: os chunks que já existem são deixados em paz. Os chunks são marcados ao serem gerados de qualquer forma, então definir isto como `true` depois só afeta chunks mais antigos que o pacote                                                                                                                                                                                                                                                                                                                                                  |
| `adoptExistingChunks`         | booleano         | `false`                                  | `true`: trata os chunks que já existem como se este pacote os tivesse gerado, marcando-os em vez de deixá-los para o retrogen. Defina como `true` ao substituir um mod que já gerava o mesmo minério, para que o retrogen nunca o duplique. Entradas de worldgen adicionadas depois ainda fazem retrogen neles. `false`: os chunks que já existem são deixados para o retrogen                                                                                                                                                                                                                                                            |
| `saysCard`                    | booleano         | `false`                                  | `true`: mostra as linhas que este mod diz, as boas-vindas, o aviso de criação de terreno que um jogador que entra no meio do processo recebe e o fim do processo (o progresso em andamento continua na barra de ações), e as linhas de ameaça, como uma carta no canto inferior direito em vez de no chat. A carta desliza para dentro, fica oito segundos e some aos poucos, e aparece também sobre uma tela aberta. `false`: as linhas são mostradas no chat                                                                                                                                                                            |
| `saysIcon`                    | texto            | vazio                                    | Um item desenhado na carta, por exemplo minecraft:compass. Vazio não desenha nenhum                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `saysColor`                   | texto            | vazio                                    | A cor de fundo da carta em hexadecimal, por exemplo 1E2630. Vazio usa um cinza-ardósia escuro                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `saysImage`                   | texto            | vazio                                    | Um PNG dos assets de cliente do pacote esticado sobre a carta como fundo, por exemplo rubyworld:textures/gui/card.png, desenhado sobre a cor. Vazio não desenha nenhum                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `saysBackground`              | booleano         | `true`                                   | `true`: desenha o painel, a borda e a faixa de cor da carta, e o fundo escuro atrás das boas-vindas e dos avisos de retenção. `false`: resta só o texto, que mantém a sombra, e o saysImage, se houver um                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `saysFont`                    | texto            | vazio                                    | Uma fonte para o texto da carta, nomeada como namespace:nome, por exemplo rubyworld:runes para o assets/rubyworld/font/runes.json do pacote. Vazio usa a fonte do RDPL                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `toasts`                      | booleano         | `false`                                  | `true`: mostra os toasts do jogo, os pop-ups no canto superior direito de avanços, receitas desbloqueadas, dicas do tutorial e avisos do sistema, inclusive os toasts de outros mods. `false`: não mostra nenhum. Vale a partir do próximo mundo ou servidor em que se entrar. Um modelo de mundo pode listar os tipos a mostrar                                                                                                                                                                                                                                                                                                          |
| `hiddenToasts`                | lista            | `["unsecure_server_warning"]`            | Toasts que nunca aparecem, mesmo quando `toasts` mostra o tipo deles. Um toast do sistema é nomeado pelo id em minúsculas e qualquer outro toast pelo nome completo da classe, inclusive os de mods. A lista do servidor chega a cada jogador ao entrar, e `unsecure_server_warning` aparece antes que ela chegue, então a lista de cada jogador decide esse. Vale a partir do próximo mundo ou servidor em que se entrar. Um modelo de mundo define a mesma lista como `hiddenToasts`                                                                                                                                                    |
| `pregenOnNewWorld`            | int, 0 a 8192    | `0`                                      | Até onde ao redor do spawn, em chunks, um mundo tem seu terreno criado antes de alguém jogar nele. O jogo cria 12 chunks ao redor do spawn por conta própria, então 12 é o piso e 0 significa esse piso, e não nada: o terreno que o jogo criaria de qualquer forma é adotado e iluminado em uma única passagem organizada, em vez de chegar aos poucos. Aumente para ir além do que o jogo faz                                                                                                                                                                                                                                           |
| `pregenToBorder`              | booleano         | `false`                                  | `true`: um mundo novo tem seu terreno criado até a borda do mundo em vez de um número fixo de chunks, centrado na borda e não no spawn. Um mundo cuja borda nunca foi reduzida não tem borda a alcançar e é ignorado. `false`: o terreno é criado em um número fixo de chunks ao redor do spawn                                                                                                                                                                                                                                                                                                                                           |
| `pregenAllDimensions`         | booleano         | `false`                                  | `true`: cria o terreno de todas as dimensões que o servidor tem, inclusive as de mods, o overworld primeiro e as demais por ordem de id, em vez de apenas as de pregenDimensions. As nomeadas em pregenDimensionsWhenEntered continuam reservadas ao primeiro visitante. `false`: apenas as dimensões em pregenDimensions têm seu terreno criado                                                                                                                                                                                                                                                                                          |
| `pregenResume`                | booleano         | `false`                                  | `true`: um processo que foi interrompido ou cortado retoma de onde parou na próxima vez que o mundo for carregado, em vez de recomeçar. `false`: começa de novo                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `pregenChunksInFlight`        | int, 1 a 512     | `32`                                     | Quantos chunks um processo de criação de terreno pede ao jogo de uma vez. Mais mantém as threads de geração mais ocupadas e o servidor menos responsivo para quem está retido assistindo                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `pregenBackup`                | booleano         | `false`                                  | `true`: copia o mundo para um backup intocado quando a pré-geração termina, enquanto os jogadores ainda estão retidos. A cópia é o que um reset restauraria, e uma cópia cujos pacotes não correspondem mais é descartada e refeita. `false`: nenhum backup é feito                                                                                                                                                                                                                                                                                                                                                                       |
| `resetClearsEntities`         | booleano         | `true`                                   | `true`: remove toda entidade que não seja jogador quando o mapa é resetado. `false`: as entidades são deixadas no lugar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `resetClearsScores`           | booleano         | `true`                                   | `true`: volta a zero todo objetivo que o pacote mantém quando o mapa é resetado, de modo que uma nova partida comece do zero. As equipes em si são mantidas. `false`: os placares são deixados como estão                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `resetClearsInventory`        | booleano         | `false`                                  | `true`: esvazia o inventário de todos os jogadores, armadura e mão secundária inclusive, quando o mapa é resetado. `false`: os inventários são mantidos                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `resetClearsExperience`       | booleano         | `false`                                  | `true`: volta a experiência de todos os jogadores ao nível zero quando o mapa é resetado. `false`: a experiência é mantida                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `spawnChunkRadius`            | int, 0 a 1024    | `128`                                    | A que distância do ponto de spawn, em blocos, os chunks são mantidos carregados haja ou não um jogador lá, arredondada para chunks inteiros como (blocos + 8) / 16 em cada direção, de modo que 128 mantém 8 chunks em cada direção. Quando um mundo inicia, o overworld prepara um quadrado 4 chunks mais largo em cada direção antes de o servidor ficar pronto, 25 por 25 chunks com 128. 0 não prepara nem mantém nenhum, então a área do spawn é descarregada como qualquer outra. O RDPL mantém os chunks com seus próprios tickets, então na 1.21.1 a game rule spawnChunkRadius não faz nada enquanto esta chave estiver em vigor |
| `spawnChunkRadii`             | lista            | vazio                                    | Um raio para o overworld escrito como dimensão=blocos, como em minecraft:overworld=64, que substitui spawnChunkRadius. Só o overworld tem chunks de spawn, então uma entrada de qualquer outra dimensão não muda nada                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `welcomeSays`                 | lista            | `[WELCOME]`                              | Linhas de boas-vindas, mostradas em verde a cada login e após a pré-geração. Uma entrada simples é a linha para todos os lugares; uma entrada dimensão=mensagem a substitui para essa dimensão e também recebe cada chegada ali, por exemplo minecraft:the_nether=Welcome to the Nether!. Uma mensagem vazia depois do = silencia essa dimensão; uma lista vazia não mostra nada. No padrão, fala o idioma de cada jogador                                                                                                                                                                                                                |
| `pregenBorderLimit`           | int, 1 a 1875000 | `8192`                                   | O mais longe que uma borda pode chegar, em chunks para cada lado, antes de a criação de terreno até ela ser recusada. Serve para impedir que um engano rode por semanas, não para ser aumentado, e um pacote não pode defini-lo. Um quadrado de 8192 tem 268 milhões de chunks **Somente na config.**                                                                                                                                                                                                                                                                                                                                     |
| `pregenDimensions`            | lista            | `["minecraft:overworld"]`                | Em quais dimensões um mundo novo tem seu terreno criado, por id, na ordem dada, uma após a outra                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `pregenDimensionsWhenEntered` | lista            | vazio                                    | Dimensões cujo terreno é criado não de antemão, mas na primeira vez que alguém pisa nelas, com o mesmo alcance, retendo todos da mesma forma até terminar. Uma nomeada aqui e em pregenDimensions é simplesmente criada de antemão                                                                                                                                                                                                                                                                                                                                                                                                        |
| `pregenRunningSays`           | texto            | `World pregeneration running, %d%% done` | A mensagem de progresso que os jogadores veem enquanto o mundo é gerado, onde %d é a porcentagem e um segundo %s a dimensão. Vazio não diz nada a eles. No padrão, fala o idioma de cada jogador                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `pregenFinishedSays`          | texto            | `World pregeneration finished`           | A mensagem que os jogadores veem quando a geração termina. Vazio não diz nada a eles. No padrão, fala o idioma de cada jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `pregenStoppedSays`           | texto            | `World pregeneration stopped`            | A mensagem que os jogadores veem quando a geração é interrompida antes do fim. Vazio não diz nada a eles. No padrão, fala o idioma de cada jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `pregenSpectatingSays`        | texto            | `Spectating until the world is ready`    | A mensagem no meio da tela que os jogadores veem enquanto ficam retidos em espectador durante a geração do mundo. Vazio não mostra nada. No padrão, fala o idioma de cada jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `pregenLogo`                  | texto            | `center`                                 | Onde o logo fica quando a pré-geração termina: left, center ou right, acima do texto no meio da tela. É sempre mostrado; uma palavra desconhecida é lida como center                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `pregenBackupSays`            | texto            | `Pack requested world backup`            | A mensagem no meio da tela que os jogadores veem enquanto esse backup é copiado. Vazio não mostra nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `resetSays`                   | texto            | `Pack requested map reset`               | A linha no meio da tela mostrada aos jogadores enquanto /rdpl reset restaura o mapa. Vazio reseta em silêncio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `resetSendsTo`                | texto            | `spawn`                                  | Para onde os jogadores são levados por um reset: spawn, uma posição como x,y,z, ou dimensão:x,y,z para enviá-los a outro mundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `resetRuns`                   | texto            | vazio                                    | Uma função executada depois que um reset limpou o mapa, nomeada namespace:caminho. Vazio não executa nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

### Mundo vazio

*o que cada grupo faz*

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

`control.voidWorld` decide este grupo. A geração de mundo vazio e sua plataforma.

| Configuração                      | Tipo              | Padrão                    | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| --------------------------------- | ----------------- | ------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | booleano          | `false`                   | `true`: gera as dimensões listadas como espaço vazio com uma plataforma no ponto de spawn e nada vivo, pelo preset gerado para as três vanilla e pelos arquivos de dimensão próprios de um pacote; qualquer outra dimensão listada é esvaziada à medida que seu terreno é criado. A escolha é guardada com o mundo quando ele é criado, então definir como `true` ou `false` depois deixa um mundo existente como estava. `false`: as dimensões listadas são geradas normalmente |
| `voidWorldDimensions`             | lista             | `["minecraft:overworld"]` | Quais dimensões se tornam vazias, por id. Vazio significa nenhuma, ou todas as dimensões quando `voidWorldDimensionsAreBlacklist` for `true`. Uma dimensão que outro mod define em um arquivo de dimensão também funciona por id, por uma substituição gerada desse arquivo; uma criada em código registra um aviso e fica como está                                                                                                                                             |
| `voidWorldDimensionsAreBlacklist` | booleano          | `false`                   | `true`: as dimensões listadas são as deixadas em paz. `false`: só as dimensões listadas são afetadas                                                                                                                                                                                                                                                                                                                                                                             |
| `voidPlatformBlock`               | bloco             | `minecraft:stone`         | De que a plataforma é feita                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `voidPlatformHeight`              | int, -2032 a 2031 | `64`                      | O y em que a plataforma do mundo vazio fica                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `voidPlatformSize`                | int, 1 ou mais    | `9`                       | A largura da plataforma, arredondada para baixo até um número ímpar para que fique centrada no spawn                                                                                                                                                                                                                                                                                                                                                                             |
| `voidWorld`                       | texto             | `default`                 | A geração de mundo vazio e sua plataforma [default\|global\|off]                                                                                                                                                                                                                                                                                                                                                                                                                 |

### O dragão

*o que cada grupo faz*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| Configuração  | Tipo     | Padrão | O que faz                                                                                                                                                                                                                      |
| ------------- | -------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `dragonFight` | booleano | `true` | `true`: o evento inteiro acontece: o dragão, sua barra, os cristais, a fonte sobre a qual ele fica e o renascimento que um jogador iniciaria com cristais do End. `false`: nada disso acontece. Pertence ao grupo `structures` |

`dragonFight` pertence ao grupo `structures` e decide se o evento inteiro acontece ou não: o dragão, sua barra, os cristais, a fonte sobre a qual ele fica e o renascimento que um jogador iniciaria com cristais do End. Um End esvaziado fica sem ele, a menos que um pacote o peça, e um End comum o tem, a menos que um pacote diga o contrário, então vale a pena definir `dragonFight` nos dois sentidos.

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](08-game-modes.md) · [Próximo →](09-control-2.md)
