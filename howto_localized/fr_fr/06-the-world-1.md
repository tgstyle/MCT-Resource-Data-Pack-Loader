[Sommaire](../../HOWTO.md#français) · [← Précédent](05-creatures-and-hazards.md) · [Suivant →](06-the-world-2.md)

# Le monde

## Modèles de monde

*le monde*

`<namespace>/worldtemplates/*.json`

Le chemin du fichier est le nom du modèle, que l'option de configuration `worldTemplate` peut nommer pour le choisir d'office.

Rassemble la forme d'un monde dans un seul fichier, pour qu'un pack livre un monde entier d'un coup.

```json
{
  "name": "Ruby World",
  "default": "void",
  "dimensions": ["minecraft:overworld"],
  "settings": {
    "voidWorld": true,
    "flatBedrock": true,
    "blockBiomes": true
  },
  "structures": {
    "villages": false,
    "mineshafts": false,
    "strongholds": true
  },
  "roles": { "ocean": "mypack:ruby_ocean" },
  "requires": ["mypack"]
}
```

```json
{
  "settings": {
    "pregenRuns": {
      "runs": "mypack:ruby_pregen_done",
      "scriptFile": "scripts/after_pregen.js",
      "args": { "announce": true }
    },
    "resetRuns": "mypack:ruby_reset"
  }
}
```

| Clé          | Requis | Valeur                                                                      | Défaut                | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------ | ------ | --------------------------------------------------------------------------- | --------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | non    | texte                                                                       | le nom du fichier     | Affiché dans le journal et dans les rapports                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `default`    | non    | nom de biome ou `void`                                                      | `void`                | Ce qui remplit un biome que le blocage a retiré. `void` y laisse le biome du vide. Un biome non enregistré est consigné dans le journal et le vide est utilisé. `fallback` est la même clé sous un autre nom                                                                                                                                                                                                                                                                                                                                                    |
| `roles`      | non    | objet de rôle vers biome                                                    | aucun                 | Biomes qui remplissent des rôles particuliers : `ocean`, `river`, `beach`, `mushroom`, `swamp`, `hills`, `mountain`, `jungle`, `forest`, `savanna`, `sandy`, `mesa`, `snowy`, `wasteland`, `plains` et `water`, examinés dans cet ordre quel que soit l'ordre dans lequel le fichier les écrit : un biome bloqué qui est à la fois océan et enneigé prend donc le rôle d'océan. Un rôle qui nomme `void` ou un biome non enregistré passe au suivant. Les rôles ne s'appliquent que dans les `dimensions` du modèle ; ailleurs, un biome bloqué devient le vide |
| `structures` | non    | objet de [nom de structure](11-reference.md#listes-de-valeurs) vers booléen | aucun                 | Structures vanilla : `true` laisse chacune activée, `false` la désactive                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `settings`   | non    | objet                                                                       | aucun                 | Les réglages que le modèle donne à ce mod, comme `oreWhitelist` ou `pregenOnNewWorld`. `pregenRuns` s'exécute quand un pregen se termine, et `resetRuns` quand une réinitialisation a lieu. Chacun accepte un id de fonction, ou un objet avec `runs`, `script` ou `scriptFile`, `args` et `include`, tous facultatifs. La fonction s'exécute d'abord, puis le script, comme dans [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition) ; un script en échec est journalisé et ne change rien                                          |
| `dimensions` | non    | liste d'ids de dimensions                                                   | toutes les dimensions | Les dimensions auxquelles il s'applique                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `requires`   | non    | liste d'ids de mods ou de namespaces de packs                               | aucun                 | Le modèle est ignoré à moins que tous ne soient présents                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |

Un réglage qui va dans `settings` n'existe que là : la configuration n'a aucune clé pour lui.

Le modèle actif est déterminé par l'option de configuration `worldTemplate`. Laissée sur `auto`, c'est le pack de plus haute priorité qui en livre un qui l'emporte, selon le même ordre que tout le reste ; quand plusieurs packs livrent un modèle, le journal les nomme tous ainsi que celui qui est en vigueur, puisque les autres ne font rien, réglages compris. En nommer un ici le choisit d'office. Cinq sont intégrés et peuvent être nommés ainsi : `void`, `vanilla` (océans, rivières, plages, champignonnières, marais et collines conservés comme ceux du jeu, plaines partout ailleurs), `ocean` (rivières et plages conservées, océan partout ailleurs), `plains` et `desert`. `auto` ne choisit jamais un modèle intégré.

**Un biome peut se construire différemment.** Un objet `biomes` dans `settings` contient des réglages de village propres à un biome nommé : un village du désert pose ainsi des rues de grès là où un village de plaines pose du béton, sans qu'il faille deux packs distincts. Nommez un biome par son id, `minecraft:desert`, par l'un des mots de type que ce mod associe aux tags de biomes (`sandy`, `snowy`, `desert`, `forest`, `jungle`, `mountain`, `ocean`, `swamp`, `hot`, `cold` et les autres), ou par un tag écrit en toutes lettres, `#minecraft:is_forest` ; un id exact est examiné avant les types, de sorte qu'une règle générale peut être surchargée pour un seul biome. Tout ce qui n'est pas nommé dans une section retombe sur le réglage simple situé au-dessus.

```json
{
  "settings": {
    "villagePathBlock": "minecraft:black_concrete",
    "villageSubwayTunnelBlock": "minecraft:stone_bricks",
    "biomes": {
      "sandy": {
        "villagePathBlock": "minecraft:cut_sandstone",
        "villageSubwayTunnelBlock": "minecraft:sandstone"
      },
      "minecraft:snowy_plains": {
        "villageSubwayTunnelBlock": "minecraft:packed_ice"
      }
    }
  }
}
```

Chaque réglage de bloc qu'acceptent une route, un pont, une voie ferrée, un métro, une station ou un égout y répond, et la syntaxe de mélange pondéré fonctionne dans une section comme en dehors. Le biome est lu au moment où une pièce est construite, et les blocs sont repris partout où le sol change de biome : une route ou une voie ferrée qui sort d'un désert change donc de matériau à la frontière même. Une ligne de journal au chargement du monde indique combien de sections un pack a livrées et les nomme, et, avec le débogage activé, chaque biome indique quelle section il a prise, ou qu'il n'en a pris aucune et à quoi il aurait répondu.

## Règles de jeu

*le monde*

`<namespace>/gamerules/*.json`

Le nom du fichier est à votre choix, seul le dossier est lu, et plusieurs fichiers se cumulent.

```json
{
  "minecraft:overworld": {
    "doFireTick": "false",
    "keepInventory": "true",
    "randomTickSpeed": "3"
  },
  "minecraft:the_nether": {
    "doFireTick": "true"
  }
}
```

Chaque clé est l'id du monde auquel les règles appartiennent : `minecraft:overworld`, `minecraft:the_nether`, `minecraft:the_end`, celui d'un pack ou celui qu'utilise un mod ; les nombres de 1.12.2, `0`, `-1` et `1`, sont toujours acceptés pour les trois mondes vanilla. Les valeurs sont des chaînes, comme dans la commande `/gamerule`, donc `"false"` plutôt que `false`. Elles s'appliquent aux nouveaux mondes. Une règle qu'un fichier omet prend la valeur par défaut du jeu dans ce monde, et non la valeur que le reste de la sauvegarde utilise, et un client qui a le pack lit les mêmes règles. Un fichier de dimension porte les mêmes règles dans un bloc `gameRules` à la place, qui ne s'applique jamais qu'à ce monde. Une règle modifiée en jeu, par le `/gamerule` d'un opérateur ou par un autre mod, est enregistrée avec le monde et l'emporte sur la valeur du pack après un redémarrage ; la remettre à la valeur du pack efface la modification enregistrée.

## Biomes

*le monde*

`<namespace>/biomes/*.json`

Le chemin du fichier est le nom de registre du biome : `mypack/biomes/ruby_forest.json` enregistre donc `mypack:ruby_forest`. `name` n'est que ce qui est montré au joueur, et `biome.mypack.ruby_forest` dans les fichiers de lang le dit dans chaque langue.

Toutes les clés, montrées d'un coup. Un vrai fichier n'écrit que celles dont il a besoin.

```json
{
  "name": "Ruby Forest",
  "types": ["forest", "dense", "wet"],
  "temperature": 0.7,
  "rainfall": 0.8,
  "rain": true,
  "snow": false,
  "topBlock": "mypack:ruby_grass",
  "fillerBlock": "minecraft:dirt",
  "stoneBlock": "mypack:ruby_stone",
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.5,
  "skyThickness": 2.0,
  "baseBiome": "minecraft:forest",
  "waterColor": "8040A0",
  "grassColor": "6BA33C",
  "foliageColor": "4E8B2A",
  "snowColor": "E8F0FF",
  "decoration": {
    "trees": 10,
    "extratreechance": 10,
    "flowers": 4,
    "grass": 5,
    "deadbush": 0,
    "mushrooms": 1,
    "bigmushrooms": 0,
    "reeds": 10,
    "cacti": 0,
    "sand": 3,
    "gravel": 1,
    "clay": 1,
    "waterlily": 0,
    "falls": 1
  },
  "spawns": [
    { "entity": "minecraft:sheep", "type": "creature", "weight": 12, "min": 2, "max": 4 }
  ],
  "keepDefaultSpawns": false,
  "spawnChance": 0.1,
  "spawnRates": { "surfaceDay": 0.0, "surfaceNight": 0.5, "undergroundDay": 2.0, "undergroundNight": 2.0 },
  "placement": {
    "climate": "warm",
    "weight": 8,
    "villages": true,
    "strongholds": false,
    "playerSpawn": true
  },
  "villageType": "oak",
  "minHeight": 100,
  "maxHeight": 156,
  "replaces": ["minecraft:plains", "minecraft:forest"],
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 },
  "requires": ["mypack"]
}
```

### Le biome

*biomes*

| Clé         | Requis | Valeur                                        | Défaut             | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ----------- | ------ | --------------------------------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`      | non    | texte                                         | le nom du fichier  | Nom montré au joueur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `types`     | non    | liste de types de biomes                      | deviné             | Inscrit le biome dans les tags que ces mots de type désignent, comme `forest`, `cold`, `wet` ou `nether`, afin que d'autres mods le trouvent. Omis, les types sont devinés à partir du biome, comme le jeu les devinait : `forest` ou `jungle` à partir de trois arbres ou plus, `plains` sinon, `hot`, `cold`, `wet` et `dry` d'après la température et les précipitations, `sparse` ou `dense` d'après le nombre d'arbres, `snowy` d'après `snow`, et `sandy`, `mushroom` ou `mesa` d'après un sol de sable, de mycélium ou de terre cuite |
| `baseBiome` | non    | nom de biome                                  | `minecraft:plains` | Un biome existant dont copier les réglages. Un nom qui n'est pas un biome fourni par le jeu ou un mod est consigné dans le journal, et les plaines sont utilisées                                                                                                                                                                                                                                                                                                                                                                            |
| `inherits`  | non    | nom de fichier                                | aucun              | Part d'un autre fichier de biome, puis remplace ce qui diffère ; un biome vanilla se copie avec `baseBiome`                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `requires`  | non    | liste d'ids de mods ou de namespaces de packs | aucun              | Le fichier est ignoré à moins que tous ne soient présents                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |

Sur cette version, un biome est une entrée de pack de données, écrite pour vous sous `worldgen/biome/`, et le terrain qui se trouve dessous relève des réglages de bruit plutôt que du biome, ce qui explique l'absence de `baseHeight` et de `heightVariation` : la forme du terrain vient de l'endroit où le climat place le biome, comme pour ceux du jeu. Un `id` de 1.12.2 est lu puis ignoré.

### Climat

*biomes*

| Clé           | Requis | Valeur          | Défaut  | Rôle                                                                                                                                                                                                                                                           |
| ------------- | ------ | --------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `temperature` | non    | flottant        | `0.5`   | Sous 0,15, il neige ; au-dessus de 1,0, c'est la chaleur du désert                                                                                                                                                                                             |
| `rainfall`    | non    | flottant, 0 à 1 | `0.5`   | À quel point il est humide                                                                                                                                                                                                                                     |
| `rain`        | non    | booléen         | `true`  | Si la météo se produit tout court. `true` : elle se produit. `false` : elle ne se produit pas                                                                                                                                                                  |
| `snow`        | non    | booléen         | `false` | Si la pluie tombe sous forme de neige. `true` : la neige ne tombe que là où la température est inférieure à 0,15, et cette clé ne change pas la température : un biome plus chaud connaît donc toujours la pluie. `false` : la pluie reste de la pluie partout |

### Sol et couleurs

*biomes*

| Clé            | Requis | Valeur               | Défaut                | Rôle                                                                                                                                       |
| -------------- | ------ | -------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `topBlock`     | non    | nom de bloc          | herbe                 | Le bloc de surface                                                                                                                         |
| `fillerBlock`  | non    | nom de bloc          | terre                 | Juste sous la surface                                                                                                                      |
| `stoneBlock`   | non    | nom de bloc          | pierre                | L'essentiel du sol                                                                                                                         |
| `skyStone`     | non    | nom de bloc          | celui du monde        | Le bloc de la terre du ciel dans ce biome, à la place du `skyStone` du monde. Utilisé seulement quand le `skyStone` du monde nomme un bloc |
| `skyIslands`   | non    | nombre, -1.0 à 1.0   | celui du monde        | À quel point la terre du ciel de ce biome se rassemble en îles, à la place du `skyIslands` du monde                                        |
| `skyThickness` | non    | nombre, 0.0 à 8.0    | celui du monde        | À quel point les îles du ciel de ce biome sont pleines, à la place du `skyThickness` du monde                                              |
| `waterColor`   | non    | couleur hexadécimale | `FFFFFF`              | Teinte de l'eau                                                                                                                            |
| `grassColor`   | non    | couleur hexadécimale | selon le climat       | Teinte de l'herbe, à la place de la couleur que donneraient la température et les précipitations                                           |
| `foliageColor` | non    | couleur hexadécimale | selon le climat       | Teinte des feuilles, de la même manière                                                                                                    |
| `snowColor`    | non    | couleur hexadécimale | celle de la dimension | Teinte de la neige au sol, prioritaire sur le `snowColor` de la dimension                                                                  |

### Décoration et apparitions

*biomes*

| Clé                 | Requis | Valeur                                                                                             | Défaut                 | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ------------------- | ------ | -------------------------------------------------------------------------------------------------- | ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `decoration`        | non    | objet                                                                                              | celle du biome de base | Nombres par chunk, qui modifient ce que le biome de base place déjà. Les noms lus sont `trees`, `flowers`, `grass`, `deadbush`, `mushrooms`, `bigmushrooms`, `reeds`, `cacti`, `sand`, `gravel`, `clay` et `waterlily`, plus les interrupteurs `falls` (lacs et sources), `pumpkins`, `desertwells`, `ice` (pics et plaques de glace), `fossils` et `rocks` (rochers de forêt), où toute valeur supérieure à zéro conserve la fréquence propre du biome de base et zéro ou moins supprime l'élément, et `extratreechance`, un pourcentage de chances d'avoir un arbre de plus, où `0` supprime aussi l'arbre supplémentaire que le biome de base tire au sort. Un nombre sur un type que le biome de base ne place pas n'ajoute rien ; écrivez pour cela une entrée de worldgen. Tout autre nom est consigné dans le journal et ignoré |
| `spawns`            | non    | liste d'objets                                                                                     | la liste vanilla       | Voir ci-dessous                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `keepDefaultSpawns` | non    | booléen                                                                                            | `false`                | `true` : conserve la liste de vanilla en plus de la vôtre. `false` : seule la vôtre est utilisée                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `spawnChance`       | non    | flottant, inférieur à 1                                                                            | `0.1`                  | La probabilité qu'un autre troupeau soit placé lors de la première création du terrain. Le jeu continue de tirer tant que cela réussit : 1 ne s'arrête donc jamais et remplit le monde jusqu'à épuisement de la place. Toute valeur supérieure ou égale à 0,99 est refusée et 0,99 est utilisé                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `spawnRates`        | non    | objet de `surfaceDay`, `surfaceNight`, `undergroundDay`, `undergroundNight` vers un multiplicateur | aucun                  | À quelle fréquence les mobs hostiles apparaissent ici, à la place des réglages globaux. Voir ci-dessous                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |

Une entrée d'apparition accepte `entity` (requis), `type` (`creature`, l'un de `monster`, `creature`, `ambient` ou `water`, les tirets bas d'un nom tel que `water_creature` étant facultatifs), `weight` (`10`), `min` (`1`) et `max` (`min`).

`spawnRates` ne concerne que les mobs hostiles, et rien d'autre. Elle accepte quatre clés et aucune autre : `surfaceDay` et `surfaceNight` pour les endroits où l'on voit le ciel, `undergroundDay` et `undergroundNight` pour ceux où on ne le voit pas. Chacune est un multiplicateur de la fréquence à laquelle un mob hostile a le droit d'apparaître : `1` est le taux ordinaire, `0` les arrête complètement, une valeur inférieure à 1 refuse certaines tentatives, et une valeur supérieure à 1 laisse passer des tentatives que le jeu aurait autrement refusées, si bien que `2` donne deux fois plus d'apparitions. Une clé omise signifie que le biome ne décide pas, et c'est le réglage global pour ce moment et ce lieu qui est utilisé. Tout ce qui est écrit d'autre ici n'est pas une clé et est ignoré : un taux nommé d'après un type de créature ne fait donc rien du tout.

### Modifier un biome existant

*biomes*

Un fichier de biome nommé pour un biome qui existe déjà, comme `minecraft/biomes/plains.json` pour `minecraft:plains`, ne définit pas un nouveau biome. Il modifie celui qui existe. N'importe quel biome existant peut être modifié, y compris celui d'un autre mod. Un fichier nommé pour un biome de `minecraft` ou d'un mod chargé qui n'existe pas est signalé dans le journal et ignoré.

```json
{
  "spawns": [
    { "entity": "minecraft:ghast", "type": "monster", "weight": 5, "min": 1, "max": 2 }
  ],
  "decoration": { "trees": 0 }
}
```

| Clé          | Requis | Valeur         | Défaut   | Rôle                                                                                                                                                                                                                                                          |
| ------------ | ------ | -------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawns`     | non    | liste d'objets | aucun    | Entrées ajoutées aux listes d'apparition du biome. Ce que le biome fait déjà apparaître reste, et `keepDefaultSpawns` n'a aucun effet ici. Une entrée va dans la catégorie de son entité, quel que soit son `type`                                            |
| `decoration` | non    | objet          | tel quel | Seul `trees` s'applique, et seulement à `0`, ce qui retire les arbres du biome. Toute autre valeur n'est pas prise en charge : elle est signalée dans le journal et ignoré. `pumpkins`, `desertwells`, `ice`, `fossils` et `rocks` sont pour un nouveau biome |

Toute autre clé est destinée à un nouveau biome et est signalée dans le journal et ignorée ici.

### Où il se génère

*biomes*

| Clé           | Requis | Valeur                                   | Défaut | Rôle                                                                                                                                                                             |
| ------------- | ------ | ---------------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `placement`   | non    | objet                                    | aucun  | Où il se génère. Voir ci-dessous                                                                                                                                                 |
| `villageType` | non    | `oak`, `sandstone`, `acacia` ou `spruce` | aucun  | De quoi est construit un village situé ici : le village de plaines, du désert, de la savane ou de la taïga. Vide, il construit celui des plaines, comme il le ferait sans la clé |

| Clé           | Requis | Valeur                                      | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                       |
| ------------- | ------ | ------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `climate`     | non    | `icy`, `cool`, `medium`, `warm` ou `desert` | aucun   | La bande climatique qu'il rejoint, les mêmes cinq par lesquelles les biomes de l'Overworld sont répartis. Omise, laissée à un `weight` de 0 ou nommant un climat absent de cette liste, le biome est enregistré mais jamais placé, à moins que les `roles` d'un modèle, le `biome` d'une dimension ou une bande d'altitude ne le demandent |
| `weight`      | non    | entier                                      | `10`    | À quelle fréquence il est choisi face à ses voisins dans cette bande                                                                                                                                                                                                                                                                       |
| `villages`    | non    | booléen                                     | `false` | `true` : les villages peuvent se générer. `false` : ils ne se génèrent pas                                                                                                                                                                                                                                                                 |
| `strongholds` | non    | booléen                                     | `false` | `true` : les forteresses peuvent se générer. `false` : elles ne se génèrent pas                                                                                                                                                                                                                                                            |
| `playerSpawn` | non    | booléen                                     | `false` | `true` : le point d'apparition du monde peut être placé ici. `false` : il ne peut pas l'être                                                                                                                                                                                                                                               |

### Bandes d'altitude

*biomes*

| Clé         | Requis | Valeur                  | Défaut          | Rôle                                                                                                                                                                                                                                                                           |
| ----------- | ------ | ----------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `minHeight` | non    | entier                  | aucun           | Le y le plus bas à partir duquel ce biome prend le relais comme biome 3D. Définir l'une ou l'autre hauteur transforme le biome en bande : la colonne garde son propre biome en dehors de la bande, et à l'intérieur, chaque cellule de 4 par 4 par 4 du monde indique celui-ci |
| `maxHeight` | non    | entier                  | aucun           | Le y le plus haut de cette bande                                                                                                                                                                                                                                               |
| `replaces`  | non    | liste de noms de biomes | tous les biomes | Restreint la bande aux colonnes dont le biome propre est nommé ici, de sorte qu'une bande alpine puisse recouvrir des montagnes et rien d'autre. Le biome propre d'une colonne est celui de sa surface. Sans `minHeight` ni `maxHeight`, elle ne fait rien                     |

### Cratères

*biomes*

```json
{
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 }
}
```

Un objet `craters` creuse des cuvettes rondes dans le sol partout où ce biome se trouve, comme la Lune est criblée de cratères. Sans lui, le biome n'en a aucun. Les cratères font partie du terrain tel qu'il est généré la première fois, placés à partir de la seed du monde, et le terrain qui existe déjà garde ce qu'il avait. Un cratère est entier ou absent, jamais coupé à la limite d'un chunk : la formation d'un cratère près d'un village se décide la première fois que l'un de ses chunks est généré et reste enregistrée dans la sauvegarde, si bien que tous les chunks suivants s'y conforment, y compris après un redémarrage. Ils fonctionnent dans toutes les dimensions où le biome apparaît, une dimension de type surface, le Nether, l'End ou un monde plat, aussi bien les dimensions propres à un pack que celles de vanilla, et n'ont besoin d'aucun autre mod.

Le biome au centre d'un cratère décide s'il se forme et de quelle taille il est, donc un cratère près du bord du biome empiète un peu sur le biome voisin. La cuvette est creusée depuis la surface du sol vers le bas, plus profonde au centre et remontant en pente raide jusqu'au bord, puis la passe de surface du terrain repasse sur le fond, qui reçoit donc l'herbe, le sable ou la pierre que le biome y pose. Une dimension plate n'en pose pas, donc le fond y est la couche en dessous. Sous l'eau ou la lave, la cuvette se remplit de ce liquide. Un cratère ne creuse jamais à travers le dernier bloc solide d'une colonne.

Un cratère ne se forme jamais à moins de 12 blocs d'un village, de ses bâtiments, des rues de la ville, des parcelles et des liaisons ferroviaires, y compris celles qu'il lui reste à poser, ni d'une [carte de structures](07-generating-the-world.md#cartes-de-structures), afin qu'ils se dressent sur le terrain pour lequel ils ont été prévus.

| Clé         | Requis | Valeur              | Défaut | Rôle                                                                                                             |
| ----------- | ------ | ------------------- | ------ | ---------------------------------------------------------------------------------------------------------------- |
| `chance`    | non    | flottant, `0` à `1` | `0.1`  | La probabilité que chaque chunk contienne le centre d'un cratère. `0` désactive les cratères                     |
| `minRadius` | non    | entier, `2` à `64`  | `8`    | Le plus petit rayon de cratère, en blocs                                                                         |
| `maxRadius` | non    | entier, `2` à `64`  | `16`   | Le plus grand, jamais inférieur à `minRadius`. Chaque cratère choisit son rayon de façon uniforme entre les deux |
| `depth`     | non    | entier, `1` à `32`  | `6`    | De combien de blocs de profondeur est le centre de la cuvette. Vers le bord, elle devient moins profonde         |

### Température selon l'altitude

*biomes*

**Température selon l'altitude.** Un biome se refroidit en s'élevant, ce qui met de la neige au sommet des montagnes et arrête la pluie au-dessus d'une certaine ligne. Trois clés de `terrain` déplacent cette courbe, ce qui compte sur une dimension dont le sol se trouve bien au-dessus ou bien en dessous de la hauteur que le jeu suppose. Non définies, la courbe propre au jeu reste en place : un pack qui n'y touche pas ne change donc rien.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "biomeTemperatureCenterY": 80,
    "biomeTemperatureHeightFactor": -0.00125,
    "biomeTemperatureScaleMaxY": 320
  }
}
```

| Clé                            | Valeur   | Défaut     | Rôle                                                                                                                                                                                 |
| ------------------------------ | -------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `biomeTemperatureCenterY`      | entier   | `80`       | La hauteur à partir de laquelle la courbe est mesurée. À cette hauteur ou en dessous, un biome indique sa propre `temperature` intacte                                               |
| `biomeTemperatureHeightFactor` | flottant | `-0.00125` | De combien la température varie par bloc au-dessus de cette hauteur, soit le 0,05 du jeu sur 40 blocs. Une valeur négative refroidit avec l'altitude, une valeur positive réchauffe  |
| `biomeTemperatureScaleMaxY`    | entier   | aucun      | La hauteur où la courbe s'arrête, afin qu'un monde plus haut que celui du jeu ne continue pas de se refroidir jusqu'à son plafond. Non défini, la courbe va jusqu'au sommet du monde |

## Dimensions

*le monde*

`<namespace>/dimensions/*.json`

Le chemin du fichier est l'id de la dimension : `mypack/dimensions/verdant.json` est donc `mypack:verdant`, ce que nomment un portail, un passage, un fichier de règles de jeu et `/execute in`. Il n'existe pas d'id numérique sur cette version, et un `id` ou `suffix` de 1.12.2 est lu puis ignoré.

Toutes les clés, montrées d'un coup. Un vrai fichier n'écrit que celles dont il a besoin.

```json
{
  "requires": ["mypack"],
  "terrain": {
    "type": "overworld",
    "minHeight": -64,
    "maxHeight": 320,
    "generatorOptions": { "seaLevel": 63, "useLavaOceans": false, "oceanFluid": "mypack:molten_ruby" },
    "structures": false
  },
  "biomes": {
    "source": "single",
    "biome": "mypack:ruby_forest",
    "biomeList": ["minecraft:plains", { "biome": "minecraft:forest", "weight": 20 }, "mypack:ruby_forest"]
  },
  "sky": {
    "hasSkyLight": true,
    "surfaceWorld": true,
    "respawn": true,
    "respawnDimension": "minecraft:overworld",
    "spawning": true,
    "nether": false,
    "beds": true,
    "waterVaporizes": false,
    "cloudHeight": 160,
    "cloudColor": "5B3E6A",
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "groundLevel": 63,
    "movementFactor": 4.0,
    "fogColor": "20102A",
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "showFog": false,
    "skyColor": "3B1E4A",
    "fixedTime": 18000,
    "sunriseColors": true,
    "ambientLight": 0.1,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "starBrightness": 0.8,
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 },
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "texture": "mypack:textures/environment/red_sun.png", "size": 18 },
    "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png", "size": 20 },
    "bodies": [
      { "texture": "mypack:textures/environment/twin_moon.png", "size": 12, "angle": 150, "tilt": 20 },
      { "texture": "mypack:textures/environment/home.png", "size": 6, "angle": 20, "tilt": 40, "followsTime": false }
    ],
    "stars": { "count": 6000, "size": 0.12 }
  },
  "physics": { "gravity": 0.4, "fallDamage": 0.5, "arrowGravity": 0.3 },
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05 },
  "time": { "dayLength": 36000 },
  "weather": {
    "precipitation": true,
    "lightning": true,
    "snow": false,
    "freeze": false,
    "alwaysRain": false,
    "cycle": { "rainTicks": [1000, 4600], "clearTicks": [1000, 3000], "maxStrength": 0.6, "thunderTicks": [3600, 15600], "calmTicks": [12000, 60000], "thunderStrength": 1.0 },
    "rain": { "particle": "minecraft:rain", "sound": "minecraft:weather.rain", "volume": 0.2, "interval": 3, "color": "#88AAFF", "colorMode": "solid", "snowColor": "#FFFFFF", "angle": 30, "heading": 90, "splashUpward": true },
    "wind": { "gust": 15, "every": [200, 600], "swing": 30 }
  },
  "ambience": { "music": "mypack:music.ruby", "musicDelay": [1200, 3600], "loopSound": "mypack:ambient.ruby_wind", "ambientSound": "minecraft:ambient.cave", "soundChance": 0.0111, "particle": "minecraft:dust", "particleChance": 0.00625, "particleColor": "#FF4060" },
  "gameRules": { "doMobSpawning": "false" },
  "portal": { "frames": ["mypack:standing_gate"], "ignitedBy": "minecraft:flint_and_steel" }
}
```

### Niveau supérieur

*dimensions*

| Clé          | Requis | Valeur                                        | Défaut | Rôle                                                                                                               |
| ------------ | ------ | --------------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------ |
| `inherits`   | non    | nom de fichier                                | aucun  | Part d'un autre fichier de dimension, puis remplace ce qui diffère                                                 |
| `gameRules`  | non    | objet                                         | aucun  | Règles qui ne s'appliquent qu'ici                                                                                  |
| `darkDamage` | non    | objet                                         | aucun  | Blesse les joueurs qui se tiennent dans le noir. Voir [Dégâts dans le noir](#dégâts-dans-le-noir)                  |
| `portal`     | non    | objet                                         | aucun  | Un cadre qui ouvre cette dimension. Voir [Ouvrir une dimension avec un cadre](#ouvrir-une-dimension-avec-un-cadre) |
| `skyEvents`  | non    | liste d'objets                                | aucun  | Étoiles filantes et météorites. Voir [Événements du ciel](#événements-du-ciel)                                     |
| `requires`   | non    | liste d'ids de mods ou de namespaces de packs | aucun  | Le fichier est ignoré à moins que tous ne soient présents                                                          |

Sur cette version, une dimension est une entrée de pack de données : le type de dimension et les réglages de bruit sont écrits pour vous sous le namespace du pack, de sorte qu'un client vanilla en est informé en se connectant et s'y rend comme dans n'importe quelle autre. La dimension garde son propre dossier de sauvegarde sous le monde, nommé d'après son id, et elle est chargée tant que quelqu'un s'y trouve, ou tant qu'un `forceload` retient un chunk.

### Dimensions existantes

*dimensions*

```json
{
  "sky": { "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png" } },
  "weather": { "alwaysRain": true }
}
```

Un fichier placé en `minecraft/dimensions/overworld.json`, `the_nether.json` ou `the_end.json`, ou à l'id d'une dimension qu'ajoute un autre mod ou un pack de données, comme `othermod/dimensions/caverns.json`, modifie cette dimension au lieu d'en ajouter une. Chaque clé que le fichier écrit s'y applique, et chaque clé qu'il omet garde le comportement propre de la dimension : ses données de niveau et ses chunks restent tels quels, et une sauvegarde existante continue de se charger.

`terrain.type` remplace le générateur : les chunks générés à partir de là en sortent, et `generatorOptions`, `structures` et le bloc `biomes` s'appliquent avec lui ; sans `terrain.type`, ces clés sont ignorées et le journal le signale, car sur cette version les biomes d'une dimension font partie de son générateur. Les clés que porte le type de dimension, comme `hasSkyLight` ou `ambientLight`, sont écrites dans le type propre de la dimension. Une dimension de mod qui utilise l'un des types partagés du jeu, ou qui écrit son type en ligne, garde son type tel quel, et le journal le signale. La ligne `dimensions.existing` du résumé liste chaque fichier appliqué de cette façon.

Un `sun` ou un `moon` qui ne définit que `texture` remplace l'image dans le ciel propre de la dimension, et la lune garde ses phases. Définir `bodies`, `stars`, `sun.size` ou `moon.size` remplace tout le ciel par [celui de RDPL](#le-moteur-de-rendu-du-ciel).

### Le bloc `terrain`

*dimensions*

```json
{
  "terrain": {
    "type": "cave",
    "fillBlock": "minecraft:stone",
    "seaLevel": 32,
    "seaFluid": "minecraft:water",
    "structures": true
  },
  "biomes": { "source": "single", "biome": "mypack:deep_caves" },
  "sky": {
    "hasSkyLight": false,
    "surfaceWorld": false,
    "renderSky": false,
    "renderClouds": false,
    "renderWeather": false
  },
  "weather": { "precipitation": false }
}
```

| Clé                | Requis | Valeur                                               | Défaut            | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------ | ------ | ---------------------------------------------------- | ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`             | non    | `overworld`, `flat`, `void`, `nether`, `end`, `cave` | `overworld`       | Lequel des générateurs du jeu la construit, avec ses réglages de bruit copiés puis modifiés par les clés ci-dessous                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `minHeight`        | non    | entier, multiple de 16                               | celle du type     | Le plancher de la dimension. Plus bas que celui du type, cela crée un monde profond sous le terrain, voir [Le monde profond](#le-monde-profond)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `maxHeight`        | non    | entier, multiple de 16                               | celle du type     | Le bloc situé au-dessus de son sommet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `generatorOptions` | non    | objet, texte ou liste                                | aucun             | Pour `overworld` et les autres, un objet, ou le texte d'un objet tel que la 1.12.2 l'écrivait, avec `seaLevel`, `useLavaOceans`, `oceanFluid` (n'importe quel identifiant de fluide, comme `minecraft:lava` ou un fluide de pack comme `mypack:molten_ruby`, dont le bloc constitue le remplissage des océans et des rivières sous le niveau de la mer ; elle l'emporte sur `useLavaOceans`, et un fluide non chargé est consigné dans le journal, puis `useLavaOceans` décide), et `useCaves`, `useRavines`, `useDungeons`, `useLavaLakes`, `useStrongholds`, `useVillages`, `useMineShafts`, `useTemples`, `useMonuments` et `useMansions` à false pour les exclure de cette dimension, ainsi que les clés de forme du terrain `coordinateScale`, `heightScale`, `upperLimitScale`, `lowerLimitScale`, `mainNoiseScaleX`, `mainNoiseScaleY`, `mainNoiseScaleZ`, `depthNoiseScaleX`, `depthNoiseScaleZ`, `depthNoiseScaleExponent`, `baseSize`, `stretchY`, `biomeDepthWeight`, `biomeDepthOffset`, `biomeScaleWeight` et `biomeScaleOffset`, qui façonnent le relief de cette dimension comme le décrivent les réglages de l'Overworld. Les clés de minerais, `<ore>Size`, `<ore>Count`, `<ore>MinHeight` et `<ore>MaxHeight` pour coal, iron, gold, redstone, diamond, dirt, gravel, granite, diorite et andesite ainsi que `lapisSize`, `lapisCount`, `lapisCenterHeight` et `lapisSpread`, et `dungeonChance`, `lavaLakeChance`, `waterLakeChance` et `useWaterLakes` placent les minerais, donjons et lacs de cette dimension comme le décrivent les réglages de l'Overworld, dans cette seule dimension ; `biomeSize` et `riverSize` valent pour tout le monde et ne sont lus que dans les réglages de l'Overworld. Pour `flat`, les couches, de bas en haut, sous la forme `"minecraft:bedrock"`, `"59*minecraft:stone"`, `"3*minecraft:dirt"`, `"minecraft:grass_block"`, qui est aussi le sol par défaut, ou le texte superflat de 1.12.2, dont le numéro de biome définit le biome et dont les noms `decoration`, `lava_lake` et de structures sont lus comme les lit le `generatorOptions` de l'Overworld |
| `structures`       | non    | booléen                                              | `true`            | Si les structures vanilla se génèrent. `true` : elles se génèrent. `false` : elles ne se génèrent pas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `fillBlock`        | non    | identifiant de bloc                                  | `minecraft:stone` | Pour `cave`, la roche dont le monde est fait. Les minerais vanilla ne remplacent que la pierre, donc un autre bloc n'en reçoit aucun                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `seaLevel`         | non    | entier, 0 à 255                                      | `32`              | Pour `cave`, chaque espace ouvert sous ce niveau est de la mer. `0` ne laisse aucune mer                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `seaFluid`         | non    | identifiant de fluide                                | `minecraft:water` | Pour `cave`, le fluide dont la mer est faite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `dungeonAttempts`  | non    | entier, 0 ou plus                                    | `0`               | Pour `cave`, combien de fois par chunk un donjon vanilla est tenté. La plupart des tentatives ne trouvent pas de place et ne posent rien ; l'Overworld en tente `8`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |

`cave` construit un monde fermé, haut de 256 blocs : de la bedrock scelle le sol et le plafond, chacun épais de un à cinq blocs au hasard, et tout ce qui est entre eux est `fillBlock`, percé par les propres cavernes et tunnels de RDPL. `generatorOptions` ne fait rien pour lui, et sur les versions modernes de cette ligne, `minHeight` et `maxHeight` ne font rien non plus. Avec `structures` à `true`, des mines traversent la roche.

### Le bloc `biomes`

*dimensions*

| Clé         | Requis         | Valeur                                                   | Défaut             | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ----------- | -------------- | -------------------------------------------------------- | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `source`    | non            | `inherit`, `single`, `list`                              | `inherit`          | `inherit` utilise la carte de biomes de l'Overworld quel que soit le type de terrain : une dimension `nether` ou `end` reçoit donc les biomes de l'Overworld sur son propre sol ; `single` utilise un seul biome partout, `list` répartit les biomes de `biomeList` dans la dimension quel que soit le type de terrain, `flat`, `nether` et `end` compris. Sinon, une dimension `flat` ne contient qu'un seul biome, celui de `single` ou celui de son texte superflat                                                                                |
| `biome`     | quand `single` | nom de biome                                             | `minecraft:plains` | Quel est ce biome                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `biomeList` | si `list`      | liste de noms de biome ou d'objets `{"biome", "weight"}` | aucun              | Les seuls biomes que `list` utilise. Chaque région fait environ 256 blocs de large, aux bords arrondis et irréguliers, et reçoit au hasard, d'après la graine du monde, l'un des biomes de la liste en proportion de son `weight` (10 pour un nom seul, comme pour une définition de biome) : à poids égaux, tous sont donc à peu près aussi fréquents, et n'importe lequel peut en border un autre. Un nom qui n'est pas un biome enregistré est consigné dans le journal et ignoré ; s'il n'en reste aucun, la dimension utilise `minecraft:plains` |

### Le bloc `sky`

*dimensions*

| Clé                | Requis | Valeur                           | Défaut  | Rôle                                                                                                                                                                                                                                                                                              |
| ------------------ | ------ | -------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hasSkyLight`      | non    | booléen                          | `true`  | Si la lumière du jour l'atteint. `true` : elle l'atteint. `false` : elle ne l'atteint pas                                                                                                                                                                                                         |
| `surfaceWorld`     | non    | booléen                          | `true`  | Si les cartes et les boussoles se comportent comme dans l'Overworld. `true` : elles le font. `false` : elles ne le font pas                                                                                                                                                                       |
| `respawn`          | non    | booléen                          | `true`  | Si les joueurs réapparaissent ici. `true` : ils réapparaissent. `false` : ils ne réapparaissent pas                                                                                                                                                                                               |
| `respawnDimension` | non    | id de dimension                  | aucun   | Où ils réapparaissent à la place                                                                                                                                                                                                                                                                  |
| `spawning`         | non    | booléen                          | `true`  | Si les mobs apparaissent. `true` : ils apparaissent. `false` : toute apparition est arrêtée, générateurs compris, quoi que dise le groupe `spawning`                                                                                                                                              |
| `nether`           | non    | booléen                          | `false` | `true` : traitée comme le Nether pour les portails et les plafonds. `false` : elle ne l'est pas                                                                                                                                                                                                   |
| `beds`             | non    | booléen                          | `true`  | `true` : les lits fonctionnent normalement. `false` : les lits explosent                                                                                                                                                                                                                          |
| `waterVaporizes`   | non    | booléen                          | `false` | `true` : l'eau placée s'évapore : les seaux et les distributeurs produisent de la vapeur au lieu d'eau, la glace cassée ou fondue ne laisse rien, et la lave coule comme dans le Nether. L'eau déjà présente dans le monde ou générée par le terrain reste. `false` : l'eau placée reste de l'eau |
| `cloudHeight`      | non    | entier                           | `128`   | Où se trouvent les nuages. Un réglage `cloudHeight` qui nomme cette dimension, ou un réglage sans nom, l'emporte sur cette clé                                                                                                                                                                    |
| `cloudColor`       | non    | couleur hexadécimale             | aucun   | Teinte des nuages                                                                                                                                                                                                                                                                                 |
| `cloudSpeed`       | non    | flottant                         | `1.0`   | À quelle vitesse les nuages dérivent. `0` les immobilise, une valeur négative les fait aller en sens inverse                                                                                                                                                                                      |
| `cloudLayers`      | non    | liste d'objets                   | aucun   | Plusieurs couches de nuages. Voir [Brouillard, lumière, nuages et chaleur](#brouillard-lumière-nuages-et-chaleur)                                                                                                                                                                                 |
| `groundLevel`      | non    | entier                           | `63`    | Le niveau de la mer, utilisé pour l'horizon, pour les recherches de point d'apparition et pour l'endroit où se pose une arrivée par passage ou une chute au-dessus du vide                                                                                                                        |
| `movementFactor`   | non    | flottant                         | `1.0`   | Rapport de distance avec l'Overworld. Le Nether utilise 8                                                                                                                                                                                                                                         |
| `fogColor`         | non    | couleur hexadécimale ou `sample` | aucun   | Teinte du brouillard à midi. Elle s'assombrit la nuit comme le brouillard vanilla. `sample` mélange le ciel avec le sol autour du joueur                                                                                                                                                          |
| `showFog`          | non    | booléen                          | `false` | `true` : brouillard épais, comme dans le Nether. `false` : pas de brouillard épais                                                                                                                                                                                                                |
| `fogDensity`       | non    | flottant, 0 à 1                  | `0.0`   | L'épaisseur du brouillard. `0` conserve la distance vanilla, `1` la resserre à 8 blocs                                                                                                                                                                                                            |
| `fogGroundWeight`  | non    | flottant, 0 à 1                  | `0.5`   | Avec `fogColor: sample`, le poids du sol face au ciel                                                                                                                                                                                                                                             |
| `skyColor`         | non    | couleur hexadécimale             | aucun   | Teinte du ciel à midi. Elle s'assombrit la nuit et grisonne sous la pluie et l'orage comme le ciel vanilla                                                                                                                                                                                        |
| `fixedTime`        | non    | entier, ticks                    | aucun   | Verrouille l'heure de la journée                                                                                                                                                                                                                                                                  |
| `sunriseColors`    | non    | booléen                          | `true`  | Si le lever et le coucher du soleil sont teintés. `true` : ils le sont. `false` : ils ne le sont pas                                                                                                                                                                                              |
| `ambientLight`     | non    | flottant, 0 à 1                  | `0.0`   | Lumière minimale partout                                                                                                                                                                                                                                                                          |
| `darkness`         | non    | objet                            | aucun   | Retire le minimum de lumière pour que les lieux non éclairés deviennent noirs. Voir [Obscurité totale](#obscurité-totale)                                                                                                                                                                         |
| `nightVisionColor` | non    | couleur hexadécimale             | aucun   | Tant que le joueur a la Vision nocturne, le ciel et le brouillard prennent cette couleur, qui s'estompe à mesure que l'effet se termine. Dessiné côté client uniquement                                                                                                                           |
| `nightVisionFog`   | non    | booléen                          | `true`  | `true` : `nightVisionColor` colore le brouillard comme le ciel. `false` : seul le ciel la prend, et le brouillard s'éclaircit sous Vision nocturne comme dans vanilla. Dessiné côté client uniquement                                                                                             |
| `lightSkyColor`    | non    | couleur hexadécimale             | aucun   | Teinte de la lumière du jour sur les blocs et les mobs                                                                                                                                                                                                                                            |
| `lightBlockColor`  | non    | couleur hexadécimale             | aucun   | Teinte de la lumière des torches et des autres lumières de blocs                                                                                                                                                                                                                                  |
| `skyFactor`        | non    | flottant, 0 à 1                  | `1.0`   | À quel point la lumière du jour paraît vive. Dessinée uniquement côté client : l'apparition des mobs ne change donc pas                                                                                                                                                                           |
| `starBrightness`   | non    | flottant, 0 à 1                  | aucun   | L'éclat des étoiles                                                                                                                                                                                                                                                                               |
| `sunBrightness`    | non    | flottant, 0 à 1                  | `1.0`   | L'éclat avec lequel le soleil est dessiné                                                                                                                                                                                                                                                         |
| `moonBrightness`   | non    | flottant, 0 à 1                  | `1.0`   | L'éclat avec lequel la lune est dessinée, et, avec `bodies`, tous les corps qui ne définissent pas leur propre `brightness`                                                                                                                                                                       |
| `heat`             | non    | objet                            | aucun   | Une brume de chaleur sur la vue. Voir [Brouillard, lumière, nuages et chaleur](#brouillard-lumière-nuages-et-chaleur)                                                                                                                                                                             |
| `renderSky`        | non    | booléen                          | `true`  | `true` : le ciel, le soleil, la lune et les étoiles sont dessinés. `false` : rien ne dessine le ciel, le soleil, la lune ni les étoiles, ce qui ne laisse que la couleur du brouillard                                                                                                            |
| `renderClouds`     | non    | booléen                          | `true`  | `true` : les nuages sont dessinés. `false` : aucun nuage n'est dessiné                                                                                                                                                                                                                            |
| `renderWeather`    | non    | booléen                          | `true`  | `true` : la pluie et la neige sont dessinées. `false` : ni pluie ni neige ne sont dessinées                                                                                                                                                                                                       |
| `sun`              | non    | objet                            | aucun   | Votre propre soleil. Voir [Le moteur de rendu du ciel](#le-moteur-de-rendu-du-ciel)                                                                                                                                                                                                               |
| `bodies`           | non    | liste d'objets                   | aucun   | Planètes et lunes suspendues dans le ciel. Voir [Le moteur de rendu du ciel](#le-moteur-de-rendu-du-ciel)                                                                                                                                                                                         |
| `stars`            | non    | objet                            | aucun   | Votre propre champ d'étoiles. Voir [Le moteur de rendu du ciel](#le-moteur-de-rendu-du-ciel)                                                                                                                                                                                                      |

### Le moteur de rendu du ciel

*dimensions*

Définir l'un de `sun`, `moon`, `bodies` ou `stars` remplace le ciel vanilla par celui de RDPL, qui dessine le même dôme, la même lueur de l'aube et le même vide que vanilla, mais prend le soleil, les autres corps et les étoiles dans le pack. Il n'est dessiné que côté client, et un serveur dédié ne le charge jamais. `renderSky: false` l'emporte toujours et ne dessine rien, et `renderClouds: false` est la façon d'obtenir un ciel sans nuages.

Sans `bodies`, la lune vanilla et ses phases restent. Avec `bodies`, la liste contient tout ce qui n'est pas le soleil : une liste vide donne donc un ciel sans lune.

```json
{
  "sky": {
    "sun": { "color": "#FFB070", "auraColor": "#FF7A30" }
  }
}
```

`sun.color` teinte le soleil et `sun.auraColor` dépose autour de lui une lueur douce, un voile de soleil. Les deux s'atténuent avec la pluie et `sunBrightness`, comme le soleil. Ils fonctionnent aussi bien dans le ciel vanilla d'une [dimension existante](#dimensions-existantes) que dans celui de RDPL, et une [fenêtre de temps](#le-bloc-time) peut les modifier pendant une partie de la journée. Un corps destiné à faire office d'étoile reçoit la même lueur et les mêmes lignes que le soleil.

```json
{
  "sky": {
    "sun": { "tilt": 10, "roll": 20, "spin": 6, "flip": "horizontal" },
    "bodies": [
      { "texture": "mypack:textures/sky/planet.png", "angle": 60, "tilt": 20, "roll": 30, "spin": -12, "flip": "vertical" },
      { "texture": "mypack:textures/sky/station.png", "angle": 120, "tilt": -10, "gate": "research_mars" }
    ]
  }
}
```

`tilt`, `roll` et `spin` font tourner le soleil, la lune et les corps. `tilt` écarte le soleil ou la lune de sa trajectoire, comme `bodies[].tilt` le fait pour un corps. `roll` fait tourner l'image autour de son centre et `spin` continue de la faire tourner, si bien que l'image suit sa trajectoire sous cet angle. `spin` compte les ticks de jeu, 20 par seconde, donc dormir et `/time` ne le font pas sauter. Les étoiles restent cachées derrière une image tournée. Les clés de la lune sont ignorées quand `bodies` est donné.

Un corps peut attendre la recherche. Donnez-lui `gate`, le nom d'un [passage](#passages), et il reste hors du ciel du joueur tant que ce passage ne lui est pas ouvert. Le passage n'a pas besoin de `dimension`. Une liste donnée par un environnement remplace celle de la dimension, passages compris.

| Clé                    | Requis | Valeur                           | Défaut            | Rôle                                                                                                                                                                                                                                                                                                                                         |
| ---------------------- | ------ | -------------------------------- | ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `sun.texture`          | non    | chemin de texture                | le soleil vanilla | L'image du soleil                                                                                                                                                                                                                                                                                                                            |
| `sun.size`             | non    | flottant                         | `30`              | La moitié de la largeur du soleil à une distance de 100. `0` le cache                                                                                                                                                                                                                                                                        |
| `sun.color`            | non    | couleur hexadécimale             | blanc             | Teinte du soleil                                                                                                                                                                                                                                                                                                                             |
| `sun.gate`             | non    | nom de passage                   | aucun             | Cache le soleil à chaque joueur tant que ce passage ne lui est pas ouvert. Un nom qu'aucun passage ne porte affiche le soleil et consigne une erreur                                                                                                                                                                                         |
| `sun.auraColor`        | non    | couleur hexadécimale             | aucun             | Couleur de la lueur autour du soleil. Sans elle, il n'y a pas de lueur                                                                                                                                                                                                                                                                       |
| `sun.auraSize`         | non    | flottant                         | `1.5`             | Rayon de la lueur en multiple de la demi-largeur du soleil : `8` la rend huit fois plus large que le soleil. `0` masque la lueur                                                                                                                                                                                                             |
| `sun.auraHorizon`      | non    | flottant, degrés                 | `0`               | `0` garde la lueur à pleine force toute la journée. Au-dessus de `0`, elle faiblit avec la hauteur du soleil : pleine à l'horizon, disparue à ce nombre de degrés au-dessus                                                                                                                                                                  |
| `sun.lineCount`        | non    | entier, 0 à 64                   | `0`               | Nombre de fines lignes qui rayonnent depuis le soleil, réparties régulièrement à partir du milieu de ses bords. `8` donne une ligne par coin et par milieu de bord. `0` n'en trace aucune                                                                                                                                                    |
| `sun.lineStart`        | non    | flottant, 0 à 1000               | `0.25`            | Point de départ des lignes, en multiple de `sun.size`, mesuré jusqu'au bord du carré. `0.25` correspond au bord visible de la texture du soleil vanilla, `1` au bord complet du quad de la texture                                                                                                                                           |
| `sun.lineLength`       | non    | flottant, 0 à 1000               | `3`               | Longueur de chaque ligne au-delà de son départ, en multiple de `sun.size`. La ligne s'estompe jusqu'à disparaître à son extrémité. Les lignes suivent l'inclinaison et la rotation du soleil et s'estompent avec la pluie, mais pas à l'horizon : de longues lignes peuvent donc dépasser l'horizon alors que le soleil est juste en dessous |
| `sun.lineWidth`        | non    | flottant, 0 à 10                 | `0.02`            | Largeur totale de la ligne, en fraction de `sun.size`                                                                                                                                                                                                                                                                                        |
| `sun.lineColor`        | non    | couleur hexadécimale             | `#40C0C0C0`       | Couleur des lignes. 8 chiffres donnent de l'ARGB, 6 chiffres une couleur entièrement opaque. L'alpha fixe l'intensité au départ de la ligne                                                                                                                                                                                                  |
| `sun.tilt`             | non    | flottant, degrés                 | `0`               | De combien le soleil s'écarte de sa trajectoire, vers le nord ou le sud, comme `bodies[].tilt` pour un corps                                                                                                                                                                                                                                 |
| `sun.roll`             | non    | flottant, degrés                 | `0`               | Fait tourner l'image du soleil autour de son propre centre, dans le sens des aiguilles d'une montre                                                                                                                                                                                                                                          |
| `sun.spin`             | non    | flottant, degrés par seconde     | `0`               | Continue de faire tourner l'image, s'ajoute à `roll`. Une valeur négative la fait tourner dans l'autre sens                                                                                                                                                                                                                                  |
| `sun.flip`             | non    | `horizontal`, `vertical`, `both` | aucun             | Retourne l'image de gauche à droite, de haut en bas ou les deux. La casse n'a pas d'importance. Une valeur inconnue est consignée dans le journal et laisse l'image intacte                                                                                                                                                                  |
| `moon.texture`         | non    | chemin de texture                | la lune vanilla   | Une planche des huit phases de la lune, quatre en largeur et deux en hauteur. Sans elle, la lune vanilla est dessinée                                                                                                                                                                                                                        |
| `moon.size`            | non    | flottant                         | `20`              | La moitié de la largeur de la lune à une distance de 100. `0` la masque. Ignoré avec `bodies`                                                                                                                                                                                                                                                |
| `moon.tilt`            | non    | flottant, degrés                 | `0`               | De combien la lune vanilla s'écarte de sa trajectoire, comme `sun.tilt`. Ignoré avec `bodies`                                                                                                                                                                                                                                                |
| `moon.roll`            | non    | flottant, degrés                 | `0`               | Fait tourner l'image de la lune autour de son propre centre, dans le sens des aiguilles d'une montre. Ignoré avec `bodies`                                                                                                                                                                                                                   |
| `moon.spin`            | non    | flottant, degrés par seconde     | `0`               | Continue de faire tourner l'image de la lune, comme `sun.spin`. Ignoré avec `bodies`                                                                                                                                                                                                                                                         |
| `moon.flip`            | non    | `horizontal`, `vertical`, `both` | aucun             | Retourne l'image de gauche à droite, de haut en bas ou les deux. La casse n'a pas d'importance. Une valeur inconnue est consignée dans le journal et laisse l'image intacte. Ignoré avec `bodies`                                                                                                                                            |
| `bodies[].texture`     | oui    | chemin de texture                |                   | L'image du corps                                                                                                                                                                                                                                                                                                                             |
| `bodies[].size`        | non    | flottant                         | `20`              | La moitié de sa largeur à une distance de 100. La lune vanilla vaut `20`                                                                                                                                                                                                                                                                     |
| `bodies[].angle`       | non    | flottant, degrés                 | `180`             | À quelle distance, le long de la trajectoire du soleil, il se trouve derrière lui. `180` est l'emplacement de la lune vanilla. Avec `followsTime` à `false`, il se mesure depuis la verticale, de sorte que `0` est le zénith et `90` l'horizon                                                                                              |
| `bodies[].tilt`        | non    | flottant, degrés                 | `0`               | À quelle distance il se trouve de la trajectoire du soleil, vers le nord ou le sud                                                                                                                                                                                                                                                           |
| `bodies[].followsTime` | non    | booléen                          | `true`            | `true` : il tourne avec le soleil. `false` : il reste immobile dans le ciel au lieu de tourner avec le soleil                                                                                                                                                                                                                                |
| `bodies[].gate`        | non    | nom de passage                   | aucun             | Masque le corps à chaque joueur tant que ce passage ne lui est pas ouvert. Un nom qu'aucun passage ne porte affiche le corps et consigne une erreur                                                                                                                                                                                          |
| `bodies[].brightness`  | non    | flottant, 0 à 1                  | `moonBrightness`  | Luminosité de ce corps à l'affichage, à la place de `moonBrightness` et non multipliée par lui. Si absent, le corps prend `moonBrightness`                                                                                                                                                                                                   |
| `bodies[].auraColor`   | non    | couleur hexadécimale             | aucun             | Couleur d'une lueur autour du corps, comme [`sun.auraColor`](#le-moteur-de-rendu-du-ciel). Sans elle, pas de lueur                                                                                                                                                                                                                           |
| `bodies[].auraSize`    | non    | flottant                         | `1.5`             | Rayon de la lueur en multiple de `bodies[].size`, comme `sun.auraSize`. `0` la masque. Sans effet sans `bodies[].auraColor`                                                                                                                                                                                                                  |
| `bodies[].auraHorizon` | non    | flottant, degrés                 | `0`               | Si défini, la lueur s'estompe avec la hauteur du corps, comme `sun.auraHorizon`. `0` garde la lueur constante                                                                                                                                                                                                                                |
| `bodies[].lineCount`   | non    | entier, 0 à 64                   | `0`               | Nombre de fines lignes qui rayonnent du corps, comme `sun.lineCount`. `0` n'en trace aucune                                                                                                                                                                                                                                                  |
| `bodies[].lineStart`   | non    | flottant, 0 à 1000               | `0.25`            | Point de départ des lignes, en multiple de `bodies[].size`, comme `sun.lineStart`                                                                                                                                                                                                                                                            |
| `bodies[].lineLength`  | non    | flottant, 0 à 1000               | `3`               | Longueur de chaque ligne au-delà de son départ, en multiple de `bodies[].size`, comme `sun.lineLength`. La ligne s'estompe jusqu'à disparaître à son extrémité                                                                                                                                                                               |
| `bodies[].lineWidth`   | non    | flottant, 0 à 10                 | `0.02`            | Largeur totale de la ligne, en fraction de `bodies[].size`, comme `sun.lineWidth`                                                                                                                                                                                                                                                            |
| `bodies[].lineColor`   | non    | couleur hexadécimale             | `#40C0C0C0`       | Couleur des lignes, comme `sun.lineColor`. 8 chiffres donnent de l'ARGB, 6 chiffres une couleur entièrement opaque                                                                                                                                                                                                                           |
| `bodies[].roll`        | non    | flottant, degrés                 | `0`               | Fait tourner son image autour de son propre centre, dans le sens des aiguilles d'une montre. Un anneau donné par `body` reste tel quel                                                                                                                                                                                                       |
| `bodies[].spin`        | non    | flottant, degrés par seconde     | `0`               | Continue de faire tourner l'image, s'ajoute à `roll`. Une valeur négative la fait tourner dans l'autre sens                                                                                                                                                                                                                                  |
| `bodies[].flip`        | non    | `horizontal`, `vertical`, `both` | aucun             | Retourne l'image de gauche à droite, de haut en bas ou les deux. La casse n'a pas d'importance. Une valeur inconnue est consignée dans le journal et laisse l'image intacte                                                                                                                                                                  |
| `stars.count`          | non    | entier                           | `1500`            | Combien d'étoiles                                                                                                                                                                                                                                                                                                                            |
| `stars.size`           | non    | flottant                         | `0.15`            | La plus petite étoile ; la plus grande est encore deux tiers plus grosse                                                                                                                                                                                                                                                                     |

### Brouillard, lumière, nuages et chaleur

*dimensions*

Ces clés se placent dans le bloc `sky` à côté des plus anciennes, qui continuent de fonctionner comme avant. Elles ne sont toutes dessinées que côté client : un serveur dédié les ignore donc et aucune sauvegarde ne change.

```json
{
  "sky": {
    "fogColor": "sample",
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 },
    "fogDimsSky": 0.8
  }
}
```

`fogColor: "sample"` lit les blocs du dessus dans un carré de 33 par 33 blocs autour du joueur une fois par seconde, éclaire leurs couleurs de carte selon l'heure de la journée et les mélange avec la couleur du ciel. Le brouillard glisse progressivement vers chaque nouvel échantillon. `fogDensity` fonctionne avec une couleur de brouillard échantillonnée, définie ou absente. Sous l'eau, dans la lave et pendant la cécité, le brouillard vanilla reste.

`lightSkyColor` et `lightBlockColor` teintent la carte de lumière : chaque bloc éclairé et chaque mob prend donc la teinte. `skyFactor` modifie l'éclat apparent de la lumière du jour, tandis que le niveau de lumière que le serveur compte pour l'apparition et les cultures reste le même.

Sans `cloudLayers`, `cloudSpeed` change la vitesse de l'unique couche vanilla à `cloudHeight`. Avec `cloudLayers`, chaque entrée est une couche à part entière, et `cloudHeight`, `cloudSpeed` et `cloudColor` comblent ce qu'une entrée omet. `renderClouds: false` n'en dessine toujours aucune.

`sunBrightness` et `moonBrightness` atténuent le soleil et la lune en plus de l'atténuation vanilla due à la pluie, dans le ciel vanilla comme dans le vôtre issu du [moteur de rendu du ciel](#le-moteur-de-rendu-du-ciel).

`fogDimsSky` permet à un brouillard épais de cacher le ciel. Le soleil, la lune, les astres et les étoiles de [votre propre ciel](#le-moteur-de-rendu-du-ciel), la [skybox et l'aurore](#skybox-aurore-et-arc-en-ciel) s'estompent selon `fogDimsSky` multiplié par la densité du brouillard en vigueur, une [fenêtre horaire](#le-bloc-time) comprise, et la skybox prend la couleur du brouillard en s'estompant. L'arc-en-ciel ne s'estompe pas avec lui.

`heat` pose une brume ondulante sur la vue tant que le joueur se tient dans un biome au moins aussi chaud que `minTemperature`. Un désert vaut 2,0 et les plaines 0,8. La brume apparaît et disparaît en fondu sur quelques secondes et reste désactivée sous l'eau. Elle exige la prise en charge des shaders par la carte graphique et reste désactivée tant qu'un autre shader plein écran, comme la vue spectateur, est actif.

`mode` décide où la brume se pose. `screen` déforme une bande fixe dans le bas de l'écran, où que le joueur regarde. `world` suit le terrain : ce qui se trouve à moins de `startDistance` blocs reste net, la brume s'intensifie vers le bord lointain de la distance d'affichage, là où le brouillard se referme, et le ciel n'est jamais touché, que le joueur regarde vers le bas, droit devant ou vers le haut.

| Clé                    | Requis | Valeur               | Défaut        | Rôle                                                                                                                              |
| ---------------------- | ------ | -------------------- | ------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `cloudLayers[].height` | non    | flottant             | `cloudHeight` | Où se trouve la couche                                                                                                            |
| `cloudLayers[].speed`  | non    | flottant             | `cloudSpeed`  | À quelle vitesse elle dérive. `0` l'immobilise, une valeur négative la fait aller en sens inverse                                 |
| `cloudLayers[].color`  | non    | couleur hexadécimale | `cloudColor`  | Sa teinte                                                                                                                         |
| `heat.strength`        | non    | flottant, 0 à 1      | `0.1`         | L'intensité de la brume                                                                                                           |
| `heat.minTemperature`  | non    | flottant             | `1.5`         | La température de biome la plus basse qui produit une brume                                                                       |
| `heat.dayOnly`         | non    | booléen              | `true`        | `true` : la brume s'estompe avec la lumière du jour et disparaît la nuit. `false` : elle ne s'estompe pas avec la lumière du jour |
| `heat.mode`            | non    | texte                | `screen`      | Où la brume se pose, `screen` ou `world`                                                                                          |
| `heat.startDistance`   | non    | flottant             | `32`          | En mode `world`, à combien de blocs de distance la brume commence                                                                 |
| `fogDimsSky`           | non    | flottant, de 0 à 1   | `0`           | Ce que le brouillard estompe du ciel. `0` le laisse intact                                                                        |

### Obscurité totale

*dimensions*

```json
{
  "id": 0,
  "sky": {
    "darkness": {
      "mode": "moon",
      "moonLight": [0.0, 0.025, 0.05, 0.075, 0.1],
      "grayNight": false,
      "gamma": 0.0
    }
  }
}
```

`darkness` retire la lumière minimale que le jeu ajoute partout : une grotte ou une pièce sans torche est noire, et seules la lumière des blocs et celle du ciel restent visibles. Sans cette clé, la dimension garde son aspect habituel. Elle s'applique aux dimensions propres à RDPL et, au moyen d'un fichier pour une [dimension existante](#dimensions-existantes), à l'overworld, au Nether, à l'End et aux dimensions d'autres mods ; une dimension sans un tel fichier garde sa lumière habituelle. Elle est dessinée uniquement côté client : le niveau de lumière que le serveur compte pour l'apparition des mobs et les cultures ne change pas.

`mode` décide du sort de la lumière du ciel la nuit. `full` la réduit elle aussi à rien. `block` garde la lumière nocturne du ciel de vanilla et retire seulement le plancher sous la lumière des blocs. `moon` règle la lumière nocturne du ciel selon la lune : `moonLight` contient cinq valeurs pour 0, 25, 50, 75 et 100 % de lune visible, de `0` (noir) à `1` (aussi clair qu'en plein jour), si bien qu'à `0` la nouvelle lune est d'un noir complet.

Dans le Nether, `darkness` retire aussi son propre plancher de lumière, plus élevé, sauf si le fichier définit `ambientLight`, qui décide alors. Dans l'End, la lueur uniforme, qui éclaire un peu tout, reste en place ; avec `endGlow` à `false`, elle disparaît aussi. La vision nocturne éclaire toujours l'obscurité.

`grayNight`, en mode `block` et `moon`, dessine en gris les lieux éclairés par le ciel au lieu du léger bleu de la nuit vanilla ; en mode `block`, elle les éclaircit aussi un peu. En mode `full`, le même gris apparaît tant que le joueur a la vision nocturne. `gamma` fixe le réglage de luminosité à cette valeur tant que le joueur est dans la dimension, et le curseur des paramètres vidéo l'affiche sans pouvoir être déplacé.

| Clé                  | Requis | Valeur                      | Défaut                           | Rôle                                                                                                           |
| -------------------- | ------ | --------------------------- | -------------------------------- | -------------------------------------------------------------------------------------------------------------- |
| `darkness.mode`      | non    | texte                       | `full`                           | `full`, `block` ou `moon`, comme ci-dessus                                                                     |
| `darkness.moonLight` | non    | liste de 5 flottants, 0 à 1 | `[0.0, 0.075, 0.15, 0.225, 0.3]` | En mode `moon`, la lumière nocturne du ciel à 0, 25, 50, 75 et 100 % de lune                                   |
| `darkness.grayNight` | non    | booléen                     | `false`                          | `true` : lumière nocturne du ciel grise en mode `block` et `moon`. `false` : la lumière nocturne reste normale |
| `darkness.endGlow`   | non    | booléen                     | `true`                           | `true` : dans l'End, garde la lueur uniforme. `false` : la supprime                                            |
| `darkness.gamma`     | non    | flottant, 0 à 1             | aucun                            | Fixe le réglage de luminosité dans cette dimension                                                             |

### Neige, fluides, étoiles et éclairs

*dimensions*

Ces clés se placent elles aussi dans le bloc `sky` et ne sont, elles aussi, dessinées que côté client.

```json
{
  "sky": {
    "snowColor": "#C8E0FF",
    "waterFogColor": "#103040",
    "lavaFogColor": "#802000",
    "starColor": "#FFE0A0",
    "starTwinkle": 0.5,
    "lightningColor": "#A080FF",
    "grassTint": "#A0FF80",
    "foliageTint": "#E0A040",
    "birchTint": "#C0D060"
  }
}
```

`birchTint` multiplie à part la couleur des feuilles de bouleau. Sans cette clé, elles prennent `foliageTint` comme toutes les autres feuilles.

`grassTint` multiplie la couleur de l'herbe, de l'herbe haute, des fougères et de la canne à sucre, et `foliageTint` celle des feuilles et des vignes. La couleur propre du biome reste visible, et les deux clés fonctionnent dans le `sky` d'un environnement, ce qui permet à une saison de changer les plantes. Les objets tenus en main et dans les menus gardent leurs couleurs.

`snowColor` teinte les couches de neige et les blocs de neige au sol. Le `snowColor` propre à un biome l'emporte sur celui de la dimension, et les couleurs se fondent aux frontières entre biomes, comme pour l'herbe.

`waterFogColor` et `lavaFogColor` remplacent la couleur du brouillard que voit la caméra sous l'eau ou dans la lave. La nuit, la profondeur et la vision nocturne continuent de l'assombrir ou de l'éclaircir, comme pour la couleur vanilla.

Dans cette version, `waterFogColor` remplace dans toute la dimension le `water_fog_color` que chaque biome porte dans ses `effects`. Sans la clé, le `water_fog_color` d'un JSON de biome vanilla fonctionne comme d'habitude.

`starColor` teinte les étoiles, dans le ciel vanilla comme dans le vôtre issu du [moteur de rendu du ciel](#le-moteur-de-rendu-du-ciel). `starTwinkle` les fait scintiller : les étoiles se répartissent en huit groupes qui faiblissent et se ravivent chacun à son rythme, et la valeur indique jusqu'où elles faiblissent ; à `1`, un groupe s'éteint complètement au plus bas.

`lightningColor` teinte les éclairs.

| Clé              | Requis | Valeur                              | Défaut         | Rôle                                                                                                                           |
| ---------------- | ------ | ----------------------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `snowColor`      | non    | couleur hexadécimale                | blanc          | Teinte des couches et des blocs de neige                                                                                       |
| `waterFogColor`  | non    | couleur hexadécimale                | celle du biome | Couleur du brouillard sous l'eau                                                                                               |
| `lavaFogColor`   | non    | couleur hexadécimale                | `991A00`       | Couleur du brouillard dans la lave                                                                                             |
| `starColor`      | non    | couleur hexadécimale                | blanc          | Teinte des étoiles                                                                                                             |
| `starTwinkle`    | non    | flottant, 0 à 1                     | `0.0`          | Jusqu'où les étoiles faiblissent en scintillant. `0` les garde fixes                                                           |
| `grassTint`      | non    | couleur hexadécimale                | blanc          | Multiplie la couleur de l'herbe, de l'herbe haute, des fougères et de la canne à sucre                                         |
| `foliageTint`    | non    | couleur hexadécimale                | blanc          | Multiplie la couleur des feuilles et des vignes                                                                                |
| `birchTint`      | non    | couleur hexadécimale                | `foliageTint`  | Multiplie la couleur des feuilles de bouleau                                                                                   |
| `tintMode`       | non    | `multiply`, `overlay` ou `absolute` | `multiply`     | Comment les trois teintes de plante se combinent à la couleur propre de la plante : multipliées, superposées, ou la remplaçant |
| `lightningColor` | non    | couleur hexadécimale                | `737380`       | Teinte des éclairs                                                                                                             |

### Skybox, aurore et arc-en-ciel

*dimensions*

Ces clés se placent elles aussi dans le bloc `sky`, et elles aussi ne sont dessinées que côté client.

```json
{
  "sky": {
    "skybox": {
      "flip": "both",
      "up": "mypack:textures/sky/up.png",
      "down": "mypack:textures/sky/down.png",
      "north": "mypack:textures/sky/north.png",
      "east": "mypack:textures/sky/east.png",
      "south": "mypack:textures/sky/south.png",
      "west": "mypack:textures/sky/west.png",
      "yaw": 90
    },
    "aurora": {
      "color": "#40FF90",
      "topColor": "#8040FF",
      "yaw": 90
    },
    "rainbow": true
  }
}
```

`skybox` peint vos propres images sur le ciel, derrière la lueur de l'aube, le soleil, la lune et les étoiles. Donnez les six faces d'un cube sous forme de chemins de texture complets, disposées comme le cube déplié : `up` touche le bord supérieur de `north`, `down` son bord inférieur, `west` se trouve à sa gauche et `east` à sa droite, avec `south` après `east`. Ou donnez seulement `panorama`, une image 2:1 enroulée autour de tout le ciel : son bord gauche regarde le nord et elle tourne dans le sens des aiguilles d'une montre par l'est, le sud et l'ouest ; sa ligne du haut est à la verticale au-dessus et celle du bas à la verticale en dessous. Une skybox à laquelle il manque une face et qui n'a pas de panorama est ignorée, avec une erreur dans le journal.

`aurora` suspend la nuit des rideaux lumineux bas sur le ciel du nord. Ils ondulent lentement, apparaissent quand le soleil se couche et disparaissent le jour et sous la pluie. `color` est la couleur à leur pied, `topColor` celle vers laquelle ils s'estompent en haut.

`rainbow` affiche un arc-en-ciel à l'opposé du soleil dès que la pluie s'arrête en journée. Il s'estompe dans les deux minutes qui suivent la fin de la pluie, et une nouvelle averse l'efface.

La skybox, l'aurore et l'arc-en-ciel peuvent chacun attendre la recherche, comme un [corps](#le-moteur-de-rendu-du-ciel). Donnez-lui `gate`, le nom d'un [passage](#passages), et il ne s'affiche qu'une fois ce passage ouvert pour le joueur. Pour l'arc-en-ciel, écrivez un objet à la place de `true`.

```json
{
  "sky": {
    "aurora": { "gate": "research_aurora" },
    "rainbow": { "gate": "research_rainbow" }
  }
}
```

Aucune clé vanilla ne donne à une dimension ses propres images de ciel, une aurore ou un arc-en-ciel, ces clés fonctionnent donc de la même façon sur toutes les versions.

`skybox.yaw` fait tourner la skybox dans le sens des aiguilles d'une montre, vue de dessus, `skybox.pitch` l'incline autour de l'axe est-ouest et `skybox.roll` autour de l'axe nord-sud, et `skybox.spin` continue de la faire tourner autour de son propre pôle, après `pitch` et `roll`, en degrés par seconde de temps de jeu ; une valeur positive la fait tourner dans le sens des aiguilles d'une montre, vue de dessus, comme `yaw`. Avec `skybox.followsTime` à `true`, elle tourne au fil de la journée avec les étoiles. `aurora.yaw` fait tourner les rideaux dans le sens des aiguilles d'une montre, vus de dessus. L'arc-en-ciel, la lueur de l'aube et les étoiles ne tournent pas.

```json
{
  "sky": {
    "skybox": { "panorama": "mypack:textures/sky/panorama.png" }
  }
}
```

| Clé                  | Requis | Valeur                           | Défaut   | Rôle                                                                                                                                                                                                                                    |
| -------------------- | ------ | -------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skybox.<face>`      | non    | chemin de texture                | aucun    | Une face du cube : `up`, `down`, `north`, `east`, `south` ou `west`. Les six sont nécessaires                                                                                                                                           |
| `skybox.panorama`    | non    | chemin de texture                | aucun    | Une image enroulée autour de tout le ciel, à la place des faces                                                                                                                                                                         |
| `skybox.yaw`         | non    | flottant, degrés                 | `0`      | Fait tourner la skybox dans le sens des aiguilles d'une montre, vue de dessus                                                                                                                                                           |
| `skybox.pitch`       | non    | flottant, degrés                 | `0`      | Incline la skybox autour de l'axe est-ouest                                                                                                                                                                                             |
| `skybox.roll`        | non    | flottant, degrés                 | `0`      | Incline la skybox autour de l'axe nord-sud                                                                                                                                                                                              |
| `skybox.spin`        | non    | flottant, degrés par seconde     | `0`      | Continue de faire tourner la skybox autour de son propre pôle, après `pitch` et `roll`, en degrés par seconde de temps de jeu ; une valeur positive la fait tourner dans le sens des aiguilles d'une montre, vue de dessus, comme `yaw` |
| `skybox.flip`        | non    | `horizontal`, `vertical`, `both` | aucun    | Retourne chaque face ou le panorama de gauche à droite, de haut en bas ou les deux. La casse n'a pas d'importance. Une valeur inconnue est consignée dans le journal et laisse l'image intacte                                          |
| `skybox.followsTime` | non    | booléen                          | `false`  | `true` : la skybox tourne au fil de la journée avec les étoiles. `false` : elle ne tourne pas                                                                                                                                           |
| `aurora.color`       | non    | couleur hexadécimale             | `40FF90` | Couleur au pied des rideaux                                                                                                                                                                                                             |
| `aurora.topColor`    | non    | couleur hexadécimale             | `8040FF` | Couleur en haut, là où les rideaux s'estompent                                                                                                                                                                                          |
| `aurora.yaw`         | non    | flottant, degrés                 | `0`      | Fait tourner les rideaux dans le sens des aiguilles d'une montre, vus de dessus. `0` est le nord                                                                                                                                        |
| `rainbow`            | non    | booléen ou objet                 | `false`  | `true` ou un objet : affiche un arc-en-ciel après la pluie. `false` : pas d'arc-en-ciel                                                                                                                                                 |
| `skybox.gate`        | non    | nom de passage                   | aucun    | Cache la skybox à chaque joueur tant que ce passage ne lui est pas ouvert. Un nom qu'aucun passage ne porte l'affiche et consigne une erreur                                                                                            |
| `aurora.gate`        | non    | nom de passage                   | aucun    | Idem pour l'aurore                                                                                                                                                                                                                      |
| `rainbow.gate`       | non    | nom de passage                   | aucun    | Idem pour l'arc-en-ciel                                                                                                                                                                                                                 |

### Le bloc `physics`

*dimensions*

| Clé            | Requis | Valeur                  | Défaut         | Rôle                                                                                           |
| -------------- | ------ | ----------------------- | -------------- | ---------------------------------------------------------------------------------------------- |
| `gravity`      | non    | flottant, supérieur à 0 | `1.0`          | Accélération de chute ici, en multiplicateur de celle de vanilla. `0.17` est proche de la Lune |
| `fallDamage`   | non    | flottant, supérieur à 0 | `1.0`          | Dégâts de chute ici, en multiplicateur                                                         |
| `arrowGravity` | non    | flottant, supérieur à 0 | suit `gravity` | À quelle vitesse les flèches chutent ici, en multiplicateur                                    |

Ce sont les mêmes multiplicateurs que les clés de modèle de monde `worldGravity` et `worldFallDamage`, définis sur la dimension. La ligne `dimension=value` d'un modèle de monde pour cette dimension l'emporte toujours ; une valeur de modèle de monde sans nom ne couvre que les dimensions qui ne définissent rien par elles-mêmes.

### Dégâts dans le noir

*dimensions*

```json
{
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05 }
}
```

Un joueur qui se tient là où la lumière est égale ou inférieure à `brightness` perd `damage` toutes les `interval` ticks. Les joueurs en mode créatif ou spectateur sont épargnés, de même que tout le monde lorsque le mod Grue est installé. Grue chasse alors dans le noir à la place ; ajoutez l'identifiant de la dimension à la liste blanche de dimensions de Grue. `brightness` est la lumière dans laquelle se tient le joueur, de 0 à 1 : avec `ambientLight` à `0`, `0.05` correspond à peu près au niveau de lumière 2 ou moins. Les dégâts ignorent l'armure, et seul le serveur les calcule, si bien que les joueurs sans le mod les subissent aussi.

| Clé                      | Requis | Valeur                                | Défaut | Rôle                                                                                                                                                                                      |
| ------------------------ | ------ | ------------------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `darkDamage.damage`      | non    | flottant, supérieur à 0               | `2.0`  | Points de vie retirés par coup. `2.0` vaut un cœur                                                                                                                                        |
| `darkDamage.interval`    | non    | entier, ticks, 1 ou plus              | `100`  | Ticks entre deux coups. `100` vaut 5 secondes                                                                                                                                             |
| `darkDamage.brightness`  | non    | flottant, 0 à 1                       | `0.05` | Blesse à cette lumière ou plus sombre                                                                                                                                                     |
| `darkDamage.immunity`    | non    | nom de potion                         | aucun  | Un joueur avec cet effet ne subit aucun dégât d'obscurité. Identique à [exposition](05-creatures-and-hazards.md#expositions) `immunity`                                                   |
| `darkDamage.immuneItems` | non    | liste de noms d'objets                | aucun  | Un joueur qui porte ou tient l'un de ces objets (emplacements d'armure, les deux mains et les emplacements Curios) ne subit aucun dégât d'obscurité. Un nom peut aussi être `#tag` ou `*` |
| `darkDamage.immuneTeams` | non    | liste de noms d'équipes du scoreboard | aucun  | Les membres de ces équipes ne subissent aucun dégât d'obscurité                                                                                                                           |

### Événements du ciel

*dimensions*

```json
{
  "skyEvents": [
    { "type": "star", "chance": 0.3, "per": "player_minute", "night": true, "item": "mypack:fallen_star",
      "height": [32, 64], "sound": "mypack:star_fall", "trail": "firework" },
    { "type": "meteor", "chance": { "day": 0.004, "night": 0.007 }, "graceDays": 10, "radius": 1000,
      "keepOff": { "chunks": 14, "ticks": 12000 }, "block": "minecraft:magma_block", "trail": "flame",
      "structures": [ { "template": "mypack:meteor_small", "weight": 3 }, { "template": "mypack:meteor_big", "weight": 1 } ],
      "explosion": 4.0, "summons": [ { "entity": "minecraft:zombie", "min": 1, "max": 3 } ],
      "message": "A meteor has struck the ground!", "sound": "mypack:meteor_impact", "locateAs": "meteor",
      "afterVisit": { "dimension": "mypack:ruby", "chance": { "day": 0.01, "night": 0.02 } } }
  ]
}
```

Une étoile peut apporter de la lumière avec `lightBlock`, comme dans `{ "type": "star", "item": "mypack:fallen_star", "lightBlock": "mypack:star_light" }` : environ deux fois par seconde, tant qu'une étoile tombée de cet événement repose ou tombe dans la dimension, ce bloc est placé dans la case d'air où elle se trouve, puis retiré dès que l'étoile bouge ou est ramassée. Faites de `lightBlock` un bloc invisible avec un niveau de `light` et sans collision (`opaque` et `fullCube` à false, `lightOpacity` 0, petites `bounds`). Le jeu ne retient les cases éclairées que tant qu'il tourne ; après un redémarrage, un bloc de lumière oublié reste donc jusqu'à ce que quelque chose l'enlève. Donnez au bloc un `randomTick` (une clé de bloc) qui le change en `minecraft:air` (par exemple avec `chance` `0.5`) pour qu'il s'efface seul. Un météore n'a pas besoin de cette clé, car son `block` qui tombe peut être un bloc avec un niveau de `light`.

`afterVisit` change la chance dès qu'un joueur est allé dans la dimension nommée, à n'importe quel moment depuis le début du monde : la dimension est un nom ou un id comme dans les listes `dimensions`, et sa `chance` prend les deux mêmes formes que celle de l'événement (un nombre, ou `day` et `night`) ; si elle manque, celle de l'événement reste. Jusque-là, c'est la `chance` de l'événement qui vaut.

Chaque minute, chaque joueur a une `chance` de voir tomber une étoile : un objet du genre `item` apparaît à 16 à 48 blocs de lui, à `height` blocs au-dessus de lui, et tombe au sol dans une traînée de particules, où n'importe qui peut le ramasser. Les étoiles sont des objets lâchés ordinaires et la traînée est faite de particules ordinaires, si bien que les joueurs sans le mod les voient aussi. Le tirage est fait pour chaque joueur de la dimension, uniquement quand la dimension (ou son [environnement](#environnements)) liste l'événement. L'étoile filante est un objet normal, donc elle est sauvegardée avec le monde comme tout autre objet lâché ; après un redémarrage, elle reste là où elle est tombée mais n'affiche plus de traînée.

Un météore est un bloc qui fonce vers le sol et frappe : il explose, laisse une structure et peut emporter des créatures avec lui. Il tombe à moins de `radius` blocs du joueur pour lequel le tirage a été fait. Si cet endroit est hors d'un terrain chargé, le météore attend et frappe la première fois que l'endroit est chargé, si bien que les météores tombent aussi là où personne ne se trouve ; `locateAs` rend chaque météore repérable avec `/rdplserver locate <nom>`, y compris ceux qui attendent. `keepOff` empêche un second météore de tomber près d'un récent. Aucun météore ne tombe pendant les `graceDays` premiers jours du monde. Un météore encore en l'air quand le serveur s'arrête, ou quand sa zone se décharge, est sauvegardé avec le monde et poursuit sa chute, avec sa traînée, quand la zone est de nouveau chargée ; ce qu'il fait à l'impact est décidé au moment du tirage. Les météores sont des blocs qui tombent, des particules, des explosions et du texte de chat ordinaires, si bien que les joueurs sans le mod les voient aussi, tant que `block` est un bloc vanilla.

| Clé                                 | Requis | Valeur                                                                         | Défaut                  | Rôle                                                                                                                                          |
| ----------------------------------- | ------ | ------------------------------------------------------------------------------ | ----------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `skyEvents[].type`                  | oui    | `star`, `meteor`                                                               | aucun                   | Le genre d'événement. Les entrées d'un autre type sont ignorées                                                                               |
| `skyEvents[].item`                  | oui    | identifiant d'objet                                                            | aucun                   | L'objet qui tombe. Étoiles uniquement                                                                                                         |
| `skyEvents[].chance`                | non    | nombre décimal de 0 à 1, ou { "day": nombre décimal, "night": nombre décimal } | `0.3`                   | Chance par joueur à chaque fois. `1` vaut à chaque fois. La forme objet donne une chance le jour et une chance la nuit                        |
| `skyEvents[].per`                   | non    | `player_minute`                                                                | `player_minute`         | Fréquence du tirage : une fois par minute pour chaque joueur                                                                                  |
| `skyEvents[].night`                 | non    | booléen                                                                        | `false`                 | `true` ne laisse l'événement se produire que la nuit (une chance de jour de 0)                                                                |
| `skyEvents[].height`                | non    | `[min, max]`, 1 à 256                                                          | `[32, 64]`              | Blocs au-dessus du joueur où apparaît une étoile, ou au-dessus du sol où apparaît un météore                                                  |
| `skyEvents[].sound`                 | non    | identifiant de son                                                             | aucun                   | Son joué près du joueur quand une étoile tombe, ou à l'endroit où un météore frappe                                                           |
| `skyEvents[].trail`                 | non    | nom de particule                                                               | aucun                   | Particule laissée le long de la chute, comme `firework`                                                                                       |
| `skyEvents[].lightBlock`            | non    | identifiant de bloc                                                            | aucun                   | Étoiles uniquement. Un bloc placé, pour la lumière, dans la case d'air où une étoile repose ou tombe, et retiré quand elle bouge ou disparaît |
| `skyEvents[].afterVisit.dimension`  | non    | nom ou id de dimension                                                         | aucun                   | Dès qu'un joueur a visité cette dimension, `afterVisit.chance` remplace `chance`. Obligatoire si `afterVisit` est donné                       |
| `skyEvents[].afterVisit.chance`     | non    | nombre décimal de 0 à 1, ou { "day": nombre décimal, "night": nombre décimal } | celle de l'événement    | La chance utilisée après la visite. `night` à `true` sur l'événement met toujours la valeur du jour à zéro                                    |
| `skyEvents[].graceDays`             | non    | nombre entier, 0 ou plus                                                       | `0`                     | Météores uniquement. Jours au début du monde où aucun météore ne tombe                                                                        |
| `skyEvents[].radius`                | non    | nombre entier, 0 à 100000                                                      | `128`                   | Météores uniquement. Blocs à partir du joueur où le météore peut tomber                                                                       |
| `skyEvents[].block`                 | non    | identifiant de bloc                                                            | `minecraft:magma_block` | Météores uniquement. Le bloc qui tombe                                                                                                        |
| `skyEvents[].keepOff.chunks`        | non    | nombre entier                                                                  | `0`                     | Météores uniquement. Aucun autre météore ne tombe à moins de ce nombre de chunks de celui-ci. `0` désactive                                   |
| `skyEvents[].keepOff.ticks`         | non    | nombre entier                                                                  | `0`                     | Météores uniquement. Durée de maintien de `keepOff.chunks`, en ticks                                                                          |
| `skyEvents[].structures`            | non    | tableau d'objets                                                               | aucun                   | Météores uniquement. Structures laissées à l'impact, une choisie selon son poids, centrée sur le point d'impact                               |
| `skyEvents[].structures[].template` | oui    | identifiant de modèle de structure                                             | aucun                   | La structure                                                                                                                                  |
| `skyEvents[].structures[].weight`   | non    | nombre entier, 1 ou plus                                                       | `1`                     | Probabilité d'être choisie                                                                                                                    |
| `skyEvents[].explosion`             | non    | nombre décimal, 0 à 16                                                         | `0`                     | Météores uniquement. Puissance de l'explosion à l'impact (la TNT vaut 4). `0` n'en fait aucune                                                |
| `skyEvents[].summons`               | non    | tableau d'objets                                                               | aucun                   | Météores uniquement. Créatures qui apparaissent à l'impact                                                                                    |
| `skyEvents[].summons[].entity`      | oui    | identifiant d'entité                                                           | aucun                   | La créature                                                                                                                                   |
| `skyEvents[].summons[].min`         | non    | nombre entier, 0 à 64                                                          | `1`                     | Le moins qui apparaît                                                                                                                         |
| `skyEvents[].summons[].max`         | non    | nombre entier, 0 à 64                                                          | `min`                   | Le plus qui apparaît                                                                                                                          |
| `skyEvents[].message`               | non    | texte                                                                          | aucun                   | Météores uniquement. Ligne de chat envoyée à chaque joueur de la dimension à l'impact                                                         |
| `skyEvents[].locateAs`              | non    | nom                                                                            | aucun                   | Météores uniquement. Nom sous lequel `/rdplserver locate` trouve le météore                                                                   |

### Le bloc `time`

*dimensions*

```json
{
  "time": {
    "dayLength": 36000,
    "windows": [
      { "from": 13000, "to": 23000, "sky": { "fogDensity": 0.6, "fogColor": "#9AA4B0" } },
      { "from": 23000, "to": 2000, "sky": { "fogDensity": 0.35, "sun": { "color": "#FF9050", "auraColor": "#FF5020" } } },
      { "from": 2000, "to": 13000, "weather": { "precipitation": false } }
    ]
  }
}
```

`windows` modifie quelques clés de `sky` et de `weather` pendant une partie de chaque journée : ici du brouillard la nuit, un brouillard plus léger et un soleil rouge voilé autour de l'aube, et de la pluie seulement la nuit. `from` et `to` sont des heures du jour sur l'échelle habituelle de 24000 ticks, où 0 est le lever du soleil, 6000 midi, 12000 le coucher du soleil et 18000 minuit ; elles s'étirent avec `dayLength`, si bien que 13000 tombe toujours juste après le coucher du soleil. Une fenêtre dont le `from` est supérieur au `to` passe minuit. Quand des fenêtres se chevauchent, la première de la liste l'emporte. Avec `fixedTime`, l'heure du jour ne bouge jamais : une fenêtre s'applique donc toujours ou jamais.

Les changements de brouillard et de soleil se fondent en entrée et en sortie sur une à deux secondes quand une fenêtre commence et se termine. En dehors de toute fenêtre, les clés propres à la dimension s'appliquent.

| Clé                               | Requis | Valeur                           | Défaut                | Rôle                                                                                                                     |
| --------------------------------- | ------ | -------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------ |
| `dayLength`                       | non    | entier, ticks                    | `24000`               | Durée d'un jour et d'une nuit ici. Les phases de la lune continuent de tourner une fois tous les 24000 ticks             |
| `windows[].from`                  | oui    | entier, 0 à 24000                |                       | Heure du jour où la fenêtre commence                                                                                     |
| `windows[].to`                    | oui    | entier, 0 à 24000                |                       | Heure du jour où elle se termine                                                                                         |
| `windows[].sky.fogDensity`        | non    | flottant, 0 à 1                  | celui de la dimension | [`fogDensity`](#le-bloc-sky) pendant la fenêtre                                                                          |
| `windows[].sky.fogColor`          | non    | couleur hexadécimale ou `sample` | celui de la dimension | [`fogColor`](#le-bloc-sky) pendant la fenêtre                                                                            |
| `windows[].sky.sun.color`         | non    | couleur hexadécimale             | celui de la dimension | [`sun.color`](#le-moteur-de-rendu-du-ciel) pendant la fenêtre                                                            |
| `windows[].sky.sun.auraColor`     | non    | couleur hexadécimale             | celui de la dimension | [`sun.auraColor`](#le-moteur-de-rendu-du-ciel) pendant la fenêtre                                                        |
| `windows[].weather.precipitation` | non    | `false`                          | celui de la dimension | `false` : la pluie et les orages s'éteignent et restent absents pendant la fenêtre                                       |
| `windows[].weather.alwaysRain`    | non    | booléen                          | celui de la dimension | `true` : [`alwaysRain`](#le-bloc-weather) pendant la fenêtre. `false` : il ne pleut pas en permanence pendant la fenêtre |

Toute autre clé dans une fenêtre est ignorée avec une erreur dans le journal, tout comme `precipitation: true` ou `alwaysRain: true` dans une dimension dont `precipitation` vaut `false`.

### Le bloc `weather`

*dimensions*

| Clé                     | Requis | Valeur                     | Défaut                   | Rôle                                                                                                                                                                                                                                                                                   |
| ----------------------- | ------ | -------------------------- | ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `precipitation`         | non    | booléen                    | `true`                   | `true` : il pleut, neige et fait des orages comme d'habitude. `false` : il n'y a jamais ici ni pluie, ni neige, ni orage                                                                                                                                                               |
| `lightning`             | non    | booléen                    | `true`                   | `true` : la pluie et les orages arrivent avec la foudre. `false` : la pluie et les orages arrivent sans foudre                                                                                                                                                                         |
| `snow`                  | non    | booléen                    | `true`                   | `true` : la neige se dépose. `false` : la neige ne se dépose jamais                                                                                                                                                                                                                    |
| `freeze`                | non    | booléen                    | `true`                   | `true` : l'eau gèle normalement. `false` : l'eau ne gèle jamais                                                                                                                                                                                                                        |
| `alwaysRain`            | non    | booléen                    | `false`                  | `true` : il pleut ici sans arrêt, sans éclaircie, avant tout `cycle`. Ignoré quand `precipitation` vaut `false`. `false` : il ne pleut pas en permanence                                                                                                                               |
| `cycle.rainTicks`       | non    | entier ou `[min, max]`     | `[1000, 4600]`           | Durée d'une averse                                                                                                                                                                                                                                                                     |
| `cycle.clearTicks`      | non    | entier ou `[min, max]`     | `[1000, 3000]`           | Durée de l'accalmie entre deux averses                                                                                                                                                                                                                                                 |
| `cycle.maxStrength`     | non    | flottant, de plus de 0 à 1 | `0.6`                    | L'intensité maximale d'une averse. Chaque averse oscille entre le quart de cette valeur et sa totalité. Pendant un orage, la pluie ignore cette valeur et monte jusqu'à la pleine intensité                                                                                            |
| `cycle.thunderTicks`    | non    | entier ou `[min, max]`     | aucun                    | Durée d'un orage. Sans cette clé, le cycle ne produit jamais d'orage                                                                                                                                                                                                                   |
| `cycle.calmTicks`       | non    | entier ou `[min, max]`     | `[12000, 180000]`        | Durée du calme entre deux orages                                                                                                                                                                                                                                                       |
| `cycle.thunderStrength` | non    | flottant, de plus de 0 à 1 | `1`                      | Degré d'obscurité d'un orage. La foudre ne tombe qu'au-dessus de `0.9`                                                                                                                                                                                                                 |
| `rain.particle`         | non    | id de particule            | `minecraft:rain`         | Ce qui éclabousse là où la pluie tombe                                                                                                                                                                                                                                                 |
| `rain.sound`            | non    | nom de son                 | `minecraft:weather.rain` | Le son de la pluie                                                                                                                                                                                                                                                                     |
| `rain.volume`           | non    | flottant                   | `0.2`                    | Son volume, divisé par deux quand la pluie tombe au-dessus de vous                                                                                                                                                                                                                     |
| `rain.interval`         | non    | entier                     | `3`                      | La rareté du son : plus la valeur est élevée, plus il est espacé ; `0` le joue à chaque occasion                                                                                                                                                                                       |
| `rain.color`            | non    | couleur hexadécimale       | `#FFFFFF`                | Teinte de la pluie qui tombe                                                                                                                                                                                                                                                           |
| `rain.snowColor`        | non    | couleur hexadécimale       | `#FFFFFF`                | Teinte de la neige qui tombe                                                                                                                                                                                                                                                           |
| `rain.colorMode`        | non    | `multiply` ou `solid`      | `multiply`               | Comment `rain.color` se combine à la texture de la pluie : `multiply` teinte les traînées gris-bleu, donc les couleurs vives ressortent sombres ; `solid` dessine les traînées en `rain.color`, en gardant leur forme et leur transparence ; la lumière de nuit les assombrit toujours |
| `rain.angle`            | non    | flottant, de 0 à 180       | `0`                      | Degrés par rapport à la verticale descendante : `90` souffle à l'horizontale, `180` monte droit vers le haut. Elle est dessinée inclinée de 75 degrés au maximum                                                                                                                       |
| `rain.heading`          | non    | flottant, degrés           | `0`                      | Direction du souffle : `0` sud, `90` ouest, `180` nord, `270` est                                                                                                                                                                                                                      |
| `rain.splashColor`      | non    | couleur hexadécimale       | non teintées             | Teinte des éclaboussures là où la pluie retombe. Sans elle, elles ne sont pas teintées                                                                                                                                                                                                 |
| `rain.splashUpward`     | non    | booléen                    | `false`                  | `true` : la pluie qui monte (`angle` au-delà de `90`) éclabousse quand même le sol et reste audible. `false` : la pluie qui monte n'éclabousse pas                                                                                                                                     |
| `wind.gust`             | non    | flottant, de 0 à 90        | `15`                     | Degrés qu'une rafale ajoute à `angle` à son plus fort, sans jamais dépasser l'horizontale                                                                                                                                                                                              |
| `wind.every`            | non    | entier ou `[min, max]`     | `[200, 600]`             | Ticks d'une rafale à la suivante                                                                                                                                                                                                                                                       |
| `wind.swing`            | non    | flottant, de 0 à 180       | `30`                     | Degrés dont une rafale fait pivoter `heading` d'un côté                                                                                                                                                                                                                                |

Un bloc `wind` rend la pluie rafaleuse. De temps à autre, une rafale l'incline jusqu'à `gust` degrés de plus et fait pivoter sa direction jusqu'à `swing` degrés d'un côté ; elle enfle puis retombe en moins de quatre secondes, et les rafales reviennent tous les `every` ticks. La pluie et la neige s'inclinent avec elle, et les particules d'ambiance de la dimension dérivent du côté où penche la pluie, avec ou sans rafales. Un bloc `wind` sans bloc `rain` donne à la pluie ses valeurs par défaut.

Les autres dimensions partagent la pluie de l'Overworld. Un `cycle` donne à celle-ci sa propre météo : les averses vont et viennent selon les durées ci-dessus, quoi que fasse l'Overworld. Avec `thunderTicks`, elle connaît aussi des orages, selon ses propres durées ; un orage qui rencontre une averse la porte à pleine intensité, assombrit le ciel et, si `lightning` vaut `true`, déclenche la foudre. `weatherCeiling` dans un [modèle de monde](#modèles-de-monde) continue de plafonner la hauteur que la pluie atteint. Une [fenêtre de temps](#le-bloc-time) avec `precipitation: false` limite la pluie au reste de la journée : une averse déjà en cours s'éteint en quelques secondes et la météo attend la fin de la fenêtre, et une fenêtre avec `alwaysRain` fait pleuvoir à verse pendant sa partie de la journée.

Un bloc `rain` change l'aspect et le son de la pluie et de la neige ici, avec ou sans `cycle` ; sans lui, ils ont l'aspect et le son de vanilla.

### Le bloc `ambience`

*dimensions*

| Clé              | Requis | Valeur                 | Défaut           | Rôle                                                                                                                                                                                                                                                |
| ---------------- | ------ | ---------------------- | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `music`          | non    | nom de son             | aucun            | Musique jouée ici à la place des morceaux habituels, en créatif aussi. En arrivant, le morceau en cours est coupé                                                                                                                                   |
| `musicDelay`     | non    | entier ou `[min, max]` | `[12000, 24000]` | Ticks de silence entre deux morceaux                                                                                                                                                                                                                |
| `loopSound`      | non    | nom de son             | aucun            | Un son qui tourne en boucle tant que vous êtes ici, en fondu à l'arrivée comme au départ                                                                                                                                                            |
| `ambientSound`   | non    | nom de son             | aucun            | Un son joué de temps à autre, comme le son d'ambiance supplémentaire (additions) d'un biome                                                                                                                                                         |
| `soundChance`    | non    | 0.0 à 1.0              | `0.0111`         | La probabilité à chaque tick que `ambientSound` soit joué                                                                                                                                                                                           |
| `particle`       | non    | id de particule        | aucun            | Une particule qui flotte dans l'air autour de vous, comme `minecraft:ash`, `minecraft:white_ash`, `minecraft:crimson_spore` ou `minecraft:dust`                                                                                                     |
| `particleChance` | non    | 0.0 à 1.0              | `0.00625`        | Sa densité, comptée comme pour les biomes modernes : à chaque tick environ 667 endroits dans un rayon de 16 blocs et 667 autres dans un rayon de 32 sont essayés, et chacun qui n'est pas un bloc plein affiche la particule avec cette probabilité |
| `particleColor`  | non    | couleur hexadécimale   | aucun            | La teinte d'une particule qui en accepte une : `minecraft:dust` et `minecraft:entity_effect`                                                                                                                                                        |

Un bloc `ambience` donne à la dimension sa propre musique, ses propres sons et des particules qui flottent. Les clés alimentent les effets de biome du jeu lui-même (musique, boucle d'ambiance, son d'ajout et particule d'ambiance), si bien qu'ils sonnent et s'affichent comme ceux d'un biome, et le réglage « Particules » les réduit de la même façon. Une clé donnée ici l'emporte sur tous les biomes de la dimension ; une clé absente laisse à chaque biome la sienne, donc un JSON de biome vanilla avec ses effets fonctionne aussi.

### Environnements

*dimensions*

```json
{
  "environments": {
    "storm": {
      "sky": { "skyColor": "#4A5260", "fogColor": "#5A6070", "fogDensity": 0.5, "cloudColor": "#3A3F48", "lightSkyColor": "#B0B8D0" },
      "ambience": { "loopSound": "minecraft:weather.rain" }
    },
    "aurora": {
      "sky": { "aurora": { "color": "#40FF90" }, "starBrightness": 1.0 }
    },
    "swarm": {
      "spawning": { "surfaceNightMonsterRate": 4.0, "undergroundNightMonsterRate": 4.0, "monsterCap": 210, "weights": { "minecraft:zombie": 10, "minecraft:creeper": 0 } }
    },
    "harvest": {
      "growth": {
        "crops": 2.0, "saplings": 2.0, "animals": 2.0, "breeding": 1.5,
        "byBlock": { "minecraft:wheat": 4.0, "minecraft:melon_stem": 0.0, "#minecraft:saplings": 0.5 },
        "tooltip": "here",
        "waiver": { "blocks": ["minecraft:glass", "#minecraft:impermeable"], "within": 6, "scale": 1.0, "kinds": ["crops", "saplings"], "clear": false },
        "water": { "within": 4, "fluids": ["minecraft:water"], "scale": 0.0, "farmland": true },
        "sneak": { "chance": 0.25, "radius": 3, "height": 1, "blocks": ["minecraft:wheat", "#minecraft:saplings"], "except": ["minecraft:carrots"], "mode": "bonemeal", "ticks": 1, "hunger": 1, "cooldown": 10, "most": 64, "particles": true, "sound": false, "gameModes": ["survival", "adventure"], "items": ["#minecraft:hoes"], "equipment": { "head": "minecraft:leather_helmet" }, "enchantment": "minecraft:unbreaking", "damage": 1, "grass": false, "toggle": true }
      }
    },
    "bloodmoon": {
      "layered": true,
      "fade": 100,
      "sky": { "skyColor": "#5A1010", "fogColor": "#401010" },
      "mobs": { "entities": ["#monster"], "health": 2.0, "damage": 1.5, "speed": 1.2, "effectPool": { "chance": 0.45, "effects": [{ "potion": "minecraft:speed", "weight": 3 }, { "potion": "minecraft:strength", "weight": 3 }, { "potion": "minecraft:invisibility" }] }, "equipment": { "head": { "item": "minecraft:iron_helmet", "dropChance": 0.0 }, "mainhand": { "item": "minecraft:iron_sword" } } }
    },
    "bounty": {
      "loot": { "minecraft:entities/cow": "mypack:entities/rich_cow", "minecraft:chests/simple_dungeon": "mypack:chests/bounty" },
      "trades": [
        { "profession": "minecraft:farmer", "career": "farmer", "level": 1, "buy": { "item": "minecraft:wheat", "min": 10 }, "sell": { "item": "minecraft:emerald" } }
      ]
    },
    "longnight": {
      "rules": { "dayLength": 48000, "weather": "thunder", "difficulty": "hard", "sleep": false, "weatherSpeed": 2.0, "localDifficulty": 3.0, "wakeAt": 1000 }
    },
    "deepwinter": {
      "rules": { "snow": { "place": "any", "freeze": "any", "whenDry": true } }
    },
    "thaw": {
      "rules": { "snow": { "melt": "always", "meltChance": 0.25, "meltBlocks": ["minecraft:snow", "minecraft:ice"] } }
    },
    "siege": {
      "raids": { "every": 72000, "start": "mypack:raid", "waves": 2.0, "points": 2.0 }
    },
    "desertheat": {
      "biomes": ["minecraft:desert"],
      "sky": { "skyColor": "#E0A050", "fogColor": "#D8B070" }
    }
  }
}
```

`environments` donne à la dimension d'autres apparences entre lesquelles basculer pendant la partie. Chacune est un ensemble de clés `sky` et `ambience` posé sur celles de la dimension : une clé absente garde la valeur de la dimension, un objet comme `sun` ou `aurora` se fusionne avec celui de la dimension, et une liste comme `cloudLayers` ou `bodies` remplace la sienne. Définir `sun`, `moon`, `bodies` ou `stars` fait intervenir le [moteur de rendu du ciel](#le-moteur-de-rendu-du-ciel), et `renderSky`, `renderClouds` et `renderWeather` coupent puis rallument le rendu vanilla. Un environnement peut aussi donner des [`windows` horaires](#le-bloc-time), qui passent avant celles de la dimension là où elles se chevauchent. Il ne peut pas y changer `dayLength` : un `time.dayLength` dans un environnement est ignoré avec une erreur dans le journal, et `rules.dayLength` plus bas est la clé prévue pour cela.

`/rdplserver environment <dimension> <name>` fait passer la dimension à un environnement, et `default` lui rend son apparence propre ; `/rdplserver environment` liste chaque dimension qui a des environnements et celui qu'elle utilise. La commande demande le niveau de permission 2, donc une fonction peut la lancer : le `runs` d'une [règle de carte](08-game-modes.md#cartes), un tour ou une manche de score, un raid ou un bloc de commande peuvent ainsi changer le ciel, à une heure du jour, un jour donné, après un temps de jeu ou sur tout autre déclencheur. La dimension se désigne par son identifiant, comme `minecraft:overworld` ou `mypack:mars`. L'environnement en cours est enregistré avec le monde, donc un redémarrage le garde, et le serveur l'envoie à chaque joueur qui se connecte et à tous quand il change. Les [fenêtres horaires](#le-bloc-time) s'appliquent toujours par-dessus.

Un environnement avec `layered` à `true` ne remplace pas l'environnement de toute la dimension en cours, comme une saison : il est activé à côté, comme un environnement avec `biomes`, et couvre toute la dimension ou ses `biomes`. Les clés qu'il omet viennent de l'environnement en dessous : une lune de sang qui ne donne qu'un `skyColor` garde la teinte de la saison, et une qui ne donne que `crops` garde les `saplings` de la saison. `fade` est le nombre de ticks pendant lesquels la densité du brouillard, sa couleur et la couleur du soleil apparaissent peu à peu quand l'environnement s'active et s'estompent quand il se désactive ; la valeur par défaut `0` les change d'un coup.

Un environnement avec `biomes` ne couvre que ces biomes. `/rdplserver environment <dimension> <name>` l'active en plus de ce qu'utilise la dimension entière, et `/rdplserver environment <dimension> <name> off` le désactive ; `off` sur l'environnement de la dimension entière lui rend son apparence propre. Plusieurs peuvent être actifs à la fois, et là où leurs biomes se recoupent, le dernier activé l'emporte. Un joueur qui se trouve dans l'un de ses biomes le voit, et partout ailleurs la dimension garde son apparence d'avant. Chaque environnement en cours est listé, sauvegardé et envoyé de la même façon.

Un environnement peut aussi porter un bloc `spawning`, qui modifie l'apparition naturelle dans la dimension tant que l'environnement est activé. Ses clés de taux et de plafonds ont les noms et le sens de [Apparition](09-control-1.md#apparition) et remplacent les valeurs du monde et des biomes. `weights` met à l'échelle la fréquence à laquelle un mob nommé est choisi : `10` le rend dix fois plus probable et `0` l'empêche d'apparaître de lui-même. Avec `biomes`, le bloc ne s'applique que là, et quand plusieurs environnements se recoupent, c'est le dernier activé qui décide, comme pour le ciel. Un plafond compte l'espèce de mob dans toute la dimension, comme le fait vanilla, mais ne retient les nouvelles apparitions que là où le bloc s'applique. Une clé que le bloc omet garde la valeur habituelle. Désactiver l'environnement met fin à tout cela aussitôt : les mobs déjà apparus restent. Les taux s'appliquent partout où s'appliquent les taux d'apparition du monde, mobs de spawners compris ; les plafonds et les poids ne touchent que l'apparition naturelle, et les œufs et les commandes ne sont jamais affectés.

Un environnement peut aussi porter un bloc `growth`, qui accélère ou ralentit la croissance dans la dimension tant que l'environnement est activé. `crops` couvre les cultures, les tiges, le cacao, les verrues du Nether, la canne à sucre, le cactus, les fleurs de chorus et toute plante de mod qui pousse grâce à l'événement de culture de NeoForge ; `saplings` couvre les pousses qui deviennent des arbres ; `animals` couvre la vitesse à laquelle les petits animaux grandissent ; `breeding` couvre le délai avant que des animaux qui se sont reproduits puissent se reproduire de nouveau, et à `0` les animaux nourris n'ont plus de petits. Chacune est un multiplicateur de `0` à `100` : `1` est la vitesse habituelle, `0.5` la moitié, `2` le double et `0` l'arrête. Au-delà de 1, une plante reçoit des chances de croissance supplémentaires chaque fois que le jeu la choisit pour pousser, si bien que la lumière, le sol et l'eau comptent toujours. La poudre d'os, le nourrissage et les commandes ne sont jamais affectés. Avec `biomes`, le bloc ne s'applique que là, et quand plusieurs environnements se recoupent, c'est le dernier activé qui décide, comme pour le ciel. Une clé omise garde la vitesse habituelle. Désactiver l'environnement rétablit aussitôt la vitesse habituelle ; ce qui a déjà poussé reste en place.

Dans `growth`, `byBlock` fixe la vitesse d'un bloc de culture ou de pousse, ou d'un groupe, à la place de la valeur de `crops` ou `saplings` : un id de bloc comme `minecraft:wheat`, ou `#` suivi d'un tag de bloc comme `#minecraft:saplings`, avec un nombre de `0` à `100`. Un id de bloc l'emporte sur un tag, et quand deux tags correspondent, le premier écrit gagne. `tooltip` affiche la vitesse sur une graine, une pousse ou l'objet d'une culture : `here` donne celle de l'environnement où se trouve celui qui le tient, `year` ajoute une ligne par saison de la dimension, et `off`, la valeur par défaut, n'affiche rien. L'affichage demande que le mod soit aussi installé côté client : avec `vanillaClients` à `true`, rien ne s'affiche. `waiver` relève la vitesse des plantes qui ont au-dessus d'elles un bloc listé, comme du verre sur une culture d'hiver : tant qu'un des `blocks` se trouve à `within` blocs ou moins juste au-dessus de la plante, elle pousse à `scale` au lieu de la vitesse de l'environnement, pour les `kinds` indiqués. Avec `clear` à `true`, aucun bloc entre la plante et le bloc listé ne doit être totalement opaque : un toit de dalles de pierre entre les deux met fin à la dérogation. Les animaux et la reproduction n'utilisent jamais `byBlock` ni `waiver`.

`water` fait que les plantes ont besoin d'un fluide à proximité. Une plante couverte ne pousse à sa vitesse habituelle que tant qu'un fluide listé se trouve à moins de `within` blocs sur le côté et jusqu'à `height` couches au-dessus ou au-dessous ; sans lui, sa vitesse est multipliée par `scale`, si bien que la valeur par défaut `0` l'arrête et `0.25` la ralentit au quart. Sans `blocks`, il couvre les cultures et les tiges (tout ce qui est construit sur les blocs de culture et de tige de vanilla, y compris les cultures des packs) et les pousses, jamais le cactus, la canne à sucre, la verrue du Nether, le chorus, le cacaoyer ou les plantes d'un autre mod, sauf si `blocks` les nomme ; `except` retire à nouveau des blocs, et `kinds` limite le tout aux cultures ou aux pousses. La vitesse multipliée est celle que l'environnement donne déjà à cette plante, `byBlock` ou `waiver` compris, donc une plante dont la vitesse est déjà à `0` n'est pas cherchée. `fluids` liste des ids de fluide comme `minecraft:water`, ou `#` suivi d'un tag de fluide comme `#minecraft:water`, et un fluide qui coule compte comme sa source ; avec `flowing` à `false`, seuls les blocs source comptent, et un bloc gorgé d'eau compte comme source. `shape` choisit un carré ou un losange pour la recherche. Avec `farmland` à `true`, la terre labourée humide sous la plante compte comme de l'eau sans recherche, et avec `rain` à `true`, une plante que la pluie atteint compte aussi. Avec `waiver` à `true`, une plante à laquelle la dérogation propre à l'environnement s'applique n'a pas besoin d'eau. Avec `bonemeal` à `true`, la poudre d'os sur une plante couverte sans eau est refusée et n'est pas consommée ; à `false`, la poudre d'os ignore l'eau, comme elle ignore toutes les clés de croissance. Avec `breaks` à `true`, une plante couverte sans eau se détache et laisse tomber son butin à sa prochaine tentative de croissance au lieu de seulement ne pas pousser, et `scale` n'a plus d'importance pour elle ; une tige ne perd que la tige, et une plante avec de l'eau, une plante couverte par `waiver` et une plante dans une zone non chargée ne sont jamais cassées. Une recherche qui atteint une zone non chargée n'arrête jamais une plante. RDPL ne rend jamais les cultures vanilla gorgées d'eau, donc une plante posée dans l'eau ne compte pas comme une clé : elle ne compte que par la recherche. Les pousses de Dynamic Trees poussent avec leur propre code, donc `water` ne change jamais leur croissance et `breaks` ne les casse jamais ; une pousse listée dans `blocks` n'est touchée que par `bonemeal`. Avec `tooltip` à `true`, une graine ou une pousse tenue en main indique si de l'eau est trouvée, manquante ou non nécessaire.

Dans `growth`, `sneak` fait pousser les plantes autour du joueur lorsqu'il s'accroupit. Chaque fois qu'un joueur commence à s'accroupir au sol, chaque plante située à moins de `radius` blocs sur les côtés et à `height` blocs au-dessus ou en dessous a `chance` de pousser, jusqu'à `most` plantes, les plus proches d'abord. Avec `mode` `bonemeal`, une plante pousse comme si on lui avait donné de la poudre d'os, quelle que soit la lumière ; avec `tick`, elle reçoit `ticks` ticks aléatoires (un par défaut), qui suivent toujours la lumière et les autres règles de croissance et la font généralement moins avancer. Avec `mode` `auto`, une plante qui accepte la poudre d'os pousse ainsi, et toute autre plante qui reçoit des ticks aléatoires (canne à sucre, cactus, une tige mûre) reçoit `ticks` ticks aléatoires, jusqu'à 16, ce qui est aussi le nombre de ticks aléatoires que donne le mode `tick`. Sans `blocks`, les plantes sont les cultures, les tiges, les cacaoyers, les verrues du Nether et les pousses, plus tout ce qui se trouve dans les tags `minecraft:crops` et `minecraft:saplings` (pousses de Dynamic Trees comprises) ; `blocks` remplace cette liste par une liste d'ids de bloc ou de `#name` (un tag de bloc comme `#minecraft:saplings`), et `except` liste les blocs qui ne poussent jamais, même lorsque `blocks` ou la liste par défaut les prendraient. Une plante dont la vitesse de croissance dans cet environnement est `0`, par `crops`, `saplings`, `byBlock` ou une `waiver`, ne pousse pas lors d'un accroupissement ; les autres vitesses ne le changent pas. `hunger` fait coûter à chaque accroupissement ayant fait pousser quelque chose ce nombre de points de nourriture, retirés directement du niveau de nourriture, et un accroupissement est ignoré tant que le niveau de nourriture du joueur est inférieur ; les joueurs en créatif ne paient rien. `cooldown` est le nombre minimal de ticks entre deux accroupissements d'un même joueur qui comptent, donc maintenir la touche ou la taper vite ne fait pousser rien de plus. `particles` affiche les étincelles de poudre d'os sur chaque plante qui a poussé, `sound` ajoute le son de la poudre d'os, et `gameModes` limite les modes de jeu qui comptent ; les spectateurs ne comptent jamais. `items` ne fait compter un accroupissement que lorsque le joueur tient un objet correspondant dans une main, `equipment` seulement lorsque chaque slot listé contient un objet correspondant, et `enchantment` exige en plus que chacun de ces objets porte cet enchantement ; `damage` retire autant de durabilité à chacun de ces objets pour chaque plante qui a poussé, et les objets d'un joueur en créatif n'en perdent aucun. `grass` permet à un joueur qui tient un bloc d'herbe dans la main secondaire de transformer en herbe la terre à portée, avec `chance`. `toggle` permet à chaque joueur d'activer et de désactiver l'effet pour lui-même avec `/rdplserver sneak off` et `/rdplserver sneak on` (sans mot, la commande bascule) ; le choix est mémorisé, et la commande ne signale que l'effet est désactivé là où `toggle` n'est pas `true`. `radius` peut atteindre 16, et une zone plus grande coûte davantage, donc `most` limite toujours le nombre de plantes qui poussent par accroupissement. Cela ne fonctionne que sur un serveur ou un serveur intégré, et un faux joueur (une machine qui agit comme un joueur) ne compte jamais.

Un environnement peut aussi porter un bloc `mobs`, qui modifie les mobs de la dimension tant que l'environnement est actif, par exemple pour un événement comme une lune de sang. `entities` désigne les mobs modifiés par id, ou par catégorie avec `#monster`, `#creature`, `#ambient`, `#water_creature` ou `#skeleton`, et couvre tous les monstres si on l'omet. `except` désigne des mobs que le bloc laisse tranquilles, sous la même forme, et seul un mob couvert par `entities` est affecté par lui. `fireImmune` réglé sur `true` empêche les mobs de brûler, par le soleil, le feu ou la lave, tant que l'environnement est actif. `mobs` peut aussi être une liste de tels objets, chacun avec ses propres `entities` ; un mob prend le premier objet de la liste qui le couvre. `health`, `damage` et `speed` multiplient la santé maximale du mob, ses dégâts d'attaque au corps à corps et sa vitesse de marche ; la santé actuelle du mob suit son maximum. `equipment` donne à chaque mob un objet dans un emplacement qu'il a vide, avec la probabilité qu'il le lâche à sa mort. L'environnement que prend un mob est décidé là où il se trouve quand il apparaît ou se charge, puis de nouveau pour chaque mob chargé à chaque changement d'environnement ; `biomes` et les chevauchements fonctionnent comme pour le ciel. Un mob garde la modification tant que cet environnement reste actif, y compris après un redémarrage. Quand l'environnement est désactivé, sa santé, ses dégâts et sa vitesse reviennent à la normale, et l'équipement donné par l'environnement disparaît si le mob le tient encore. `effects` donne à chaque mob des effets de potion tant que l'environnement est actif, chacun avec un identifiant `potion` et un `amplifier` (0 correspond au niveau I), sans particules ; un mob qui a déjà cette potion garde la sienne, et les mobs morts-vivants ne reçoivent ni régénération ni poison. Ils disparaissent quand l'environnement est désactivé. `effectPool` fonctionne comme `effects`, mais chaque mob reçoit au plus un effet, tiré au hasard dans la liste, et son `chance` décide si le mob en reçoit un. Avec `vanish` réglé sur `true`, les mobs disparaissent sans butin quand l'environnement est désactivé, ou quand l'un d'eux se charge après la fin de l'environnement, comme le ferait une disparition : un mob qui ne disparaît jamais, comme un mob nommé avec une étiquette ou un mob qui a ramassé un objet, reste et revient à la normale à la place. `targets` liste des identifiants d'entités que les mobs chassent tant que l'environnement est actif, `minecraft:player` compris, si bien qu'un loup avec `"targets": ["minecraft:player"]` s'en prend aux joueurs et a les yeux rouges. Seul un mob qui marche et qui a une attaque propre, comme un loup, une araignée ou un zombie, agit sur cette cible, et un mob apprivoisé ne le fait jamais. Quand l'environnement est désactivé, le mob abandonne la chasse, et un loup se calme. Les flèches, les boules de feu et les explosions gardent leurs dégâts, et les joueurs ne sont jamais modifiés.

Un environnement peut aussi porter un bloc `loot`, qui remplace une table de butin par une autre tant que l'environnement est actif : butin des mobs, pêche, récompenses de progrès, ainsi que les coffres et wagonnets-coffres que génère un monde. Un coffre se remplit la première fois qu'il est ouvert, donc c'est l'environnement actif à ce moment qui décide de son contenu. Une table associée à `minecraft:empty` ne laisse rien tomber. Un bloc `trades` énumère des échanges sous la forme de [Échanges](04-crafting-loot-and-trade.md#échanges) ; un villageois dont la profession y figure propose ces échanges, jusqu'à son niveau, à la place des siens tant que l'environnement est actif, et retrouve les siens quand il est désactivé. Chaque villageois garde les deux : les échanges effectués, les offres épuisées et les réapprovisionnements reprennent là où ils en étaient quand l'environnement revient, même après un redémarrage. Il faut prévoir des échanges de niveau 1 pour chaque profession listée, sinon un nouveau villageois de cette profession n'a rien à proposer. Les marchands ambulants ne sont jamais modifiés. Avec `biomes` et les chevauchements, comme pour le ciel.

Un environnement peut aussi porter un bloc `rules`, qui change le fonctionnement du monde tant qu'il est activé. `dayLength` étire le jour comme le fait [`time.dayLength`](#le-bloc-time), `weather` maintient la météo sur `clear`, `rain` ou `thunder`, et `weatherSpeed` fait venir et partir la météo de la dimension plus vite ou plus lentement, `0` la laissant telle quelle ; sans `weather.cycle`, il accélère la météo de l'Overworld, que les autres dimensions partagent. `difficulty` remplace ici la difficulté du monde, avant `worldDifficulty`, et `localDifficulty` fixe la difficulté locale, de `0` à `6.75`, qui décide à quelle fréquence les mobs apparaissent avec une armure ou ramassent des objets. Avec `sleep` réglé sur `false`, personne ne peut dormir et ceux qui dorment se réveillent ; `wakeAt` fixe l'heure du jour à laquelle une nuit de sommeil se termine, ce qui ne déplace l'horloge que dans l'Overworld, comme le saut de la vanilla. `sleep`, `localDifficulty` et `snow` suivent `biomes` et les chevauchements comme pour le ciel ; les autres clés couvrent toute la dimension, donc un environnement avec `biomes` qui en donne une est signalé dans le journal et la clé est ignorée. Désactiver l'environnement rétablit tout aussitôt ; la météo revient en fondu en quelques secondes.

Dans `rules`, `snow` décide où la neige s'accumule et où l'eau gèle tant que l'environnement est actif. `place` et `freeze` prennent chacun une de quatre valeurs. `default` conserve le `weather.snow` ou le `weather.freeze` de la dimension et le test de biome froid de vanilla. `biome` conserve le test de biome froid, mais ignore un `false` dans le bloc `weather` de la dimension. `any` laisse tout biome recevoir neige ou glace, quelle que soit sa température, et ignore aussi ce `false`. `never` l'interdit. La neige ne tombe que sous la pluie, et l'eau gèle aussi par temps clair, comme dans vanilla ; le ciel dégagé, une lumière de bloc inférieure à 10 et un sol où la neige peut reposer restent nécessaires. Avec `whenDry`, la neige s'accumule aussi sans pluie, autour de chaque joueur, dans la zone où le jeu fait évoluer les blocs, à peu près au rythme auquel la pluie en poserait. `melt: always` fait fondre les blocs de `meltBlocks` au sommet de chaque colonne dans cette même zone, quels que soient la lumière ou le biome. Une couche de neige perd une couche à la fois, et la glace devient de l'eau, ou disparaît là où `waterVaporizes` de la dimension vaut `true`. Tout autre bloc de la liste, comme `minecraft:snow_block`, est retiré. `meltChance` indique la probabilité qu'une colonne vérifiée fonde : à `1`, une colonne proche d'un joueur fond à peu près aussi souvent que la pluie y ajouterait une couche, et la valeur par défaut est seize fois plus lente. Avec `melt: always`, `whenDry` ne fait rien. Rien n'est sauvegardé : quand l'environnement s'éteint, la fonte s'arrête là où elle en est, et ce qui a déjà fondu ou s'est déposé reste en place.

Un environnement peut aussi porter un bloc `raids`, qui modifie les [raids](08-game-modes.md#raids) de la dimension tant qu'il est actif. Avec `every`, chaque joueur tient le compte des ticks passés là où l'environnement est actif. Quand il atteint `every`, l'un des raids nommés dans `start` commence chez lui, comme s'il portait son `omen` : dans le village où il se trouve, ou autour de lui si le raid a `anywhere`. Si le raid ne peut pas commencer à cet endroit, le compte reste plein et l'horloge réessaie chaque seconde. Tout raid qui commence remet le compte à 0 pour chaque joueur à moins de son `reach`, de sorte que `every` est le délai minimal entre deux raids. `waves` et `points` multiplient le nombre de vagues et les points de chaque raid qui commence sous l'environnement, y compris ceux de l'`omen` et de `/rdplserver raid`. Les deux sont arrondis, et un raid a toujours au moins une vague ; au-delà de la fin de la liste propre au raid, sa dernière vague revient. Un raid garde les vagues et les points avec lesquels il a commencé, même si l'environnement s'éteint, et ils sont sauvegardés avec lui. Avec `biomes`, l'horloge se juge là où se tient le joueur, et les vagues et les points au centre du raid. Quand plusieurs environnements se chevauchent, le dernier activé décide. Le compte se met en pause partout où aucun environnement ne donne `every`, et il est sauvegardé avec le joueur, un compte par dimension.

| Clé                                                    | Requis        | Valeur                                                                                     | Défaut                                | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ------------------------------------------------------ | ------------- | ------------------------------------------------------------------------------------------ | ------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `environments.<name>`                                  | non           | objet                                                                                      | aucun                                 | Un environnement. Son nom est un seul mot, tout sauf `default`                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.biomes`                           | non           | liste de noms de biomes                                                                    | tous les biomes                       | Des ids de biomes comme `minecraft:desert`, ou `#tag` pour un tag de biome comme `#minecraft:is_ocean`. L'environnement ne couvre alors que ces biomes                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.layered`                          | non           | true ou false                                                                              | `false`                               | `true` : activé, l'environnement ne prend pas la place de la saison ou d'un autre environnement de toute la dimension, il se pose par-dessus. Une clé qu'il omet, qu'elle soit de `sky` ou `ambience`, de `growth` ou `spawning`, ou un bloc entier `mobs`, `loot`, `trades` ou `raids`, garde la valeur de l'environnement inférieur. Il couvre toute la dimension ou ses `biomes`. Les `rules` d'un tel environnement suivent les règles de celui qui a `biomes` |
| `environments.<name>.fade`                             | non           | nombre entier de ticks, 0 à 1200                                                           | `0`                                   | Ticks que met le ciel à apparaître quand l'environnement s'active, et à s'estomper quand il se désactive (un environnement superposé ou de biome le fait quand le joueur le voit commencer ou finir). La densité et la couleur du brouillard et la couleur du soleil sont progressives ; toute autre clé du ciel change d'un coup. `0` change tout d'un coup                                                                                                       |
| `environments.<name>.sky`                              | non           | objet                                                                                      | aucun                                 | Des clés du [bloc `sky`](#le-bloc-sky), sauf celles que le monde fixe une fois au chargement : `hasSkyLight`, `surfaceWorld`, `respawn`, `respawnDimension`, `spawning`, `nether`, `beds`, `waterVaporizes`, `groundLevel`, `movementFactor`, `fixedTime` et `ambientLight`                                                                                                                                                                                        |
| `environments.<name>.ambience`                         | non           | objet                                                                                      | aucun                                 | Des clés du [bloc `ambience`](#le-bloc-ambience)                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.time.windows`                     | non           | liste d'objets                                                                             | aucun                                 | Des [fenêtres horaires](#le-bloc-time) ajoutées avant celles de la dimension. Aucune autre clé `time` ne peut être donnée ici                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.spawning`                         | non           | objet                                                                                      | aucun                                 | Les clés de taux et de plafond de [Apparition](09-control-1.md#apparition), plus `weights`                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.spawning.weights`                 | non           | objet d'id d'entité vers multiplicateur                                                    | aucun                                 | Module le poids de ce mob dans chaque liste d'apparition où il figure ; `0` l'empêche d'apparaître naturellement                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.spawning.minDistance`             | non           | nombre de 0 à 128                                                                          | 24, comme dans vanilla                | La distance minimale, en blocs, à laquelle un mob apparu par le monde peut se trouver d'un joueur                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth`                           | non           | objet                                                                                      | aucun                                 | Vitesses de `crops`, `saplings`, `animals` et `breeding`                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.crops`                     | non           | nombre de 0 à 100                                                                          | `1`                                   | Vitesse de croissance des cultures ; `0` l'arrête                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.saplings`                  | non           | nombre de 0 à 100                                                                          | `1`                                   | Vitesse de croissance des pousses ; `0` l'arrête                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.mushrooms`                 | non           | nombre de 0 à 100                                                                          | `1`                                   | Vitesse de propagation des petits champignons ; `0` l'arrête                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.animals`                   | non           | nombre de 0 à 100                                                                          | `1`                                   | Vitesse à laquelle les petits animaux grandissent ; `0` les garde petits                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.breeding`                  | non           | nombre de 0 à 100                                                                          | `1`                                   | Vitesse à laquelle l'attente après la reproduction s'écoule ; `0` arrête la reproduction                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.byBlock`                   | non           | objet d'id de bloc ou `#tag` vers un nombre                                                | aucun                                 | Vitesse d'un bloc de culture ou de pousse, ou d'un groupe, à la place de `crops` ou `saplings`. Un id de bloc l'emporte sur un tag ; entre deux tags, le premier écrit gagne                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.tooltip`                   | non           | `"off"`, `"here"`, `"year"`                                                                | `"off"`                               | Affiche la vitesse sur les graines, les pousses et les objets de culture : `here` pour l'environnement où se trouve celui qui le tient, `year` ajoute une ligne par saison                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.waiver`                    | non           | objet                                                                                      | aucun                                 | Remplace la vitesse de croissance d'une plante tant qu'un bloc listé se trouve au-dessus                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.waiver.blocks`             | avec `waiver` | liste d'ids de bloc ou de `#tag`                                                           | aucun                                 | Les blocs qui comptent                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.waiver.within`             | non           | nombre entier de 1 à 64                                                                    | `8`                                   | Combien de blocs au-dessus de la plante sont examinés                                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.waiver.scale`              | non           | nombre de 0 à 100                                                                          | `1`                                   | La vitesse utilisée à la place tant que la dérogation s'applique                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.waiver.kinds`              | non           | liste de `crops`, `saplings`                                                               | les deux                              | Les types que couvre la dérogation                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.waiver.clear`              | non           | `true` ou `false`                                                                          | `false`                               | `true` : exige qu'aucun bloc entre la plante et le bloc listé ne soit totalement opaque. `false` : compte le bloc quoi qu'il y ait entre les deux                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water`                     | non           | objet                                                                                      | aucun                                 | Plantes couvertes qui ont besoin d'un fluide listé à proximité pour grandir à pleine vitesse                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.water.within`              | non           | nombre entier de 1 à 16                                                                    | `4`                                   | Portée horizontale de la recherche en blocs ; 4 est la portée de la terre labourée vanilla                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.water.fluids`              | non           | liste d'ids de fluide ou de `#tag`                                                         | `["minecraft:water"]`                 | Fluides qui comptent ; un fluide qui coule compte comme sa source. Une liste vide ou inutilisable revient à l'eau                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.kinds`               | non           | liste de `crops`, `saplings`                                                               | les deux                              | Types qui ont besoin d'eau                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.water.blocks`              | non           | liste d'ids de bloc ou de `#tag`                                                           | cultures et pousses                   | Si donnée, seuls ces blocs ont besoin d'eau, à la place de l'ensemble habituel                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.water.except`              | non           | liste d'ids de bloc ou de `#tag`                                                           | aucun                                 | Blocs qui n'ont jamais besoin d'eau                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.scale`               | non           | nombre de 0 à 1                                                                            | `0`                                   | Multiplicateur de la vitesse tant que l'eau manque ; `0` arrête la croissance                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.water.flowing`             | non           | `true` ou `false`                                                                          | `true`                                | `true` : l'eau qui coule compte aussi. `false` : seuls les blocs source comptent                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.water.height`              | non           | nombre entier de 0 à 4                                                                     | `1`                                   | Couches au-dessus et au-dessous de la plante qui sont cherchées                                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.water.shape`               | non           | `"box"` ou `"diamond"`                                                                     | `"box"`                               | Un carré autour de la plante, ou un losange dont les deux distances horizontales s'additionnent jusqu'à `within`                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.water.farmland`            | non           | `true` ou `false`                                                                          | `false`                               | `true` : la terre labourée hydratée sous la plante compte comme de l'eau, quand l'eau est un fluide listé. `false` : elle ne compte pas                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.water.rain`                | non           | `true` ou `false`                                                                          | `false`                               | `true` : la pluie qui tombe sur la plante compte comme de l'eau. `false` : la pluie ne compte pas                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.bonemeal`            | non           | `true` ou `false`                                                                          | `false`                               | `true` : refuse la poudre d'os sur une plante couverte sans eau, et la poudre n'est pas consommée. `false` : la poudre d'os agit sans eau, et elle est consommée comme d'habitude                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.waiver`              | non           | `true` ou `false`                                                                          | `false`                               | `true` : lève aussi le besoin d'eau là où la dérogation de l'environnement (`waiver`) s'applique. `false` : le besoin d'eau reste                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.breaks`              | non           | `true` ou `false`                                                                          | `false`                               | `true` : fait se détacher une plante couverte sans eau et tomber son butin à sa prochaine tentative de croissance. `false` : une plante couverte sans eau ne fait que ne pas pousser                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak`                     | non           | objet                                                                                      | aucun                                 | Accroupissement qui fait pousser les plantes voisines ; toutes les clés ci-dessous sont facultatives                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.chance`              | non           | nombre supérieur à 0, jusqu'à 1                                                            | `0.25`                                | Chance qu'une plante pousse à chaque accroupissement                                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.radius`              | non           | nombre entier de 1 à 16                                                                    | `3`                                   | Blocs de chaque côté du joueur                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.sneak.height`              | non           | nombre entier de 0 à 2                                                                     | `1`                                   | Blocs au-dessus et en dessous des pieds du joueur                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.blocks`              | non           | liste d'ids de bloc ou de `#name`                                                          | cultures et pousses                   | Les plantes qui poussent (`#name` est un tag de bloc)                                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.except`              | non           | liste d'ids de bloc ou de `#name`                                                          | aucun                                 | Blocs qui ne poussent jamais                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.mode`                | non           | `"bonemeal"`, `"tick"`, `"auto"`                                                           | `"bonemeal"`                          | Poudre d'os, ticks aléatoires, ou poudre d'os là où elle fonctionne et ticks aléatoires ailleurs                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.ticks`               | non           | nombre entier de 1 à 16                                                                    | `1`                                   | Ticks aléatoires par plante dans les modes `tick` et `auto`                                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.hunger`              | non           | nombre de 0 à 20                                                                           | `0`                                   | Points de nourriture coûtés par un accroupissement qui a fait pousser quelque chose ; en dessous, l'accroupissement est ignoré                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.sneak.cooldown`            | non           | nombre entier de 4 à 600                                                                   | `10`                                  | Ticks entre deux accroupissements qui comptent                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.sneak.most`                | non           | nombre entier de 1 à 256                                                                   | `64`                                  | Nombre maximal de plantes poussées par accroupissement                                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.particles`           | non           | `true` ou `false`                                                                          | `true`                                | `true` : étincelles de poudre d'os sur les plantes poussées. `false` : aucune étincelle                                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.sneak.sound`               | non           | `true` ou `false`                                                                          | `false`                               | `true` : son de poudre d'os sur les plantes poussées. `false` : aucun son                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.gameModes`           | non           | liste de `survival`, `creative`, `adventure`                                               | les trois                             | Modes de jeu dont l'accroupissement compte                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.sneak.items`               | non           | liste d'ids d'objet ou de `#name`                                                          | aucun                                 | L'accroupissement ne compte que si un objet correspondant est tenu dans une main (`#name` est un tag d'objet)                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.equipment`           | non           | objet de `head`, `chest`, `legs`, `feet`, `mainhand`, `offhand` vers id d'objet ou `#name` | aucun                                 | Chaque slot listé doit porter un objet correspondant                                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.enchantment`         | non           | id d'enchantement                                                                          | aucun                                 | Chaque objet correspondant doit porter cet enchantement                                                                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.sneak.damage`              | non           | nombre entier de 0 à 64                                                                    | `0`                                   | Durabilité retirée à chaque objet correspondant par plante poussée                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.grass`               | non           | `true` ou `false`                                                                          | `false`                               | `true` : avec un bloc d'herbe dans la main secondaire, la terre à portée devient de l'herbe. `false` : la terre ne change pas                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.toggle`              | non           | `true` ou `false`                                                                          | `false`                               | `true` : les joueurs peuvent activer ou désactiver l'effet pour eux-mêmes avec `/rdplserver sneak`. `false` : ils ne peuvent pas le changer                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.mobs`                             | non           | objet                                                                                      | aucun                                 | Modifie les mobs tant que l'environnement est activé                                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.mobs.entities`                    | non           | liste d'ids d'entités ou de catégories                                                     | `["#monster"]`                        | Ids comme `minecraft:zombie`, ou `#monster`, `#creature`, `#ambient`, `#water_creature` ou `#skeleton`                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.mobs.except`                      | non           | liste d'ids d'entités ou de catégories                                                     | aucun                                 | Mobs que le bloc ne modifie pas, même si `entities` les couvre                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.mobs.fireImmune`                  | non           | `true` ou `false`                                                                          | `false`                               | `true` : les mobs ne prennent pas feu tant que l'environnement est actif                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs.health`                      | non           | nombre supérieur à 0                                                                       | `1`                                   | Multiplie la santé maximale                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.mobs.damage`                      | non           | nombre de 0 ou plus                                                                        | `1`                                   | Multiplie les dégâts d'attaque au corps à corps                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.speed`                       | non           | nombre de 0 ou plus                                                                        | `1`                                   | Multiplie la vitesse de marche ; `0` immobilise le mob                                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.mobs.equipment`                   | non           | objet d'emplacement vers objet                                                             | aucun                                 | Emplacements `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet` ; seul un emplacement vide est rempli                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.equipment.<slot>.item`       | oui           | id d'objet                                                                                 | aucun                                 | L'objet donné                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.mobs.equipment.<slot>.dropChance` | non           | nombre de 0 à 1                                                                            | `0.085`                               | Probabilité que l'objet tombe à la mort du mob                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.mobs.effects`                     | non           | liste d'objets                                                                             | aucun                                 | Effets de potion que portent les mobs tant que l'environnement est actif                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs.vanish`                      | non           | `true` ou `false`                                                                          | `false`                               | `true` : les mobs disparaissent à la fin de l'environnement, sauf ceux qui ne disparaissent jamais                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.mobs.targets`                     | non           | liste d'ids d'entités                                                                      | aucun                                 | Mobs, ou `minecraft:player`, que les mobs chassent tant que l'environnement est actif                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.effectPool`                  | non           | objet                                                                                      | aucun                                 | Donne à chaque mob au plus un effet tiré au hasard dans `effects`, une fois, quand l'environnement l'atteint pour la première fois ; comme `effects`, il dure aussi longtemps que l'environnement, et un mob qui a déjà cette potion garde la sienne                                                                                                                                                                                                               |
| `environments.<name>.mobs.effectPool.chance`           | non           | nombre 0 à 1                                                                               | `1`                                   | La chance qu'un mob reçoive un effet de la réserve. `0.45` laisse 55 pour cent des mobs sans effet                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.mobs.effectPool.effects`          | oui           | liste d'objets                                                                             | aucun                                 | La réserve. Chaque entrée prend `potion` (obligatoire), `amplifier` (0 à 255, défaut `0`) et `weight` (nombre entier à partir de 1, défaut `1`) ; une entrée est choisie en proportion de son poids                                                                                                                                                                                                                                                                |
| `environments.<name>.loot`                             | non           | objet d'id de table à id de table                                                          | aucun                                 | Remplace chaque table nommée par celle indiquée tant que l'environnement est actif                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.trades`                           | non           | liste d'échanges                                                                           | aucun                                 | Entrées comme dans [Échanges](04-crafting-loot-and-trade.md#échanges) ; les villageois d'une profession listée ne proposent que ceux-ci, jusqu'à leur niveau                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.trades[].profession`              | oui           | id de profession                                                                           | aucun                                 | Avec `career`, `level`, `buy`, `buySecondary`, `sell` et `maxUses` comme dans [Échanges](04-crafting-loot-and-trade.md#échanges)                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules`                            | non           | objet                                                                                      | aucun                                 | Règles du monde tant que l'environnement est actif                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.dayLength`                  | non           | entier supérieur à 0                                                                       | propre                                | Durée d'un jour, pour toute la dimension seulement                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.weather`                    | non           | `clear`, `rain`, `thunder`                                                                 | aucun                                 | Fige la météo, pour toute la dimension seulement                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.weatherSpeed`               | non           | nombre de 0 à 100                                                                          | `1`                                   | Vitesse de changement de la météo, pour toute la dimension seulement                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.rules.thunderSpeed`               | non           | nombre de 0 à 100                                                                          | `1`                                   | Vitesse à laquelle le calme entre les orages s'épuise ; `0` n'en démarre aucun ; dimension entière seulement, donc par saison dans un environnement de saison sans `biomes`                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.difficulty`                 | non           | `peaceful`…`hard`                                                                          | aucun                                 | Difficulté, pour toute la dimension seulement                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.localDifficulty`            | non           | nombre de 0 à 6.75                                                                         | de vanilla                            | Difficulté locale                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.sleep`                      | non           | booléen                                                                                    | `true`                                | `true` : les joueurs peuvent dormir. `false` : personne ne peut dormir                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.rules.wakeAt`                     | non           | entier de 0 à 23999                                                                        | `0`                                   | Heure de la journée où le sommeil s'arrête, pour toute la dimension seulement                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.gameRules`                  | non           | objet de règle de jeu vers valeur                                                          | aucun                                 | Règles de jeu tant que l'environnement est actif, dimension entière seulement ; une modification sauvegardée d'un op par `/gamerule` l'emporte                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.rules.daylight`                   | non           | nombre de 0 à 1                                                                            | `1`                                   | Règle l'éclat du soleil tel que le serveur le juge ; `0` fait compter le jour comme la nuit pour les mobs, les lits et les capteurs, dimension entière seulement                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.rain`                       | non           | `default`, `never`, `always`                                                               | `default`                             | Où il pleut tant que l'environnement est actif ; suit `biomes`. `never` : aucune pluie ne tombe ici. `always` : quand il pleut dans le monde, il pleut aussi ici, dans tous les biomes et jamais sous forme de neige. La météo elle-même ne change pas                                                                                                                                                                                                             |
| `environments.<name>.rules.snow`                       | non           | objet                                                                                      | aucun                                 | Neige et glace tant que l'environnement est actif ; suit `biomes`                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.snow.place`                 | non           | `default`, `biome`, `any`, `never`                                                         | `default`                             | Où la neige s'accumule : selon la dimension, par le seul test de biome froid, dans chaque biome, ou nulle part                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.rules.snow.freeze`                | non           | `default`, `biome`, `any`, `never`                                                         | `default`                             | Idem pour l'eau qui gèle                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.snow.whenDry`               | non           | booléen                                                                                    | `false`                               | `true` : la neige s'accumule aussi sans pluie, autour des joueurs. `false` : elle ne s'accumule qu'avec la pluie                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.snow.melt`                  | non           | `never`, `always`, `warm`                                                                  | `never`                               | `always` fait fondre les `meltBlocks` autour des joueurs, quels que soient la lumière ou le biome. `warm` ne les fait fondre que là où la température, altitude et `chill` compris, est d'au moins 0.15, si bien que les hauts sommets gardent leur neige                                                                                                                                                                                                          |
| `environments.<name>.rules.snow.meltChance`            | non           | nombre supérieur à 0, jusqu'à 1                                                            | `0.0625`                              | Probabilité qu'une colonne vérifiée fonde                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.snow.meltArea`              | non           | `players`, `loaded`                                                                        | `players`                             | `players` fait fondre autour des joueurs ; `loaded` fait fondre dans chaque chunk chargé                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.snow.meltBlocks`            | non           | liste d'identifiants de blocs                                                              | `["minecraft:snow", "minecraft:ice"]` | Ce qui fond : une couche de neige perd une couche, la glace devient de l'eau (rien avec `waterVaporizes`), tout autre bloc est retiré                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.raids`                            | non           | objet                                                                                      | aucun                                 | Modifie les raids : `every`, `start`, `waves` et `points`                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.raids.every`                      | non           | entier supérieur à 0                                                                       | aucun                                 | Ticks qu'un joueur passe ici avant qu'un raid commence chez lui. Demande `start`                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.raids.start`                      | avec `every`  | id de raid ou liste d'ids                                                                  | aucun                                 | Le raid que l'horloge lance, ou les raids parmi lesquels elle choisit au hasard                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.raids.waves`                      | non           | nombre supérieur à 0, jusqu'à 100                                                          | `1`                                   | Multiplie le nombre de vagues qu'un raid envoie                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.raids.points`                     | non           | nombre de 0 à 100                                                                          | `1`                                   | Multiplie les points qu'un raid gagné rapporte                                                                                                                                                                                                                                                                                                                                                                                                                     |

Toute autre clé dans un environnement, ou l'une des clés `sky` ci-dessus, est ignorée avec une erreur dans le journal. Un monde enregistré avec un environnement que le pack ne nomme plus reprend l'apparence propre de la dimension.

### Saisons

*dimensions*

Une saison est un environnement, et `seasons` active et désactive les environnements de la dimension selon un cycle annuel.

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", ["autumn", "autumnlocal"], "winter"]
  },
  "environments": {
    "spring": { "growth": { "crops": 1.5 } },
    "summer": { "rules": { "weather": "clear" } },
    "autumn": { "sky": { "grassTint": "#E0A040", "foliageTint": "#FF8020" } },
    "autumnlocal": { "biomes": ["minecraft:plains"], "sky": { "grassTint": "#E0A040", "foliageTint": "#FF0000" } },
    "winter": { "growth": { "crops": 0.0 }, "sky": { "snowColor": "#D8E8FF" } }
  }
}
```

Chaque entrée de `order` nomme un environnement, ou une liste de noms à basculer ensemble, et les entrées se succèdent, chacune pendant `days` jours, avant que le cycle recommence. Une liste ne peut contenir qu'un seul environnement qui couvre toute la dimension ; les autres demandent `biomes`, comme `autumnlocal` ci-dessus. Le bloc `environments` doit se trouver dans le même fichier de dimension.

Un jour dure 24000 ticks de l'horloge de l'Overworld, le même jour que compte le déclencheur de carte `day`, quelle que soit la dimension qui a des saisons. Le jour 0 commence la première saison. Le serveur vérifie une fois par seconde, que la dimension soit chargée ou non : quand la saison change, il désactive les environnements de la précédente et active ceux de la suivante, puis écrit `Dimension X enters the season 'name' on day N` dans le journal, avec le premier nom de l'entrée. Il ne touche que les noms listés dans `order`.

Une commande ou un lit qui avance l'horloge avance aussi la saison, et un monde se charge dans la saison à laquelle appartient son jour. Un environnement basculé à la main reste jusqu'au prochain changement de saison. Un environnement de biome se superpose aux réglages propres de la dimension, pas à la saison, il répète donc toute teinte qu'il veut conserver. `rules.weatherSpeed` n'agit que dans l'Overworld ou dans une dimension avec `weather.cycle`.

Une piste donne à un groupe de biomes un cycle propre, à la place de `order` :

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", "autumn", "winter"],
    "tracks": [
      { "biomes": ["minecraft:desert", "minecraft:jungle", "minecraft:badlands", "minecraft:savanna"], "days": 4, "order": ["dry", "wet"] }
    ]
  },
  "environments": {
    "dry": { "growth": { "crops": 0.0 } },
    "wet": { "growth": { "crops": 1.5 } }
  }
}
```

`exclude` liste des biomes, par nom ou par `#tag` comme le fait `biomes`, pour lesquels les environnements de saison ne s'appliquent pas à la croissance des plantes ni à la teinte de l'herbe, du feuillage et du bouleau : pas de vitesse de croissance venant d'une saison, qu'elle soit la sienne, celle d'une piste ou celle d'un environnement de biome, et la couleur de base du biome. La teinte propre à la dimension et un environnement que vous activez à la main s'appliquent toujours, et le ciel suit la saison comme avant. Il en va de même pour les blocs `rules`, `spawning` et `raids` de la saison, sauf si `excludeRules` vaut `true` : les biomes exclus n'en reçoivent alors aucun non plus d'une saison. `exclude` l'emporte sur une piste qui nomme le même biome.

```json
{
  "seasons": { "days": 2, "order": ["spring", "winter"], "exclude": ["#minecraft:is_ocean"], "excludeRules": true }
}
```

| Clé                    | Requis         | Valeur                                              | Défaut      | Rôle                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------------- | -------------- | --------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `seasons`              | non            | objet                                               | aucun       | Active et désactive les environnements de la dimension selon un cycle annuel                                                                                                                                                                                                                                                                                                         |
| `seasons.days`         | avec `seasons` | entier supérieur à 0                                | aucun       | Nombre de jours que dure chaque saison                                                                                                                                                                                                                                                                                                                                               |
| `seasons.start`        | non            | nombre entier                                       | 0           | Jours dont le cycle est décalé vers l'avant ; négatif le décale vers l'arrière                                                                                                                                                                                                                                                                                                       |
| `seasons.clock`        | non            | `worldTime`, `totalTime`, `ownDay`                  | `worldTime` | Sur quoi les saisons comptent les jours : le temps de l'Overworld, les ticks parcourus par le monde, ou un compteur de jours propre et sauvegardé                                                                                                                                                                                                                                    |
| `seasons.tracks`       | non            | liste d'objets de piste                             | aucun       | Biomes qui suivent un cycle propre. Chaque piste a `biomes` (obligatoire, une liste d'identifiants de biomes), `days` (supérieur à 0, `seasons.days` par défaut) et `order` (obligatoire, comme `seasons.order`). Un environnement nommé par une piste ne peut pas figurer aussi dans `seasons.order` ni dans une autre piste ; une piste qui enfreint cela est consignée et ignorée |
| `seasons.order`        | avec `seasons` | liste de noms d'environnements ou de listes de noms | aucun       | Les saisons à tour de rôle. Une entrée qui est une liste bascule ses environnements ensemble                                                                                                                                                                                                                                                                                         |
| `seasons.exclude`      | non            | liste de noms de biome                              | aucun       | Biomes où les saisons ne changent ni la vitesse de croissance ni la teinte de l'herbe, du feuillage et du bouleau                                                                                                                                                                                                                                                                    |
| `seasons.excludeRules` | non            | booléen                                             | `false`     | `true` : les `rules`, `spawning` et `raids` d'une saison sont aussi écartés des biomes exclus. `false` : ils s'appliquent                                                                                                                                                                                                                                                            |

### Horloge des saisons

*objets*

Un objet doté de `seasonClock` est une horloge des saisons. Son modèle lit la saison par deux prédicats, et un clic droit indique à celui qui le tient la saison et le jour en cours.

`<namespace>/items/*.json`

```json
{
  "seasonClock": { "dimension": "minecraft:overworld", "message": true },
  "variants": {
    "season_clock": {
      "maxSize": 1
    }
  }
}
```

Et son modèle, `assets/mypack/models/item/season_clock.json`, avec une image pour chacune des quatre saisons :

```json
{
  "parent": "item/generated",
  "textures": { "layer0": "mypack:item/clock_spring" },
  "overrides": [
    { "predicate": { "rdpl:year": 0.25 }, "model": "mypack:item/clock_summer" },
    { "predicate": { "rdpl:year": 0.5 }, "model": "mypack:item/clock_autumn" },
    { "predicate": { "rdpl:year": 0.75 }, "model": "mypack:item/clock_winter" }
  ]
}
```

| Clé                     | Requis | Valeur                   | Défaut                      | Rôle                                                                                                                           |
| ----------------------- | ------ | ------------------------ | --------------------------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `seasonClock`           | non    | `true` ou objet          | aucun                       | Fait de l'objet une horloge des saisons. `true` lit la dimension où se trouve celui qui le tient                               |
| `seasonClock.dimension` | non    | identifiant de dimension | celle de celui qui le tient | Les saisons de quelle dimension l'horloge montre                                                                               |
| `seasonClock.message`   | non    | booléen                  | `true`                      | `true` : un clic droit indique à celui qui le tient la saison et le jour en cours. `false` : un clic droit ne lui indique rien |

| Prédicat      | Valeur               | Rôle                                                                                                                                                                   |
| ------------- | -------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:year`   | décimal de 0 à 1     | L'avancement de l'année : le numéro de la saison plus la part de ses jours écoulés, divisés par le nombre de saisons. 0 là où la dimension n'a pas de saisons          |
| `rdpl:season` | entier à partir de 0 | Le numéro de la saison, 0 pour la première entrée de `order`. Permet de choisir les images par saison plutôt que par fraction. 0 là où la dimension n'a pas de saisons |

Une surcharge s'applique dès que le prédicat atteint sa valeur, et la dernière qui s'applique l'emporte : on les range donc du plus bas au plus haut, comme la boussole de localisation avec `angle`. Là où la dimension n'a pas de saisons, le message le dit.

### Capteur de saisons

*blocs*

Un bloc de type `seasonSensor` émet un signal de redstone selon la saison d'une dimension, et un comparateur lit le même nombre. Il consulte l'horloge tous les 100 ticks.

`<namespace>/blocks/*.json`

```json
{
  "type": "seasonSensor",
  "material": "rock",
  "creativeTab": "redstone",
  "seasonSensor": {
    "dimension": "minecraft:overworld",
    "output": { "spring": 3, "summer": 6, "autumn": 9, "winter": 12 }
  },
  "variants": { "season_sensor": { "hardness": 1.0, "resistance": 5 } }
}
```

Et son état de bloc, `assets/mypack/blockstates/season_sensor.json`, avec une entrée pour chaque puissance de 0 à 15 :

```json
{
  "variants": {
    "power=0": { "model": "mypack:block/season_sensor_0" },
    "power=1": { "model": "mypack:block/season_sensor_1" },
    "power=15": { "model": "mypack:block/season_sensor_15" }
  }
}
```

| Clé                      | Requis       | Valeur                                        | Défaut                              | Rôle                                                                                                                                               |
| ------------------------ | ------------ | --------------------------------------------- | ----------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasonSensor`           | avec ce type | objet                                         | aucun                               | Un bloc qui émet un signal de redstone selon la saison                                                                                             |
| `seasonSensor.dimension` | non          | identifiant de dimension                      | celui du bloc lui-même              | Les saisons de quelle dimension il lit                                                                                                             |
| `seasonSensor.output`    | non          | objet, nom de saison vers puissance de 1 à 15 | répartition égale entre les saisons | La puissance de chaque saison. Une saison omise reçoit `(indice + 1) * 15 / nombre`, arrondi à l'inférieur : quatre saisons donnent 3, 7, 11 et 15 |
| `seasonSensor.others`    | non          | entier, 0 à 15                                | répartition égale entre les saisons | La puissance de chaque saison que `output` omet. `0` ne leur en donne aucune                                                                       |

La puissance est l'état de bloc `power`, donc l'état de bloc doit avoir une variante pour chacune de ses 16 valeurs. Une dimension sans saisons la laisse à 0. Une saison de `output` porte le nom du premier environnement de son entrée dans `order`.

### Planètes Ad Astra

*dimensions*

`<namespace>/dimensions/*.json`

Un bloc `adastra` dans un fichier de dimension fait de cette dimension une planète ou une lune sur l'écran des planètes d'Ad Astra, pour qu'une fusée puisse s'y rendre. Cela demande qu'Ad Astra soit installé et ne fait rien sans lui : le bloc est ignoré et le journal le signale. Seule une dimension que le pack crée lui-même prend le bloc, pas une dimension existante comme `minecraft:overworld`. Tout ce qui est hors du bloc, le ciel, la physique, l'heure et la météo, reste celui de la dimension et fonctionne de la même façon avec ou sans Ad Astra. `RDPLExampleAdAstra.zip` (namespace `rdplplanets`) contient un pack qui fonctionne.

```json
{
  "physics": { "gravity": 0.4 },
  "adastra": {
    "kind": "planet",
    "parent": "mypack:ember",
    "tier": 2,
    "minTier": 2,
    "reachable": true,
    "launchFrom": ["minecraft:overworld"],
    "atmosphere": {
      "breathable": false,
      "temperature": 0.6,
      "corrosive": true
    },
    "solarEnergy": 1.6,
    "exitHeight": 800,
    "landingHeight": 900,
    "fuelMultiplier": 0.9,
    "name": "cinder",
    "distance": 0.75,
    "orbitTime": 2.5
  }
}
```

| Clé              | Requis        | Valeur                      | Défaut                 | Rôle                                                                                                                                                                                                                                                                                               |
| ---------------- | ------------- | --------------------------- | ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`           | non           | `planet`, `moon`, `station` | `planet`               | Ce qu'est la dimension. Une [station](#stations-spatiales-ad-astra) a sa propre section. `asteroids` est ignoré, car Ad Astra n'a pas de dimension d'astéroïdes                                                                                                                                    |
| `parent`         | pour une lune | nom                         | `sol` pour une planète | Le système stellaire d'une planète : `sol` pour le Système solaire propre à Ad Astra, ou un [système stellaire du pack](#systèmes-stellaires-ad-astra) par son id (`mypack:ember`) ou par son chemin dans le namespace de la dimension. Pour une lune, la planète qu'elle orbite, par id ou chemin |
| `tier`           | non           | entier                      | `1`                    | Le palier de fusée dont la planète a besoin                                                                                                                                                                                                                                                        |
| `minTier`        | non           | entier                      | `tier`                 | Le palier de fusée le plus bas pouvant atterrir. Quand les deux sont réglés, celui-ci décide                                                                                                                                                                                                       |
| `reachable`      | non           | booléen                     | `true`                 | `true` : une planète est écrite, elle figure sur l'écran des planètes et une fusée peut y aller. `false` : aucune planète n'est écrite, elle n'est pas sur l'écran des planètes et aucune fusée n'y va. Elle garde tout de même sa place sur la carte                                              |
| `launchFrom`     | non           | liste d'ids de dimension    | aucun                  | D'autres dimensions d'où une fusée peut décoller pour atteindre cette planète. Une entrée qui n'est pas un id est ignorée avec une erreur                                                                                                                                                          |
| `solarEnergy`    | non           | flottant, 0 ou plus         | `1.0`                  | La production des panneaux solaires. `1.0` est celle de l'Overworld                                                                                                                                                                                                                                |
| `exitHeight`     | non           | entier, supérieur à 0       | voir plus bas          | La hauteur à laquelle une fusée qui quitte cette dimension la quitte                                                                                                                                                                                                                               |
| `landingHeight`  | non           | entier, supérieur à 0       | voir plus bas          | La hauteur à laquelle arrive un joueur                                                                                                                                                                                                                                                             |
| `fuelMultiplier` | non           | flottant, 0 ou plus         | `1.0`                  | Le carburant qu'une fusée brûle en décollant d'ici                                                                                                                                                                                                                                                 |

Le bloc prend aussi les [clés de carte](#clés-de-carte-ad-astra), qui placent le corps sur la carte du système stellaire.

| Clé de `atmosphere` | Requis | Valeur              | Défaut  | Rôle                                                                                                                                                                                                                                                                             |
| ------------------- | ------ | ------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `breathable`        | non    | booléen             | `false` | `true` : les joueurs respirent sans combinaison. `false` : ils ont besoin d'une combinaison                                                                                                                                                                                      |
| `temperature`       | non    | flottant, de -1 à 1 | `0`     | `0` correspond à 22 degrés Celsius, `1` à 71 et `-1` à -51, les valeurs intermédiaires étant réparties également de chaque côté. Au-delà de cette plage, elle reste bloquée à l'extrémité                                                                                        |
| `corrosive`         | non    | booléen             | `false` | `true` : une pluie acide tombe. Les biomes de la dimension rejoignent le tag `ad_astra:has_acid_rain` d'Ad Astra, donc `biomes.source` doit valoir `single` ou `list` ; avec toute autre source, rien ne rejoint et le journal le signale. `false` : aucune pluie acide ne tombe |

La gravité est le `physics.gravity` propre à la dimension multiplié par 9.807, et Ad Astra l'applique. Chaque planète ou lune reçoit aussi une dimension d'orbite vide, `<namespace>:<path>_orbit`, que la fusée atteint en montant : pas d'oxygène, pas de gravité, -270 degrés et une énergie solaire de 32. Un corps qui ne peut pas être écrit, parce que sa dimension n'est pas générée par le pack ou que son orbite ne peut pas être créée, n'obtient aucune planète, et le journal dit pourquoi.

**Hauteurs.** Ad Astra utilise une hauteur fixe, 600 (son réglage `atmosphereLeave`), pour quitter une planète, atterrir, arriver depuis l'orbite et tomber hors de l'orbite. Un `exitHeight` ou un `landingHeight` omis vaut le plus grand de 600 et du sommet de construction de la dimension plus 280, ce qui garde la fusée d'une dimension haute au-dessus de sa limite de construction. Une valeur de 0 ou moins est signalée dans le journal, et la valeur par défaut est utilisée. Le masquage n'est que visuel : avec un `exitHeight` supérieur à 600, la fusée et son passager ne sont pas dessinés entre 600 et cette hauteur de sortie, et avec une valeur inférieure à 600 ils ne se masquent jamais.

**Noms.** Ad Astra affiche une planète sous la clé de langue `planet.<namespace>.<path>`, et son orbite sous `planet.<namespace>.<path>_orbit`. Un système stellaire prend `solar_system.<namespace>.<path>`. Mettez-les dans le fichier de langue du pack.

### Systèmes stellaires Ad Astra

*dimensions*

`<namespace>/celestial/*.json`

Un fichier ici décrit un système stellaire, ou une planète, une lune ou une ceinture d'astéroïdes qui se place sur la carte d'un système stellaire du pack sans endroit où atterrir. Cela demande qu'Ad Astra soit installé et ne fait rien sans lui : les fichiers sont ignorés. Un corps sur lequel on peut atterrir est une dimension avec un [bloc `adastra`](#planètes-ad-astra), qui se place lui-même avec les mêmes clés de carte. Les ajouts à la carte ne sont dessinés que sur les systèmes stellaires du pack. Autour de `sol`, Ad Astra dessine son propre Système solaire à partir de ses données de planètes, donc un corps qui ne figure que sur la carte n'y est pas dessiné.

```json
{
  "kind": "system",
  "name": "ember",
  "requires": ["mypack"],
  "star": {
    "icon": "ad_astra:textures/environment/sun.png",
    "relativeSize": 1.2
  }
}
```

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "mypack:ember",
  "icon": "ad_astra:textures/environment/mars.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "orbitTime": 2.5,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5
}
```

```json
{
  "kind": "moon",
  "name": "clinker",
  "parent": "ash"
}
```

```json
{
  "kind": "planet",
  "name": "slag",
  "parent": "mypack:ember",
  "distance": 2.0,
  "beltWidth": 0.15,
  "ringColor": "8A8A8A"
}
```

| Clé        | Requis | Valeur                                      | Défaut | Rôle                                                                                                                                           |
| ---------- | ------ | ------------------------------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`     | oui    | `system`, `planet`, `moon`                  |        | Ce que crée le fichier. `subsystem` et `override` sont ignorés avec une note dans le journal, et toute autre valeur est retirée de la carte    |
| `star`     | non    | objet                                       |        | L'étoile d'un système, dessinée en son centre. Elle prend `icon`, par défaut l'image du soleil d'Ad Astra, et `relativeSize`, par défaut `1.0` |
| `requires` | non    | liste d'ids de mod ou de namespaces de pack | aucun  | Le fichier est ignoré sauf si tous sont présents                                                                                               |

Un `system` prend aussi `name` et `ringColor`. Une planète ou une lune prend les clés de carte ci-dessous. Un corps dont aucun fichier `celestial/` ne définit le système stellaire est retiré de la carte, et le journal le signale. Les clés écrites pour 1.12.2 que cette version ne lit pas (`galaxy`, `galaxyImage`, `mapPosition`, `subsystem`, `scaledDistance`, `galaxyspace`, `extraplanets`) sont ignorées avec une note dans le journal.

### Clés de carte (Ad Astra)

*dimensions*

Chaque corps, qu'il vienne d'un fichier `celestial/` ou du bloc `adastra` d'une dimension, se place sur la carte avec ces clés.

| Clé            | Requis        | Valeur                | Défaut                                                       | Rôle                                                                                                                                                                                                                                |
| -------------- | ------------- | --------------------- | ------------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`         | non           | chaîne                | le nom du fichier ou de la dimension                         | Le nom par lequel un `parent` peut désigner le corps, en plus de son id et de son chemin. Un nom vide retire le corps de la carte                                                                                                   |
| `parent`       | pour une lune | nom                   | `sol` pour une planète                                       | Le système stellaire qu'une planète orbite, ou la planète qu'une lune orbite, par id, chemin ou `name`. Une lune sans `parent` est retirée de la carte                                                                              |
| `icon`         | non           | chemin de texture     | l'image de Mars d'Ad Astra, et l'image de lune pour une lune | L'image sur la carte                                                                                                                                                                                                                |
| `relativeSize` | non           | flottant              | `1.0`, une lune `0.2667`                                     | Sa taille sur la carte                                                                                                                                                                                                              |
| `distance`     | non           | flottant              | `1.0`, une lune `13`                                         | La distance à laquelle il tourne                                                                                                                                                                                                    |
| `orbitTime`    | non           | flottant              | `1.0`, une lune `100`                                        | La durée d'une orbite sur la carte. `0` ou moins le laisse immobile                                                                                                                                                                 |
| `phaseShift`   | non           | flottant, en radians  | `0`                                                          | Où il commence sur son orbite                                                                                                                                                                                                       |
| `ring`         | non           | chemin de texture     | aucun                                                        | Une image d'anneau seul, vu de biais et plus large que haut, dessiné autour du corps sur la carte, derrière et devant lui                                                                                                           |
| `ringSize`     | non           | flottant, 0.1 ou plus | `2.5`                                                        | La largeur de l'anneau, en multiple de la largeur du corps sur la carte                                                                                                                                                             |
| `ringFront`    | non           | texte                 | `bottom`                                                     | La moitié de l'image `ring` qui passe devant le corps : `bottom`, `top`, `left` ou `right`. Toute autre valeur est signalée dans le journal et `bottom` est utilisé                                                                 |
| `ringColor`    | non           | couleur hexadécimale  | `19E599`                                                     | La ligne d'orbite                                                                                                                                                                                                                   |
| `beltWidth`    | non           | flottant, 0 ou plus   | `0`                                                          | Au-dessus de `0`, le corps est une ceinture d'astéroïdes : une bande de cette largeur, dans les unités de `distance`, centrée sur son orbite et bordée et remplie de `ringColor`, sans corps dessiné et sans rien qui tourne autour |

**Ceintures d'astéroïdes.** Ad Astra n'a pas de dimension d'astéroïdes, donc une ceinture n'est dessinée que sur la carte. Donnez à un fichier `celestial/` un `beltWidth`, comme dans le dernier exemple ci-dessus. Une dimension dont le bloc `adastra` indique `"kind": "asteroids"` est ignorée comme planète, et la dimension elle-même se charge comme une dimension ordinaire.

### Stations spatiales Ad Astra

*dimensions*

`<namespace>/dimensions/*.json`

Un fichier de dimension dont le bloc `adastra` porte `kind: "station"` permet aux joueurs de construire une station spatiale en orbite autour d'une planète ou d'une lune du pack, par le bouton « + » de l'écran des planètes d'Ad Astra. Cela demande qu'Ad Astra soit installé et ne fait rien sans lui : le bloc est ignoré et le journal le signale.

```json
{
  "adastra": {
    "kind": "station",
    "parent": "cinder",
    "tier": 2,
    "recipe": {
      "minecraft:iron_block": 8,
      "#forge:ingots/tin": 24
    },
    "structure": "ad_astra:space_station"
  }
}
```

| Clé         | Requis | Valeur                            | Défaut                                                     | Rôle                                                                                                                        |
| ----------- | ------ | --------------------------------- | ---------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------- |
| `kind`      | oui    | `station`                         |                                                            | Fait du fichier une station                                                                                                 |
| `parent`    | oui    | nom                               |                                                            | La planète ou la lune qu'elle orbite : une planète accessible que crée une dimension du pack, par id ou chemin              |
| `tier`      | non    | entier                            | celui de la planète parente                                | Le palier de fusée qui atteint la station                                                                                   |
| `minTier`   | non    | entier                            | `tier`                                                     | Le même, et c'est lui qui décide quand les deux sont réglés                                                                 |
| `recipe`    | non    | objet d'ingrédients et de nombres | la recette de station d'orbite de `earth_orbit` d'Ad Astra | Ce que coûte la construction de la station. Un ingrédient est `namespace:item` ou `#namespace:tag`, un nombre est 1 ou plus |
| `structure` | non    | id de structure                   | `ad_astra:space_station`                                   | La structure construite en orbite                                                                                           |

Le monde de la station est toujours un monde d'orbite vide RDPL avec une plage de construction de -64 à 320, donc `terrain` et `biomes` sont ignorés avec une erreur dans le journal. La station est une orbite comme celle d'une planète : pas d'oxygène, pas de gravité, -270 degrés et une énergie solaire de 32. La clé de la dimension est celle de la station, et son nom vient de `planet.<namespace>.<path>`.

**Ce que fait et ne fait pas la station.**

- Une station n'apparaît pas sur la carte d'Ad Astra. Ad Astra la liste sur la page de la planète.
- Un id d'objet dans une `recipe` n'est vérifié que pour sa forme. Si un objet est inconnu, Ad Astra refuse toute la recette au rechargement.
- Un ingrédient avec des métadonnées (`namespace:item:meta`) ou un simple nom de dictionnaire de minerai est refusé, une clé à la fois, et le journal le signale.
- `showName` et `checklist` n'ont aucun effet.
- Une station refusée, avec un `parent` invalide ou une seconde station sur un parent qui en a déjà une, se charge tout de même comme une dimension vide simple, sans entrée de planète.

**Ciel.** Laissée telle quelle, une station reçoit ce ciel d'Ad Astra :

| Partie            | Défaut                                                                                                   |
| ----------------- | -------------------------------------------------------------------------------------------------------- |
| Soleil            | Le soleil d'Ad Astra, de taille 9, traversant le ciel avec l'heure du jour                               |
| Corps parent      | L'`icon` de la carte du parent, ou l'image de lune d'Ad Astra sans elle, de taille 80, fixe dans le ciel |
| Étoiles           | 13000, à une luminosité de 0.6                                                                           |
| Nuages            | Dessinés                                                                                                 |
| Brouillard, météo | Aucun                                                                                                    |

Quand la dimension règle une clé d'aspect du ciel, le ciel de RDPL est dessiné à la place, et le pack dessine lui-même le corps parent par `sky.bodies`.

## Portails et passages

*le monde*

`<namespace>/blocks/*.json`

Un portail est une définition de bloc ordinaire : la même règle de chemin s'applique, et chaque variante est un bloc de portail.

Un bloc `portal` porte une section `portal` :

```json
{
  "type": "portal",
  "material": "portal",
  "portal": {
    "dimension": "mypack:ruby_world",
    "returnDimension": "minecraft:overworld",
    "gate": "mypack:ruby_gate",
    "cooldown": 60,
    "platform": true,
    "platformBlock": "mypack:ruby_block",
    "sound": "block.portal.travel",
    "owned": true,
    "walkIn": false
  },
  "variants": { "ruby_portal": { "hardness": -1, "light": 11 } }
}
```

| Clé               | Requis | Valeur                                          | Défaut                | Rôle                                                                                                                                                                                                                                                                                                                                                                      |
| ----------------- | ------ | ----------------------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | oui    | id de dimension                                 |                       | Où il vous envoie                                                                                                                                                                                                                                                                                                                                                         |
| `returnDimension` | non    | id de dimension                                 | `minecraft:overworld` | La dimension où il ramène, ou la valeur de repli quand `returnTo` vaut `origin` et que l'origine est inconnue ou n'existe plus                                                                                                                                                                                                                                            |
| `returnTo`        | non    | `fixed` ou `origin`                             | `fixed`               | `fixed` le ramène toujours à `returnDimension`. `origin` le ramène à la dimension d'où il vient, Nether et End compris                                                                                                                                                                                                                                                    |
| `landing`         | non    | `surface` ou `same`                             | `surface`             | `surface` arrive sur le bloc solide le plus haut. `same` arrive à la hauteur d'où vous êtes parti, à l'échelle où les dimensions mettent à l'échelle les distances, dans une pièce découpée autour du portail, avec un sol dessous                                                                                                                                        |
| `torches`         | non    | booléen                                         | `false`               | `true` : avec `landing` `same` et `platform` à `true`, deux torches sont posées dans les coins de la pièce d'atterrissage. `false` : aucune torche n'est posée                                                                                                                                                                                                            |
| `useRange`        | non    | entier, blocs                                   | `0`                   | Au-dessus de 0, un joueur doit se tenir à la hauteur du portail et à moins de ce nombre de blocs pour l'utiliser. `0` désactive la règle                                                                                                                                                                                                                                  |
| `mounted`         | non    | booléen                                         | `true`                | `true` : un joueur monté sur quelque chose peut l'utiliser. `false` : il ne le peut pas                                                                                                                                                                                                                                                                                   |
| `entities`        | non    | `players`, `all` ou une liste de noms d'entités | `players`             | Qui peut entrer. `players` : seulement les joueurs. `all` : toutes les entités. Une liste comme `["minecraft:pig"]` : les joueurs et ces entités. Les entités autres que les joueurs ignorent `allow`, `gate` et le message de monture, et attendent `cooldown` avant de repasser                                                                                         |
| `gate`            | non    | nom de passage                                  | aucun                 | Un passage qui doit être ouvert pour traverser                                                                                                                                                                                                                                                                                                                            |
| `cooldown`        | non    | entier, ticks                                   | `60`                  | Délai avant que le même joueur puisse le réutiliser                                                                                                                                                                                                                                                                                                                       |
| `platform`        | non    | booléen                                         | `true`                | `true` : construit une plateforme d'atterrissage à l'arrivée. Avec `landing` `same`, elle forme le sol de la salle d'atterrissage. `false` : aucune plateforme n'est construite à l'arrivée                                                                                                                                                                               |
| `platformBlock`   | non    | nom de bloc                                     | pierre                | De quoi est faite cette plateforme                                                                                                                                                                                                                                                                                                                                        |
| `sound`           | non    | nom de son                                      | aucun                 | Joué au passage. Voir [noms de sons](11-reference.md#listes-de-valeurs)                                                                                                                                                                                                                                                                                                   |
| `owned`           | non    | booléen                                         | `true`                | `true` : seul celui qui l'a allumé ou construit peut le casser, et il résiste aux explosions. `false` : tout le monde peut le casser, et il ne résiste pas aux explosions                                                                                                                                                                                                 |
| `walkIn`          | non    | booléen                                         | `false`               | `true` : marcher dans le bloc téléporte, comme avec un portail du Nether. `false` : il s'utilise à la main                                                                                                                                                                                                                                                                |
| `allow`           | non    | `owner`, `team` ou `everyone`                   | `everyone`            | Qui peut l'utiliser. `owner` : seul le joueur qui l'a allumé ou construit. `team` : le propriétaire et les joueurs de l'équipe du propriétaire sur le tableau des scores. `everyone` : tout joueur. Un portail sans propriétaire enregistré, comme celui allumé par un fluide, accepte tout le monde. Un joueur refusé reçoit « Ce portail appartient à un autre joueur » |

### Cadres de portail

*portails et passages*

`<namespace>/portalframes/*.json`

Le chemin du fichier est le nom de registre du cadre, qu'une dimension nomme ensuite dans `frames`.

Un cadre est un plan de ce que le joueur doit construire, rien de plus : il indique quels blocs forment le contour et où se trouve le vide, et ne dit rien de la destination du portail. C'est voulu, car une dimension revendique un cadre sans le posséder, et deux dimensions peuvent revendiquer le même.

```json
{
  "name": "Standing Gate",
  "axis": "vertical",
  "legend": { "q": "minecraft:quartz_block", "r": "mypack:ruby_block" },
  "rows": [
    "rqqqqr",
    "q....q",
    "*",
    "rqqqqr"
  ],
  "maxWidth": 6,
  "maxHeight": 9
}
```

| Clé         | Requis | Valeur                                 | Défaut            | Rôle                                                                                                                         |
| ----------- | ------ | -------------------------------------- | ----------------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `name`      | non    | texte                                  | le nom du fichier | Le nom utilisé dans le journal                                                                                               |
| `axis`      | non    | `vertical`, `horizontal` ou `both`     | `vertical`        | S'il se dresse comme un portail du Nether, s'il est posé à plat comme un portail de l'End, ou s'il peut être l'un ou l'autre |
| `legend`    | oui    | objet associant un caractère à un bloc | aucun             | Les blocs que les lignes peuvent utiliser. Un nom de bloc avec états se lit comme partout ailleurs                           |
| `rows`      | oui    | liste de textes                        | aucun             | Le plan, dessiné en commençant par la ligne du haut                                                                          |
| `maxWidth`  | non    | entier                                 | `21`              | Largeur maximale du vide jusqu'où un `*` peut s'étirer                                                                       |
| `maxHeight` | non    | entier                                 | `21`              | Hauteur maximale du vide jusqu'où un `*` peut s'étirer                                                                       |

Trois caractères ne sont pas des blocs. `.` est le vide dans lequel se tient le portail, et un cadre sans vide est refusé. Une espace est une case dont le cadre ne tient pas compte : un contour en L se dessine donc en laissant les coins vides. `*` répète : une ligne composée uniquement de `*` répète la ligne du dessus autant de fois que le joueur l'a construite, et un `*` à l'intérieur d'une ligne répète de la même façon le caractère qui le précède. Il peut ne répéter aucune fois, de sorte que le plan lu en rayant tous les `*` est la plus petite construction qui s'allume, et les maximums ci-dessus sont la plus grande. Un plan sans aucun `*` est exact, et le joueur doit construire cela et rien d'autre.

Un cadre vertical est reconnu sur l'un ou l'autre des axes horizontaux et dans les deux sens, peu importe donc la direction dans laquelle le bâtisseur regardait. Un cadre horizontal est reconnu dans les quatre rotations.

**Sa taille maximale appartient au pack.** `maxWidth` et `maxHeight` sont le plus grand vide jusqu'où un `*` s'étirera, et tout ce qui est plus petit, jusqu'au plancher, est accepté : un pack décide donc si son portail plafonne à 21 comme vanilla ou à 4. Le plancher est un joueur : un cadre dressé est refusé si son vide ne peut pas faire au moins 1 de large sur 2 de haut, un cadre à plat au moins 1 sur 1, et un plan qui ne peut jamais l'atteindre est refusé au chargement par une ligne dans le journal, plutôt que de devenir un cadre que personne ne peut franchir.

**Un cadre coûte d'autant plus cher à rechercher qu'il peut s'étirer.** Avec à la fois un `*` de ligne et un `*` de colonne, toutes les combinaisons jusqu'aux deux maximums sont essayées : un cadre qui s'étire dans les deux sens jusqu'à 21 représente 441 plans. La recherche abandonne plutôt que de se figer, et le signale dans le journal, ce qui est le signe qu'il faut baisser un maximum ou supprimer l'un des étirements.

**Rien n'empêche un cadre d'être en obsidienne allumée au briquet, mais il est prioritaire.** Un cadre est recherché avant que l'objet n'agisse de lui-même : un tel cadre ouvre donc la dimension du pack là où un portail du Nether se serait dressé. Choisissez un autre bloc ou un autre allumeur pour laisser le portail de vanilla tranquille.

### Ouvrir une dimension avec un cadre

*portails et passages*

`<namespace>/dimensions/*.json`

Une dimension s'ouvre par un cadre en portant une section `portal`. Le cadre et ce qui l'allume, ensemble, déterminent la dimension : une même forme de cadre peut donc mener à plusieurs endroits selon ce avec quoi on l'a allumée.

```json
{
  "portal": {
    "frames": ["mypack:standing_gate"],
    "ignitedBy": "minecraft:flint_and_steel",
    "color": "#C77DFF",
    "return": "built",
    "gate": "mypack:ruby_gate",
    "cooldown": 60,
    "platform": true,
    "landing": "same",
    "torches": true,
    "returnTo": "origin",
    "sound": "block.portal.travel"
  }
}
```

| Clé               | Requis | Valeur                                          | Défaut                      | Rôle                                                                                                                                                                                                                                                                                   |
| ----------------- | ------ | ----------------------------------------------- | --------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `frames`          | oui    | liste de noms de cadres                         | aucun                       | Les cadres qui ouvrent cette dimension                                                                                                                                                                                                                                                 |
| `ignitedBy`       | non    | nom d'objet                                     | `minecraft:flint_and_steel` | Ce qu'un joueur tient pour en allumer un                                                                                                                                                                                                                                               |
| `ignitedByFluid`  | non    | nom de bloc de fluide                           | aucun                       | Un bloc de fluide qui s'arrête dans l'ouverture du cadre, ou qui y coule, allume le portail. Avec `ignitedBy` aussi défini, l'un ou l'autre l'allume. Sans `ignitedBy`, seul le fluide le fait                                                                                         |
| `lightGate`       | non    | nom de passage                                  | aucun                       | Un passage qui doit être ouvert pour le joueur qui allume le cadre, sinon le cadre ne s'allume pas. Une dimension avec `lightGate` ne peut pas être allumée par `ignitedByFluid`, puisqu'un fluide n'a pas de joueur à vérifier                                                        |
| `color`           | non    | couleur hexadécimale                            | blanc                       | La couleur dans laquelle le portail est dessiné                                                                                                                                                                                                                                        |
| `return`          | non    | `built`, `player` ou `none`                     | `built`                     | Si un chemin de retour est fourni, construit par le joueur, ou pas du tout                                                                                                                                                                                                             |
| `gate`            | non    | nom de passage                                  | aucun                       | Un passage qui doit être ouvert pour traverser                                                                                                                                                                                                                                         |
| `cooldown`        | non    | entier, ticks                                   | `60`                        | Délai avant que le même joueur puisse traverser à nouveau                                                                                                                                                                                                                              |
| `returnDimension` | non    | id de dimension                                 | `minecraft:overworld`       | La dimension où il ramène, ou la valeur de repli quand `returnTo` vaut `origin` et que l'origine est inconnue ou n'existe plus                                                                                                                                                         |
| `returnTo`        | non    | `fixed` ou `origin`                             | `fixed`                     | `fixed` le ramène toujours à `returnDimension`. `origin` le ramène d'où il vient, Nether et End compris                                                                                                                                                                                |
| `landing`         | non    | `surface` ou `same`                             | `surface`                   | `same` arrive à la hauteur d'où vous êtes parti, dans une pièce avec un sol                                                                                                                                                                                                            |
| `sameHeight`      | non    | `absolute` ou `window`                          | `absolute`                  | Avec `landing` `same` : `absolute` garde la hauteur d'où vous êtes parti, maintenue entre le sol et le plafond du monde d'arrivée. `window` ajoute aussi le décalage de terrain du monde d'arrivée, pour un monde Rubic dont le sol est plus haut ou plus bas que le monde quitté      |
| `avoidStructures` | non    | booléen                                         | `false`                     | `true` : l'arrivée s'écarte d'une structure qui réapparaît et de l'emplacement d'un donjon. `false` : elle peut atterrir à l'intérieur. Dans les deux cas, une arrivée n'écrase jamais un coffre, un générateur ou un bloc incassable, et se déplace de côté quand son cadre le ferait |
| `torches`         | non    | booléen                                         | `false`                     | `true` : avec `landing` `same` et `platform` à `true`, deux torches dans la pièce. `false` : aucune torche n'est posée                                                                                                                                                                 |
| `useRange`        | non    | entier, blocs                                   | `0`                         | Au-dessus de 0, un joueur doit se tenir près de la hauteur du portail pour l'utiliser                                                                                                                                                                                                  |
| `mounted`         | non    | booléen                                         | `true`                      | `true` : un joueur monté sur quelque chose peut l'utiliser. `false` : il ne le peut pas                                                                                                                                                                                                |
| `entities`        | non    | `players`, `all` ou une liste de noms d'entités | `players`                   | Qui peut entrer. `players` : seulement les joueurs. `all` : toutes les entités. Une liste comme `["minecraft:pig"]` : les joueurs et ces entités. Les entités autres que les joueurs ignorent `allow` et `gate`                                                                        |
| `platform`        | non    | booléen                                         | `true`                      | `true` : construit une plateforme d'atterrissage à l'arrivée. Avec `landing` `same`, elle forme le sol de la salle d'atterrissage. `false` : aucune plateforme n'est construite à l'arrivée                                                                                            |
| `platformBlock`   | non    | nom de bloc                                     | pierre                      | De quoi est faite cette plateforme                                                                                                                                                                                                                                                     |
| `sound`           | non    | nom de son                                      | aucun                       | Joué au passage. Voir [noms de sons](11-reference.md#listes-de-valeurs)                                                                                                                                                                                                                |
| `owned`           | non    | booléen                                         | `false`                     | `true` : seul celui qui l'a allumé peut le casser, et il résiste aux explosions. `false` : tout le monde peut le casser                                                                                                                                                                |
| `allow`           | non    | `owner`, `team` ou `everyone`                   | `everyone`                  | Qui peut l'utiliser. `owner` : seul le joueur qui l'a allumé. `team` : le propriétaire et les joueurs de l'équipe du propriétaire sur le tableau des scores. `everyone` : tout joueur. Un portail sans propriétaire enregistré accepte tout le monde                                   |

Le bloc qui occupe le vide n'est pas écrit par le pack. Une dimension dotée d'une section `portal` en reçoit un qui lui est propre, dessiné avec la texture de portail du jeu sous `color`, que l'on traverse en marchant plutôt qu'en l'utilisant à la main, et incassable. La couleur se multiplie à la texture, comme le fait un `tintindex` : `#C77DFF` conserve le violet du Nether et `#4CFFB0` le rend toxique. Pour un portail dont la texture n'est pas du tout celle de vanilla, écrivez votre propre bloc `portal` ordinaire avec sa texture, dessinée si vous le souhaitez comme une [carte de pixels](03-blocks-and-items-1.md#textures-écrites-sous-forme-de-cartes-de-pixels), où `tint` peut faire un dégradé entre deux couleurs.

`return` décide de ce qui se passe de l'autre côté. `built` dresse le même cadre, à la taille construite par le joueur, et l'allume, ce qui est le comportement de vanilla. `player` ne construit rien mais permet d'allumer là-bas le même cadre : le chemin du retour doit donc être trouvé et fabriqué. `none` refuse purement et simplement d'allumer le cadre dans cette dimension, et le voyage est à sens unique.

**Un cadre, plusieurs dimensions.** Le couple formé par un cadre et l'objet qui l'allume détermine la dimension : le même `standing_gate` allumé au briquet et allumé avec l'allumeur propre au pack ouvre donc deux endroits différents, chacun avec sa couleur. Deux dimensions revendiquant le même cadre *et* le même objet constituent une erreur du pack : la seconde est refusée et le journal le dit, plutôt que de laisser l'une des deux l'emporter en silence.

Casser n'importe quel bloc du cadre éteint le portail, comme dans vanilla.

### Passages

*portails et passages*

`<namespace>/gates/*.json`

Le chemin du fichier est le nom de registre du passage, qu'un portail nomme ensuite dans `gate`.

Un passage sans `dimension` peut aussi masquer un corps céleste, voir [Le moteur de rendu du ciel](#le-moteur-de-rendu-du-ciel).

Toutes les clés, montrées d'un coup. Un vrai fichier n'écrit que celles dont il a besoin.

```json
{
  "dimension": "mypack:ruby_world",
  "name": "The Ruby Gate",
  "scope": "player",
  "teamless": "player",
  "open": false,
  "unlock": {
    "hold": "mypack:ruby_key",
    "consume": "mypack:ruby",
    "consumeCount": 4,
    "craft": "mypack:ruby_pickaxe",
    "advancement": "mypack:story/ruby",
    "killed": "minecraft:wither",
    "killedCount": 2,
    "killedDrops": "mypack:ruby_key",
    "killedTally": "player",
    "team": "red",
    "objective": "quests",
    "scoreAtLeast": 5,
    "teamAndScore": "alone",
    "data": { "name": "quest.stage", "atLeast": 2 }
  },
  "unlockedMessage": "%dim% is now open",
  "blockedMessage": "You need %item% to enter %dim%",
  "safeReturn": true,
  "stayMinutes": 20,
  "stayReset": "day",
  "stayMessage": "%dim%: %time% left",
  "stayWarn": [60, 30, 10, 5],
  "onExpire": { "exit": true, "function": "mypack:time_up", "message": "Your time in %dim% is up" },
  "dropOnLeave": { "keep": ["mypack:ruby_key"], "enderChest": true, "message": "Loot from %dim% stays behind" },
  "portalBlocks": ["mypack:ruby_portal"],
  "requires": ["mypack"]
}
```

| Clé               | Requis | Valeur                                        | Défaut                           | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ----------------- | ------ | --------------------------------------------- | -------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | non    | id de dimension                               | aucune                           | La dimension qu'il garde. Un passage sans dimension n'en garde aucune et ne verrouille que les [relais](03-blocks-and-items-1.md#relais) qui le nomment                                                                                                                                                                                                                                                                                                                                                                      |
| `name`            | non    | texte                                         | le nom du fichier                | Affiché au joueur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `scope`           | non    | `player`, `global`, `team`                    | `player`                         | Un joueur à la fois, le monde entier d'un coup, ou toute l'équipe de celui qui l'ouvre (une équipe est un camp du dossier `<namespace>/teams` du pack ; un joueur le rejoint s'il figure dans son `players`, avec `/rdplserver team join <nom>` sauf si le camp met `joinable` à false, avec `/rdplserver team join` seul vers le plus petit camp en `balance`, ou par le tirage de `picks`, voir [Équipes](08-game-modes.md#qui-rejoint))                                                                                   |
| `teamless`        | non    | `player`, `refuse`                            | `player`                         | Avec la portée `team`, ce qu'obtient un joueur sans équipe : un déverrouillage à lui ou un refus                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `open`            | non    | booléen                                       | `false`                          | `true` : il démarre ouvert. `false` : il démarre fermé                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `unlock`          | non    | objet                                         |                                  | Ce qui l'ouvre. Voir ci-dessous                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `unlockedMessage` | non    | texte                                         | `%dim% is now open`              | Affiché quand il s'ouvre                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `blockedMessage`  | non    | texte                                         | `You need %item% to enter %dim%` | Affiché quand il refuse                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `safeReturn`      | non    | booléen                                       | `false`                          | `true` : un joueur refoulé est déposé en lieu sûr dans le monde qu'il tentait de quitter : près de son lit ou de son ancre de réapparition chargée s'ils s'y trouvent encore, sinon au point d'apparition de ce monde. `false` : un joueur refoulé n'est pas déplacé vers un lieu sûr                                                                                                                                                                                                                                        |
| `requires`        | non    | liste d'ids de mods ou de namespaces de packs | aucun                            | Le passage est ignoré à moins que tous soient présents                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `portalBlocks`    | non    | liste de noms de blocs                        | tous les portails                | Limite le passage à ces blocs de portail, de sorte qu'une dimension peut avoir un passage gardé et un passage ouvert                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments`    | non    | liste de noms d'environnement                 | aucun                            | La porte refuse sauf si l'un de ces [environnements](#environnements) est actif à l'endroit où se tient le joueur, relu à chaque vérification de la porte. Vide ou absent : aucune vérification. Lu dans la dimension où se trouve le joueur                                                                                                                                                                                                                                                                                 |
| `stayMinutes`     | non    | entier                                        | aucune                           | Un budget de temps en minutes pour la `dimension` du passage. Le temps décroît pendant que le joueur est dans cette dimension, une seconde à la fois, et il est conservé avec le joueur à travers les déconnexions et les redémarrages. Quand il est épuisé, le joueur est renvoyé dehors, et une nouvelle entrée dans la dimension est refusée jusqu'à ce que le budget revienne (voir `stayReset`). Exige `dimension` ; sans elle, ou avec une valeur de 0 ou moins, le journal le signale et le passage n'a pas de budget |
| `stayReset`       | non    | `never`, `day`, `visit`                       | `never`                          | Quand le temps utilisé est rendu. `never` : il ne l'est pas. `day` : au début de chaque nouveau jour de l'Overworld. `visit` : chaque fois que le joueur est sorti de la dimension, si bien que chaque visite commence avec le budget complet. Tout autre mot est journalisé et `never` est utilisé                                                                                                                                                                                                                          |
| `stayMessage`     | non    | chaîne                                        | `%dim%: %time% left`             | Affiché dans la barre d'action pendant que le budget s'écoule. `%dim%` est le `name` du passage et `%time%` le temps restant en minutes et secondes, comme `0:30`                                                                                                                                                                                                                                                                                                                                                            |
| `stayWarn`        | non    | liste d'entiers                               | `[60, 30, 10, 5, 4, 3, 2, 1]`    | Les secondes restantes auxquelles `stayMessage` est affiché. Une liste vide ne l'affiche jamais. Une entrée qui n'est pas un nombre est ignorée                                                                                                                                                                                                                                                                                                                                                                              |
| `onExpire`        | non    | objet                                         | aucune                           | Ce qui se passe quand le budget est épuisé. Voir plus bas                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `seasonsIn`       | non    | nom de dimension                              | la dimension du joueur           | Seulement avec `seasons` : la dimension du pack dont l'horloge des saisons est lue, comme `mypack:ruby_realm`. Les environnements sont toujours lus là où se tient le joueur                                                                                                                                                                                                                                                                                                                                                 |
| `dropOnLeave`     | non    | `true` ou objet                               | aucune                           | Marque ce qu'un joueur obtient dans la dimension et le lâche quand il la quitte. `true` prend chaque défaut ci-dessous. Exige `dimension` ; sans elle le journal le signale et rien n'est marqué                                                                                                                                                                                                                                                                                                                             |
| `when`            | non    | objet                                         | aucune                           | Une condition comme le `when` d'une carte, vérifiée au moment où le joueur tente de passer. Son membre `script` (`script` ou `scriptFile`, avec `args` et `include`) refoule le joueur quand le script renvoie une valeur fausse. Un script en échec ne refoule personne                                                                                                                                                                                                                                                     |

`unlock` accepte `hold` (un objet qui doit être tenu en main), `holdIn` (`inventory`, par défaut, ou `contents` : avec `contents`, l'objet compte aussi lorsqu'il se trouve dans une bourse ou un autre objet conteneur que le joueur porte, et pas seulement en vrac dans l'inventaire), `consume` avec `consumeCount` (`1`), `craft` (un objet qui doit avoir été fabriqué), `smelt` (un objet sorti d'un four), `advancement`, et `killed` (un nom d'entité : le passage s'ouvre pour quiconque en tue une, de sorte qu'un boss peut détenir la clé d'un monde) avec `killedCount` (`1`) quand une seule ne suffit pas, comptabilisé par joueur ou pour le monde entier selon la portée. `killedRank` (le nom d'un rang de mob) ne compte que les victimes d'un mob ayant tiré ce rang. Ajouter `killedDrops` (un nom d'objet) fait que les morts comptées déposent cet objet aux pieds du tueur au lieu d'ouvrir le passage, et remet le compte à zéro : une clé peut ainsi être regagnée et remise à quelqu'un qui ne s'est jamais battu pour elle ; conditionnez le passage à `hold` ou `consume` du même objet pour en faire la clé. `%item%`, `%mob%` et `%dim%` sont remplis pour vous. Une clé que lâche un mob n'exige rien de spécial ici : donnez le butin au mob et conditionnez le passage à `hold` ou `consume`. `team`, et `objective` avec `scoreAtLeast`, l'ouvrent pour un joueur de cette équipe du tableau des scores dont le score dans cet objectif atteint au moins cette valeur, les mêmes conditions que le `when` d'une carte ; chacune fonctionne aussi seule. Elles sont vérifiées au moment où le joueur le franchit, puis le passage s'ouvre dans sa portée comme pour tout autre déverrouillage. Avec la portée `team`, un déverrouillage appartient à l'équipe de celui qui l'a ouvert : tous ses membres passent, y compris ceux qui la rejoignent plus tard, et un joueur sans équipe ne le déverrouille que pour lui-même. `teamAndScore` décide comment ces deux conditions comptent : `alone` (par défaut) leur permet d'ouvrir le passage à elles seules, tandis que `with` en fait une condition de plus, si bien que le passage ne s'ouvre qu'une fois une autre clé de déverrouillage remplie, et seulement pour un joueur qui est aussi dans cette équipe avec ce score. `killedTally` à `team` additionne pour `killedCount` toutes les éliminations de l'équipe du tueur, au lieu de celles de chaque joueur séparément (`player`, par défaut) ; un tueur sans équipe compte toujours seul. `teamless` à `refuse` repousse un joueur sans équipe devant un passage de portée `team`, au lieu de le laisser le déverrouiller pour lui-même (`player`, par défaut).

| Clé            | Type                      | Défaut      | Rôle                                                                                                                                            |
| -------------- | ------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `hold`         | identifiant d'objet       | aucun       | Un objet que le joueur doit tenir en main                                                                                                       |
| `holdIn`       | `inventory` ou `contents` | `inventory` | Où `hold` cherche : `inventory` seulement dans l'inventaire du joueur, `contents` aussi dans une bourse ou un autre objet conteneur qu'il porte |
| `smelt`        | identifiant d'objet       | aucun       | Un objet que le joueur doit sortir d'un four                                                                                                    |
| `craft`        | identifiant d'objet       | aucun       | Un objet que le joueur doit avoir fabriqué                                                                                                      |
| `consume`      | identifiant d'objet       | aucun       | Un objet retiré au joueur pour ouvrir le passage                                                                                                |
| `consumeCount` | entier, 1 et plus         | `1`         | Combien de `consume` sont retirés                                                                                                               |
| `advancement`  | identifiant de progrès    | aucun       | Un progrès que le joueur doit avoir obtenu                                                                                                      |
| `killed`       | identifiant d'entité      | aucun       | Une entité dont les morts ouvrent le passage                                                                                                    |
| `killedCount`  | entier, 1 et plus         | `1`         | Combien de morts de `killed` sont nécessaires                                                                                                   |
| `killedRank`   | nom de rang de mob        | aucun       | Ne compte que les morts d'un mob ayant tiré ce rang                                                                                             |
| `killedDrops`  | identifiant d'objet       | aucun       | Fait lâcher cet objet aux pieds du tueur à chaque mort comptée, au lieu d'ouvrir le passage                                                     |
| `team`         | nom d'équipe              | aucun       | Une équipe du tableau des scores dont le joueur doit faire partie                                                                               |
| `objective`    | nom d'objectif            | aucun       | L'objectif du tableau des scores que vérifie `scoreAtLeast`                                                                                     |
| `scoreAtLeast` | entier                    | aucun       | Le score minimum dans `objective` que doit avoir le joueur                                                                                      |

`unlock` accepte aussi `worn`, le nom d'un objet que le joueur doit porter : dans les quatre emplacements d'armure, ou dans un emplacement Curios quand Curios est installé. `worn` prend un id d'objet sans métadonnées, et un objet aux données modifiées ne compte que lorsque le nom est un objet simple. Tant que le joueur le porte, le passage lui est ouvert. Par défaut, traverser un portail ou un passage en portant l'objet déverrouille aussi le passage pour de bon dans sa portée, comme tout autre déverrouillage. Mettre `each` à `true` dans `unlock` désactive cela : l'objet doit être porté à chaque fois, rien n'est retenu, et l'ôter referme le passage. `%item%` dans `blockedMessage` affiche le nom de l'objet quand `worn` est la seule chose que le passage demande. Un nom d'objet qui n'existe pas est consigné, et le passage ne peut alors pas être ouvert en le portant. `each` sans `worn` est consigné et ne fait rien.

```json
{
  "dimension": "mypack:ruby_world",
  "unlock": { "worn": "minecraft:iron_helmet", "each": true }
}
```

`unlock` accepte aussi `data`, une vérification ou une liste de vérifications comme dans [Données synchronisées](05-creatures-and-hazards.md#données-synchronisées). Elle n'ouvre pas le passage : c'est une condition de plus, vérifiée à chaque tentative de passage, si bien qu'un passage ouvert, ou déjà déverrouillé pour le joueur, le renvoie quand même avec `blockedMessage` tant qu'une vérification échoue.

**Temps imparti.** `onExpire` accepte ces clés. Ses membres de script fonctionnent comme dans [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition).

```json
{
  "onExpire": {
    "exit": true,
    "function": "mypack:time_up",
    "scriptFile": "scripts/time_up.js",
    "args": { "grace": 60 },
    "include": ["scripts/lib/gates.js"]
  }
}
```

| Clé          | Requis | Valeur                        | Défaut                     | Rôle                                                                                                                                                                                                                                                                                                             |
| ------------ | ------ | ----------------------------- | -------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `exit`       | non    | booléen                       | `true`                     | `true` : envoie le joueur à son lit ou au point d'apparition de l'Overworld. Il descend d'abord de tout véhicule, et les objets du coffre d'un véhicule partent avec lui. `false` : le joueur n'est pas déplacé. Si le déplacement échoue, le journal avertit                                                    |
| `function`   | non    | id de fonction                | aucune                     | Lance cette fonction en tant que joueur, après le message                                                                                                                                                                                                                                                        |
| `script`     | non    | texte JavaScript              | aucune                     | Script en ligne lancé en tant que joueur quand le temps s'épuise, avant le message et `function`. Un script qui renvoie `"cancel"` laisse le joueur rester pour le reste de ce séjour : il n'est pas renvoyé, et ni le message ni `function` ne s'exécutent. Un script en échec est journalisé et ne change rien |
| `scriptFile` | non    | fichier `.js` sous `scripts/` | aucune                     | S'exécute comme `script`, depuis un fichier du pack. Donnez l'un de `script` et `scriptFile`, pas les deux                                                                                                                                                                                                       |
| `args`       | non    | objet                         | aucune                     | Transmis au script sous le nom `args`                                                                                                                                                                                                                                                                            |
| `include`    | non    | fichier ou liste de fichiers  | aucune                     | Fichiers `.js` sous `scripts/` qui s'exécutent d'abord, dans la même portée que le script                                                                                                                                                                                                                        |
| `message`    | non    | texte                         | `Your time in %dim% is up` | Montré dans la barre d'action quand le temps s'épuise, et à nouveau chaque fois qu'un joueur tente d'entrer alors qu'il est épuisé. `%dim%` est le `name` du passage. Vide n'affiche rien                                                                                                                        |

**Butin qui reste.** Avec `dropOnLeave`, un objet qu'un joueur ramasse, fabrique, fond ou sort d'un conteneur pendant qu'il est dans la dimension est marqué. Quand le joueur quitte la dimension, chaque objet marqué qu'il porte tombe à l'endroit où il se tenait, avec un court délai avant de pouvoir être ramassé à nouveau, et `message` s'affiche. Un objet marqué dans une boîte de shulker ou un autre conteneur d'objets compte, et un bateau ou un wagonnet qui transporte des objets marqués ne peut pas partir. Un objet marqué porte un tag jusqu'à ce qu'il tombe, si bien qu'il ne se combine pas avec un objet non marqué. Un joueur qui meurt avec `keepInventory` activé laisse tomber les objets marqués à l'endroit de sa mort. Ce que le joueur porte désigne son inventaire, son armure et ses mains, un coffre sur le véhicule qu'il monte, et les emplacements que porte Curios. `dropOnLeave` accepte ces clés.

| Clé          | Requis | Valeur                 | Défaut                         | Rôle                                                                                                                                                                                                 |
| ------------ | ------ | ---------------------- | ------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keep`       | non    | liste de noms d'objets | aucun                          | Objets qui ne sont jamais marqués, écrits `modid:name`, et qui correspondent à l'objet quelle que soit sa donnée. Un nom qui n'est pas un objet connu, ou sans `modid:`, est consigné et ignoré      |
| `enderChest` | non    | booléen                | `true`                         | `true` : les objets marqués dans le coffre de l'Ender du joueur sont lâchés eux aussi à son départ. `false` : ils restent dedans. Une mort avec `keepInventory` ne lâche jamais le coffre de l'Ender |
| `message`    | non    | texte                  | `Loot from %dim% stays behind` | Montré dans la barre d'action quand au moins un objet a été lâché. `%dim%` est le `name` du passage et `%count%` le nombre d'objets. Vide n'affiche rien                                             |

Les passages gardent aussi les dimensions du jeu : un passage dont la `dimension` est `minecraft:the_nether` se dresse devant chaque portail du Nether.

**Passages pour relais.** Un [relais](03-blocks-and-items-1.md#relais) nomme un passage dans `gate` et reste verrouillé pour un joueur tant que le passage n'est pas ouvert pour lui, avec les mêmes portées, règles de déverrouillage et messages qu'un portail. Donnez le même passage à tous les relais d'un réseau pour verrouiller le réseau d'un seul bloc. Pour ouvrir un passage en dépensant un objet à un relais, ajoutez le bloc du relais à `portalBlocks` et donnez au passage un objet `consume`. Ce passage n'a pas de `dimension`, et un bloc de relais le nomme avec `"gate": "mypack:northgate_network"` :

```json
{
  "name": "Northgate Network",
  "scope": "player",
  "unlock": { "consume": "minecraft:emerald", "consumeCount": 3 },
  "portalBlocks": ["mypack:northgate"]
}
```

`/rdplserver gate list` affiche `-` pour un passage sans dimension.

**Ad Astra.** Sur 1.20.1 et 1.21.1, une planète derrière un passage est masquée de l'écran des planètes d'Ad Astra pour un joueur que le passage bloque, et un atterrissage y est refusé. Une construction de station derrière un passage est refusée par le serveur, bien que le bouton « + » de la station reste affiché quand sa planète parente est bloquée. Voir [Planètes Ad Astra](#planètes-ad-astra).

## Le monde profond

*le monde*

L'Overworld peut être plus haut ou plus profond que ne le permet le jeu, et l'espace qui s'ouvre sous le terrain est rempli par une génération qui lui est propre. Quatre clés `terrain` s'en chargent, dans le bloc `settings` d'un modèle de monde comme les autres ; une dimension de pack fait de même avec `minHeight` et `maxHeight` dans son propre `terrain`.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldMinHeight": -320,
    "worldMaxHeight": 320,
    "deepStone": "mypack:slate",
    "noiseCaves": "deep"
  }
}
```

| Clé              | Valeur                                                                     | Défaut | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ---------------- | -------------------------------------------------------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldMinHeight` | entier, multiple de 16, jusqu'à -2032                                      | `-64`  | Le bloc le plus bas de l'Overworld. Le plancher du jeu est -64 ; plus bas, on obtient un monde profond sous le terrain vanilla, en pierre pleine jusqu'à ce que la couche de worldgen la creuse ou que `noiseCaves` prolonge les grottes du jeu vers le bas. Appliqué uniquement via le préréglage généré : un monde créé avant le pack garde sa hauteur                                                              |
| `worldMaxHeight` | entier, multiple de 16, jusqu'à 2032 et au plus 4064 au-dessus du plancher | `320`  | Le bloc situé au-dessus du sommet de l'Overworld. Le sommet du jeu est 320 ; plus haut, on obtient un ciel dégagé au-dessus du terrain vanilla                                                                                                                                                                                                                                                                        |
| `deepStone`      | nom de bloc                                                                | aucun  | Le bloc dont est fait le monde sous le terrain vanilla quand le plancher descend sous -64, par exemple le deepslate propre à un pack. Il se fond dans le deepslate sur les huit couches sous -64, comme le deepslate se fond dans la pierre. Vide, il garde la pierre                                                                                                                                                 |
| `noiseCaves`     | `off`, `deep` ou `world`                                                   | `off`  | Où les grottes, tunnels, nouilles et aquifères du jeu se poursuivent quand le plancher descend sous -64 : `off` garde le monde sous le terrain vanilla en pierre profonde pleine pour que la couche de worldgen la creuse, `deep` les prolonge jusqu'au plancher avec les lacs de lave déplacés dans ses dix couches du bas, `world` signifie la même chose sur cette version car le terrain vanilla en comporte déjà |

Le monde profond est l'endroit où les entrées de worldgen, régions de grottes et groupes de dureté d'un pack font leur travail : `minHeight` et `maxHeight` sur une entrée descendent aussi bas que le plancher. Les éléments placés du jeu restent cantonnés au terrain vanilla : celui dont la hauteur se compte depuis le bas du monde, dont les diamants du jeu et la redstone basse, compte toujours depuis -64, et un placement qui tomberait sous -64 est écarté, comme dans un monde dont le plancher est -64. Les clés de 1.12.2 `deepRavines`, `oreVeins` et le monde rubic lui-même n'ont pas d'équivalent ici, puisque la génération de ce moteur couvre déjà tout, du plancher au plafond.

## Terres du ciel

*le monde*

Quand `worldMaxHeight` dépasse 320, le ciel ouvert au-dessus du terrain vanilla peut être rempli d'une terre qui lui est propre. `skyStone` l'active, et le bruit de grottes du jeu la façonne : ce qui serait une grotte en bas est plein en haut, si bien que le ciel se rassemble en îles flottantes. Les clés se placent dans le bloc `settings` d'un modèle de monde ; une dimension de pack dont `maxHeight` dépasse 320 les prend aussi.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldMaxHeight": 1024,
    "skyStone": "mypack:cloudstone",
    "skyShape": "islands",
    "skyIslands": 0.4,
    "skyThickness": 3.0,
    "skyHeights": [400, 900],
    "skyAnimals": false
  }
}
```

| Clé            | Valeur                | Défaut    | Rôle                                                                                                                                                                                                                                                                                                                                           |
| -------------- | --------------------- | --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skyStone`     | nom de bloc           | aucun     | Le bloc dont est fait le ciel au-dessus du terrain vanilla quand `worldMaxHeight` dépasse 320, façonné en terre flottante par le bruit de grottes du jeu : ce qui est grotte en bas est île en haut. Le dessus et le remplissage viennent de la règle de surface de chaque biome. Vide laisse le ciel vide                                     |
| `skyShape`     | `islands` ou `caves`  | `islands` | En quoi le ciel au-dessus du terrain vanilla est façonné : `islands` pour de la terre flottante, ou `caves` pour de la roche pleine creusée de grottes. Utilisé seulement quand `skyStone` nomme un bloc                                                                                                                                       |
| `skyIslands`   | nombre, -1.0 à 1.0    | `0.5`     | À quel point le ciel se rassemble en îles, de -1 pour une terre presque continue à 1 pour un ciel vide. Plus bas étale la terre sur davantage de ciel, plus haut laisse des morceaux moins nombreux et plus petits. Utilisé seulement quand `skyStone` nomme un bloc et que `skyShape` vaut `islands`                                          |
| `skyThickness` | nombre, 0.0 à 8.0     | `2.0`     | À quel point une île du ciel est pleine. Plus haut remplit les îles, plus bas les évide et fait disparaître leurs bords. Utilisé seulement quand `skyStone` nomme un bloc et que `skyShape` vaut `islands`                                                                                                                                     |
| `skyHeights`   | liste de deux nombres | vide      | Le bloc le plus bas et le plus haut que la terre du ciel peut atteindre. Vide remplit tout le monde au-dessus du terrain vanilla. Utilisé seulement quand `skyStone` nomme un bloc                                                                                                                                                             |
| `skyAnimals`   | booléen               | `true`    | `true` : les mobs autres que les monstres apparaissent naturellement sur la terre du ciel au-dessus du terrain vanilla, les îles du ciel avant tout. `false` : garde animaux, chauves-souris et tout autre mob qui n'est pas un monstre sur le sol en dessous. Les générateurs de monstres ne sont pas concernés. Une clé du groupe `spawning` |

`skyStone` et `skyShape` acceptent aussi une liste : une valeur seule vaut pour toutes les dimensions, et une entrée écrite `dimension=value`, comme `mypack:skylands=caves`, ne règle que cette dimension. Les `skyStone`, `skyIslands` et `skyThickness` d'un fichier de biome changent la terre du ciel au-dessus de ce biome, et ceux d'une région de grottes la changent à l'intérieur de la région, avant ceux du biome ; une région de grottes n'atteint le ciel que là où son `maxHeight` dépasse 320. La terre du ciel ne commence jamais sous 320, et son sommet reste sous le plafond du monde. Les éléments de sol du jeu sous une île trouvent toujours le sol en dessous, et chaque île reçoit les plantes, les arbres et les animaux de son biome.

[Sommaire](../../HOWTO.md#français) · [← Précédent](05-creatures-and-hazards.md) · [Suivant →](06-the-world-2.md)
