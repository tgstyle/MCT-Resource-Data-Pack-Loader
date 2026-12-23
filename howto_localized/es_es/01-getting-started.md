[Contenido](../../HOWTO.md#español) · [← Anterior](00-resource-data-pack-loader.md) · [Siguiente →](02-how-packs-work.md)

# Primeros pasos

## Qué es

*primeros pasos*

Resource Data Pack Loader (RDPL) lee una única carpeta, `rdploader`, y hace tres trabajos:

- **Sobrescrituras.** Un archivo de la carpeta sustituye al que el juego o un mod habría cargado. Sin interruptores, sin configuración por mundo, sin nada que los jugadores deban activar.
- **Contenido nuevo.** Las definiciones JSON registran bloques, ítems, fluidos, biomas, dimensiones, pociones y aldeanos. Sin Java, sin jar.
- **Control.** Bloquea la generación de minerales, biomas, estructuras o recetas, aplana el lecho de roca, ajusta las tasas de aparición, vacía el Overworld y establece los valores por defecto del mundo.

## Dónde van los archivos

*primeros pasos*

Un pack tiene dos raíces, las mismas dos que tiene un pack de vanilla. `assets/` contiene lo que el cliente dibuja y oye: modelos, blockstates, texturas, archivos de idioma, sonidos y los textos de la introducción. `data/` contiene todo lo demás: cada definición que lee este mod y los archivos de datos de vanilla que un pack sustituye. Todas las rutas de esta guía se escriben a partir del espacio de nombres, así que `<namespace>/blocks/*.json` es `data/mypack/blocks/ruby_ore.json` en disco para un pack cuyo espacio de nombres sea `mypack`, y `<namespace>/models/` es `assets/mypack/models/`. Cada sección repite su propia ruta bajo el encabezado.

Bajo `data/`:

| Ruta                                         | Qué contiene                                                                                                                                                                                                                                                |
| -------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `<namespace>/blocks/*.json`                  | Definiciones de bloques. [Bloques](03-blocks-and-items-1.md#bloques)                                                                                                                                                                                        |
| `<namespace>/curioslots/*.json`              | Tipos de ranura de Curios en los que se puede llevar puesto un ítem. [Tipos de ranura de Curios](03-blocks-and-items-1.md#tipos-de-ranura-de-curios)                                                                                                        |
| `<namespace>/items/*.json`                   | Definiciones de ítems. [Ítems](03-blocks-and-items-1.md#ítems)                                                                                                                                                                                              |
| `<namespace>/fluids/*.json`                  | Fluidos, con un bloque y un cubo. [Fluidos](03-blocks-and-items-2.md#fluidos)                                                                                                                                                                               |
| `<namespace>/fluid_rules/*.json`             | Reacciones sobre agua y lava de vanilla. [Reglas para agua y lava](03-blocks-and-items-2.md#reglas-para-agua-y-lava)                                                                                                                                        |
| `<namespace>/materials/*.json`               | Materiales de herramientas y armaduras. [Materiales, pestañas, sonidos, etiquetas](03-blocks-and-items-2.md#materiales-pestañas-sonidos-etiquetas)                                                                                                          |
| `<namespace>/tabs/*.json`                    | Pestañas creativas. [Materiales, pestañas, sonidos, etiquetas](03-blocks-and-items-2.md#materiales-pestañas-sonidos-etiquetas)                                                                                                                              |
| `<namespace>/sounds/*.json`                  | Eventos de sonido. [Materiales, pestañas, sonidos, etiquetas](03-blocks-and-items-2.md#materiales-pestañas-sonidos-etiquetas)                                                                                                                               |
| `<namespace>/biomes/*.json`                  | Definiciones de biomas. [Biomas](06-the-world.md#biomas)                                                                                                                                                                                                    |
| `<namespace>/worldgen/*.json`                | Qué se genera y dónde. [Entradas de worldgen](07-generating-the-world.md#entradas-de-worldgen)                                                                                                                                                              |
| `<namespace>/caveregions/*.json`             | Regiones con nombre pintadas sobre el subsuelo. [Regiones de cuevas](06-the-world.md#regiones-de-cuevas)                                                                                                                                                    |
| `<namespace>/dimensions/*.json`              | Definiciones de dimensiones. [Dimensiones](06-the-world.md#dimensiones)                                                                                                                                                                                     |
| `<namespace>/worldtemplates/*.json`          | Todos los ajustes de un mundo en un solo archivo. [Plantillas de mundo](06-the-world.md#plantillas-de-mundo)                                                                                                                                                |
| `<namespace>/worldintro/*.json`              | Páginas que se muestran cuando un jugador entra en el mundo. [Introducción al mundo](08-game-modes.md#introducción-al-mundo)                                                                                                                                |
| `<namespace>/gates/*.json`                   | Condiciones de portales y dimensiones. [Portales y puertas](06-the-world.md#portales-y-puertas)                                                                                                                                                             |
| `<namespace>/gamerules/*.json`               | Reglas del juego para mundos nuevos. [Reglas del juego](06-the-world.md#reglas-del-juego)                                                                                                                                                                   |
| `<namespace>/teams/*.json`                   | Bandos del marcador de vanilla y qué los une. [Equipos](08-game-modes.md#equipos)                                                                                                                                                                           |
| `<namespace>/scoring/*.json`                 | Objetivos, puntos y cómo termina una partida. [Puntuación](08-game-modes.md#puntuación)                                                                                                                                                                     |
| `<namespace>/raids/*.json`                   | Oleadas que atacan una aldea cuando un jugador lleva un augurio a ella. [Asaltos](08-game-modes.md#asaltos)                                                                                                                                                 |
| `<namespace>/entities/*.json`                | Variantes de entidades construidas sobre entidades que ya existen. [Variantes de entidades](05-creatures-and-hazards.md#variantes-de-entidades)                                                                                                             |
| `<namespace>/hardness/*.json`                | Tiempo de minado y multiplicadores de explosión para grupos de bloques. [Grupos de dureza](03-blocks-and-items-2.md#grupos-de-dureza)                                                                                                                       |
| `<namespace>/affixes/*.json`                 | Bonificaciones de atributo al azar y engastes que un ítem saca la primera vez que un jugador lo sostiene. [Afijos y engastes](04-crafting-loot-and-trade.md#afijos-y-engastes)                                                                              |
| `<namespace>/gems/*.json`                    | Ítems que un yunque encaja en un engaste a cambio de una bonificación de atributo. [Afijos y engastes](04-crafting-loot-and-trade.md#afijos-y-engastes)                                                                                                     |
| `<namespace>/anvils/*.json`                  | Encantamientos que un yunque pone a un ítem con nombre, un logro que otorga y un bloqueo hasta entonces. [Trabajo en el yunque](04-crafting-loot-and-trade.md#trabajo-en-el-yunque)                                                                         |
| `<namespace>/enchanting/*.json`              | Lo que la mesa de encantamientos ofrece, pide y quita: por encantamiento, por ítem y en conjunto. [Mesa de encantamientos](04-crafting-loot-and-trade.md#mesa-de-encantamientos)                                                                            |
| `<namespace>/sleeping/*.json`                | Si una cama fija el punto de aparición, cuántos jugadores deben dormir para saltar la noche y las líneas que se dicen cuando los jugadores duermen, se despiertan y llega la mañana. [Dormir](04-crafting-loot-and-trade.md#dormir)                         |
| `<namespace>/cards/*.json`                   | Tarjetas en pantalla mostradas por un disparador y los mensajes que dice el propio mod. [Tarjetas](08-game-modes.md#tarjetas)                                                                                                                               |
| `<namespace>/dialogs/*.json`                 | Conversación ramificada con una variante de entidad: nodos de texto y respuestas que siguen, ejecutan una función o muestran una tarjeta. [Diálogos](08-game-modes.md#diálogos)                                                                             |
| `<namespace>/dice/*.json`                    | Dados del pack con caras ponderadas, mazos de cartas, quién oye una tirada y la redacción de los resultados. [Dados y mazos](08-game-modes.md#dados-y-mazos)                                                                                                |
| `<namespace>/games/*.json`                   | Juegos de tablero con criaturas como piezas: el tablero, las piezas y cómo se mueven, y lo que paga un resultado. [Juegos de tablero](08-game-modes.md#juegos-de-tablero)                                                                                   |
| `<namespace>/ranks/*.json`                   | Niveles aleatorios que un mob puede sortear al aparecer: salud extra, daño, efectos, botín y una etiqueta de nombre. [Rangos de mobs](05-creatures-and-hazards.md#rangos-de-mobs)                                                                           |
| `<namespace>/hearts/*.json`                  | Corazones extra que un jugador gana con logros, una dieta variada o la puntuación de un equipo, y que se guardan con el jugador, y las formas de volver a perderlos. [Recompensas de salud máxima](05-creatures-and-hazards.md#recompensas-de-salud-máxima) |
| `<namespace>/orders/*.json`                  | Trabajos que las variantes de entidad hacen para un jugador en un cofre. [Órdenes de trabajo](05-creatures-and-hazards.md#órdenes-de-trabajo)                                                                                                               |
| `<namespace>/exposures/*.json`               | Peligros que exponen a los jugadores cerca de bloques con nombre, al llevar ítems con nombre o en dimensiones, biomas, estructuras, regiones de cuevas o alturas con nombre. [Exposiciones](05-creatures-and-hazards.md#exposiciones)                       |
| `<namespace>/overrides/<target>/<name>.json` | Propiedades de bloques, ítems y tipos de poción existentes, modificadas en el sitio. [Sobrescritura de propiedades](03-blocks-and-items-2.md#sobrescritura-de-propiedades)                                                                                  |
| `<namespace>/villages/*.json`                | Parcelas que puede construir una ciudad o aldea. [Parcelas de aldea](07-generating-the-world.md#parcelas-de-aldea)                                                                                                                                          |
| `<namespace>/pathintersects/*.json`          | Diseños pintados donde se cruzan los caminos de aldea. [Caminos de aldea](09-control-1.md#caminos-de-aldea)                                                                                                                                                 |
| `<namespace>/structuremaps/*.json`           | Plantillas compuestas en un único edificio grande sobre una cuadrícula. [Mapas de estructuras](07-generating-the-world.md#mapas-de-estructuras)                                                                                                             |
| `<namespace>/citymaps/*.json`                | Un plano de calles dibujado a partir del cual se traza una ciudad en lugar de generar uno al azar. [Mapas de trazado de ciudades](07-generating-the-world.md#mapas-de-trazado-de-ciudades)                                                                  |
| `<namespace>/portalframes/*.json`            | Marcos que un jugador puede construir y encender. [Marcos de portal](06-the-world.md#marcos-de-portal)                                                                                                                                                      |
| `<namespace>/blastplaster/*.json`            | Qué hace Blast Plaster tras una explosión, por dimensión. [Integración con Blast Plaster](10-other-mods.md#integración-con-blast-plaster)                                                                                                                   |
| `<namespace>/structures/*.nbt`               | Plantillas, para brotes, `imprint` y sobrescrituras de mods. [Qué puedes sobrescribir](02-how-packs-work.md#qué-puedes-sobrescribir)                                                                                                                        |
| `<namespace>/recipes/*.json`                 | Recetas de fabricación, añadidas o sustituidas. [Qué puedes sobrescribir](02-how-packs-work.md#qué-puedes-sobrescribir)                                                                                                                                     |
| `<namespace>/recipe_removals/*.json`         | Recetas eliminadas por nombre, espacio de nombres o resultado. [Qué puedes sobrescribir](02-how-packs-work.md#qué-puedes-sobrescribir)                                                                                                                      |
| `<namespace>/recipe_swaps/*.json`            | Ítem sustituido por otro en recetas de fabricación y de horno. [Intercambio de recetas](04-crafting-loot-and-trade.md#intercambio-de-recetas)                                                                                                               |
| `<namespace>/zones/*.json`                   | Áreas fijas donde los jugadores no pueden romper, colocar, usar, abrir ni volar. [Reglas de zona](08-game-modes.md#reglas-de-zona)                                                                                                                          |
| `<namespace>/schedules/*.json`               | Una función que se ejecuta con un temporizador, una vez o en bucle, como el servidor. [Programaciones](05-creatures-and-hazards.md#programaciones)                                                                                                          |
| `<namespace>/commands/*.json`                | Comandos de barra propios con argumentos tipados que ejecutan una función o un script. [Comandos del pack](11-reference.md#comandos-del-pack)                                                                                                               |
| `<namespace>/syncdata/*.json`                | Valores con nombre guardados para cada jugador y para el mundo, que asignan y muestran tarjetas, diálogos, comandos y scripts. [Datos sincronizados](05-creatures-and-hazards.md#datos-sincronizados)                                                       |
| `<namespace>/command_guards/*.json`          | Bloquea otro comando para los jugadores hasta que se cumpla una condición. [Protecciones de comandos](11-reference.md#protecciones-de-comandos)                                                                                                             |
| `<namespace>/scripts/events/*.json`          | Un script que se ejecuta cuando salta un evento del juego, como colocar un bloque o conectarse un jugador. [Scripts](09-control-1.md#scripts)                                                                                                               |
| `<namespace>/scripts/registries/*.json`      | Un script que se ejecuta mientras el juego registra cosas, para añadir objetos a un registro. [Scripts de registro](09-control-1.md#scripts-de-registro)                                                                                                    |
| `<namespace>/item_locks/*.json`              | Ítems ocultos en las listas de un jugador hasta que consigue un logro. [Bloqueos de ítems](04-crafting-loot-and-trade.md#bloqueos-de-ítems)                                                                                                                 |
| `<namespace>/weights/*.json`                 | Pesos de ítems, un límite de carga y escalones de sobrecarga. [Pesos de ítems](04-crafting-loot-and-trade.md#pesos-de-ítems)                                                                                                                                |
| `<namespace>/recipe_locks/*.json`            | Recetas que siguen cerradas hasta que un jugador consigue un logro. [Bloqueos de recetas](04-crafting-loot-and-trade.md#bloqueos-de-recetas)                                                                                                                |
| `<namespace>/craft_rules/*.json`             | Qué fabrican las recetas de fabricación con nombre y qué dejan en la cuadrícula, y quién puede fabricarlas. [Reglas de fabricación](04-crafting-loot-and-trade.md#reglas-de-fabricación)                                                                    |
| `<namespace>/for_each/*.json`                | Generadores que escriben archivos del pack a partir de una plantilla, una vez por cada coincidencia. [Generadores](04-crafting-loot-and-trade.md#generadores)                                                                                               |
| `<namespace>/spawn_locks/*.json`             | Criaturas que no aparecen hasta que se cumplen las condiciones. [Bloqueos de aparición](05-creatures-and-hazards.md#bloqueos-de-aparición)                                                                                                                  |
| `<namespace>/spawn_swaps/*.json`             | Criaturas que aparecen como otra cosa, y copias extra junto a ellas. [Sustituciones al aparecer](05-creatures-and-hazards.md#sustituciones-al-aparecer)                                                                                                     |
| `<namespace>/hurt_rules/*.json`              | Los mobs que hieren a otros mobs se cancelan o ejecutan una función. [Reglas de daño](05-creatures-and-hazards.md#reglas-de-daño)                                                                                                                           |
| `<namespace>/disabled/*.json`                | Bloques e ítems retirados del juego. [Bloques e ítems desactivados](04-crafting-loot-and-trade.md#bloques-e-ítems-desactivados)                                                                                                                             |
| `<namespace>/furnace/*.json`                 | Recetas de horno añadidas y eliminadas. [Recetas de horno y combustibles](04-crafting-loot-and-trade.md#recetas-de-horno-y-combustibles)                                                                                                                    |
| `<namespace>/tooltips/*.json`                | Líneas extra de descripción emergente. [Descripciones emergentes](04-crafting-loot-and-trade.md#descripciones-emergentes)                                                                                                                                   |
| `<namespace>/fuels/*.json`                   | Tiempos de combustión. [Recetas de horno y combustibles](04-crafting-loot-and-trade.md#recetas-de-horno-y-combustibles)                                                                                                                                     |
| `<namespace>/brewing/*.json`                 | Recetas del soporte para pociones. [Pociones, tipos de poción y elaboración](04-crafting-loot-and-trade.md#pociones-tipos-de-poción-y-elaboración)                                                                                                          |
| `<namespace>/potions/*.json`                 | Efectos de poción. [Pociones, tipos de poción y elaboración](04-crafting-loot-and-trade.md#pociones-tipos-de-poción-y-elaboración)                                                                                                                          |
| `<namespace>/potion_types/*.json`            | Pociones embotelladas construidas a partir de esos efectos. [Pociones, tipos de poción y elaboración](04-crafting-loot-and-trade.md#pociones-tipos-de-poción-y-elaboración)                                                                                 |
| `<namespace>/enchantments/*.json`            | Encantamientos propios. [Encantamientos](04-crafting-loot-and-trade.md#encantamientos)                                                                                                                                                                      |
| `<namespace>/villagers/*.json`               | Profesiones de aldeanos. [Aldeanos y comercio](04-crafting-loot-and-trade.md#aldeanos-y-comercio)                                                                                                                                                           |
| `<namespace>/trades/*.json`                  | Lo que las profesiones compran y venden. [Aldeanos y comercio](04-crafting-loot-and-trade.md#aldeanos-y-comercio)                                                                                                                                           |
| `<namespace>/loot_tables/*.json`             | Tablas de botín, sustituidas. [Qué puedes sobrescribir](02-how-packs-work.md#qué-puedes-sobrescribir)                                                                                                                                                       |
| `<namespace>/loot_injections/*.json`         | Una reserva añadida a una tabla que ya existe. [Qué puedes sobrescribir](02-how-packs-work.md#qué-puedes-sobrescribir)                                                                                                                                      |
| `<namespace>/loot_removals/*.json`           | Entradas quitadas de una tabla que ya existe, o la tabla entera vaciada. [Qué puedes sobrescribir](02-how-packs-work.md#qué-puedes-sobrescribir)                                                                                                            |
| `<namespace>/block_drops/*.json`             | Drops adicionales o sustitutivos para bloques que un pack no posee. [Drops de bloques](04-crafting-loot-and-trade.md#drops-de-bloques)                                                                                                                      |
| `<namespace>/harvests/*.json`                | Cultivos que se cosechan y se replantan con clic derecho. [Cosecha con clic derecho](04-crafting-loot-and-trade.md#cosecha-con-clic-derecho)                                                                                                                |
| `<namespace>/veins/*.json`                   | Grupos de bloques que una herramienta extrae de una vez, con un límite y un coste de hambre. [Minería de vetas](04-crafting-loot-and-trade.md#minería-de-vetas)                                                                                             |
| `<namespace>/carries/*.json`                 | Bloques y mobs que un jugador agachado recoge y vuelve a dejar. [Transporte](04-crafting-loot-and-trade.md#transporte)                                                                                                                                      |
| `<namespace>/breeding/*.json`                | Alimentos que crían y atraen a los animales. [Alimentos de cría](05-creatures-and-hazards.md#alimentos-de-cría)                                                                                                                                             |
| `<namespace>/mob_drops/*.json`               | Ítems quitados o añadidos a lo que sueltan las criaturas con nombre. [Botín de mobs](04-crafting-loot-and-trade.md#botín-de-mobs)                                                                                                                           |
| `<namespace>/player_loot/*.json`             | Una tabla de botín que se sortea cuando muere un jugador. [Botín de jugadores](04-crafting-loot-and-trade.md#botín-de-jugadores)                                                                                                                            |
| `<namespace>/soulbound/*.json`               | Objetos que se quedan con el jugador al morir. [Objetos ligados al alma](04-crafting-loot-and-trade.md#objetos-ligados-al-alma)                                                                                                                             |
| `<namespace>/diets/*.json`                   | Reglas que hacen que una comida repetida alimente menos y una dieta variada alimente más. [Variedad de comida](04-crafting-loot-and-trade.md#variedad-de-comida)                                                                                            |
| `<namespace>/columns/*.json`                 | Hileras de bloques que caen y se rompen juntas sobre el bloque que rompe el jugador. [Columnas que caen](04-crafting-loot-and-trade.md#columnas-que-caen)                                                                                                   |
| `<namespace>/leaf_decay/*.json`              | Las hojas cerca de un bloque cambiado decaen en poco tiempo. [Caída de hojas](04-crafting-loot-and-trade.md#caída-de-hojas)                                                                                                                                 |
| `<namespace>/tree_growth/*.json`             | Los brotes vanilla y de otros mods hacen crecer sus árboles unos pocos bloques cada vez. [Reglas de crecimiento de árboles](04-crafting-loot-and-trade.md#reglas-de-crecimiento-de-árboles)                                                                 |
| `<namespace>/flower_spreads/*.json`          | Flores extra colocadas alrededor de la hierba u otro bloque cuando se usa polvo de hueso sobre él. [Propagación de flores](04-crafting-loot-and-trade.md#propagación-de-flores)                                                                             |
| `<namespace>/paired_doors/*.json`            | Una puerta junto a su vecina en espejo se abre y cierra con ella. [Puertas emparejadas](04-crafting-loot-and-trade.md#puertas-emparejadas)                                                                                                                  |
| `<namespace>/piston_conversions/*.json`      | Bloques que se convierten en otro bloque cuando un pistón los empuja. [Conversiones de pistón](04-crafting-loot-and-trade.md#conversiones-de-pistón)                                                                                                        |
| `<namespace>/item_in_fluid/*.json`           | Ítems soltados que se convierten en otro ítem tras quedar en un fluido. [Conversiones de ítems en el mundo](04-crafting-loot-and-trade.md#conversiones-de-ítems-en-el-mundo)                                                                                |
| `<namespace>/burn_conversions/*.json`        | Ítems soltados que se convierten en otro ítem cuando arden. [Conversiones de ítems en el mundo](04-crafting-loot-and-trade.md#conversiones-de-ítems-en-el-mundo)                                                                                            |
| `<namespace>/dispenser_behaviors/*.json`     | Qué hace un dispensador con un ítem. [Comportamientos del dispensador](04-crafting-loot-and-trade.md#comportamientos-del-dispensador)                                                                                                                       |
| `<namespace>/explosion_conversions/*.json`   | Bloques e ítems soltados que una explosión convierte en otra cosa. [Conversiones por explosión](04-crafting-loot-and-trade.md#conversiones-por-explosión)                                                                                                   |
| `<namespace>/wandering_traders/*.json`       | Intercambios añadidos o quitados al comerciante errante. [Comerciante errante](04-crafting-loot-and-trade.md#comerciante-errante)                                                                                                                           |
| `<namespace>/compostables/*.json`            | Ítems que toma un compostador y la probabilidad de que cada uno suba su nivel. [Compostables](03-blocks-and-items-2.md#compostables)                                                                                                                        |
| `<namespace>/grass_seeds/*.json`             | Las semillas que puede soltar la hierba al romperse. [Semillas de hierba](03-blocks-and-items-2.md#semillas-de-hierba)                                                                                                                                      |
| `<namespace>/advancements/*.json`            | Logros. [Qué puedes sobrescribir](02-how-packs-work.md#qué-puedes-sobrescribir)                                                                                                                                                                             |
| `<namespace>/functions/*.mcfunction`         | Archivos de función. [Qué puedes sobrescribir](02-how-packs-work.md#qué-puedes-sobrescribir)                                                                                                                                                                |
| `<namespace>/tags/<kind>/*.json`             | Etiquetas, en el formato propio del juego. [Materiales, pestañas, sonidos, etiquetas](03-blocks-and-items-2.md#materiales-pestañas-sonidos-etiquetas)                                                                                                       |
| `<namespace>/registry_remap/*.json`          | Nombres antiguos asignados a nombres nuevos. [Renombrados de registro](02-how-packs-work.md#renombrados-de-registro)                                                                                                                                        |

Bajo `assets/`:

| Ruta                                                                                            | Qué contiene                                                                                                                                 |
| ----------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `<namespace>/models/`, `<namespace>/blockstates/`, `<namespace>/textures/`, `<namespace>/lang/` | Las carpetas de assets habituales. [Modelos, blockstates y texturas](03-blocks-and-items-1.md#modelos-blockstates-y-texturas)                |
| `<namespace>/langgates/<name>/`                                                                 | Entradas de idioma que se cargan solo mientras se cumple una condición. [Puertas de idioma](04-crafting-loot-and-trade.md#puertas-de-idioma) |
| `<namespace>/sounds.json`                                                                       | El índice de sonidos que lee el juego, junto a las definiciones de `sounds/` bajo `data/`                                                    |
| `<namespace>/texts/*.txt`                                                                       | Archivos de texto plano, usados por la introducción al mundo. [Introducción al mundo](08-game-modes.md#introducción-al-mundo)                |

**1.21.1** nombra las carpetas de datos de vanilla en singular: `loot_table/`, `recipe/`, `advancement/`, `function/`, `structure/`, `tags/item/`, `tags/block/`. Un pack puede usar cualquiera de las dos grafías ahí; los nombres en plural de arriba se leen como sus gemelos en singular, de modo que un mismo pack sirve para ambas versiones.

## Cómo leer las tablas

*primeros pasos*

Todos los archivos son JSON estándar. Una entrada de worldgen representativa:

```json
{
  "blocks": [
    { "block": "minecraft:magenta_wool", "weight": 80 },
    { "block": "mypack:ruby_ore", "weight": 20 }
  ],
  "size": { "min": 4, "max": 12 },
  "attempts": 12,
  "maxTemperature": 0.5,
  "sparse": true,
  "replace": ["minecraft:stone", "minecraft:andesite"],
  "dimensions": ["minecraft:overworld", "minecraft:the_nether"]
}
```

Las tablas de claves de este documento indican si una clave es obligatoria, qué contiene y cuál es el valor por defecto cuando se omite. Los valores no reconocidos se anotan en el registro y se sustituyen por el valor por defecto; no hacen que el juego se cierre. Tipos de valor usados en todo el documento:

| Cuando una tabla dice                                   | Escribes                                                                                                                                                                                   |
| ------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| entero                                                  | `8`                                                                                                                                                                                        |
| entero, ticks                                           | `100` (20 ticks = 1 segundo)                                                                                                                                                               |
| entero o rango                                          | `8`, o `{ "min": 4, "max": 12 }` para elegir al azar entre ambos                                                                                                                           |
| 0 a 15, 1 a 100 y similares                             | un entero dentro de esos límites                                                                                                                                                           |
| decimal                                                 | `0.5`                                                                                                                                                                                      |
| booleano                                                | `true` o `false`                                                                                                                                                                           |
| cadena                                                  | `"palabras entre comillas"`                                                                                                                                                                |
| nombre de bloque, nombre de ítem                        | `"minecraft:stone"`. Un estado de bloque es el nombre con `properties` al lado: `{ "block": "minecraft:oak_log", "properties": { "axis": "x" } }`                                          |
| `namespace:name`                                        | `"mypack:ruby_ore"`                                                                                                                                                                        |
| nombre de bioma, nombre de sonido, nombre de pestaña    | la misma forma `namespace:name` entre comillas                                                                                                                                             |
| id de dimensión                                         | `"minecraft:overworld"`, `"minecraft:the_nether"`, `"minecraft:the_end"` o la propia `"mypack:verdant"` de un pack. Los números `0`, `-1` y `1` de 1.12.2 se siguen tomando como esas tres |
| color hexadecimal                                       | seis dígitos hexadecimales, `"A0C8FF"`, `#` opcional                                                                                                                                       |
| ruta de textura                                         | `"mypack:block/ruby_ore"`                                                                                                                                                                  |
| lista de enteros                                        | `[4, 12]`                                                                                                                                                                                  |
| lista de nombres de bloque                              | `["minecraft:stone", "minecraft:andesite"]`                                                                                                                                                |
| lista de nombres de bioma                               | `["minecraft:windswept_hills", "mypack:ruby_hills"]`                                                                                                                                       |
| lista de tipos de bioma                                 | `["mountain", "forest"]`, las palabras de tipo que figuran en [Listas de valores](11-reference.md#listas-de-valores), cada una equivalente a una etiqueta de bioma                         |
| lista de ids de mod o espacios de nombres de pack       | `["quark", "mypack"]`                                                                                                                                                                      |
| lista de objetos                                        | `[{ "potion": "minecraft:strength", "amplifier": 1 }]`, con las claves según la tabla propia de ese objeto                                                                                 |
| objeto                                                  | `{ "type": "cluster" }`, con las claves según su propia tabla                                                                                                                              |
| objeto de rol a bioma, de nombre de variante a variante | las claves son lo primero y los valores lo segundo: `{ "ocean": "mypack:ruby_ocean" }`                                                                                                     |

La mayoría de las definiciones aceptan también `requires`, una lista de ids de mod o espacios de nombres de pack que deben estar presentes; si no, el archivo se omite.

## La única regla

*primeros pasos*

Abre el jar, busca el archivo que quieres cambiar y copia su ruta desde `assets` o `data` en adelante:

```
assets/minecraft/textures/block/iron_ore.png                 (in the Minecraft jar)
rdploader/assets/minecraft/textures/block/iron_ore.png       (your override)

data/minecraft/loot_tables/blocks/iron_ore.json              (in the Minecraft jar)
rdploader/data/minecraft/loot_tables/blocks/iron_ore.json    (your override)
```

La ruta posterior a `assets` o `data` es siempre idéntica a la ruta dentro del jar. Nada se renombra ni se mueve.

## Organizar los packs

*primeros pasos*

Los archivos sueltos funcionan bajo `rdploader/assets/<namespace>/` y `rdploader/data/<namespace>/`. Agruparlos también funciona, en un zip. Una carpeta dentro de `rdploader` nunca es un pack: se omite con una advertencia en el registro, así que comprime un pack en zip antes de ponerlo ahí. Al comprimir, selecciona el contenido y comprime eso, no la carpeta que lo contiene: un zip cuyo nivel superior es una carpeta que envuelve `assets` o `data` se omite, y el registro lo indica.

```
rdploader/assets/minecraft/textures/block/iron_ore.png
rdploader/MyTextures.zip
```

**Packs en la carpeta equivocada.** Al arrancar, antes de leer `rdploader`, RDPL revisa la carpeta `resourcepacks` del juego y la carpeta `datapacks` de cada mundo (en un servidor dedicado, el mundo que nombra `level-name`) y mueve a `rdploader` todo zip de pack RDPL que encuentre. Un zip es un pack RDPL cuando contiene archivos de definición de RDPL, como `data/<namespace>/blocks/` o, en un pack de 1.12.2, `assets/<namespace>/blocks/`. Un pack de recursos o de datos normal se queda donde está. Un zip cuyo nombre ya existe en `rdploader` se deja en su sitio, y también un pack RDPL dentro de una carpeta; ambos casos generan una advertencia. Cada movimiento se escribe en `logs/rdpl.log`. El juego retira por sí solo el pack movido de la lista de packs de recursos o de los packs de datos del mundo, y RDPL lo carga desde `rdploader` a partir de entonces.

**Prioridad.** Cuando dos packs contienen el mismo archivo, antepón a los nombres `RDPL` y un número; los números más altos se cargan después y ganan:

```
rdploader/RDPL0 BaseTextures.zip
rdploader/RDPL1 SeasonalTextures.zip
rdploader/RDPL9 ModFixes.zip
```

No distingue mayúsculas de minúsculas; un espacio, guion o guion bajo tras el número es opcional; el prefijo se oculta del nombre mostrado. Un pack sin prefijo se carga primero y pierde frente a cualquier pack numerado. La prioridad también ordena las entradas de worldgen, lo que importa cuando un pack coloca bloques que otro sustituye.

**Dentro de un mismo pack.** Los espacios de nombres se cargan en orden alfabético; dentro de cada uno, primero los archivos de la carpeta de versión, después los del resto del pack y por último los que RDPL convierte de un pack hecho para otra versión del juego, ordenados por ruta. Dos archivos nunca comparten ruta, así que la mayoría del contenido no puede chocar dentro de un mismo pack. Lo que se nombra dentro del archivo sí puede: los equipos y los objetivos de puntuación conservan la primera definición y registran un error, mientras que los dados, los mazos, las reglas del juego, las reglas de cosecha, los ajustes de Blast Plaster y los renombrados de registro conservan la última. Un juego se nombra solo por su ruta, así que la misma ruta en dos espacios de nombres conserva la primera.

**Desactiva un pack** añadiendo `.disabled` a su nombre.

**Un zip para todas las versiones.** Un zip puede llevar una carpeta `versions/<version>/` por cada versión de Minecraft a la que sirve: `versions/1.12.2/`, `versions/1.20.1/`, `versions/1.21.1/` y, en 26.x, la versión exacta que ejecuta: `versions/26.1.2/`, `versions/26.2/`, `versions/26.3/` o `versions/26.4.1/`. Cada una está organizada como la raíz de un pack para esa versión, `pack.mcmeta` incluido. Un archivo bajo la carpeta de la versión en ejecución se lee en lugar del archivo de la raíz que sustituye, en la ruta que lee esta versión: en 1.20.1, `assets/mypack/blocks/ruby_ore.json` de una raíz 1.12.2 se sustituye por `versions/1.20.1/data/mypack/blocks/ruby_ore.json`, y su `assets/mypack/textures/blocks/ruby_ore.png` por `versions/1.20.1/assets/mypack/textures/block/ruby_ore.png`; en 1.21.1 y 26.x, las carpetas de datos de vanilla usan nombres en singular, así que un archivo `recipes/` en la raíz se sustituye por uno bajo `recipe/`. La raíz es común a todas las versiones, y la carpeta de otra versión nunca se lee. Una vez que existe la carpeta de la versión en ejecución, ya la haya escrito la conversión o el autor del pack, la raíz deja de convertirse: los archivos de la raíz que esta versión lee tal cual, como los sonidos, siguen cargándose, y todo archivo de la raíz escrito para otra versión que habría que mover o reescribir se omite, así que su sustituto va en la carpeta de la versión. Pon en la raíz lo que todas las versiones leen igual y en una carpeta de versión solo lo que difiere, y un solo zip se carga en las cuatro.

**Los packs se convierten entre versiones.** Al cargar un pack escrito para otra línea, se convierte la primera vez, de la misma manera, escribiendo lo que cambió en su propia carpeta `versions/<version>/` como se ha descrito; esto ocurre automáticamente al cargar, incluida la carga que desencadena un `/rdpl reload` o `/rdplserver reload`, nunca mediante un comando propio. Cada pareja de versiones se convierte en ambos sentidos, de modo que un pack de 1.12.2, 1.20.1, 1.21.1 o 26.x se carga en cualquiera de las otras. Un pack de 26.3 se carga también en todas las líneas, leído con el formato de 26.2 en las más antiguas, y un pack más antiguo se carga en 26.3. Un pack de 26.4.1 se carga también en todas las líneas, leído con el formato de 26.3 en las más antiguas, y un pack más antiguo se carga en 26.4.1. Lo que un lado tiene y el otro no puede contener se descarta, y el registro nombra cada descarte: al bajar desde 26.3, entre otras cosas, las funciones de densidad de depuración, la exclusión de acuíferos y el nivel de superficie propios de un pack, y los comandos que 26.2 no tiene; al subir a 26.3, la `depth` y el `offset` de un objetivo de aparición y las claves de vetas de mineral del enrutador de ruido; al bajar desde 26.4.1, entre otras cosas, la prueba `saddle` de un predicado de entidad, el ancho de un tronco y el componente de comportamiento de dispensador; al subir a 26.4.1, la temperatura y el tamaño de la densidad de un fluido. [Claves que no se mantuvieron](11-reference.md#claves-que-no-se-mantuvieron) las enumera todas.

Un `pack.mcmeta` en la raíz del zip es bienvenido pero no necesario: el mod presenta cada pack al juego bajo una entrada propia, con el formato de pack que el juego espera, de modo que un pack nunca queda obsoleto por un número de formato. Pon un `pack.png` a su lado para dar un icono a la entrada de la carpeta. Sin él, la entrada muestra el icono de RDPL.

### Carpetas entre paréntesis

```
assets/mypack/blocks/(ores)/ruby_ore.json    registers mypack:ruby_ore
assets/mypack/textures/(ores)/ruby.png       is found as textures/ruby.png
```

Una carpeta entre paréntesis ordena los archivos sin cambiar sus ids. Se omite de la ruta del id o de búsqueda en cualquier ruta por debajo de `assets/` o `data/` y también por encima del namespace.

| Caso                                   | Qué ocurre                                                                                                                                                                                                                              |
| -------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `(ores)`                               | Se omite de la ruta                                                                                                                                                                                                                     |
| `(ores`, `a(b)`, `()`, `(a)(b)`        | Una carpeta normal que se queda en la ruta, con una advertencia en el log; los ids que no admiten paréntesis descartan el archivo                                                                                                       |
| Un archivo llamado `(ruby).json`       | Solo cuentan las carpetas, así que el nombre se conserva                                                                                                                                                                                |
| Dos archivos que caen en la misma ruta | Se registra un error y se conserva el primero. Los archivos se ordenan por la ruta escrita, y `(` va antes que cifras, letras, `_`, `-` y `.`, así que `blocks/(ores)/x.json` tiene prioridad sobre `blocks/x.json` y `(a)` sobre `(b)` |
| Un pack sin `pack_format`              | Su formato se lee de los nombres de las carpetas, así que las carpetas que muestran su formato van sin paréntesis                                                                                                                       |

## Packs de recursos: quién gana

*primeros pasos*

Por defecto, los archivos de RDPL quedan por encima de los packs de recursos que selecciona un jugador, de modo que un pack de recursos no puede sobrescribirlos. Añade `O` o `N` tras el prefijo `RDPL` para decidirlo pack por pack:

```
rdploader/RDPLO Branding        always wins; resource packs cannot touch it
rdploader/RDPLN BaseTextures    a resource pack can override it
rdploader/RDPL1O Seasonal       priority and override combined
```

Los packs sin letra siguen la opción de configuración `overrideResourcePacks`. `/rdpl list` marca los packs que sobrescriben. La letra debe cerrar el prefijo (seguida de un espacio, guion, guion bajo o nada), así que `RDPLOverhaul` es un pack llamado `Overhaul`, no un indicador `O`.

Los mismos niveles valen para los packs de datos. Un pack marcado con `N` queda por debajo de los packs de datos que un mundo lleva en su propia carpeta `datapacks`, y uno marcado con `O` queda por encima.

### La lista de packs

Un archivo en `assets/<namespace>/packlist/` decide cómo trata la lista de packs de recursos del juego a cada pack de recursos del cliente, incluidos los de RDPL. Sin archivo, la lista se comporta como siempre.

```json
{
  "defaultPacks": ["Faithful.zip"],
  "reloadFailures": 2,
  "packs": {
    "Faithful.zip": { "title": "Faithful", "description": "Shipped with this pack", "compatible": true, "position": "bottom" },
    "Branding.zip": { "hidden": true },
    "Core.zip": { "required": true, "fixedPosition": true, "position": "top" },
    "RDPL": { "title": "My Pack Content" }
  }
}
```

Un pack se nombra por su id: el nombre del archivo en `resourcepacks`, con o sin `file/`; después `RDPL` y `RDPL (overriding)` para los de RDPL, y `vanilla` para el del juego. Los packs se combinan en el orden de los packs, así que un pack posterior gana por clave y por id, y un `defaultPacks` posterior reemplaza por completo al anterior. Los cambios se aplican al siguiente inicio del juego.

| Clave de archivo | Tipo   | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ---------------- | ------ | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `defaultPacks`   | lista  | vacío       | Packs activados la primera vez que el juego arranca sin nada seleccionado. RDPL recuerda en `rdploader/config/packlist.seen` que ya lo ha comprobado.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `reloadFailures` | número | 0           | Tras este número de recargas de recursos fallidas en una sesión, la selección pasa a ser `defaultPacks` en lugar de nada. 0 mantiene el comportamiento del juego. En la 26.1.2, un pack cuyo shader principal no compila hace que el cliente se cierre al arrancar, antes de que pueda actuar ningún respaldo; es un fallo de vanilla que la 26.2 corrigió. Elegir ese pack en la pantalla lo recupera en todas las versiones. Si también fallan los packs que se conservan tras una recarga fallida, las reglas que los mantienen activos se detienen durante esa sesión y el juego termina en la pantalla de título sin ningún pack roto; las recargas fallidas se repiten en cada reinicio mientras el pack siga siendo obligatorio. |
| `packs`          | objeto | vacío       | Ajustes por id de pack, más abajo.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |

| Clave de pack   | Tipo                    | Por defecto | Qué hace                                                                                                                                                                                                             |
| --------------- | ----------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `title`         | texto o clave de idioma | -           | Reemplaza el nombre que muestra la lista.                                                                                                                                                                            |
| `description`   | texto o clave de idioma | -           | Reemplaza la descripción que muestra la lista.                                                                                                                                                                       |
| `compatible`    | true o false            | `false`     | `true`: Sin aviso de incompatibilidad, y el juego nunca quita el pack de la selección por su formato. `false`: Aparece el aviso de incompatibilidad, y el juego puede quitar el pack de la selección por su formato. |
| `hidden`        | true o false            | `false`     | `true`: El pack queda activado y no aparece en la lista. Esto también lo hace obligatorio. `false`: El pack aparece en la lista y se puede activar o desactivar.                                                     |
| `required`      | true o false            | `false`     | `true`: El pack siempre está activado y no se puede desactivar. `false`: El pack se puede activar o desactivar.                                                                                                      |
| `position`      | `top` o `bottom`        | -           | Dónde cae el pack al activarlo. Con `fixedPosition`, donde se queda.                                                                                                                                                 |
| `fixedPosition` | true o false            | `false`     | `true`: El pack no se puede mover ni saltar. Esto también lo hace obligatorio, ya que el juego no guarda ningún pack fijo. `false`: El pack se puede mover y saltar como cualquier otro.                             |

Los packs propios de RDPL y los del juego siempre quedan activados; `required: false` no desactiva ninguno. En 1.12.2, `vanilla` solo admite `title`, `description` y `hidden`, porque el pack del juego no es una opción de la lista allí. El lugar de los packs propios de RDPL lo deciden solo los niveles `N` y `O`, así que `position` en `RDPL` o `RDPL (overriding)` no hace nada y se registra como error.

---

[Contenido](../../HOWTO.md#español) · [← Anterior](00-resource-data-pack-loader.md) · [Siguiente →](02-how-packs-work.md)
