[Sommaire](../../HOWTO.md#français) · [← Précédent](05-creatures-and-hazards-2.md) · [Suivant →](06-the-world-2.md)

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
  "dimensions": [0],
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
  "roles": { "ocean": "mypack:ruby_ocean" }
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

| Clé          | Requis | Valeur                                                                      | Défaut                | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ------------ | ------ | --------------------------------------------------------------------------- | --------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | non    | texte                                                                       | le nom du fichier     | Affiché dans le journal et dans les rapports                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `default`    | non    | nom de biome ou `void`                                                      | `void`                | Ce qui comble un biome supprimé par le blocage                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `roles`      | non    | objet de rôle vers biome                                                    | aucun                 | Biomes qui remplissent des rôles particuliers, comme l'océan ou la rivière                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `structures` | non    | objet de [nom de structure](11-reference.md#listes-de-valeurs) vers booléen | aucun                 | Structures vanilla à `true` ou à `false`                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `settings`   | non    | objet                                                                       | aucun                 | Les réglages que le modèle donne à ce mod, comme `oreWhitelist` ou `pregenOnNewWorld`. `pregenRuns` s'exécute quand un pregen se termine, et `resetRuns` quand une réinitialisation a lieu. Chacun accepte un id de fonction, ou un objet avec `runs`, `script` ou `scriptFile`, `args` et `include`, tous facultatifs. La fonction s'exécute d'abord, puis le script, comme dans [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition) ; un script en échec est journalisé et ne change rien |
| `dimensions` | non    | liste d'identifiants ou de noms                                             | toutes les dimensions | Les dimensions auxquelles il s'applique, par identifiant ou `namespace:name` d'un fichier de dimension du pack                                                                                                                                                                                                                                                                                                                                                                                                         |
| `gameRules`  | non    | objet associant un identifiant de dimension à des règles                    | aucun                 | Règles de jeu par identifiant de dimension, comme dans [Règles de jeu](#règles-de-jeu), placées sous les fichiers `gamerules`. Seules les dimensions couvertes par la liste `dimensions` du modèle comptent                                                                                                                                                                                                                                                                                                            |

Un réglage qui va dans `settings` n'existe que là : la configuration n'a aucune clé pour lui. Une clé au niveau supérieur absente de la table, et un nom dans `settings` qui n'est pas un réglage, sont consignés comme avertissement, pour chaque modèle livré par un pack et pas seulement pour le modèle actif, afin qu'une faute de frappe apparaisse tout de suite. Quand un groupe `control` vaut `global` ou `off`, le journal indique que les réglages du modèle actif ne sont pas lus pour lui.

Le modèle actif est déterminé par l'option de configuration `worldTemplate`. Laissée sur `auto`, le pack de plus haute priorité qui en livre un l'emporte, selon le même ordre que tout le reste. Nommer un modèle à cet endroit le choisit d'office.

## Règles de jeu

*le monde*

`<namespace>/gamerules/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent.

```json
{
  "0": {
    "doWeatherCycle": "false",
    "keepInventory": "true",
    "randomTickSpeed": "3"
  },
  "-1": {
    "doMobSpawning": "true"
  }
}
```

Chaque clé est l'identifiant du monde auquel les règles appartiennent : `0` pour l'Overworld, `-1` pour le Nether, `1` pour l'End, et ce qu'un mod utilise pour les siens. Les valeurs sont des textes, comme dans la commande `/gamerule`, donc `"false"` plutôt que `false`. Elles s'appliquent aux nouveaux mondes. Un fichier de dimension porte les mêmes règles dans un bloc `gameRules`, qui ne s'applique alors qu'à ce monde. Une règle modifiée en jeu, par le `/gamerule` d'un opérateur ou par un autre mod, est enregistrée avec le monde et l'emporte sur la valeur du pack après un redémarrage ; la remettre à la valeur du pack efface la modification enregistrée. Le `gameRules` d'un modèle de monde se place sous ces fichiers, et le `gameRules` d'un fichier de dimension au-dessus d'eux. Le `rules.gameRules` d'un environnement se superpose à tous ceux-ci tant qu'il est actif ; un changement `/gamerule` d'un opérateur l'emporte sur toutes les valeurs du pack et reste en place lors des changements d'environnement, même remis à la valeur du pack, jusqu'à ce que le pack cesse de superposer cette règle à la dimension.

## Biomes

*le monde*

`<namespace>/biomes/*.json`

Le chemin du fichier est le nom de registre du biome : `mypack/biomes/ruby_forest.json` enregistre donc `mypack:ruby_forest`. `name` n'est que ce qui est montré au joueur.

Toutes les clés, montrées d'un coup. Un vrai fichier n'écrit que celles dont il a besoin.

```json
{
  "name": "Ruby Forest",
  "id": 200,
  "types": ["FOREST", "DENSE", "WET"],
  "temperature": 0.7,
  "rainfall": 0.8,
  "rain": true,
  "snow": false,
  "baseHeight": 0.15,
  "heightVariation": 0.25,
  "topBlock": "mypack:ruby_grass",
  "fillerBlock": "minecraft:dirt",
  "stoneBlock": "mypack:ruby_stone",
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
    "villageSpawn": true,
    "strongholds": false,
    "playerSpawn": true
  },
  "villageType": "oak",
  "minHeight": 100,
  "maxHeight": 156,
  "replaces": ["minecraft:plains", "minecraft:forest"],
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.2,
  "skyThickness": 2.0,
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 },
  "requires": ["mypack"]
}
```

### Le biome

*biomes*

| Clé         | Requis | Valeur                                        | Défaut             | Rôle                                                                                                                                                                                                                                                                |
| ----------- | ------ | --------------------------------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`      | non    | texte                                         | le nom du fichier  | Nom montré au joueur                                                                                                                                                                                                                                                |
| `id`        | non    | entier                                        | attribué pour vous | Identifiant de biome fixe. À définir seulement si vous avez besoin qu'il soit stable                                                                                                                                                                                |
| `inherits`  | non    | nom de fichier (`ns:chemin` ou `chemin`)      | aucun              | Part d'un autre fichier de biome, puis remplace ce qui diffère. Les biomes vanilla se nomment avec `baseBiome`                                                                                                                                                      |
| `types`     | non    | liste de types du dictionnaire                | deviné             | Enregistre le biome sous ces types, comme `FOREST`, `COLD`, `WET` ou `NETHER`, pour que d'autres mods le trouvent. S'ils sont omis, Forge les devine au mieux d'après le nombre d'arbres, l'altitude, la température, les précipitations et le bloc du sol du biome |
| `baseBiome` | non    | nom de biome                                  | aucun              | Un biome existant dont on copie les réglages                                                                                                                                                                                                                        |
| `requires`  | non    | liste d'ids de mods ou de namespaces de packs | aucun              | Le fichier est ignoré à moins que tous soient présents                                                                                                                                                                                                              |

### Climat

*biomes*

| Clé           | Requis | Valeur          | Défaut  | Rôle                                                                                          |
| ------------- | ------ | --------------- | ------- | --------------------------------------------------------------------------------------------- |
| `temperature` | non    | flottant        | `0.5`   | En dessous de 0.15, il neige ; au-dessus de 1.0, la chaleur est celle du désert               |
| `rainfall`    | non    | flottant, 0 à 1 | `0.5`   | Son humidité                                                                                  |
| `rain`        | non    | booléen         | `true`  | Si la météo se produit tout court. `true` : elle se produit. `false` : elle ne se produit pas |
| `snow`        | non    | booléen         | `false` | `true` : la pluie tombe sous forme de neige. `false` : elle ne le fait pas                    |

### Sol et couleurs

*biomes*

| Clé               | Requis | Valeur               | Défaut                | Rôle                                                                                             |
| ----------------- | ------ | -------------------- | --------------------- | ------------------------------------------------------------------------------------------------ |
| `baseHeight`      | non    | flottant             | `0.1`                 | Altitude du terrain. Le niveau de la mer est 0, les plaines 0.125                                |
| `heightVariation` | non    | flottant             | `0.2`                 | Son degré de relief                                                                              |
| `topBlock`        | non    | nom de bloc          | herbe                 | Le bloc de surface                                                                               |
| `fillerBlock`     | non    | nom de bloc          | terre                 | Juste sous la surface                                                                            |
| `stoneBlock`      | non    | nom de bloc          | pierre                | L'essentiel du sol                                                                               |
| `waterColor`      | non    | couleur hexadécimale | `FFFFFF`              | Teinte de l'eau                                                                                  |
| `grassColor`      | non    | couleur hexadécimale | selon le climat       | Teinte de l'herbe, à la place de la couleur que donneraient la température et les précipitations |
| `foliageColor`    | non    | couleur hexadécimale | selon le climat       | Teinte des feuilles, de la même façon                                                            |
| `snowColor`       | non    | couleur hexadécimale | celle de la dimension | Teinte de la neige au sol, prioritaire sur le `snowColor` de la dimension                        |

### Décoration et apparitions

*biomes*

| Clé                 | Requis | Valeur                                                                                             | Défaut            | Rôle                                                                                                                                                                                                                                                                                                                                                                                                   |
| ------------------- | ------ | -------------------------------------------------------------------------------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `decoration`        | non    | objet                                                                                              | quantités vanilla | Quantités par chunk. Les noms lus sont `trees`, `flowers`, `grass`, `deadbush`, `mushrooms`, `bigmushrooms`, `reeds`, `cacti`, `sand`, `gravel`, `clay` et `waterlily`, plus `falls`, où une valeur supérieure à zéro signifie que des lacs et des sources se génèrent, et `extratreechance`, un pourcentage de chance d'avoir un arbre de plus. Tout autre nom est consigné dans le journal et ignoré |
| `spawns`            | non    | liste d'objets                                                                                     | liste vanilla     | Voir ci-dessous                                                                                                                                                                                                                                                                                                                                                                                        |
| `keepDefaultSpawns` | non    | booléen                                                                                            | `false`           | `true` : conserve la liste de vanilla en plus de la vôtre. `false` : seule la vôtre est utilisée                                                                                                                                                                                                                                                                                                       |
| `spawnChance`       | non    | flottant, inférieur à 1                                                                            | `0.1`             | La probabilité qu'un autre troupeau soit placé lors de la première création du terrain. Le jeu continue de lancer les dés tant que cela réussit, donc 1 ne s'arrête jamais et remplit le monde jusqu'à manquer de place. Toute valeur supérieure ou égale à 0.99 est refusée et 0.99 est utilisé                                                                                                       |
| `spawnRates`        | non    | objet de `surfaceDay`, `surfaceNight`, `undergroundDay`, `undergroundNight` vers un multiplicateur | aucun             | Fréquence d'apparition des mobs hostiles ici, à la place des réglages globaux. Voir ci-dessous                                                                                                                                                                                                                                                                                                         |

Une entrée d'apparition accepte `entity` (requis), `type` (`creature`, l'un des [types de créatures](11-reference.md#listes-de-valeurs)), `weight` (`10`), `min` (`1`) et `max` (`min`).

`spawnRates` ne concerne que les mobs hostiles, et rien d'autre. Il accepte quatre clés et aucune autre : `surfaceDay` et `surfaceNight` pour les endroits d'où l'on voit le ciel, `undergroundDay` et `undergroundNight` pour ceux d'où on ne le voit pas. Chacune est un multiplicateur de la fréquence à laquelle un mob hostile peut apparaître : `1` est le taux ordinaire, `0` les arrête complètement, une valeur inférieure à 1 refuse une part des tentatives, et une valeur supérieure à 1 laisse passer des tentatives que le jeu aurait autrement refusées, donc `2` en donne deux fois plus. Une clé omise signifie que le biome ne décide pas, et c'est le réglage global pour ce moment et ce lieu qui s'applique. Tout autre élément écrit ici n'est pas une clé et est ignoré, de sorte qu'un taux nommé d'après un type de créature ne fait absolument rien.

### Modifier un biome existant

*biomes*

Un fichier de biome nommé pour un biome déjà enregistré, comme `minecraft/biomes/plains.json` pour `minecraft:plains`, ne définit pas un nouveau biome. Il modifie celui qui existe. N'importe quel biome enregistré peut être modifié, y compris celui d'un autre mod. Un fichier nommé pour un biome non enregistré de `minecraft` ou d'un mod chargé est signalé dans le journal et ignoré.

```json
{
  "spawns": [
    { "entity": "minecraft:ghast", "type": "monster", "weight": 5, "min": 1, "max": 2 }
  ],
  "decoration": { "trees": 0 }
}
```

| Clé          | Requis | Valeur         | Défaut   | Rôle                                                                                                                                                                                                                                                                      |
| ------------ | ------ | -------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawns`     | non    | liste d'objets | aucun    | Entrées ajoutées aux listes d'apparition du biome. Ce que le biome fait déjà apparaître reste, et `keepDefaultSpawns` n'a aucun effet ici                                                                                                                                 |
| `decoration` | non    | objet          | tel quel | Fixe les nombres par chunk qu'il nomme, avec les mêmes noms que pour un nouveau biome. Un nombre qu'il ne nomme pas garde sa valeur. `pumpkins`, `desertwells`, `ice`, `fossils` et `rocks` sont pour un nouveau biome : ils sont signalés dans le journal et ignorés ici |

Toute autre clé est destinée à un nouveau biome, elle est signalée dans le journal et ignorée ici.

### Où il se génère

*biomes*

| Clé           | Requis | Valeur                                   | Défaut | Rôle                                                                                            |
| ------------- | ------ | ---------------------------------------- | ------ | ----------------------------------------------------------------------------------------------- |
| `placement`   | non    | objet                                    | aucun  | Où il se génère. Voir ci-dessous                                                                |
| `villageType` | non    | `oak`, `sandstone`, `acacia` ou `spruce` | aucun  | Avec quoi est construit un village situé ici. Vide, il se construit en chêne, comme sans la clé |

`placement` :

| Clé            | Requis | Valeur  | Défaut  | Rôle                                                                                     |
| -------------- | ------ | ------- | ------- | ---------------------------------------------------------------------------------------- |
| `climate`      | non    | texte   | aucun   | Le groupe climatique vanilla qu'il rejoint                                               |
| `weight`       | non    | entier  | `10`    | Sa fréquence de choix face à ses voisins                                                 |
| `villages`     | non    | booléen | `false` | `true` : des villages peuvent s'y générer. `false` : il n'y en a pas                     |
| `villageSpawn` | non    | booléen | `true`  | `true` : des villageois peuvent y apparaître. `false` : ils n'y apparaissent pas         |
| `strongholds`  | non    | booléen | `false` | `true` : des forteresses peuvent s'y générer. `false` : elles ne le peuvent pas          |
| `playerSpawn`  | non    | booléen | `false` | `true` : le point d'apparition du monde peut être placé ici. `false` : il ne le peut pas |

### Bandes d'altitude et îles flottantes

*biomes*

| Clé            | Requis | Valeur                  | Défaut              | Rôle                                                                                                                                                                                                                                                                                                                                                                              |
| -------------- | ------ | ----------------------- | ------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight`    | non    | entier                  | aucun               | Le y le plus bas où ce biome prend le relais en tant que biome 3D. Définir l'une ou l'autre altitude transforme le biome en bande : la colonne garde son propre biome en dehors, et à l'intérieur chaque cellule de 4 sur 4 sur 4 du monde indique celui-ci. Mondes rubic uniquement, et appliqué à mesure que le terrain est créé, donc le terrain existant garde ce qu'il avait |
| `maxHeight`    | non    | entier                  | aucun               | Le y le plus haut de cette bande                                                                                                                                                                                                                                                                                                                                                  |
| `replaces`     | non    | liste de noms de biomes | tous les biomes     | Restreint la bande aux colonnes dont le biome propre est nommé ici, de sorte qu'une bande alpine puisse recouvrir les montagnes et rien d'autre                                                                                                                                                                                                                                   |
| `skyStone`     | non    | nom de bloc             | le réglage du monde | Le bloc dont sont faites les îles flottantes sous leur surface là où ce biome s'applique. Sur une bande, `topBlock` et `fillerBlock` peignent la surface de l'île avec lui : une bande est donc le moyen de donner à une portion de ciel ses propres îles                                                                                                                         |
| `skyIslands`   | non    | flottant, `-1` à `1`    | le réglage du monde | Le seuil des îles là où ce biome s'applique. Plus il est bas, plus il rassemble de terre                                                                                                                                                                                                                                                                                          |
| `skyThickness` | non    | flottant, `0` à `8`     | le réglage du monde | La solidité des îles là où ce biome s'applique                                                                                                                                                                                                                                                                                                                                    |

### Cratères

*biomes*

```json
{
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 }
}
```

Un objet `craters` creuse des cuvettes rondes dans le sol partout où ce biome se trouve, comme la Lune est criblée de cratères. Sans lui, le biome n'en a aucun. Les cratères font partie du terrain tel qu'il est généré la première fois, placés à partir de la seed du monde, et le terrain qui existe déjà garde ce qu'il avait. Un cratère est entier ou absent, jamais coupé à la limite d'un chunk : la formation d'un cratère près d'un village se décide la première fois que l'un de ses chunks est généré et reste enregistrée dans la sauvegarde, si bien que tous les chunks suivants s'y conforment, y compris après un redémarrage. Ils fonctionnent dans toutes les dimensions où le biome apparaît, une dimension de type surface, le Nether, l'End ou un monde plat, aussi bien les dimensions propres à un pack que celles de vanilla, et n'ont besoin d'aucun autre mod.

Le biome au centre d'un cratère décide s'il se forme et de quelle taille il est, donc un cratère près du bord du biome empiète un peu sur le biome voisin. La cuvette est creusée depuis la surface du sol vers le bas, plus profonde au centre et remontant en pente raide jusqu'au bord, puis la passe de surface du terrain repasse sur le fond. Là où cette passe pose du sol de biome, comme dans une dimension de type surface, le `topBlock` et le `fillerBlock` du biome le recouvrent ; le Nether, l'End et une dimension plate n'en posent pas, donc le fond y est la pierre ou la couche en dessous. Sous l'eau ou la lave, la cuvette se remplit de ce liquide. Un cratère ne creuse jamais à travers le dernier bloc solide d'une colonne.

Un cratère ne se forme jamais à moins de 12 blocs d'un village, de ses routes, des rues de la ville et des liaisons ferroviaires, y compris celles qu'il lui reste à poser, ni d'une [carte de structures](07-generating-the-world.md#cartes-de-structures), afin qu'ils se dressent sur le terrain pour lequel ils ont été prévus. Cela vaut pour les villages des générateurs de vanilla, de Biomes O' Plenty et de Realistic Terrain Generation.

| Clé         | Requis | Valeur              | Défaut | Rôle                                                                                                             |
| ----------- | ------ | ------------------- | ------ | ---------------------------------------------------------------------------------------------------------------- |
| `chance`    | non    | flottant, `0` à `1` | `0.1`  | La probabilité que chaque chunk contienne le centre d'un cratère. `0` désactive les cratères                     |
| `minRadius` | non    | entier, `2` à `64`  | `8`    | Le plus petit rayon de cratère, en blocs                                                                         |
| `maxRadius` | non    | entier, `2` à `64`  | `16`   | Le plus grand, jamais inférieur à `minRadius`. Chaque cratère choisit son rayon de façon uniforme entre les deux |
| `depth`     | non    | entier, `1` à `32`  | `6`    | De combien de blocs de profondeur est le centre de la cuvette. Vers le bord, elle devient moins profonde         |

### Température selon l'altitude

*biomes*

**Température selon l'altitude.** Un biome se refroidit en montant, ce qui met de la neige au sommet des montagnes et arrête la pluie au-dessus d'une certaine ligne. Trois clés `terrain` déplacent cette courbe, ce qui compte dans un monde rubic où le sol peut se trouver bien au-dessus ou au-dessous de l'altitude que le jeu suppose. Les valeurs par défaut sont ce que fait le jeu, donc un pack qui n'y touche pas ne change rien.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "biomeTemperatureCenterY": 64,
    "biomeTemperatureHeightFactor": -0.001667,
    "biomeTemperatureScaleMaxY": 256
  }
}
```

| Clé                            | Valeur   | Défaut      | Rôle                                                                                                                                                                                   |
| ------------------------------ | -------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `biomeTemperatureCenterY`      | entier   | `64`        | L'altitude à partir de laquelle la courbe est mesurée. À cette altitude ou en dessous, un biome indique sa propre `temperature` sans modification                                      |
| `biomeTemperatureHeightFactor` | flottant | `-0.001667` | De combien la température évolue par bloc au-dessus de cette altitude, soit les 0.05 du jeu sur 30 blocs. Une valeur négative refroidit avec l'altitude, une valeur positive réchauffe |
| `biomeTemperatureScaleMaxY`    | entier   | `256`       | L'altitude où la courbe s'arrête, pour qu'un monde plus haut que celui du jeu ne continue pas de se refroidir jusqu'à son plafond                                                      |

## Dimensions

*le monde*

`<namespace>/dimensions/*.json`

Le chemin du fichier nomme la dimension pour `suffix`, dont la valeur par défaut est `DIM_<name>`. La dimension elle-même est retrouvée par son `id`, c'est donc ce nombre auquel tout le reste se réfère.

Toutes les clés, montrées d'un coup. Un vrai fichier n'écrit que celles dont il a besoin.

```json
{
  "id": 12,
  "suffix": "DIM_ruby",
  "keepLoaded": false,
  "requires": ["mypack"],
  "terrain": {
    "type": "overworld",
    "generatorOptions": "",
    "structures": false
  },
  "biomes": {
    "source": "single",
    "biome": "mypack:ruby_forest",
    "biomeList": ["minecraft:plains", "minecraft:forest", "mypack:ruby_forest"]
  },
  "sky": {
    "hasSkyLight": true,
    "surfaceWorld": true,
    "respawn": true,
    "respawnDimension": 0,
    "spawning": true,
    "nether": false,
    "beds": true,
    "waterVaporizes": false,
    "cloudHeight": 160,
    "cloudColor": "5B3E6A",
    "groundLevel": 63,
    "movementFactor": 4.0,
    "fogColor": "20102A",
    "showFog": false,
    "skyColor": "3B1E4A",
    "fixedTime": 18000,
    "sunriseColors": true,
    "ambientLight": 0.1,
    "starBrightness": 0.8,
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "texture": "mypack:textures/environment/red_sun.png", "size": 18 },
    "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png", "size": 20 },
    "bodies": [
      { "texture": "mypack:textures/environment/twin_moon.png", "size": 12, "angle": 150, "tilt": 20, "body": "ash" },
      { "texture": "mypack:textures/environment/home.png", "size": 6, "angle": 20, "tilt": 40, "followsTime": false }
    ],
    "stars": { "count": 6000, "size": 0.12 },
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 }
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
    "rain": { "particle": "droplet", "sound": "minecraft:weather.rain", "volume": 0.2, "interval": 3, "color": "#88AAFF", "colorMode": "solid", "snowColor": "#FFFFFF", "angle": 30, "heading": 90, "splashUpward": false },
    "wind": { "gust": 15, "every": [200, 600], "swing": 30 }
  },
  "ambience": { "music": "mypack:music.ruby", "musicDelay": [1200, 3600], "loopSound": "mypack:ambient.ruby_wind", "ambientSound": "minecraft:ambient.cave", "soundChance": 0.0111, "particle": "reddust", "particleChance": 0.00625, "particleColor": "#FF4060" },
  "gameRules": { "doMobSpawning": "false" }
}
```

### Niveau supérieur

*dimensions*

| Clé          | Requis | Valeur                                        | Défaut       | Rôle                                                                                              |
| ------------ | ------ | --------------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------- |
| `id`         | oui    | entier                                        |              | L'identifiant de la dimension. Il ne doit pas entrer en conflit avec celui d'un autre mod         |
| `suffix`     | non    | texte                                         | `DIM_<name>` | Le dossier de sauvegarde                                                                          |
| `inherits`   | non    | nom de fichier (`ns:chemin` ou `chemin`)      | aucun        | Part d'un autre fichier de dimension, puis remplace ce qui diffère                                |
| `keepLoaded` | non    | booléen                                       | `false`      | `true` : elle reste chargée quand personne n'y est. `false` : elle n'est pas gardée chargée       |
| `gameRules`  | non    | objet                                         | aucun        | Des règles qui ne s'appliquent qu'ici                                                             |
| `darkDamage` | non    | objet                                         | aucun        | Blesse les joueurs qui se tiennent dans le noir. Voir [Dégâts dans le noir](#dégâts-dans-le-noir) |
| `skyEvents`  | non    | liste d'objets                                | aucun        | Étoiles filantes et météorites. Voir [Événements du ciel](#événements-du-ciel)                    |
| `requires`   | non    | liste d'ids de mods ou de namespaces de packs | aucun        | Le fichier est ignoré à moins que tous soient présents                                            |

### Dimensions existantes

*dimensions*

```json
{
  "id": 0,
  "sky": { "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png" } },
  "weather": { "alwaysRain": true }
}
```

Un fichier dont l'`id` est une dimension qui existe déjà, comme `0` pour l'Overworld, `-1` pour le Nether, `1` pour l'End ou une dimension qu'un autre mod enregistre, modifie cette dimension au lieu d'en ajouter une. Chaque clé que le fichier écrit s'y applique, et chaque clé qu'il omet garde le comportement propre de la dimension : ses données de niveau et ses chunks restent tels quels, et une sauvegarde existante continue de se charger.

Avec Galacticraft chargé, les planètes et lunes que Galacticraft et ses extensions ajoutent à la carte comptent aussi comme existantes, bien que Galacticraft ne les enregistre qu'au démarrage du monde, donc `-28` modifie la Lune. Le type de dimension d'une station spatiale modifie chaque station de ce type et aucune autre : `-27` couvre les stations de l'Overworld, et les stations gardées chargées correspondent à `-26`, qui demande un fichier à part. L'id d'une station donnée est attribué par monde, donc on ne peut pas le nommer, et `keepLoaded` dans un fichier de type de station n'a aucun effet.

`terrain.type` remplace le générateur : les chunks générés à partir de là en sortent, et `generatorOptions` et `structures` s'appliquent avec lui (avec `overworld`, `generatorOptions` est l'objet JSON des [clés de generatorOptions](09-control-2.md#les-clés-de-generatoroptions) ; un préréglage de monde superplat garde son propre format) ; sans `terrain.type`, ces deux clés sont ignorées et le journal le signale. Un bloc `biomes` change les biomes des chunks générés à partir de là. `suffix` est ignoré, car le dossier de sauvegarde reste celui de la dimension. La ligne `dimensions.existing` du résumé liste chaque fichier appliqué de cette façon.

Un `sun` ou un `moon` qui ne définit que `texture` remplace l'image dans le ciel propre de la dimension, et la lune garde ses phases. Régler `bodies`, `stars`, `sun.size`, `moon.size` ou `moon.phases` sur `false` remplace tout le ciel par [celui de RDPL](#le-moteur-de-rendu-du-ciel).

### Le bloc `terrain`

*dimensions*

```json
{
  "id": 14,
  "terrain": {
    "type": "cave",
    "fillBlock": "minecraft:stone",
    "seaLevel": 32,
    "seaFluid": "minecraft:water",
    "waterLakeChance": 10,
    "lavaLakeChance": 10,
    "dungeonAttempts": 8,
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

| Clé                | Requis | Valeur                                               | Défaut            | Rôle                                                                                                                                                                |
| ------------------ | ------ | ---------------------------------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`             | non    | `overworld`, `flat`, `void`, `nether`, `end`, `cave` | `overworld`       | Le générateur qui la construit                                                                                                                                      |
| `generatorOptions` | non    | texte                                                | aucun             | La chaîne du générateur : avec `overworld`, le JSON de [ces clés](09-control-2.md#les-clés-de-generatoroptions) ; avec `flat`, un préréglage de monde superplat     |
| `structures`       | non    | booléen                                              | `true`            | Si les structures vanilla se génèrent. `true` : elles se génèrent. `false` : elles ne se génèrent pas                                                               |
| `fillBlock`        | non    | identifiant de bloc                                  | `minecraft:stone` | Pour `cave`, la roche dont le monde est fait. Les minerais vanilla ne remplacent que la pierre, donc un autre bloc n'en reçoit aucun                                |
| `seaLevel`         | non    | entier, 0 à 255                                      | `32`              | Pour `cave`, chaque espace ouvert sous ce niveau est de la mer. `0` ne laisse aucune mer                                                                            |
| `seaFluid`         | non    | identifiant de fluide                                | `minecraft:water` | Pour `cave`, le fluide dont la mer est faite                                                                                                                        |
| `waterLakeChance`  | non    | entier, 0 ou plus                                    | `0`               | Pour `cave`, les chances d'un lac d'eau dans chaque chunk : `10` vaut 1 sur 10, `1` vaut un sur chaque chunk. `0` n'en fait aucun                                   |
| `lavaLakeChance`   | non    | entier, 0 ou plus                                    | `0`               | Pour `cave`, la même chose pour un lac de lave. Un simple 1 sur N, contrairement au `lavaLakeChance` de `generatorOptions`                                          |
| `dungeonAttempts`  | non    | entier, 0 ou plus                                    | `0`               | Pour `cave`, combien de fois par chunk un donjon vanilla est tenté. La plupart des tentatives ne trouvent pas de place et ne posent rien ; l'Overworld en tente `8` |

`cave` construit un monde fermé, haut de 256 blocs : de la bedrock scelle le sol et le plafond, chacun épais de un à cinq blocs au hasard, et tout ce qui est entre eux est `fillBlock`, percé par les propres cavernes et tunnels de RDPL. `generatorOptions` ne fait rien pour lui. Avec `structures` à `true`, des mines traversent la roche.

Les lacs et les donjons sont placés avant la décoration propre au biome, et les [paramètres de structure](#modèles-de-monde) `waterlakes`, `lavalakes` et `dungeons` d'un modèle de monde les désactivent toujours. Les stalactites et stalagmites n'ont besoin d'aucune clé de terrain : deux [entrées de worldgen](07-generating-the-world.md#entrées-de-worldgen) `spire` dont `dimensions` désigne la grotte, l'une avec `"snap": "ceiling"` et `"hanging": true`, l'autre avec `"snap": "floor"`, toutes deux avec `"replace": ["minecraft:air"]` et `attempts` comme nombre par chunk, comme dans [l'exemple des stalactites](06-the-world-2.md#régions-de-grottes).

### Le bloc `biomes`

*dimensions*

| Clé         | Requis      | Valeur                      | Défaut             | Rôle                                                                                                                                                                                         |
| ----------- | ----------- | --------------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `source`    | non         | `inherit`, `single`, `list` | `inherit`          | `inherit` utilise la carte des biomes normale, `single` utilise un seul biome partout, `list` répartit les biomes de `biomeList` dans la dimension comme le fait la carte des biomes normale |
| `biome`     | si `single` | nom de biome                | `minecraft:plains` | Quel est ce biome                                                                                                                                                                            |
| `biomeList` | si `list`   | liste de noms de biome      | aucun              | Les seuls biomes que `list` utilise, en régions de taille et de variété comparables à celles de la carte normale                                                                             |

### Le bloc `sky`

*dimensions*

| Clé                | Requis | Valeur                           | Défaut  | Rôle                                                                                                                                                                                                                                                                                              |
| ------------------ | ------ | -------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hasSkyLight`      | non    | booléen                          | `true`  | `true` : la lumière du jour l'atteint. `false` : elle ne l'atteint pas                                                                                                                                                                                                                            |
| `surfaceWorld`     | non    | booléen                          | `true`  | `true` : les cartes et les boussoles se comportent comme dans l'Overworld. `false` : elles ne s'y comportent pas                                                                                                                                                                                  |
| `respawn`          | non    | booléen                          | `true`  | `true` : les joueurs réapparaissent ici. `false` : ils ne réapparaissent pas ici                                                                                                                                                                                                                  |
| `respawnDimension` | non    | entier                           | aucun   | Où ils réapparaissent à la place                                                                                                                                                                                                                                                                  |
| `spawning`         | non    | booléen                          | `true`  | `true` : les mobs y apparaissent. `false` : ils n'y apparaissent pas                                                                                                                                                                                                                              |
| `nether`           | non    | booléen                          | `false` | `true` : traitée comme le Nether pour les portails et les plafonds. `false` : elle ne l'est pas                                                                                                                                                                                                   |
| `beds`             | non    | booléen                          | `true`  | `true` : les lits fonctionnent normalement. `false` : les lits explosent                                                                                                                                                                                                                          |
| `waterVaporizes`   | non    | booléen                          | `false` | `true` : l'eau placée s'évapore : les seaux et les distributeurs produisent de la vapeur au lieu d'eau, la glace cassée ou fondue ne laisse rien, et la lave coule comme dans le Nether. L'eau déjà présente dans le monde ou générée par le terrain reste. `false` : l'eau placée reste de l'eau |
| `cloudHeight`      | non    | entier                           | `128`   | Où se situent les nuages                                                                                                                                                                                                                                                                          |
| `cloudColor`       | non    | couleur hexadécimale             | aucun   | Teinte des nuages                                                                                                                                                                                                                                                                                 |
| `cloudSpeed`       | non    | flottant                         | `1.0`   | Vitesse de dérive des nuages. `0` les immobilise, une valeur négative les fait aller en sens inverse                                                                                                                                                                                              |
| `cloudLayers`      | non    | liste d'objets                   | aucun   | Plusieurs couches de nuages. Voir [Brouillard, lumière, nuages et chaleur](#brouillard-lumière-nuages-et-chaleur)                                                                                                                                                                                 |
| `groundLevel`      | non    | entier                           | `63`    | Niveau de la mer, utilisé pour l'horizon et les recherches de point d'apparition                                                                                                                                                                                                                  |
| `movementFactor`   | non    | flottant                         | `1.0`   | Rapport de distance avec l'Overworld. Le Nether utilise 8                                                                                                                                                                                                                                         |
| `fogColor`         | non    | couleur hexadécimale ou `sample` | aucun   | Teinte du brouillard à midi. Il s'assombrit la nuit comme le brouillard vanilla. `sample` mélange le ciel avec le sol autour du joueur                                                                                                                                                            |
| `showFog`          | non    | booléen                          | `false` | `true` : brouillard épais, comme dans le Nether. `false` : pas de brouillard épais                                                                                                                                                                                                                |
| `fogDensity`       | non    | flottant, 0 à 1                  | `0.0`   | Épaisseur du brouillard. `0` conserve la distance vanilla, `1` la referme à 8 blocs                                                                                                                                                                                                               |
| `fogGroundWeight`  | non    | flottant, 0 à 1                  | `0.5`   | Avec `fogColor: sample`, le poids du sol par rapport au ciel                                                                                                                                                                                                                                      |
| `skyColor`         | non    | couleur hexadécimale             | aucun   | Teinte du ciel à midi. Il s'assombrit la nuit et grisonne sous la pluie et l'orage comme le ciel vanilla                                                                                                                                                                                          |
| `fixedTime`        | non    | entier, ticks                    | aucun   | Verrouille l'heure de la journée                                                                                                                                                                                                                                                                  |
| `sunriseColors`    | non    | booléen                          | `true`  | `true` : le lever et le coucher du soleil sont teintés. `false` : ils ne le sont pas                                                                                                                                                                                                              |
| `ambientLight`     | non    | flottant, 0 à 1                  | `0.0`   | Lumière minimale partout                                                                                                                                                                                                                                                                          |
| `darkness`         | non    | objet                            | aucun   | Retire le minimum de lumière pour que les lieux non éclairés deviennent noirs. Voir [Obscurité totale](#obscurité-totale)                                                                                                                                                                         |
| `nightVisionColor` | non    | couleur hexadécimale             | aucun   | Tant que le joueur a la Vision nocturne, le ciel et le brouillard prennent cette couleur, qui s'estompe à mesure que l'effet se termine. Dessiné côté client uniquement                                                                                                                           |
| `nightVisionFog`   | non    | booléen                          | `true`  | `true` : `nightVisionColor` colore le brouillard comme le ciel. `false` : seul le ciel la prend, et le brouillard s'éclaircit sous Vision nocturne comme dans vanilla. Dessiné côté client uniquement                                                                                             |
| `lightSkyColor`    | non    | couleur hexadécimale             | aucun   | Teinte de la lumière du jour sur les blocs et les mobs                                                                                                                                                                                                                                            |
| `lightBlockColor`  | non    | couleur hexadécimale             | aucun   | Teinte de la lumière des torches et des autres sources de lumière de bloc                                                                                                                                                                                                                         |
| `skyFactor`        | non    | flottant, 0 à 1                  | `1.0`   | Luminosité apparente de la lumière du jour. Dessinée uniquement côté client, donc l'apparition des mobs ne change pas                                                                                                                                                                             |
| `starBrightness`   | non    | flottant, 0 à 1                  | aucun   | Luminosité des étoiles                                                                                                                                                                                                                                                                            |
| `sunBrightness`    | non    | flottant, 0 à 1                  | `1.0`   | Luminosité avec laquelle le soleil est dessiné                                                                                                                                                                                                                                                    |
| `moonBrightness`   | non    | flottant, 0 à 1                  | `1.0`   | Luminosité avec laquelle la lune est dessinée, et avec `bodies` tous les corps qui ne définissent pas leur propre `brightness`                                                                                                                                                                    |
| `heat`             | non    | objet                            | aucun   | Un mirage de chaleur sur la vue. Voir [Brouillard, lumière, nuages et chaleur](#brouillard-lumière-nuages-et-chaleur)                                                                                                                                                                             |
| `renderSky`        | non    | booléen                          | `true`  | `true` : le ciel, le soleil, la lune et les étoiles sont dessinés. `false` : rien ne dessine le ciel, le soleil, la lune ni les étoiles, ce qui ne laisse que la couleur du brouillard                                                                                                            |
| `renderClouds`     | non    | booléen                          | `true`  | `true` : les nuages sont dessinés. `false` : aucun nuage n'est dessiné                                                                                                                                                                                                                            |
| `renderWeather`    | non    | booléen                          | `true`  | `true` : la pluie et la neige sont dessinées. `false` : ni pluie ni neige ne sont dessinées                                                                                                                                                                                                       |
| `sun`              | non    | objet                            | aucun   | Votre propre soleil. Voir [Le moteur de rendu du ciel](#le-moteur-de-rendu-du-ciel)                                                                                                                                                                                                               |
| `bodies`           | non    | liste d'objets                   | aucun   | Planètes et lunes suspendues dans le ciel. Voir [Le moteur de rendu du ciel](#le-moteur-de-rendu-du-ciel)                                                                                                                                                                                         |
| `stars`            | non    | objet                            | aucun   | Votre propre champ d'étoiles. Voir [Le moteur de rendu du ciel](#le-moteur-de-rendu-du-ciel)                                                                                                                                                                                                      |

### Le moteur de rendu du ciel

*dimensions*

Définir l'un des éléments `sun`, `moon`, `bodies` ou `stars` remplace le ciel vanilla par celui de RDPL, qui dessine la même voûte, la même lueur de l'aube et le même vide que le ciel vanilla, mais prend le soleil, les autres corps et les étoiles dans le pack. Il est dessiné uniquement côté client, et un serveur dédié ne le charge jamais. `renderSky: false` l'emporte toujours et ne dessine rien, et `renderClouds: false` est le moyen d'obtenir un ciel sans nuages.

Sans `bodies`, la lune vanilla et ses phases restent. Avec `bodies`, la liste contient tout ce qui n'est pas le soleil : une liste vide donne donc un ciel sans lune.

Un corps peut attendre la recherche. Donnez-lui `gate`, le nom d'un [passage](06-the-world-2.md#passages), et il reste hors du ciel du joueur tant que ce passage ne lui est pas ouvert. Le passage n'a pas besoin de `dimension`. Une liste donnée par un environnement remplace celle de la dimension, passages compris.

```json
{
  "sky": {
    "sun": { "color": "#FFB070", "auraColor": "#FF7A30", "tilt": 10, "roll": 20, "spin": 6, "flip": "horizontal" },
    "bodies": [
      { "texture": "mypack:textures/environment/mars.png", "gate": "research_mars" }
    ]
  }
}
```

`roll` fait tourner le soleil, la lune ou un corps autour du centre de sa propre image, dans le sens des aiguilles d'une montre tel qu'on le regarde, et `spin` continue de la faire tourner de ce nombre de degrés par seconde de temps de jeu, ajoutés à `roll`. L'image garde son angle par rapport à la trajectoire qu'elle suit. `tilt` écarte le soleil ou la lune vanilla de la trajectoire du soleil, vers le nord pour une valeur positive, comme `bodies[].tilt` le fait pour un corps. L'anneau d'un corps ne tourne pas avec son image, et le soleil du ciel propre à AsmodeusCore n'est pas tourné. Les clés `moon` sont ignorées quand `bodies` est donné.

`sun.color` teinte le soleil et `sun.auraColor` dépose autour de lui une lueur douce, une brume solaire. Toutes deux s'estompent avec la pluie et `sunBrightness`, comme le soleil. Elles fonctionnent dans le ciel vanilla d'une [dimension existante](#dimensions-existantes), dans le ciel de l'Overworld d'AsmodeusCore et sur un [corps céleste de Galacticraft](#corps-célestes-de-galacticraft) comme dans le ciel propre à RDPL, et une [plage horaire](#le-bloc-time) peut les modifier pendant une partie de la journée. Un corps destiné à faire office d'étoile reçoit la même lueur et les mêmes lignes que le soleil.

| Clé                    | Requis | Valeur                             | Défaut            | Rôle                                                                                                                                                                                                                                                                                                                                         |
| ---------------------- | ------ | ---------------------------------- | ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `sun.texture`          | non    | chemin de texture                  | le soleil vanilla | L'image du soleil                                                                                                                                                                                                                                                                                                                            |
| `sun.size`             | non    | flottant                           | `30`              | La moitié de la largeur du soleil à une distance de 100. `0` le masque                                                                                                                                                                                                                                                                       |
| `sun.color`            | non    | couleur hexadécimale               | blanc             | Teinte du soleil                                                                                                                                                                                                                                                                                                                             |
| `sun.gate`             | non    | nom de passage                     | aucun             | Cache le soleil à chaque joueur tant que ce passage ne lui est pas ouvert. Un nom qu'aucun passage ne porte affiche le soleil et consigne une erreur                                                                                                                                                                                         |
| `sun.auraColor`        | non    | couleur hexadécimale               | aucun             | Couleur de la lueur autour du soleil. Sans elle, il n'y a pas de lueur                                                                                                                                                                                                                                                                       |
| `sun.auraSize`         | non    | flottant                           | `1.5`             | Rayon de la lueur en multiple de `sun.size`. `0` la masque. Sans effet sans `sun.auraColor`                                                                                                                                                                                                                                                  |
| `sun.auraHorizon`      | non    | flottant, degrés                   | `0`               | Si défini, la lueur s'estompe avec la hauteur du soleil : pleine à l'horizon, disparue à ce nombre de degrés au-dessus. `0` garde la lueur constante                                                                                                                                                                                         |
| `sun.lineCount`        | non    | entier, 0 à 64                     | `0`               | Nombre de fines lignes qui rayonnent depuis le soleil, réparties régulièrement à partir du milieu de ses bords. `8` donne une ligne par coin et par milieu de bord. `0` n'en trace aucune                                                                                                                                                    |
| `sun.lineStart`        | non    | flottant, 0 à 1000                 | `0.25`            | Point de départ des lignes, en multiple de `sun.size`, mesuré jusqu'au bord du carré. `0.25` correspond au bord visible de la texture du soleil vanilla, `1` au bord complet du quad de la texture                                                                                                                                           |
| `sun.lineLength`       | non    | flottant, 0 à 1000                 | `3`               | Longueur de chaque ligne au-delà de son départ, en multiple de `sun.size`. La ligne s'estompe jusqu'à disparaître à son extrémité. Les lignes suivent l'inclinaison et la rotation du soleil et s'estompent avec la pluie, mais pas à l'horizon : de longues lignes peuvent donc dépasser l'horizon alors que le soleil est juste en dessous |
| `sun.lineWidth`        | non    | flottant, 0 à 10                   | `0.02`            | Largeur totale de la ligne, en fraction de `sun.size`                                                                                                                                                                                                                                                                                        |
| `sun.lineColor`        | non    | couleur hexadécimale               | `#40C0C0C0`       | Couleur des lignes. 8 chiffres donnent de l'ARGB, 6 chiffres une couleur entièrement opaque. L'alpha fixe l'intensité au départ de la ligne                                                                                                                                                                                                  |
| `moon.texture`         | non    | chemin de texture                  | la lune vanilla   | L'image de la lune : une planche de ses huit phases, quatre en largeur et deux en hauteur, comme `moon_phases.png` en vanilla, sauf si `moon.phases` vaut `false`                                                                                                                                                                            |
| `moon.phases`          | non    | booléen                            | `true`            | `true` lit l'image de la lune comme une planche de huit phases, quatre en largeur et deux en hauteur. `false` dessine toute l'image comme une seule lune chaque nuit, et fait passer la dimension au ciel propre à RDPL                                                                                                                      |
| `moon.size`            | non    | flottant                           | `20`              | La moitié de la largeur de la lune à une distance de 100. `0` la masque. Ignoré avec `bodies`                                                                                                                                                                                                                                                |
| `bodies[].texture`     | oui    | chemin de texture                  |                   | L'image du corps                                                                                                                                                                                                                                                                                                                             |
| `bodies[].size`        | non    | flottant                           | `20`              | La moitié de sa largeur à une distance de 100. La lune vanilla vaut `20`                                                                                                                                                                                                                                                                     |
| `bodies[].angle`       | non    | flottant, degrés                   | `180`             | Sa distance le long de la trajectoire du soleil, derrière celui-ci. `180` est l'endroit où se trouve la lune vanilla. Avec `followsTime` à `false`, elle se mesure depuis le point juste au-dessus de la tête, donc `0` est le zénith et `90` l'horizon                                                                                      |
| `bodies[].tilt`        | non    | flottant, degrés                   | `0`               | De combien il s'écarte de la trajectoire du soleil, vers le nord ou le sud. `angle` suit la trajectoire, `tilt` la traverse                                                                                                                                                                                                                  |
| `bodies[].body`        | non    | nom                                | aucun             | Un corps céleste du pack, par son nom ou le nom de son fichier. S'il définit un `ring`, le même anneau est dessiné autour de ce corps, derrière et devant                                                                                                                                                                                    |
| `sun.tilt`             | non    | flottant, degrés                   | `0`               | De combien le soleil s'écarte de sa trajectoire, vers le nord ou le sud, comme `bodies[].tilt` pour un corps                                                                                                                                                                                                                                 |
| `sun.roll`             | non    | flottant, degrés                   | `0`               | Fait tourner l'image du soleil autour de son propre centre, dans le sens des aiguilles d'une montre                                                                                                                                                                                                                                          |
| `sun.spin`             | non    | flottant, degrés par seconde       | `0`               | Continue de faire tourner l'image, s'ajoute à `roll`. Une valeur négative la fait tourner dans l'autre sens                                                                                                                                                                                                                                  |
| `sun.flip`             | non    | `horizontal`, `vertical` ou `both` | aucun             | Retourne l'image en miroir : `horizontal` de gauche à droite, `vertical` de haut en bas, `both` dans les deux sens. La casse n'a pas d'importance. Toute autre valeur journalise un avertissement et l'image reste sans miroir                                                                                                               |
| `moon.tilt`            | non    | flottant, degrés                   | `0`               | De combien la lune vanilla s'écarte de sa trajectoire, comme `sun.tilt`. Ignoré avec `bodies`                                                                                                                                                                                                                                                |
| `moon.roll`            | non    | flottant, degrés                   | `0`               | Fait tourner l'image de la lune autour de son propre centre, dans le sens des aiguilles d'une montre. Ignoré avec `bodies`                                                                                                                                                                                                                   |
| `moon.spin`            | non    | flottant, degrés par seconde       | `0`               | Continue de faire tourner l'image de la lune, comme `sun.spin`. Ignoré avec `bodies`                                                                                                                                                                                                                                                         |
| `moon.flip`            | non    | `horizontal`, `vertical` ou `both` | aucun             | Retourne l'image de la lune en miroir, comme `sun.flip`. Ignoré avec `bodies`                                                                                                                                                                                                                                                                |
| `bodies[].roll`        | non    | flottant, degrés                   | `0`               | Fait tourner son image autour de son propre centre, dans le sens des aiguilles d'une montre. Un anneau donné par `body` reste tel quel                                                                                                                                                                                                       |
| `bodies[].spin`        | non    | flottant, degrés par seconde       | `0`               | Continue de faire tourner l'image, s'ajoute à `roll`. Une valeur négative la fait tourner dans l'autre sens                                                                                                                                                                                                                                  |
| `bodies[].flip`        | non    | `horizontal`, `vertical` ou `both` | aucun             | Retourne son image en miroir, comme `sun.flip`. Un anneau issu de `body` reste tel quel                                                                                                                                                                                                                                                      |
| `bodies[].followsTime` | non    | booléen                            | `true`            | `true` : il tourne avec le soleil. `false` : il reste immobile dans le ciel au lieu de tourner avec le soleil                                                                                                                                                                                                                                |
| `bodies[].gate`        | non    | nom de passage                     | aucun             | Masque le corps à chaque joueur tant que ce passage ne lui est pas ouvert. Un nom qu'aucun passage ne porte affiche le corps et consigne une erreur                                                                                                                                                                                          |
| `bodies[].brightness`  | non    | flottant, 0 à 1                    | `moonBrightness`  | Luminosité de ce corps à l'affichage, à la place de `moonBrightness` et non multipliée par lui. Si absent, le corps prend `moonBrightness`                                                                                                                                                                                                   |
| `bodies[].auraColor`   | non    | couleur hexadécimale               | aucun             | Couleur d'une lueur autour du corps, comme [`sun.auraColor`](#le-moteur-de-rendu-du-ciel). Sans elle, pas de lueur                                                                                                                                                                                                                           |
| `bodies[].auraSize`    | non    | flottant                           | `1.5`             | Rayon de la lueur en multiple de `bodies[].size`, comme `sun.auraSize`. `0` la masque. Sans effet sans `bodies[].auraColor`                                                                                                                                                                                                                  |
| `bodies[].auraHorizon` | non    | flottant, degrés                   | `0`               | Si défini, la lueur s'estompe avec la hauteur du corps, comme `sun.auraHorizon`. `0` garde la lueur constante                                                                                                                                                                                                                                |
| `bodies[].lineCount`   | non    | entier, 0 à 64                     | `0`               | Nombre de fines lignes qui rayonnent du corps, comme `sun.lineCount`. `0` n'en trace aucune                                                                                                                                                                                                                                                  |
| `bodies[].lineStart`   | non    | flottant, 0 à 1000                 | `0.25`            | Point de départ des lignes, en multiple de `bodies[].size`, comme `sun.lineStart`                                                                                                                                                                                                                                                            |
| `bodies[].lineLength`  | non    | flottant, 0 à 1000                 | `3`               | Longueur de chaque ligne au-delà de son départ, en multiple de `bodies[].size`, comme `sun.lineLength`. La ligne s'estompe jusqu'à disparaître à son extrémité                                                                                                                                                                               |
| `bodies[].lineWidth`   | non    | flottant, 0 à 10                   | `0.02`            | Largeur totale de la ligne, en fraction de `bodies[].size`, comme `sun.lineWidth`                                                                                                                                                                                                                                                            |
| `bodies[].lineColor`   | non    | couleur hexadécimale               | `#40C0C0C0`       | Couleur des lignes, comme `sun.lineColor`. 8 chiffres donnent de l'ARGB, 6 chiffres une couleur entièrement opaque                                                                                                                                                                                                                           |
| `stars.count`          | non    | entier                             | `1500`            | Le nombre d'étoiles                                                                                                                                                                                                                                                                                                                          |
| `stars.size`           | non    | flottant                           | `0.15`            | La plus petite étoile ; la plus grande est encore deux tiers plus grosse                                                                                                                                                                                                                                                                     |

### Brouillard, lumière, nuages et chaleur

*dimensions*

Ces clés se placent dans le bloc `sky` à côté des plus anciennes, qui continuent de fonctionner comme avant. Elles sont toutes dessinées uniquement côté client : un serveur dédié les ignore et aucune sauvegarde ne change.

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

`fogColor: "sample"` lit les blocs du dessus dans un carré de 33 sur 33 blocs autour du joueur une fois par seconde, éclaire leurs couleurs de carte selon l'heure de la journée et les mélange avec la couleur du ciel. Le brouillard évolue progressivement vers chaque nouvel échantillon. `fogDensity` fonctionne avec une couleur de brouillard échantillonnée, une couleur fixe ou aucune. Sous l'eau, dans la lave et sous l'effet de cécité, le brouillard vanilla reste en place.

`lightSkyColor` et `lightBlockColor` teintent la carte de lumière, si bien que chaque bloc éclairé et chaque mob prend la teinte. `skyFactor` modifie la luminosité apparente de la lumière du jour, tandis que le niveau de lumière que le serveur compte pour l'apparition et les cultures reste le même.

Sans `cloudLayers`, `cloudSpeed` modifie la vitesse de l'unique couche vanilla à `cloudHeight`. Avec `cloudLayers`, chaque entrée est une couche à part entière, et `cloudHeight`, `cloudSpeed` et `cloudColor` complètent ce qu'une entrée omet. `renderClouds: false` n'en dessine toujours aucune.

`sunBrightness` et `moonBrightness` estompent le soleil et la lune en plus de l'atténuation vanilla due à la pluie, dans le ciel vanilla comme dans le vôtre, issu du [moteur de rendu du ciel](#le-moteur-de-rendu-du-ciel).

`fogDimsSky` permet à un brouillard épais de cacher le ciel. Le soleil, la lune, les corps et les étoiles de [votre propre ciel](#le-moteur-de-rendu-du-ciel), la [skybox et l'aurore](#skybox-aurore-et-arc-en-ciel) s'estompent selon `fogDimsSky` multiplié par la densité du brouillard en vigueur, une [fenêtre horaire](#le-bloc-time) comprise, et la skybox prend la couleur du brouillard à mesure qu'elle s'estompe. L'arc-en-ciel ne s'estompe pas avec lui.

`heat` étend un mirage ondulant sur la vue tant que le joueur se tient dans un biome au moins aussi chaud que `minTemperature`. Un désert vaut 2.0 et les plaines 0.8. Le mirage apparaît et disparaît progressivement en quelques secondes et reste absent sous l'eau. Il demande la prise en charge des shaders par la carte graphique et reste désactivé tant qu'un autre shader plein écran, comme la vue spectateur, est actif.

`mode` décide où le mirage se pose. `screen` déforme une bande fixe dans le bas de l'écran, où que le joueur regarde. `world` suit le terrain : ce qui se trouve à moins de `startDistance` blocs reste net, le mirage s'intensifie vers le bord lointain de la distance d'affichage, là où le brouillard se referme, et le ciel n'est jamais touché, que le joueur regarde vers le bas, droit devant ou vers le haut.

| Clé                    | Requis | Valeur               | Défaut        | Rôle                                                                                                                              |
| ---------------------- | ------ | -------------------- | ------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `cloudLayers[].height` | non    | flottant             | `cloudHeight` | Où se situe la couche                                                                                                             |
| `cloudLayers[].speed`  | non    | flottant             | `cloudSpeed`  | Sa vitesse de dérive. `0` l'immobilise, une valeur négative l'inverse                                                             |
| `cloudLayers[].color`  | non    | couleur hexadécimale | `cloudColor`  | Sa teinte                                                                                                                         |
| `heat.strength`        | non    | flottant, 0 à 1      | `0.1`         | L'intensité du mirage                                                                                                             |
| `heat.minTemperature`  | non    | flottant             | `1.5`         | La température de biome la plus basse qui produit un mirage                                                                       |
| `heat.dayOnly`         | non    | booléen              | `true`        | `true` : la brume s'estompe avec la lumière du jour et disparaît la nuit. `false` : elle ne s'estompe pas avec la lumière du jour |
| `heat.mode`            | non    | texte                | `screen`      | Où le mirage se pose, `screen` ou `world`                                                                                         |
| `heat.startDistance`   | non    | flottant             | `32`          | En mode `world`, à combien de blocs de distance le mirage commence                                                                |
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

| Clé                  | Requis | Valeur                      | Défaut                           | Rôle                                                                                                                    |
| -------------------- | ------ | --------------------------- | -------------------------------- | ----------------------------------------------------------------------------------------------------------------------- |
| `darkness.mode`      | non    | texte                       | `full`                           | `full`, `block` ou `moon`, comme ci-dessus                                                                              |
| `darkness.moonLight` | non    | liste de 5 flottants, 0 à 1 | `[0.0, 0.075, 0.15, 0.225, 0.3]` | En mode `moon`, la lumière nocturne du ciel à 0, 25, 50, 75 et 100 % de lune                                            |
| `darkness.grayNight` | non    | booléen                     | `false`                          | `true` : lumière nocturne du ciel grise en mode `block` et `moon`. `false` : la lumière du ciel n'est pas grise la nuit |
| `darkness.endGlow`   | non    | booléen                     | `true`                           | `true` : dans l'End, garde la lueur uniforme. `false` : la supprime                                                     |
| `darkness.gamma`     | non    | flottant, 0 à 1             | aucun                            | Fixe le réglage de luminosité dans cette dimension                                                                      |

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
    "birchTint": "#C0D060",
    "tintMode": "multiply"
  }
}
```

`birchTint` multiplie à part la couleur des feuilles de bouleau. Sans cette clé, elles prennent `foliageTint` comme toutes les autres feuilles.

`grassTint` multiplie la couleur de l'herbe, de l'herbe haute, des fougères et de la canne à sucre, et `foliageTint` celle des feuilles et des vignes. Avec le `tintMode` par défaut, la couleur propre du biome reste visible, et les deux clés fonctionnent dans le `sky` d'un environnement, ce qui permet à une saison de changer les plantes. Les objets tenus en main et dans les menus gardent leurs couleurs.

`tintMode` règle la manière dont `grassTint`, `foliageTint` et `birchTint` se combinent à la couleur propre de la plante. `multiply`, la valeur par défaut, les multiplie, donc la couleur du biome reste visible. `overlay` garde les clairs et les sombres du biome mais le tire vers la teinte, et un gris moyen `#808080` le laisse à peu près tel quel. `absolute` peint la couleur de teinte elle-même dans chaque biome, hormis l'ombrage de la texture ; les feuilles de bouleau et d'épicéa, que vanilla dessine dans une couleur fixe, la prennent aussi, si bien qu'un `birchTint` absolu donne au bouleau sa propre couleur. Une teinte absente garde la couleur propre de la plante dans tous les modes.

`snowColor` teinte les couches de neige et les blocs de neige au sol. Le `snowColor` propre à un biome l'emporte sur celui de la dimension, et les couleurs se fondent aux frontières entre biomes, comme pour l'herbe.

`waterFogColor` et `lavaFogColor` remplacent la couleur du brouillard que voit la caméra sous l'eau ou dans la lave. La nuit, la profondeur et la vision nocturne continuent de l'assombrir ou de l'éclaircir, comme pour la couleur vanilla.

`starColor` teinte les étoiles, dans le ciel vanilla comme dans le vôtre, issu du [moteur de rendu du ciel](#le-moteur-de-rendu-du-ciel). `starTwinkle` les fait scintiller : les étoiles se répartissent en huit groupes qui faiblissent et se ravivent chacun à son rythme, et la valeur indique jusqu'où elles faiblissent ; à `1`, un groupe s'éteint complètement au plus bas.

`lightningColor` teinte les éclairs.

| Clé              | Requis | Valeur                              | Défaut        | Rôle                                                                                                                           |
| ---------------- | ------ | ----------------------------------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `snowColor`      | non    | couleur hexadécimale                | blanc         | Teinte des couches et des blocs de neige                                                                                       |
| `waterFogColor`  | non    | couleur hexadécimale                | `050533`      | Couleur du brouillard sous l'eau                                                                                               |
| `lavaFogColor`   | non    | couleur hexadécimale                | `991A00`      | Couleur du brouillard dans la lave                                                                                             |
| `starColor`      | non    | couleur hexadécimale                | blanc         | Teinte des étoiles                                                                                                             |
| `starTwinkle`    | non    | flottant, 0 à 1                     | `0.0`         | Jusqu'où les étoiles faiblissent en scintillant. `0` les garde fixes                                                           |
| `grassTint`      | non    | couleur hexadécimale                | blanc         | Teinte l'herbe, l'herbe haute, les fougères et la canne à sucre, selon `tintMode`                                              |
| `foliageTint`    | non    | couleur hexadécimale                | blanc         | Teinte les feuilles et les vignes, selon `tintMode`                                                                            |
| `birchTint`      | non    | couleur hexadécimale                | `foliageTint` | Teinte les feuilles de bouleau, selon `tintMode`                                                                               |
| `tintMode`       | non    | `multiply`, `overlay` ou `absolute` | `multiply`    | Comment les trois teintes de plante se combinent à la couleur propre de la plante : multipliées, superposées, ou la remplaçant |
| `lightningColor` | non    | couleur hexadécimale                | `737380`      | Teinte des éclairs                                                                                                             |

### Skybox, aurore et arc-en-ciel

*dimensions*

Ces clés se placent elles aussi dans le bloc `sky`, et elles aussi ne sont dessinées que côté client.

```json
{
  "sky": {
    "skybox": {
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

`skybox.yaw` fait tourner la skybox dans le sens des aiguilles d'une montre, vue de dessus, `skybox.pitch` l'incline autour de l'axe est-ouest et `skybox.roll` autour de l'axe nord-sud, et `skybox.spin` continue de la faire tourner autour de son propre pôle, après `pitch` et `roll`, en degrés par seconde de temps de jeu ; une valeur positive la fait tourner dans le sens des aiguilles d'une montre, vue de dessus, comme `yaw`. Avec `skybox.followsTime` à `true`, elle tourne au fil de la journée avec les étoiles. `aurora.yaw` fait tourner les rideaux dans le sens des aiguilles d'une montre, vus de dessus. L'arc-en-ciel, la lueur de l'aube et les étoiles ne tournent pas.

Une seule image enroulée autour de tout le ciel, à la place des six faces :

```json
{
  "sky": {
    "skybox": {
      "panorama": "mypack:textures/sky/panorama.png"
    }
  }
}
```

`skybox` peint vos propres images sur le ciel, derrière la lueur de l'aube, le soleil, la lune et les étoiles. Donnez les six faces d'un cube sous forme de chemins de texture complets, disposées comme le cube déplié : `up` touche le bord supérieur de `north`, `down` son bord inférieur, `west` se trouve à sa gauche et `east` à sa droite, avec `south` après `east`. Ou donnez seulement `panorama`, une image 2:1 enroulée autour de tout le ciel : son bord gauche regarde le nord et elle tourne dans le sens des aiguilles d'une montre par l'est, le sud et l'ouest ; sa ligne du haut est à la verticale au-dessus et celle du bas à la verticale en dessous. Une skybox à laquelle il manque une face et qui n'a pas de panorama est ignorée, avec une erreur dans le journal.

`aurora` suspend la nuit des rideaux lumineux bas sur le ciel du nord. Ils ondulent lentement, apparaissent quand le soleil se couche et disparaissent le jour et sous la pluie. `color` est la couleur à leur pied, `topColor` celle vers laquelle ils s'estompent en haut.

`rainbow` affiche un arc-en-ciel à l'opposé du soleil dès que la pluie s'arrête en journée. Il s'estompe dans les deux minutes qui suivent la fin de la pluie, et une nouvelle averse l'efface.

La skybox, l'aurore et l'arc-en-ciel peuvent chacun attendre la recherche, comme un [corps](#le-moteur-de-rendu-du-ciel). Donnez-lui `gate`, le nom d'un [passage](06-the-world-2.md#passages), et il ne s'affiche qu'une fois ce passage ouvert pour le joueur. Pour l'arc-en-ciel, écrivez un objet à la place de `true`.

```json
{
  "sky": {
    "aurora": { "gate": "research_aurora" },
    "rainbow": { "gate": "research_rainbow" }
  }
}
```

Aucune clé vanilla ne donne à une dimension ses propres images de ciel, une aurore ou un arc-en-ciel, ces clés fonctionnent donc de la même façon sur toutes les versions.

| Clé                  | Requis | Valeur                             | Défaut   | Rôle                                                                                                                                                                                                             |
| -------------------- | ------ | ---------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skybox.<face>`      | non    | chemin de texture                  | aucun    | Une face du cube : `up`, `down`, `north`, `east`, `south` ou `west`. Les six sont nécessaires                                                                                                                    |
| `skybox.panorama`    | non    | chemin de texture                  | aucun    | Une image enroulée autour de tout le ciel, à la place des faces                                                                                                                                                  |
| `skybox.yaw`         | non    | flottant, degrés                   | `0`      | Fait tourner la skybox dans le sens des aiguilles d'une montre, vue de dessus                                                                                                                                    |
| `skybox.pitch`       | non    | flottant, degrés                   | `0`      | Incline la skybox autour de l'axe est-ouest                                                                                                                                                                      |
| `skybox.roll`        | non    | flottant, degrés                   | `0`      | Incline la skybox autour de l'axe nord-sud                                                                                                                                                                       |
| `skybox.spin`        | non    | flottant, degrés par seconde       | `0`      | Continue de faire tourner la skybox autour de son propre pôle, après `pitch` et `roll`                                                                                                                           |
| `skybox.flip`        | non    | `horizontal`, `vertical` ou `both` | aucun    | Retourne toute la skybox de la même façon : `horizontal` de gauche à droite, `vertical` de haut en bas, `both` dans les deux sens. Toute autre valeur journalise un avertissement et la skybox reste sans miroir |
| `skybox.followsTime` | non    | booléen                            | `false`  | `true` : la skybox tourne au fil de la journée avec les étoiles. `false` : elle ne tourne pas                                                                                                                    |
| `aurora.color`       | non    | couleur hexadécimale               | `40FF90` | Couleur au pied des rideaux                                                                                                                                                                                      |
| `aurora.topColor`    | non    | couleur hexadécimale               | `8040FF` | Couleur en haut, là où les rideaux s'estompent                                                                                                                                                                   |
| `aurora.yaw`         | non    | flottant, degrés                   | `0`      | Fait tourner les rideaux dans le sens des aiguilles d'une montre, vus de dessus. `0` est le nord                                                                                                                 |
| `rainbow`            | non    | booléen ou objet                   | `false`  | `true` ou un objet : affiche un arc-en-ciel après la pluie. `false` : pas d'arc-en-ciel                                                                                                                          |
| `skybox.gate`        | non    | nom de passage                     | aucun    | Cache la skybox à chaque joueur tant que ce passage ne lui est pas ouvert. Un nom qu'aucun passage ne porte l'affiche et consigne une erreur                                                                     |
| `aurora.gate`        | non    | nom de passage                     | aucun    | Idem pour l'aurore                                                                                                                                                                                               |
| `rainbow.gate`       | non    | nom de passage                     | aucun    | Idem pour l'arc-en-ciel                                                                                                                                                                                          |

### Le bloc `physics`

*dimensions*

| Clé            | Requis | Valeur                  | Défaut         | Rôle                                                                                           |
| -------------- | ------ | ----------------------- | -------------- | ---------------------------------------------------------------------------------------------- |
| `gravity`      | non    | flottant, supérieur à 0 | `1.0`          | Accélération de chute ici, en multiplicateur de la valeur vanilla. `0.17` correspond à la Lune |
| `fallDamage`   | non    | flottant, supérieur à 0 | `1.0`          | Dégâts de chute ici, en multiplicateur                                                         |
| `arrowGravity` | non    | flottant, supérieur à 0 | suit `gravity` | Vitesse de chute des flèches ici, en multiplicateur                                            |

Ce sont les mêmes multiplicateurs que dans [Physique du monde](11-reference.md#physique-du-monde), définis sur la dimension. Une ligne `dimension=value` d'un modèle de monde pour cette dimension l'emporte toujours ; une valeur de modèle de monde sans dimension ne couvre que les dimensions qui ne définissent rien par elles-mêmes. Sur un [corps céleste de Galacticraft](#corps-célestes-de-galacticraft), c'est Galacticraft qui les applique.

### Dégâts dans le noir

*dimensions*

```json
{
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05, "immunity": "minecraft:night_vision", "immuneItems": [ "mypack:miner_helmet", "#itemLamp" ], "immuneTeams": [ "miners" ] }
}
```

Un joueur qui se tient là où la lumière est égale ou inférieure à `brightness` perd `damage` toutes les `interval` ticks. Les joueurs en mode créatif ou spectateur sont épargnés, de même que tout le monde lorsque le mod Grue est installé. Grue chasse alors dans le noir à la place ; ajoutez l'identifiant de la dimension à la liste blanche de dimensions de Grue. `brightness` est la lumière dans laquelle se tient le joueur, de 0 à 1 : avec `ambientLight` à `0`, `0.05` correspond à peu près au niveau de lumière 2 ou moins. Les dégâts ignorent l'armure, et seul le serveur les calcule, si bien que les joueurs sans le mod les subissent aussi.

| Clé                      | Requis | Valeur                                | Défaut | Rôle                                                                                                                                                                                       |
| ------------------------ | ------ | ------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `darkDamage.damage`      | non    | flottant, supérieur à 0               | `2.0`  | Points de vie retirés par coup. `2.0` vaut un cœur                                                                                                                                         |
| `darkDamage.interval`    | non    | entier, ticks, 1 ou plus              | `100`  | Ticks entre deux coups. `100` vaut 5 secondes                                                                                                                                              |
| `darkDamage.brightness`  | non    | flottant, 0 à 1                       | `0.05` | Blesse à cette lumière ou plus sombre                                                                                                                                                      |
| `darkDamage.immunity`    | non    | nom de potion                         | aucun  | Un joueur avec cet effet ne subit aucun dégât d'obscurité. Identique à [exposition](05-creatures-and-hazards-2.md#expositions) `immunity`                                                  |
| `darkDamage.immuneItems` | non    | liste de noms d'objets                | aucun  | Un joueur qui porte ou tient l'un de ces objets (emplacements d'armure, les deux mains et les emplacements Baubles) ne subit aucun dégât d'obscurité. Un nom peut aussi être `#ore` ou `*` |
| `darkDamage.immuneTeams` | non    | liste de noms d'équipes du scoreboard | aucun  | Les membres de ces équipes ne subissent aucun dégât d'obscurité                                                                                                                            |

### Événements du ciel

*dimensions*

```json
{
  "skyEvents": [
    { "type": "star", "chance": 0.3, "per": "player_minute", "night": true, "item": "mypack:fallen_star",
      "height": [32, 64], "sound": "mypack:star_fall", "trail": "fireworksSpark" },
    { "type": "meteor", "chance": { "day": 0.004, "night": 0.007 }, "graceDays": 10, "radius": 1000,
      "keepOff": { "chunks": 14, "ticks": 12000 }, "block": "minecraft:magma", "trail": "flame",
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

Un météore est un bloc qui fonce vers le sol et frappe : il explose, laisse une structure et peut emporter des créatures avec lui. Il tombe à moins de `radius` blocs du joueur pour lequel le tirage a été fait. Si cet endroit est hors d'un terrain chargé, le météore attend et frappe la première fois que l'endroit est chargé, si bien que les météores tombent aussi là où personne ne se trouve ; `locateAs` rend chaque météore repérable avec `/locate <nom>`, y compris ceux qui attendent. `keepOff` empêche un second météore de tomber près d'un récent. Aucun météore ne tombe pendant les `graceDays` premiers jours du monde. Un météore encore en l'air quand le serveur s'arrête, ou quand sa zone se décharge, est sauvegardé avec le monde et poursuit sa chute, avec sa traînée, quand la zone est de nouveau chargée ; ce qu'il fait à l'impact est décidé au moment du tirage. Les météores sont des blocs qui tombent, des particules, des explosions et du texte de chat ordinaires, si bien que les joueurs sans le mod les voient aussi, tant que `block` est un bloc vanilla.

| Clé                                 | Requis | Valeur                                                                         | Défaut               | Rôle                                                                                                                                          |
| ----------------------------------- | ------ | ------------------------------------------------------------------------------ | -------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `skyEvents[].type`                  | oui    | `star`, `meteor`                                                               | aucun                | Le genre d'événement. Les entrées d'un autre type sont ignorées                                                                               |
| `skyEvents[].item`                  | oui    | identifiant d'objet                                                            | aucun                | L'objet qui tombe. Étoiles uniquement                                                                                                         |
| `skyEvents[].chance`                | non    | nombre décimal de 0 à 1, ou { "day": nombre décimal, "night": nombre décimal } | `0.3`                | Chance par joueur à chaque fois. `1` vaut à chaque fois. La forme objet donne une chance le jour et une chance la nuit                        |
| `skyEvents[].per`                   | non    | `player_minute`                                                                | `player_minute`      | Fréquence du tirage : une fois par minute pour chaque joueur                                                                                  |
| `skyEvents[].night`                 | non    | booléen                                                                        | `false`              | `true` ne laisse l'événement se produire que la nuit (une chance de jour de 0)                                                                |
| `skyEvents[].height`                | non    | `[min, max]`, 1 à 256                                                          | `[32, 64]`           | Blocs au-dessus du joueur où apparaît une étoile, ou au-dessus du sol où apparaît un météore                                                  |
| `skyEvents[].sound`                 | non    | identifiant de son                                                             | aucun                | Son joué près du joueur quand une étoile tombe, ou à l'endroit où un météore frappe                                                           |
| `skyEvents[].trail`                 | non    | nom de particule                                                               | aucun                | Particule laissée le long de la chute, comme `fireworksSpark`                                                                                 |
| `skyEvents[].lightBlock`            | non    | identifiant de bloc                                                            | aucun                | Étoiles uniquement. Un bloc placé, pour la lumière, dans la case d'air où une étoile repose ou tombe, et retiré quand elle bouge ou disparaît |
| `skyEvents[].afterVisit.dimension`  | non    | nom ou id de dimension                                                         | aucun                | Dès qu'un joueur a visité cette dimension, `afterVisit.chance` remplace `chance`. Obligatoire si `afterVisit` est donné                       |
| `skyEvents[].afterVisit.chance`     | non    | nombre décimal de 0 à 1, ou { "day": nombre décimal, "night": nombre décimal } | celle de l'événement | La chance utilisée après la visite. `night` à `true` sur l'événement met toujours la valeur du jour à zéro                                    |
| `skyEvents[].graceDays`             | non    | nombre entier, 0 ou plus                                                       | `0`                  | Météores uniquement. Jours au début du monde où aucun météore ne tombe                                                                        |
| `skyEvents[].radius`                | non    | nombre entier, 0 à 100000                                                      | `128`                | Météores uniquement. Blocs à partir du joueur où le météore peut tomber                                                                       |
| `skyEvents[].block`                 | non    | identifiant de bloc                                                            | `minecraft:magma`    | Météores uniquement. Le bloc qui tombe                                                                                                        |
| `skyEvents[].keepOff.chunks`        | non    | nombre entier                                                                  | `0`                  | Météores uniquement. Aucun autre météore ne tombe à moins de ce nombre de chunks de celui-ci. `0` désactive                                   |
| `skyEvents[].keepOff.ticks`         | non    | nombre entier                                                                  | `0`                  | Météores uniquement. Durée de maintien de `keepOff.chunks`, en ticks                                                                          |
| `skyEvents[].structures`            | non    | tableau d'objets                                                               | aucun                | Météores uniquement. Structures laissées à l'impact, une choisie selon son poids, centrée sur le point d'impact                               |
| `skyEvents[].structures[].template` | oui    | identifiant de modèle de structure                                             | aucun                | La structure                                                                                                                                  |
| `skyEvents[].structures[].weight`   | non    | nombre entier, 1 ou plus                                                       | `1`                  | Probabilité d'être choisie                                                                                                                    |
| `skyEvents[].explosion`             | non    | nombre décimal, 0 à 16                                                         | `0`                  | Météores uniquement. Puissance de l'explosion à l'impact (la TNT vaut 4). `0` n'en fait aucune                                                |
| `skyEvents[].summons`               | non    | tableau d'objets                                                               | aucun                | Météores uniquement. Créatures qui apparaissent à l'impact                                                                                    |
| `skyEvents[].summons[].entity`      | oui    | identifiant d'entité                                                           | aucun                | La créature                                                                                                                                   |
| `skyEvents[].summons[].min`         | non    | nombre entier, 0 à 64                                                          | `1`                  | Le moins qui apparaît                                                                                                                         |
| `skyEvents[].summons[].max`         | non    | nombre entier, 0 à 64                                                          | `min`                | Le plus qui apparaît                                                                                                                          |
| `skyEvents[].message`               | non    | texte                                                                          | aucun                | Météores uniquement. Ligne de chat envoyée à chaque joueur de la dimension à l'impact                                                         |
| `skyEvents[].locateAs`              | non    | nom                                                                            | aucun                | Météores uniquement. Nom sous lequel `/locate` trouve le météore                                                                              |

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

`windows` modifie quelques clés de `sky` et de `weather` pendant une partie de chaque journée : ici du brouillard la nuit, un brouillard plus léger et un soleil rouge voilé vers l'aube, et de la pluie seulement la nuit. `from` et `to` sont des heures du jour sur l'échelle habituelle de 24000 ticks, où 0 est le lever du soleil, 6000 midi, 12000 le coucher du soleil et 18000 minuit, et elles s'étirent avec `dayLength` : 13000 tombe donc toujours juste après le coucher du soleil. Une plage dont le `from` est plus grand que son `to` passe minuit. Quand des plages se chevauchent, la première de la liste l'emporte. Avec `fixedTime`, l'heure du jour ne bouge jamais : une plage s'applique donc toujours ou jamais.

Les changements de brouillard et de soleil se fondent en une ou deux secondes quand une plage commence et finit. En dehors de toutes les plages, les clés propres à la dimension s'appliquent.

| Clé                               | Requis | Valeur                           | Défaut                | Rôle                                                                                                                                             |
| --------------------------------- | ------ | -------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `dayLength`                       | non    | entier, ticks                    | `24000`               | Durée d'un jour et d'une nuit ici. La phase de la lune fait toujours un tour tous les 24000 ticks                                                |
| `windows[].from`                  | oui    | entier, 0 à 24000                |                       | Heure du jour où la plage commence                                                                                                               |
| `windows[].to`                    | oui    | entier, 0 à 24000                |                       | Heure du jour où elle finit                                                                                                                      |
| `windows[].sky.fogDensity`        | non    | flottant, 0 à 1                  | celle de la dimension | [`fogDensity`](#le-bloc-sky) pendant la plage                                                                                                    |
| `windows[].sky.fogColor`          | non    | couleur hexadécimale ou `sample` | celle de la dimension | [`fogColor`](#le-bloc-sky) pendant la plage                                                                                                      |
| `windows[].sky.sun.color`         | non    | couleur hexadécimale             | celle de la dimension | [`sun.color`](#le-moteur-de-rendu-du-ciel) pendant la plage                                                                                      |
| `windows[].sky.sun.auraColor`     | non    | couleur hexadécimale             | celle de la dimension | [`sun.auraColor`](#le-moteur-de-rendu-du-ciel) pendant la plage                                                                                  |
| `windows[].weather.precipitation` | non    | `false`                          | celui de la dimension | `false` : la pluie et les orages s'éteignent et restent absents pendant la fenêtre                                                               |
| `windows[].weather.alwaysRain`    | non    | booléen                          | celle de la dimension | `true` : [`alwaysRain`](#le-bloc-weather) vaut `true` pendant la plage. `false` : [`alwaysRain`](#le-bloc-weather) vaut `false` pendant la plage |

Toute autre clé dans une plage est ignorée avec une erreur dans le log, tout comme `precipitation: true` ou `alwaysRain: true` dans une dimension dont `precipitation` est à `false`.

### Le bloc `weather`

*dimensions*

| Clé                     | Requis | Valeur                            | Défaut                   | Rôle                                                                                                                                                                                                                                                                                   |
| ----------------------- | ------ | --------------------------------- | ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `precipitation`         | non    | booléen                           | `true`                   | `true` : la météo suit le réglage du cycle. `false` : il n'y pleut, neige ou orage jamais                                                                                                                                                                                              |
| `lightning`             | non    | booléen                           | `true`                   | `true` : la pluie et les orages arrivent avec la foudre. `false` : la pluie et les orages arrivent sans foudre                                                                                                                                                                         |
| `snow`                  | non    | booléen                           | `true`                   | `true` : la neige se dépose. `false` : la neige ne se dépose jamais                                                                                                                                                                                                                    |
| `freeze`                | non    | booléen                           | `true`                   | `true` : l'eau gèle dans les endroits froids. `false` : l'eau ne gèle jamais                                                                                                                                                                                                           |
| `alwaysRain`            | non    | booléen                           | `false`                  | `true` : il pleut ici en permanence, sans éclaircie, avant tout `cycle`. `false` : le `cycle` règle la météo comme d'habitude. Absent quand `precipitation` vaut `false`                                                                                                               |
| `cycle.rainTicks`       | non    | entier ou `[min, max]`            | `[1000, 4600]`           | Durée d'une averse                                                                                                                                                                                                                                                                     |
| `cycle.clearTicks`      | non    | entier ou `[min, max]`            | `[1000, 3000]`           | Durée de l'accalmie entre deux averses                                                                                                                                                                                                                                                 |
| `cycle.maxStrength`     | non    | flottant, supérieur à 0 jusqu'à 1 | `0.6`                    | L'intensité maximale d'une averse. Chaque averse évolue entre un quart de cette valeur et sa totalité. Pendant un orage, la pluie ignore cette valeur et monte à pleine force                                                                                                          |
| `cycle.thunderTicks`    | non    | entier ou `[min, max]`            | aucun                    | Durée d'un orage. Sans cette clé, le cycle ne produit jamais d'orage                                                                                                                                                                                                                   |
| `cycle.calmTicks`       | non    | entier ou `[min, max]`            | `[12000, 180000]`        | Durée du calme entre deux orages                                                                                                                                                                                                                                                       |
| `cycle.thunderStrength` | non    | flottant, supérieur à 0 jusqu'à 1 | `1`                      | À quel point un orage s'assombrit. La foudre ne frappe qu'au-dessus de `0.9`                                                                                                                                                                                                           |
| `rain.particle`         | non    | nom de particule                  | `droplet`                | Ce qui éclabousse là où la pluie tombe                                                                                                                                                                                                                                                 |
| `rain.sound`            | non    | nom de son                        | `minecraft:weather.rain` | Le son de la pluie                                                                                                                                                                                                                                                                     |
| `rain.volume`           | non    | flottant                          | `0.2`                    | Son volume, réduit de moitié quand la pluie tombe au-dessus de vous                                                                                                                                                                                                                    |
| `rain.interval`         | non    | entier                            | `3`                      | Rareté du son ; plus la valeur est élevée, plus il est espacé, `0` le joue à chaque occasion                                                                                                                                                                                           |
| `rain.color`            | non    | couleur hexadécimale              | `#FFFFFF`                | Teinte de la pluie qui tombe                                                                                                                                                                                                                                                           |
| `rain.snowColor`        | non    | couleur hexadécimale              | `#FFFFFF`                | Teinte de la neige qui tombe                                                                                                                                                                                                                                                           |
| `rain.colorMode`        | non    | `multiply` ou `solid`             | `multiply`               | Comment `rain.color` se combine à la texture de la pluie : `multiply` teinte les traînées gris-bleu, donc les couleurs vives ressortent sombres ; `solid` dessine les traînées en `rain.color`, en gardant leur forme et leur transparence ; la lumière de nuit les assombrit toujours |
| `rain.angle`            | non    | flottant, 0 à 180                 | `0`                      | Degrés par rapport à la verticale descendante : `90` souffle à l'horizontale, `180` monte tout droit. Elle est dessinée inclinée de 75 degrés au plus                                                                                                                                  |
| `rain.heading`          | non    | flottant, degrés                  | `0`                      | Direction du souffle : `0` sud, `90` ouest, `180` nord, `270` est                                                                                                                                                                                                                      |
| `rain.splashColor`      | non    | couleur hexadécimale              | non teintées             | Teinte des éclaboussures là où la pluie retombe. Sans elle, elles ne sont pas teintées                                                                                                                                                                                                 |
| `rain.splashUpward`     | non    | booléen                           | `false`                  | `true` : la pluie qui monte (`angle` au-delà de `90`) éclabousse quand même le sol et reste audible. `false` : la pluie qui monte n'éclabousse pas et ne joue pas son son                                                                                                              |
| `wind.gust`             | non    | flottant, 0 à 90                  | `15`                     | Degrés qu'une rafale ajoute à `angle` à son plus fort, sans jamais dépasser l'horizontale                                                                                                                                                                                              |
| `wind.every`            | non    | entier ou `[min, max]`            | `[200, 600]`             | Ticks d'une rafale à la suivante                                                                                                                                                                                                                                                       |
| `wind.swing`            | non    | flottant, 0 à 180                 | `30`                     | Degrés dont une rafale fait pivoter `heading` d'un côté                                                                                                                                                                                                                                |

Un bloc `wind` rend la pluie rafaleuse. De temps à autre, une rafale l'incline jusqu'à `gust` degrés de plus et fait pivoter sa direction jusqu'à `swing` degrés d'un côté ; elle enfle puis retombe en moins de quatre secondes, et les rafales reviennent tous les `every` ticks. La pluie et la neige s'inclinent avec elle, et les particules d'ambiance de la dimension dérivent du côté où penche la pluie, avec ou sans rafales. Un bloc `wind` sans bloc `rain` donne à la pluie ses valeurs par défaut.

Les autres dimensions partagent la pluie de l'Overworld. Un `cycle` donne à celle-ci une météo propre : les averses vont et viennent selon les durées ci-dessus, quoi que fasse l'Overworld. Avec `thunderTicks`, elle connaît aussi des orages, selon ses propres durées ; un orage qui rencontre une averse porte l'averse à pleine intensité, assombrit le ciel et, avec `lightning` à `true`, amène la foudre. `weatherCeiling` dans un [modèle de monde](#modèles-de-monde) plafonne toujours l'altitude que la pluie atteint. Une [plage horaire](#le-bloc-time) avec `precipitation: false` limite la pluie au reste de la journée : une averse qui tombe déjà s'éteint en quelques secondes et le temps attend la fin de la plage ; une plage avec `alwaysRain` fait pleuvoir à verse pendant sa partie de la journée.

Un bloc `rain` change l'aspect et le son de la pluie et de la neige ici, avec ou sans `cycle` ; sans lui, ils ont l'aspect et le son vanilla. Il fonctionne de la même façon sur une planète ou une lune de Galacticraft.

### Le bloc `ambience`

*dimensions*

| Clé              | Requis | Valeur                 | Défaut           | Rôle                                                                                                                                                                                                                                                |
| ---------------- | ------ | ---------------------- | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `music`          | non    | nom de son             | aucun            | Musique jouée ici à la place des morceaux habituels, en créatif aussi. En arrivant, le morceau en cours est coupé                                                                                                                                   |
| `musicDelay`     | non    | entier ou `[min, max]` | `[12000, 24000]` | Ticks de silence entre deux morceaux                                                                                                                                                                                                                |
| `loopSound`      | non    | nom de son             | aucun            | Un son qui tourne en boucle tant que vous êtes ici, en fondu à l'arrivée comme au départ                                                                                                                                                            |
| `ambientSound`   | non    | nom de son             | aucun            | Un son joué de temps à autre, comme les biomes modernes ajoutent les leurs. Envoyé par le serveur à ce seul joueur                                                                                                                                  |
| `soundChance`    | non    | 0.0 à 1.0              | `0.0111`         | La probabilité à chaque tick que `ambientSound` soit joué                                                                                                                                                                                           |
| `particle`       | non    | nom de particule       | aucun            | Une particule qui flotte dans l'air autour de vous, l'un des noms de particule du jeu comme `depthsuspend`, `townaura`, `reddust` ou `mobSpellAmbient`                                                                                              |
| `particleChance` | non    | 0.0 à 1.0              | `0.00625`        | Sa densité, comptée comme pour les biomes modernes : à chaque tick environ 667 endroits dans un rayon de 16 blocs et 667 autres dans un rayon de 32 sont essayés, et chacun qui n'est pas un bloc plein affiche la particule avec cette probabilité |
| `particleColor`  | non    | couleur hexadécimale   | aucun            | La teinte d'une particule qui en accepte une : `reddust`, `mobSpell` et `mobSpellAmbient`                                                                                                                                                           |

Un bloc `ambience` donne à la dimension sa propre musique, ses propres sons et des particules qui flottent, comme un biome moderne. Le réglage vidéo « Particules » les réduit comme les particules vanilla, et les sons de grotte du jeu continuent de jouer.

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
        "crops": 2.0, "saplings": 2.0, "mushrooms": 2.0, "grass": 2.0, "animals": 2.0, "breeding": 2.0,
        "byBlock": { "minecraft:wheat": 4.0, "minecraft:melon_stem": 0.0, "#treeSapling": 0.5 },
        "tooltip": "here",
        "waiver": { "blocks": ["minecraft:glass", "#blockGlass"], "within": 6, "scale": 1.0, "kinds": ["crops", "saplings"], "clear": false },
        "water": { "within": 4, "fluids": ["minecraft:water"], "scale": 0.0, "farmland": true },
        "sneak": { "chance": 0.25, "radius": 3, "height": 1, "blocks": ["minecraft:wheat", "#treeSapling"], "except": ["minecraft:carrots"], "mode": "bonemeal", "ticks": 1, "hunger": 1, "cooldown": 10, "most": 64, "particles": true, "sound": false, "gameModes": ["survival", "adventure"], "items": ["minecraft:wooden_hoe"], "equipment": { "head": "minecraft:leather_helmet" }, "enchantment": "minecraft:unbreaking", "damage": 1, "grass": false, "toggle": true }
      }
    },
    "bloodmoon": {
      "layered": true,
      "fade": 100,
      "sky": { "skyColor": "#5A1010", "fogColor": "#401010" },
      "mobs": [
        { "entities": ["minecraft:skeleton"], "effectPool": { "chance": 0.45, "effects": [{ "potion": "minecraft:speed", "weight": 3 }, { "potion": "minecraft:strength", "weight": 3 }, { "potion": "minecraft:regeneration", "weight": 2 }, { "potion": "minecraft:invisibility" }] } },
        { "entities": ["#monster", "minecraft:zombie"], "except": ["minecraft:husk"], "health": 2.0, "damage": 1.5, "speed": 1.2, "fireImmune": true, "vanish": true, "effects": [{ "potion": "minecraft:resistance", "amplifier": 1 }], "equipment": { "head": { "item": "minecraft:iron_helmet", "dropChance": 0.0 }, "mainhand": { "item": "minecraft:iron_sword" } } },
        { "entities": ["minecraft:wolf"], "targets": ["minecraft:player"] }
      ]
    },
    "bounty": {
      "loot": { "minecraft:entities/cow": "mypack:entities/rich_cow", "minecraft:chests/simple_dungeon": "mypack:chests/bounty" },
      "trades": [{ "profession": "minecraft:farmer", "career": "farmer", "level": 1, "buy": { "item": "minecraft:wheat", "min": 10 }, "sell": { "item": "minecraft:emerald" } }]
    },
    "longnight": {
      "rules": { "dayLength": 48000, "weather": "thunder", "difficulty": "hard", "sleep": false, "weatherSpeed": 2.0, "localDifficulty": 4.0, "wakeAt": 1000 }
    },
    "eclipse": {
      "rules": { "daylight": 0.0 },
      "spawning": { "minDistance": 16 }
    },
    "deepwinter": {
      "rules": { "snow": { "place": "any", "freeze": "any", "whenDry": true } }
    },
    "thaw": {
      "rules": { "snow": { "melt": "always", "meltChance": 0.25, "meltBlocks": ["minecraft:snow_layer", "minecraft:ice"] } }
    },
    "spring": {
      "rules": { "snow": { "chill": 0.7, "melt": "always", "meltArea": "loaded", "meltChance": 4 }, "thunderSpeed": 2.0 }
    },
    "siege": {
      "raids": { "every": 72000, "start": "mypack:raid", "waves": 2.0, "points": 2.0 }
    },
    "desertheat": {
      "biomes": ["minecraft:desert"],
      "sky": { "skyColor": "#E0A050", "fogColor": "#D8B070" }
    },
    "market": {
      "structures": ["Village", "plot:mypack:smithy"],
      "spawning": { "monsterCap": 0 }
    }
  }
}
```

`environments` donne à la dimension d'autres apparences entre lesquelles basculer pendant la partie. Chacune est un ensemble de clés `sky` et `ambience` posé sur celles de la dimension : une clé absente garde la valeur de la dimension, un objet comme `sun` ou `aurora` se fusionne avec celui de la dimension, et une liste comme `cloudLayers` ou `bodies` remplace la sienne. Définir `sun`, `moon`, `bodies` ou `stars` fait intervenir le [moteur de rendu du ciel](#le-moteur-de-rendu-du-ciel), et `renderSky`, `renderClouds` et `renderWeather` coupent puis rallument le rendu vanilla. Un environnement peut aussi donner des [`windows` horaires](#le-bloc-time), qui passent avant celles de la dimension là où elles se chevauchent. Il ne peut pas y changer `dayLength` : un `time.dayLength` dans un environnement est ignoré avec une erreur dans le journal, et `rules.dayLength` plus bas est la clé prévue pour cela.

`/rdplserver environment <dimension> <name>` fait passer la dimension à un environnement, et `default` lui rend son apparence propre ; `/rdplserver environment` liste chaque dimension qui a des environnements et celui qu'elle utilise. La commande demande le niveau de permission 2, donc une fonction peut la lancer : le `runs` d'une [règle de carte](08-game-modes.md#cartes), un tour ou une manche de score, un raid ou un bloc de commande peuvent ainsi changer le ciel, à une heure du jour, un jour donné, après un temps de jeu ou sur tout autre déclencheur. La dimension est le nombre de son `id`. L'environnement en cours est enregistré avec le monde, donc un redémarrage le garde, et le serveur l'envoie à chaque joueur qui se connecte et à tous quand il change. Les [fenêtres horaires](#le-bloc-time) s'appliquent toujours par-dessus.

Un environnement avec `layered` à `true` ne remplace pas l'environnement de toute la dimension en cours, comme une saison : il est activé à côté, comme un environnement avec `biomes`, et couvre toute la dimension ou ses `biomes`. Les clés qu'il omet viennent de l'environnement en dessous : une lune de sang qui ne donne qu'un `skyColor` garde la teinte de la saison, et une qui ne donne que `crops` garde les `saplings` de la saison. `fade` est le nombre de ticks pendant lesquels la densité du brouillard, sa couleur et la couleur du soleil apparaissent peu à peu quand l'environnement s'active et s'estompent quand il se désactive ; la valeur par défaut `0` les change d'un coup.

Un environnement avec `biomes` ne couvre que ces biomes. `/rdplserver environment <dimension> <name>` l'active en plus de ce qu'utilise la dimension entière, et `/rdplserver environment <dimension> <name> off` le désactive ; `off` sur l'environnement de la dimension entière lui rend son apparence propre. Plusieurs peuvent être actifs à la fois, et là où leurs biomes se recoupent, le dernier activé l'emporte. Un joueur qui se trouve dans l'un de ses biomes le voit, et partout ailleurs la dimension garde son apparence d'avant. Chaque environnement en cours est listé, sauvegardé et envoyé de la même façon.

Un environnement peut aussi indiquer `structures`, en plus de `biomes` ou à leur place, avec les mêmes entrées que les `structures` d'une [règle de carte](08-game-modes.md#cartes) : `Village`, `Temple` et les autres structures du jeu, un nom de structure propre au pack, ou `plot:<id>` pour une parcelle de village d'un pack. Il ne couvre alors que les endroits à l'intérieur de l'une de ces structures, et avec `biomes` et `structures` à la fois, seulement les endroits qui remplissent les deux. La réponse pour un bloc est calculée une fois et conservée jusqu'à ce que les villages du monde changent ou que le serveur redémarre. Seules les clés serveur (`spawning`, `growth`, `mobs`, `loot`, `trades`, `rules` et `raids`) suivent `structures` ; `sky` et `ambience` d'un tel environnement ne sont pas affichés par endroit, puisque le client ne connaît pas les structures.

Un environnement peut aussi porter un bloc `spawning`, qui modifie l'apparition naturelle dans la dimension tant que l'environnement est activé. Ses clés de taux et de plafonds ont les noms et le sens de [Apparition](09-control-2.md#apparition) et remplacent les valeurs du monde et des biomes. `weights` met à l'échelle la fréquence à laquelle un mob nommé est choisi : `10` le rend dix fois plus probable et `0` l'empêche d'apparaître de lui-même. Avec `biomes`, le bloc ne s'applique que là, et quand plusieurs environnements se recoupent, c'est le dernier activé qui décide, comme pour le ciel. Un plafond compte l'espèce de mob dans toute la dimension, comme le fait vanilla, mais ne retient les nouvelles apparitions que là où le bloc s'applique. Une clé que le bloc omet garde la valeur habituelle. Désactiver l'environnement met fin à tout cela aussitôt : les mobs déjà apparus restent. Les taux s'appliquent partout où s'appliquent les taux d'apparition du monde, mobs de spawners compris ; les plafonds et les poids ne touchent que l'apparition naturelle, et les œufs et les commandes ne sont jamais affectés.

Un environnement peut aussi porter un bloc `growth`, qui accélère ou ralentit la croissance dans la dimension tant que l'environnement est activé. `crops` couvre les cultures, les tiges, le cacao, les verrues du Nether, la canne à sucre, les cactus, les fleurs de chorus et toute plante de mod qui pousse via l'événement de culture de Forge ; `saplings` couvre les pousses qui deviennent des arbres ; `animals` règle la vitesse à laquelle les petits grandissent ; `breeding` règle le temps avant que des animaux qui viennent de se reproduire puissent de nouveau le faire, et à `0` les animaux nourris n'ont plus de petits. Chacune est un multiplicateur de `0` à `100` : `1` est la vitesse habituelle, `0.5` la moitié, `2` le double et `0` l'arrête. Au-dessus de 1, une plante obtient des chances de croissance supplémentaires chaque fois que le jeu la choisit pour pousser, si bien que la lumière, le sol et l'eau comptent toujours. La poudre d'os, le nourrissage et les commandes ne sont jamais affectés. Avec `biomes`, le bloc ne s'applique que là, et quand plusieurs environnements se recoupent, c'est le dernier activé qui décide, comme pour le ciel. Une clé que le bloc omet garde la vitesse habituelle. Désactiver l'environnement rétablit aussitôt la vitesse habituelle ; ce qui a déjà poussé reste.

Dans `growth`, `byBlock` fixe la vitesse d'un bloc de culture ou de pousse, ou d'un groupe, à la place de la valeur de `crops` ou `saplings` : un id de bloc comme `minecraft:wheat`, ou `#nom` pour un nom du dictionnaire de minerais (ore dictionary) comme `#treeSapling`, avec un nombre de `0` à `100`. Un id de bloc l'emporte sur un `#nom`, et quand deux `#nom` correspondent, le premier écrit gagne. Un `#nom` n'est cherché qu'au premier besoin et couvre les blocs des objets de cette entrée du dictionnaire ; le nom d'une graine, comme `#cropWheat`, atteint la culture qu'elle plante. `tooltip` affiche la vitesse sur une graine, une pousse ou l'objet d'une culture : `here` donne celle de l'environnement où se trouve celui qui le tient, `year` ajoute une ligne par saison de la dimension, et `off`, la valeur par défaut, n'affiche rien. `waiver` relève la vitesse des plantes qui ont au-dessus d'elles un bloc listé, comme du verre sur une culture d'hiver : tant qu'un des `blocks` se trouve à `within` blocs ou moins juste au-dessus de la plante, elle pousse à `scale` au lieu de la vitesse de l'environnement, pour les `kinds` indiqués. Avec `clear`, aucun bloc entre la plante et le bloc listé ne doit être totalement opaque : un toit de dalles de pierre entre les deux met fin à la dérogation. Les animaux et la reproduction n'utilisent jamais `byBlock` ni `waiver`.

`water` fait que les plantes qu'il couvre ont besoin d'un fluide listé à proximité. Sans `blocks`, il couvre chaque bloc de culture et de tige, y compris les cultures des packs, et chaque bloc de pousse, y compris les pousses des packs ; le cactus, la canne à sucre, la verrue du Nether, le chorus, le cacaoyer et les plantes des autres mods ne sont couverts que si `blocks` les nomme, et `except` retire des blocs. Une plante compte comme arrosée quand un bloc de l'un des `fluids` se trouve à `within` blocs sur le côté et à `height` couches au-dessus ou au-dessous d'elle, trouvé par nom de fluide Forge, donc `mymod:molten` cherche le fluide `molten` ; l'eau qui coule compte comme sa source, et `flowing: false` ne compte que les blocs source. `shape` vaut `box` ou `diamond`. Tant qu'aucune eau n'est trouvée, la vitesse de la plante, donnée par l'environnement, `byBlock` ou `waiver`, est multipliée par `scale` : `0`, la valeur par défaut, l'arrête, et `0.25` la fait pousser au quart de sa vitesse. `farmland` compte la terre labourée hydratée sous la plante comme de l'eau, et `rain` compte la pluie qui tombe sur la plante ; avec `waiver` à `true`, une plante couverte par la dérogation `waiver` de l'environnement n'a pas besoin d'eau. Avec `bonemeal` à `true`, la poudre d'os sur une plante couverte sans eau est refusée et n'est pas consommée. Avec `breaks` à `true`, une plante couverte sans eau se détache et laisse tomber son butin la prochaine fois que le jeu la choisit pour pousser, au lieu de seulement ne pas pousser. Les plantes dans des chunks non chargés ne sont jamais retenues ni cassées. RDPL ne rend jamais les cultures vanilla gorgées d'eau, donc une plante posée dans l'eau ne compte pas. Les pousses de Dynamic Trees poussent avec leur propre code : `water` ne change jamais leur croissance et ne les casse jamais ; une pousse listée dans `blocks` n'est touchée que par `bonemeal`. Avec `tooltip` à `true`, une graine ou une pousse tenue en main indique si de l'eau est trouvée là où se tient celui qui la porte.

Dans `growth`, `sneak` fait pousser les plantes autour du joueur lorsqu'il s'accroupit. Chaque fois qu'un joueur commence à s'accroupir au sol, chaque plante située à moins de `radius` blocs sur les côtés et à `height` blocs au-dessus ou en dessous a `chance` de pousser, jusqu'à `most` plantes, les plus proches d'abord. Avec `mode` `bonemeal`, une plante pousse comme si on lui avait donné de la poudre d'os, quelle que soit la lumière ; avec `tick`, elle reçoit `ticks` ticks aléatoires (un par défaut), qui suivent toujours la lumière et les autres règles de croissance et la font généralement moins avancer. Avec `mode` `auto`, une plante qui accepte la poudre d'os pousse ainsi, et toute autre plante qui reçoit des ticks aléatoires (canne à sucre, cactus, une tige mûre) reçoit `ticks` ticks aléatoires, jusqu'à 16, ce qui est aussi le nombre de ticks aléatoires que donne le mode `tick`. Sans `blocks`, les plantes sont les cultures, les tiges, les cacaoyers, les verrues du Nether et les pousses (celles de Dynamic Trees comprises) ; `blocks` remplace cette liste par une liste d'ids de bloc ou de `#name` (un nom de dictionnaire de minerais comme `#treeSapling`), et `except` liste les blocs qui ne poussent jamais, même lorsque `blocks` ou la liste par défaut les prendraient. Une plante dont la vitesse de croissance dans cet environnement est `0`, par `crops`, `saplings`, `byBlock` ou une `waiver`, ne pousse pas lors d'un accroupissement ; les autres vitesses ne le changent pas. `hunger` fait coûter à chaque accroupissement ayant fait pousser quelque chose ce nombre de points de nourriture, retirés directement du niveau de nourriture, et un accroupissement est ignoré tant que le niveau de nourriture du joueur est inférieur ; les joueurs en créatif ne paient rien. `cooldown` est le nombre minimal de ticks entre deux accroupissements d'un même joueur qui comptent, donc maintenir la touche ou la taper vite ne fait pousser rien de plus. `particles` affiche les étincelles de poudre d'os sur chaque plante qui a poussé, `sound` ajoute un son d'herbe (1.12.2 n'a pas de son de poudre d'os), et `gameModes` limite les modes de jeu qui comptent ; les spectateurs ne comptent jamais. `items` ne fait compter un accroupissement que lorsque le joueur tient un objet correspondant dans une main, `equipment` seulement lorsque chaque slot listé contient un objet correspondant, et `enchantment` exige en plus que chacun de ces objets porte cet enchantement ; `damage` retire autant de durabilité à chacun de ces objets pour chaque plante qui a poussé, et les objets d'un joueur en créatif n'en perdent aucun. `grass` permet à un joueur qui tient un bloc d'herbe dans la main secondaire de transformer en herbe la terre à portée, avec `chance`. `toggle` permet à chaque joueur d'activer et de désactiver l'effet pour lui-même avec `/rdplserver sneak off` et `/rdplserver sneak on` (sans mot, la commande bascule) ; le choix est mémorisé, et la commande ne signale que l'effet est désactivé là où `toggle` n'est pas `true`. `radius` peut atteindre 16, et une zone plus grande coûte davantage, donc `most` limite toujours le nombre de plantes qui poussent par accroupissement. Cela ne fonctionne que sur un serveur ou un serveur intégré, et un faux joueur (une machine qui agit comme un joueur) ne compte jamais.

Un environnement peut aussi porter un bloc `mobs`, qui modifie les mobs de la dimension tant que l'environnement est actif, par exemple pour un événement comme une lune de sang. `entities` désigne les mobs modifiés par id, ou par catégorie avec `#monster`, `#creature`, `#ambient`, `#water_creature` ou `#skeleton`, et couvre tous les monstres si on l'omet. `except` désigne des mobs que le bloc laisse tranquilles, sous la même forme, et seul un mob couvert par `entities` est affecté par lui. `fireImmune` réglé sur `true` empêche les mobs de brûler, par le soleil, le feu ou la lave, tant que l'environnement est actif. `mobs` peut aussi être une liste de tels objets, chacun avec ses propres `entities` ; un mob prend le premier objet de la liste qui le couvre. `health`, `damage` et `speed` multiplient la santé maximale du mob, ses dégâts d'attaque au corps à corps et sa vitesse de marche ; la santé actuelle du mob suit son maximum. `equipment` donne à chaque mob un objet dans un emplacement qu'il a vide, avec la probabilité qu'il le lâche à sa mort. L'environnement que prend un mob est décidé là où il se trouve quand il apparaît ou se charge, puis de nouveau pour chaque mob chargé à chaque changement d'environnement ; `biomes` et les chevauchements fonctionnent comme pour le ciel. Un mob garde la modification tant que cet environnement reste actif, y compris après un redémarrage. Quand l'environnement est désactivé, sa santé, ses dégâts et sa vitesse reviennent à la normale, et l'équipement donné par l'environnement disparaît si le mob le tient encore. `effects` donne à chaque mob des effets de potion tant que l'environnement est actif, chacun avec un identifiant `potion` et un `amplifier` (0 correspond au niveau I), sans particules ; un mob qui a déjà cette potion garde la sienne, et les mobs morts-vivants ne reçoivent ni régénération ni poison. Ils disparaissent quand l'environnement est désactivé. `effectPool` fonctionne comme `effects`, mais chaque mob reçoit au plus un effet, tiré au hasard dans la liste, et son `chance` décide si le mob en reçoit un. Avec `vanish` réglé sur `true`, les mobs disparaissent sans butin quand l'environnement est désactivé, ou quand l'un d'eux se charge après la fin de l'environnement, comme le ferait une disparition : un mob qui ne disparaît jamais, comme un mob nommé avec une étiquette ou un mob qui a ramassé un objet, reste et revient à la normale à la place. `targets` liste des identifiants d'entités que les mobs chassent tant que l'environnement est actif, `minecraft:player` compris, si bien qu'un loup avec `"targets": ["minecraft:player"]` s'en prend aux joueurs et a les yeux rouges. Seul un mob qui marche et qui a une attaque propre, comme un loup, une araignée ou un zombie, agit sur cette cible, et un mob apprivoisé ne le fait jamais. Quand l'environnement est désactivé, le mob abandonne la chasse, et un loup se calme. Les flèches, les boules de feu et les explosions gardent leurs dégâts, et les joueurs ne sont jamais modifiés.

Un environnement peut aussi porter un bloc `loot`, qui remplace une table de butin par une autre tant que l'environnement est actif : butin des mobs, pêche, récompenses de progrès, ainsi que les coffres et wagonnets-coffres que génère un monde. Un coffre se remplit la première fois qu'il est ouvert, donc c'est l'environnement actif à ce moment qui décide de son contenu. Une table associée à `minecraft:empty` ne laisse rien tomber. Un bloc `trades` énumère des échanges sous la forme de [Échanges](04-crafting-loot-and-trade.md#échanges) ; un villageois dont la profession y figure propose ces échanges, jusqu'à son niveau, à la place des siens tant que l'environnement est actif, et retrouve les siens quand il est désactivé. Chaque villageois garde les deux : les échanges effectués, les offres épuisées et les réapprovisionnements reprennent là où ils en étaient quand l'environnement revient, même après un redémarrage. Il faut prévoir des échanges de niveau 1 pour chaque profession listée, sinon un nouveau villageois de cette profession n'a rien à proposer. Les marchands ambulants ne sont jamais modifiés. Avec `biomes` et les chevauchements, comme pour le ciel.

Un environnement peut aussi porter un bloc `rules`, qui change le fonctionnement du monde tant qu'il est actif. `dayLength` étire le jour comme le fait [`time.dayLength`](#le-bloc-time), `weather` maintient la météo sur `clear`, `rain` ou `thunder`, et `weatherSpeed` fait venir et partir la météo de la dimension plus vite ou plus lentement, `0` la laissant telle quelle ; `thunderSpeed` fait de même pour le calme entre les orages seulement, si bien que `2` fait arriver les orages environ deux fois plus souvent et que `0` n'en laisse aucun commencer, tandis qu'un orage déjà en cours va à son terme. Placez-le dans l'environnement de chaque saison pour donner à chacune son propre orage : un environnement de saison qui couvre toute la dimension le fixe pour cette saison, alors qu'un environnement limité par `biomes` ne peut pas le porter ; sans `weather.cycle`, il accélère la météo de l'Overworld, que les autres dimensions partagent. `difficulty` remplace ici la difficulté du monde, avant `worldDifficulty`, et `localDifficulty` fixe la difficulté locale, de `0` à `6.75`, qui décide de la fréquence à laquelle les mobs apparaissent avec une armure ou ramassent des objets. Avec `sleep` à `false`, personne ne peut dormir et ceux qui dorment se réveillent ; `wakeAt` fixe l'heure de la journée à laquelle se termine une nuit de sommeil, et ne déplace l'horloge que dans l'Overworld, comme le fait le saut de vanilla. `daylight` règle l'éclat du soleil tel que le serveur le considère, de `0` à `1` : à `0`, le serveur traite le jour comme la nuit, si bien que les morts-vivants cessent de brûler, que les monstres apparaissent en surface, que les lits peuvent être utilisés et que les capteurs de lumière du jour tombent à leur sortie nocturne. Mettez `sleep` à `false` dans le même `rules` pour garder les lits fermés. Le ciel que voient les joueurs ne change pas ; assombrissez-le avec les clés `sky` de l'environnement. `sleep`, `localDifficulty` et `snow` suivent `biomes` et les chevauchements, comme pour le ciel ; les autres clés couvrent toute la dimension, donc un environnement avec `biomes` qui en donne une est consigné dans le journal et la clé ignorée. Un `weather` à `rain` ou `thunder` dans une dimension dont `precipitation` vaut `false` est lui aussi consigné et ignoré. Désactiver l'environnement rétablit tout d'un coup ; la météo revient en fondu en quelques secondes.

Dans `rules`, `snow` décide où la neige s'accumule et où l'eau gèle tant que l'environnement est actif. `place` et `freeze` prennent chacun une de quatre valeurs. `default` conserve le `weather.snow` ou le `weather.freeze` de la dimension et le test de biome froid de vanilla. `biome` conserve le test de biome froid, mais ignore un `false` dans le bloc `weather` de la dimension. `any` laisse tout biome recevoir neige ou glace, quelle que soit sa température, et ignore aussi ce `false`. `never` l'interdit. `chill` abaisse de autant la température de chaque biome pour la neige et la glace, après que la hauteur l'a abaissée comme dans vanilla, si bien qu'un biome moddé neige en hiver sans être listé. Vanilla neige sous 0.15 : les plaines sont à 0.8, une forêt à 0.7, une taïga à 0.25, donc un `chill` de 0.7 fait neiger dans les plaines, alors que 0.5 ne fait neiger que sur les hauteurs. La neige tombe alors à la place de la pluie. Un `chill` important fait aussi neiger dans les déserts et les autres biomes secs. La neige ne s'accumule que pendant la pluie, et l'eau gèle aussi par temps clair, comme dans vanilla ; le ciel dégagé, une lumière de bloc inférieure à 10 et un sol où la neige peut reposer restent nécessaires. Avec `whenDry`, la neige s'accumule aussi sans pluie, autour de chaque joueur, dans la zone où le jeu fait évoluer les blocs, à peu près au rythme auquel la pluie la poserait. `melt: always` fait fondre les blocs de `meltBlocks` au sommet de chaque colonne dans cette même zone, quels que soient la lumière ou le biome. Une couche de neige perd une couche à la fois, et la glace devient de l'eau, ou disparaît là où `waterVaporizes` de la dimension vaut `true`. Tout autre bloc de la liste, comme `minecraft:snow`, est retiré. Avec `meltArea: loaded`, la fonte couvre chaque chunk chargé de la dimension, avec ou sans joueur à proximité, au lieu de la zone autour des joueurs ; elle ne fait jamais fondre une colonne voisine d'un chunk non chargé. `meltChance` fixe la vitesse de fonte d'une colonne : à `1`, à peu près aussi souvent que la pluie y ajouterait une couche, jusqu'à `16` pour seize fois plus, et la valeur par défaut est seize fois plus lente. Avec `melt: always`, `whenDry` ne fait rien. Rien n'est sauvegardé : quand l'environnement s'éteint, la fonte s'arrête là où elle en est, et ce qui a déjà fondu ou s'est déposé reste en place.

Un environnement peut aussi porter une liste `skyEvents`, qui remplace les [événements du ciel](#événements-du-ciel) de la dimension tant que l'environnement est actif ; une liste vide les désactive.

Un environnement peut aussi porter un bloc `raids`, qui modifie les [raids](08-game-modes.md#raids) de la dimension tant qu'il est actif. Avec `every`, chaque joueur tient le compte des ticks passés là où l'environnement est actif. Quand il atteint `every`, l'un des raids nommés dans `start` commence chez lui, comme s'il portait son `omen` : dans le village où il se trouve, ou autour de lui si le raid a `anywhere`. Si le raid ne peut pas commencer à cet endroit, le compte reste plein et l'horloge réessaie chaque seconde. Tout raid qui commence remet le compte à 0 pour chaque joueur à moins de son `reach`, de sorte que `every` est le délai minimal entre deux raids. `waves` et `points` multiplient le nombre de vagues et les points de chaque raid qui commence sous l'environnement, y compris ceux de l'`omen` et de `/rdplserver raid`. Les deux sont arrondis, et un raid a toujours au moins une vague ; au-delà de la fin de la liste propre au raid, sa dernière vague revient. Un raid garde les vagues et les points avec lesquels il a commencé, même si l'environnement s'éteint, et ils sont sauvegardés avec lui. Avec `biomes`, l'horloge se juge là où se tient le joueur, et les vagues et les points au centre du raid. Quand plusieurs environnements se chevauchent, le dernier activé décide. Le compte se met en pause partout où aucun environnement ne donne `every`, et il est sauvegardé avec le joueur, un compte par dimension.

| Clé                                                    | Requis        | Valeur                                       | Défaut                                      | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ------------------------------------------------------ | ------------- | -------------------------------------------- | ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `environments.<name>`                                  | non           | objet                                        | aucun                                       | Un environnement. Son nom est un seul mot, tout sauf `default`                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.biomes`                           | non           | liste de noms de biomes                      | tous les biomes                             | Des noms de biomes comme `minecraft:desert`, ou `#TYPE` pour un type de biome Forge comme `#SNOWY`. L'environnement ne couvre alors que ces biomes                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.layered`                          | non           | true ou false                                | `false`                                     | `true` : activé, l'environnement ne prend pas la place de la saison ou d'un autre environnement de toute la dimension, il se pose par-dessus. Une clé qu'il omet, qu'elle soit de `sky` ou `ambience`, de `growth` ou `spawning`, ou un bloc entier `mobs`, `loot`, `trades` ou `raids`, garde la valeur de l'environnement inférieur. Il couvre toute la dimension ou ses `biomes`. Les `rules` d'un tel environnement suivent les règles de celui qui a `biomes` |
| `environments.<name>.fade`                             | non           | nombre entier de ticks, 0 à 1200             | `0`                                         | Ticks que met le ciel à apparaître quand l'environnement s'active, et à s'estomper quand il se désactive (un environnement superposé ou de biome le fait quand le joueur le voit commencer ou finir). La densité et la couleur du brouillard et la couleur du soleil sont progressives ; toute autre clé du ciel change d'un coup. `0` change tout d'un coup                                                                                                       |
| `environments.<name>.sky`                              | non           | objet                                        | aucun                                       | Des clés du [bloc `sky`](#le-bloc-sky), sauf celles que le monde fixe une fois au chargement : `hasSkyLight`, `surfaceWorld`, `respawn`, `respawnDimension`, `spawning`, `nether`, `beds`, `waterVaporizes`, `groundLevel`, `movementFactor`, `fixedTime` et `ambientLight`                                                                                                                                                                                        |
| `environments.<name>.ambience`                         | non           | objet                                        | aucun                                       | Des clés du [bloc `ambience`](#le-bloc-ambience)                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.time.windows`                     | non           | liste d'objets                               | aucun                                       | Des [fenêtres horaires](#le-bloc-time) ajoutées avant celles de la dimension. Aucune autre clé `time` ne peut être donnée ici                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.spawning`                         | non           | objet                                        | aucun                                       | Les clés de taux et de plafond de [Apparition](09-control-2.md#apparition), plus `weights` et `minDistance`                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.spawning.weights`                 | non           | objet d'id d'entité vers multiplicateur      | aucun                                       | Met à l'échelle le poids de ce mob dans chaque liste d'apparition où il figure ; `0` l'empêche d'apparaître naturellement                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.spawning.minDistance`             | non           | nombre de 0 à 128                            | 24, comme dans vanilla                      | La distance minimale, en blocs, à laquelle un mob apparu par le monde peut se trouver d'un joueur                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth`                           | non           | objet                                        | aucun                                       | Vitesses pour `crops`, `saplings`, `mushrooms`, `grass`, `animals` et `breeding`                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.crops`                     | non           | nombre de 0 à 100                            | `1`                                         | Vitesse de croissance des cultures ; `0` l'arrête                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.saplings`                  | non           | nombre de 0 à 100                            | `1`                                         | Vitesse de croissance des pousses ; `0` l'arrête                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.mushrooms`                 | non           | nombre de 0 à 100                            | `1`                                         | Vitesse de propagation des petits champignons ; `0` l'arrête                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.grass`                     | non           | nombre de 0 à 100                            | `1`                                         | Vitesse à laquelle les blocs d'herbe se propagent sur la terre ; `0` l'arrête. L'herbe dans le noir se transforme toujours en terre. Les hautes herbes n'ont pas de croissance propre : elles ne se propagent que par la poudre d'os, donc `grass` les couvre                                                                                                                                                                                                      |
| `environments.<name>.growth.animals`                   | non           | nombre de 0 à 100                            | `1`                                         | Vitesse à laquelle les petits grandissent ; `0` les garde petits                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.breeding`                  | non           | nombre de 0 à 100                            | `1`                                         | Vitesse à laquelle l'attente après la reproduction se termine ; `0` arrête la reproduction                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.byBlock`                   | non           | objet d'id de bloc ou `#nom` vers un nombre  | aucun                                       | Vitesse d'un bloc de culture ou de pousse, ou d'un groupe, à la place de `crops` ou `saplings`. Un id de bloc l'emporte sur un `#nom` ; entre deux `#nom`, le premier écrit gagne ; un `#nom` est un nom du dictionnaire de minerais                                                                                                                                                                                                                               |
| `environments.<name>.growth.tooltip`                   | non           | `"off"`, `"here"`, `"year"`                  | `"off"`                                     | Affiche la vitesse sur les graines, les pousses et les objets de culture : `here` pour l'environnement où se trouve celui qui le tient, `year` ajoute une ligne par saison                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.waiver`                    | non           | objet                                        | aucun                                       | Remplace la vitesse de croissance d'une plante tant qu'un bloc listé se trouve au-dessus                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.waiver.blocks`             | avec `waiver` | liste d'ids de bloc ou de `#nom`             | aucun                                       | Les blocs qui comptent                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.waiver.within`             | non           | nombre entier de 1 à 64                      | `8`                                         | Combien de blocs au-dessus de la plante sont examinés                                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.waiver.scale`              | non           | nombre de 0 à 100                            | `1`                                         | La vitesse utilisée à la place tant que la dérogation s'applique                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.waiver.kinds`              | non           | liste de `crops`, `saplings`                 | les deux                                    | Les types que couvre la dérogation                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.waiver.clear`              | non           | `true` ou `false`                            | `false`                                     | `true` exige qu'aucun bloc entre la plante et le bloc listé ne soit totalement opaque ; `false` compte le bloc quoi qu'il y ait entre les deux                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.sneak`                     | non           | objet                                        | aucun                                       | Accroupissement qui fait pousser les plantes voisines ; toutes les clés ci-dessous sont facultatives                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.chance`              | non           | nombre supérieur à 0, jusqu'à 1              | `0.25`                                      | Chance qu'une plante pousse à chaque accroupissement                                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.radius`              | non           | nombre entier de 1 à 16                      | `3`                                         | Blocs de chaque côté du joueur                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.sneak.height`              | non           | nombre entier de 0 à 2                       | `1`                                         | Blocs au-dessus et en dessous des pieds du joueur                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.blocks`              | non           | liste d'ids de bloc ou de `#name`            | cultures et pousses                         | Les plantes qui poussent (`#name` est un nom de dictionnaire de minerais)                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.except`              | non           | liste d'ids de bloc ou de `#name`            | aucun                                       | Blocs qui ne poussent jamais                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.mode`                | non           | `"bonemeal"`, `"tick"`, `"auto"`             | `"bonemeal"`                                | Poudre d'os, ticks aléatoires, ou poudre d'os là où elle fonctionne et ticks aléatoires ailleurs                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.ticks`               | non           | nombre entier de 1 à 16                      | `1`                                         | Ticks aléatoires par plante dans les modes `tick` et `auto`                                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.hunger`              | non           | nombre de 0 à 20                             | `0`                                         | Points de nourriture coûtés par un accroupissement qui a fait pousser quelque chose ; en dessous, l'accroupissement est ignoré                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.sneak.cooldown`            | non           | nombre entier de 4 à 600                     | `10`                                        | Ticks entre deux accroupissements qui comptent                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.sneak.most`                | non           | nombre entier de 1 à 256                     | `64`                                        | Nombre maximal de plantes poussées par accroupissement                                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.particles`           | non           | `true` ou `false`                            | `true`                                      | `true` : étincelles de poudre d'os sur les plantes poussées. `false` : aucune étincelle                                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.sneak.sound`               | non           | `true` ou `false`                            | `false`                                     | `true` : son d'herbe sur les plantes poussées (1.12.2 n'a pas de son de poudre d'os). `false` : aucun son                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.gameModes`           | non           | liste de `survival`, `creative`, `adventure` | les trois                                   | Modes de jeu dont l'accroupissement compte                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.sneak.items`               | non           | liste d'ids d'objet ou de `#name`            | aucun                                       | L'accroupissement ne compte que si un objet correspondant est tenu dans une main (`#name` est un nom de dictionnaire de minerais)                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.equipment`           | non           | objet de slot vers id d'objet ou `#name`     | aucun                                       | Chaque slot listé (`head`, `chest`, `legs`, `feet`, `mainhand`, `offhand`) doit porter un objet correspondant                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.enchantment`         | non           | id d'enchantement                            | aucun                                       | Chaque objet correspondant doit porter cet enchantement                                                                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.sneak.damage`              | non           | nombre entier de 0 à 64                      | `0`                                         | Durabilité retirée à chaque objet correspondant par plante poussée                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.grass`               | non           | `true` ou `false`                            | `false`                                     | `true` : avec un bloc d'herbe dans la main secondaire, la terre à portée devient de l'herbe. `false` : elle ne le fait pas                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.sneak.toggle`              | non           | `true` ou `false`                            | `false`                                     | `true` : les joueurs peuvent activer ou désactiver l'effet pour eux-mêmes avec `/rdplserver sneak`. `false` : ils ne peuvent pas le changer                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.water`                     | non           | objet                                        | aucun                                       | Fait que les cultures et les pousses ont besoin d'un fluide listé à proximité ; sans lui, rien ne change                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.water.within`              | non           | nombre entier de 1 à 16                      | `4`                                         | Combien de blocs sur le côté le fluide est cherché                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.water.fluids`              | non           | liste d'ids de fluide                        | `["minecraft:water"]`                       | Les fluides qui comptent, par nom de fluide Forge ; l'eau qui coule compte comme sa source. Sans fluide utilisable, on revient à l'eau                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.water.kinds`               | non           | liste de `crops`, `saplings`                 | les deux                                    | Les types qui ont besoin d'eau                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.water.blocks`              | non           | liste d'ids de bloc ou de `#nom`             | cultures, tiges et pousses                  | Si donnée, seuls ces blocs ont besoin d'eau, à la place des cultures, tiges et pousses habituelles                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.water.except`              | non           | liste d'ids de bloc ou de `#nom`             | aucun                                       | Blocs qui n'ont jamais besoin d'eau                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.scale`               | non           | nombre de 0 à 1                              | `0`                                         | Multiplie la vitesse tant qu'aucune eau n'est trouvée ; `0` arrête la croissance                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.water.flowing`             | non           | `true` ou `false`                            | `true`                                      | `true` : les blocs qui coulent du fluide comptent aussi. `false` : seuls les blocs source du fluide comptent                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.water.height`              | non           | nombre entier de 0 à 4                       | `1`                                         | Nombre de couches au-dessus et au-dessous de la plante qui sont cherchées                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.shape`               | non           | `"box"`, `"diamond"`                         | `"box"`                                     | `box` cherche dans un carré autour de la plante, `diamond` dans un losange                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.water.farmland`            | non           | `true` ou `false`                            | `false`                                     | `true` compte la terre labourée hydratée sous la plante comme de l'eau, quand l'eau fait partie des `fluids`. `false` : la terre labourée hydratée ne compte pas                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.water.rain`                | non           | `true` ou `false`                            | `false`                                     | `true` compte la pluie qui tombe sur la plante comme de l'eau. `false` : la pluie ne compte pas                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.water.bonemeal`            | non           | `true` ou `false`                            | `false`                                     | `true` refuse la poudre d'os sur une plante couverte sans eau, et la poudre n'est pas consommée. `false` : la poudre d'os est utilisée comme d'habitude                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.water.waiver`              | non           | `true` ou `false`                            | `false`                                     | `true` lève le besoin d'eau tant que la dérogation `waiver` de l'environnement s'applique à la plante. `false` : le besoin d'eau reste en place                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.water.breaks`              | non           | `true` ou `false`                            | `false`                                     | `true` fait se détacher une plante couverte sans eau, avec son butin, quand le jeu la choisit pour pousser. `false` : une plante couverte sans eau est laissée tranquille                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs`                             | non           | objet ou liste d'objets                      | aucun                                       | Modifie les mobs tant que l'environnement est actif                                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.entities`                    | non           | liste d'ids d'entités ou de catégories       | `["#monster"]`                              | Ids comme `minecraft:zombie`, ou `#monster`, `#creature`, `#ambient`, `#water_creature` ou `#skeleton`                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.mobs.except`                      | non           | liste d'ids d'entités ou de catégories       | aucun                                       | Mobs que le bloc ne modifie pas, même si `entities` les couvre                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.mobs.fireImmune`                  | non           | `true` ou `false`                            | `false`                                     | `true` : les mobs ne prennent pas feu tant que l'environnement est actif                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs.health`                      | non           | nombre supérieur à 0                         | `1`                                         | Multiplie la santé maximale                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.mobs.damage`                      | non           | nombre à partir de 0                         | `1`                                         | Multiplie les dégâts d'attaque au corps à corps                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.speed`                       | non           | nombre à partir de 0                         | `1`                                         | Multiplie la vitesse de marche ; `0` immobilise le mob                                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.mobs.equipment`                   | non           | objet d'emplacement vers objet               | aucun                                       | Emplacements `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet` ; seul un emplacement vide est rempli                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.equipment.<slot>.item`       | oui           | id d'objet                                   | aucun                                       | L'objet donné                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.mobs.equipment.<slot>.dropChance` | non           | nombre de 0 à 1                              | `0.085`                                     | Probabilité que l'objet tombe à la mort du mob                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.mobs.effects`                     | non           | liste d'objets                               | aucun                                       | Effets de potion que portent les mobs tant que l'environnement est actif                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs.effects[].potion`            | oui           | id de potion                                 | aucun                                       | L'effet, comme `minecraft:resistance`                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.effects[].amplifier`         | non           | nombre entier de 0 à 255                     | `0`                                         | Le niveau de l'effet moins un                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.mobs.effectPool`                  | non           | objet                                        | aucun                                       | Donne à chaque mob au plus un effet tiré au hasard dans `effects`, une fois, quand l'environnement l'atteint pour la première fois ; comme `effects`, il dure aussi longtemps que l'environnement, et un mob qui a déjà cette potion garde la sienne                                                                                                                                                                                                               |
| `environments.<name>.mobs.effectPool.chance`           | non           | nombre 0 à 1                                 | `1`                                         | La chance qu'un mob reçoive un effet de la réserve. `0.45` laisse 55 pour cent des mobs sans effet                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.mobs.effectPool.effects`          | oui           | liste d'objets                               | aucun                                       | La réserve. Chaque entrée prend `potion` (obligatoire), `amplifier` (0 à 255, défaut `0`) et `weight` (nombre entier à partir de 1, défaut `1`) ; une entrée est choisie en proportion de son poids                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.vanish`                      | non           | `true` ou `false`                            | `false`                                     | `true` : les mobs disparaissent à la fin de l'environnement, sauf ceux qui ne disparaissent jamais                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.mobs.targets`                     | non           | liste d'ids d'entités                        | aucun                                       | Mobs, ou `minecraft:player`, que les mobs chassent tant que l'environnement est actif                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.loot`                             | non           | objet d'id de table à id de table            | aucun                                       | Remplace chaque table nommée par celle indiquée tant que l'environnement est actif                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.trades`                           | non           | liste d'échanges                             | aucun                                       | Entrées comme dans [Échanges](04-crafting-loot-and-trade.md#échanges) ; les villageois d'une profession listée ne proposent que ceux-ci, jusqu'à leur niveau                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.trades[].profession`              | oui           | id de profession                             | aucun                                       | Avec `career`, `level`, `buy`, `buySecondary`, `sell` et `maxUses` comme dans [Échanges](04-crafting-loot-and-trade.md#échanges)                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules`                            | non           | objet                                        | aucun                                       | Règles du monde tant que l'environnement est actif                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.dayLength`                  | non           | entier supérieur à 0                         | propre                                      | Durée d'un jour, pour toute la dimension seulement                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.weather`                    | non           | `clear`, `rain`, `thunder`                   | aucun                                       | Fige la météo, pour toute la dimension seulement                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.weatherSpeed`               | non           | nombre de 0 à 100                            | `1`                                         | Vitesse de changement de la météo, pour toute la dimension seulement                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.rules.thunderSpeed`               | non           | nombre de 0 à 100                            | `1`                                         | Vitesse à laquelle le calme entre les orages s'épuise ; `0` n'en démarre aucun ; dimension entière seulement, donc par saison dans un environnement de saison sans `biomes`                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.difficulty`                 | non           | `peaceful`…`hard`                            | aucun                                       | Difficulté, pour toute la dimension seulement                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.localDifficulty`            | non           | nombre de 0 à 6.75                           | de vanilla                                  | Difficulté locale                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.sleep`                      | non           | booléen                                      | `true`                                      | `true` : les joueurs peuvent dormir. `false` : personne ne peut dormir                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.rules.wakeAt`                     | non           | entier de 0 à 23999                          | `0`                                         | Heure de la journée où le sommeil s'arrête, pour toute la dimension seulement                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.gameRules`                  | non           | objet de règle de jeu vers valeur            | aucun                                       | Règles de jeu tant que l'environnement est actif, dimension entière seulement ; une modification sauvegardée d'un op par `/gamerule` l'emporte                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.rules.daylight`                   | non           | nombre de 0 à 1                              | `1`                                         | Règle l'éclat du soleil tel que le serveur le juge ; `0` fait compter le jour comme la nuit pour les mobs, les lits et les capteurs, dimension entière seulement                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.rain`                       | non           | `default`, `never`, `always`                 | `default`                                   | Où il pleut tant que l'environnement est actif ; suit `biomes`. `never` : aucune pluie ne tombe ici. `always` : quand il pleut dans le monde, il pleut aussi ici, dans tous les biomes et jamais sous forme de neige. La météo elle-même ne change pas                                                                                                                                                                                                             |
| `environments.<name>.rules.snow`                       | non           | objet                                        | aucun                                       | Neige et glace tant que l'environnement est actif ; suit `biomes`                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.snow.place`                 | non           | `default`, `biome`, `any`, `never`           | `default`                                   | Où la neige s'accumule : selon la dimension, par le seul test de biome froid, dans chaque biome, ou nulle part                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.rules.snow.freeze`                | non           | `default`, `biome`, `any`, `never`           | `default`                                   | Idem pour l'eau qui gèle                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.snow.whenDry`               | non           | booléen                                      | `false`                                     | `true` : la neige s'accumule aussi sans pluie, autour des joueurs. `false` : elle ne s'accumule qu'avec la pluie                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.snow.melt`                  | non           | `never`, `always`, `warm`                    | `never`                                     | `always` fait fondre les `meltBlocks` autour des joueurs, quels que soient la lumière ou le biome. `warm` ne les fait fondre que là où la température, altitude et `chill` compris, est d'au moins 0.15, si bien que les hauts sommets gardent leur neige                                                                                                                                                                                                          |
| `environments.<name>.rules.snow.meltChance`            | non           | nombre supérieur à 0, jusqu'à 16             | `0.0625`                                    | Vitesse de fonte d'une colonne ; `1` correspond à la vitesse à laquelle la pluie pose la neige                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.rules.snow.meltArea`              | non           | `players`, `loaded`                          | `players`                                   | `players` fait fondre autour des joueurs ; `loaded` fait fondre dans chaque chunk chargé                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.snow.chill`                 | non           | nombre de 0 à 2.5                            | `0`                                         | Abaisse la température de chaque biome pour la neige et la glace, la hauteur comptée comme dans vanilla                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.snow.meltBlocks`            | non           | liste d'identifiants de blocs                | `["minecraft:snow_layer", "minecraft:ice"]` | Ce qui fond : une couche de neige perd une couche, la glace devient de l'eau (rien avec `waterVaporizes`), tout autre bloc est retiré                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.raids`                            | non           | objet                                        | aucun                                       | Modifie les raids : `every`, `start`, `waves` et `points`                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.raids.every`                      | non           | entier supérieur à 0                         | aucun                                       | Ticks qu'un joueur passe ici avant qu'un raid commence chez lui. Demande `start`                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.raids.start`                      | avec `every`  | id de raid ou liste d'ids                    | aucun                                       | Le raid que l'horloge lance, ou les raids parmi lesquels elle choisit au hasard                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.raids.waves`                      | non           | nombre supérieur à 0, jusqu'à 100            | `1`                                         | Multiplie le nombre de vagues qu'un raid envoie                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.raids.points`                     | non           | nombre de 0 à 100                            | `1`                                         | Multiplie les points qu'un raid gagné rapporte                                                                                                                                                                                                                                                                                                                                                                                                                     |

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
    "autumnlocal": { "biomes": ["plains"], "sky": { "grassTint": "#E0A040", "foliageTint": "#FF0000" } },
    "winter": { "growth": { "crops": 0.0 }, "sky": { "snowColor": "#D8E8FF" } }
  }
}
```

Les biomes peuvent suivre un cycle propre avec `tracks`, et `exclude` garde les saisons hors de certains biomes :

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", "autumn", "winter"],
    "tracks": [
      { "biomes": ["#SANDY", "#JUNGLE", "#MESA", "#SAVANNA"], "days": 4, "order": ["dry", "wet"] }
    ],
    "exclude": ["#OCEAN", "#RIVER", "#MUSHROOM"]
  },
  "environments": {
    "dry": { "growth": { "crops": 0.0, "byBlock": { "minecraft:wheat": 1.0, "minecraft:melon_stem": 1.0 } } },
    "wet": { "growth": { "crops": 1.5 } }
  }
}
```

Chaque entrée de `order` nomme un environnement, ou une liste de noms à basculer ensemble, et les entrées se succèdent, chacune pendant `days` jours, avant que le cycle recommence. Une liste ne peut contenir qu'un seul environnement qui couvre toute la dimension ; les autres demandent `biomes`, comme `autumnlocal` ci-dessus. Le bloc `environments` doit se trouver dans le même fichier de dimension.

`start` est un nombre entier de jours, `0` par défaut, dont le cycle est décalé vers l'avant : avec `"start": 2` et `"days": 2`, le jour 0 du monde se trouve déjà dans la deuxième entrée de `order`, et la progression de l'année se décale avec lui. Un nombre négatif le décale vers l'arrière.

```json
{
  "seasons": { "days": 2, "start": 2, "order": ["spring", "summer"] }
}
```

`clock` choisit sur quoi les saisons comptent les jours. `worldTime`, par défaut, est l'horloge de l'Overworld : une commande ou un lit qui déplace l'heure déplace aussi la saison. `totalTime` compte les ticks qu'a parcourus le monde, que `/time set` et le sommeil ne modifient jamais. `ownDay` compte les jours avec un compteur propre que RDPL sauvegarde avec le monde, un par dimension : il avance d'un à chaque fois que le jour de l'Overworld bascule, et un saut de `/time set` ou `/time add` sur plusieurs jours ne le déplace pas, tandis qu'une nuit dormie compte pour un jour. Un monde qui n'a pas encore de compteur le démarre au jour courant.

```json
{
  "seasons": { "days": 2, "clock": "ownDay", "order": ["spring", "summer", "autumn", "winter"] }
}
```

Un jour dure 24000 ticks de l'horloge de l'Overworld, le même jour que compte le déclencheur de carte `day`, quelle que soit la dimension qui a des saisons. Le jour 0 commence la première saison. Le serveur vérifie une fois par seconde, que la dimension soit chargée ou non : quand la saison change, il désactive les environnements de la précédente et active ceux de la suivante, puis écrit `Dimension X enters the season 'name' on day N` dans le journal, avec le premier nom de l'entrée. Il ne touche que les noms listés dans `order`.

Avec l'horloge par défaut, une commande ou un lit qui déplace l'heure déplace aussi la saison, et un monde se charge dans la saison à laquelle appartient son jour. Avec `ownDay`, la saison est celle qu'indique le compteur sauvegardé, et un monde se charge dedans. Un environnement basculé à la main reste jusqu'au prochain changement de saison. Un environnement de biome se superpose aux réglages propres de la dimension, et non à la saison : il répète donc toute teinte qu'il veut conserver. `rules.weatherSpeed` n'agit que dans l'Overworld ou dans une dimension avec `weather.cycle`.

| Clé                       | Requis         | Valeur                                              | Défaut         | Rôle                                                                                                                                              |
| ------------------------- | -------------- | --------------------------------------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasons`                 | non            | objet                                               | aucun          | Active et désactive les environnements de la dimension selon un cycle annuel                                                                      |
| `seasons.days`            | avec `seasons` | entier supérieur à 0                                | aucun          | Nombre de jours que dure chaque saison                                                                                                            |
| `seasons.start`           | non            | nombre entier                                       | 0              | Jours dont le cycle est décalé vers l'avant ; négatif le décale vers l'arrière                                                                    |
| `seasons.clock`           | non            | `worldTime`, `totalTime`, `ownDay`                  | `worldTime`    | Sur quoi les saisons comptent les jours : le temps de l'Overworld, les ticks parcourus par le monde, ou un compteur de jours propre et sauvegardé |
| `seasons.order`           | avec `seasons` | liste de noms d'environnements ou de listes de noms | aucun          | Les saisons à tour de rôle. Une entrée qui est une liste bascule ses environnements ensemble                                                      |
| `seasons.tracks`          | non            | liste d'objets                                      | aucun          | Biomes avec un cycle propre, à la place de `order`                                                                                                |
| `seasons.tracks[].biomes` | avec une piste | liste de noms de biome                              | aucun          | Noms de biome comme `minecraft:desert`, ou `#TYPE` pour un type de biome Forge. La piste ne couvre que ces biomes                                 |
| `seasons.tracks[].days`   | non            | nombre entier supérieur à 0                         | `seasons.days` | Jours que dure chaque saison de la piste                                                                                                          |
| `seasons.tracks[].order`  | avec une piste | liste de noms d'environnement, ou de listes de noms | aucun          | Les saisons de la piste, à tour de rôle. Chaque nom est un environnement sans `biomes` qu'aucun autre `order` ni aucune autre piste ne nomme      |
| `seasons.exclude`         | non            | liste de noms de biome                              | aucun          | Biomes où les saisons ne changent ni la vitesse de croissance ni la teinte de l'herbe, du feuillage et du bouleau                                 |
| `seasons.excludeRules`    | non            | booléen                                             | `false`        | `true` : les `rules`, `spawning` et `raids` d'une saison sont aussi écartés des biomes exclus. `false` : ils s'appliquent                         |

Une piste donne aux biomes qu'elle nomme un cycle propre, à la place de `order` principal : les entrées de la piste se relaient, chacune pendant les `days` de la piste, quoi que fasse le cycle principal, et un environnement de piste ne couvre que les biomes de la piste. Ses noms doivent être des environnements du même fichier de dimension sans `biomes` propres, et aucun nom ne peut figurer dans `order` principal ni dans une autre piste. Un environnement de piste ne laisse les autres blocs d'environnement de la dimension tranquilles que là où il n'en a pas lui-même : dans ses biomes, il remplace dans son ensemble le `growth`, le `rules`, le `sky` et le reste de la saison, si bien qu'un environnement de piste sans `rules` n'y apporte aucune neige saisonnière, et qu'un environnement avec `growth` limite les cultures aux plantes qu'il liste, comme le fait `byBlock` plus haut. Quand deux environnements couvrent le même biome, celui activé en dernier l'emporte, comme pour le ciel. Les pistes suivent la même horloge que `order` ; l'horloge de saison, le capteur, l'infobulle `year` et le réglage de carte `season` ne lisent que `order`.

`exclude` liste des biomes, par nom ou par `#TYPE` comme le fait `biomes`, où les environnements de saison ne s'appliquent ni à la croissance des plantes ni à la teinte de l'herbe, du feuillage et du bouleau : aucune vitesse de croissance venant d'une saison, qu'elle soit la sienne, celle d'une piste ou celle d'un environnement de biome, et la couleur de biome ordinaire. La teinte propre de la dimension et un environnement activé à la main s'appliquent encore, et le ciel suit la saison comme avant. Il en va de même pour les blocs `rules`, `spawning` et `raids` d'une saison, sauf si `excludeRules` vaut `true` : les biomes exclus n'en reçoivent alors aucun non plus. `exclude` l'emporte sur une piste qui nomme le même biome.

```json
{
  "seasons": { "days": 2, "order": ["spring", "winter"], "exclude": ["#OCEAN"], "excludeRules": true }
}
```

### Horloge des saisons

*objets*

Un objet doté de `seasonClock` est une horloge des saisons. Son modèle lit la saison par deux prédicats, et un clic droit indique à celui qui le tient la saison et le jour en cours.

`<namespace>/items/*.json`

```json
{
  "seasonClock": { "dimension": "rdpl:overworldlike", "message": true },
  "variants": {
    "clock": {
      "meta": 0,
      "maxSize": 1
    }
  }
}
```

Et son modèle, `assets/mypack/models/item/season_clock.json`, avec une image pour chacune de quatre saisons :

```json
{
  "parent": "item/generated",
  "textures": { "layer0": "mypack:items/clock_spring" },
  "overrides": [
    { "predicate": { "rdpl:year": 0.25 }, "model": "mypack:item/clock_summer" },
    { "predicate": { "rdpl:year": 0.5 }, "model": "mypack:item/clock_autumn" },
    { "predicate": { "rdpl:year": 0.75 }, "model": "mypack:item/clock_winter" }
  ]
}
```

| Clé                     | Requis | Valeur                               | Défaut                      | Rôle                                                                                                                           |
| ----------------------- | ------ | ------------------------------------ | --------------------------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `seasonClock`           | non    | `true` ou objet                      | aucun                       | Fait de l'objet une horloge des saisons. `true` lit la dimension où se trouve celui qui le tient                               |
| `seasonClock.dimension` | non    | nom d'enregistrement de la dimension | celle de celui qui le tient | Les saisons de quelle dimension l'horloge montre                                                                               |
| `seasonClock.message`   | non    | booléen                              | `true`                      | `true` : un clic droit indique à celui qui le tient la saison et le jour en cours. `false` : un clic droit ne lui indique rien |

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
    "dimension": "rdpl:overworldlike",
    "output": { "spring": 3, "summer": 6, "autumn": 9, "winter": 12 }
  },
  "variants": { "season_sensor": { "meta": 0, "hardness": 1.0, "resistance": 5 } }
}
```

Un capteur qui donne 15 en hiver et 0 dans toutes les autres saisons, l'un des quatre qu'un pack peut construire pour les quatre saisons :

```json
{ "seasonSensor": { "output": { "winter": 15 }, "others": 0 } }
```

Et son état de bloc, `assets/mypack/blockstates/season_sensor.json`, avec une entrée pour chaque puissance de 0 à 15 :

```json
{
  "variants": {
    "power=0": { "model": "mypack:season_sensor_0" },
    "power=1": { "model": "mypack:season_sensor_1" },
    "power=15": { "model": "mypack:season_sensor_15" }
  }
}
```

| Clé                      | Requis       | Valeur                                        | Défaut                              | Rôle                                                                                                                                                                     |
| ------------------------ | ------------ | --------------------------------------------- | ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `seasonSensor`           | avec ce type | objet                                         | aucun                               | Un bloc qui émet un signal de redstone selon la saison                                                                                                                   |
| `seasonSensor.dimension` | non          | nom d'enregistrement de la dimension          | celle du bloc lui-même              | Les saisons de quelle dimension il lit                                                                                                                                   |
| `seasonSensor.output`    | non          | objet, nom de saison vers puissance de 1 à 15 | répartition égale entre les saisons | La puissance de chaque saison. Une saison omise reçoit `others`, ou sans lui `(indice + 1) * 15 / nombre`, arrondi à l'inférieur : quatre saisons donnent 3, 7, 11 et 15 |
| `seasonSensor.others`    | non          | nombre de 0 à 15                              | répartition égale entre les saisons | La puissance de chaque saison que `output` omet. `0` fait un capteur actif seulement dans les saisons qu'il liste                                                        |

La puissance est l'état de bloc `power`, donc l'état de bloc doit avoir une variante pour chacune de ses 16 valeurs. Les noms de variante sont exactement `power=0` à `power=15` : le bloc n'a aucune autre propriété, donc il n'y a aucune partie `blocks=` ni `variant=`. Une dimension sans saisons la laisse à 0. Une saison de `output` est nommée d'après le premier environnement de son entrée dans `order`.

## Corps célestes de Galacticraft

*le monde*

`<namespace>/celestial/*.json` et le bloc `galacticraft` de `<namespace>/dimensions/*.json`

Avec Galacticraft installé, un pack peut placer ses propres systèmes stellaires, planètes, lunes, ceintures d'astéroïdes et stations spatiales sur la carte stellaire de Galacticraft, et faire d'une dimension de pack un lieu où une fusée peut se rendre. Sans Galacticraft, tout cela est ignoré : les fichiers `celestial/` ne sont pas lus et une dimension avec un bloc `galacticraft` n'est pas enregistrée, et le journal le signale.

Le nom d'un corps sur la carte provient du fichier de langue du pack, sous la clé que Galacticraft utilise : `solarsystem.<name>`, `star.<name>`, `planet.<name>`, `moon.<name>` ou, pour une station, `satellite.<name>`. Un sous-système prend `planet.<name>`, et une ceinture d'astéroïdes prend `planet.<name>` autour d'une étoile et `moon.<name>` autour d'une planète, d'un sous-système ou d'une lune. Une galaxie prend `galaxy.<name>`, affiché dans la liste des galaxies et au-dessus de ses systèmes.

### Systèmes stellaires et corps visibles uniquement sur la carte

*corps célestes de Galacticraft*

`<namespace>/celestial/*.json`

Un fichier de ce dossier est un système stellaire, un sous-système, ou une planète ou une lune qui figure sur la carte sans lieu où atterrir.

```json
{
  "kind": "system",
  "name": "ember",
  "galaxy": "milky_way",
  "galaxyImage": "mypack:textures/gui/ember_galaxy.png",
  "requires": ["mypack"],
  "mapPosition": [0.9, -0.5],
  "star": {
    "name": "ember",
    "icon": "galacticraftcore:textures/gui/celestialbodies/sun.png",
    "relativeSize": 1.2
  }
}
```

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "ember",
  "icon": "galacticraftcore:textures/gui/celestialbodies/mercury.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "orbitTime": 2.5,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5,
  "tier": 3
}
```

```json
{
  "kind": "subsystem",
  "name": "kindle",
  "parent": "ember",
  "relativeSize": 0.6,
  "distance": 2.2,
  "orbitTime": 6,
  "galaxyspace": { "starType": "dwarf", "starColor": "red" }
}
```

```json
{
  "kind": "moon",
  "name": "clinker",
  "parent": "kindle"
}
```

| Clé           | Requis          | Valeur                                        | Défaut                    | Rôle                                                                                                                                                                                                         |
| ------------- | --------------- | --------------------------------------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `kind`        | oui             | `system`, `planet`, `subsystem`, `moon`       |                           | Ce que crée le fichier                                                                                                                                                                                       |
| `galaxy`      | non             | texte, `a-z`, `0-9` et `_`                    | `milky_way`               | La galaxie d'un système. Un nom qu'aucun système n'a encore utilisé crée une nouvelle galaxie, avec sa propre carte                                                                                          |
| `galaxyImage` | non             | chemin de texture                             | l'image de la Voie lactée | La vignette de la galaxie dans la liste des galaxies. Le premier système d'une galaxie la fixe ; lue seulement avec GalaxySpace                                                                              |
| `mapPosition` | pour un système | `[x, y]` ou `[x, y, z]`                       |                           | Où le système se situe sur la carte de la galaxie. Galacticraft multiplie la valeur par 500, et l'orbite extérieure de Sol atteint environ 0,33, donc un système proche utilise des valeurs inférieures à 1. |
| `star`        | non             | objet de [clés de carte](#clés-de-carte)      |                           | L'étoile du système, dessinée en son centre                                                                                                                                                                  |
| `requires`    | non             | liste d'ids de mods ou de namespaces de packs | aucun                     | Le fichier est ignoré à moins que tous soient présents                                                                                                                                                       |

Une planète, un sous-système ou une lune de ce dossier accepte les [clés de carte](#clés-de-carte) avec un `tier` par défaut de `0`. Ils sont placés sur la carte après tous les systèmes, d'abord les sous-systèmes, puis les planètes, puis les lunes, si bien que chacun peut orbiter autour d'un corps du même pack.

Avec GalaxySpace, la carte des galaxies d'AsmodeusCore liste chaque galaxie qui contient un système et passe de l'une à l'autre, en n'en dessinant qu'une à la fois ; une `mapPosition` vaut donc dans sa propre galaxie. Un corps situé dans une autre galaxie que celle d'où part sa fusée demande le niveau de fusée le plus élevé. La carte propre de Galacticraft ne change pas de galaxie : elle dessine tous les systèmes ensemble, quelle que soit leur galaxie, et la galaxie n'apparaît que comme le nom au-dessus du système.

Une lune, ou une ceinture d'astéroïdes, peut nommer une autre lune comme `parent`. Elle tourne autour de cette lune sur la carte galactique, son orbite centrée sur la lune, et apparaît quand cette lune est sélectionnée, comme les lunes d'une planète apparaissent quand la planète est sélectionnée. La lune nommée peut venir de n'importe quel fichier `celestial/` ou de n'importe quelle dimension, dans n'importe quel ordre.

Un sous-système est une seconde étoile qui orbite autour de l'étoile du système. Galacticraft le traite comme une planète, il orbite donc comme elle, mais la carte le dessine avec l'icône du Soleil, son `tier` vaut toujours `-1`, et il n'a pas de dimension, si bien qu'aucune fusée ne s'y rend. Seule une lune ou une ceinture d'astéroïdes peut le nommer comme `parent` ; une planète ou une station spatiale qui le fait reste hors de la carte, et le journal dit pourquoi. Avec GalaxySpace, la carte d'AsmodeusCore le traite comme une étoile et dessine autour de lui le halo de sa `starColor` de `galaxyspace`.

### Clés de carte

*corps célestes de Galacticraft*

Chaque corps, qu'il s'agisse d'un fichier `celestial/`, de l'objet `star` d'un système ou du bloc `galacticraft` d'une dimension, se place sur la carte avec ces clés.

`<namespace>/celestial/*.json`

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "ember",
  "icon": "galacticraftcore:textures/gui/celestialbodies/mercury.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "scaledDistance": 1.4,
  "orbitTime": 2.5,
  "phaseShift": 1.2,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5,
  "ringColor": "19E599",
  "tier": 3
}
```

| Clé              | Requis                       | Valeur                       | Défaut                                                                            | Rôle                                                                                                                                                                                                                                                                                                                                                                                                    |
| ---------------- | ---------------------------- | ---------------------------- | --------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`           | non                          | texte                        | le nom du fichier                                                                 | Le nom du corps, que sa clé de langue et chaque `parent` utilisent                                                                                                                                                                                                                                                                                                                                      |
| `parent`         | pour une lune ou une station | nom                          | `sol` pour une planète, un sous-système ou une ceinture                           | Le système qu'orbite une planète ou un sous-système, la planète, le sous-système ou la lune qu'orbite une lune, la planète ou la lune qu'orbite une station, ou un système, une planète, un sous-système ou une lune pour une ceinture d'astéroïdes                                                                                                                                                     |
| `icon`           | non                          | chemin de texture            | l'icône de Mars, de la Lune, du Soleil, d'astéroïde ou de station de Galacticraft | L'image sur la carte                                                                                                                                                                                                                                                                                                                                                                                    |
| `relativeSize`   | non                          | flottant                     | `1.0`, une lune ou une station `0.2667`                                           | Sa taille sur la carte                                                                                                                                                                                                                                                                                                                                                                                  |
| `distance`       | non                          | flottant                     | `1.0`, une lune `13`, une station `9`                                             | À quelle distance il orbite                                                                                                                                                                                                                                                                                                                                                                             |
| `scaledDistance` | non                          | flottant                     | `distance`                                                                        | Ne change rien de visible sur les corps de RDPL. La carte de Galacticraft place et ordonne les corps uniquement d'après `distance`. Le seul lecteur est AsmodeusCore, qui se sert de l'écart entre les deux pour dessiner une bande d'anneaux autour d'un corps dont la couleur d'anneau est l'une de ses propres valeurs de repère, et une `ringColor` hexadécimale ne peut jamais en être une         |
| `orbitTime`      | non                          | flottant, années             | `1.0`, une lune `100`, une station `20`                                           | Durée d'une orbite sur la carte. Une valeur négative tourne à l'envers                                                                                                                                                                                                                                                                                                                                  |
| `phaseShift`     | non                          | flottant, radians            | `0`, une station espacée                                                          | Où il commence sur son orbite. Une station sans cette clé commence 2.4 radians après la dernière station autour de la même planète, stations de ses lunes comprises, de sorte que deux stations ne partagent jamais le même point                                                                                                                                                                       |
| `spin`           | non                          | flottant, degrés par seconde | `0`                                                                               | Fait tourner l'icône autour de son centre sur la carte, dans le sens horaire, comme le `spin` d'un corps du ciel. Une valeur négative la fait tourner dans l'autre sens. Le `ring` ne tourne pas avec elle                                                                                                                                                                                              |
| `ring`           | non                          | chemin de texture            | aucun                                                                             | Planètes et lunes seulement. Une image de l'anneau seul, vu en biais et plus large que haut, dessinée sur la carte autour du corps, derrière et devant, comme GalaxySpace le fait pour Saturne. Un anneau intégré à `icon` écraserait la planète dans le carré de l'icône. Un [corps du ciel](#le-bloc-sky) qui nomme ce corps affiche le même anneau                                                   |
| `ringSize`       | non                          | flottant                     | `2.5`                                                                             | La largeur de l'anneau en multiple de la largeur du corps sur la carte                                                                                                                                                                                                                                                                                                                                  |
| `ringFront`      | non                          | texte                        | `bottom`                                                                          | Quelle moitié de l'image `ring` passe devant le corps : `bottom`, `top`, `left` ou `right`. L'autre moitié est dessinée derrière. La valeur par défaut convient à un anneau incliné, plus large que haut ; un anneau presque vertical, plus haut que large, prend `left` ou `right`, pour que l'image soit dessinée en entier. Toute autre valeur est consignée dans le journal et `bottom` est utilisé |
| `ringColor`      | non                          | couleur hexadécimale         | `19E599`                                                                          | La ligne d'orbite, là où la carte en dessine une                                                                                                                                                                                                                                                                                                                                                        |
| `tier`           | non                          | entier                       | `1` pour une dimension, celui de son parent pour une station, `0` sinon           | Le niveau de fusée que la carte indique comme nécessaire. Avec GalaxySpace, la carte d'AsmodeusCore calcule plutôt le niveau d'après la distance, et un corps autour d'une autre étoile exige le niveau maximal, sauf si `enableNewTierSystem` est à `false` dans `config/AsmodeusCore/core.conf`                                                                                                       |

### Le bloc `galacticraft`

*corps célestes de Galacticraft*

`<namespace>/dimensions/*.json`

Un bloc `galacticraft` dans un fichier de dimension fait de cette dimension une planète ou une lune à part entière, ou une [ceinture d'astéroïdes](#ceintures-dastéroïdes) ou une [station spatiale](#stations-spatiales). Tout ce qui est hors du bloc, le ciel, la physique, le temps et la météo, reste celui de la dimension et fonctionne de la même façon avec ou sans Galacticraft ; le bloc ne contient que ce que Galacticraft lit.

```json
{
  "id": 71,
  "sky": { "skyColor": "3A1A10", "sun": { "size": 18 } },
  "physics": { "gravity": 0.4, "fallDamage": 0.5 },
  "weather": {
    "cycle": { "maxStrength": 0.5 },
    "rain": { "particle": "smoke", "sound": "minecraft:block.lava.extinguish", "volume": 0.04, "interval": 20 }
  },
  "galacticraft": {
    "kind": "planet",
    "name": "cinder",
    "parent": "ember",
    "distance": 0.75,
    "tier": 2,
    "minTier": 2,
    "reachable": true,
    "landing": "balloons",
    "landingHeight": 700,
    "arrival": "departure",
    "exitHeight": 1000,
    "rocketGui": "mypack:textures/gui/cinder_rocket_gui.png",
    "checklist": ["equip_oxygen_suit", "thermal_padding"],
    "atmosphere": {
      "gases": ["CO2", "NITROGEN"],
      "breathable": false,
      "corrosive": true,
      "temperature": 3.0,
      "wind": 0.3,
      "density": 0.4
    },
    "meteorFrequency": 10,
    "fuelMultiplier": 0.9,
    "soundReduction": 2.5,
    "solarEnergy": 1.6,
    "netherPortals": false,
    "dungeon": { "spacing": 704, "chest": "mypack:chests/cinder_dungeon" }
  }
}
```

Le bloc accepte les [clés de carte](#clés-de-carte), plus :

| Clé               | Requis | Valeur                                   | Défaut                               | Rôle                                                                                                                                                                                         |
| ----------------- | ------ | ---------------------------------------- | ------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`            | non    | `planet`, `moon`, `asteroids`, `station` | `planet`                             | Ce qu'est la dimension                                                                                                                                                                       |
| `reachable`       | non    | booléen                                  | `true`                               | `true` : les fusées peuvent l'atteindre. `false` : elle figure sur la carte mais aucune fusée n'y va                                                                                         |
| `minTier`         | non    | entier                                   | `tier`                               | Le niveau de fusée le plus bas qui peut atterrir                                                                                                                                             |
| `landing`         | non    | `lander`, `parachute`, `balloons`        | `lander`                             | Comment un joueur descend. `balloons` demande Galacticraft Planets et devient un module d'atterrissage sans lui. `disableLander` de Galacticraft force `parachute`                           |
| `landingHeight`   | non    | flottant                                 | `900`, un parachute `250`            | L'altitude à laquelle un joueur arrive                                                                                                                                                       |
| `arrival`         | non    | `departure`, `spawn`                     | `departure`                          | Atterrir au-dessus de l'endroit où la fusée a décollé, ou au-dessus du point d'apparition de cette dimension                                                                                 |
| `exitHeight`      | non    | flottant                                 | `-1`                                 | L'altitude à laquelle une fusée quittant cette dimension la quitte. Au-dessus de `0`, elle fixe l'altitude ; `-1` garde la valeur standard `1200`, ou le plafond d'un monde Rubic plus `944` |
| `rocketGui`       | non    | chemin de texture                        | celui de l'Overworld de Galacticraft | L'écran de vol                                                                                                                                                                               |
| `checklist`       | non    | liste de textes                          | aucun                                | Clés de liste de contrôle de Galacticraft affichées avant le lancement                                                                                                                       |
| `meteorFrequency` | non    | flottant                                 | d'après `density`                    | Rareté des chutes de météorites : près de chaque joueur, environ une chute tous les N × 750 ticks, N étant cette valeur. `0` les arrête                                                      |
| `fuelMultiplier`  | non    | flottant                                 | `1.0`                                | Carburant que brûle une fusée qui part d'ici                                                                                                                                                 |
| `soundReduction`  | non    | flottant                                 | d'après `density`                    | De combien le son est plus faible dans cet air                                                                                                                                               |
| `solarEnergy`     | non    | flottant                                 | `1.0`                                | Production des panneaux solaires ici                                                                                                                                                         |
| `netherPortals`   | non    | booléen                                  | `false`                              | `true` : les portails du Nether s'allument ici. `false` : ils ne s'allument pas ici                                                                                                          |

| Clé de `atmosphere` | Requis | Valeur                                                                                  | Défaut                       | Rôle                                                                                                                   |
| ------------------- | ------ | --------------------------------------------------------------------------------------- | ---------------------------- | ---------------------------------------------------------------------------------------------------------------------- |
| `gases`             | non    | liste de `NITROGEN`, `OXYGEN`, `CO2`, `WATER`, `METHANE`, `HYDROGEN`, `HELIUM`, `ARGON` | aucun                        | L'air. Aucun gaz signifie le vide, et le feu a besoin de `OXYGEN`                                                      |
| `breathable`        | non    | booléen                                                                                 | de l'oxygène et pas de CO2   | `true` : les joueurs respirent sans combinaison. `false` : ils ont besoin d'une combinaison                            |
| `corrosive`         | non    | booléen                                                                                 | `false`                      | `true` : ronge l'armure sans contrôleur de bouclier. `false` : il ne ronge pas l'armure                                |
| `temperature`       | non    | flottant                                                                                | `0`                          | Niveau thermique de Galacticraft. En dessous de 0, il fait froid, au-dessus, chaud ; le rembourrage thermique y répond |
| `wind`              | non    | flottant                                                                                | `1.0` avec des gaz, `0` sans | Agite les drapeaux et alimente l'énergie éolienne                                                                      |
| `density`           | non    | flottant                                                                                | `1.0`                        | L'épaisseur de l'air. Elle détermine les valeurs par défaut des météorites et du son                                   |

| Clé de `dungeon` | Requis | Valeur         | Défaut | Rôle                                                           |
| ---------------- | ------ | -------------- | ------ | -------------------------------------------------------------- |
| `spacing`        | non    | entier, blocs  | `0`    | Distance entre les donjons de Galacticraft. `0` signifie aucun |
| `chest`          | non    | table de butin | aucun  | Le butin de leurs coffres                                      |

Galacticraft ne construit ses donjons que dans son propre terrain, donc `dungeon` n'a d'effet que là où quelque chose exécute le générateur de donjons de Galacticraft ; le terrain de RDPL ne le fait pas.

L'aspect et le son de la pluie sur une planète relèvent du bloc [`weather.rain`](#le-bloc-weather) de la dimension elle-même, comme dans l'exemple ci-dessus.

**Qui enregistre la dimension.** La dimension d'un corps accessible est enregistrée par Galacticraft, de sorte que les fusées et les clients multijoueurs la voient ; une dimension avec `reachable: false` est enregistrée par RDPL. Si le corps ne peut pas être placé, parce que son parent est inconnu ou que son nom est pris, la dimension n'est pas enregistrée, et le journal en donne la raison.

### Ceintures d'astéroïdes

*corps célestes de Galacticraft*

`<namespace>/dimensions/*.json`

Une dimension dont le bloc `galacticraft` contient `kind: "asteroids"` est une ceinture d'astéroïdes : le propre champ d'astéroïdes de Galacticraft, généré dans un vide. Elle demande Galacticraft Planets et un `terrain` de type `void` ; sans l'un ou l'autre, la dimension n'est pas enregistrée, et le journal en donne la raison.

```json
{
  "id": 73,
  "terrain": { "type": "void" },
  "sky": {
    "skyColor": "000000",
    "fogColor": "000000",
    "starBrightness": 1.0,
    "renderClouds": false,
    "sunriseColors": false,
    "sun": { "size": 6 }
  },
  "physics": { "gravity": 0.1 },
  "time": { "dayLength": 24000 },
  "galacticraft": {
    "kind": "asteroids",
    "name": "slag",
    "parent": "ember",
    "distance": 1.75,
    "tier": 3,
    "landing": "lander",
    "landingHeight": 500,
    "arrival": "spawn",
    "dungeon": { "spacing": 704, "chest": "mypack:chests/slag_dungeon" },
    "beltWidth": 0.15
  }
}
```

Le `parent` d'une ceinture est un système stellaire, une planète, un sous-système ou une lune. Autour d'un système, elle figure sur la carte comme une planète, et autour d'une planète, d'un sous-système ou d'une lune comme une lune. Elle accepte toutes les clés du [bloc `galacticraft`](#le-bloc-galacticraft) sauf celles-ci, qu'une ceinture ignore :

| Clé             | Dans une ceinture                                                                                                           |
| --------------- | --------------------------------------------------------------------------------------------------------------------------- |
| `landing`       | Un joueur arrive dans une capsule d'entrée sur l'astéroïde le plus proche, comme dans la ceinture de Galacticraft elle-même |
| `landingHeight` | La capsule d'entrée fixe sa propre altitude                                                                                 |
| `arrival`       | La capsule d'entrée choisit l'astéroïde                                                                                     |
| `dungeon`       | Une ceinture de pack n'a pas de bases abandonnées                                                                           |

Une ceinture accepte aussi une clé qui lui est propre, que dessinent la carte de Galacticraft comme celle d'AsmodeusCore :

| Clé         | Requis | Valeur   | Défaut | Rôle                                                                                                                                                                                                                                                                                                                                                |
| ----------- | ------ | -------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `beltWidth` | non    | flottant | `0`    | La largeur de la zone de la ceinture dessinée sur la carte, dans les unités de `distance` et centrée sur son orbite, bordée et remplie de `ringColor`. `0` dessine la simple ligne d'orbite. La ceinture de Galacticraft est dessinée large de 0,08 fois sa distance. La carte d'AsmodeusCore n'affiche la zone que lorsque ses zones sont activées |

Le ciel, la gravité, le temps et la météo sont les clés propres de la dimension, comme sur n'importe quelle planète de pack. Cinq d'entre eux ont une valeur par défaut différente dans une ceinture, afin de correspondre à celles de Galacticraft :

| Clé                                  | Sans elle                                                                                                         |
| ------------------------------------ | ----------------------------------------------------------------------------------------------------------------- |
| `sky.fogColor`                       | `000000`, donc le brouillard et l'horizon sont noirs                                                              |
| `sky.renderClouds`                   | `false`                                                                                                           |
| `sky.sunriseColors`                  | `false`, une ceinture n'a pas de coucher de soleil                                                                |
| `sky.sun`, `sky.bodies`, `sky.stars` | Le ciel d'astéroïdes de Galacticraft est dessiné : un petit soleil blanc, pas de lune et un champ d'étoiles dense |
| `time.dayLength`                     | Pas de jour : le soleil reste immobile sur l'horizon et il fait toujours jour                                     |

Définir l'un des éléments `sun`, `bodies` ou `stars` dessine à la place le ciel du pack, et `sky.renderSky` à `false` n'en dessine toujours aucun. Définir `time.dayLength`, même à `24000`, ou `sky.fixedTime` donne à la ceinture un jour qui lui est propre.

### Stations spatiales

*corps célestes de Galacticraft*

`<namespace>/dimensions/*.json`

Un fichier de dimension dont le bloc `galacticraft` contient `kind: "station"` permet aux joueurs de construire une station spatiale en orbite autour de n'importe quelle planète ou lune qu'une fusée atteint, y compris celles d'un autre mod, à moins qu'elle n'ait déjà sa propre station spatiale, via le bouton de carte de Galacticraft et sa propre dimension d'orbite. Le fichier est le type de station, et non une station : chaque station qu'un joueur construit est une dimension à part, que Galacticraft crée et conserve.

```json
{
  "id": 80,
  "sky": {
    "skyColor": "000000",
    "starBrightness": 1.0,
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "size": 12 }
  },
  "time": { "dayLength": 12000 },
  "galacticraft": {
    "kind": "station",
    "name": "cinder_station",
    "parent": "cinder",
    "tier": 2,
    "checklist": ["equip_oxygen_suit", "equip_parachute"],
    "showName": true,
    "recipe": {
      "ingotTin": 32,
      "ingotIron": 24,
      "minecraft:wool:14": 8
    }
  }
}
```

| Clé         | Requis | Valeur                            | Défaut                                | Rôle                                                                                                                                                                                                                                                                                                                                   |
| ----------- | ------ | --------------------------------- | ------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`      | oui    | `station`                         |                                       | Fait du fichier une station                                                                                                                                                                                                                                                                                                            |
| `parent`    | oui    | nom                               |                                       | La planète ou la lune qu'elle orbite : toute planète ou lune accessible, y compris celles d'un autre mod, qui n'a pas sa propre station spatiale. La station d'une lune tourne autour de la lune sur la carte et apparaît quand la lune est sélectionnée                                                                               |
| `tier`      | non    | entier                            | celui du parent                       | Le niveau de fusée qui atteint la station                                                                                                                                                                                                                                                                                              |
| `showName`  | non    | booléen                           | `false`                               | `true` : la carte liste chaque station sous le `name` de ce fichier là où Galacticraft écrit `Station: <owner>` ; la ligne du propriétaire reste. Une station que son propriétaire a renommée garde le nom du propriétaire. `false` : la carte n'affiche que la ligne `Station: <owner>` de Galacticraft, sans le `name` de ce fichier |
| `recipe`    | non    | objet d'ingrédient et de quantité | la recette de station de Galacticraft | Ce que coûte la construction d'une station. Un ingrédient est un nom du dictionnaire des minerais, `modid:item` ou `modid:item:meta`                                                                                                                                                                                                   |
| `checklist` | non    | liste de textes                   | aucun                                 | Clés de liste de contrôle de Galacticraft affichées avant le lancement                                                                                                                                                                                                                                                                 |

Les autres [clés de carte](#clés-de-carte) placent la station sur la carte. Rien d'autre dans le bloc `galacticraft` ne s'applique : une station a l'air, la gravité et l'arrivée propres aux stations de Galacticraft.

En dehors du bloc, une station lit ces clés de dimension et aucune autre, sauf `physics` :

| Clé                                                             | Sans elle                                                    |
| --------------------------------------------------------------- | ------------------------------------------------------------ |
| `id`                                                            | Requis. La station prend cet identifiant et le suivant       |
| `sky.skyColor`, `sky.fogColor`                                  | Les couleurs d'orbite de Galacticraft                        |
| `sky.starBrightness`                                            | Les étoiles d'orbite de Galacticraft                         |
| `sky.sun`, `sky.bodies`, `sky.stars`                            | Le ciel d'orbite de Galacticraft, avec son parent en dessous |
| `sky.renderSky`, `sky.renderClouds`, `sky.renderWeather`        | `true`                                                       |
| `time.dayLength`                                                | `24000`                                                      |
| `physics.gravity`, `physics.fallDamage`, `physics.arrowGravity` | Appliquées à chaque station du fichier, voir plus bas        |

La ligne `physics` est la seule exception à « aucune autre » : le code de physique recherche la dimension d'une station à travers le fichier de la station, si bien que chaque station construite à partir du fichier reçoit ses valeurs `physics`.

**Identifiants.** `id` et `id + 1` sont des identifiants de type de dimension, et non la dimension de la station ; les deux doivent être libres. Chaque station construite reçoit le prochain identifiant de dimension libre au moment de sa construction, et Galacticraft conserve cet identifiant, le propriétaire et le nom de la station dans la sauvegarde du monde, si bien que la station revient au même identifiant après un redémarrage. Son dossier de sauvegarde est celui de Galacticraft, `DIM_SPACESTATION<id>`.

**Un seul type de station par corps.** Une planète ou une lune qui a déjà une station, d'un autre pack ou d'un autre mod, la garde : la seconde n'est pas enregistrée, et le journal le signale.

### GalaxySpace et ExtraPlanets

*corps célestes de Galacticraft*

`<namespace>/celestial/*.json` et le bloc `galacticraft` de `<namespace>/dimensions/*.json`

Deux extensions de Galacticraft lisent plus d'informations sur un corps que Galacticraft. Un objet `galaxyspace`, dans une planète ou une lune de `celestial/`, dans l'objet `star` d'un système ou dans le bloc `galacticraft` d'une dimension, prend effet quand GalaxySpace est installé. Un objet `extraplanets`, uniquement dans le bloc `galacticraft` d'une dimension, prend effet quand ExtraPlanets est installé. Sans l'extension, son objet ne fait rien et le journal le signale une fois pour le corps, qui est tout de même créé comme un corps Galacticraft ordinaire. Une planète peut orbiter autour d'un système de GalaxySpace, comme `tauceti`, `barnards`, `acentauri` ou `proxima`, avec ou sans ces objets.

```json
{
  "id": 72,
  "physics": { "gravity": 0.7 },
  "time": { "dayLength": 48000 },
  "galacticraft": {
    "name": "frost",
    "parent": "tauceti",
    "distance": 1.4,
    "tier": 5,
    "atmosphere": { "gases": ["NITROGEN", "METHANE"], "temperature": -2.5 },
    "galaxyspace": {
      "pressure": 30,
      "radiation": true,
      "class": "iceworld",
      "orbitEccentricity": [1.2, 0.9],
      "orbitOffset": [0.5, 0],
      "thermalVariation": 0.4,
      "solarWind": 0.8,
      "weather": "frozen_storm",
      "weatherFrequency": 2.0,
      "freezeBlocks": false
    },
    "extraplanets": {
      "pressure": 40,
      "radiation": 12,
      "temperatureDay": -60,
      "temperatureNight": -80,
      "lander": "general"
    }
  }
}
```

```json
{
  "kind": "system",
  "name": "ember",
  "mapPosition": [0.9, -0.5],
  "star": {
    "name": "ember",
    "galaxyspace": { "starType": "subgiant", "starColor": "orange", "auraColor": "#FF7A30", "habitableZone": [1.2, 0.6] }
  }
}
```

La `gravity` et la `dayLength` d'une dimension sont aussi ce que GalaxySpace affiche pour le corps et utilise pour lui ; elles n'ont pas besoin de clé propre.

| Clé de `galaxyspace` | Requis | Valeur                                                                                           | Défaut                         | Rôle                                                                                                                                                                                                                                              |
| -------------------- | ------ | ------------------------------------------------------------------------------------------------ | ------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pressure`           | non    | flottant                                                                                         | `0`                            | Pression de l'air. Au-dessus de `10`, elle provoque la nausée, au-dessus de `25` la lenteur, au-dessus de `35` la cécité et au-dessus de `45` des dégâts, sauf si l'armure de GalaxySpace ou sa configuration l'en empêche                        |
| `radiation`          | non    | booléen                                                                                          | `false`                        | `true` : radiation solaire, qui s'accumule chez un joueur se tenant en plein jour à ciel ouvert à moins que son armure ne le protège. `false` : aucune radiation solaire ne s'accumule                                                            |
| `class`              | non    | `selena`, `desert`, `terra`, `oceanide`, `gasgiant`, `icegiant`, `asteroid`, `titan`, `iceworld` | aucun                          | La classe de planète que la carte et le livre-guide de GalaxySpace affichent                                                                                                                                                                      |
| `orbitEccentricity`  | non    | `[x, y]`                                                                                         | `[0, 0]`                       | Étire l'orbite que dessine la carte de GalaxySpace le long de chaque axe. `0` ou moins laisse cet axe rond                                                                                                                                        |
| `orbitOffset`        | non    | `[x, y]`                                                                                         | `[0, 0]`                       | Déplace le centre de cette orbite                                                                                                                                                                                                                 |
| `freezeBlocks`       | non    | booléen                                                                                          | `true`                         | `true` : le méthane liquide et l'hélium-hydrogène de GalaxySpace placés hors d'un air scellé s'enflamment sous une forte chaleur ou disparaissent sous un froid intense ; l'eau n'est jamais modifiée. `false` : ces fluides ne sont pas modifiés |
| `thermalVariation`   | non    | flottant                                                                                         | `0`                            | De combien le niveau thermique oscille entre midi et minuit, en proportion de `atmosphere.temperature`, ou de cette valeur quand celle-ci vaut `0`. Demande le système thermique avancé de GalaxySpace                                            |
| `solarWind`          | non    | flottant                                                                                         | la taille de l'étoile au carré | Production des panneaux à vent solaire de GalaxySpace ici                                                                                                                                                                                         |
| `weather`            | non    | `dust_storm`, `frozen_storm`, `lightning_storm`, `meteoric_rain`                                 | aucun                          | Une tempête qui va et vient. Une tempête de poussière blesse quiconque se tient à ciel ouvert, une pluie météoritique fait tomber des météorites, une tempête de foudre fait tomber la foudre                                                     |
| `weatherFrequency`   | non    | flottant                                                                                         | `1`                            | Rareté des tempêtes de foudre : environ un coup par (valeur × 100) vérifications, donc plus la valeur est haute, plus elles sont rares ; en dessous de 0,01, il n'y en a aucune. Seulement avec `weather` `LIGHTNING_STORM`                       |
| `starType`           | non    | `subdwarf`, `dwarf`, `subgiant`, `giant`, `supergiant`, `hypergiant`, `blackhole`                | aucun                          | Le type d'une étoile, affiché sur la carte de GalaxySpace                                                                                                                                                                                         |
| `starColor`          | non    | `brown`, `red`, `orange`, `yellow`, `white`, `lightblue`, `blue`, ou une classe de `M1` à `O3`   | aucun                          | La classe de couleur d'une étoile, affichée sur la carte de GalaxySpace                                                                                                                                                                           |
| `auraColor`          | non    | couleur hexadécimale                                                                             | la couleur de `starColor`      | La couleur du halo autour d'une étoile sur la carte de GalaxySpace, à la place de celle de `starColor`                                                                                                                                            |
| `habitableZone`      | non    | `[distance, width]`                                                                              | `[0, 0]`                       | La bande autour d'une étoile que la carte de GalaxySpace marque comme habitable                                                                                                                                                                   |

`starType`, `starColor`, `auraColor` et `habitableZone` ne sont lus que dans l'objet `star` d'un système ou dans un sous-système, et `orbitEccentricity` et `orbitOffset` aussi dans un sous-système ; les autres uniquement dans une planète ou une lune. GalaxySpace dessine ses tempêtes par planète : la tempête d'un pack agit donc, mais n'affiche aucun ciel propre.

| Clé de `extraplanets` | Requis | Valeur                                                         | Défaut                                                         | Rôle                                                                                                                                                                    |
| --------------------- | ------ | -------------------------------------------------------------- | -------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pressure`            | non    | entier, `0` à `100`                                            | aucun                                                          | Pression d'ExtraPlanets. Au-dessus de `0`, elle blesse un joueur sans combinaison spatiale d'ExtraPlanets, et s'affiche sur son ATH                                     |
| `radiation`           | non    | entier, `0` à `100`                                            | la valeur par défaut d'ExtraPlanets pour les autres extensions | Radiation d'ExtraPlanets, qui s'accumule chez un joueur dont le niveau de combinaison ne la couvre pas                                                                  |
| `temperatureDay`      | non    | flottant                                                       | `atmosphere.temperature`                                       | Le niveau thermique de jour, sur l'échelle d'ExtraPlanets, qui va d'environ `-140` à `100`. Demande l'option de rembourrage thermique des niveaux 3 et 4 d'ExtraPlanets |
| `temperatureNight`    | non    | flottant                                                       | `temperatureDay`                                               | Le niveau thermique de nuit                                                                                                                                             |
| `lander`              | non    | `general`, `jupiter`, `saturn`, `mercury`, `neptune`, `uranus` | le module d'atterrissage de Galacticraft                       | Le module d'atterrissage d'ExtraPlanets dans lequel descend un joueur, quand `landing` vaut `lander`                                                                    |

### Modifier les corps d'un autre mod

*corps célestes de Galacticraft*

`<namespace>/celestial/*.json`

Un fichier dont le `kind` est `override` change l'aspect sur la carte d'un corps que Galacticraft ou un autre mod a déjà enregistré, au lieu d'en ajouter un. Il s'applique une fois tous les mods chargés, donc il atteint aussi les planètes propres à Galacticraft, qui terminent leur mise en place tard. Sans Galacticraft, le fichier est ignoré.

```json
{
  "kind": "override",
  "body": "star.sol",
  "requires": ["galaxyspace"],
  "icon": "mypack:textures/gui/celestialbodies/sun.png",
  "galaxyspace": { "starType": "giant", "starColor": "orange", "auraColor": "#FF7A30" }
}
```

```json
{
  "kind": "override",
  "body": "planet.saturn",
  "ring": "mypack:textures/gui/saturn_ring.png",
  "ringSize": 3
}
```

| Clé           | Requis | Valeur                                      | Défaut                       | Rôle                                                                                                                                                                 |
| ------------- | ------ | ------------------------------------------- | ---------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`        | oui    | `override`                                  |                              | Fait du fichier une modification d'un corps qui existe déjà                                                                                                          |
| `body`        | oui    | clé de traduction                           |                              | Le corps à modifier, sous la forme de clé de Galacticraft, comme `star.sol` ou `planet.saturn`                                                                       |
| `icon`        | non    | chemin de texture                           | celle du corps               | L'image sur la carte                                                                                                                                                 |
| `ring`        | non    | chemin de texture                           | celui du corps, s'il en a un | Planète ou lune seulement. Une image de l'anneau seul, sous la forme qu'accepte la clé de carte `ring`. Il est dessiné à la place de tout anneau que le corps a déjà |
| `ringSize`    | non    | flottant                                    | `2.5`                        | La largeur de l'anneau, en multiple de la largeur du corps sur la carte                                                                                              |
| `ringFront`   | non    | texte                                       | `bottom`                     | Quelle moitié de l'image `ring` passe devant le corps, comme pour la clé de carte `ringFront`                                                                        |
| `galaxyspace` | non    | objet                                       |                              | `starType`, `starColor` et `auraColor`, lus comme dans [GalaxySpace et ExtraPlanets](#galaxyspace-et-extraplanets). Ils demandent GalaxySpace                        |
| `requires`    | non    | liste d'ids de mod ou de namespaces de pack | aucun                        | Le fichier est ignoré sauf si tous sont présents                                                                                                                     |

Le `body` est la clé du nom du corps : `star.<name>` pour l'étoile principale d'un système, `planet.<name>`, `moon.<name>` ou `satellite.<name>`. Les corps propres à Galacticraft sont `star.sol`, `planet.overworld`, `planet.mercury`, `planet.venus`, `planet.mars`, `planet.jupiter`, `planet.saturn`, `planet.uranus`, `planet.neptune`, `planet.asteroids` (module Asteroids), `moon.moon` et `satellite.spacestation.overworld`. La casse n'a pas d'importance : `planet.saturn` trouve donc aussi le `Saturn` d'ExtraPlanets. Tout corps portant cette clé est modifié, et une clé qui n'en désigne aucun est consignée comme erreur. Le `starType` et le `starColor` d'une étoile remplacent seulement ces valeurs et gardent le reste de ce que GalaxySpace conserve pour elle, comme sa zone habitable.

Le nom d'un corps et le texte de son panneau d'informations ne se règlent pas ici. Ils viennent des clés de lang `<type>.<name>` et `gui.message.<name>.<line>.<0 or 1>.name`, où la ligne est `daynightcycle`, `surfacegravity`, `surfacecomposition`, `atmosphere` ou `meansurfacetemp`. Un fichier de lang du pack les remplace comme n'importe quelle autre. Contrairement à `body`, une clé de lang garde la casse avec laquelle le mod a enregistré le corps : le Mercury d'ExtraPlanets est `planet.Mercury`.

Ce qui s'affiche où :

| Changement | Carte Galacticraft | Carte GalaxySpace                                                | Carte ExtraPlanets                                   |
| ---------- | ------------------ | ---------------------------------------------------------------- | ---------------------------------------------------- |
| `icon`     | oui                | oui, et la liste des galaxies lit l'icône de l'étoile principale | oui                                                  |
| aura       | non                | oui                                                              | non                                                  |
| anneau     | oui                | oui, à la place de l'anneau que dessine GalaxySpace              | oui, à la place de l'anneau que dessine ExtraPlanets |

Un override laisse quelques éléments tels quels : la description d'un corps sur les cartes de GalaxySpace et d'ExtraPlanets, qu'elles calculent à partir de leurs propres données, l'aura d'un trou noir, qui reste invisible, et la couleur de la ligne d'orbite. Un anneau ne peut pas être retiré, seulement remplacé. Le ciel qu'un joueur voit dans la dimension d'un autre mod est dessiné par ce mod : seul un fichier du pack au même chemin d'asset que la texture du mod l'atteint.

[Sommaire](../../HOWTO.md#français) · [← Précédent](05-creatures-and-hazards-2.md) · [Suivant →](06-the-world-2.md)
