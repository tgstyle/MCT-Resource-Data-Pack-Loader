[Contenido](../../HOWTO.md#español) · [← Anterior](01-getting-started.md) · [Siguiente →](03-blocks-and-items-1.md)

# Cómo funcionan los packs

## Cómo funcionan las definiciones

*cómo funcionan los packs*

Junto a las carpetas que sobrescriben archivos, hay carpetas que describen cosas nuevas. Un archivo de definición agrupa una o más cosas de un tipo bajo `variants`, y cada clave dentro de `variants` es un nombre de registro: `data/mypack/blocks/ore.json` con una variante llamada `ruby_ore` registra `mypack:ruby_ore`. El nombre del propio archivo es una agrupación y nada más; un archivo puede contener un bloque o una docena que comparten sus ajustes.

El registro se hace con la prioridad más baja que ofrece el loader, así que si un mod real registra el mismo nombre, gana el mod y tu archivo se ignora. Nada de esto puede sustituir a un mod.

Cuando dos packs definen el mismo id, gana el último pack en el orden de carga y el registro indica a cuál ha sustituido. Los nombres de equipos y de objetivos de puntuación son la excepción: se conserva el primero y el registro indica el posterior como error.

**Dónde está el límite.** Todo lo que necesite una entidad de bloque propia, una pantalla, un inventario o una lógica propia por tick requiere un mod de verdad, con una excepción: el tipo [contenedor](03-blocks-and-items-1.md#contenedores), que lleva un inventario y una pantalla propios. Todo lo que no llegue a eso es terreno libre.

### Tu espacio de nombres es tu mod

*cómo funcionan las definiciones*

El espacio de nombres que elijas es, a todos los efectos prácticos, un id de mod. Nada se carga como mod y nunca aparece en la lista de mods, pero todo lo que lee un id de mod lee el tuyo:

- Los nombres de registro son `mypack:ruby_ore`, exactamente como lo serían los de un mod, y se escriben en cada mundo guardado que los contenga.
- Las listas blancas de minerales, biomas y recetas de [una plantilla de mundo](06-the-world-1.md#plantillas-de-mundo) en su `settings` lo reconocen, de modo que `"oreWhitelist": ["mypack"]` conserva tus minerales y bloquea los de todos los demás.
- `/rdpl which`, `/rdplserver oregen` y los informes agrupan todos por él.
- JEI, las etiquetas y las consultas de otros mods lo ven de la misma manera.

Así que elige un nombre al principio y no lo cambies nunca. Renombrar un espacio de nombres deja huérfano todo lo ya colocado en un mundo, igual que si un mod cambiara su id; para repararlo existe `registry_remap`.

Esto funciona en ambos sentidos: `requires` acepta un espacio de nombres de pack igual que un id de mod instalado, de modo que un pack puede depender de otro y omitirse cuando este no está instalado.

Un mod o un pack nombrado en `requires` que no esté instalado hace que se omita la definición: se escribe una línea en `logs/rdpl.log` con lo que faltaba y el juego sigue. Si un bloque que esperabas no está en la pestaña creativa, esa línea del registro es el primer sitio donde mirar.

`requires` solo admite ids simples. No hay sintaxis de rangos de versión, así que puede indicar que un mod debe estar presente pero no qué versión.

El id propio del mod, `resourcedatapackloader`, está reservado. Definir contenido bajo él se ignora y se anota en el registro, porque se atribuiría la propiedad de cosas que registra este mod. Sobrescribir los assets propios de este mod sigue permitido; solo registrar contenido ahí no lo está.

Cada tabla de abajo sigue las convenciones de [Cómo leer las tablas](01-getting-started.md#cómo-leer-las-tablas).

La mayoría de las definiciones aceptan también `requires`, una lista de ids de mod o espacios de nombres de pack que deben estar presentes; si no, el archivo se omite.

### Opciones del pack

*cómo funcionan las definiciones*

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

| Clave                         | Obligatorio | Valor             | Por defecto                  | Qué hace                                                                                                                                                                                                                                                    |
| ----------------------------- | ----------- | ----------------- | ---------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| un nombre de opción           | sí          | booleano u objeto |                              | `true` o `false` es el valor por defecto de la opción: con `true` empieza en `true`, con `false` empieza en `false`. Un objeto lleva las tres claves siguientes                                                                                             |
| `hide` en el nivel superior   | no          | booleano          | `false`                      | `true`: mantiene las opciones de este pack fuera de la pantalla de opciones y del archivo generado por completo, mientras siguen condicionando el contenido con sus valores por defecto. `false`: las muestra en la pantalla de opciones como de costumbre. |
| `default`                     | sí          | booleano          |                              | El valor de la opción hasta que el usuario lo cambie: con `true` queda en `true`, con `false` queda en `false`. Un objeto sin un `default` booleano se ignora, con una advertencia                                                                          |
| `hide` dentro de una opción   | no          | booleano          | `false`                      | `true` oculta solo esa opción, de modo que no se puede cambiar y se queda en su valor por defecto. `false` la muestra en la pantalla de opciones, donde se puede cambiar                                                                                    |
| `description`                 | no          | texto             | ninguno                      | Se muestra bajo el nombre de la opción en la pantalla de opciones                                                                                                                                                                                           |
| `stages` en el nivel superior | no          | objeto            | `{"provider": "gamestages"}` | No es una opción: decide dónde viven las fases. `provider` es `gamestages` o `tags`; véase el párrafo de abajo                                                                                                                                              |

Un pack puede llevar una carpeta `config` junto a sus `assets` y `data`, con archivos JSON de opciones verdadero/falso y sus valores por defecto:

    PackA.zip/config/options.json
    { "enableTestingContent": true, "enableLoserBlocks": false }

Un archivo con `"hide": true` en el nivel superior mantiene las opciones de ese pack fuera de la pantalla de opciones y del archivo generado por completo, mientras las opciones siguen condicionando el contenido con sus valores por defecto. Dos casos lo piden: el contenido que aún no está listo para publicarse y los packs de plantilla, donde las opciones son maquinaria que mantiene unidas las definiciones en lugar de una elección que deba hacer nadie. Quita la clave para publicarlos. Lo mismo funciona por opción: `"hide": true` dentro del objeto de una opción oculta solo esa, de modo que un pack terminado puede llevar un interruptor para contenido inacabado, o una puerta de plantilla, sin que ninguno de los dos se vea:

    { "enablePackB": { "default": false, "hide": true } }

Como una opción oculta no se puede cambiar, una oculta con su valor por defecto en true queda efectivamente forzada a `true`, para contenido que debe seguir conectado a través de la maquinaria de opciones pero no es una elección.

Una opción también puede ser un objeto con una descripción, que se muestra bajo su nombre en la pantalla de opciones:

    { "enableTestingContent": { "default": true, "description": "Registers the test blocks and items" } }

El objeto `stages` del nivel superior no se lee como una opción. Decide qué son las fases que usan `hasStage`, `addStage`, `removeStage` y las condiciones de fase. `gamestages`, el valor por defecto, las convierte en fases de GameStages cuando GameStages está instalado, así que los propios comandos de GameStages y las comprobaciones de fase de otros mods también las ven. `tags`, o un juego sin GameStages, las convierte en etiquetas del jugador. El primer pack que fija `provider` decide: un pack posterior que nombre otro se registra y se ignora, igual que un valor desconocido. El pack raíz no se lee para esto.

Al iniciar, los archivos de opciones del pack se convierten en un archivo de configuración real que pertenece al usuario, con el nombre del pack, `rdploader/config/PackA.json`, creado con los valores por defecto del pack y fusionado en las actualizaciones del pack para que las opciones nuevas lleguen sin tocar lo que el usuario ya haya establecido. Los cambios se aplican en el siguiente inicio del juego, salvo una opción que solo leen las [entradas de idioma condicionales](04-crafting-loot-and-trade.md#entradas-de-idioma-condicionales), que se aplica al pulsar Hecho, y el botón Pack Options de las pantallas de selección de mundo y de creación de mundo es donde un jugador las cambia. Las opciones pertenecen solo a packs con nombre, es decir, zips, ya que el archivo generado lleva el nombre del pack; los archivos sueltos bajo `rdploader/assets` y `rdploader/data` no tienen nombre de pack y no llevan opciones, así que comprime el contenido suelto en un pack con nombre si necesita un interruptor.

Si uno de estos archivos no es JSON válido, se reescribe con los valores por defecto del pack y el archivo anterior se conserva junto a él como `<pack>.json.bak`, y el registro lo indica.

La lista `requires` de cualquier definición puede entonces nombrar una opción con una entrada `config:`: `"requires": ["config:enableTestingContent"]` registra ese contenido solo mientras la opción sea true, exactamente como lo omitiría un mod ausente. Un nombre simple comprueba el archivo de todos los packs y todos los packs que lo definen deben coincidir; `"config:PackA:enableTestingContent"` nombra un solo pack. Una opción que ningún pack define cuenta como false y se avisa de ello una vez.

Una opción que condiciona algo con lo que se creó un mundo queda recordada por ese mundo, y se vuelve a registrar cada vez que el mundo se guarda. Si la cambias y abres el mundo de nuevo, y el cambio deja contenido que el mundo contiene sin registrar, primero se hace una copia de seguridad del mundo, en la carpeta `backups` propia del juego, exactamente como hace la pantalla Edit World; si esa copia falla, el mundo no se abre. Al primer jugador que entra en el Overworld se le informa de qué opciones cambiaron y, cuando fue así, de que se hizo la copia.

Una entrada `file:` condiciona según la existencia de un archivo o carpeta bajo la carpeta del juego, para acoplar contenido a algo ajeno a los packs propios de RDPL, como el pack de recursos de otro mod: `"requires": ["file:config/StarMaker/resources/0_jackspace2_celestialpack.zip"]` registra el contenido solo mientras ese archivo exacto esté instalado. La ruta es relativa a la carpeta del juego, siempre con barras normales, y no puede contener `..`.

### Herencia de definiciones

*cómo funcionan las definiciones*

Una definición de bloque o de ítem puede partir de otra del mismo tipo con `"inherits"`, nombrando el nombre de registro de cualquier variante, y luego sobrescribir lo que difiera:

    { "inherits": "mypack:ruby_ore",
      "variants": { "sapphire_ore": { "hardness": 4.0 } } }

El hijo copia todas las estadísticas del archivo del padre y de la variante nombrada, el orden de los archivos nunca importa, las cadenas se resuelven empezando por el padre, y un círculo o un padre ausente se anota en el registro y deja al hijo tal como está escrito. Los campos que escribe el hijo sustituyen al valor heredado; las propiedades anidadas de las variantes se sobrescriben una a una, pero las listas como `requires` se sustituyen enteras, así que escribe la lista completa que quieras. Los bloques solo heredan de bloques y los ítems solo de ítems.

Un archivo de dimensión o de bioma también puede heredar: nombra otro archivo del mismo tipo como `namespace:ruta`, o solo con la ruta si está en su propio espacio de nombres. Las dimensiones heredan solo de dimensiones y los biomas solo de biomas:

    { "inherits": "mypack:ruby_overworld",
      "sky": { "fogColor": "112233" } }

El hijo conserva todo lo que escribe el archivo del padre y sobrescribe solo lo que escribe él mismo. Un valor suelto o una lista sustituye por completo al heredado, mientras que un objeto de nivel superior, como `sky`, `terrain` o `weather`, se fusiona un nivel más abajo: las claves que escribe el hijo ganan, las que omite se quedan del padre, y todo lo anidado más hondo se sustituye entero. `requires` se hereda como cualquier otra lista, así que el hijo de una plantilla desactivada escribe `"requires": []`. Las cadenas, los círculos y un padre que falta se tratan como en los bloques, y el padre es la copia de ese archivo del pack que gana el nombre de archivo. Una dimensión o un bioma de vanilla sin archivo tuyo no puede ser padre; un bioma toma los ajustes de vanilla con `baseBiome`.

### Plantillas de bloques e ítems

*cómo funcionan las definiciones*

Un padre puede ser una plantilla pura que nunca entra en el juego, ya que la herencia lee los propios archivos de definición, no lo que se registró. Condiciona la plantilla a una opción oculta forzada a `false`, y no registra nada mientras sus estadísticas siguen siendo heredables:

`config/options.json`

```json
{
  "templates": { "default": false, "hide": true, "description": "Never on, parents only" }
}
```

`data/jacksmod/blocks/ore_template.json`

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
    "ore_template": { "hardness": 3.0, "resistance": 5.0 }
  }
}
```

`data/jacksmod/blocks/jacks_ore.json`

```json
{
  "inherits": "jacksmod:ore_template",
  "requires": [],
  "variants": {
    "jacks_ore": { "hardness": 4.0 }
  }
}
```

La plantilla nunca se registra, mientras que `jacks_ore` se registra con el material, el sonido, la herramienta, la pestaña, los drops de experiencia y la resistencia de la plantilla, sobrescribiendo solo la dureza. El hijo debe escribir su propio `requires`, aquí vaciado a una lista vacía, porque de lo contrario hereda el del padre y desaparecería con él.

El padre de una dimensión o de un bioma puede ser una plantilla del mismo modo, protegida por la misma opción forzada a `false`.

## Qué puedes sobrescribir

*cómo funcionan los packs*

- **Cualquier cosa de la carpeta de assets de un mod**: texturas, modelos, blockstates, archivos de idioma, sonidos, fuentes, textos de splash, libros de guía, manuales
- **Logros, tablas de botín, etiquetas y funciones**, del lado del servidor, de modo que funcionan también en servidores dedicados
- **Recetas**: sustituye la receta de un mod o añade la tuya
- **Plantillas de estructuras**: los archivos `.nbt` que usan los mods para los edificios generados, bajo `<namespace>/structures/`
- **Renombrados de registro**: mantienen funcionando los mundos antiguos cuando un mod renombra un bloque o un ítem
- **Eliminación de recetas**: borra una receta de fabricación por nombre, espacio de nombres o resultado
- **Intercambio de recetas**: sustituye un ítem por otro en cada receta de fabricación y de horno que lo use, véase [Intercambio de recetas](04-crafting-loot-and-trade.md#intercambio-de-recetas)
- **Bloques e ítems desactivados**: retira del juego cualquier bloque o ítem, véase [Bloques e ítems desactivados](04-crafting-loot-and-trade.md#bloques-e-ítems-desactivados)
- **Inyecciones de botín**: añaden una reserva a una tabla de botín en lugar de sustituirla entera
- **Quitas de botín**: quitan una entrada o un ítem de una tabla de botín, o la vacían, sin sustituir la tabla
- **Drops de bloques**: añaden o sustituyen lo que suelta cualquier bloque al romperse, experiencia incluida
- **Botín de jugadores**: sortea una tabla de botín cuando muere un jugador, además de lo que llevaba encima o en su lugar
- **Objetos ligados al alma**: conservan los objetos marcados al morir y al reaparecer
- **Propiedades de bloques, ítems y pociones existentes**: dureza, luz, tamaños de pila, comida en cualquier cosa, los efectos de una poción, véase [Sobrescritura de propiedades](03-blocks-and-items-2.md#sobrescritura-de-propiedades)
- **Mobs existentes**, atributos, tareas, cerebros, sonidos, banderas y apariciones de un mob que el juego o un mod ya tiene, véase [Cambiar un mob existente](05-creatures-and-hazards.md#cambiar-un-mob-existente)
- **Recetas de horno, tiempos de combustión de combustibles, pestañas creativas y eventos de sonido**

Lo que suelta un bloque es su tabla de botín en esta versión: para cambiar lo que suelta la piedra, incluye `data/minecraft/loot_tables/blocks/stone.json`, y para añadirle algo sin sustituirla, una inyección de botín o una regla de [drops de bloques](04-crafting-loot-and-trade.md#drops-de-bloques), que también puede dar experiencia.

RDPL sirve para sustituir una o dos recetas, y las recetas de tu propio contenido deben añadirse en el pack junto a él. Para un control total de las recetas en un modpack, KubeJS y CraftTweaker son mejores opciones, y un archivo de aquí sigue sustituyendo al original por completo, así que para cambiar un ingrediente o quitar una entrada de botín, usa esos.

## Packs del lado del servidor

*cómo funcionan los packs*

Un pack puede vivir solo en el servidor, con jugadores en clientes de vanilla puro, bajo una restricción: **nada en él puede registrar nada**. El mod acepta cualquier remoto; el pack decide. Un cliente de vanilla juega con los registros con los que vino, así que un pack que añada a ellos debe estar en ambos lados.

| Basta con el servidor                                                                                                                                                                                                                                                                          | Necesita el pack también en el cliente                                                                                                       |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldgen`, `worldtemplates`, `gamerules`, `structures`, `structuremaps`, `citymaps`, `villages`, `for_each` (sus generadores solo de assets, y los que escriban con él `items`, `blocks` o `entities`, también necesitan el cliente), `pathintersects`, `caveregions`, `biomes`, `dimensions` | `blocks`, `items`, `fluids`, `materials`, `containers`                                                                                       |
| `recipes`, `recipe_removals`, `recipe_swaps`, `craft_rules`, `furnace`, `fuels`, `brewing`, `anvils`, `affixes`, `gems`, `enchanting`, `tags`, `disabled`                                                                                                                                      | `potions`, `potion_types`, `enchantments`, `sounds`, `tabs`, `exposures`, `tooltips`                                                         |
| `loot_tables`, `loot_injections`, `loot_removals`, `mob_drops`, `player_loot`, `soulbound`, `advancements`, `functions`, `veins`, `weights`, `spawn_swaps`                                                                                                                                     | `entities`, `villagers`, `portalframes`, `curioslots`                                                                                        |
| `gates`, `cards`, `trades`, `registry_remap`, `teams`, `scoring`, `ranks`, `starting_items`, `raids`, `hardness`, `blastplaster`                                                                                                                                                               | `models`, `blockstates`, `textures`, `lang`, `worldintro`, `overrides`, `entity_overrides` (carpetas de cliente: sin cliente, déjalas fuera) |
| toda la capa de control, los ajustes y la pregeneración                                                                                                                                                                                                                                        |                                                                                                                                              |

La columna de la derecha es un límite estricto: los bloques, ítems, tipos de entidad, sonidos y efectos de poción que un cliente de vanilla no tiene no se le pueden describir, y el portal propio de una dimensión es uno de los bloques del pack; las exposiciones se cargan solo junto a ese contenido. La columna de la izquierda funciona porque todo lo que contiene o se ejecuta íntegramente del lado del servidor, o llega al cliente como entradas de data pack que vanilla ya lee (biomas, regiones de cuevas, tipos de dimensión), o llega por paquetes que vanilla ya habla (casilla de resultado de fabricación rellenada por el servidor, paquetes de logros ordinarios, rechazos de portal mediante mensajes de estado y una retención de pregeneración hecha con paquetes de vanilla de modo de juego, título y teletransporte).

Se queda en el servidor y solo lo dibuja el cliente propio del mod: el `background` de una barra de jefe, `heartColors` en un archivo de corazones, `tooExpensive` en un archivo de yunque, `enchantCosts` y `lapisCosts` en un archivo de encantamiento, los nombres de los afijos y de los engarces de gemas, el tooltip de ligado al alma, el `tooltip` de un bloqueo de receta, `hideInViewer`, `hide` y `tooltip` de una regla de fabricación, el `rarity` de una anulación, las claves `sky` de una dimensión distintas de las que se fijan una sola vez al cargar el mundo, su `ambience` y su clima `rain` y `wind`, y cada cambio de `sky` y de `ambience` que haga un entorno, incluidos los tintes de cada estación. Con `vanillaClients` en `true`, cada uno de estos valores que un pack establezca se nombra en el registro, y el resto de su archivo sigue aplicándose. El tooltip de ligado al alma no se registra, ya que todo archivo de ligado al alma tiene uno.

Configuración:

1. Pon `vanillaClients` en `true` en la configuración (categoría `content`, requiere reinicio). Hace cumplir la columna de la derecha: esas carpetas se omiten al cargar y cada archivo omitido se nombra en el registro, de modo que un archivo de bloque que se haya colado se convierte en una línea de registro en lugar de una conexión rechazada.
2. Mantén igualmente las definiciones fuera de las carpetas de la derecha; los archivos omitidos son peso muerto. Cuando el pack haga referencia a ítems (el `hold` de una puerta, `killedDrops`, resultados de recetas, comercios), nombra solo ítems que aporte vanilla o los otros mods de ambos lados del servidor. Un bioma que nombra los bloques de suelo propios del pack conserva el suelo del bioma base, y una dimensión que se abre con su propio portal necesita ese bloque de portal, así que envía a los jugadores allí por comando.
3. Las variantes de entidades son tipos de entidad propios en esta versión, de modo que pertenecen a la columna de la derecha: con `vanillaClients` en `true` se omiten, y sus apariciones con ellas, y el registro las nombra.
4. Instala en el servidor como de costumbre, con Blast Plaster, que el mod requiere y que tampoco registra nada. No va nada en las máquinas de los jugadores; `/rdpl` no existirá para ellos.
5. Prueba con una única conexión limpia de un cliente de vanilla de la misma versión. Los fallos son ruidosos: la conexión se rechaza en la puerta, no se rompe en silencio más tarde.
6. Tres carencias cosméticas aceptadas: las recetas añadidas por el servidor se fabrican pero no aparecen en el libro de recetas; la retención mientras se crea el terreno es una retención de espectador simple con el progreso en la barra de acciones, sin la niebla ni el logo que dibuja el cliente del propio mod; y el diálogo de un aldeano llega como líneas de chat, con cada respuesta como una línea numerada en la que se hace clic, que ejecuta `/rdplserver talk <number>`.

## Renombrados de registro

*cómo funcionan los packs*

`<namespace>/registry_remap/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

Cuando un mod renombra uno de sus bloques o ítems, los mundos guardados antes del cambio los pierden. Coloca aquí un archivo para asignar el nombre antiguo al nuevo:

```json
{
  "registry": "minecraft:item",
  "mapping": { "oldmod:old_name": "newmod:new_name" }
}
```

| Clave      | Obligatorio | Valor                                   | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                |
| ---------- | ----------- | --------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `registry` | sí          | nombre de registro                      | ninguno     | El registro al que pertenecen los nombres. Los nombres de 1.12.2 `minecraft:blocks`, `minecraft:items`, `minecraft:biomes`, `minecraft:enchantments`, `minecraft:potions`, `minecraft:potiontypes`, `minecraft:soundevents`, `minecraft:entities` y `minecraft:villagerprofessions` se leen como sus registros modernos |
| `mapping`  | sí          | objeto de nombre antiguo a nombre nuevo | ninguno     | Cada nombre antiguo y el nombre que tiene ahora                                                                                                                                                                                                                                                                         |

El registro es aquel al que pertenece la entrada, nombrado como lo nombra el juego: `minecraft:item`, `minecraft:block`, `minecraft:entity_type` y así sucesivamente. Los renombrados se encadenan, de modo que asignar A a B y más tarde B a C lleva A directamente a C.

## API de mods

*cómo funcionan los packs*

Un mod puede incluir contenido de RDPL dentro de su propio jar, de modo que no necesita un pack aparte. Pon una carpeta llamada `rdploader` en la raíz del jar y organízala exactamente como un pack:

```
thatmod.jar
  META-INF/mods.toml                (1.21.1: META-INF/neoforge.mods.toml)
  rdploader/data/thatmod/blocks/ruby_ore.json
  rdploader/assets/thatmod/textures/block/ruby_ore.png
```

Lo que aporta un mod es un valor por defecto, no una sobrescritura. Se carga por debajo de todos los packs de la carpeta de packs, así que cualquier cosa que escriba el autor de un pack gana sobre ello, y un mod solo puede aportar archivos bajo un espacio de nombres que declare en su propio archivo de mods. Los archivos bajo cualquier otro espacio de nombres se ignoran con una advertencia, y también una carpeta `rdploader` anidada dentro de un espacio de nombres, de modo que un mod no puede redefinir en silencio el contenido de otro mod ni el de un autor de packs.

Cada mod que incluye una obtiene una entrada en `rdploader/config/mods.json` la primera vez que se detecta:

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
| `enabled`  | `true` o `false` | `true`      | `true`: el contenido de ese mod está activo. `false`: se desactiva, igual que `.disabled` desactiva un pack                                                                                     |
| `priority` | `-1` o un número | `-1`        | `-1` mantiene el mod por debajo de todos los packs; cualquier otro número lo coloca en el orden de [prioridad](01-getting-started.md#organizar-los-packs) ordinario junto a los packs numerados |

El pack de un mod nunca entra en el nivel de sobrescritura de packs de recursos, diga lo que diga `overrideResourcePacks`, ya que solo un autor de packs puede pedirlo con la letra `O`. El registro marca los packs de mods y enumera los packs de menor a mayor, de modo que nada se carga sin verse.

## Packs escritos para 1.12.2

*cómo funcionan los packs*

Un pack hecho para la línea 1.12.2 se carga tal cual. El loader reconoce uno por el formato de su `pack.mcmeta`, por carpetas de definición bajo `assets/` sin `data/` al lado, o por un archivo `.lang`, y lo lleva hacia delante. Un zip se convierte una sola vez, dentro de sí mismo: cada archivo que esta versión lee de forma distinta se escribe en la carpeta `versions/1.20.1/` del zip (1.21.1: `versions/1.21.1/`) con todo lo que sigue ya hecho, y los archivos de 1.12.2 de la raíz se quedan como estaban, de modo que el mismo zip sigue cargándose en 1.12.2, como describe [un zip para todas las versiones](01-getting-started.md#organizar-los-packs). La conversión marca la carpeta que escribe con un archivo `port.stamp` que contiene la versión de RDPL. Un zip que ya tiene la carpeta de esta versión se lee a través de ella; cuando su `port.stamp` nombra otra versión de RDPL, la conversión vuelve a escribir la carpeta, sustituyendo todos sus archivos y nombrando cada uno en el registro, y una carpeta sin `port.stamp`, como una que escribió el autor del pack, no se vuelve a convertir nunca. Los archivos de 1.12.2 de la raíz que la conversión sustituyó, como las definiciones bajo `assets/`, los archivos `.lang`, los blockstates y modelos de 1.12.2 y las texturas bajo `textures/blocks/` y `textures/items/`, no se leen en esta versión; solo se siguen leyendo los archivos de la raíz que la conversión deja pasar sin cambios, como los sonidos. El zip se escribe primero en un archivo temporal y sustituye al original solo cuando está completo. Los archivos sueltos bajo `rdploader/assets` no se reescriben; se leen a través de la misma conversión cada vez que se escanea la carpeta. Los archivos que un generador construye para un pack así se convierten como los propios archivos del pack, y el que no tenga forma en esta versión, como un archivo de diccionario de minerales, se descarta con un aviso.

- Las carpetas de definición pasan de `assets/<namespace>/` a `data/<namespace>/`, y con ellas las carpetas de datos de vanilla: recetas, tablas de botín, inyecciones de botín, logros, funciones y estructuras.
- `textures/blocks/` y `textures/items/` se sirven como `textures/block/` y `textures/item/`, en los modelos, en los mapas de píxeles y en los propios archivos. Un modelo de ítem en `models/item/<file>/<variant>.json` se sirve como `models/item/<variant>.json`.
- Todo id con metadatos, `minecraft:wool:14` o `minecraft:dye:4`, pasa por los data fixers del propio juego, el mismo código que actualiza un mundo de 1.12.2, de modo que sale como el bloque o ítem en que se convirtió: `minecraft:red_wool`, `minecraft:lapis_lazuli`. Un estado de bloque que sobrevivió a la flattening como propiedad, `minecraft:log:1` a `minecraft:oak_log` con `axis=y`, sale como un objeto `properties`. Los ids propios del pack se resuelven mediante sus propias definiciones: `mypack:materials:5` se convierte en la variante cuyo `meta` era 5, y `mypack:ruby_ore` en la primera variante del archivo, ya que cada variante es aquí un bloque propio. Los nombres de entidades y biomas se corrigen igual, y los números de dimensión se convierten en ids.
- Las `variants` conservan sus claves; `meta` se descarta y `oreDict` se convierte en `tags` mediante la correspondencia del diccionario de minerales con las etiquetas de convención. Un archivo `oredict/*.json` se convierte en un archivo de etiqueta de ítems por cada nombre al que añade o quita: una eliminación `-name` va a la lista `remove` de la etiqueta, y quitar `*` sustituye la etiqueta. Un `creativeTab` simple toma el espacio de nombres del pack, y una etiqueta de pestaña de vanilla de 1.12.2 como `misc` se convierte en la pestaña de vanilla más cercana.
- Un archivo `.lang` se sirve como el `.json` que lee el juego, con `tile.mypack:file.variant.name` como `block.mypack.variant`, `item.` de la misma manera, `itemGroup.x` como `itemGroup.mypack.x`, `fluid.x` como ambas claves de fluido, y todo lo demás tal como está escrito.
- Un archivo `.lang` en una carpeta `langgates/<name>/` se sirve igual, así que una carpeta de condición escrita para 1.12.2 no necesita cambios.
- Un blockstate de 1.12.2 no se sirve en absoluto. En su lugar se leen sus texturas y se sirven con los nombres que busca el generador, `textures/block/<variant>.png` con `_top` y `_bottom` donde el blockstate tenía `end`, `top` o `bottom`, de modo que el blockstate y los modelos se generan para cada variante como se harían para un pack escrito aquí.
- Las recetas pierden su `data` y ganan ids aplanados, `forge:ore_shaped` se convierte en `minecraft:crafting_shaped` con los ingredientes `ore` como `tag`, las tablas de botín pierden `set_data` del mismo modo, y el `item` con `data` de un logro se convierte en `items`. El `background` de un logro pasa de `textures/blocks/` a `textures/block/`.
- También se traslada el vocabulario Forge de 1.12.2 de una receta: un tipo de ingrediente `forge:ore_dict` o `minecraft:item` se descarta, un ingrediente `minecraft:item_nbt` se convierte en `forge:nbt` (1.21.1: `neoforge:components`) con su nbt pasado por los data fixers, `minecraft:item_exists` se convierte en `forge:item_exists` (1.21.1: cada condición toma su nombre `neoforge`, bajo `neoforge:conditions`), un ítem sin espacio de nombres toma el de la receta, y `data` 32767 se convierte en una lista de todas las variantes. Una `#CONSTANT` del `_constants.json` de un mod no puede acompañar, y el registro la nombra. Dondequiera que una lista nombre ítems, `name:*` se convierte en todas las variantes que tenía el ítem, y un valor único toma la primera; eso alcanza a los resultados de `recipe_removals` y a las eliminaciones de `furnace`, que también se trasladan como ítems. El `item` o `with` de un yunque escrito como `name:*` se convierte en una lista de todas las variantes, y responde cualquiera de ellas.
- Las tablas de botín renombradas desde 1.12.2 se renombran dondequiera que un pack nombre una: el objetivo de un `loot_injections`, el de un `loot_removals` y sus ids de ítem, una tabla de `player_loot` y una entrada `loot_table` (1.21.1: su `value`), de modo que `minecraft:entities/zombie_pigman` se convierte en `minecraft:entities/zombified_piglin`. `killed_by_player` con `inverse` se convierte en una condición `inverted`, `entity_properties` con `on_fire` se convierte en un predicado `flags`, y los nombres de `set_attributes` como `generic.maxHealth` pasan a `generic.max_health` (1.21.1: la operación toma su nombre nuevo y el `name` del modificador pasa a ser su `id`).
- Una sobrescritura de un bloque de 1.12.2 que la flattening dividió, como `overrides/minecraft/wool.json`, se lee como sobrescritura de todos los bloques en que se convirtió, las dieciséis lanas, ya que 1.12.2 cambiaba todas las variantes a la vez.
- El `gameLoopFunction` de un archivo de reglas del juego se convierte en la etiqueta de función `#minecraft:tick`, escrita como `data/minecraft/tags/functions/tick.json`, ya que la regla del juego ya no existe. Los números de dimensión propios del pack se leen a través de sus archivos `dimensions`, de modo que `"id": 7` en `dimensions/verdant.json` hace que 7 sea `mypack:verdant` dondequiera que el pack lo nombre. Ambos lados de un par de `villageBlocks` se corrigen, conservando la probabilidad, y un archivo `registry_remap` puede conservar los plurales `minecraft:blocks` y `minecraft:items` de 1.12.2.
- Una plantilla de mundo que desactiva todas las estructuras que 1.12.2 tenía en una dimensión desactiva también allí las estructuras que solo tiene esta versión: `ancient_cities`, `buried_treasures`, `ocean_ruins`, `pillager_outposts`, `ruined_portals`, `shipwrecks` y `trail_ruins` en el overworld y `nether_fossils` en el Nether. Si dejas activado uno de los nombres de 1.12.2, se dejan en paz. Las claves de control del generador, `blockWorldGenerators` y sus compañeras, se omiten de una plantilla convertida con una línea en el log, ya que nada aquí las lee. En las capas de `generatorOptions` de una plantilla plana, los nombres de bloque se corrigen igual, de modo que `minecraft:grass` se convierte en `minecraft:grass_block`.
- Las funciones se reescriben línea a línea a la sintaxis de comandos de esta versión. Los ids con valores de datos pasan por los mismos data fixers, de modo que `give @p minecraft:wool 1 14` se convierte en `give @p minecraft:red_wool 1` y `give @p mypack:materials 1 5` da la variante cuyo `meta` era 5, y el nbt de ítems, entidades y bloques se corrige como se haría con el de un mundo (1.21.1: el nbt de un ítem se convierte en sus componentes). `testforblock`, `testfor` y `scoreboard players test` se convierten en `execute if`, `execute <entity> <x> <y> <z> [detect ...]` se convierte en `execute as ... at @s [positioned ...] [if block ...] run`, `effect` toma `give` y `clear`, `blockdata`, `entitydata` y `replaceitem` se convierten en `data merge` y `item replace`, y `scoreboard teams` y `scoreboard players tag` se convierten en `team` y `tag`. Los selectores cambian `score_X_min` y `score_X` por `scores`, `r` y `rm` por `distance`, `l` y `lm` por `level`, `m` por `gamemode`, `c` por `limit` y `sort`, y `rx` y `ry` por `x_rotation` y `y_rotation`. También se trasladan los números de encantamientos y efectos, los nombres de partículas y sonidos, los números de modo de juego y dificultad, la duración en segundos de un `weather` y un `tp` relativo a otra entidad. Una línea que la conversión no puede trasladar se convierte en un comentario (un `# ` delante de la línea) y el registro nombra el archivo, la línea y el motivo; la función se sigue cargando, sin esa línea, hasta que se restaura a mano. `block_drops` se traslada tal cual, con su `meta` incorporado al nombre del bloque o a sus `properties`.
- El suelo de un mundo plano de 1.12.2 estaba en y 0, y esta versión construye un mundo plano desde su fondo en y -64, así que la conversión baja las alturas en consecuencia. Cuando el `worldType` de una plantilla de mundo es `flat` o `superflat`, su `worldSpawn` y `resetSendsTo` bajan 64 (hasta su `worldMinHeight` cuando lo nombra), y también las alturas del `spawn` de un equipo, del `at` de `standIn` y de `spawnBox` y el `opens.lobby` de un archivo de puntuación cuando todas las plantillas de mundo que incluye el pack son planas. Una dimensión de pack con terreno `flat` baja su `groundLevel`, y cualquier posición que nombre esa dimensión, igual (según su `minHeight` cuando lo tiene). Las funciones no dicen dónde se ejecutan, así que cuando el Overworld del pack es plano toda y absoluta de sus funciones baja 64, la `y` de un selector incluida, y el registro lo indica una vez; las alturas con `~` y `^` se dejan en paz. Un mundo con terreno normal conserva todas las coordenadas, ya que su superficie sigue estando al nivel del mar.
- Un ítem derivado nombra campos y métodos con los nombres de Mojang en esta versión, así que `toolMaterial` pasa a ser `tier`, `efficiency` pasa a ser `speed`, `hasEffect` pasa a ser `isFoil` y `getItemStackDisplayName` pasa a ser `getName`. Consulta [Ítems derivados](03-blocks-and-items-1.md#ítems-derivados).
- Archivos `soulbound`: `items` toma el id desnudo en esta versión, ya que las formas `:meta` y `:*` existen solo en 1.12.2. La clave `nbt` lee la etiqueta raíz propia de la pila, que en 1.21 y posteriores son sus datos personalizados.

El registro lleva una línea de resumen por pack convertido y una línea por cada archivo que movió, omitió o no pudo trasladar, y cada clave que esta versión ya no lee la nombra igualmente el parser que la encuentra. La conversión es un mejor esfuerzo, no un pack terminado: lee esas líneas y termina a mano lo que nombran, empezando por cualquier línea de comando que convirtió en comentario y cualquier textura para la que no pudo encontrar nombre. Haz esas correcciones en la raíz del pack o en un zip aparte, nunca en la carpeta `versions/` que escribió la conversión: otra versión de RDPL escribe esa carpeta de nuevo.

---

[Contenido](../../HOWTO.md#español) · [← Anterior](01-getting-started.md) · [Siguiente →](03-blocks-and-items-1.md)
