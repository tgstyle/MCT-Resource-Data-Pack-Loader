[Contenido](../../HOWTO.md#español) · [← Anterior](10-other-mods.md)

# Referencia

## Listas de valores

*referencia*

### Nombres aceptados

*listas de valores*

Estos son los nombres que acepta el analizador siempre que las tablas anteriores dicen "uno de los materiales", y así sucesivamente. Todo lo que no se reconoce se registra y se sustituye por el valor por defecto.

**Materiales de bloque.** `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`. El juego en sí ya no tiene materiales; cada nombre hace lo que hacía ese material en 1.12.2: fija el color del mapa, si el bloque necesita una herramienta para soltar algo, cómo lo tratan los pistones, si la lava lo prende, si el líquido que fluye lo arrastra y si un bloque colocado lo sustituye.

**Tipos de sonido.** `wood`, `ground`, `plant`, `stone`, `metal`, `glass`, `cloth`, `sand`, `snow`, `ladder`, `anvil`, `slime`.

**Colores de mapa.** `air`, `grass`, `sand`, `cloth`, `tnt`, `ice`, `iron`, `foliage`, `snow`, `clay`, `dirt`, `stone`, `water`, `wood`, `quartz`, `adobe`, `magenta`, `light_blue`, `yellow`, `lime`, `pink`, `gray`, `silver`, `cyan`, `purple`, `blue`, `brown`, `green`, `red`, `black`, `gold`, `diamond`, `lapis`, `emerald`, `obsidian`, `netherrack`.

**Capas de renderizado.** `solid`, `cutout`, `cutout_mipped`, `translucent`. Si se deja vacío, el bloque elige una adecuada a su tipo.

**Rarezas.** `common`, `uncommon`, `rare`, `epic`.

**Partículas de antorcha.** `none`, `flame`, `colored`. `colored` usa `particleColor`.

**Clases de herramienta.** `pickaxe`, `axe`, `shovel`, `hoe`, `sword`.

**Ranuras de armadura.** `head` o `helmet`, `chest` o `chestplate`, `legs` o `leggings`, `feet` o `boots`.

**Tintes.** `biome`, `none`, o un color hexadecimal de seis dígitos. Los colores en cualquier parte de una definición son hexadecimales, con o sin un `#` inicial.

**Selectores de ítem.** Donde una lista admite nombres de ítem (un archivo de desactivación o de bloqueo, las `inputs` de un archivo de receta, una lista de textos emergentes), `"@tab:<id>"` representa cada ítem de la pestaña creativa con ese id, como `"@tab:building_blocks"` o `"@tab:minecraft:tools_and_utilities"`. Sin espacio de nombres se entiende `minecraft`. Una pestaña desconocida registra un único error que nombra el selector y las pestañas conocidas, y no selecciona nada.

**Comportamientos** para `behavesAs`. `till`, `path`, `bush`, `animals`.

**Tipos de planta** para `plantTypes`. `plains`, `desert`, `beach`, `cave`, `water`, `nether`, `crop`. Solo en 1.20.1; 1.21.1 lee la clave y la ignora.

**Tipos de bioma**, las palabras que representan una etiqueta de bioma siempre que una tabla dice "lista de tipos de bioma", en `biomeTypes`, en los `types` de un bioma, en los `roles` de una plantilla y en una sección `biomes`: `ocean`, `deepocean`, `beach`, `river`, `mountain`, `mesa`, `hills`, `coniferous`, `jungle`, `forest`, `savanna`, `overworld`, `nether`, `end`, `hot`, `cold`, `sparse`, `dense`, `wet`, `dry`, `spooky`, `dead`, `lush`, `mushroom`, `magical`, `rare`, `plateau`, `modified`, `water`, `desert`, `plains`, `swamp`, `sandy`, `snowy`, `wasteland`, `void`. Las palabras de vanilla se corresponden con las etiquetas `minecraft:is_*` y el resto con las etiquetas de convención, `forge:is_*` en 1.20.1 y `c:is_*` en 1.21.1. Una etiqueta escrita completa, `minecraft:is_forest` o `#minecraft:is_forest`, se toma tal cual. No se distinguen mayúsculas, así que el `FOREST` de 1.12.2 sigue leyéndose.

**Roles** para los `roles` de una plantilla de mundo. Cualquier palabra de tipo de bioma de las anteriores: cada una nombra un bioma que ocupa los biomas con esa etiqueta una vez que el bloqueo los ha eliminado, de modo que `"ocean": "mypack:ruby_ocean"` pone el océano de rubí allí donde se bloqueó un océano.

**Estructuras** para las `structures` de una plantilla de mundo y para las listas propias del grupo `structures`: los nombres de 1.12.2 `villages`, `mineshafts`, `strongholds`, `temples`, `monuments`, `mansions`, `netherbridges` y `endcities`, o cualquier conjunto de estructuras que traiga el juego o un mod, como `pillager_outposts`, `ancient_cities`, `trail_ruins`, `shipwrecks`, `ocean_ruins`, `ruined_portals`, `nether_fossils`, `buried_treasures`, `desert_pyramids`, `jungle_temples`, `igloos`, `swamp_huts`, `woodland_mansions`, `ocean_monuments`, `nether_complexes`, `end_cities`. Un nombre de 1.12.2 se lee como los conjuntos que representaba, así que `temples` son las pirámides, los templos de la jungla, los iglús y las chozas de pantano juntos. También se leen los nombres de populate de 1.12.2, como las partes del mundo de esta versión que representan: `caves` los tallados de cuevas (las cuevas de ruido son `noiseCaves`), `ravines` los cañones, `dungeons` las salas de monstruos, `lavalakes` los lagos de lava, `netherlava` los manantiales de lava abiertos del Nether, `fire` los parches de fuego del Nether, `glowstone` su piedra luminosa, `ice` la capa superior helada y `animals` los animales colocados al crearse un chunk. `waterlakes` se acepta y no hace nada, ya que esta versión no tiene lagos de agua.

**Tipos de criatura** para las apariciones y tasas de los biomas. `creature`, `monster`, `ambient`, `water`. La aparición de una variante de entidad también admite por nombre las demás listas de esta versión, como `water_ambient` o `underground_water_creature`.

**Tipos de mineral** para `oreTypes`. `COAL`, `IRON`, `COPPER`, `GOLD`, `REDSTONE`, `DIAMOND`, `LAPIS`, `EMERALD`, `QUARTZ`, `DIRT`, `GRAVEL`, `DIORITE`, `GRANITE`, `ANDESITE`, `TUFF`, `CLAY`, `SILVERFISH`, `CUSTOM` para cualquier otro mineral.

**Tipos de daño** para los `immuneTo` de una variante de entidad, en cualquier caja y con o sin guiones bajos. Los nombres de 1.12.2, cada uno abarcando lo que abarcaba allí: `inFire` (una hoguera también), `onFire` (una bola de fuego que nadie disparó también), `lava`, `hotFloor`, `inWall` (el borde del mundo también), `cramming`, `drown`, `starve`, `cactus`, `fall`, `flyIntoWall`, `outOfWorld` (`/kill` también), `generic`, `magic`, `indirectMagic`, `wither`, `anvil`, `fallingBlock`, `dragonBreath`, `fireworks`, `lightningBolt`, `thorns`, `arrow`, `fireball`, `thrown`, `mob` para el golpe de una criatura, el escupitajo de una llama, la bala de un shulker o la calavera de un wither, `player` para el golpe de un jugador, `explosion` para una explosión que nadie provocó, como la de una cama, y `explosion.player` para una explosión que provocó una criatura o un jugador, un creeper o TNT encendido. El daño propio de esta versión también tiene nombres: `fire` para cualquiera de los dos tipos de quemadura, `lightning`, `void`, `freeze`, `dryOut` y `sweetBerry`. Cualquier otra cosa se lee como un id de tipo de daño, `minecraft:sonic_boom` o uno propio de un mod.

**Nombres de sonido** para los `sounds` de una variante de entidad, el `openSound` de un cofre con cerradura y el `sound` de un portal: cualquier evento de sonido registrado, del juego, de un mod o uno que un pack añade mediante `sounds`. Un nombre de 1.12.2 se lee como el nombre que tiene ahora ese sonido, así que `entity.endermen.scream` reproduce `entity.enderman.scream`, `block.cloth.step` reproduce `block.wool.step`, `entity.small_slime.squish` reproduce `entity.slime.squish_small` y `record.cat` reproduce `music_disc.cat`. Las cuatro imitaciones de loro que esta versión eliminó, del enderman, el oso polar, el lobo y el piglin zombificado, no reproducen nada.

### Entradas de lista de biomas

*listas de valores*

Cada entrada de `biomeNames`, `biomeWhitelist` y `flatBedrockBiomes` es un nombre simple o uno de estos objetos.

```json
["minecraft:badlands", "#minecraft:is_ocean", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#minecraft:is_deep_ocean", "minecraft:cold_ocean"]}]}]
```

| Forma                    | Coincide con                                                                                          |
| ------------------------ | ----------------------------------------------------------------------------------------------------- |
| `"name"`                 | Un nombre amigable o un nombre de registro completo                                                   |
| `"#tag"`                 | Biomas en una etiqueta de bioma, como `#minecraft:is_ocean`, o una palabra de tipo de bioma, `#ocean` |
| `{"regex": "<pattern>"}` | Biomas cuyo nombre de registro completo, como `minecraft:ocean`, coincide con todo el patrón          |
| `{"and": [<entries>]}`   | Biomas que coinciden con todas las entradas de dentro                                                 |
| `{"or": [<entries>]}`    | Biomas que coinciden con al menos una entrada de dentro                                               |

## Claves de tecla, HUD y eventos de cliente

*referencia*

Las claves de los cinco archivos del pack que se ejecutan en el cliente. Cada sección tiene sus propias reglas en [Archivos de teclas](09-control-1.md#archivos-de-teclas), [Archivos de nombres de mod](09-control-1.md#archivos-de-nombres-de-mod), [Archivos de HUD](09-control-1.md#archivos-de-hud), [Eventos de cliente](09-control-1.md#eventos-de-cliente) y [Archivos de visor de recetas](10-other-mods.md#archivos-de-visor-de-recetas).

### Claves de tecla

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| Clave      | Obligatorio | Valor                | Por defecto | Qué hace                                                                                                                                                                                                                                                  |
| ---------- | ----------- | -------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | no          | lista de textos      | ninguno     | Mods, espacios de nombres u opciones `config:` que deben estar presentes                                                                                                                                                                                  |
| `key`      | sí          | nombre de tecla      | ninguno     | La tecla pulsada, como `key.keyboard.g` o `key.mouse.left`                                                                                                                                                                                                |
| `name`     | sí          | texto                | ninguno     | La etiqueta en la pantalla de controles; una clave de idioma se traduce                                                                                                                                                                                   |
| `category` | no          | texto                | `RDPL`      | El grupo en la pantalla de controles                                                                                                                                                                                                                      |
| `runs`     | no          | texto                | ninguno     | Se inicia para el jugador al pulsar                                                                                                                                                                                                                       |
| `cooldown` | no          | ticks enteros        | `0`         | El tiempo mínimo entre dos pulsaciones                                                                                                                                                                                                                    |
| `command`  | no          | nombre en minúsculas | ninguno     | Un comando del pack para la misma acción; necesita un `runs` que sea una función. Aparece tras `/reload` o tras reiniciar                                                                                                                                 |
| `when`     | no          | objeto               | ninguno     | Condiciones que el cliente puede comprobar; mientras no se cumplan, una pulsación no envía nada. Una clave que solo puede comprobar el servidor hace que se ignore todo el archivo. Las mismas claves que el [When](08-game-modes.md#cuándo) de una carta |

Una recarga aplica una tecla o categoría cambiada y conserva una tecla que el jugador haya reasignado. Un keybind nuevo o renombrado necesita un reinicio. Uno eliminado o renombrado permanece en la pantalla de controles hasta que se reinicie el juego y no hace nada, y el log lo indica una vez.

### Claves de nombres de mod

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| Clave         | Obligatorio    | Valor            | Por defecto | Qué hace                                                                                  |
| ------------- | -------------- | ---------------- | ----------- | ----------------------------------------------------------------------------------------- |
| `requires`    | no             | lista de cadenas | ninguno     | Mods, espacios de nombres u opciones `config:` que deben estar presentes                  |
| `mod`         | sí             | id de mod        | ninguno     | El mod cargado que se renombra; un mod que no está cargado se ignora                      |
| `name`        | una de las dos | texto            | ninguno     | El nuevo nombre en la lista de mods y en la línea de JEI y HWYLA de los textos emergentes |
| `description` | una de las dos | texto            | ninguno     | La nueva descripción en la lista de mods                                                  |

### Claves de HUD

```json
{ "anchor": "top_right", "offset": [-8, 8], "show": { "synced": "mana", "above": 0 }, "parts": [ { "type": "text", "text": "{mana} / {mana_max}" } ] }
```

| Dónde   | Clave                                 | Valor                                                                                              | Por defecto          | Qué hace                                                                                                                                      |
| ------- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| archivo | `requires`                            | lista de textos                                                                                    | ninguno              | Mods, espacios de nombres u opciones `config:` que deben estar presentes                                                                      |
| archivo | `anchor`                              | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom`, `bottom_right` | `top_left`           | Dónde se sitúa la fila                                                                                                                        |
| archivo | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | Mueve la fila desde su ancla, en píxeles                                                                                                      |
| archivo | `show`                                | objeto                                                                                             | siempre              | Cuándo se muestra la fila                                                                                                                     |
| archivo | `parts`                               | lista                                                                                              | ninguno              | Las partes, dibujadas de izquierda a derecha                                                                                                  |
| show    | `synced`                              | nombre de valor sincronizado                                                                       | ninguno              | El valor sincronizado que prueban las claves de abajo                                                                                         |
| show    | `is`, `isNot`                         | texto, número o verdadero/falso                                                                    | ninguno              | Igual a, o distinto de                                                                                                                        |
| show    | `atLeast`, `atMost`, `above`, `below` | número                                                                                             | ninguno              | Límites numéricos; `above` y `below` son estrictos                                                                                            |
| show    | `set`                                 | booleano                                                                                           | `true`               | `false` muestra solo mientras el valor no está asignado                                                                                       |
| show    | `data`                                | una comprobación o una lista                                                                       | ninguno              | Comprobaciones como en datos sincronizados                                                                                                    |
| show    | `stage`, `notStage`                   | nombre de fase o lista                                                                             | ninguno              | Se muestra con, o sin, estas fases                                                                                                            |
| show    | `holds`                               | id de ítem, etiqueta `#` o `*`                                                                     | ninguno              | Se muestra mientras una mano sostiene una coincidencia                                                                                        |
| show    | `screen`                              | `none`, `any`, o un nombre de clase de pantalla                                                    | `any`                | Qué pantalla puede estar abierta                                                                                                              |
| show    | `when`                                | objeto                                                                                             | ninguno              | Las claves de [When](08-game-modes.md#cuándo) de una carta que el cliente puede comprobar; una clave solo de servidor se registra y se ignora |
| parte   | `type`                                | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line`, `script`                           | ninguno              | La parte a dibujar                                                                                                                            |
| parte   | `script`, `scriptFile`                | JavaScript, o una ruta bajo `scripts/`                                                             | ninguno              | Lo que ejecuta una parte `script`, véase [Scripts de HUD](09-control-1.md#scripts-de-hud)                                                     |
| parte   | `text`                                | texto con `{name}`                                                                                 | vacío                | Texto de una parte de texto                                                                                                                   |
| parte   | `texture`                             | `namespace:path`                                                                                   | ninguno              | Imagen de un icono, o de un rectángulo                                                                                                        |
| parte   | `item`                                | id de ítem                                                                                         | ninguno              | Ítem de una parte de ítem                                                                                                                     |
| parte   | `value`, `max`                        | número o `{name}`                                                                                  | `0`, `100`           | Relleno de la barra, frente a `max`                                                                                                           |
| parte   | `color`                               | color hexadecimal                                                                                  | `#FFFFFF`            | Color del relleno de la barra, del rectángulo o de la línea                                                                                   |
| parte   | `back`                                | color hexadecimal                                                                                  | `#000000`            | Fondo de una barra                                                                                                                            |
| parte   | `from`, `to`                          | colores hexadecimales para un degradado                                                            | `#FFFFFF`, `#000000` | Inicio y fin del degradado                                                                                                                    |
| parte   | `to`                                  | `[x, y]` para una línea                                                                            | ninguno              | Punto final de una línea, relativo a la parte                                                                                                 |
| parte   | `direction`                           | `vertical` u `horizontal`                                                                          | `vertical`           | Dirección de un degradado                                                                                                                     |
| parte   | `width`, `height`                     | píxeles enteros                                                                                    | según el tipo        | Tamaño de la parte                                                                                                                            |
| parte   | `x`, `y`, `alpha`                     | píxeles enteros; de 0 a 1                                                                          | `0`, `1`             | Desplazamiento y nivel de transparencia                                                                                                       |

Una parte lee estos nombres integrados como si fueran valores sincronizados: `screen_width`, `screen_height`, `mouse_x`, `mouse_y`, `weight` (lo que llevas), `weight_max`, `season` (texto), `day` y `hunger`. Un valor sincronizado con el mismo nombre nunca se muestra, y las comprobaciones `synced` y `data` de `show` no ven los integrados.

### Claves de eventos de cliente

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note_block.pling" }
```

| Clave        | Obligatorio                | Valor                                                                                                                                                  | Por defecto | Qué hace                                                                  |
| ------------ | -------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ | ----------- | ------------------------------------------------------------------------- |
| `requires`   | no                         | lista de textos                                                                                                                                        | ninguno     | Mods, espacios de nombres u opciones `config:` que deben estar presentes  |
| `event`      | sí                         | `client_start`, `client_login`, `client_logout`, `client_tick`, `debug_text`, `block_highlight`, `tooltip`, `screen_open`, `key_press`, `client_event` | ninguno     | El tipo                                                                   |
| `every`      | no                         | ticks enteros, al menos 1                                                                                                                              | `20`        | Solo para `client_tick`                                                   |
| `filter`     | no                         | `dimension`; también `item` para `tooltip`, `block` e `item` para `block_highlight`                                                                    | todos       | Qué eventos cuentan                                                       |
| `when`       | no                         | objeto                                                                                                                                                 | ninguno     | Condiciones que el cliente puede comprobar; las demás rechazan la entrada |
| `show`       | no                         | lista de ids de HUD                                                                                                                                    | ninguno     | Elementos del HUD a mostrar                                               |
| `hide`       | no                         | lista de ids de HUD                                                                                                                                    | ninguno     | Elementos del HUD a ocultar                                               |
| `sound`      | no                         | id de sonido                                                                                                                                           | ninguno     | Sonido a reproducir, en la categoría de interfaz y sin posición           |
| `volume`     | no                         | número                                                                                                                                                 | `1.0`       | Volumen del sonido                                                        |
| `pitch`      | no                         | número                                                                                                                                                 | `1.0`       | Tono del sonido                                                           |
| `line`       | `debug_text` obligatoria   | texto con `{name}`                                                                                                                                     | ninguno     | Línea F3 añadida                                                          |
| `side`       | no                         | `left` o `right`                                                                                                                                       | `left`      | Columna F3 de la línea                                                    |
| `color`      | no                         | color hexadecimal                                                                                                                                      | `#000000`   | Color de la caja para `block_highlight`                                   |
| `alpha`      | no                         | de 0 a 1                                                                                                                                               | `0.4`       | Transparencia de la caja para `block_highlight`                           |
| `script`     | no                         | texto                                                                                                                                                  | ninguno     | JavaScript en línea, no con `scriptFile`                                  |
| `scriptFile` | no                         | ruta bajo `scripts/`, que termina en `.js`                                                                                                             | ninguno     | Archivo de script del mismo namespace                                     |
| `key`        | `key_press` obligatoria    | id de tecla                                                                                                                                            | ninguno     | Tecla que escucha la entrada                                              |
| `class`      | `client_event` obligatoria | nombre completo de la clase de evento                                                                                                                  | ninguno     | Clase de evento que escuchar                                              |
| `bus`        | no                         | `forge`                                                                                                                                                | `forge`     | Bus de la clase, solo `client_event`. Solo se acepta `forge`              |
| `subclasses` | no                         | booleano                                                                                                                                               | `false`     | Ejecutar también para las clases que extienden `class`                    |
| `priority`   | no                         | `highest`, `high`, `normal`, `low`, `lowest`                                                                                                           | `low`       | Dónde se sitúa el listener en el bus, solo `client_event`                 |

Las claves de `when` de un evento de cliente que el cliente no puede leer rechazan la entrada: `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, y las claves de marcador y suerte. Un `when` con `script` también se rechaza. `hud_draw` es una parte de tipo `script` de un archivo de HUD, no un tipo aquí, y `screen_close` se rechaza al cargar. Scripts: [Eventos de cliente](09-control-1.md#eventos-de-cliente).

### Claves de visor

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"], "anyCategory": false }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| Clave            | Obligatorio | Valor                                                                        | Por defecto | Qué hace                                                                                                                                                                                                                                                                                             |
| ---------------- | ----------- | ---------------------------------------------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | no          | lista de textos                                                              | ninguno     | Mods, espacios de nombres u opciones `config:` que deben estar presentes                                                                                                                                                                                                                             |
| `info`           | no          | lista de objetos con `items` y `text`                                        | ninguno     | Una página de descripción en JEI para los ítems listados; `text` es una clave de idioma. `*` no se admite en `items`                                                                                                                                                                                 |
| `hide_recipes`   | no          | selector de recetas, más `types` con ids de categoría de JEI y `anyCategory` | ninguno     | Oculta las recetas de fabricación que elige el selector, y cada categoría de `types`. `anyCategory`: `true` aplica `inputs` y `outputs` a las recetas de cada categoría de JEI, juzgando solo pilas de ítems; `names`, `regex`, `namespaces` y `groups` siguen eligiendo solo recetas de fabricación |
| `anyCategory`    | no          | `true` o `false`, dentro de `hide_recipes`                                   | `false`     | Véase `hide_recipes`                                                                                                                                                                                                                                                                                 |
| `add_items`      | no          | lista de ids de ítem, `{nbt}` permitido                                      | ninguno     | Pilas de ítems añadidas a la lista de ítems de JEI; uno que solo difiere en NBT necesita `subtypes`                                                                                                                                                                                                  |
| `hide_items`     | no          | lista de nombres de bloques e ítems, `#tag` o `*` permitidos                 | ninguno     | Ítems ocultos de la lista de ítems de JEI; `*` son todos los ítems                                                                                                                                                                                                                                   |
| `withPlacedForm` | no          | `true` o `false`                                                             | `false`     | `true` también oculta, para cada ítem de `hide_items`, el ítem en el que se coloca                                                                                                                                                                                                                   |
| `hide_fluids`    | no          | lista de ids de fluido                                                       | ninguno     | Fluidos ocultos de la lista de ingredientes de JEI                                                                                                                                                                                                                                                   |
| `subtypes`       | no          | objeto, de id de ítem a lista de claves NBT                                  | ninguno     | Claves NBT que hacen que las pilas de un ítem cuenten como entradas distintas                                                                                                                                                                                                                        |
| `catalysts`      | no          | lista de objetos con `category` e `items`                                    | ninguno     | Ítems que se muestran como catalizador de una categoría de JEI                                                                                                                                                                                                                                       |
| `groups`         | no          | lista de objetos                                                             | ninguno     | No soportado en JEI: se registra una vez y no se muestra                                                                                                                                                                                                                                             |
| `drops`          | no          | `true` o `false`                                                             | `false`     | `true` añade una página de información de JEI a cada ítem que dan los archivos `mob_drops` o `block_drops`, con la lista de dónde cae. El jugador de un servidor dedicado ve las páginas desde los packs de su propio cliente                                                                        |
| `categories`     | no          | lista de objetos de categoría                                                | ninguno     | Añade categorías de JEI propias, véase abajo                                                                                                                                                                                                                                                         |

Una categoría propia:

```json
{ "categories": [ { "id": "ritual", "title": "mypack.jei.ritual", "icon": "minecraft:torch", "rows": [ { "inputs": ["minecraft:iron_ingot", "minecraft:redstone"], "outputs": ["mypack:rune_blade"], "text": "mypack.jei.ritual.night" } ], "catalysts": ["minecraft:crafting_table"] } ] }
```

| Dónde     | Clave       | Obligatoria | Valor                    | Por defecto | Qué hace                                                                                                          |
| --------- | ----------- | ----------- | ------------------------ | ----------- | ----------------------------------------------------------------------------------------------------------------- |
| categoría | `id`        | sí          | texto                    | ninguno     | Nombra la categoría, `resourcedatapackloader:viewer_<id>` en JEI; letras minúsculas, dígitos, `/`, `.`, `_` y `-` |
| categoría | `title`     | no          | clave de idioma o texto  | el id       | El título de la pestaña                                                                                           |
| categoría | `icon`      | no          | id de ítem               | ninguno     | La imagen de la pestaña                                                                                           |
| categoría | `rows`      | sí          | lista de objetos de fila | ninguno     | Una receta cada una                                                                                               |
| categoría | `catalysts` | no          | lista de ids de ítem     | ninguno     | Ítems que se muestran como catalizador de la categoría                                                            |
| fila      | `inputs`    | sí          | de 1 a 9 ids de ítem     | ninguno     | Lo que entra                                                                                                      |
| fila      | `outputs`   | sí          | de 1 a 9 ids de ítem     | ninguno     | Lo que sale                                                                                                       |
| fila      | `text`      | no          | clave de idioma o texto  | ninguno     | Una línea que se muestra con la receta                                                                            |

Una categoría sin `id` o sin una fila útil se omite, y también una fila sin `inputs` y `outputs` o con más de 9 de cualquiera; el log dice por qué. JEI también recibe una categoría para cada tipo de conversión en el mundo que tenga un pack, `resourcedatapackloader:item_in_fluid`, `resourcedatapackloader:burn`, `resourcedatapackloader:explosion` y `resourcedatapackloader:piston`, sin que haga falta un archivo de visor. Una conversión con un `when` o un script se marca como Conditional.

## Lista de carpetas

*referencia*

Todas las carpetas, con su ruta completa y un enlace a la sección que las describe, están en [Dónde van los archivos](01-getting-started.md#dónde-van-los-archivos).

## Comandos

*referencia*

### Tus propios comandos

*comandos*

`/rdpl` se ejecuta en tu propio equipo y no necesita permisos, porque todo lo que toca es tuyo. Una recarga vuelve a examinar la carpeta que posees y actualiza tus propios recursos; no llega a ningún servidor, así que la copia del servidor se recarga con `/rdplserver reload`. En un jugador las dos son una misma máquina, así que `/rdpl reload` es también lo que vuelve a aplicar tus [sobrescrituras de propiedades](03-blocks-and-items-2.md#sobrescritura-de-propiedades) y vuelve a formar tus equipos.

| Comando                                                                                                    | Nivel           | Qué hace                                                                                                                                                                                                                   |
| ---------------------------------------------------------------------------------------------------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                               | ninguno         | Todos los packs cargados, su prioridad y lo que contienen. Haz clic en un pack para buscar un archivo en él                                                                                                                |
| `/rdpl which <namespace:path>`                                                                             | ninguno         | Qué pack aporta un archivo dado y a qué packs eclipsa                                                                                                                                                                      |
| `/rdpl reload`                                                                                             | ninguno         | Vuelve a examinar la carpeta y recarga todo, incluida la recarga de recursos del propio juego                                                                                                                              |
| `/rdpl reload <group>`                                                                                     | ninguno         | Recarga solo un tipo: `textures`, `models`, `languages`, `sounds` o `shaders`                                                                                                                                              |
| `/rdpl unused`                                                                                             | ninguno         | Archivos de tus packs que nadie ha pedido todavía, normalmente una errata en una ruta                                                                                                                                      |
| `/rdpl config unused`                                                                                      | ninguno         | Archivos de opciones de `rdploader/config` que ya no define ningún pack instalado                                                                                                                                          |
| `/rdpl config prune`                                                                                       | ninguno         | Elimina esos archivos                                                                                                                                                                                                      |
| `/rdpl pixelmap <namespace:path>`                                                                          | ninguno         | En qué resultó un [mapa de píxeles](03-blocks-and-items-1.md#texturas-escritas-como-mapas-de-píxeles), carácter por carácter                                                                                               |
| `/rdpl biome`, `biome list`, `biome list all`                                                              | ninguno         | Todos los biomas que pueden generarse y su id; `all` incluye los que nada puede generar                                                                                                                                    |
| `/rdpl biome here`                                                                                         | ninguno         | El bioma en el que estás: su nombre, id y número                                                                                                                                                                           |
| `/rdpl dumpregistry`                                                                                       | el del servidor | Enlazado. Escribe cada id de bloque e ítem, con sus estados de bloque y su NBT por defecto, en `rdpl-registry.txt` en la carpeta del servidor                                                                              |
| `/rdpl biome find <name>`                                                                                  | el del servidor | Enlazado. Se pasa palabra por palabra a `/rdplserver`, que decide, así que consulta la tabla de abajo                                                                                                                      |
| `/rdpl team`                                                                                               | ninguno         | Los bandos que ha puesto en juego un pack, cada uno con su color, a cuál perteneces y quién lidera cada uno                                                                                                                |
| `/rdpl team join [name]`                                                                                   | ninguno         | Únete a un bando. Solo se ofrecen los bandos que un pack deja abiertos; no puedes entrar en un bando de mobs. Si omites el nombre, se te asigna al bando con menos jugadores entre los que admiten jugadores por `balance` |
| `/rdpl team leave`                                                                                         | ninguno         | Abandona el bando en el que estás                                                                                                                                                                                          |
| `/rdpl team vote <player>`                                                                                 | ninguno         | Vota por quién lidera tu bando, cuando el pack elige a su líder por votación. Un empate deja el bando sin líder                                                                                                            |
| `/rdpl team claim`                                                                                         | ninguno         | Toma el liderazgo de tu bando, cuando el pack permite reclamarlo y nadie en el bando lo ejerce                                                                                                                             |
| `/rdpl team members [side]`                                                                                | el del servidor | Enlazado. Los jugadores de cada bando, o del bando que se nombre                                                                                                                                                           |
| `/rdpl round end`                                                                                          | el del servidor | Enlazado. Termina la ronda en curso por el final normal, lanzando `round_end`. Para un operador                                                                                                                            |
| `/rdpl round scores`                                                                                       | el del servidor | Enlazado. La puntuación de cada bando en esta ronda                                                                                                                                                                        |
| `/rdpl intro [player] [now]`                                                                               | el del servidor | Enlazado. Vuelve a reproducir la introducción en la próxima entrada, o con `now` al instante. Para otro jugador hace falta ser operador                                                                                    |
| `/rdpl locate`, `goto`, `vein`, `gate`, `pregen`, `intro`, `team`, `round`, `dimensions`, `oregen`, `game` | el del servidor | Enlazado. Se pasa palabra por palabra a `/rdplserver`, que decide, así que consulta la tabla de abajo                                                                                                                      |

**Qué subcomandos del servidor están enlazados, y por qué el resto no.** `locate`, `goto`, `vein`, `gate`, `pregen`, `intro`, `team`, `round`, `dimensions`, `oregen` y `game` solo pueden referirse al servidor, ya que solo el servidor conoce el mundo, sus jugadores y sus rondas, así que `/rdpl` se los traspasa. En un jugador, el autocompletado tras uno de ellos ofrece lo que ofrecería `/rdplserver`; en un servidor, `goto` ofrece los nombres de estructuras de vanilla. El resto, `reload`, `list`, `which`, `unused`, `config`, `pixelmap` y `biome`, conservan su propio significado sobre tus packs y tu cliente. La comprobación de permisos del propio servidor decide un comando enlazado, de modo que un cliente no puede ni burlarlo ni recibir una respuesta fabricada.

**Edición del día a día:** F3+T recarga texturas, modelos y archivos de idioma, y `/reload` los datos del servidor. Usa `/rdpl reload` cuando *añadas* o *elimines* un archivo, ya que eso cambia lo que contiene la carpeta.

### Comandos de servidor

*comandos*

En un servidor dedicado, `/rdplserver` hace lo mismo con la copia propia del servidor de la carpeta. La columna Nivel es el nivel de permiso que necesita quien lo envía: `3` es un operador, `2` admite también bloques de comandos, `0` es cualquier jugador, y `4` está por encima de operador y no alcanza a nadie.

#### Packs y archivos

*comandos de servidor*

| Comando                                 | Nivel | Qué hace                                                                                                                                                                                   |
| --------------------------------------- | ----- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver reload`                    | 3     | Vuelve a examinar la carpeta del servidor y recarga todo, y después vuelve a formar los equipos y los objetivos                                                                            |
| `/rdplserver list`                      | 3     | Todos los packs que cargó el servidor, su prioridad y lo que contienen                                                                                                                     |
| `/rdplserver which <namespace:path>`    | 3     | Qué pack aporta un archivo dado y a qué packs eclipsa                                                                                                                                      |
| `/rdplserver unused`                    | 3     | Archivos de los packs del servidor que nadie ha pedido                                                                                                                                     |
| `/rdplserver config unused`             | 3     | Archivos de opciones de `rdploader/config` que ya no define ningún pack instalado                                                                                                          |
| `/rdplserver config prune`              | 3     | Elimina esos archivos                                                                                                                                                                      |
| `/rdplserver dumpregistry`              | 3     | Escribe cada id de bloque e ítem, con estados de bloque y NBT por defecto, en `rdpl-registry.txt` en la carpeta del servidor, y responde con la ruta y las cantidades                      |
| `/rdplserver dump generated`            | 3     | Escribe cada archivo que los [generadores](04-crafting-loot-and-trade.md#generadores) crearon en `rdpl_generated/` dentro de la carpeta del servidor, y responde con la cantidad y la ruta |
| `/rdplserver pixelmap <namespace:path>` | 3     | En qué resultó un mapa de píxeles                                                                                                                                                          |

`/rdplserver reload` ahora también recarga los bloqueos de aparición, los bloqueos de recetas y las [reglas de fabricación](04-crafting-loot-and-trade.md#reglas-de-fabricación), y vuelve a ejecutar los [generadores](04-crafting-loot-and-trade.md#generadores).

#### Mundo y generación

*comandos de servidor*

| Comando                                   | Nivel | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ----------------------------------------- | ----- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver oregen`                      | 3     | Totales acumulados de la generación de minerales que se bloqueó, por mod y tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver generators`                  | 3     | Totales acumulados de los generadores de mundo que se bloquearon, por mod y tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver biome list [all]`            | 3     | Todos los biomas que pueden generarse en el servidor, con su número, id y nombre; `all` incluye los que nada puede generar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver biome`                       | 3     | El bioma en el que estás y lo que el pack hace con él: su id, número y nombre, si `blockBiomes` es `true` y qué plantilla de mundo está activa, y el suelo, el bloque bajo él y la piedra en y 40                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver biome here [player]`         | 3     | El bioma en el que estás tú, o el jugador indicado: su nombre, id y número. La consola nombra a un jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver biome find <name>`           | 3     | El lugar más cercano, a menos de 6400 bloques, donde se genera un bioma que coincida con ese id o nombre mostrado: sus coordenadas y la distancia desde donde se ejecuta. Lo dice cuando no hay ninguno tan cerca, o cuando el nombre no coincide con ningún bioma. `/rdpl biome find` le reenvía                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver dimensions`                  | 3     | Todas las dimensiones, incluidas las que añadieron los packs                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver vein <entry> [radius]`       | 3     | Dónde tiene sembradas sus vetas una entrada de worldgen de forma `vein` dentro de ese número de chunks (de 1 a 64, por defecto 8) desde donde se ejecuta, la más cercana primero, existan ya o no esos chunks. `/rdpl vein` le reenvía                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3     | Sin `grow`, muestra el árbol en crecimiento en esa base o brote, o en cualquier bloque que colocó ese árbol: su regla o brote, la forma elegida con su giro y reflejo, el paso en que va sobre el total, la altura y la anchura de la forma final, la fase, el modo, el avance hacia el siguiente paso, la edad, la última razón por la que no creció, cuántos bloques posee y ha perdido, y cuántos troncos hay sueltos fuera del tronco (0 cuando está sano). Un árbol talado dice cuántas hojas le quedan por soltar. Dice `no tree at x y z` cuando no hay ninguno. `grow n` (1 por defecto, como máximo 64) da n pasos de una vez, primero las etapas del brote, sin tirada de probabilidad, luz ni condición; el espacio sigue comprobándose. En un brote que coincide con `trees` y aún no tiene árbol, el primer `grow` lo pone en marcha |

#### Comandos de puertas

*comandos de servidor*

| Comando                                   | Nivel | Qué hace                                                     |
| ----------------------------------------- | ----- | ------------------------------------------------------------ |
| `/rdplserver gate`, `gate list`           | 3     | Todas las puertas, su dimensión, su ámbito y si está abierto |
| `/rdplserver gate check <player>`         | 3     | Qué puertas ha cruzado un jugador                            |
| `/rdplserver gate grant <player> <gate>`  | 3     | Abre una puerta para un jugador                              |
| `/rdplserver gate revoke <player> <gate>` | 3     | La cierra de nuevo                                           |

#### Comandos de datos sincronizados

*comandos de servidor*

`<target>` es `world`, o un jugador: un nombre, o un selector que elige a un jugador. `<name>` es el nombre del valor. Cada comando responde en el chat, y un valor que las reglas rechazan lo indica allí y en el log.

| Comando                                               | Nivel | Qué hace                                                                                                                                                                             |
| ----------------------------------------------------- | ----- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver data set <target> <name> <value>`        | 2     | Fija un valor declarado, del tipo con el que se declaró. El texto puede tener espacios                                                                                               |
| `/rdplserver data set <target> <name> <type> <value>` | 2     | Fija un valor indicando su tipo, `text`, `number` o `bool`. Un nombre sin archivo necesita el tipo, y uno con archivo necesita su propio tipo. Un bool es `true`, `false`, `1` o `0` |
| `/rdplserver data add <target> <name> <amount>`       | 2     | Suma un número a un valor numérico, partiendo de su valor por defecto o de 0. Un valor que no es numérico se rechaza                                                                 |
| `/rdplserver data remove <target> <name>`             | 2     | Quita el valor, para que vuelva a verse su valor por defecto, o nada                                                                                                                 |
| `/rdplserver data get <target> <name>`                | 2     | Dice qué da una lectura: para un jugador su propio valor, luego el del mundo, luego el valor por defecto; para el mundo su valor, luego el por defecto                               |
| `/rdplserver data list [target]`                      | 2     | Lista los valores fijados para un destino, el mundo si se omite. Los valores por defecto no aparecen en la lista                                                                     |
| `/rdplserver data team <team> set <name> <value>`     | 2     | Asigna un valor declarado a un equipo, del tipo con el que se declaró. Se rechaza un equipo que no existe                                                                            |

#### Comandos de pasaje

*comandos de servidor*

| Comando                                                       | Nivel | Qué hace                                                                                                                                  |
| ------------------------------------------------------------- | ----- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver portway list <player>`                           | 2     | Las paradas de la lista de un jugador                                                                                                     |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`  | 2     | Añade a la lista de un jugador el pasaje de esa posición. Sin dimensión se usa la del remitente                                           |
| `/rdplserver portway forget <player> <x> <y> <z> [dimension]` | 2     | Quita una parada de la lista de un jugador                                                                                                |
| `/rdplserver portway forget <player> all`                     | 2     | Vacía la lista de un jugador                                                                                                              |
| `/rdplserver portway forget <player> network <name>`          | 2     | Quita las paradas de una red                                                                                                              |
| `/rdplserver portway send <player> <x> <y> <z> [dimension]`   | 2     | Envía a un jugador al pasaje de esa posición, con acompañantes, sonidos, partículas y la carta de llegada, y sin puerta, precio ni espera |
| `/rdplserver portway cooldown <player> <seconds>`             | 2     | Fija cuánto debe esperar un jugador para el siguiente viaje. `0` la borra                                                                 |

#### Comandos de pregeneración

*comandos de servidor*

| Comando                       | Nivel | Qué hace                                                                                                                                        |
| ----------------------------- | ----- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>` | 3     | Crea todos los chunks dentro de ese número de chunks desde donde se ejecuta. Consulta [Pregeneración](07-generating-the-world.md#pregeneración) |
| `/rdplserver pregen status`   | 3     | Cuánto lleva avanzada una ejecución                                                                                                             |
| `/rdplserver pregen stop`     | 3     | La termina                                                                                                                                      |

#### Jugadores, equipos y rondas

*comandos de servidor*

| Comando                                                                                  | Nivel | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ---------------------------------------------------------------------------------------- | ----- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver intro [player]`, `intro now`, `intro <player> now`                          | 0     | Hace que la introducción al mundo vuelva a reproducirse en la próxima entrada, o con `now` la reproduce al momento, igual que la llamada de script `rdpl.playIntro()`. Sin jugador es para ti, y cualquier jugador puede ejecutarlo. Nombrar a otro jugador necesita nivel 3. `now` no hace nada para un jugador con cliente de vanilla, uno que ya lea la introducción, o uno sin página para él. Se rechaza cuando ningún pack tiene introducción |
| `/rdplserver sneak [on\|off]`                                                            | 0     | Activa o desactiva el crecimiento al agacharse para ti donde el entorno tiene `growth.sneak.toggle` (ninguna palabra lo cambia); en otros lugares solo indica que el efecto está desactivado. Cualquier jugador puede usarlo                                                                                                                                                                                                                        |
| `/rdplserver team`, `team join [name]`, `team leave`, `team vote <player>`, `team claim` | 0     | Los bandos que un pack ha formado y las vías para entrar y salir de ellos, ofrecido solo mientras un pack forma bandos, consulta [Equipos](08-game-modes.md#equipos)                                                                                                                                                                                                                                                                                |
| `/rdplserver round start`, `round reset`, `round vote yes`, `round vote no`              | 0     | Inicia una ronda que el pack mantiene en un vestíbulo, reinicia una ronda en curso o convoca una votación para ello, y vota en una, según lo permita la puntuación del pack, y solo un jugador inicia una; ofrecido a los jugadores solo mientras un pack lleva puntuación, consulta [Puntuación](08-game-modes.md#puntuación)                                                                                                                      |
| `/rdplserver card <rule> [players]`                                                      | 2     | Muestra una [regla de tarjeta](08-game-modes.md#tarjetas) a los jugadores indicados, o a ti mismo, por su id o nombre de archivo. `when`, `repeat` y `cooldown` se omiten                                                                                                                                                                                                                                                                           |
| `/rdplserver card <rule> [players] key=value...`                                         | 2     | Igual que el comando anterior, y cada `key=value` reemplaza `{key}` en el título y en las líneas de la tarjeta. Las palabras tras un par sin `=` pertenecen a su valor                                                                                                                                                                                                                                                                              |
| `/rdplserver talk <number>`                                                              | 0     | Elige una respuesta por su número en el diálogo abierto. Las respuestas en las que se hace clic en un cliente vanilla lo ejecutan. [Diálogos](08-game-modes.md#diálogos)                                                                                                                                                                                                                                                                            |
| `/rdplserver talk open <players> <dialog> <npc>`                                         | 2     | Abre un diálogo a los jugadores indicados, con la entidad indicada como interlocutor, por el id del diálogo o el nombre de su archivo. El interlocutor debe estar en el mismo mundo y a 8 bloques como máximo. [Diálogos](08-game-modes.md#diálogos)                                                                                                                                                                                                |
| `/rdplserver raid <raid> [jugador o x y z]`                                              | 3     | Inicia el [asalto](08-game-modes.md#asaltos) indicado sobre un jugador, en una posición o, sin ninguno, sobre ti, sin aldea. Se rechaza mientras haya otro asalto en curso dentro de `reach`                                                                                                                                                                                                                                                        |
| `/rdplserver raid <raid> base [jugador]`                                                 | 3     | Inicia el [asalto](08-game-modes.md#asaltos) indicado sobre la base de un jugador o, sin ninguno, sobre la tuya, tal como describe [Asaltos sobre bases y jugadores](08-game-modes.md#asaltos-sobre-bases-y-jugadores). Se rechaza cuando no hay base que cumpla o cuando ya hay un asalto en curso sobre la base de ese jugador                                                                                                                    |
| `/rdplserver raid <raid> player <jugador>`                                               | 3     | Inicia el [asalto](08-game-modes.md#asaltos) indicado sobre ese jugador, esté donde esté. Se rechaza mientras haya un asalto en curso sobre ese jugador                                                                                                                                                                                                                                                                                             |
| `/rdplserver season <dimension> [name]`                                                  | 2     | Muestra la [estación](06-the-world-1.md#estaciones) actual de la dimensión con su día y su lugar en el año. Con un nombre, mueve el reloj de la dimensión al primer día de esa estación: una dimensión en `ownDay` cambia solo su propio recuento de días, una en `worldTime` mueve el recuento de días del Overworld y con él el de cada dimensión en ese reloj, y una en `totalTime` se rechaza, porque ese reloj no se puede mover               |
| `/rdplserver team members [side]`                                                        | 0     | Los jugadores de cada bando, o del que se nombre, en el color del bando. Un bando sin nadie lo indica                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver round scores`                                                               | 0     | La puntuación de cada bando en esta ronda, una línea por bando en su color, con cada objetivo de puntuación de la ronda                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver locks [player]`                                                             | 3     | Muestra qué grupos de [bloqueos de ítems](04-crafting-loot-and-trade.md#bloqueos-de-ítems) están abiertos para el jugador y cuántas recetas le impiden los [bloqueos de recetas](04-crafting-loot-and-trade.md#bloqueos-de-recetas) (las diez primeras por nombre). Lo indica cuando no hay bloqueos definidos                                                                                                                                      |
| `/rdplserver weight [player]`                                                            | 3     | Muestra el peso que lleva el jugador, su límite, su nivel y su velocidad de movimiento, o indica que los pesos de los ítems están desactivados                                                                                                                                                                                                                                                                                                      |
| `/rdplserver weight held`                                                                | 3     | Muestra el peso del ítem en tu mano principal: de cada uno, de la pila entera, y del ítem solo cuando es un contenedor que cuenta su contenido                                                                                                                                                                                                                                                                                                      |
| `/rdplserver scriptdata list world`                                                      | 3     | Lista las claves de los [datos de script](09-control-1.md#scripting) del mundo. Lo indica cuando está vacío                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver scriptdata list player <player>`                                            | 3     | Lista las claves de los datos de script de ese jugador conectado                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver scriptdata list team <team>`                                                | 3     | Lista las claves de los datos de script de ese equipo. El equipo debe ser uno que defina un pack                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`               | 3     | Muestra el valor de una clave: texto, un número o `true` o `false`. Se rechaza cuando la clave no está definida                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>`            | 3     | Elimina una clave. Se rechaza cuando la clave no está definida                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`                   | 3     | Elimina cada clave de ese ámbito                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver diet <player> [get]`                                                        | 3     | Muestra cuántos alimentos distintos tiene el jugador en la memoria de dieta y cuántos alimentos ha comido en total. Se rechaza cuando ningún pack define una [dieta](04-crafting-loot-and-trade.md#variedad-de-comida)                                                                                                                                                                                                                              |
| `/rdplserver diet <player> reset`                                                        | 3     | Borra los alimentos comidos del jugador y lo devuelve al estado inicial, luego muestra los nuevos recuentos                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver hearts <player> [get]`                                                      | 3     | Muestra los corazones actuales del jugador y su salud máxima                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver hearts <player> reset`                                                      | 3     | Devuelve los contadores de corazones del jugador a los corazones iniciales, como lo hace un reinicio de ronda: los contadores de pérdida se mantienen, el resto se borra. Luego muestra los nuevos corazones                                                                                                                                                                                                                                        |
| `/rdplserver exposure <player> [get]`                                                    | 3     | Muestra cada [exposición](05-creatures-and-hazards.md#exposiciones) con el nivel actual del jugador y su nivel más alto. Se rechaza cuando ningún pack define una exposición                                                                                                                                                                                                                                                                        |
| `/rdplserver exposure <player> reset`                                                    | 3     | Borra cada nivel de exposición y temporizador de daño del jugador. Un jugador que sigue de pie en la fuente recupera el nivel en el siguiente escaneo                                                                                                                                                                                                                                                                                               |
| `/rdplserver schedule list`                                                              | 3     | Lista cada [programación](05-creatures-and-hazards.md#programaciones) con su id, la función que ejecuta y cuándo se ejecuta la próxima vez: en cuántos ticks, luego a diario para una programación `at`, o nunca más para una programación de una sola vez que ya se ejecutó. El id es el `id` del archivo, o el nombre del archivo cuando no tiene uno                                                                                             |
| `/rdplserver schedule run <id>`                                                          | 3     | Ejecuta ahora la función de esa programación como servidor, digan lo que digan sus condiciones, y deja su temporizador como estaba                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver portal list <player>`                                                       | 2     | El portal que recuerda el jugador para cada dimensión, y los portales de cada dimensión cargada que el jugador encendió                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2     | Hace que el jugador olvide el portal recordado de esa dimensión, o de todas las dimensiones si no hay argumento o con `all`, de modo que el próximo cruce encuentre o construya uno desde cero. El jugador debe estar conectado                                                                                                                                                                                                                     |
| `/rdplserver portway global list`                                                        | 2     | Las paradas que conoce todo jugador, los portways con `global` activado                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`                              | 2     | Quita una parada de la lista global compartida; `all` y `network <name>` sirven en lugar de la posición                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver portway team <name> list`                                                   | 2     | Las paradas que comparte un equipo                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver environment [<dimensión> <nombre>]`                                         | 2     | Pasa una dimensión a uno de sus [entornos](06-the-world-1.md#entornos), o le devuelve su propio aspecto con `default`. Solo, lista cada dimensión que tiene entornos y el que usa cada una                                                                                                                                                                                                                                                          |
| `/rdplserver reset`                                                                      | 3     | Deja el mapa como lo hace el final de una ronda: todos quedan retenidos, las entidades se barren, las puntuaciones se borran, se ejecuta `resetRuns`, los jugadores se colocan en `resetSendsTo` y se liberan, y se abre una ronda con el recuento inicial, como describen los ajustes de reinicio de [Pregeneración](07-generating-the-world.md#pregeneración). No se traspasa desde `/rdpl`                                                       |
| `/rdplserver ownership sweep [dimension]`                                                | 3     | Carga cada chunk guardado, uno por tick, para que la liberación o eliminación de los bloques de equipos desaparecidos llegue también a chunks que nadie visita. Sin dimensión recorre todas las dimensiones y después vuelve a contar cuántos bloques tiene cada dueño, olvidando a los dueños desaparecidos que no tengan ninguno; con una dimensión solo recorre esa y no vuelve a contar nada. Un reinicio continúa donde se detuvo              |
| `/rdplserver ownership status`                                                           | 3     | Hasta dónde ha llegado el barrido                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver ownership cancel`                                                           | 3     | Detiene el barrido                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver claim`                                                                      | 0     | Reclama el chunk en el que estás, para tu equipo o para ti, según `claimWho`. Necesita `command` en `methods`; el nivel es `commandLevel`                                                                                                                                                                                                                                                                                                           |
| `/rdplserver claim <radius>`                                                             | 0     | Reclama cada chunk libre en un cuadrado de tantos chunks alrededor de ti, hasta `commandRadius`. Los chunks ocupados se omiten y se cuentan en la respuesta, y todo el comando se rechaza si el cuadrado pasaría del límite                                                                                                                                                                                                                         |
| `/rdplserver claim for <equipo o jugador>`                                               | 2     | Reclama el chunk en el que estás para otro equipo o jugador, saltándose el límite, `mustTouch`, `minDistance` y `spawnRadius`. Necesita `opLevel` además del nivel del comando                                                                                                                                                                                                                                                                      |
| `/rdplserver unclaim`                                                                    | 0     | Libera el chunk en el que estás, si es tuyo. Los ops pueden liberar así el chunk de otro dueño                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver unclaim <radius>`                                                           | 0     | Libera tus chunks en un cuadrado de tantos chunks alrededor de ti                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver unclaim all`                                                                | 0     | Libera todos los chunks que tienen tu equipo o tú                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver claims`                                                                     | 0     | Lista tus reclamaciones por dimensión y chunk, agrupadas en tramos, con el recuento y el límite                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver claims <equipo o jugador>`                                                  | 2     | Lista las reclamaciones de otro dueño. Necesita `opLevel`                                                                                                                                                                                                                                                                                                                                                                                           |

#### Ir a lugares

*comandos de servidor*

| Comando                             | Nivel                | Qué hace                                                                                                                                                                                                                                                                                                                                                      |
| ----------------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver locate <name>`         | 3                    | La estructura más cercana que un pack colocó con ese nombre `locateAs`                                                                                                                                                                                                                                                                                        |
| `/rdplserver goto <structure>`      | `gotoLevel`, `3`     | Te lleva a la más cercana a la que nadie ha ido aún, buscando sin generar el terreno por el camino. Un lugar que un pack registró con `locateAs` es el más cercano colocado, visitado o no. `temple` significa todas las características dispersas: templos del desierto y de la jungla, chozas de bruja e iglús. Se rechaza mientras se está creando terreno |
| `/rdplserver goto <structure> next` | `gotoNextLevel`, `3` | Te lleva más allá, a la más cercana a la que no te han llevado en esta sesión, haya sido visitada antes o no. Una a menos de ocho chunks de ti se pasa por alto; para el lugar de un pack es la más cercana a más de 128 bloques                                                                                                                              |
| `/rdplserver goto <structure> back` | `gotoBackLevel`, `3` | Te lleva a la anterior, retrocediendo por los lugares a los que te ha enviado esta sesión                                                                                                                                                                                                                                                                     |
| `/rdplserver goto <biome>`          | `gotoLevel`, `3`     | Te lleva al lugar más cercano de ese bioma, indicado por su ID como `minecraft:river`, y te deja en su superficie; `next` y `back` funcionan igual que con una estructura. Una función o un bloque de comandos puede ejecutar cualquier `goto` con nivel 2                                                                                                    |

#### Juegos

*comandos de servidor*

| Comando                                                    | Nivel           | Qué hace                                                                                                                                                                                       |
| ---------------------------------------------------------- | --------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver game coin`                                    | 0               | Lanzar una moneda. Cara cuenta como 1, cruz como 0                                                                                                                                             |
| `/rdplserver game die <sides>`                             | 0               | Tirar un dado de 2 a 1000 caras                                                                                                                                                                |
| `/rdplserver game die <name>`                              | 0               | Tirar un [dado del pack](08-game-modes.md#dados-y-mazos) según sus pesos                                                                                                                       |
| `/rdplserver game dice <roll>`                             | 0               | Tirar hasta 100 dados y sumarlos, como `2d6`, `d20` o `3d8-2`. Se muestra cada dado                                                                                                            |
| `/rdplserver game advantage [roll]`, `disadvantage [roll]` | 0               | Tirar dos veces y quedarse con el total mayor, o el menor. Sin indicarla, la tirada es `1d20`                                                                                                  |
| `/rdplserver game pick player`                             | 0               | Elegir al azar un jugador conectado                                                                                                                                                            |
| `/rdplserver game pick team [team]`                        | 0               | Elegir al azar un equipo del marcador, o un miembro conectado del equipo nombrado                                                                                                              |
| `/rdplserver game deck draw <name>`                        | 0               | Robar una carta de lo que queda de un mazo del pack                                                                                                                                            |
| `/rdplserver game deck left <name>`                        | 0               | Cuántas cartas le quedan al mazo                                                                                                                                                               |
| `/rdplserver game deck shuffle <name>`                     | 2               | Devolver todas las cartas                                                                                                                                                                      |
| `/rdplserver game teamroll [roll]`                         | 0               | Todos en el bando del remitente tiran y gana el mayor, con el empate sorteado. Sin equipos, el remitente tira solo                                                                             |
| `/rdplserver game tiebreak [objective]`                    | 2               | Sortear uno de los bandos empatados en cabeza de un objetivo: el nombrado, si no el primer objetivo de puntuación con `tiebreak`, si no el primero                                             |
| `/rdplserver game board list`                              | 0               | Cada tablero del mundo, con su juego, su posición y su estado                                                                                                                                  |
| `/rdplserver game board start <game> <board> [x y z]`      | 2               | Montar un tablero donde está quien lo envía, o en la posición indicada, y colocar sus piezas                                                                                                   |
| `/rdplserver game board end <board>`                       | 2               | Quitar un tablero y sus piezas                                                                                                                                                                 |
| `/rdplserver game board show <board>`                      | 0               | La posición en letras, fila por fila, con quién tiene cada bando, su tiempo y a quién le toca                                                                                                  |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0               | Mover una pieza por nombres de casilla, como `e2 e4`, con la pieza en que se convierte una promoción                                                                                           |
| `/rdplserver game board resign <board>`                    | 0               | Abandonar la partida                                                                                                                                                                           |
| `/rdplserver game board draw <board>`                      | 0               | Ofrecer tablas, o aceptar la oferta del otro bando                                                                                                                                             |
| `/rdplserver game board takeback <board>`                  | 0               | Pedir deshacer la última jugada, o aceptar la petición del otro bando                                                                                                                          |
| `/rdplserver game board ai <board> <side> <level>`         | 2               | Hacer que el ordenador juegue un bando a un nivel de 1 a 4, o devolverlo con 0                                                                                                                 |
| `/rdplserver game last [count]`                            | 0               | Las últimas tiradas, la más reciente primero: 10, o la cantidad indicada hasta 50                                                                                                              |
| `/rdplserver game <roll> store <objective>`                | el de la tirada | Escribe el número de la tirada en la puntuación propia del emisor en ese objetivo                                                                                                              |
| `/rdplserver game <roll> audience <who>`                   | el de la tirada | Sustituye la audiencia por defecto del pack para esa tirada, como se describe bajo la tabla                                                                                                    |
| `/rdplserver ender <player> list`                          | 3               | Enumera las ranuras del [almacén ender](03-blocks-and-items-1.md#contenedores) del jugador, esté conectado o no                                                                                |
| `/rdplserver ender <player> give`                          | 3               | Mueve la pila de ítems de tu mano principal al almacén ender del jugador, uniéndola antes a las pilas iguales, y lo indica cuando no hay sitio                                                 |
| `/rdplserver ender <player> take <slot>`                   | 3               | Mueve la pila de esa ranura (contando desde 1) a tu inventario; lo que no quepa se queda en la ranura                                                                                          |
| `/rdplserver ender <player> clear [slot]`                  | 3               | Vacía esa ranura, o todo el almacén si no se indica ranura                                                                                                                                     |
| `/rdplserver game pass`                                    | 0               | Termina antes de tiempo el turno del bando de quien lo envía cuando un archivo de puntuación juega por turnos. Desde un bloque de comandos o la consola termina el turno de quien esté jugando |

Cualquier tirada puede terminar con `store <objective>`, que escribe su número en la puntuación propia del remitente en ese objetivo, y con `audience <who>`, que sustituye el valor por defecto del pack: `self`, `team` (el bando del remitente, o solo el remitente sin equipos), `all`, `radius <blocks>` (jugadores del mismo mundo a esa distancia) o `silent`, que solo guarda. `/rdpl game` se pasa a este comando.

### Quién puede usar goto

*comandos*

**Abrir `goto`.** Cada parte de `/rdplserver` necesita un operador, nivel 3, excepto `intro`, `team` y `round`, que puede ejecutar cualquier jugador, como los tiene 1.12.2, y `game`, cuyas partes llevan [niveles propios](#quién-puede-usar-game). Las tres formas de `goto` son lo único que decide un pack: cada una lleva un nivel de permiso propio que un pack puede bajar, por separado de las otras dos y del resto del comando. Un pack que quiere que `reset` esté al alcance de los jugadores lo pone en un bloque de comandos o en una función, que se ejecuta con nivel 3.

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

`locateLevel` está en el mismo grupo y decide quién puede ejecutar el `/locate` de vanilla. El valor predeterminado `2` es el de vanilla, así que nada cambia hasta que un pack lo establezca. `0` lo permite a cualquier jugador, `3` lo deja a los operadores y `4` lo limita a los operadores de nivel 4.

| Ajuste            | Qué rige                                |
| ----------------- | --------------------------------------- |
| `locateLevel`     | El `/locate` de vanilla                 |
| `gotoLevel`       | `goto <structure>`                      |
| `gotoNextLevel`   | `goto <structure> next`                 |
| `gotoBackLevel`   | `goto <structure> back`                 |
| `gotoPlaceLevels` | Un lugar con nombre, en las tres formas |

El valor es el nivel de permiso que necesita quien lo envía. `3` (operador) es el valor por defecto. `2` admite también bloques de comandos, de modo que un pack puede poner un salto en un botón o una placa de presión sin exponer el resto de `/rdplserver`. `0` lo abre a cualquier jugador. Los tres ajustes son independientes: por ejemplo, `next` abierto a los bloques de comandos para una visita guiada a una aldea mientras `back` sigue siendo solo para operadores. Un valor inferior a 0 cuenta como 0 y uno superior a 4 como 4, y a un operador siempre se le ofrece el propio `goto`, digan lo que digan los ajustes.

`gotoPlaceLevels` sustituye a los tres ajustes para lugares concretos, como entradas `name=level`, como en el ejemplo anterior. El nombre es lo que escribirías tras `goto`: uno de vanilla como `village` o `mansion`, o un nombre registrado con `locateAs` en una entrada `imprint`. La comparación ignora las mayúsculas. Un nivel de `4` está por encima de operador y cierra ese lugar a todo el mundo, la manera de ocultar un lugar mientras el resto de `goto` está abierto. Los pasajes no son lugares para `goto`: el viaje entre pasajes sigue las claves propias del pasaje, y `gotoPlaceLevels` no se aplica a él.

Una entrada fija un nivel para las tres formas de ese lugar. Un lugar que no figura recurre a los tres ajustes anteriores, y un nombre no registrado nunca coincide. El autocompletado sigue las mismas reglas, así que tras `goto` a quien lo envía solo se le ofrecen los lugares a los que realmente se le puede llevar.

Estos están en el grupo `commands`, así que `control.commands` en la configuración decide si un pack puede establecerlos siquiera, y `off` allí mantiene todo en operador pida lo que pida un pack.

### Quién puede usar game

*comandos*

Cada parte de `game` tiene su propio nivel: 0 para cada tirada, y 2 para `deck shuffle`, `tiebreak`, `board start`, `board end` y `board ai`. `gameLevels` cambia cualquiera de ellos, como entradas `part=level`, donde la parte es lo que sigue a `game`.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gameLevels": ["coin=0", "deck draw=0", "deck shuffle=3", "tiebreak=4"]
  }
}
```

| Ajuste       | Qué rige                                                                                                                                                                                                     |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `gameLevels` | Una parte de `game`: `coin`, `die`, `dice`, `advantage`, `disadvantage`, `pick`, `deck draw`, `deck shuffle`, `deck left`, `teamroll`, `tiebreak`, `last`, `pass` o `board` con su acción, como `board move` |

La escala es la de `goto`, y `4` cierra una parte a todos. El autocompletado con tabulador ofrece solo las partes que un remitente puede usar. `gameLevels` está en el grupo `commands` junto a los ajustes de `goto`.

### Comandos del pack

*comandos*

`<namespace>/commands/*.json`

El nombre del archivo lo eliges tú, y varios archivos se acumulan. Un archivo añade un comando de barra que puede escribir cualquiera permitido por `permission`, con argumentos tipados, y ejecuta una función cuando se usa. La función se ejecuta como el jugador que escribió el comando, con nivel de permiso 2 para los comandos de dentro y sin salida en el chat, o como el servidor cuando el comando viene de la consola o de un bloque de comandos. Los comandos se añaden cuando el servidor registra sus comandos.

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

y la función `mypack/functions/giveruby.mcfunction`:

```
give $(who) mypack:ruby $(count)
say Gave $(count) ruby to $(who): $(note)
```

| Clave             | Obligatorio                           | Valor                       | Por defecto           | Qué hace                                                                                                                                                                                              |
| ----------------- | ------------------------------------- | --------------------------- | --------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`            | no                                    | texto                       | el nombre del archivo | La palabra que se escribe tras la barra: letras minúsculas, dígitos y guiones bajos. Cualquier otra cosa se registra en el log y el archivo se ignora. Tampoco vale un nombre que ya usa otro comando |
| `runs`            | uno de `runs`, `script`, `scriptFile` | id de función               | ninguno               | La función a ejecutar. Un archivo sin ninguna de las tres se ignora y el log lo dice. Una función que ningún pack proporciona se registra en el log cada vez que se usa el comando                    |
| `permission`      | no                                    | entero `0` a `4`            | `2`                   | El nivel de permiso necesario. `0` deja usarlo a cualquier jugador, `2` admite también bloques de comandos, `3` es operador. Un número fuera de `0` a `4` se registra en el log y se usa `2`          |
| `args`            | no                                    | lista de objetos            | ninguno               | Los argumentos, en el orden en que se escriben. Ver abajo                                                                                                                                             |
| `requires`        | no                                    | lista de ids de mod         | ninguno               | El archivo se omite a menos que estén cargados todos. Las entradas `config:` y `file:` funcionan como en el resto de sitios                                                                           |
| `script`          | uno de `runs`, `script`, `scriptFile` | texto                       | ninguno               | JavaScript en línea que se ejecuta en lugar de una función.                                                                                                                                           |
| `scriptFile`      | uno de `runs`, `script`, `scriptFile` | ruta                        | ninguno               | Una ruta dentro de `scripts/` en el mismo namespace, que acaba en `.js`.                                                                                                                              |
| `side`            | no                                    | `server` o `client`         | `server`              | `client` hace un comando que se ejecuta en el propio juego del jugador, véase abajo                                                                                                                   |
| `show`, `hide`    | no                                    | lista de ids de archivo HUD | ninguno               | Solo `side` `client`: elementos del HUD que mostrar u ocultar                                                                                                                                         |
| `sound`           | no                                    | id de evento de sonido      | ninguno               | Solo `side` `client`: sonido que reproducir                                                                                                                                                           |
| `volume`, `pitch` | no                                    | número                      | `1.0`                 | Solo `side` `client`: cómo se reproduce el sonido                                                                                                                                                     |

Un archivo de comando necesita exactamente uno de `runs`, `script` y `scriptFile`, salvo un comando de cliente con `show`, `hide` o `sound`, que no necesita ninguno. Un archivo sin ninguno se ignora, y también uno con más de uno, y el log lo dice. Un comando de script recibe cada argumento como una variable del mismo nombre: un número entero para `int`, un número decimal para `number`, texto para el resto, y nada cuando el argumento se omitió o no es un número. Ningún argumento puede llamarse `rdpl` ni `sender`, porque el script recibe también esos dos. `sender.reply(text)` responde a quien usó el comando, `sender.getName()` es su nombre, `sender.isPlayer()` indica si es un jugador y `sender.player()` es ese jugador, o nada. Un script que falla, no compila o supera el límite hace que el comando responda `The command /<name> failed; the server log names the script`, y el script no se desactiva.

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

| Clave      | Obligatorio | Valor                                       | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                           |
| ---------- | ----------- | ------------------------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`     | sí          | texto                                       |             | El nombre que usa la función, `$(name)`, en letras minúsculas, dígitos y guiones bajos. Un argumento sin un nombre utilizable, o un segundo con el mismo nombre, se registra en el log y se deja fuera                                                                                                                                             |
| `type`     | no          | `player`, `int`, `number`, `string`, `text` | `string`    | `player` es el nombre de un jugador conectado, con autocompletado. `int` es un número entero y `number` cualquier número. `string` es una palabra. `text` es el resto de la línea, con espacios, y solo puede ser el último argumento; si no, el log lo dice y se trata como `string`. Un tipo desconocido se registra en el log y se usa `string` |
| `optional` | no          | booleano                                    | `false`     | `true`: el jugador puede omitirlo. Un argumento obligatorio escrito tras uno opcional se registra en el log y también se vuelve opcional                                                                                                                                                                                                           |
| `default`  | no          | texto                                       | vacío       | Lo que recibe la función cuando se omite un argumento opcional. Un argumento `player` omitido es el jugador que escribió el comando, o un mensaje de uso incorrecto para la consola, y no hace caso de `default`                                                                                                                                   |

Los argumentos son argumentos de comando reales, así que el jugador los ve mientras escribe, y un valor que no encaja se rechaza antes de ejecutar la función. Escribir pocos argumentos, o demasiados cuando el último no es `text`, muestra la línea de uso, como `/giveruby [who] [count] [note]`, con los argumentos obligatorios entre paréntesis angulares y los opcionales entre corchetes. Un valor `string` o `text` que empieza por `@` o contiene uno de `{ } " \` o un salto de línea se rechaza con la línea de uso, para que un jugador no pueda colar un selector o texto de comando extra en la función. Un `number` se pasa escrito en dígitos simples. Antes de ejecutar la función, cada `$(name)` que contiene se sustituye por el valor del argumento, línea a línea, y una línea que empieza por `$` pierde ese `$`. Un `$(name)` para el que el comando no tiene argumento se queda como está, y el log lo nombra al cargar los comandos. Una función que deja de interpretarse una vez puestos los valores se registra en el log y no se ejecuta nada.

Un comando de cliente se ejecuta en el propio juego del jugador, así que cualquiera puede usarlo y `permission` no lo limita. No puede usar `runs`. Uno que comparta nombre con un comando de servidor deja de aparecer en el autocompletado tras una recarga, hasta que el servidor vuelva a enviar sus comandos.

```json
{ "name": "bars", "side": "client", "hide": ["mypack:mana"], "sound": "minecraft:block.note_block.pling" }
```

Con un script, el script se ejecuta primero, en el objeto de script `rdpl` del cliente con `player` y los argumentos, así que puede usar `rdpl.chat(text)`, `rdpl.stage(tag)`, `rdpl.season()` y `rdpl.weight()`. Un resultado `"cancel"` omite el `show`, `hide` y `sound` del archivo. Un comando de servidor que use alguno de `show`, `hide`, `sound`, `volume` o `pitch` se registra y se ignora. Con `vanillaClients` no hay comandos de cliente.

### Protecciones de comandos

*comandos*

`<namespace>/command_guards/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Una protección impide a un jugador usar un comando, venga del juego o de otro mod, mientras se cumple una condición. Se lee al arrancar y de nuevo con `/rdplserver reload`.

```json
{
  "guard": "home",
  "unless": { "advancement": "mypack:first_camp" },
  "message": "Build a camp before you use /home"
}
```

| Clave     | Obligatorio | Valor                 | Por defecto                                | Qué hace                                                                                                                                                                                                                 |
| --------- | ----------- | --------------------- | ------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `guard`   | sí          | nombre de comando     |                                            | El comando a detener, sin la barra, como `home` o `tp`. Un alias del comando también cuenta. Un archivo sin nombre se ignora. `rdpl` y `rdplserver` no se pueden proteger y el archivo se ignora con una línea en el log |
| `when`    | no          | objeto                | siempre                                    | La protección detiene el comando solo mientras se cumplan estas condiciones. Las mismas claves que un [Cuándo](08-game-modes.md#cuándo) de una tarjeta                                                                   |
| `unless`  | no          | objeto                | ninguno                                    | La protección deja pasar el comando mientras se cumplan estas condiciones, y lo detiene en otro caso. Las mismas claves que `when`                                                                                       |
| `message` | no          | clave de lang o texto | el texto de comando desconocido de vanilla | Se muestra en rojo al jugador al que se detiene. Un texto sin espacios que contiene un punto se lee como clave de lang; cualquier otra cosa se muestra tal cual                                                          |

Un comando se detiene cuando `when` se cumple, o no está, y `unless` no se cumple, o no está. Un archivo sin ninguna de las dos claves detiene el comando para todos, y el log lo advierte. Un `when` o `unless` vacío se registra en el log y se ignora. Las protecciones se aplican solo a jugadores: la consola y los bloques de comandos nunca se detienen, y el log anota cada parada con el archivo, el comando y el jugador. La primera protección que detiene un comando es la única que muestra su mensaje. En `unless`, indica la condición que el jugador debe cumplir para usar el comando; en `when`, la condición en la que está cerrado.

## Conviene saber

*referencia*

- KubeJS y CraftTweaker se ejecutan después de RDPL, así que sus cambios siguen prevaleciendo.
- Las recetas, tablas de botín, logros y funciones son aquí los archivos de datos propios del juego, así que `/reload` recoge una edición y `/rdpl reload` un archivo nuevo.
- Cuando dos packs usan el mismo nombre para algo, el último pack gana, y el log dice `<kind> '<name>' from <later> replaces the one from <earlier>, the last pack wins`.
- Una entrada de script `mod_event` o `hook` que cancela detiene las entradas que siguen, como en cualquier evento de script. `stopOnCancel` en la categoría `scripts` de la configuración: `false` las ejecuta todas y cancela cuando alguna de ellas canceló.
- Una estructura que ya se ha generado permanece cargada hasta que sales del mundo.
- Las mayúsculas en los nombres de archivo importan. Si las mayúsculas de tu archivo no coinciden con lo que pidió el juego, RDPL lo carga igualmente pero te avisa, porque en Linux no se encontraría en absoluto.
- Pon un `pack.png` en `rdploader` para darle un icono al pack. Sin él se muestra el icono de RDPL.
- La carpeta se puede mover o renombrar con la opción `rootDirectory` de `config/resourcedatapackloader-common.toml`. También funciona una ruta absoluta, y requiere reiniciar.
- Un modelo que nombra un modelo de vanilla ya terminado hereda también las texturas de vanilla. Los modelos padre como `cube_all` y `cross` toman sus texturas del modelo que los nombra y no hay problema.
- La telemetría del juego está desactivada mientras `privacy` de la categoría `tweaks` sea `true`, que es lo que ocurre por defecto: no se envía ni se registra ningún evento de telemetría. Con `privacy` en `false`, el juego envía telemetría como lo hace normalmente.
- El aviso emergente de chat seguro se oculta por defecto mediante `hiddenToasts`, así que unirse a un servidor que no aplica el chat seguro no muestra nada. Su id, `unsecure_server_warning`, aparece antes de que llegue la lista de un servidor, así que la configuración `hiddenToasts` de cada jugador decide en ese caso.
- Una opción de pack cambiada la recuerda el mundo al que afecta; cuando el cambio deja sin registrar contenido que el mundo contiene, se hace una copia de seguridad del mundo en la carpeta `backups` del juego antes de volver a abrirlo, y se queda cerrado si esa copia falla.

## Cuando algo no funciona

*referencia*

**Revisa primero `logs/rdpl.log`.** Todo lo que hace RDPL va allí en lugar de al registro principal. Los logros, tablas de botín, recetas, funciones, estructuras y cada pieza de contenido se registran con el pack del que vinieron, y todo lo que esté mal formado se registra con el motivo.

**Los errores se notifican a los operadores.** Cuando un pack causa un error al cargarse o al ejecutarse (un archivo que no se puede interpretar, un script que falla, una receta o una tabla de botín mal formada), cada operador conectado (nivel de permiso 2 o superior) recibe una línea en el chat: "<pack> tuvo errores, consulta rdpl.log para más información". Un operador que esté desconectado la recibe la próxima vez que entre. Cada pack se notifica una vez por recarga, y la misma línea se escribe también en `logs/latest.log` poco después de que arranque el servidor. La línea indica qué pack revisar; `rdpl.log` indica qué está mal.

**Las texturas y otros assets son distintos.** Se piden con demasiada frecuencia para registrarlos uno por uno, así que en su lugar `/rdpl unused` lista los archivos de tus packs que nadie ha pedido. Ejecútalo cuando el juego haya terminado de cargar. Un archivo con la ruta correcta siempre se pide, así que lo que aparezca en la lista suele ser una errata, pero ten en cuenta que algunos archivos solo se cargan cuando se necesitan, como los idiomas distintos del que juegas.

**Un zip sin un directorio `assets` o `data` dentro se omite,** y también cualquier carpeta de `rdploader`, y el registro lo indica. Un zip cuyo nivel superior es una carpeta que los envuelve se omite igual.

**`/rdpl which minecraft:textures/block/stone.png`** te dice exactamente qué pack está sirviendo un archivo y a qué está eclipsando.

**Un pack escrito para 1.12.2 se lee a través del port hacia adelante.** Consulta [Packs escritos para 1.12.2](02-how-packs-work.md#packs-escritos-para-1122); el registro nombra cada archivo que movió, omitió o no pudo trasladar.

## Extra: ajustes de vanilla

*referencia*

Pequeños cambios en el comportamiento de vanilla, cada uno activable en la categoría de configuración `tweaks`.

| Opción                 | Por defecto | Qué hace                                                                                                                                                                                                        |
| ---------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `promptLeafDecay`      | `true`      | `true`: las hojas que pierden su árbol se desintegran en menos de un segundo en lugar de esperar a los ticks aleatorios. `false`: esperan a los ticks aleatorios, como en vanilla                               |
| `lenientPaths`         | `true`      | `true`: se pueden hacer caminos bajo un bloque y se mantienen cuando se coloca uno encima. `false`: un camino con un bloque colocado encima vuelve a ser tierra, como en vanilla                                |
| `unbreakableSpawners`  | `false`     | `true`: los spawners de mobs no se pueden minar ni volar. El modo creativo sigue quitándolos. Necesita reiniciar. `false`: los spawners se pueden minar y volar, como en vanilla                                |
| `experimentalWarning`  | `false`     | `true`: muestra el aviso de ajustes experimentales del juego al crear o abrir un mundo. `false`: lo responde como si hubieras pulsado continuar                                                                 |
| `privacy`              | `true`      | `true`: bloquea la telemetría del juego; consulta [Conviene saber](#conviene-saber). `false`: la telemetría queda a cargo del juego                                                                             |
| `hideRecipeBookButton` | `false`     | `true`: quita el botón del libro de recetas de las pantallas del inventario y de la mesa de trabajo, y mantiene allí el panel del libro cerrado. `false`: el botón y el panel funcionan como de costumbre       |
| `darkSplash`           | `true`      | `true`: pantalla de carga oscura con el logotipo del loader; la opción Logotipo monocromo del juego se pone en `true` para el siguiente inicio. `false`: la pantalla de carga se dibuja como la dibuja el juego |

Otras cuatro están en la categoría `content` y no en `tweaks`:

| Opción                       | Por defecto | Qué hace                                                                                                                                                                      |
| ---------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cactusMaxHeight`            | `3`         | Hasta qué altura crece el cactus de vanilla                                                                                                                                   |
| `caneMaxHeight`              | `3`         | Hasta qué altura crece la caña de azúcar de vanilla                                                                                                                           |
| `fluidRules`                 | `true`      | `true`: lee `fluid_rules/*.json`, que asocian reacciones al agua y la lava de vanilla. `false`: esos archivos no se leen, y el agua y la lava de vanilla no tienen reacciones |
| `fluidReactionsPerChunk`     | `16`        | Puntos de reacción que un chunk puede gastar por tick. Un cambio de bloque cuesta 1, una función 4 y una explosión 16                                                         |
| `fluidReactionsPerDimension` | `256`       | Puntos de reacción que una dimensión puede gastar por tick, entre todos sus chunks                                                                                            |
| `fluidWatched`               | `4096`      | Máximo de contactos de fluido en vigilancia por dimensión, para reacciones que el presupuesto retiene o que se revisan en un intervalo                                        |
| `shovelPaths`                | `true`      | `true`: una pala convierte en camino los bloques marcados con `behavesAs` path, y agacharse revierte uno. `false`: una pala no hace caminos con ellos                         |
| `hoeTilling`                 | `true`      | `true`: una azada labra los bloques marcados con `behavesAs` till. `false`: una azada no los labra                                                                            |

**Nada de esto afecta a un pack.** Estas opciones solo cambian el cactus, la caña, las hojas y los caminos propios de Minecraft. Un bloque que tu pack define con `"type": "cane"` lleva su propia sección `growth` y crece hasta la altura que le hayas dado, sea lo que sea lo que haya instalado.

### Spawners irrompibles

*extra: ajustes de vanilla*

`unbreakableSpawners` da al bloque de spawner de mobs los números del lecho de roca, una dureza irrompible y una resistencia a las explosiones que nada supera. Un jugador no puede minar uno por bueno que sea el pico, y ni los creepers, ni el TNT, ni una entidad de pack que `explodes` se llevarán uno. El modo creativo sigue quitándolos, exactamente como sigue quitando el lecho de roca, así que un autor de packs nunca queda excluido de su propia construcción. Requiere reiniciar, ya que los números del bloque se fijan al registrarse.

**Es el bloque, no el spawner.** No hay un interruptor por spawner. La opción cambia `minecraft:spawner` en sí, así que alcanza a todos los spawners del mundo a la vez: las estructuras de vanilla que colocan uno, los que coloca cualquier mod y los que colocan tus propios packs. Un spawner dentro de una de tus plantillas `.nbt`, colocado por una entrada `imprint`, es un bloque de spawner corriente con su propia entidad de bloque, así que queda cubierto en cuanto la opción es `true`.

## Claves que no se mantuvieron

*referencia*

Lo que un pack de 1.12.2 puede escribir y esta versión no lee, y por qué. Un pack que escribe una sigue cargando; la clave no hace nada. Una fila que dice *aún no trasladada* se añadió a 1.12.2 después de portar esa parte y aún está por llegar. Todas las demás filas no pueden, o no necesitan, pasar a este motor. La tabla se mantiene al día a medida que se mueven las líneas.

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

| Clave                                                                                                                                                               | Dónde                                                                                              | Por qué                                                                                                                                                                                                                                                                                                                                                                                                             |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`                                                                                                                                                              | bloques, ítems, worldgen, drops de bloques                                                         | Los ids no llevan metadatos desde el aplanado. El port pasa cada `name:meta` por los reparadores de datos del juego y descarta la clave                                                                                                                                                                                                                                                                             |
| `oreDict`                                                                                                                                                           | bloques, ítems, horno, combustibles, filtros de almacenamiento de entidades                        | El diccionario de minerales ya no existe. El port lo convierte en `tags` de las etiquetas de convención, y el de un combustible o de una entrada de filtro de almacenamiento en `tag`                                                                                                                                                                                                                               |
| `galacticraft`                                                                                                                                                      | variantes de entidad                                                                               | No hay Galacticraft para esta versión. Su equivalente en Ad Astra es el objeto `adastra` de una variante y el bloque `adastra` de una dimensión, véase Cohetes de Ad Astra y Planetas de Ad Astra                                                                                                                                                                                                                   |
| `oreDictionary`                                                                                                                                                     | ajustes                                                                                            | El diccionario de minerales ya no existe, así que no quedan archivos de diccionario de minerales que desactivar. Las etiquetas hacen su trabajo, y el port las escribe a partir del `oreDict` de un pack                                                                                                                                                                                                            |
| `modelMeta`                                                                                                                                                         | bloques                                                                                            | Los modelos se generan por variante, así que no hay metadatos por los que asignarlos                                                                                                                                                                                                                                                                                                                                |
| `disableOverrides`, `tolerateMissingInAdvancements`                                                                                                                 | ajustes                                                                                            | Un pack de datos sustituye una receta o un logro de vanilla incluyendo uno con el mismo nombre                                                                                                                                                                                                                                                                                                                      |
| nombres de ítem `#CONSTANT`                                                                                                                                         | recetas                                                                                            | Las constantes de recetas vivían en el `_constants.json` de un mod de 1.12.2, que ningún pack lleva y ningún mod de esta versión tiene. Nombra el ítem o la etiqueta que representaba la constante                                                                                                                                                                                                                  |
| `harvestTool` distinto de `pickaxe`, `axe`, `shovel`, `hoe` y `sword`                                                                                               | sobrescrituras de propiedades                                                                      | Aquí las herramientas minan por etiquetas de bloque, y solo esas cinco tienen una. Una clase de herramienta inventada por un mod de 1.12.2 no tiene etiqueta que escribir, así que las herramientas del bloque se dejan como están y el registro lo dice                                                                                                                                                            |
| `careers`                                                                                                                                                           | aldeanos                                                                                           | No hay carreras desde 1.14, así que cada carrera se convierte en un archivo de aldeano propio                                                                                                                                                                                                                                                                                                                       |
| `career`                                                                                                                                                            | intercambios, entidades                                                                            | Sin carreras; nombra la profesión en sí. Un intercambio que nombra una profesión de vanilla de 1.12.2 con su carrera pasa a la profesión en que se convirtió esa carrera                                                                                                                                                                                                                                            |
| `gameLoopFunction`                                                                                                                                                  | reglas del juego                                                                                   | La regla del juego ya no existe; la etiqueta de función `#minecraft:tick` ejecuta una función cada tick, y el port escribe una                                                                                                                                                                                                                                                                                      |
| `id`                                                                                                                                                                | biomas, dimensiones                                                                                | Los biomas y las dimensiones se conocen por su ubicación de recurso, nunca por un número                                                                                                                                                                                                                                                                                                                            |
| `suffix`, `keepLoaded`                                                                                                                                              | dimensiones                                                                                        | La carpeta de guardado sigue el nombre de la dimensión. Solo el Overworld tiene chunks de aparición, así que una dimensión que debe permanecer cargada toma un `forceload`                                                                                                                                                                                                                                          |
| `baseHeight`, `heightVariation`                                                                                                                                     | biomas                                                                                             | La altura del terreno pertenece a los ajustes de ruido, no al bioma                                                                                                                                                                                                                                                                                                                                                 |
| `placement.villageSpawn`                                                                                                                                            | biomas                                                                                             | Los aldeanos vienen con la propia estructura de la aldea                                                                                                                                                                                                                                                                                                                                                            |
| `rubicWorld`, `rubicWorldDimensions`, `rubicWorldDimensionsAreBlacklist`, `verticalCubeLoadDistance`, `cubeGCInterval`, `cubeGenMillisPerRound`, `cubesSentPerTick` | mundos rubic                                                                                       | El mundo rubic era la manera de 1.12.2 de superar un mundo de 256 bloques. Aquí, el `minHeight` y el `maxHeight` de una dimensión fijan su tamaño y el sistema de chunks lo transmite                                                                                                                                                                                                                               |
| `rubicHeightLimit`                                                                                                                                                  | mundos rubic                                                                                       | El techo de altura del mundo rubic se fue con él; en su lugar, el `minHeight` y el `maxHeight` de una dimensión fijan su tamaño, sin un techo aparte que subir                                                                                                                                                                                                                                                      |
| `regionCacheLimit`                                                                                                                                                  | mundos rubic                                                                                       | Su caché de los archivos de región abiertos de un mundo rubic se fue con el mundo rubic; el sistema de chunks de aquí gestiona sus propios archivos                                                                                                                                                                                                                                                                 |
| `deepRavines`, `oreVeins`                                                                                                                                           | el mundo profundo                                                                                  | El terreno propio del motor ya funciona por debajo de y 0, con barrancos y grandes vetas de mineral propios                                                                                                                                                                                                                                                                                                         |
| un `fixedBiome` numerado por encima de 39 en un `generatorOptions` personalizado                                                                                    | ajustes                                                                                            | Nombra un bioma que esta versión no puede asignar                                                                                                                                                                                                                                                                                                                                                                   |
| `terrainWorldTypes`, `terrainWorldTypesAreBlacklist`                                                                                                                | ajustes                                                                                            | Los tipos de mundo son aquí preajustes de mundo, y una plantilla de mundo nombra los suyos                                                                                                                                                                                                                                                                                                                          |
| `lake` y `dungeon` en un texto de superplano                                                                                                                        | ajustes, dimensiones                                                                               | El juego no tiene lagos de agua desde 1.18, y solo el waterLakeChance del Overworld los devuelve. Las mazmorras de un mundo plano vienen con `decoration` y no por sí solas                                                                                                                                                                                                                                         |
| `inherit` como origen de `biomes` de una dimensión `flat` o `void`                                                                                                  | dimensiones                                                                                        | Un generador plano contiene un único bioma, así que una dimensión así toma el que nombra su texto de superplano, o llanura                                                                                                                                                                                                                                                                                          |
| la dimensión de otro mod creada en código en `flatBedrockDimensions` o `voidWorldDimensions`                                                                        | ajustes                                                                                            | El lecho de roca y el vacío se escriben en el preajuste de mundo generado, en los archivos de dimensión del propio pack y, para una dimensión que otro mod define en un archivo de dimensión bajo `data/<espacio>/dimension`, en una sustitución generada de ese archivo. Una dimensión que otro mod crea en código queda fuera de alcance: RDPL registra una advertencia con su nombre y deja su terreno como está |
| el tipo de mundo de un mod, o `debug_all_block_states`, como `worldType`                                                                                            | ajustes                                                                                            | Los tipos de mundo son ahora preajustes de mundo, y el mundo moldeado se construye sobre el ruido por defecto del propio juego, biomas grandes, amplificado o plano. Un mundo de depuración no tiene terreno que moldear                                                                                                                                                                                            |
| `pregenKeepLoaded`, `pregenPauseAbove`, `pregenMillisPerRound`, `pregenRelightSays`, `hurryWritesAbove`                                                             | pregeneración                                                                                      | Ajustaban el escritor de chunks y el paso de reiluminación de 1.12.2. El sistema de chunks de aquí ilumina el terreno al crearlo y escribe con su propio calendario                                                                                                                                                                                                                                                 |
| `readCofhWorldFiles`                                                                                                                                                | ajustes                                                                                            | CoFH World y su propio formato de archivo no existen en este motor. Traducir esos archivos a un pack, como ya recomendaba 1.12.2, sigue siendo el camino                                                                                                                                                                                                                                                            |
| `name:meta` en `villagePathLamp*`                                                                                                                                   | aldeas                                                                                             | Los ids no llevan metadatos, así que un bloque de farol se escribe con su estado entre corchetes, y los datos de bloque entre llaves siguen leyéndose                                                                                                                                                                                                                                                               |
| `harvestTool` que nombra `shears` o una clase de herramienta de un mod                                                                                              | bloques                                                                                            | Aquí una herramienta lee etiquetas de bloque, no un nombre de clase, así que nada responde a uno. Nombra la propia etiqueta de bloque de la herramienta del mod en las `tags` de la variante                                                                                                                                                                                                                        |
| la etiqueta de pestaña de otro mod en `creativeTab`                                                                                                                 | bloques, ítems, fluidos                                                                            | Ahora una pestaña se conoce por su id, así que una etiqueta suelta se lee como una pestaña del propio pack. Nombra la pestaña del mod por su id, como `modid:main`                                                                                                                                                                                                                                                  |
| `modernChestPlacement`                                                                                                                                              | ajustes de vanilla                                                                                 | El juego empareja los cofres así desde 1.13: un cofre se une a un cofre simple contiguo solo cuando ambos miran en la misma dirección, y agacharse lo mantiene simple                                                                                                                                                                                                                                               |
| `loadingScreenPercent`                                                                                                                                              | ajustes                                                                                            | La propia pantalla de carga del mundo del juego ya muestra cuánto del área de aparición está listo                                                                                                                                                                                                                                                                                                                  |
| `disableOptimizations`                                                                                                                                              | ajustes                                                                                            | Desactivaba las optimizaciones de pregeneración y generación de 1.12.2, escritas para ese motor y sin equivalente aquí                                                                                                                                                                                                                                                                                              |
| `fixTinkersModelErrors`                                                                                                                                             | ajustes                                                                                            | Silenciaba los errores de modelo que las versiones de 1.12.2 de Tinkers' Construct y Construct's Armory registraban para cada herramienta, pieza y pieza de armadura. El arreglo se metía en esas versiones, así que aquí no hay nada sobre lo que actuar                                                                                                                                                           |
| criterios `achievement.`                                                                                                                                            | puntuación, funciones                                                                              | Los achievements pasaron a ser logros, que no llevan puntuación que contar. Un criterio `stat.` se lee como la estadística en que se convirtió                                                                                                                                                                                                                                                                      |
| `toggledownfall`, `stats`                                                                                                                                           | funciones                                                                                          | Los comandos ya no existen. `weather` nombra el clima que establecer, y `execute store` guarda el resultado de un comando                                                                                                                                                                                                                                                                                           |
| `gamerule gameLoopFunction`, y una regla del juego inventada por un pack                                                                                            | funciones                                                                                          | El juego decide qué reglas del juego existen. El port convierte el `gameLoopFunction` de un archivo de reglas del juego en la etiqueta `#minecraft:tick`, pero una línea de comando que lo establece se conserva para que la quites tú                                                                                                                                                                              |
| un nombre con el valor de datos `-1` o `*` que se convirtió en varios bloques o ítems                                                                               | funciones: `clear`, `testforblock`, `execute ... detect`, `fill ... replace`, `clone ... filtered` | Ahora una comprobación nombra un solo bloque o ítem. Nombra el que se quería, o una etiqueta como `#minecraft:wool`                                                                                                                                                                                                                                                                                                 |
| un estado de bloque escrito como pares `name=value` que no es el estado completo del bloque en 1.12.2, y un valor de datos en un bloque o ítem de otro mod          | funciones                                                                                          | Los reparadores de datos solo conocen estados completos de 1.12.2, y los metadatos de otro mod no tienen un nombre aplanado al que ir                                                                                                                                                                                                                                                                               |
| las partículas `footstep` y `take`, `locate Temple`, `spreadplayers` con más de un objetivo                                                                         | funciones                                                                                          | Las partículas ya no existen, un templo son ahora cuatro estructuras, y `spreadplayers` toma un solo argumento de objetivo                                                                                                                                                                                                                                                                                          |

[Contenido](../../HOWTO.md#español) · [← Anterior](10-other-mods.md)
