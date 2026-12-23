[Sommaire](../../HOWTO.md#français) · [← Précédent](06-the-world.md) · [Suivant →](08-game-modes.md)

# Générer le monde

## Entrées de worldgen

*générer le monde*

`<namespace>/worldgen/*.json`

Le chemin du fichier nomme l'entrée, et les formes `belt`, `field` et `vein` en tirent leur bruit : renommer un fichier déplace donc ce qu'il génère.

Décrit quelque chose qui se génère. Chaque entrée est une **forme** placée par une **propagation**, filtrée selon l'endroit où elle est autorisée.

```json
{
  "block": "mypack:ruby_ore",
  "blocks": [
    { "block": "mypack:ruby_ore", "weight": 80 },
    { "block": "minecraft:magenta_wool", "weight": 20 }
  ],
  "size": 8,
  "attempts": 12,
  "replace": ["minecraft:stone"],
  "adjacent": ["minecraft:air"],
  "minHeight": 8,
  "maxHeight": 48,
  "dimensions": ["minecraft:overworld"],
  "dimensionsAreBlacklist": false,
  "biomes": ["minecraft:windswept_hills"],
  "biomeTypes": ["mountain"],
  "biomesAreBlacklist": false,
  "minTemperature": -100.0,
  "maxTemperature": 100.0,
  "minRainfall": -100.0,
  "maxRainfall": 100.0,
  "minDistanceFromSpawn": 0,
  "sparse": false,
  "retrogen": false,
  "retrogenKey": "ruby_v1",
  "caveRegions": ["dripstone"],
  "snap": "floor",
  "snapDepth": 0,
  "indicators": ["mypack:iron_rock=3", "minecraft:gravel=1", "empty=4"],
  "indicatorCount": { "min": 1, "max": 3 },
  "indicatorSpread": 2,
  "then": ["mypack:quartz_halo=2", "empty=1", { "name": "mypack:side_branch", "weight": 1, "spread": 4, "depth": 0 }],
  "thenCount": 1,
  "thenSpread": 6,
  "thenDepth": { "min": -8, "max": -2 },
  "prospectAs": "Ruby",
  "requires": ["quark"],
  "shape": { "type": "cluster" },
  "spread": { "type": "even" }
}
```

Seul `block` est requis ; tout le reste peut être omis et prend sa valeur par défaut. `blocks` remplace `block` quand un seul ne suffit pas, et a son propre exemple plus bas.

### Ce qu'il place

*entrées de worldgen*

| Clé        | Requis | Valeur                             | Défaut                  | Rôle                                                                                                              |
| ---------- | ------ | ---------------------------------- | ----------------------- | ----------------------------------------------------------------------------------------------------------------- |
| `block`    | oui    | nom de bloc                        |                         | Ce qui est placé                                                                                                  |
| `blocks`   | non    | liste d'objets                     | aucun                   | Une liste pondérée, utilisée à la place d'un seul bloc. Voir ci-dessous                                           |
| `size`     | non    | entier ou intervalle               | `8`                     | Combien de blocs une tentative place, ou la taille d'une forme dotée d'un rayon                                   |
| `attempts` | non    | entier ou intervalle               | `8`                     | Combien de fois par chunk elle essaie                                                                             |
| `replace`  | non    | liste de noms de blocs ou d'objets | `["minecraft:stone"]`   | Ce qu'elle peut remplacer. Voir ci-dessous                                                                        |
| `adjacent` | non    | liste de noms de blocs ou d'objets | aucun                   | Ne place que là où l'un de ces blocs figure parmi les 26 blocs qui touchent l'endroit. Mêmes formes que `replace` |
| `sparse`   | non    | booléen                            | `false`                 | `true` : disperse les blocs au lieu de les tasser. `false` : les tasse ensemble                                   |
| `shape`    | non    | objet                              | `{ "type": "cluster" }` | La forme qu'elle prend. Voir [Formes](#formes)                                                                    |
| `spread`   | non    | objet                              | `{ "type": "even" }`    | Où elle est placée. Voir [Propagations](#propagations)                                                            |

### Où il peut se générer

*entrées de worldgen*

| Clé                      | Requis | Valeur                    | Défaut                | Rôle                                                                                                                                                                                                                                                                                                                                                                            |
| ------------------------ | ------ | ------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight`              | non    | entier                    | `0`                   | Le y le plus bas où elle placera                                                                                                                                                                                                                                                                                                                                                |
| `maxHeight`              | non    | entier                    | `64`                  | Le y le plus haut où elle placera                                                                                                                                                                                                                                                                                                                                               |
| `dimensions`             | non    | liste d'ids de dimensions | toutes les dimensions | Les dimensions où elle s'exécute                                                                                                                                                                                                                                                                                                                                                |
| `dimensionsAreBlacklist` | non    | booléen                   | `false`               | `true` : les dimensions listées sont celles à éviter. `false` : elle ne s'exécute que dans elles                                                                                                                                                                                                                                                                                |
| `biomes`                 | non    | liste de noms de biomes   | tous les biomes       | Les biomes où elle s'exécute. Un nom sans espace de noms est lu d'abord dans celui du pack, puis comme `minecraft`                                                                                                                                                                                                                                                              |
| `biomeTypes`             | non    | liste de types de biomes  | aucun                 | Les biomes par mot de type, comme `forest` ou `nether`                                                                                                                                                                                                                                                                                                                          |
| `biomesAreBlacklist`     | non    | booléen                   | `false`               | `true` : les biomes et types de biomes listés sont ceux à éviter. `false` : elle ne s'exécute que dans eux                                                                                                                                                                                                                                                                      |
| `minTemperature`         | non    | flottant                  | `-100.0`              | Le biome le plus froid où elle se générera                                                                                                                                                                                                                                                                                                                                      |
| `maxTemperature`         | non    | flottant                  | `100.0`               | Le biome le plus chaud où elle se générera                                                                                                                                                                                                                                                                                                                                      |
| `minRainfall`            | non    | flottant                  | `-100.0`              | Le biome le plus sec où elle se générera                                                                                                                                                                                                                                                                                                                                        |
| `maxRainfall`            | non    | flottant                  | `100.0`               | Le biome le plus humide où elle se générera                                                                                                                                                                                                                                                                                                                                     |
| `minDistanceFromSpawn`   | non    | entier, blocs             | `0`                   | Distance au point d'apparition du monde à partir de laquelle elle commence                                                                                                                                                                                                                                                                                                      |
| `caveRegions`            | non    | liste de noms de régions  | aucun                 | Ne génère qu'à l'intérieur de ces [régions de grottes](06-the-world.md#régions-de-grottes)                                                                                                                                                                                                                                                                                      |
| `snap`                   | non    | `floor` ou `ceiling`      | aucun                 | Déplace d'abord chaque tentative à la verticale jusqu'au sol ou au plafond de grotte le plus proche                                                                                                                                                                                                                                                                             |
| `snapDepth`              | non    | entier                    | `0`                   | Jusqu'où `snap` s'enfonce ensuite au-delà de la surface, vers le bas depuis un sol et vers le haut depuis un plafond. `0` reste dans l'espace ouvert contre la surface, `1` est le bloc de surface lui-même, `2` celui qui est derrière. Ce qu'elle peut écraser reste régi par `replace` : c'est ainsi qu'un pack fait une bande d'un bloc juste sous le sol plutôt que dessus |

### Panneaux de surface et suiveurs

*entrées de worldgen*

| Clé               | Requis | Valeur                             | Défaut               | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ----------------- | ------ | ---------------------------------- | -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `indicators`      | non    | liste de `block=weight`            | aucun                | Des blocs laissés épars en surface au-dessus d'un filon généré, pour qu'un joueur devine ce qui se trouve sous terre ; choisissez-les en fonction du contenu du filon. `empty=weight` laisse un endroit nu. Une entrée sans poids, ou dont le poids est inférieur à 1, est consignée dans le journal et écartée, et aucun n'est laissé sur les rues et les bâtiments d'un village ou d'une ville                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `indicatorCount`  | non    | entier ou intervalle               | `1`                  | Combien d'endroits de surface reçoit chaque filon généré                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `indicatorSpread` | non    | entier, blocs                      | `0`                  | Jusqu'où au-delà de l'emprise du filon un indicateur peut se poser                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `then`            | non    | liste de `name=weight` ou d'objets | aucun                | Des entrées de worldgen qui poussent à partir de celle-ci juste après sa génération, rattachées à elle : l'origine du suiveur est placée juste à l'extérieur du bord de ce filon, dans la direction que donnent `thenSpread` et `thenDepth`, de sorte que les deux se touchent. Une entrée est `name=weight`, ou un objet avec `name`, `weight` et ses propres `spread` et `depth` (entier ou intervalle) qui remplacent ceux du filon pour ce seul suiveur : une même liste peut ainsi envoyer une pointe de diamant vers le bas et une branche sur le côté. Un nom simple est lu dans le namespace de ce pack, `empty=weight` ne met rien en file. Un suiveur garde sa propre forme, ses blocs, sa taille et son `replace` mais ignore ses propres tentatives, sa probabilité, sa bande d'altitude et ses filtres de biome, et peut lui-même porter `then`, aussi profondément que le pack le veut ; une entrée déjà générée dans la même chaîne l'arrête |
| `thenCount`       | non    | entier ou intervalle               | `1`                  | Combien de suiveurs différents sont choisis dans cette liste par filon généré, chaque entrée au plus une fois : un nombre égal à la longueur de la liste fait donc pousser chacun d'eux                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `thenSpread`      | non    | entier, blocs                      | le rayon de la forme | Jusqu'où, sur le côté, la direction dans laquelle pousse un suiveur peut dévier, tirée de moins cette valeur à plus cette valeur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `thenDepth`       | non    | entier ou intervalle               | `0`                  | Jusqu'où la direction penche vers le bas (négatif) ou vers le haut. `0` sans déviation latérale fait pendre le suiveur droit vers le bas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `prospectAs`      | non    | texte                              | le nom du fichier    | Comment un objet de prospection nomme cette entrée dans son relevé, par ex. `Hematite`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |

### Retrogen et prérequis

*entrées de worldgen*

| Clé           | Requis | Valeur                                        | Défaut                     | Rôle                                                                                                                   |
| ------------- | ------ | --------------------------------------------- | -------------------------- | ---------------------------------------------------------------------------------------------------------------------- |
| `retrogen`    | non    | booléen                                       | `false`                    | `true` : génère aussi dans les chunks qui existent déjà. `false` : seulement dans les chunks qui n'existent pas encore |
| `retrogenKey` | non    | texte                                         | la clé de la configuration | Remplace la clé de retrogen pour cette seule entrée                                                                    |
| `requires`    | non    | liste d'ids de mods ou de namespaces de packs | aucun                      | L'entrée est ignorée à moins que tous soient présents                                                                  |

### Blocs pondérés

*entrées de worldgen*

`blocks` remplace `block` quand une seule entrée ne suffit pas. Les poids sont relatifs : 80 et 20 font donc quatre contre un.

```json
{
  "blocks": [
    { "block": "minecraft:magenta_wool", "weight": 80 },
    { "block": "minecraft:oak_log", "weight": 20, "properties": { "axis": "x" } }
  ]
}
```

| Clé          | Requis | Valeur                              | Défaut | Rôle                                                                               |
| ------------ | ------ | ----------------------------------- | ------ | ---------------------------------------------------------------------------------- |
| `block`      | oui    | nom de bloc                         |        | Ce qui est placé                                                                   |
| `weight`     | non    | entier                              | `1`    | La fréquence à laquelle celui-ci est choisi par rapport aux autres                 |
| `properties` | non    | objet associant propriété et valeur | aucun  | Propriétés d'état de bloc par nom, pour un état autre que celui par défaut du bloc |

`block` reste requis au niveau supérieur du fichier même quand `blocks` est utilisé ; la première entrée est une bonne valeur à y mettre.

### Cibles de remplacement

*entrées de worldgen*

`replace` est une liste, et chaque entrée prend l'une de deux formes.

```json
{
  "replace": [
    "minecraft:stone",
    { "block": "minecraft:oak_log", "properties": { "axis": "y" } }
  ]
}
```

| Forme | Exemple                                                           | Ce qu'elle reconnaît      |
| ----- | ----------------------------------------------------------------- | ------------------------- |
| Nom   | `"minecraft:stone"`                                               | Tous les états de ce bloc |
| Objet | `{ "block": "minecraft:oak_log", "properties": { "axis": "y" } }` | Uniquement cet état       |

Un nom de 1.12.2 avec des métadonnées à la fin, `minecraft:stone:3`, correspond à tous les états du bloc et le signale dans le journal, puisque les blocs qui portaient des métadonnées sont désormais des blocs distincts : écrivez `minecraft:diorite`. Utilisez `"minecraft:air"` pour générer dans l'espace ouvert.

### Blocs adjacents

*entrées de worldgen*

`adjacent` accepte les mêmes formes que `replace` et ajoute une seconde condition par-dessus : l'endroit n'est utilisé que si au moins un des 26 blocs qui le touchent, faces, arêtes et coins, correspond à la liste. Omis, rien n'est vérifié.

```json
{
  "block": "mypack:sulfur_ore",
  "replace": ["minecraft:sandstone"],
  "adjacent": ["minecraft:air"]
}
```

Cela place du soufre dans le grès uniquement là où il est déjà ouvert sur une grotte ou sur la surface, et laisse le grès enfoui tranquille. Les voisins situés dans des chunks qui n'existent pas encore sont considérés comme ne correspondant pas, au lieu d'être lus : la vérification ne provoque donc jamais la génération d'un chunk.

Toutes les formes la respectent, car elle fait partie de la décision de savoir si un bloc isolé peut être pris. Une `geode` nomme séparément sa croûte et son remplissage, et ces deux-là sont placés sans la vérification.

Une entrée qui ne nomme que des blocs non enregistrés est ignorée avec une erreur, au lieu de se générer partout.

### Entrées de suiveurs

*entrées de worldgen*

Une entrée de la liste `then` d'une entrée de worldgen est un nom avec un poids, ou un objet quand ce suiveur a besoin de sa propre direction.

```json
{
  "then": [
    "mypack:quartz_halo=2",
    "empty=1",
    { "name": "mypack:side_branch", "weight": 1, "spread": 4, "depth": 0 }
  ]
}
```

| Clé      | Requis | Valeur               | Défaut                      | Rôle                                                                                                        |
| -------- | ------ | -------------------- | --------------------------- | ----------------------------------------------------------------------------------------------------------- |
| `name`   | oui    | nom d'entrée         |                             | L'entrée de worldgen qui pousse à partir de celle-ci. Un nom simple est lu dans le namespace de ce pack     |
| `weight` | non    | entier               | `1`                         | La fréquence à laquelle ce suiveur est choisi par rapport aux autres de la liste                            |
| `spread` | non    | entier, blocs        | le `thenSpread` de l'entrée | Jusqu'où, sur le côté, la direction de ce suiveur peut dévier, pour cette seule entrée                      |
| `depth`  | non    | entier ou intervalle | le `thenDepth` de l'entrée  | Jusqu'où, vers le bas (négatif) ou vers le haut, la direction de ce suiveur penche, pour cette seule entrée |

`name=weight` est la forme courte d'un objet qui ne porte que ces deux clés, et `empty=weight` ne met rien en file. Comme `spread` et `depth` sont propres à chaque entrée, une même liste peut envoyer une pointe de diamant droit vers le bas et une branche sur le côté à partir du même filon.

## Formes

*générer le monde*

Un bloc `shape` avec un `type`. Les clés non listées pour un type sont ignorées par celui-ci.

Toutes les clés, montrées d'un coup. Un vrai fichier n'écrit que celles dont il a besoin. Une clé marquée pour un type n'est lue que par ce type.

```json
{
  "shape": {
    "type": "geode",
    "radius": 6,
    "height": 8,
    "width": 12,
    "plane": "circle",
    "slim": false,
    "hanging": false,
    "taper": "needle",
    "outline": "minecraft:obsidian",
    "fill": "minecraft:glowstone",
    "middle": "minecraft:calcite",
    "budding": "minecraft:budding_amethyst",
    "buddingChance": 0.083,
    "crystal": "minecraft:amethyst_cluster",
    "crystalChance": 0.35,
    "crack": 0.2,
    "surface": ["minecraft:grass_block"],
    "seeSky": true,
    "checkStay": true,
    "stackHeight": 1,
    "scatterX": 8,
    "scatterY": 4,
    "scatterZ": 8,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "vines": false,
    "structure": "mypack:crypt",
    "structures": [
      { "structure": "mypack:crypt", "weight": 3 },
      "mypack:shrine"
    ],
    "integrity": 100,
    "lootTable": "minecraft:chests/simple_dungeon",
    "turns": ["none", { "turn": "half", "weight": 2 }],
    "mirrors": ["none", { "mirror": "leftright", "weight": 2 }],
    "at": [1000, -500],
    "locateAs": "Crypt",
    "field": { "type": "speckle", "spread": 0.15 },
    "threshold": 0.5,
    "fade": 0,
    "pattern": "banded",
    "density": 0.8,
    "rich": "mypack:rich_ruby_ore",
    "poor": "mypack:poor_ruby_ore",
    "richAt": 0.88,
    "poorAt": 0.4,
    "rarity": 400,
    "rarityIsPerChunk": false
  }
}
```

```json
{
  "shape": { "type": "tree", "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves", "height": { "min": 4, "max": 7 }, "surface": ["minecraft:grass_block"] }
}
```

| Type         | Ce qu'il crée                                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cluster`    | L'amas par défaut, un filon de minerai. Utilise `size`                                                                                                                                                                                                                                                                                                                                                               |
| `largevein`  | Un long filon sinueux avec des branches. Utilise `size`                                                                                                                                                                                                                                                                                                                                                              |
| `plate`      | Un disque plat                                                                                                                                                                                                                                                                                                                                                                                                       |
| `geode`      | Une poche creuse avec une croûte                                                                                                                                                                                                                                                                                                                                                                                     |
| `decoration` | Une dispersion en surface, comme des fleurs ou des champignons. Utilise `size`                                                                                                                                                                                                                                                                                                                                       |
| `tree`       | Un arbre entier                                                                                                                                                                                                                                                                                                                                                                                                      |
| `vines`      | Des lianes sur ce qui s'y trouve déjà. Utilise `size`                                                                                                                                                                                                                                                                                                                                                                |
| `basin`      | Une cuvette qui s'approfondit vers le milieu                                                                                                                                                                                                                                                                                                                                                                         |
| `spire`      | Une colonne qui s'effile                                                                                                                                                                                                                                                                                                                                                                                             |
| `nodule`     | Une boule irrégulière                                                                                                                                                                                                                                                                                                                                                                                                |
| `vent`       | Une colonne étroite qui s'arrête quand elle rencontre quelque chose                                                                                                                                                                                                                                                                                                                                                  |
| `imprint`    | Un de vos modèles `.nbt`. Un modèle qui tient dans un chunk est décalé pour atterrir en entier dans le chunk en cours de construction plutôt que d'empiéter sur un voisin qui n'a pas encore été créé, quelle que soit sa rotation ; un modèle plus grand qu'un chunk n'est placé que là où le terrain qui l'entoure existe déjà                                                                                     |
| `belt`       | Un amas couvrant plusieurs chunks, pour les régions de pierre                                                                                                                                                                                                                                                                                                                                                        |
| `field`      | Des filons calculés pour tous les blocs à la fois, partageant leur forme avec les groupes de dureté                                                                                                                                                                                                                                                                                                                  |
| `vein`       | Un gisement calculé comme un champ de bruit à graine autour d'une origine, à la manière d'Immersive Geology : chaque chunk écrit sa propre tranche de chaque filon dont la portée de 24 blocs le touche, sans aucune cascade, et `/rdplserver vein` peut dire où se trouvera un filon avant que le terrain ne soit créé. Utilise `size`, `attempts`, `rarity` et la bande d'altitude ; `pattern` choisit l'apparence |
| `spring`     | Un fluide qui suinte d'une paroi de grotte : placé là où de la roche se trouve au-dessus, en dessous et sur trois côtés avec un côté ouvert, et mis en écoulement                                                                                                                                                                                                                                                    |

### Taille et forme

*formes*

| Clé             | Utilisée par                                   | Valeur                       | Défaut                             | Rôle                                                                                                                                                                                         |
| --------------- | ---------------------------------------------- | ---------------------------- | ---------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`          | toutes                                         | l'une des formes ci-dessus   | `cluster`                          | Quelle forme                                                                                                                                                                                 |
| `radius`        | plate, geode, basin, spire, nodule, vent, belt | entier ou intervalle         | `6`, `32` pour belt                | Sa largeur                                                                                                                                                                                   |
| `height`        | plate, geode, basin, spire, vent, tree         | entier ou intervalle         | `1`, `8` pour geode, `5` pour tree | Sa hauteur ou son épaisseur                                                                                                                                                                  |
| `width`         | geode                                          | entier ou intervalle         | `12`                               | L'envergure totale de la poche                                                                                                                                                               |
| `plane`         | plate, basin, spire, vent                      | `circle`, `square`           | `circle`                           | Son empreinte au sol                                                                                                                                                                         |
| `slim`          | plate, largevein, nodule                       | booléen                      | `false`                            | `true` : Plate : une couche de moins. Largevein : branches d'un seul bloc. Nodule : coque creuse. `false` : la forme normale de chacun                                                       |
| `hanging`       | spire, vent                                    | booléen                      | `false`                            | `true` : pousse vers le bas depuis un plafond au lieu de vers le haut depuis un sol. `false` : pousse vers le haut depuis un sol                                                             |
| `taper`         | spire                                          | `straight`, `bell`, `needle` | `straight`                         | Comment la largeur diminue vers la pointe. `straight` rétrécit régulièrement, `bell` garde sa largeur en bas puis chute, `needle` s'amincit aussitôt en une longue pointe                    |
| `outline`       | geode                                          | nom de bloc                  | aucun                              | Le bloc de la croûte                                                                                                                                                                         |
| `fill`          | geode                                          | nom de bloc                  | aucun                              | Ce qui remplit le milieu. Omis, le milieu est creux                                                                                                                                          |
| `middle`        | geode                                          | nom de bloc                  | aucun                              | Une coque entre le corps et `outline`, la calcite de la géode d'améthyste du jeu                                                                                                             |
| `budding`       | geode                                          | nom de bloc                  | aucun                              | Substitué aux blocs du corps qui font face au milieu creux, comme l'améthyste bourgeonnante. Exige `fill`                                                                                    |
| `buddingChance` | geode                                          | 0.0 à 1.0                    | `0.083`                            | La part de ces blocs du corps qui bourgeonnent                                                                                                                                               |
| `crystal`       | geode                                          | nom de bloc                  | aucun                              | Qui pousse dans le creux à côté d'un bloc `budding`, comme un amas d'améthyste                                                                                                               |
| `crystalChance` | geode                                          | 0.0 à 1.0                    | `0.35`                             | La part de ces endroits où il en pousse un                                                                                                                                                   |
| `crack`         | geode                                          | 0.0 à 1.0                    | `0`                                | La probabilité qu'une géode soit fendue : un tube allant du milieu vers l'extérieur à travers toutes les couches d'un côté, rempli de `fill`. Les géodes d'améthyste du jeu utilisent `0.95` |

### Placement

*formes*

| Clé                | Utilisée par            | Valeur               | Défaut                  | Rôle                                                                                                                                                                                                                                      |
| ------------------ | ----------------------- | -------------------- | ----------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surface`          | decoration, tree, spire | liste de blocs       | aucun                   | Ce sur quoi il se posera. Spire : le bloc sur lequel sa base doit reposer, ou auquel elle pend quand `hanging` vaut `true`. Une entrée désigne un bloc ou un état, sous les formes d'une [cible de remplacement](#cibles-de-remplacement) |
| `whole`            | spire, vent             | booléen              | `false`                 | `true` : placé seulement là où tous ses blocs tiennent. `false` : place les blocs qui tiennent et ignore le reste                                                                                                                         |
| `seeSky`           | decoration              | booléen              | `true`                  | `true` : ne place que là où le ciel est visible. `false` : le ciel n'a pas besoin d'être visible                                                                                                                                          |
| `checkStay`        | decoration              | booléen              | `true`                  | `true` : ne place que là où le bloc survivrait. `false` : aucune vérification de survie n'est faite                                                                                                                                       |
| `stackHeight`      | decoration              | entier ou intervalle | `1`                     | Combien en empiler les uns sur les autres                                                                                                                                                                                                 |
| `scatterX`         | decoration, tree        | entier               | `8`                     | Jusqu'où elle s'écarte sur le côté                                                                                                                                                                                                        |
| `scatterY`         | decoration, tree        | entier               | `4`                     | Jusqu'où elle s'écarte à la verticale                                                                                                                                                                                                     |
| `scatterZ`         | decoration, tree        | entier               | `8`                     | Jusqu'où elle s'écarte sur le côté                                                                                                                                                                                                        |
| `rarity`           | toute                   | entier               | aucun (`400` pour belt) | Un placement par ce nombre de chunks. Sur une ceinture, cela espace les ceintures ; sur toute autre forme, cela conditionne l'entrée entière : un seul chunk sur ce nombre tire ses `attempts`. `field` l'ignore                          |
| `rarityIsPerChunk` | toute                   | booléen              | `false`                 | `true` : `rarity` devient le nombre de placements que reçoit chaque chunk. `false` : `rarity` est un placement par ce nombre de chunks, comme ci-dessus                                                                                   |

### Arbres

*formes*

| Clé      | Utilisée par | Valeur      | Défaut  | Rôle                                                                  |
| -------- | ------------ | ----------- | ------- | --------------------------------------------------------------------- |
| `log`    | tree         | nom de bloc | aucun   | Le bloc du tronc                                                      |
| `leaves` | tree         | nom de bloc | aucun   | Le bloc de feuillage                                                  |
| `vines`  | tree         | booléen     | `false` | `true` : fait pendre des lianes aux feuilles. `false` : pas de lianes |

Un `tree` sans `log` ni `leaves` ne génère rien, et le signale dans le journal. Nommer un `structure`, ou plusieurs sous `structures`, plante ce modèle à chaque endroit au lieu d'en faire pousser un, et alors ni `log` ni `leaves` ne sont nécessaires ; un arbre à modèle lit `turns`, `mirrors`, `integrity`, `lootTable` et `locateAs` exactement comme le fait un `imprint`.

### Placer des modèles

*formes*

| Clé                | Utilisée par  | Valeur                                    | Défaut | Rôle                                                                                                                                                                                                                                                                                             |
| ------------------ | ------------- | ----------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `structure`        | imprint, tree | `namespace:name`                          | aucun  | Le modèle à placer                                                                                                                                                                                                                                                                               |
| `integrity`        | imprint, tree | 1 à 100                                   | `100`  | Pourcentage des blocs du modèle qui apparaissent réellement                                                                                                                                                                                                                                      |
| `lootTable`        | imprint, tree | `namespace:path`                          | aucun  | La table de butin dont est rempli chaque coffre du modèle placé la première fois qu'il est ouvert, ainsi que tout autre conteneur qui en accepte une, dont une boîte de shulker ou la caisse d'un mod. Couvre `structure` et chaque entrée de `structures` ; chaque coffre tire sa propre graine |
| `respawn`          | imprint       | objet                                     | aucun  | Remet le modèle placé en place après que les joueurs l'ont vidé. [Structures qui réapparaissent](#structures-qui-réapparaissent)                                                                                                                                                                 |
| `structures`       | imprint, tree | liste                                     | aucun  | Plusieurs modèles entre lesquels choisir, un seul étant placé à chaque fois. Chaque entrée est `{ "structure": "namespace:name", "weight": 3 }`, ou un nom simple pour des chances égales. Remplace `structure`                                                                                  |
| `turns`            | imprint, tree | liste                                     | toutes | Dans quel sens il peut être placé : `none`, `quarter`, `half`, `threequarter`. Les entrées peuvent porter un `weight`. Omis, les quatre sont équiprobables                                                                                                                                       |
| `turns[].turn`     | imprint, tree | `none`, `quarter`, `half`, `threequarter` | aucun  | La rotation que nomme une entrée objet de `turns`, comme dans `{ "turn": "half", "weight": 2 }`                                                                                                                                                                                                  |
| `mirrors[].mirror` | imprint, tree | `none`, `leftright`, `frontback`          | aucun  | Le retournement que nomme une entrée objet de `mirrors`, comme dans `{ "mirror": "leftright", "weight": 2 }`                                                                                                                                                                                     |
| `mirrors`          | imprint, tree | liste                                     | aucun  | Le retourne aussi : `none`, `leftright`, `frontback`, avec `weight` en option. Une entrée qui nomme son propre poids s'écrit `{ "mirror": "leftright", "weight": 2 }`, et une entrée de `turns` de même avec `turn`                                                                              |
| `at`               | imprint       | deux entiers, x et z                      | aucun  | Place exactement une fois à ces coordonnées de bloc en surface, quand ce chunk se génère, au lieu de le faire au hasard. Voir [Structures à des endroits précis](#structures-à-des-endroits-précis)                                                                                              |
| `locateAs`         | imprint, tree | texte                                     | aucun  | Enregistre chaque structure que place cette entrée sous ce nom, de sorte que `/rdplserver locate <name>` trouve la plus proche. Voir [Retrouver les structures placées](#retrouver-les-structures-placées)                                                                                       |

Pour une forme qu'aucun type intégré ne couvre, `imprint` est la solution : construisez-la comme un modèle `.nbt` et placez-le, avec `structures` pour le faire varier, `turns` et `mirrors` pour le tourner, et `integrity` pour le dissoudre en quelque chose de plus rugueux que le fichier que vous avez dessiné.

### Structures à des endroits précis

*formes*

Les structures vanilla se fixent à des endroits exacts avec `structureAt` dans les réglages `terrain`, sous forme d'entrées `structure=x,z`, une par ligne : `"structureAt": ["villages=1000,-500"]`. **Les x et z sont des coordonnées de bloc, pas de chunk**, et la structure se génère dans le chunk qui contient ce bloc. Avec `terrainAdaptation` qui pose les villages comme des rues de ville, le puits d'un village fixé se dresse sur ce bloc même, ou aussi près que son quartier le permet quand le bloc se trouve à quelques blocs du bord du quartier ; les autres structures, et les villages posés sans lui, commencent là où le jeu les ferait commencer dans ce chunk. Une entrée par instance voulue. Son espacement, sa séparation, sa distance minimale d'apparition et ses vérifications de terrain plat s'effacent tous : l'endroit est donc sous la responsabilité du pack, et deux points fixés à moins d'un chunk l'un de l'autre mettent deux structures dans le même chunk. La structure se cale sur le sol de son chunk selon les règles habituelles une fois fondée.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAt": ["villages=1000,-500"]
  }
}
```

| Réglage       | Type                     | Défaut | Rôle                                                                                                                                                                                                                                                                                                         |
| ------------- | ------------------------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `structureAt` | liste de `structure=x,z` | aucun  | Fixe une structure vanilla à un endroit exact, une entrée par instance voulue. Les x et z sont des coordonnées de bloc, et la structure se génère dans le chunk qui contient ce bloc ; son espacement, sa séparation, sa distance minimale d'apparition et ses vérifications de terrain plat s'effacent tous |

Une entrée `imprint` se fixe de la même façon avec `"at": [x, z]` dans sa forme, en plaçant exactement une fois à ces coordonnées en surface quand ce chunk se génère, au lieu de le faire au hasard. Elle se combine avec `locateAs`, de sorte qu'une structure fixée peut aussi être retrouvée.

### Retrouver les structures placées

*formes*

Une entrée `imprint` avec `"locateAs": "Crypt"` enregistre chaque structure qu'elle place sous ce nom, et `/rdplserver locate Crypt` désigne alors la plus proche, le nom étant proposé par la complétion avec Tab ; `/rdplserver goto Crypt` vous y emmène. Seules les structures déjà générées peuvent être trouvées, puisque les structures de pack sont placées au hasard à mesure que les chunks sont créés, et non sur une grille que le jeu pourrait prédire. Les noms vivent dans la sauvegarde du monde : ils survivent aux redémarrages et fonctionnent sur les serveurs. Un nom enregistré ainsi peut aussi recevoir sa propre permission avec `gotoPlaceLevels`, de sorte qu'un pack décide séparément de qui peut être emmené vers ses propres structures et vers celles de vanilla.

### Clés de champs et de filons

*formes*

| Clé         | Utilisée par | Valeur                        | Défaut                  | Rôle                                                                                                                                                                                                                                                                  |
| ----------- | ------------ | ----------------------------- | ----------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `field`     | field        | objet                         | `{ "type": "speckle" }` | Comment le champ est calculé. Mêmes clés que le `field` d'un groupe de dureté, décrites sous [Le champ](03-blocks-and-items-2.md#le-champ) : `speckle` avec `chances` et `spread`, ou `seeded` avec `cell`, `seeds`, `reach`, `arms` et `armReach`                    |
| `threshold` | field, vein  | 0.0 à 1.0                     | `0.5` (`0.4` pour vein) | L'intensité que le champ doit avoir en un bloc pour qu'il soit placé. Plus bas remplit davantage                                                                                                                                                                      |
| `fade`      | field        | entier                        | `0`                     | Estompe le haut de la bande au lieu de la terminer net : sur ce nombre de blocs du haut de la plage d'altitude, la probabilité de placement de chaque bloc diminue graduellement, avec l'aspect que le moteur donne à `deepStone` là où il rejoint le monde au-dessus |
| `pattern`   | vein         | `default`, `banded` ou `tube` | `default`               | L'apparence du gisement : un amas déformé, des couches empilées tous les quelques blocs, ou des tubes creux qui serpentent dans la roche                                                                                                                              |
| `density`   | vein         | 0.0 à 1.0                     | `1.0`                   | La part des blocs qualifiés qui sont réellement placés, une pièce lancée par bloc                                                                                                                                                                                     |
| `rich`      | vein         | nom de bloc                   | aucun                   | Placé de `richAt` vers le haut dans la plage du champ au-dessus de `threshold`, le cœur du gisement, à la place des blocs de l'entrée                                                                                                                                 |
| `poor`      | vein         | nom de bloc                   | aucun                   | Placé dans les deux cinquièmes du bas de cette plage, la frange, à la place des blocs de l'entrée ; le milieu est constitué des blocs propres à l'entrée. Si l'un des deux niveaux est omis, les blocs de l'entrée y sont placés                                      |
| `richAt`    | vein         | 0.0 à 1.0                     | `0.88`                  | Où le niveau riche commence dans cette plage : `0.88` limite le bloc riche au huitième le plus fort du gisement, un nombre plus bas épaissit le cœur riche, `1.0` ne laisse aucun bloc riche                                                                          |
| `poorAt`    | vein         | 0.0 à 1.0                     | `0.4`                   | Où commencent les blocs propres à l'entrée : en dessous, le bloc `poor` est placé, de sorte que `0.4` donne une frange des deux cinquièmes du bas et `0.0` ne laisse aucune frange pauvre. Borné par `richAt`                                                         |

Un filon `field` est la seule forme que l'on décrit plutôt que de la choisir. Il exécute le même treillis que les groupes de dureté : `seeded` avec quelques bras donne donc des nœuds aux ramifications qui s'étendent vers leurs voisins, ce qui est un filon plutôt qu'un amas, et `threshold` décide de la part qui est assez solide pour être placée :

```json
{
  "shape": {
    "type": "field",
    "threshold": 0.4,
    "field": { "type": "seeded", "cell": 10, "reach": 6.0, "arms": 3, "armReach": 5.0 }
  }
}
```

Les clés vont dans un objet `field` à part, pas à côté de `type`, puisque `type` sur la forme dit déjà `field`.

### Ceintures

*formes*

Une `belt` est une boule bien plus grande qu'un chunk, utilisée pour les régions de pierre plutôt que pour les filons de minerai. Son `radius` est la taille de la boule (32 par défaut), et chaque chunk calcule lui-même où commencent les boules proches de lui, à partir de la graine du monde et du nom de l'entrée : une ceinture sort donc entière quelle que soit la façon dont les chunks sont générés, et rien n'est jamais écrit dans un chunk voisin.

```json
{
  "shape": { "type": "belt", "radius": 32, "rarity": 400 }
}
```

Une ceinture ignore `attempts` et `spread`, puisqu'elle est placée par chunk plutôt que par tentative. `minHeight` et `maxHeight` sont la bande dans laquelle se situent les centres, et la boule s'étend de `radius` au-delà de cette bande. `replace` décide de ce qu'elle dévore, `biomes` et les limites de température et de précipitations sont vérifiés au centre : une ceinture apparaît donc en entier ou pas du tout, au lieu d'être coupée à la limite d'un biome.

Le coût croît avec le cube de `radius`, et une `rarity` basse le multiplie : partez des valeurs par défaut et augmentez le rayon lentement.

### Champs

*formes*

Un `field` ne place rien en un point et tout en même temps. Au lieu de choisir un emplacement et de bâtir une forme autour, il pose une question à chaque bloc du chunk, entre `minHeight` et `maxHeight`, et place là où la réponse atteint au moins `threshold`. C'est la même question que celle des groupes de dureté, de sorte que les deux décrivent les mêmes filons et qu'un pack peut faire un groupe et une entrée qui s'accordent.

```json
{
  "block": "mypack:sulfur_ore",
  "replace": ["minecraft:stone"],
  "minHeight": 8,
  "maxHeight": 48,
  "shape": {
    "type": "field",
    "threshold": 0.6,
    "field": { "type": "speckle", "spread": 0.15 }
  }
}
```

| Clé         | Requis | Valeur    | Défaut | Rôle                                                                             |
| ----------- | ------ | --------- | ------ | -------------------------------------------------------------------------------- |
| `threshold` | non    | 0.0 à 1.0 | `0.5`  | Intensité que le champ doit atteindre pour qu'un bloc soit placé                 |
| `field`     | oui    | objet     | aucun  | Le même objet qu'un groupe de dureté, avec les mêmes types `speckle` et `seeded` |

Un `threshold` bas retient la majeure partie du champ et donne de larges veines ; un `threshold` haut ne retient que le cœur de chaque amas et donne de petites poches éparses. Avec `speckle`, vous obtenez de nombreuses petites mouchetures ; avec `seeded`, des taches plus rondes ou, dès qu'il a des bras, des nœuds dont les ramifications s'étirent entre eux.

Comme une ceinture, un champ ignore `attempts` et `spread`, puisqu'il est interrogé par chunk et non par tentative, et il n'écrit jamais dans un chunk voisin. Il est calculé à partir de la graine du monde et du nom propre de l'entrée : la même graine donne donc toujours les mêmes filons, et deux entrées de noms différents ne s'alignent jamais. `replace`, `adjacent`, `biomes` et les limites de climat s'appliquent comme d'habitude.

## Propagations

*générer le monde*

Un bloc `spread` avec un `type`.

Chaque clé est montrée d'un coup. Un vrai fichier n'écrit que celles dont il a besoin. Une clé marquée pour un type n'est lue que par ce type.

```json
{
  "spread": {
    "type": "centered",
    "center": 32,
    "range": 12,
    "smoothness": 3,
    "veinHeight": 24,
    "veinDiameter": 12,
    "verticalDensity": 16,
    "horizontalDensity": 32,
    "offsetMin": 0,
    "offsetMax": 2,
    "ceiling": false
  }
}
```

| Type        | Où elle place les choses                                                |
| ----------- | ----------------------------------------------------------------------- |
| `even`      | N'importe où entre les altitudes, de façon uniforme. Le défaut          |
| `centered`  | Pondérée vers une altitude, de plus en plus clairsemée avec la distance |
| `sprawl`    | Filons fractals couvrant une plage d'altitudes                          |
| `terrain`   | Suit la surface                                                         |
| `cavern`    | Sur le sol des grottes, ou leur plafond                                 |
| `submerged` | Sous l'eau ou un autre fluide                                           |

| Clé                 | Utilisée par | Valeur                           | Défaut                            | Rôle                                                                                                                                                                                                                                                                                                             |
| ------------------- | ------------ | -------------------------------- | --------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`              | tous         | l'une des propagations ci-dessus | `even`                            | Quelle propagation                                                                                                                                                                                                                                                                                               |
| `center`            | centered     | entier                           | milieu de la plage d'altitudes    | L'altitude autour de laquelle elle se concentre                                                                                                                                                                                                                                                                  |
| `range`             | centered     | entier                           | la moitié de la plage d'altitudes | Jusqu'où elle s'étend à partir de cette altitude                                                                                                                                                                                                                                                                 |
| `smoothness`        | centered     | 1 à 8                            | `2`                               | Combien de tirages de `range` sont additionnés. La bande s'étend d'environ `range` fois la moitié de ce nombre autour de `center`, donc chaque tirage l'élargit, et davantage de filons se regroupent près de `center` à l'intérieur. À la valeur par défaut `2`, la bande s'étend de `range` dans les deux sens |
| `veinHeight`        | sprawl       | entier                           | la plage d'altitudes              | La hauteur d'un filon                                                                                                                                                                                                                                                                                            |
| `veinDiameter`      | sprawl       | entier                           | `12`                              | La largeur d'un filon                                                                                                                                                                                                                                                                                            |
| `verticalDensity`   | sprawl       | 1 à 100                          | `16`                              | La compacité à la verticale                                                                                                                                                                                                                                                                                      |
| `horizontalDensity` | sprawl       | 1 à 100                          | `32`                              | La compacité à l'horizontale                                                                                                                                                                                                                                                                                     |
| `offsetMin`         | terrain      | entier                           | `0`                               | Décalage minimal par rapport à la surface                                                                                                                                                                                                                                                                        |
| `offsetMax`         | terrain      | entier                           | `offsetMin`                       | Décalage maximal par rapport à la surface                                                                                                                                                                                                                                                                        |
| `ceiling`           | cavern       | booléen                          | `false`                           | `true` : s'accrocher au plafond de la grotte plutôt qu'au sol. `false` : s'accrocher au sol                                                                                                                                                                                                                      |

## Cartes de structures

*générer le monde*

Une carte de structures assemble des modèles en un seul bâtiment nommé sur une grille, bien au-delà de la limite de 48 blocs d'un seul fichier `.nbt`. Chaque couche est dessinée en rangées de caractères uniques, un caractère par cellule, et s'empile d'une hauteur de cellule au-dessus de la couche précédente. Au plus 8 couches de 8 par 8 cellules, soit 256 blocs de côté avec la cellule par défaut de 32.

`<namespace>/structuremaps/*.json`

```json
{
  "cell": 32,
  "ground": 0,
  "spacing": 64,
  "chance": 25,
  "dimensions": ["minecraft:overworld"],
  "layers": [
    {
      "palette": { "a": "mypack:keep_base", "b": ["mypack:wall=3", "mypack:wall_broken=1"] },
      "map": ["aba",
              "b.b",
              "aba"]
    },
    {
      "palette": { "a": "mypack:keep_top" },
      "map": [".a.",
              "...",
              ".a."]
    }
  ]
}
```

```json
{
  "cell": 32,
  "at": [1000, -500],
  "layers": [
    { "palette": { "a": "mypack:keep_base" }, "map": ["a"] }
  ]
}
```

Une carte peut aussi s'enfoncer sous le terrain et remplir les spawners et les coffres que contiennent ses modèles :

```json
{
  "cell": 24,
  "depth": [8, 20],
  "spacing": 48,
  "chance": 30,
  "spawners": ["minecraft:zombie=3", "minecraft:skeleton=2", "mypack:angry_cow"],
  "loot": "minecraft:chests/simple_dungeon",
  "layers": [
    {
      "palette": { "a": "mypack:dungeon_rooms" },
      "map": ["aa",
              "aa"]
    }
  ]
}
```

| Réglage                  | Type                           | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------------------ | ------------------------------ | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cell`                   | nombre                         | `32`    | Le pas de la grille en blocs, jusqu'à 48. Un modèle plus petit que la cellule se place au coin de la cellule, de sorte que les pièces pleine taille se jouxtent sans raccord visible                                                                                                                                                                                                                                                |
| `ground`                 | nombre                         | `0`     | Quelle couche pose son sol à la surface du terrain. Les couches qui la précèdent creusent vers le bas, ce qui donne des sous-sols au bâtiment                                                                                                                                                                                                                                                                                       |
| `at`                     | deux nombres                   | aucun   | Épingle une copie à des coordonnées de bloc exactes, comme `structureAt` épingle un village                                                                                                                                                                                                                                                                                                                                         |
| `spacing`                | nombre                         | `0`     | Disperse des copies sur une grille espacée d'autant de chunks, avec un décalage aléatoire tiré de la graine du monde. `0` n'en disperse aucune, donc une carte avec seulement `at` ne se construit qu'une fois                                                                                                                                                                                                                      |
| `chance`                 | nombre                         | `100`   | Le pourcentage d'emplacements de la grille qui construisent une copie                                                                                                                                                                                                                                                                                                                                                               |
| `depth`                  | nombre ou deux nombres         | aucun   | Enfonce le bâtiment sous le terrain : le sol de la couche `ground` se trouve à autant de blocs sous la surface échantillonnée, au lieu d'être à sa hauteur. Deux nombres donnent un minimum et un maximum, et chaque copie tire le sien à partir de la graine du monde. S'applique aux copies que la carte disperse ou épingle avec `at` ; une carte qu'un village ou une ville place pose toujours sa couche `ground` à la surface |
| `spawners`               | liste d'ids d'entité           | aucun   | Le mob de chaque spawner des modèles de la carte qui a été enregistré sans mob ou avec un simple cochon. Une entrée peut porter un poids, comme `id=2` ; un spawner enregistré avec un autre mob qu'un cochon le garde. Un id qu'aucun registre ne connaît (la variante d'entité d'un pack quand `vanillaClients` vaut `true`) est écarté du tirage                                                                                 |
| `loot`                   | id de table de butin           | aucun   | La table de butin de chaque coffre et coffre piégé des modèles de la carte qui a été enregistré sans table de butin et sans objets ; un coffre enregistré avec l'un des deux le garde                                                                                                                                                                                                                                               |
| `respawn`                | objet                          | aucun   | Remet le bâtiment en place après que les joueurs l'ont vidé. [Structures qui réapparaissent](#structures-qui-réapparaissent)                                                                                                                                                                                                                                                                                                        |
| `dimensions`             | liste d'ids de dimension       | toutes  | Où la carte peut se construire, y compris dans les dimensions propres à un pack                                                                                                                                                                                                                                                                                                                                                     |
| `dimensionsAreBlacklist` | `true`/`false`                 | `false` | `true` : `dimensions` nomme les dimensions à éviter. `false` : il nomme les seules où construire                                                                                                                                                                                                                                                                                                                                    |
| `biomes`                 | liste d'identifiants de biomes | toutes  | Biomes où la carte peut se construire, vérifiés au centre de son emprise. Un nom sans espace de noms correspond au biome de ce nom, dans n'importe quel espace de noms, et `#` désigne un tag de biome                                                                                                                                                                                                                              |
| `biomeTypes`             | liste de texte                 | toutes  | Types de biomes (`FOREST`, `SANDY`, `OCEAN`) où la carte peut se construire, ajoutés à `biomes`                                                                                                                                                                                                                                                                                                                                     |
| `biomesAreBlacklist`     | booléen                        | `false` | `true` : `biomes` et `biomeTypes` sont ceux à éviter. `false` : ce sont ceux à utiliser                                                                                                                                                                                                                                                                                                                                             |
| `minDistanceFromSpawn`   | nombre                         | `0`     | Aucune copie ne se construit à moins de ce nombre de blocs du point d'apparition du monde                                                                                                                                                                                                                                                                                                                                           |
| `noOceans`               | booléen                        | `false` | `true` : aucune copie ne se construit là où le centre de l'emprise est un biome océanique                                                                                                                                                                                                                                                                                                                                           |
| `layers`                 | liste                          | aucun   | Les couches, de bas en haut, chacune avec une `palette` et une `map`                                                                                                                                                                                                                                                                                                                                                                |

Une palette désigne des modèles par leur clé de registre, depuis le dossier `<namespace>/structures/` d'un pack.

| Valeur                                      | Rôle                                                                                                                                                                                                      |
| ------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"a": "mypack:keep"`                        | Chaque cellule `a` de cette couche place ce modèle                                                                                                                                                        |
| `"a": ["mypack:wall=3", "mypack:broken=1"]` | Chaque cellule `a` tire dans la liste selon le poids, à partir de la graine du monde et de l'emplacement de la cellule : deux copies du bâtiment diffèrent, mais le même monde construit toujours la même |
| `.`                                         | Une cellule vide, rien n'est placé                                                                                                                                                                        |

Chaque copie tire l'une des quatre orientations à partir de la graine du monde et tout le bâtiment tourne d'un bloc, modèles compris, de sorte que les murs qui se rejoignent d'une cellule à l'autre se rejoignent toujours ; une carte tourne mais ne se reflète jamais. La couche de sol pose son plancher à la surface du terrain échantillonnée sous le milieu du bâtiment, et toute la carte partage cette unique hauteur. Une carte dispersée est une structure à part entière pour le jeu, placée par un ensemble de structures écrit pour vous : chaque chunk ne construit donc que sa propre tranche de la grille, et un bâtiment s'étendant sur de nombreux chunks arrive sans génération en cascade, quel que soit l'ordre de chargement des chunks. Une [parcelle de village](#parcelles-de-village) de type `template` peut aussi désigner une carte comme `structure`, ce qui fait du composite un bâtiment de ville.

Une carte creuse le terrain : chaque bloc qu'un modèle contient, air compris, remplace ce qui s'y trouvait, tandis qu'une cellule vide ou l'espace autour d'un modèle plus petit reste plein ; il faut donc donner à chaque salle son air dans le modèle et à un puits ses cellules jusqu'à la surface.

## Structures qui réapparaissent

*générer le monde*

Une structure peut revenir une fois que les joueurs l'ont vidée : ses coffres se remplissent à nouveau, ses générateurs se remettent en place, ses monstres reviennent, et les murs cassés peuvent être reconstruits. Ajoutez un objet `respawn` à une carte de structures, une région de grottes, une parcelle de village ou au `shape` d'une entrée `imprint` de worldgen.

```json
{
  "cell": 24,
  "at": [128, -64],
  "loot": "minecraft:chests/simple_dungeon",
  "respawn": { "after": 1200, "playerDistance": 48, "loot": "emptied", "rebuild": "broken" },
  "layers": [
    {
      "palette": { "a": "mypack:crypt" },
      "map": ["a"]
    }
  ]
}
```

| Réglage          | Type       | Défaut    | Rôle                                                                                                                                                                                                                                                                         |
| ---------------- | ---------- | --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `after`          | nombre     | aucun     | Secondes entre une réinitialisation et la suivante, comptées à partir de la construction de la structure. Au moins `10` ; `0` désactive la réapparition. Obligatoire                                                                                                         |
| `playerDistance` | nombre     | `64`      | Aucune réinitialisation tant qu'un joueur se trouve à moins de ce nombre de blocs de la structure, jusqu'à `256` ; elle réessaie 15 secondes plus tard                                                                                                                       |
| `loot`           | texte      | `emptied` | Quels coffres se remplissent à nouveau à partir de la table de butin avec laquelle ils ont été construits, comme indiqué ci-dessous                                                                                                                                          |
| `spawners`       | booléen    | `true`    | `true` : remet chaque générateur comme il a été construit, monstre et minutage compris. `false` : les générateurs ne sont pas remis                                                                                                                                          |
| `mobs`           | booléen    | `true`    | `true` : remet les monstres que contient le modèle. Imprints et régions de grottes uniquement. `false` : les monstres ne sont pas remis                                                                                                                                      |
| `mobCap`         | nombre     | `0`       | Le nombre maximal de types de monstres du modèle vivants dans la structure après une réinitialisation, jusqu'à `64`. `0` en laisse autant que le modèle en contient                                                                                                          |
| `rebuild`        | texte      | `none`    | Quels blocs sont remis en place, comme indiqué ci-dessous                                                                                                                                                                                                                    |
| `keepPortals`    | true/false | `false`   | `true` : une reconstruction laisse seuls chaque bloc de portail et chaque bloc de portway présent dans la structure, de sorte qu'un passage qui y est placé survit. S'applique aux cartes de structures, aux villages, aux empreintes, aux régions de grottes et aux donjons |
| `skipClaimed`    | true/false | `false`   | `true` : aucune remise à zéro n'a lieu tant qu'un chunk couvert par la structure est réclamé par un joueur ou une équipe ; elle réessaie 15 secondes plus tard                                                                                                               |

| Valeur              | Rôle                                                                                                                                              |
| ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `loot: "none"`      | Les coffres restent intacts                                                                                                                       |
| `loot: "emptied"`   | Seul un coffre sans rien à l'intérieur se remplit ; un coffre qui contient encore des objets les garde                                            |
| `loot: "all"`       | Chaque coffre est vidé puis rempli à nouveau                                                                                                      |
| `rebuild: "none"`   | Aucun bloc n'est remis en place                                                                                                                   |
| `rebuild: "broken"` | Un bloc du modèle n'est remis que là où il y a désormais de l'air ou quelque chose de remplaçable, pour que les constructions des joueurs restent |
| `rebuild: "full"`   | Chaque bloc du modèle est posé à nouveau, par-dessus ce qui se trouve là                                                                          |

Seuls les coffres qui avaient une table de butin au moment de la construction de la structure se remplissent. Une réinitialisation attend que chaque chunk couvert par la structure soit chargé, et ne charge ni ne génère jamais de chunk ; une structure en terrain non chargé se réinitialise dès qu'un joueur s'en approche de nouveau. Les structures construites avant que le pack ajoute `respawn` ne sont pas suivies. Tout tourne sur le serveur, les joueurs n'ont rien à installer.

## Donjons procéduraux

*génération du monde*

Un donjon est un bâtiment enterré sur plusieurs niveaux, fait de salles, de couloirs et de puits. Le mod le planifie à partir de la graine du monde au lieu de le reproduire depuis des modèles, si bien qu'une même graine donne le même donjon. Chaque chunk n'écrit que sa propre part du donjon, et un chunk ne charge ni ne génère jamais un voisin pour terminer sa part. RDPL ne fournit aucun thème de donjon : un pack doit en fournir au moins un, sans quoi ses donjons ne placent rien. L'apparence, les monstres et le butin d'un donjon viennent tous de son thème.

`<namespace>/dungeons/*.json` pour les donjons, `<namespace>/dungeonthemes/*.json` pour les thèmes

### Fichier de donjon

```json
{
  "name": "Old Crypt",
  "themes": ["mypack:stone_crypt=3", "mypack:mossy_crypt=2", "mypack:sand_tomb"],
  "dimensions": ["minecraft:overworld"],
  "chance": 75,
  "minDistance": 600,
  "minDistanceFromSpawn": 200,
  "noOceans": true,
  "biomeTypes": ["ocean", "river"],
  "biomesAreBlacklist": true,
  "locateAs": "Crypt",
  "sizes": [
    { "name": "small", "weight": 30, "footprint": 80, "levels": [2, 5], "rooms": [10, 20] },
    { "name": "large", "weight": 25, "footprint": 144, "levels": [6, 9], "rooms": [20, 40] }
  ],
  "surfaceBuffer": 7,
  "levelHeight": [5, 8],
  "roomSize": [5, 15],
  "corridor": { "width": 3, "height": 3 },
  "loops": 25,
  "rolls": { "pillars": "some", "liquids": { "none": 5, "few": 30, "some": 50, "plenty": 20 }, "naturals": "few" },
  "roomKinds": [
    { "kind": "hall", "weight": 10 },
    { "kind": "library", "weight": 2, "maxPerDungeon": 3, "minSize": [7, 7], "height": [5, 7],
      "decor": ["shelves", "carpet", "cobweb"], "loot": "library", "mobs": "weak" }
  ],
  "entrance": { "types": ["simple=2", "spiral=2", "toproom=3"], "topRoomTemplates": ["mypack:crypt_ruin=2"], "extra": "few" },
  "boss": { "templates": ["mypack:boss_hall"], "size": [12, 12], "height": [8, 10], "mob": "boss", "loot": "boss" },
  "shafts": ["ladder=2", "spiral=2", "stairs=1"],
  "difficulty": "norm",
  "support": { "depth": 12 },
  "decay": { "base": 20, "perDepth": 25 },
  "levelRules": [
    { "fromDepth": 0.5, "theme": "mypack:deep_crypt", "lootBonus": 1 }
  ],
  "respawn": { "after": 3600, "playerDistance": 64, "loot": "emptied", "spawners": true, "rebuild": "broken" }
}
```

| Clé                      | Type                                  | Défaut                           | Ce qu'il fait                                                                                                                                                                                                                                                                           |
| ------------------------ | ------------------------------------- | -------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`               | booléen                               | `false`                          | `true` : le donjon est aussi construit dans les chunks sauvegardés avant son existence, lorsque le réglage `retrogen` est activé. Chaque chunk l'enregistre avec un jeton qui lui est propre, et un chunk revendiqué par une carte de structures est ignoré. Voir [Retrogen](#retrogen) |
| `name`                   | texte                                 | le nom du fichier                | Nom dans les logs                                                                                                                                                                                                                                                                       |
| `themes`                 | liste de `id` ou `id=poids`           | aucun, obligatoire               | Le réservoir de thèmes. Chaque site en tire un. Un thème que le biome, la dimension ou la hauteur du site refuse est écarté. S'il n'en reste aucun, le site n'a pas de donjon                                                                                                           |
| `dimensions`             | liste d'identifiants de dimension     | l'Overworld                      | Dimensions où le donjon peut se générer                                                                                                                                                                                                                                                 |
| `dimensionsAreBlacklist` | true/false                            | `false`                          | `true` : transforme `dimensions` en liste des dimensions à éviter. `false` : `dimensions` est la liste des dimensions autorisées                                                                                                                                                        |
| `chance`                 | 1 à 100                               | `75`                             | Pourcentage de sites qui abritent un donjon, tiré une fois par site à partir de la graine du monde                                                                                                                                                                                      |
| `minDistance`            | 0 à 100000 blocs                      | `600`                            | Distance minimale entre deux sites de ce donjon, ou de son `group`, mesurée sur le plus grand de x et z                                                                                                                                                                                 |
| `group`                  | texte                                 | l'identifiant propre du donjon   | Les donjons d'un même groupe espacent leurs sites selon le plus grand `minDistance` du groupe                                                                                                                                                                                           |
| `minDistanceFromSpawn`   | 0 à 100000 blocs                      | `0`                              | Un site aussi proche du point d'apparition du monde est refusé                                                                                                                                                                                                                          |
| `noOceans`               | true/false                            | `true`                           | `true` : refuse un site dont le biome central est un océan. `false` : un site au centre océanique est autorisé                                                                                                                                                                          |
| `biomes`                 | liste d'identifiants de biome         | aucun                            | Filtre de biomes, comme pour les entrées de worldgen                                                                                                                                                                                                                                    |
| `biomeTypes`             | liste de types de biome               | aucun                            | Filtre de biomes par mot de type, comme `ocean` ou `river`. Les thèmes ajoutent leurs propres filtres                                                                                                                                                                                   |
| `biomesAreBlacklist`     | true/false                            | `false`                          | `true` : transforme `biomes` et `biomeTypes` en biomes à éviter. `false` : `biomes` et `biomeTypes` sont les biomes autorisés                                                                                                                                                           |
| `at`                     | `[x, z]`, ou une liste de ces couples | aucun                            | Fixe un donjon à des coordonnées de blocs exactes. Ignore `chance`, `minDistance` et le filtre de biome, comme `at` fixe une carte de structures                                                                                                                                        |
| `locateAs`               | texte                                 | aucun                            | Enregistre chaque site sous ce nom, pour que `/locate <nom>` le trouve. Fonctionne avant que le chunk soit généré                                                                                                                                                                       |
| `sizes`                  | liste d'objets de taille              | les quatre tailles intégrées     | Le tirage de taille de chaque site. Voir le tableau des tailles                                                                                                                                                                                                                         |
| `shrink`                 | 0 à 100 pour cent                     | `0`                              | Le champ de chaque niveau est inférieur de ce pourcentage à celui du dessus, jusqu'à un plancher de la moitié de l'emprise                                                                                                                                                              |
| `surfaceBuffer`          | 0 à 64 blocs                          | `7`                              | Couverture pleine entre le plafond du niveau supérieur et la surface                                                                                                                                                                                                                    |
| `minY`                   | y de bloc                             | le plancher du monde             | Le plancher le plus bas qu'un niveau peut prendre. Les niveaux qui ne tiennent plus ne sont pas construits                                                                                                                                                                              |
| `levelHeight`            | `[min, max]`, 4 à 64                  | `[5, 8]`                         | Hauteur en blocs d'un niveau, du sol au plafond. La hauteur tirée vaut par niveau. Les salles sont bornées à elle moins 2                                                                                                                                                               |
| `roomSize`               | `[min, max]`, 3 à 64                  | `[5, 15]`                        | Plage de largeur et de profondeur des salles. Un minimum inférieur à la largeur du couloir plus 2 est relevé à cette valeur, et le log le signale                                                                                                                                       |
| `corridor`               | `{ "width", "height" }`               | `{ 3, 3 }`                       | Taille des liaisons entre salles. La largeur va de 1 à 5. La hauteur va de 2 jusqu'au `levelHeight` le plus bas moins 2                                                                                                                                                                 |
| `loops`                  | 0 à 100 pour cent                     | `25`                             | Liaisons supplémentaires entre salles au-delà de l'arbre couvrant, en proportion des paires de voisines possibles                                                                                                                                                                       |
| `rolls`                  | objet élément vers degré              | aucun                            | Degrés des 13 tirages, comme listé ci-dessous. Tiré une fois par donjon. Un tirage omis vaut `none`                                                                                                                                                                                     |
| `roomKinds`              | liste d'objets de type de salle       | un `hall`                        | Les types de salles et leurs poids. Voir Types de salles                                                                                                                                                                                                                                |
| `entrance`               | objet                                 | `{ "types": ["simple"] }`        | Comment le donjon atteint la surface. Voir Entrée, boss et puits                                                                                                                                                                                                                        |
| `boss`                   | objet                                 | aucun                            | La salle du boss. Voir Entrée, boss et puits                                                                                                                                                                                                                                            |
| `shafts`                 | liste de `type` ou `type=weight`      | `ladder`                         | Les types de liaison entre niveaux : `ladder`, `spiral` et `stairs`                                                                                                                                                                                                                     |
| `difficulty`             | nom de préréglage ou objet            | `"norm"`                         | Combien de salles ont des monstres, comment les rangs grimpent et à quelle fréquence les générateurs apparaissent. Voir le tableau des préréglages                                                                                                                                      |
| `support`                | objet, `true` ou `false`              | `{ "depth": 8 }`                 | Jusqu'où une colonne est remplie sous un sol au-dessus de l'air ou d'un liquide. `false` désactive la passe                                                                                                                                                                             |
| `decay`                  | objet                                 | `{ "base": 15, "perDepth": 20 }` | Force des blocs de dégradation : `base` est le départ et `perDepth` s'ajoute avec la profondeur. Chacun va de 0 à 100                                                                                                                                                                   |
| `levelRules`             | liste                                 | aucun                            | Surcharges par profondeur. Voir Règles de profondeur                                                                                                                                                                                                                                    |
| `respawn`                | objet                                 | aucun                            | Le même objet que dans Structures qui réapparaissent. S'applique à tout le donjon                                                                                                                                                                                                       |

L'objet de taille fixe la forme de chaque taille. Les clés d'une taille sont :

```json
{ "sizes": [
  { "name": "small", "weight": 30, "footprint": 80, "levels": [2, 5], "rooms": [10, 20] },
  { "name": "medium", "weight": 25, "footprint": 112, "levels": [4, 7], "rooms": [15, 30] },
  { "name": "large", "weight": 25, "footprint": 144, "levels": [6, 9], "rooms": [20, 40] },
  { "name": "vast", "weight": 20, "footprint": 176, "levels": [8, 11], "rooms": [25, 50] }
] }
```

| Clé           | Type                  | Défaut                          | Ce qu'il fait                                                                                                                                                                                                                                                                                                            |
| ------------- | --------------------- | ------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`        | texte                 | `size` et sa position           | Nom dans les logs                                                                                                                                                                                                                                                                                                        |
| `weight`      | 1 à 1000000           | `1`                             | La part de la taille dans le tirage de taille                                                                                                                                                                                                                                                                            |
| `footprint`   | 48 à 176 blocs        | `112`                           | Côté du champ carré où reposent les niveaux                                                                                                                                                                                                                                                                              |
| `levels`      | `[min, max]`, 1 à 64  | `[4, 7]`                        | Nombre de niveaux, tiré uniformément                                                                                                                                                                                                                                                                                     |
| `rooms`       | `[min, max]`, 1 à 400 | `[15, 30]`                      | Salles par niveau, tirées uniformément                                                                                                                                                                                                                                                                                   |
| `maxRoomSize` | 3 à 64                | maximum de `roomSize` du donjon | Plus grande largeur ou profondeur d'une salle simple à cette taille. Elle ne peut pas dépasser le maximum de `roomSize` du donjon ; en dessous de son minimum, elle est ignorée. Les salles-modèles et la `size` d'un boss gardent leur propre taille, et un type de salle dont `minSize` est plus grand devient un hall |

Un préréglage de difficulté fixe les valeurs par défaut du volet monstres d'un donjon. Un objet peut nommer un `preset` comme base, puis modifier n'importe laquelle des clés ci-dessous.

```json
{ "difficulty": { "preset": "hard", "spawners": 40, "entranceMobs": false } }
```

| Préréglage ou clé | Générateurs | Promotion | Rang max | Rang de nœud | Rang du boss | Blocs par générateur | Monstres d'entrée |
| ----------------- | ----------- | --------- | -------- | ------------ | ------------ | -------------------- | ----------------- |
| `baby`            | 30          | 0         | 0        | 0            | 0            | 371                  | `false`           |
| `noob`            | 40          | 10        | 1        | 1            | 1            | 248                  | `false`           |
| `norm`            | 50          | 20        | 1        | 1            | 2            | 180                  | `false`           |
| `hard`            | 60          | 30        | 2        | 2            | 3            | 136                  | `true`            |
| `nuts`            | 70          | 50        | 2        | 2            | 4            | 50                   | `true`            |

Chaque clé qu'un objet omet vient de son préréglage, et de `norm` quand il n'en nomme aucun. Les niveaux vont de 0 pour `common` à 4 pour `boss`.

| Clé                | Type              | Défaut               | Ce qu'il fait                                                                                                                                                                                                                     |
| ------------------ | ----------------- | -------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `preset`           | nom de préréglage | `norm`               | Le préréglage que modifient les autres clés                                                                                                                                                                                       |
| `spawners`         | 0 à 100           | depuis le préréglage | Pourcentage de salles qui ont des monstres                                                                                                                                                                                        |
| `promote`          | 0 à 100           | depuis le préréglage | Chance par pas, en pour cent, qu'une salle monte d'un rang de monstre                                                                                                                                                             |
| `maxTier`          | 0 à 4             | depuis le préréglage | Rang le plus haut auquel la promotion élève une salle ordinaire. Aucune salle du niveau le plus profond n'est sous la moitié de celui-ci, arrondie vers le bas, et les niveaux au-dessus montent vers cette valeur au même rythme |
| `nodeTier`         | 0 à 4             | depuis le préréglage | Rang le plus bas des salles où plusieurs chemins se rejoignent                                                                                                                                                                    |
| `bossTier`         | 0 à 4             | depuis le préréglage | Rang le plus haut auquel la promotion élève ces salles de jonction. La salle du boss prend son rang du monstre boss                                                                                                               |
| `blocksPerSpawner` | 1 à 100000        | depuis le préréglage | Densité des générateurs, en blocs de donjon par générateur                                                                                                                                                                        |
| `entranceMobs`     | true ou false     | depuis le préréglage | `true` : la salle d'entrée reçoit des monstres quand son type de salle ne fixe pas de nombre de générateurs. `false` : elle n'en reçoit aucun dans ce cas                                                                         |

Les 13 tirages nomment chacun une caractéristique. Un degré fixe la chance que la caractéristique apparaisse, comme le montre le tableau suivant.

```json
{ "rolls": { "pillars": "some", "liquids": { "none": 5, "few": 30, "some": 50, "plenty": 20 }, "naturals": "few" } }
```

| Tirage        | Ce qu'il pilote                                                                                                                           |
| ------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `outside`     | Une salle peut ouvrir un trou d'effondrement vers la surface                                                                              |
| `liquids`     | Mares dans les fosses et dans certaines salles                                                                                            |
| `subrooms`    | Cloisons qui coupent une salle en deux                                                                                                    |
| `islands`     | Îlots posés dans les fosses                                                                                                               |
| `pillars`     | Piliers dans les salles                                                                                                                   |
| `symmetry`    | Un jumeau miroir d'un pilier ou d'une mare                                                                                                |
| `variability` | Une salle peut prendre une autre variante de bloc de son thème                                                                            |
| `degeneracy`  | La dégradation que subissent les blocs de la salle                                                                                        |
| `complexity`  | Combien de caractéristiques chaque salle essaie d'obtenir                                                                                 |
| `vertical`    | De combien la hauteur des salles varie dans un niveau, et à quelle fréquence une salle s'enfonce d'un ou deux blocs sous le sol du niveau |
| `entrances`   | Puits supplémentaires depuis d'autres salles du niveau supérieur jusqu'à la surface, utilisés quand `entrance.extra` n'est pas défini     |
| `fences`      | Clôtures autour des fosses et des trous d'effondrement                                                                                    |
| `naturals`    | Une salle en boîte simple devient une salle de caverne                                                                                    |

| Degré    | Chance |
| -------- | ------ |
| `none`   | 0      |
| `few`    | 10     |
| `some`   | 30     |
| `plenty` | 50     |
| `heaps`  | 90     |
| `always` | 100    |

Un degré s'écrit aussi comme un objet de poids, tel que `{ "none": 5, "few": 30 }`, qui tire un degré par donjon selon le poids. Un objet ne contenant que des zéros est une erreur et est ignoré.

### Types de salles

Les types de salles fixent ce que contient chaque salle. Un donjon sans `roomKinds` reçoit un seul type `hall` simple.

```json
{ "roomKinds": [
  { "kind": "hall", "weight": 10 },
  { "kind": "library", "weight": 2, "maxPerDungeon": 3, "minSize": [7, 7], "height": [5, 7],
    "decor": ["shelves", "carpet", "cobweb"], "loot": "library", "mobs": "weak" },
  { "kind": "shrine", "weight": 2, "templates": ["mypack:shrine_a=2", "mypack:shrine_b"], "maxPerLevel": 1 }
] }
```

| Clé                    | Type                                               | Défaut                        | Ce qu'il fait                                                                                                                                                                                      |
| ---------------------- | -------------------------------------------------- | ----------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`                 | texte                                              | obligatoire                   | Le nom dans les logs. `hall` est la salle simple                                                                                                                                                   |
| `weight`               | 1 à 1000000                                        | `1`                           | La part du type dans le tirage de chaque salle                                                                                                                                                     |
| `minLevel`, `maxLevel` | 0 à 64                                             | n'importe quel niveau         | Les niveaux où il peut apparaître, en comptant depuis le haut à 0                                                                                                                                  |
| `maxPerDungeon`        | 0 à 100000                                         | aucun                         | Le plus grand nombre de salles de ce type dans un donjon. Appliqué pendant la planification, donc la limite est exacte                                                                             |
| `maxPerLevel`          | 0 à 100000                                         | aucun                         | Le plus grand nombre de salles de ce type sur un niveau                                                                                                                                            |
| `minSize`              | `[x, z]`                                           | le minimum de taille de salle | L'emprise la plus petite dont le type a besoin. Une salle placée dans un emplacement trop petit revient à `hall`                                                                                   |
| `height`               | `[min, max]`, 3 à 64                               | la hauteur du niveau moins 2  | Hauteur intérieure de la salle                                                                                                                                                                     |
| `shapes`               | liste de `type` ou `type=weight`                   | `box`                         | La forme de la salle : `box`, `pillared`, `ring`, `pit`, `cross` ou `cave`                                                                                                                         |
| `templates`            | liste de `id` ou `id=weight`                       | aucun                         | Modèles de structure pour ce type. Chaque salle du type en tire un. Voir Modèles dans les donjons                                                                                                  |
| `yOffset`              | -64 à 64                                           | `0`                           | De combien au-dessus du sol du niveau se trouve la rangée 0 du modèle                                                                                                                              |
| `turns`                | liste de `none`, `quarter`, `half`, `threequarter` | n'importe lequel              | Les tours qu'un modèle peut prendre, comme dans un imprint                                                                                                                                         |
| `decor`                | liste de noms de décorateurs                       | aucun                         | Les décorateurs du thème à exécuter dans la salle. Voir Décorateurs du thème                                                                                                                       |
| `mobs`                 | texte                                              | `common`                      | Le rang de monstre ou le groupe d'apparition du thème pour les générateurs de la salle                                                                                                             |
| `loot`                 | texte                                              | `basic`                       | L'ensemble de butin du thème pour les coffres de la salle                                                                                                                                          |
| `spawners`             | 0 à 100 pour cent, ou `[min, max]`                 | depuis `difficulty`           | Générateurs par salle. Un nombre est une chance, et une paire est une plage de quantité                                                                                                            |
| `chests`               | 0 à 100 pour cent, ou `[min, max]`                 | depuis `difficulty`           | Coffres par salle, sous les mêmes formes que `spawners`                                                                                                                                            |
| `rolls`                | objet                                              | les tirages du donjon         | Degrés qui ne surchargent que ce type                                                                                                                                                              |
| `decay`                | 0 à 100 pour cent, ou true/false                   | `0`                           | Pourcentage ajouté à la force de dégradation dans les salles de ce type. Sur un type à modèle, `true` laisse la dégradation toucher les blocs propres du modèle, ce qu'elle ne fait pas par défaut |
| `node`                 | true/false                                         | `false`                       | `true` : marque la salle comme nœud, qui reçoit un rang de monstre plus élevé et un coffre supplémentaire. `false` : la salle n'est pas un nœud                                                    |

### Entrée, boss et puits

```json
{ "entrance": { "types": ["simple=2", "spiral=2", "toproom=3"], "topRoomTemplates": ["mypack:crypt_ruin=2", "mypack:crypt_gate"], "extra": "few" },
"boss": { "templates": ["mypack:boss_hall"], "size": [12, 12], "height": [8, 10], "mob": "boss", "loot": "boss", "count": 2, "decor": ["carpet", "lamps"] },
"shafts": ["ladder=2", "spiral=2", "stairs=1"] }
```

| Clé                         | Type                                                     | Défaut                                     | Ce qu'il fait                                                                                                                                                               |
| --------------------------- | -------------------------------------------------------- | ------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entrance.types`            | liste de `simple`, `spiral` ou `toproom`, avec `=weight` | `simple`                                   | Comment le haut du donjon atteint la surface                                                                                                                                |
| `entrance.topRoomTemplates` | liste de `id` ou `id=weight`                             | aucun, un bâtiment procédural ou une ruine | Modèles pour une salle du haut. Utilisés avec `toproom`                                                                                                                     |
| `entrance.extra`            | degré (voir le tableau des tirages)                      | le tirage `entrances`                      | Chance d'un second puits depuis d'autres salles du niveau supérieur jusqu'à la surface                                                                                      |
| `boss.templates`            | liste de `id` ou `id=weight`                             | aucun                                      | Modèles pour la salle du boss                                                                                                                                               |
| `boss.size`                 | `[min, max]`, 3 à 64                                     | aucun                                      | Emprise de la salle du boss                                                                                                                                                 |
| `boss.height`               | `[min, max]`, 3 à 64                                     | aucun                                      | Hauteur intérieure de la salle du boss                                                                                                                                      |
| `boss.mob`                  | nom de rang ou de groupe d'apparition                    | `boss`                                     | Les monstres du générateur de la salle du boss                                                                                                                              |
| `boss.loot`                 | nom d'ensemble de butin                                  | `boss`                                     | L'ensemble de butin du coffre unique de la salle du boss                                                                                                                    |
| `boss.decor`                | liste de noms de décorateurs                             | aucun                                      | Les décorateurs du thème à exécuter dans la salle du boss, comme le fait `decor` dans un type de salle. Non exécutés dans une salle de boss construite à partir d'un modèle |
| `boss.count`                | 1 à 16                                                   | `1`                                        | Générateurs dans la salle du boss                                                                                                                                           |
| `shafts`                    | liste de `type` ou `type=weight`                         | `ladder`                                   | Le type de liaison entre deux niveaux : `ladder`, `spiral` ou `stairs`                                                                                                      |

Un donjon sans `boss` n'a pas de salle de boss : chaque salle du niveau le plus bas est une salle ordinaire.

### Règles de profondeur

Une règle de niveau modifie certaines clés pour les niveaux à partir d'une profondeur donnée et en descendant. `fromDepth` va de 0.0 au niveau le plus haut à 1.0 au niveau le plus bas. La dernière règle située à la profondeur d'un niveau ou au-dessus l'emporte, clé par clé.

```json
{ "levelRules": [
  { "fromDepth": 0.5, "theme": "mypack:deep_crypt", "difficulty": { "spawners": 70 }, "decay": { "base": 35, "perDepth": 25 }, "lootBonus": 1 }
] }
```

| Clé          | Type                            | Défaut             | Ce qu'il fait                                                                                       |
| ------------ | ------------------------------- | ------------------ | --------------------------------------------------------------------------------------------------- |
| `fromDepth`  | 0.0 à 1.0                       | obligatoire        | La profondeur où commence la règle. Une règle sans elle, ou hors de la plage, est écartée           |
| `theme`      | identifiant de thème            | le thème du donjon | Le thème de ces niveaux                                                                             |
| `rolls`      | objet                           | aucun              | Surcharges de degrés pour ces niveaux                                                               |
| `difficulty` | nom de préréglage ou objet      | aucun              | Une difficulté pour ces niveaux                                                                     |
| `decay`      | objet                           | aucun              | Un objet de dégradation pour ces niveaux                                                            |
| `lootBonus`  | nombre                          | aucun              | Ajouté à chaque niveau de coffre de ces niveaux                                                     |
| `roomKinds`  | liste d'objets de type de salle | aucun              | Types de salles pour ces niveaux. Une règle avec cette clé n'ajoute pas le `hall` simple par défaut |

### Thèmes

Un thème est une apparence : les blocs de chaque partie du donjon, les monstres, le butin et les décorateurs. Le fichier de thème est un seul objet.

```json
{
  "name": "Stone Crypt",
  "weight": 1,
  "dimensions": ["minecraft:overworld"],
  "biomeTypes": ["forest=3", "plains", "hills"],
  "notBiomeTypes": ["sandy"],
  "biomes": [],
  "notBiomes": ["minecraft:mushroom_fields"],
  "minY": 10,
  "maxY": 60,
  "blocks": {
    "walls": [ { "block": "minecraft:stone_bricks", "weight": 5 },
               { "block": "minecraft:mossy_stone_bricks", "weight": 2 } ],
    "floors": [ { "block": "minecraft:stone_bricks" } ],
    "ceilings": [ { "block": "minecraft:stone_bricks" } ],
    "pillars": [ { "block": "minecraft:stone_brick_slab" } ],
    "fencing": [ { "block": "minecraft:iron_bars" } ],
    "liquid": [ { "block": "minecraft:water" } ],
    "cave": [ { "block": "minecraft:cobblestone" } ],
    "air": [ { "block": "minecraft:air" } ],
    "support": [ { "block": "minecraft:cobblestone" } ],
    "decay": [ { "block": "minecraft:cracked_stone_bricks" }, { "block": "minecraft:cobblestone" },
               { "block": "minecraft:gravel" }, { "block": "minecraft:air" } ]
  },
  "mobs": {
    "common": ["minecraft:zombie=3", "minecraft:skeleton=3"],
    "hard": ["minecraft:cave_spider"],
    "brute": ["minecraft:creeper"],
    "elite": ["minecraft:witch"],
    "boss": ["mypack:crypt_lord"]
  },
  "spawnGroups": [
    { "name": "weak", "mobs": ["minecraft:silverfish"], "weight": 2, "minDepth": 0.0, "maxDepth": 0.4, "kinds": ["library"] }
  ],
  "loot": {
    "weak": [ { "table": "minecraft:chests/simple_dungeon", "weight": 1, "minLevel": 0, "maxLevel": 2 } ],
    "basic": [ { "table": "minecraft:chests/simple_dungeon", "minLevel": 0, "maxLevel": 6 } ],
    "treasure": [ { "table": "minecraft:chests/stronghold_corridor", "minLevel": 2, "maxLevel": 6 } ],
    "boss": [ { "table": "mypack:chests/crypt_boss" } ],
    "library": [ { "table": "mypack:chests/books" } ]
  },
  "decorators": {
    "shelves": { "type": "wallLine", "block": ["minecraft:bookshelf"], "height": 3, "gap": 4 },
    "carpet": { "type": "floorPatch", "block": ["minecraft:red_carpet"], "percent": 60 },
    "cobweb": { "type": "scatter", "block": ["minecraft:cobweb"], "on": "ceiling", "per100": 4 }
  },
  "rolls": { "degeneracy": { "none": 50, "few": 5, "some": 15, "plenty": 50, "heaps": 10 } },
  "difficulty": "norm",
  "lootLevels": 6,
  "lootBonus": 0
}
```

| Clé                                                  | Type                                           | Défaut                | Ce qu'il fait                                                                                                                                                                                                                                                                                                                                        |
| ---------------------------------------------------- | ---------------------------------------------- | --------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`                                               | texte                                          | le nom du fichier     | Nom dans les logs                                                                                                                                                                                                                                                                                                                                    |
| `weight`                                             | nombre                                         | `1`                   | La part du thème dans le tirage de thèmes d'un donjon                                                                                                                                                                                                                                                                                                |
| `dimensions`, `dimensionsAreBlacklist`               | liste d'identifiants, true/false               | toutes les dimensions | Filtre de dimensions, comme pour un donjon                                                                                                                                                                                                                                                                                                           |
| `biomes`, `biomeTypes`, `notBiomes`, `notBiomeTypes` | listes, les entrées peuvent être `name=weight` | tous les biomes       | Filtre de biomes par nom et par type, et les deux exclusions. Un poids est la part de ce biome, si bien qu'un groupe par biome peut être constitué à partir de plusieurs thèmes                                                                                                                                                                      |
| `minY`, `maxY`                                       | y de bloc                                      | les limites du donjon | La bande dans laquelle doivent se trouver les étages supérieur et inférieur du donjon. Un site qui n'y a aucune place perd le thème                                                                                                                                                                                                                  |
| `blocks`                                             | objet de listes                                | `walls` obligatoire   | Les familles de blocs, comme le montre le tableau suivant. Chaque entrée est un objet de bloc                                                                                                                                                                                                                                                        |
| `mobs`                                               | objet de rang vers liste                       | aucun                 | Les monstres de chaque rang. Voir Rangs de mobs                                                                                                                                                                                                                                                                                                      |
| `spawnGroups`                                        | liste                                          | aucun                 | Groupes nommés de monstres avec une plage de profondeur et les types de salles où ils apparaissent                                                                                                                                                                                                                                                   |
| `loot`                                               | objet d'ensemble vers liste                    | aucun                 | Les entrées de coffre de chaque ensemble de butin. Voir Ensembles de butin                                                                                                                                                                                                                                                                           |
| `lootLevels`                                         | 1 à 12                                         | `6`                   | Le niveau de coffre le plus haut. Le niveau du coffre vient de la profondeur, ramenée à cette valeur, plus `lootBonus`                                                                                                                                                                                                                               |
| `lootBonus`                                          | nombre                                         | `0`                   | Ajouté à chaque niveau de coffre du thème                                                                                                                                                                                                                                                                                                            |
| `swampy`                                             | true/false                                     | `false`               | `true` : le sol de chaque salle ordinaire (pas celles de l'entrée, du boss, de grotte ou de fosse, et pas une salle construite à partir d'un modèle) est le bloc `liquid` du thème, au niveau de la surface de marche. Les marches de porte, les puits et les piliers restent secs. `false` : les sols sont secs                                     |
| `swampPercent`                                       | 1 à 100                                        | `100`                 | S'utilise avec `swampy`. La part du sol qui est liquide. `100` : tout le sol, comme avec `swampy` seul. Moins : des mares rondes séparées d'environ cinq blocs de large et d'un bloc de profondeur, avec du sol sec entre elles, placées selon une graine de la salle. Les marches de porte, les puits et les piliers restent secs dans tous les cas |
| `decorators`                                         | objet de nom vers décorateur                   | aucun                 | Décorateurs que les types de salles, et le `boss` du donjon, peuvent nommer dans `decor`. Voir Décorateurs du thème                                                                                                                                                                                                                                  |
| `rolls`, `difficulty`, `decay`                       | comme dans un donjon                           | aucun                 | Valeurs par défaut du thème. La valeur propre du donjon l'emporte, puis les règles de profondeur                                                                                                                                                                                                                                                     |
| `append`                                             | texte ou liste d'identifiants de thème         | aucun                 | Fait de ce fichier un ajout à ces thèmes. Voir Ajouts de thème                                                                                                                                                                                                                                                                                       |

Un objet de bloc prend `block`, l'identifiant du bloc, et facultativement `weight`, qui vaut 1 par défaut et au moins 1, et `properties`, une table de noms d'états de bloc vers des valeurs. Chaque donjon choisit un bloc par famille, et le tirage `variability` permet à une salle d'en choisir un autre.

Les familles de blocs et leurs replis :

| Famille    | Sert à                                                                    | Si le thème l'omet                       |
| ---------- | ------------------------------------------------------------------------- | ---------------------------------------- |
| `walls`    | Murs des salles. Obligatoire dans chaque thème                            | aucun, le fichier est ignoré             |
| `floors`   | Sols des salles                                                           | la famille `walls`                       |
| `ceilings` | Plafonds des salles                                                       | la famille `walls`                       |
| `pillars`  | Piliers, et les morceaux de pilier des salles                             | la famille `walls`                       |
| `fencing`  | Clôtures autour des fosses et des trous d'effondrement                    | la famille `walls`                       |
| `liquid`   | Mares                                                                     | eau                                      |
| `cave`     | Salles de caverne                                                         | la famille `walls`                       |
| `air`      | Espace libre dans les salles et les couloirs                              | air                                      |
| `support`  | Colonnes sous un sol au-dessus de l'air ou d'un liquide, et sous l'entrée | la famille `floors`                      |
| `stairs`   | Puits d'escalier                                                          | escaliers en pierre taillée              |
| `slabs`    | Puits en spirale et en escalier, où les escaliers ont besoin d'une dalle  | une dalle lisse en pierre taillée        |
| `decay`    | Les blocs usés, du plus léger au pire                                     | aucun, donc la dégradation ne place rien |

```json
{ "blocks": {
  "walls": [ { "block": "minecraft:stone_bricks", "weight": 5 }, { "block": "minecraft:mossy_stone_bricks", "weight": 2 } ],
  "decay": [ { "block": "minecraft:cracked_stone_bricks" }, { "block": "minecraft:cobblestone" }, { "block": "minecraft:air" } ]
} }
```

#### Rangs de mobs

Les rangs de monstres se suivent dans cet ordre, de 0 à 4 : `common`, `hard`, `brute`, `elite` et `boss`. Un rang sans monstres retombe sur le rang inférieur qui en a. S'il n'en reste aucun, le générateur n'est pas placé. Le `mobs` d'un type de salle nomme un rang ou un groupe d'apparition, et `difficulty` fixe la hauteur à laquelle les rangs grimpent dans les salles.

```json
{ "mobs": { "common": ["minecraft:zombie=3", "minecraft:skeleton=3"], "hard": ["minecraft:cave_spider"] } }
```

Une entrée de monstre est un identifiant d'entité, avec un `=weight` facultatif et un suffixe `{nbt}` facultatif écrit après l'identifiant. Un identifiant qu'aucun mod n'enregistre est écarté du tirage.

```json
{ "spawnGroups": [ { "name": "weak", "mobs": ["minecraft:silverfish"], "weight": 2, "minDepth": 0.0, "maxDepth": 0.4, "tier": "common", "kinds": ["library"] } ] }
```

| Clé                    | Type                             | Défaut           | Ce qu'il fait                                                                                     |
| ---------------------- | -------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------- |
| `name`                 | texte                            | obligatoire      | Le nom qu'utilise le `mobs` d'un type de salle pour choisir ce groupe                             |
| `mobs`                 | liste d'identifiants d'entité    | aucun            | Les monstres du groupe, comme dans un rang                                                        |
| `weight`               | nombre, au moins 1               | `1`              | La part du groupe dans le tirage                                                                  |
| `minDepth`, `maxDepth` | 0.0 à 1.0                        | `0.0`, `1.0`     | La plage de profondeur où apparaît le groupe. Les deux sont inversés s'ils sont écrits à l'envers |
| `kinds`                | liste de noms de types de salles | n'importe lequel | Les types de salles où le groupe peut apparaître                                                  |
| `tier`                 | l'un des cinq noms de rang       | aucun            | Un rang auquel appartiennent les monstres du groupe. Un rang inconnu est écarté                   |

#### Ensembles de butin

Chaque ensemble de butin est une liste d'entrées. Un coffre tire ses entrées dans l'ensemble que nomme sa salle, qui est `basic` par défaut pour une salle et `boss` pour la salle du boss. Les ensembles `weak`, `basic`, `treasure` et `boss` sont intégrés, et un pack peut en ajouter d'autres.

```json
{ "loot": { "treasure": [ { "table": "minecraft:chests/stronghold_corridor", "weight": 2, "minLevel": 2, "maxLevel": 6 } ] } }
```

| Clé        | Type                          | Défaut                | Ce qu'il fait                                                                                   |
| ---------- | ----------------------------- | --------------------- | ----------------------------------------------------------------------------------------------- |
| `table`    | identifiant de table de butin | obligatoire           | La table de butin, vanilla ou du pack, que tire le coffre                                       |
| `weight`   | nombre, au moins 1            | `1`                   | La part de l'entrée parmi celles qu'autorise le niveau du coffre                                |
| `minLevel` | 0 ou plus                     | `0`                   | Le plus bas niveau de coffre où l'entrée est utilisée                                           |
| `maxLevel` | nombre                        | n'importe quel niveau | Le plus haut niveau de coffre où l'entrée est utilisée. Ne doit pas être inférieur à `minLevel` |

#### Décorateurs du thème

Un décorateur est un objet avec un `type`, un `block` (un identifiant, ou une liste d'identifiants) et les nombres que son type lit. Un type de salle exécute les décorateurs nommés dans `decor`.

```json
{ "decorators": {
  "shelves": { "type": "wallLine", "block": ["minecraft:bookshelf"], "height": 3, "gap": 4 },
  "lamps": { "type": "torchLine", "block": ["minecraft:torch"], "gap": 6, "height": 2 },
  "carpet": { "type": "floorPatch", "block": ["minecraft:red_carpet", "minecraft:blue_carpet", "minecraft:lime_carpet"], "percent": 100, "pick": "room" },
  "gallery": { "type": "painting", "art": ["minecraft:pool", "minecraft:sea", "minecraft:sunset"], "gap": 5 },
  "loot": { "type": "fill", "loot": "treasure", "per100": 3 }
} }
```

| Clé    | Valeur           | Défaut | Ce qu'il fait                                                                                                                                                                                                                                                                               |
| ------ | ---------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pick` | `cell` ou `room` | `cell` | Comment est utilisée une liste `block` à plusieurs entrées. `cell` : chaque bloc posé choisit sa propre entrée, donc elles se mélangent. `room` : chaque salle choisit une entrée, et tous les blocs de ce décorateur dans la salle l'utilisent, par exemple une couleur de tapis par salle |

| Type         | Nombres lus (défaut)             | Ce qu'il place                                                                                                                                                                                                                                                                                                                                         |
| ------------ | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `wallLine`   | `height` (1), `gap` (1)          | Séries de quatre blocs le long des murs, chacune haute de `height`, avec `gap` blocs entre les séries                                                                                                                                                                                                                                                  |
| `floorPatch` | `percent` (10)                   | Blocs au sol, selon ce pourcentage des cellules du sol                                                                                                                                                                                                                                                                                                 |
| `scatter`    | `per100` (3), `on` (floor)       | Blocs au hasard sur le sol, le plafond ou les murs, avec `per100` de chance sur 100 par cellule                                                                                                                                                                                                                                                        |
| `pillarsRow` | `height` (3), `gap` (2)          | Une rangée de piliers au milieu de la salle, hauts de `height`, espacés de `gap`                                                                                                                                                                                                                                                                       |
| `bannerLine` | `gap` (4), `height` (2)          | Blocs suspendus aux murs tous les `gap` blocs, à `height` au-dessus du sol                                                                                                                                                                                                                                                                             |
| `torchLine`  | `gap` (4), `height` (2)          | Torches suspendues aux murs de la même façon qu'une ligne de bannières                                                                                                                                                                                                                                                                                 |
| `painting`   | `gap` (4), `height` (2), `art`   | Tableaux suspendus aux murs tous les `gap` blocs, à `height` au-dessus du sol. Aucun `block` n'est nécessaire. `art` est l'id d'un tableau ou une liste d'ids, et chaque emplacement en prend un qui tient sur le mur. Sans `art`, tous les tableaux qu'un joueur peut poser sont utilisés. Avec `pick` à `room`, chaque salle utilise un seul tableau |
| `fill`       | `per100` (3), `loot` obligatoire | Coffres sur les cellules de mur, avec `per100` de chance sur 100 par cellule, remplis depuis l'ensemble de butin nommé                                                                                                                                                                                                                                 |

Un `fill` sans `loot` est écarté, et un `on` de `scatter` qui n'est ni `floor`, ni `ceiling`, ni `wall` est supprimé, si bien que la dispersion tombe sur le sol.

### Ajouts de thème

Un ajout complète un ou plusieurs thèmes sans les remplacer. Son fichier a une clé `append`, et les clés qu'il écrit sont fusionnées dans chaque thème nommé.

```json
{
  "append": ["mypack:stone_crypt", "mypack:mossy_crypt"],
  "blocks": {
    "walls": [ { "block": "minecraft:mossy_stone_bricks", "weight": 4 } ],
    "remove:decay": [ { "block": "minecraft:air" } ]
  },
  "mobs": { "boss": ["mypack:crypt_lord_2"] },
  "lootBonus": 1
}
```

- Les ajouts sont appliqués après le chargement de tous les thèmes de base de tous les packs, dans l'ordre de leurs clés de ressource, si bien que le résultat ne dépend pas de l'ordre des fichiers.
- Dans un ajout, les clés de liste s'étendent : familles de `blocks`, rangs de `mobs`, ensembles de `loot`, `decorators`, `biomes`, `biomeTypes`, `notBiomes`, `notBiomeTypes` et `spawnGroups`.
- Une clé de liste nommée `remove:` suivie de sa clé retire des entrées au lieu d'en ajouter. `"remove:walls"` retire une entrée de murs par son identifiant de bloc, et `"remove:decorators"` retire un décorateur par son nom.
- Les clés scalaires ne remplacent la valeur de base que lorsque l'ajout les écrit : `weight`, `minY`, `maxY`, `lootLevels` et `lootBonus`. Les clés `rolls`, `difficulty` et `decay` remplacent aussi, quand elles sont écrites.
- `name`, `dimensions` et `dimensionsAreBlacklist` restent tels que le thème de base les a.
- Un ajout dont la cible ne nomme aucun thème d'aucun pack est ignoré avec une erreur dans le log. Un ajout qui laisserait un thème sans murs n'est pas appliqué.

### Placer des donjons

Les sites sont choisis à partir de la graine du monde. Un site est refusé quand un filtre échoue, et un site refusé est ignoré plutôt que retenté. Les filtres de biome, de dimension et de hauteur sont ceux du donjon, et un thème ajoute les siens dans les `dimensions` du thème, ses listes de biomes, ainsi que `minY` et `maxY`.

- `dimensions` et `biomes` filtrent les endroits où le donjon peut se générer, comme le font les entrées de worldgen.
- `noOceans` refuse un site dont le biome central est un océan. Sa valeur par défaut est `true`.
- `minDistance` maintient les sites d'un donjon à distance. `group` permet à plusieurs donjons de partager cet espacement, et chacun garde le plus grand `minDistance` du groupe.
- `at` place des copies à des coordonnées exactes et ignore `chance`, `minDistance` et le filtre de biome.
- `locateAs` enregistre chaque site sous un nom pour `/locate`. Il trouve un site même avant que le chunk soit généré.

Un donjon ne réserve que l'emprise de son entrée, si bien que les villages restent à l'écart. Pour savoir comment une structure placée est retrouvée et comment la carte est organisée, voir [Où il peut se générer](#où-il-peut-se-générer) et [Retrouver les structures placées](#retrouver-les-structures-placées).

### Modèles dans les donjons

Un type de salle peut nommer des modèles `.nbt` du dossier `<namespace>/structures/` du pack. Chaque salle de ce type tire un modèle selon son poids. La salle prend la taille du modèle, tournée selon le tour de la salle, et les tours qu'il peut prendre sont listés dans `turns`. La rangée 0 du modèle se place `yOffset` blocs au-dessus du sol du niveau. Pour savoir comment les modèles sont écrits et placés, voir [Placer des modèles](#placer-des-modèles).

```json
{ "kind": "shrine", "weight": 2, "templates": ["mypack:shrine_a=2", "mypack:shrine_b"], "turns": ["none", "half"], "yOffset": 1, "maxPerLevel": 1 }
```

### Donjons qui réapparaissent

Un donjon prend le même objet `respawn` qu'une structure, et la réinitialisation s'applique à tout le donjon. Chaque tranche de chunk du donjon est enregistrée comme sa propre reconstruction, si bien qu'une réinitialisation attend que chaque chunk soit chargé, comme pour toute structure. Voir [Structures qui réapparaissent](#structures-qui-réapparaissent) pour ce que fait chaque clé.

### Notes

- Un donjon s'écrit un chunk à la fois, et aucun chunk ne charge ni ne génère ses voisins pour finir sa part.
- La même graine donne le même donjon, et le thème et la taille d'un site viennent de la graine du monde.
- Une `depth` dans une règle de niveau ou un groupe d'apparition est une fraction, de 0.0 au niveau le plus haut à 1.0 au niveau le plus bas, et non un nombre de blocs.
- Les `biomeTypes` d'un thème sont des mots de type, sans distinction de casse, comme `ocean`, `forest` et `plains`, ou un identifiant de tag de biome comme `minecraft:is_forest`.

## Parcelles de village

*générer le monde*

`<namespace>/villages/*.json`

Le chemin du fichier est le nom de la parcelle, que `villagePieces` peut ensuite nommer pour la garder ou l'écarter.

Un fichier ici ajoute une pièce que les villes et villages du pack peuvent construire. Deux sortes, choisies avec `type`.

Chaque clé est montrée d'un coup. Un vrai fichier n'écrit que celles dont il a besoin. Une clé marquée pour un type n'est lue que par ce type.

```json
{
  "type": "farm",
  "weight": 3,
  "leastCount": 1,
  "mostCount": 4,
  "width": 7,
  "height": 4,
  "depth": 9,
  "apron": 2,
  "crops": ["simplecorn:corn", "minecraft:wheat"],
  "edge": "minecraft:oak_log",
  "soil": "minecraft:farmland",
  "water": true,
  "rowWidth": 2,
  "structure": "mypack:blacksmith_shed",
  "integrity": 100,
  "lootTable": "minecraft:chests/village/village_toolsmith",
  "villagers": 2,
  "villagerEntity": "mypack:jeweller",
  "villagerX": 1,
  "villagerY": 1,
  "villagerZ": 1,
  "ground": "minecraft:dirt",
  "requires": ["mypack"]
}
```

### Chaque parcelle

*parcelles de village*

| Clé          | Utilisée par | Valeur                                      | Défaut           | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------ | ------------ | ------------------------------------------- | ---------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`       | tous         | `farm` ou `template`                        | `farm`           | Quelle sorte de parcelle                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `weight`     | tous         | entier                                      | `3`              | La fréquence à laquelle cette parcelle est choisie face aux autres du pack                                                                                                                                                                                                                                                                                                                                                                                           |
| `leastCount` | tous         | entier                                      | `1`              | Minimum par quartier : un quartier installe des parcelles le long de ses rues jusqu'à un plafond tiré entre le plus bas `leastCount` et le plus haut `mostCount` des parcelles qu'il peut construire, tous deux augmentés de 16, ou d'un trente-deuxième de `villagePlotsLeast` quand c'est plus, tant qu'une ville grandit. Les parcelles situées derrière d'autres parcelles ne comptent pas                                                                       |
| `mostCount`  | tous         | entier                                      | `4`              | Le haut de ce tirage                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `width`      | tous         | entier                                      | `7`              | Taille en travers de la rue                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `height`     | tous         | entier                                      | `4`              | Hauteur dégagée au-dessus du sol                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `depth`      | tous         | entier                                      | `9`              | Taille en s'éloignant de la rue                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `apron`      | tous         | entier                                      | `2`              | De combien le sol sous la parcelle peut s'écarter du niveau de la rue avant que la parcelle soit refusée ou glissée le long de sa rue : autant de blocs de remblai dessous, ou de déblai dans une hauteur au-dessus, et pas plus que cela entre son coin le plus haut et le plus bas. Une parcelle large en terrain vallonné en demande davantage. Réglé haut, la parcelle se met en terrasses droit dans une pente, ce qui, au mauvais endroit, dévore une montagne |
| `ground`     | tous         | nom de bloc                                 | `minecraft:dirt` | Ce qui est tassé dessous sur une pente                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `requires`   | tous         | liste d'ids de mod ou de namespaces de pack | aucun            | La parcelle est écartée à moins que tous soient présents                                                                                                                                                                                                                                                                                                                                                                                                             |

Les parcelles sont ce que les villes propres au pack construisent le long de leurs rues, et chaque parcelle de type modèle rejoint aussi les villages du jeu comme l'une de leurs maisons, avec l'entrée au milieu de sa façade. Sans aucun fichier de parcelle, une ville construit les maisons de village du jeu pour le type de village du biome de chaque quartier. `weight` décide laquelle de vos parcelles est choisie quand une rue en demande une, et `villagePieces` dans les réglages `villages` nomme les parcelles qu'un modèle garde, sous la forme `mypack:smithy`, `smithy` ou la structure que la parcelle construit. La façon dont les rues elles-mêmes sont tracées, habillées, franchies par des ponts, percées de tunnels et dotées de rails relève des réglages `village*` décrits dans [Ce que fait chaque groupe](09-control-1.md#ce-que-fait-chaque-groupe).

### Fermes

*parcelles de village*

Une `farm` est un champ décrit plutôt que codé : une parcelle de la taille demandée, bordée d'un bloc, remplie de rangées de terre séparées par des canaux d'eau, plantée d'une culture choisie bloc par bloc dans votre liste.

```json
{
  "type": "farm",
  "weight": 3,
  "width": 7,
  "depth": 9,
  "crops": ["simplecorn:corn"],
  "edge": "minecraft:oak_log",
  "water": true,
  "rowWidth": 2
}
```

| Clé        | Utilisée par | Valeur                 | Défaut               | Rôle                                                                          |
| ---------- | ------------ | ---------------------- | -------------------- | ----------------------------------------------------------------------------- |
| `crops`    | farm         | liste de noms de blocs | blé                  | Planté un par bloc, à un stade de croissance aléatoire                        |
| `edge`     | farm         | nom de bloc            | `minecraft:oak_log`  | Le cadre autour de la parcelle                                                |
| `soil`     | farm         | nom de bloc            | `minecraft:farmland` | De quoi les rangées sont faites                                               |
| `water`    | farm         | booléen                | `true`               | `true` : place un canal d'eau entre les rangées. `false` : pas de canal d'eau |
| `rowWidth` | farm         | entier                 | `2`                  | La largeur de chaque rangée de terre                                          |

### Construit à partir de modèles

*parcelles de village*

Un `template` place à la place l'une de vos structures `.nbt`, tournée pour faire face à la rue.

```json
{
  "type": "template",
  "weight": 2,
  "width": 9,
  "height": 6,
  "depth": 9,
  "structure": "mypack:blacksmith_shed",
  "orderSign": "Mine",
  "orderX": 3,
  "orderY": 1,
  "orderZ": 2
}
```

Un `template` dont la `structure` désigne l'une de vos [cartes de structures](#cartes-de-structures) place tout le composite comme parcelle. La taille de la parcelle vient alors de la carte, son emprise et ses couches empilées multipliées par la cellule, de sorte que `width`, `height`, `depth` et `integrity` ne sont pas lus. Les couches qui précèdent le `ground` de la carte creusent vers le bas comme sous-sols, et les cellules de palette pondérées sont toujours tirées bâtiment par bâtiment : deux tours issues de la même carte peuvent donc différer.

```json
{
  "type": "template",
  "weight": 2,
  "structure": "mypack:castle",
  "villagers": 4
}
```

| Clé              | Utilisée par | Valeur           | Défaut        | Rôle                                                                                                                                                                          |
| ---------------- | ------------ | ---------------- | ------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`      | template     | `namespace:name` | aucun         | Le modèle à placer, ou l'une de vos cartes de structures, qui fixe alors la taille de la parcelle                                                                             |
| `integrity`      | template     | 1 à 100          | `100`         | Pourcentage des blocs du modèle qui apparaissent                                                                                                                              |
| `lootTable`      | template     | `namespace:path` | aucun         | La table de butin dont est rempli chaque coffre du modèle placé, la première fois qu'il est ouvert. Une parcelle qui désigne une carte de structures est laissée telle quelle |
| `respawn`        | template     | objet            | aucun         | Remet la parcelle en place après que les joueurs l'ont vidée. [Structures qui réapparaissent](#structures-qui-réapparaissent)                                                 |
| `villagers`      | tous         | entier           | `0`           | Combien de personnes la parcelle fait apparaître                                                                                                                              |
| `villagerEntity` | tous         | `namespace:name` | un villageois | Qui y habite, par exemple une variante d'entité de votre cru                                                                                                                  |
| `villagerX`      | tous         | entier           | `1`           | Où ils apparaissent, en travers de la parcelle                                                                                                                                |
| `villagerY`      | tous         | entier           | `1`           | Où ils apparaissent, au-dessus du sol                                                                                                                                         |
| `villagerZ`      | tous         | entier           | `1`           | Où ils apparaissent, en profondeur dans la parcelle                                                                                                                           |
| `profession`     | tous         | `namespace:name` | aléatoire     | La profession que prend chaque villageois de la parcelle. Une parcelle qui en nomme une fait apparaître de simples villageois lorsque `villagerEntity` est vide               |
| `orderSign`      | template     | texte            | aucun         | Le mot `sign` d'un ordre, sans distinction de casse. La parcelle dresse ce panneau et l'ordre s'ouvre au coffre voisin, aux travailleurs libres seulement                     |
| `orderX`         | template     | entier           | `1`           | Où se dresse le panneau, en travers de la parcelle                                                                                                                            |
| `orderY`         | template     | entier           | `1`           | Où se dresse le panneau, au-dessus du sol                                                                                                                                     |
| `orderZ`         | template     | entier           | `1`           | Où se dresse le panneau, en profondeur dans la parcelle                                                                                                                       |

## Cartes de plan des villes

*générer le monde*

Une carte de ville dessine le plan des rues d'une ville sur une grille, un caractère par cellule, et la ville est tracée d'après le dessin au lieu d'être tirée au hasard. Les rues, places et parcelles sortent sous forme des mêmes pièces qu'une ville tirée au hasard, de sorte que chaque option de rue, pont, tunnel, métro, égout, lampadaire et pièce maîtresse de place s'applique sans changement. Le modèle de monde nomme la carte dans `villageLayout`.

`<namespace>/citymaps/*.json`

```json
{
  "cell": 48,
  "settings": { "villagePathCenterBlock": "minecraft:red_concrete" },
  "palette": {
    "#": "street",
    "+": "plaza",
    "a": "alley",
    "T": ["mypack:tower_blue=1", "mypack:tower_gray=1"],
    "B": "mypack:block",
    "s": ["mypack:shop_blue=2", "mypack:shop_gray=1"],
    "g": "grow",
    "J": "junction",
    "b": "bulb",
    "E": { "kind": "elevated", "height": 8 },
    "W": { "kind": "street", "settings": { "villagePathExtraWidth": 8, "villagePathSidewalkWidth": 3 } }
  },
  "map": [
    "sss#BBB#sss",
    "sgs#BgB#sgs",
    "###+###+###",
    "BBB#TTT#BBB",
    "BgB#TgT#BgB",
    "###+###+###",
    "sss#BBB#sss"
  ]
}
```

| Réglage    | Type   | Défaut | Rôle                                                                                                                                                                                                                                                      |
| ---------- | ------ | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cell`     | nombre | `48`   | Le pas de la grille en blocs, de 8 à 128. Les rues courent au milieu de leurs cellules à la largeur de rue du pack et les parcelles sont centrées dans les leurs : une cellule doit donc accueillir la plus large parcelle plus la place de border la rue |
| `palette`  | objet  | aucun  | Ce que pose chaque caractère, détaillé ci-dessous                                                                                                                                                                                                         |
| `map`      | liste  | aucun  | Les rangées, jusqu'à 64 par 64 cellules. Une rangée plus courte que la plus large est ouverte au-delà de sa fin                                                                                                                                           |
| `settings` | objet  | aucun  | Réglages de ville propres à cette carte, sous les noms qu'utilise un modèle de monde, tels que `villagePathCenterBlock`. Ils l'emportent sur ceux du modèle, et les réglages propres à un biome l'emportent encore sur eux                                |

| Valeur                                                                  | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ----------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"#": "street"`                                                         | Une suite de cellules de rue le long d'une rangée ou d'une colonne devient une seule rue à la largeur du pack. Là où une suite de rangée croise une suite de colonne, le carrefour est peint comme n'importe quel autre. Une cellule de rue isolée, sans suite dans aucun des deux axes, est posée comme un court tronçon le long de la rangée                                                                                                                                                                                                                                     |
| `"+": "plaza"`                                                          | Une place avec sa pièce maîtresse. Les suites traversent les cellules de place, de sorte que les rues se rejoignent à la place, et une place sur un croisement dresse sa pièce maîtresse `villageWellStructure` au milieu du carrefour comme un rond-point. La première place du fichier est le centre même de la ville, ce qui cale la carte sur l'endroit où la ville est fondée ; une carte sans place y est centrée                                                                                                                                                            |
| `"a": "alley"`                                                          | Une suite étroite. Les bâtiments y donnent, mais elle ne relie rien, selon la règle habituelle des ruelles                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `"J": "junction"`                                                       | Une cellule de rue tracée dans les deux sens, de sorte qu'un croisement s'y dresse même quand le dessin ne la traverse que dans un sens. Le bras qui la traverse mesure une cellule de long                                                                                                                                                                                                                                                                                                                                                                                        |
| `"b": "bulb"`                                                           | Une cellule de rue qui se termine en cul-de-sac. Dès qu'une carte a une cellule bulbe, seules les extrémités de rue situées dans des cellules bulbes en reçoivent un ; une carte sans aucune donne un cul-de-sac à trois impasses sur quatre, tiré de la graine du monde. Un cul-de-sac n'est implanté que là où aucune parcelle, autre rue, voie ferrée ou pièce maîtresse de place ne se dresse à sa portée : il rétrécit pour tenir, jusqu'à un peu plus large que la rue, et une extrémité sans place à aucune taille reste une simple extrémité                               |
| `"E": { "kind": "elevated", "height": 8 }`                              | Une cellule de rue surélevée sur un tablier de `height` blocs, de 2 à 64, au-dessus du terrain le plus haut sous son tronçon de cellules surélevées jointes, avec une rampe d'un bloc par rangée à chaque bout. Un croisement de rues à l'intérieur du tronçon monte avec lui, et les parcelles qui le bordent restent au sol. Un tronçon dont le tablier ou les rampes atteindraient une voie ferrée ou la pièce maîtresse de place reste au niveau du sol, avec une ligne dans le journal. N'importe quelle valeur peut s'écrire ainsi sous forme d'objet, `kind` nommant le mot |
| `"W": { "kind": "street", "settings": { "villagePathExtraWidth": 8 } }` | Une rue tracée et pavée avec ses propres clés de rue, qui l'emportent sur celles de la carte et du modèle. Sa largeur suit son propre `villagePathExtraWidth`, `villagePathSidewalkWidth` et sa ligne, et sa surface, ses lignes et ses trottoirs suivent ses propres clés de bloc : une avenue ou une venelle se dessine ainsi avec un marquage à elle. Une suite prend les clés de sa première cellule qui en définit. Aussi large ou étroite soit-elle, une rue dessinée reste une rue : elle n'est jamais prise pour une ruelle                                                |
| `"T": "mypack:tower"`                                                   | Une cellule de parcelle, tracée d'après cette définition de parcelle, centrée dans la cellule et tournée vers la rue la plus proche                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `"T": ["mypack:a=3", "mypack:b=1"]`                                     | Pareil, tiré selon le poids à partir de la graine du monde et de l'emplacement de la cellule, de sorte que le même monde pose toujours la même parcelle à cet endroit                                                                                                                                                                                                                                                                                                                                                                                                              |
| `"g": "grow"`                                                           | Laissé à la disposition tirée au hasard, qui remplit ces cellules et s'étend vers l'extérieur à partir de la carte                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `.` ou `open`                                                           | Terrain libre, rien de posé                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |

Chaque carte tire l'une des quatre orientations à partir de la graine du monde et tourne d'un bloc, de sorte qu'un plan se lit pareil quel que soit le côté. Les rues sont tracées en premier : une parcelle qui chevaucherait une rue ou une autre parcelle reste donc ouverte, avec une ligne dans le journal, et un nom de parcelle qu'aucun pack ne fournit laisse sa cellule ouverte de la même façon. La carte ne change pas l'habillage des pièces : les clés de rue, `villageBlocks`, les lampadaires et la pièce maîtresse de place se lisent tous comme pour une ville tirée au hasard.

## Ville continue

*générer le monde*

Une ville continue n'a pas de bord. Avec `villageCitySpacing` à `1`, chaque quartier du monde est une ville à part entière : une place avec le puits en son centre et des rues qui en partent et rejoignent celles des quartiers voisins. La ville continue de se générer partout où vont les joueurs, sans campagne entre les villes.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true,
    "villageCitySpacing": 1,
    "villageBlockSizes": ["32=3", "64=1"],
    "villagePlotsMost": 0,
    "villagePlotsBackRow": true
  }
}
```

| Réglage               | Type                   | Défaut  | Rôle                                                                                                                                                                                                                                 |
| --------------------- | ---------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `terrainAdaptation`   | booléen                | `false` | `true` : pose les rues de ville propres à RDPL. Une ville continue a besoin de `true`. `false` : aucune rue de ville n'est posée                                                                                                     |
| `villageCitySpacing`  | entier, 0 à 256        | `16`    | `1` fait de chaque quartier une ville, et c'est ce qui rend la ville continue. Un nombre plus grand sème des villes séparées qui s'arrêtent à leur bord                                                                              |
| `villageBlockSizes`   | liste de `size=weight` | vide    | Profondeur des îlots entre rues parallèles, tirée une fois par quartier, si bien que la ville mêle grilles fines et grossières                                                                                                       |
| `villagePlotsMost`    | entier, 0 ou plus      | `0`     | Le plus grand nombre de parcelles qu'un quartier accueille. 0 ne fixe aucun plafond                                                                                                                                                  |
| `villagePlotsBackRow` | booléen                | `true`  | `true` : place une parcelle derrière chaque parcelle donnant sur une rue, pour que l'intérieur de chaque îlot soit bâti lui aussi. `false` : aucune parcelle arrière n'est placée, si bien que l'intérieur de chaque îlot reste vide |

Tous les autres réglages de rue, des blocs de chaussée aux lampadaires, ponts, tunnels et égouts, habillent une ville continue comme toute autre ville. `villagePlotsLeast` n'a aucun effet, puisque chaque quartier est déjà une ville entière. Un quartier dont le plan compte deux parcelles et puits ou moins reste vide, comme toute ville aussi petite.

**Comment les rues se rejoignent.** Chaque quartier pose sa croix principale, les deux rues qui se croisent à son puits, au même endroit à l'intérieur du quartier. Les rues de la croix de quartiers voisins s'alignent donc en avenues droites qui traversent tout le monde, et les rues qui partent de chaque place rejoignent celles du quartier suivant. Le puits d'un quartier ne bouge jamais, quelle que soit la façon dont ses voisins sont tracés.

**Ce que cela coûte.** Chaque chunk d'une ville continue est bâti, donc un terrain neuf coûte partout ce que coûte le centre d'une grande ville : poser les bâtiments et les éclairer. Un joueur qui vole vite dépasse la génération, et le taux de ticks baisse pendant que de nouveaux quartiers se génèrent. Prégénérer le terrain où les joueurs commencent, avec `pregenOnNewWorld` ou `/rdplserver pregen`, et une distance d'affichage modérée gardent cela en main, mais les TPS restent plus bas que dans un monde ordinaire tant que les joueurs explorent du terrain neuf. La sauvegarde grandit avec le terrain exploré, comme tout terrain bâti. Le jeu garde au plus 1024 plans de quartier en mémoire et refait à partir de la graine, exactement comme avant, un plan qu'il a lâché quand il en a de nouveau besoin.

## Retrogen

*générer le monde*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "retrogen": true,
    "adoptExistingChunks": false
  }
}
```

| Réglage               | Type    | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                                   |
| --------------------- | ------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`            | booléen | `false` | `true` : rattrape les chunks sauvegardés avant l'existence d'une entrée, pour chaque entrée de worldgen marquée `"retrogen": true`. `false` : les chunks déjà existants sont laissés tels quels. Les chunks sont marqués au fur et à mesure de leur génération dans les deux cas : le mettre à `true` plus tard ne touche donc que les chunks plus anciens que le pack |
| `adoptExistingChunks` | booléen | `false` | `true` : la première fois qu'un ancien chunk est vu, il est estampillé comme si ce pack l'avait déjà généré et n'est jamais rattrapé. `false` : il est rattrapé comme n'importe quel autre. Pour remplir un monde existant, mettez `retrogen` à `true` et laissez ceci à `false`                                                                                       |

Une entrée avec `"retrogen": true` est générée dans les chunks qui ont été sauvegardés avant que vous ne l'ajoutiez. Chaque chunk enregistre ce qu'il a déjà reçu, de sorte que rien n'est fait deux fois.

Le drapeau d'entrée marque seulement une entrée comme éligible. Le rattrapage se fait quand le réglage `retrogen` vaut `true`, qu'un pack définit dans son bloc `settings`, et sa valeur par défaut est `false`. À côté, `adoptExistingChunks` décide de ce qui se passe la première fois qu'un ancien chunk est vu : `true`, le chunk est estampillé comme si ce pack l'avait déjà généré et n'est jamais rattrapé ; `false`, il est rattrapé comme n'importe quel autre. Mettre `retrogen` à `true` alors que `adoptExistingChunks` vaut aussi `true` ne fait rien, car chaque ancien chunk est écarté avant de pouvoir être mis en file d'attente. Pour remplir un monde existant, mettez `retrogen` à `true` et `adoptExistingChunks` à `false` en même temps. `retrogenChunksPerTick` dans la configuration, `2` par défaut, est le nombre d'anciens chunks rattrapés à chaque tick.

```json
{
  "block": "mypack:ruby_ore",
  "size": 8,
  "attempts": 12,
  "minHeight": 8,
  "maxHeight": 48,
  "retrogen": true,
  "retrogenKey": "ruby_v1"
}
```

Modifier `retrogenKey` dans la configuration rend à nouveau tous les chunks éligibles, ce qui ajoute les nouveaux filons par-dessus les anciens : la densité double. C'est voulu, et c'est pourquoi la clé est manuelle.

## Prégénération

*générer le monde*

Créer le terrain d'un monde à l'avance, pour que personne ne génère de chunks en jouant : pas de lag de chunks, une taille connue sur le disque, et une seule attente au départ au lieu d'une première heure saccadée.

Les 12 premiers chunks autour du point d'apparition sont toujours pris en charge, quoi que dise un pack, car le jeu en fait exactement autant lui-même avant que quiconque se connecte. `pregenOnNewWorld` fixe jusqu'où aller au-delà, et la commande en lance une à la main.

`/rdplserver pregen <radius>` génère chaque chunk situé à cette distance en chunks de l'endroit où elle est lancée. `status` indique où elle en est et `stop` y met fin. Le terrain est demandé au système de chunks du jeu lui-même, `pregenChunksInFlight` chunks à la fois, un fichier de région de 32 par 32 chunks à la fois, les régions étant prises en anneaux à partir du milieu et les chunks d'une région entière suivant une courbe de Hilbert, chaque région étant terminée avant que la suivante soit commencée ; il revient éclairé et fini, il n'y a donc pas de passe d'éclairage à lancer ensuite.

Pendant une exécution, tout le monde est retenu : mis en spectateur, maintenu en place, avec une ligne pulsante au milieu de l'écran et la progression dans la barre d'action, le ciel figé autour d'eux, chaque créature et chaque machine de chaque dimension gelées, et l'heure et la météo de la dimension en cours de création maintenues là où elles étaient. Le mode dans lequel chaque joueur est arrivé est écrit sur le joueur au moment où il est retenu : une sauvegarde faite en pleine exécution, un plantage ou une reconnexion ne laisse donc jamais personne bloqué en spectateur ; la fin de l'exécution rend exactement le mode qu'elle a pris, ou le `worldGameMode` du pack s'il y en a un, survie pour `hardcore`. Un client avec le mod voit la vue embrumée pendant la retenue et le logo apparaître en fondu ensuite ; un client vanilla voit la simple retenue. Jusqu'où chaque dimension a été créée est enregistré dans le monde, si bien qu'un monde terminé ne relance jamais. La fin est annoncée à tout le monde avant que la sauvegarde du monde soit faite, et une exécution lancée depuis la console ou un bloc de commande y renvoie ses décomptes.

Dans un pack, ces clés vont dans le bloc `settings` d'un [modèle de monde](06-the-world.md#modèles-de-monde), comme toutes les autres clés `chunks`. Chacune est montrée, `pregenBorderLimit` étant la seule absente puisque seule la configuration la détient :

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "pregenOnNewWorld": 63,
    "pregenDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "pregenAllDimensions": false,
    "pregenDimensionsWhenEntered": ["minecraft:the_end"],
    "pregenToBorder": false,
    "pregenResume": true,
    "pregenChunksInFlight": 32,
    "pregenRunningSays": "Building your world, %d%% done",
    "pregenFinishedSays": "Your world is ready",
    "pregenStoppedSays": "World building stopped",
    "pregenSpectatingSays": "Spectating until the world is ready",
    "pregenLogo": "center",
    "pregenBackup": true,
    "pregenBackupSays": "Pack requested world backup",
    "resetSays": "Pack requested map reset",
    "resetSendsTo": "spawn",
    "resetRuns": "",
    "resetClearsEntities": true,
    "resetClearsScores": true,
    "resetClearsInventory": true,
    "resetClearsExperience": true,
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["minecraft:overworld=64"],
    "welcomeSays": ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"],
    "saysCard": true,
    "saysIcon": "minecraft:compass",
    "saysColor": "1E2630",
    "saysImage": "rubyworld:textures/gui/card.png",
    "saysBackground": true,
    "saysFont": "rubyworld:runes",
    "toasts": ["advancements"],
    "hiddenToasts": ["periodic_notification"]
  }
}
```

### Ce qui est créé

*prégénération*

`config/resourcedatapackloader-common.toml`

```toml
[chunks]
pregenBorderLimit = 8192
```

| Clé                           | Rôle                                                                                                                                                                                                                                                         | Pourquoi la définir                                                                                                         |
| ----------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------- |
| `pregenOnNewWorld`            | Rayon en chunks créé autour du point d'apparition avant que quiconque joue. 12 est le plancher et 0 signifie ce plancher et non rien, puisque le jeu génère de lui-même 12 chunks autour du point d'apparition. Augmentez-le pour aller plus loin que le jeu | Fixe jusqu'où un pack s'étend au-delà du terrain que le jeu crée déjà                                                       |
| `pregenDimensions`            | Quelles dimensions sont créées, par id, dans l'ordre, chacune autour de son propre point d'apparition                                                                                                                                                        | Ajouter le Nether, l'End ou vos propres dimensions                                                                          |
| `pregenAllDimensions`         | `true` : chaque dimension que le serveur contient, l'Overworld d'abord et les autres dans l'ordre des ids, au lieu d'une liste. `false` : seules les dimensions de `pregenDimensions` sont créées                                                            | Packs avec de nombreuses dimensions. Les dimensions de chaque mod comptent, attention à la taille                           |
| `pregenDimensionsWhenEntered` | Celles-ci sont créées la première fois que quelqu'un y met le pied, en retenant à nouveau tout le monde jusqu'à la fin                                                                                                                                       | Dimensions que la plupart des joueurs ne visitent jamais ; ceux qui n'y vont jamais ne paient rien                          |
| `pregenToBorder`              | `true` : remplir chaque dimension jusqu'à sa bordure du monde au lieu d'un rayon, centré sur la bordure. `false` : remplir jusqu'au rayon que définit `pregenOnNewWorld`, autour du point d'apparition                                                       | Mondes bornés                                                                                                               |
| `pregenBorderLimit`           | Jusqu'où une bordure peut s'étendre, en chunks dans chaque sens, avant que l'exécution soit refusée. Configuration uniquement, jamais une clé de pack                                                                                                        | Une protection contre une exécution qui s'emballe ; ne l'augmentez qu'en connaissant le temps et le disque qu'elle autorise |

Lancez-la vous-même avant de livrer, au rayon livré, du début à la fin. Les chunks croissent comme le carré du rayon : 63 dans chaque sens font seize mille chunks, 500 en font plus d'un million ; le dossier de région de votre monde de test et le temps réel écoulé sont donc les chiffres honnêtes à présenter aux joueurs. Ne livrez pas un rayon qui n'a jamais été exécuté.

### Comportement d'une partie

*prégénération*

| Clé                    | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         | Pourquoi la définir                                                                |
| ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------------------------------- |
| `pregenResume`         | `true` : une exécution arrêtée ou interrompue reprend là où elle s'était arrêtée. La dimension, le centre et le rayon de l'exécution sont écrits dans la sauvegarde au démarrage, et le décompte atteint toutes les dix secondes : un plantage, une coupure de courant ou un arrêt en cours d'exécution reprennent donc tous à environ dix secondes de là où ils se sont arrêtés, au chargement suivant. Une exécution arrêtée volontairement, par commande ou par le chien de garde de blocage, reste arrêtée. `false` : l'exécution repart depuis le début | Longues exécutions sur serveurs ; les petites redémarrent à peu de frais sans cela |
| `pregenChunksInFlight` | Combien de chunks l'exécution demande au jeu à la fois. Plus il y en a, plus les threads de génération restent occupés et moins le serveur répond à ceux qui sont retenus à regarder                                                                                                                                                                                                                                                                                                                                                                         | À augmenter sur un serveur vide, à baisser sur un serveur où l'on joue             |

### Ce que voient les joueurs

*prégénération*

| Clé                                                            | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        | Pourquoi la définir                                                                                                                                      |
| -------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pregenRunningSays`, `pregenFinishedSays`, `pregenStoppedSays` | Les messages de chaque étape. Le premier peut contenir `%d` pour le pourcentage puis, après lui, `%s` pour le nom de la dimension, ou `%1$d` et `%2$s` pour les mettre dans l'ordre voulu. Laissés à leurs valeurs par défaut, ils parlent la langue de chaque joueur                                                                                                                                                                                                                                                                                                                                       | Reformulez-les dans la voix de votre pack, nommez la dimension quand plusieurs sont créées, ou faites-les taire                                          |
| `pregenSpectatingSays`                                         | La ligne de retenue au milieu de l'écran pendant la création du terrain. Laissée à sa valeur par défaut, elle parle la langue de chaque joueur ; vide, elle n'affiche rien                                                                                                                                                                                                                                                                                                                                                                                                                                  | Gardez-la sous environ trente-cinq caractères, sinon les petites fenêtres la tronquent                                                                   |
| `pregenLogo`                                                   | Où se tient le logo à la fin de la prégénération : `left`, `center` ou `right`, au-dessus du texte du milieu de l'écran, affiché quelques secondes puis disparaissant en fondu avec le brouillard                                                                                                                                                                                                                                                                                                                                                                                                           | Il est toujours affiché ; un mot inconnu est lu comme `center`                                                                                           |
| `welcomeSays`                                                  | Le message d'accueil vert, affiché à chaque connexion et après la prégénération. Une entrée simple est la ligne valable partout ; une entrée `dimension=message` la remplace pour cette dimension et accueille aussi chaque arrivée là-bas, par ex. `"minecraft:the_nether=Welcome to the Nether!"`. La dimension peut aussi s'écrire `0`, `-1` ou `1` comme en 1.12.2, et personne n'est accueilli en arrivant pendant la création du terrain. Un message vide après le `=` fait taire cette dimension ; une liste vide n'affiche rien. Laissé à sa valeur par défaut, il parle la langue de chaque joueur | Une ligne simple nomme votre pack ; ajoutez des lignes par dimension pour thématiser chaque monde. Gardez les lignes sous environ trente-cinq caractères |
| `saysCard`                                                     | `true` : affiche les lignes que dit ce mod, l'accueil, la note de création du terrain que reçoit un joueur qui se connecte en cours d'exécution et la fin de l'exécution (la progression en cours reste dans la barre d'action), ainsi que les lignes de menace, sous forme de carte dans le coin inférieur droit au lieu du chat. La carte glisse en place, reste huit secondes puis s'estompe, et s'affiche aussi par-dessus un écran ouvert. `false` : les lignes vont dans le chat                                                                                                                      | Activez-la quand le chat est chargé ou que les lignes doivent se lire comme une partie du monde plutôt que comme du bavardage                            |
| `saysIcon`                                                     | Un objet dessiné sur la carte, par ex. `minecraft:compass`. Vide, rien n'est dessiné                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        | Donnez à la carte l'emblème de votre pack                                                                                                                |
| `saysColor`                                                    | La couleur de fond de la carte en hexadécimal, par ex. `1E2630`. Vide, un gris ardoise sombre est utilisé                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | Accordez-la à la palette de votre pack                                                                                                                   |
| `saysImage`                                                    | Un PNG des assets client du pack, par ex. `rubyworld:textures/gui/card.png`, étiré sur la carte comme fond et dessiné par-dessus la couleur. Vide, rien n'est dessiné                                                                                                                                                                                                                                                                                                                                                                                                                                       | Donnez à la carte un panneau peint ; gardez l'image large et basse, elle est étirée à la taille que le texte exige                                       |
| `saysBackground`                                               | `true` : dessine le panneau de la carte, sa bordure et le liseré de couleur, ainsi que le fond sombre derrière l'accueil et les notes au milieu de l'écran pendant qu'un joueur est retenu. À `false`, il ne reste que le texte, qui garde son ombre, et `saysImage` s'il est défini                                                                                                                                                                                                                                                                                                                        | Laissez les lignes flotter par-dessus le monde, ou laissez un `saysImage` peint se suffire à lui-même                                                    |
| `saysFont`                                                     | La police dans laquelle est dessiné le texte de la carte, nommée `namespace:name`, par ex. `rubyworld:runes`. Vide, la police RDPL, `resourcedatapackloader:rdpl`, est utilisée. Le fichier qu'elle nomme est décrit sous Cartes                                                                                                                                                                                                                                                                                                                                                                            | Donnez à la carte la typographie propre à votre pack                                                                                                     |
| `toasts`                                                       | Lesquels des toasts du jeu, les fenêtres contextuelles dans le coin supérieur droit, sont affichés. `true` les affiche tous et `false` aucun ; une liste n'affiche que les sortes qu'elle nomme : `advancements`, `recipes` pour les recettes débloquées, `tutorial` pour les conseils du tutoriel, `system` pour les notifications propres au jeu, et `other` pour tous les toasts que les autres ne couvrent pas, tels que ceux d'autres mods. Par défaut, aucun n'est affiché. Le client d'un joueur prend la valeur à sa connexion                                                                      | Gardez `["advancements"]` quand votre pack guide les joueurs par des advancements et que le reste gêne                                                   |
| `hiddenToasts`                                                 | Toasts qui ne s'affichent jamais, même quand `toasts` affiche leur sorte. Un toast système se nomme par son identifiant en minuscules, comme `periodic_notification`, et tout autre toast par son nom de classe complet, y compris ceux des mods, comme `net.minecraft.client.gui.components.toasts.TutorialToast`. Le serveur envoie la liste à chaque joueur à sa connexion. Les noms vanilla sont listés sous ce tableau. Un identifiant système inconnu est consigné comme erreur dans `logs/rdpl.log`, donc une faute de frappe s'y voit.                                                              | Coupez les notifications dont votre pack ne veut pas, comme les périodiques                                                                              |

Noms vanilla des toasts pour `hiddenToasts`. En 26.1.2, les identifiants système sont `narrator_toggle`, `world_backup`, `pack_load_failure`, `world_access_failure`, `pack_copy_failure`, `file_drop_failure`, `periodic_notification`, `low_disk_space`, `chunk_load_failure`, `chunk_save_failure` et `unsecure_server_warning`, et les 26.2, 26.3 et 26.4.1 ajoutent `friend_system_notification`. Les autres toasts sont `AdvancementToast`, `RecipeToast` et `TutorialToast`, avec `FriendToast` ajouté en 26.2, 26.3 et 26.4.1. `NowPlayingToast` ne peut pas être masqué sur les 26.x.

### Sauvegarde et réinitialisation de la carte

*prégénération*

| Clé                     | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | Pourquoi la définir                                                                                            |
| ----------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------- |
| `pregenBackup`          | `true` : copier le monde dans une sauvegarde vierge une fois la prégénération terminée, tant que les joueurs sont encore retenus. La génération n'est alors payée qu'une fois : une réinitialisation ultérieure, ou un nouveau monde avec le même pack et la même graine, restaure la copie au lieu de générer à nouveau, ce qui est bien plus rapide que de prégénérer deux fois. La copie est conservée hors de la sauvegarde, dans `rdpl-pristine/<world>` à côté d'elle, de sorte que les sauvegardes d'un autre mod ne l'emportent pas et qu'elle n'apparaît pas dans un dossier qu'ils gèrent. Une copie dont les packs ne correspondent plus à ceux chargés est jetée et refaite à partir du monde en cours, si bien qu'un changement de pack ne réinitialise jamais vers la carte de quelqu'un d'autre. `false` : aucune copie n'est faite, et une réinitialisation ou un nouveau monde génère à nouveau | `false`                                                                                                        |
| `pregenBackupSays`      | La ligne au milieu de l'écran affichée aux joueurs pendant que cette copie est faite, avec le pourcentage derrière. Vide, rien n'est affiché et la copie se fait en silence                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      | `Pack requested world backup`                                                                                  |
| `resetSays`             | La ligne au milieu de l'écran affichée aux joueurs pendant que `/rdplserver reset` ou la fin d'une manche remet la carte en place. Vide, la réinitialisation se fait en silence                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  | `Pack requested map reset`                                                                                     |
| `resetSendsTo`          | Où les joueurs sont placés par une réinitialisation : `spawn`, une position sous la forme `x,y,z` ou `x,z`, où la hauteur est un bloc au-dessus du niveau de la mer, ou l'une ou l'autre derrière `dimension:` pour les envoyer dans un autre monde, la dimension par id ou sous la forme `0`, `-1` ou `1` de la 1.12.2, ce qui permet à une réinitialisation de déposer tout le monde dans un hall d'attente plutôt que de le remettre dans l'arène                                                                                                                                                                                                                                                                                                                                                                                                                                                             | `spawn`                                                                                                        |
| `resetRuns`             | Une fonction exécutée après qu'une réinitialisation a vidé la carte, nommée `namespace:path`. C'est ce qui reconstruit l'arène, puisqu'un pack qui a créé sa carte à partir d'une fonction peut simplement la relancer une seconde fois. Vide, rien n'est exécuté                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | vide                                                                                                           |
| `resetClearsEntities`   | `true` : supprimer toute entité qui n'est pas un joueur. Mobs, objets au sol et expérience disparaissent tous, ce qui remet la carte comme au départ. `false` : les entités restent en place                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | `true`                                                                                                         |
| `resetClearsScores`     | `true` : remettre à rien chaque objectif que tient le pack, pour qu'un nouveau match reparte de zéro. Les équipes elles-mêmes sont conservées. `false` : les objectifs gardent leurs scores                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      | `true`                                                                                                         |
| `resetClearsInventory`  | `true` : vider l'inventaire de chaque joueur, armure et seconde main comprises, pour qu'une manche commence avec ce que distribue la carte et non ce que la précédente a laissé. Le `gives` d'un camp est redistribué juste après. `false` : les inventaires sont conservés                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      | `false`                                                                                                        |
| `resetClearsExperience` | `true` : remettre l'expérience de chaque joueur au niveau zéro. `false` : l'expérience est conservée                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | `false`                                                                                                        |
| `resetClearsGates`      | Oublie les déverrouillages et les compteurs de passages de chaque équipe, pour que les passages d'équipe repartent verrouillés. Les passages gardés pour un seul joueur ou pour le monde entier sont laissés tels quels. `false` : les passages sont conservés.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  | `false`                                                                                                        |
| `resetClearsCards`      | Oublie quelles cartes à usage unique par monde ont été jouées, pour qu'elles puissent se jouer à nouveau dans la manche suivante. `false` : les cartes restent épuisées.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         | `false`                                                                                                        |
| `resetClearsData`       | Vide les données que gardent les scripts, celles du monde, de chaque joueur et de chaque équipe, telles que `data()`, `data(player)` et `teamData(name)` les stockent. `false` : les données sont conservées.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | `false`                                                                                                        |
| `resetClearsClaims`     | Libère chaque chunk réclamé, chaque ancre et chaque réclamation en attente dans chaque dimension. `false` : les réclamations sont conservées.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | `false`                                                                                                        |
| `resetClearsOwnership`  | Oublie chaque enregistrement de propriétaire. À utiliser avec `resetClearsClaims`, car les réclamations sans leurs propriétaires restent pointées vers personne. `false` : les propriétaires sont conservés.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | `false`                                                                                                        |
| `resetClearsEnderChest` | Vide le coffre de l'Ender de chaque joueur. Un joueur hors ligne lors de la remise à zéro voit vidé, à sa prochaine connexion, celui de ses éléments (inventaire, expérience, coffre de l'Ender) réglé pour être vidé, afin que personne ne garde ce que la manche précédente a laissé. `false` : les coffres de l'Ender sont conservés.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         | `false`                                                                                                        |
| `spawnChunkRadius`      | À quelle distance du point d'apparition, en blocs, les chunks sont maintenus chargés, qu'un joueur s'y trouve ou non, arrondie en chunks entiers : `(blocks + 8) / 16` dans chaque sens, de sorte que le défaut `128` en maintient 8. Au démarrage d'un monde, l'Overworld prépare un carré de 4 chunks de plus dans chaque sens avant que le serveur soit prêt. `0` n'en prépare ni n'en maintient aucun. RDPL les maintient avec ses propres tickets de chunk : en 1.21.1, la règle de jeu `spawnChunkRadius` ne fait donc rien tant que cette clé est en vigueur                                                                                                                                                                                                                                                                                                                                              | Maintenir en marche une machine ou une ferme au point d'apparition, ou désactiver les chunks de spawn avec `0` |
| `spawnChunkRadii`       | Un rayon pour l'Overworld écrit sous la forme `dimension=blocks`, comme dans `minecraft:overworld=64`, qui remplace `spawnChunkRadius`. Seul l'Overworld a des chunks de spawn : une entrée pour toute autre dimension ne change donc rien                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       | Dimensionner la zone d'apparition dans un pack qui fixe ses rayons par dimension                               |

---

[Sommaire](../../HOWTO.md#français) · [← Précédent](06-the-world.md) · [Suivant →](08-game-modes.md)
