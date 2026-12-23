[Contenido](../../HOWTO.md#español) · [Siguiente →](01-getting-started.md)

# Resource Data Pack Loader

**Una carpeta que sobrescribe todo lo que aporta Minecraft o un mod, define contenido nuevo desde JSON y controla qué se genera, en cualquier mundo, en clientes y servidores, sin nada que los jugadores tengan que activar.**

Quince ejemplos funcionales. Suelta cualquiera de ellos directamente en `rdploader` y fíjate en cómo está escrito cada archivo.

- [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip) cubre la mayoría de las funciones, bloques, ítems, biomas, una dimensión, una plantilla de mundo y todas las formas de worldgen.
- [RDPLExampleOrePackVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleOrePackVoid.zip) convierte el Overworld en un vacío con worldgen suspendido en el aire, una forma por franja de altura, de modo que cada una se ve bien por separado.
- [RDPLExampleVeinShapes.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapes.zip) coloca tres vetas de mineral en un Overworld corriente, una por patrón de veta (simple, con bandas y en tubo), cada una con niveles rico, normal y pobre y unos bloques marcadores en la superficie encima para prospectar.
- [RDPLExampleVeinShapesVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapesVoid.zip) suspende los mismos tres patrones de veta en un vacío, para que cada forma se vea entera.
- [RDPLExampleDeepWorld.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleDeepWorld.zip) convierte el Overworld en un mundo Rubic con 256 bloques de mundo generado por debajo del de vanilla y 128 por encima: la mezcla de piedra profunda, cuevas de ruido modernas, barrancos, vetas de mineral con bandas, tres regiones de cuevas por las que descender e islas flotantes en lo alto talladas por el mismo ruido.
- [RDPLExampleContainers.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleContainers.zip) añade bloques e ítems de mano que guardan un inventario, en todos los tamaños desde tres ranuras hasta el máximo permitido, con una tabla de botín, el modelo del cofre teñido a partir de la hoja de vanilla, todas las texturas dibujadas como mapas de píxeles y dos bolsas que se pueden llevar puestas en Baubles.
- [RDPLExampleMegaCity32.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity32.zip) crea un mundo superplano con una única aldea deliberadamente enorme, crecida hasta mil parcelas y fijada en el origen, con las calles vestidas de carreteras de hormigón, aceras, centros discontinuos y farolas, alcantarillas bajo las calles, dos líneas de metro con sus estaciones debajo y un ferrocarril que cruza la ciudad, y los edificios compuestos a partir de mapas de estructuras en cuatro tamaños y tres fachadas en lugar de casas de vanilla.
- [RDPLExampleMegaCity64.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity64.zip) es esa misma ciudad en un mundo Rubic con el techo a 512 y las nubes elevadas a 384, de modo que las torres se alzan 256 bloques sobre la calle, y cada distrito sortea una profundidad de bloque de 16, 32 o 64 para que una cuadrícula gruesa se mezcle con una fina. La ciudad no tiene fin: cada distrito del mundo es una ciudad por sí solo, y las calles siguen vayas adonde vayas.
- [RDPLExampleCityCustomMap.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleCityCustomMap.zip) dibuja esa misma ciudad a partir de un mapa de ciudad en lugar de sortearla: una cuadrícula de caracteres a 48 bloques por celda, con una paleta que nombra calles, plazas, callejones y selecciones ponderadas de edificios, de modo que el plano de bloques se traza a mano.
- [MCTKamikazeDemo.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/MCTKamikazeDemo.zip) enfrenta a cuatro facciones en una arena de lecho de roca bajo una noche permanente: cada bando es un equipo real del marcador de vanilla al que se unen sus mobs al aparecer, un bando puntúa por cada mob de otro bando que mata, una ronda termina con una tarjeta a los dos minutos y tres rondas forman una partida.
- [RDPLExampleRaid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleRaid.zip) crea un mundo plano alrededor de una aldea cuyo pozo es un pabellón con campana y le da al jugador un Mal presagio al unirse: cinco oleadas de illagers de vanilla, una bruja y los propios Saqueadores, Capitanes de asalto, Lanzahachas y Devastadores del pack, el presagio y Héroe de la aldea como efectos propios del pack con iconos de mapas de píxeles, una bebida que devuelve el presagio y las funciones que ponen fin al asalto.
- [RDPLExampleGalacticraft.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGalacticraft.zip) requiere Galacticraft y coloca un sistema estelar propio en el mapa estelar, con un planeta al que se llega en un cohete de nivel 2 que tiene su propio cielo, gravedad, duración del día, clima y atmósfera, un planeta para contemplar pero en el que nunca se puede aterrizar y, con GalaxySpace, un planeta de hielo alrededor de Tau Ceti.
- [RDPLExampleGameHall.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGameHall.zip) convierte un mundo plano en una sala de juegos: dados ponderados del pack, una baraja de mobs que se baraja sola y una baraja de la fortuna que queda vacía hasta que se baraja, un Cubilete que tira 2d6 con un clic derecho, un Duelo de dados por turnos contra la Casa que resuelve un empate con un sorteo, y ajedrez y damas jugados con mobs contra el ordenador.
- [RDPLExampleColony.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleColony.zip) construye solo un patio de trabajo al cerrar la introducción y pone a aldeanos a hacer todo tipo de órdenes de trabajo: un minero cuyo alcance crece con su pico, un leñador que se queda lo que tala, un granjero que mantiene una reserva fija de trigo y un porteador que acarrea roca, cada orden abierta con un cartel, una herramienta, una contratación o un cofre de reservas.
- [RDPLExampleScripts.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleScripts.zip) muestra todas las formas de script en un pequeño santuario: entradas de evento con scripts en línea y en archivo para los seis eventos, cada filtro, `every`, eventos que un script cancela, dos objetos que ejecutan un script al usarlos, y casi todo lo que alcanza `rdpl`, desde datos guardados y etapas hasta puntuaciones, cartas y una estructura.
---

## Contenido

**Primeros pasos**
- [Qué es](01-getting-started.md#qué-es)
- [Dónde van los archivos](01-getting-started.md#dónde-van-los-archivos)
- [Cómo leer las tablas](01-getting-started.md#cómo-leer-las-tablas)
- [La única regla](01-getting-started.md#la-única-regla)
- [Organizar los packs](01-getting-started.md#organizar-los-packs)
  - [Carpetas entre paréntesis](01-getting-started.md#carpetas-entre-paréntesis)
- [Packs de recursos: quién gana](01-getting-started.md#packs-de-recursos-quién-gana)
  - [La lista de packs](01-getting-started.md#la-lista-de-packs)

**Cómo funcionan los packs**
- [Cómo funcionan las definiciones](02-how-packs-work.md#cómo-funcionan-las-definiciones)
- [Qué puedes sobrescribir](02-how-packs-work.md#qué-puedes-sobrescribir)
- [Packs del lado del servidor](02-how-packs-work.md#packs-del-lado-del-servidor)
- [Renombrados de registro](02-how-packs-work.md#renombrados-de-registro)
- [API de mods](02-how-packs-work.md#api-de-mods)
- [Packs escritos para 1.20.1, 1.21.1 y 26.x](02-how-packs-work.md#packs-escritos-para-1201-1211-y-26x)

**Bloques e ítems**
- [Bloques](03-blocks-and-items-1.md#bloques)
- [Plantas altas](03-blocks-and-items-1.md#plantas-altas)
- [Contenedores](03-blocks-and-items-1.md#contenedores)
- [Campanas](03-blocks-and-items-1.md#campanas)
- [Pasajes](03-blocks-and-items-1.md#pasajes)
- [Modelos, blockstates y texturas](03-blocks-and-items-1.md#modelos-blockstates-y-texturas)
- [Blockstates por tipo](03-blocks-and-items-1.md#blockstates-por-tipo)
- [Hacer que vanilla trate bien tu bloque](03-blocks-and-items-1.md#hacer-que-vanilla-trate-bien-tu-bloque)
- [Ítems](03-blocks-and-items-2.md#ítems)
  - [Ítems derivados](03-blocks-and-items-2.md#ítems-derivados)
- [Fuegos artificiales](03-blocks-and-items-2.md#fuegos-artificiales)
- [Fluidos](03-blocks-and-items-2.md#fluidos)
- [Materiales, pestañas, sonidos, diccionario de minerales](03-blocks-and-items-2.md#materiales-pestañas-sonidos-diccionario-de-minerales)
- [Sobrescritura de propiedades](03-blocks-and-items-2.md#sobrescritura-de-propiedades)
- [Grupos de dureza](03-blocks-and-items-2.md#grupos-de-dureza)
- [Semillas de hierba](03-blocks-and-items-2.md#semillas-de-hierba)

**Fabricación, botín y comercio**
- [Bloques e ítems desactivados](04-crafting-loot-and-trade.md#bloques-e-ítems-desactivados)
- [Bloqueos de ítems](04-crafting-loot-and-trade.md#bloqueos-de-ítems)
- [Pesos de ítems](04-crafting-loot-and-trade.md#pesos-de-ítems)
- [Recetas de horno y combustibles](04-crafting-loot-and-trade.md#recetas-de-horno-y-combustibles)
- [Eliminación de recetas](04-crafting-loot-and-trade.md#eliminación-de-recetas)
- [Intercambio de recetas](04-crafting-loot-and-trade.md#intercambio-de-recetas)
- [Recetas de máquina](04-crafting-loot-and-trade.md#recetas-de-máquina)
- [Bloqueos de recetas](04-crafting-loot-and-trade.md#bloqueos-de-recetas)
- [Reglas de fabricación](04-crafting-loot-and-trade.md#reglas-de-fabricación)
- [Generadores](04-crafting-loot-and-trade.md#generadores)
- [Descripciones emergentes](04-crafting-loot-and-trade.md#descripciones-emergentes)
- [Puertas de idioma](04-crafting-loot-and-trade.md#puertas-de-idioma)
- [Pociones, tipos de poción y elaboración](04-crafting-loot-and-trade.md#pociones-tipos-de-poción-y-elaboración)
- [Encantamientos](04-crafting-loot-and-trade.md#encantamientos)
- [Trabajo en el yunque](04-crafting-loot-and-trade.md#trabajo-en-el-yunque)
- [Afijos y engastes](04-crafting-loot-and-trade.md#afijos-y-engastes)
- [Mesa de encantamientos](04-crafting-loot-and-trade.md#mesa-de-encantamientos)
- [Dormir](04-crafting-loot-and-trade.md#dormir)
- [Drops de bloques](04-crafting-loot-and-trade.md#drops-de-bloques)
- [Alimentos de cría](04-crafting-loot-and-trade.md#alimentos-de-cría)
- [Cosecha con clic derecho](04-crafting-loot-and-trade.md#cosecha-con-clic-derecho)
- [Minería de vetas](04-crafting-loot-and-trade.md#minería-de-vetas)
- [Columnas que caen](04-crafting-loot-and-trade.md#columnas-que-caen)
- [Caída de hojas](04-crafting-loot-and-trade.md#caída-de-hojas)
- [Reglas de crecimiento de árboles](04-crafting-loot-and-trade.md#reglas-de-crecimiento-de-árboles)
- [Propagación de flores](04-crafting-loot-and-trade.md#propagación-de-flores)
- [Transporte](04-crafting-loot-and-trade.md#transporte)
- [Puertas emparejadas](04-crafting-loot-and-trade.md#puertas-emparejadas)
- [Comportamientos del dispensador](04-crafting-loot-and-trade.md#comportamientos-del-dispensador)
- [Conversiones de pistón](04-crafting-loot-and-trade.md#conversiones-de-pistón)
- [Conversiones de ítems en el mundo](04-crafting-loot-and-trade.md#conversiones-de-ítems-en-el-mundo)
- [Conversiones por explosión](04-crafting-loot-and-trade.md#conversiones-por-explosión)
- [Inyecciones de botín](04-crafting-loot-and-trade.md#inyecciones-de-botín)
- [Eliminaciones de botín](04-crafting-loot-and-trade.md#eliminaciones-de-botín)
- [Nombres modernos de tablas de botín](04-crafting-loot-and-trade.md#nombres-modernos-de-tablas-de-botín)
- [Drops de mobs](04-crafting-loot-and-trade.md#drops-de-mobs)
- [Botín de jugadores](04-crafting-loot-and-trade.md#botín-de-jugadores)
- [Objetos ligados al alma](04-crafting-loot-and-trade.md#objetos-ligados-al-alma)
- [Variedad de comida](04-crafting-loot-and-trade.md#variedad-de-comida)
- [Aldeanos y comercio](04-crafting-loot-and-trade.md#aldeanos-y-comercio)

**Criaturas y peligros**
- [Variantes de entidades](05-creatures-and-hazards-1.md#variantes-de-entidades)
- [Cambiar un mob existente](05-creatures-and-hazards-1.md#cambiar-un-mob-existente)
- [Tipos de entidades](05-creatures-and-hazards-1.md#tipos-de-entidades)
- [Rangos de mobs](05-creatures-and-hazards-1.md#rangos-de-mobs)
- [Recompensas de salud máxima](05-creatures-and-hazards-1.md#recompensas-de-salud-máxima)
- [Órdenes de trabajo](05-creatures-and-hazards-2.md#órdenes-de-trabajo)
- [Exposiciones](05-creatures-and-hazards-2.md#exposiciones)

**El mundo**
- [Plantillas de mundo](06-the-world-1.md#plantillas-de-mundo)
- [Reglas del juego](06-the-world-1.md#reglas-del-juego)
- [Biomas](06-the-world-1.md#biomas)
- [Dimensiones](06-the-world-1.md#dimensiones)
- [Cuerpos de Galacticraft](06-the-world-1.md#cuerpos-de-galacticraft)
- [Portales y puertas](06-the-world-2.md#portales-y-puertas)
- [Mundos Rubic](06-the-world-2.md#mundos-rubic)
- [El mundo profundo](06-the-world-2.md#el-mundo-profundo)
- [Regiones de cuevas](06-the-world-2.md#regiones-de-cuevas)

**Generación del mundo**
- [Entradas de worldgen](07-generating-the-world.md#entradas-de-worldgen)
- [Formas](07-generating-the-world.md#formas)
- [Dispersiones](07-generating-the-world.md#dispersiones)
- [Mapas de estructuras](07-generating-the-world.md#mapas-de-estructuras)
- [Estructuras que reaparecen](07-generating-the-world.md#estructuras-que-reaparecen)
- [Mazmorras procedurales](07-generating-the-world.md#mazmorras-procedurales)
- [Parcelas de aldea](07-generating-the-world.md#parcelas-de-aldea)
- [Mapas de trazado de ciudades](07-generating-the-world.md#mapas-de-trazado-de-ciudades)
- [Ciudad continua](07-generating-the-world.md#ciudad-continua)
- [Retrogen](07-generating-the-world.md#retrogen)
- [Pregeneración](07-generating-the-world.md#pregeneración)

**Modos de juego**
- [Introducción al mundo](08-game-modes.md#introducción-al-mundo)
- [Equipos](08-game-modes.md#equipos)
- [Puntuación](08-game-modes.md#puntuación)
- [Asaltos](08-game-modes.md#asaltos)
- [Tarjetas](08-game-modes.md#tarjetas)
- [Diálogos](08-game-modes.md#diálogos)
- [Dados y mazos](08-game-modes.md#dados-y-mazos)
- [Juegos de tablero](08-game-modes.md#juegos-de-tablero)

**Control**
- [Scripts](09-control-1.md#scripts)
- [La capa de control](09-control-1.md#la-capa-de-control)
- [Qué hace cada grupo](09-control-2.md#qué-hace-cada-grupo)

**Otros mods**
- [Universal Tweaks](10-other-mods.md#universal-tweaks)
- [Mo' Villages](10-other-mods.md#mo-villages)
- [CoFH World](10-other-mods.md#cofh-world)
- [Lost Cities](10-other-mods.md#lost-cities)
- [Integración con Blast Plaster](10-other-mods.md#integración-con-blast-plaster)
- [Materiales de Tinkers' Construct](10-other-mods.md#materiales-de-tinkers-construct)
- [Tipos de infusión de Mekanism](10-other-mods.md#tipos-de-infusión-de-mekanism)
- [Mods de tumbas](10-other-mods.md#mods-de-tumbas)
- [Archivos de visor de recetas](10-other-mods.md#archivos-de-visor-de-recetas)

**Referencia**
- [Listas de valores](11-reference.md#listas-de-valores)
- [Claves de tecla, HUD y eventos de cliente](11-reference.md#claves-de-tecla-hud-y-eventos-de-cliente)
- [Puentes de receta](11-reference.md#puentes-de-receta)
- [Lista de carpetas](11-reference.md#lista-de-carpetas)
- [Comandos](11-reference.md#comandos)
- [Conviene saber](11-reference.md#conviene-saber)
- [Cuando algo no funciona](11-reference.md#cuando-algo-no-funciona)
- [Extra: ajustes de vanilla](11-reference.md#extra-ajustes-de-vanilla)
- [Extra: arreglo de conflictos de plugins de JEI](11-reference.md#extra-arreglo-de-conflictos-de-plugins-de-jei)
- [Extra: menos errores al iniciar](11-reference.md#extra-menos-errores-al-iniciar)

---

[Contenido](../../HOWTO.md#español) · [Siguiente →](01-getting-started.md)
