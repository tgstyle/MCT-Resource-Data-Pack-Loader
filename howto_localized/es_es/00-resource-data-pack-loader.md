[Contenido](../../HOWTO.md#español) · [Siguiente →](01-getting-started.md)

# Resource Data Pack Loader

**Una carpeta que sobrescribe cualquier cosa que aporten Minecraft o un mod, define contenido nuevo a partir de JSON y controla qué se genera, en todos los mundos, en clientes y servidores, sin que los jugadores tengan que activar nada.**

Catorce ejemplos funcionales. Suelta cualquiera de ellos directamente en `rdploader` y fíjate en cómo está escrito cada archivo.

- [RDPLExamplePack.zip](../../example/RDPLExamplePack.zip) usa casi todos los tipos de archivo que lee el loader: bloques, ítems, un fluido, una pestaña creativa, biomas, una plantilla de mundo, una dimensión tras un portal, worldgen, una poción y su elaboración, un aldeano y sus comercios, recetas, botín, sobrescrituras de elementos de vanilla, un sonido, un logro y una función. Su readme indica qué comprobar en el juego.
- [RDPLExampleOrePackVoid.zip](../../example/RDPLExampleOrePackVoid.zip) convierte el Overworld en un vacío con worldgen suspendido en el aire, una forma por franja de altura, de modo que cada una se ve bien por separado.
- [RDPLExampleVeinShapes.zip](../../example/RDPLExampleVeinShapes.zip) coloca tres vetas de mineral en un Overworld corriente, una por patrón de veta (simple, con bandas y en tubo), cada una con niveles rico, normal y pobre y unos bloques marcadores en la superficie encima para prospectar.
- [RDPLExampleVeinShapesVoid.zip](../../example/RDPLExampleVeinShapesVoid.zip) suspende los mismos tres patrones de veta en un vacío, para que cada forma se vea entera.
- [RDPLExampleDeepWorld.zip](../../example/RDPLExampleDeepWorld.zip) baja el suelo del Overworld a -320, de modo que quedan 256 bloques de mundo generado por debajo del de vanilla: la mezcla de piedra profunda, con andesita que surge poco a poco de la pizarra profunda, las propias cuevas de ruido del juego hasta el fondo y tres regiones de cuevas por las que descender, cada una con su propia decoración y ambientación.
- [RDPLExampleContainers.zip](../../example/RDPLExampleContainers.zip) añade bloques e ítems de mano que guardan un inventario, en todos los tamaños desde tres ranuras hasta el máximo permitido, con una tabla de botín, el modelo del cofre teñido a partir de la hoja de vanilla, todas las texturas dibujadas como mapas de píxeles y una bolsa y una mochila que se pueden llevar puestas en Curios.
- [RDPLExampleMegaCity32.zip](../../example/RDPLExampleMegaCity32.zip) crea un mundo superplano cubierto de distritos urbanos de borde a borde, crecido hasta mil parcelas y fijado en el origen, con calles de hormigón, alcantarillas debajo, dos líneas de metro bajo ellas y un ferrocarril que cruza la ciudad, y edificios de estructura de hasta 123 bloques de altura.
- [RDPLExampleMegaCity64.zip](../../example/RDPLExampleMegaCity64.zip) es esa misma ciudad con el mundo elevado a 512 y las nubes a 384, árboles en las calles y torres de estructura de hasta 251 bloques de altura en parcelas de 16, 32 y 64 de ancho. La ciudad no tiene fin: cada distrito del mundo es una ciudad por sí solo, y las calles siguen vayas adonde vayas.
- [RDPLExampleCityCustomMap.zip](../../example/RDPLExampleCityCustomMap.zip) dibuja esa misma ciudad a partir de un mapa de ciudad en lugar de sortearla: una cuadrícula de caracteres a 48 bloques por celda, con una paleta que nombra calles, plazas, callejones y selecciones ponderadas de edificios, de modo que el plano de bloques se traza a mano.
- [MCTKamikazeDemo.zip](../../example/MCTKamikazeDemo.zip) enfrenta a cuatro facciones en una arena de lecho de roca bajo una noche permanente: cada bando es un equipo real del marcador de vanilla al que se unen sus mobs al aparecer, un bando puntúa por cada mob de otro bando que mata, una ronda termina con una tarjeta a los dos minutos y tres rondas forman una partida.
- [RDPLExampleRaid.zip](../../example/RDPLExampleRaid.zip) crea un mundo plano alrededor de una de las aldeas del juego y le da al jugador un Mal presagio al unirse: cinco oleadas de illagers de vanilla, una bruja y los propios Saqueadores, Capitanes de asalto, Lanzahachas y Devastadores del pack, el presagio y Héroe de la aldea como efectos propios del pack con iconos de mapas de píxeles, el bloque de campana propio del pack, una bebida que devuelve el presagio y las funciones que ponen fin al asalto.
- [RDPLExampleGameHall.zip](../../example/RDPLExampleGameHall.zip) convierte un mundo plano en una sala de juegos: dados ponderados del pack, una baraja de mobs que se baraja sola y una baraja de la fortuna que queda vacía hasta que se baraja, un Cubilete que tira 2d6 con un clic derecho, un Duelo de dados por turnos contra la Casa que resuelve un empate con un sorteo, y ajedrez y damas jugados con mobs contra el ordenador.
- [RDPLExampleColony.zip](../../example/RDPLExampleColony.zip) construye solo un patio de trabajo al cerrar la introducción y pone a aldeanos a hacer todo tipo de órdenes de trabajo: un minero cuyo alcance crece con su pico, un leñador que se queda lo que tala, un granjero que mantiene una reserva fija de trigo y un porteador que acarrea roca, cada orden abierta con un cartel, una herramienta, una contratación o un cofre de reservas.
- [RDPLExampleScripts.zip](../../example/RDPLExampleScripts.zip) muestra todas las formas de script en un pequeño santuario: entradas de evento con scripts en línea y en archivo para los seis eventos, cada filtro, `every`, eventos que un script cancela, dos objetos que ejecutan un script al usarlos, y casi todo lo que alcanza `rdpl`, desde datos guardados y etapas hasta puntuaciones, cartas y una estructura.

Esta guía es para las versiones 1.20.1 y 1.21.1. Leen los mismos packs; los pocos puntos en que ambas difieren se marcan con **1.20.1** y **1.21.1**.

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
- [Packs escritos para 1.12.2](02-how-packs-work.md#packs-escritos-para-1122)

**Bloques e ítems**
- [Bloques](03-blocks-and-items-1.md#bloques)
- [Plantas altas](03-blocks-and-items-1.md#plantas-altas)
- [Contenedores](03-blocks-and-items-1.md#contenedores)
- [Tipos de ranura de Curios](03-blocks-and-items-1.md#tipos-de-ranura-de-curios)
- [Campanas](03-blocks-and-items-1.md#campanas)
- [Pasajes](03-blocks-and-items-1.md#pasajes)
- [Modelos, blockstates y texturas](03-blocks-and-items-1.md#modelos-blockstates-y-texturas)
- [Hacer que vanilla trate bien tu bloque](03-blocks-and-items-1.md#hacer-que-vanilla-trate-bien-tu-bloque)
- [Ítems](03-blocks-and-items-1.md#ítems)
  - [Ítems derivados](03-blocks-and-items-1.md#ítems-derivados)
- [Fuegos artificiales](03-blocks-and-items-1.md#fuegos-artificiales)
- [Fluidos](03-blocks-and-items-2.md#fluidos)
- [Materiales, pestañas, sonidos, etiquetas](03-blocks-and-items-2.md#materiales-pestañas-sonidos-etiquetas)
- [Sobrescritura de propiedades](03-blocks-and-items-2.md#sobrescritura-de-propiedades)
- [Grupos de dureza](03-blocks-and-items-2.md#grupos-de-dureza)
- [Compostables](03-blocks-and-items-2.md#compostables)
- [Semillas de hierba](03-blocks-and-items-2.md#semillas-de-hierba)

**Fabricación, botín y comercio**
- [Bloques e ítems desactivados](04-crafting-loot-and-trade.md#bloques-e-ítems-desactivados)
- [Bloqueos de ítems](04-crafting-loot-and-trade.md#bloqueos-de-ítems)
- [Pesos de ítems](04-crafting-loot-and-trade.md#pesos-de-ítems)
- [Recetas de horno y combustibles](04-crafting-loot-and-trade.md#recetas-de-horno-y-combustibles)
- [Eliminación de recetas](04-crafting-loot-and-trade.md#eliminación-de-recetas)
- [Intercambio de recetas](04-crafting-loot-and-trade.md#intercambio-de-recetas)
- [Bloqueos de recetas](04-crafting-loot-and-trade.md#bloqueos-de-recetas)
- [Reglas de fabricación](04-crafting-loot-and-trade.md#reglas-de-fabricación)
- [Generadores](04-crafting-loot-and-trade.md#generadores)
- [Descripciones emergentes](04-crafting-loot-and-trade.md#descripciones-emergentes)
- [Entradas de idioma condicionales](04-crafting-loot-and-trade.md#entradas-de-idioma-condicionales)
- [Pociones, tipos de poción y elaboración](04-crafting-loot-and-trade.md#pociones-tipos-de-poción-y-elaboración)
- [Encantamientos](04-crafting-loot-and-trade.md#encantamientos)
- [Trabajo en el yunque](04-crafting-loot-and-trade.md#trabajo-en-el-yunque)
- [Afijos y engastes](04-crafting-loot-and-trade.md#afijos-y-engastes)
- [Mesa de encantamientos](04-crafting-loot-and-trade.md#mesa-de-encantamientos)
- [Dormir](04-crafting-loot-and-trade.md#dormir)
- [Drops de bloques](04-crafting-loot-and-trade.md#drops-de-bloques)
- [Cosecha con clic derecho](04-crafting-loot-and-trade.md#cosecha-con-clic-derecho)
- [Minería de vetas](04-crafting-loot-and-trade.md#minería-de-vetas)
- [Columnas que caen](04-crafting-loot-and-trade.md#columnas-que-caen)
- [Caída de hojas](04-crafting-loot-and-trade.md#caída-de-hojas)
- [Reglas de crecimiento de árboles](04-crafting-loot-and-trade.md#reglas-de-crecimiento-de-árboles)
- [Propagación de flores](04-crafting-loot-and-trade.md#propagación-de-flores)
- [Transporte](04-crafting-loot-and-trade.md#transporte)
- [Puertas emparejadas](04-crafting-loot-and-trade.md#puertas-emparejadas)
- [Conversiones de pistón](04-crafting-loot-and-trade.md#conversiones-de-pistón)
- [Conversiones de ítems en el mundo](04-crafting-loot-and-trade.md#conversiones-de-ítems-en-el-mundo)
- [Comportamientos del dispensador](04-crafting-loot-and-trade.md#comportamientos-del-dispensador)
- [Conversiones por explosión](04-crafting-loot-and-trade.md#conversiones-por-explosión)
- [Inyecciones de botín](04-crafting-loot-and-trade.md#inyecciones-de-botín)
- [Quitar botín](04-crafting-loot-and-trade.md#quitar-botín)
- [Funciones y condiciones de botín que añade RDPL](04-crafting-loot-and-trade.md#funciones-y-condiciones-de-botín-que-añade-rdpl)
- [Alimentos de cría](04-crafting-loot-and-trade.md#alimentos-de-cría)
- [Botín de mobs](04-crafting-loot-and-trade.md#botín-de-mobs)
- [Botín de jugadores](04-crafting-loot-and-trade.md#botín-de-jugadores)
- [Objetos ligados al alma](04-crafting-loot-and-trade.md#objetos-ligados-al-alma)
- [Variedad de comida](04-crafting-loot-and-trade.md#variedad-de-comida)
- [Aldeanos y comercio](04-crafting-loot-and-trade.md#aldeanos-y-comercio)
- [Comerciante errante](04-crafting-loot-and-trade.md#comerciante-errante)

**Criaturas y peligros**
- [Variantes de entidades](05-creatures-and-hazards.md#variantes-de-entidades)
  - [Cohetes de Ad Astra](05-creatures-and-hazards.md#cohetes-de-ad-astra)
- [Cambiar un mob existente](05-creatures-and-hazards.md#cambiar-un-mob-existente)
- [Tipos de entidades](05-creatures-and-hazards.md#tipos-de-entidades)
- [Rangos de mobs](05-creatures-and-hazards.md#rangos-de-mobs)
- [Recompensas de salud máxima](05-creatures-and-hazards.md#recompensas-de-salud-máxima)
- [Órdenes de trabajo](05-creatures-and-hazards.md#órdenes-de-trabajo)
- [Exposiciones](05-creatures-and-hazards.md#exposiciones)

**El mundo**
- [Plantillas de mundo](06-the-world-1.md#plantillas-de-mundo)
- [Reglas del juego](06-the-world-1.md#reglas-del-juego)
- [Biomas](06-the-world-1.md#biomas)
- [Dimensiones](06-the-world-1.md#dimensiones)
  - [Planetas de Ad Astra](06-the-world-1.md#planetas-de-ad-astra)
  - [Sistemas estelares de Ad Astra](06-the-world-1.md#sistemas-estelares-de-ad-astra)
  - [Claves de mapa (Ad Astra)](06-the-world-1.md#claves-de-mapa-ad-astra)
  - [Estaciones espaciales de Ad Astra](06-the-world-1.md#estaciones-espaciales-de-ad-astra)
- [Portales y puertas](06-the-world-1.md#portales-y-puertas)
- [El mundo profundo](06-the-world-1.md#el-mundo-profundo)
- [Tierra del cielo](06-the-world-1.md#tierra-del-cielo)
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
- [Scripting](09-control-1.md#scripting)
- [La capa de control](09-control-1.md#la-capa-de-control)
- [Qué hace cada grupo](09-control-1.md#qué-hace-cada-grupo)

**Otros mods**
- [Integración con Blast Plaster](10-other-mods.md#integración-con-blast-plaster)
- [Archivos de visor de recetas](10-other-mods.md#archivos-de-visor-de-recetas)

**Referencia**
- [Listas de valores](11-reference.md#listas-de-valores)
- [Claves de tecla, HUD y eventos de cliente](11-reference.md#claves-de-tecla-hud-y-eventos-de-cliente)
- [Lista de carpetas](11-reference.md#lista-de-carpetas)
- [Comandos](11-reference.md#comandos)
- [Conviene saber](11-reference.md#conviene-saber)
- [Cuando algo no funciona](11-reference.md#cuando-algo-no-funciona)
- [Extra: ajustes de vanilla](11-reference.md#extra-ajustes-de-vanilla)
- [Claves que no se mantuvieron](11-reference.md#claves-que-no-se-mantuvieron)

---

[Contenido](../../HOWTO.md#español) · [Siguiente →](01-getting-started.md)
