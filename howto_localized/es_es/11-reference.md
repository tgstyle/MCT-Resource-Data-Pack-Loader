[Contenido](../../HOWTO.md#español) · [← Anterior](10-other-mods.md)

# Referencia

## Listas de valores

*referencia*

Estos son los nombres que acepta el analizador dondequiera que las tablas de arriba dicen «uno de los materiales», y así sucesivamente. Todo lo que no se reconoce se anota en el registro y se sustituye por el valor por defecto.

### Nombres aceptados

*listas de valores*

**Materiales de bloque.** `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`.

**Tipos de sonido.** `wood`, `ground`, `plant`, `stone`, `metal`, `glass`, `cloth`, `sand`, `snow`, `ladder`, `anvil`, `slime`.

**Colores de mapa.** `air`, `grass`, `sand`, `cloth`, `tnt`, `ice`, `iron`, `foliage`, `snow`, `clay`, `dirt`, `stone`, `water`, `wood`, `quartz`, `adobe`, `magenta`, `light_blue`, `yellow`, `lime`, `pink`, `gray`, `silver`, `cyan`, `purple`, `blue`, `brown`, `green`, `red`, `black`, `gold`, `diamond`, `lapis`, `emerald`, `obsidian`, `netherrack`.

**Capas de renderizado.** `solid`, `cutout`, `cutout_mipped`, `translucent`. Si se deja vacío, el bloque elige una adecuada a su tipo.

**Rarezas.** `common`, `uncommon`, `rare`, `epic`.

**Partículas de antorcha.** `none`, `flame`, `colored`. `colored` usa `particleColor`.

**Clases de herramienta.** `pickaxe`, `axe`, `shovel`, `sword`.

**Ranuras de armadura.** `head` o `helmet`, `chest` o `chestplate`, `legs` o `leggings`, `feet` o `boots`.

**Tintes.** `biome`, `none`, o un color hexadecimal de seis dígitos. Los colores en cualquier parte de una definición son hexadecimales, con o sin un `#` inicial.

**Selectores de ítem.** Donde una lista admite nombres de ítem (un archivo de desactivación o de bloqueo, el `inputs` de un archivo de recetas, una lista de tooltip), `"@tab:<label>"` representa a todos los ítems de la pestaña creativa con esa etiqueta, como `"@tab:buildingBlocks"` o `"@tab:tools"`. La etiqueta distingue mayúsculas. Una etiqueta desconocida registra un error que nombra el selector y las etiquetas conocidas, y no selecciona nada.

**Comportamientos** para `behavesAs`. `till`, `path`, `bush`, `animals`.

**Tipos de planta** para `plantTypes`. `plains`, `desert`, `beach`, `cave`, `water`, `nether`, `crop`.

**Estructuras** para una plantilla de mundo, y para las propias listas del grupo `structures`. `villages`, `mineshafts`, `strongholds`, `temples`, `monuments`, `mansions`, `netherbridges`, `endcities`, `caves`, `ravines`, y `reccomplex`, que desactiva todo lo que Recurrent Complex genera por sí mismo, sus estructuras naturales y sus sustitutos de decoración, dejando intacto lo que ya está en pie en el mundo. Otras ocho nombran lo que coloca el paso de población en lugar de un generador de estructuras: `dungeons`, `waterlakes`, `lavalakes`, `netherlava`, `fire`, `glowstone`, `ice` y `animals`.

**Tipos de criatura** para apariciones y tasas de bioma. `creature`, `monster`, `ambient`, `water_creature`.

**Roles** para los `roles` de una plantilla de mundo. `ocean`, `river`, `beach`, `mushroom`, `swamp`, `hills`, `mountain`, `jungle`, `forest`, `savanna`, `sandy`, `mesa`, `snowy`, `wasteland`, `plains`, `water`. Cada uno nombra un bioma que cumple ese papel una vez que el bloqueo ha eliminado los que lo habrían hecho.

**Tipos de mineral** para `oreTypes`. `COAL`, `IRON`, `GOLD`, `REDSTONE`, `DIAMOND`, `LAPIS`, `EMERALD`, `QUARTZ`, `DIRT`, `GRAVEL`, `DIORITE`, `GRANITE`, `ANDESITE`, `SILVERFISH`, `CUSTOM`.

### Entradas de lista de biomas

*listas de valores*

Cada entrada de `biomeNames`, `biomeWhitelist` y `flatBedrockBiomes` es un nombre simple o uno de estos objetos.

```json
["minecraft:mesa", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}]
```

| Forma                   | Coincide con                                                                                       |
| ----------------------- | -------------------------------------------------------------------------------------------------- |
| `"name"`                | Un nombre amigable, un nombre completo del registro, una ruta sin más o un tipo de diccionario `#` |
| `{"regex": "<patrón>"}` | Biomas cuyo nombre completo del registro, como `minecraft:ocean`, coincide con todo el patrón      |
| `{"and": [<entradas>]}` | Biomas que coinciden con todas las entradas que contiene                                           |
| `{"or": [<entradas>]}`  | Biomas que coinciden con al menos una de las entradas que contiene                                 |

### Ajustes del mundo

*listas de valores*

Las claves de `terrain` de abajo, juntas en el bloque `settings` de una plantilla de mundo:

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

| Ajuste           | Tipo                   | Por defecto | Qué hace                                                                                                                                                                                                                                                                        |
| ---------------- | ---------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldName`      | cadena                 | vacío       | Rellena de antemano el cuadro de nombre de la pantalla de crear mundo, y la carpeta del guardado se deduce de él. Solo rellena el cuadro mientras este siga con el valor por defecto del juego y, a diferencia de la semilla y el modo de juego, no se vuelve a aplicar después |
| `worldSpawn`     | `x,z` o `x,y,z`        | vacío       | Dónde aparece cada mundo nuevo, aplicado solo al crear. Sin una y se usa la superficie al nivel del suelo del tipo de mundo                                                                                                                                                     |
| `worldBorder`    | entero, bloques        | `0`         | El diámetro del borde que recibe cada mundo nuevo, la cifra que toma `/worldborder set`. `0` deja el borde como está                                                                                                                                                            |
| `worldTime`      | entero, ticks          | `-1`        | La hora del día a la que se bloquea el overworld, en ticks, la cifra que toma /time set, así que 18000 es medianoche. El reloj se detiene y nunca avanza, tanto en mundos nuevos como existentes. `-1` deja correr el tiempo                                                    |
| `weatherCeiling` | lista de `dimension=y` | ninguno     | La y más alta a la que llegan la lluvia y la nieve. Un número solo cubre todas las dimensiones                                                                                                                                                                                  |
| `cloudHeight`    | lista de `dimension=y` | ninguno     | La y a la que se dibujan las nubes. Un número solo cubre todas las dimensiones, y vacío conserva la altura propia del juego                                                                                                                                                     |

**`worldName`** (grupo `terrain`) rellena de antemano el cuadro de nombre de la pantalla de crear mundo; la carpeta del guardado se deduce de él como de costumbre. Solo rellena el cuadro mientras este siga con el valor por defecto del juego, de modo que un nombre tecleado por el jugador nunca se sobrescribe, y a diferencia de la semilla y el modo de juego no se vuelve a aplicar después: lo que haya en el cuadro al crear es el nombre.

**`worldSpawn`** (grupo `terrain`): `x,z` o `x,y,z`. Se aplica solo al crear. Sin una y se usa la superficie al nivel del suelo del tipo de mundo. Las entradas no enteras se notifican y se ignoran. Es relevante sobre todo en superplano: la búsqueda de aparición de vanilla busca hierba al nivel del mar, nunca la encuentra en una pila de capas y puede vagar cientos de bloques; `worldSpawn` lo fija.

**`worldBorder`** (grupo `terrain`): diámetro del borde en bloques, la cifra que toma `/worldborder set`. Se aplica al crear; `0` (valor por defecto) deja el borde como está; se puede seguir moviendo por comando después. `worldBorderLimit` en la configuración limita lo que un pack puede pedir: un pack que pide más es rechazado y registrado, no recortado, de modo que un pack no puede imponer a un servidor un borde con el que el operador no estuvo de acuerdo.

**`worldTime`** (grupo `terrain`): un valor en ticks como el que toma `/time set` (`18000` medianoche, `6000` mediodía). Bloquea el reloj del Overworld; todo lo que lee la hora del día (aparición de mobs, dormir) ve el valor bloqueado. `-1` (valor por defecto) deja correr el tiempo. El análogo para el Overworld del `fixedTime` de una dimensión personalizada, e independiente de `doDaylightCycle`.

**`cloudHeight`** (grupo `terrain`): la y a la que se dibujan las nubes. Un número solo cubre todas las dimensiones; las líneas `dimension=y` (`0=384`) sobrescriben por dimensión. Es lo que fija un pack con edificios altos para que el horizonte urbano quede bajo las nubes en lugar de atravesarlas, y en un mundo rubic es una y absoluta, así que un techo elevado es el lugar para poner las nubes por encima. Vacío (valor por defecto) conserva la altura propia del juego, 128 en el Overworld, desplazada hacia arriba con `terrainOffset` en un mundo rubic.

**`weatherCeiling`** (grupo `terrain`): la y más alta a la que llegan la lluvia y la nieve. Un número solo cubre todas las dimensiones; las líneas `dimension=y` (`0=128`) sobrescriben por dimensión. Por encima de ella la lluvia no cae, la nieve no se asienta, los calderos no se llenan, los rayos no caen y no se dibuja ninguna precipitación; por debajo, el clima no cambia. Vacío (valor por defecto) significa sin techo. El hielo es temperatura y no precipitación, así que sigue formándose por encima de la línea.

### Física del mundo

*listas de valores*

**Física del mundo**: cuatro claves de `terrain`, cada una un multiplicador del valor vanilla (`1.0` = sin cambios), cada una admitiendo un valor solo para todas las dimensiones o sobrescrituras `dimension=value`:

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

| Ajuste                  | Escala                                                                                                                         | Notas                                                                                                                                                                               |
| ----------------------- | ------------------------------------------------------------------------------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldGravity`          | La aceleración de caída de jugadores, mobs, ítems soltados, bloques en caída, flechas, entidades lanzadas, TNT y esferas de XP | `0.17` es similar a la Luna; los arcos de salto y los alcances de los proyectiles se ajustan automáticamente                                                                        |
| `worldFallDamage`       | El daño por caída                                                                                                              | Una dimensión de baja gravedad suele querer que este coincida                                                                                                                       |
| `worldJumpStrength`     | La velocidad de salto                                                                                                          | Escala la fuerza del salto de la misma manera. Multiplica la velocidad del salto, así que la altura crece más rápido que el valor: 1.5 duplica aproximadamente lo alto que se salta |
| `worldTerminalVelocity` | La velocidad máxima de caída, como proporción del límite vanilla                                                               | El vuelo con elytra no se toca                                                                                                                                                      |

Con los cuatro vacíos (valor por defecto) se mantiene la física vanilla. En las dimensiones de Galacticraft, la clave de gravedad escala la propia gravedad de Galacticraft.

### Costuras del mundo

*listas de valores*

**Costuras del mundo**: apilan dimensiones en vertical. Al salir de un mundo por el suelo o por el techo, la entidad pasa a la dimensión de abajo o de arriba, con las mismas x y z.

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

| Ajuste              | Valor                                                                 | Por defecto | Qué hace                                                                                                                          |
| ------------------- | --------------------------------------------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `worldBelow`        | líneas `dimension=destino`, o un id suelto para todas las dimensiones | ninguno     | Dimensión a la que se entra al caer por debajo del suelo del mundo                                                                |
| `worldAbove`        | igual                                                                 | ninguno     | Dimensión a la que se entra al subir por encima del límite generado, es decir, el techo del Nether y no su límite de construcción |
| `worldSeamEntities` | booleano                                                              | `true`      | `true`: cruzan también ítems, mobs y otras entidades. `false`: cruzan solo los jugadores                                          |
| `worldSeamBedrock`  | booleano                                                              | `false`     | `true`: conserva el lecho de roca en el límite de la costura. `false`: el límite no genera ninguno y se puede excavar para pasar  |

Si ambas listas están vacías (el valor por defecto), todos los mundos permanecen cerrados. La capa de bloques más externa de un mundo es su umbral: entrar en la capa inferior te lleva hacia abajo, entrar en la superior te devuelve hacia arriba. Las llegadas aterrizan fuera de ella, tres capas hacia dentro al bajar y una al subir, de modo que nada rebota de vuelta de inmediato. Al bajar también se abren las capas situadas sobre el punto de llegada hasta el umbral, de forma que la entrada sigue siendo visible desde abajo y sirve de camino de vuelta.

Si rompes un bloque en una capa de umbral, el mundo del otro lado se ve a través de ella: el cielo de la dimensión inferior aparece bajo el suelo y el de la superior aparece sobre el techo. Esto se dibuja solo en el cliente, dentro de la distancia de renderizado, y no cambia nada del mundo en sí. El impulso se conserva al cruzar.

Los cruces de un jugador se recuerdan. Al bajar se marca el agujero, y al volver a subir cerca de él aterrizas donde ese agujero te dejó la última vez, de modo que un pozo que usas a menudo te devuelve siempre al mismo lugar conocido y no a uno nuevo. La primera vuelta calcula el aterrizaje: ese lugar si tiene suelo debajo; si no, el espacio más cercano donde se pueda estar de pie, buscando hacia fuera desde la costura a una altura cada vez; y si tampoco, un hueco excavado en el borde justo al lado del agujero, ya que un pozo cavado en vertical aún no tiene ningún saliente propio. Si subes por un sitio sin ningún agujero tuyo cerca, simplemente se crea un nuevo aterrizaje allí. Si llegas desde abajo y no hay ningún lugar transitable cerca, se recurre a la superficie de esa columna. Los pies y la cabeza se despejan si el lugar está dentro de la roca, rompiendo esos bloques como es debido para que suelten su botín, contenedores incluidos.

Las cadenas se apilan dando a cada dimensión sus propias líneas, y jinetes y monturas cruzan por separado.

Las puertas se aplican a los jugadores. Un jugador que no ha desbloqueado el destino recibe el mensaje de rechazo de la puerta y es devuelto al último suelo en el que estuvo, o a un saliente cerca de la costura; las costuras no colocan bloques, así que un pozo bloqueado no se puede aprovechar cayendo por él. Los ítems y los mobs no tienen puerta propia: con `worldSeamEntities` en `true` cruzan sin importar quién los perdió, y en `false` caen por un suelo abierto y se pierden como en cualquier agujero. `worldSeamBedrock` sella el suelo en su lugar, y un pack que conserva su lecho de roca aporta él mismo el paso, normalmente con una [sobrescritura de propiedades](03-blocks-and-items-2.md#sobrescritura-de-propiedades) que da a `minecraft:bedrock` una `hardness` positiva. Los chunks generados antes de la costura conservan el lecho de roca que ya tienen.

**Mundos Rubic**: `rubicWorld`, `worldMinHeight`, `worldMaxHeight`, `rubicWorldDimensions`, `rubicWorldDimensionsAreBlacklist` y `terrainOffset` también son claves de `terrain`: véase [Mundos Rubic](06-the-world-2.md#mundos-rubic).

## Claves de tecla, HUD y eventos de cliente

*referencia*

Las claves de los cuatro archivos del pack que se ejecutan en el cliente. Cada sección tiene sus propias reglas en [Archivos de teclas](09-control-1.md#archivos-de-teclas), [Archivos de HUD](09-control-1.md#archivos-de-hud), [Eventos de cliente](09-control-1.md#eventos-de-cliente) y [Archivos de visor de recetas](10-other-mods.md#archivos-de-visor-de-recetas).

### Claves de tecla

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| Clave      | Obligatorio | Valor                | Por defecto | Qué hace                                                                         |
| ---------- | ----------- | -------------------- | ----------- | -------------------------------------------------------------------------------- |
| `requires` | no          | lista de cadenas     | ninguno     | Mods, espacios de nombres u opciones `config:` que deben estar presentes         |
| `key`      | sí          | nombre de tecla      | ninguno     | La tecla pulsada, como `key.keyboard.g`                                          |
| `name`     | sí          | texto                | ninguno     | La etiqueta en la pantalla de controles; una clave de idioma se traduce          |
| `category` | no          | texto                | `RDPL`      | El grupo en la pantalla de controles                                             |
| `runs`     | no          | texto                | ninguno     | Se inicia para el jugador al pulsar                                              |
| `cooldown` | no          | ticks enteros        | `0`         | El tiempo mínimo entre dos pulsaciones                                           |
| `command`  | no          | nombre en minúsculas | ninguno     | Un comando del pack para la misma acción; necesita un `runs` que sea una función |

### Claves de HUD

```json
{ "anchor": "top_right", "offset": [-8, 8], "show": { "synced": "mana", "above": 0 }, "parts": [ { "type": "text", "text": "{mana} / {mana_max}" } ] }
```

| Dónde   | Clave                                 | Valor                                                                                              | Por defecto          | Qué hace                                                                 |
| ------- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | ------------------------------------------------------------------------ |
| archivo | `requires`                            | lista de cadenas                                                                                   | ninguno              | Mods, espacios de nombres u opciones `config:` que deben estar presentes |
| archivo | `anchor`                              | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom`, `bottom_right` | `top_left`           | Dónde se sitúa la fila                                                   |
| archivo | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | Mueve la fila desde su ancla, en píxeles                                 |
| archivo | `show`                                | objeto                                                                                             | siempre              | Cuándo se muestra la fila                                                |
| archivo | `parts`                               | lista                                                                                              | ninguno              | Las partes, dibujadas de izquierda a derecha                             |
| show    | `synced`                              | nombre de valor sincronizado                                                                       | ninguno              | El valor sincronizado que prueban las claves de abajo                    |
| show    | `is`, `isNot`                         | texto, número o booleano                                                                           | ninguno              | Igual a, o distinto de                                                   |
| show    | `atLeast`, `atMost`, `above`, `below` | número                                                                                             | ninguno              | Límites numéricos; `above` y `below` son estrictos                       |
| show    | `set`                                 | booleano                                                                                           | `true`               | `false` muestra solo mientras el valor no está asignado                  |
| show    | `data`                                | una comprobación o una lista                                                                       | ninguno              | Comprobaciones como en datos sincronizados                               |
| show    | `stage`, `notStage`                   | nombre de fase o lista                                                                             | ninguno              | Se muestra con, o sin, estas fases                                       |
| show    | `holds`                               | id de ítem, etiqueta `#` o `*`                                                                     | ninguno              | Se muestra mientras una mano sostiene una coincidencia                   |
| show    | `screen`                              | `none`, `any`, o un nombre de clase de pantalla                                                    | `any`                | Qué pantalla puede estar abierta                                         |
| parte   | `type`                                | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line`                                     | ninguno              | La parte a dibujar                                                       |
| parte   | `text`                                | texto con `{name}`                                                                                 | vacío                | Texto de una parte de texto                                              |
| parte   | `texture`                             | `namespace:path`                                                                                   | ninguno              | Imagen de un icono, o de un rectángulo                                   |
| parte   | `item`                                | id de ítem                                                                                         | ninguno              | Ítem de una parte de ítem                                                |
| parte   | `value`, `max`                        | número o `{name}`                                                                                  | `0`, `100`           | Relleno de la barra, frente a `max`                                      |
| parte   | `color`                               | color hexadecimal                                                                                  | `#FFFFFF`            | Color del relleno de la barra, del rectángulo o de la línea              |
| parte   | `back`                                | color hexadecimal                                                                                  | `#000000`            | Fondo de una barra                                                       |
| parte   | `from`, `to`                          | colores hexadecimales para un degradado                                                            | `#FFFFFF`, `#000000` | Inicio y fin del degradado                                               |
| parte   | `to`                                  | `[x, y]` para una línea                                                                            | ninguno              | Punto final de una línea, relativo a la parte                            |
| parte   | `direction`                           | `vertical` u `horizontal`                                                                          | `vertical`           | Dirección de un degradado                                                |
| parte   | `width`, `height`                     | píxeles enteros                                                                                    | según el tipo        | Tamaño de la parte                                                       |
| parte   | `x`, `y`, `alpha`                     | píxeles enteros; de 0 a 1                                                                          | `0`, `1`             | Desplazamiento y nivel de transparencia                                  |

### Claves de eventos de cliente

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note.pling" }
```

| Clave        | Obligatorio                | Valor                                                                                                                                                  | Por defecto | Qué hace                                                                  |
| ------------ | -------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ | ----------- | ------------------------------------------------------------------------- |
| `requires`   | no                         | lista de cadenas                                                                                                                                       | ninguno     | Mods, espacios de nombres u opciones `config:` que deben estar presentes  |
| `event`      | sí                         | `client_start`, `client_login`, `client_logout`, `client_tick`, `debug_text`, `block_highlight`, `tooltip`, `screen_open`, `key_press`, `client_event` | ninguno     | El tipo                                                                   |
| `every`      | no                         | ticks enteros, al menos 1                                                                                                                              | `20`        | Solo para `client_tick`                                                   |
| `filter`     | no                         | `dimension`; también `item` para `tooltip`, `block` e `item` para `block_highlight`                                                                    | todos       | Qué eventos cuentan                                                       |
| `when`       | no                         | objeto                                                                                                                                                 | ninguno     | Condiciones que el cliente puede comprobar; las demás rechazan la entrada |
| `show`       | no                         | lista de ids de HUD                                                                                                                                    | ninguno     | Elementos del HUD a mostrar                                               |
| `hide`       | no                         | lista de ids de HUD                                                                                                                                    | ninguno     | Elementos del HUD a ocultar                                               |
| `sound`      | no                         | id de sonido                                                                                                                                           | ninguno     | Sonido a reproducir                                                       |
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
| `bus`        | no                         | `forge`, `terrain_gen`, `ore_gen`                                                                                                                      | `forge`     | Bus de la clase, solo `client_event`                                      |
| `subclasses` | no                         | booleano                                                                                                                                               | `false`     | Ejecutar también para las clases que extienden `class`                    |

Las claves de `when` de un evento de cliente que el cliente no puede leer rechazan la entrada: `environments`, `season`, `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, y las claves de equipo, marcador y dieta. Un `when` con `script` también se rechaza. `hud_draw` es una parte de script de un archivo de HUD, no un tipo aquí, y `screen_close` se rechaza al cargar. Scripts: [Eventos de cliente](09-control-1.md#eventos-de-cliente).

### Claves de visor

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"] }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| Clave          | Obligatorio | Valor                                                         | Por defecto | Qué hace                                                                                             |
| -------------- | ----------- | ------------------------------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------- |
| `requires`     | no          | lista de cadenas                                              | ninguno     | Mods, espacios de nombres u opciones `config:` que deben estar presentes                             |
| `info`         | no          | lista de objetos con `items` y `text`                         | ninguno     | Una página de descripción en JEI para los ítems listados; `text` es una clave de idioma              |
| `hide_recipes` | no          | selector de recetas, más `types` como ids de categoría de JEI | ninguno     | Oculta las recetas de fabricación que elige el selector, y cada categoría de `types`                 |
| `add_items`    | no          | lista de ids de ítem, `{nbt}` permitido                       | ninguno     | Pilas de ítems añadidas a la lista de ítems de JEI; uno que difiere solo por NBT necesita `subtypes` |
| `hide_items`   | no          | lista de nombres de bloque e ítem, `#mineral` permitido       | ninguno     | Ítems ocultos de la lista de ítems de JEI                                                            |
| `hide_fluids`  | no          | lista de nombres de fluido                                    | ninguno     | Fluidos ocultos de la lista de ingredientes de JEI                                                   |
| `subtypes`     | no          | objeto, id de ítem a lista de claves NBT                      | ninguno     | Claves NBT que hacen que las pilas de un ítem cuenten como entradas distintas                        |
| `catalysts`    | no          | lista de objetos con `category` e `items`                     | ninguno     | Ítems mostrados como catalizador de una categoría de JEI                                             |
| `groups`       | no          | lista de objetos                                              | ninguno     | No admitido con JEI: se registra una vez y no se muestra                                             |

## Lista de carpetas

*referencia*

Todas las carpetas, con su ruta completa y un enlace a la sección que las describe, están en [Dónde van los archivos](01-getting-started.md#dónde-van-los-archivos).

## Comandos

*referencia*

### Tus propios comandos

*comandos*

`/rdpl` se ejecuta en tu propio equipo y no necesita permisos, porque todo lo que toca es tuyo. Una recarga vuelve a escanear la carpeta que posees, reaplica tus [sobrescrituras de propiedades](03-blocks-and-items-2.md#sobrescritura-de-propiedades) a tu propia copia de los bloques y los ítems, y refresca tus propios recursos; no llega a ningún servidor, así que la copia del servidor se recarga con `/rdplserver reload`. En un jugador las dos son la misma máquina, por lo que `/rdpl reload` también recarga las tablas de botín, los logros y las funciones del servidor integrado, igual que la recarga propia de vanilla. Funciona en cualquier servidor, tenga o no el mod.

| Comando                                                                                       | Nivel           | Qué hace                                                                                                                                                                                                                                          |
| --------------------------------------------------------------------------------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                  | ninguno         | Todos los packs cargados, su prioridad y lo que contienen. Haz clic en un pack para buscar un archivo en él                                                                                                                                       |
| `/rdpl which <namespace:path>`                                                                | ninguno         | Qué pack proporciona un archivo dado y a qué packs tapa                                                                                                                                                                                           |
| `/rdpl reload`                                                                                | ninguno         | Vuelve a escanear la carpeta, vuelve a aplicar tus sobrescrituras de propiedades y actualiza tus propios recursos. No llega a ningún servidor, así que la copia del servidor se recarga con `/rdplserver reload`; las recetas necesitan reiniciar |
| `/rdpl reload <group>`                                                                        | ninguno         | Recarga solo un tipo: `textures`, `models`, `languages`, `sounds` o `shaders`                                                                                                                                                                     |
| `/rdpl unused`                                                                                | ninguno         | Archivos de tus packs que nadie ha pedido todavía, normalmente por un error al escribir una ruta                                                                                                                                                  |
| `/rdpl config unused`                                                                         | ninguno         | Archivos de opciones en `rdploader/config` que ningún pack instalado define ya                                                                                                                                                                    |
| `/rdpl config prune`                                                                          | ninguno         | Elimina esos archivos                                                                                                                                                                                                                             |
| `/rdpl pixelmap <namespace:path>`                                                             | ninguno         | En qué resultó un [mapa de píxeles](03-blocks-and-items-1.md#texturas-escritas-como-mapas-de-píxeles), carácter por carácter                                                                                                                      |
| `/rdpl biome list`                                                                            | ninguno         | Todos los biomas que pueden generarse y su id                                                                                                                                                                                                     |
| `/rdpl biome list all`                                                                        | ninguno         | Lo mismo, incluidos los biomas que nada puede generar                                                                                                                                                                                             |
| `/rdpl biome here`                                                                            | ninguno         | El bioma en el que estás                                                                                                                                                                                                                          |
| `/rdpl dumpregistry`                                                                          | el del servidor | Enlazado. Escribe cada id de bloque e ítem, con sus metas y su NBT por defecto, en `rdpl-registry.txt` en la carpeta del servidor                                                                                                                 |
| `/rdpl biome find <name>`                                                                     | el del servidor | Enlazado. Se pasa a `/rdplserver biome find`, el único lado que conoce la semilla                                                                                                                                                                 |
| `/rdpl team`                                                                                  | ninguno         | Los bandos que ha puesto en juego un pack, cada uno con su color, a cuál perteneces y quién lidera cada uno                                                                                                                                       |
| `/rdpl team join [name]`                                                                      | ninguno         | Únete a un bando. Solo se ofrecen los bandos que un pack deja abiertos; no puedes entrar en un bando de mobs. Si omites el nombre, se te asigna al bando con menos jugadores entre los que admiten jugadores por `balance`                        |
| `/rdpl team leave`                                                                            | ninguno         | Abandona el bando en el que estás                                                                                                                                                                                                                 |
| `/rdpl team vote <player>`                                                                    | ninguno         | Vota por quién lidera tu bando, cuando el pack elige a su líder por votación. Un empate deja el bando sin líder                                                                                                                                   |
| `/rdpl team claim`                                                                            | ninguno         | Toma el liderazgo de tu bando, cuando el pack permite reclamarlo y nadie en el bando lo ejerce                                                                                                                                                    |
| `/rdpl round start`                                                                           | ninguno         | Inicia la ronda, cuando el pack la mantiene en un vestíbulo (`opens.by`). Para el líder de un bando o un operador                                                                                                                                 |
| `/rdpl round reset`                                                                           | ninguno         | Reinicia la ronda en curso, o convoca una votación para ello, según lo que permita el `reset` del pack. Para el líder de un bando, un jugador de un bando al que el pack permita convocar una votación, o un operador                             |
| `/rdpl round vote yes`, `no`                                                                  | ninguno         | Vota en una votación en curso para reiniciar la ronda. Para un jugador que pertenezca a un bando                                                                                                                                                  |
| `/rdpl team members [side]`                                                                   | ninguno         | Enlazado. Los jugadores de cada bando, o del que se indique                                                                                                                                                                                       |
| `/rdpl team join <side> <player>`                                                             | el del servidor | Enlazado. Pone a un jugador en un bando de inmediato, lanzando `team_join`. Para un operador                                                                                                                                                      |
| `/rdpl round end`                                                                             | el del servidor | Enlazado. Termina la ronda en curso por el final normal, lanzando `round_end`. Para un operador                                                                                                                                                   |
| `/rdpl round scores`                                                                          | ninguno         | Enlazado. La puntuación de cada bando en esta ronda                                                                                                                                                                                               |
| `/rdpl intro [player] [now]`                                                                  | ninguno         | Enlazado. Vuelve a reproducir la introducción en la próxima entrada, o con `now` de inmediato. Otro jugador necesita un operador                                                                                                                  |
| `/rdpl oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `game` | el del servidor | Enlazados. Se pasan palabra por palabra a `/rdplserver`, que decide, así que consulta la tabla siguiente                                                                                                                                          |

**Qué subcomandos del servidor están enlazados y por qué los demás no.** Un subcomando del servidor recibe un paso directo exactamente cuando el cliente no tiene ningún significado propio para ese nombre: `oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `team` y `game` solo pueden significar lo que significan en el servidor, así que `/rdpl` se los entrega. Los seis que el cliente también tiene, `reload`, `list`, `which`, `unused`, `config` y `biome`, conservan su propio significado sobre tus packs y tu cliente, y reenviarlos se lo quitaría. `biome find` es la única parte de un nombre compartido que pertenece al servidor de todos modos, ya que solo el servidor conoce la semilla del mundo, así que esa única forma se pasa mientras que `biome list` y `biome here` se quedan contigo. Eso también resuelve el permiso: lo decide la propia comprobación de operador del servidor, y un cliente no puede ni burlarla ni recibir una respuesta falsificada.

**`/rdpl` también llega al comando del servidor.** Todo lo que `/rdpl` no gestiona por sí mismo, `oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `team` y `game`, se pasa directamente a `/rdplserver` y se ofrece en el autocompletado con tabulador, de modo que hay un único comando que escribir en un jugador. Se pasa palabra por palabra y el servidor decide como siempre, permisos incluidos, así que escribir el nombre más corto no abre nada. Los subcomandos que tienen ambos, `reload`, `list`, `which`, `unused`, `biome` y `config`, se quedan con `/rdpl` y significan los packs propios del cliente. `biome find` es la única excepción dentro de un nombre compartido: solo el servidor conoce la semilla del mundo, así que esa forma se pasa mientras que `biome list` y `biome here` responden desde tu propio cliente.

**Edición del día a día:** `/rdpl reload textures` es mucho más rápido que F3+T en un modpack grande. F3+T sigue funcionando y lo recarga todo. Usa un simple `/rdpl reload` cuando *añadas* o *elimines* un archivo, ya que eso cambia lo que contiene la carpeta.

### Comandos de servidor

*comandos*

En un servidor dedicado, `/rdplserver` hace lo mismo con la copia de la carpeta del propio servidor. La columna Nivel es el nivel de permiso que necesita quien lo envía: `3` es un operador, `2` admite también bloques de comandos, `0` es cualquier jugador y `4` está por encima de operador y no alcanza a nadie. Solo `intro`, `team`, `card`, `data` y las tres formas de `goto` están abiertos por debajo de operador, y `goto` es el que un pack puede modificar.

#### Packs y archivos

*comandos de servidor*

| Comando                                                                       | Nivel | Qué hace                                                                                                                                                                                                                                                                                                                                                  |
| ----------------------------------------------------------------------------- | ----- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver reload`                                                          | 3     | Vuelve a escanear la carpeta del servidor y recarga las carpetas de la tabla de abajo                                                                                                                                                                                                                                                                     |
| `/rdplserver list`                                                            | 3     | Todos los packs que cargó el servidor, su prioridad y lo que contienen                                                                                                                                                                                                                                                                                    |
| `/rdplserver which <namespace:path>`                                          | 3     | Qué pack proporciona un archivo dado y a qué packs tapa                                                                                                                                                                                                                                                                                                   |
| `/rdplserver unused`                                                          | 3     | Archivos de los packs del servidor que nadie ha pedido                                                                                                                                                                                                                                                                                                    |
| `/rdplserver config unused`                                                   | 3     | Archivos de opciones en `rdploader/config` que ningún pack instalado define ya                                                                                                                                                                                                                                                                            |
| `/rdplserver config prune`                                                    | 3     | Elimina esos archivos                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver dumpregistry`                                                    | 3     | Escribe cada id de bloque e ítem, con metas, variantes y NBT por defecto, en `rdpl-registry.txt` en la carpeta del servidor, y responde con la ruta y las cantidades                                                                                                                                                                                      |
| `/rdplserver weight [player]`                                                 | 3     | Muestra el peso llevado, el límite, el escalón y la velocidad de movimiento del jugador, o indica que los pesos de ítems están desactivados                                                                                                                                                                                                               |
| `/rdplserver weight held`                                                     | 3     | Muestra el peso del ítem en tu mano principal: de cada uno, de la pila entera, y del ítem solo cuando es un contenedor que cuenta su contenido                                                                                                                                                                                                            |
| `/rdplserver locks [player]`                                                  | 3     | Muestra qué grupos de [bloqueos de ítems](04-crafting-loot-and-trade.md#bloqueos-de-ítems) están abiertos para el jugador y cuántas recetas le impiden los [bloqueos de recetas](04-crafting-loot-and-trade.md#bloqueos-de-recetas) (las diez primeras por nombre). Lo indica cuando no hay bloqueos definidos                                            |
| `/rdplserver ender <player> list`                                             | 3     | Enumera las ranuras del [almacén ender](03-blocks-and-items-1.md#contenedores) del jugador, esté conectado o no                                                                                                                                                                                                                                           |
| `/rdplserver ender <player> give`                                             | 3     | Mueve la pila de ítems de tu mano principal al almacén ender del jugador, uniéndola antes a las pilas iguales, y lo indica cuando no hay sitio                                                                                                                                                                                                            |
| `/rdplserver ender <player> take <slot>`                                      | 3     | Mueve la pila de esa ranura (contando desde 1) a tu inventario; lo que no quepa se queda en la ranura                                                                                                                                                                                                                                                     |
| `/rdplserver ender <player> clear [slot]`                                     | 3     | Vacía esa ranura, o todo el almacén si no se indica ranura                                                                                                                                                                                                                                                                                                |
| `/rdplserver scriptdata list world`                                           | 3     | Lista las claves de los [datos de script](09-control-1.md#scripts) del mundo. Lo indica cuando está vacío                                                                                                                                                                                                                                                 |
| `/rdplserver scriptdata list player <player>`                                 | 3     | Lista las claves de los datos de script de ese jugador conectado                                                                                                                                                                                                                                                                                          |
| `/rdplserver scriptdata list team <team>`                                     | 3     | Lista las claves de los datos de script de ese equipo. El equipo debe ser uno que defina un pack                                                                                                                                                                                                                                                          |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`    | 3     | Muestra el valor de una clave: texto, un número o `true` o `false`. Se rechaza cuando la clave no está definida                                                                                                                                                                                                                                           |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>` | 3     | Elimina una clave. Se rechaza cuando la clave no está definida                                                                                                                                                                                                                                                                                            |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`        | 3     | Elimina cada clave de ese ámbito                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver diet <player> [get]`                                             | 3     | Muestra cuántos alimentos distintos tiene el jugador en la memoria de dieta y cuántos alimentos ha comido en total. Se rechaza cuando ningún pack define una [dieta](04-crafting-loot-and-trade.md#variedad-de-comida)                                                                                                                                    |
| `/rdplserver diet <player> reset`                                             | 3     | Borra los alimentos comidos del jugador y lo devuelve al estado inicial, luego muestra los nuevos recuentos                                                                                                                                                                                                                                               |
| `/rdplserver hearts <player> [get]`                                           | 3     | Muestra los corazones actuales del jugador y su salud máxima                                                                                                                                                                                                                                                                                              |
| `/rdplserver hearts <player> reset`                                           | 3     | Devuelve los contadores de corazones del jugador a los corazones iniciales, como lo hace un reinicio de ronda: los contadores de pérdida se mantienen, el resto se borra. Luego muestra los nuevos corazones                                                                                                                                              |
| `/rdplserver exposure <player> [get]`                                         | 3     | Muestra cada [exposición](05-creatures-and-hazards-2.md#exposiciones) con el nivel actual del jugador y su nivel más alto. Se rechaza cuando ningún pack define una exposición                                                                                                                                                                            |
| `/rdplserver exposure <player> reset`                                         | 3     | Borra cada nivel de exposición y temporizador de daño del jugador. Un jugador que sigue de pie en la fuente recupera el nivel en el siguiente escaneo                                                                                                                                                                                                     |
| `/rdplserver schedule list`                                                   | 3     | Lista cada [programación](05-creatures-and-hazards-1.md#programaciones) con su id, la función que ejecuta y cuándo se ejecuta la próxima vez: en cuántos ticks, luego a diario para una programación `at`, o nunca más para una programación de una sola vez que ya se ejecutó. El id es el `id` del archivo, o el nombre del archivo cuando no tiene uno |
| `/rdplserver schedule run <id>`                                               | 3     | Ejecuta ahora la función de esa programación como servidor, digan lo que digan sus condiciones, y deja su temporizador como estaba                                                                                                                                                                                                                        |

`/rdplserver reload` vuelve a escanear primero la carpeta, luego recarga las carpetas de esta tabla, y añade, quita y reasigna el nivel de los [comandos de pack](#comandos-del-pack). Todo lo demás se lee una vez al iniciar el servidor, así que un cambio en ello necesita reiniciar. Las carpetas de recetas están en ese segundo grupo: `recipes`, `recipe_swaps`, `craft_rules` y `recipe_removals` se aplican mientras el juego construye sus recetas al iniciar, y una recarga no vuelve a hacerlo. `recipe_locks` es la única carpeta de recetas que se recarga.

| Carpetas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  | Se recarga con `/rdplserver reload`                                                                                                                                                                                     |
| ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancements`, `loot_tables`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | Sí, el juego recarga sus propias copias                                                                                                                                                                                 |
| `config`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  | Sí, se lee al escanear de nuevo                                                                                                                                                                                         |
| `teams`, `scoring`, `dice`, `games`, `cards`, `dialogs`, `hearts`, `diets`, `scripts`, `syncdata`, `zones`, `hurt_rules`, `schedules`, `spawn_locks`, `spawn_swaps`, `item_locks`, `recipe_locks`, `weights`, `overrides`, `entity_overrides`, `brewing`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  | Sí, cada uno se vuelve a cargar con la recarga                                                                                                                                                                          |
| `loot_injections`, `loot_removals`, `block_drops`, `player_loot`, `soulbound`, `columns`, `veins`, `paired_doors`, `carries`, `harvests`, `flower_spreads`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | Sí, cada uno se vuelve a leer tras el escaneo                                                                                                                                                                           |
| `blocks`, `items`, `fluids`, `fluid_rules`, `materials`, `tabs`, `sounds`, `potions`, `potion_types`, `enchantments`, `recipes`, `recipe_swaps`, `recipe_removals`, `furnace`, `fuels`, `functions`, `worldgen`, `worldtemplates`, `gates`, `exposures`, `caveregions`, `dimensions`, `celestial`, `portalframes`, `worldintro`, `structures`, `villages`, `structuremaps`, `citymaps`, `pathintersects`, `dungeons`, `dungeonthemes`, `blastplaster`, `gamerules`, `raids`, `biomes`, `entities`, `villagers`, `trades`, `tooltips`, `oredict`, `langgates`, `registry_remap`, `disabled`, `hardness`, `mob_drops`, `anvils`, `affixes`, `gems`, `enchanting`, `sleeping`, `leaf_decay`, `orders`, `ranks`, `commands`, `command_guards` | No, se leen al iniciar y necesitan reiniciar                                                                                                                                                                            |
| `for_each`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | Sí, los generadores se ejecutan de nuevo. Un cambio en los archivos `items`, `blocks`, `recipes`, `furnace` u `oredict` que escriben necesita reiniciar; véase [Generadores](04-crafting-loot-and-trade.md#generadores) |

#### Mundo y generación

*comandos de servidor*

| Comando                                   | Nivel | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ----------------------------------------- | ----- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver oregen`                      | 3     | Totales acumulados de la generación de minerales que se bloqueó, por mod y tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver generators`                  | 3     | Totales acumulados de los generadores de mundo que se bloquearon, por mod y tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver biome`                       | 3     | Todos los biomas que pueden generarse en el servidor                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver biome list [all]`            | 3     | Lo mismo con el id de cada bioma; `all` incluye los que nada puede generar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver biome here`                  | 3     | El bioma en el que estás, luego la región de cuevas (o `none`) y las estructuras de allí. La consola no está en ningún sitio, así que desde ella se pide un jugador en su lugar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver biome here <player>`         | 3     | El bioma, la región de cuevas y las estructuras de ese jugador, que es la forma que quieren la consola y un script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver biome find <name>`           | 3     | El lugar más cercano donde se genera un bioma, sin generar chunks para buscarlo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver dimensions`                  | 3     | Todas las dimensiones, incluidas las que añadieron los packs, cada una con una segunda línea de sus rasgos (gravedad, daño por caída, gravedad de flechas, duración del día, lluvia, nieve), sus entornos y el que está en uso, su estación y día, y si su archivo superpone una dimensión existente o la dimensión es propia del pack                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver vein <entry> [radius]`       | 3     | Dónde tiene sembradas sus vetas una entrada de worldgen de forma `vein` dentro de ese número de chunks (de 1 a 64, 8 por defecto) desde donde se ejecuta, empezando por las más cercanas, existan ya o no esos chunks. `/rdpl vein` lo reenvía a este                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3     | Sin `grow`, muestra el árbol en crecimiento en esa base o brote, o en cualquier bloque que colocó ese árbol: su regla o brote, la forma elegida con su giro y reflejo, el paso en que va sobre el total, la altura y la anchura de la forma final, la fase, el modo, el avance hacia el siguiente paso, la edad, la última razón por la que no creció, cuántos bloques posee y ha perdido, y cuántos troncos hay sueltos fuera del tronco (0 cuando está sano). Un árbol talado dice cuántas hojas le quedan por soltar. Dice `no tree at x y z` cuando no hay ninguno. `grow n` (1 por defecto, como máximo 64) da n pasos de una vez, primero las etapas del brote, sin tirada de probabilidad, luz ni condición; el espacio sigue comprobándose. En un brote que coincide con `trees` y aún no tiene árbol, el primer `grow` lo pone en marcha |

#### Comandos de puertas

*comandos de servidor*

| Comando                                   | Nivel | Qué hace                              |
| ----------------------------------------- | ----- | ------------------------------------- |
| `/rdplserver gate list`                   | 3     | Todas las puertas y si están abiertas |
| `/rdplserver gate check <player>`         | 3     | Qué puertas ha superado un jugador    |
| `/rdplserver gate grant <player> <gate>`  | 3     | Abre una puerta para un jugador       |
| `/rdplserver gate revoke <player> <gate>` | 3     | Vuelve a cerrarlo                     |

#### Comandos de datos sincronizados

*comandos de servidor*

`<target>` es `world`, o un jugador: un nombre, o un selector que elige a un jugador. `<team>` es el nombre de un equipo del marcador. `<name>` es el nombre del valor. Cada comando responde en el chat, y una asignación que las reglas rechazan lo indica allí y en el log.

| Comando                                                  | Nivel | Qué hace                                                                                                                                                                              |
| -------------------------------------------------------- | ----- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`           | 2     | Fija un valor declarado, del tipo con el que se declaró. El texto puede tener espacios                                                                                                |
| `/rdplserver data set <target> <name> <type> <value>`    | 2     | Fija un valor indicando su tipo, `text`, `number` o `bool`. Un nombre sin archivo necesita el tipo, y uno con archivo necesita su propio tipo. Un bool es `true`, `false`, `1` o `0`  |
| `/rdplserver data add <target> <name> <amount>`          | 2     | Suma un número a un valor numérico, partiendo de su valor por defecto o de 0. Un valor que no es numérico se rechaza                                                                  |
| `/rdplserver data remove <target> <name>`                | 2     | Quita el valor, para que vuelva a verse su valor por defecto, o nada                                                                                                                  |
| `/rdplserver data get <target> <name>`                   | 2     | Indica qué devuelve una lectura: para un jugador su propio valor, luego el de su equipo, luego el del mundo, luego el valor por defecto; para el mundo su valor, luego el por defecto |
| `/rdplserver data list [target]`                         | 2     | Lista los valores fijados para un destino, el mundo si se omite. Los valores por defecto no aparecen en la lista                                                                      |
| `/rdplserver data team <team> set <name> <value>`        | 2     | Asigna un valor declarado a un equipo, del tipo con el que se declaró. Se rechaza un equipo que no existe                                                                             |
| `/rdplserver data team <team> set <name> <type> <value>` | 2     | Asigna un valor de equipo indicando su tipo, como para un jugador                                                                                                                     |
| `/rdplserver data team <team> add <name> <amount>`       | 2     | Suma un número al valor numérico de un equipo, partiendo de su valor por defecto o de 0                                                                                               |
| `/rdplserver data team <team> remove <name>`             | 2     | Quita el valor del equipo, de modo que vuelven a verse para sus miembros el valor del mundo, su valor por defecto, o nada. Funciona con un equipo que ya no existe                    |
| `/rdplserver data team <team> get <name>`                | 2     | Indica el valor propio del equipo, y luego el valor por defecto                                                                                                                       |
| `/rdplserver data team <team> list`                      | 2     | Lista los valores asignados a un equipo. Los valores por defecto no se listan                                                                                                         |

#### Comandos de pasaje

*comandos de servidor*

| Comando                                                          | Nivel | Qué hace                                                                                                                                                                                                                                    |
| ---------------------------------------------------------------- | ----- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver portway list <jugador>`                             | 2     | Las paradas de la lista de un jugador                                                                                                                                                                                                       |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`     | 2     | Añade el pasaje de esa posición a la lista que nombra su `scope`: la lista global para un pasaje global, la lista del equipo del jugador para uno `team`, y en otro caso la lista propia del jugador. Sin dimensión se usa la del remitente |
| `/rdplserver portway forget <jugador> <x> <y> <z> [dimensión]`   | 2     | Quita una parada de la lista de un jugador                                                                                                                                                                                                  |
| `/rdplserver portway forget <jugador> all`                       | 2     | Vacía la lista de un jugador                                                                                                                                                                                                                |
| `/rdplserver portway forget <jugador> network <nombre>`          | 2     | Quita las paradas de una red                                                                                                                                                                                                                |
| `/rdplserver portway global list`                                | 2     | Las paradas que conoce todo jugador, los portways con `global` activado                                                                                                                                                                     |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`      | 2     | Quita una parada de la lista global compartida; `all` y `network <name>` sirven en lugar de la posición                                                                                                                                     |
| `/rdplserver portway team <name> list`                           | 2     | Las paradas que comparte un equipo                                                                                                                                                                                                          |
| `/rdplserver portway team <name> forget <x> <y> <z> [dimension]` | 2     | Quita una parada de la lista de un equipo; `all` y `network <name>` funcionan en lugar de la posición                                                                                                                                       |
| `/rdplserver portway send <jugador> <x> <y> <z> [dimensión]`     | 2     | Envía a un jugador al pasaje de esa posición, con acompañantes, sonidos, partículas y la carta de llegada, y sin puerta, precio ni espera                                                                                                   |
| `/rdplserver portway cooldown <jugador> <segundos>`              | 2     | Fija cuánto debe esperar un jugador para el siguiente viaje. `0` la borra                                                                                                                                                                   |

#### Comandos de pregeneración

*comandos de servidor*

| Comando                               | Nivel | Qué hace                                                                                                                                     |
| ------------------------------------- | ----- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>`         | 3     | Crea todos los chunks dentro de ese número de chunks desde donde se ejecuta. Véase [Pregeneración](07-generating-the-world.md#pregeneración) |
| `/rdplserver pregen <radius> relight` | 3     | Ejecuta solo la pasada de iluminación sobre el terreno que ya existe                                                                         |
| `/rdplserver pregen status`           | 3     | Cuánto lleva avanzada una ejecución                                                                                                          |
| `/rdplserver pregen stop`             | 3     | La termina                                                                                                                                   |

#### Jugadores, equipos y rondas

*comandos de servidor*

| Comando                                                                                  | Nivel | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ---------------------------------------------------------------------------------------- | ----- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver intro [player] [now]`                                                       | 0     | Hace que la introducción del mundo se reproduzca de nuevo la próxima vez que el jugador entre, o con `now` la reproduce de inmediato, igual que lo hace la llamada de script `rdpl.playIntro()`. Sin jugador es para ti, y cualquier jugador puede ejecutarlo. Nombrar a otro jugador necesita nivel 3. `now` no hace nada para un jugador en un cliente vanilla, uno que ya está leyendo la introducción, o uno sin página para él                                                                                                                                                                       |
| `/rdplserver sneak [on\|off]`                                                            | 0     | Activa o desactiva el crecimiento al agacharse para ti donde el entorno tiene `growth.sneak.toggle` (ninguna palabra lo cambia); en otros lugares solo indica que el efecto está desactivado. Cualquier jugador puede usarlo                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver team`, `team join [name]`, `team leave`, `team vote <player>`, `team claim` | 0     | Lo mismo que las formas de `/rdpl team` de arriba, que se pasan a estas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver round start`                                                                | 0     | Lo mismo que `/rdpl round start`, que se pasa a este                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver round reset`, `round vote yes`, `round vote no`                             | 0     | Lo mismo que las formas de `/rdpl round` de arriba, que se pasan a estas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver card <rule> [players]`                                                      | 2     | Muestra una [regla de tarjeta](08-game-modes.md#tarjetas) a los jugadores indicados, o a ti mismo, por su id o nombre de archivo. `when`, `repeat` y `cooldown` se omiten                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver card <rule> [players] key=value...`                                         | 2     | Igual que el comando anterior, y cada `key=value` reemplaza `{key}` en el título y en las líneas de la tarjeta. Las palabras tras un par sin `=` pertenecen a su valor                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver talk <number>`                                                              | 0     | Elige una respuesta por su número en el diálogo abierto. Las respuestas en las que se hace clic en un cliente vanilla lo ejecutan. [Diálogos](08-game-modes.md#diálogos)                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver talk open <players> <dialog> <npc>`                                         | 2     | Abre un diálogo a los jugadores indicados, con la entidad indicada como interlocutor, por el id del diálogo o el nombre de su archivo. El interlocutor debe estar en el mismo mundo y a 8 bloques como máximo. [Diálogos](08-game-modes.md#diálogos)                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver team members [side]`                                                        | 0     | Los jugadores de cada bando, o del bando indicado, en el color de ese bando. Un bando sin nadie lo dice. Es lo mismo que `/rdpl team members`, al que se le pasa esta orden                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver team join <side> <player>`                                                  | 3     | Pone a ese jugador en el bando de inmediato, por el mismo ingreso que usa el `team join` del propio jugador, así que se dispara `team_join`. Entra al instante incluso mientras corre una ronda. Se rechaza un bando desconocido o uno que un pack deja cerrado                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver team set <player> [side]`                                                   | 3     | Pone a ese jugador en el bando de inmediato, por el mismo ingreso que `team join <side> <player>`, así que se dispara `team_leave` para el bando que deja y `team_join` para el nuevo. Sin bando, el jugador pasa al bando más pequeño que equilibra. Se rechaza un bando desconocido o uno que un pack deja cerrado                                                                                                                                                                                                                                                                                      |
| `/rdplserver team remove <player>`                                                       | 3     | Saca a ese jugador de su bando, así que se dispara `team_leave`. Avisa cuando el jugador no está en ningún bando                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver round end`                                                                  | 3     | Termina la ronda en curso por el cierre normal, así que se reparten las puntuaciones, se muestran los resultados y se dispara `round_end`. Se rechaza cuando no hay ronda en marcha, o cuando el lobby tiene una                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver round scores`                                                               | 0     | La puntuación de cada bando en esta ronda, una línea por bando en su color, con cada objetivo de puntuación de la ronda. Es lo mismo que `/rdpl round scores`, al que se le pasa esta orden                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver raid list`                                                                  | 3     | Cada incursión en curso en cualquier dimensión: su incursión, el tipo de objetivo, la dimensión, la posición y la oleada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver raid stop [raid\|player]`                                                   | 3     | Detiene las incursiones en curso: sin nada indicado, todas; con una incursión indicada, las de esa incursión; con un jugador indicado, las de ese jugador o las de su base. Una incursión detenida termina sin victoria ni derrota                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver raid <raid> [jugador o x y z]`                                              | 3     | Inicia el [asalto](08-game-modes.md#asaltos) indicado sobre un jugador, en una posición o, sin ninguno, sobre ti, sin aldea. Se rechaza mientras haya otro asalto en curso dentro de `reach`                                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver raid <raid> base [jugador]`                                                 | 3     | Inicia el [asalto](08-game-modes.md#asaltos) indicado sobre la base de un jugador o, sin ninguno, sobre la tuya, tal como describe [Asaltos sobre bases y jugadores](08-game-modes.md#asaltos-sobre-bases-y-jugadores). Se rechaza cuando no hay base que cumpla o cuando ya hay un asalto en curso sobre la base de ese jugador                                                                                                                                                                                                                                                                          |
| `/rdplserver raid <raid> player <jugador>`                                               | 3     | Inicia el [asalto](08-game-modes.md#asaltos) indicado sobre ese jugador, esté donde esté. Se rechaza mientras haya un asalto en curso sobre ese jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver environment [<dimensión> <nombre>]`                                         | 2     | Pasa una dimensión a uno de sus [entornos](06-the-world-1.md#entornos), o le devuelve su propio aspecto con `default`. Solo, lista cada dimensión que tiene entornos y el que usa cada una                                                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver season <dimension> [name]`                                                  | 2     | Muestra la [temporada](06-the-world-1.md#estaciones) actual de la dimensión, con su día y su lugar en el año. Con un nombre mueve el reloj de la dimensión al primer día de esa temporada: una dimensión con `ownDay` cambia solo su propio conteo de días, una con `worldTime` mueve el conteo de días del Overworld y con él el de cada dimensión de ese reloj, y una con `totalTime` se rechaza, porque ese tiempo no se puede fijar. `/rdplserver environment` sin argumentos también termina cada línea con la temporada y el día de la dimensión. El cambio de entorno llega en menos de un segundo |
| `/rdplserver portal list <player>`                                                       | 2     | El portal que recuerda el jugador para cada dimensión, y los portales de cada dimensión cargada que el jugador encendió                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2     | Hace que el jugador olvide el portal recordado de esa dimensión, o de todas las dimensiones si no hay argumento o con `all`, de modo que el próximo cruce encuentre o construya uno desde cero. El jugador debe estar conectado                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver reset`                                                                      | 3     | Deja el mapa como lo hace el final de una ronda: todos quedan retenidos, se barren las entidades, se borran las puntuaciones, se ejecutan los `resetRuns`, los jugadores se llevan a `resetSendsTo` y se liberan, y se abre una ronda con el recuento inicial, como describen los ajustes de reinicio de [Pregeneración](07-generating-the-world.md#pregeneración). No se pasa desde `/rdpl`                                                                                                                                                                                                              |
| `/rdplserver ownership sweep [dimension]`                                                | 3     | Carga cada chunk guardado, uno por tick, para que la liberación o eliminación de los bloques de equipos desaparecidos llegue también a chunks que nadie visita. Sin dimensión recorre todas las dimensiones y después vuelve a contar cuántos bloques tiene cada dueño, olvidando a los dueños desaparecidos que no tengan ninguno; con una dimensión solo recorre esa y no vuelve a contar nada. Un reinicio continúa donde se detuvo                                                                                                                                                                    |
| `/rdplserver ownership status`                                                           | 3     | Hasta dónde ha llegado el barrido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver ownership cancel`                                                           | 3     | Detiene el barrido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver claim`                                                                      | 0     | Reclama el chunk en el que estás, para tu equipo o para ti, según `claimWho`. Necesita `command` en `methods`; el nivel es `commandLevel`                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver claim <radius>`                                                             | 0     | Reclama cada chunk libre en un cuadrado de tantos chunks alrededor de ti, hasta `commandRadius`. Los chunks ocupados se omiten y se cuentan en la respuesta, y todo el comando se rechaza si el cuadrado pasaría del límite                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver claim for <equipo o jugador>`                                               | 2     | Reclama el chunk en el que estás para otro equipo o jugador, saltándose el límite, `mustTouch`, `minDistance` y `spawnRadius`. Necesita `opLevel` además del nivel del comando                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver unclaim`                                                                    | 0     | Libera el chunk en el que estás, si es tuyo. Los ops pueden liberar así el chunk de otro dueño                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver unclaim <radius>`                                                           | 0     | Libera tus chunks en un cuadrado de tantos chunks alrededor de ti                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver unclaim all`                                                                | 0     | Libera todos los chunks que tienen tu equipo o tú                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver claims`                                                                     | 0     | Lista tus reclamaciones por dimensión y chunk, agrupadas en tramos, con el recuento y el límite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver claims <equipo o jugador>`                                                  | 2     | Lista las reclamaciones de otro dueño. Necesita `opLevel`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

#### Ir a lugares

*comandos de servidor*

| Comando                             | Nivel                | Qué hace                                                                                                                                                                                                                                                                              |
| ----------------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver goto <structure>`      | `gotoLevel`, `3`     | Te lleva a la más cercana a la que nadie ha ido todavía, buscando sin generar el terreno por el camino                                                                                                                                                                                |
| `/rdplserver goto <structure> next` | `gotoNextLevel`, `3` | Te lleva a la siguiente más cercana a la que no te han llevado en esta sesión, haya sido visitada antes o no                                                                                                                                                                          |
| `/rdplserver goto <structure> back` | `gotoBackLevel`, `3` | Te lleva a la anterior, retrocediendo por los lugares a los que te ha enviado esta sesión                                                                                                                                                                                             |
| `/rdplserver goto <biome>`          | `gotoLevel`, `3`     | Te lleva al lugar más cercano de ese bioma, indicado por su ID como `minecraft:river`, y te deja en su superficie; `next` y `back` funcionan igual que con una estructura. Un bloque de comandos o la consola puede ejecutar siempre cualquier `goto`, digan lo que digan los niveles |

#### Juegos

*comandos de servidor*

| Comando                                                    | Nivel          | Qué hace                                                                                                                                                                                       |
| ---------------------------------------------------------- | -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver game coin`                                    | 0              | Lanzar una moneda. Cara cuenta como 1, cruz como 0                                                                                                                                             |
| `/rdplserver game die <sides>`                             | 0              | Tirar un dado de 2 a 1000 caras                                                                                                                                                                |
| `/rdplserver game die <name>`                              | 0              | Tirar un [dado del pack](08-game-modes.md#dados-y-mazos) según sus pesos                                                                                                                       |
| `/rdplserver game dice <roll>`                             | 0              | Tirar hasta 100 dados y sumarlos, como `2d6`, `d20` o `3d8-2`. Se muestra cada dado                                                                                                            |
| `/rdplserver game advantage [roll]`, `disadvantage [roll]` | 0              | Tirar dos veces y quedarse con el total mayor, o el menor. Sin indicarla, la tirada es `1d20`                                                                                                  |
| `/rdplserver game pick player`                             | 0              | Elegir al azar un jugador conectado                                                                                                                                                            |
| `/rdplserver game pick team [team]`                        | 0              | Elegir al azar un equipo del marcador, o un miembro conectado del equipo nombrado                                                                                                              |
| `/rdplserver game deck draw <name>`                        | 0              | Robar una carta de lo que queda de un mazo del pack                                                                                                                                            |
| `/rdplserver game deck left <name>`                        | 0              | Cuántas cartas le quedan al mazo                                                                                                                                                               |
| `/rdplserver game deck shuffle <name>`                     | 2              | Devolver todas las cartas                                                                                                                                                                      |
| `/rdplserver game teamroll [roll]`                         | 0              | Todos en el bando del remitente tiran y gana el mayor, con el empate sorteado. Sin equipos, el remitente tira solo                                                                             |
| `/rdplserver game tiebreak [objective]`                    | 2              | Sortear uno de los bandos empatados en cabeza de un objetivo: el nombrado, si no el primer objetivo de puntuación con `tiebreak`, si no el primero                                             |
| `/rdplserver game board list`                              | 0              | Cada tablero del mundo, con su juego, su posición y su estado                                                                                                                                  |
| `/rdplserver game board start <game> <board> [x y z]`      | 2              | Montar un tablero donde está quien lo envía, o en la posición indicada, y colocar sus piezas                                                                                                   |
| `/rdplserver game board end <board>`                       | 2              | Quitar un tablero y sus piezas                                                                                                                                                                 |
| `/rdplserver game board show <board>`                      | 0              | La posición en letras, fila por fila, con quién tiene cada bando, su tiempo y a quién le toca                                                                                                  |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0              | Mover una pieza por nombres de casilla, como `e2 e4`, con la pieza en que se convierte una promoción                                                                                           |
| `/rdplserver game board resign <board>`                    | 0              | Abandonar la partida                                                                                                                                                                           |
| `/rdplserver game board draw <board>`                      | 0              | Ofrecer tablas, o aceptar la oferta del otro bando                                                                                                                                             |
| `/rdplserver game board takeback <board>`                  | 0              | Pedir deshacer la última jugada, o aceptar la petición del otro bando                                                                                                                          |
| `/rdplserver game board ai <board> <side> <level>`         | 2              | Hacer que el ordenador juegue un bando a un nivel de 1 a 4, o devolverlo con 0                                                                                                                 |
| `/rdplserver game last [count]`                            | 0              | Las últimas tiradas, la más reciente primero: 10, o la cantidad indicada hasta 50                                                                                                              |
| `/rdplserver game pass`                                    | 0              | Termina antes de tiempo el turno del bando de quien lo envía cuando un archivo de puntuación juega por turnos. Desde un bloque de comandos o la consola termina el turno de quien esté jugando |
| `/rdplserver game <roll> store <objective>`                | como la tirada | Escribe el número de la tirada en la puntuación propia de quien la envía en ese objetivo                                                                                                       |
| `/rdplserver game <roll> audience <who>`                   | como la tirada | Cambia quién se entera de la tirada, según la lista de abajo                                                                                                                                   |

Cualquier tirada puede terminar con `store <objective>`, que escribe su número en la puntuación propia del remitente en ese objetivo, y con `audience <quién>`, que sustituye el valor por defecto del pack: `self`, `team` (el bando del remitente, o solo el remitente sin equipos), `all`, `radius <bloques>` (jugadores del mismo mundo a esa distancia) o `silent`, que solo guarda. `/rdpl game` se pasa a este comando.

### Quién puede usar goto

*comandos*

**Abrir `goto` a más gente.** Todo `/rdplserver` necesita un operador, nivel 3, salvo `intro` y `team`, que son comandos propios del jugador y siempre de nivel 0, y `card`, que es de nivel 2 para que un bloque de comandos pueda mostrar una tarjeta, y `game`, cuyas partes llevan [niveles propios](#quién-puede-usar-game). Las tres formas de `goto` son lo único que decide un pack: cada una lleva un nivel de permiso propio que un pack o la configuración pueden bajar, por separado de las otras dos y del resto del comando.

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

| Ajuste            | Qué gobierna                            |
| ----------------- | --------------------------------------- |
| `locateLevel`     | El `/locate` de vanilla                 |
| `gotoLevel`       | `goto <structure>`                      |
| `gotoNextLevel`   | `goto <structure> next`                 |
| `gotoBackLevel`   | `goto <structure> back`                 |
| `gotoPlaceLevels` | Un lugar con nombre, en las tres formas |

El valor es el nivel de permiso que necesita quien lo envía. `3` (operador) es el valor por defecto. `2` lo admite también para moderadores, y `0` lo abre a cualquier jugador. Un bloque de comandos o la consola pueden ejecutar `goto` siempre, digan lo que digan los niveles, de modo que un pack puede poner un salto en un botón o una placa de presión sin exponer el resto de `/rdplserver`. Los tres ajustes son independientes: por ejemplo, `next` abierto a los moderadores para una visita guiada a las aldeas mientras `back` sigue reservado a operadores.

Como `intro` está abierto a todos, cualquier jugador llega a `/rdplserver` en sí, así que cada uno de los demás subcomandos comprueba por su cuenta que se es operador y lo rechaza con un mensaje. El autocompletado con tabulador coincide: a quien no es operador se le ofrece `intro`, `team` cuando un pack pone en juego un bando, y también `goto` en cuanto un nivel le permite usarlo.

`gotoPlaceLevels` sustituye a los tres ajustes para lugares concretos, como entradas `nombre=nivel`, igual que en el ejemplo anterior. El nombre es lo que escribirías después de `goto`: uno de vanilla como `Village` o `Mansion`, o un nombre registrado con `locateAs` en una entrada `imprint`. La comparación no distingue mayúsculas de minúsculas. Un nivel de `4` está por encima de operador y cierra ese lugar a todo el mundo: es la forma de ocultar un lugar mientras el resto de `goto` está abierto. Los pasajes no son lugares para `goto`: el viaje entre pasajes sigue las claves propias del pasaje, y `gotoPlaceLevels` no se aplica a él.

Una entrada fija un nivel para las tres formas de ese lugar. Un lugar que no figura en la lista recurre a los tres ajustes anteriores, y un nombre no registrado nunca coincide.

El autocompletado con tabulador sigue las mismas reglas, así que tras `goto` a quien lo envía solo se le ofrecen los lugares a los que realmente puede ser llevado.

Estos ajustes están en el grupo `commands`, así que `control.commands` en la configuración decide si un pack puede establecerlos siquiera, y `off` ahí mantiene todo en operador, pida lo que pida un pack.

### Quién puede usar game

*comandos*

Cada parte de `game` tiene su propio nivel: 0 para cada tirada, y 2 para `deck shuffle`, `tiebreak`, `board start`, `board end` y `board ai`. `gameLevels` cambia cualquiera de ellos, como entradas `parte=nivel`, donde la parte es lo que sigue a `game`.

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

El nombre del archivo lo eliges tú y varios archivos se acumulan. Un archivo añade un comando de barra que puede escribir cualquiera permitido por `permission`, con argumentos tipados, y ejecuta una función cuando se usa. La función se ejecuta como el jugador que escribió el comando, con nivel de permiso 2 para los comandos que contiene y sin salida al chat, o como el servidor cuando el comando viene de la consola o de un bloque de comandos. Los comandos se añaden al arrancar el servidor, y `/rdplserver reload` los añade, cambia y quita después, así que un archivo nuevo, cambiado o borrado solo necesita una recarga. Un comando cuyo archivo ya no existe responde `The command /<name> is no longer defined by any pack`.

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

| Clave        | Obligatorio                           | Valor               | Por defecto           | Qué hace                                                                                                                                                                                              |
| ------------ | ------------------------------------- | ------------------- | --------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | no                                    | texto               | el nombre del archivo | La palabra que se escribe tras la barra: letras minúsculas, dígitos y guiones bajos. Cualquier otra cosa se registra en el log y el archivo se ignora. Tampoco vale un nombre que ya usa otro comando |
| `runs`       | uno de `runs`, `script`, `scriptFile` | id de función       | ninguno               | La función a ejecutar. Un archivo sin ninguna de las tres se ignora y el log lo dice. Una función que ningún pack proporciona se registra en el log cada vez que se usa el comando                    |
| `permission` | no                                    | entero `0` a `4`    | `2`                   | El nivel de permiso necesario. `0` deja usarlo a cualquier jugador, `2` admite también bloques de comandos, `3` es operador. Un número fuera de `0` a `4` se registra en el log y se usa `2`          |
| `args`       | no                                    | lista de objetos    | ninguno               | Los argumentos, en el orden en que se escriben. Ver abajo                                                                                                                                             |
| `requires`   | no                                    | lista de ids de mod | ninguno               | El archivo se omite a menos que estén cargados todos. Las entradas `config:` y `file:` funcionan como en el resto de sitios                                                                           |
| `script`     | uno de `runs`, `script`, `scriptFile` | texto               | ninguno               | JavaScript en línea que se ejecuta en lugar de una función                                                                                                                                            |
| `scriptFile` | uno de `runs`, `script`, `scriptFile` | ruta                | ninguno               | Una ruta dentro de `scripts/` en el mismo namespace, que acaba en `.js`                                                                                                                               |

Un archivo de comando necesita exactamente uno de `runs`, `script` y `scriptFile`. Un archivo sin ninguno se ignora, y también uno con más de uno, y el log lo dice. Un comando de script recibe cada argumento como una variable del mismo nombre: un número entero para `int`, un número decimal para `number`, texto para el resto, y nada cuando el argumento se omitió o no es un número. Ningún argumento puede llamarse `rdpl` ni `sender`, porque el script recibe también esos dos. `sender.reply(text)` responde a quien usó el comando, `sender.getName()` es su nombre, `sender.isPlayer()` indica si es un jugador y `sender.player()` es ese jugador, o nada. Un script que falla, no compila o supera el límite hace que el comando responda `The command /<name> failed; the server log names the script`, y el script no se desactiva.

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

Escribir muy pocos argumentos, o demasiados cuando el último no es `text`, muestra la línea de uso, como `/giveruby [who] [count] [note]`, con los obligatorios entre ángulos y los opcionales entre corchetes. Un valor `string` o `text` que empieza por `@` o contiene alguno de `{ } " \` o un salto de línea se rechaza con la línea de uso, así un jugador no puede colar un selector o texto de comando extra en la función. Un `number` se pasa escrito en dígitos simples. Antes de ejecutar la función, cada `$(name)` se sustituye por el valor del argumento, línea a línea, y una línea que empieza por `$` pierde ese `$`. Un `$(name)` para el que el comando no tiene argumento se queda como está, y el log lo nombra al cargar los comandos. Una función que ya no se puede analizar cuando se han puesto los valores se registra en el log y no se ejecuta nada.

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

| Clave     | Obligatorio | Valor                 | Por defecto                    | Qué hace                                                                                                                                                                                                                 |
| --------- | ----------- | --------------------- | ------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `guard`   | sí          | nombre de comando     |                                | El comando a detener, sin la barra, como `home` o `tp`. Un alias del comando también cuenta. Un archivo sin nombre se ignora. `rdpl` y `rdplserver` no se pueden proteger y el archivo se ignora con una línea en el log |
| `when`    | no          | objeto                | siempre                        | La protección detiene el comando solo mientras se cumplan estas condiciones. Las mismas claves que un [Cuándo](08-game-modes.md#cuándo) de una tarjeta                                                                   |
| `unless`  | no          | objeto                | ninguno                        | La protección deja pasar el comando mientras se cumplan estas condiciones, y lo detiene en otro caso. Las mismas claves que `when`                                                                                       |
| `message` | no          | clave de lang o texto | el error de permiso de vanilla | Se muestra en rojo al jugador detenido. Un texto sin espacios que contenga un punto se lee como clave de lang; cualquier otra cosa se muestra tal cual                                                                   |

Un comando se detiene cuando `when` se cumple, o no está, y `unless` no se cumple, o no está. Un archivo sin ninguna de las dos claves detiene el comando para todos, y el log lo advierte. Un `when` o `unless` vacío se registra en el log y se ignora. Las protecciones se aplican solo a jugadores: la consola y los bloques de comandos nunca se detienen, y el log anota cada parada con el archivo, el comando y el jugador. La primera protección que detiene un comando es la única que muestra su mensaje. En `unless`, indica la condición que el jugador debe cumplir para usar el comando; en `when`, la condición en la que está cerrado.

## Conviene saber

*referencia*

- CraftTweaker y GroovyScript se ejecutan después de RDPL, así que sus cambios siguen ganando.
- Las recetas solo se cargan al iniciar, por lo que los cambios en ellas requieren un reinicio y no una recarga.
- Las funciones guardadas en la propia carpeta de datos de un mundo siguen teniendo prioridad sobre una función de un pack, y lo mismo ocurre con los logros de ese mundo.
- Una estructura que ya se ha generado permanece cargada hasta que sales del mundo.
- Las mayúsculas y minúsculas de los nombres de archivo importan. Si la capitalización de tu archivo no coincide con lo que pidió el juego, RDPL lo carga igualmente pero te avisa, porque en Linux no se encontraría en absoluto. `warnOnCaseMismatch`, en la categoría `packs` de la configuración, desactiva el aviso.
- Pon un `pack.png` en `rdploader` para dar un icono al pack. Sin él se muestra el icono de RDPL.
- La carpeta se puede mover o renombrar con la opción `rootDirectory` de `config/mct_resourcedatapackloader_mixin.cfg`. También funciona una ruta absoluta, y requiere un reinicio.
- Los blockstates que nombran un modelo de vanilla sin más heredan también las texturas de vanilla. Los modelos padre como `cube_all` y `cross` toman sus texturas del blockstate y no dan problemas.
- `forge_marker: 1` no admite multipart, así que los blockstates de las enredaderas tienen que ser multipart de vanilla normal, con las texturas integradas en el modelo.
- La pantalla de carga de Forge se dibuja con colores oscuros, con el logotipo de este mod en lugar del de Forge. `darkSplash` en la categoría `client` de la configuración devuelve los colores propios de Forge; los colores fijados a mano en `config/splash.properties` se dejan como están en ambos casos, y requiere un reinicio.

## Cuando algo no funciona

*referencia*

**Revisa primero `logs/rdpl.log`.** Todo lo que hace RDPL va ahí y no al registro principal. Los logros, las tablas de botín, las recetas, las funciones, las estructuras y cada pieza de contenido se registran con el pack del que proceden, y todo lo que está mal formado se registra con el motivo.

**Los errores se notifican a los operadores.** Cuando un pack causa un error al cargarse o al ejecutarse (un archivo que no se puede interpretar, un script que falla, una receta o una tabla de botín mal formada), cada operador conectado (nivel de permiso 2 o superior) recibe una línea en el chat: "<pack> tuvo errores, consulta rdpl.log para más información". Un operador que esté desconectado la recibe la próxima vez que entre. Cada pack se notifica una vez por recarga, y la misma línea se escribe también en `logs/latest.log` poco después de que arranque el servidor. La línea indica qué pack revisar; `rdpl.log` indica qué está mal.

**Las texturas y otros recursos son distintos.** Se piden con demasiada frecuencia como para registrarlos uno a uno, así que en su lugar `/rdpl unused` enumera los archivos de tus packs que nadie ha pedido. Ejecútalo cuando el juego haya terminado de cargar. Un archivo con la ruta correcta siempre se pide, así que lo que aparezca en la lista suele ser un error al escribir, pero ten en cuenta que algunos archivos solo se cargan cuando hacen falta, como los idiomas distintos del que juegas.

**Un zip sin un directorio `assets` dentro se omite,** y lo mismo ocurre con cualquier carpeta en `rdploader`, y el registro lo indica.

**`/rdpl which minecraft:textures/blocks/stone.png`** te dice exactamente qué pack sirve un archivo y a qué está tapando.

**Para ver qué aporta cada pack,** pon `logContents` en `true` en la categoría `packs` de la configuración. El registro nombra entonces cada pack encontrado y cuántos archivos de cada tipo aporta. Es `false` por defecto.

**Una petición de un archivo con `#` en el nombre** suele significar una variable de textura de un modelo que nadie rellenó. `traceUnresolvedVariables`, en la misma categoría, registra una traza de pila la primera vez que se pide uno, indicando qué lo pidió. Es `false` por defecto.

**Si sospechas de las aceleraciones de la generación,** `disableOptimizations`, en la categoría `worldgen` de la configuración, desactiva todas las optimizaciones de pregeneración y generación, para que veas si alguna es la causa. Es `false` por defecto y requiere reiniciar.

## Extra: ajustes de vanilla

*referencia*

Pequeños cambios en el comportamiento de vanilla, cada uno activable en la categoría `tweaks` de la configuración.

| Opción                 | Por defecto | Qué hace                                                                                                                                    |
| ---------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `promptLeafDecay`      | `true`      | `true`: las hojas que pierden su árbol desaparecen en menos de un segundo. `false`: esperan a los ticks aleatorios                          |
| `lenientPaths`         | `true`      | `true`: se pueden hacer caminos de hierba bajo un bloque y se mantienen cuando se coloca uno encima. `false`: se aplica la regla de vanilla |
| `unbreakableSpawners`  | `false`     | `true`: los spawners de mobs no se pueden minar ni hacer explotar. `false`: se pueden minar y hacer explotar como de costumbre              |
| `modernChestPlacement` | `true`      | `true`: los cofres se emparejan como desde 1.13. `false`: los cofres mantienen la colocación de 1.12.2                                      |

Otras opciones están en la categoría `content` y no en `tweaks`:

| Opción                       | Por defecto | Qué hace                                                                                                                                              |
| ---------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cactusMaxHeight`            | `3`         | Qué altura alcanza el cactus de vanilla                                                                                                               |
| `caneMaxHeight`              | `3`         | Qué altura alcanza la caña de azúcar de vanilla                                                                                                       |
| `fluidRules`                 | `true`      | `true`: lee `fluid_rules/*.json`, que asocian reacciones al agua y la lava de vanilla. `false`: esos archivos no se leen                              |
| `fluidReactionsPerChunk`     | `16`        | Puntos de reacción que un chunk puede gastar por tick. Un cambio de bloque cuesta 1, una función 4 y una explosión 16                                 |
| `fluidReactionsPerDimension` | `256`       | Puntos de reacción que una dimensión puede gastar por tick, entre todos sus chunks                                                                    |
| `fluidWatched`               | `4096`      | Máximo de contactos de fluido en vigilancia por dimensión, para reacciones que el presupuesto retiene o que se revisan en un intervalo                |
| `shovelPaths`                | `true`      | `true`: una pala convierte en camino los bloques marcados con `behavesAs` path, y agacharse revierte uno. `false`: una pala no hace caminos con ellos |
| `shovelPathBecomes`          | vacío       | En qué convierte una pala esos bloques, como nombre de bloque. Vacío usa el camino de hierba                                                          |
| `shovelPathReverts`          | vacío       | En qué vuelve a convertir un camino una pala al agacharse, como nombre de bloque. Vacío usa tierra                                                    |
| `hoeTilling`                 | `true`      | `true`: una azada labra los bloques marcados con `behavesAs` till. `false`: una azada no los labra                                                    |
| `hoeTillsInto`               | vacío       | En qué convierte una azada esos bloques, como nombre de bloque. Vacío usa tierra de cultivo                                                           |

Otras dos están en otras categorías:

| Opción                  | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                            |
| ----------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hideRecipeBookButton`  | `false`     | En la categoría `client`. `true` quita el botón del libro de recetas de las pantallas del inventario y de la mesa de crafteo, y mantiene cerrado el panel del libro de recetas, aunque se hubiera quedado abierto. `false`: el botón se queda                                                                                       |
| `loadingScreenPercent`  | `true`      | En la categoría `client`. `true` añade el porcentaje del área de aparición a la pantalla de carga del mundo, para que una primera carga lenta muestre progreso en lugar de un "Building terrain" inmóvil. `false`: no se muestra ningún porcentaje                                                                                  |
| `fixTinkersModelErrors` | `false`     | En la categoría `compat`. `true` silencia los errores "Could not load material model" y "Could not load multimodel" que Tinkers' Construct y Construct's Armory registran por cada herramienta, pieza y elemento de armadura. No cambia qué modelo se usa y requiere reiniciar. `false`: los errores se registran como de costumbre |

**Estas ceden ante Universal Tweaks**, que cambia los mismos bloques de vanilla. Consulta [Universal Tweaks](10-other-mods.md#universal-tweaks) para saber exactamente cuándo.

**Nada de esto llega a un pack.** Estas opciones solo cambian el cactus, la caña, las hojas y los caminos propios de Minecraft. Un bloque que tu pack define con `"type": "cane"` lleva su propia sección `growth` y crece hasta la altura que le hayas dado, sean cuales sean los demás mods instalados. `lenientPaths` también levanta la misma restricción para los bloques de pack que usan `behavesAs`, algo que Universal Tweaks no toca, así que esa mitad sigue activa en ambos casos.

### Spawners irrompibles

*extra: ajustes de vanilla*

`unbreakableSpawners` da al bloque de spawner de mobs los valores del lecho de roca: una dureza irrompible y una resistencia a las explosiones que nada sobrevive. Un jugador no puede minar uno por buena que sea la pala, y ni los creepers, ni el TNT, ni una entidad de pack que `explodes` se llevarán uno por delante. El modo creativo sigue eliminándolos, igual que sigue eliminando el lecho de roca, para que un autor de packs nunca quede bloqueado en su propia construcción. Requiere un reinicio, ya que los valores se fijan una sola vez cuando el juego termina de cargar.

**Es el bloque, no el spawner.** No hay un interruptor por spawner. La opción cambia `minecraft:mob_spawner` en sí, así que alcanza a todos los spawners del mundo a la vez: las cuatro estructuras de vanilla que colocan uno, los que coloque cualquier mod y los que coloquen tus propios packs.

Esto último es la respuesta para una estructura personalizada. Un spawner dentro de una de tus plantillas `.nbt`, colocado por una entrada `imprint`, es un bloque de spawner de mobs normal con su propia entidad de bloque, así que queda cubierto en cuanto la opción está en `true`. Construye la estructura con un spawner dentro de la forma habitual, define lo que genera en los datos de entidad de bloque de la plantilla, pon `unbreakableSpawners` en `true`, y el de tu mazmorra será tan irrompible como el de vanilla. No hay que poner nada en el pack para esto, y no hay forma de proteger solo los tuyos dejando que se puedan romper los del resto del mundo.

### Colocación de cofres

*extra: ajustes de vanilla*

`modernChestPlacement` coloca cofres y cofres trampa como lo hacen las versiones 1.13 y posteriores.

- Un cofre se une a un cofre simple situado directamente a su izquierda o derecha, y solo cuando ambos miran en la misma dirección. Un cofre delante o detrás de otro nunca se une a él.
- Agacharse mantiene el cofre nuevo simple, salvo que se haga clic en el lateral de un cofre simple: entonces se une a ese cofre y se orienta en su misma dirección.
- Un cofre puede estar junto a un cofre doble, donde se mantiene simple, de modo que es posible una hilera de cofres a lo largo de una pared.

Cada cofre recuerda a su pareja, por lo que lo colocado sigue emparejado o simple tras una recarga, una tolva o tubería llena solo el cofre que toca, y romper una mitad deja la otra simple. Los cofres colocados antes de poner la opción en `true`, o por la generación del mundo y las estructuras, se emparejan como siempre lo hizo 1.12. Un cliente sin RDPL sigue mostrando dos cofres simples que se tocan como un cofre doble, aunque los abre por separado.

## Extra: arreglo de conflictos de plugins de JEI

*referencia*

Algunos mods consultan el registro de recetas de JEI antes de que los mods que lo proporcionan hayan terminado de inicializarse, lo que inunda los registros con cientos de errores inofensivos pero molestos y puede romper en silencio la integración de un mod con JEI. RDPL lo detecta automáticamente y corrige el orden de las notificaciones. Funciona con Just Enough Items y con Had Enough Items. Si no hay ninguno instalado, no ocurre nada.

## Extra: menos errores al iniciar

*referencia*

- Las recetas que hacen referencia a un ítem que ningún mod registró realmente, normalmente contenido desactivado en la configuración propia de un mod, se omiten en lugar de dar un error de análisis. El recuento queda en el registro una sola vez. (`skipMissingItems`)
- Los logros que recompensan una receta que un script ha eliminado después se cargan igualmente, en lugar de fallar. Simplemente nunca desbloquean esa receta, y todo el conjunto se resume en una sola línea. (`tolerateMissingInAdvancements`)

[Contenido](../../HOWTO.md#español) · [← Anterior](10-other-mods.md)
