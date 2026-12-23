[Contenido](../../HOWTO.md#español) · [← Anterior](08-game-modes.md) · [Siguiente →](09-control-2.md)

# Control

## Scripting

Un script se ejecuta solo cuando un JSON del pack lo nombra. Usa `scriptFile` para un archivo `.js` del pack, o `script` para JavaScript escrito en línea en el JSON. Un archivo `.js` que ningún JSON nombra nunca se ejecuta.

Los scripts son JavaScript ES6. RDPL los ejecuta en modo interpretado con el motor Rhino incluido en el mod.

Esta sección empieza con un recorrido por un script que funciona. La referencia sigue: los eventos, el objeto `rdpl`, los valores que recibe un script, qué JavaScript funciona y dónde van los errores.

### Cómo se activan los scripts

Un pack que tenga un archivo `scripts/events/*.json` con una entrada válida ejecuta sus scripts en cuanto el pack carga. `/rdplserver reload` los vuelve a cargar.

Ninguna opción de configuración desactiva los scripts de eventos, los de ítems ni `rdpl`, y el log nunca dice que un script se omitió porque los scripts están desactivados.

Los scripts de registro son la excepción. Se ejecutan mientras carga el juego, así que la categoría `content` necesita `load` activado (por defecto) y `vanillaClients` desactivado (por defecto). Si cambias cualquiera de los dos, los scripts de registro nunca se ejecutan, y el log no dice nada. Con ambos en su valor por defecto, una entrada cuyo registro no proporciona ningún mod se registra como `no mod provides the registry '<name>', ignoring it`.

Así que un script instalado que no hace nada nunca estuvo desactivado. Revisa el JSON del pack y el log (mira [Dónde van los errores](#dónde-van-los-errores)).

### Tu primer script

Este pack informa de lo que contenía un cofre. Cuando un jugador rompe un cofre, la barra de acción muestra cuántos lingotes de oro había dentro. El pack es un zip en `rdploader/`, con esta estructura:

```
ShrineScripts.zip
  pack.mcmeta
  data/shrine/scripts/events/break_chest.json
  data/shrine/scripts/chest_broken.js
```

`pack.mcmeta` es el habitual:

```json
{
  "pack": {
    "pack_format": 15,
    "description": "My first script"
  }
}
```

`data/shrine/scripts/events/break_chest.json` nombra el evento, lo filtra a cofres y apunta al archivo del script:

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

El script recibe `pos` (la posición del bloque roto) y `rdpl` porque `block_break` los entrega, como indica la tabla de tipos de evento. `rdpl.world.scanAt` cuenta los lingotes de oro del contenedor en esa posición, y `rdpl.actionbar` muestra el texto al jugador que rompió el bloque.

Para probarlo:

1. Pon el zip en `rdploader/` e inicia un mundo, o ejecuta `/rdplserver reload` en un mundo que ya esté en marcha.
2. Coloca un cofre, mete unos cuantos lingotes de oro y rómpelo.
3. La barra de acción muestra `Chest held 3 gold ingots, item handler: true`, con tu cuenta.

Si no pasa nada, abre `logs/rdpl.log` en la carpeta del juego. El log nombra el archivo y omite la entrada cuando tiene una errata en una clave, un evento desconocido o un `scriptFile` que no empieza por `scripts/` ni termina en `.js`. Un script que lanza un error se registra como `Script shrine:scripts/chest_broken.js failed: ...` con el número de línea.

### Más ejemplos

Todos estos están en el pack RDPLExampleScripts, bajo `data/shrine/`, salvo los dos últimos.

Un `script` en línea guarda un script corto en el JSON, sin archivo `.js`. Si el último valor del script es el texto `'cancel'`, el evento se cancela. Esta entrada cancela un golpe a una oveja cuando el jugador lleva un palo, y pone el palo en enfriamiento de dos segundos:

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

Cada ejecución empieza con variables nuevas, así que un script que deba recordar algo lo guarda con `rdpl.data()`. `scripts/login.js`, ejecutado por una entrada `player_login`, cuenta las visitas de un jugador:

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

`rdpl.memory()` es el otro lugar donde guardar algo entre ejecuciones, y el único que comparten los scripts. Devuelve un mapa para todo el servidor que cada script lee y escribe con `get(key)`, `set(key, value)`, `has(key)`, `remove(key)` y `keys()`. A diferencia de `rdpl.data()`, guarda cualquier valor tal cual, una función incluida, así que un script puede guardar una función auxiliar y otro llamarla. Nunca se guarda: `/rdplserver reload` y el cierre del servidor lo vacían, así que un script que encuentre una clave ausente la vuelve a fijar.

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName().getString()));
```

Un pack que solo quiere entregar ítems a un jugador al entrar no necesita entrada de evento. Un archivo en `starting_items/` da sus ítems cuando un jugador entra en la partida:

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| Clave              | Tipo     | Por defecto | Qué significa                                                                                                                                                                                                                                                                                                                                                        |
| ------------------ | -------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `replaceInventory` | booleano | `false`     | `true`: el inventario del jugador se vacía antes de dar los objetos                                                                                                                                                                                                                                                                                                  |
| `items`            | lista    | ninguno     | Las pilas que se dan. Cada entrada tiene un `item` (como `minecraft:bread`, con datos extra como en otros sitios), un `count` de 1 o más, por defecto 1, y un `slot` opcional: un número del 0 al 40, o `head`, `chest`, `legs`, `feet` u `offhand`. Un slot ocupado recurre a la entrega normal, y un valor incorrecto registra un error y usa el primer slot libre |
| `once`             | booleano | `true`      | `true`: cada jugador recibe los ítems en el primer inicio de sesión tras aparecer el archivo, y nunca más. `false`: cada inicio de sesión los da                                                                                                                                                                                                                     |

El indicador `once` se guarda por jugador bajo el nombre del pack y del archivo, así que un archivo añadido después da sus ítems a los jugadores que ya habían entrado. Lo que no cabe en el inventario cae a los pies del jugador. Una entrada sin ítem o con un ítem desconocido se registra en el log con el nombre del archivo y la entrada, y se omite.

`rdpl.schedule` ejecuta una función más tarde. `scripts/altar_placed.js` se ejecuta cuando un jugador coloca un bloque de oro en el Overworld, usa los datos del mundo, los del jugador y los de un equipo, genera una oveja y muestra un segundo mensaje en la barra de acción cinco segundos después:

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

Un script `loot_drop` cambia lo que suelta un mob mediante `drops`. Este quita la carne podrida de los drops de un zombi y añade una esmeralda:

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

Un script `loot_roll` trabaja sobre el resultado de cualquier tabla de botín, no solo sobre la de un mob. Este añade una esmeralda a cada tirada de la tabla de cofres del pack, `data/shrine/loot_tables/chests/vault.json`, desde el script `data/shrine/scripts/vault_roll.js`:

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

El bucle cuenta hacia atrás para que quitar una pila no desplace las que todavía quedan por revisar.

Un script de registro añade un ítem mientras carga el juego. Su entrada está en `scripts/registries/`, no en `scripts/events/`:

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

El nombre debe estar en el espacio de nombres propio del pack, aquí `shrine`. El ítem todavía necesita un modelo, una textura y una entrada de lang para verse bien en el juego.

### Qué JavaScript funciona

El motor es Rhino, con el nivel de lenguaje ES6 y en modo interpretado. Funciona lo siguiente:

- `var`, `let` y `const`, con `let` y `const` limitados a su bloque
- funciones flecha, parámetros por defecto, y el operador spread y rest `...`
- plantillas de texto, como `` `Visit ${visits}` ``
- desestructuración de arrays y objetos, en declaraciones y en parámetros
- `for...of`, generadores con `function*`, y `Symbol`
- `Map`, `Set`, `WeakMap` y `WeakSet`
- `JSON.parse` y `JSON.stringify`, y `Math`, incluido el operador `**`
- `??`, `??=` y `?.`
- métodos de cadena como `includes`, `startsWith`, `repeat` y `at`, métodos de array como `includes`, `at` y `flatMap`, y `Object.assign` y `Object.fromEntries`

No funciona lo siguiente:

- `class`. Es una palabra reservada que el analizador rechaza, así que un script que la use no compila. Usa una función y un objeto en su lugar.
- `async` y `await`, y `import` y `export`.
- `Packages` en cualquier script. Usa `java(className)` en su lugar (mira [Qué puede alcanzar un script](#qué-puede-alcanzar-un-script)).
- Nombres de navegador o de Node como `console`, `setTimeout` y `require`. No existen en un script. Usa `rdpl.schedule` para esperar en lugar de `setTimeout`.

Cada ejecución empieza con variables nuevas: un `var` fijado en una ejecución desaparece en la siguiente. Guarda en `rdpl.data()` lo que deba durar.

Una ejecución se detiene tras unos 50 ms (mira [Límites](#límites)). Una pila de llamadas de más de 200 niveles falla.

### Los valores que recibe un script

Cada evento entrega a un script sus propios valores (mira la tabla de tipos de evento). Son objetos propios del juego, así que un script los llama por sus nombres de método de Mojang, como `pos.getX()` y `player.getScoreboardName()`. RDPL traduce esos nombres a los miembros ofuscados del juego.

Las tablas de abajo listan los métodos habituales, pero funciona cualquier método con nombre de Mojang. La excepción es un método que recibe un tipo del juego como argumento, como un `DamageSource`. Un script de eventos no puede llamarlo, porque un script no puede construir uno.

```js
var below = pos.below();
var id = String(state.getBlock());
if (id === "Block{minecraft:gold_block}" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos` (una posición de bloque):

| Miembro                                  | Qué da                                        |
| ---------------------------------------- | --------------------------------------------- |
| `getX()`, `getY()`, `getZ()`             | Las coordenadas, como números                 |
| `above()`, `below()`                     | La posición un bloque por encima o por debajo |
| `north()`, `south()`, `east()`, `west()` | La posición un bloque hacia ese lado          |
| `offset(x, y, z)`                        | La posición desplazada esa cantidad           |

`state` (un estado de bloque):

| Miembro                         | Qué da                                                                      |
| ------------------------------- | --------------------------------------------------------------------------- |
| `getBlock()`                    | El bloque                                                                   |
| `String(state.getBlock())`      | El id del bloque dentro de `Block{...}`, como `Block{minecraft:gold_block}` |
| `getBlock().getDescriptionId()` | La clave de traducción del bloque, como `block.minecraft.gold_block`        |
| `isAir()`                       | Verdadero para un bloque de aire                                            |

`entity` y `player` (un jugador es una entidad con más):

| Miembro                                         | Qué da                                                                              |
| ----------------------------------------------- | ----------------------------------------------------------------------------------- |
| `getName()`                                     | El nombre como componente de texto; llama a `getString()` sobre él para texto plano |
| `getScoreboardName()`                           | El nombre de un jugador como texto plano, el que usan los marcadores                |
| `getId()`, `getUUID()`                          | El id numérico, y el UUID (llama a `toString()` sobre él)                           |
| `blockPosition()`                               | La posición de bloque en la que está                                                |
| `getX()`, `getY()`, `getZ()`                    | Su posición exacta, como números                                                    |
| `isRemoved()`                                   | Verdadero cuando ha sido eliminada                                                  |
| `isOnFire()`, `isShiftKeyDown()`, `isInWater()` | Su estado                                                                           |
| `getHealth()`, `getMaxHealth()`                 | La salud de una entidad viva, un mob o un jugador                                   |
| `setHealth(value)`                              | Fija la salud de una entidad viva                                                   |
| `getMainHandItem()`                             | La pila en su mano principal                                                        |
| `level()`                                       | El mundo en el que está                                                             |
| `getDisplayName()`                              | El nombre tal como se muestra en el chat, como componente de texto                  |
| `getFoodData().getFoodLevel()` (jugador)        | El nivel de hambre del jugador                                                      |
| `isCreative()` (jugador)                        | Verdadero en modo creativo                                                          |
| `giveExperienceLevels(n)` (jugador)             | Da niveles                                                                          |
| `getTags()`                                     | Las etiquetas de la entidad, incluidas las que `addStage` fija en un jugador        |

Una pila de ítems, como `player.getMainHandItem()` o `drops.stack(0)`, tiene estos métodos:

- `getCount()` devuelve el número de ítems de la pila.
- `isEmpty()` devuelve verdadero cuando la pila no contiene ningún ítem.
- `getItem().getDescriptionId()` devuelve la clave de traducción del ítem, como `item.minecraft.rotten_flesh`.
- `getHoverName()` devuelve el nombre de la pila como componente de texto.

Valores simples:

| Nombre       | En eventos                          | Qué es                                                                                    |
| ------------ | ----------------------------------- | ----------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`, `loot_drop`          | La entidad que lo causó, o nada en caídas, fuego y similares. Compruébalo antes de usarlo |
| `damageType` | `entity_hurt`, `loot_drop`          | Texto, el id del mensaje del tipo de daño, como `player`, `mob`, `fall`, `lava` o `drown` |
| `amount`     | `entity_hurt`                       | El daño, como número                                                                      |
| `from`, `to` | `dimension_change`, `entity_travel` | Nombres de dimensión, como `minecraft:overworld` y `minecraft:the_nether`                 |
| `tick`       | `server_tick`, `entity_tick`        | La hora del mundo: para `server_tick`, la del Overworld                                   |
| `event`      | `mod_event`                         | El objeto del evento de la clase que indica `class`; sus métodos legibles funcionan       |
| `drops`      | `loot_drop`, `loot_roll`            | La lista de drops, mira debajo de la tabla de tipos de evento                             |
| `dimension`  | `entity_tick`                       | El id de la dimensión en la que está la entidad, como `minecraft:overworld`               |
| `shooter`    | `projectile_hit`                    | La entidad que disparó el proyectil, o `null` cuando no tiene ninguna                     |
| `target`     | `projectile_hit`                    | La entidad que alcanzó el proyectil, o `null` cuando golpeó un bloque                     |
| `hit`        | `projectile_hit`                    | `"entity"` o `"block"`, lo que alcanzó el proyectil                                       |
| `table`      | `loot_roll`                         | El id de la tabla de botín que se tiró, como `minecraft:chests/simple_dungeon`            |
| `targetType` | `loot_roll`                         | Para qué sirve la tabla, tomado del inicio de su ruta, mira más abajo                     |

`rdpl.level` es el mundo del servidor. `rdpl.level.getBlockState(pos)` da un estado de bloque, y `rdpl.level.getGameTime()` da la hora de juego.

### Dónde van los errores

Cada mensaje de script va a `logs/rdpl.log` en la carpeta del juego. Un script que falla nunca tumba el juego ni detiene a los demás scripts. Una línea del log nombra un archivo de script como `<namespace>:<path>`, como `shrine:scripts/chest_broken.js`, y un script en línea como `<entry file id>#<number>`.

| Caso                                                | Línea                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| --------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Archivo nombrado pero que falta                     | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| Error de compilación (una errata, `class`)          | `Script <name> did not compile: <message>`, y el script se omite hasta la siguiente recarga                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| Error en ejecución                                  | `Script <name> failed: <message>`, seguido de la pila del script con los números de línea                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| Pasado el límite de tiempo                          | `Script <name> took longer than 50 ms, stopped`, con 50 ms salvo que `timeLimitMs` indique otra cosa, y 5 ms para un script de cliente                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| Desactivado                                         | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`, anotado cuando un script falla o supera el límite de tiempo tres veces seguidas. Una ejecución limpia reinicia la cuenta. `<side>` es `server` o `client`. En el servidor, el ajuste `disableOnError` indica qué tipos hacen esto: vacío significa todos los tipos salvo `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` y `player_login`. Un script de cliente siempre lo hace, y solo se anota en el log |
| Clase de Java que falta                             | `Script <name> failed: The class <name> was not found`, cuando `java(className)` nombra una clase que no existe                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| Clase que no se puede usar en este lado             | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`, cuando la clase necesita otra clase que un servidor dedicado no tiene                                                                                                                                                                                                                                                                                                                                                                                        |
| No es una interfaz                                  | `Script <name> failed: rdpl.implement: <interface> is not an interface`, cuando `rdpl.implement` nombra una clase que no es una interfaz                                                                                                                                                                                                                                                                                                                                                                                                                                |
| Falta la interfaz                                   | `Script <name> failed: rdpl.implement: the interface <interface> was not found`, cuando `rdpl.implement` nombra una clase que no existe                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| Método sin función                                  | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`, cuando una llamada llega a un método que la tabla no tiene y la interfaz no tiene valor por defecto para él                                                                                                                                                                                                                                                                                                                                      |
| Método fuera del hilo del servidor                  | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`, y la llamada devuelve el valor cero                                                                                                                                                                                                                                                                                                                                                                                                                   |
| Método devuelve un tipo equivocado                  | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`, y la llamada devuelve el valor cero                                                                                                                                                                                                                                                                                                                                                                                                                      |
| Falla una función programada                        | `Script scheduled function took longer than 50 ms, stopped`, o `Script scheduled function failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| Un script `when` falla o supera el límite de tiempo | `Entry <id> is held back: its when script <name> failed` para las reglas de fabricación, o `The when script <name> failed, so the entry it gates is held back` para cartas, zonas y eventos. La entrada se omite y el resto del pack se ejecuta                                                                                                                                                                                                                                                                                                                         |
| La entrada no carga                                 | `<file id>: <reason>, ignoring it`, con los motivos listados bajo las tablas de eventos y de registro                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| Demasiadas funciones programadas                    | `Script scheduler: too many scheduled script functions, dropped`, una vez; después `rdpl.schedule` descarta las funciones siguientes sin escribir ninguna línea, hasta la siguiente recarga                                                                                                                                                                                                                                                                                                                                                                             |
| Un script tiene demasiadas funciones programadas    | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`, anotado una vez por script hasta que la cola se vacíe. `N` es `maxScheduledPerScript`, y las siguientes se descartan sin línea en el log                                                                                                                                                                                                                                                                                                                                                   |
| Sobre el presupuesto del tick                       | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`, anotado una vez por tick. `N` es `tickBudgetMs`. Una ejecución de script que empezaría después de eso se omite hasta el siguiente tick, y las funciones programadas vencidas esperan en la cola                                                                                                                                                                                                                                                                                         |
| Más allá de `errorLogLimit`                         | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`, una vez por script, en el primer error después de `N`. `N` es `errorLogLimit`                                                                                                                                                                                                                                                                                                                                                                                             |

Un script que no compiló sigue fallido hasta `/rdplserver reload`; corrige el archivo y recarga.

Usar `Packages` en un script no es un rechazo. El nombre no existe allí, así que el log muestra `Script <name> failed:` con un error de referencia.

### Eventos de script

`data/<namespace>/scripts/events/*.json`

El nombre del archivo lo eliges tú. RDPL lee todos los archivos JSON de la carpeta, y las entradas de varios archivos se aplican todas. Cada archivo es una entrada: el evento a escuchar, un filtro opcional y el script que se ejecuta cuando el evento se dispara.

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

| Clave         | Obligatorio                  | Valor                                               | Por defecto                                  | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------- | ---------------------------- | --------------------------------------------------- | -------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`    | no                           | lista de cadenas                                    | ninguno                                      | Ids de mods, espacios de nombres de packs u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                                                                                                                                                                                           |
| `event`       | sí                           | un tipo de evento                                   | ninguno                                      | El evento a escuchar, de la tabla de abajo                                                                                                                                                                                                                                                                                                                                                                       |
| `every`       | no                           | entero en ticks                                     | `1`; `20` para `player_tick` y `server_tick` | Se ejecuta solo en los ticks en que la hora del mundo es múltiplo de este valor. Se comprueba antes de ejecutar el script. Por debajo de 1 se registra en el log y la entrada se omite                                                                                                                                                                                                                           |
| `filter`      | no                           | objeto                                              | todos                                        | Acota el evento a los que coinciden. Se comprueba antes de ejecutar el script; mira las claves de filtro de abajo                                                                                                                                                                                                                                                                                                |
| `script`      | no                           | texto                                               | ninguno                                      | JavaScript en línea que se ejecuta                                                                                                                                                                                                                                                                                                                                                                               |
| `scriptFile`  | no                           | ruta                                                | ninguno                                      | Una ruta bajo `scripts/` del mismo espacio de nombres, que termina en `.js`                                                                                                                                                                                                                                                                                                                                      |
| `class`       | solo `mod_event`             | texto                                               | ninguno                                      | El nombre completo de la clase de evento que escucha una entrada `mod_event`. Mira abajo                                                                                                                                                                                                                                                                                                                         |
| `bus`         | solo `mod_event`             | texto                                               | `forge`                                      | El bus de eventos en el que se publica la clase. Solo se acepta `forge` en esta versión                                                                                                                                                                                                                                                                                                                          |
| `subclasses`  | solo `mod_event`             | booleano                                            | `false`                                      | `true` hace que la entrada también se ejecute para cada clase de evento que extiende `class`                                                                                                                                                                                                                                                                                                                     |
| `hook`        | solo `mod_event`             | objeto                                              | ninguno                                      | Escucha a través de un método de otro mod en lugar de un evento de Forge. Ocupa el lugar de `class`; mira Hooks fuera del bus del cargador más abajo                                                                                                                                                                                                                                                             |
| `when`        | no                           | objeto                                              | ninguno                                      | Condiciones que deben cumplirse todas, como el `when` de un diálogo: `advancement`, `dimension`, `scoreAtLeast` con `objective`, `team`, `data`, `gate` y el resto. Se comprueba para el jugador del evento; un evento sin jugador nunca pasa un `when`                                                                                                                                                          |
| `runs`        | no                           | texto                                               | ninguno                                      | Se inicia para el jugador: `mypack:name` ejecuta una función, `card:<id>` muestra una carta, `dialog:<id>` abre un diálogo, `command:<line>` ejecuta un comando, también uno del pack. `runsFor` y `runsAs` cambian para quién se inicia. Sin jugador, una función se ejecuta en la posición del evento; una carta o un diálogo se rechaza al cargar a menos que `runsFor` sea `everyone`, `dimension` o `claim` |
| `runsFor`     | no                           | `player`, `team`, `dimension`, `everyone` o `claim` | `player`                                     | Para quién se inicia `runs`. Necesita un `runs` válido; un valor incorrecto o un `runs` que falta omite la entrada. Un evento sin jugador necesita `everyone`, `dimension` o `claim` para mostrar una carta o un diálogo, nunca `team`. Un jugador sin equipo cuenta como un equipo de uno                                                                                                                       |
| `runsAs`      | no                           | `player` o `entity`                                 | `player`                                     | Como quién se inicia `runs`. Necesita un `runs` válido; un valor incorrecto o un `runs` que falta omite la entrada                                                                                                                                                                                                                                                                                               |
| `cancel`      | no                           | booleano                                            | `false`                                      | Detiene el evento donde puede detenerse. Se indica para cada evento abajo; en uno que no puede detenerse se registra y se ignora                                                                                                                                                                                                                                                                                 |
| `deny`        | no                           | texto                                               | ninguno                                      | Se muestra al jugador cuando `when` falla, como una línea de la barra de mensajes, o una carta como `card:<id>`. Se muestra como mucho cada dos segundos por entrada                                                                                                                                                                                                                                             |
| `denyCancels` | no                           | booleano                                            | `false`                                      | Un `when` fallido cancela el evento. Necesita `when` y un evento que pueda cancelarse                                                                                                                                                                                                                                                                                                                            |
| `saveHealth`  | no                           | número mayor que `0`                                | ninguno                                      | En `entity_death` con `cancel` o `denyCancels`, la salud con la que queda la entidad salvada                                                                                                                                                                                                                                                                                                                     |
| `priority`    | `mod_event` solo con `class` | `highest`, `high`, `normal`, `low` o `lowest`       | `low`                                        | La prioridad con la que se escucha el evento                                                                                                                                                                                                                                                                                                                                                                     |

Una entrada con `script` y `scriptFile` a la vez se omite y se registra como error. Una entrada necesita al menos uno de `runs`, `cancel` y un script; si no, se omite y se registra. Cuando `when` falla, se omiten `runs`, `cancel` y el script, y una entrada con `denyCancels` cancela el evento. Un script `when` que falla, supera el límite de tiempo o no compila cuenta como falso, así que la entrada se omite del mismo modo y el log lo nombra.

Una entrada `detector_change`, en `assets/<namespace>/scripts/events/`:

```json
{
  "event": "detector_change",
  "filter": { "detector": "gate_sensor", "dimension": "overworld" },
  "runs": "function mypack:gate_toggled"
}
```

Claves de filtro:

| Clave         | Valor                                                                 | Coincide con                                                                                                                                           |
| ------------- | --------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `dimension`   | id de dimensión, o una lista de ellos                                 | La dimensión en la que ocurre el evento                                                                                                                |
| `block`       | id de bloque, o una forma `#`                                         | El bloque colocado o roto                                                                                                                              |
| `detector`    | nombre de detector, o una lista de ellos                              | El nombre `detector` del bloque que cambió                                                                                                             |
| `entity`      | id de entidad                                                         | La entidad a la que se refiere el evento                                                                                                               |
| `item`        | id de ítem, o una forma `#`                                           | El ítem en la mano principal del jugador, del atacante o de quien coloca, mira abajo                                                                   |
| `biomes`      | nombre de bioma, o una lista de ellos                                 | El bioma en la posición del evento, con el nombre que usa `biomes` en una regla de carta                                                               |
| `raid`        | id de incursión, o una lista de ellas                                 | La incursión a la que se refiere el evento, para `raid_start`, `raid_wave` y `raid_end`. Un nombre sin espacio de nombres toma el del archivo del pack |
| `caveRegions` | clave de región de cueva, o una lista de ellas                        | La región de cueva en la posición del evento. Una clave sin espacio de nombres toma el del archivo del pack                                            |
| `rank`        | clave de rango, o una lista de ellas                                  | El rango que lleva la entidad del evento, mira abajo. Una clave sin espacio de nombres toma el del archivo del pack                                    |
| `gate`        | nombre de puerta, o una lista de ellas                                | La puerta a la que se refiere el evento, para los eventos `gate_`                                                                                      |
| `portal`      | nombre de portal, o una lista de ellos                                | El portal al que se refiere el evento, para `portal_lit` y `portal_travel`                                                                             |
| `portway`     | nombre de portway, o una lista de ellos                               | El portway al que se refiere el evento, para los eventos `portway_`                                                                                    |
| `container`   | nombre de contenedor, o una lista de ellos                            | El contenedor de pack al que se refiere el evento, para `container_open` y `container_close`                                                           |
| `game`        | nombre de archivo de juego, o una lista de ellos                      | El juego de mesa al que se refiere el evento, para `board_move` y `board_end`, con el nombre del archivo de juego, como `chess`                        |
| `command`     | nombre de comando                                                     | El nombre del comando, para `command_run`                                                                                                              |
| `advancement` | id de logro                                                           | El id del logro, para `advancement`                                                                                                                    |
| `button`      | `left` o `right`                                                      | El botón del ratón, para `block_click`                                                                                                                 |
| `keybind`     | id de tecla, como `mypack:board`                                      | La tecla pulsada, para `key_press`. Mira Archivos de teclas                                                                                            |
| `stage`       | nombre de fase o lista                                                | La fase que cambió, para `stage_change`                                                                                                                |
| `change`      | `added` o `removed`                                                   | Si la fase se añadió o se quitó, para `stage_change`                                                                                                   |
| `food`        | `true`                                                                | El objeto es cualquier comida. Funciona donde funciona `item`                                                                                          |
| `kinds`       | `living`, `projectile`, `arrow` o `nonliving`, o una lista de ellos   | El tipo de entidad, solo para `entity_spawn`. Sin él solo coincide `living`, y los mobs del pack cuentan como vivos                                    |
| `team`        | nombre de equipo, o una lista de ellos                                | El equipo del jugador o la entidad a la que se refiere el evento                                                                                       |
| `claim`       | nombre de jugador o equipo, o una lista de ellos                      | El dueño del claim en la posición del evento                                                                                                           |
| `structure`   | nombre de estructura, o una lista de ellas                            | La estructura en la posición del evento                                                                                                                |
| `season`      | nombre de estación, o una lista de ellas                              | La estación actual                                                                                                                                     |
| `network`     | nombre de red, o una lista de ellas                                   | La red, para `portway_refused` y `portway_arrive`                                                                                                      |
| `table`       | id de tabla de botín, o una lista de ellas                            | La tabla de botín, para `loot_roll`                                                                                                                    |
| `targetType`  | `chest`, `block`, `entity`, `fishing` u `other`, o una lista de ellos | El tipo de tabla de botín, para `loot_roll`                                                                                                            |
| `zone`        | nombre de zona, o una lista de ellas                                  | La zona, para `zone_denied`                                                                                                                            |
| `lock`        | nombre de cerradura, o una lista de ellas                             | La cerradura de objeto, para `item_lock_hit`                                                                                                           |
| `group`       | nombre de grupo, o una lista de ellos                                 | El grupo de turnos, para `turn_start` y `turn_end`                                                                                                     |
| `data`        | clave de dato, o una lista de ellas                                   | Los datos que cambiaron, para `data_change`                                                                                                            |

Un evento sin bloque nunca coincide con un filtro `block`. Por eso una entrada `entity_hurt`, `entity_spawn`, `entity_despawn` o `player_login` con una clave `block` nunca se ejecuta.

El filtro `item` comprueba la mano principal de:

- el atacante en `entity_hurt` y `loot_drop`, donde también cuenta un mob
- el jugador en `block_break`, `player_login`, `block_harvest` y `weight_tier`
- quien coloca en `block_place`: la mano con la que se colocó el bloque; si quien coloca no es un jugador, la mano principal de quien coloca
- `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss` y `trade`: la pila de la que trata el evento, la usada, creada, recogida, tirada o recibida en el intercambio

Todo tipo de evento recibe `pos`, `entity`, `player` e `item` además de los valores de abajo, así que un script nunca necesita saber para qué evento se ejecuta. `pos` es la posición del evento (el origen del mundo en `server_tick` y `map_reset`). `entity` es la entidad a la que se refiere el evento, o `null`. `player` es esa entidad cuando es un jugador; si no, el jugador detrás del evento, como el atacante o quien mata, o `null`. `item` es la pila que comprueba el filtro `item`, que está vacía si no hay ninguna. Los valores de abajo son los que un evento añade o nombra para sí mismo. Un `mod_event` recibe esas cuatro de su propio evento.

Tipos de evento:

| Evento               | Cuándo se dispara                                                                                                                                                                                                                                                                               | Valores que recibe el script                                                                                                                                         | `"cancel"` funciona                     |
| -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------- |
| `block_place`        | Se coloca un bloque                                                                                                                                                                                                                                                                             | `rdpl`, `pos`, `state`, `entity` (quien lo coloca)                                                                                                                   | Sí                                      |
| `block_break`        | Un jugador rompe un bloque                                                                                                                                                                                                                                                                      | `rdpl`, `pos`, `state`, `player`                                                                                                                                     | Sí                                      |
| `entity_hurt`        | Cualquier entidad viva, incluidos los jugadores, está a punto de recibir daño; no una que le sea invulnerable, ya esté muerta o sea resistente al fuego frente a daño por fuego                                                                                                                 | `rdpl`, `entity`, `attacker`, `damageType`, `amount`                                                                                                                 | Sí                                      |
| `entity_spawn`       | Un mob entra al mundo por primera vez (no los jugadores)                                                                                                                                                                                                                                        | `rdpl`, `entity`                                                                                                                                                     | Sí, y la entidad nunca aparece          |
| `entity_despawn`     | Un mob desaparece, o el retiro temporal de una variante de entidad la quita                                                                                                                                                                                                                     | `rdpl`, `entity`                                                                                                                                                     | Sí                                      |
| `entity_tick`        | Cada `every` ticks (20) por cada entidad cargada que no sea un jugador. Filtros: `entity`, `dimension`, `biomes`, `caveRegions`                                                                                                                                                                 | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                                                         | No                                      |
| `projectile_hit`     | Una flecha, una bola de fuego o un ítem lanzado golpea una entidad o un bloque. `entity` es el proyectil, así que el filtro `entity` lo nombra, como `minecraft:arrow`. Filtros: `entity`, `dimension`, `biomes`                                                                                | `rdpl`, `entity` (el proyectil), `shooter`, `target`, `hit` (`"entity"` o `"block"`), `pos`, `player` (cuando un jugador lo disparó)                                 | Sí, y el impacto se detiene             |
| `player_login`       | Un jugador se une                                                                                                                                                                                                                                                                               | `rdpl`, `player`                                                                                                                                                     | No                                      |
| `player_tick`        | Cada `every` ticks, para cada jugador, tras el tick                                                                                                                                                                                                                                             | `rdpl`, `player`, `pos`                                                                                                                                              | No                                      |
| `server_tick`        | Cada `every` ticks, una vez, tras el tick                                                                                                                                                                                                                                                       | `rdpl` (el Overworld), `tick` (la hora del mundo)                                                                                                                    | No                                      |
| `dimension_change`   | Un jugador ha llegado a otra dimensión                                                                                                                                                                                                                                                          | `rdpl`, `player`, `from`, `to` (nombres de dimensión como `minecraft:the_nether`)                                                                                    | No                                      |
| `loot_drop`          | Un mob ha muerto y sus objetos están a punto de aparecer (`"cancel"` los borra)                                                                                                                                                                                                                 | `rdpl`, `entity`, `attacker`, `damageType` (el id de mensaje del tipo de daño), `drops`                                                                              | Sí                                      |
| `loot_roll`          | Se tira una tabla de botín y sus objetos están a punto de aparecer, para un cofre, un bloque, un mob, una pesca, un regalo, un trueque o una excavación. `"cancel"` los borra                                                                                                                   | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                                                    | Sí, y borra los objetos                 |
| `entity_travel`      | Una entidad está a punto de ir a otra dimensión                                                                                                                                                                                                                                                 | `rdpl`, `entity`, `from`, `to` (nombres de dimensión como `minecraft:the_nether`)                                                                                    | Sí, y la entidad se queda donde está    |
| `mod_event`          | El evento que nombra `class` se dispara en el servidor                                                                                                                                                                                                                                          | `rdpl`, `event`, `player`                                                                                                                                            | Sí, cuando ese evento se puede cancelar |
| `pregen_done`        | Una pregeneración ha terminado. Una detenida no lo dispara                                                                                                                                                                                                                                      | `rdpl`                                                                                                                                                               | No                                      |
| `map_reset`          | Un reinicio de mapa ha terminado                                                                                                                                                                                                                                                                | `rdpl`, `swept`                                                                                                                                                      | No                                      |
| `firework_burst`     | Un cohete de un ítem con `firework` explota                                                                                                                                                                                                                                                     | `rdpl`, `firework`, `pos`                                                                                                                                            | No                                      |
| `bell_ring`          | Una campana de un paquete está a punto de sonar, por un clic, un proyectil o redstone (`"cancel"` la detiene)                                                                                                                                                                                   | `rdpl`, `pos`, `state`, `player` (ninguno si ningún jugador la hizo sonar)                                                                                           | Sí, y la campana permanece en silencio  |
| `portal_lit`         | Se enciende un marco de portal de dimensión, con su encendedor o con un fluido                                                                                                                                                                                                                  | `rdpl`, `pos` (el primer bloque de portal), `player` (ninguno para un fluido), `portal`                                                                              | No                                      |
| `portal_travel`      | Un jugador viaja a través de un bloque de portal de dimensión                                                                                                                                                                                                                                   | `rdpl`, `pos`, `player`, `portal`                                                                                                                                    | No                                      |
| `gate_unlock`        | Una puerta se abre para un jugador, en el mismo momento que `gate_open`                                                                                                                                                                                                                         | `rdpl`, `player`, `gate`                                                                                                                                             | No                                      |
| `gate_refused`       | Una puerta hace retroceder a un jugador                                                                                                                                                                                                                                                         | `rdpl`, `player`, `gate`                                                                                                                                             | No                                      |
| `portway_activate`   | Un jugador activa un portway haciendo clic derecho sobre él                                                                                                                                                                                                                                     | `rdpl`, `pos`, `player`, `portway`, `network`                                                                                                                        | No                                      |
| `portway_travel`     | Un viaje por portway ha superado todas las comprobaciones y está a punto de producirse                                                                                                                                                                                                          | `rdpl`, `player`, `from` (el portway de salida, vacío para un ítem), `to` (el destino), `portway` (el destino), `network`                                            | Sí, se rechaza el viaje                 |
| `board_move`         | Se ha jugado un movimiento en un juego de tablero, por un jugador o por el ordenador                                                                                                                                                                                                            | `rdpl`, `pos`, `player` (el primer titular en línea del bando que movió, vacío cuando movió el ordenador), `board`, `game`, `side`, `from`, `to`, `piece`            | No                                      |
| `board_end`          | Una partida de tablero ha terminado, por un resultado, una rendición, un acuerdo o el reloj. Terminar un tablero con `game board end` no lo dispara                                                                                                                                             | `rdpl`, `pos`, `board`, `game`, `winner` (el nombre de un bando, o `draw`), `reason`                                                                                 | No                                      |
| `container_open`     | Un jugador abre un bloque contenedor de pack                                                                                                                                                                                                                                                    | `rdpl`, `pos`, `player`, `container`                                                                                                                                 | Sí                                      |
| `gate_open`          | Una puerta se abre para un jugador                                                                                                                                                                                                                                                              | `rdpl`, `player`, `gate`                                                                                                                                             | No                                      |
| `card_show`          | Una regla de cartas ha mostrado su carta a un jugador                                                                                                                                                                                                                                           | `rdpl`, `player`, `card`                                                                                                                                             | No                                      |
| `hearts_change`      | Se ha otorgado a un jugador una recompensa o una pérdida de corazones                                                                                                                                                                                                                           | `rdpl`, `player`, `reward` (el `id` de la entrada), `loss`                                                                                                           | No                                      |
| `player_downed`      | Un jugador cae en lugar de morir, véase Caída                                                                                                                                                                                                                                                   | `rdpl`, `player`, `by` (la entidad que asestó el golpe, o vacío)                                                                                                     | No                                      |
| `player_revived`     | Un jugador caído es reanimado por un compañero de equipo                                                                                                                                                                                                                                        | `rdpl`, `player`, `by` (quien lo reanima)                                                                                                                            | No                                      |
| `exposure_level`     | El nivel de un jugador en un peligro cambia, al alza o a la baja                                                                                                                                                                                                                                | `rdpl`, `player`, `hazard`, `from`, `to`                                                                                                                             | No                                      |
| `order_done`         | Se ha completado una orden de trabajo, una vez por cada jugador al que recompensa                                                                                                                                                                                                               | `rdpl`, `player`, `sign` (la palabra `sign` de la orden)                                                                                                             | No                                      |
| `round_start`        | Se abre una ronda, después de colocar a los equipos                                                                                                                                                                                                                                             | `rdpl`                                                                                                                                                               | No                                      |
| `round_end`          | Termina una ronda, por tiempo, puntuación, un ganador o un reinicio                                                                                                                                                                                                                             | `rdpl`, `objective` (el objetivo terminado), `winner` (el nombre mostrado del equipo o jugador ganador, vacío cuando no hay ninguno)                                 | No                                      |
| `team_join`          | Un jugador se une a un equipo, por un comando, una carta, una elección o un sorteo                                                                                                                                                                                                              | `rdpl`, `player`, `team` (el nombre del equipo), `teamName` (su nombre mostrado)                                                                                     | No                                      |
| `team_leave`         | Un jugador abandona un equipo, incluso al pasarse a otro                                                                                                                                                                                                                                        | `rdpl`, `player`, `team` (el nombre del equipo), `teamName` (su nombre mostrado)                                                                                     | No                                      |
| `intro_done`         | Un jugador ha terminado la introducción del mundo                                                                                                                                                                                                                                               | `rdpl`, `player`                                                                                                                                                     | No                                      |
| `player_logout`      | Un jugador se va                                                                                                                                                                                                                                                                                | `rdpl`, `player`                                                                                                                                                     | No                                      |
| `player_respawn`     | Un jugador ha reaparecido                                                                                                                                                                                                                                                                       | `rdpl`, `player`                                                                                                                                                     | No                                      |
| `player_death`       | Un jugador está muriendo                                                                                                                                                                                                                                                                        | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                           | No                                      |
| `entity_death`       | Una entidad viva que no es un jugador está muriendo                                                                                                                                                                                                                                             | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                           | Sí                                      |
| `entity_phase`       | Una variante de entidad pasa a otra fase de salud o vuelve a su base, véase Fases. No se dispara para un jugador                                                                                                                                                                                | `rdpl`, `entity`, `from`, `to` (números de fase, `0` para la base)                                                                                                   | No                                      |
| `block_interact`     | Un jugador hace clic derecho sobre un bloque                                                                                                                                                                                                                                                    | `rdpl`, `pos`, `state`, `player`, `facing`, `hand`                                                                                                                   | Sí                                      |
| `item_use`           | Un jugador hace clic derecho con un ítem, en el aire o sobre un bloque. Un clic sobre un bloque puede dispararlo para el bloque y de nuevo para el ítem                                                                                                                                         | `rdpl`, `pos` (`null` para un clic en el aire), `player`, `item`, `hand` y `state` cuando se hizo clic sobre un bloque                                               | Sí                                      |
| `block_click`        | Un jugador hace clic izquierdo o derecho sobre un bloque (`"cancel"` lo detiene)                                                                                                                                                                                                                | `rdpl`, `pos`, `state`, `player`, `hand`, `button`                                                                                                                   | Sí                                      |
| `entity_interact`    | Un jugador hace clic derecho sobre una entidad (`"cancel"` lo detiene)                                                                                                                                                                                                                          | `rdpl`, `entity`, `player`, `hand`                                                                                                                                   | Sí                                      |
| `chat`               | Un jugador envía un mensaje de chat. Un script que devuelve el texto `"cancel"` cancela el mensaje; cualquier otro texto que devuelva reemplaza el mensaje                                                                                                                                      | `rdpl`, `player`, `message`                                                                                                                                          | Sí                                      |
| `command_run`        | Un comando está a punto de ejecutarse (`"cancel"` lo detiene)                                                                                                                                                                                                                                   | `rdpl`, `command`, `args`, `sender`, `player` (cuando lo envió un jugador)                                                                                           | Sí                                      |
| `explosion`          | Una explosión está a punto de romper bloques. `"cancel"` mantiene los bloques; las entidades siguen recibiendo daño                                                                                                                                                                             | `rdpl`, `pos`, `blocks`, `entity`                                                                                                                                    | Sí                                      |
| `advancement`        | Un jugador obtiene un logro                                                                                                                                                                                                                                                                     | `rdpl`, `player`, `id`                                                                                                                                               | No                                      |
| `container_close`    | Un jugador cierra un bloque contenedor de pack                                                                                                                                                                                                                                                  | `rdpl`, `pos`, `player`, `container`                                                                                                                                 | No                                      |
| `inventory_change`   | Cambia una ranura del inventario de un jugador. Mientras hay una ventana abierta, como un cofre, el cambio se informa al cerrarla                                                                                                                                                               | `rdpl`, `player`, `slot`, `item`                                                                                                                                     | No                                      |
| `server_started`     | El servidor se ha iniciado                                                                                                                                                                                                                                                                      | `rdpl` (el Overworld)                                                                                                                                                | No                                      |
| `server_stopping`    | El servidor está a punto de detenerse                                                                                                                                                                                                                                                           | `rdpl` (el Overworld)                                                                                                                                                | No                                      |
| `level_tick`         | Cada `every` ticks (20), en cada dimensión                                                                                                                                                                                                                                                      | `rdpl`, `tick`, `dimension`                                                                                                                                          | No                                      |
| `block_random_tick`  | Un bloque recibe un tick aleatorio                                                                                                                                                                                                                                                              | `rdpl`, `pos`, `state`                                                                                                                                               | No                                      |
| `detector_change`    | Un bloque de paquete con una clave `detector` ve cómo su energía de redstone se activa o se desactiva. Filtros: `detector`, `dimension`, `block`, `biomes`, `caveRegions`                                                                                                                       | `rdpl`, `pos`, `state`, `detector`, `powered`                                                                                                                        | No                                      |
| `block_fall_start`   | Un bloque empieza a caer                                                                                                                                                                                                                                                                        | `rdpl`, `pos`, `state`, `entity`                                                                                                                                     | No                                      |
| `block_fall_end`     | Un bloque que cae aterriza y se coloca en el punto donde aterriza. No se dispara cuando el bloque se rompe en su lugar                                                                                                                                                                          | `rdpl`, `pos`, `state`, `entity`                                                                                                                                     | No                                      |
| `block_pick`         | Un jugador en modo creativo elige un bloque con el botón central                                                                                                                                                                                                                                | `rdpl`, `pos`, `state`, `item`, `player`                                                                                                                             | No                                      |
| `item_consume`       | Un jugador termina de usar un ítem, como comer o beber                                                                                                                                                                                                                                          | `rdpl`, `player`, `item`, `phase` (`"start"` o `"finish"`)                                                                                                           | Sí, en `start`                          |
| `item_craft`         | Un jugador saca un ítem fabricado o fundido de una cuadrícula de fabricación o de un horno                                                                                                                                                                                                      | `rdpl`, `player`, `item`, `source` (`"craft"` o `"smelt"`)                                                                                                           | No                                      |
| `item_pickup`        | Un jugador recoge un ítem caído                                                                                                                                                                                                                                                                 | `rdpl`, `player`, `item`, `phase` (`"before"` o `"after"`)                                                                                                           | Sí, en `before`                         |
| `item_toss`          | Un jugador suelta un ítem                                                                                                                                                                                                                                                                       | `rdpl`, `player`, `item`                                                                                                                                             | Sí                                      |
| `block_harvest`      | Un jugador cosecha un cultivo maduro con clic derecho, véase Cosecha con clic derecho                                                                                                                                                                                                           | `rdpl`, `pos`, `state` (el cultivo antes de cosecharse), `player`, `fortune`, `replant`                                                                              | No                                      |
| `trade`              | Un jugador completa un intercambio con un aldeano                                                                                                                                                                                                                                               | `rdpl`, `entity` (el aldeano), `player`, `item` (lo que obtuvo el jugador), `bought`, `boughtSecond`, `sold` (pilas de ítems del intercambio)                        | No                                      |
| `weight_tier`        | El peso cargado de un jugador pasa a otro nivel de la regla de pesos de ítems, o sale de todos los niveles                                                                                                                                                                                      | `rdpl`, `player`, `from`, `to` (números de nivel contados desde `0`, `-1` para ningún nivel)                                                                         | No                                      |
| `structure_place`    | Una estructura de un pack se escribe en el mundo: un mapa de estructura, una mazmorra o una parcela de aldea. Se dispara una vez por cada estructura, en el chunk que contiene su origen, y se ejecuta mientras se genera el mundo                                                              | `rdpl`, `pos` (el origen de la estructura), `id` (la clave de la estructura), `dimension`                                                                            | No                                      |
| `structure_respawn`  | Una estructura que reaparece se ha reiniciado (se ejecutó su regla `respawn`)                                                                                                                                                                                                                   | `rdpl`, `pos` (el origen de la estructura), `id` (la clave de la estructura), `dimension`                                                                            | No                                      |
| `raid_start`         | Empieza una incursión, sin jugador                                                                                                                                                                                                                                                              | `rdpl`, `raid` (el id de la incursión), `waves` (cuántas oleadas tiene)                                                                                              | No                                      |
| `raid_wave`          | Llega una oleada de una incursión, sin jugador                                                                                                                                                                                                                                                  | `rdpl`, `raid`, `wave` (la oleada que llegó), `waves`                                                                                                                | No                                      |
| `raid_end`           | Termina una incursión, ganada o perdida, sin jugador                                                                                                                                                                                                                                            | `rdpl`, `raid`, `wave`, `waves`, `won` (`true` si se gana)                                                                                                           | No                                      |
| `dialog_pick`        | Un jugador elige una respuesta, después de sus `sets`, `runs`, `card` y `loot`, y antes de que la conversación pase a su siguiente nodo                                                                                                                                                         | `rdpl`, `dialog`, `node`, `reply` (el número elegido), `text` (el texto de la respuesta)                                                                             | No                                      |
| `dialog_end`         | Termina una conversación, después de que se ejecute su función `closes`                                                                                                                                                                                                                         | `rdpl`, `dialog`, `node`                                                                                                                                             | No                                      |
| `environment_change` | Un entorno se activa o desactiva en una dimensión, por un comando o una temporada. Cargar un mundo guardado nunca lo dispara                                                                                                                                                                    | `rdpl`, `dimension`, `environment` (el primer entorno que se activó, o vacío), `entered` y `left` (listas de nombres), `pos` (el punto de aparición de la dimensión) | No                                      |
| `dice_roll`          | Se anuncia una tirada de `/rdplserver game` o de un ítem que tiene `rolls`, después de sus reglas de cartas                                                                                                                                                                                     | `rdpl`, `pos`, `player` (ninguno para la consola o un bloque de comandos), `what`, `total`                                                                           | No                                      |
| `key_press`          | Un jugador pulsa una tecla de un pack, después de que empiece su `runs`. Antes se aplica el `cooldown` de la tecla, así que una pulsación dentro de él no dispara nada. Mira Archivos de teclas                                                                                                 | `rdpl`, `player`, `keybind` (el id de la tecla)                                                                                                                      | No                                      |
| `stage_change`       | Se añade una fase a un jugador o se le quita, por un comando, un script u otro mod, en las fases por etiqueta del pack o en GameStages cuando está presente. Se dispara una vez por cada cambio real: añadir una fase que el jugador ya tiene no dispara nada                                   | `rdpl`, `player`, `stage` (el nombre de la fase), `change` (`"added"` o `"removed"`), `added` (`true` para una fase añadida)                                         | No                                      |
| `air_click`          | Un jugador hace clic izquierdo en el aire: el brazo se mueve sin bloque ni entidad golpeada. Se dispara solo para la mano principal, nunca cuando el mismo tick golpeó una entidad o un bloque, nunca cuando el servidor encuentra un bloque al alcance del jugador, y nunca para un espectador | `rdpl`, `player`, `hand`, `button` (`"left"`)                                                                                                                        | No                                      |
| `claim_enter`        | Un jugador entra en un claim                                                                                                                                                                                                                                                                    | `rdpl`, `player`, `claim`                                                                                                                                            | No                                      |
| `claim_leave`        | Un jugador sale de un claim                                                                                                                                                                                                                                                                     | `rdpl`, `player`, `claim`                                                                                                                                            | No                                      |
| `claim_denied`       | Un claim detiene a un jugador                                                                                                                                                                                                                                                                   | `rdpl`, `player`, `claim`                                                                                                                                            | No                                      |
| `zone_denied`        | Una regla de zona detiene a un jugador. Filtros: `zone`                                                                                                                                                                                                                                         | `rdpl`, `player`, `zone`                                                                                                                                             | No                                      |
| `item_lock_hit`      | Una cerradura de objeto detiene a un jugador. Filtros: `lock`                                                                                                                                                                                                                                   | `rdpl`, `player`, `lock`, `item` (la pila bloqueada)                                                                                                                 | No                                      |
| `carry_pickup`       | Un jugador recoge un bloque para llevarlo                                                                                                                                                                                                                                                       | `rdpl`, `player`, `item` (el bloque)                                                                                                                                 | No                                      |
| `carry_putdown`      | Un jugador deja un bloque que llevaba                                                                                                                                                                                                                                                           | `rdpl`, `player`, `item` (el bloque)                                                                                                                                 | No                                      |
| `soulbound_keep`     | Un jugador conserva un objeto ligado al alma                                                                                                                                                                                                                                                    | `rdpl`, `player`, `slot`, `item`                                                                                                                                     | No                                      |
| `sleep_start`        | Un jugador intenta usar una cama, antes de las comprobaciones propias del juego, por lo que también se activa cuando el juego después rechaza dormir                                                                                                                                            | `rdpl`, `player`                                                                                                                                                     | No                                      |
| `sleep_end`          | Un jugador se despierta                                                                                                                                                                                                                                                                         | `rdpl`, `player`                                                                                                                                                     | No                                      |
| `first_join`         | Un jugador entra por primera vez                                                                                                                                                                                                                                                                | `rdpl`, `player`                                                                                                                                                     | No                                      |
| `data_change`        | Cambia un valor de datos. Filtros: `data`                                                                                                                                                                                                                                                       | `rdpl`, `player`, `data`                                                                                                                                             | No                                      |
| `gate_spent`         | Se gasta una puerta. Filtros: `gate`                                                                                                                                                                                                                                                            | `rdpl`, `player`, `gate`                                                                                                                                             | No                                      |
| `biome_enter`        | Un jugador entra en un bioma                                                                                                                                                                                                                                                                    | `rdpl`, `player`, `biome`                                                                                                                                            | No                                      |
| `structure_enter`    | Un jugador entra en una estructura                                                                                                                                                                                                                                                              | `rdpl`, `player`, `structure`                                                                                                                                        | No                                      |
| `cave_region_enter`  | Un jugador entra en una región de cueva                                                                                                                                                                                                                                                         | `rdpl`, `player`, `region`                                                                                                                                           | No                                      |
| `portway_refused`    | Se rechaza un viaje por portway. Filtros: `portway`, `network`                                                                                                                                                                                                                                  | `rdpl`, `player`, `portway`, `network`, `reason`                                                                                                                     | No                                      |
| `portway_arrive`     | Un jugador llega por un portway. Filtros: `portway`, `network`                                                                                                                                                                                                                                  | `rdpl`, `player`, `portway`, `network`, `reason`                                                                                                                     | No                                      |
| `turn_start`         | Empieza un turno, sin jugador. Filtros: `group`                                                                                                                                                                                                                                                 | `rdpl`, `group`                                                                                                                                                      | No                                      |
| `turn_end`           | Termina un turno, sin jugador. Filtros: `group`                                                                                                                                                                                                                                                 | `rdpl`, `group`                                                                                                                                                      | No                                      |
| `season_change`      | Cambia la estación, sin jugador                                                                                                                                                                                                                                                                 | `rdpl`, `season`, `from`, `to`                                                                                                                                       | No                                      |
| `craft_denied`       | Se impide a un jugador fabricar                                                                                                                                                                                                                                                                 | `rdpl`, `player`, `rule`, `output`                                                                                                                                   | No                                      |

Un script cuyo valor final es el texto `"cancel"` cancela el evento allí donde la tabla dice que `"cancel"` funciona. La excepción son `item_consume` y `item_pickup`: cada uno se dispara dos veces, distinguidas por `phase`. Una entrada con `cancel` o `denyCancels` se ejecuta en `start` o `before`, y cualquier otra en `finish` o `after`, así que un script que solo devuelve `"cancel"` no cancela estos dos. Un evento que una regla de zona u otro mod ya canceló nunca llega a un script. `entity_despawn` no se dispara por muertes, descargas de chunks, `/kill` ni cuando Peaceful quita un mob.

Todo evento que tiene claves de filtro lee `dimension`, `biomes`, `caveRegions`, `structure`, `season` y `claim`, y también `team` y `rank` cuando puede intervenir un jugador o una entidad. Hay dos excepciones:

- `level_tick`, `environment_change` y `season_change` leen solo `dimension` y `season`.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` y los eventos `pack:` no leen ninguno.

Los tipos nuevos leen solo algunas claves de filtro:

- `player_tick`, `dimension_change`, `chat` e `inventory_change` leen `dimension`, `item`, `biomes` y `caveRegions`.
- `loot_drop`, `entity_travel`, `map_reset`, `pregen_done`, `card_show`, `order_done`, `dialog_pick`, `dialog_end`, `hearts_change`, `player_downed`, `player_revived`, `exposure_level`, `player_logout`, `player_respawn`, `player_death`, `entity_death`, `entity_phase`, `entity_interact`, `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss`, `trade`, `weight_tier`, `team_join`, `team_leave`, `intro_done`, `dice_roll`, `claim_enter`, `claim_leave`, `claim_denied`, `carry_pickup`, `carry_putdown`, `soulbound_keep`, `sleep_start`, `sleep_end`, `biome_enter`, `structure_enter`, `cave_region_enter`, `first_join` y `craft_denied` leen `dimension`, `entity`, `item`, `rank`, `biomes` y `caveRegions`.
- `gate_spent` lee `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions` y `gate`. `zone_denied` lee lo mismo con `zone`, `item_lock_hit` con `lock`, `data_change` con `data`, y `portway_refused` y `portway_arrive` con `portway` y `network`.
- `turn_start` y `turn_end` leen `dimension` y `group`; `season_change` lee `dimension` y `season`.
- `loot_roll` lee `dimension`, `entity`, `table` y `targetType`.
- `block_interact`, `block_harvest`, `block_place`, `block_break`, `entity_hurt`, `entity_spawn` y `entity_despawn` leen todas las claves.
- `block_click` lee `dimension`, `block`, `item`, `biomes`, `caveRegions` y `button`.
- `block_random_tick`, `block_fall_start` y `block_fall_end` leen `dimension`, `block`, `biomes` y `caveRegions`; `block_pick` lee `dimension`, `block`, `item` y `biomes`.
- `bell_ring` lee `dimension` y `block`.
- `entity_tick` y `explosion` leen `dimension`, `entity`, `biomes` y `caveRegions`; `projectile_hit` lee `dimension`, `entity` y `biomes`, donde `entity` nombra el proyectil.
- `structure_place`, `structure_respawn` y `firework_burst` leen `dimension`, `biomes` y `caveRegions`; `environment_change` y `level_tick` leen `dimension`.
- `raid_start`, `raid_wave` y `raid_end` leen `dimension` y `raid`.
- `gate_open`, `gate_unlock` y `gate_refused` leen `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions` y `gate`. `portal_lit` y `portal_travel` leen lo mismo con `portal`, `portway_activate` y `portway_travel` con `portway`, y `container_open` con `container`. `container_close` lee solo `container`.
- `board_move` y `board_end` leen `dimension` y `game`; `command_run` lee `dimension` y `command`; `advancement` lee `dimension` y `advancement`.
- `mod_event` lee `dimension` y `rank`.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` y los eventos de script que un pack nombra por sí mismo no leen ninguna clave de filtro.
- `key_press` lee `dimension` y `keybind`.
- `stage_change` lee `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions`, `stage` y `change`.
- `air_click` lee `dimension`, `item`, `biomes` y `caveRegions`.

`rank` acepta la clave de una definición de rango, o una lista de claves, y coincide cuando la entidad a la que se refiere el evento tiene uno de esos rangos. Una clave sin espacio de nombres toma el espacio de nombres del archivo del pack en el que está el filtro. Los eventos cuya entidad no tiene rango nunca coinciden con un filtro `rank`. `rdpl.rank(entity)` da a un script la misma clave como texto, o una cadena vacía para una entidad sin rango.

Si el filtro tiene una clave que el evento no lee, la entrada se omite y el log dice `the <event> event does not read the filter key '<key>', skipping the entry`.

Notas sobre las claves de filtro y el tiempo:

- `entity` acepta ids de entidad, los tipos `#monster`, `#creature`, `#ambient` y `#water_creature`, y etiquetas de tipo de entidad con espacio de nombres, como `#minecraft:skeletons`.
- En `loot_drop`, `entity` es el mob que murió e `item` lo que lleva su asesino. En `entity_travel`, `entity` es el viajero.
- `loot_roll` se dispara una vez por cada tirada de una tabla de botín, después de quitar los drops de objetos desactivados y las entradas que eliminan las eliminaciones de botín. Se dispara para toda tabla tirada mediante la llamada de tablas de botín del juego, incluida la tabla de muerte de un mob, así que la muerte de un mob dispara `loot_drop` y `loot_roll`. `entity` es el mob al que pertenece la tabla, y está vacío en un cofre. `player` es el jugador que mató al mob o abrió el cofre, y está vacío cuando ningún jugador causó la tirada. `pos` es la posición del mob, si no la del jugador, si no el origen del mundo.
- `table` y `targetType` aceptan un valor o una lista. `table` coincide con el id completo (`shrine:chests/vault`) o con el id sin su espacio de nombres (`chests/vault`).
- Un script de `loot_roll` no se dispara de nuevo por una tirada que causan sus propios comandos.
- `player_tick` y `server_tick` se ejecutan cada 20 ticks salvo que `every` indique otra cosa.
- Un `projectile_hit` cancelado deja el proyectil volando: no se quita, no hace daño y no se clava. La entrada se ejecuta una vez por cada entidad o bloque que atraviesa el proyectil, y los ticks posteriores dentro del mismo objetivo se cancelan sin volver a ejecutarla. Un muro grueso la ejecuta una vez por cada bloque que cruza el proyectil.
- `server_tick` se ejecuta una vez por intervalo para todo el servidor, con el reloj del Overworld, y no tiene jugador.
- `detector_change` se dispara al final del tick del mundo, después de que cambie el estado `powered` del bloque. `state` es el estado del detector tras el cambio y `powered` es el nuevo valor. No tiene jugador y no se puede cancelar, así que una carta o un diálogo en `runs` necesita un `runsFor` de `everyone`, `dimension` o `claim`. Un detector colocado junto a una fuente de energía no se dispara por la energía que ya tenía.

Si un script de un tipo nuevo (`player_tick`, `server_tick`, `dimension_change`, `loot_drop`, `entity_travel`, `mod_event`) falla o supera el límite de tiempo, se desactiva hasta la próxima recarga. El log dice `Script <name> is turned off until the next reload`. Los scripts de los tipos antiguos siguen ejecutándose.

En un script `loot_drop`, `drops` es la lista de lo que suelta el mob:

- `drops.size()` devuelve el número de pilas.
- `drops.stack(index)` devuelve la pila de ítems en ese índice.
- `drops.remove(index)` quita la pila de ese índice.
- `drops.clear()` quita todas las pilas.
- `drops.add(item, count)` añade una pila que aparece donde murió el mob.

Un script puede añadir como máximo 32 pilas por muerte. Añadir más lanza un error con el mensaje `A loot_drop script can add at most 32 stacks`. Un ítem desconocido o una cantidad menor de 1 lanza un error con el mensaje `Unknown item`. Ambos detienen el script igual que cualquier otro error de script.

En un script `loot_roll`, `drops` es la lista que tiró la tabla y tiene los mismos métodos. El límite de 32 pilas es por tirada, y el error dice `A loot_roll script can add at most 32 stacks`.

`targetType` es `chest`, `block`, `entity`, `fishing`, `gift`, `barter` o `archaeology`, tomado del inicio de la ruta de la tabla tirada. Una tabla con cualquier otra ruta tiene el tipo `other`.

`mod_event` permite que un script escuche un evento de otro mod, o uno de los propios del juego, por el nombre de su clase. Pon el nombre completo de la clase en `class`. RDPL registra el problema e ignora la entrada en estos casos:

- falta `class`: `a mod_event needs a class`
- no existe esa clase: `the class <name> was not found`
- la clase no es una clase de evento que pueda escucharse: `the class <name> is not a Forge event`
- `bus` no nombra ningún bus conocido: `the bus <bus> is not known, use one of forge, ignoring it`.
- La clase es abstracta y `subclasses` no es `true`: `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`.

Todo evento que un script puede escuchar se publica en el bus `forge`. Una clase que se publica en el bus de mods (una que implementa `IModBusEvent`, como `ModConfigEvent$Loading`) se dispara mientras el juego carga, antes de leer los packs, así que el log avisa con `<name> is posted on the mod bus, never on the forge bus, so this entry never runs`. Cada entrada que se conserva registra la línea `mod_event hears <name> on the forge bus`, así que el log muestra a qué escucha cada entrada.

Solo cuenta la clase exacta, salvo que `subclasses` sea `true`. Con él, un evento de cualquier clase que extienda `class` también dispara el script, y la línea del log termina en `, and every event that extends it`.

El script se ejecuta solo en el hilo del servidor. Se ejecuta en el mundo de la entidad o del mundo del evento, o en el Overworld cuando el evento no tiene ninguno. Si el propio script provoca otro evento de la misma clase, ese evento no vuelve a ejecutar el script.

El script recibe `rdpl`, `event` (el objeto del evento) y `player` (el jugador al que se refiere el evento, o `null`). `every` y las demás claves funcionan igual que en cualquier evento. Un resultado `"cancel"` cancela el evento cuando el evento se puede cancelar.

#### Hooks fuera del bus del cargador

Algunos mods mantienen su propio bus de eventos y nunca publican en Forge. Una entrada `mod_event` con un `hook` en lugar de una `class` registra un oyente en ese bus, a través de un método que el mod ofrece para ello, y ejecuta el script cada vez que el mod llama al oyente.

```json
{
  "event": "mod_event",
  "hook": { "class": "mymod.api.MyBus", "field": "INSTANCE", "method": "register" },
  "script": "rdpl.runCommand('say ' + args[0]);"
}
```

| Clave    | Obligatorio | Valor | Qué hace                                                                                                                                                             |
| -------- | ----------- | ----- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `class`  | sí          | texto | El nombre completo de la clase que contiene el método, o la clase que contiene `field`                                                                               |
| `field`  | no          | texto | Un campo estático de `class` cuyo valor es el objeto sobre el que se llama al método. Déjalo fuera cuando el método es estático                                      |
| `method` | sí          | texto | El método que recibe el oyente. Debe recibir exactamente un parámetro, y ese parámetro debe ser una interfaz. Nombra una de varias sobrecargas como `register(Type)` |

La entrada lleva `hook` o `class`, nunca ambos, y `hook` solo se lee para un `mod_event`. `every`, `filter` con `dimension` y `rank`, y las demás claves funcionan igual que en cualquier `mod_event`. El script recibe `args`, la lista de los argumentos que el mod pasó al oyente, y `rdpl`. También recibe `player` cuando uno de los argumentos es un jugador. Un resultado `"cancel"` se devuelve al mod solo cuando el método del oyente devuelve un booleano.

Cuando el mod llama al oyente en el hilo del servidor, el script se ejecuta de inmediato. Una llamada desde el hilo principal del cliente se descarta. Una llamada desde cualquier otro hilo mientras hay un servidor en marcha se pone en una cola de 256, que el siguiente tick del servidor empieza ejecutando, y el mod recibe el valor cero de inmediato. Cuando la cola está llena, las nuevas llamadas se descartan. Sin servidor en marcha, la llamada se descarta.

Una clase que aún no está cargada, o un campo que todavía no tiene valor antes de que arranque el servidor, no es un error: la entrada espera y se vuelve a intentar cuando el servidor ha arrancado. En una recarga después de que el servidor haya arrancado, el mismo caso se rechaza de inmediato. Una recarga no registra un segundo oyente para un hook que ya tiene uno.

| Caso                                            | Línea                                                                                                          |
| ----------------------------------------------- | -------------------------------------------------------------------------------------------------------------- |
| No está lista antes de que arranque el servidor | `<id>: mod_event hook <key> is not ready yet, trying again when the server has started`                        |
| Oyente registrado, solo la primera vez          | `<id>: mod_event hook registered one listener through <key>`                                                   |
| Entrada cargada, en cada carga                  | `<id>: mod_event hook <key> runs its script when the mod calls the listener`                                   |
| Falta la clase                                  | `<id>: hook class <class> was not found, ignoring it`                                                          |
| Falta el campo                                  | `<id>: hook field <field> was not found in <class>, ignoring it`                                               |
| El campo no se puede leer                       | `<id>: hook field <field> could not be read: <error>, ignoring it`                                             |
| El campo está vacío                             | `<id>: hook field <field> of <class> has no value, ignoring it`                                                |
| Falta el método                                 | `<id>: hook method <method> was not found in <class>, ignoring it`                                             |
| Varias sobrecargas                              | `<id>: hook method <method> has <n> overloads in <class>, name one as <method>(Type), ignoring it`             |
| No es estático y no hay campo                   | `<id>: hook method <method> is not static and the hook names no field, ignoring it`                            |
| Número de parámetros incorrecto                 | `<id>: hook method <method> must take exactly one parameter, it takes <n>, ignoring it`                        |
| El parámetro no es una interfaz                 | `<id>: hook refused: <class>.<method> takes <type>, which is not an interface, ignoring it`                    |
| La llamada del mod falló                        | `<id>: the mod_event hook call <key> failed: <error>`                                                          |
| `hook` en otro tipo de evento                   | `<id>: hook is only read for a mod_event, ignoring the entry`                                                  |
| `hook` y `class` a la vez                       | `<id>: a mod_event takes a class or a hook, not both, ignoring it`                                             |
| Falta `class` o `method`                        | `<id>: a hook needs a class and a method, ignoring it`                                                         |
| Cola llena                                      | `Script hooks: 256 calls are already waiting for the server thread, dropping the new ones`, una vez por ráfaga |

En estas líneas `<id>` es el espacio de nombres del pack y el archivo de la entrada, y `<key>` es la clase, el campo si lo hay, y el método escrito como `class.field#method`, como `mymod.api.MyBus.INSTANCE#register`.

#### Mensajes desde un cliente

Un script de cliente envía al servidor un mensaje con `rdpl.send(name, values)`, y una entrada de evento de script llamada `pack:<name>` con `"from": "client"` lo recibe. El servidor solo escucha lo que la entrada acepta.

```json
{
  "event": "pack:mypack:cast",
  "from": "client",
  "accepts": { "spell": ["fire", "ice"], "power": { "min": 1, "max": 5 }, "note": { "length": 40 } },
  "every": 10,
  "script": "rdpl.actionbar(player.getName() + ' cast ' + message.spell + ' at ' + message.power);"
}
```

En el cliente, `rdpl.send("mypack:cast", { spell: "fire", power: 3, note: "go" })` lo envía. El nombre es `<namespace>:<path>` en minúsculas, y el `event` de la entrada es `pack:` seguido de ese nombre.

| Clave     | Obligatorio     | Valor               | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                         |
| --------- | --------------- | ------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`    | no              | `server` o `client` | `server`    | `client` hace que la entrada reciba mensajes de los clientes, y solo esos: un evento `pack:` que emite un script del servidor nunca llega a ella. Solo se lee para un evento `pack:`. Cualquier otro valor se anota y la entrada se ignora                                                                                                                                                                       |
| `accepts` | `from` `client` | objeto              | ninguno     | Los valores que el mensaje puede contener, una regla por nombre. Una lista son los textos o números permitidos. `{ "min": 1, "max": 5 }` es un número en ese rango. `{ "length": 40 }` es un texto de como máximo esa cantidad de caracteres. Cada valor nombrado debe estar, y cualquier otro valor descarta el mensaje completo. Solo se lee para una entrada `from` `client`, y sin ella la entrada se ignora |
| `every`   | no              | ticks enteros       | `1`         | Para una entrada `from` `client`, el tiempo mínimo entre dos mensajes de ese nombre de un mismo jugador. Un mensaje antes de ese tiempo se descarta, sin anotarlo                                                                                                                                                                                                                                                |

El script de la entrada se ejecuta en el servidor para el jugador que envía. Recibe `rdpl`, `player`, `pos` (el bloque en el que está el jugador) y `message`, un objeto con los valores comprobados. Nunca se mezclan con los otros nombres, así que un cliente no puede sobrescribir `rdpl` ni `player`. `runs`, `when`, `cancel` y `deny` de la entrada funcionan igual que en cualquier entrada.

Un mensaje contiene un objeto plano de textos, números y `true` o `false`, de como máximo 2048 bytes de JSON, bajo un nombre de como máximo 96 caracteres. `rdpl.send` rechaza un nombre incorrecto, un valor anidado o demasiado texto como error de script y no envía nada. El servidor descarta un mensaje sin entrada coincidente, uno que no pasa las reglas de `accepts`, o uno malformado o demasiado grande. Un descarte se anota una vez por nombre y motivo hasta la próxima recarga:

`Client message '<name>' from <player> dropped: <reason>`

donde el motivo es `no entry`, `not accepted` o `malformed`. Una entrada con un `from` desconocido, un `from` `client` sin `accepts` o un nombre que no es `pack:`, o un `accepts` en una entrada que no es `from` `client`, se anota y se ignora. Una regla incorrecta en `accepts` también ignora la entrada.

### Archivos de teclas

`data/<namespace>/keybinds/*.json` (RDPL cliente)

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Cada archivo declara una tecla. El cliente la añade a la pantalla de controles bajo su `category`.

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

Cuando el jugador pulsa la tecla, el cliente envía al servidor solo el id de la tecla. El servidor entonces inicia `runs` para ese jugador, si hay uno, y ejecuta cualquier entrada `key_press` de la tecla. Ambas cosas esperan a `cooldown`, contado en ticks y comprobado en el cliente y en el servidor. El cliente solo puede decir qué tecla declarada se pulsó, así que una tecla no necesita script de cliente ni lista de valores admitidos.

El id de la tecla es su espacio de nombres y el nombre del archivo sin `.json`, como `mypack:board`. Una entrada `key_press` la nombra con la clave de filtro `keybind`.

`command` da a los clientes vanilla la misma acción mediante un comando del pack: ejecutarlo hace lo que haría una pulsación, con el mismo cooldown, la misma función y la misma entrada `key_press`. El comando aparece tras `/reload` o tras reiniciar, no solo con `/rdplserver reload`.

Una tecla es una función del cliente de RDPL, como una textura, así que un cliente vanilla no recibe la tecla. Un archivo de tecla añadido o quitado mientras el juego está abierto necesita un reinicio.

| Clave      | Obligatorio | Valor                   | Por defecto | Qué hace                                                                                                                                                                                                                              |
| ---------- | ----------- | ----------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | sí          | nombre de tecla vanilla | ninguno     | Un nombre de tecla vanilla, como `key.keyboard.g` o `key.mouse.left`; los botones del ratón también sirven. Un nombre desconocido se registra y la tecla no se añade                                                                  |
| `name`     | sí          | texto                   | ninguno     | La etiqueta en la pantalla de controles. Una clave de idioma como `key.mypack.board` se traduce allí, y el texto plano se muestra tal cual. Un nombre con dos puntos, o uno que ya usa otra tecla, se registra y el archivo se ignora |
| `category` | no          | texto                   | `RDPL`      | El grupo en el que aparece la tecla en la pantalla de controles                                                                                                                                                                       |
| `runs`     | no          | texto                   | ninguno     | Se inicia para el jugador al pulsar, en las formas que toma `runs` en un evento de script: `mypack:name` ejecuta una función, `card:<id>`, `dialog:<id>` o `command:<line>`                                                           |
| `cooldown` | no          | ticks enteros           | `0`         | El tiempo mínimo entre dos pulsaciones de esta tecla. Un valor menor que `0` cuenta como `0`                                                                                                                                          |
| `command`  | no          | nombre en minúsculas    | ninguno     | Un comando del pack con este nombre, formado por letras minúsculas, dígitos y guiones bajos. Necesita un `runs` que sea una función. Si no, el comando se registra y se descarta, y la tecla sigue funcionando                        |
| `when`     | no          | objeto                  | ninguno     | Las condiciones que admite cualquier otro archivo, como el `when` de un diálogo, comprobadas en el cliente antes de enviar la pulsación. También admite `script` o `scriptFile` con un resultado verdadero                            |
| `requires` | no          | lista de textos         | ninguno     | Ids de mod, espacios de nombres del pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                 |

Un archivo sin `key` o sin `name` se registra y se ignora.

Un `when`, o un `script` que devuelve un resultado falso, se comprueba en el cliente antes de enviar la pulsación, y una condición no cumplida no envía nada. Un `when` con una clave solo de servidor hace que se ignore todo el archivo. Al recargar con una tecla o categoría por defecto cambiada se conserva el cambio de tecla propio del jugador. Un keybind renombrado o eliminado sigue en la lista pero no hace nada hasta un reinicio. Un `name` duplicado se rechaza con un error.

### Archivos de nombres de mod

`<namespace>/mod_names/*.json` (RDPL cliente)

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Cada archivo renombra un mod cargado: su entrada en la lista de mods de Forge, y la línea con el nombre del mod que JEI y HWYLA muestran en el texto emergente de los ítems, que toma el mismo nombre.

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| Clave         | Obligatorio    | Valor            | Por defecto | Qué hace                                                                                                              |
| ------------- | -------------- | ---------------- | ----------- | --------------------------------------------------------------------------------------------------------------------- |
| `mod`         | sí             | id de mod        | ninguno     | El mod que se renombra. Un archivo sin `mod` se registra y se ignora                                                  |
| `name`        | una de las dos | texto            | ninguno     | El nuevo nombre del mod                                                                                               |
| `description` | una de las dos | texto            | ninguno     | La nueva descripción del mod en la lista de mods                                                                      |
| `requires`    | no             | lista de cadenas | ninguno     | Ids de mod, espacios de nombres del pack u opciones `config:` que deben estar presentes, como en cualquier definición |

Un archivo necesita al menos `name` o `description`. Un mod que no está cargado se ignora con una línea en el log, y cuando dos archivos nombran el mismo mod, el último reemplaza al anterior. Los archivos de nombres de mod son una función del cliente de RDPL, así que están desactivados cuando la opción `vanillaClients` de la configuración del servidor está activada.

### Archivos de HUD

`data/<namespace>/hud/*.json` (RDPL cliente)

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Cada archivo dibuja una fila de partes en el HUD del juego. El cliente la dibuja con valores sincronizados que le envía el servidor, así que un script del servidor que asigna un valor sincronizado mueve la barra. Para ello no se ejecuta ningún script en el cliente, salvo que una parte sea de tipo `script`, véase [Scripts de HUD](#scripts-de-hud).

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

Las partes se colocan en una fila, de izquierda a derecha, con un pequeño espacio entre ellas. Una `line` no ocupa sitio en la fila. Las claves `x` e `y` de cada parte la mueven desde su lugar. El `offset` del archivo mueve la fila entera desde su ancla. Una parte que no se puede usar se registra y se omite, y un archivo sin ninguna parte utilizable se registra y se ignora.

En `value` y `max`, un `{name}` que ocupa todo el valor lee el número sincronizado de ese nombre. En `text`, `{name}` se sustituye por el valor sincronizado, y `{name|fallback}` muestra el respaldo mientras no haya nada asignado.

Estos valores vienen integrados, y una parte los lee por nombre en `value`, `max` y `text`, igual que a un valor sincronizado. Las condiciones `show` del archivo no los ven:

| Nombre          | Valor                                                                                                                                        |
| --------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `weight`        | El peso transportado, según la regla de pesos de objetos, tal como lo cuenta la barra de peso                                                |
| `weight_max`    | El límite de peso del jugador, con los bonos incluidos                                                                                       |
| `season`        | El nombre de la estación actual, como texto                                                                                                  |
| `day`           | El número de días del mundo                                                                                                                  |
| `hunger`        | El nivel de comida del jugador, de 0 a 20                                                                                                    |
| `screen_width`  | El ancho de la pantalla, en píxeles con la escala de la GUI                                                                                  |
| `screen_height` | El alto de la pantalla, en píxeles con la escala de la GUI                                                                                   |
| `mouse_x`       | La posición horizontal del ratón, en píxeles con la escala de la GUI. Sin pantalla abierta, el ratón lee el centro de la pantalla            |
| `mouse_y`       | La posición vertical del ratón, en píxeles con la escala de la GUI y contada desde arriba. Sin pantalla abierta lee el centro de la pantalla |

Un valor sincronizado con el mismo nombre nunca se muestra: gana el integrado.

Claves del archivo:

| Clave      | Obligatorio | Valor                                                                                               | Por defecto | Qué hace                                                                                                      |
| ---------- | ----------- | --------------------------------------------------------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------- |
| `requires` | no          | lista de textos                                                                                     | ninguno     | Ids de mod, espacios de nombres del pack u opciones `config:` que deben estar presentes                       |
| `anchor`   | no          | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` o `bottom_right` | `top_left`  | Dónde se sitúa la fila en la pantalla. Cualquier otro valor se registra y el archivo se ignora                |
| `offset`   | no          | `[x, y]`, dos números enteros                                                                       | `[0, 0]`    | Mueve la fila desde su ancla, en píxeles. Cualquier otro número de valores se registra y el archivo se ignora |
| `show`     | no          | objeto                                                                                              | siempre     | Cuándo se muestra la fila, con las claves de `show` de abajo                                                  |
| `parts`    | sí          | lista de objetos                                                                                    | ninguno     | Las partes, dibujadas de izquierda a derecha. Mira las claves de parte abajo                                  |

Claves de `show`. Sin `show` la fila se muestra siempre, y cada clave se comprueba al dibujar la fila:

| Clave      | Obligatorio | Valor                                          | Por defecto | Qué hace                                                                                                                                                                       |
| ---------- | ----------- | ---------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `synced`   | no          | nombre de valor sincronizado                   | ninguno     | El valor sincronizado que prueban las claves de abajo. Sin `synced` no prueban nada                                                                                            |
| `is`       | no          | texto, número o verdadero/falso                | ninguno     | Con `synced`: el valor debe ser igual a este                                                                                                                                   |
| `isNot`    | no          | texto, número o verdadero/falso                | ninguno     | Con `synced`: el valor no debe ser igual a este                                                                                                                                |
| `atLeast`  | no          | número                                         | ninguno     | Con `synced`: el valor debe ser un número igual o superior a este                                                                                                              |
| `atMost`   | no          | número                                         | ninguno     | Con `synced`: el valor debe ser un número igual o inferior a este                                                                                                              |
| `above`    | no          | número                                         | ninguno     | Con `synced`: el valor debe ser un número estrictamente superior a este                                                                                                        |
| `below`    | no          | número                                         | ninguno     | Con `synced`: el valor debe ser un número estrictamente inferior a este                                                                                                        |
| `set`      | no          | booleano                                       | `true`      | Con `synced`: `true` exige que el valor esté asignado, también por un valor por defecto. `false` muestra la fila solo mientras el valor no está asignado                       |
| `data`     | no          | una comprobación o una lista de ellas          | ninguno     | Comprobaciones como en la sección de datos sincronizados; todas deben cumplirse                                                                                                |
| `stage`    | no          | nombre de fase, o una lista                    | ninguno     | Se muestra solo mientras el cliente tiene todas las fases indicadas                                                                                                            |
| `notStage` | no          | nombre de fase, o una lista                    | ninguno     | Se oculta mientras el cliente tiene cualquiera de las fases indicadas                                                                                                          |
| `holds`    | no          | id de ítem, etiqueta `#` o `*`                 | ninguno     | Se muestra solo mientras la mano principal o la secundaria sostiene un ítem que coincide                                                                                       |
| `screen`   | no          | `none`, `any` o un nombre de clase de pantalla | `any`       | `none` muestra solo sin pantalla abierta, `any` solo mientras hay una abierta. Un nombre de clase, como `InventoryScreen`, coincide con esa pantalla sin distinguir mayúsculas |
| `when`     | no          | objeto                                         | ninguno     | Condiciones como en [Eventos de cliente](#eventos-de-cliente). Una clave solo de servidor registra un error y se ignora, y las demás claves siguen contando                    |

Claves de parte. Cada parte admite `type` (obligatoria), `x`, `y` (números enteros, por defecto `0`) y `alpha` (de 0 a 1, por defecto `1`):

| Clave       | Usada por                                | Valor                                                                     | Por defecto                                                          | Qué hace                                                                                                                           |
| ----------- | ---------------------------------------- | ------------------------------------------------------------------------- | -------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | todas las partes                         | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line` o `script` | ninguno                                                              | Qué parte dibujar. Cualquier otro valor se registra y la parte se omite. Una parte `script` también admite `script` o `scriptFile` |
| `text`      | `text`                                   | texto con `{name}` o `{name\|fallback}`                                   | vacío                                                                | El texto dibujado. Su ancho se mide a partir del texto                                                                             |
| `texture`   | `icon` obligatoria, `rectangle` opcional | ruta de textura, `namespace:path`                                         | ninguno                                                              | La imagen dibujada. Un icono sin textura se registra y se omite. Un rectángulo con una dibuja la imagen en lugar de su color       |
| `item`      | `item` obligatoria                       | id de ítem                                                                | ninguno                                                              | El ítem dibujado. Una parte sin ítem se registra y se omite                                                                        |
| `value`     | `bar`                                    | número, o `{name}` para un número sincronizado                            | `0`                                                                  | Cuánto se llena la barra, frente a `max`                                                                                           |
| `max`       | `bar`                                    | número, o `{name}` para un número sincronizado                            | `100`                                                                | El valor que llena la barra                                                                                                        |
| `color`     | `bar`, `rectangle`, `line`               | color hexadecimal                                                         | `#FFFFFF`                                                            | El relleno de una barra, o el color de un rectángulo o de una línea                                                                |
| `back`      | `bar`                                    | color hexadecimal                                                         | `#000000`                                                            | El fondo detrás de una barra                                                                                                       |
| `from`      | `gradient`                               | color hexadecimal                                                         | `#FFFFFF`                                                            | El color inicial de un degradado                                                                                                   |
| `to`        | `gradient`; `line` obligatoria           | color hexadecimal para un degradado; `[x, y]` para una línea              | `#000000` para un degradado                                          | En una línea, el punto final, relativo al lugar de la parte                                                                        |
| `direction` | `gradient`                               | `vertical` u `horizontal`                                                 | `vertical`                                                           | La dirección del degradado. Cualquier otro valor se lee como `vertical`                                                            |
| `width`     | todas menos `text`                       | número entero de píxeles                                                  | barra `80`; `icon`, `item`, `rectangle`, `gradient` `16`; `line` `1` | El ancho de la parte                                                                                                               |
| `height`    | todas menos `text` y `line`              | número entero de píxeles                                                  | barra `8`; las demás `16`                                            | El alto de la parte                                                                                                                |

Un color hexadecimal admite la misma forma que en cualquier otro lugar de una definición, con o sin `#` inicial.

### Eventos de cliente

`data/<namespace>/scripts/client/*.json` (RDPL cliente)

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Un evento de cliente se ejecuta en el cliente. Cada entrada nombra un tipo de evento y al menos una acción: mostrar u ocultar elementos del HUD, reproducir un sonido, añadir una línea de depuración, fijar el color de resaltado de un bloque o ejecutar un script. Una entrada sin ninguna se registra y se ignora. Un evento de cliente no envía nada al servidor y no tiene `runs` ni `cooldown`: para una pulsación usa una tecla, y para un mensaje el `rdpl.send` de un script de cliente.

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

| Tipo              | Se dispara                                                                                                                                                  |
| ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `client_start`    | Una vez, en el primer tick del cliente tras arrancar el juego. No tiene jugador, así que una entrada con `when` nunca se ejecuta                            |
| `client_login`    | Cada vez que el cliente se une a un mundo                                                                                                                   |
| `client_logout`   | Cuando el cliente sale de un mundo. No tiene jugador, así que una entrada con `when` nunca se ejecuta                                                       |
| `client_tick`     | Cada `every` ticks del cliente, para el jugador. `every` vale `20` por defecto y debe ser al menos `1`                                                      |
| `debug_text`      | Cada vez que se construye la pantalla F3, mientras se muestra la información de depuración. Su `line` se añade a la izquierda, o a la derecha con `side`    |
| `block_highlight` | Cada vez que está a punto de dibujarse el contorno de un bloque. La entrada dibuja una caja de su `color`, con su `alpha`, en lugar del contorno de vanilla |
| `tooltip`         | Cada vez que se construye la descripción de un ítem, después de las filas de descripción propias del pack. Solo se ejecuta su script                        |
| `screen_open`     | Antes de abrir una pantalla, nunca al cerrarla. `"cancel"` impide que la pantalla se abra                                                                   |
| `key_press`       | Cuando se pulsa la tecla de un archivo de teclas, tal como la oye el servidor. La entrada nombra la tecla en `key`                                          |
| `client_event`    | Cuando se publica en el cliente un evento de Forge de la clase en `class`, mientras hay un jugador                                                          |

`hud_draw` no es un tipo aparte: es una parte de script de un archivo de HUD, véase [Scripts de HUD](#scripts-de-hud). `screen_close` se rechaza al cargar con `not available on this version yet`.

Un evento de cliente admite un `filter` con `dimension`. El evento `tooltip` añade `item` y `food`, y `block_highlight` añade `block`, `item` y `food`. `every` cuenta solo en `client_tick`; en cualquier otro tipo se registra y se ignora.

Claves de evento de cliente:

| Clave        | Obligatorio                | Valor                                         | Por defecto | Qué hace                                                                                                                                              |
| ------------ | -------------------------- | --------------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | no                         | lista de textos                               | ninguno     | Ids de mod, espacios de nombres del pack u opciones `config:` que deben estar presentes                                                               |
| `event`      | sí                         | uno de los tipos de arriba                    | ninguno     | El tipo de evento. Un tipo desconocido o que falta se registra y la entrada se ignora                                                                 |
| `every`      | no                         | ticks enteros, al menos 1                     | `20`        | Ticks del cliente entre ejecuciones, solo para `client_tick`                                                                                          |
| `filter`     | no                         | objeto                                        | todos       | Las claves de filtro de arriba                                                                                                                        |
| `when`       | no                         | objeto                                        | ninguno     | Condiciones que el cliente puede comprobar. Una clave que no puede leer rechaza la entrada, y el log la nombra (mira abajo)                           |
| `show`       | no                         | lista de ids de archivo de HUD                | ninguno     | Vuelve a mostrar estos elementos del HUD, como `mypack:mana`                                                                                          |
| `hide`       | no                         | lista de ids de archivo de HUD                | ninguno     | Oculta estos elementos hasta que se ejecute un `show` para el mismo id                                                                                |
| `sound`      | no                         | id de evento de sonido                        | ninguno     | Reproduce este sonido en la categoría de interfaz, sin posición. Un id no registrado se registra una vez y no suena nada                              |
| `volume`     | no                         | número                                        | `1.0`       | El volumen del sonido                                                                                                                                 |
| `pitch`      | no                         | número                                        | `1.0`       | El tono del sonido                                                                                                                                    |
| `line`       | `debug_text` obligatoria   | texto con `{name}`                            | ninguno     | La línea F3 añadida. Solo se admite en `debug_text`, y allí es obligatoria                                                                            |
| `side`       | no                         | `left` o `right`                              | `left`      | La columna F3 en la que va la línea. Solo para `debug_text`                                                                                           |
| `color`      | no                         | color hexadecimal                             | `#000000`   | El color de la caja. Solo para `block_highlight`                                                                                                      |
| `alpha`      | no                         | número de 0 a 1                               | `0.4`       | El nivel de transparencia de la caja. Solo para `block_highlight`                                                                                     |
| `script`     | no                         | texto                                         | ninguno     | JavaScript en línea que se ejecuta, véase [Scripts de cliente](#scripts-de-cliente). No con `scriptFile`                                              |
| `scriptFile` | no                         | ruta                                          | ninguno     | Una ruta bajo `scripts/` del mismo namespace, que termina en `.js`                                                                                    |
| `key`        | `key_press` obligatoria    | id de tecla                                   | ninguno     | La tecla que escucha la entrada, como `mypack:board`. Solo para `key_press`                                                                           |
| `class`      | `client_event` obligatoria | texto                                         | ninguno     | El nombre completo de la clase de evento que escuchar, como en un `mod_event`. Solo para `client_event`                                               |
| `priority`   | no                         | `highest`, `high`, `normal`, `low` o `lowest` | `low`       | La prioridad con la que se escucha el evento. Solo para `client_event`                                                                                |
| `bus`        | no                         | `forge`                                       | `forge`     | El bus de eventos en el que se publica la clase. Solo se acepta `forge`; cualquier otro bus se anota y la entrada se ignora. Solo para `client_event` |
| `subclasses` | no                         | booleano                                      | `false`     | `true` ejecuta también la entrada para cada clase de evento que extienda `class`. Solo para `client_event`                                            |

El cliente puede probar biomes, dimension, las claves de reloj, season, environments, advancement, gameMode, worn, holds, data, las etiquetas de fase, team, notTeam, anyTeam y dietAtLeast. No puede probar structures, caveRegions, gate, portway, network, via, ni objective con scoreAtLeast, luckAtLeast o luckAtMost, y una entrada que use alguna se omite con un error. Esa entrada se registra como `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`. Usa el resto de las claves de `when` como en el servidor. Un `when` con `script` también se rechaza: `a client event cannot use a when script, ignoring the entry`.

#### Scripts de cliente

Una entrada de cliente con `script` o `scriptFile` lo ejecuta en el hilo del cliente cada vez que se dispara el evento, después de que pasen el `filter` y el `when` de la entrada. El script recibe el [objeto rdpl de cliente](#el-objeto-rdpl-de-cliente), `player` (también `null` donde se indique) y los valores de su tipo:

| Tipo                                                           | El script además recibe                                                                                                                                                       | Un resultado `"cancel"`                                                            |
| -------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------- |
| `client_start`, `client_login`, `client_logout`, `client_tick` | Nada más. `client_start` y `client_logout` no tienen jugador, así que `player` es `null`                                                                                      | Omite el `show`, `hide` y `sound` propios de la entrada                            |
| `tooltip`                                                      | `item` (la pila), `lines` (las filas de la descripción como una lista que el script edita en su sitio), `advanced` (verdadero con F3+H activado). `filter.item` elige el ítem | Nada                                                                               |
| `screen_open`                                                  | `screen` (el nombre simple de la clase de la nueva pantalla, como `InventoryScreen`) y `title` (el texto del título de la pantalla, que puede estar vacío)                    | La pantalla no se abre, y las entradas siguientes no se ejecutan                   |
| `key_press`                                                    | `key` (el id de la tecla)                                                                                                                                                     | Omite el `show`, `hide` y `sound` propios de la entrada                            |
| `debug_text`                                                   | `left` y `right`, las listas de líneas que el pack añade a las columnas de F3. Solo tienen las líneas propias del pack, primero las filas de `line`, también con BetterF3     | Nada                                                                               |
| `block_highlight`                                              | `pos` y `state` del bloque mirado                                                                                                                                             | Oculta la caja. Sin ello, la caja que la entrada dibujaría de todos modos se queda |
| `client_event`                                                 | `event`, el objeto del evento. La entrada se omite mientras no haya jugador                                                                                                   | Cancela el evento cuando puede cancelarse                                          |

Un script con `show`, `hide` o `sound` de una entrada se ejecuta primero, y esas acciones siguen salvo que devuelva `"cancel"`.

#### Scripts de HUD

Una parte de tipo `script` de un archivo de HUD dibuja con código. El `show` de la fila sigue decidiendo si se dibuja, y una parte `script` no ocupa sitio en la fila.

```json
{
  "anchor": "top_left",
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "script", "script": "draw.bar(4, 4, width, 6, rdpl.synced('mana'), rdpl.synced('mana_max'), '#3366FF', '#000000'); draw.text('Mana', 4, 14, '#FFFFFF');" }
  ]
}
```

Una parte `script` admite `script` o `scriptFile`. Una entrada `hud_draw` en `scripts/client` se rechaza al cargar. El script recibe `width` y `height` (el tamaño de la pantalla) y `draw`, que solo funciona durante esa ejecución y es un error de script después:

| Llamada                                                  | Qué dibuja                                                         |
| -------------------------------------------------------- | ------------------------------------------------------------------ |
| `draw.text(text, x, y, color)`                           | El texto en ese lugar, en un color hexadecimal                     |
| `draw.bar(x, y, width, height, value, max, color, back)` | Una barra llena `value` de `max` en `color`, sobre un fondo `back` |
| `draw.icon(texture, x, y, width, height)`                | La imagen de una ruta de textura, `namespace:path`                 |
| `draw.item(item, x, y)`                                  | El ítem de ese id, de 16 píxeles                                   |
| `draw.rect(x, y, width, height, color, alpha)`           | Un rectángulo relleno, con `alpha` de 0 a 1                        |

Las llamadas van en orden, así que una posterior dibuja encima de una anterior. `x` e `y` son píxeles desde la esquina superior izquierda de la pantalla, no desde el `anchor` del archivo.

### Scripts de registro

`data/<namespace>/scripts/registries/*.json`

El nombre del archivo lo eliges tú. RDPL lee todos los archivos JSON de la carpeta, y las entradas de varios archivos se aplican todas. Un script de registro añade objetos a uno de los registros integrados del juego mientras carga, algo que un pack no puede hacer de otro modo. Como los bloques y los ítems, necesita que la categoría `content` tenga `load` activado y `vanillaClients` desactivado.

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

| Clave        | Obligatorio    | Valor              | Por defecto | Qué hace                                                                                                                                |
| ------------ | -------------- | ------------------ | ----------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| `registry`   | sí             | nombre de registro | ninguno     | El registro al que añadir, como `minecraft:item` o `minecraft:block`. Solo se puede añadir a los registros integrados propios del juego |
| `script`     | una de las dos | texto              | ninguno     | JavaScript en línea que se ejecuta                                                                                                      |
| `scriptFile` | una de las dos | ruta               | ninguno     | Una ruta bajo `scripts/` del mismo espacio de nombres, que termina en `.js`                                                             |

El script se ejecuta una vez, cuando ese registro se abre para registrar, después de que todos los mods hayan registrado los suyos. Recibe dos cosas:

- `registry` tiene un método, `register(name, object)`, que añade `object` con el nombre `name`.
- `java(className)` devuelve una clase de Java por su nombre completo, para que el script pueda construir el objeto. Lo recibe cada tipo de script, no solo los scripts de registro. Una clase que no existe falla con `The class <name> was not found`.

El script no recibe `rdpl`, porque todavía no existe ningún mundo.

`register` registra un mensaje y omite el objeto, y el script sigue ejecutándose, en estos casos:

- el objeto no es del tipo que guarda el registro: `is not a <type>, not registering it`
- el nombre no es un id válido: `could not be registered: not a valid name`
- el nombre no está en el espacio de nombres del pack: `is not in the pack namespace <namespace>, not registering it`
- el nombre ya está ocupado: `is already registered in <registry>, skipping it`
- el propio registro rechaza el objeto: `could not be registered`

Un éxito registra `Script <name> registered <id> in <registry>`.

RDPL registra la entrada y la ignora en estos casos:

- falta `registry`: `needs a registry`
- la entrada no tiene script: `needs script or scriptFile`
- los scripts no pueden añadir a ese registro: `the registry '<name>' is not a registry that scripts can add to, ignoring it`
- ningún mod proporciona el registro: `no mod provides the registry '<name>', ignoring it`

Un script que falla o supera el límite de tiempo se desactiva hasta la siguiente recarga.

Un objeto registrado así solo tiene lo que le dio el script. Un bloque o ítem sigue necesitando su propio modelo, textura y entradas de lang.

### Scripts en cualquier definición

Muchas definiciones aceptan un script junto a su clave de función, con las mismas cuatro claves de script siempre:

- `script`: el script como texto, escrito en línea.
- `scriptFile`: la ruta de un archivo `.js` bajo `scripts/`, como `"scriptFile": "scripts/greet.js"`. Usa `script` o `scriptFile`, no ambos.
- `args`: un objeto con valores que el script lee como `args`. Un mismo script puede servir para muchas entradas, cada una con sus propios valores.
- `include`: una lista de rutas `.js` que se ejecutan primero, en el mismo ámbito, para que sus funciones estén disponibles para el script. Una ruta que falta registra `Script <id> not found` una vez.

Las claves llegan en dos formas. En la forma de objeto, una clave que acepta un id de función también acepta un objeto con `runs` y las claves de script:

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

En la forma plana, el objeto ya tiene su clave de función, `runs` (para la expiración de una puerta, `function`), y las cuatro claves de script van junto a ella en ese mismo objeto:

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| Lugar                          | Claves                                     | Forma  |
| ------------------------------ | ------------------------------------------ | ------ |
| Diálogo                        | `opens`, `closes`                          | Objeto |
| Orden de trabajo               | `wins`                                     | Objeto |
| Plantilla de mundo             | `pregenRuns`, `resetRuns`                  | Objeto |
| Incursión                      | `starts`, `onWave`, `wins`, `loses`        | Objeto |
| Equipo                         | `leadRuns`                                 | Objeto |
| Resultado de juego de mesa     | `wins`, `loses`, `draws`                   | Objeto |
| Mazo, una entrada por carta    | `runs`                                     | Objeto |
| Exposición                     | `onClear`, y el `onEnter` de un nivel      | Objeto |
| Reacción de fluido             | `function`                                 | Objeto |
| Regla de zona                  | `enter`, `leave`                           | Objeto |
| Fuegos artificiales            | `detonate`                                 | Objeto |
| Archivo de rango de mob        | `runs`                                     | Plana  |
| Archivo de regla de daño       | `runs`                                     | Plana  |
| Archivo de cambio de aparición | `runs`                                     | Plana  |
| Archivo de programación        | `runs`                                     | Plana  |
| Nivel de variedad de comida    | `runs`                                     | Plana  |
| Entrada de fase de entidad     | `runs` y `leaveRuns`, un script para ambos | Plana  |
| Carta                          | `runs`                                     | Plana  |
| Respuesta de diálogo           | `runs`                                     | Plana  |
| Regla de drop de bloque        | `runs`                                     | Plana  |
| Entrada de drop de mob         | `runs`                                     | Plana  |
| Expiración de puerta           | `function`, dentro de `onExpire`           | Plana  |
| Comando del pack               | `runs`                                     | Plana  |

Cuando se dan una función y un script, la función se ejecuta primero y después el script. Una carta, una respuesta de diálogo y una expiración de puerta son la excepción: ahí el script se ejecuta primero, y cuando devuelve `"cancel"`, la función no se ejecuta.

Un `when` de una carta, puerta, zona, regla de craft, inicio o respuesta de diálogo, drop de bloque, drop de mob o botín de jugador también admite un miembro `script`, junto a sus claves JSON. El script devuelve true o false, y la condición se cumple solo cuando devuelve true. En un drop de mob, `when` juzga al mob, que el script ve como `entity`.

Un script que devuelve `"cancel"` cancela el evento donde su disparador puede cancelarse: una regla de daño (sin daño), una expiración de puerta (el jugador se queda el resto de esa estancia), una carta, una respuesta de diálogo (se rechaza, y el nodo se dibuja otra vez), un script de drop de bloque o de mob (se borran los drops) y una regla de craft (el craft se rechaza).

Un script que falla cuenta como ningún cambio, así que un script roto nunca rompe la definición que lo rodea. Cada fallo registra un error con la traza de pila del script, hasta el `errorLogLimit` configurado en la config del mod; después de eso, los errores del script no se registran hasta la siguiente recarga. Una recarga borra a la vez `memory`, las funciones programadas y los scripts compilados.

### Dónde van los archivos de script

Todos los archivos de scripts viven bajo la carpeta `scripts/` del pack. Las entradas de evento van en `scripts/events/`. Un archivo `.js` puede ir en cualquier parte bajo `scripts/`, y el valor de `scriptFile` es su ruta dentro de la carpeta del espacio de nombres: `"scriptFile": "scripts/trophy_altar.js"` lee `<namespace>/scripts/trophy_altar.js`.

También nombran un script con `script` o `scriptFile`, de la misma forma:

- un ítem (mira [Ítems](03-blocks-and-items-1.md#ítems))
- un archivo de cambio de recetas (mira [Intercambio de recetas](04-crafting-loot-and-trade.md#intercambio-de-recetas))
- un comando del pack (mira [Comandos del pack](11-reference.md#comandos-del-pack))

Un script de ítem se ejecuta en el servidor cuando un jugador hace clic derecho con el ítem. Recibe `rdpl`, `item` (la pila en esa mano) y `hand` (el texto `MAIN_HAND` u `OFF_HAND`). Un resultado `"cancel"` solo omite el `cooldown` del ítem. El clic derecho en sí no se cancela.

Un script de comando recibe `rdpl`, `sender` (mira [Comandos del pack](11-reference.md#comandos-del-pack) para sus métodos) y una variable por cada argumento.

Las entradas de script de cliente van en `scripts/client/`, y sus archivos `.js` viven bajo `scripts/` como los demás, nombrados por `scriptFile` de la misma forma. Los lee el cliente, no el servidor, y forman parte de [Eventos de cliente](#eventos-de-cliente). Un archivo de HUD también puede nombrar un script para una parte, mira [Scripts de HUD](#scripts-de-hud). F3+T recarga los scripts: vuelve a escanear los packs, borra los scripts compilados, los recuentos de fallos, el `memory()` del cliente y las funciones programadas, y vuelve a leer los archivos.

### El objeto rdpl

Un script llega al juego a través de `rdpl`. Sus miembros:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| Miembro                                              | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ---------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                             | El jugador, o nada cuando el evento no tiene uno                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `level`                                              | El mundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `runCommand(command)`                                | Ejecuta un comando como el jugador, o en el punto de aparición del mundo cuando no hay ninguno, con nivel de permiso 2. Devuelve `true` si tuvo éxito                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `give(item, count)`                                  | Da al jugador una cantidad de un ítem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `actionbar(text)`                                    | Muestra un texto en la barra de acción del jugador. No hace nada cuando no hay jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `cooldown(item, time)`                               | Pone el ítem en enfriamiento para el jugador durante ese tiempo, un número de ticks o texto como `"500ms"` o `"1.5s"` (mira `schedule`). No hace nada sin jugador. Un ítem desconocido, o un tiempo que no es un número ni ese texto, lanza un error de script, con o sin jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `card(id, "key=value", ...)`                         | Muestra una tarjeta al jugador, con sus argumentos. Devuelve false para un id de tarjeta desconocido o cuando no hay jugador, y true en otro caso. Un argumento que no sea `key=value` se ignora                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `schedule(time, function)`                           | Ejecuta la función tras ese tiempo, y nunca antes de 1 tick. El tiempo es un número de ticks, o texto con un número y `ms` o `s`, como `"500ms"` o `"0.3s"`, que puede ser decimal. El texto cuenta 20 ticks por segundo y redondea hacia arriba, así que `"3s"` son 60 ticks, `"500ms"` son 10, `"0.3s"` son 6 y `"1ms"` es 1. Cualquier otro texto, como `"junk"`, es un error de script, `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`, y no se programa nada. Como máximo 1000 funciones pueden esperar a la vez; las siguientes se descartan. Una recarga o la parada del servidor vacía la cola. Una función programada por un evento con jugador se descarta si ese jugador está desconectado cuando le toca                                                                                                         |
| `data()`, `data(player)`, `teamData(name)`           | Un almacén guardado con `get`, `set`, `has` y `remove`. Guarda texto, números, `true`/`false`, objetos, arrays, pilas de ítems y compuestos NBT, y se conserva en el guardado del mundo. `get` devuelve un objeto o un array como copia nueva, así que cámbialo y vuelve a usar `set` para conservar el cambio; una pila vuelve como pila de ítem. `set` lanza un error de script, nombra la clave y conserva el valor anterior cuando el valor contiene una función u otro objeto de Java, un objeto con la clave `rdpl_type`, un objeto que se contiene a sí mismo, más de 16 niveles de anidamiento o más de 64 KB al guardarlo. Un número se guarda como número, nunca como byte. `data()` es el del mundo, `data(player)` el del jugador y `teamData(name)` el de un equipo. `data()` y `teamData` devuelven `null` cuando el mundo no tiene almacenamiento. `data(player)` lanza un error de script cuando no hay jugador |
| `stack(item, count)`, `stack(saved)`                 | Hace una pila de ítem a partir de un id como `minecraft:diamond` y una cantidad, o de un compuesto de pila de ítem guardado, como un compuesto NBT guardado con `data()`. Un ítem desconocido, una cantidad menor de 1 o un compuesto guardado vacío lanza un error de script. No hay `stack(item, count, meta)` en esta versión, ya que los ítems no tienen metadatos: nombra el ítem en sí, como `minecraft:white_wool`. La pila tiene todos los métodos de una pila de ítem                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `clearData(scope)`                                   | Vacía un almacén guardado. El ámbito es `"world"`, `"player"` para el jugador para el que se ejecuta el script, o `"team:<name>"`. Cualquier otro ámbito lanza un error de script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `sync(name, value)`                                  | Fija un valor sincronizado para el jugador, o para el mundo cuando el evento no tiene jugador. El valor es un texto, un número o `true`/`false`. Devuelve `true` cuando queda fijado y `false` cuando las reglas lo rechazan, lo que indica el log. Cualquier otro valor lanza un error de script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `syncTo(player, name, value)`                        | Lo mismo para otro jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `syncAll(name, value)`                               | Lo mismo para el mundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `unsync(name)`                                       | Quita el valor del jugador, o el del mundo cuando el evento no tiene jugador. Devuelve `true` cuando se quitó un valor                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `synced(name)`                                       | Lee un valor sincronizado: el del propio jugador, luego el del mundo, luego el valor por defecto. Cuando el evento no tiene jugador, comprueba solo el del mundo y luego el valor por defecto. Devuelve `null` cuando no hay ninguno fijado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)` | Comprueba, añade o quita una fase: una fase de GameStages o una etiqueta del jugador, según lo que elija el `provider` de `stages` del pack (véase [Opciones del pack](02-how-packs-work.md#opciones-del-pack)). Sin jugador, `hasStage` devuelve false y las otras dos no hacen nada. Las etiquetas que establece un pack se conservan al morir                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `teamMembers()`                                      | Una lista de solo lectura de los jugadores conectados en el equipo del jugador. Vacía sin jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `score(objective)`, `setScore(objective, value)`     | Lee o fija la puntuación del jugador en un objetivo de marcador. Sin jugador, `score` devuelve 0 y `setScore` no hace nada. `setScore` lanza un error de script para un objetivo desconocido, con o sin jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `hasAdvancement(id)`                                 | `true` cuando el jugador tiene el logro                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `world.scan(player, match)`                          | Cuenta los ítems que coinciden en el inventario del jugador y en las cajas de shulker que hay en él. `match` es un id de ítem, una forma `#`, o una función que recibe cada pila                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `world.scanAt(x, y, z, match)`                       | Lo mismo, para un bloque contenedor en esa posición                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `world.capability(x, y, z, type)`                    | El manejador del bloque en esa posición para `"items"`, `"fluids"` o `"energy"`. Primero lo pide al bloque sin cara, y luego a cada una de las seis caras. `"items"` funciona también con cualquier bloque de inventario simple. Devuelve `null` cuando el chunk no está cargado, el bloque no tiene ese manejador, o `type` es cualquier otra cosa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `claimAt(pos)`                                       | El nombre del dueño del claim en esa posición, o una cadena vacía                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `world.placeStructure(template, x, y, z)`            | Coloca una plantilla de estructura en la posición. Devuelve false cuando no existe esa plantilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `world.summon(id, x, y, z, nbt)`                     | Genera una entidad en la posición, con NBT opcional. Un NBT incorrecto lanza un error de script (`Bad entity NBT`). Devuelve false cuando no se pudo crear la entidad. Con NBT vacío, un mob recibe además la misma configuración de aparición que el comando `/summon`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `run(kind, id, args)`                                | Inicia una carta, diálogo, puerta, comando, ronda o zona para el jugador. `args` es un objeto de pares `key` y `value` que recibe una carta; los demás tipos lo ignoran. Devuelve false, y registra el motivo, cuando el pack no conserva ese id o falta un jugador que hace falta. Cualquier otro tipo registra `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `loot(table)`                                        | Tira la tabla de botín con ese id, como `minecraft:chests/simple_dungeon`, en la posición del jugador (la aparición del mundo sin jugador), y devuelve las pilas como una lista                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `def(kind, id)`                                      | El JSON cargado de una definición de ese tipo, como `cards` o `dialogs`, solo de lectura. El objeto está congelado, así que cambia una copia. Devuelve `undefined`, y registra el motivo, para un tipo desconocido, un archivo ausente o no válido, o cuando no hay ningún script en ejecución                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `emit(name, values)`                                 | Dispara el evento de script `pack:<name>` para las entradas de `scripts/events` que lo nombran, con `values` como sus enlaces. Devuelve true cuando una de ellas cancela, y false en otro caso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |

#### El objeto rdpl de cliente

Un script de cliente recibe un `rdpl` más pequeño. Los miembros del servidor `data`, `runCommand`, `give`, `summon` y `sync`, y el resto de la tabla de arriba, no existen allí, y llamar a uno es un error de script que lo nombra.

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note_block.pling"); });
```

| Miembro                             | Qué hace                                                                                                                                                                     |
| ----------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`, `level`                   | El jugador y el mundo propios del cliente, solo para leer. `player` es `null` en `client_start` y `client_logout`                                                            |
| `synced(name)`                      | El valor sincronizado que el servidor envió a este cliente, o `null` si no hay ninguno asignado                                                                              |
| `memory()`                          | Un mapa guardado para todo el cliente, compartido por todos los scripts de cliente. Una recarga y salir de un mundo lo vacían                                                |
| `chat(text)`                        | Escribe una línea en el chat que solo ve este jugador                                                                                                                        |
| `stage(tag)`                        | `true` cuando el cliente tiene esa fase; si no, `false`                                                                                                                      |
| `season()`                          | El nombre de la estación que el servidor envió por última vez a este cliente                                                                                                 |
| `weight()`                          | El peso transportado que el servidor envió por última vez a este cliente                                                                                                     |
| `keyDown(key)`                      | Verdadero mientras esa tecla está pulsada, por el nombre que usa un archivo de teclas, como `key.keyboard.left.shift`. Un nombre desconocido da falso                        |
| `actionbar(text)`                   | Muestra un texto en la barra de acción                                                                                                                                       |
| `toast(title, text)`                | Muestra un aviso con ese título y texto                                                                                                                                      |
| `sound(id)`                         | Reproduce el evento de sonido a volumen completo y tono normal. Un id no registrado se anota y no suena nada                                                                 |
| `send(name, values)`                | Envía un mensaje al servidor, véase [Mensajes desde un cliente](#mensajes-desde-un-cliente)                                                                                  |
| `schedule(ticks, function)`         | Ejecuta la función tras esos ticks del cliente, y nunca antes de 1. Acepta los mismos tiempos que el `schedule` del servidor. Una recarga y salir de un mundo vacían la cola |
| `implement(interfaceName, methods)` | Lo mismo que en el servidor, para una clase de Java que espera un oyente. La llamada se ejecuta en el hilo del cliente, bajo el límite de 5 ms                               |

`java(className)` también está, igual que en el servidor. Las llamadas de dibujo no están en `rdpl`: un script de HUD las recibe como `draw`, véase [Scripts de HUD](#scripts-de-hud).

### Qué puede alcanzar un script

Un script de eventos, un script de ítems y una función programada reciben estos, además de `java`:

- el objeto `rdpl`
- los valores que entrega el evento (mira la tabla de tipos de evento)
- lo que devuelvan los métodos de esos objetos

Todo script recibe `java(className)`: un script de evento, un script de ítem, una función de script de comando, una función programada, un script de registro y un script `calls`. Devuelve la clase con ese nombre completo, como `net.minecraft.world.item.Item`, para que el script pueda llamar a sus métodos estáticos o construir un objeto con `new`. Puede cargar cualquier clase del classpath del juego, sin lista de permitidos, y no se rechaza ninguna clase, `java.lang.Runtime` y los objetos de reflexión incluidos. Si la clase aún no está cargada, la llamada la carga e inicializa. Un nombre que no es una clase falla con `The class <name> was not found`. Una clase que necesita una clase que este lado no tiene, como un servidor que usa una clase cuyos métodos nombran tipos solo de cliente, falla con `The class <name> cannot be used on this side`, nombrando la clase que falta, y el servidor sigue funcionando. `Packages` no existe en ningún script.

`rdpl.implement(interfaceName, methods)` devuelve un objeto de Java que implementa la interfaz con ese nombre completo, para que un script pueda entregar un oyente a una clase de Java que lo espera. `methods` es un objeto cuyas propiedades función son los métodos de la interfaz, como `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`. Una llamada al objeto ejecuta la función correspondiente en el hilo del servidor, con el mismo límite de tiempo y presupuesto de ticks que cualquier otra ejecución de script. Los argumentos llegan a la función como valores de script, y su resultado se convierte al tipo de retorno del método. Un método que el objeto no tiene ejecuta el método por defecto de la interfaz si lo tiene; si no, devuelve el valor cero de su tipo de retorno (0, false o null) y registra una línea. `equals`, `hashCode` y `toString` actúan sobre el propio objeto. Una llamada desde cualquier hilo que no sea el del servidor no ejecuta el script, devuelve el valor cero y registra una línea. Una función que lanza un error se registra como cualquier fallo de script, y la llamada devuelve el valor cero.

### Límites

- Una ejecución se detiene tras 50 ms, y el error del log nombra el script. El motor revisa el reloj cada 10000 instrucciones, así que una ejecución puede pasarse un poco del límite.
- Un `try`/`catch` no puede mantener viva una ejecución más allá de ese límite.
- Los errores se registran con la ruta del pack del script. Nunca tumban el juego.
- `every` y los filtros se comprueban antes de ejecutar un script, lo que mantiene bajo el coste.
- Los scripts se compilan una vez y se guardan en caché hasta `/rdplserver reload`.
- Un script de cliente se detiene tras 5 ms por ejecución. No hay ajuste para ello, y se aplica la misma comprobación del reloj cada 10000 instrucciones, así que puede pasarse un poco.
- Un script que falla o tarda demasiado tres veces seguidas se desactiva hasta la próxima recarga. Una ejecución limpia reinicia la cuenta, y los fallos cuentan contra el script, así que un script `tooltip` que falla en cada paso del ratón queda desactivado tras tres. En el servidor, `disableOnError` decide qué tipos hacen esto.
- Un script de cliente que se desactiva, o falla, solo se anota en `logs/rdpl.log` de la carpeta de ejecución del cliente. Nadie lo recibe en el chat.
- Un mensaje enviado con `rdpl.send` tiene como máximo 2048 bytes de JSON bajo un nombre de como máximo 96 caracteres, y el servidor acepta uno por jugador cada `every` ticks. Véase [Mensajes desde un cliente](#mensajes-desde-un-cliente).

Estos límites se fijan en la categoría `scripts` de la configuración:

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

| Ajuste                  | Tipo                               | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                        |
| ----------------------- | ---------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | lista de tipos de evento, o `none` | vacío       | Los tipos que apagan un script hasta la siguiente recarga cuando falla o tarda demasiado. Vacío mantiene el valor por defecto: todos los tipos salvo `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` y `player_login`. `none` no apaga ningún script. Una lista reemplaza el conjunto por defecto |
| `errorLogLimit`         | número entero, `0` para sin límite | `0`         | Cuántos errores nombra el log para un script. Al llegar al límite, una línea dice que el script ha registrado esa cantidad, y sus errores posteriores no se registran hasta la siguiente recarga                                                                                                                                |
| `timeLimitMs`           | milisegundos, al menos 1           | `50`        | Cuánto puede durar una ejecución de un script antes de detenerla                                                                                                                                                                                                                                                                |
| `tickBudgetMs`          | milisegundos, `0` para sin límite  | `0`         | Lo máximo que pueden usar todos los scripts juntos en un tick del servidor. Una ejecución que empezaría después de eso espera al siguiente tick, y las funciones programadas que toca ejecutar esperan en la cola                                                                                                               |
| `maxScheduledPerScript` | número entero, `0` para sin límite | `0`         | Cuántas funciones programadas puede tener en espera un script a la vez. Las que sobran se descartan                                                                                                                                                                                                                             |
| `respectClaims`         | `true` o `false`                   | `false`     | `true`: `placeStructure`, `summon`, la forma de posición de `capability` y de `scanAt` rechazan un punto dentro de una reclamación en la que el jugador del script no puede construir. Sin jugador, cualquier reclamación rechaza. `false` ignora las reclamaciones                                                             |
| `stopOnCancel`          | `true` o `false`                   | `true`      | `true`: un `mod_event` o una entrada de hook detiene su evento en la primera cancelación. `false`: el resto de sus entradas sigue ejecutándose. Cualquier otro evento siempre se detiene en la primera cancelación                                                                                                              |

## La capa de control

*control*

Todo lo que detiene o cambia la generación está agrupado, y cada grupo tiene una clave en la categoría `control` de la configuración con tres valores:

| Valor     | Qué significa                                                                  |
| --------- | ------------------------------------------------------------------------------ |
| `default` | Decide el pack. Los valores por defecto de este mod rellenan lo que deja fuera |
| `global`  | Se ignoran los ajustes del pack y se usan los valores por defecto de este mod  |
| `off`     | El grupo se desactiva por completo y ningún pack puede activarlo               |

Los grupos son `ores`, `generators`, `biomes`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands` y `server`.

Los ajustes se resuelven **bioma → plantilla de mundo → valores por defecto**. La configuración decide solo quién gana; los ajustes en sí van en el bloque `settings` de una plantilla de mundo. Las versiones anteriores también los leían de la configuración: un valor que quede ahí se ignora, así que pásalo a una plantilla de mundo:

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

Con el control de un grupo en `default`, estos prevalecen; en `global` se ignoran y se usan los valores por defecto; y en `off` todo el grupo no hace nada digan lo que digan los packs. Una clave que una plantilla nombra y que nada lee se avisa una vez en el registro, y lo mismo una clave en una sección `biomes` que no es un ajuste de aldea.

El archivo de configuración es `config/resourcedatapackloader-common.toml`. Cada clave de abajo marcada como **solo configuración** lleva el mismo nombre allí, bajo su categoría, y una lista se escribe como la lista TOML que usa el formato de configuración del juego.

## Qué hace cada grupo

*control*

Cada ajuste de abajo se lee a través de su grupo, así que la clave `control` del grupo decide si se lee el valor de un pack. Un ajuste que un pack puede establecer aparece en el bloque `settings` de una plantilla de mundo con el mismo nombre; uno marcado como **solo configuración** se lee únicamente de la configuración, y si un pack lo escribe se avisa y se ignora.

### Minerales

*qué hace cada grupo*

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

`control.ores` decide este grupo. Bloqueo de la generación de minerales por mod y por tipo de mineral.

| Ajuste                           | Tipo                | Por defecto     | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| -------------------------------- | ------------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | booleano            | `false`         | `true`: impide que todos los mods, y el propio Minecraft, generen minerales. Solo siguen generando los mods de oreWhitelist. Un mineral es una característica colocada construida sobre la característica de mineral o de mineral disperso del juego, aquellas para las que 1.12.2 lanzaba su evento de minerales, lo que abarca los minerales de Minecraft y de la mayoría de los mods, la tierra, la grava y las variedades de piedra. Las entradas de worldgen propias de un pack nunca se bloquean, ni por esto ni por oreTypes. `false`: no se bloquea ningún mineral |
| `logBlockedOres`                 | booleano            | `true`          | `true`: registra la primera vez que se rechaza cada mod y tipo de mineral. `false`: no se registra nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `oreWhitelist`                   | lista de ids de mod | `["minecraft"]` | Los mods a los que se sigue permitiendo generar minerales mientras `blockOres` sea `true`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `prospectItems`                  | lista               | vacío           | Ítems que prospectan entradas de worldgen en forma de veta cuando un jugador agachado rompe un bloque con uno, como item=entrada\|entrada[,radio en chunks] o item=*[,radio], p. ej. minecraft:compass=iron_vein\|coal_seam o mypack:rod=*,12. La lectura nombra el mineral y un punto cardinal                                                                                                                                                                                                                                                                            |
| `prospectItemsAreBlacklist`      | booleano            | `false`         | `true`: la lista de cada ítem son las entradas que no lee. `false`: la lista de cada ítem son las entradas que sí lee                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `prospectDrops`                  | booleano            | `false`         | `true`: un bloque roto en modo prospección sigue soltando drops y dando experiencia. `false`: la muestra se consume                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `prospectSlow`                   | entero, de 1 a 100  | `2`             | Cuántas veces más tarda en romper un bloque un jugador agachado con un ítem etiquetado. `1` es velocidad normal                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `prospectWear`                   | entero, de 2 a 1000 | `2`             | Cuántas veces el desgaste normal le cuesta a la herramienta una rotura de prospección. `2`, el doble, es lo mínimo permitido, y un ítem sin durabilidad no paga nada                                                                                                                                                                                                                                                                                                                                                                                                       |
| `oreTypes`                       | lista               | vacío           | Tipos de mineral a los que se aplica, los genere quien los genere y diga lo que diga la lista blanca. Tipos conocidos: COAL, IRON, COPPER, GOLD, REDSTONE, DIAMOND, LAPIS, EMERALD, QUARTZ, DIRT, GRAVEL, DIORITE, GRANITE, ANDESITE, TUFF, CLAY, SILVERFISH, CUSTOM para cualquier otro mineral                                                                                                                                                                                                                                                                           |
| `oreTypesAreBlacklist`           | booleano            | `true`          | `true`: los tipos de `oreTypes` son los bloqueados. `false`: solo generan esos tipos                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `blockOreDimensions`             | lista               | vacío           | Las dimensiones a las que se aplica el bloqueo de minerales, y vacío significa todas. Una dimensión fuera del ámbito no se toca en absoluto, de modo que los minerales de otro mod se generan allí mientras el Overworld sigue bloqueado                                                                                                                                                                                                                                                                                                                                   |
| `blockOreDimensionsAreBlacklist` | booleano            | `false`         | `true`: las dimensiones listadas son las que se dejan en paz. `false`: solo se afectan las dimensiones listadas                                                                                                                                                                                                                                                                                                                                                                                                                                                            |

### Biomas

*qué hace cada grupo*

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

`control.biomes` decide este grupo. Bloqueo de biomas por mod y por nombre, y qué los sustituye.

| Ajuste                             | Tipo                | Por defecto               | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                           |
| ---------------------------------- | ------------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `logBlockedBiomes`                 | booleano            | `true`                    | `true`: registra un recuento por mod de qué biomas se bloquearon. `false`: no se registra nada                                                                                                                                                                                                                                                                                                                     |
| `blockBiomes`                      | booleano            | `false`                   | `true`: impide que se genere cualquier bioma salvo los de los mods de biomeWhitelist. Los biomas bloqueados pasan a ser el bioma vacío, o lo que nombren los roles y el respaldo de la plantilla de mundo. Bloquear todos los biomas mientras la plantilla de mundo es vacía, sin roles y con un valor por defecto vacío, convierte las voidWorldDimensions en un mundo vacío. `false`: no se bloquea ningún bioma |
| `biomeWhitelist`                   | lista de ids de mod | `["minecraft"]`           | Los mods cuyos biomas siguen generándose mientras `blockBiomes` sea `true`. Un bioma de pack usa el espacio de nombres del pack                                                                                                                                                                                                                                                                                    |
| `biomeNames`                       | lista               | vacío                     | Biomas a los que se aplica, por id como minecraft:birch_forest o por el nombre que muestra el juego, como Bosque de abedules. Como lista negra se bloquean los tenga quien los tenga. Como lista blanca, un bioma listado sigue necesitando que su mod esté en biomeWhitelist mientras `blockBiomes` sea `true`                                                                                                    |
| `biomeNamesAreBlacklist`           | booleano            | `true`                    | `true`: los nombres de `biomeNames` se bloquean. `false`: solo se generan esos nombres                                                                                                                                                                                                                                                                                                                             |
| `blockBiomeDimensions`             | lista               | `["minecraft:overworld"]` | Las dimensiones a las que se aplica el bloqueo de biomas. Vacío significa todas                                                                                                                                                                                                                                                                                                                                    |
| `blockBiomeDimensionsAreBlacklist` | booleano            | `false`                   | `true`: el bloqueo se salta las dimensiones listadas. `false`: se aplica solo a ellas                                                                                                                                                                                                                                                                                                                              |

`biomeNames`, `biomeWhitelist` y `flatBedrockBiomes` admiten también patrones y entradas combinadas junto a los nombres simples. Esto bloquea los badlands y todo bioma cuyo nombre de registro acabe en `ocean`, y todo bioma con `ocean` en su nombre que sea el océano profundo o el océano frío:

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

| Entrada                  | Coincide con                                                                                                                                                       |
| ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `"name"`                 | Un nombre amigable o un nombre de registro completo, en cualquier mayúscula o minúscula                                                                            |
| `"#tag"`                 | Biomas en una etiqueta de bioma como `#minecraft:is_ocean`, o una palabra de tipo de bioma como `#ocean`. No en `biomeWhitelist`                                   |
| `{"regex": "<pattern>"}` | Biomas cuyo nombre de registro completo, como `minecraft:deep_ocean`, coincide con todo el patrón. En `biomeWhitelist` la entrada prueba el bioma, no su id de mod |
| `{"and": [<entries>]}`   | Biomas que coinciden con todas las entradas de dentro                                                                                                              |
| `{"or": [<entries>]}`    | Biomas que coinciden con al menos una entrada de dentro                                                                                                            |

Una entrada dentro de `and` u `or` es un nombre simple u otro objeto. Un patrón que no es una expresión regular válida se registra con el archivo, la lista y el patrón, y su entrada se ignora. Un patrón que no coincide con ningún bioma registrado también se registra. Consulta la página de referencia para la tabla completa.

#### Características y lagos por bioma

*qué hace cada grupo*

**Una entrada de bioma puede quitar características del mundo y añadir un lago.** El objeto `biomes` dentro de `settings` tiene una entrada por bioma, nombrado por su id o por un nombre amigable. `remove_features` enumera las características que dejan de generarse en los biomas que nombra la entrada. `lakes` añade en ellos un lago de un bloque elegido.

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

| Clave             | Tipo          | Por defecto | Qué hace                                                                                                                                                                                                                                         |
| ----------------- | ------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `remove_features` | lista de ids  | ninguno     | Características colocadas que dejan de generarse en los biomas que nombra la entrada, por id como `minecraft:trees_plains`. Un id que ninguna característica colocada del juego, de un mod o de un pack reconoce se registra una vez y se ignora |
| `lakes`           | objeto        | ninguno     | Añade un lago de `block` en los biomas que nombra la entrada, como característica colocada propia. Un lago de lava queda bajo tierra, y un lago de cualquier otro bloque en la superficie                                                        |
| `lakes.block`     | id de bloque  | ninguno     | El bloque con que se llena el lago, `minecraft:water`, `minecraft:lava` u otro bloque cualquiera. Obligatorio                                                                                                                                    |
| `lakes.chance`    | número entero | `4`         | Uno de cada tantos fragmentos recibe un lago. `1` es cada fragmento. Un valor que no sea un número entero de 1 o más se registra y se usa `4`                                                                                                    |

### Generadores

*qué hace cada grupo*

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

`control.generators` decide este grupo. Bloqueo de la generación del mundo de otros mods por mod y por lo que crea. Un generador es una característica colocada, propiedad del espacio de nombres de su id; las características del propio Minecraft, las de este mod y las entradas de worldgen de un pack nunca se bloquean.

| Ajuste                                 | Tipo                               | Por defecto               | Qué hace                                                                                                                                                                                                                                                                                                                           |
| -------------------------------------- | ---------------------------------- | ------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | booleano                           | `false`                   | `true`: impide que todos los mods generen mediante sus propias características colocadas, que es como los mods añaden islas de slime, cristales de cueva y cosas así. Solo siguen generando los mods de generatorWhitelist. `false`: no se bloquea ningún generador                                                                |
| `generatorWhitelist`                   | lista de ids de mod                | `["minecraft"]`           | Los mods a los que se sigue permitiendo generar mientras `blockWorldGenerators` sea `true`                                                                                                                                                                                                                                         |
| `blockedGenerators`                    | lista de ids de mod o partes de id | vacío                     | Generadores concretos bloqueados sin más, diga lo que diga la lista blanca, por id de mod o por parte del id de una característica colocada                                                                                                                                                                                        |
| `blockGeneratorDimensions`             | lista                              | `["minecraft:overworld"]` | Las dimensiones a las que se aplica el bloqueo de generadores. Vacío significa todas                                                                                                                                                                                                                                               |
| `blockGeneratorDimensionsAreBlacklist` | booleano                           | `false`                   | `true`: el bloqueo se salta las dimensiones listadas. `false`: se aplica solo a ellas                                                                                                                                                                                                                                              |
| `generatorTypes`                       | lista                              | vacío                     | Tipos a los que se aplica, sea quien sea el propietario del generador y diga lo que diga la lista blanca: `ores`, `structures`, `flora`, `lakes`, `terrain`, o `unknown` para los que no coincidieron con nada. El tipo sale de palabras del id de la característica, así que `crystal_ore` es ores y `slime_island` es structures |
| `generatorTypesAreBlacklist`           | booleano                           | `true`                    | `true`: los tipos de `generatorTypes` son los bloqueados. `false`: solo generan esos tipos                                                                                                                                                                                                                                         |
| `generatorTypeMap`                     | lista de `pattern=type`            | vacío                     | Tipos para los generadores que el id no describe, siendo el patrón un id de mod o parte del id de una característica, p. ej. mymod=ores. Las entradas asignadas se comprueban antes que las palabras integradas, así que también corrigen una que las palabras lean al revés                                                       |
| `logBlockedGenerators`                 | booleano                           | `true`                    | `true`: registra cada generador con el tipo que se le dio la primera vez que se bloquea. `/rdplserver generators` muestra los totales acumulados por mod y tipo. `false`: no se registra nada                                                                                                                                      |

### Sustituciones

*qué hace cada grupo*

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

`control.replacements` decide este grupo. Sustitución de bloques en chunks que ya existen.

| Ajuste                                   | Tipo                    | Por defecto | Qué hace                                                                                                                                                                                                                                                                |
| ---------------------------------------- | ----------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | lista                   | vacío       | Bloques que se cambian en los chunks al cargarse, escritos como bloque=bloque con un estado opcional a cada lado, como minecraft:andesite=minecraft:stone o minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]. Cada chunk se procesa una vez, los nuevos incluidos |
| `blockReplacementDimensions`             | lista                   | vacío       | Las dimensiones a las que se aplica. Vacío significa todas                                                                                                                                                                                                              |
| `blockReplacementDimensionsAreBlacklist` | booleano                | `false`     | `true`: la sustitución se salta las dimensiones listadas. `false`: se aplica solo a ellas                                                                                                                                                                               |
| `blockReplacementMinHeight`              | entero, de -2032 a 2031 | `-64`       | La y más baja que examina                                                                                                                                                                                                                                               |
| `blockReplacementMaxHeight`              | entero, de -2032 a 2031 | `319`       | La y más alta que examina                                                                                                                                                                                                                                               |
| `blockReplacementKey`                    | cadena                  | `0000`      | Cámbiala y todos los chunks vuelven a pasar por la sustitución                                                                                                                                                                                                          |
| `logBlockReplacements`                   | booleano                | `true`      | `true`: registra la primera vez que se hace cada sustitución, y un total cuando un mundo se pone al día. `false`: no se registra nada                                                                                                                                   |

### Aldeas y ciudades

*qué hace cada grupo*

`control.villages` decide este grupo. Las calles de ciudad y de aldea que traza un pack: su forma, su ornamento, puentes, túneles, vías, parcelas y plaza.

#### Caminos de aldea

*aldeas y ciudades*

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

**Mezclar bloques.** Algunos ajustes de bloque admiten una mezcla en lugar de un solo bloque: bloques separados por comas, cada uno seguido de un espacio y un peso, como en `"minecraft:stone_bricks 3, minecraft:cobblestone 1"`. Un bloque sin peso cuenta una vez. Cada bloque colocado sortea la mezcla a partir de la semilla del mundo y de su posición, de modo que el mismo mundo siempre construye el mismo patrón. Los ajustes que admiten una mezcla son `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock` y `villageSewerMossBlock`. Todos los demás ajustes de bloque usan el primer bloque de una mezcla en todo momento.

| Ajuste                     | Tipo                   | Por defecto            | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| -------------------------- | ---------------------- | ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`         | texto                  | vacío                  | La superficie de la calzada cuando terrainAdaptation traza calles de ciudad. Vacío mantiene el bloque que usaría el bioma: arenisca sobre arena, terracota sobre badlands, camino de tierra sobre tierra                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathExtraWidth`    | entero, 0 o más        | `0`                    | Bloques extra de ancho de calzada a cada lado además de los 3 habituales, cuando terrainAdaptation traza las calzadas. Ensancha las propias calles, de modo que los bloques entre ellas se retiran de las calzadas anchas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villageBlockSizes`        | lista de `size=weight` | vacío                  | Qué profundidad tienen las manzanas entre las calles paralelas de una ciudad, sorteada una vez por distrito a partir de la posición de su plaza. Vacío da a cada manzana el tamaño de la mayor parcela que incluye el pack                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villageCitySpacing`       | entero, de 0 a 256     | `16`                   | A qué distancia unos de otros se siembran los distritos de ciudad, en distritos dimensionados a partir de las parcelas (el doble de la mayor parcela, más una plaza y una calle a cada lado, redondeado hacia arriba a 16 bloques, al menos 96): un distrito de cada cuadrado de este tamaño lleva una ciudad, y con 1 cada distrito es una, una plaza con el pozo en su centro y calles que salen de ella y enlazan con las del distrito siguiente. 0 no siembra ninguna. Cuando el pack no lo establece, lo fija `structureSpacing` villages=chunks, de al menos 9 chunks. Un cuadrado funda su ciudad en su distrito más llano, con no más de 10 bloques de desnivel, en un bioma de aldea (`structureBiomes` villages= elige cuáles), y no donde pudiera empezar una mansión del bosque; `structureSeparation`, `structureMinDistanceFromSpawn` y `structureMost` villages= mantienen separadas las ciudades como mantenían las aldeas, y `structureAt` villages=x,z funda ciudades solo donde las fija. Una ciudad crece solo hacia distritos al alcance de su primer pozo cuyo terreno suba no más de 6 bloques y quede por encima de la línea de agua, y no se construye una ciudad de dos o menos parcelas y pozos |
| `villagePathAlleyBlock`    | bloque                 | vacío                  | La superficie de un callejón, una calzada demasiado estrecha para llevar líneas y aceras. Un callejón discurre entre las aceras de las calles con las que se cruza y no lleva ninguna propia, y no se pinta ningún paso de peatones donde se encuentra con una calle. Vacío traza los callejones con el bloque de calzada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathAlleyChance`   | entero, 0 o más        | `0`                    | La probabilidad en porcentaje de que una calle se trace como callejón en lugar de con su ancho completo. 0 no traza callejones                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathMinimumWidth`  | entero, 0 o más        | `0`                    | La calle más estrecha permitida. Una calle que se trazaría más estrecha que esto no se traza en absoluto, y el distrito se organiza alrededor del hueco. 0 nunca la rechaza                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathFlatRun`       | entero, 0 o más        | `6`                    | Las calles mantienen cada pendiente durante al menos esta cantidad de bloques antes de escalonarse, anclado a las coordenadas del mundo para que los tramos coincidan entre piezas. 0 o 1 deja que una calle se escalone cada bloque                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePlotsLeast`        | entero, 0 o más        | `0`                    | A cuántas parcelas crece una ciudad: se añaden distritos anillo a anillo alrededor de su centro hasta que contienen al menos esta cantidad, sin superar nunca villagePlotsMost. 0 traza solo el distrito central                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePlotsMost`         | entero, 0 o más        | `0`                    | El máximo de parcelas que puede tener una ciudad: el crecimiento se detiene antes del distrito que lo superaría y ningún distrito asienta más, y un distrito que lo alcanza omite los callejones a los que no da ninguna parcela. 0 no fija techo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePlotsBackRow`      | booleano               | `true`                 | `true`: una vez que la aldea ha crecido, una segunda pasada asienta una parcela justo detrás de cada parcela que da a una calle, girada para mirarla, con el mismo sorteo y la misma prueba de espacio, de modo que el interior de una manzana entre dos calles se construye en lugar de quedar vacío. `false`: el interior de una manzana entre dos calles queda vacío                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villageTieStreets`        | booleano               | `true`                 | `true`: un distrito que no puede hacer crecer sus calles hasta la aldea ya existente recibe una calle de enlace recta trazada hasta la calle más cercana con la que se alinea. `false`: ese distrito se desmonta                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villageLayout`            | texto                  | vacío                  | Un mapa de ciudad trazado en lugar de planificar el distrito, nombrado como mypack:downtown y leído de la carpeta citymaps de ese pack. Vacío planifica el distrito como de costumbre                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathCenterBlock`   | bloque                 | vacío                  | Una línea central por el medio de la calzada. Vacío no dibuja ninguna                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathCenterDash`    | entero, 0 o más        | `0`                    | Hace discontinua esa línea: N bloques de línea, luego uno de calzada. Anclado a las coordenadas del mundo, así que los trazos de una pieza de calzada continúan en la siguiente. `0` la mantiene continua                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathLineBlock`     | bloque                 | vacío                  | Líneas de borde entre la calzada y la acera. Vacío no dibuja ninguna                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathSidewalkBlock` | bloque                 | vacío                  | Aceras, trazadas a nivel con la calzada fuera de las líneas de borde. Vacío no traza ninguna                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathSidewalkWidth` | entero, 0 o más        | `2`                    | Qué ancho tiene cada acera, una vez establecido `villagePathSidewalkBlock`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathLampBlock`     | texto                  | `minecraft:oak_fence`  | El bloque con el que se construye una farola a lo largo de una calle, apilado villagePathLampHeight de alto sobre el bordillo. Una calle o callejón levanta una en cada extremo, una donde se le une otra calle y una cada 7 a 12 bloques entre medias, en su lado más bajo y en el otro solo donde allí no hay sitio, y una calle sin salida rodea su borde con ellas. Ninguna se levanta en un puente, en un túnel ni a menos de dos bloques de una puerta. Vacío no levanta farolas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathLampHeight`    | entero, 1 o más        | `3`                    | Cuántos bloques de alto se levanta el poste antes de su cabeza                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathLampTopBlock`  | bloque                 | `minecraft:black_wool` | La cabeza sobre el poste. Vacío la deja al descubierto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathLampSideBlock` | bloque                 | `minecraft:torch`      | La luz colgada a cada lado de la cabeza, mirando hacia fuera. Vacío no cuelga ninguna                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathLampStructure` | texto                  | vacío                  | Un archivo de estructura colocado como la farola entera en lugar de apilar los tres bloques de farola, nombrado `mypack:street_lamp` y leído de la carpeta `structures` de ese pack. Se centra en el punto de la farola con su capa más baja sobre el bordillo, y los bloques que traza quedan retenidos para que nada más los sobrescriba. Vacío apila los bloques                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villageWellStructure`     | lista                  | vacío                  | Archivos de estructura colocados como pieza central de cada plaza, una entrada con peso por línea escrita nombre=peso como mypack:plaza_spire=3, sorteada una vez por plaza. Se centra en un cuadrado de seis bloques despejado y pavimentado con villagePathBlock, con su capa más baja sobre ese suelo. Vacío, la parte vacía, o una estructura que no se puede cargar construye allí el pozo del propio juego. Una entrada que no está escrita nombre=peso se omite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathDeadEnds`      | lista                  | vacío                  | Cómo se cierra una calle que termina sin salida, una entrada por línea, sorteada por extremo: sidewalk pavimenta la fila final con el bloque de acera y barrier levanta villagePathBridgeBarrierBlock a lo largo de ella villagePathBridgeBarrierHeight de alto; cualquier otra entrada se ignora. Cierran solo un extremo que no ha hecho crecer una calle sin salida, un estilo cuyo bloque no está establecido queda fuera del sorteo, y el extremo de un callejón admite solo barrier. Vacío deja esos extremos abiertos                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathIntersects`    | lista                  | vacío                  | Diseños pintados en los cruces, nombrados por clave de registro de la carpeta `<namespace>/pathintersects/` de un pack. Una entrada pinta todos los cruces igual; varias se eligen por cruce según su peso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

**Diseños de cruce.** `villagePathIntersects` nombra archivos que incluye un pack, cada uno un pequeño dibujo de lo que hay que pintar donde se encuentran los caminos, trazado como filas de caracteres sueltos, un carácter por bloque.

`<namespace>/pathintersects/*.json`

La ruta del archivo es la clave de registro del diseño, que `villagePathIntersects` nombra a continuación.

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:yellow_wool" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| Clave    | Valor                             | Por defecto           | Qué hace                                                                                                                                                                                                                                                                       |
| -------- | --------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`   | cadena                            | el nombre del archivo | Una etiqueta para el diseño. No cambia cómo se pinta                                                                                                                                                                                                                           |
| `weight` | entero, 1 o más                   | `1`                   | Proporción de cruces que gana este diseño cuando hay varios listados                                                                                                                                                                                                           |
| `legend` | objeto de un carácter a un bloque | ninguno               | Los caracteres que pueden usar las filas además de los roles de abajo. Un carácter que ya es un rol se rechaza con una línea de registro                                                                                                                                       |
| `mouth`  | lista de cadenas                  | ninguno               | Filas pintadas en cada acceso, fuera del camino que se cruza. La primera fila es la más cercana al cruce y las demás avanzan hacia fuera. Los caracteres recorren el camino a lo ancho y se repiten donde una fila es más corta que la anchura del camino                      |
| `corner` | lista de cadenas                  | ninguno               | Filas pintadas dentro del propio cruce. La primera fila es la más cercana al borde del camino que se cruza, y dentro de una fila el primer carácter es el más cercano al borde del propio camino, avanzando hacia dentro. Una celda que el dibujo no alcanza se deja como está |

Cinco caracteres son roles y no bloques, así que siguen lo que ya lleve puesto el camino: `r` es la superficie del camino, `l` la línea de borde, `s` la acera, `.` deja el bloque exactamente como estaba, y `c` está reservado y pinta la superficie del camino. Un rol cuyo bloque el pack nunca definió recurre a la superficie del camino, y cualquier otro carácter se busca en `legend`, recurriendo también a la superficie del camino. Un diseño sin `mouth` ni `corner` se descarta con una línea de registro.

Qué diseño obtiene un cruce se calcula a partir de la semilla del mundo y de la posición del propio cruce, de modo que el mismo mundo siempre pinta los mismos cruces. Un diseño se pinta solo donde se encuentran tres o más calles, en un cruce o en la plaza de un pozo; dos calles que se encuentran se representan como un simple codo.

#### Puentes y embarcaderos de aldea

*aldeas y ciudades*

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

| Ajuste                           | Tipo            | Por defecto                                | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| -------------------------------- | --------------- | ------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villagePathSupportBlock`        | texto           | vacío                                      | La propia superficie donde el suelo es roca desnuda, y los pilares y patas bajo una calle sobre el agua. Vacío mantiene la grava de vanilla, arenisca en las ciudades del desierto                                                                                                                                                                                                                                                               |
| `villagePathBridgeBlock`         | texto           | vacío                                      | El bloque con el que una calle o embarcadero cruza el agua. Vacío lo entarima con tablones de la madera de la aldea: acacia en una aldea de sabana, abeto en una aldea de taiga, roble en el resto                                                                                                                                                                                                                                               |
| `villagePathBridgeSidewalkBlock` | bloque          | vacío                                      | Entarima la acera donde una calzada cruza el agua. Vacío lleva el bloque de acera normal al otro lado                                                                                                                                                                                                                                                                                                                                            |
| `villagePathBridgeBarrierBlock`  | bloque          | vacío                                      | Barreras apiladas a lo largo de ambos bordes de la cubierta de un puente. Ninguna se levanta donde la cubierta descansa sobre el suelo. Vacío no construye ninguna                                                                                                                                                                                                                                                                               |
| `villagePathBridgeBarrierHeight` | entero, 1 o más | `1`                                        | Cuántos bloques de alto se levantan esas barreras                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathBridgeDrop`          | entero, 0 o más | `0`                                        | Cuánto debe quedar la rasante de una calzada por encima del suelo para que el hueco bajo ella se salve con un puente en lugar de rellenarse con material macizo. `0` mantiene las calzadas sobre el suelo: salvan el agua y nada más. `3` es la regla que sigue un viaducto ferroviario. Esto mueve la rasante, no solo el ornamento                                                                                                             |
| `villagePathVergeBlock`          | texto           | vacío                                      | El bloque con el que se rellena el terreno junto a una calle y bajo una parcela allí donde la ciudad tiene que crear tierra: las hendiduras entre parcelas y el relleno hasta una calle a través de un hueco, que en cambio se entarima con villagePathBridgeBlock allí donde la calle es un puente. Vacío sigue el suelo sobre el que está: arena, terracota, grava o tierra con hierba encima donde sería tierra                               |
| `villagePathVergeWaterBlock`     | bloque          | `minecraft:oak_planks`                     | En qué se convierte ese relleno donde queda sobre el agua, para que un arcén llevado sobre un lago no sea una columna de tierra. También reviste un escalón de piedra que haya quedado sobre el agua                                                                                                                                                                                                                                             |
| `villagePathBridgeFrameBlock`    | bloque          | vacío                                      | Un marco aéreo sobre un puente largo: un poste a cada lado de la cubierta y una viga por arriba. Cada marco lleva un pilar hasta el suelo bajo la cubierta, y no se levanta ninguna farola en la fila donde está. Vacío no construye ninguno                                                                                                                                                                                                     |
| `villagePathBridgeFrameTopBlock` | bloque          | vacío                                      | La viga que cruza la parte superior de ese marco. Vacío usa `villagePathBridgeFrameBlock`                                                                                                                                                                                                                                                                                                                                                        |
| `villagePathBridgeFrameHeight`   | entero, 1 o más | `4`                                        | Cuántos bloques de altura libre deja el marco sobre la cubierta, quedando la viga un bloque por encima                                                                                                                                                                                                                                                                                                                                           |
| `villagePathBridgeFrameRun`      | entero, 1 o más | `24`                                       | A cuántas filas de distancia se levantan los marcos cuando un puente es lo bastante largo para varios. Se reparten simétricamente respecto al centro del tramo salvado                                                                                                                                                                                                                                                                           |
| `villagePathBridgeFrameLeast`    | entero, 1 o más | `24`                                       | El tramo salvado más corto que recibe un marco. Un puente más corto se deja liso                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathPiers`               | lista           | vacío                                      | Estilos de embarcadero para una calle que termina sin salida sobre el agua: la cola salvada se convierte en un embarcadero en lugar de un puente a ninguna parte. Los estilos son railed, pilings y boardwalk; con varias entradas se sortea una por embarcadero. Vacío deja esa cola como un puente liso                                                                                                                                        |
| `villagePathPierCargo`           | lista           | vacío                                      | Carga colocada a lo largo del interior de las barandillas de un embarcadero, como entradas bloque=peso, bloque=peso,altura para apilarla, o empty=peso para la parte que se deja libre. Un bloque puede llevar su estado entre corchetes, y uno con orientación se gira hacia el centro del embarcadero. Una altura que no sea de 1 a 8 apila un bloque. Una de cada dos filas sortea la lista a cada lado. Vacío deja los embarcaderos desnudos |
| `villagePathPierLoot`            | texto           | `resourcedatapackloader:chests/pier_cargo` | La tabla de botín con la que se llenan los bloques de carga con inventario, sorteada la primera vez que se abre uno. Un pack puede sustituir la tabla integrada incluyendo su propia tabla de botín con ese nombre. Vacío los deja vacíos                                                                                                                                                                                                        |

#### Túneles de aldea

*aldeas y ciudades*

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

| Ajuste                        | Tipo            | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                            |
| ----------------------------- | --------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | texto           | vacío       | El bloque con el que se reviste una calle donde perfora una colina en lugar de abrirla en corte: las paredes a ambos lados de la perforación y el techo sobre ella. Vacío no perfora túneles y deja que la calle suba la colina                                                                                                                                                                     |
| `villagePathTunnelDepth`      | entero, 1 o más | `10`        | Cuánto terreno tiene que haber sobre la superficie de la calzada antes de que un tramo se perfore en lugar de abrirse en corte. Una elevación enterrada a esa profundidad durante doce filas o más se mantiene a nivel y se perfora, y sus accesos menos profundos se abren en corte; un montículo más corto se corta como antes. Solo cuenta una vez que `villagePathTunnelBlock` nombra un bloque |
| `villagePathTunnelLightBlock` | bloque          | vacío       | Una luz incrustada en el techo del túnel a lo largo de su línea central. Vacío no ilumina ninguno                                                                                                                                                                                                                                                                                                   |
| `villagePathTunnelLightRun`   | entero, 1 o más | `8`         | A cuántos bloques de distancia están esas luces. Anclado a las coordenadas del mundo, así que las luces de una pieza de calzada continúan en la siguiente; un túnel demasiado corto para llegar a uno de esos puntos se ilumina una vez, en su centro                                                                                                                                               |

#### Alcantarillas de aldea

*aldeas y ciudades*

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

| Ajuste                     | Tipo             | Por defecto       | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                     |
| -------------------------- | ---------------- | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | nombre de bloque | vacío             | El bloque con el que se reviste una alcantarilla bajo las calles y callejones de una aldea: su suelo, sus dos paredes y su techo. Vacío no excava alcantarillas                                                                                                                                                                                                                                                              |
| `villageSewerDepth`        | entero, 4 o más  | `8`               | A qué profundidad bajo la propia superficie de una calle está el suelo de la alcantarilla. La alcantarilla sigue la calle bajo la que discurre, de modo que una calle que sube lleva una alcantarilla que sube. Requiere `villageSewerBlock`                                                                                                                                                                                 |
| `villageSewerHeight`       | entero, 2 o más  | `3`               | Cuántos bloques de altura libre hay sobre la pasarela                                                                                                                                                                                                                                                                                                                                                                        |
| `villageSewerWidth`        | entero, 3 o más  | `5`               | Qué ancho tiene la alcantarilla, contado de lado a lado incluyendo sus dos paredes. Un número par se redondea hacia arriba para que el canal conserve el centro                                                                                                                                                                                                                                                              |
| `villageSewerWaterBlock`   | nombre de bloque | `minecraft:water` | Lo que llena el canal central. Vacío deja el canal seco                                                                                                                                                                                                                                                                                                                                                                      |
| `villageSewerWalkBlock`    | nombre de bloque | vacío             | Con lo que se revisten las pasarelas a ambos lados del canal. Vacío camina sobre el bloque de revestimiento                                                                                                                                                                                                                                                                                                                  |
| `villageSewerLightBlock`   | nombre de bloque | vacío             | El bloque incrustado en el techo sobre el canal como luz. Vacío no ilumina ninguno                                                                                                                                                                                                                                                                                                                                           |
| `villageSewerLightRun`     | entero, 1 o más  | `8`               | A cuántos bloques de distancia están esas luces. Anclado a las coordenadas del mundo, así que las luces de una pieza de calzada continúan en la siguiente                                                                                                                                                                                                                                                                    |
| `villageSewerLadderBlock`  | texto            | vacío             | El bloque por el que se sube un pozo de registro, colocado a lo largo del pozo desde la calle hasta el techo de la alcantarilla. Vacío deja el pozo abierto                                                                                                                                                                                                                                                                  |
| `villageSewerCoverBlock`   | nombre de bloque | vacío             | El bloque que cubre una boca de registro, colocado a ras en una calle este-oeste allí donde se le une una calle o callejón, y en la plaza donde esa calle cruza el bucle de la alcantarilla. Una trampilla de madera es la opción habitual: una de hierro recibe señal de redstone y ningún jugador puede abrirla a mano, lo que les cierra la alcantarilla. Vacío deja abierta la boca del pozo                             |
| `villageSewerMossBlock`    | nombre de bloque | vacío             | Un segundo bloque mezclado aquí y allá en el revestimiento, por ejemplo piedra musgosa entre piedra lisa. Vacío reviste la alcantarilla con un solo bloque en todo su recorrido                                                                                                                                                                                                                                              |
| `villageSewerMossChance`   | 0 a 100          | `25`              | Qué porcentaje de los bloques del revestimiento salen como ese segundo bloque. Se sortea por posición de bloque a partir de la semilla del mundo, de modo que la misma alcantarilla siempre sale igual                                                                                                                                                                                                                       |
| `villageSewerVineBlock`    | nombre de bloque | vacío             | Un bloque colgado aquí y allá en el interior de las paredes de la alcantarilla, por ejemplo enredaderas. Se adhiere a la pared contra la que está. Vacío no cuelga nada                                                                                                                                                                                                                                                      |
| `villageSewerVineChance`   | 0 a 100          | `20`              | Qué porcentaje de las celdas junto a una pared lo llevan. Se sortea por posición de bloque a partir de la semilla del mundo, de modo que la misma alcantarilla siempre cuelga igual                                                                                                                                                                                                                                          |
| `villageSewerWellEntrance` | booleano         | `true`            | `true`: un bucle de alcantarilla bajo el anillo de la plaza alrededor del pozo, con la alcantarilla de cada calle pasando por él, y una boca de registro en la plaza que baja al bucle a cada lado donde lo cruza una calle este-oeste, de modo que las alcantarillas son un sistema conectado con una entrada en el centro del pueblo. `false`: la alcantarilla de cada calle termina en el pozo y la plaza no tiene bajada |

**Alcantarillas.** Nombrar `villageSewerBlock` excava una alcantarilla bajo cada calle y callejón, `villageSewerDepth` bloques por debajo de la propia superficie de esa calle. No es una red propia: sigue las calles, de modo que adonde van ellas va la alcantarilla, sube donde ellas suben, y dos alcantarillas se encuentran bajo un cruce porque las calles sobre ellas se encuentran; allí donde una calle o callejón termina contra otra, su alcantarilla sigue por debajo de esa para unirse a ella. Una calle sin salida y un tramo llevado sobre un puente no llevan ninguna. La sección es un suelo revestido, un canal por el medio lleno de `villageSewerWaterBlock`, una pasarela a cada lado revestida con `villageSewerWalkBlock`, `villageSewerHeight` bloques de altura libre y un techo revestido, de `villageSewerWidth` de ancho de lado a lado incluyendo sus dos paredes, y `villageSewerLightBlock` incrusta una luz en el techo sobre el canal cada `villageSewerLightRun` bloques. Allí donde la perforación de un metro atraviesa la profundidad de la alcantarilla, bajo la calle o a su lado, la alcantarilla se tapia con material macizo a través de ella y cualquier vía que haya allí se deja intacta. La alcantarilla de una calle se detiene en el bucle alrededor del pozo cuando `villageSewerWellEntrance` es `true`, y en el propio pozo cuando es `false`. Una alcantarilla nunca sube lo bastante como para perturbar la calle que tiene encima, y un tramo sin espacio entre la calle y el suelo del mundo se omite en lugar de comprimirse.

#### Ferrocarriles de aldea

*aldeas y ciudades*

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

| Ajuste                           | Tipo                | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                           |
| -------------------------------- | ------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | entero, 0 o más     | `0`         | Cuántas líneas de ferrocarril atraviesan una ciudad, trazadas antes que cualquier calle para que la población crezca a su alrededor, cada una recorriendo toda la longitud de la ciudad. Con villageCitySpacing 1 cada distrito es una ciudad y lleva la suya. 0 no traza ninguna                                                                                                                                                  |
| `villageRailSpacing`             | entero, 1 o más     | `48`        | El mínimo de bloques de terreno libre entre el lecho de una línea ferroviaria y el de la siguiente de la misma ciudad. 1 las traza a un bloque de distancia, que es como un pack construye una playa de vías de líneas paralelas                                                                                                                                                                                                   |
| `villageRailDirection`           | texto               | `any`       | En qué dirección corren las líneas: `ew` de este a oeste, `ns` de norte a sur, `any` lo sortea por ciudad. `e`, `w`, `n` y `s` se leen igual                                                                                                                                                                                                                                                                                       |
| `villageRailWidth`               | entero, 3 o más     | `3`         | Lo mínimo que mide el lecho de la vía. `3` lleva una vía por el centro y `5` lleva dos; un lecho al que se piden más vías de las que caben se ensancha para contenerlas                                                                                                                                                                                                                                                            |
| `villageRailBlock`               | bloque              | vacío       | La vía. Vacío traza raíles de vanilla, por los que ruedan las vagonetas; cualquier otro bloque se coloca tal cual                                                                                                                                                                                                                                                                                                                  |
| `villageRailTrackSeat`           | `auto`, `on` o `in` | `auto`      | Dónde se asienta la vía. `auto` asienta un bloque de raíl sobre el lecho y incrusta a ras en la superficie del lecho cualquier otro bloque; `on` siempre lo coloca sobre el lecho; `in` siempre lo incrusta en el lecho. Una vía incrustada en el lecho es como un pack consigue un aspecto de raíl hecho con bloques o losas de hierro en lugar de raíles de vagoneta, y un paso a nivel entonces discurre a ras por el pavimento |
| `villageRailBedBlock`            | bloque              | vacío       | El lecho bajo la vía. Vacío coloca grava                                                                                                                                                                                                                                                                                                                                                                                           |
| `villageRailTieBlock`            | texto               | vacío       | La traviesa colocada de lado a lado del lecho cada villageRailTieRun filas. Vacío coloca tablones de roble                                                                                                                                                                                                                                                                                                                         |
| `villageRailTieRun`              | entero, 1 o más     | `2`         | A cuántas filas de distancia están las traviesas                                                                                                                                                                                                                                                                                                                                                                                   |
| `villageRailTracks`              | entero, 0 o más     | `0`         | Cuántas vías lleva un mismo lecho, lado a lado y a `villageRailTrackGap` de distancia. **El lecho se ensancha para contenerlas todas**, de modo que tres vías comparten un solo lecho en lugar de convertirse en tres líneas. `0` coloca una vía en un lecho de menos de cinco de ancho y dos en uno más ancho                                                                                                                     |
| `villageRailTrackGap`            | entero, 2 o más     | `2`         | A cuántos bloques de distancia están las vías de un lecho, de centro a centro. `2`, lo mínimo permitido, deja un bloque de lecho entre ellas, lo que evita que se curven una hacia otra como hacen los raíles que se tocan                                                                                                                                                                                                         |
| `villageRailShoulderBlock`       | bloque              | vacío       | Reviste las columnas más externas del lecho, un camino de mantenimiento junto a la vía y la respuesta del ferrocarril a la acera de una calzada. Vacío no coloca ninguno                                                                                                                                                                                                                                                           |
| `villageRailShoulderWidth`       | entero, 0 o más     | `1`         | Cuántas columnas de ancho tiene ese arcén a cada lado, añadidas fuera de `villageRailWidth`. Requiere `villageRailShoulderBlock`                                                                                                                                                                                                                                                                                                   |
| `villageRailPowerBlock`          | bloque              | vacío       | La vía propulsada incrustada en la línea cada `villageRailPowerRun` filas. Vacío usa un raíl propulsado de vanilla; un bloque que no es un raíl simplemente se coloca allí                                                                                                                                                                                                                                                         |
| `villageRailPowerBase`           | bloque              | vacío       | Lo que hay bajo una vía propulsada para alimentarla. Vacío usa un bloque de redstone                                                                                                                                                                                                                                                                                                                                               |
| `villageRailPowerRun`            | entero, 0 o más     | `0`         | Cada tantas filas se incrusta un raíl propulsado sobre un bloque de redstone en una vía de raíles de vanilla, para que la vagoneta siga rodando. `0` no propulsa ninguna, y cualquier vía que no sea de raíles de vanilla lo ignora                                                                                                                                                                                                |
| `villageRailClimb`               | entero, 1 o más     | `8`         | Cuántas filas corre la línea a nivel por cada bloque que sube o baja. `1` la nivela tan empinada como una calzada                                                                                                                                                                                                                                                                                                                  |
| `villageRailTail`                | entero, 0 o más     | `48`        | Hasta dónde sigue una línea ferroviaria más allá del último distrito de la ciudad en cada extremo                                                                                                                                                                                                                                                                                                                                  |
| `villageRailSupportBlock`        | texto               | vacío       | El bloque de poste bajo un viaducto, donde la línea pasa sobre agua o un desnivel. Vacío usa troncos de roble                                                                                                                                                                                                                                                                                                                      |
| `villageRailDeckBlock`           | texto               | vacío       | La cubierta sobre la que un viaducto lleva el lecho. Vacío usa tablones de roble                                                                                                                                                                                                                                                                                                                                                   |
| `villageRailBarrierBlock`        | bloque              | vacío       | Barreras a lo largo de ambos bordes de la cubierta de un viaducto. Vacío no levanta ninguna                                                                                                                                                                                                                                                                                                                                        |
| `villageRailBridgeFrameBlock`    | bloque              | vacío       | Un marco aéreo sobre un viaducto largo: un poste a cada lado de la cubierta y una viga por arriba. Cada fila que lleva uno lleva también sus postes de apoyo hasta el lecho. Vacío no construye ninguno                                                                                                                                                                                                                            |
| `villageRailBridgeFrameTopBlock` | bloque              | vacío       | La viga que cruza la parte superior de ese marco. Vacío usa `villageRailBridgeFrameBlock`                                                                                                                                                                                                                                                                                                                                          |
| `villageRailBridgeFrameHeight`   | entero, 2 o más     | `4`         | Cuántos bloques de altura libre deja el marco sobre la cubierta, quedando la viga un bloque por encima                                                                                                                                                                                                                                                                                                                             |
| `villageRailBridgeFrameRun`      | entero, 2 o más     | `24`        | A cuántas filas de distancia se levantan los marcos cuando un viaducto es lo bastante largo para varios                                                                                                                                                                                                                                                                                                                            |
| `villageRailBridgeFrameLeast`    | entero, 2 o más     | `24`        | El viaducto más corto que recibe un marco. Un viaducto más corto se deja liso                                                                                                                                                                                                                                                                                                                                                      |
| `villageRailTunnelBlock`         | texto               | vacío       | El bloque con el que se reviste una línea ferroviaria donde perfora una colina en lugar de subirla. Vacío no perfora túneles                                                                                                                                                                                                                                                                                                       |
| `villageRailTunnelDepth`         | entero, 1 o más     | `6`         | Cuánto terreno debe haber sobre el lecho antes de que un tramo se perfore en lugar de abrirse en corte. Requiere `villageRailTunnelBlock`                                                                                                                                                                                                                                                                                          |
| `villageRailTunnelLightBlock`    | bloque              | vacío       | Una luz incrustada en el techo de un túnel ferroviario a lo largo de su línea central. Vacío no ilumina ninguno                                                                                                                                                                                                                                                                                                                    |
| `villageRailTunnelLightRun`      | entero, 1 o más     | `8`         | A cuántos bloques de distancia están esas luces de túnel, ancladas a las coordenadas del mundo para que las piezas coincidan                                                                                                                                                                                                                                                                                                       |

**Por dónde va una línea.** Las líneas corren en paralelo, sobre el eje que nombra `villageRailDirection`, y se espacian a partir del primer pozo de la ciudad por turnos, primero un lado y luego el otro, manteniendo cada una al menos `villageRailSpacing` bloques de terreno entre su lecho y el de la siguiente línea. Un ferrocarril arranca despejado de la plaza y de las parcelas a su alrededor y se aparta allí donde discurriría a lo largo de una calle; un metro arranca en la fila del pozo y se desplaza hasta la calle más cercana dentro de `villageSubwaySpacing`, de modo que corre bajo una calzada. Una línea se traza antes que las parcelas, de modo que ninguna parcela se levanta sobre vía abierta, y recorre toda la ciudad y sigue `villageRailTail` más allá de su último distrito en cada extremo, deteniéndose siete bloques antes de cualquier otra ciudad que se interponga. Cada distrito que atraviesa traza su propio tramo, haya crecido allí la ciudad o no.

**Rasante.** Un ferrocarril no sube como una calle. Su lecho sigue el terreno suavizado a lo largo de un tramo largo y cambia de nivel un bloque como máximo cada `villageRailClimb` filas; un metro sigue el terreno `villageSubwayDepth` por debajo de él, y una línea que no puede mantener esa profundidad en ningún punto de su recorrido, con los seis bloques de espacio que necesita su revestimiento sobre el suelo del mundo, no se traza en absoluto. Donde el terreno cae más de tres bloques, o lo cubre el agua, la línea corre sobre un viaducto: una cubierta de `villageRailDeckBlock` con la vía sobre ella o incrustada en ella y sin traviesas ni arcén, sobre postes de `villageRailSupportBlock` bajo ambos bordes cada cuatro filas, bajando cada poste hasta terreno sólido a 24 bloques como máximo. Donde el terreno sube, la línea se abre en corte, o se perfora con `villageRailTunnelBlock` una vez que el terreno sobre el lecho alcanza `villageRailTunnelDepth` de profundidad durante doce filas o más; la perforación continúa mientras un bloque de terreno siga cubriéndola. Un corte abierto con agua a menos de tres bloques se tapia con el revestimiento del túnel hasta el agua, y el terreno junto al lecho se rellena donde cae. Se mantienen despejados cuatro bloques sobre el lecho a lo largo de toda la línea. Un viaducto se tiende a una sola altura de extremo a extremo, y el lecho a ambos lados rampea para encontrarse con esa altura; donde mantener un viaducto a nivel y el ritmo de ascenso discrepan, gana el nivel y la rampa junto a él puede escalonarse antes de lo que dice `villageRailClimb`. Un viaducto de `villageRailBridgeFrameLeast` filas o más lleva marcos aéreos una vez que `villageRailBridgeFrameBlock` nombra un bloque, a `villageRailBridgeFrameRun` filas de distancia y repartidos simétricamente respecto al centro del viaducto, y cada fila que lleva uno lleva también sus postes de apoyo. Una fila donde una calle cruza la línea se deja sin marco.

**Cruces.** Una calle cruza una línea en recto. En un cruce la línea se mantiene a nivel a través de la calle y una fila más allá a cada lado, y la calle se nivela a la línea, nunca al revés, rampeando hasta ese nivel con su propia pendiente. El pavimento conserva la superficie y la vía lo cruza un bloque más arriba, o a ras de él cuando `villageRailTrackSeat` incrusta la vía en el lecho, de modo que una vagoneta cruza la calle y un aldeano cruza la vía. Una línea perforada bajo una calle que se alza seis bloques o más sobre ella no se cruza en absoluto: la calle mantiene su propia rasante y pasa sobre el túnel. Esa altura se lee del terreno de la calle suavizado para subir como máximo un bloque por fila, antes de que ningún cruce, pozo o ferrocarril lo fije.

**Escalones de puerta.** El escalón ante cada puerta de una parcela se rellena con tierra donde el terreno cae, y un escalón de piedra que quede sobre el agua se reviste con `villagePathVergeWaterBlock`.

**Vía.** Con `villageRailBlock` vacío la vía es raíl de vanilla girado a lo largo de la línea, y `villageRailPowerRun` coloca un raíl propulsado, activado, sobre un bloque de redstone cada tantas filas para que una vagoneta recorra toda la línea; una vía incrustada en el lecho no lleva raíles propulsados. Un pack que quiera bloques de hierro, barras o cualquier otra cosa los nombra en su lugar: un bloque con eje, un tronco por ejemplo, se gira a lo largo de la línea, y cualquier otro se coloca tal cual. Cada bloque de raíl, metro, estación y alcantarilla puede llevar su estado entre corchetes, y Mezclar bloques más arriba nombra los ajustes de los que se extrae una mezcla con peso bloque a bloque.

#### Metros de aldea

*aldeas y ciudades*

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

| Ajuste                          | Tipo               | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                         |
| ------------------------------- | ------------------ | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayLines`            | entero, 0 o más    | `0`         | Cuántas líneas de ferrocarril subterráneo excava una ciudad. 0 no excava ninguna y no sortea nada, de modo que la ciudad se traza exactamente como sin ellas                                                                                                                                                                                                     |
| `villageSubwayDepth`            | entero, 6 o más    | `24`        | A qué profundidad bajo la superficie está el lecho. La línea se nivela a partir del terreno que tiene encima, de modo que sigue el terreno a esa profundidad en lugar de correr a nivel                                                                                                                                                                          |
| `villageSubwaySpacing`          | entero, 1 o más    | `64`        | A qué distancia unas de otras se mantienen las líneas de metro de una ciudad                                                                                                                                                                                                                                                                                     |
| `villageSubwayDirection`        | texto              | `any`       | En qué dirección corren las líneas de metro: ew de este a oeste, ns de norte a sur, o any para sortear por ciudad                                                                                                                                                                                                                                                |
| `villageSubwayWidth`            | entero, 3 o más    | `3`         | Qué ancho tiene el lecho, antes de los arcenes                                                                                                                                                                                                                                                                                                                   |
| `villageSubwayBlock`            | bloque             | vacío       | El bloque de vía. Vacío coloca raíl de vanilla                                                                                                                                                                                                                                                                                                                   |
| `villageSubwayTrackSeat`        | cadena             | `auto`      | Si la vía se asienta sobre el lecho, en él, o `auto` para dejar que decida el bloque                                                                                                                                                                                                                                                                             |
| `villageSubwayBedBlock`         | bloque             | vacío       | El bloque del que se hace el lecho. Vacío usa grava                                                                                                                                                                                                                                                                                                              |
| `villageSubwayTieBlock`         | bloque             | vacío       | El bloque colocado de lado a lado del lecho como traviesas. Vacío usa tablones                                                                                                                                                                                                                                                                                   |
| `villageSubwayTieRun`           | entero, 1 o más    | `2`         | A cuántos bloques de distancia están las traviesas                                                                                                                                                                                                                                                                                                               |
| `villageSubwayTracks`           | entero, 0 o más    | `0`         | Cuántas vías paralelas lleva el lecho. 0 toma tantas como permita el ancho                                                                                                                                                                                                                                                                                       |
| `villageSubwayTrackGap`         | entero, 2 o más    | `2`         | A qué distancia están las vías paralelas                                                                                                                                                                                                                                                                                                                         |
| `villageSubwayShoulderBlock`    | bloque             | vacío       | El bloque a cada lado del lecho. Vacío no deja arcén                                                                                                                                                                                                                                                                                                             |
| `villageSubwayShoulderWidth`    | entero, 0 o más    | `1`         | Qué ancho tiene ese arcén                                                                                                                                                                                                                                                                                                                                        |
| `villageSubwayPowerBlock`       | bloque             | vacío       | El bloque de vía propulsada. Vacío usa raíl propulsado de vanilla                                                                                                                                                                                                                                                                                                |
| `villageSubwayPowerBase`        | bloque             | vacío       | El bloque colocado bajo una vía propulsada para accionarla. Vacío usa un bloque de redstone                                                                                                                                                                                                                                                                      |
| `villageSubwayPowerRun`         | entero, 0 o más    | `0`         | A cuántos bloques de distancia están las vías propulsadas. 0 no coloca ninguna                                                                                                                                                                                                                                                                                   |
| `villageSubwayTunnelBlock`      | texto              | vacío       | El bloque con el que se reviste la perforación: las paredes a ambos lados y el techo sobre ella. Vacío excava la perforación y sus estaciones sin revestir                                                                                                                                                                                                       |
| `villageSubwayTunnelLightBlock` | bloque             | vacío       | El bloque incrustado en el techo del túnel como luz. Vacío no ilumina ninguno                                                                                                                                                                                                                                                                                    |
| `villageSubwayTunnelLightRun`   | entero, 1 o más    | `8`         | A cuántos bloques de distancia están esas luces, ancladas a las coordenadas del mundo para que las piezas coincidan                                                                                                                                                                                                                                              |
| `villageSubwayClimb`            | entero, 1 o más    | `8`         | Cuántos bloques corre una línea antes de poder subir o bajar un bloque                                                                                                                                                                                                                                                                                           |
| `villageSubwayTail`             | entero, 0 o más    | `48`        | Hasta dónde corre una línea más allá de las piezas propias de la ciudad antes de detenerse                                                                                                                                                                                                                                                                       |
| `villageSubwaySurfaces`         | entero, de 0 a 100 | `25`        | La probabilidad sobre cien de que una línea de metro suba a la superficie por un extremo y siga desde allí como un ferrocarril corriente, con túnel detrás y vía abierta delante. La subida lleva villageSubwayClimb filas por bloque, de modo que una línea profunda emplea un largo tramo en salir. 0 mantiene todos los metros enterrados en toda su longitud |

**Salir a la superficie.** `villageSubwaySurfaces` es la probabilidad sobre cien de que una línea, en lugar de permanecer enterrada de extremo a extremo, suba a la superficie por un extremo y siga desde allí como un ferrocarril corriente: túnel detrás, vía abierta delante. La subida obedece a `villageSubwayClimb`, un bloque por esa cantidad de filas, de modo que una línea a `villageSubwayDepth` de profundidad emplea solo en la rampa `villageSubwayDepth` por `villageSubwayClimb` filas y necesita un buen tramo más allá para que valga la pena; una línea sin sitio para ambas simplemente se queda bajo tierra. La subida no empieza más cerca que el extremo lejano de las calles bajo las que corre la línea, de modo que sale pasadas las calles de la ciudad en lugar de a través de ellas, y una parcela situada en el tramo que sube le cede el sitio. Las estaciones se reclaman una vez decidida la subida y se mantienen alejadas de la rampa. Con `villageSubwayTunnelBlock` vacío, la perforación, sus estaciones y sus escaleras se excavan sin revestir.

#### Estaciones de metro

*aldeas y ciudades*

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

| Ajuste                       | Tipo              | Por defecto            | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------------------- | ----------------- | ---------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | entero, 0 o más   | `0`                    | Cuántos bloques de largo tiene la cámara de una estación, centrada en la fila donde la línea pasa más cerca del pozo. 0 no construye ninguna estación                                                                                                                                                                                                                                                                                                                                    |
| `villageSubwayStationRun`    | entero, 0 o más   | `0`                    | A cuántos bloques de distancia se sitúan más estaciones a lo largo de una línea, pasada la más cercana al primer pozo de la ciudad. 0 construye solo la del pozo                                                                                                                                                                                                                                                                                                                         |
| `villageSubwayPlatformWidth` | entero, 0 o más   | `3`                    | Cuánto se abre la cámara a cada lado del lecho para formar un andén                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villageSubwayPlatformBlock` | bloque            | vacío                  | El bloque con el que se pavimenta el andén. Vacío lo pavimenta con el revestimiento del túnel                                                                                                                                                                                                                                                                                                                                                                                            |
| `villageSubwayRailingBlock`  | bloque            | `minecraft:iron_bars`  | El bloque con el que se rodea con barandilla la cabecera de las escaleras de una estación donde desembocan en la calle, para que nadie caiga en el pozo. Vacío deja la cabecera sin barandilla                                                                                                                                                                                                                                                                                           |
| `villageSubwayBenchBlock`    | bloque            | `minecraft:oak_stairs` | El asiento de los bancos colocados en el andén de una estación y junto a la cabecera de sus escaleras. Un bloque de escalera se gira para mirar en sentido contrario a la línea y se lee como un banco; sirve cualquier bloque. Vacío omite los bancos                                                                                                                                                                                                                                   |
| `villageSubwayBenchEndBlock` | bloque            | `minecraft:oak_log`    | Los brazos en cada extremo de un banco de estación. Vacío deja el asiento desnudo por ambos extremos                                                                                                                                                                                                                                                                                                                                                                                     |
| `villageSubwayBenchLength`   | entero, de 0 a 32 | `5`                    | Cuánto mide de largo un banco de estación, brazos incluidos. `0` omite los bancos                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villageSubwayStation`       | texto             | vacío                  | Una estructura de la carpeta structures de un pack usada como estación: su pozo, sus escaleras y su acceso desde la calle. Construye una a mano en un mundo, guárdala con un bloque estructural y copia el archivo al pack: sus celdas macizas se colocan y sus celdas de aire se excavan, de modo que la forma es la propia construcción y no una descripción de ella. Vacío no construye ninguna estación, y un nombre que no se puede cargar registra un error y no construye ninguna |
| `villageSubwayStationFoot`   | entero, de 0 a 64 | `4`                    | Cuántas capas al pie de una construcción de estación se colocan una vez, antes de la parte que se repite. El suelo y la puerta hacia el andén están aquí                                                                                                                                                                                                                                                                                                                                 |
| `villageSubwayStationRepeat` | entero, de 0 a 64 | `12`                   | Cuántas capas de una construcción de estación se repiten, de modo que una construcción sirve para cualquier profundidad: el pozo crece por copias enteras de esta banda y el corredor absorbe lo que sobra. Debe ser un giro completo de la escalera o los tramos no se unirán. `0` nunca hace crecer la construcción                                                                                                                                                                    |

**Estaciones.** Una línea de metro recibe estaciones solo cuando `villageSubwayStation` nombra una construcción que se carga: con él vacío no hay cámara, ni escaleras, ni acceso, y un nombre que no se puede cargar registra un error y no construye ninguna. Con una construcción nombrada, una línea recibe una estación en la fila del primer pozo de la ciudad una vez establecidos `villageSubwayStationLength` y `villageSubwayPlatformWidth`, y otras cada `villageSubwayStationRun` bloques a lo largo de ella. Cada una se desplaza hasta 48 bloques en cualquier dirección para encontrar un lugar para su construcción junto a una calle que corra a lo largo de la línea durante toda la longitud de ese lugar, fuera de toda calle, pozo y plaza, y como mínimo a la longitud de la estación más siete bloques de una estación ya reclamada; una parcela situada en ese lugar le cede el sitio, y una estación sin tal lugar se omite. Una línea que no conserva ninguna estación no abre ninguna cámara, de modo que nunca lleva una sin acceso. La cámara se mantiene a nivel a lo largo de su longitud: el lecho abierto `villageSubwayPlatformWidth` a cada lado, pavimentado con `villageSubwayPlatformBlock`, con paredes y techo del revestimiento del túnel, iluminada desde los propios `villageSubwayTunnelLightBlock` y `villageSubwayTunnelLightRun` del túnel, y tapiada a través de la perforación en ambos extremos. Desde el andén un corredor lleva a la construcción de la estación, que sube a la calle junto a la carretera, nunca bajo ella; la construcción sale a la rasante de la calle más cercana a menos de ocho bloques, la rasante que esa calle mantiene sobre el suelo y no la de ninguna cubierta o rampa levantada sobre ella, o a la altura del terreno donde no hay calle, y se omite cuando la ciudad se construye donde eso queda a menos de tres bloques sobre el andén, donde la construcción no puede hacer la subida ni siquiera ampliada, o donde su corredor hasta el andén pasaría de 32 bloques; el registro dice cuál. El terreno entre esa calle y la construcción se lleva a la misma altura, rellenado donde cae y despejado por encima, de modo que se entra en la estación desde la carretera. Un banco de `villageSubwayBenchBlock` con brazos de `villageSubwayBenchEndBlock`, de `villageSubwayBenchLength` de largo, se levanta en el andén.

**Construir la estación a mano.** `villageSubwayStation` nombra un archivo de estructura usado como estación, que es como un pack incluye una forma que alguien construyó en lugar de una descrita en ajustes. Constrúyela en un mundo, guárdala con un bloque estructural (de un tamaño que cubra toda la estación, aire incluido, con «Incluir entidades» activado), copia el archivo de la carpeta `generated/<namespace>/structures/` del mundo a la carpeta `<namespace>/structures/` del pack y colócala con el pack. Usa aire, no vacío estructural, donde la estación esté abierta: sus bloques se colocan como se construyeron, las celdas de esponja se convierten en el revestimiento del túnel, sus celdas de aire se excavan, y cualquier cosa que haya dentro, una vagoneta o un soporte para armadura, viene con ella. Se asienta desde la esquina del lugar de la estación. Una construcción sirve para cualquier profundidad porque la parte central se repite: `villageSubwayStationFoot` capas se colocan una vez abajo, con el suelo y la puerta al andén, y luego se apilan copias enteras de las siguientes `villageSubwayStationRepeat` capas hasta que la construcción llega a la calle. Esa banda debe ser un giro completo de la escalera o los tramos no se encontrarán donde se unen dos copias. Un corredor de dos bloques de alto va desde la puerta hasta el andén, volviendo a lo largo de la cámara donde el desnivel es demasiado largo para ir en recto; el terreno sobre la cabeza de la construcción se despeja ocho bloques hacia arriba, una barandilla de `villageSubwayRailingBlock` rodea la abertura a nivel de calle y un banco se levanta junto a ella. Una construcción que no se puede cargar no construye ninguna estación en ninguna parte y registra un error; una estación a la que su construcción no puede hacer llegar a la calle se omite cuando se planifica la ciudad, sin cámara, y registra por qué. La construcción lleva su propia abertura a la calle.

#### Enlaces ferroviarios

*aldeas y ciudades*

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

| Ajuste                         | Tipo              | Por defecto | Qué hace                                                                                                                                                                                                                                      |
| ------------------------------ | ----------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | verdadero o falso | `false`     | `true`: enlaza ciudades vecinas cuyas primeras líneas se miran a través de una costura. Requiere `villageRailLines`, o `villageSubwayLines` en un pack sin líneas de superficie. `false`: no se enlaza ninguna ciudad a través de una costura |
| `villageRailLinkLeast`         | entero, 0 o más   | `128`       | El enlace más corto que se traza, ramal más tronco más ramal, en bloques                                                                                                                                                                      |
| `villageRailLinkMost`          | entero, 0 o más   | `1024`      | El enlace más largo que se traza, ramal más tronco más ramal, en bloques                                                                                                                                                                      |
| `villageRailLinkBridgeMost`    | entero, 0 o más   | `96`        | El puente más largo que puede necesitar un enlace. Un enlace sobre agua más ancha o un desnivel más profundo no se traza                                                                                                                      |
| `villageRailLinkTunnelMost`    | entero, 0 o más   | `192`       | El túnel más largo que puede necesitar un enlace donde `villageRailTunnelBlock` perfora túneles. Un enlace que tendría que perforar más lejos no se traza                                                                                     |
| `villageRailLinkStation`       | texto             | `both`      | La estación de cada ramal justo antes del tronco: `both` coloca un andén a cada lado de la línea, `one` un único andén a la izquierda de un tren que llega al tronco, `none` no construye ninguna                                             |
| `villageRailLinkStationLength` | entero, 0 o más   | `16`        | Cuántas filas de largo tienen los andenes de la estación. `0` no construye estaciones                                                                                                                                                         |
| `villageRailLinkPlatformWidth` | entero, 0 o más   | `3`         | Cuántos bloques de ancho tiene cada andén                                                                                                                                                                                                     |
| `villageRailLinkPlatformBlock` | bloque            | vacío       | El bloque con el que se construyen los andenes. Vacío usa ladrillos de piedra                                                                                                                                                                 |

**Qué es un enlace.** Los enlaces ferroviarios unen ciudades vecinas en una sola red. Las ciudades se fundan una por celda de la cuadrícula de ciudades (`villageCitySpacing`), y un enlace discurre a lo largo de la costura entre dos celdas: la primera línea de cada ciudad continúa más allá de su cola como un ramal, recto hasta la costura, y se encuentra con un tronco trazado a lo largo de la costura en ángulo recto. El tronco va de un ramal al otro y nunca más allá de ninguno. Requiere `villageRailLines`, o `villageSubwayLines` en un pack sin líneas de superficie, y está `false` por defecto.

**Qué ciudades se enlazan.** Dos ciudades se enlazan solo cuando están en celdas vecinas, sus primeras líneas corren sobre el eje que cruza la costura entre ellas, y todo el enlace, medido de pozo a pozo a lo largo de la vía, mide entre `villageRailLinkLeast` y `villageRailLinkMost` bloques. Cada parte de la decisión se calcula a partir de la semilla y de los dos emplazamientos de ciudad, de modo que sale igual se haga primero la ciudad o el chunk que se haga. Un enlace que no se puede construir entero no se traza en absoluto, nunca a medias: uno que necesitaría un puente o túnel más largo de lo que permiten los ajustes, alcanzaría más allá del borde del mundo, chocaría con una mansión del bosque, dejaría a dos ciudades más cerca de lo que permite `structureSeparation`, o llevaría una unión demasiado cerca de una esquina de las celdas. Un tronco solo se traza hacia una ciudad que realmente se fundó: cuando un tope como `structureMost` detiene a la vecina, o esta crece demasiado poco para conservarse, no se construye ninguna mitad del tronco ni el ramal más allá de la cola de la propia ciudad. Las ciudades fijadas se enlazan del mismo modo, una por celda; una celda con dos fijadas no enlaza ninguna. Las demás ciudades se mantienen alejadas del ramal y del tronco de un enlace a medida que crecen, como se mantienen alejadas unas de otras.

**Rasante.** Los ramales y troncos son líneas ferroviarias y se nivelan, se salvan con puentes, se perforan y se cruzan exactamente como una línea de ciudad, con `villageRailClimb` y los ajustes de viaducto y túnel de arriba. Donde un ramal se une al tronco ambos quedan a nivel, y también la estación junto a él.

**El empalme.** Un ramal se une solo a la vía cercana del tronco. Esa vía se interrumpe donde el centro del ramal se encuentra con ella, la vía izquierda del ramal gira a la izquierda hacia ella y su vía derecha gira a la derecha, y la vía lejana sigue recta. Con dos vías, el tronco por arriba y el ramal subiendo desde abajo:

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` es lecho y `o` es vía. Donde los dos ramales llegarían a pocos bloques el uno del otro, la primera línea de la segunda ciudad se desplaza para alinearse con la primera, y las dos se encuentran en un cruce en su lugar: cada ramal se funde solo con su propia vía cercana exactamente como arriba, ambas vías del tronco se interrumpen en el centro del ramal, y ningún raíl cruza otro:

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

Un tronco de una sola vía no tiene una segunda vía que dar al otro ramal, de modo que un enlace cuyos ramales se encontrarían de frente sobre una sola vía no se traza. Con una sola vía, la vía del ramal gira hacia la vía del tronco hacia la izquierda, y la vía del tronco más allá de esa curva termina contra ella. Las curvas se colocan con sus formas fijas, de modo que el raíl de vanilla gira donde se dibuja el empalme y en ningún otro sitio.

**Estaciones.** Las últimas filas de un ramal antes del empalme son una estación: andenes de `villageRailLinkPlatformBlock` a nivel con el raíl, con barandilla a lo largo del borde exterior con `villageSubwayRailingBlock`, y un banco de `villageSubwayBenchBlock` a mitad de cada andén.

**Metros.** En un pack con solo líneas de metro, el enlace lleva la primera línea de metro de una ciudad. La línea sale del suelo hacia el tronco, con la rampa de `villageSubwayDepth` por `villageSubwayClimb` filas de largo, y llega a la estación y al empalme en la superficie; una ciudad de este tipo se enlaza por un solo lado, el del enlace más corto, y el tronco es un ferrocarril de superficie construido con los ajustes `villageRail`. Donde un ramal no tiene sitio para esa rampa y su estación, el tronco baja en cambio al metro: todo el enlace, ramales y tronco, permanece bajo tierra a `villageSubwayDepth`, se construye con los ajustes `villageSubway`, y se encuentra en el mismo empalme sin estación.

#### Decoración de aldea

*aldeas y ciudades*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| Ajuste                | Tipo              | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| --------------------- | ----------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | lista             | vacío       | Decoración esparcida a lo largo de las calles de la ciudad, como pares nombre=peso que nombran worldgen de un pack, mypack:street_flowers=2. El nombre empty es la parte de puntos que se deja desnuda, y una entrada que no está escrita nombre=peso se omite. El arcén de cada lado de una calle sortea la lista cada villageDecorSpacing bloques, tres por defecto, sobre el suelo que haya allí a la altura que esté, pero no en un túnel, ni bajo una parcela, ni en una plaza, ni a menos de dos bloques de una puerta. Vacío no esparce nada |
| `villageDecorSpacing` | entero, de 1 a 16 | `3`         | El intervalo entre lugares de decoración a lo largo de cada lado de una calle, en bloques. Se limita de 1 a 16. Una plantilla más ancha que el espaciado puede invadir el lugar vecino                                                                                                                                                                                                                                                                                                                                                              |

### Estructuras

*qué hace cada grupo*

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

`control.structures` decide este grupo. Estructuras vanilla desactivadas, su espaciado, separación, distancia de aparición, biomas, apariciones de mobs, fijaciones y adaptación del terreno.

| Ajuste                          | Tipo                                          | Por defecto                                                                       | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------------------------- | --------------------------------------------- | --------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | lista                                         | vacío                                                                             | A qué distancia se siembran las estructuras vanilla, en chunks, como entradas estructura=chunks: los nombres de 1.12.2 temples, monuments, mansions, mineshafts, strongholds, netherbridges, endcities y villages, o cualquier id de conjunto de estructuras, como pillager_outposts. En mineshafts el número indica un chunk de cada tantos; en strongholds es la distancia entre anillos. Las fortalezas del Nether conservan su propia cuadrícula, a la que el espaciado de netherbridges no llega                                                                                                                                                                                                                                                                                                                                                                                                   |
| `structureSeparation`           | lista                                         | vacío                                                                             | Lo más cerca que pueden estar dos estructuras del mismo tipo, en chunks, como entradas estructura=chunks; en strongholds es la dispersión de los anillos. Los templos, las minas abandonadas y netherbridges conservan su propia separación, a la que esto no llega. En monuments, una separación igual de grande que el espaciado se reduce a uno menos que el espaciado, y el registro lo indica                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `structureMost`                 | lista                                         | vacío                                                                             | El máximo de aldeas que puede contener una dimensión, como villages=cantidad (por ejemplo villages=100); las demás estructuras no tienen tope: una vez fundadas tantas, ningún chunk funda otra, salvo los chunks fijados con structureAt. 0 o una entrada ausente no establece ningún límite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `structureSpawners`             | lista de `structure=entity`                   | vacío                                                                             | Qué genera el spawner de una estructura vanilla, separado por comas para una elección aleatoria por spawner. Las cuatro que colocan uno son dungeons, mineshafts, nether fortresses y strongholds                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `structureMinDistanceFromSpawn` | lista                                         | vacío                                                                             | A qué distancia del punto de aparición del mundo empieza una estructura, en bloques, como entradas estructura=bloques. Se mide desde el punto de aparición del mundo; mientras un mundo nuevo aún lo está eligiendo, desde el worldSpawn del pack si hay uno, y si no desde el origen del mundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `structureBiomes`               | lista                                         | vacío                                                                             | Dónde puede generarse una estructura, como entradas estructura=bioma,bioma con ids de bioma, los nombres que muestra el juego como Birch Forest, nombres vanilla sin espacio de nombres como desert, o tipos de bioma como SANDY                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `structureBiomesAreBlacklist`   | lista de `structure=true` o `structure=false` | vacío                                                                             | El sentido de la lista de biomas de cada estructura                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `structureSpawns`               | lista                                         | vacío                                                                             | Los mobs que genera una estructura diga lo que diga el bioma, como entradas estructura=espaciodenombres:entidad:peso:mínimo:máximo, separadas por comas. La lista sustituye por completo la lista de mobs propia de la estructura, sea cual sea el tipo de cada mob; una lista vacía tras el = no genera nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `structureAt`                   | lista de `structure=x,z`                      | vacío                                                                             | Fija una estructura en un punto exacto. Consulta [Estructuras en lugares exactos](07-generating-the-world.md#estructuras-en-lugares-exactos)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `structureAdaptation`           | lista                                         | las mansiones `beard_thin`; las demás estructuras conservan su adaptación vanilla | Cómo se adapta el terreno a una estructura, como entradas estructura=modo con los modos none, bury, beard_thin, beard_box y encapsulate                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `terrainAdaptation`             | booleano                                      | `false`                                                                           | `true`: traza las calles de ciudad propias de RDPL, asentadas en el terreno en lugar de levantarse sobre pilotes en cada hondonada, y lee con ellas las opciones villagePath y villageRail. Cambia el terreno, así que un mundo creado con esto en `true` es distinto de uno creado sin ello. Las ciudades se siembran según indica villageCitySpacing, y con 0 no hay ninguna. `false`: RDPL no traza sus propias calles de ciudad                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePieces`                 | lista                                         | vacío                                                                             | Parcelas de aldea nombradas aquí, una por línea, por el id completo de un archivo de villages como mypack:smithy, por su nombre simple o por el nombre de la estructura que construye una parcela de plantilla. Mientras `villagePiecesAreBlacklist` sea `true`, una estructura nombrada aquí también se deja vacía allí donde el juego la cargue, incluidas las casas de aldea del propio juego, como minecraft:village/plains/houses/plains_small_house_1                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePiecesAreBlacklist`     | booleano                                      | `true`                                                                            | `true`: las parcelas de villagePieces quedan bloqueadas. `false`: solo se construyen esas parcelas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villageBlocks`                 | lista                                         | vacío                                                                             | Bloques con los que se construyen las parcelas de aldea, como pares original=sustituto, minecraft:cobblestone=mypack:ruby_brick. Cualquiera de los dos lados puede llevar un estado entre corchetes, y entonces el original debe coincidir exactamente. Un par puede añadir una probabilidad sobre 100, minecraft:cobblestone=minecraft:mossy_cobblestone,20, calculada a partir de la semilla del mundo en el punto donde se coloca el bloque, at=bloque para actuar solo donde se encuentre ese bloque, y under=bloque solo encima de él. Los pares sin probabilidad ni condición se aplican primero, de modo que un par condicional puede degradar su resultado. Rige las granjas y las casas de aldea del propio juego que construye una ciudad; las calles, los pozos, las farolas y las estructuras de tus parcelas de plantilla nunca se rigen por él. Vacío deja cada bloque tal como se coloca |

### Aparición

*qué hace cada grupo*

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

`control.spawning` decide este grupo. Límites de aparición de mobs, tasas de aparición hostil y el tope de luz.

| Ajuste                        | Tipo                    | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ----------------------------- | ----------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `surfaceDayMonsterRate`       | número, de 0.0 a 4.0    | `1.0`       | Multiplicador de la aparición hostil en la superficie de día, siendo `1.0` el valor vanilla, de modo que se puede desactivar la aparición diurna en la superficie sin tocar las cuevas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `surfaceNightMonsterRate`     | número, de 0.0 a 4.0    | `1.0`       | Lo mismo para la superficie de noche                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `undergroundDayMonsterRate`   | número, de 0.0 a 4.0    | `1.0`       | Lo mismo bajo tierra de día                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `undergroundNightMonsterRate` | número, de 0.0 a 4.0    | `1.0`       | Lo mismo bajo tierra de noche                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `monsterCap`                  | entero, de -1 a 1000    | `-1`        | Cuántos hostiles pueden estar cargados a la vez. En vanilla son 70, y `-1` lo deja como está                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `creatureCap`                 | entero, de -1 a 1000    | `-1`        | Lo mismo para los animales pasivos. En vanilla son 10                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `ambientCap`                  | entero, de -1 a 1000    | `-1`        | Lo mismo para los murciélagos y similares. En vanilla son 15                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `waterCreatureCap`            | entero, de -1 a 1000    | `-1`        | Lo mismo para los calamares. En vanilla son 5                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `monsterSpawnLight`           | entero, de -1 a 15      | `-1`        | La luz de bloque más intensa en la que un mob hostil aún puede aparecer, además de las comprobaciones vanilla. -1 mantiene solo la regla vanilla. Los spawners no se ven afectados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `skyAnimals`                  | booleano                | `true`      | `true`: los mobs que no son monstruos aparecen de forma natural en la tierra del cielo sobre el terreno de vanilla, sobre todo en las islas del cielo. `false`: mantiene a animales, murciélagos y cualquier otro mob que no sea un monstruo en el suelo de abajo. Los spawners no se ven afectados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `threatItems`                 | lista                   | vacío       | Ítems que aumentan el nivel de amenaza de un jugador, como entradas ítem=nivel,cantidad con un ,each o ,batch opcional al final, p. ej. minecraft:diamond_sword=5,1 o minecraft:diamond=1,16,batch. Each, el valor por defecto, suma el nivel por cada uno que se lleve, contando como máximo la cantidad indicada; batch suma el nivel una vez por cada tanda de esa cantidad. Una cantidad superior al tamaño de pila del ítem se recorta al tamaño de pila. Toda entidad cargada que lleve ítems es portadora: el inventario principal, la armadura y la mano secundaria de un jugador, una pila soltada, cualquier cosa con inventario de ítems como una mula con cofre o una vagoneta con cofre, y los ítems en mano y la armadura de otros mobs. Vacío desactiva el nivel de amenaza |
| `threatLevels`                | lista                   | vacío       | Las puntuaciones a las que se entra en cada franja, en orden ascendente, de modo que `10, 25, 50` crea tres franjas. Vacío desactiva el nivel de amenaza                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `threatMost`                  | entero, de -1 a 100000  | `-1`        | Limita la puntuación. `-1` la deja sin límite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `threatSpawnRate`             | número, de 0.0 a 8.0    | `1.0`       | Escala la aparición hostil a menos de 128 bloques de un portador de la franja superior, además de las demás tasas, y las franjas inferiores reciben una parte proporcional                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `threatNotice`                | número, de 0.0 a 64.0   | `0.0`       | Cuántos bloques más lejos ven a un portador de la franja superior los mobs hostiles, incluidos los vanilla, repartido igualmente entre las franjas inferiores                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `threatSays`                  | lista de `band=message` | vacío       | Las líneas que se muestran en amarillo cuando cambia la franja de un jugador, siendo la franja `0` la línea para cuando vuelve a bajar de la primera franja                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |

### Lecho de roca

*qué hace cada grupo*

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

`control.bedrock` decide este grupo. El lecho de roca plano y sus listas de dimensiones y biomas.

| Ajuste                              | Tipo                       | Por defecto                                                                              | Qué hace                                                                                                                                                                                                                                                  |
| ----------------------------------- | -------------------------- | ---------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | booleano                   | `false`                                                                                  | `true`: sustituye el lecho de roca irregular del fondo del mundo por capas planas. Solo en chunks nuevos, salvo que `flatBedrockRetrogen` sea `true`. `false`: el lecho de roca queda irregular                                                           |
| `flatBedrockDimensions`             | lista                      | `["minecraft:overworld"]`                                                                | Las dimensiones en las que aplanar, por id. Vacío significa todas. Una dimensión que otro mod define en un archivo de dimensión también funciona por id; una creada en código registra una advertencia y se deja como está                                |
| `flatBedrockDimensionsAreBlacklist` | booleano                   | `false`                                                                                  | `true`: el aplanado omite las dimensiones de la lista. `false`: solo se aplica a ellas                                                                                                                                                                    |
| `bedrockLayers`                     | entero, de 1 a 5           | `1`                                                                                      | Cuántas capas de lecho de roca se conservan                                                                                                                                                                                                               |
| `flatBedrockBiomes`                 | lista de nombres de bioma  | vacío                                                                                    | Los biomas en los que aplanar, por nombre descriptivo o de registro. Vacío significa todos los biomas                                                                                                                                                     |
| `flatBedrockBiomesAreBlacklist`     | booleano                   | `false`                                                                                  | `true`: el aplanado omite los biomas de la lista. `false`: solo se aplica a ellos                                                                                                                                                                         |
| `flatBedrockRoof`                   | booleano                   | `false`                                                                                  | `true`: aplana también el techo de lecho de roca, donde una dimensión lo tiene, como el techo del Nether. `false`: el techo se queda como está                                                                                                            |
| `flatBedrockFiller`                 | bloque                     | vacío                                                                                    | Lo que sustituye al lecho de roca que se retira. Vacío elige según la dimensión: piedra, netherrack, piedra del End                                                                                                                                       |
| `flatBedrockFillers`                | lista de `dimension=block` | `["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"]` | Un relleno por dimensión, que prevalece sobre `flatBedrockFiller` en las dimensiones nombradas                                                                                                                                                            |
| `flatBedrockBiomeTypes`             | lista                      | vacío                                                                                    | Tipos de bioma en los que aplanar el lecho de roca, junto con flatBedrockBiomes, por etiqueta de bioma como minecraft:is_ocean o por nombre de tipo de 1.12.2 como OCEAN. flatBedrockBiomesAreBlacklist también los abarca                                |
| `flatBedrockRetrogen`               | booleano                   | `false`                                                                                  | `true`: aplana también el lecho de roca de los chunks que ya existen. Cada chunk se procesa una vez y lo recuerda, y no se puede deshacer: el patrón original no se guarda en ningún sitio. `false`: los chunks que ya existen conservan su lecho de roca |
| `flatBedrockRetrogenKey`            | texto                      | `0000`                                                                                   | Cámbiala para que todos los chunks vuelvan a ser aptos para el aplanado del lecho de roca                                                                                                                                                                 |

### Ticks lentos a distancia

*qué hace cada grupo*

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

`control.entities` decide este grupo. El ritmo más lento de las entidades lejos de todos los jugadores.

| Ajuste                | Tipo                 | Por defecto               | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                              |
| --------------------- | -------------------- | ------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | booleano             | `true`                    | `true`: procesa con menos frecuencia las entidades lejos de todos los jugadores. Nunca se deja nada sin procesar, solo se procesa a un ritmo más lento. `false`: cada entidad se procesa a ritmo completo                                                                                                                                                                                                             |
| `slowedKinds`         | lista                | `["items", "experience"]` | Qué tipos reciben menos ticks: items, experience, projectiles, siendo estos últimos flechas, tridentes, bolas de nieve, huevos, pociones, frascos de experiencia y perlas de ender lanzados, y escupitajos de llama. Todo lo que piensa por sí mismo se ralentiza siempre, sin nombrarlo aquí: elige qué hacer a continuación con menos frecuencia, y aun así se mueve en cada tick. Las máquinas nunca se ralentizan |
| `slowDistance`        | entero, de 64 a 4096 | `192`                     | A qué distancia del jugador más cercano, en bloques, se ralentiza un chunk. El juego deja de informar a un jugador de la mayoría de las entidades más allá de 64, así que nada por debajo de eso                                                                                                                                                                                                                      |
| `slowRate`            | entero, de 1 a 20    | `4`                       | Un tick de cada tantos se da a un chunk ralentizado. 1 es no ralentizar en absoluto, 20 es una vez por segundo                                                                                                                                                                                                                                                                                                        |
| `neverSlowed`         | lista                | vacío                     | Entidades que se dejan en paz por lejos que estén, como espaciodenombres:nombre                                                                                                                                                                                                                                                                                                                                       |
| `slowRecheck`         | entero, de 1 a 100   | `20`                      | Cada cuántos ticks se vuelve a calcular la distancia al jugador más cercano. Cada jugador cuenta por sí mismo, así que alguien solo y lejos sigue teniendo su propio espacio tranquilo a su alrededor                                                                                                                                                                                                                 |

### Terreno, reservas y lo que dice el mod

*qué hace cada grupo*

`control.chunks` decide este grupo. El radio de chunks de aparición, la pregeneración, el retrogen y el reinicio, las líneas de bienvenida, la tarjeta de mensajes y los avisos emergentes del juego.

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

| Ajuste                        | Tipo                   | Por defecto                              | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ----------------------------- | ---------------------- | ---------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`                    | booleano               | `false`                                  | `true`: pone al día los chunks existentes con las entradas de worldgen que tengan \"retrogen\": true. `false`: los chunks que ya existen se dejan como están. Los chunks se marcan al generarse en ambos casos, así que ponerlo en `true` más adelante solo afecta a los chunks anteriores al pack                                                                                                                                                                                                                                                                                                                                                            |
| `adoptExistingChunks`         | booleano               | `false`                                  | `true`: trata los chunks que ya existen como si este pack los hubiera generado, marcándolos en lugar de dejarlos para el retrogen. Ponlo en `true` al sustituir un mod que ya generaba el mismo mineral, para que el retrogen nunca lo duplique. Las entradas de worldgen añadidas más tarde siguen aplicándose por retrogen en ellos. `false`: los chunks que ya existen se dejan para el retrogen                                                                                                                                                                                                                                                           |
| `saysCard`                    | booleano               | `false`                                  | `true`: muestra las líneas que dice este mod, la bienvenida, el aviso de creación de terreno que recibe un jugador que se une a mitad de una partida y el final de la partida (el progreso en curso se queda en la barra de acción), y las líneas de amenaza, como una tarjeta en la esquina inferior derecha en lugar de en el chat. La tarjeta se desliza al entrar, permanece ocho segundos y se desvanece, y se muestra también sobre una pantalla abierta. `false`: las líneas se muestran en el chat                                                                                                                                                    |
| `saysIcon`                    | texto                  | vacío                                    | Un ítem dibujado en la tarjeta, p. ej. minecraft:compass. Vacío no dibuja ninguno                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `saysColor`                   | texto                  | vacío                                    | El color de fondo de la tarjeta en hexadecimal, p. ej. 1E2630. Vacío usa un gris pizarra oscuro                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `saysImage`                   | texto                  | vacío                                    | Un PNG de los recursos de cliente del pack estirado sobre la tarjeta como fondo, p. ej. rubyworld:textures/gui/card.png, dibujado sobre el color. Vacío no dibuja ninguno                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `saysBackground`              | booleano               | `true`                                   | `true`: dibuja el panel, el borde y la franja de color de la tarjeta, y el fondo oscuro tras la bienvenida y las notas de espera. `false`: deja solo el texto, que conserva su sombra, y saysImage si hay una definida                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `saysFont`                    | texto                  | vacío                                    | Una fuente para el texto de la tarjeta, nombrada como espaciodenombres:nombre, p. ej. rubyworld:runes para el assets/rubyworld/font/runes.json del pack. Vacío usa la fuente de RDPL                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `toasts`                      | booleano               | `false`                                  | `true`: muestra los avisos emergentes del juego, los pop-ups de la esquina superior derecha para logros, recetas desbloqueadas, consejos del tutorial y avisos del sistema, incluidos los de otros mods. `false`: no muestra ninguno. Surte efecto en el siguiente mundo o servidor al que te unas. Una plantilla de mundo puede listar en su lugar los tipos que mostrar                                                                                                                                                                                                                                                                                     |
| `hiddenToasts`                | lista                  | `["unsecure_server_warning"]`            | Avisos que nunca se muestran, aunque `toasts` muestre su clase. Un aviso del sistema se nombra por su id en minúsculas y cualquier otro por su nombre de clase completo, incluidos los de mods. La lista del servidor llega a cada jugador al entrar, y `unsecure_server_warning` aparece antes de que llegue, así que la lista de cada jugador decide ese. Surte efecto en el siguiente mundo o servidor al que te unas. Una plantilla de mundo establece la misma lista como `hiddenToasts`                                                                                                                                                                 |
| `pregenOnNewWorld`            | entero, de 0 a 8192    | `0`                                      | A qué distancia alrededor del punto de aparición, en chunks, se crea el terreno de un mundo antes de que nadie lo juegue. El juego crea 12 chunks alrededor del punto de aparición por su cuenta, así que 12 es el mínimo y 0 significa ese mínimo y no nada: el terreno que el juego iba a crear de todos modos se adopta e ilumina en una sola pasada organizada en lugar de llegar a cuentagotas. Auméntalo para llegar más lejos que el juego                                                                                                                                                                                                             |
| `pregenToBorder`              | booleano               | `false`                                  | `true`: el terreno de un mundo nuevo se crea hasta su borde del mundo en lugar de un número fijo de chunks, centrado en el borde en lugar de en el punto de aparición. Un mundo cuyo borde nunca se ha acercado no tiene borde al que llegar y se omite. `false`: el terreno se crea un número fijo de chunks alrededor del punto de aparición                                                                                                                                                                                                                                                                                                                |
| `pregenAllDimensions`         | booleano               | `false`                                  | `true`: crea el terreno de todas las dimensiones que contiene el servidor, incluidas las de mods, primero el Overworld y el resto por orden de id, en lugar de solo las de pregenDimensions. Las nombradas en pregenDimensionsWhenEntered siguen quedando para su primer visitante. `false`: solo se crea el terreno de las dimensiones de pregenDimensions                                                                                                                                                                                                                                                                                                   |
| `pregenResume`                | booleano               | `false`                                  | `true`: una ejecución detenida o interrumpida continúa donde se quedó la próxima vez que se cargue el mundo, en lugar de empezar de nuevo. `false`: empieza de nuevo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `pregenChunksInFlight`        | entero, de 1 a 512     | `32`                                     | Cuántos chunks pide a la vez al juego una ejecución de creación de terreno. Más mantiene más ocupados los hilos de generación y el servidor responde peor a quien esté retenido mirando                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `pregenBackup`                | booleano               | `false`                                  | `true`: copia el mundo a una copia de seguridad limpia cuando termina la pregeneración, mientras los jugadores siguen retenidos. La copia es lo que restauraría un reinicio, y una copia cuyos packs ya no coinciden se descarta y se vuelve a hacer. `false`: no se copia ninguna copia de seguridad                                                                                                                                                                                                                                                                                                                                                         |
| `resetClearsEntities`         | booleano               | `true`                                   | `true`: elimina toda entidad que no sea un jugador cuando se reinicia el mapa. `false`: las entidades se quedan en su sitio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `resetClearsScores`           | booleano               | `true`                                   | `true`: devuelve a cero todos los objetivos que guarda el pack cuando se reinicia el mapa, de modo que una nueva partida empiece desde cero. Los equipos en sí se conservan. `false`: las puntuaciones se dejan como están                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `resetClearsInventory`        | booleano               | `false`                                  | `true`: vacía el inventario de cada jugador, armadura y mano secundaria incluidas, cuando se reinicia el mapa. `false`: los inventarios se conservan                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `resetClearsExperience`       | booleano               | `false`                                  | `true`: devuelve la experiencia de cada jugador al nivel cero cuando se reinicia el mapa. `false`: la experiencia se conserva                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `spawnChunkRadius`            | entero, de 0 a 1024    | `128`                                    | A qué distancia del punto de aparición, en bloques, se mantienen cargados los chunks haya o no un jugador allí, redondeado a chunks enteros como (bloques + 8) / 16 en cada dirección, de modo que 128 mantiene 8 chunks en cada dirección. Al iniciarse un mundo, el Overworld prepara un cuadrado 4 chunks más ancho en cada dirección antes de que el servidor esté listo, 25 por 25 chunks con 128. 0 no prepara ni mantiene ninguno, así que la zona de aparición se descarga como cualquier otra. RDPL mantiene los chunks con sus propios tickets, así que en 1.21.1 la regla de juego spawnChunkRadius no hace nada mientras esta clave esté en vigor |
| `spawnChunkRadii`             | lista                  | vacío                                    | Un radio para el Overworld escrito como dimensión=bloques, como en minecraft:overworld=64, que prevalece sobre spawnChunkRadius. Solo el Overworld tiene chunks de aparición, así que una entrada para cualquier otra dimensión no cambia nada                                                                                                                                                                                                                                                                                                                                                                                                                |
| `welcomeSays`                 | lista                  | `[WELCOME]`                              | Líneas de bienvenida, mostradas en verde en cada inicio de sesión y tras la pregeneración. Una entrada simple es la línea para todas partes; una entrada dimensión=mensaje la sustituye para esa dimensión y además saluda a cada llegada allí, p. ej. minecraft:the_nether=Welcome to the Nether!. Un mensaje vacío tras el = silencia esa dimensión; una lista vacía no muestra nada. Con este valor por defecto habla en el idioma de cada jugador                                                                                                                                                                                                         |
| `pregenBorderLimit`           | entero, de 1 a 1875000 | `8192`                                   | Lo más lejos que puede llegar un borde, en chunks en cada dirección, antes de que se rechace crear terreno hasta él. Está para evitar que un error se ejecute durante semanas, no para subirlo, y un pack no puede modificarlo. Un cuadrado de 8192 contiene 268 millones de chunks **Solo configuración.**                                                                                                                                                                                                                                                                                                                                                   |
| `pregenDimensions`            | lista                  | `["minecraft:overworld"]`                | En qué dimensiones se crea el terreno de un mundo nuevo, por id, en el orden indicado, una tras otra                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `pregenDimensionsWhenEntered` | lista                  | vacío                                    | Dimensiones cuyo terreno no se crea de antemano sino la primera vez que alguien pone un pie en ellas, con el mismo alcance, reteniendo a todos del mismo modo hasta que termina. Una nombrada aquí y en pregenDimensions simplemente se crea de antemano                                                                                                                                                                                                                                                                                                                                                                                                      |
| `pregenRunningSays`           | texto                  | `World pregeneration running, %d%% done` | El mensaje de progreso que ven los jugadores mientras se genera el mundo, donde %d es el porcentaje y un segundo %s la dimensión. Vacío no les dice nada. Con este valor por defecto habla en el idioma de cada jugador                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `pregenFinishedSays`          | texto                  | `World pregeneration finished`           | El mensaje que ven los jugadores cuando termina la generación. Vacío no les dice nada. Con este valor por defecto habla en el idioma de cada jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `pregenStoppedSays`           | texto                  | `World pregeneration stopped`            | El mensaje que ven los jugadores cuando la generación se detiene antes de tiempo. Vacío no les dice nada. Con este valor por defecto habla en el idioma de cada jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `pregenSpectatingSays`        | texto                  | `Spectating until the world is ready`    | El mensaje en mitad de la pantalla que ven los jugadores mientras están retenidos en espectador durante la generación del mundo. Vacío no muestra nada. Con este valor por defecto habla en el idioma de cada jugador                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `pregenLogo`                  | texto                  | `center`                                 | Dónde se sitúa el logotipo cuando termina la pregeneración: left, center o right, encima del texto de mitad de pantalla. Siempre se muestra; una palabra desconocida se lee como center                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `pregenBackupSays`            | texto                  | `Pack requested world backup`            | El mensaje en mitad de la pantalla que ven los jugadores mientras se copia esa copia de seguridad. Vacío no muestra nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `resetSays`                   | texto                  | `Pack requested map reset`               | La línea en mitad de la pantalla que se muestra a los jugadores mientras /rdpl reset restablece el mapa. Vacío reinicia en silencio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `resetSendsTo`                | texto                  | `spawn`                                  | Adónde se lleva a los jugadores tras un reinicio: spawn, una posición como x,y,z, o dimensión:x,y,z para enviarlos a otro mundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `resetRuns`                   | texto                  | vacío                                    | Una función que se ejecuta después de que un reinicio haya limpiado el mapa, nombrada espaciodenombres:ruta. Vacío no ejecuta nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |

### Mundo vacío

*qué hace cada grupo*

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

`control.voidWorld` decide este grupo. La generación de mundos vacíos y su plataforma.

| Ajuste                            | Tipo                    | Por defecto               | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| --------------------------------- | ----------------------- | ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | booleano                | `false`                   | `true`: genera las dimensiones listadas como espacio vacío con una plataforma en el punto de aparición y nada vivo, mediante el preajuste generado para las tres vanilla y mediante los archivos de dimensión propios de un pack; cualquier otra dimensión listada se vacía a medida que se crea su terreno. La elección se guarda con el mundo cuando se crea, así que ponerlo en `true` o en `false` más tarde deja un mundo existente como estaba. `false`: las dimensiones listadas se generan con normalidad |
| `voidWorldDimensions`             | lista                   | `["minecraft:overworld"]` | Qué dimensiones se hacen vacías, por id. Vacío significa ninguna, o todas las dimensiones cuando `voidWorldDimensionsAreBlacklist` es `true`. Una dimensión que otro mod define en un archivo de dimensión también funciona por id, mediante una sustitución generada de ese archivo; una creada en código registra una advertencia y se deja como está                                                                                                                                                           |
| `voidWorldDimensionsAreBlacklist` | booleano                | `false`                   | `true`: las dimensiones listadas son las que se dejan en paz. `false`: solo se ven afectadas las dimensiones listadas                                                                                                                                                                                                                                                                                                                                                                                             |
| `voidPlatformBlock`               | bloque                  | `minecraft:stone`         | De qué está hecha la plataforma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `voidPlatformHeight`              | entero, de -2032 a 2031 | `64`                      | La y a la que se sitúa la plataforma del mundo vacío                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `voidPlatformSize`                | entero, 1 o más         | `9`                       | Qué ancho tiene la plataforma, redondeado hacia abajo a un número impar para que quede centrada en el punto de aparición                                                                                                                                                                                                                                                                                                                                                                                          |
| `voidWorld`                       | texto                   | `default`                 | Generación de mundos vacíos y su plataforma [default\|global\|off]                                                                                                                                                                                                                                                                                                                                                                                                                                                |

### El dragón

*qué hace cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| Ajuste        | Tipo     | Por defecto | Qué hace                                                                                                                                                                                                                              |
| ------------- | -------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | booleano | `true`      | `true`: ocurre todo el conjunto: el dragón, su barra, los cristales, la fuente sobre la que se alza y la reaparición que iniciaría un jugador con cristales del End. `false`: no ocurre nada de ello. Pertenece al grupo `structures` |

`dragonFight` pertenece al grupo `structures` y decide si ocurre todo el conjunto o no: el dragón, su barra, los cristales, la fuente sobre la que se alza y la reaparición que iniciaría un jugador con cristales del End. Un End vaciado lo omite salvo que un pack lo pida, y un End normal lo tiene salvo que un pack diga lo contrario, así que conviene definir `dragonFight` en un sentido o en otro.

[Contenido](../../HOWTO.md#español) · [← Anterior](08-game-modes.md) · [Siguiente →](09-control-2.md)
