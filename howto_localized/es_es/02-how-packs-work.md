[Contenido](../../HOWTO.md#español) · [← Anterior](01-getting-started.md) · [Siguiente →](03-blocks-and-items-1.md)

# Cómo funcionan los packs

## Cómo funcionan las definiciones

*cómo funcionan los packs*

Las carpetas de un pack hacen dos cosas: unas describen cosas nuevas y el resto sustituyen archivos que el juego o un mod ya tienen, tal como se explica en [Qué puedes sobrescribir](#qué-puedes-sobrescribir). En el primer caso, la ruta es la identidad: un archivo en `assets/mypack/blocks/ruby_ore.json` registra un bloque llamado `mypack:ruby_ore`.

El registro se hace con la prioridad más baja que ofrece Forge, así que si un mod real registra el mismo nombre, gana el mod y tu archivo se ignora. Nada de esto puede sustituir a un mod.

Cuando dos packs definen el mismo id, gana el último pack en el orden de carga y el registro indica a cuál ha sustituido. Los nombres de equipos y de objetivos de puntuación son la excepción: se conserva el primero y el registro indica el posterior como error.

**Dónde está el límite.** Todo lo que necesite una entidad de bloque, una GUI, un inventario o lógica propia por tick necesita un mod real. Todo lo que queda por debajo de eso es terreno permitido.

### Tu espacio de nombres es tu mod

*cómo funcionan las definiciones*

El espacio de nombres que elijas es, a todos los efectos prácticos, un id de mod. Nada se carga como mod y nunca aparece en la lista de mods, pero todo lo que lee un id de mod lee el tuyo:

- Los nombres de registro son `mypack:ruby_ore`, exactamente como lo serían los de un mod, y se escriben en todos los mundos guardados que los contienen.
- Las listas blancas de minerales, biomas, generadores y recetas de los `settings` de una [plantilla de mundo](06-the-world-1.md#plantillas-de-mundo) lo reconocen, así que `"oreWhitelist": ["mypack"]` conserva tus minerales y bloques y los de nadie más.
- `/rdpl which`, `/rdplserver oregen` y los informes agrupan todos por él.
- JEI, el diccionario de minerales y las consultas de otros mods lo ven de la misma manera.

Así que elige un nombre al principio y no lo cambies nunca. Renombrar un espacio de nombres deja huérfano todo lo que ya está colocado en un mundo, igual que cuando un mod cambia su id; para eso existe `registry_remap`, para repararlo.

Esto funciona en ambos sentidos: `requires` acepta un espacio de nombres de pack igual que el id de un mod instalado, de modo que un pack puede depender de otro y omitirse cuando este no está instalado.

**Un mod ausente detiene el juego, igual que la dependencia de un mod.** Todo id de mod nombrado en un `requires` en cualquiera de tus packs se entrega a Forge como dependencia de este mod, antes de que cargue nada. Si falta alguno, aparece la pantalla estándar de Mods ausentes que indica lo necesario, en un cliente o en un servidor dedicado, y mientras tanto no se genera ni se registra nada.

Un *pack* ausente es distinto. Los espacios de nombres de pack no son mods, así que nunca llegan a esa comprobación: la definición se omite, se escribe una línea en `logs/rdpl.log` con lo que faltaba y el juego sigue. Si un bloque que esperabas no está en la pestaña creativa, esa línea del registro es el primer sitio donde mirar.

`requires` solo admite ids simples. No hay sintaxis de rangos de versión, así que puede indicar que un mod debe estar presente pero no qué versión.

Los dos ids propios del mod, `resourcedatapackloader` y `resourcedatapackloader_mixin`, están reservados. Definir contenido bajo ellos se ignora y se anota en el registro, porque equivaldría a reclamar la propiedad de cosas que registra este mod. Sobrescribir los recursos propios de este mod sigue estando bien; lo único que no se puede es registrar contenido ahí.

Todas las tablas siguientes siguen las convenciones de [Cómo leer las tablas](01-getting-started.md#cómo-leer-las-tablas).

La mayoría de las definiciones también aceptan `requires`, una lista de ids de mods o espacios de nombres de packs que deben estar presentes o el archivo se omite.

### Opciones del pack

*cómo funcionan las definiciones*

Un pack puede llevar una carpeta `config` junto a su `assets`, con archivos JSON de opciones verdadero/falso y sus valores por defecto:

    PackA.zip/config/options.json
    { "enableTestingContent": true, "enableLoserBlocks": false }

Un archivo con `"hide": true` en el nivel superior mantiene las opciones de ese pack fuera de la pantalla de opciones y del archivo generado por completo, mientras las opciones siguen condicionando el contenido con sus valores por defecto. Hay dos casos que lo piden: el contenido que aún no está listo para publicarse y los packs plantilla, donde las opciones son maquinaria que mantiene unidas las definiciones y no una elección que nadie deba hacer. Quita la clave para publicarlos. Lo mismo funciona por opción: `"hide": true` dentro del objeto de una opción oculta solo esa, de modo que un pack terminado puede llevar un interruptor para contenido sin terminar, o una puerta de plantilla, sin que ninguno de los dos se muestre:

    { "enablePackB": { "default": false, "hide": true } }

Como una opción oculta no se puede cambiar, una oculta con su valor por defecto en true queda efectivamente forzada a activa, para contenido que debe seguir conectado a través de la maquinaria de opciones pero que no es una elección.

Una opción también puede ser un objeto que lleve una descripción, mostrada bajo su nombre en la pantalla de opciones:

    { "enableTestingContent": { "default": true, "description": "Registers the test blocks and items" } }

Todas las claves que acepta un archivo de opciones:

```json
{
  "hide": false,
  "enableTestingContent": true,
  "enableLoserBlocks": {
    "default": false,
    "hide": true,
    "description": "Registers the loser blocks"
  },
  "stages": {
    "provider": "tags"
  }
}
```

| Clave                         | Obligatorio | Valor                 | Por defecto                  | Qué hace                                                                                                                                                                                                                                                                                   |
| ----------------------------- | ----------- | --------------------- | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| un nombre de opción           | sí          | booleano, o un objeto |                              | `true`: la opción empieza en `true` y su contenido está dentro desde el principio. `false`: empieza en `false` y su contenido queda fuera hasta que el usuario la cambie. Un objeto lleva las tres claves siguientes                                                                       |
| `hide` en el nivel superior   | no          | booleano              | `false`                      | `true`: mantiene las opciones de este pack fuera de la pantalla de opciones y del archivo generado por completo, mientras siguen condicionando el contenido con sus valores por defecto. `false`: las opciones se muestran en la pantalla de opciones y se escriben en el archivo generado |
| `default`                     | sí          | booleano              |                              | El valor de la opción hasta que el usuario lo cambie. Un objeto sin un `default` booleano se ignora, con una advertencia                                                                                                                                                                   |
| `hide` dentro de una opción   | no          | booleano              | `false`                      | `true`: oculta solo esa opción, de modo que no se puede cambiar y se queda en su valor por defecto. `false`: la muestra en la pantalla de opciones, donde se puede cambiar                                                                                                                 |
| `description`                 | no          | cadena                | ninguno                      | Se muestra bajo el nombre de la opción en la pantalla de opciones                                                                                                                                                                                                                          |
| `stages` en el nivel superior | no          | objeto                | `{"provider": "gamestages"}` | No es una opción: decide dónde se guardan las fases. `provider` es `gamestages` o `tags`; véase el párrafo de abajo                                                                                                                                                                        |

El objeto `stages` del nivel superior no se lee como una opción. Decide qué representan las fases que usan `hasStage`, `addStage`, `removeStage` y las condiciones de fase. `gamestages`, el valor por defecto, las convierte en fases de GameStages cuando GameStages está instalado, así que los propios comandos de GameStages y las comprobaciones de fase de otros mods también las ven. `tags`, o un juego sin GameStages, las convierte en etiquetas del jugador. El primer pack que fija `provider` decide: un pack posterior que nombre otro se registra y se ignora, igual que un valor desconocido. El pack raíz no se lee para esto.

Al iniciar, los archivos de opciones del pack se convierten en un único archivo de configuración real que pertenece al usuario, con el nombre del pack, `rdploader/config/PackA.json`, creado con los valores por defecto del pack y fusionado en las actualizaciones del pack para que las opciones nuevas lleguen sin tocar lo que el usuario ya haya fijado. Los cambios se aplican en el siguiente inicio del juego, salvo en una opción que solo lee una [puerta de idioma](04-crafting-loot-and-trade.md#puertas-de-idioma): esa se aplica en cuanto pulsas Hecho. Las opciones pertenecen solo a packs con nombre, es decir, zips, ya que el archivo generado lleva el nombre del pack; los archivos sueltos bajo `rdploader/assets` no tienen nombre de pack y no llevan opciones, así que comprime el contenido suelto en un pack con nombre si necesita un interruptor.

Si uno de estos archivos no es JSON válido, se reescribe con los valores por defecto del pack y tu archivo anterior se conserva junto a él como `<pack>.json.bak`, y el registro lo indica. El archivo de configuración propio del mod también se respalda antes de quitarle las claves que el mod ya no tiene: la primera copia termina en `.bak`, y las siguientes llevan fecha y hora en el nombre para que la primera no se sobrescriba.

La lista `requires` de cualquier definición puede entonces nombrar una opción con una entrada `config:`: `"requires": ["config:enableTestingContent"]` registra ese contenido solo mientras la opción sea true, exactamente como si lo omitiera un mod ausente. Un nombre simple comprueba el archivo de todos los packs y todos los packs que lo definan deben coincidir; `"config:PackA:enableTestingContent"` nombra uno solo. Una opción que ningún pack define cuenta como false y se advierte de ello una vez.

Una entrada `file:` condiciona según que exista un archivo o carpeta bajo la carpeta del juego, para acoplar contenido a algo ajeno a los packs propios de RDPL, como el pack de recursos de otro mod: `"requires": ["file:config/StarMaker/resources/0_jackspace2_celestialpack.zip"]` registra el contenido solo mientras ese archivo exacto esté instalado. La ruta es relativa a la carpeta del juego, siempre con barras normales, y no puede contener `..`.

Una entrada `class:` condiciona según que exista una clase de Java, por su nombre completo: `"requires": ["ic2", "class:ic2.core.recipe.MachineRecipeHelper"]` registra el contenido solo mientras esa clase se pueda encontrar. Así se distinguen dos mods que comparten un mismo id de mod, como IC2 e IC2 Classic, por una clase que solo tiene uno de ellos. La clase se busca sin ejecutarla, y la respuesta se guarda durante la sesión.

### Herencia de definiciones

*cómo funcionan las definiciones*

Una definición de bloque o ítem puede partir de otra del mismo tipo con `"inherits"`, nombrando el nombre de registro de cualquier variante, y luego sobrescribir lo que difiera:

    { "inherits": "mypack:ruby_ore",
      "variants": { "sapphire_ore": { "meta": 0, "hardness": 4.0 } } }

El hijo copia todas las estadísticas del archivo del padre y de la variante nombrada, el orden de los archivos nunca importa, las cadenas de herencia se resuelven empezando por el padre, y un ciclo o un padre ausente se anota en el registro y deja al hijo tal como está escrito. Los campos que escribe el hijo sustituyen al valor heredado; las propiedades anidadas de las variantes se sobrescriben una a una, pero las listas como `requires` se sustituyen enteras, así que escribe la lista completa que quieras. Los bloques solo heredan de bloques y los ítems solo de ítems.

Los archivos de dimensión y de bioma heredan igual, solo que por archivo y no por variante. `"inherits"` nombra otro archivo del mismo tipo, como `namespace:ruta` o como una ruta sola en el mismo espacio de nombres, y el hijo parte de una copia de él:

    { "inherits": "mypack:ruby_overworld",
      "id": 13,
      "sky": { "fogColor": "112233" } }

Las claves que escribe el hijo sustituyen el valor heredado, salvo que un objeto de nivel superior como `terrain`, `biomes`, `sky` o `placement` se fusiona un nivel más abajo: ganan las claves del hijo y las demás del padre se quedan. Todo lo que hay dentro de esas claves, y cada lista, se sustituye entero. `id` y `suffix` nunca se heredan, así que un hijo de dimensión sigue necesitando su propio `id`. `requires` se hereda como cualquier lista, de modo que para vaciarlo hay que escribir `"requires": []`. Las cadenas se resuelven empezando por el padre, el orden de los archivos nunca importa, y un círculo o un padre que falta se registra en `rdpl.log` y deja al hijo como está escrito. Si dos packs tienen el mismo nombre de archivo, el pack que lo gana aporta el padre. Un bioma que parte de uno de vanilla usa `baseBiome`; `inherits` solo nombra archivos de bioma de RDPL.

### Plantillas de bloques e ítems

*cómo funcionan las definiciones*

Un padre puede ser una plantilla pura que nunca entra en el juego, ya que la herencia lee los propios archivos de definición, no lo que se registró. Condiciona la plantilla a una opción oculta que esté forzada a `false` y no registrará nada, mientras sus estadísticas siguen siendo heredables:

`config/options.json`

```json
{
  "templates": { "default": false, "hide": true, "description": "Never on, parents only" }
}
```

`assets/jacksmod/blocks/ore_template.json`

```json
{
  "type": "ore",
  "material": "rock",
  "soundType": "stone",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "creativeTab": "jacksmod:tab",
  "expDrop": { "min": 2, "max": 5 },
  "requires": ["config:templates"],
  "variants": {
    "ore_template": { "meta": 0, "hardness": 3.0, "resistance": 5.0 }
  }
}
```

`assets/jacksmod/blocks/jacks_ore.json`

```json
{
  "inherits": "jacksmod:ore_template",
  "requires": [],
  "variants": {
    "jacks_ore": { "meta": 0, "hardness": 4.0 }
  }
}
```

La plantilla nunca se registra, mientras que `jacks_ore` se registra con el material, el sonido, la herramienta, la pestaña, los drops de experiencia y la resistencia de la plantilla, sobrescribiendo solo la dureza. El hijo debe escribir su propio `requires`, aquí vaciado a una lista vacía, porque de lo contrario heredaría el del padre y desaparecería con él. Un padre de dimensión o de bioma puede ser una plantilla de la misma forma, cerrada por la misma opción forzada a `false`; una dimensión plantilla sigue necesitando un `id`, así que dale uno que no use ninguna dimensión.

## Qué puedes sobrescribir

*cómo funcionan los packs*

- **Cualquier cosa de la carpeta de recursos de un mod**, texturas, modelos, blockstates, archivos de idioma, sonidos, fuentes, textos de presentación, libros guía, manuales
- **Logros y tablas de botín**, del lado del servidor, de modo que también funcionan en servidores dedicados
- **Recetas**, sustituye la receta de un mod o añade la tuya
- **Plantillas de estructuras**, los archivos `.nbt` que usan los mods para los edificios generados, bajo `<namespace>/structures/`
- **Funciones**, los archivos `.mcfunction` bajo `<namespace>/functions/`
- **Renombrados de registro**, mantén funcionando los mundos antiguos cuando un mod renombra un bloque o ítem
- **Eliminación de recetas**, borra una receta de fabricación por nombre, espacio de nombres o resultado
- **Intercambio de recetas**, sustituye un ítem por otro en cada receta de fabricación y de horno que lo use, véase [Intercambio de recetas](04-crafting-loot-and-trade.md#intercambio-de-recetas)
- **Bloques e ítems desactivados**, saca del juego cualquier bloque o ítem, consulta [Bloques e ítems desactivados](04-crafting-loot-and-trade.md#bloques-e-ítems-desactivados)
- **Inyecciones de botín**, añade un grupo a una tabla de botín en lugar de sustituir la tabla entera; un archivo puede llevar `requires`, una lista de ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, y se omite si no lo están
- **Eliminaciones de botín**, quita una entrada o un ítem de una tabla de botín, o vacíala, sin sustituir la tabla
- **Botín de jugadores**, tira una tabla de botín cuando muere un jugador, además de lo que llevaba o en lugar de ello
- **Objetos ligados al alma**, conservan los objetos marcados al morir y al reaparecer
- **Drops de bloques**, añade o sustituye lo que suelta cualquier bloque cuando un jugador lo rompe
- **Alimentos de cría**, añade alimentos con los que se reproduce un animal y, en algunos animales, a los que sigue, véase [Alimentos de cría](04-crafting-loot-and-trade.md#alimentos-de-cría)
- **Propiedades de bloques, ítems y pociones existentes**, dureza, luz, tamaños de pila, comida en cualquier cosa, los efectos de una poción, consulta [Sobrescritura de propiedades](03-blocks-and-items-2.md#sobrescritura-de-propiedades)
- **Mobs existentes**, atributos, tareas, sonidos, banderas y apariciones de un mob que el juego o un mod ya tiene, véase [Cambiar un mob existente](05-creatures-and-hazards-1.md#cambiar-un-mob-existente)
- **Nombres del diccionario de minerales, recetas de horno, tiempos de combustión, pestañas creativas y eventos de sonido**

Cada una de estas carpetas tiene además un interruptor en la configuración, de modo que un modpack puede poner una en `false` sin tocar los packs:

| Opción             | Categoría  | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ------------------ | ---------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `load`             | `content`  | `true`      | `true`: registra los bloques y ítems de `blocks/*.json` y `items/*.json`. `false`: no se registran, y los mundos que los contienen quedan con bloques que faltan; requiere reiniciar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `oreDictionary`    | `content`  | `true`      | `true`: aplica `oredict/*.json`. `false`: esos archivos no se aplican                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `removals`         | `recipes`  | `true`      | `true`: aplica `recipe_removals/*.json`. `false`: esos archivos no se aplican                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `swaps`            | `recipes`  | `true`      | `true`: aplica `recipe_swaps/*.json` y `craft_rules/*.json`. `false`: esos archivos no se aplican                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `disableOverrides` | `recipes`  | `false`     | `true`: este mod no sustituye ni añade recetas. Solo hace falta si otro coremod entra en conflicto con la carga de recetas. `false`: sí las sustituye o añade                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `lootInjections`   | `data`     | `true`      | `true`: aplica `loot_injections/*.json`. `false`: esos archivos no se aplican                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `lootRemovals`     | `data`     | `true`      | `true`: aplica `loot_removals/*.json`. `false`: esos archivos no se aplican                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `enchanting`       | `data`     | `true`      | `true`: aplica `enchanting/*.json`. `false`: esos archivos no se aplican                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `breeding`         | `data`     | `true`      | `true`: aplica `breeding/*.json`. `false`: esos archivos no se aplican                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `affixes`          | `data`     | `true`      | `true`: aplica `affixes/*.json` y `gems/*.json`. `false`: esos archivos no se aplican                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `blockDrops`       | `data`     | `true`      | `true`: aplica `block_drops/*.json`. `false`: esos archivos no se aplican                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `mobDrops`         | `data`     | `true`      | `true`: aplica `mob_drops/*.json`. `false`: esos archivos no se aplican                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `registryRemaps`   | `data`     | `true`      | `true`: aplica los archivos de `registry_remap`, para que los mundos guardados antes de un renombrado conserven sus bloques e ítems. `false`: esos archivos no se aplican                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `foldersOff`       | `content`  | vacío       | Nombres de carpeta, uno por línea, cuyos archivos no se leen: `blastplaster`, `burn_conversions`, `carries`, `caveregions`, `citymaps`, `columns`, `command_guards`, `commands`, `dice`, `diets`, `dispenser_behaviors`, `dungeons`, `dungeonthemes`, `explosion_conversions`, `exposures`, `flower_spreads`, `for_each`, `gamerules`, `games`, `grass_seeds`, `harvests`, `hearts`, `hurt_rules`, `infusion_types`, `item_in_fluid`, `leaf_decay`, `machine_recipes`, `orders`, `packlist`, `paired_doors`, `pathintersects`, `piston_conversions`, `portalframes`, `raids`, `ranks`, `recipe_bridges`, `recipe_locks`, `schedules`, `scoring`, `scripts`, `sleeping`, `spawn_locks`, `spawn_swaps`, `starting_items`, `structuremaps`, `tabs`, `teams`, `tinker_materials`, `tree_growth`, `veins` y `zones`. Son las carpetas sin interruptor propio. Un nombre que no está en esa lista se indica en el registro y no hace nada. Vacío lee todas las carpetas; cada carpeta de la lista que un pack llena se indica en el registro |
| `load`             | `worldgen` | `true`      | `true`: genera las vetas de mineral de `worldgen/*.json` en chunks nuevos; los chunks existentes no cambian. `false`: no se genera ninguna veta                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |

RDPL sirve para sustituir una o dos recetas, y las recetas de tu propio contenido deben añadirse en el pack junto a él. Para un control total de las recetas en un modpack, CraftTweaker y GroovyScript son mejores opciones, y un archivo de aquí sigue sustituyendo al original por completo, así que para cambiar un ingrediente o quitar una entrada de botín, usa esos.

## Packs del lado del servidor

*cómo funcionan los packs*

Un pack puede vivir solo en el servidor, con jugadores en clientes vanilla puros, con una única condición: **nada de lo que contiene puede registrar nada**. Ambos ids de mod aceptan cualquier remoto; el pack decide. Un cliente vanilla juega con los registros con los que vino, así que un pack que les añade algo debe estar en ambos lados.

| Basta con el servidor                                                                                                                                                                                  | Necesita el pack también en el cliente                                                                                                                   |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldgen`, `worldtemplates`, `gamerules`, `structures`, `caveregions`                                                                                                                                 | `blocks`, `items`, `fluids`, `materials`                                                                                                                 |
| `for_each` (sus generadores solo de assets necesitan también el cliente), `villages`, `pathintersects`, `structuremaps`, `citymaps`                                                                    | `potions`, `potion_types`, `enchantments`, `sounds`, `tabs`, `tooltips` (líneas de descripción de objetos y encantamientos, nombres de afijos y ranuras) |
| `recipes`, `recipe_removals`, `recipe_swaps`, `craft_rules`, `furnace`, `fuels`, `breeding`, `brewing`, `oredict`, `disabled`, `spawn_swaps`, `soulbound`                                              | `biomes`, `dimensions` que añaden una dimensión nueva, `portalframes`                                                                                    |
| `loot_tables`, `loot_injections`, `loot_removals`, `block_drops`, `mob_drops`, `anvils`, `affixes`, `gems`, `enchanting`, `player_loot`, `advancements`, `functions`, `veins`, `weights`, `item_locks` | `villagers`                                                                                                                                              |
| `gates`, `cards`, `registry_remap`, `exposures`, `hardness`, `trades` (para las profesiones que el cliente conoce: las de vanilla o las de un mod de ambos lados)                                      | `entities`, `celestial`, `overrides`, `worldintro`, `texts` (la introducción nunca se muestra a un cliente vanilla)                                      |
| `teams`, `scoring`, `ranks`, `starting_items`, `grass_seeds`, `dispenser_behaviors`, `piston_conversions`, `item_in_fluid`, `burn_conversions`, `explosion_conversions`                                | `models`, `blockstates`, `textures`, `lang` (carpetas del cliente: sin cliente, déjalas fuera)                                                           |
| toda la capa de control, los ajustes y la pregeneración                                                                                                                                                |                                                                                                                                                          |

La columna de la derecha es un tope absoluto: un cliente vanilla enviado a una dimensión desconocida se desconecta, y los bloques desconocidos no se le pueden describir. La columna de la izquierda funciona porque todo lo que contiene se ejecuta por completo en el servidor o llega al cliente mediante paquetes que vanilla ya entiende (casilla de resultado de fabricación rellenada por el servidor, paquetes de logros normales, rechazos de puerta mediante mensajes de estado y una retención de pregeneración hecha con paquetes vanilla de modo de juego, título y teletransporte).

Se quedan en el servidor y solo los dibuja el cliente propio del mod: el `background` de una barra de jefe, `heartColors` en un archivo de corazones, `tooExpensive` en un archivo de yunque, `enchantCosts` y `lapisCosts` en un archivo de encantamiento, los nombres de afijos y ranuras de gemas, y el tooltip de ligado al alma. Lo mismo ocurre con `hideOnly` en un archivo `disabled`, el `tooltip` de un bloqueo de receta, el `hideInViewer`, el `hide` y el `tooltip` de una regla de fabricación, el `rarity` de una sobrescritura y las claves de cielo de un archivo de dimensión. Con `vanillaClients` en `true`, cada uno de esos valores que fija un pack se nombra en el registro, y el resto de su archivo sigue aplicándose. El tooltip de ligado al alma no se nombra en el registro, ya que todo archivo soulbound tiene uno.

Los archivos de dimensión también se leen. Uno cuyo `id` es una [dimensión existente](06-the-world-1.md#dimensiones-existentes) aplica sus claves del lado del servidor, como `keepLoaded`, `physics`, `weather`, `darkDamage`, `skyEvents`, `gameRules`, `environments` y `seasons`. Un archivo que añadiría un id de dimensión nuevo no se registra, y un cuerpo de Galacticraft se omite, cada caso con un aviso en el registro.

`worldtemplates` es del lado del servidor con una excepción: **`rubicWorld` no se puede usar con `vanillaClients`**. Un mundo Rubic está hecho de cubos, y a un cliente sin el mod no se le pueden enviar, así que se le rechazaría al iniciar sesión o no vería nada. Con ambos en `true`, los mundos nuevos se crean planos en lugar de Rubic y el registro explica por qué, en vez de dejar un servidor que rechaza a todos los jugadores. Poner `vanillaClients` en `true` para un mundo que *ya* se creó como mundo Rubic es el único caso que detiene el juego por completo: cargar ese guardado como mundo normal lo arruinaría, así que se deja intacto para que lo decidas tú.

Preparación:

1. Activa `vanillaClients` en la configuración (categoría `content`, requiere reiniciar). Aplica la columna de la derecha: esas carpetas se omiten al cargar y cada archivo omitido se nombra en el registro, de modo que un archivo de bloque que se haya colado se convierte en una línea del registro en lugar de una conexión rechazada.
2. Mantén igualmente las definiciones fuera de las carpetas de la derecha; los archivos omitidos son lastre. Cuando el pack haga referencia a ítems (el `hold` de una puerta, `killedDrops`, resultados de recetas, comercios), nombra solo ítems que aporten vanilla o los demás mods presentes en ambos lados del servidor.
3. Deja fuera las variantes de entidades. Cada una se registra como una entidad propia, que un cliente vanilla no tiene forma de hacer aparecer, así que `vanillaClients` las omite igual que a los bloques y las nombra en el registro; el `standIn` de un bando o una aparición que nombre una no tiene entonces nada que crear.
4. Instala en el servidor como de costumbre. No se pone nada en las máquinas de los jugadores; `/rdpl` no existirá para ellos, así que usan las formas `/rdplserver`: `/rdplserver team join`, `/rdplserver round start`, `round reset`, `round vote yes`. `opens.leaderSays` y `reset.voteSays` nombran `/rdpl` por defecto, así que redáctalos con `/rdplserver` en un pack servido a clientes vanilla.
5. Prueba con una conexión limpia de un cliente vanilla de la misma versión. Los fallos son ruidosos: la conexión se rechaza en la puerta, no se rompe sin avisar más adelante.
6. Carencias aceptadas:
   - Las recetas añadidas por el servidor se fabrican pero no aparecen en el libro de recetas.
   - La introducción al mundo no se muestra. Tampoco se espera a un cliente vanilla: se le da la bienvenida de inmediato, se le libera de una retención de pregeneración junto con todos los demás y nunca retrasa `/rdpl round start`.
   - Todo lo que este mod muestra como tarjeta, como los resultados, el aviso del líder o las líneas de `saysCard`, llega como líneas de chat, y las notas a media pantalla, como las del vestíbulo, llegan como títulos.
   - El diálogo de un aldeano llega como líneas de chat, con cada respuesta como una línea numerada para pulsar, que ejecuta `/rdplserver talk <number>`.
   - Un grupo de dureza fija cuánto tarda el servidor en romper un bloque, pero la animación de grietas del cliente va al ritmo habitual del bloque. Una sobrescritura de un número que el cliente también lee, como el tamaño de pila, la durabilidad, la dureza o la luz, sigue mostrando allí el valor antiguo.
   - El minado `adventure` de un grupo de dureza no funciona: un cliente vanilla en modo aventura nunca empieza a picar a menos que el ítem en mano nombre el bloque en su propia etiqueta `CanDestroy`.
   - Un bloque o ítem desactivado sigue apareciendo en las pestañas creativas de un cliente vanilla, que las construye él mismo; todo lo demás sobre desactivar funciona desde el servidor.

## Renombrados de registro

*cómo funcionan los packs*

`<namespace>/registry_remap/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

Cuando un mod renombra uno de sus bloques o ítems, los mundos guardados antes del cambio los pierden. Suelta aquí un archivo para asignar el nombre antiguo al nuevo:

```json
{
  "registry": "minecraft:items",
  "mapping": { "oldmod:old_name": "newmod:new_name" }
}
```

| Clave      | Obligatorio | Valor              | Por defecto | Qué hace                                                                                             |
| ---------- | ----------- | ------------------ | ----------- | ---------------------------------------------------------------------------------------------------- |
| `registry` | sí          | nombre de registro |             | El registro al que pertenecen las entradas, normalmente `minecraft:items` o `minecraft:blocks`       |
| `mapping`  | sí          | objeto             |             | Nombres antiguos a nuevos, un par `"oldmod:old_name": "newmod:new_name"` por cada entrada renombrada |

Los renombrados se encadenan, así que asignar A a B y más tarde B a C lleva A directamente a C. Un nombre de ítem que escribe un pack y que ya no está registrado también sigue los renombrados de `minecraft:items`.

## API de mods

*cómo funcionan los packs*

Un mod puede incluir contenido de RDPL dentro de su propio jar, de modo que no necesita un pack aparte. Pon una carpeta llamada `rdploader` en la raíz del jar y organízala exactamente como un pack:

```
thatmod.jar
  mcmod.info
  rdploader/assets/thatmod/blocks/ruby_ore.json
```

Lo que aporta un mod es un valor por defecto, no una sobrescritura. Se carga por debajo de todos los packs de la carpeta de packs, así que cualquier cosa que escriba el autor de un pack gana sobre ello, y un mod solo puede aportar archivos bajo un espacio de nombres que declare en su propio `mcmod.info`, que es una lista simple de mods o un objeto con una lista `modList`, cuyas entradas llevan cada una un `modid`. Los archivos bajo cualquier otro espacio de nombres se ignoran con una advertencia, y lo mismo una carpeta `rdploader` anidada dentro de un espacio de nombres, de modo que un mod no puede redefinir a escondidas el contenido de otro mod ni el de un autor de packs.

Todo mod que incluye uno obtiene una entrada en `rdploader/config/mods.json` la primera vez que se detecta:

```json
{
  "thatmod": {
    "enabled": true,
    "priority": -1
  }
}
```

| Campo      | Valores          | Por defecto | Qué hace                                                                                                                                                                                        |
| ---------- | ---------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enabled`  | `true` o `false` | `true`      | `true`: el contenido de ese mod está activo. `false`: queda en `false`, igual que `.disabled` deja fuera un pack                                                                                |
| `priority` | `-1` o un número | `-1`        | `-1` mantiene el mod por debajo de todos los packs; cualquier otro número lo coloca en el orden de [prioridad](01-getting-started.md#organizar-los-packs) ordinario junto a los packs numerados |

Un pack de mod nunca entra en el nivel de sobrescritura de packs de recursos, diga lo que diga `overrideResourcePacks`, ya que solo el autor de un pack puede pedirlo con la letra `O`. El registro marca los packs de mods y lista los packs empezando por el más bajo, de modo que nada se carga sin que se vea.

## Packs escritos para 1.20.1, 1.21.1 y 26.x

*cómo funcionan los packs*

Un pack hecho para la línea 1.20.1, 1.21.1 o 26.x de este mod también se carga aquí. El loader reconoce uno por un formato de `pack.mcmeta` superior a 3, por una carpeta `data/` junto a `assets/`, o por archivos de idioma `.json` y `textures/block/` sin equivalente en 1.12.2, y lo trae de vuelta de la misma manera sea cual sea la línea para la que se escribió. Un zip se convierte una sola vez, dentro de sí mismo: cada archivo que 1.12.2 lee de forma distinta se escribe en la carpeta `versions/1.12.2/` del zip, y los archivos modernos de la raíz se quedan como estaban, de modo que el mismo zip sigue cargándose en 1.20.1, 1.21.1 y 26.x, tal como describe [un zip para todas las versiones](01-getting-started.md#organizar-los-packs). La conversión marca la carpeta que escribe con un archivo `port.stamp` que contiene la versión de RDPL. Un zip que ya tiene una carpeta `versions/1.12.2/` se lee a través de ella; cuando su `port.stamp` nombra otra versión de RDPL, la conversión escribe la carpeta de nuevo, sustituyendo todos los archivos que contiene y nombrando cada uno en el registro, y una carpeta sin `port.stamp`, como la que haya escrito el autor del pack, no se vuelve a convertir nunca. De los archivos de la raíz, solo se siguen leyendo los que la conversión deja pasar sin cambios, como los sonidos y las texturas fuera de `textures/block/` y `textures/item/`. El zip se escribe primero en un archivo temporal y solo sustituye al original cuando está completo. Los archivos sueltos bajo `rdploader/assets` y `rdploader/data` no se reescriben; se leen a través de la misma conversión cada vez que se explora la carpeta. Los archivos de idioma, de modelo, de blockstate y de mapa de píxeles que un generador construye para un pack así se convierten como los propios archivos del pack; su otro JSON generado se escribe como archivos de 1.12.2.

Un archivo de bloque moderno vuelve con un `meta` por cada variante, en el orden en que están escritas las variantes, y sus etiquetas como nombres del diccionario de minerales. Los bloques de parte de una planta alta se portan igual que la base: cada uno recibe su blockstate y sus modelos del mismo modo.

```json
{
  "type": "ore",
  "creativeTab": "rdpltest",
  "variants": {
    "cluster": { "meta": 0, "hardness": 3.0 },
    "worm": { "meta": 1, "hardness": 3.0, "oreDict": ["oreTestium"] }
  }
}
```

| Archivo moderno                                                              | Archivo de 1.12.2                                                                                |
| ---------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------ |
| `data/<ns>/<folder>/` para cada carpeta de definiciones                      | `assets/<ns>/<folder>/`                                                                          |
| `recipe/`, `loot_table/`, `advancement/`, `function/`, `structure/` (1.21.1) | `recipes/`, `loot_tables/`, `advancements/`, `functions/`, `structures/`                         |
| `data/*/tags/items/` (1.21.1: `tags/item/`)                                  | `assets/<ns>/oredict/converted_tags.json`                                                        |
| `data/minecraft/tags/functions/tick.json`                                    | `assets/<ns>/gamerules/converted_tick.json`, el `gameLoopFunction` del Overworld                 |
| recetas `minecraft:smelting`                                                 | `assets/<ns>/furnace/converted_smelting.json`                                                    |
| `assets/<ns>/lang/<lang>.json`                                               | `assets/<ns>/lang/<lang>.lang`                                                                   |
| `assets/<ns>/langgates/<name>/<lang>.json`                                   | `assets/<ns>/langgates/<name>/<lang>.lang`, y `gate.json` queda igual                            |
| `textures/block/`, `textures/item/`                                          | `textures/blocks/`, `textures/items/`                                                            |
| `models/item/<variant>.json`                                                 | `models/item/<file>/<variant>.json`                                                              |
| sin blockstate (se genera en la línea moderna)                               | un blockstate de Forge generado por cada archivo de bloque, con los modelos que necesita su tipo |

- Todo id vanilla moderno se trae de vuelta mediante una tabla de aplanado incluida en el jar, construida a partir de los propios data fixers del juego, de modo que sale como el bloque o ítem de 1.12.2 con sus metadatos: `minecraft:red_wool` se convierte en `minecraft:wool:14`, `minecraft:oak_log` con `axis=x` se convierte en `minecraft:log:4`. Donde una clave contiene un bloque y un meta por separado, como `block` en worldgen y `modelBlock`, el meta va a `meta` o `modelMeta`; un `soil` conserva el bloque entero. Los ids propios del pack se resuelven a través de sus propios archivos: `mypack:worm` se convierte en `mypack:test_ore:1`. Los nombres de entidades, biomas, tablas de botín, sonidos, partículas y atributos se traen de vuelta de la misma manera, y una dimensión con nombre se convierte en un número: las del propio pack toman su `id` o, si no lo tienen, un número estable a partir de 1000 que nombra el registro.
- Un nombre solo se trae de vuelta bajo una clave que el convertidor sabe que contiene un bloque, un ítem o una entidad: entre ellas `item`, `output`, `repairWith`, `pullItem`, `digItem`, `keep`, `foods`, `worn`, `inputs` y `match` para ítems, `block`, `fillBlock`, `spreadsOnto` e `ignitedByFluid` para bloques, y `entity`, `catchers` y `victim` para entidades. Un nombre vanilla bajo cualquier otra clave se queda tal como está escrito, y el log nombra la clave siempre que 1.12.2 llame a ese nombre de otra forma.
- Las etiquetas se convierten en nombres del diccionario de minerales mediante el inverso de la asignación por convención: `forge:gems/testium` y `c:gems/testium` se convierten en `gemTestium`, `minecraft:logs` se convierte en `logWood`. El `tag` de un ingrediente de receta se convierte en un ingrediente `forge:ore_dict` y la receta en `forge:ore_shaped` o `forge:ore_shapeless`; el `tag` de un combustible se convierte en `oreDict`. Todo ítem de receta recibe un `data`, ya que 1.12.2 rechaza un ítem con subtipos que no lo tenga.
- El `block.mypack.worm` de un archivo de idioma se convierte en `tile.mypack:test_ore.worm.name`, `item.` igual bajo `item.`, `itemGroup.mypack.tab` se convierte en `itemGroup.tab` y `fluid.mypack.x` se convierte en ambas claves de fluido de 1.12.2.
- Las tablas de botín pierden lo que 1.12.2 no puede leer: la variante de un ítem se convierte en `set_data`, los proveedores de números se convierten en `min` y `max`, los pools reciben un `name`, las entradas `alternatives` y `group` se aplanan, y una función, condición o tipo de entrada que 1.12.2 no tiene se deja fuera con una línea en el registro. El `items` de un logro se convierte en `item` y `data`, y un `tag` se convierte en `forge:ore_dict`.
- Las funciones se reescriben línea por línea a la sintaxis de 1.12.2: `execute as ... at @s run` se convierte en `execute <entity> ~ ~ ~`, `execute if block` se convierte en `detect`, `tag` y `team` se convierten en `scoreboard players tag` y `scoreboard teams`, `data merge` se convierte en `blockdata` y `entitydata`, y los selectores cambian `distance`, `scores`, `limit` y `gamemode` por `r`, `score_X_min`, `c` y `m`. El `SpawnData` de un spawner pierde su envoltorio `entity`. Una línea que la conversión no puede traer, como `bossbar` o una línea de macro, se convierte en comentario y el registro nombra el archivo, la línea y el motivo, de modo que la función sigue cargándose.
- Un `.nbt` de estructura por encima de la versión de datos 1343 recupera su paleta, sus spawners, sus pilas de ítems y los ids de sus entidades; un bloque sin equivalente en 1.12.2 se deja como está escrito y coloca aire.
- El suelo de un mundo plano moderno está en el fondo del mundo, y 1.12.2 construye un mundo plano desde y 0, así que la conversión sube las alturas 64 (o el `worldMinHeight` de la plantilla cuando lo nombra): el `worldSpawn` y el `resetSendsTo` de una plantilla plana, las alturas de aparición de un equipo, el `groundLevel` de una dimensión plana y todas las y absolutas de las funciones cuando el Overworld del pack es plano.
- Se deja fuera, cada cosa con una línea en el registro: el worldgen basado en datos de vanilla, los tipos de dimensión, los tipos de daño, los encantamientos y otros registros que 1.12.2 no tiene; las etiquetas de bloques, entidades y fluidos; las etiquetas de funciones que no sean `tick`; el cortapiedras, la herrería y otros tipos de receta que 1.12.2 no tiene; los componentes de ítems; las claves de estructura que solo generan los mundos modernos; un nombre de `behavesAs` distinto de `till`, `path`, `bush` y `animals`; `jobSite`, y una profesión sin `careers` recibe una con el nombre de su archivo.

El registro lleva una línea de resumen por cada pack convertido y una línea por cada archivo que movió, convirtió, dejó fuera o no pudo traer, y todas las claves que 1.12.2 no lee las sigue nombrando el parser que se las encuentra. La conversión hace lo que puede, pero no entrega un pack terminado: lee esas líneas y termina a mano lo que nombran, empezando por cualquier blockstate generado cuyas texturas no haya podido encontrar. Haz esos arreglos en la raíz del pack o en un zip aparte, nunca en la carpeta `versions/1.12.2/` que escribió la conversión: otra versión de RDPL escribe esa carpeta de nuevo.

---

[Contenido](../../HOWTO.md#español) · [← Anterior](01-getting-started.md) · [Siguiente →](03-blocks-and-items-1.md)
