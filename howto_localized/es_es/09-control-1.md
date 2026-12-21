[Contenido](../../HOWTO.md#español) · [← Anterior](08-game-modes.md) · [Siguiente →](09-control-2.md)

# Control

## Scripts

Un script se ejecuta solo cuando un JSON del pack lo nombra, ya sea con `scriptFile` (un archivo `.js` del pack) o con `script` (JavaScript escrito en línea en el JSON). Un archivo `.js` que ningún JSON nombra nunca se ejecuta. Los scripts son JavaScript ES6, que se ejecutan en modo interpretado con el motor Rhino incluido en el mod. Esta sección empieza con un recorrido por un script que funciona. La referencia viene después: los eventos, el objeto `rdpl`, los valores que recibe un script, qué características de JavaScript funcionan y dónde van los errores.

### Activar los scripts

Un pack con una entrada válida en un archivo `scripts/events/*.json` ejecuta sus scripts en cuanto el pack carga, y `/rdplserver reload` los vuelve a cargar. Ninguna opción de configuración desactiva los scripts de evento, los de ítems ni `rdpl`, y el log nunca dice que un script se omitió porque los scripts están desactivados.

Los scripts de registro son la excepción. Se ejecutan mientras carga el juego, así que la categoría `content` necesita `load` activado (el valor por defecto) y `vanillaClients` desactivado (el valor por defecto). Si cualquiera de los dos cambia, los scripts de registro nunca se ejecutan y el log no dice nada. Con ambos valores por defecto, una entrada cuyo registro no proporciona ningún mod se anota como `no mod provides the registry '<name>', ignoring it`.

Así que un script instalado que no hace nada no fue desactivado. Revisa el JSON del pack y el log en su lugar (mira [Dónde van los errores](#dónde-van-los-errores)).

### Tu primer script

Este pack informa de lo que tenía un cofre. Cuando un jugador rompe un cofre, la barra de acción muestra cuántos lingotes de oro había dentro. El pack es un zip en `rdploader/`, con esta estructura:

```
ShrineScripts.zip
  pack.mcmeta
  assets/shrine/scripts/events/break_chest.json
  assets/shrine/scripts/chest_broken.js
```

`pack.mcmeta` es el de siempre:

```json
{
  "pack": {
    "pack_format": 3,
    "description": "My first script"
  }
}
```

`assets/shrine/scripts/events/break_chest.json` nombra el evento, lo filtra a cofres y apunta al archivo del script:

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

El script recibe `pos` (la posición del bloque roto) y `rdpl` porque `block_break` los proporciona, como indica la tabla de tipos de evento. `rdpl.world.scanAt` cuenta los lingotes de oro del contenedor en esa posición, y `rdpl.actionbar` muestra el texto al jugador que rompió el bloque.

Para probarlo:

1. Pon el zip en `rdploader/` e inicia un mundo, o ejecuta `/rdplserver reload` en un mundo que ya esté en marcha.
2. Coloca un cofre, mete algunos lingotes de oro y rómpelo.
3. La barra de acción muestra `Chest held 3 gold ingots, item handler: true`, con tu propio recuento.

Si no pasa nada, abre `logs/rdpl.log` en la carpeta del juego. El log indica el archivo y omite la entrada cuando tiene una errata en una clave, un evento desconocido o un `scriptFile` que no empieza por `scripts/` y no acaba en `.js`. Un script que lanza un error se anota como `Script shrine:scripts/chest_broken.js failed: ...` con el número de línea.

### Más ejemplos

Todos estos están en el pack RDPLExampleScripts, bajo `assets/shrine/`, salvo los dos últimos.

Un `script` en línea guarda un script corto en el JSON, sin archivo `.js`. Si el último valor del script es la cadena `'cancel'`, el evento se cancela. Esta entrada cancela un golpe a una oveja cuando el jugador sostiene un palo, y pone el palo en enfriamiento durante dos segundos:

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

Cada ejecución empieza con variables nuevas, así que un script que necesite recordar algo lo guarda con `rdpl.data()`. `scripts/login.js`, ejecutado por una entrada `player_login`, cuenta las visitas de un jugador:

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

`rdpl.memory()` es el otro lugar para guardar algo entre ejecuciones, y el único que comparten los scripts. Devuelve un mapa único para todo el servidor que cada script lee y escribe con `get(key)`, `set(key, value)`, `has(key)`, `remove(key)` y `keys()`. A diferencia de `rdpl.data()`, guarda cualquier valor tal como se le da, incluida una función, para que un script pueda guardar una función auxiliar y otro pueda llamarla. Nunca se guarda: `/rdplserver reload` y el cierre del servidor lo vacían, así que un script que encuentre una clave que falta vuelve a asignarla.

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName()));
```

Un pack que solo quiere entregar ítems a un jugador al entrar no necesita ninguna entrada de evento. Un archivo en `starting_items/` da sus ítems cuando un jugador inicia sesión:

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| Clave   | Tipo     | Por defecto | Significado                                                                                                                                                |
| ------- | -------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `items` | lista    | ninguno     | Las pilas que dar. Cada entrada tiene un `item` (como `minecraft:bread`, con meta o NBT como en otros sitios) y un `count` de 1 o más, por defecto 1       |
| `once`  | booleano | `true`      | `true`: cada jugador recibe los ítems en el primer inicio de sesión después de que aparezca el archivo, y nunca más. `false`: cada inicio de sesión los da |

La marca de una sola vez se guarda por jugador bajo el nombre del pack y del archivo, así que un archivo añadido después da sus ítems a los jugadores que ya entraron. Lo que no cabe en el inventario cae a los pies del jugador. Una entrada sin ítem o con un ítem desconocido se registra en el log con el nombre del archivo y la entrada, y se omite.

`rdpl.schedule` ejecuta una función más tarde. `scripts/altar_placed.js` se ejecuta cuando un jugador coloca un bloque de oro en el Overworld. Lee y escribe los datos del mundo, los del jugador y los de un equipo, invoca una oveja y muestra un segundo mensaje en la barra de acción cinco segundos después:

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

Un script `loot_drop` cambia lo que suelta un mob a través de `drops`. Este quita la carne podrida del botín de un zombi y añade una esmeralda:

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

El bucle cuenta hacia atrás para que quitar una pila no desplace los índices de las pilas que aún le quedan por revisar.

Un script `loot_roll` funciona sobre el resultado de cualquier tabla de botín, no solo la de un mob. Este añade una esmeralda a cada tirada de la tabla de cofre de un pack:

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "script": "drops.add('minecraft:emerald', 1);"
}
```

Un script de registro añade un ítem mientras carga el juego. Su entrada va en `scripts/registries/`, no en `scripts/events/`:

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

El nombre debe usar el namespace propio del pack, aquí `shrine`. El ítem aún necesita un modelo, una textura y una entrada de lang para verse bien en el juego.

### Qué JavaScript funciona

El motor es Rhino en el nivel de lenguaje ES6, en modo interpretado. Esto funciona:

- `var`, `let` y `const`, con `let` y `const` limitados a su bloque
- funciones flecha, parámetros por defecto, y el spread y el rest `...`
- cadenas de plantilla, como `` `Visit ${visits}` ``
- desestructuración de arrays y objetos, en declaraciones y en parámetros
- `for...of`, generadores con `function*` y `Symbol`
- `Map`, `Set`, `WeakMap` y `WeakSet`
- `JSON.parse` y `JSON.stringify`, y `Math`, incluido el operador `**`
- `??`, `??=` y `?.`
- métodos de cadena como `includes`, `startsWith`, `repeat` y `at`, métodos de array como `includes`, `at` y `flatMap`, y `Object.assign` y `Object.fromEntries`

Esto no funciona:

- `class`. El analizador la rechaza como palabra reservada, así que un script que la usa no compila. Usa una función y un objeto en su lugar.
- `async` y `await`, y `import` y `export`.
- `Packages` en cualquier script. Usa `java(className)` en su lugar (mira [Qué puede alcanzar un script](#qué-puede-alcanzar-un-script)).
- Nombres de navegador o de Node como `console`, `setTimeout` y `require`. No existen en un script. Usa `rdpl.schedule` para esperar y el log para informar.

Cada ejecución empieza con variables nuevas: un `var` fijado en una ejecución desaparece en la siguiente. Guarda lo que deba durar en `rdpl.data()`. Una ejecución se detiene tras unos 50 ms (mira [Límites](#límites)), y una pila de llamadas de más de 200 niveles falla.

### Los valores que recibe un script

Cada evento proporciona a un script sus propios valores (mira la tabla de tipos de evento). Son los objetos del propio juego, así que un script llama a los nombres de método MCP de 1.12.2, como `pos.getX()` y `player.getName()`. RDPL asigna los nombres MCP legibles a los miembros ofuscados del juego, así que un método que las tablas de abajo no listan sigue funcionando si tiene un nombre MCP legible. Un script de evento no puede llamar a un método que recibe un tipo del juego como argumento, como un `DamageSource`, porque no puede construirlo.

```js
var below = pos.down();
var id = String(state.getBlock().getRegistryName());
if (id === "minecraft:gold_block" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos` (una posición de bloque):

| Miembro                                  | Qué devuelve                                  |
| ---------------------------------------- | --------------------------------------------- |
| `getX()`, `getY()`, `getZ()`             | Las coordenadas, como números                 |
| `up()`, `down()`                         | La posición un bloque por encima o por debajo |
| `north()`, `south()`, `east()`, `west()` | La posición un bloque hacia ese lado          |
| `add(x, y, z)`                           | La posición desplazada esa cantidad           |

`state` (un estado de bloque):

| Miembro                        | Qué devuelve                                  |
| ------------------------------ | --------------------------------------------- |
| `getBlock()`                   | El bloque                                     |
| `getBlock().getRegistryName()` | El id del bloque, como `minecraft:gold_block` |
| `getMaterial()`                | El material del bloque                        |
| `isFullCube()`                 | Verdadero para un cubo completo               |

`entity` y `player` (un jugador es una entidad con más):

| Miembro                                      | Qué devuelve                                                 |
| -------------------------------------------- | ------------------------------------------------------------ |
| `getName()`                                  | El nombre del jugador, o el del mob                          |
| `getEntityId()`, `getUniqueID()`             | El id numérico, y el UUID (llama a `toString()` sobre él)    |
| `getPosition()`                              | La posición de bloque en la que está                         |
| `posX`, `posY`, `posZ`                       | Su posición exacta, como campos                              |
| `isDead`                                     | Verdadero cuando ha sido eliminado                           |
| `isBurning()`, `isSneaking()`, `isInWater()` | Verdadero mientras arde, está agachado o en el agua          |
| `getHealth()`, `getMaxHealth()`              | La vida de una entidad viva, de un mob o de un jugador       |
| `setHealth(value)`                           | Fija la vida de una entidad viva                             |
| `getHeldItemMainhand()`                      | La pila de la mano principal                                 |
| `getEntityWorld()`                           | El mundo en el que está                                      |
| `getDisplayName()` (jugador)                 | El nombre tal como se muestra en el chat                     |
| `getFoodStats().getFoodLevel()` (jugador)    | El valor de hambre del jugador                               |
| `isCreative()` (jugador)                     | Verdadero en modo creativo                                   |
| `addExperienceLevel(n)` (jugador)            | Da al jugador n niveles de experiencia                       |
| `getTags()` (jugador)                        | Las etiquetas del jugador, incluidas las que fija `addStage` |

Una pila de ítems, como `player.getHeldItemMainhand()` o `drops.stack(0)`, tiene estos métodos: `getCount()` devuelve el número de ítems, `isEmpty()` es verdadero para una pila vacía, `getItem().getRegistryName()` devuelve el id del ítem, y `getDisplayName()` devuelve su nombre.

Valores simples:

| Nombre       | En eventos                                            | Qué es                                                                                                                                                                       |
| ------------ | ----------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`, `loot_drop`                            | La entidad que causó el daño, o `null` en caso de caída, fuego y daños similares. Comprueba si es `null` antes de usarlo                                                     |
| `damageType` | `entity_hurt`, `loot_drop`                            | Texto, como `player`, `mob`, `fall`, `lava` o `drown`                                                                                                                        |
| `amount`     | `entity_hurt`                                         | El daño, como número                                                                                                                                                         |
| `from`, `to` | `dimension_change`, `entity_travel`, `portway_travel` | Números de dimensión: `0` para el Overworld, `-1` para el Nether, `1` para el End. Para `portway_travel` son los ids de bloque del portway, y `from` está vacío para un ítem |
| `from`, `to` | `entity_phase`                                        | Números de fase, `0` para la base y `1` para la primera fase                                                                                                                 |
| `tick`       | `server_tick`, `entity_tick`                          | La hora del mundo: para `server_tick`, la del Overworld                                                                                                                      |
| `event`      | `mod_event`                                           | El objeto del evento de la clase indicada en `class`; sus métodos legibles funcionan                                                                                         |
| `drops`      | `loot_drop`, `loot_roll`, `block_break`               | La lista de ítems que se sueltan, mira debajo de la tabla de tipos de evento                                                                                                 |
| `hurt`       | `entity_hurt`                                         | El objeto de daño, mira debajo de la tabla de tipos de evento                                                                                                                |
| `swept`      | `map_reset`                                           | El número de entidades que quitó el reinicio                                                                                                                                 |
| `gate`       | `gate_open`, `gate_unlock`, `gate_refused`            | La clave de la puerta                                                                                                                                                        |
| `portal`     | `portal_lit`, `portal_travel`                         | El id del bloque de portal                                                                                                                                                   |
| `portway`    | `portway_activate`, `portway_travel`                  | El id de bloque del portway                                                                                                                                                  |
| `network`    | `portway_activate`, `portway_travel`                  | La red del portway                                                                                                                                                           |
| `container`  | `container_open`                                      | El id de bloque del contenedor                                                                                                                                               |
| `board`      | `board_move`, `board_end`                             | El nombre del tablero, tal como lo fijó `game board start`                                                                                                                   |
| `game`       | `board_move`, `board_end`                             | El nombre del archivo del juego, como `chess`                                                                                                                                |
| `side`       | `board_move`                                          | El nombre del bando que se movió                                                                                                                                             |
| `piece`      | `board_move`                                          | El nombre de la pieza que se movió                                                                                                                                           |
| `winner`     | `board_end`                                           | El nombre del bando ganador, o `draw`                                                                                                                                        |
| `reason`     | `board_end`                                           | Cómo terminó la partida, como `checkmate`, `resign` o `time`                                                                                                                 |
| `table`      | `loot_roll`                                           | El id de la tabla de botín que se tiró, como `minecraft:chests/simple_dungeon`                                                                                               |
| `targetType` | `loot_roll`                                           | A qué corresponde la tabla: `chest`, `block`, `entity`, `fishing` u `other`, tomado del inicio de su ruta                                                                    |
| `card`       | `card_show`                                           | La clave de la regla de la carta                                                                                                                                             |
| `dimension`  | `entity_tick`                                         | El número de dimensión en la que está la entidad, `0` para el Overworld                                                                                                      |
| `shooter`    | `projectile_hit`                                      | La entidad que disparó el proyectil, o `null` cuando no tiene ninguna                                                                                                        |
| `target`     | `projectile_hit`                                      | La entidad que alcanzó el proyectil, o `null` cuando golpeó un bloque                                                                                                        |
| `hit`        | `projectile_hit`                                      | `"entity"` o `"block"`, lo que alcanzó el proyectil                                                                                                                          |
| `facing`     | `block_interact`, scripts de ítem                     | La cara como texto: `down`, `up`, `north`, `south`, `west` o `east`                                                                                                          |

`rdpl.level` es el mundo del servidor. `rdpl.level.getBlockState(pos)` devuelve un estado de bloque, `rdpl.level.getTotalWorldTime()` devuelve la hora del mundo, y `rdpl.level.getMoonPhase()` devuelve la fase lunar de 0 a 7, `0` la luna llena y `4` la luna nueva, los mismos números que usa `moonPhases` en las condiciones de aparición.

### Dónde van los errores

Cada mensaje de un script va a `logs/rdpl.log` en la carpeta del juego. Un script que falla nunca tumba el juego ni detiene los demás scripts. En las líneas del log, `<name>` es `<namespace>:<path>` para un archivo, como `shrine:scripts/chest_broken.js`, y `<entry file id>#<number>` para un script en línea.

| Caso                                                | Línea                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| --------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Archivo nombrado pero que falta                     | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| Error de compilación (una errata, `class`)          | `Script <name> did not compile: <message>`, y el script se omite hasta la próxima recarga                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| Error en ejecución                                  | `Script <name> failed: <message>`, seguido de la pila del script con números de línea                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| Pasado el límite de tiempo                          | `Script <name> took longer than 50 ms, stopped`, con 50 ms salvo que `timeLimitMs` indique otra cosa, y 5 ms para un script de cliente                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| Desactivado                                         | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`, anotado cuando un script falla o supera el límite de tiempo tres veces seguidas. Una ejecución limpia reinicia la cuenta. `<side>` es `server` o `client`. En el servidor, el ajuste `disableOnError` indica qué tipos hacen esto: vacío significa todos los tipos salvo `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` y `player_login`. Un script de cliente siempre lo hace, y solo se anota en el log |
| Clase de Java que falta                             | `Script <name> failed: The class <name> was not found`, cuando `java(className)` nombra una clase que no existe                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| Clase no disponible en este lado                    | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`, cuando la clase nombra otra clase que un servidor dedicado no tiene, como código solo de cliente                                                                                                                                                                                                                                                                                                                                                             |
| No es una interfaz                                  | `Script <name> failed: rdpl.implement: <interface> is not an interface`, cuando `rdpl.implement` nombra una clase que no es una interfaz                                                                                                                                                                                                                                                                                                                                                                                                                                |
| Falta la interfaz                                   | `Script <name> failed: rdpl.implement: the interface <interface> was not found`, cuando `rdpl.implement` nombra una clase que no existe                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| Método implementado sin función                     | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`, cuando una llamada llega a un método que la tabla no tiene y la interfaz no tiene valor por defecto para él                                                                                                                                                                                                                                                                                                                                      |
| Método implementado fuera del hilo del servidor     | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`, y la llamada devuelve el valor cero                                                                                                                                                                                                                                                                                                                                                                                                                   |
| Método implementado devuelve un tipo incorrecto     | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`, y la llamada devuelve el valor cero                                                                                                                                                                                                                                                                                                                                                                                                                      |
| Falla una función programada                        | `Script scheduled function of <name> took longer than 50 ms, stopped`, o `Script scheduled function of <name> failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| Demasiadas funciones programadas                    | `Script scheduler: too many scheduled script functions, dropped`, anotado una sola vez. Después `rdpl.schedule` descarta más funciones sin línea en el log hasta que la cola se vacíe                                                                                                                                                                                                                                                                                                                                                                                   |
| Un script tiene demasiadas funciones programadas    | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`, anotado una vez por script hasta que la cola se vacíe. `N` es `maxScheduledPerScript`, y las siguientes se descartan sin línea en el log                                                                                                                                                                                                                                                                                                                                                   |
| Sobre el presupuesto del tick                       | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`, anotado una vez por tick. `N` es `tickBudgetMs`. Una ejecución de script que empezaría después de eso se omite hasta el siguiente tick, y las funciones programadas vencidas esperan en la cola                                                                                                                                                                                                                                                                                         |
| Más allá de `errorLogLimit`                         | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`, una vez por script, en el primer error después de `N`. `N` es `errorLogLimit`                                                                                                                                                                                                                                                                                                                                                                                             |
| Un script `when` falla o supera el límite de tiempo | `Entry <id> is held back: its when script <name> failed` para las reglas de fabricación, o `The when script <name> failed, so the entry it gates is held back` para cartas, zonas y eventos. La entrada se omite y el resto del pack se ejecuta                                                                                                                                                                                                                                                                                                                         |
| La entrada no carga                                 | `<file id>: <reason>, ignoring it`, con las razones listadas bajo las tablas de eventos y de registros                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |

Un script que no compiló queda omitido hasta `/rdplserver reload`, así que corrige el archivo y recarga. Usar `Packages` en un script no es un rechazo. El nombre no existe allí, así que el log muestra `Script <name> failed:` con un error de referencia para él.

### Eventos de script

`<namespace>/scripts/events/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Cada archivo es una entrada: el evento a escuchar, un filtro opcional y el script que se ejecuta cuando el evento se dispara.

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

| Clave        | Obligatorio      | Valor             | Por defecto                                  | Qué hace                                                                                                                                                                                                                                                                                          |
| ------------ | ---------------- | ----------------- | -------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | no               | lista de cadenas  | ninguno                                      | Ids de mods, espacios de nombres de packs u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                                                                            |
| `event`      | sí               | un tipo de evento | ninguno                                      | El evento a escuchar, de la tabla de abajo                                                                                                                                                                                                                                                        |
| `every`      | no               | entero en ticks   | `1`; `20` para `player_tick` y `server_tick` | Se ejecuta solo en los ticks en que la hora del mundo es múltiplo de este valor. Se comprueba antes de ejecutar el script. Un valor por debajo de 1 se registra en el log y la entrada se omite                                                                                                   |
| `filter`     | no               | objeto            | todos                                        | Ejecuta el script solo para los eventos que coinciden. Se comprueba antes de ejecutar el script; mira las claves de filtro de abajo                                                                                                                                                               |
| `script`     | no               | texto             | ninguno                                      | JavaScript en línea que se ejecuta                                                                                                                                                                                                                                                                |
| `scriptFile` | no               | ruta              | ninguno                                      | Una ruta bajo `scripts/` del mismo espacio de nombres, que termina en `.js`                                                                                                                                                                                                                       |
| `class`      | solo `mod_event` | texto             | ninguno                                      | El nombre completo de la clase de evento que escucha una entrada `mod_event`. Mira abajo                                                                                                                                                                                                          |
| `bus`        | solo `mod_event` | texto             | `forge`                                      | El bus de eventos en el que se publica la clase: `forge`, `terrain_gen` u `ore_gen`. Mira abajo                                                                                                                                                                                                   |
| `subclasses` | solo `mod_event` | booleano          | `false`                                      | `true` hace que la entrada también se ejecute para cada clase de evento que extiende `class`                                                                                                                                                                                                      |
| `hook`       | solo `mod_event` | objeto            | ninguno                                      | Escucha a través de un método de otro mod en lugar de un evento de Forge. Ocupa el lugar de `class`; mira Hooks fuera del bus del cargador más abajo                                                                                                                                              |
| `when`       | no               | objeto            | ninguno                                      | Las condiciones que debe cumplir cada una, como el `when` de un diálogo: `advancement`, `dimension`, `scoreAtLeast` con `objective`, `team`, `data`, `gate` y el resto. Se comprueba para el jugador del evento; un evento sin jugador nunca pasa un `when`                                       |
| `runs`       | no               | texto             | ninguno                                      | Se inicia para el jugador: `mypack:name` ejecuta una función, `card:<id>` muestra una carta, `dialog:<id>` abre un diálogo, `command:<line>` ejecuta un comando, también uno del pack. Sin jugador, una función se ejecuta en la posición del evento; una carta o un diálogo se rechaza al cargar |
| `cancel`     | no               | booleano          | `false`                                      | Detiene el evento donde puede detenerse. Se indica para cada evento abajo; en uno que no puede detenerse se registra y se ignora                                                                                                                                                                  |
| `deny`       | no               | texto             | ninguno                                      | Se muestra al jugador cuando `when` falla, como una línea de la barra de mensajes, o una carta como `card:<id>`. Se muestra como mucho cada dos segundos por entrada                                                                                                                              |

Una entrada con `script` y `scriptFile` a la vez se omite y se registra como error. Una entrada necesita al menos uno de `runs`, `cancel` y un script; si no, se omite y se registra. Cuando `when` falla, se omiten `runs`, `cancel` y el script. Un script `when` que falla, supera el límite de tiempo o no compila cuenta como falso, así que la entrada se omite del mismo modo y el log lo nombra.

Una entrada `detector_change`, en `assets/<namespace>/scripts/events/`:

```json
{
  "event": "detector_change",
  "filter": { "detector": "gate_sensor", "dimension": "overworld" },
  "runs": "function mypack:gate_toggled"
}
```

Claves de filtro:

| Clave         | Valor                                            | Coincide con                                                                                                                                                                 |
| ------------- | ------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`   | id de dimensión, o una lista de ellos            | La dimensión en la que ocurre el evento                                                                                                                                      |
| `block`       | id de bloque, o una forma `#`                    | El bloque colocado o roto                                                                                                                                                    |
| `detector`    | nombre de detector, o una lista de ellos         | El nombre `detector` del bloque que cambió                                                                                                                                   |
| `entity`      | id de entidad                                    | La entidad a la que se refiere el evento                                                                                                                                     |
| `item`        | id de ítem, o una forma `#`                      | El ítem en la mano principal del jugador, del atacante o de quien coloca el bloque, mira abajo                                                                               |
| `biomes`      | nombre de bioma, o una lista de ellos            | El bioma en la posición del evento, nombrado igual que en `biomes` de una regla de tarjeta                                                                                   |
| `raid`        | id de incursión, o una lista de ellos            | La incursión a la que se refiere el evento, para `raid_start`, `raid_wave` y `raid_end`. Un nombre sin espacio de nombres toma el espacio de nombres del archivo del paquete |
| `caveRegions` | clave de región de cueva, o una lista de ellas   | La región de cueva en la posición del evento. Una clave sin espacio de nombres toma el espacio de nombres del archivo del paquete                                            |
| `game`        | nombre de archivo de juego, o una lista de ellos | El juego de mesa al que se refiere el evento, para `board_move` y `board_end`, con el nombre del archivo de juego, como `chess`                                              |
| `command`     | nombre de comando                                | El nombre del comando, para `command_run`                                                                                                                                    |
| `advancement` | id de logro                                      | El id del logro, para `advancement`                                                                                                                                          |
| `button`      | `left` o `right`                                 | El botón del ratón, para `block_click`                                                                                                                                       |
| `keybind`     | id de tecla, como `mypack:board`                 | El id de la tecla pulsada, para `key_press`. Mira Archivos de teclas                                                                                                         |
| `stage`       | nombre de fase o lista                           | La fase que cambió, para `stage_change`                                                                                                                                      |
| `change`      | `added` o `removed`                              | Si la fase se añadió o se quitó, para `stage_change`                                                                                                                         |

Un evento que no tiene bloque nunca coincide con un filtro `block`, así que una entrada `entity_hurt`, `entity_spawn`, `entity_despawn` o `player_login` con una clave `block` nunca se ejecuta.

El filtro `item` comprueba estas manos:

- `entity_hurt`: la mano principal del atacante, que puede ser un mob.
- `block_break` y `player_login`: la mano principal del jugador.
- `block_place`: la mano con la que el jugador colocó el bloque. Cuando quien coloca no es un jugador, la mano principal de quien coloca.
- `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss` y `trade`: la pila de la que trata el evento, la que se usó, creó, recogió, tiró o recibió en el intercambio. `block_harvest` y `weight_tier`: la mano principal del jugador.

Cada tipo de evento recibe `pos`, `entity`, `player` e `item` además de los valores de abajo, así que un script nunca necesita saber para qué evento se ejecuta. `pos` es la posición del evento (el origen del mundo en `server_tick` y `map_reset`). `entity` es la entidad a la que se refiere el evento, o `null`. `player` es esa entidad cuando es un jugador; si no, el jugador detrás del evento, como el atacante o el que mató, o `null`. `item` es la pila que comprueba el filtro `item`, que está vacía cuando no hay ninguna. Los valores de abajo son los que un evento añade o nombra por sí mismo. Un `mod_event` recibe los mismos cuatro de su evento.

Tipos de evento:

| Evento               | Cuándo se dispara                                                                                                                                                                                                                                                                               | Valores que recibe el script                                                                                                                                         | `"cancel"` funciona                     |
| -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------- |
| `block_place`        | Se coloca un bloque                                                                                                                                                                                                                                                                             | `rdpl`, `pos`, `state`, `entity` (quien lo coloca)                                                                                                                   | Sí                                      |
| `block_break`        | Un jugador rompe un bloque                                                                                                                                                                                                                                                                      | `rdpl`, `pos`, `state`, `player`                                                                                                                                     | Sí                                      |
| `entity_hurt`        | Cualquier entidad viva, incluidos los jugadores, está a punto de recibir daño. No se dispara para una entidad que es invulnerable a ese daño, que ya está muerta o que es resistente al fuego ante daño de fuego                                                                                | `rdpl`, `entity`, `attacker`, `damageType`, `amount`                                                                                                                 | Sí                                      |
| `entity_spawn`       | Un mob entra al mundo por primera vez. Los jugadores no disparan este evento                                                                                                                                                                                                                    | `rdpl`, `entity`                                                                                                                                                     | Sí, y la entidad nunca aparece          |
| `entity_despawn`     | Un mob desaparece, o el retiro temporal de una variante de entidad la quita                                                                                                                                                                                                                     | `rdpl`, `entity`                                                                                                                                                     | No                                      |
| `player_login`       | Un jugador se une                                                                                                                                                                                                                                                                               | `rdpl`, `player`                                                                                                                                                     | No                                      |
| `player_tick`        | Cada `every` ticks, para cada jugador, tras el tick                                                                                                                                                                                                                                             | `rdpl`, `player`, `pos`                                                                                                                                              | No                                      |
| `server_tick`        | Cada `every` ticks, una vez, tras el tick                                                                                                                                                                                                                                                       | `rdpl` (el Overworld), `tick` (la hora del mundo)                                                                                                                    | No                                      |
| `dimension_change`   | Un jugador ha llegado a otra dimensión                                                                                                                                                                                                                                                          | `rdpl`, `player`, `from`, `to` (números de dimensión)                                                                                                                | No                                      |
| `loot_drop`          | Un mob ha muerto y sus objetos están a punto de aparecer (`"cancel"` los borra)                                                                                                                                                                                                                 | `rdpl`, `entity`, `attacker`, `damageType`, `drops`                                                                                                                  | No                                      |
| `loot_roll`          | Se ha tirado una tabla de botín y sus drops están a punto de aparecer: un cofre, un bloque, un mob o una pesca. `"cancel"` los borra                                                                                                                                                            | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                                                    | Sí, y borra los drops                   |
| `entity_travel`      | Una entidad está a punto de ir a otra dimensión                                                                                                                                                                                                                                                 | `rdpl`, `entity`, `from`, `to` (números de dimensión)                                                                                                                | Sí, y la entidad se queda donde está    |
| `rocket_launch`      | Un cohete (Galacticraft, Extra Planets o GalaxySpace) despega hacia el espacio: desde un controlador de lanzamiento tras pasar sus comprobaciones y la de nivel (`"cancel"` lo hace volver), o hacia el mapa de planetas (`to` es su dimensión actual, cancel se ignora)                        | `rdpl`, `entity` (el cohete), `rocket` (el mismo), `player` (un pasajero, vacío para un cohete sin tripulación), `from`, `to`                                        | Sí, y el cohete regresa                 |
| `rocket_land`        | Un cohete (Galacticraft, ExtraPlanets o GalaxySpace) ha aterrizado en una plataforma de aterrizaje tras un vuelo                                                                                                                                                                                | `rdpl`, `entity` (el cohete), `player` (un pasajero, vacío si no tiene tripulación), `to` (la dimensión en la que aterrizó)                                          | No                                      |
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
| `container_open`     | Un jugador abre un bloque contenedor de pack                                                                                                                                                                                                                                                    | `rdpl`, `pos`, `player`, `container`                                                                                                                                 | No                                      |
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
| `entity_death`       | Una entidad viva distinta de un jugador está muriendo                                                                                                                                                                                                                                           | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                           | No                                      |
| `entity_phase`       | Una variante de entidad pasa a otra fase de salud o vuelve a su base, véase Fases. No se dispara para un jugador                                                                                                                                                                                | `rdpl`, `entity`, `from`, `to` (números de fase, `0` para la base)                                                                                                   | No                                      |
| `entity_tick`        | Cada `every` ticks (20) por cada entidad cargada que no sea un jugador. Filtros: `entity`, `dimension`, `biomes`, `caveRegions`                                                                                                                                                                 | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                                                         | No                                      |
| `projectile_hit`     | Una flecha, una bola de fuego o un ítem lanzado golpea una entidad o un bloque. `entity` es el proyectil, así que el filtro `entity` lo nombra, como `minecraft:arrow`. Filtros: `entity`, `dimension`, `biomes`                                                                                | `rdpl`, `entity` (el proyectil), `shooter`, `target`, `hit` (`"entity"` o `"block"`), `pos`, `player` (cuando un jugador lo disparó)                                 | Sí, y el impacto se detiene             |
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
| `item_consume`       | Un jugador termina de usar un ítem, como comer o beber                                                                                                                                                                                                                                          | `rdpl`, `player`, `item`                                                                                                                                             | No                                      |
| `item_craft`         | Un jugador saca un ítem fabricado o fundido de una cuadrícula de fabricación o de un horno                                                                                                                                                                                                      | `rdpl`, `player`, `item`, `source` (`"craft"` o `"smelt"`)                                                                                                           | No                                      |
| `item_pickup`        | Un jugador recoge un ítem caído                                                                                                                                                                                                                                                                 | `rdpl`, `player`, `item`                                                                                                                                             | No                                      |
| `item_toss`          | Un jugador suelta un ítem                                                                                                                                                                                                                                                                       | `rdpl`, `player`, `item`                                                                                                                                             | No                                      |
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

Un script cuyo valor final es la cadena `"cancel"` cancela el evento, en los tipos que marca la tabla. Si una regla de zona u otro mod ya canceló un evento, ningún script lo ve. `entity_despawn` no se dispara por muertes, descargas de chunks ni `/kill`.

`player_tick`, `server_tick`, `dimension_change`, `loot_drop`, `entity_travel` y `mod_event` solo leen algunas claves de filtro:

- `player_tick` y `dimension_change` leen `dimension` e `item`.
- `loot_drop`, `entity_travel`, `map_reset`, `card_show`, `order_done`, `player_logout`, `player_respawn`, `player_death`, `entity_death`, `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss`, `trade`, `weight_tier` y `dice_roll` leen `dimension`, `entity`, `item` y `rank`.
- `loot_roll` lee `dimension`, `entity`, `table` y `targetType`.
- `block_interact` y `block_harvest` leen todas las claves.
- `bell_ring` lee `dimension` y `block`.
- `entity_tick` lee `dimension`, `entity`, `biomes` y `caveRegions`; `projectile_hit` lee `dimension`, `entity` y `biomes`, donde `entity` nombra el proyectil.
- `structure_place` y `structure_respawn` leen `dimension`, `biomes` y `caveRegions`; `environment_change` lee `dimension`.
- `biomes` y `caveRegions` también los leen todos los tipos de arriba que leen `dimension`, salvo `mod_event`.
- `mod_event` lee `dimension` y `rank`.
- `server_tick` no lee ninguna.
- `key_press` lee `dimension` y `keybind`.
- `stage_change` lee `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions`, `stage` y `change`.
- `air_click` lee `dimension`, `item`, `biomes` y `caveRegions`.
- `rocket_launch` y `rocket_land` leen `dimension` y `entity`.

`rank` toma la clave de una definición de rango, o una lista de claves, y coincide cuando la entidad a la que se refiere el evento tiene uno de esos rangos. Una clave sin espacio de nombres toma el espacio de nombres del archivo del pack en el que está el filtro. Los eventos cuya entidad no tiene rango nunca coinciden con un filtro de `rank`. `rdpl.rank(entity)` le da a un script la misma clave como texto, o una cadena vacía para una entidad sin rango. El rango de un mob se asigna al unirse al mundo, y `entity_spawn` se ejecuta después, así que `rdpl.rank(entity)` ya responde en un script de `entity_spawn`.

Si el filtro tiene una clave que el evento no lee, la entrada se omite y el log dice `the <event> event does not read the filter key '<key>', skipping the entry`.

Más sobre estos eventos:

- `entity` acepta ids y los tipos `#monster`, `#creature`, `#ambient`, `#water_creature` y `#skeleton`.
- En `loot_drop`, `entity` es el mob que murió e `item` es el ítem que sostiene su asesino. En `entity_travel`, `entity` es la entidad que viaja.
- `loot_roll` se dispara una vez por cada tirada de una tabla de botín, después de quitar los drops de los ítems desactivados. Se dispara para toda tabla de botín, también para la tabla de muerte de un mob, así que la muerte de un mob dispara `loot_drop` y `loot_roll`. `entity` es el mob al que pertenece la tabla, y está vacío en un cofre. `player` es el jugador que mató al mob o abrió el cofre, y está vacío cuando ningún jugador causó la tirada, como con una tolva o un comando. `pos` es la posición del mob, si no la del jugador, y si no el origen del mundo.
- `table` y `targetType` admiten un valor o una lista. `table` coincide con el id completo (`shrine:chests/vault`) o con el id sin su espacio de nombres (`chests/vault`). `targetType` es `chest` para una ruta que empieza por `chests/`, `block` para `blocks/`, `entity` para `entities/`, `fishing` para `gameplay/fishing` y `other` para cualquier otra ruta.
- Un script `loot_roll` no se dispara de nuevo para una tirada que causan sus propios comandos.
- `player_tick` y `server_tick` se ejecutan cada 20 ticks salvo que `every` indique otra cosa.
- `server_tick` se ejecuta una vez para el servidor, según el reloj del Overworld, y no tiene jugador.
- `detector_change` se dispara al final del tick del mundo, tras cambiar el estado `powered` del bloque. `state` es el estado del detector tras el cambio y `powered` es el valor nuevo. No tiene jugador y no se puede cancelar, así que un `runs` que necesite jugador se rechaza al cargar. Un detector colocado junto a energía no se dispara por la energía que ya tenía.

Un script de uno de los nuevos tipos de evento que falla o supera el límite de tiempo se desactiva hasta la próxima recarga, y el log dice `Script <name> is turned off until the next reload`. Los scripts de los demás eventos siguen ejecutándose.

Los nuevos tipos de evento:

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

- `map_reset` se dispara una vez, en el Overworld, cuando termina un reinicio de mapa; `swept` es el número de entidades que quitó el reinicio. No tiene `entity` ni `player`.
- `gate_open` se dispara cuando una puerta se abre para un jugador, lo que también ocurre cuando una carta o un comando la abre; `gate` es la clave de la puerta. `gate_unlock` se dispara en el mismo momento; `gate_refused` se dispara cada vez que una puerta hace retroceder a un jugador, desde un portal, un portway o una mejora de contenedor.
- `portal_lit` y `portal_travel` nombran el bloque de portal en `portal`, `portway_activate` y `portway_travel` el bloque de portway en `portway` y su `network`; `portway_travel` también fija `from` al portway del que sale, vacío para un ítem, y `to` al que viaja; `container_open` nombra el bloque contenedor en `container`. Cada uno lee las claves de filtro `dimension`, `entity`, `item`, `rank`, `biomes` y `caveRegions`, más la clave de su propio nombre: `gate` para `gate_open`, `gate_unlock` y `gate_refused`, `portal`, `portway` o `container`. El valor es un id, una ruta simple como `ember_portal`, o una lista de ellos.

```json
{
  "event": "container_open",
  "filter": { "container": "mypack:vault" },
  "script": "if (!rdpl.gate('mypack:ember').open()) { rdpl.actionbar('The vault is sealed'); 'cancel'; }"
}
```

- `firework_burst` se dispara cuando detona un cohete de un ítem con `firework`; `firework` es el nombre del ítem y `pos` la posición del bloque de la explosión. No tiene `player`.
- `card_show` se dispara después de que una regla de cartas mostró su carta a un jugador; `card` es la clave de la regla.
- `board_move` se dispara después de jugar un movimiento, antes de que se cierre la partida que termina; `from` y `to` son las casillas como texto, como `e2`; `player` es el primer jugador en línea que tiene el bando que movió, y está vacío cuando movió el ordenador. `board_end` se dispara cuando se fija el resultado; no tiene `player`. Ambos sitúan `pos` en la posición inicial del tablero.
- `bell_ring` se dispara en el servidor justo antes de que suene el bloque de campana de un pack, ya sea porque un jugador lo pulsó, un proyectil lo alcanzó o la redstone lo activó. `pos` y `state` son los de la campana, `player` es el jugador que la pulsó y está vacío para un proyectil o la redstone, y `"cancel"` deja la campana en silencio. Lee el filtro `block` además de `dimension`.
- Un `projectile_hit` cancelado deja el proyectil volando: no se quita, no hace daño y no se clava. La entrada se ejecuta una vez por cada entidad o bloque que atraviesa el proyectil, y los ticks posteriores dentro del mismo objetivo se cancelan sin volver a ejecutarla. Un muro grueso la ejecuta una vez por cada bloque que cruza el proyectil.

```json
{
  "event": "bell_ring",
  "filter": { "block": "mypack:town_bell" },
  "script": "'cancel';"
}
```

- `hearts_change` se dispara después de que se otorga una recompensa o pérdida de corazones y se aplican; `reward` es el `id` de la entrada y `loss` es `true` para una pérdida. Lee las claves de filtro `dimension`, `entity`, `item`, `rank`, `biomes` y `caveRegions`, al igual que `player_downed`, `player_revived` y `exposure_level`.
- `player_downed` se dispara después de las reglas de cartas de un jugador que cayó; `by` es la entidad que asestó el golpe, vacío cuando no hubo ninguna. `player_revived` se dispara después de que un compañero reanima a un jugador; `by` es quien lo reanimó.
- `exposure_level` se dispara después de las cartas cuando cambia el nivel de un jugador en un peligro; `hazard` es el nombre del archivo del peligro, `from` y `to` son los niveles anterior y nuevo, y `0` significa no expuesto. No se dispara para la primera lectura tras unirse un jugador.
- `round_start` se dispara una vez, en el Overworld, cuando se abre una ronda, antes de las cartas de `round_start`. `round_end` se dispara una vez, en el Overworld, cuando termina el objetivo de una ronda, antes de las cartas de `round_end`; `objective` es el nombre del objetivo y `winner` el nombre mostrado del ganador, vacío cuando la ronda no tiene ninguno. Ninguno tiene `entity` ni `player`, y ninguno lee una clave de filtro.
- `team_join` y `team_leave` se disparan después de las cartas `team_joined` y `team_left`, para un jugador que está en línea; `team` es el nombre del equipo y `teamName` el nombre con el que se muestra. Pasar de un equipo a otro dispara `team_leave` y luego `team_join`. `intro_done` se dispara después de que un jugador termina la introducción del mundo, una vez por cada vez que se muestra. Los tres leen las claves de filtro `dimension`, `entity`, `item`, `rank`, `biomes` y `caveRegions`.

```json
{
  "event": "hearts_change",
  "script": "if (reward == 'brave' && !loss) { rdpl.actionbar('Hearts now ' + rdpl.hearts()); }"
}
```

- `dice_roll` se dispara en cada tirada que nombra lo que se tiró: `coin`, una notación como `2d6`, un dado de pack o un mazo. `what` es ese nombre, con la notación escrita tal como la lee la clave de carta `roll`, y `total` es el número al que llegó la tirada (un mazo da el lugar de la carta robada en el mazo, contando desde 1). Las tiradas que eligen un jugador, un equipo o un ganador de desempate no disparan nada. Lee `dimension`, `entity`, `item` y `rank`.
- `order_done` se dispara cuando se completa una orden de trabajo, una vez por cada jugador al que recompensa, después de las recompensas de la propia orden; `sign` es la palabra `sign` de la orden, vacía cuando no tiene ninguna.
- `player_logout` se dispara cuando un jugador abandona el servidor. `player_respawn` se dispara después de que un jugador reaparece o vuelve del End.
- `player_death` se dispara cuando un jugador muere y `entity_death` cuando muere cualquier otra entidad viva, ambos antes de los objetos caídos. Tienen `attacker` y `damageType` como `entity_hurt`, y `"cancel"` no hace nada con ellos. `entity` es la que murió.
- `block_interact` se dispara en el servidor cuando un jugador hace clic derecho sobre un bloque, una vez por mano. Tiene `state`, `facing` (la cara pulsada como texto) y `hand`, y `"cancel"` detiene el clic. Lee el filtro `block` además de `dimension`, `entity` e `item`.
- `entity_hurt` también recibe `hurt`. `hurt.getAmount()` es el daño y `hurt.setAmount(value)` lo reemplaza por un número igual o mayor que cero. Ambos son el daño antes de la armadura, así que la armadura y los encantamientos aún reducen lo que la entidad finalmente recibe; cero cancela el daño del golpe.
- `loot_drop` elimina todos los objetos del mob cuando el script devuelve `"cancel"`.
- `block_break` recibe `drops`, un objeto con `drops.clear()`, que quita todos los objetos del bloque, y `drops.add(item, count)`, que añade una pila de como máximo 32 por rotura. Solo cambia los objetos cuando el bloque suelta ítems y la rotura no se cancela.

`drops`, en `loot_drop`, es la lista de los drops del mob. `drops.size()` devuelve el número de pilas, `drops.stack(index)` devuelve la pila de ítems en un índice, `drops.remove(index)` quita una pila, `drops.clear()` quita todas, y `drops.add(item, count)` añade una pila que aparece donde murió el mob. Un script puede añadir como máximo 32 pilas por muerte. Si añade más, se detiene con `A loot_drop script can add at most 32 stacks`. Un ítem desconocido o una cantidad menor de 1 lo detiene con `Unknown item`. Ambos son errores de script como cualquier otro.

`drops`, en `loot_roll`, es la lista que tiró la tabla, y tiene los mismos métodos. El límite de 32 pilas es por tirada, y el error dice `A loot_roll script can add at most 32 stacks`.

`mod_event` permite que un script escuche un evento de otro mod, o de los del propio juego, por su nombre de clase. Pon el nombre completo de la clase en `class`. El log informa y omite la entrada en estos casos:

- Falta `class`: `a mod_event needs a class`.
- No existe ninguna clase así: `the class <name> was not found`.
- La clase no es una clase de evento que se pueda escuchar: `the class <name> is not a Forge event`.
- `bus` no nombra ningún bus conocido: `the bus <bus> is not known, use one of forge, terrain_gen, ore_gen, ignoring it`.
- La clase es abstracta y `subclasses` no es `true`: `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`.

Forge publica casi todos los eventos en el bus `forge`, que es el predeterminado. Algunos eventos de generación del mundo bajo `net.minecraftforge.event.terraingen` van en sus propios buses. En `terrain_gen` van `InitNoiseGensEvent`, `InitMapGenEvent`, `PopulateChunkEvent$Populate`, `DecorateBiomeEvent$Decorate`, `SaplingGrowTreeEvent`, `WorldTypeEvent$BiomeSize`, `WorldTypeEvent$InitBiomeGens`, `BiomeEvent$GetVillageBlockID` y `BiomeEvent$CreateDecorator`. En `ore_gen` van `OreGenEvent$Pre`, `OreGenEvent$Post` y `OreGenEvent$GenerateMinable`. Los demás eventos de ese paquete, como `PopulateChunkEvent$Pre` y `DecorateBiomeEvent$Post`, siguen en `forge`. Una entrada cuya clase se publica en otro bus distinto de su `bus` se conserva, y el log avisa con `<name> is posted on the <its bus> bus, never on the <bus> bus, so this entry never runs; set "bus": "<its bus>"`. Cada entrada que se conserva registra la línea `mod_event hears <name> on the <bus> bus`, así que el log muestra a qué escucha cada entrada.

Solo cuenta esa clase exacta, salvo que `subclasses` sea `true`. Con él, un evento de cualquier clase que extienda `class` también dispara el script, y la línea del log termina en `, and every event that extends it`. El script se ejecuta solo en el hilo del servidor, en el mundo de la entidad o del evento, o en el Overworld cuando el evento no tiene ninguno. Un evento de la misma clase que el propio script provoca no lo vuelve a ejecutar. El script recibe `rdpl`, `event` (el objeto del evento) y `player` (el jugador al que se refiere el evento, o `null`). En una actualización de yunque (`net.minecraftforge.event.AnvilUpdateEvent`) ese es el jugador junto al yunque, y el script se ejecuta en la dimensión de ese jugador. En un evento de nivel de encantamiento (`net.minecraftforge.event.enchanting.EnchantmentLevelSetEvent`) el script se ejecuta en la dimensión de la mesa, `pos` es la mesa, y `player` es el jugador más cercano a menos de 8 bloques de ella, o `null`. El `filter` de un `mod_event` toma `dimension`, y `rank` para la entidad a la que se refiere el evento. `every` y las demás claves funcionan como en cualquier evento. Un resultado `"cancel"` cancela el evento si el evento se puede cancelar.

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

`<namespace>/keybinds/*.json` (RDPL cliente)

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Cada archivo declara una tecla. El cliente la añade a la pantalla de controles bajo su `category`.

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

Cuando el jugador pulsa la tecla, el cliente envía al servidor solo el id de la tecla. El servidor entonces inicia `runs` para ese jugador, si hay uno, y ejecuta cualquier entrada `key_press` de la tecla. Ambas cosas esperan a `cooldown`, contado en ticks y comprobado en el cliente y en el servidor. El cliente solo puede decir qué tecla declarada se pulsó, así que una tecla no necesita script de cliente ni lista de valores admitidos.

El id de la tecla es su espacio de nombres y el nombre del archivo sin `.json`, como `mypack:board`. Una entrada `key_press` la nombra con la clave de filtro `keybind`.

`command` da a los clientes vanilla la misma acción mediante un comando del pack: ejecutarlo hace lo que haría una pulsación, con el mismo cooldown, la misma función y la misma entrada `key_press`.

Una tecla es una característica del cliente de RDPL, igual que una textura, así que un cliente vanilla no recibe la tecla. En 1.12.2 una tecla añadida por una recarga de recursos aparece sin reiniciar.

| Clave      | Obligatorio | Valor                | Por defecto | Qué hace                                                                                                                                                                                                                              |
| ---------- | ----------- | -------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | sí          | nombre de tecla      | ninguno     | Una tecla que el juego conoce, como `key.keyboard.g`. Un nombre desconocido se registra y la tecla no se añade                                                                                                                        |
| `name`     | sí          | texto                | ninguno     | La etiqueta en la pantalla de controles. Una clave de idioma como `key.mypack.board` se traduce allí, y el texto plano se muestra tal cual. Un nombre con dos puntos, o uno que ya usa otra tecla, se registra y el archivo se ignora |
| `category` | no          | texto                | `RDPL`      | El grupo en el que aparece la tecla en la pantalla de controles                                                                                                                                                                       |
| `runs`     | no          | texto                | ninguno     | Se inicia para el jugador al pulsar, en las formas que toma `runs` en un evento de script: `mypack:name` ejecuta una función, `card:<id>`, `dialog:<id>` o `command:<line>`                                                           |
| `cooldown` | no          | ticks enteros        | `0`         | El tiempo mínimo entre dos pulsaciones de esta tecla. Un valor menor que `0` cuenta como `0`                                                                                                                                          |
| `command`  | no          | nombre en minúsculas | ninguno     | Un comando del pack con este nombre, formado por letras minúsculas, dígitos y guiones bajos. Necesita un `runs` que sea una función. Si no, el comando se registra y se descarta, y la tecla sigue funcionando                        |
| `requires` | no          | lista de cadenas     | ninguno     | Ids de mod, espacios de nombres del pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                 |

Un archivo sin `key` o sin `name` se registra y se ignora.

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

`<namespace>/hud/*.json` (RDPL cliente)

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

Las partes se colocan en una fila, de izquierda a derecha, con un pequeño espacio entre ellas. Una `line` no ocupa sitio en la fila. Las claves `x` e `y` de cada parte la mueven desde su lugar. El `offset` del archivo mueve la fila entera desde su ancla. Una parte no válida se registra y se omite, y un archivo sin ninguna parte válida se registra y se ignora.

En `value` y `max`, un `{name}` que ocupa todo el valor lee el número sincronizado de ese nombre. En `text`, `{name}` se sustituye por el valor sincronizado, y `{name|fallback}` muestra el valor alternativo mientras no haya nada asignado.

Cuatro valores vienen integrados, y una parte los lee por nombre en `value`, `max` y `text`, igual que a un valor sincronizado. Las condiciones `show` del archivo no los ven:

| Nombre          | Valor                                                                                                                                        |
| --------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `screen_width`  | El ancho de la pantalla, en píxeles con la escala de la GUI                                                                                  |
| `screen_height` | El alto de la pantalla, en píxeles con la escala de la GUI                                                                                   |
| `mouse_x`       | La posición horizontal del ratón, en píxeles con la escala de la GUI. Sin pantalla abierta, el ratón lee el centro de la pantalla            |
| `mouse_y`       | La posición vertical del ratón, en píxeles con la escala de la GUI y contada desde arriba. Sin pantalla abierta lee el centro de la pantalla |

Un valor sincronizado con el mismo nombre nunca se muestra: gana el integrado.

Claves del archivo:

| Clave      | Obligatorio | Valor                                                                                               | Por defecto | Qué hace                                                                                                      |
| ---------- | ----------- | --------------------------------------------------------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------- |
| `requires` | no          | lista de cadenas                                                                                    | ninguno     | Ids de mod, espacios de nombres del pack u opciones `config:` que deben estar presentes                       |
| `anchor`   | no          | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` o `bottom_right` | `top_left`  | Dónde se sitúa la fila en la pantalla. Cualquier otro valor se registra y el archivo se ignora                |
| `offset`   | no          | `[x, y]`, dos números enteros                                                                       | `[0, 0]`    | Mueve la fila desde su ancla, en píxeles. Cualquier otro número de valores se registra y el archivo se ignora |
| `show`     | no          | objeto                                                                                              | siempre     | Cuándo se muestra la fila, con las claves de `show` de abajo                                                  |
| `parts`    | sí          | lista de objetos                                                                                    | ninguno     | Las partes, dibujadas de izquierda a derecha. Mira las claves de parte abajo                                  |

Claves de `show`. Sin `show` la fila se muestra siempre, y cada clave se comprueba al dibujar la fila:

| Clave      | Obligatorio | Valor                                          | Por defecto | Qué hace                                                                                                                                                                    |
| ---------- | ----------- | ---------------------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `synced`   | no          | nombre de valor sincronizado                   | ninguno     | El valor sincronizado que prueban las claves de abajo. Sin `synced` no prueban nada                                                                                         |
| `is`       | no          | texto, número o booleano                       | ninguno     | Con `synced`: el valor debe ser igual a este                                                                                                                                |
| `isNot`    | no          | texto, número o booleano                       | ninguno     | Con `synced`: el valor no debe ser igual a este                                                                                                                             |
| `atLeast`  | no          | número                                         | ninguno     | Con `synced`: el valor debe ser un número igual o superior a este                                                                                                           |
| `atMost`   | no          | número                                         | ninguno     | Con `synced`: el valor debe ser un número igual o inferior a este                                                                                                           |
| `above`    | no          | número                                         | ninguno     | Con `synced`: el valor debe ser un número estrictamente superior a este                                                                                                     |
| `below`    | no          | número                                         | ninguno     | Con `synced`: el valor debe ser un número estrictamente inferior a este                                                                                                     |
| `set`      | no          | booleano                                       | `true`      | Con `synced`: `true` exige que el valor esté asignado, también por un valor por defecto. `false` muestra la fila solo mientras el valor no está asignado                    |
| `data`     | no          | una comprobación o una lista de ellas          | ninguno     | Comprobaciones como en la sección de datos sincronizados; todas deben cumplirse                                                                                             |
| `stage`    | no          | nombre de fase, o una lista                    | ninguno     | Se muestra solo mientras el cliente tiene todas las fases listadas                                                                                                          |
| `notStage` | no          | nombre de fase, o una lista                    | ninguno     | Se oculta mientras el cliente tiene cualquiera de las fases listadas                                                                                                        |
| `holds`    | no          | id de ítem, etiqueta `#` o `*`                 | ninguno     | Se muestra solo mientras la mano principal o la secundaria sostiene un ítem que coincide                                                                                    |
| `screen`   | no          | `none`, `any` o un nombre de clase de pantalla | `any`       | `none` muestra solo sin pantalla abierta, `any` solo mientras hay una abierta. Un nombre de clase, como `GuiInventory`, coincide con esa pantalla sin distinguir mayúsculas |

Claves de parte. Cada parte admite `type` (obligatoria), `x`, `y` (números enteros, por defecto `0`) y `alpha` (de 0 a 1, por defecto `1`):

| Clave       | Usada por                                | Valor                                                                     | Por defecto                                                          | Qué hace                                                                                                                           |
| ----------- | ---------------------------------------- | ------------------------------------------------------------------------- | -------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | todas las partes                         | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line` o `script` | ninguno                                                              | Qué parte dibujar. Cualquier otro valor se registra y la parte se omite. Una parte `script` también admite `script` o `scriptFile` |
| `text`      | `text`                                   | texto con `{name}` o `{name\|fallback}`                                   | vacío                                                                | El texto dibujado. Su ancho se mide a partir del texto                                                                             |
| `texture`   | `icon` obligatoria, `rectangle` opcional | ruta de textura, `namespace:path`                                         | ninguno                                                              | La imagen dibujada. Un icono sin textura se registra y se omite. Un rectángulo con textura dibuja la imagen en lugar de su color   |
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

`assets/<namespace>/scripts/client/*.json` (RDPL cliente)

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
{ "event": "client_event", "class": "net.minecraftforge.client.event.GuiScreenEvent$InitGuiEvent$Post", "script": "rdpl.actionbar('Opened ' + event.getGui().getClass().getSimpleName());" }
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

Un evento de cliente admite un `filter` con `dimension`, `item` para `tooltip`, y `block` e `item` para `block_highlight`. `every` cuenta solo en `client_tick`; en cualquier otro tipo se registra y se ignora.

Claves de evento de cliente:

| Clave        | Obligatorio                | Valor                              | Por defecto | Qué hace                                                                                                                    |
| ------------ | -------------------------- | ---------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | no                         | lista de cadenas                   | ninguno     | Ids de mod, espacios de nombres del pack u opciones `config:` que deben estar presentes                                     |
| `event`      | sí                         | uno de los tipos de arriba         | ninguno     | El tipo de evento. Un tipo desconocido o que falta se registra y la entrada se ignora                                       |
| `every`      | no                         | ticks enteros, al menos 1          | `20`        | Ticks del cliente entre ejecuciones, solo para `client_tick`                                                                |
| `filter`     | no                         | objeto                             | todos       | Las claves de filtro de arriba                                                                                              |
| `when`       | no                         | objeto                             | ninguno     | Condiciones que el cliente puede comprobar. Una clave que no puede leer rechaza la entrada, y el log la nombra (mira abajo) |
| `show`       | no                         | lista de ids de archivo de HUD     | ninguno     | Vuelve a mostrar estos elementos del HUD, como `mypack:mana`                                                                |
| `hide`       | no                         | lista de ids de archivo de HUD     | ninguno     | Oculta estos elementos hasta que se ejecute un `show` para el mismo id                                                      |
| `sound`      | no                         | id de evento de sonido             | ninguno     | Reproduce este sonido. Un id no registrado se registra una vez y no suena nada                                              |
| `volume`     | no                         | número                             | `1.0`       | El volumen del sonido                                                                                                       |
| `pitch`      | no                         | número                             | `1.0`       | El tono del sonido                                                                                                          |
| `line`       | `debug_text` obligatoria   | texto con `{name}`                 | ninguno     | La línea F3 añadida. Solo se admite en `debug_text`, y allí es obligatoria                                                  |
| `side`       | no                         | `left` o `right`                   | `left`      | La columna F3 en la que va la línea. Solo para `debug_text`                                                                 |
| `color`      | no                         | color hexadecimal                  | `#000000`   | El color de la caja. Solo para `block_highlight`                                                                            |
| `alpha`      | no                         | número de 0 a 1                    | `0.4`       | El nivel de transparencia de la caja. Solo para `block_highlight`                                                           |
| `script`     | no                         | texto                              | ninguno     | JavaScript en línea que se ejecuta, véase [Scripts de cliente](#scripts-de-cliente). No con `scriptFile`                    |
| `scriptFile` | no                         | ruta                               | ninguno     | Una ruta bajo `scripts/` del mismo namespace, que termina en `.js`                                                          |
| `key`        | `key_press` obligatoria    | id de tecla                        | ninguno     | La tecla que escucha la entrada, como `mypack:board`. Solo para `key_press`                                                 |
| `class`      | `client_event` obligatoria | texto                              | ninguno     | El nombre completo de la clase de evento que escuchar, como en un `mod_event`. Solo para `client_event`                     |
| `bus`        | no                         | `forge`, `terrain_gen` u `ore_gen` | `forge`     | El bus de eventos en el que se publica la clase. Solo para `client_event`                                                   |
| `subclasses` | no                         | booleano                           | `false`     | `true` ejecuta también la entrada para cada clase de evento que extienda `class`. Solo para `client_event`                  |

Cada clave de `when` que el cliente no puede leer hace rechazar la entrada, y el log la nombra: `environments`, `season`, `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, y las claves de equipo, marcador y dieta. Una entrada así se registra como `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`. Las demás claves de `when` se usan como en el servidor. Un `when` con `script` también se rechaza: `a client event cannot use a when script, ignoring the entry`.

#### Scripts de cliente

Una entrada de cliente con `script` o `scriptFile` lo ejecuta en el hilo del cliente cada vez que se dispara el evento, después de que pasen el `filter` y el `when` de la entrada. El script recibe el [objeto rdpl de cliente](#el-objeto-rdpl-de-cliente), `player` (también `null` donde se indique) y los valores de su tipo:

| Tipo                                                           | El script además recibe                                                                                                                                                       | Un resultado `"cancel"`                                                            |
| -------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------- |
| `client_start`, `client_login`, `client_logout`, `client_tick` | Nada más. `client_start` y `client_logout` no tienen jugador, así que `player` es `null`                                                                                      | Omite el `show`, `hide` y `sound` propios de la entrada                            |
| `tooltip`                                                      | `item` (la pila), `lines` (las filas de la descripción como una lista que el script edita en su sitio), `advanced` (verdadero con F3+H activado). `filter.item` elige el ítem | Nada                                                                               |
| `screen_open`                                                  | `screen` (el nombre simple de la clase de la nueva pantalla, como `GuiInventory`) y `title` (el nombre del contenedor en una pantalla de contenedor, si no, vacío)            | La pantalla no se abre, y las entradas siguientes no se ejecutan                   |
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

`<namespace>/scripts/registries/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Un script de registro añade objetos a un registro del juego mientras el juego carga, algo que un pack no puede hacer de otro modo. Como los bloques y los ítems, necesita la categoría `content` con `load` activado y `vanillaClients` desactivado.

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

| Clave        | Obligatorio    | Valor              | Por defecto | Qué hace                                                                                                               |
| ------------ | -------------- | ------------------ | ----------- | ---------------------------------------------------------------------------------------------------------------------- |
| `requires`   | no             | lista de cadenas   | ninguno     | Ids de mods, espacios de nombres de packs u opciones `config:` que deben estar presentes, como en cualquier definición |
| `registry`   | sí             | nombre de registro | ninguno     | El registro al que añadir, con el nombre que le da Forge, como `minecraft:items` o `minecraft:blocks`                  |
| `script`     | una de las dos | texto              | ninguno     | JavaScript en línea que se ejecuta                                                                                     |
| `scriptFile` | una de las dos | ruta               | ninguno     | Una ruta bajo `scripts/` del mismo namespace, que termina en `.js`                                                     |

El script se ejecuta una vez, cuando ese registro se abre para registrar, después de que todos los mods hayan registrado sus propios objetos. Recibe dos valores:

- `registry` tiene un método, `register(name, object)`, que añade `object` con el nombre `name`.
- `java(className)` devuelve una clase de Java por su nombre completo, para que el script pueda construir el objeto. Lo recibe cada tipo de script, no solo los scripts de registro. Una clase que no existe falla con `The class <name> was not found`.

El script no recibe `rdpl`, porque todavía no existe ningún mundo.

`register` anota un mensaje y no registra el objeto, y el script sigue, en estos casos:

- El objeto no es del tipo que guarda el registro: `is not a <type>, not registering it`.
- El nombre no está en el namespace propio del pack: `is not in the pack namespace <namespace>, not registering it`.
- El nombre ya está ocupado: `is already registered in <registry>, skipping it`.
- El propio registro rechaza el objeto: `could not be registered`.

Un éxito deja en el log `Script <name> registered <id> in <registry>`.

La entrada en sí se anota en el log y se ignora en estos casos:

- Falta `registry`: `needs a registry`.
- No tiene script: `needs script or scriptFile`.
- Ningún mod proporciona el registro: `no mod provides the registry '<name>', ignoring it`.

Un script de registro que falla o supera el límite de tiempo se desactiva hasta la próxima recarga. Un objeto registrado así solo tiene lo que le dio el script, así que un bloque o un ítem sigue necesitando sus propias entradas de modelo, textura y lang.

### Scripts en cualquier definición

Muchas definiciones aceptan un script junto a su clave de función, con las mismas cuatro claves de script en todas partes:

- `script`: el script como texto, escrito en línea.
- `scriptFile`: la ruta de un archivo `.js` bajo `scripts/`, como `"scriptFile": "scripts/greet.js"`. Da `script` o `scriptFile`, no los dos.
- `args`: un objeto con los valores que el script lee como `args`. Un solo script puede servir a muchas entradas, cada una con sus propios valores.
- `include`: una lista de rutas `.js` que se ejecutan primero, en el mismo ámbito, para que sus funciones estén disponibles para el script. Una ruta que falta registra `Script <id> not found` una sola vez.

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

En la forma plana, el objeto ya tiene su clave de función, `runs` (para una caducidad de puerta, `function`), y las cuatro claves de script van junto a ella en ese mismo objeto:

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| Lugar                          | Claves                                          | Forma  |
| ------------------------------ | ----------------------------------------------- | ------ |
| Diálogo                        | `opens`, `closes`                               | Objeto |
| Orden de trabajo               | `wins`                                          | Objeto |
| Ajustes de plantilla de mundo  | `pregenRuns`, `resetRuns`                       | Objeto |
| Incursión                      | `starts`, `onWave`, `wins`, `loses`             | Objeto |
| Equipo                         | `leadRuns`                                      | Objeto |
| Resultado de juego de tablero  | `wins`, `loses`, `draws`                        | Objeto |
| Mazo, una entrada por carta    | `runs`                                          | Objeto |
| Exposición                     | `onClear`, y el `onEnter` de un nivel           | Objeto |
| Reacción de fluido             | `function`                                      | Objeto |
| Regla de zona                  | `enter`, `leave`                                | Objeto |
| Fuego artificial               | `detonate`                                      | Objeto |
| Archivo de rango de criatura   | `runs`                                          | Plana  |
| Archivo de regla de daño       | `runs`                                          | Plana  |
| Archivo de cambio de aparición | `runs`                                          | Plana  |
| Archivo de programación        | `runs`                                          | Plana  |
| Nivel de variedad de comida    | `runs`                                          | Plana  |
| Entrada de fase de entidad     | `runs` y `leaveRuns`, un solo script para ambas | Plana  |
| Carta                          | `runs`                                          | Plana  |
| Respuesta de diálogo           | `runs`                                          | Plana  |
| Regla de drop de bloque        | `runs`                                          | Plana  |
| Entrada de drop de criatura    | `runs`                                          | Plana  |
| Caducidad de puerta            | `function`, dentro de `onExpire`                | Plana  |
| Comando de pack                | `runs`                                          | Plana  |

Cuando se dan una función y un script, la función se ejecuta primero y después el script. Una carta, una respuesta de diálogo y una caducidad de puerta son la excepción: ahí el script se ejecuta primero, y si devuelve `"cancel"` la función no se ejecuta.

Un `when` de una carta, puerta, zona, regla de fabricación, inicio o respuesta de diálogo, regla de drop de bloque, drop de criatura o botín de jugador también admite un miembro `script`, junto a sus claves JSON. El script devuelve verdadero o falso, y la condición se cumple solo cuando devuelve verdadero. En un drop de criatura, `when` juzga a la criatura, que el script ve como `entity`.

Un script que devuelve `"cancel"` cancela el evento en el que su disparador puede cancelarse: una regla de daño (sin daño), una caducidad de puerta (el jugador se queda hasta el final de esa estancia), una carta, una respuesta de diálogo (rechazada, y el nodo se vuelve a dibujar), un script de drop de bloque o de criatura (los drops se borran) y una regla de fabricación (la fabricación se rechaza).

Un script que falla cuenta como sin cambio, así que un script roto nunca rompe la definición que lo rodea. Cada fallo registra un error con la traza de pila del script, hasta el `errorLogLimit` que fija la configuración del mod; a partir de ahí, los errores del script no se registran hasta la siguiente recarga. Una recarga borra a la vez `memory`, las funciones programadas y los scripts compilados.

### Dónde van los archivos de script

Todos los archivos de script viven en la carpeta `scripts/` del pack. Las entradas de evento van en `scripts/events/`. Un archivo `.js` puede ir en cualquier parte bajo `scripts/`, y `scriptFile` lo nombra por su ruta dentro del pack, así que `"scriptFile": "scripts/trophy_altar.js"` lee `<namespace>/scripts/trophy_altar.js`. Un ítem nombra su script de la misma forma, con `script` o `scriptFile` (mira [Ítems](03-blocks-and-items-2.md#ítems)), y también lo hace un comando del pack (mira [Comandos del pack](11-reference.md#comandos-del-pack)).

Un script de ítem se ejecuta en el servidor cuando un jugador hace clic derecho con el ítem. Recibe `rdpl`, `item` (la pila de la mano que hizo clic), `hand` (la cadena `MAIN_HAND` u `OFF_HAND`), `player`, `pos` (el bloque pulsado, o el bloque en el que está el jugador para un clic en el aire) y `facing` (la cara pulsada, o la dirección en la que mira el jugador para un clic en el aire, como texto, por ejemplo `north` o `up`). Un resultado `"cancel"` solo omite el `cooldown` del ítem. El clic derecho sigue ocurriendo.

Un script de comando recibe `rdpl`, `sender` (mira [Comandos del pack](11-reference.md#comandos-del-pack) para sus métodos) y una variable para cada argumento.

Las entradas de script de cliente van en `scripts/client/`, y sus archivos `.js` viven bajo `scripts/` como los demás, nombrados por `scriptFile` de la misma forma. Los lee el cliente, no el servidor, y forman parte de [Eventos de cliente](#eventos-de-cliente). Un archivo de HUD también puede nombrar un script para una parte, mira [Scripts de HUD](#scripts-de-hud). F3+T recarga los scripts: vuelve a escanear los packs, borra los scripts compilados, los recuentos de fallos, el `memory()` del cliente y las funciones programadas, y vuelve a leer los archivos.

### El objeto rdpl

Un script habla con el juego a través de `rdpl`. Estos son sus miembros:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
if (rdpl.world.biome(pos.getX(), pos.getY(), pos.getZ()) == "minecraft:desert" && rdpl.season(0) == "summer") { rdpl.actionbar("The sand burns"); }
rdpl.actionbar("Carrying " + rdpl.weight(player) + " of " + rdpl.weightLimit(player));
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| Miembro                                                          | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                                         | El jugador, o `null` cuando el evento no tiene uno                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `level`                                                          | El mundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `runCommand(command)`                                            | Ejecuta un comando como el jugador, o en el punto de aparición del mundo cuando no hay jugador, con el nivel de permiso `scriptLevel` que fija la configuración (2 por defecto). Devuelve `true` si tuvo éxito                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `give(item, count)`                                              | Da al jugador una cantidad del ítem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `actionbar(text)`                                                | Muestra un texto en la barra de acción del jugador. No hace nada cuando no hay jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `cooldown(item, time)`                                           | Pone el ítem en enfriamiento para el jugador durante ese tiempo, un número de ticks o texto como `"500ms"` o `"1.5s"` (mira `schedule`). No hace nada cuando no hay jugador. Un ítem desconocido, o un tiempo que no es un número ni ese tipo de texto, lanza un error de script, con o sin jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `card(id, "key=value", ...)`                                     | Muestra una tarjeta con los argumentos dados. Devuelve `false` si el id no existe o si no hay jugador, y `true` en otro caso. Un argumento que no sea `key=value` se ignora                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `schedule(time, function)`                                       | Ejecuta la función tras ese tiempo, y nunca antes de 1 tick. El tiempo es un número de ticks, o texto con un número y `ms` o `s`, como `"500ms"` o `"0.3s"`, que puede ser decimal. El texto cuenta 20 ticks por segundo y redondea hacia arriba, así que `"3s"` son 60 ticks, `"500ms"` son 10, `"0.3s"` son 6 y `"1ms"` es 1. Cualquier otro texto, como `"junk"`, es un error de script, `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`, y no se programa nada. Como máximo 1000 funciones pueden esperar a la vez, y las demás se descartan. Una recarga o la descarga del Overworld vacía la cola. Una función programada por un evento con jugador se descarta si ese jugador está desconectado cuando le toca                                                                                                                  |
| `data()`, `data(player)`, `teamData(name)`                       | Un almacén guardado con `get`, `set`, `has` y `remove`. Guarda cadenas, números, booleanos, objetos, arrays, pilas de ítems y compuestos NBT, y se conserva en el guardado del mundo. `get` devuelve un objeto o un array como copia nueva, así que cámbialo y vuelve a usar `set` para conservar el cambio; una pila vuelve como pila de ítems. `set` lanza un error de script, nombra la clave y conserva el valor anterior cuando el valor contiene una función u otro objeto de Java, un objeto con la clave `rdpl_type`, un objeto que se contiene a sí mismo, más de 16 niveles de anidamiento, o más de 64 KB al guardarse. Un número se guarda como número, nunca como byte. `data()` es el almacén del mundo, `data(player)` el del jugador y `teamData(name)` el de un equipo. `data()` y `teamData` devuelven `null` cuando el mundo no tiene almacenamiento, y `data(player)` lanza un error de script cuando no hay jugador |
| `stack(item, count)`, `stack(item, count, meta)`, `stack(saved)` | Crea una pila de ítems a partir de un id como `minecraft:diamond` y una cantidad, con un valor de metadatos como tercer argumento, o a partir de un compuesto que devolvió el `save()` de una pila. Un ítem desconocido, una cantidad menor que 1 o un compuesto guardado vacío lanza un error de script. La pila tiene todos los métodos de una pila de ítems, y su propio `save()` devuelve su compuesto NBT, que `stack(saved)` convierte de nuevo en la misma pila                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `clearData(scope)`                                               | Vacía un almacén guardado. El ámbito es `"world"`, `"player"` para el jugador para el que se ejecuta el script, o `"team:<name>"`. Cualquier otro ámbito lanza un error de script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `sync(name, value)`                                              | Fija un valor sincronizado para el jugador, o para el mundo cuando el evento no tiene jugador. El valor debe ser una cadena, un número o un booleano, o la llamada lanza un error de script. Devuelve `true` cuando el valor queda fijado, y `false` cuando las reglas de sincronización lo rechazan, con el motivo en el log                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `syncTo(player, name, value)`                                    | Igual que `sync`, para otro jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `syncAll(name, value)`                                           | Igual que `sync`, para el mundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `unsync(name)`                                                   | Quita el valor del jugador, o el del mundo cuando el evento no tiene jugador. Devuelve `true` cuando había un valor que quitar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `unsyncFor(player, name)`                                        | Lo mismo que `unsync`, para otro jugador. Devuelve `true` cuando había un valor que quitar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `unsyncAll(name)`                                                | Lo mismo que `unsync`, para el mundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `syncedFor(player, name)`                                        | Lo mismo que `synced`, para otro jugador: su propio valor, luego el de su equipo, luego el del mundo, luego el valor por defecto. Devuelve `null` cuando no hay ninguno fijado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `synced(name)`                                                   | Devuelve el valor tal como lo ve una lectura: el propio valor del jugador, luego el de su equipo, luego el del mundo y luego el valor por defecto. Cuando el evento no tiene jugador, el valor del mundo y luego el valor por defecto. Devuelve `null` cuando no hay ninguno fijado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)`             | Comprueba, añade o quita una fase: una fase de GameStages o una etiqueta del jugador, según lo que elija el `provider` de `stages` del pack (véase [Opciones del pack](02-how-packs-work.md#opciones-del-pack)). Sin jugador, `hasStage` devuelve `false` y las otras dos no hacen nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `score(objective)`, `setScore(objective, value)`                 | Lee o fija la puntuación del jugador en un objetivo del marcador. Sin jugador, `score` devuelve 0 y `setScore` no hace nada. `setScore` lanza un error de script para un objetivo desconocido, con o sin jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `team()`                                                         | El nombre del equipo del jugador, o una cadena vacía cuando el jugador no tiene equipo o no hay jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `joinTeam(name)`                                                 | Pone al jugador en el equipo de ese nombre del pack, igual que lo hace la propia unión al equipo, por lo que se disparan las cartas `team_joined` y `team_left` y los eventos `team_join` y `team_leave`. Devuelve false para un nombre que ningún pack define o cuando no hay jugador, y true en cualquier otro caso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `teamScore(objective)`                                           | La puntuación del equipo del jugador en un objetivo del marcador. Devuelve 0 para un objetivo desconocido, para un jugador sin equipo o sin jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `addScore(objective, points)`                                    | Suma puntos al jugador en un objetivo de puntuación del archivo `scores` de un pack, igual que lo hace una baja o una carta, de modo que se aplican `individuals`, `teamTotals`, `ends` y las dimensiones de la regla, y una ronda que alcanza su puntuación termina. No hace nada con un objetivo que ningún pack puntúa, una vez terminada la ronda, o sin jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `roundRunning()`                                                 | `true` mientras haya una ronda en curso que termine y bloquee sus equipos; `false` entre rondas y cuando ninguna lo hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `rank(entity)`                                                   | La clave del rango de mob que tiró la entidad, como `mypack:elite`, o una cadena vacía cuando no tiene ninguno                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `dialog(id)`                                                     | Abre el diálogo con ese id para el jugador, sin hablante. Devuelve false cuando el id del diálogo no existe o no hay jugador, y true en cualquier otro caso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `run(kind, id, args)`                                            | Inicia una carta, diálogo, puerta, comando, ronda o zona para el jugador. `args` es un objeto de pares `key` y `value` que recibe una carta; los demás tipos lo ignoran. Devuelve false, y registra el motivo, cuando el pack no guarda ese id o hace falta un jugador y no hay ninguno. Cualquier otro tipo registra `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `loot(table)`                                                    | Tira la tabla de botín con ese id, como `minecraft:chests/simple_dungeon`, en la posición del jugador (el punto de aparición del mundo sin jugador), y devuelve las pilas como una lista                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `def(kind, id)`                                                  | El JSON cargado de una definición de ese tipo, como `cards` o `dialogs`, solo de lectura. El objeto está congelado, así que cambia una copia. Da `undefined`, y registra el motivo, para un tipo desconocido, un archivo que falta o no es válido, o cuando no se ejecuta ningún script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `emit(name, values)`                                             | Dispara el evento de script `pack:<name>` para las entradas de `scripts/events` que lo nombran, con `values` como sus enlaces. Devuelve true cuando una de ellas cancela, false en otro caso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `isDisabled(itemId)`                                             | Verdadero cuando [Bloques e ítems desactivados](04-crafting-loot-and-trade.md#bloques-e-ítems-desactivados) desactiva el ítem en la dimensión donde se ejecuta el script. Acepta un id como `minecraft:wool` o `minecraft:wool:5`; un id que ningún ítem tiene se registra en el log y devuelve false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `hearts()`                                                       | Los corazones del jugador según las reglas de corazones, como `10`; `0` sin jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `grantHearts(id)`                                                | Concede al jugador la recompensa o pérdida de corazones con ese `id`, ignorando su `when`. Devuelve true cuando se concede, false cuando no existe esa entrada, es una entrada `while_met` o se alcanza su límite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `gate(name)`                                                     | La puerta con esa clave o nombre de archivo, o un error de script cuando no existe. Su `open()` es true cuando la puerta admite al jugador del evento; `grant(player)` la abre para un jugador y `revoke(player)` la vuelve a cerrar, igual que hacen `/rdplserver gate grant` y `revoke`. `grant` devuelve false para una puerta de equipo cuando el jugador no tiene equipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `hasAdvancement(id)`                                             | `true` cuando el jugador tiene el logro                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `weight(player)`                                                 | El peso que lleva el jugador según la regla de pesos de ítems, tal como lo cuenta la barra de peso. 0 cuando no hay pesos definidos, o para un jugador que la regla no cuenta, como uno en modo creativo salvo que `creative` esté activado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `weightLimit(player)`                                            | El límite de peso del jugador, con sus bonificaciones incluidas. 0 cuando no hay pesos definidos                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `world.scan(player, match)`                                      | Cuenta los ítems que coinciden en el inventario del jugador y en las cajas de shulker que hay en él. `match` es un id de ítem, una forma `#`, o una función que recibe cada pila                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `world.scanAt(x, y, z, match)`                                   | El mismo recuento, para el bloque contenedor en esa posición. 0 en una reclamación donde el jugador no puede construir mientras `respectClaims` está activado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `world.capability(x, y, z, type)`                                | Devuelve el manejador del bloque en esa posición para `type`, que es `"items"`, `"fluids"` o `"energy"`. Primero se lo pide al bloque sin ninguna cara, luego con cada una de sus seis caras. `"items"` también acepta cualquier bloque de inventario simple. Devuelve `null` cuando el bloque no está cargado, no tiene ese manejador, está en una reclamación donde el jugador no puede construir mientras `respectClaims` está activado, o `type` es cualquier otra cosa                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `world.scanAt(who, match)`                                       | El mismo recuento, para el almacén de ítems de una entidad. `who` es la entidad o su UUID como texto. Devuelve 0 cuando la entidad no está cargada o no tiene almacén                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `world.capability(who, type)`                                    | Igual que la forma por posición, para el almacén de una entidad: `who` es la entidad o su UUID como texto, y `type` es `"items"`, `"fluids"` o `"energy"`. Devuelve `null` cuando la entidad no está cargada o no tiene almacén de ese tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `world.biome(x, y, z)`                                           | El id del bioma en la posición, como `minecraft:plains`. Devuelve `null` cuando la posición no está cargada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `world.caveRegion(x, y, z)`                                      | La clave de la región de cuevas en la posición, como `mypack:crystal`. Devuelve `null` fuera de cualquier región de cuevas o cuando la posición no está cargada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `world.nearest(kind, x, y, z)`                                   | La estructura más cercana de ese tipo, como un objeto con `x`, `y` y `z`, o `null`. `kind` es el nombre de una estructura que RDPL ha colocado, los mismos nombres que acepta `/rdpl goto`. Solo lee los lugares que RDPL ya registró, así que nunca busca en el mundo; las estructuras de vanilla se encuentran con `/locate`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `world.inStructure(x, y, z, id)`                                 | Verdadero cuando la posición está dentro de la estructura, o a menos de 32 bloques de una colocada. `id` es el nombre de una estructura de vanilla o el de una estructura colocada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `world.dimension()`                                              | Una vista de solo lectura de los rasgos de la dimensión del mundo, con `beds`, `respawn`, `respawnDimension`, `spawning`, `nether`, `dayLength`, `environments` (los nombres de los entornos activos) y `season` (el nombre de la estación, o `null`). Una dimensión sin definición muestra los valores de vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `playIntro()`                                                    | Reproduce la introducción del mundo para el jugador, con los archivos cuyas `when` y `requires` se cumplen para él, incluso uno con `once` que ya haya visto. Devuelve true cuando empieza. Devuelve false sin jugador, cuando el jugador ya está leyendo una introducción, en un cliente vanilla, o cuando ningún archivo aplica                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `environment(dimension)`                                         | Los nombres de los entornos activos de la dimensión con ese id, como `["default", "storm"]`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `season(dimension)`                                              | El nombre de la estación actual de la dimensión con ese id, o `null` cuando no tiene estaciones                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `world.placeStructure(template, x, y, z)`                        | Coloca una plantilla de estructura en la posición. Devuelve false cuando no existe esa plantilla o, con `respectClaims` activado, cuando alguna parte queda en una reclamación donde el jugador no puede construir                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `world.summon(id, x, y, z, nbt)`                                 | Invoca una entidad en la posición, con NBT opcional. Un NBT incorrecto lanza un error de script (`Bad entity NBT`), y la llamada devuelve false cuando no se puede crear la entidad o, con `respectClaims` activado, cuando la posición está en una reclamación donde el jugador no puede construir. Con NBT vacío, un mob también recibe la misma configuración inicial de aparición que una aparición natural                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |

#### El objeto rdpl de cliente

Un script de cliente recibe un `rdpl` más pequeño. Los miembros del servidor `data`, `runCommand`, `give`, `summon` y `sync`, y el resto de la tabla de arriba, no existen allí, y llamar a uno es un error de script que lo nombra.

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note.pling"); });
```

| Miembro                             | Qué hace                                                                                                                                                                     |
| ----------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`, `level`                   | El jugador y el mundo propios del cliente, solo para leer. `player` es `null` en `client_start` y `client_logout`                                                            |
| `synced(name)`                      | El valor sincronizado que el servidor envió a este cliente, o `null` si no hay ninguno asignado                                                                              |
| `memory()`                          | Un mapa guardado para todo el cliente, compartido por todos los scripts de cliente. Una recarga y salir de un mundo lo vacían                                                |
| `keyDown(key)`                      | Verdadero mientras esa tecla está pulsada, por el nombre que usa un archivo de teclas, como `key.keyboard.left.shift`. Un nombre desconocido da falso                        |
| `actionbar(text)`                   | Muestra un texto en la barra de acción                                                                                                                                       |
| `toast(title, text)`                | Muestra un aviso con ese título y texto                                                                                                                                      |
| `sound(id)`                         | Reproduce el evento de sonido a volumen completo y tono normal. Un id no registrado se anota y no suena nada                                                                 |
| `send(name, values)`                | Envía un mensaje al servidor, véase [Mensajes desde un cliente](#mensajes-desde-un-cliente)                                                                                  |
| `schedule(ticks, function)`         | Ejecuta la función tras esos ticks del cliente, y nunca antes de 1. Acepta los mismos tiempos que el `schedule` del servidor. Una recarga y salir de un mundo vacían la cola |
| `implement(interfaceName, methods)` | Lo mismo que en el servidor, para una clase de Java que espera un oyente. La llamada se ejecuta en el hilo del cliente, bajo el límite de 5 ms                               |

`java(className)` también está, igual que en el servidor. Las llamadas de dibujo no están en `rdpl`: un script de HUD las recibe como `draw`, véase [Scripts de HUD](#scripts-de-hud).

### Qué puede alcanzar un script

Todo script recibe `java(className)`: un script de evento, un script de ítem, una función de script de comando, una función programada, un script de registro y un script `calls`. Devuelve la clase con ese nombre completo, como `net.minecraft.item.ItemFood`, para que el script pueda llamar a sus métodos estáticos o construir un objeto con `new`. Puede cargar cualquier clase del classpath del juego, sin lista de permitidos, y no se rechaza ninguna clase, incluidas `java.lang.Runtime` y los objetos de reflexión. Si la clase todavía no está cargada, la llamada la carga e inicializa. Un nombre que no es una clase falla con `The class <name> was not found`. Una clase que necesita una clase que este lado no tiene, como un servidor que usa una clase cuyos métodos nombran tipos solo de cliente, falla con `The class <name> cannot be used on this side`, nombrando la clase que falta, y el servidor sigue funcionando. `Packages` no existe en ningún script.

`rdpl.implement(interfaceName, methods)` devuelve un objeto de Java que implementa la interfaz con ese nombre completo, para que un script pueda entregar un oyente a una clase de Java que lo espera. `methods` es un objeto cuyas propiedades de función son los métodos de la interfaz, como `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`. Una llamada al objeto ejecuta la función correspondiente en el hilo del servidor, con el mismo límite de tiempo y de ticks que cualquier otra ejecución de script. Los argumentos llegan a la función como valores de script, y su resultado se convierte al tipo de retorno del método. Un método que el objeto no tiene ejecuta el método por defecto de la interfaz cuando lo tiene; si no, devuelve el valor cero de su tipo de retorno (0, false o null) y registra una línea. `equals`, `hashCode` y `toString` actúan sobre el propio objeto. Una llamada desde cualquier hilo que no sea el del servidor no ejecuta el script, devuelve el valor cero y registra una línea. Una función que lanza un error se registra como cualquier fallo de script, y la llamada devuelve el valor cero.

### Límites

- Una ejecución se detiene tras 50 ms, y el error del log nombra el script. El motor comprueba el reloj cada 10000 instrucciones, así que una ejecución puede pasarse un poco del límite.
- Un `try`/`catch` no puede mantener viva una ejecución más allá de ese límite.
- Los errores se registran con la ruta del pack del script y nunca tumban el juego.
- `every` y los filtros se comprueban antes de ejecutar un script, así que los eventos que no coinciden cuestan casi nada.
- Los scripts se compilan una vez y se guardan en caché hasta `/rdplserver reload`.
- Un script de cliente se detiene tras 5 ms por ejecución. No hay ajuste para ello, y se aplica la misma comprobación del reloj cada 10000 instrucciones, así que puede pasarse un poco.
- Un script que falla o tarda demasiado tres veces seguidas se desactiva hasta la próxima recarga. Una ejecución limpia reinicia la cuenta, y los fallos cuentan contra el script, así que un script `tooltip` que falla en cada paso del ratón queda desactivado tras tres. En el servidor, `disableOnError` decide qué tipos hacen esto.
- Un script de cliente que se desactiva, o falla, solo se anota en `logs/rdpl.log` de la carpeta de ejecución del cliente. Nadie lo recibe en el chat.
- Un mensaje enviado con `rdpl.send` tiene como máximo 2048 bytes de JSON bajo un nombre de como máximo 96 caracteres, y el servidor acepta uno por jugador cada `every` ticks. Véase [Mensajes desde un cliente](#mensajes-desde-un-cliente).

### Ajustes de scripts

*scripts*

Estos están en la categoría `scripts` de la configuración, y `scriptLevel` en `commands`. `commandLevels` no está en la configuración: va en los `settings` de una [plantilla de mundo](06-the-world-1.md#plantillas-de-mundo).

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

| Clave                   | Valor                              | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ----------------------- | ---------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `disableOnError`        | lista de tipos de evento, o `none` | vacío       | Los tipos que apagan un script hasta la siguiente recarga cuando falla o tarda demasiado. Vacío mantiene el valor por defecto: todos los tipos salvo `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` y `player_login`. `none` no apaga ningún script. Una lista reemplaza el conjunto por defecto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `errorLogLimit`         | número entero, `0` para sin límite | `0`         | Cuántos errores nombra el log para un script. Al llegar al límite, una línea dice que el script ha registrado esa cantidad, y sus errores posteriores no se registran hasta la siguiente recarga                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `timeLimitMs`           | milisegundos, al menos 1           | `50`        | Cuánto puede durar una ejecución de un script antes de detenerla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `tickBudgetMs`          | milisegundos, `0` para sin límite  | `0`         | Lo máximo que pueden usar todos los scripts juntos en un tick del servidor. Una ejecución que empezaría después de eso espera al siguiente tick, y las funciones programadas que toca ejecutar esperan en la cola                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `maxScheduledPerScript` | número entero, `0` para sin límite | `0`         | Cuántas funciones programadas puede tener en espera un script a la vez. Las que sobran se descartan                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `respectClaims`         | `true` o `false`                   | `false`     | `true`: `placeStructure`, `summon`, la forma de posición de `capability` y de `scanAt` rechazan un punto dentro de una reclamación en la que el jugador del script no puede construir. Sin jugador, cualquier reclamación rechaza. `false` ignora las reclamaciones                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `commands.scriptLevel`  | `0` a `4`                          | `2`         | El nivel de permiso con el que `rdpl.runCommand` ejecuta su comando. `2` permite lo que puede un bloque de comandos, `4` cualquier cosa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `commandLevels`         | lista de `name=level`              | vacía       | Se fija en los `settings` de una [plantilla de mundo](06-the-world-1.md#plantillas-de-mundo), como `["gate=3", "weight own=0", "talk open=2"]`. El nivel de permiso de cada parte de `/rdplserver`, una entrada `name=level` por parte, en la escala que usa `goto`: `4` cierra una parte a todos, `3` a un operador, `2` también a un bloque de comandos, `0` a cualquiera. Una parte no listada conserva su propio nivel: `2` para `card`, `data`, `portway`, `environment`, `season`, `portal` y `talk open`; `0` para `intro`, `team`, `round`, `game`, `sneak`, `talk` y `weight own`, que es simplemente `/rdplserver weight` leyendo tu propio peso; el ajuste `commandLevel` de reclamaciones para `claim`, `unclaim` y `claims`; y `3` para todas las demás. `goto` y `game` mantienen `gotoLevel` y `gameLevels`. El autocompletado con Tab solo ofrece las partes que puede ejecutar quien escribe el comando |

## La capa de control

*control*

Todo lo que detiene o cambia la generación está agrupado, y cada grupo tiene una clave en la categoría `control` de la configuración con tres valores:

| Valor     | Qué significa                                                                  |
| --------- | ------------------------------------------------------------------------------ |
| `default` | Decide el pack. Los valores por defecto de este mod rellenan lo que deja fuera |
| `global`  | Se ignoran los ajustes del pack y se usan los valores por defecto de este mod  |
| `off`     | El grupo se desactiva por completo y ningún pack puede activarlo               |

Los grupos son `ores`, `biomes`, `generators`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands` y `server`.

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

Con el control de un grupo en `default` estos ganan, en `global` se ignoran y se usan los valores por defecto, y en `off` todo el grupo no hace nada digan lo que digan los packs.

[Contenido](../../HOWTO.md#español) · [← Anterior](08-game-modes.md) · [Siguiente →](09-control-2.md)
