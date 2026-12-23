[Sommaire](../../HOWTO.md#français) · [← Précédent](09-control-1.md) · [Suivant →](10-other-mods.md)

## Ce que fait chaque groupe

*contrôle*

### Minerais

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockOres": true,
    "oreWhitelist": ["minecraft", "mypack"],
    "oreTypes": ["COAL", "IRON"],
    "oreTypesAreBlacklist": true,
    "blockOreDimensions": [0, -1],
    "blockOreDimensionsAreBlacklist": false,
    "prospectItems": ["minecraft:compass=iron_vein|coal_seam", "mypack:dowsing_rod=*,12"],
    "prospectItemsAreBlacklist": false,
    "prospectWear": 2,
    "prospectSlow": 2,
    "prospectDrops": false
  }
}
```

| Réglage                          | Type                      | Défaut          | Rôle                                                                                                                                                                                                                                                                                                                                             |
| -------------------------------- | ------------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockOres`                      | booléen                   | `false`         | `true` : empêche tous les mods et Minecraft de générer du minerai, sauf les mods nommés dans `oreWhitelist`. Seule la génération qui passe par l'événement de génération de minerai de Forge peut être atteinte, ce qui couvre Minecraft et la plupart des mods, mais pas tous. `false` : le minerai se génère normalement, et rien n'est bloqué |
| `oreWhitelist`                   | liste d'ids de mod        | `["minecraft"]` | Les mods encore autorisés à générer des minerais tant que `blockOres` vaut `true`                                                                                                                                                                                                                                                                |
| `oreTypes`                       | liste de types de minerai | aucun           | Les types de minerai auxquels s'applique le blocage, écrits comme les noms Forge, `COAL`, `IRON`. Vide signifie tous les types                                                                                                                                                                                                                   |
| `oreTypesAreBlacklist`           | booléen                   | `true`          | `true` : les types de `oreTypes` sont ceux qui sont bloqués. `false` : seuls ces types sont générés                                                                                                                                                                                                                                              |
| `blockOreDimensions`             | liste d'entiers           | aucun           | Les dimensions auxquelles s'applique le blocage des minerais, vide signifiant chacune d'elles. Une dimension hors du périmètre n'est pas touchée du tout, donc les minerais d'un autre mod s'y génèrent alors que l'Overworld reste bloqué                                                                                                       |
| `blockOreDimensionsAreBlacklist` | booléen                   | `false`         | `true` : les dimensions listées sont celles qu'on laisse tranquilles. `false` : seules les dimensions listées sont touchées                                                                                                                                                                                                                      |
| `prospectItems`                  | liste de `item=entries`   | aucun           | Les objets qui prospectent les entrées de worldgen de forme `vein` quand un joueur accroupi casse un bloc avec l'un d'eux en main. La forme est décrite dans le paragraphe ci-dessous                                                                                                                                                            |
| `prospectItemsAreBlacklist`      | booléen                   | `false`         | `true` : la liste de chaque objet désigne les entrées qu'il ne lit pas. `false` : la liste de chaque objet désigne les entrées qu'il lit                                                                                                                                                                                                         |
| `prospectWear`                   | entier                    | `2`             | Combien de fois l'usure normale coûte à l'outil une casse de prospection. `2`, le double, est le minimum autorisé, et un objet sans durabilité ne paie rien                                                                                                                                                                                      |
| `prospectSlow`                   | entier                    | `2`             | Combien de fois plus longtemps un joueur accroupi avec un objet marqué met à casser un bloc. `1` est la vitesse normale                                                                                                                                                                                                                          |
| `prospectDrops`                  | booléen                   | `false`         | `true` : un bloc cassé en mode prospection lâche quand même son butin et donne de l'expérience. `false` : l'échantillon est consommé                                                                                                                                                                                                             |

**La lecture.** Une entrée `prospectItems` s'écrit `item=entry|entry[,radius in chunks]`, ou `item=*[,radius]` pour chaque entrée de filon, le rayon valant 8 par défaut. Un joueur accroupi qui casse un bloc avec un tel objet en main reçoit, pour chaque entrée qu'il lit, `Possible hit on <ore> <direction> of this location, <deeper down | higher up | at about this depth>` — un des huit points cardinaux ou intercardinaux depuis le bloc cassé vers le filon généré le plus proche, et jamais une position ; `at this location` quand le bloc se trouve déjà à portée du filon, et `No sign of anything here` quand rien n'est généré dans le rayon. Le minerai est nommé par le `prospectAs` de l'entrée, sinon par son nom de fichier. La lecture rejoue les mêmes tirages que la génération, donc elle est juste pour un terrain pas encore créé, et un objet marqué indique dans son infobulle ce qu'il prospecte.

### Biomes

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockBiomes": true,
    "biomeWhitelist": ["minecraft", "mypack"],
    "biomeNames": ["minecraft:mesa", "minecraft:mesa_rock"],
    "biomeNamesAreBlacklist": true,
    "blockBiomeDimensions": [0],
    "blockBiomeDimensionsAreBlacklist": false
  }
}
```

| Réglage                            | Type                    | Défaut           | Rôle                                                                                                                                                                                                                                                                                                                                                                                                              |
| ---------------------------------- | ----------------------- | ---------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockBiomes`                      | booléen                 | `false`          | `true` : empêche tous les biomes de se générer, sauf ceux des mods de `biomeWhitelist`. Les biomes bloqués sont remplacés sur la carte de biomes terminée, la seule façon d'atteindre les océans, les îles de champignons, les variantes de mesa, la jungle, les collines et les rivages. Bloquez-les tous et l'Overworld devient de lui-même un monde du vide. `false` : les biomes se génèrent comme d'habitude |
| `biomeWhitelist`                   | liste d'ids de mods     | `minecraft`      | Les mods dont les biomes se génèrent encore tant que `blockBiomes` est à `true`. Un biome de pack utilise le namespace du pack                                                                                                                                                                                                                                                                                    |
| `biomeNames`                       | liste de noms de biomes | aucun            | Les biomes auxquels cela s'applique par leur nom, quel qu'en soit le propriétaire et quoi que dise la liste blanche. Un nom courant comme `Birch Forest`, un nom de registre complet, un simple chemin comme `mesa`, ou un type du dictionnaire de biomes `#`, quelle que soit la casse                                                                                                                           |
| `biomeNamesAreBlacklist`           | booléen                 | `true`           | `true` : les noms de `biomeNames` sont bloqués. `false` : seuls ces noms sont générés                                                                                                                                                                                                                                                                                                                             |
| `blockBiomeDimensions`             | liste d'entiers         | `0`, l'Overworld | Les dimensions auxquelles s'applique le blocage des biomes. Vide signifie chacune d'elles                                                                                                                                                                                                                                                                                                                         |
| `blockBiomeDimensionsAreBlacklist` | booléen                 | `false`          | `true` : le blocage saute les dimensions listées. `false` : il ne s'applique qu'à elles                                                                                                                                                                                                                                                                                                                           |

`blockBiomes` et `biomeWhitelist` fonctionnent par mod, et `biomeNames` avec `biomeNamesAreBlacklist` par nom. Les biomes bloqués sont remplacés sur la carte de biomes terminée, ce qui est la seule façon d'atteindre les océans, les îles de champignons, les variantes de mesa, la jungle, les collines et les rivages, car ils sont choisis en dehors des listes qu'un mod peut modifier. Bloquez tous les biomes et l'Overworld devient de lui-même un monde du vide. `blockBiomeDimensions` limite le tout à certaines dimensions, vide signifiant chacune d'elles, et `blockBiomeDimensionsAreBlacklist` transforme cette liste en exclusion.

`biomeNames`, `biomeWhitelist` et `flatBedrockBiomes` acceptent aussi, à côté des noms simples, des entrées à motif et des entrées combinées. Cet exemple bloque le biome mesa, chaque biome dont le nom se termine par `ocean`, et chaque biome dont le nom contient `ocean` et qui est soit froid, soit l'océan profond :

```json
{
  "settings": {
    "biomeNames": [
      "minecraft:mesa",
      {"regex": "minecraft:.*ocean"},
      {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}
    ],
    "biomeNamesAreBlacklist": true
  }
}
```

| Entrée                   | Correspond à                                                                                                                                                          |
| ------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `{"regex": "<pattern>"}` | Les biomes dont le nom de registre complet, comme `minecraft:deep_ocean`, correspond à tout le motif. Dans `biomeWhitelist`, l'entrée teste le biome, pas l'id du mod |
| `{"and": [<entrées>]}`   | Les biomes auxquels correspondent toutes les entrées incluses                                                                                                         |
| `{"or": [<entrées>]}`    | Les biomes auxquels correspond au moins une des entrées incluses                                                                                                      |

Une entrée dans `and` ou `or` est un nom simple, sous les formes ci-dessus, ou un autre objet. Un motif qui n'est pas une expression régulière valide est signalé dans le journal avec le fichier, la liste et le motif, et son entrée est ignorée. Un motif qui ne correspond à aucun biome enregistré est signalé lui aussi. Voir la page de référence pour le tableau complet.

#### Fonctionnalités et lacs par biome

*ce que fait chaque groupe*

**Une entrée de biome peut retirer des fonctionnalités du monde et ajouter un lac.** Le bloc `biomes` à l'intérieur de `settings` prend une entrée par biome, nommée par son id, un chemin seul comme `plains`, un nom courant, ou un type de biome `#` comme `#SANDY`. `remove_features` liste les fonctionnalités qui cessent d'être générées dans les biomes que l'entrée nomme. `lakes` ajoute dans ces biomes un lac du bloc choisi.

```json
{
  "settings": {
    "biomes": {
      "minecraft:plains": {
        "remove_features": ["minecraft:lake_water", "minecraft:tree"],
        "lakes": { "block": "minecraft:lava", "chance": 6 }
      },
      "#SANDY": {
        "remove_features": ["minecraft:cactus", "minecraft:desert_well"]
      }
    }
  }
}
```

| Clé               | Type          | Défaut | Ce qu'elle fait                                                                                                                                                                                                                     |
| ----------------- | ------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `remove_features` | liste d'ids   | aucun  | Fonctionnalités dont la génération est annulée dans les biomes nommés par l'entrée. Un id absent du tableau ci-dessous est signalé une fois dans le journal avec les ids connus, et ignoré                                          |
| `lakes`           | objet         | aucun  | Ajoute un lac de `block` dans les biomes nommés par l'entrée, posé par le générateur de lacs vanilla quand le peuplement du chunk se termine. Un chunk qui contient un village n'en reçoit aucun, comme pour les lacs d'eau vanilla |
| `lakes.block`     | id de bloc    | aucun  | Le bloc dont le lac est rempli, `minecraft:water`, `minecraft:lava` ou tout autre bloc. Obligatoire                                                                                                                                 |
| `lakes.chance`    | nombre entier | `4`    | Un chunk sur ce nombre reçoit un lac, comme `waterLakeChance` dans vanilla. `1` signifie chaque chunk. Chaque lac est un essai à un endroit au hasard, et un essai qui ne trouve pas de place ne pose rien                          |

| Id de fonctionnalité          | Ce qui cesse d'être généré                  |
| ----------------------------- | ------------------------------------------- |
| `minecraft:tree`              | Les arbres                                  |
| `minecraft:flower`            | Les fleurs                                  |
| `minecraft:grass`             | Les herbes hautes et les fougères           |
| `minecraft:dead_bush`         | Les buissons morts                          |
| `minecraft:mushroom`          | Les champignons                             |
| `minecraft:big_mushroom`      | Les champignons géants                      |
| `minecraft:reed`              | La canne à sucre                            |
| `minecraft:cactus`            | Les cactus                                  |
| `minecraft:sand`              | Les plaques de sable                        |
| `minecraft:gravel`            | Les plaques de gravier                      |
| `minecraft:clay`              | Les plaques d'argile                        |
| `minecraft:lily_pad`          | Les nénuphars                               |
| `minecraft:pumpkin`           | Les plaques de citrouilles                  |
| `minecraft:desert_well`       | Les puits du désert                         |
| `minecraft:ice_spike`         | Les pics de glace                           |
| `minecraft:fossil`            | Les fossiles                                |
| `minecraft:forest_rock`       | Les rochers moussus                         |
| `minecraft:lake_water`        | Les lacs d'eau                              |
| `minecraft:lake_lava`         | Les lacs de lave                            |
| `minecraft:dungeon`           | Les donjons                                 |
| `minecraft:animals`           | Les animaux apparus avec le chunk           |
| `minecraft:freeze`            | Les couches de glace et de neige en surface |
| `minecraft:nether_fire`       | Le feu du Nether                            |
| `minecraft:nether_glowstone`  | Les grappes de glowstone du Nether          |
| `minecraft:nether_lava`       | La lave du Nether                           |
| `minecraft:nether_lava_small` | Les petites poches de lave du Nether        |
| `minecraft:nether_magma`      | Le magma du Nether                          |

Une fonctionnalité est jugée d'après le biome en un point du chunk en cours de peuplement, donc un chunk à la frontière de deux biomes suit ce seul biome en entier. `minecraft:lake_water` et `minecraft:lake_lava` arrêtent les lacs que le générateur du monde crée lui-même, et laissent ceux qu'ajoute `lakes`.

### Générateurs

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockWorldGenerators": true,
    "generatorWhitelist": ["minecraft", "mypack"],
    "blockedGenerators": ["tconstruct"],
    "blockGeneratorDimensions": [0],
    "blockGeneratorDimensionsAreBlacklist": false,
    "generatorTypes": ["ores", "lakes"],
    "generatorTypesAreBlacklist": true,
    "generatorTypeMap": ["mrtjpcore=ores", "deworldgenhandler=structures"],
    "logBlockedGenerators": true
  }
}
```

| Réglage                                | Type                                                          | Défaut           | Rôle                                                                                                                                                                                                                                                                                                                                                            |
| -------------------------------------- | ------------------------------------------------------------- | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | booléen                                                       | `false`          | `true` : empêche les autres mods de générer via leurs propres générateurs de monde, c'est ainsi que les mods ajoutent ce que les événements de Forge ne voient jamais : îles de slimes, cristaux de grotte et autres. La génération propre à ce mod par les packs n'est jamais bloquée. `false` : les générateurs de monde des autres mods tournent normalement |
| `generatorWhitelist`                   | liste d'ids de mods                                           | `minecraft`      | Les mods qui ont encore le droit d'exécuter leurs propres générateurs                                                                                                                                                                                                                                                                                           |
| `blockedGenerators`                    | liste d'identifiants de mods ou de fragments de nom de classe | aucun            | Générateurs individuels bloqués d'office, quoi que dise la liste blanche                                                                                                                                                                                                                                                                                        |
| `blockGeneratorDimensions`             | liste d'entiers                                               | `0`, l'Overworld | Les dimensions concernées. Vide signifie toutes                                                                                                                                                                                                                                                                                                                 |
| `blockGeneratorDimensionsAreBlacklist` | booléen                                                       | `false`          | `true` : le blocage saute les dimensions listées. `false` : il ne s'applique qu'à elles                                                                                                                                                                                                                                                                         |
| `generatorTypes`                       | liste de types                                                | aucun            | Bloque selon ce qu'un générateur produit plutôt que selon son propriétaire : `ores`, `structures`, `flora`, `lakes`, `terrain`, ou `unknown` pour ceux qui ne correspondent à rien                                                                                                                                                                              |
| `generatorTypesAreBlacklist`           | booléen                                                       | `true`           | `true` : les types de `generatorTypes` sont ceux qui sont bloqués. `false` : seuls ces types sont générés                                                                                                                                                                                                                                                       |
| `generatorTypeMap`                     | liste de `motif=type`                                         | aucun            | Types pour les générateurs dont le nom de classe ne dit rien, le motif étant un identifiant de mod ou une partie du nom de classe d'un générateur. Les entrées associées sont vérifiées avant les mots intégrés, elles corrigent donc aussi un générateur que les mots interprètent de travers                                                                  |
| `logBlockedGenerators`                 | booléen                                                       | `true`           | `true` : journalise chaque générateur avec le type qui lui a été attribué la première fois qu'il est bloqué. `/rdplserver generators` affiche les totaux cumulés par mod et par type. `false` : rien n'est journalisé                                                                                                                                           |

`blockWorldGenerators` empêche les autres mods de générer via leurs propres générateurs de monde, c'est ainsi que les mods ajoutent ce que les événements de Forge ne voient jamais, îles de slimes, cristaux de grotte et autres. `generatorWhitelist` conserve les mods nommés, `blockedGenerators` désigne des générateurs individuels, et la génération propre à ce mod par les packs n'est jamais bloquée. `blockGeneratorDimensions` la limite à certaines dimensions, `blockGeneratorDimensionsAreBlacklist` permettant d'inverser la liste.

`generatorTypes` bloque selon ce qu'un générateur produit plutôt que selon le mod qui le possède : `ores`, `structures`, `flora`, `lakes`, `terrain`, ou `unknown` pour ceux qui ne correspondent à rien. `generatorTypesAreBlacklist` décide du sens : `true`, les types listés sont bloqués ; `false`, seuls les types listés se génèrent. Un type bloque quoi que dise la liste blanche, comme le fait `oreTypes`, ce qui permet d'empêcher tous les mods d'ajouter des minerais tout en laissant leurs donjons et leurs arbres tranquilles.

Le type est déduit du nom de classe du générateur, comparé à une liste de mots intégrée pour chaque type. Cela interprète correctement la plupart des mods, `NetherOreGenerator` donne des minerais, `SlimeIslandGenerator` des structures, mais un générateur dont le nom ne désigne rien de précis, comme le `SimpleGenHandler` de ProjectRed ou le `DEWorldGenHandler` de Draconic Evolution, ressort comme `unknown`. `generatorTypeMap` corrige cela à la main, un `motif=type` par ligne, où le motif est un identifiant de mod ou une partie du nom de classe d'un générateur :

```
mrtjpcore=ores
deworldgenhandler=structures
```

Les entrées associées sont vérifiées avant les mots intégrés, elles corrigent donc aussi un générateur que les mots interprètent de travers. Mettez `logBlockedGenerators` à `true` et chaque générateur est journalisé avec le type qui lui a été attribué la première fois qu'il est bloqué, et `/rdplserver generators` affiche les totaux cumulés par mod et par type.

### Remplacements

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockReplacements": [
      "bigreactors:oreyellorite=minecraft:stone",
      "mekanism:oreblock:0=minecraft:stone"
    ],
    "blockReplacementDimensions": [0],
    "blockReplacementDimensionsAreBlacklist": false,
    "blockReplacementMinHeight": 0,
    "blockReplacementMaxHeight": 255,
    "blockReplacementKey": "cleanup_v1"
  }
}
```

| Réglage                                  | Type                 | Défaut  | Rôle                                                                                                                                                                                                                       |
| ---------------------------------------- | -------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | liste de `bloc=bloc` | aucun   | Blocs remplacés dans les chunks déjà existants, avec une méta facultative de chaque côté. Chaque chunk n'est traité qu'une fois à son chargement et marqué dans ses propres données, il n'est donc jamais traité deux fois |
| `blockReplacementDimensions`             | liste d'entiers      | aucun   | Les dimensions concernées. Vide signifie toutes                                                                                                                                                                            |
| `blockReplacementDimensionsAreBlacklist` | booléen              | `false` | `true` : le remplacement saute les dimensions listées. `false` : il ne s'applique qu'à elles                                                                                                                               |
| `blockReplacementMinHeight`              | entier               | `0`     | Le y le plus bas examiné                                                                                                                                                                                                   |
| `blockReplacementMaxHeight`              | entier               | `255`   | Le y le plus haut examiné                                                                                                                                                                                                  |
| `blockReplacementKey`                    | texte                | `0000`  | Changez-la et chaque chunk repasse par le remplacement                                                                                                                                                                     |

`blockReplacements` remplace des blocs dans les chunks déjà existants, un `bloc=bloc` par ligne, avec une méta facultative de chaque côté :

```
bigreactors:oreyellorite=minecraft:stone
mekanism:oreblock:0=minecraft:stone
tconstruct:ore:0=minecraft:netherrack
```

Chaque chunk est traité une seule fois, lorsqu'il est chargé depuis le disque, et marqué dans les données propres au chunk pour ne jamais être traité deux fois. Un chunk généré pour la première fois est nettoyé à son prochain chargement plutôt qu'immédiatement, car les chunks voisins y écrivent encore pendant sa génération. Un chunk situé en bordure des terres explorées est nettoyé mais pas marqué, il est donc nettoyé de nouveau une fois que le terrain qui l'entoure existe. `blockReplacementDimensions` et `blockReplacementDimensionsAreBlacklist` choisissent où, `blockReplacementMinHeight` et `blockReplacementMaxHeight` choisissent la tranche du monde à examiner, et `blockReplacementKey` est un texte que vous changez pour que chaque chunk repasse par le traitement. Il s'exécute que `retrogen` soit à `true` ou à `false`, car un monde à nettoyer est généralement un monde où l'on ne veut pas ajouter de nouveaux filons. Il ne fait que remplacer des blocs : ce qu'un mod a généré sous forme de structure ne peut pas être retiré ainsi, car le terrain qu'elle a remplacé n'a jamais été enregistré.

### Villages

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageBlocks": [
      "minecraft:cobblestone=mypack:ruby_brick",
      "minecraft:cobblestone=minecraft:mossy_cobblestone,20",
      "minecraft:planks=minecraft:sandstone,100,under=minecraft:sand"
    ],
    "villagePieces": ["field1", "field2"],
    "villagePiecesAreBlacklist": true,
    "villagePlotsLeast": 12,
    "villagePlotsMost": 30,
    "villagePlotsBackRow": true,
    "villageTieStreets": true,
    "villageBlockSizes": ["32=3", "64=1"],
    "villageLayout": "mypack:downtown",
    "villageCitySpacing": 1,
    "villagePathSupportBlock": "minecraft:cobblestone",
    "villagePathBridgeBlock": "minecraft:planks",
    "villagePathBridgeBarrierBlock": "minecraft:fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeSidewalkBlock": "minecraft:stone_slab",
    "villagePathBridgeDrop": 4,
    "villagePathBridgeFrameBlock": "minecraft:log",
    "villagePathBridgeFrameTopBlock": "minecraft:planks",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathPierCargo": ["minecraft:chest=1", "minecraft:hay_block=2,2", "empty=5"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo",
    "villagePathTunnelBlock": "minecraft:stonebrick",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:glowstone",
    "villagePathTunnelLightRun": 8,
    "villageSewerBlock": "minecraft:stonebrick",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:stone_slab",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 25,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true,
    "villageSubwayLines": 1,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "ew",
    "villageSubwayWidth": 3,
    "villageSubwayTracks": 1,
    "villageSubwayTrackGap": 2,
    "villageSubwayBlock": "minecraft:rail",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:planks",
    "villageSubwayTieRun": 2,
    "villageSubwayShoulderBlock": "minecraft:cobblestone",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "minecraft:golden_rail",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwaySurfaces": 25,
    "villageSubwayStationLength": 12,
    "villageSubwayStationRun": 96,
    "villageSubwayStationRepeat": 12,
    "villageSubwayStationFoot": 4,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:stone_slab",
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:log",
    "villageSubwayBenchLength": 5
  }
}
```

| Réglage                     | Type                             | Défaut | Rôle                                                                                                                                                                                                                                                                                                                                                  |
| --------------------------- | -------------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageBlocks`             | liste de `original=remplacement` | aucun  | Les blocs dont sont construits les éléments du village, appliqués après que tous les autres mods ont eu leur mot à dire. Une paire peut porter une probabilité et une condition, elle devient alors une règle ; les champs sont dans le tableau ci-dessous                                                                                            |
| `villagePieces`             | liste de noms d'éléments         | aucun  | Éléments de village vanilla nommés un par ligne : `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1`, `field2`. Une parcelle de pack est désignée par son propre modèle, tout comme les éléments ajoutés par d'autres mods                                                                                           |
| `villagePiecesAreBlacklist` | booléen                          | `true` | `true` : les éléments listés sont bloqués. `false` : seuls ces éléments se génèrent, et une liste blanche ne retire jamais que les éléments propres à vanilla                                                                                                                                                                                         |
| `villagePlotsLeast`         | entier                           | `0`    | Le moins de parcelles bâties dont un village se contente, en comptant maisons, fermes et parcelles de pack mais jamais les routes, les torches ni le puits. Un village dont le plan est plus petit est régénéré quelques fois et le plan le plus grand l'emporte. `0` conserve vanilla                                                                |
| `villagePlotsBackRow`       | booléen                          | `true` | `true` : une fois le village grandi, une deuxième passe place une parcelle juste derrière chaque parcelle qui donne sur une rue, tournée vers elle, avec le même tirage et le même test d'espace, si bien que l'intérieur d'un îlot entre deux rues est construit plutôt que laissé nu. `false` : l'intérieur d'un îlot entre deux rues est laissé nu |
| `villagePlotsMost`          | entier                           | `0`    | Le plus qu'il peut en avoir ; au maximum il cesse de croître tout net, plus de bâtiments ni de routes. `0` conserve vanilla                                                                                                                                                                                                                           |
| `villageTieStreets`         | booléen                          | `true` | `true` : un quartier qui ne peut pas prolonger ses rues jusqu'au village existant reçoit une rue de liaison droite tracée jusqu'à la rue la plus proche avec laquelle il s'aligne. `false` : un tel quartier est démonté                                                                                                                              |
| `villageCitySpacing`        | entier, 0 à 256                  | `0`    | `1`, avec `terrainAdaptation` à `true`, fait de chaque quartier du monde une ville, la ville continue. En 1.12.2, seul `1` change quelque chose : `0` et tout autre nombre laissent les villages semés selon `structureSpacing`                                                                                                                       |
| `villageBlockSizes`         | liste de `taille=poids`          | aucun  | La profondeur des îlots entre les rues parallèles d'une ville, tirée une fois par quartier d'après la position de sa place. Vide, tous les îlots prennent la taille de la plus grande parcelle que le pack fournit                                                                                                                                    |
| `villageLayout`             | texte                            | vide   | Désigne une [carte de plan de ville](07-generating-the-world.md#cartes-de-plan-des-villes), ou une liste pondérée de ces cartes, qui dispose le village d'après un plan de rues dessiné au lieu de le faire croître                                                                                                                                   |

Les villages utilisent les mêmes listes `structure=valeur` que toutes les autres structures, sous le nom `villages`, de sorte que `structureSpacing`, `structureMinDistanceFromSpawn`, `structureBiomes` et `structureBiomesAreBlacklist` les concernent tous. Une liste `structureBiomes` qui n'est pas une liste noire ajoute aussi tout biome nommé que la liste propre à la structure ne contenait pas, ce qui permet d'envoyer des villages dans les montagnes ; nommez-les par leur nom de registre pour cela, car seuls les noms de registre peuvent ajouter. Leur espacement a un plancher de 9, car vanilla en soustrait 8. `villagePieces` appartient au même groupe, un seul interrupteur couvre donc tout ce qui touche à l'emplacement des villages et à leurs matériaux, tandis que le groupe `villages` ne couvre que les parcelles qu'ajoute un pack.

`villageBlocks` remplace les blocs dont un village est construit, sous forme de paires `original=remplacement` : `minecraft:cobblestone=mypack:ruby_brick`. Il est appliqué après que tous les autres mods ont eu leur mot à dire, un pack l'emporte donc toujours, même contre les mods qui changent les matériaux des villages selon le biome. Les deux côtés acceptent un nom de bloc simple ou un nom avec états. Les routes sont désignées séparément par `villagePathBlock` et ses réglages voisins.

Une paire peut porter après elle une probabilité et une condition, écrites sous forme de champs séparés par des virgules, et elle devient alors une règle plutôt qu'un simple remplacement. `minecraft:cobblestone=minecraft:mossy_cobblestone,20` patine un cinquième des pavés qu'un village pose ; `minecraft:planks=minecraft:sandstone,100,under=minecraft:sand` change le sol uniquement là où une maison se dresse sur du sable. Les champs qui suivent la paire peuvent être donnés dans n'importe quel ordre, et une entrée qui nomme un champ qu'elle ne sait pas lire est refusée en entier plutôt qu'appliquée à moitié.

| Champ    | Valeur             | Défaut | Rôle                                                              |
| -------- | ------------------ | ------ | ----------------------------------------------------------------- |
| chance   | entier, de 1 à 100 | `100`  | Combien de fois la règle s'applique, sur cent                     |
| `at=`    | nom de bloc        | aucun  | Uniquement là où ce bloc se trouve déjà à l'emplacement bâti      |
| `under=` | nom de bloc        | aucun  | Uniquement là où ce bloc se trouve directement sous l'emplacement |

Une paire simple est résolue au moment où un élément demande au jeu avec quoi il doit construire, elle change donc d'un coup tous les murs de ce bloc. Une règle est évaluée à l'endroit où le bloc est réellement posé, emplacement par emplacement, ce qui donne un sens à la probabilité et à la condition, et elle voit le bloc tel qu'il est sur le point d'être placé, après l'intervention de toute paire simple. Les emplacements touchés par une probabilité sont calculés à partir de la graine du monde et de l'emplacement lui-même, de sorte qu'un même monde patine toujours les mêmes blocs, quel que soit le nombre de fois où il est généré.

Les routes ne sont jamais soumises à des règles, afin que les pentes, les ponts et les motifs de carrefour lisent toujours la route qu'ils ont posée. Une parcelle à modèle pose son propre fichier `.nbt` au lieu de construire à la manière du jeu, les règles n'y pénètrent donc pas ; ses blocs sont ceux du fichier. Les paires simples comme les règles fonctionnent que `terrainAdaptation` soit à `true` ou à `false`.

`villagePieces` désigne des éléments de village vanilla, `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1` et `field2`, et `villagePiecesAreBlacklist` décide du sens, ce qui permet de supprimer les champs de blé de vanilla en gardant les maisons, ou de ne lister que les éléments voulus. Une parcelle de pack est désignée par son propre modèle : soit par le nom complet, `mypack:big_house`, soit simplement `big_house`, soit par le nom propre de la parcelle si vous préférez. Un pack peut donc fournir dix parcelles et un modèle de monde peut en retirer une sans toucher aux neuf autres. Il en va de même des éléments ajoutés par d'autres mods, dont les maisons de Tektopia ou les parcelles de Recurrent Complex : une liste blanche ne retire jamais que les éléments propres à vanilla, y lister ceux de vanilla que vous voulez ne supprimera donc pas discrètement ceux de quelqu'un d'autre. Pour retirer un élément d'un mod, utilisez une liste noire et nommez-le, `tekhouse2` et consorts.

`villagePlotsLeast` et `villagePlotsMost` bornent le nombre de parcelles avec lesquelles un village est bâti, en comptant maisons, fermes et parcelles de pack, jamais les routes, les torches ni le puits. Un village dont le plan tombe sous le minimum est régénéré en plus grand, en quelques essais, et le plan le plus grand l'emporte, un terrain exigu peut donc rester en deçà de la demande. Au maximum, le village cesse de croître tout net : plus de bâtiments ni de routes. `0` à l'une ou l'autre extrémité conserve le comportement vanilla de ce côté.

`villageTieStreets`, `true` sauf indication contraire, trace une rue de liaison pour un quartier qui ne peut pas raccorder ses rues au village existant : une rue droite sur toute la largeur, depuis l'une des extrémités de rue du quartier jusqu'à la rue existante la plus proche avec laquelle il s'aligne, lorsque cette ligne est plus longue que la largeur d'une route, ne dépasse pas 112 rangées, est libre de tout élément, ne longe pas une rue parallèle, ne traverse pas un tunnel et est assez plane pour qu'on y marche. Sans lui, un tel quartier est démoli, ce qui cantonne une ville sur terrain accidenté à sa place et à ses quatre rues ; avec lui, le quartier se raccorde et continue de croître. Une ville en terrain plat en a rarement besoin, et sa valeur par défaut est `true` pour qu'un pack qui demande une grande ville en obtienne une ; mettez-le à `false` pour garder petite une ville sur terrain accidenté.

`villageBlockSizes` fixe la profondeur des îlots entre les rues parallèles d'une ville, sous forme d'entrées pondérées `taille=poids` : `32=3` et `64=1` donnent trois quartiers sur quatre avec des îlots profonds de 32 et le reste avec 64. Chaque quartier tire sa taille une fois d'après la position de sa place, un même monde obtient donc toujours le même mélange. Ses rues ouvrent des rues latérales le long de leur tracé tous les deux îlots plus une largeur de route, de sorte qu'un quartier de 16 forme une grille fine et un quartier de 64 une grille grossière, et deux rues parallèles conservent entre elles autant de blocs plus ceux du quartier voisin, si bien qu'un quartier de 32 à côté d'un quartier de 64 laisse 96 entre elles. Seules les parcelles qui tiennent dans la profondeur sont bâties le long des rues d'un quartier, et parmi celles qui conviennent, la probabilité d'une parcelle est son poids multiplié par sa largeur, de sorte que les îlots profonds favorisent les bâtiments qui les remplissent et qu'une parcelle de 64 de large ne donne jamais sur un îlot profond de 32. La longueur des rues et l'espacement des places suivent toujours la plus grande parcelle que le pack fournit, ce qui permet à chaque quartier de rejoindre la ville. Vide, tous les îlots prennent la taille de cette plus grande parcelle et les rues ne se ramifient qu'à leurs extrémités, comme avant.

`villageLayout` désigne une [carte de plan de ville](07-generating-the-world.md#cartes-de-plan-des-villes) qui dispose le village d'après un plan de rues dessiné au lieu de le faire croître ; vide, il croît comme d'habitude. Une liste pondérée comme `mypack:downtown=3,mypack:harbor` choisit une carte par village, une entrée sans poids comptant pour 1, tirée d'après la position du village et la graine du monde, si bien que le même monde donne toujours la même carte au même endroit.

#### Routes de village

*villages*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathBlock": "minecraft:stonebrick",
    "villagePathSupportBlock": "minecraft:gravel",
    "villagePathBridgeBlock": "minecraft:planks",
    "villagePathBridgeBarrierBlock": "minecraft:oak_fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeSidewalkBlock": "minecraft:planks",
    "villagePathBridgeDrop": 3,
    "villagePathBridgeFrameBlock": "minecraft:stonebrick",
    "villagePathBridgeFrameTopBlock": "minecraft:stone_slab",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathVergeBlock": "",
    "villagePathVergeWaterBlock": "minecraft:planks",
    "villagePathTunnelBlock": "minecraft:stonebrick",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:sea_lantern",
    "villagePathTunnelLightRun": 8,
    "villageSewerBlock": "minecraft:stonebrick",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:stonebrick:3",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:iron_trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 30,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true,
    "villagePathCenterBlock": "minecraft:quartz_block",
    "villagePathCenterDash": 2,
    "villagePathLineBlock": "minecraft:stone_slab",
    "villagePathSidewalkBlock": "minecraft:stonebrick",
    "villagePathSidewalkWidth": 2,
    "villagePathExtraWidth": 1,
    "villagePathMinimumWidth": 0,
    "villagePathAlleyBlock": "minecraft:gravel",
    "villagePathAlleyChance": 25,
    "villagePathFlatRun": 6,
    "villagePathIntersects": ["mypack:crosswalk"],
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathDeadEnds": ["barrier", "sidewalk"],
    "villagePathLampBlock": "minecraft:iron_bars",
    "villagePathLampHeight": 3,
    "villagePathLampTopBlock": "minecraft:skull:1{SkullType:3}",
    "villagePathLampSideBlock": "",
    "villagePathLampStructure": "",
    "villageWellStructure": ["mypack:plaza_spire=3", "mypack:fountain=1", "empty=1"],
    "villagePathPierCargo": ["minecraft:chest=3", "mypack:crate=2,3", "empty=4"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo"
  }
}
```

Tout ce qui suit ne fait quelque chose que lorsque `terrainAdaptation` est à `true`. Chacun de ces réglages est vide ou nul par défaut, ce qui laisse les routes de vanilla exactement comme elles étaient.

**Mélanger des blocs.** Certains réglages de bloc acceptent un mélange au lieu d'un seul bloc : des blocs séparés par des virgules, chacun suivi d'une espace et d'un poids, comme dans `"minecraft:stonebrick 3, minecraft:cobblestone 1"`. Un bloc sans poids compte une fois. Chaque bloc posé tire dans le mélange à partir de la graine du monde et de son emplacement, de sorte qu'un même monde construit toujours le même motif. Les réglages qui acceptent un mélange sont `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock` et `villageSewerMossBlock`. Tous les autres réglages de bloc utilisent partout le premier bloc d'un mélange.

| Réglage                      | Type                      | Défaut              | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ---------------------------- | ------------------------- | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villagePathBlock`           | bloc                      | vide                | La surface de la route. Vide, conserve le bloc que le biome utiliserait, grès sur le sable, argile durcie sur la mesa, chemin de terre sur la terre                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villagePathVergeBlock`      | bloc                      | vide                | Le bloc dont est comblé le sol à côté d'une route et sous une parcelle là où le village doit créer du terrain. Vide, suit le terrain, en posant le remplissage propre au biome avec de l'herbe au-dessus là où ce serait de la terre                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathVergeWaterBlock` | bloc                      | `minecraft:planks`  | Ce que devient ce remplissage là où il se trouve au-dessus de l'eau, pour qu'un bas-côté avancé sur un lac ne soit pas une colonne de terre. Il habille aussi un seuil de pierre laissé au-dessus de l'eau                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathCenterBlock`     | bloc                      | vide                | Une ligne centrale au milieu de la route. Vide, n'en trace aucune                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathCenterDash`      | nombre                    | `0`                 | Met cette ligne en pointillés : N blocs de ligne, puis un de route. Ancrés aux coordonnées du monde, les tirets d'un élément de route se poursuivent dans le suivant. `0` la garde continue                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathLineBlock`       | bloc                      | vide                | Lignes de rive entre la route et le trottoir. Vide, n'en trace aucune                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathSidewalkBlock`   | bloc                      | vide                | Trottoirs, posés à niveau avec la route à l'extérieur des lignes de rive. Vide, n'en pose aucun                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathSidewalkWidth`   | nombre                    | `2`                 | La largeur de chaque trottoir, dès que `villagePathSidewalkBlock` est défini                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathExtraWidth`      | nombre                    | `0`                 | Blocs de route supplémentaires de chaque côté au-delà des 3 de vanilla. Élargit les éléments de route eux-mêmes, les maisons reculent donc devant une large rue                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathMinimumWidth`    | nombre                    | `0`                 | La route la plus étroite qui vaille la peine d'être posée. Un tronçon qui ne peut pas tenir dans son habillage complet retombe en une ruelle nue de 3 de large ; en dessous de cette largeur il n'est pas posé du tout et le village se dispose autour. `0` ne refuse jamais                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathAlleyBlock`      | bloc                      | vide                | La surface d'une ruelle, une route trop étroite pour porter lignes et trottoirs. Une ruelle court entre les trottoirs des rues qu'elle rencontre et n'en porte aucun en propre, et aucun passage piéton n'est peint là où elle croise une rue. Vide, pose les ruelles avec le bloc de route                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathAlleyChance`     | nombre                    | `0`                 | La probabilité en pourcentage qu'une route soit posée comme ruelle au lieu de s'élargir en rue complète. `0` ne pose de ruelle que là où une rue complète ne tient pas, ce qui en pratique ne concerne que le premier quartier, bondé. L'augmenter change les routes posées et remodèle donc tout le graphe des rues ; mesuré à 50, il a coûté sept carrefours scindés de plus, augmentez-le donc et vérifiez le résultat                                                                                                                                                                                                                                                                                                      |
| `villagePathFlatRun`         | nombre                    | `6`                 | Sur combien de blocs une route garde la même hauteur avant de monter d'une marche. Ancré aux coordonnées du monde pour que les éléments voisins s'accordent. `0` fait une marche à chaque bloc, comme les pentes de vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathIntersects`      | liste                     | aucun               | Motifs peints aux carrefours, désignés par clé de registre depuis le dossier `<namespace>/pathintersects/` d'un pack. Une entrée peint tous les carrefours à l'identique ; avec plusieurs, un motif est choisi par carrefour selon son poids                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathDeadEnds`        | liste                     | aucun               | Comment une route en cul-de-sac est fermée, lorsqu'elle n'a pas fait pousser d'impasse, listé ci-dessous. Une entrée ferme tous les culs-de-sac à l'identique ; avec plusieurs, une est tirée par extrémité à partir de la graine du monde. Vide, laisse les culs-de-sac ouverts                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathLampBlock`       | bloc ou bloc avec données | `minecraft:fence`   | Le bloc dont est construit un lampadaire le long d'une route, empilé sur la bordure. Vide, ne dresse aucun lampadaire                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathLampHeight`      | nombre                    | `3`                 | Combien de blocs de haut s'élève le poteau avant sa tête                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathLampTopBlock`    | bloc ou bloc avec données | `minecraft:wool:15` | La tête au sommet du poteau. Vide, la laisse nue                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathLampSideBlock`   | bloc ou bloc avec données | `minecraft:torch`   | La lumière accrochée de chaque côté de la tête, tournée vers l'extérieur. Vide, n'en accroche aucune                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathLampStructure`   | texte                     | vide                | Un fichier de structure posé comme lampadaire entier au lieu d'empiler les trois blocs de lampadaire, nommé `mypack:street_lamp` et lu dans le dossier `structures` de ce pack. Il est centré sur l'emplacement du lampadaire, sa couche la plus basse sur la bordure, et les blocs qu'il pose sont protégés pour que rien d'autre ne les écrase. Vide, empile les blocs                                                                                                                                                                                                                                                                                                                                                       |
| `villageWellStructure`       | liste                     | aucun               | Fichiers de structure posés comme pièce maîtresse de la place à la place du puits, sous forme d'entrées pondérées `nom=poids` comme `mypack:plaza_spire=3`, lus dans le dossier `structures` de ce pack et tirés une fois par puits d'après sa position, de sorte qu'un même puits obtient toujours la même structure. Une entrée `empty=poids` garde le puits pour cette part. La structure choisie est centrée sur l'emprise de six par six du puits, sa couche la plus basse sur le sol de la place, ce sol est pavé sous elle, et les blocs qu'elle pose sont protégés pour que l'habillage de la place les laisse intacts. Une structure plus large s'étale sur l'anneau de la place. Sans entrée, le puits est construit |

Une route est habillée du milieu vers l'extérieur : ligne centrale, puis route, puis lignes de rive, puis trottoirs. Les largeurs qui ne tiennent pas se replient au lieu de déborder, un tronçon étroit perd donc discrètement son trottoir avant de perdre sa route.

`villagePathBlock` et ses réglages voisins l'emportent sur `villageBlocks`. Un bloc de route nommé est utilisé tel quel, alors que la table de correspondance ne touche que ce que la route aurait choisi d'elle-même. Laissez-les vides et la table décide, c'est ainsi qu'un pack garde la surface fidèle au biome tout en la recolorant.

**Les blocs de lampadaire portent des données.** Les trois blocs de lampadaire acceptent un nom simple, un nom avec métadonnées, ou un nom avec des données d'entité de bloc entre accolades, `minecraft:skull:1{SkullType:3}`. Les accolades sont lues comme du NBT et appliquées à l'entité de bloc après la pose du bloc, c'est ainsi qu'un lampadaire venu d'un autre mod conserve les réglages dont il a besoin. Un NBT erroné est signalé et ignoré au lieu d'empêcher la construction du lampadaire.

**Culs-de-sac.** Une route qui se termine en cul-de-sac sans avoir fait pousser d'impasse est fermée par `villagePathDeadEnds`, un style tiré par extrémité à partir de la graine du monde. Un style dont le bloc n'est pas défini sort du tirage, de sorte que `barrier` ne ferme rien tant que `villagePathBridgeBarrierBlock` ne nomme pas un bloc, et qu'une extrémité de ruelle ne prend jamais `sidewalk`.

| Valeur     | Rôle                                                                                                      |
| ---------- | --------------------------------------------------------------------------------------------------------- |
| `sidewalk` | Pave la rangée d'extrémité avec le bloc de trottoir                                                       |
| `barrier`  | Dresse le bloc de barrière le long de la rangée d'extrémité, sur `villagePathBridgeBarrierHeight` de haut |

**Motifs de carrefour.** `villagePathIntersects` désigne des fichiers qu'un pack fournit, chacun étant une petite image de ce qu'il faut peindre là où deux routes se rejoignent, dessinée en rangées de caractères uniques, un caractère par bloc.

`<namespace>/pathintersects/*.json`

Le chemin du fichier est la clé de registre du motif, que `villagePathIntersects` désigne ensuite.

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:wool@4" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| Clé      | Valeur                            | Défaut            | Rôle                                                                                                                                                                                                                                                                                                            |
| -------- | --------------------------------- | ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`   | texte                             | le nom du fichier | Le nom utilisé dans le journal                                                                                                                                                                                                                                                                                  |
| `weight` | entier, 1 et plus                 | `1`               | Part des carrefours que ce motif remporte lorsque plusieurs sont listés                                                                                                                                                                                                                                         |
| `legend` | objet d'un caractère vers un bloc | aucun             | Les caractères que les rangées peuvent utiliser en plus des rôles ci-dessous. Un caractère qui est déjà un rôle est refusé avec une ligne de journal                                                                                                                                                            |
| `mouth`  | liste de textes                   | aucun             | Rangées peintes sur chaque approche, en dehors de la route qui croise. La première rangée est la plus proche du carrefour et les suivantes s'éloignent. Les caractères courent en travers de la route et se répètent là où une rangée est plus courte que la largeur de la route                                |
| `corner` | liste de textes                   | aucun             | Rangées peintes à l'intérieur du carrefour lui-même. La première rangée est la plus proche du bord de la route qui croise, et dans une rangée le premier caractère est le plus proche du bord de la route elle-même, en allant vers l'intérieur. Une cellule que l'image n'atteint pas est laissée telle quelle |

Cinq caractères sont des rôles et non des blocs, ils suivent donc ce dont la route est déjà habillée : `r` est la surface de la route, `l` la ligne de rive, `s` le trottoir, `.` laisse le bloc exactement comme il était, et `c` est réservé et peint la surface de la route. Un rôle dont le pack n'a jamais défini le bloc retombe sur la surface de la route, et tout autre caractère est cherché dans la `legend`, retombant lui aussi sur la surface de la route.

Le motif qu'obtient un carrefour est calculé à partir de la graine du monde et de la position du carrefour lui-même, de sorte qu'un même monde peint toujours les mêmes carrefours. Un motif n'est peint que là où trois rues ou plus se rejoignent, à un carrefour ou à la place d'un puits ; deux rues qui se rejoignent forment un simple coude.

#### Ponts et pontons de village

*villages*

| Réglage                          | Type   | Défaut                                     | Rôle                                                                                                                                                                                                                                                                                                       |
| -------------------------------- | ------ | ------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | bloc   | vide                                       | La surface elle-même là où le sol est de la roche nue, ainsi que les piles et les pieds sous une route au-dessus de l'eau. Vide, conserve le gravier de vanilla, le grès dans les villages du désert                                                                                                       |
| `villagePathBridgeBlock`         | bloc   | vide                                       | Ce avec quoi une route traverse l'eau. Vide, conserve les planches de vanilla                                                                                                                                                                                                                              |
| `villagePathBridgeBarrierBlock`  | bloc   | vide                                       | Barrières empilées sur les deux bords du tablier d'un pont. Vide, n'en construit aucune                                                                                                                                                                                                                    |
| `villagePathBridgeBarrierHeight` | nombre | `1`                                        | Combien de blocs de haut s'élèvent ces barrières                                                                                                                                                                                                                                                           |
| `villagePathBridgeSidewalkBlock` | bloc   | vide                                       | Habille le trottoir là où une route franchit l'eau. Vide, prolonge le bloc de trottoir normal sur le pont                                                                                                                                                                                                  |
| `villagePathBridgeDrop`          | nombre | `0`                                        | De combien le profil d'une route doit se tenir au-dessus du sol avant que le vide en dessous soit franchi par un pont plutôt que comblé. `0` garde les routes au sol : elles ne franchissent que l'eau. `3` est la règle que suit un viaduc ferroviaire. Cela déplace le profil, pas seulement l'habillage |
| `villagePathBridgeFrameBlock`    | bloc   | vide                                       | Un portique au-dessus d'un long pont : un poteau de chaque côté du tablier et une poutre au sommet. Chaque portique porte une pile jusqu'au sol sous le tablier, et aucun lampadaire n'est dressé sur la rangée où il se trouve. Vide, n'en construit aucun                                                |
| `villagePathBridgeFrameTopBlock` | bloc   | vide                                       | La poutre au sommet de ce portique. Vide, utilise `villagePathBridgeFrameBlock`                                                                                                                                                                                                                            |
| `villagePathBridgeFrameHeight`   | nombre | `4`                                        | Combien de blocs de hauteur libre le portique laisse au-dessus du tablier, la poutre se trouvant un bloc au-dessus                                                                                                                                                                                         |
| `villagePathBridgeFrameRun`      | nombre | `24`                                       | De combien de rangées les portiques sont espacés lorsqu'un pont est assez long pour en porter plusieurs                                                                                                                                                                                                    |
| `villagePathBridgeFrameLeast`    | nombre | `24`                                       | Le plus court tronçon franchi par un pont qui reçoit un portique. Un pont plus court reste nu                                                                                                                                                                                                              |
| `villagePathPiers`               | liste  | aucun                                      | Styles de ponton pour une route qui s'arrête au-dessus de l'eau, listés ci-dessous. La queue en pont devient un ponton ; avec plusieurs entrées, un style est tiré par ponton. Vide, un tel pont reste un simple pont                                                                                      |
| `villagePathPierCargo`           | liste  | aucun                                      | Cargaison disposée le long de l'intérieur des garde-corps d'un ponton, sous forme d'entrées pondérées listées ci-dessous. Une rangée sur deux de chaque ponton tire dans la liste de chaque côté, les poids décident donc de l'affluence d'un ponton. Vide, les pontons restent nus                        |
| `villagePathPierLoot`            | texte  | `resourcedatapackloader:chests/pier_cargo` | La table de butin dont est remplie une cargaison dotée d'un inventaire, tirée la première fois qu'elle est ouverte. Vide, une telle cargaison reste vide                                                                                                                                                   |

**Un tablier de niveau.** Chaque pont se tient à une seule hauteur d'un bout à l'autre, quelle que soit la hauteur de ses deux rives ; la route de chaque côté monte en rampe pour le rejoindre.

**Un vide à sec.** Une route comble un creux de manière pleine et ne franchit que l'eau par un pont, sauf si `villagePathBridgeDrop` indique une hauteur : une rangée dont le profil se tient à plus de ce nombre de blocs au-dessus du sol est alors posée sur des pieds, à la manière d'un viaduc ferroviaire qui franchit un ravin. Cela change le profil et non l'habillage, un village posé avec ce réglage ne correspond donc pas à un village posé sans.

**Portiques.** Un tronçon franchi par un pont de `villagePathBridgeFrameLeast` rangées ou plus porte des portiques au-dessus du tablier dès que `villagePathBridgeFrameBlock` nomme un bloc : un poteau de chaque côté et une poutre au sommet, avec `villagePathBridgeFrameHeight` blocs de hauteur libre en dessous. Plusieurs se dressent sur un long pont, espacés de `villagePathBridgeFrameRun` rangées et répartis symétriquement autour du milieu du tronçon, de sorte qu'un même pont porte toujours les mêmes portiques. Une rangée où une autre route croise le pont reste ouverte, et un ponton ne porte aucun portique : un appontement n'est pas un pont.

**Pontons.** Une route qui s'avance au-dessus de l'eau et se termine sur rien devient un ponton plutôt qu'un pont vers nulle part, dès que `villagePathPiers` nomme au moins un style. Avec plusieurs entrées, un style est tiré par ponton, à partir de la graine du monde et de l'extrémité du ponton, de sorte qu'un même monde construit toujours le même ponton. Chaque ponton repose sur des pilotis du bloc de support, enfoncés jusqu'au fond aux deux bords du tablier une rangée sur quatre, quel que soit son style. Le tablier est le bloc de pont, les garde-corps et les poteaux le bloc de barrière, et les pilotis le bloc de support.

| Valeur      | Rôle                                                                                                           |
| ----------- | -------------------------------------------------------------------------------------------------------------- |
| `railed`    | Garde le tablier complet, uni, sans lignes ni bande de trottoir, et ferme l'extrémité avec le bloc de barrière |
| `pilings`   | Ouvre les barrières latérales en poteaux toutes les quatre rangées, au-dessus de ces mêmes supports            |
| `boardwalk` | Rétrécit le tablier à la largeur centrale de la route                                                          |

**Cargaison de ponton.** `villagePathPierCargo` dispose une cargaison sur un ponton. Une rangée sur deux tire dans la liste une fois de chaque côté, une colonne en retrait des garde-corps, ce qui laisse le milieu du tablier libre pour marcher, n'encombre jamais la rangée d'extrémité munie de garde-corps, et empêche deux cargaisons de se tenir côte à côte, car deux coffres posés au contact formeraient un seul grand coffre. Une pile n'est posée que là où chacun de ses blocs tient, et nommer le même bloc deux fois à des hauteurs différentes est le moyen d'obtenir sur un ponton des piles de tailles variées.

| Valeur                      | Rôle                                                      |
| --------------------------- | --------------------------------------------------------- |
| `<block>=<weight>`          | Un bloc et sa part des emplacements, posé sur une hauteur |
| `<block>=<weight>,<height>` | Idem, empilé sur ce nombre de blocs de haut, de 1 à 8     |
| `empty=<weight>`            | La part du tablier laissée libre                          |

Un bloc qui porte un inventaire de butin, un coffre par exemple, est rempli depuis `villagePathPierLoot`, tiré la première fois qu'un joueur l'ouvre, comme un coffre vanilla. La table intégrée donne du matériel de récupération en mer, facile à rassembler. Un pack la remplace en fournissant son propre `loot_tables/chests/pier_cargo.json` sous le namespace `resourcedatapackloader`, ou en nommant une table qui lui est propre.

#### Tunnels de village

*villages*

| Réglage                       | Type   | Défaut | Rôle                                                                                                                                                                                                                                                                                                                                                                                                   |
| ----------------------------- | ------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villagePathTunnelBlock`      | bloc   | vide   | Revêt une route là où elle perce une colline au lieu de l'entailler : les parois de chaque côté du percement et la voûte au-dessus. Vide, ne perce aucun tunnel et une route entaille une colline comme avant                                                                                                                                                                                          |
| `villagePathTunnelDepth`      | nombre | `10`   | Quelle épaisseur de terrain doit se trouver au-dessus de la surface de la route avant qu'un tronçon soit percé plutôt qu'entaillé. Une élévation enfouie à cette profondeur sur douze rangées ou plus est maintenue à niveau et percée, ses approches moins profondes étant entaillées ; une bosse plus courte est entaillée comme avant. Ne compte que lorsque `villagePathTunnelBlock` nomme un bloc |
| `villagePathTunnelLightBlock` | bloc   | vide   | Une lumière encastrée dans la voûte du tunnel le long de son axe. Vide, n'éclaire rien                                                                                                                                                                                                                                                                                                                 |
| `villagePathTunnelLightRun`   | nombre | `8`    | L'écart en blocs entre ces lumières. Ancré aux coordonnées du monde, les lumières d'un élément de route se poursuivent dans le suivant ; un tunnel trop court pour atteindre l'un de ces emplacements est éclairé une fois, en son milieu                                                                                                                                                              |

**Tunnels.** Sans bloc de tunnel, une route qui rencontre une colline la gravit, d'un bloc par rangée au plus, et n'entaille pas plus de deux blocs de profondeur dans une élévation courte. Dès que `villagePathTunnelBlock` nomme un bloc, une élévation qui se tient à `villagePathTunnelDepth` ou plus au-dessus de la route sur au moins douze rangées est percée à la place : la route garde le niveau du côté le plus haut sur toute l'élévation, chaque rangée recouverte d'autant de terrain reçoit un percement de quatre blocs de haut avec le bloc de revêtement pour les parois et la voûte, et les rangées moins profondes avant les portails sont entaillées comme approche. Une route qui rencontre une paroi de montagne plutôt qu'une colline qu'elle peut surplomber n'est pas non plus gravie : elle garde le niveau auquel elle arrive et cherche l'autre côté, jusqu'à 98 rangées au-delà de l'endroit où l'élément se serait terminé. Si elle le trouve dans cette portée, avec le terrain intermédiaire libre de tout autre élément, l'élément est allongé pour ressortir au portail opposé, un tunnel traverse donc toujours de part en part. Sinon, la route s'arrête au pied de la montagne et n'y entre jamais. Toute la rue passe, voies, lignes et trottoirs compris, éclairée depuis la voûte par `villagePathTunnelLightBlock` tous les `villagePathTunnelLightRun` blocs, tandis que les lampadaires et la décoration des bas-côtés s'arrêtent aux portails. Un carrefour n'est jamais percé, une rue transversale rejoint donc toujours la route à l'air libre. Aucune parcelle n'est implantée le long d'un tronçon que la route percera et aucune rue ne s'en détache, de sorte qu'une maison ne donne jamais sur un tunnel et qu'aucun carrefour n'y est taillé ; un quartier qui ne trouve pas ailleurs de place pour ses parcelles pose moins de rues à cet endroit.

#### Égouts de village

*villages*

| Réglage                    | Type        | Défaut            | Rôle                                                                                                                                                                                                                                                                                                                                                                                                             |
| -------------------------- | ----------- | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | nom de bloc | aucun             | Le bloc dont est revêtu un égout sous les rues et ruelles d'un village : son sol, ses deux parois et sa voûte. Vide, ne creuse aucun égout                                                                                                                                                                                                                                                                       |
| `villageSewerDepth`        | nombre      | `8`               | À quelle profondeur sous la surface propre de la rue se trouve le sol de l'égout. L'égout suit la rue sous laquelle il passe, une rue qui monte porte donc un égout qui monte                                                                                                                                                                                                                                    |
| `villageSewerHeight`       | nombre      | `3`               | Combien de blocs de hauteur libre se trouvent au-dessus de la galerie                                                                                                                                                                                                                                                                                                                                            |
| `villageSewerWidth`        | nombre      | `5`               | La largeur de l'égout, comptée en travers parois comprises. Un nombre pair est arrondi au supérieur pour que le canal garde le milieu                                                                                                                                                                                                                                                                            |
| `villageSewerWaterBlock`   | nom de bloc | `minecraft:water` | Ce qui remplit le canal au milieu. Vide, laisse le canal à sec                                                                                                                                                                                                                                                                                                                                                   |
| `villageSewerWalkBlock`    | nom de bloc | aucun             | Le revêtement des galeries de chaque côté du canal. Vide, on marche sur le bloc de revêtement                                                                                                                                                                                                                                                                                                                    |
| `villageSewerLightBlock`   | nom de bloc | aucun             | Le bloc encastré dans la voûte au-dessus du canal comme lumière. Vide, n'éclaire rien                                                                                                                                                                                                                                                                                                                            |
| `villageSewerLightRun`     | nombre      | `8`               | L'écart en blocs entre ces lumières. Ancré aux coordonnées du monde, les lumières d'un élément de route se poursuivent dans le suivant                                                                                                                                                                                                                                                                           |
| `villageSewerLadderBlock`  | nom de bloc | aucun             | Le bloc par lequel on gravit un puits de bouche d'égout, posé le long du puits depuis la rue jusqu'à la galerie de l'égout. Vide, laisse le puits ouvert                                                                                                                                                                                                                                                         |
| `villageSewerCoverBlock`   | nom de bloc | aucun             | Le bloc qui recouvre une bouche d'égout, posé à fleur dans une rue est-ouest partout où une rue ou une ruelle la rencontre, et sur la place là où cette rue croise la boucle d'égout. Une trappe en bois est le choix habituel : une trappe en fer reçoit un signal de redstone et aucun joueur ne peut l'ouvrir à la main, ce qui leur ferme l'égout. Vide, laisse l'embouchure du puits ouverte                |
| `villageSewerMossBlock`    | nom de bloc | aucun             | Un second bloc mêlé çà et là au revêtement, de la pierre moussue parmi de la pierre ordinaire par exemple. Vide, revêt l'égout d'un seul bloc partout                                                                                                                                                                                                                                                            |
| `villageSewerMossChance`   | de 0 à 100  | `25`              | Le pourcentage de blocs de revêtement qui ressortent sous la forme de ce second bloc. Tiré par position de bloc à partir de la graine du monde, un même égout ressort donc toujours identique                                                                                                                                                                                                                    |
| `villageSewerVineBlock`    | nom de bloc | aucun             | Un bloc suspendu çà et là à l'intérieur des parois de l'égout, des lianes par exemple. Il s'accroche à la paroi contre laquelle il se trouve. Vide, ne suspend rien                                                                                                                                                                                                                                              |
| `villageSewerVineChance`   | de 0 à 100  | `20`              | Le pourcentage de cellules à côté d'une paroi qui le portent. Tiré par position de bloc à partir de la graine du monde, un même égout est donc toujours garni de la même façon                                                                                                                                                                                                                                   |
| `villageSewerWellEntrance` | booléen     | `true`            | `true` : une boucle d'égout sous l'anneau de la place autour du puits, que traverse l'égout de chaque rue, et une bouche d'égout sur la place qui descend vers la boucle de chaque côté où une rue est-ouest la croise, si bien que les égouts forment un seul système connecté avec une entrée au centre de la ville. `false` : l'égout de chaque rue s'arrête au puits et la place n'a aucun accès vers le bas |

**Égouts.** Nommer `villageSewerBlock` creuse un égout sous chaque rue et ruelle, à `villageSewerDepth` blocs sous la surface propre de cette rue. Ce n'est pas un réseau à part : il suit les routes, de sorte que partout où vont les rues l'égout va, il tourne là où elles tournent, il monte là où elles montent, et deux égouts se rejoignent sous un carrefour parce que les rues au-dessus se rejoignent ; là où une rue ou une ruelle se termine contre une autre route, son égout se poursuit sous cette route pour rejoindre celui de l'autre. Un renflement d'impasse et une rangée portée par un pont n'en portent aucun. La coupe est un sol revêtu, un canal au milieu rempli de `villageSewerWaterBlock`, une galerie de chaque côté revêtue de `villageSewerWalkBlock`, `villageSewerHeight` blocs de hauteur libre et une voûte revêtue, sur `villageSewerWidth` de large parois comprises. `villageSewerLightBlock` encastre une lumière dans la voûte au-dessus du canal tous les `villageSewerLightRun` blocs. Un égout ne monte jamais assez pour perturber la rue qui le recouvre, et un tronçon sans place entre la route et le plancher du monde est ignoré plutôt que comprimé.

#### Voies ferrées de village

*villages*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailSpacing": 48,
    "villageRailDirection": "ew",
    "villageRailWidth": 3,
    "villageRailBlock": "minecraft:rail",
    "villageRailTrackSeat": "auto",
    "villageRailBedBlock": "minecraft:gravel",
    "villageRailTieBlock": "minecraft:planks:1",
    "villageRailTieRun": 2,
    "villageRailTracks": 2,
    "villageRailTrackGap": 2,
    "villageRailShoulderBlock": "minecraft:gravel",
    "villageRailShoulderWidth": 1,
    "villageRailPowerBlock": "minecraft:golden_rail",
    "villageRailPowerBase": "minecraft:redstone_block",
    "villageRailTunnelLightBlock": "minecraft:glowstone",
    "villageRailTunnelLightRun": 8,
    "villageRailPowerRun": 16,
    "villageRailSupportBlock": "minecraft:log",
    "villageRailDeckBlock": "minecraft:planks",
    "villageRailBarrierBlock": "minecraft:oak_fence",
    "villageRailBridgeFrameBlock": "minecraft:stonebrick",
    "villageRailBridgeFrameTopBlock": "minecraft:stone_slab",
    "villageRailBridgeFrameHeight": 4,
    "villageRailBridgeFrameRun": 24,
    "villageRailBridgeFrameLeast": 24,
    "villageRailTunnelBlock": "minecraft:stonebrick",
    "villageRailTunnelDepth": 6,
    "villageRailClimb": 8,
    "villageRailTail": 48,
    "villageSubwayLines": 0,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "any",
    "villageSubwayWidth": 5,
    "villageSubwayBlock": "",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:planks:1",
    "villageSubwayTieRun": 2,
    "villageSubwayTracks": 2,
    "villageSubwayTrackGap": 2,
    "villageSubwayShoulderBlock": "",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwayStationLength": 16,
    "villageSubwayStationRun": 0,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:stonebrick:1",
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayStationFoot": 4,
    "villageSubwayStationRepeat": 12,
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:log",
    "villageSubwayBenchLength": 5,
    "villageSubwaySurfaces": 25
  }
}
```

Une ligne de chemin de fer est un tronçon droit de voie qui traverse tout le village sur un axe et se prolonge au-delà de son dernier élément à chaque extrémité. Elle est posée avant la première rue, la ville se développe donc autour d'elle : aucune maison ne se dresse sur la ligne, une rue ne peut que la croiser en ligne droite, et rien ne s'en détache. Comme les routes, elle a besoin de `terrainAdaptation`. `villageRailLines` vaut `0` par défaut, ce qui n'en pose aucune et laisse un village exactement tel qu'il était.

| Réglage                          | Type                 | Défaut | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                 |
| -------------------------------- | -------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | nombre               | `0`    | Combien de lignes traversent chaque village. `0` n'en pose aucune                                                                                                                                                                                                                                                                                                                                                    |
| `villageRailSpacing`             | nombre               | `48`   | Le moins de blocs de terrain dégagé entre le ballast d'une ligne et celui de la suivante du même village. `1` les pose à un bloc l'une de l'autre, c'est ainsi qu'un pack construit un faisceau de lignes parallèles                                                                                                                                                                                                 |
| `villageRailDirection`           | texte                | `any`  | Dans quel sens courent les lignes : `ew` d'est en ouest, `ns` du nord au sud, `any` tire au sort par village. `e`, `w`, `n` et `s` sont lus de la même façon                                                                                                                                                                                                                                                         |
| `villageRailWidth`               | nombre               | `3`    | Le minimum de largeur du ballast. `3` porte une voie au milieu et `5` en porte deux ; un ballast à qui l'on demande plus de voies que cela n'en contient s'élargit pour les accueillir                                                                                                                                                                                                                               |
| `villageRailTracks`              | nombre               | `0`    | Combien de voies porte un même ballast, côte à côte et espacées de `villageRailTrackGap`. **Le ballast s'élargit pour toutes les contenir**, trois voies partagent donc un même ballast au lieu de devenir trois lignes. `0` pose une voie sur un ballast de moins de cinq de large et deux sur un plus large                                                                                                        |
| `villageRailTrackGap`            | nombre               | `2`    | De combien de blocs les voies d'un ballast sont espacées, de centre à centre. `2`, le minimum autorisé, laisse un bloc de ballast entre elles, ce qui les empêche de s'incurver l'une vers l'autre comme le font des rails au contact                                                                                                                                                                                |
| `villageRailBlock`               | bloc                 | vide   | La voie. Vide, pose des rails vanilla, que les wagonnets empruntent ; tout autre bloc est posé tel quel                                                                                                                                                                                                                                                                                                              |
| `villageRailTrackSeat`           | `auto`, `on` ou `in` | `auto` | Où la voie est assise. `auto` pose un bloc de rail sur le ballast et encastre tout autre bloc à fleur de la surface du ballast ; `on` la pose toujours sur le ballast ; `in` l'encastre toujours dans le ballast. Une voie encastrée dans le ballast est le moyen pour un pack de poser un rail en blocs de fer ou en dalles plutôt qu'en rails de wagonnet, et un passage à niveau traverse alors le pavage à fleur |
| `villageRailBedBlock`            | bloc                 | vide   | Le ballast sous la voie. Vide, pose du gravier                                                                                                                                                                                                                                                                                                                                                                       |
| `villageRailTieBlock`            | bloc                 | vide   | La traverse posée en travers du ballast toutes les `villageRailTieRun` rangées. Vide, pose des planches                                                                                                                                                                                                                                                                                                              |
| `villageRailTieRun`              | nombre               | `2`    | De combien de rangées les traverses sont espacées                                                                                                                                                                                                                                                                                                                                                                    |
| `villageRailShoulderBlock`       | bloc                 | vide   | Habille les colonnes les plus extérieures du ballast, un chemin d'entretien à côté de la voie et l'équivalent ferroviaire du trottoir d'une route. Vide, n'en pose aucun                                                                                                                                                                                                                                             |
| `villageRailShoulderWidth`       | nombre               | `1`    | Combien de colonnes de large fait cet accotement de chaque côté, ajoutées à l'extérieur de `villageRailWidth`                                                                                                                                                                                                                                                                                                        |
| `villageRailPowerBlock`          | bloc                 | vide   | La voie propulsée insérée dans la ligne toutes les `villageRailPowerRun` rangées. Vide, utilise un rail propulseur vanilla ; un bloc qui n'est pas un rail est simplement posé à cet endroit                                                                                                                                                                                                                         |
| `villageRailPowerBase`           | bloc                 | vide   | Ce qui se trouve sous une voie propulsée pour l'alimenter. Vide, utilise un bloc de redstone                                                                                                                                                                                                                                                                                                                         |
| `villageRailPowerRun`            | nombre               | `0`    | Toutes les tant de rangées, un rail propulseur sur un bloc de redstone est inséré dans une voie de rails vanilla, pour qu'un wagonnet continue de rouler. `0` n'en propulse aucun, et toute voie autre que des rails vanilla l'ignore                                                                                                                                                                                |
| `villageRailSupportBlock`        | bloc                 | vide   | Les poteaux sous un viaduc. Vide, utilise des bûches                                                                                                                                                                                                                                                                                                                                                                 |
| `villageRailDeckBlock`           | bloc                 | vide   | Le tablier sur lequel un viaduc porte le ballast. Vide, utilise des planches                                                                                                                                                                                                                                                                                                                                         |
| `villageRailBarrierBlock`        | bloc                 | vide   | Barrières le long des deux bords du tablier d'un viaduc. Vide, n'en dresse aucune                                                                                                                                                                                                                                                                                                                                    |
| `villageRailBridgeFrameBlock`    | bloc                 | vide   | Un portique au-dessus d'un long viaduc : un poteau de chaque côté du tablier et une poutre au sommet. Chaque rangée qui en porte un porte aussi ses poteaux de soutien jusqu'au ballast. Vide, n'en construit aucun                                                                                                                                                                                                  |
| `villageRailBridgeFrameTopBlock` | bloc                 | vide   | La poutre au sommet de ce portique. Vide, utilise `villageRailBridgeFrameBlock`                                                                                                                                                                                                                                                                                                                                      |
| `villageRailBridgeFrameHeight`   | nombre               | `4`    | Combien de blocs de hauteur libre le portique laisse au-dessus du tablier, la poutre se trouvant un bloc au-dessus                                                                                                                                                                                                                                                                                                   |
| `villageRailBridgeFrameRun`      | nombre               | `24`   | De combien de rangées les portiques sont espacés lorsqu'un viaduc est assez long pour en porter plusieurs                                                                                                                                                                                                                                                                                                            |
| `villageRailBridgeFrameLeast`    | nombre               | `24`   | Le plus court viaduc qui reçoit un portique. Un viaduc plus court reste nu                                                                                                                                                                                                                                                                                                                                           |
| `villageRailTunnelBlock`         | bloc                 | vide   | Revêt les parois et la voûte là où la ligne perce une colline. Vide, ne perce aucun tunnel et entaille chaque colline                                                                                                                                                                                                                                                                                                |
| `villageRailTunnelDepth`         | nombre               | `6`    | Quelle épaisseur de terrain doit se trouver au-dessus du ballast avant qu'un tronçon soit percé plutôt qu'entaillé. Nécessite `villageRailTunnelBlock`                                                                                                                                                                                                                                                               |
| `villageRailTunnelLightBlock`    | bloc                 | vide   | Une lumière encastrée dans la voûte d'un tunnel ferroviaire le long de son axe. Vide, n'éclaire rien                                                                                                                                                                                                                                                                                                                 |
| `villageRailTunnelLightRun`      | nombre               | `8`    | L'écart en blocs entre ces lumières de tunnel, ancré aux coordonnées du monde pour que les éléments s'accordent                                                                                                                                                                                                                                                                                                      |
| `villageRailClimb`               | nombre               | `8`    | Sur combien de rangées la ligne reste à niveau pour chaque bloc qu'elle gravit ou descend. `1` lui donne une pente aussi raide que celle d'une route                                                                                                                                                                                                                                                                 |
| `villageRailTail`                | nombre               | `48`   | Sur quelle distance la ligne se prolonge au-delà du dernier élément du village à chaque extrémité                                                                                                                                                                                                                                                                                                                    |

**Où passe une ligne.** Les lignes sont parallèles, sur l'axe que nomme `villageRailDirection`, et sont espacées à partir de la place du puits tour à tour, d'abord d'un côté puis de l'autre, chacune gardant au moins `villageRailSpacing` blocs de terrain entre son ballast et celui de la ligne suivante. Une ligne ne traverse jamais la place ni une parcelle : elle est posée avant la première rue, de sorte que chaque rue et chaque maison du village sont disposées autour d'elle, et elle est ajustée au village développé plus `villageRailTail` à chaque extrémité une fois le village disposé.

**Pente.** Un chemin de fer ne grimpe pas comme une route. Son ballast suit le sol lissé sur une longue distance et ne change de niveau que d'un bloc au plus toutes les `villageRailClimb` rangées. Là où le sol s'affaisse de plus de trois blocs, la ligne passe sur un viaduc, `villageRailDeckBlock` sur des poteaux `villageRailSupportBlock` toutes les quatre rangées, au-dessus de l'eau comme au-dessus d'un ravin. Là où le sol s'élève, la ligne est entaillée, ou percée avec `villageRailTunnelBlock` dès que le terrain au-dessus du ballast atteint `villageRailTunnelDepth` d'épaisseur sur douze rangées ou plus. Quatre blocs sont maintenus dégagés au-dessus du ballast sur toute la ligne. Un viaduc se tient à une seule hauteur d'un bout à l'autre, et le ballast de chaque côté monte en rampe pour rejoindre cette hauteur ; lorsque maintenir un viaduc à niveau et le rythme de montée se contredisent, le niveau l'emporte et la rampe voisine peut monter plus tôt que ne le dit `villageRailClimb`. Un viaduc de `villageRailBridgeFrameLeast` rangées ou plus porte des portiques dès que `villageRailBridgeFrameBlock` nomme un bloc, espacés de `villageRailBridgeFrameRun` rangées et répartis symétriquement autour du milieu du viaduc, et chaque rangée qui en porte un emmène avec lui ses poteaux de soutien jusqu'au ballast. Une rangée où une route croise la ligne reste ouverte.

**Croisements.** Une rue croise une ligne en ligne droite et se prolonge au-delà des deux bords du ballast d'au moins sept blocs. Une rue qui se terminerait sur la ligne ou dans ces sept blocs est prolongée de l'autre côté lorsque sa pente le permet, et sinon arrêtée sept blocs avant le ballast ; une rue qui commencerait sur la ligne ou la longerait est refusée. À un croisement, c'est la rue qui est adaptée à la ligne, jamais l'inverse, et elle monte en rampe jusqu'à ce niveau, à sa propre pente praticable, de chaque côté. Le pavage garde la surface et la voie la traverse un bloc plus haut, de sorte qu'un wagonnet traverse la route et qu'un villageois traverse la voie. Une ligne percée sous une colline n'est pas du tout croisée : la rue passe au-dessus du tunnel.

**Seuils.** Lorsque `terrainAdaptation` est à `true`, aucun bâtiment de village ne pose de bloc d'escalier en dehors de sa propre emprise : les marches de seuil que vanilla place devant une porte sont omises, car la façade de la route et le tablier de la parcelle amènent eux-mêmes le sol jusqu'à la porte.

**Voie.** Avec `villageRailBlock` vide, la voie est faite de rails vanilla orientés le long de la ligne, et `villageRailPowerRun` pose un rail propulseur sur un bloc de redstone toutes les tant de rangées pour qu'un wagonnet parcoure toute la ligne. Un pack qui veut des blocs de fer, des barreaux ou autre chose les nomme à la place, et la ligne est habillée avec ce bloc tel quel.

#### Métros de village

*villages*

| Réglage                         | Type   | Défaut | Rôle                                                                                                                                                                                                                                          |
| ------------------------------- | ------ | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayLines`            | nombre | `0`    | Combien de lignes de chemin de fer souterraines un village creuse. 0 n'en creuse aucune et ne tire rien au sort, le village est donc disposé exactement comme il le serait sans elles                                                         |
| `villageSubwayDepth`            | nombre | `24`   | À quelle profondeur sous la surface se trouve le ballast. La ligne est nivelée d'après le sol au-dessus d'elle, elle suit donc le relief à cette profondeur au lieu de rester à niveau                                                        |
| `villageSubwaySpacing`          | nombre | `64`   | La distance à laquelle les lignes de métro d'un village sont tenues les unes des autres                                                                                                                                                       |
| `villageSubwayDirection`        | texte  | `any`  | Dans quel sens courent les lignes de métro : `ew` d'est en ouest, `ns` du nord au sud, ou `any` pour tirer au sort par village                                                                                                                |
| `villageSubwayWidth`            | nombre | `3`    | La largeur du ballast, avant les accotements                                                                                                                                                                                                  |
| `villageSubwayTracks`           | nombre | `0`    | Combien de voies parallèles porte le ballast. 0 en prend autant que la largeur le permet                                                                                                                                                      |
| `villageSubwayTrackGap`         | nombre | `2`    | L'écart entre voies parallèles                                                                                                                                                                                                                |
| `villageSubwayBlock`            | bloc   | vide   | Le bloc de voie. Vide, pose des rails vanilla                                                                                                                                                                                                 |
| `villageSubwayTrackSeat`        | texte  | `auto` | Si la voie repose sur le ballast, dans le ballast, ou `auto` pour laisser le bloc décider                                                                                                                                                     |
| `villageSubwayBedBlock`         | bloc   | vide   | Le bloc dont le ballast est fait. Vide, utilise du gravier                                                                                                                                                                                    |
| `villageSubwayTieBlock`         | bloc   | vide   | Le bloc posé en travers du ballast comme traverses. Vide, utilise des planches                                                                                                                                                                |
| `villageSubwayTieRun`           | nombre | `2`    | De combien de blocs les traverses sont espacées                                                                                                                                                                                               |
| `villageSubwayShoulderBlock`    | bloc   | vide   | Le bloc de chaque côté du ballast. Vide, ne laisse aucun accotement                                                                                                                                                                           |
| `villageSubwayShoulderWidth`    | nombre | `1`    | La largeur de cet accotement                                                                                                                                                                                                                  |
| `villageSubwayPowerBlock`       | bloc   | vide   | Le bloc de voie propulsée. Vide, utilise un rail propulseur vanilla                                                                                                                                                                           |
| `villageSubwayPowerBase`        | bloc   | vide   | Le bloc placé sous une voie propulsée pour l'alimenter. Vide, utilise un bloc de redstone                                                                                                                                                     |
| `villageSubwayPowerRun`         | nombre | `0`    | De combien de blocs les voies propulsées sont espacées. 0 n'en pose aucune                                                                                                                                                                    |
| `villageSubwayTunnelBlock`      | bloc   | vide   | Le bloc dont le percement est revêtu : les parois de chaque côté et la voûte au-dessus. Vide, creuse le percement et ses stations sans revêtement                                                                                             |
| `villageSubwayTunnelLightBlock` | bloc   | vide   | Le bloc encastré dans la voûte du tunnel comme lumière. Vide, n'éclaire rien                                                                                                                                                                  |
| `villageSubwayTunnelLightRun`   | nombre | `8`    | L'écart en blocs entre ces lumières, ancré aux coordonnées du monde pour que les éléments s'accordent                                                                                                                                         |
| `villageSubwayClimb`            | nombre | `8`    | Sur combien de blocs une ligne court avant de pouvoir monter ou descendre d'un bloc                                                                                                                                                           |
| `villageSubwayTail`             | nombre | `48`   | Sur quelle distance au-delà des éléments propres au village une ligne court avant de s'arrêter                                                                                                                                                |
| `villageSubwaySurfaces`         | nombre | `25`   | La probabilité sur cent qu'une ligne de métro remonte à la surface à une extrémité et s'y poursuive comme un chemin de fer ordinaire, tunnel derrière elle et voie à ciel ouvert devant. `0` garde chaque métro enterré sur toute sa longueur |

**Remonter à la surface.** `villageSubwaySurfaces` est la probabilité sur cent qu'une ligne, au lieu de rester enterrée d'un bout à l'autre, remonte à la surface à une extrémité et s'y poursuive comme un chemin de fer ordinaire — tunnel derrière elle, voie à ciel ouvert devant. La montée obéit à `villageSubwayClimb`, un bloc par ce nombre de rangées, de sorte qu'une ligne à `villageSubwayDepth` de profondeur consacre à la seule rampe autant de rangées que sa profondeur multipliée par la montée, et a besoin d'un bon tronçon au-delà pour mériter son nom ; une ligne qui n'a pas la place pour les deux reste simplement sous terre. Sur une ligne courte qui porte une station, augmenter `villageSubwayClimb` est ce qui fait de la place pour les deux.

#### Stations de métro

*villages*

| Réglage                      | Type   | Défaut                 | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ---------------------------- | ------ | ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | nombre | `0`                    | Combien de blocs de long fait une salle de station, centrée sur la rangée où la ligne passe au plus près du puits. 0 ne construit aucune station                                                                                                                                                                                                                                                                                                                                                                                             |
| `villageSubwayStationRun`    | nombre | `0`                    | De combien de blocs les autres stations sont espacées le long de la ligne, au-delà de celle du puits. Chacune glisse un peu le long de la ligne pour trouver un sol qui la supporte et est omise là où aucun ne convient. 0 ne construit que celle-là                                                                                                                                                                                                                                                                                        |
| `villageSubwayStationRepeat` | nombre | `12`                   | Combien de couches d'une construction de station se répètent, de sorte qu'une seule construction serve à toute profondeur : le puits s'allonge par copies entières de cette bande et le couloir absorbe ce qui reste. Cela doit correspondre à un tour entier de l'escalier, sinon les volées ne se raccorderont pas. `0` n'allonge jamais la construction                                                                                                                                                                                   |
| `villageSubwayStationFoot`   | nombre | `4`                    | Combien de couches au pied d'une construction de station sont posées une seule fois, avant la partie qui se répète. Le sol et la porte vers le quai s'y trouvent                                                                                                                                                                                                                                                                                                                                                                             |
| `villageSubwayPlatformWidth` | nombre | `3`                    | De combien la salle est élargie de chaque côté du ballast pour former un quai                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villageSubwayPlatformBlock` | bloc   | vide                   | Le bloc dont le quai est revêtu au sol. Vide, le sol reçoit le revêtement du tunnel                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villageSubwayStation`       | texte  | vide                   | Le fichier de structure dont chaque station est construite, nommé `mypack:subway_station` et lu dans le dossier `structures` de ce pack. Ses blocs sont posés tels que construits, l'éponge tenant lieu de revêtement du tunnel, et ses cellules d'air sont creusées, de sorte que ce qui se dresse sous terre est la construction et non une description de celle-ci. Une ligne n'a de stations que lorsque ce réglage nomme une construction qui se charge : vide, ou avec un nom qui ne peut être chargé, aucune station n'est construite |
| `villageSubwayRailingBlock`  | bloc   | `minecraft:iron_bars`  | Le bloc qui borde la tête de l'escalier d'une station là où il débouche sur la rue, pour que personne ne tombe dans le puits. Vide, laisse la tête sans garde-corps                                                                                                                                                                                                                                                                                                                                                                          |
| `villageSubwayBenchBlock`    | bloc   | `minecraft:oak_stairs` | L'assise des bancs posés sur le quai d'une station et à côté de la tête de son escalier. Un bloc d'escalier est tourné dos à la ligne et se lit comme un banc ; n'importe quel bloc convient. Vide, omet les bancs                                                                                                                                                                                                                                                                                                                           |
| `villageSubwayBenchEndBlock` | bloc   | `minecraft:log`        | Les accoudoirs à chaque extrémité d'un banc de station. Vide, laisse l'assise nue aux deux bouts                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villageSubwayBenchLength`   | nombre | `5`                    | La longueur d'un banc de station, accoudoirs compris. `0` omet les bancs                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |

**Stations.** Une ligne de métro reçoit une station là où elle passe au plus près du puits dès que `villageSubwayStationLength` est défini et que `villageSubwayStation` nomme une construction qui se charge, puis d'autres tous les `villageSubwayStationRun` blocs le long de la ligne. Chacune glisse de quelques blocs de part et d'autre pour trouver un emplacement que le sol supporte, reste à l'écart des stations déjà retenues, et est simplement omise là où rien de viable n'est proche, de sorte qu'une ligne ne porte jamais une salle sans accès. La salle est le ballast élargi de `villageSubwayPlatformWidth` de chaque côté, au sol revêtu de `villageSubwayPlatformBlock`, aux parois et à la voûte revêtues du revêtement du tunnel, et éclairée par les `villageSubwayTunnelLightBlock` et `villageSubwayTunnelLightRun` propres au tunnel. Depuis le quai, un couloir mène à une cage d'escalier qui monte jusqu'à la rue à côté de la route, jamais dessous, et jamais à travers la place du puits ni une maison ; là où la montée est trop longue pour aller tout droit, le couloir fait d'abord demi-tour le long de la salle. Un garde-corps de `villageSubwayRailingBlock` ceint la tête d'escalier au niveau de la rue, l'extrémité proche restant ouverte comme entrée, et un banc de `villageSubwayBenchBlock` avec des accoudoirs de `villageSubwayBenchEndBlock`, long de `villageSubwayBenchLength`, se dresse sur le quai et de nouveau à côté de la tête d'escalier.

**Construire la station à la main.** `villageSubwayStation` nomme le fichier de structure dont chaque station est construite, et sans lui aucune station n'est construite. C'est ainsi qu'un pack fournit une forme que quelqu'un a construite plutôt qu'une forme décrite par des réglages. Construisez-la dans un monde, marquez la structure dans un bloc quelconque, exportez-la, et placez-la avec le pack : ses blocs sont posés tels que construits, l'éponge tenant lieu de revêtement du tunnel, et ses cellules d'air sont creusées. Une seule construction sert à toute profondeur parce que son milieu se répète — `villageSubwayStationFoot` couches sont posées une fois en bas, portant le sol et la porte vers le quai, puis des copies entières des `villageSubwayStationRepeat` couches suivantes s'empilent jusqu'à ce que la construction atteigne la rue. Cette bande doit correspondre à un tour entier de l'escalier, sinon les volées ne se rejoindront pas là où deux copies se raccordent. La construction porte sa propre ouverture sur la rue.

#### Liaisons ferroviaires

*villages*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailLinks": true,
    "villageRailLinkLeast": 128,
    "villageRailLinkMost": 1024,
    "villageRailLinkBridgeMost": 96,
    "villageRailLinkTunnelMost": 192,
    "villageRailLinkStation": "both",
    "villageRailLinkStationLength": 16,
    "villageRailLinkPlatformWidth": 3,
    "villageRailLinkPlatformBlock": "minecraft:stonebrick"
  }
}
```

Les liaisons ferroviaires relient les villages voisins en un seul réseau. Les villages sont fondés un par cellule de la grille des villages (`structureSpacing`), et une liaison court le long de la jointure entre deux cellules : la première ligne de chaque village se prolonge au-delà de sa queue sous forme d'embranchement, tout droit jusqu'à la jointure, et rejoint une artère posée le long de la jointure à angle droit. L'artère va d'un embranchement à l'autre et ne les dépasse jamais. Elle a besoin de `villageRailLines`, ou de `villageSubwayLines` sur un pack sans lignes de surface, et `villageRailLinks` vaut `false` par défaut.

| Réglage                        | Type      | Défaut  | Rôle                                                                                                                                                                                                  |
| ------------------------------ | --------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | vrai/faux | `false` | `true` : relie les villages voisins dont les premières lignes se font face de part et d'autre d'une jointure. `false` : les villages voisins ne sont pas reliés par rail                              |
| `villageRailLinkLeast`         | nombre    | `128`   | La plus courte liaison posée, embranchement plus artère plus embranchement, en blocs                                                                                                                  |
| `villageRailLinkMost`          | nombre    | `1024`  | La plus longue liaison posée, embranchement plus artère plus embranchement, en blocs                                                                                                                  |
| `villageRailLinkBridgeMost`    | nombre    | `96`    | Le plus long pont dont une liaison peut avoir besoin. Une liaison au-dessus d'une eau plus large ou d'un vide plus profond n'est pas posée                                                            |
| `villageRailLinkTunnelMost`    | nombre    | `192`   | Le plus long tunnel dont une liaison peut avoir besoin là où `villageRailTunnelBlock` perce des tunnels. Une liaison qui devrait percer plus loin n'est pas posée                                     |
| `villageRailLinkStation`       | texte     | `both`  | La station sur chaque embranchement juste avant l'artère : `both` pose un quai de chaque côté de la ligne, `one` un seul quai à gauche d'un train qui arrive à l'artère, `none` n'en construit aucune |
| `villageRailLinkStationLength` | nombre    | `16`    | Combien de rangées de long font les quais de station. `0` ne construit aucune station                                                                                                                 |
| `villageRailLinkPlatformWidth` | nombre    | `3`     | Combien de blocs de large fait chaque quai                                                                                                                                                            |
| `villageRailLinkPlatformBlock` | bloc      | vide    | Le bloc dont les quais sont construits. Vide, utilise des briques de pierre                                                                                                                           |

**Quels villages sont reliés.** Deux villages ne sont reliés que lorsqu'ils se trouvent dans des cellules voisines, que leurs premières lignes courent sur l'axe qui traverse la jointure entre eux, et que la liaison entière, mesurée de puits à puits le long de la voie, est comprise entre `villageRailLinkLeast` et `villageRailLinkMost` blocs. Chaque élément de la décision est calculé à partir de la graine et des deux sites de village, le résultat est donc le même quel que soit le village ou le chunk généré en premier. Une liaison qui ne peut pas être construite entièrement n'est pas posée du tout, jamais à moitié : celle qui aurait besoin d'un pont ou d'un tunnel plus long que les réglages ne le permettent, qui dépasserait la bordure du monde, qui heurterait un manoir de la forêt, qui placerait deux villages plus près que ne le permet `structureSeparation`, ou qui amènerait une jonction trop près d'un coin des cellules. Une artère n'est posée que vers un village qui a réellement été fondé : lorsqu'un plafond comme `structureMost` arrête le voisin, ou qu'il devient trop petit pour être conservé, ni l'une ni l'autre moitié de l'artère ni l'embranchement au-delà de la queue propre au village ne sont construits. Les villages épinglés sont reliés de la même façon, un par cellule ; une cellule qui contient deux épingles n'en relie aucun. Les autres villages restent à l'écart de l'embranchement et de l'artère d'une liaison en grandissant, comme ils restent à l'écart les uns des autres.

**Pente.** Les embranchements et les artères sont des lignes de chemin de fer, nivelées, franchies par des ponts, percées de tunnels et croisées exactement comme une ligne de village, avec `villageRailClimb` et les réglages de viaduc et de tunnel ci-dessus. Là où un embranchement rejoint l'artère, les deux sont à niveau, tout comme la station à côté.

**La jonction.** Un embranchement ne rejoint que la voie proche de l'artère. Cette voie est interrompue là où le milieu de l'embranchement la rencontre, la voie gauche de l'embranchement s'incurve vers la gauche pour la rejoindre et sa voie droite vers la droite, et la voie éloignée passe tout droit. Avec deux voies, l'artère en haut et l'embranchement qui arrive par le bas :

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` est le ballast et `o` la voie. Là où deux embranchements arriveraient à quelques blocs l'un de l'autre, la première ligne du second village se déplace pour s'aligner sur la première, et les deux se rejoignent en un carrefour en croix : chaque embranchement ne se raccorde qu'à sa propre voie proche exactement comme ci-dessus, les deux voies de l'artère sont interrompues au centre de l'embranchement, et aucun rail n'en croise un autre :

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

Une artère à voie unique n'a pas de seconde voie à offrir à l'autre embranchement, une liaison dont les embranchements se rencontreraient de front sur une voie unique n'est donc pas posée. Avec une voie unique, la voie de l'embranchement s'incurve vers la voie de l'artère du côté gauche, et la voie de l'artère au-delà de cette courbe s'arrête contre elle. Les courbes sont posées avec leurs formes figées, de sorte que les rails vanilla ne tournent qu'à l'endroit où la jonction est dessinée et nulle part ailleurs.

**Stations.** Les dernières rangées d'un embranchement avant la jonction forment une station : des quais de `villageRailLinkPlatformBlock` à niveau avec le rail, bordés le long du bord extérieur par `villageSubwayRailingBlock`, avec un banc de `villageSubwayBenchBlock` à mi-longueur de chaque quai.

**Métros.** Sur un pack qui n'a que des lignes de métro, la liaison porte la première ligne de métro d'un village. La ligne sort de terre en direction de l'artère, la rampe faisant `villageSubwayDepth` fois `villageSubwayClimb` rangées de long, et atteint la station et la jonction en surface ; un village de ce type n'est relié que d'un côté, celui de la liaison la plus courte, et l'artère est un chemin de fer de surface construit à partir des réglages `villageRail`. Là où un embranchement n'a pas la place pour cette rampe et sa station, l'artère descend au contraire vers le métro : toute la liaison, embranchements et artère, reste souterraine à `villageSubwayDepth`, est construite à partir des réglages `villageSubway`, et se rejoint dans la même jonction sans station.

#### Décoration de village

*villages*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| Réglage               | Type                 | Défaut | Rôle                                                                                                                                                                                                                                            |
| --------------------- | -------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | liste de `nom=poids` | aucun  | Disperse la worldgen propre à ce pack le long des bas-côtés des routes de village. Le nom est une clé de registre de worldgen, le poids est la part des emplacements de cette entrée, et `empty=poids` est la part des emplacements laissés nus |
| `villageDecorSpacing` | entier, 1 à 16       | `3`    | Le pas entre les emplacements de décoration le long de chaque côté d'une route de village, en blocs. Borné de 1 à 16. Un modèle plus large que l'espacement peut empiéter sur son voisin                                                        |

`villageDecor` disperse la worldgen d'un pack le long des bas-côtés des routes de village, ce qui évite qu'un village ressemble à des maisons plantées dans de l'herbe nue. Chaque entrée est `nom=poids` : le nom est une clé de registre de worldgen, `mypack:street_flowers`, et le poids est la part des emplacements de cette entrée. Le nom `empty` est la part des emplacements laissés nus, et c'est celle qu'il faut bien régler, car une liste qui en est dépourvue remplit chaque emplacement de chaque bas-côté et le village devient une pépinière plutôt qu'une rue.

Un emplacement revient tous les `villageDecorSpacing` blocs de chaque côté d'une route, trois par défaut, compté à partir des coordonnées du monde pour que l'espacement se poursuive d'un élément de route au suivant. Un modèle plus large que l'espacement peut empiéter sur son voisin. Un emplacement est ignoré lorsqu'il tombe à l'intérieur d'un élément du village, sur la route elle-même, devant une porte, ou là où le sol n'est pas de l'air libre reposant sur quelque chose de solide. Ce qui pousse à un emplacement est calculé à partir de la graine du monde et de l'emplacement lui-même, de sorte qu'un même monde disperse toujours de la même façon.

Le nom pointe vers une entrée de worldgen ordinaire de `<namespace>/worldgen/*.json`, de sorte qu'une `decoration`, un `tree` ou un `imprint` conviennent tous, et chacun garde ses propres blocs, tailles et dispersion. Seule la forme de cette entrée est utilisée ici : ses biomes, dimensions, hauteurs et sa rareté sont la manière dont elle se sème dans le monde en général, et le village ne les consulte pas, une entrée destinée au bas-côté est donc mieux écrite pour rien d'autre. Un bas-côté est de l'air libre reposant sur le sol, une telle entrée veut donc que `replace` soit défini à `minecraft:air` ; une entrée qui ne nomme jamais `replace` reçoit la valeur par défaut habituelle de `minecraft:stone` et ne dresse discrètement rien ici.

Tant que `terrainAdaptation` est à `true`, ce que fait pousser un emplacement est protégé contre le nettoyage propre au village, de sorte qu'un arbre dressé sur un bas-côté n'est pas abattu de nouveau lorsque le chunk suivant est habillé. À `false`, il n'y a aucun nettoyage contre lequel le protéger, et la dispersion est identique.

#### Réglages de village par biome

*villages*

**Un biome peut construire différemment.** Un objet `biomes` à l'intérieur de `settings` contient des réglages de village propres à un biome nommé, de sorte qu'un village du désert pose des rues de grès là où un village de plaines pose du béton, sans que ce soient deux packs distincts. Nommez un biome par son id, `minecraft:desert`, ou par un type de biome Forge, `SANDY`, `SNOWY`, `MESA`, `JUNGLE` et les autres ; un id exact est examiné avant les types, une règle générale peut donc être surchargée pour un seul biome. Tout ce qui n'est pas nommé dans une section retombe sur le réglage simple situé au-dessus.

```json
{
  "settings": {
    "villagePathBlock": "minecraft:concrete:15",
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "biomes": {
      "SANDY": {
        "villagePathBlock": "minecraft:sandstone:2",
        "villageSubwayTunnelBlock": "minecraft:sandstone"
      },
      "minecraft:icy_plains": {
        "villageSubwayTunnelBlock": "minecraft:packed_ice"
      }
    }
  }
}
```

Chaque réglage de bloc que prend une route, un pont, un chemin de fer, un métro, une station ou un égout y répond, et la syntaxe de mélange pondéré fonctionne dans une section comme en dehors. Le biome est lu au moment où un élément est construit, et les blocs sont repris partout où le sol change de biome, de sorte qu'une route ou un chemin de fer qui sort d'un désert change de matériau à la frontière même. Une ligne de journal au chargement du monde indique combien de sections un pack a fournies et les nomme, et avec le débogage activé chaque biome indique quelle section il a retenue, ou qu'il n'en a retenu aucune et à quoi il aurait répondu.

### Blast Plaster

*ce que fait chaque groupe*

Ce qui se passe après une explosion, d'après `<namespace>/blastplaster/*.json`. `default` laisse les packs décider, `global` ignore les fichiers de pack et laisse les valeurs par défaut de ce mod par-dessus la configuration de Blast Plaster, et `off` rend entièrement la main à la configuration propre de Blast Plaster.

### Structures

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureSpacing": ["temples=24", "monuments=40", "mineshafts=200"],
    "structureSeparation": ["monuments=12"],
    "structureMinDistanceFromSpawn": ["strongholds=1000"],
    "structureBiomes": ["temples=minecraft:desert,SANDY"],
    "structureBiomesAreBlacklist": false,
    "structureSpawns": ["temples=minecraft:witch:1:1:1", "monuments="],
    "structureSpawners": ["dungeons=minecraft:zombie,minecraft:husk"],
    "structureAt": ["villages=1000,-500"],
    "structureMost": ["villages=100"]
  }
}
```

| Réglage                         | Type                                           | Défaut  | Rôle                                                                                                                                                                                                                                                            |
| ------------------------------- | ---------------------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | liste de `structure=chunks`                    | vanilla | L'écart entre deux structures lors de leur génération. Concerne les temples, monuments, manoirs, cités de l'End et forteresses ; pour `mineshafts`, le nombre signifie un chunk sur autant, car c'est ainsi que vanilla les place                               |
| `structureSeparation`           | liste de `structure=chunks`                    | vanilla | La distance minimale entre deux structures du même type. Concerne les monuments, manoirs, cités de l'End, forteresses et villages, pour lesquels c'est le nombre minimal de chunks entre un village et le suivant, quoi que la grille autorise                  |
| `structureMinDistanceFromSpawn` | liste de `structure=blocs`                     | vanilla | À quelle distance du point d'apparition du monde une structure commence à se générer                                                                                                                                                                            |
| `structureBiomes`               | liste de `structure=biome,biome`               | vanilla | Les biomes dans lesquels une structure se génère, par nom de registre ou par type du dictionnaire de biomes. Concerne toutes les structures sauf les cités de l'End, puisque l'End est un seul biome dans cette version                                         |
| `structureBiomesAreBlacklist`   | liste de `structure=true` ou `structure=false` | `false` | Le sens de la liste de biomes de chaque structure                                                                                                                                                                                                               |
| `structureSpawns`               | liste de `structure=entité:poids:min:max`      | vanilla | Les mobs qu'une structure fait apparaître quel que soit le biome qui l'entoure. Seuls les temples, monuments et forteresses du Nether gardent une telle liste ; une ligne vide après le signe égal empêche cette structure de faire apparaître quoi que ce soit |
| `structureSpawners`             | liste de `structure=entité`                    | vanilla | Ce que fait apparaître le générateur de monstres à l'intérieur d'une structure vanilla, séparé par des virgules pour un tirage aléatoire par générateur. Les quatre qui en placent un sont les donjons, mines abandonnées, forteresses du Nether et forteresses |
| `structureAt`                   | liste de `structure=x,z`                       | aucun   | Fixe une structure à un endroit précis. Voir [Structures à des endroits précis](07-generating-the-world.md#structures-à-des-endroits-précis)                                                                                                                    |
| `structureMost`                 | liste de `structure=nombre`                    | aucun   | Le maximum d'une structure que peut contenir une dimension. Seuls les villages le lisent, et un village fixé avec `structureAt` est fondé quoi qu'il arrive                                                                                                     |

Les structures vanilla peuvent être désactivées par leur nom, dimension par dimension. Le placement se règle avec quatre listes écrites sous la forme `structure=valeur`, une par ligne : `structureSpacing` pour l'écart entre deux structures, `structureSeparation` pour la distance minimale entre deux d'entre elles, `structureMinDistanceFromSpawn` pour la distance à partir de laquelle elles apparaissent, et `structureBiomes` avec `structureBiomesAreBlacklist` pour les endroits où elles sont autorisées.

```
temples=24
monuments=40
mineshafts=200
```

```
temples=minecraft:desert,SANDY
monuments=minecraft:deep_ocean
```

Toutes les structures ne comprennent pas tous les réglages. L'espacement concerne les temples, monuments, manoirs, cités de l'End et forteresses ; pour `mineshafts`, le nombre signifie un chunk sur autant plutôt qu'une grille, car c'est ainsi que vanilla les place. La séparation concerne les monuments, manoirs, cités de l'End, forteresses et villages, pour lesquels c'est le nombre minimal de chunks entre un village et le suivant, quoi que la grille autorise. `structureMost` plafonne le nombre d'une structure que peut contenir une dimension, `villages=100` : une fois ce nombre fondé, aucun autre ne l'est, où que la grille le placerait, tandis qu'un village fixé avec `structureAt` est fondé quoi qu'il arrive. Seuls les villages le lisent. Les biomes concernent toutes les structures sauf les cités de l'End, car l'End est un seul biome dans cette version et il n'y a rien à choisir. Les cités de l'End choisissent toujours leur propre emplacement dans la grille : elles ne se posent que sur une île extérieure dont la surface atteint y60, si bien qu'augmenter leur espacement les raréfie mais ne peut pas en placer une au-dessus du vide. Les forteresses du Nether suivent une grille fixe que vanilla n'expose pas, de sorte que seules les listes de biomes et de distance au point d'apparition les concernent. Les villages gardent leurs propres `villageSpacing`, `villageBiomes` et le reste.

`structureSpawns` remplace les mobs qu'une structure fait apparaître quel que soit le biome qui l'entoure, écrits sous la forme `structure=namespace:entité:poids:min:max`, séparés par des virgules :

```
netherbridges=minecraft:blaze:10:2:3,minecraft:wither_skeleton:8:5:5
temples=minecraft:witch:1:1:1
monuments=
```

Seuls les temples, monuments et forteresses du Nether gardent une telle liste dans cette version ; les villages placent leurs villageois à partir des pièces elles-mêmes, et les mines abandonnées, forteresses et cités de l'End utilisent à la place des générateurs et des mobs placés. Laisser la ligne vide après le signe égal, comme pour monuments ci-dessus, empêche cette structure de faire apparaître quoi que ce soit.

`structureSpawners` indique ce que fait apparaître le générateur de monstres à l'intérieur d'une structure vanilla, écrit sous la forme `structure=namespace:entité`, séparé par des virgules pour un tirage aléatoire par générateur :

```
dungeons=minecraft:zombie,minecraft:husk
mineshafts=minecraft:cave_spider
netherbridges=minecraft:wither_skeleton
strongholds=minecraft:silverfish
```

Quatre structures vanilla placent un générateur : la salle du donjon, le couloir de la mine abandonnée, le trône de la forteresse du Nether et la salle du portail de la forteresse. Chacune est atteinte séparément, si bien que les générateurs placés par d'autres mods ne sont jamais touchés. Les donjons tirent normalement dans la liste à laquelle les mods ajoutent via Forge ; les nommer ici reprend donc aussi ce choix en main.

L'espacement décide de l'endroit où une structure est générée, donc le modifier dans un monde existant laisse ce qui s'y trouve et place les nouvelles sur une grille différente.

### Apparition

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "surfaceDayMonsterRate": 0.0,
    "surfaceNightMonsterRate": 1.0,
    "undergroundDayMonsterRate": 1.0,
    "undergroundNightMonsterRate": 1.0,
    "monsterCap": 40,
    "creatureCap": 10,
    "ambientCap": 15,
    "waterCreatureCap": 5,
    "monsterSpawnLight": 0,
    "skyAnimals": false,
    "threatItems": ["minecraft:diamond_sword=5,1", "minecraft:diamond=1,16,batch"],
    "threatLevels": [10, 25, 50],
    "threatMost": -1,
    "threatSpawnRate": 2.0,
    "threatNotice": 16.0,
    "threatSays": ["1=Something out there has taken notice of you.", "0=The world loses interest in you."]
  }
}
```

| Réglage                       | Type                           | Défaut | Rôle                                                                                                                                                                                                                                                                    |
| ----------------------------- | ------------------------------ | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surfaceDayMonsterRate`       | flottant                       | `1.0`  | Multiplicateur de l'apparition des monstres hostiles en surface de jour, `1.0` étant vanilla, ce qui permet de couper l'apparition en surface en plein jour sans toucher aux grottes                                                                                    |
| `surfaceNightMonsterRate`     | flottant                       | `1.0`  | La même chose pour la surface de nuit                                                                                                                                                                                                                                   |
| `undergroundDayMonsterRate`   | flottant                       | `1.0`  | La même chose sous terre de jour                                                                                                                                                                                                                                        |
| `undergroundNightMonsterRate` | flottant                       | `1.0`  | La même chose sous terre de nuit                                                                                                                                                                                                                                        |
| `monsterCap`                  | entier                         | `-1`   | Combien de monstres hostiles peuvent être chargés en même temps. Vanilla : 70, et `-1` n'y touche pas                                                                                                                                                                   |
| `creatureCap`                 | entier                         | `-1`   | La même chose pour les animaux passifs. Vanilla : 10                                                                                                                                                                                                                    |
| `ambientCap`                  | entier                         | `-1`   | La même chose pour les chauves-souris et assimilés. Vanilla : 15                                                                                                                                                                                                        |
| `waterCreatureCap`            | entier                         | `-1`   | La même chose pour les poulpes. Vanilla : 5                                                                                                                                                                                                                             |
| `monsterSpawnLight`           | entier                         | `-1`   | Le niveau maximal de lumière de bloc qu'une apparition hostile tolère, en plus des vérifications vanilla. `0` est la règle moderne, où une torche protège entièrement une grotte ; `-1` garde le hasard de vanilla                                                      |
| `skyAnimals`                  | booléen                        | `true` | `true` : les mobs passifs s'installent sur les terres qu'un monde rubic génère au-dessus de sa fenêtre de terrain, les îles flottantes avant tout. `false` : les animaux et les chauves-souris restent au sol en dessous. Les générateurs de monstres ignorent les deux |
| `threatItems`                 | liste de `objet=niveau,nombre` | aucun  | Les objets qui augmentent le score de menace d'un porteur, avec un `,each` ou `,batch` facultatif : `each`, par défaut, ajoute le niveau pour chaque exemplaire porté jusqu'à `nombre` ; `batch` l'ajoute une fois par lot entier de `nombre` portés                    |
| `threatLevels`                | liste d'entiers                | aucun  | Les scores qui font entrer dans chaque palier, croissants, si bien que `10, 25, 50` donne trois paliers. Vide, la menace est désactivée                                                                                                                                 |
| `threatMost`                  | entier                         | `-1`   | Plafonne le score. `-1` ne plafonne rien                                                                                                                                                                                                                                |
| `threatSpawnRate`             | flottant                       | `1.0`  | Met à l'échelle l'apparition des monstres hostiles dans un rayon de 128 blocs autour d'un porteur du palier le plus haut, en plus des autres taux, les paliers inférieurs en recevant une part proportionnelle                                                          |
| `threatNotice`                | flottant, blocs                | `0.0`  | De combien de blocs de plus les monstres hostiles, vanilla compris, voient un porteur du palier le plus haut, là aussi réparti sur les paliers inférieurs                                                                                                               |
| `threatSays`                  | liste de `palier=message`      | aucun  | Les lignes affichées en jaune quand le palier d'un joueur change, le palier `0` étant la ligne pour le retour sous le premier palier                                                                                                                                    |

Taux et plafonds d'apparition des mobs, par biome. L'apparition des monstres hostiles est mise à l'échelle par `surfaceDayMonsterRate`, `surfaceNightMonsterRate`, `undergroundDayMonsterRate` et `undergroundNightMonsterRate`, chacun un multiplicateur où `1.0` est vanilla, ce qui permet de couper l'apparition en surface en plein jour sans toucher aux grottes. Les plafonds sont `monsterCap`, `creatureCap` pour les animaux passifs, `ambientCap` pour les chauves-souris et assimilés, et `waterCreatureCap` pour les poulpes ; ceux de vanilla sont 70, 10, 15 et 5, et `-1` n'en touche aucun. `monsterSpawnLight` plafonne la lumière de bloc qu'une apparition hostile tolère, en plus des vérifications vanilla : `0` est la règle moderne, où une torche protège entièrement une grotte, et `-1`, la valeur par défaut, garde le hasard de vanilla. `skyAnimals` décide si les mobs passifs s'installent sur les terres qu'un monde rubic génère au-dessus de sa fenêtre de terrain, les îles flottantes avant tout : `true`, la valeur par défaut, laisse les troupeaux de vanilla là où se trouve le bloc le plus haut, et `false` garde les animaux et les chauves-souris au sol en dessous. Les générateurs de monstres ignorent les deux.

Le niveau de menace note ce que porte chaque joueur et laisse le monde répondre. `threatItems` liste les objets qui comptent, sous forme d'entrées `objet=niveau,nombre` avec un `,each` ou `,batch` facultatif à la fin : `each`, par défaut, ajoute le niveau pour chaque exemplaire porté, sans en compter plus de `nombre`, et `batch` ajoute le niveau une fois pour chaque `nombre` portés, lots entiers seulement. Un nombre supérieur à la taille de pile de l'objet est ramené à cette taille, si bien qu'une pile pleine est le maximum qu'une entrée peut compter, et l'objet peut porter une métadonnée comme `minecraft:dye:4`. Toute entité chargée qui détient des objets est un porteur, pas seulement les joueurs : l'inventaire principal, l'armure et la seconde main d'un joueur, avec Baubles installé les emplacements que Baubles lui fait porter, une pile jetée au sol, tout ce qui possède un inventaire d'objets comme une mule à coffre ou un wagonnet à coffre, ainsi que les objets tenus et l'armure de n'importe quel autre mob, de sorte qu'une zone reste dangereuse autour de ce qui y gît, y roule ou y marche. Les joueurs en créatif et en spectateur ne marquent rien. `threatLevels` sont les scores qui font entrer dans chaque palier, croissants, si bien que `[10, 25, 50]` donne trois paliers, et `threatMost` plafonne le score, `-1` ne plafonnant rien. Le score est relevé toutes les cinq secondes. `threatSpawnRate` met à l'échelle l'apparition des monstres hostiles dans un rayon de 128 blocs autour d'un porteur du palier le plus haut, en plus des autres taux, et les paliers inférieurs prennent une part proportionnelle du changement : `2.0` la double au sommet et ajoute un tiers au palier un sur trois. `threatNotice` est le nombre de blocs de plus à partir duquel les monstres hostiles, vanilla compris, voient un porteur du palier le plus haut, là aussi réparti proportionnellement sur les paliers inférieurs. `threatSays` sont les lignes affichées en jaune quand le palier d'un joueur change, sous forme d'entrées `palier=message`, le palier `0` étant la ligne pour le retour sous le premier palier. Une variante d'entité peut définir `threatLeast` pour n'apparaître naturellement que tant qu'un porteur situé à moins de 128 blocs se trouve dans ce palier ou au-dessus. Laisser l'une ou l'autre liste vide désactive la menace.

### Implantation des structures

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"]
  }
}
```

| Réglage               | Type                      | Défaut                                            | Rôle                                                                                                                                                                                                                 |
| --------------------- | ------------------------- | ------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureAdaptation` | liste de `structure=mode` | villages et manoirs `beard_thin`, le reste `none` | Les structures auxquelles le terrain s'adapte et de quelle façon, pour les villages, forteresses, mines abandonnées, monuments et manoirs. Les modes sont `none`, `bury`, `beard_thin`, `beard_box` et `encapsulate` |

`structureAdaptation` décide des structures auxquelles le terrain s'adapte et de quelle façon, sous forme d'entrées `structure=mode`, `"mansions=bury"`, `"monuments=none"`, pour les villages, forteresses, mines abandonnées, monuments et manoirs, avec les cinq modes qu'utilisent les versions modernes : `none`, `bury`, `beard_thin`, `beard_box` et `encapsulate`. Les villages et les manoirs sont en `beard_thin` sauf surcharge et tout le reste est en `none` sauf mention. Les temples ne peuvent pas encore être nommés, car ils ne se placent qu'au fil de leur construction, si bien qu'il n'y a rien à quoi le terrain puisse s'adapter à temps.

### Implantation des villages

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true
  }
}
```

| Réglage             | Type    | Défaut  | Rôle                                                                                                                                                                                                                                                                                                     |
| ------------------- | ------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation` | booléen | `false` | `true` : retravaille la façon dont les villages choisissent leur sol et s'y posent : routes nivelées, bâtiments assis, anneaux en talus et tout le reste de ce que décrit cette section. Ce qu'il met en place est permanent. `false` : les villages choisissent leur sol et s'y posent comme d'habitude |

**Ce qu'il met en place est permanent.** Il remodèle le terrain à la création du monde, si bien que tout ce qu'il inscrit dans une sauvegarde y reste. Un village posé par une ancienne version n'est jamais revisité ni réparé par une plus récente, donc deux mondes créés à partir de la même graine sur deux versions différentes du mod ne correspondront pas, et les villages d'un monde sont un instantané du jour où ces chunks ont été générés.

`terrainAdaptation` retravaille la façon dont les villages choisissent leur sol et s'y posent, porté dans l'esprit de la manière dont les versions modernes implantent leurs structures, puis poussé plus loin. Un village ne se fonde que sur un chunk dont le sol varie de dix blocs au plus, et jamais à moins de huit chunks d'un autre village ; les régions qui n'offrent aucun chunk de ce genre ne fondent rien du tout. Le puits s'installe au niveau le plus bas que touche son emprise, et tout le village se décale avec lui, si bien que tout le reste se met à niveau à partir de là.

Les routes sont nivelées au moment où on les pose : la surface suit le sol naturel le plus bas sur la largeur de la route, les bosses sont rabotées, les creux comblés, la pente ne dépasse jamais un bloc par marche, et les courtes failles sont franchies par des planches. La surface de la route suit le sol qu'elle traverse : chemins d'herbe sur la terre, grès sur le sable, argile durcie sur la mesa, gravier sur la pierre et sur le gravier, planches au-dessus de l'eau, de sorte qu'un village du désert reçoit des rues de grès plutôt qu'un chemin de terre et que les routes ne disparaissent plus là où le sol n'est pas de l'herbe. Là où deux routes se croisent, elles se rejoignent au plus bas des deux niveaux, puisqu'un niveau que les deux peuvent atteindre est le seul qui ne laisse aucune marche entre elles.

Chaque bâtiment s'installe un bloc au-dessus de la route qu'il borde, lu sur la route posée ou prédit d'après le sol sur lequel la route sera nivelée quand elle n'est pas encore construite, de sorte que les marches de son seuil reposent sur la surface de la route et que sa porte se trouve derrière elles. Un bâtiment dont l'emprise exigerait plus de deux blocs de terrain rapporté sous une quelconque de ses parties n'est pas construit là : il glisse jusqu'à douze blocs le long de sa route à la recherche de l'assise la moins profonde, et il est abandonné s'il n'en trouve aucune, si bien que les villages sur terrain accidenté sortent plus clairsemés plutôt que perchés. L'anneau autour d'un bâtiment est remblayé du côté aval et entaillé du côté amont, un bloc moins haut encore un anneau plus loin.

Les fermes gardent le niveau de sol propre à vanilla. Les lampadaires se dressent au niveau de la route qu'ils éclairent plutôt qu'à celui de l'accotement voisin, avec du terrain comblé dessous là où la route passe au-dessus du bas-côté, et les poteaux à torches de vanilla sont retirés du plan puisque ceux-ci les remplacent. Le sol est comblé sous chaque bâtiment jusqu'à la surface d'appui la plus proche, dans le même matériau que celui sur lequel il repose, les murs et les embrasures sont dégagés des flancs de colline, la terre est retirée des toits, et tout arbre se trouvant dans une structure est abattu en entier, ses feuilles partant avec son bois tandis que chaque feuille qu'une branche encore debout possède est laissée en place. Les manoirs et les éléments isolés (temples, cabanes, igloos) sont soumis au même critère de sol plat avant de pouvoir se placer.

Il remodèle le terrain lui-même au moment où il est créé, si bien qu'un monde généré avec lui à `true` diffère d'un monde généré avec lui à `false`, le même avertissement que portent les versions modernes, et sa valeur par défaut est `false`, sauf si un pack la change.

### Bedrock

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "flatBedrock": true,
    "flatBedrockRetrogen": false,
    "flatBedrockRetrogenKey": "0000",
    "bedrockLayers": 1,
    "flatBedrockRoof": true,
    "flatBedrockFiller": "minecraft:stone",
    "flatBedrockFillers": ["-1=minecraft:netherrack", "1=minecraft:end_stone"],
    "flatBedrockDimensions": [0, -1],
    "flatBedrockDimensionsAreBlacklist": false,
    "flatBedrockBiomes": ["minecraft:plains"],
    "flatBedrockBiomeTypes": ["MOUNTAIN"],
    "flatBedrockBiomesAreBlacklist": true
  }
}
```

| Réglage                             | Type                           | Défaut                            | Rôle                                                                                                                                                                                                                                                                       |
| ----------------------------------- | ------------------------------ | --------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | booléen                        | `false`                           | `true` : remplace la bedrock irrégulière au fond du monde par des couches plates. Nouveaux chunks seulement, sauf si `flatBedrockRetrogen` est à `true`. `false` : la bedrock reste irrégulière                                                                            |
| `flatBedrockRetrogen`               | booléen                        | `false`                           | `true` : aplanit aussi le bedrock des chunks qui existent déjà. Chaque chunk n'est traité qu'une fois et s'en souvient, et on ne peut pas revenir en arrière : le motif d'origine n'est enregistré nulle part. `false` : les chunks qui existent déjà gardent leur bedrock |
| `flatBedrockRetrogenKey`            | texte                          | `0000`                            | Changez-la pour que tous les chunks redeviennent éligibles à l'aplatissement. Les chunks déjà existants ne sont touchés que si `flatBedrockRetrogen` est à `true`                                                                                                          |
| `bedrockLayers`                     | entier                         | `1`                               | Combien de couches de bedrock restent                                                                                                                                                                                                                                      |
| `flatBedrockRoof`                   | booléen                        | `false`                           | `true` : aplanit aussi le plafond de bedrock, là où une dimension en a un, comme le toit du Nether. `false` : le plafond reste tel quel                                                                                                                                    |
| `flatBedrockFiller`                 | bloc                           | vide                              | Ce qui remplace la bedrock retirée. Vide, le choix se fait par dimension : pierre, netherrack, pierre de l'End                                                                                                                                                             |
| `flatBedrockFillers`                | liste de `dimension=bloc`      | les valeurs du Nether et de l'End | Un remplissage par dimension, qui prend le pas sur `flatBedrockFiller` pour les dimensions nommées                                                                                                                                                                         |
| `flatBedrockDimensions`             | liste d'entiers                | `0`, l'Overworld                  | Les dimensions dans lesquelles aplatir. Vide signifie toutes                                                                                                                                                                                                               |
| `flatBedrockDimensionsAreBlacklist` | booléen                        | `false`                           | `true` : l'aplanissement ignore les dimensions listées. `false` : il ne s'applique qu'à elles                                                                                                                                                                              |
| `flatBedrockBiomes`                 | liste de noms de biomes        | aucun                             | Les biomes dans lesquels aplatir, par nom courant, nom de registre complet, simple chemin ou type du dictionnaire de biomes `#`, quelle que soit la casse. Vide signifie tous les biomes                                                                                   |
| `flatBedrockBiomeTypes`             | liste de types du dictionnaire | aucun                             | Les types du dictionnaire de biomes dans lesquels aplatir, en plus de `flatBedrockBiomes`. `OCEAN`, `RIVER`, `MOUNTAIN` et les autres                                                                                                                                      |
| `flatBedrockBiomesAreBlacklist`     | booléen                        | `false`                           | `true` : l'aplanissement ignore les biomes listés. `false` : il ne s'applique qu'à eux                                                                                                                                                                                     |

`flatBedrock` remplace la couche irrégulière par des couches plates, par dimension et par biome, avec un bloc de remplissage de votre choix. `flatBedrockRetrogen` le fait aussi pour les chunks déjà existants. C'est irréversible, le motif d'origine n'est enregistré nulle part. `bedrockLayers` fixe le nombre de couches qui restent, `flatBedrockRoof` traite aussi le plafond là où une dimension en a un, et `flatBedrockFiller` est ce qui remplace la bedrock retirée, laissé vide pour choisir par dimension, `flatBedrockFillers` en nommant plutôt un par dimension. Les dimensions et biomes concernés sont réglés par `flatBedrockDimensions`, `flatBedrockBiomes` et `flatBedrockBiomeTypes`, `flatBedrockDimensionsAreBlacklist` et `flatBedrockBiomesAreBlacklist` transformant ces listes en exclusions.

### Ticks ralentis au loin

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "slowDistantEntities": true,
    "slowedKinds": ["items", "experience", "projectiles"],
    "slowDistance": 192,
    "slowRate": 4,
    "neverSlowed": ["minecraft:armor_stand"],
    "slowRecheck": 20
  }
}
```

Les entités coûtent plus cher à un serveur que n'importe quoi d'autre, et la plupart d'entre elles sont loin de tout joueur. `slowDistantEntities` donne à un chunk sans joueur à moins de `slowDistance` blocs un tick sur `slowRate`, si bien que ce qu'il contient bouge, flotte, brûle et disparaît toujours, mais à un rythme plus lent. Rien n'est jamais laissé sans tick.

| Clé                   | Requis | Valeur                                        | Défaut                | Rôle                                                                                                                                                                |
| --------------------- | ------ | --------------------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | non    | booléen                                       | `true`                | `true` : quoi que ce soit est ralenti. `false` : rien n'est ralenti                                                                                                 |
| `slowedKinds`         | non    | liste de `items`, `experience`, `projectiles` | `{items, experience}` | Les types qui reçoivent moins de ticks. Tout ce qui pense par soi-même est toujours ralenti autrement et n'est pas nommé ici. Les machines ne sont jamais ralenties |
| `slowDistance`        | non    | entier, 64 et plus                            | `192`                 | À quelle distance du joueur le plus proche un chunk est ralenti                                                                                                     |
| `slowRate`            | non    | entier, 1 à 20                                | `4`                   | Un tick sur autant est donné à un chunk ralenti. `1` ne ralentit rien                                                                                               |
| `neverSlowed`         | non    | liste de noms d'entités                       | aucun                 | Laissées intactes, aussi loin qu'elles soient                                                                                                                       |
| `slowRecheck`         | non    | entier, 1 à 100                               | `20`                  | À quelle fréquence la distance au joueur le plus proche est recalculée                                                                                              |

Tout ce qui pense par soi-même, chaque mob, animal, villageois et golem, quel que soit le mod dont il provient, est traité différemment du reste et n'est pas du tout nommé dans `slowedKinds`. Il ne reçoit jamais moins de ticks, car un joueur peut le voir marcher. Il continue au contraire de recevoir un tick à chaque tick et on lui fait réfléchir moins souvent : la partie de son esprit qui décide de la suite, qui est aussi la plus coûteuse, n'est sollicitée qu'une fois sur `slowRate` au lieu d'un tick sur trois. Il continue de se déplacer, de tomber, de se noyer, de brûler et de chercher son chemin exactement comme il le ferait, et change simplement d'avis moins souvent tant que personne n'est à proximité. Il n'y a rien à voir, ni saccade ni rattrapage, et celui sur lequel un joueur arrive a retrouvé son comportement ordinaire avant d'être en vue. Comme cela ne peut pas se remarquer, ce n'est pas un choix : cela se produit partout où le ralentissement est activé.

Ce qui reçoit moins de ticks vieillit toujours à l'allure normale. Un objet jeté au sol et une orbe d'expérience portent chacun leur propre compteur qui décide de leur disparition, et lors d'un tick qu'un chunk ralenti ne prend pas, ce compteur avance quand même. Un objet reste donc cinq minutes au sol plutôt que vingt. Seul ce qu'il fait à chaque tick est réduit, jamais sa durée de vie.

Un chunk que quelque chose maintient délibérément chargé n'est jamais ralenti, quelle que soit sa distance. Ce sont les chunks qu'un chargeur de chunks conserve, et tout l'intérêt d'en garder un est que ce qu'il contient continue de tourner, de sorte qu'une ferme laissée en fonctionnement pendant que son propriétaire est ailleurs travaille au rythme pour lequel elle a été construite. Les chunks autour du point d'apparition d'un monde n'en font pas partie, puisque personne ne les a demandés, et sont donc ralentis comme partout ailleurs.

Un chunk entier est ralenti ou non ralenti d'un seul bloc, de sorte que ce qu'il contient se comporte toujours comme il le faut : les objets atterrissent dans le même tas, un mob suit toujours celui qui est à côté. Chaque joueur compte pour lui-même, si bien que quelqu'un parti seul dans son coin garde un espace calme autour de lui où qu'il soit. Tout ce qui est monté, nommé, apprivoisé, tenu en laisse, lumineux, empêché de disparaître, sous l'effet d'une potion ou déjà en train de poursuivre un joueur est laissé tranquille quelle que soit sa distance, tout comme toutes les machines. Cela s'applique à tous les mondes, y compris ceux qu'ajoute un mod.

### Surveiller le travail sur les chunks

*ce que fait chaque groupe*

Avec `worldgenDebug` à `true`, une ligne toutes les cent manches indique comment le monde dépense son travail sur les chunks : combien de chunks ont été créés neufs, combien ont dû être rappelés après avoir été relâchés, combien d'entre eux sont revenus du disque plutôt que de la file encore en attente d'écriture, combien de fichiers de région ont été ouverts et à quelle fréquence ils ont tous été fermés d'un coup, et le plus grand nombre de chunks retenus et d'écritures en attente à un moment donné. Elle sert à déterminer si la génération du terrain coûte du temps en génération ou à récupérer le même terrain, et il vaut donc la peine de le passer à `true` avant une grande prégénération, puis de le remettre à `false`.

Trois autres lignes suivent : une pour l'écriture des chunks vers le stockage, une pour leur éclairage, et une qui décompose la création du terrain lui-même entre le sol, l'habillage que le jeu y ajoute et l'habillage qu'y ajoute chaque mod, les cinq pires étant nommés. Un monde lent peut alors se lire comme quatre coûts distincts plutôt qu'un seul, et le mod responsable est nommé plutôt que deviné.

### Créer le terrain à l'avance

*ce que fait chaque groupe*

Assez vaste pour avoir sa propre section, voir [Prégénération](07-generating-the-world.md#prégénération).

### Blocs en attente de leur tour

*ce que fait chaque groupe*

L'eau qui s'écoule, la lave qui refroidit et les cultures qui poussent sont autant de blocs qui attendent un moment avant de faire quelque chose, et le jeu les garde tous dans un seul tas. Chaque fois qu'un chunk est écrit, il parcourt ce tas d'un bout à l'autre pour trouver les quelques-uns qui lui appartiennent, de sorte que plus un monde en compte, plus chaque écriture devient lente, que le chunk écrit en ait ou non. Ils sont triés selon le chunk dans lequel ils se trouvent, et ce tri est jeté puis refait dès que le tas change ou que la manche passe, si bien que l'écriture d'un chunk ne regarde que la poignée qui le concerne.

### Plus de place pour les blocs d'un chunk

*ce que fait chaque groupe*

Un chunk est conservé par tranches, et chaque tranche contient une liste des sortes de blocs qui s'y trouvent, avec au départ de la place pour seize. Dépasser seize oblige à créer une liste plus grande et à y recopier chacun des quatre mille blocs de la tranche, puis à recommencer à trente-deux, et encore à soixante-quatre. Un sol composé de quelques sortes de pierre et de minerai dépasse tout cela, et l'opération est donc faite quatre fois pour un peu de place. Elle passe désormais directement à la plus grande de ces tailles dès la première fois que la place manque, ce qui fait une seule copie au lieu de quatre et coûte quelques kilo-octets par tranche qui est de toute façon utilisée dans l'instant.

### Préparer les chunks à l'écriture

*ce que fait chaque groupe*

Avant qu'un chunk puisse être écrit, il est converti dans la forme qui va sur le disque, ce qui parcourt chacun de ses blocs et cherche chacun d'eux par son nom dans une table. Le sol se présente en longues séries de la même chose, si bien que la même recherche est faite des milliers de fois pour la même pierre, et la réponse à la dernière est simplement conservée et réutilisée quand le bloc suivant est identique. Cela ne peut pas être désactivé, puisqu'il n'y a rien à peser : la réponse est la même dans les deux cas.

### Écriture des chunks

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "hurryWritesAbove": 100
  }
}
```

| Réglage            | Type           | Défaut | Rôle                                                                                                                                                                                                                                          |
| ------------------ | -------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hurryWritesAbove` | entier, chunks | `100`  | Combien de chunks terminés peuvent attendre d'être écrits avant que l'écrivain cesse de se reposer un centième de seconde après chacun et écrive simplement aussi vite qu'il le peut. `0` le laisse toujours se reposer, comme le fait le jeu |

Le jeu écrit les chunks terminés sur un thread à part, un à la fois, en se reposant un centième de seconde après chacun. Cela le limite à environ cent chunks par seconde, quelle que soit la rapidité du disque, ce qui est largement suffisant tant que quelqu'un joue et loin de l'être quand le terrain est créé en masse, de sorte que les chunks non écrits s'accumulent en mémoire. `hurryWritesAbove` indique combien peuvent attendre avant qu'il cesse de se reposer et écrive simplement aussi vite qu'il le peut. `100` est la valeur par défaut et correspond au seuil à partir duquel le jeu lui-même commence à retenir la génération ; `0` le laisse toujours se reposer, comme le fait le jeu. Rien ne change tant que le nombre en attente est faible, ce qui est le cas à chaque moment ordinaire du jeu.

Chaque fois que le nettoyage s'exécute, une ligne est écrite sur le moment, indiquant quel balayeur s'est exécuté, combien de temps il a pris, ce qui était retenu avant et après, et de combien de mémoire disposait alors le jeu. Si cette mémoire change, c'est signalé, car la croissance de la mémoire est elle-même la cause des plus longues de ces pauses : un jeu lancé avec moins de mémoire que ce dont il finit par avoir besoin s'arrêtera pour l'agrandir, à répétition, à des moments sans rapport avec ce qu'il fait. Le lancer avec toute la mémoire qui lui est permise évite cela entièrement.

Une dernière ligne indique la quantité de déchets de travail jetés depuis le dernier relevé, le temps qu'a pris leur nettoyage et le nombre de balayages que cela a représenté, ainsi que la part de la mémoire autorisée que le jeu détient actuellement. Créer du terrain jette énormément de choses par nature, puisque chaque chunk est converti en tableaux neufs avant d'être écrit, et ce nettoyage se fait entre les manches plutôt que pendant, de sorte qu'il apparaît comme une saccade plutôt que comme du temps dans l'un des compteurs ci-dessus.

### Chunks de spawn

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["0=64", "7=0"]
  }
}
```

| Réglage            | Type                       | Défaut | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ------------------ | -------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawnChunkRadius` | entier, blocs              | `128`  | À quelle distance du point d'apparition d'un monde, en blocs, des chunks sont maintenus chargés que quelqu'un s'y trouve ou non. B blocs maintiennent `r = (B + 8) / 16` chunks dans chaque direction à partir du chunk de spawn, `(2r+1)²` au total, et le monde en prépare `(2r+9)²` autour de lui au démarrage. `128` est ce que fait le jeu, avec 289 maintenus et 625 préparés, et `0` n'en maintient ni n'en prépare aucun |
| `spawnChunkRadii`  | liste de `dimension=blocs` | aucun  | Un rayon pour une dimension à la fois, qui prend le pas sur `spawnChunkRadius` pour les dimensions nommées                                                                                                                                                                                                                                                                                                                       |

Le jeu maintient chargés les chunks autour du point d'apparition d'un monde que quelqu'un s'y trouve ou non, afin que les mods aient toujours un endroit qui tourne. C'est 128 blocs dans toutes les directions, environ 289 chunks, et ce n'est pas réglable dans le jeu. `spawnChunkRadius` fixe cette distance. `128` est ce que fait le jeu et la valeur par défaut, un nombre plus petit garde une ancre plus petite, et `0` n'en garde aucune, si bien que la zone de spawn se décharge comme n'importe où ailleurs. `spawnChunkRadii` fixe un rayon pour une dimension à la fois, écrit sous la forme `dimension=blocs`, un par ligne, et prend le pas sur `spawnChunkRadius` pour les dimensions nommées.

Seule une dimension enregistrée pour conserver son spawn en garde un, ce qui, dans le jeu lui-même, ne concerne que l'Overworld, le Nether et l'End n'en ayant jamais conservé, si bien que régler cela pour eux ne change rien. Une dimension qu'ajoute un mod n'en conserve un que si ce mod l'a demandé, et un mod qui l'a fait porte souvent 289 chunks de plus dont un pack ne voulait pas. Le fait qu'un monde reste chargé ou non est une tout autre affaire que ce réglage ne touche pas : une dimension qu'un mod a marquée comme restant chargée le reste à `0`, elle cesse simplement de maintenir des chunks. La plupart des mods qui utilisent le spawn comme ancre veulent qu'il y ait quelque chose là plutôt que 289 chunks, si bien qu'un petit nombre les fait généralement fonctionner alors qu'un `0` non.

### Monde du vide

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "voidWorld": true,
    "voidPlatformBlock": "minecraft:stone",
    "voidPlatformSize": 5,
    "voidPlatformHeight": 64,
    "voidWorldDimensions": [0],
    "voidWorldDimensionsAreBlacklist": false
  }
}
```

| Réglage                           | Type            | Défaut            | Rôle                                                                                                                                                                                                                  |
| --------------------------------- | --------------- | ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | booléen         | `false`           | `true` : génère un monde vide avec une plateforme au point d'apparition, et empêche mobs, animaux, structures et tout ce qu'un mod générerait autrement d'y apparaître. `false` : le monde se génère comme d'habitude |
| `voidPlatformBlock`               | bloc            | `minecraft:stone` | De quoi la plateforme est faite                                                                                                                                                                                       |
| `voidPlatformSize`                | entier, blocs   | `9`               | La largeur de la plateforme, arrondie à l'impair inférieur pour qu'elle soit centrée sur le point d'apparition                                                                                                        |
| `voidPlatformHeight`              | entier          | `64`              | À quelle hauteur au-dessus du fond du monde se trouve la plateforme                                                                                                                                                   |
| `voidWorldDimensions`             | liste d'entiers | `0`, l'Overworld  | Les dimensions vidées. Seul l'Overworld reçoit une plateforme                                                                                                                                                         |
| `voidWorldDimensionsAreBlacklist` | booléen         | `false`           | `true` : les dimensions listées sont celles qu'on laisse intactes. `false` : seules les dimensions listées sont touchées                                                                                              |

`voidWorld` génère un monde vide avec une plateforme au point d'apparition, et empêche mobs, animaux, structures et tout ce qu'un mod générerait autrement d'y apparaître. Le bloc, la taille et la hauteur de la plateforme sont `voidPlatformBlock`, `voidPlatformSize` et `voidPlatformHeight` ; la taille est arrondie à un nombre impair de blocs pour que la plateforme soit centrée sur le point d'apparition. `voidWorldDimensions` choisit les mondes qui sont vidés, l'Overworld seul par défaut, et `voidWorldDimensionsAreBlacklist` transforme cette liste en celle des mondes à laisser intacts. Le Nether et l'End sont vidés de la même manière que l'Overworld, qu'il s'agisse de ceux que construit cette version ou de ceux par lesquels un mod les a remplacés. Seul l'Overworld reçoit une plateforme, si bien que fournir un accès à un Nether ou à un End vidé est l'affaire du pack. Un End vidé n'a ni dragon, ni cristaux, ni fontaine de bedrock non plus, puisque le combat qui les construit n'est pas lancé.

### Le dragon

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| Réglage       | Type    | Défaut | Rôle                                                                                                                                                                                                                                         |
| ------------- | ------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | booléen | `true` | `true` : tout a lieu, le dragon, sa barre, les cristaux, la fontaine sur laquelle il se tient, et la réinvocation qu'un joueur lancerait avec des cristaux de l'End. Appartient au groupe `structures`. `false` : rien de tout cela n'a lieu |

`dragonFight` appartient au groupe `structures` et décide si le tout a lieu ou non : le dragon, sa barre, les cristaux, la fontaine sur laquelle il se tient, et la réinvocation qu'un joueur lancerait avec des cristaux de l'End. Un End vidé s'en passe sauf si un pack le demande, et un End ordinaire l'a sauf si un pack dit le contraire, si bien que `dragonFight` vaut la peine d'être réglé dans un sens comme dans l'autre.

### Terrain

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldType": "biomesop",
    "worldTypeExceptions": ["flat", "debug_all_block_states"],
    "worldSeed": "Hollow Ridge",
    "generatorOptions": "3;minecraft:bedrock,59*minecraft:stone,3*minecraft:dirt,minecraft:grass;1",
    "terrainWorldTypes": ["default", "customized"],
    "terrainWorldTypesAreBlacklist": false
  }
}
```

| Réglage                         | Type                    | Défaut                           | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------------------------- | ----------------------- | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `worldType`                     | texte                   | vide                             | Le type de monde avec lequel chaque nouveau monde est créé, quel que soit celui choisi sur l'écran de création : `default`, `largebiomes`, `amplified`, `customized`, ou un type qu'ajoute un mod. Un serveur dédié l'écrit dans `server.properties` sous `level-type` avant le chargement des mondes, sauf si `level-type` nomme déjà l'une des `worldTypeExceptions`. Vide, le choix revient à celui qui crée le monde |
| `worldTypeExceptions`           | liste de types de monde | `flat`, `debug_all_block_states` | Les choix que `worldType` laisse en place                                                                                                                                                                                                                                                                                                                                                                                |
| `worldSeed`                     | texte                   | vide                             | La graine avec laquelle chaque nouveau monde est créé, écrite comme on la saisirait : un nombre est utilisé tel quel, et tout le reste est converti en nombre comme le fait le jeu. Un serveur dédié l'écrit dans `server.properties` sous `level-seed` avant le chargement des mondes                                                                                                                                   |
| `terrainWorldTypes`             | liste de types de monde | aucun                            | Les types de monde auxquels les réglages de terrain sont appliqués. Vide signifie tous                                                                                                                                                                                                                                                                                                                                   |
| `terrainWorldTypesAreBlacklist` | booléen                 | `false`                          | `true` : les types de monde listés sont ceux qu'on laisse intacts. `false` : la règle ne s'applique qu'aux types de monde listés                                                                                                                                                                                                                                                                                         |

`worldType` décide du type d'un nouveau monde, quel que soit celui choisi sur l'écran de création, `default`, `largebiomes`, `amplified`, `customized`, ou un type qu'ajoute un mod comme `biomesop` ou `realistic`. Un pack construit autour d'un type de monde le nomme ici et chaque nouveau monde est créé ainsi. Vide, la valeur par défaut, le choix revient à celui qui crée le monde. Un monde déjà existant garde le type avec lequel il a été créé, et un nom que rien ne fournit est journalisé puis ignoré. `worldTypeExceptions` nomme les choix qui sont laissés en place, superplat et le monde de débogage pour commencer, car un pack qui veut un seul type de monde ne cherche que rarement à retirer le superplat à quelqu'un qui fait des essais, et celui qui crée un monde est informé dans le chat, une fois dedans, que le pack a choisi son type. Ce message relève de la configuration avec `tellWorldType`, pas d'un pack, si bien que le joueur peut le désactiver pour lui-même et qu'aucun pack ne peut le réactiver. Les réglages avec lesquels le monde a été créé sont abandonnés quand le type change, puisqu'ils avaient été écrits pour le type choisi.

`worldSeed` décide de la graine avec laquelle chaque nouveau monde est créé, quoi qu'on ait saisi sur l'écran de création. Elle s'écrit comme on la saisirait : un nombre est utilisé tel quel, et tout le reste est converti en nombre comme le jeu convertit un mot, si bien que `Hollow Ridge` et `-4172144997902289642` sont tous deux permis et donnent toujours le même monde. Vide, la valeur par défaut, le choix revient à celui qui crée le monde. Un monde déjà existant garde la graine avec laquelle il a été créé, donc cela ne décide jamais que de ce que reçoit un nouveau monde. Un pack construit autour d'une seule carte nomme sa graine ici et chaque monde créé avec ce pack est cette carte.

`generatorOptions` façonne l'Overworld lui-même, niveau de la mer, océans de lave et chaque bruit de terrain, dans le même format qu'écrit le type de monde personnalisé. Il est appliqué à un monde au moment de sa création et jamais ensuite, si bien qu'un monde déjà existant reste exactement tel qu'il était. Un monde qui porte déjà ses propres options les garde, et le journal nomme le texte utilisé. Un serveur dédié les écrit dans `server.properties` sous `generator-settings` avant le chargement des mondes.

Un type de monde qui porte ses propres réglages et ne regarde jamais ceux du monde, comme le type realistic de Quark, reçoit les réglages du pack fusionnés aux siens, si bien que la forme pour laquelle il a été conçu reste, sauf si un pack demande autre chose.

`terrainWorldTypes` nomme les types de monde auxquels les réglages sont appliqués, `default`, `customized`, `biomesop`, `realistic` et ainsi de suite, et `terrainWorldTypesAreBlacklist` en fait la liste de ceux à laisser intacts. Vide, la valeur par défaut, elle désigne tous les types de monde. Un pack qui façonne le monde ordinaire mais veut qu'un type de monde fourni par un mod reste exactement tel que ce mod l'a conçu le nomme ici et n'a rien d'autre à faire : rien n'est fusionné, rien n'est transmis, et l'écran de personnalisation du mod reste ouvert. Les noms sont comparés au type de monde avec lequel un monde a été créé, si bien que nommer un type que rien ici ne fournit ne correspond jamais à rien et ne coûte rien.

Tout ce qui suit sur Biomes O' Plenty ne se produit que lorsque ce mod est installé, puisque le travail est fait par une compatibilité qui n'est chargée qu'en sa présence. Sans lui, il n'y a pas de type de monde `biomesop` à choisir, et un pack qui en nomme un se retrouve avec le type de monde avec lequel le monde a réellement été créé.

Sur un monde Biomes O' Plenty, les mêmes réglages sont traduits dans les termes que lit ce mod, de sorte qu'un pack n'a pas besoin d'en fournir une seconde copie. `biomeSize` devient l'une de ses cinq tailles, les réglages de bruit et d'échelle passent tels quels, et tout ce qu'il ne lit jamais est écarté avec une ligne dans le journal pour le dire. Ce mod lit bien moins de choses que le type de monde personnalisé, et ne lit jamais le niveau de la mer, les grottes, les lacs ni les interrupteurs de structures à partir de ses réglages, si bien qu'on les lui transmet directement à la place, et un pack les règle comme il le ferait pour n'importe quel autre type de monde.

Il décide de deux choses par lui-même. Les rivières sortent de ses propres couches et n'ont aucun réglage, si bien que `riverSize` n'y signifie rien. Et l'emplacement réel des océans, des montagnes et des régions relève aussi de ses couches, accessibles seulement par `landScheme`, `tempScheme`, `rainScheme` et `biomeSize`, de sorte qu'un pack façonne ce monde dans les termes de ce mod plutôt que dans ceux du type de monde personnalisé. Un monde d'un seul biome reste du ressort d'un pack : bloquez tous les biomes et nommez celui que vous voulez comme `default` du modèle, ce qui fonctionne de la même façon sur son type de monde que sur n'importe quel autre.

Tout le reste de ce que fait un pack, bloquer des biomes et des minerais, remplacer des blocs, la bedrock plate, le placement des structures, son propre worldgen, n'est jamais passé par ce texte de réglages et fonctionne de la même manière sur n'importe quel type de monde.

#### Les clés de generatorOptions

*chaque clé et sa valeur par défaut*

`generatorOptions` est, pour l'Overworld, un objet JSON écrit sous forme de chaîne dont les guillemets sont échappés. Une clé qu'il omet garde la valeur par défaut indiquée ici. Il s'applique au type de terrain `overworld` d'une dimension et au type de monde `customized` ; un préréglage de monde superplat garde son propre format, que ce tableau ne couvre pas.

```json
{
  "settings": {
    "worldType": "customized",
    "generatorOptions": "{\"seaLevel\":40,\"oceanFluid\":\"mypack:molten_ruby\"}"
  }
}
```

Les mêmes clés écrites en JSON simple, chacune avec sa valeur par défaut :

```json
{
  "coordinateScale": 684.412,
  "heightScale": 684.412,
  "upperLimitScale": 512.0,
  "lowerLimitScale": 512.0,
  "depthNoiseScaleX": 200.0,
  "depthNoiseScaleZ": 200.0,
  "depthNoiseScaleExponent": 0.5,
  "mainNoiseScaleX": 80.0,
  "mainNoiseScaleY": 160.0,
  "mainNoiseScaleZ": 80.0,
  "baseSize": 8.5,
  "stretchY": 12.0,
  "seaLevel": 63,
  "useLavaOceans": false,
  "oceanFluid": "",
  "useWaterLakes": true,
  "waterLakeChance": 4,
  "useLavaLakes": true,
  "lavaLakeChance": 80,
  "useCaves": true,
  "useRavines": true,
  "useDungeons": true,
  "dungeonChance": 8,
  "useStrongholds": true,
  "useVillages": true,
  "useMineShafts": true,
  "useTemples": true,
  "useMonuments": true,
  "useMansions": true,
  "biomeDepthWeight": 1.0,
  "biomeDepthOffset": 0.0,
  "biomeScaleWeight": 1.0,
  "biomeScaleOffset": 0.0,
  "fixedBiome": -1,
  "biomeSize": 4,
  "riverSize": 4,
  "dirtSize": 33,
  "dirtCount": 10,
  "dirtMinHeight": 0,
  "dirtMaxHeight": 256,
  "gravelSize": 33,
  "gravelCount": 8,
  "gravelMinHeight": 0,
  "gravelMaxHeight": 256,
  "graniteSize": 33,
  "graniteCount": 10,
  "graniteMinHeight": 0,
  "graniteMaxHeight": 80,
  "dioriteSize": 33,
  "dioriteCount": 10,
  "dioriteMinHeight": 0,
  "dioriteMaxHeight": 80,
  "andesiteSize": 33,
  "andesiteCount": 10,
  "andesiteMinHeight": 0,
  "andesiteMaxHeight": 80,
  "coalSize": 17,
  "coalCount": 20,
  "coalMinHeight": 0,
  "coalMaxHeight": 128,
  "ironSize": 9,
  "ironCount": 20,
  "ironMinHeight": 0,
  "ironMaxHeight": 64,
  "goldSize": 9,
  "goldCount": 2,
  "goldMinHeight": 0,
  "goldMaxHeight": 32,
  "redstoneSize": 8,
  "redstoneCount": 8,
  "redstoneMinHeight": 0,
  "redstoneMaxHeight": 16,
  "diamondSize": 8,
  "diamondCount": 1,
  "diamondMinHeight": 0,
  "diamondMaxHeight": 16,
  "lapisSize": 7,
  "lapisCount": 1,
  "lapisCenterHeight": 16,
  "lapisSpread": 16
}
```

| Clé                       | Type    | Défaut    | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------------- | ------- | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `coordinateScale`         | décimal | `684.412` | Échelle horizontale du bruit principal du terrain                                                                                                                                                                                                                                                                                                                                                                                     |
| `heightScale`             | décimal | `684.412` | Échelle verticale du bruit principal du terrain                                                                                                                                                                                                                                                                                                                                                                                       |
| `upperLimitScale`         | décimal | `512.0`   | Échelle du bruit qui plafonne le terrain par le haut                                                                                                                                                                                                                                                                                                                                                                                  |
| `lowerLimitScale`         | décimal | `512.0`   | Échelle du bruit qui borne le terrain par le bas                                                                                                                                                                                                                                                                                                                                                                                      |
| `depthNoiseScaleX`        | décimal | `200.0`   | Échelle du bruit de profondeur selon x                                                                                                                                                                                                                                                                                                                                                                                                |
| `depthNoiseScaleZ`        | décimal | `200.0`   | Échelle du bruit de profondeur selon z                                                                                                                                                                                                                                                                                                                                                                                                |
| `depthNoiseScaleExponent` | décimal | `0.5`     | Sans effet : le bruit de profondeur du jeu l'ignore, donc le modifier ne change rien. Conservé pour qu'une chaîne de monde personnalisée qui le contient soit lue telle qu'elle est écrite                                                                                                                                                                                                                                            |
| `mainNoiseScaleX`         | décimal | `80.0`    | Étirement du bruit principal selon x                                                                                                                                                                                                                                                                                                                                                                                                  |
| `mainNoiseScaleY`         | décimal | `160.0`   | Étirement du bruit principal selon y                                                                                                                                                                                                                                                                                                                                                                                                  |
| `mainNoiseScaleZ`         | décimal | `80.0`    | Étirement du bruit principal selon z                                                                                                                                                                                                                                                                                                                                                                                                  |
| `baseSize`                | décimal | `8.5`     | Hauteur de base du terrain                                                                                                                                                                                                                                                                                                                                                                                                            |
| `stretchY`                | décimal | `12.0`    | Étirement vertical du terrain                                                                                                                                                                                                                                                                                                                                                                                                         |
| `seaLevel`                | entier  | `63`      | La hauteur Y jusqu'où les océans sont remplis                                                                                                                                                                                                                                                                                                                                                                                         |
| `useLavaOceans`           | booléen | `false`   | `true` : remplit les océans de lave au lieu d'eau. `false` : les océans se remplissent d'eau                                                                                                                                                                                                                                                                                                                                          |
| `oceanFluid`              | chaîne  | vide      | Le fluide dont sont faits les océans, les rivières et le remplissage sous le niveau de la mer : n'importe quel identifiant de fluide, comme `minecraft:lava` ou un fluide de pack comme `mypack:molten_ruby` ; il lui faut un bloc de fluide. Vide, c'est l'eau, ou la lave quand `useLavaOceans` vaut true ; cette clé l'emporte sur `useLavaOceans`. Un fluide non chargé est consigné dans le journal, puis `useLavaOceans` décide |
| `useWaterLakes`           | booléen | `true`    | `true` : les lacs d'eau se génèrent. `false` : ils ne se génèrent pas                                                                                                                                                                                                                                                                                                                                                                 |
| `waterLakeChance`         | entier  | `4`       | Probabilité des lacs d'eau, une sur tant ; plus c'est haut, plus c'est rare                                                                                                                                                                                                                                                                                                                                                           |
| `useLavaLakes`            | booléen | `true`    | `true` : les lacs de lave se génèrent. `false` : ils ne se génèrent pas                                                                                                                                                                                                                                                                                                                                                               |
| `lavaLakeChance`          | entier  | `80`      | Probabilité des lacs de lave, une sur tant ; plus c'est haut, plus c'est rare                                                                                                                                                                                                                                                                                                                                                         |
| `useCaves`                | booléen | `true`    | `true` : les grottes se génèrent. `false` : elles ne se génèrent pas                                                                                                                                                                                                                                                                                                                                                                  |
| `useRavines`              | booléen | `true`    | `true` : les ravins se génèrent. `false` : ils ne se génèrent pas                                                                                                                                                                                                                                                                                                                                                                     |
| `useDungeons`             | booléen | `true`    | `true` : les donjons se génèrent. `false` : ils ne se génèrent pas                                                                                                                                                                                                                                                                                                                                                                    |
| `dungeonChance`           | entier  | `8`       | Tentatives de donjon par chunk                                                                                                                                                                                                                                                                                                                                                                                                        |
| `useStrongholds`          | booléen | `true`    | `true` : les forteresses se génèrent. `false` : elles ne se génèrent pas                                                                                                                                                                                                                                                                                                                                                              |
| `useVillages`             | booléen | `true`    | `true` : les villages se génèrent. `false` : ils ne se génèrent pas                                                                                                                                                                                                                                                                                                                                                                   |
| `useMineShafts`           | booléen | `true`    | `true` : les mines abandonnées se génèrent. `false` : elles ne se génèrent pas                                                                                                                                                                                                                                                                                                                                                        |
| `useTemples`              | booléen | `true`    | `true` : les temples, igloos et huttes de sorcière se génèrent. `false` : ils ne se génèrent pas                                                                                                                                                                                                                                                                                                                                      |
| `useMonuments`            | booléen | `true`    | `true` : les monuments océaniques se génèrent. `false` : ils ne se génèrent pas                                                                                                                                                                                                                                                                                                                                                       |
| `useMansions`             | booléen | `true`    | `true` : les manoirs se génèrent. `false` : ils ne se génèrent pas                                                                                                                                                                                                                                                                                                                                                                    |
| `biomeDepthWeight`        | décimal | `1.0`     | Poids de la hauteur de base propre à chaque biome                                                                                                                                                                                                                                                                                                                                                                                     |
| `biomeDepthOffset`        | décimal | `0.0`     | Décalage ajouté à la hauteur de base de chaque biome                                                                                                                                                                                                                                                                                                                                                                                  |
| `biomeScaleWeight`        | décimal | `1.0`     | Poids de la variation de hauteur propre à chaque biome                                                                                                                                                                                                                                                                                                                                                                                |
| `biomeScaleOffset`        | décimal | `0.0`     | Décalage ajouté à la variation de hauteur de chaque biome                                                                                                                                                                                                                                                                                                                                                                             |
| `fixedBiome`              | entier  | `-1`      | L'identifiant numérique de biome donné à chaque colonne ; -1 veut dire aucun                                                                                                                                                                                                                                                                                                                                                          |
| `biomeSize`               | entier  | `4`       | Taille des biomes en étapes de zoom, 4 normalement et 6 pour les grands biomes                                                                                                                                                                                                                                                                                                                                                        |
| `riverSize`               | entier  | `4`       | Taille des rivières en étapes de zoom                                                                                                                                                                                                                                                                                                                                                                                                 |
| `dirtSize`                | entier  | `33`      | Terre : taille du filon en blocs                                                                                                                                                                                                                                                                                                                                                                                                      |
| `dirtCount`               | entier  | `10`      | Terre : filons par chunk                                                                                                                                                                                                                                                                                                                                                                                                              |
| `dirtMinHeight`           | entier  | `0`       | Terre : hauteur Y minimale                                                                                                                                                                                                                                                                                                                                                                                                            |
| `dirtMaxHeight`           | entier  | `256`     | Terre : hauteur Y maximale                                                                                                                                                                                                                                                                                                                                                                                                            |
| `gravelSize`              | entier  | `33`      | Gravier : taille du filon en blocs                                                                                                                                                                                                                                                                                                                                                                                                    |
| `gravelCount`             | entier  | `8`       | Gravier : filons par chunk                                                                                                                                                                                                                                                                                                                                                                                                            |
| `gravelMinHeight`         | entier  | `0`       | Gravier : hauteur Y minimale                                                                                                                                                                                                                                                                                                                                                                                                          |
| `gravelMaxHeight`         | entier  | `256`     | Gravier : hauteur Y maximale                                                                                                                                                                                                                                                                                                                                                                                                          |
| `graniteSize`             | entier  | `33`      | Granit : taille du filon en blocs                                                                                                                                                                                                                                                                                                                                                                                                     |
| `graniteCount`            | entier  | `10`      | Granit : filons par chunk                                                                                                                                                                                                                                                                                                                                                                                                             |
| `graniteMinHeight`        | entier  | `0`       | Granit : hauteur Y minimale                                                                                                                                                                                                                                                                                                                                                                                                           |
| `graniteMaxHeight`        | entier  | `80`      | Granit : hauteur Y maximale                                                                                                                                                                                                                                                                                                                                                                                                           |
| `dioriteSize`             | entier  | `33`      | Diorite : taille du filon en blocs                                                                                                                                                                                                                                                                                                                                                                                                    |
| `dioriteCount`            | entier  | `10`      | Diorite : filons par chunk                                                                                                                                                                                                                                                                                                                                                                                                            |
| `dioriteMinHeight`        | entier  | `0`       | Diorite : hauteur Y minimale                                                                                                                                                                                                                                                                                                                                                                                                          |
| `dioriteMaxHeight`        | entier  | `80`      | Diorite : hauteur Y maximale                                                                                                                                                                                                                                                                                                                                                                                                          |
| `andesiteSize`            | entier  | `33`      | Andésite : taille du filon en blocs                                                                                                                                                                                                                                                                                                                                                                                                   |
| `andesiteCount`           | entier  | `10`      | Andésite : filons par chunk                                                                                                                                                                                                                                                                                                                                                                                                           |
| `andesiteMinHeight`       | entier  | `0`       | Andésite : hauteur Y minimale                                                                                                                                                                                                                                                                                                                                                                                                         |
| `andesiteMaxHeight`       | entier  | `80`      | Andésite : hauteur Y maximale                                                                                                                                                                                                                                                                                                                                                                                                         |
| `coalSize`                | entier  | `17`      | Charbon : taille du filon en blocs                                                                                                                                                                                                                                                                                                                                                                                                    |
| `coalCount`               | entier  | `20`      | Charbon : filons par chunk                                                                                                                                                                                                                                                                                                                                                                                                            |
| `coalMinHeight`           | entier  | `0`       | Charbon : hauteur Y minimale                                                                                                                                                                                                                                                                                                                                                                                                          |
| `coalMaxHeight`           | entier  | `128`     | Charbon : hauteur Y maximale                                                                                                                                                                                                                                                                                                                                                                                                          |
| `ironSize`                | entier  | `9`       | Fer : taille du filon en blocs                                                                                                                                                                                                                                                                                                                                                                                                        |
| `ironCount`               | entier  | `20`      | Fer : filons par chunk                                                                                                                                                                                                                                                                                                                                                                                                                |
| `ironMinHeight`           | entier  | `0`       | Fer : hauteur Y minimale                                                                                                                                                                                                                                                                                                                                                                                                              |
| `ironMaxHeight`           | entier  | `64`      | Fer : hauteur Y maximale                                                                                                                                                                                                                                                                                                                                                                                                              |
| `goldSize`                | entier  | `9`       | Or : taille du filon en blocs                                                                                                                                                                                                                                                                                                                                                                                                         |
| `goldCount`               | entier  | `2`       | Or : filons par chunk                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `goldMinHeight`           | entier  | `0`       | Or : hauteur Y minimale                                                                                                                                                                                                                                                                                                                                                                                                               |
| `goldMaxHeight`           | entier  | `32`      | Or : hauteur Y maximale                                                                                                                                                                                                                                                                                                                                                                                                               |
| `redstoneSize`            | entier  | `8`       | Redstone : taille du filon en blocs                                                                                                                                                                                                                                                                                                                                                                                                   |
| `redstoneCount`           | entier  | `8`       | Redstone : filons par chunk                                                                                                                                                                                                                                                                                                                                                                                                           |
| `redstoneMinHeight`       | entier  | `0`       | Redstone : hauteur Y minimale                                                                                                                                                                                                                                                                                                                                                                                                         |
| `redstoneMaxHeight`       | entier  | `16`      | Redstone : hauteur Y maximale                                                                                                                                                                                                                                                                                                                                                                                                         |
| `diamondSize`             | entier  | `8`       | Diamant : taille du filon en blocs                                                                                                                                                                                                                                                                                                                                                                                                    |
| `diamondCount`            | entier  | `1`       | Diamant : filons par chunk                                                                                                                                                                                                                                                                                                                                                                                                            |
| `diamondMinHeight`        | entier  | `0`       | Diamant : hauteur Y minimale                                                                                                                                                                                                                                                                                                                                                                                                          |
| `diamondMaxHeight`        | entier  | `16`      | Diamant : hauteur Y maximale                                                                                                                                                                                                                                                                                                                                                                                                          |
| `lapisSize`               | entier  | `7`       | Lapis-lazuli : taille du filon en blocs                                                                                                                                                                                                                                                                                                                                                                                               |
| `lapisCount`              | entier  | `1`       | Lapis-lazuli : filons par chunk                                                                                                                                                                                                                                                                                                                                                                                                       |
| `lapisCenterHeight`       | entier  | `16`      | La hauteur Y autour de laquelle les filons de lapis-lazuli sont centrés                                                                                                                                                                                                                                                                                                                                                               |
| `lapisSpread`             | entier  | `16`      | Dispersion des filons de lapis-lazuli au-dessus et en dessous du centre                                                                                                                                                                                                                                                                                                                                                               |

### Serveur

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldGameMode": "creative",
    "worldDifficulty": ["normal", "-1=hard"],
    "worldLanCommands": false,
    "worldForceGameMode": true,
    "worldPvp": false,
    "worldFlight": true,
    "worldSpawnProtection": 0,
    "worldNether": false,
    "worldCommandBlocks": true,
    "worldIdleTimeout": 30,
    "worldMotd": "Ruby World",
    "worldMaxSize": 10000,
    "worldStructures": true,
    "worldSpawnMonsters": true,
    "worldSpawnAnimals": true,
    "worldSpawnNpcs": false,
    "worldViewDistance": 12,
    "worldBuildHeight": 256
  }
}
```

`control.server` décide de ce groupe : les lignes de `server.properties` qu'un pack peut régler, avec le mode de jeu, la difficulté et les commandes sur un monde ouvert au LAN. Sur un serveur dédié, chaque valeur qu'un pack définit ici est écrite dans `server.properties` au démarrage du serveur, si bien que le fichier indique ce qui est en vigueur, et celles que le serveur a déjà lues sont aussi appliquées à celui-ci. Un monde solo prend ce qu'a un serveur intégré, comme l'indique chaque ligne. Vide, ou `-1` pour un nombre, laisse la valeur propre au serveur, et avec `control.server` sur `off`, chaque ligne reste telle que le serveur l'a.

| Réglage                | Type                                                           | Défaut | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ---------------------- | -------------------------------------------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldGameMode`        | `survival`, `hardcore`, `creative`, `adventure` ou `spectator` | vide   | Le mode dans lequel chaque nouveau monde démarre, appliqué à la création seulement en solo. Un serveur dédié remet chaque monde dans le mode de son `server.properties` à chaque démarrage, si bien que le mode du pack y est écrit dans `server.properties` (`gamemode` et `hardcore`) avant le chargement des mondes. `hardcore` est survie plus l'indicateur hardcore de la sauvegarde, et `creative` active aussi les triches |
| `worldLanCommands`     | booléen                                                        | `true` | `true` : un joueur qui ouvre un monde solo au réseau local peut activer les commandes pour tous ceux qui le rejoignent. `false` : grise le bouton Autoriser les triches de l'écran Ouvrir au réseau local et le maintient désactivé, et le monde est ouvert sans commandes quelle que soit la façon dont on le demande, `/publish` compris                                                                                        |
| `worldDifficulty`      | liste                                                          | aucun  | Verrouille la difficulté sur `peaceful`, `easy`, `normal` ou `hard`. Une difficulté seule couvre toutes les dimensions, et une ligne `dimension=difficulté` la surcharge pour celle-là. Un serveur dédié écrit la difficulté de l'Overworld dans `server.properties` sous `difficulty`                                                                                                                                            |
| `worldForceGameMode`   | booléen                                                        | vide   | `true` : un joueur qui se connecte est remis dans le mode de jeu du serveur à chaque fois, la ligne `force-gamemode`. Un monde solo ouvert au LAN la prend aussi. `false` : un joueur qui se connecte n'est pas remis dans le mode de jeu du serveur                                                                                                                                                                              |
| `worldPvp`             | booléen                                                        | vide   | `true` : les joueurs peuvent se blesser entre eux, la ligne `pvp`. Un monde solo la prend en compte aussi. `false` : ils ne le peuvent pas                                                                                                                                                                                                                                                                                        |
| `worldFlight`          | booléen                                                        | vide   | `true` : un joueur qui vole en survie est laissé tranquille au lieu d'être expulsé, la ligne `allow-flight`. Un monde solo la prend aussi. `false` : un joueur qui vole en survie est expulsé                                                                                                                                                                                                                                     |
| `worldSpawnProtection` | entier, -1 ou plus                                             | `-1`   | Le nombre de blocs autour du point d'apparition dans lesquels seuls les opérateurs peuvent construire, la ligne `spawn-protection`, 0 pour aucun. Seul un serveur dédié protège son point d'apparition                                                                                                                                                                                                                            |
| `worldNether`          | booléen                                                        | vide   | `true` : le Nether est accessible, la ligne `allow-nether`. `false` : le ferme aussi dans un monde solo                                                                                                                                                                                                                                                                                                                           |
| `worldCommandBlocks`   | booléen                                                        | vide   | `true` : les blocs de commande s'exécutent, la ligne `enable-command-block`. Un monde solo les exécute déjà, `false` : ils sont désactivés, y compris dans un monde solo                                                                                                                                                                                                                                                          |
| `worldIdleTimeout`     | entier, -1 ou plus                                             | `-1`   | Combien de minutes un joueur peut rester inactif avant d'être expulsé, la ligne `player-idle-timeout`, 0 pour jamais. Un monde solo la prend aussi                                                                                                                                                                                                                                                                                |
| `worldMotd`            | texte                                                          | vide   | La ligne affichée sous le nom du serveur dans la liste des serveurs, la ligne `motd`. Un monde solo ouvert au LAN l'affiche à la place du propriétaire et du nom du monde                                                                                                                                                                                                                                                         |
| `worldMaxSize`         | entier, -1 à 29999984                                          | `-1`   | La distance maximale, en blocs depuis le centre, jusqu'où une bordure de monde peut s'étendre, la ligne `max-world-size`. Un monde solo la prend aussi                                                                                                                                                                                                                                                                            |
| `worldStructures`      | booléen                                                        | vide   | `true` : un nouveau monde génère des structures, la ligne `generate-structures` et le choix Générer des structures de l'écran du monde. Appliqué à un monde uniquement lors de sa création. `false` : un nouveau monde ne génère aucune structure                                                                                                                                                                                 |
| `worldSpawnMonsters`   | booléen                                                        | vide   | `true` : les monstres hostiles apparaissent, la ligne `spawn-monsters`. `false` : les arrête aussi dans un monde solo                                                                                                                                                                                                                                                                                                             |
| `worldSpawnAnimals`    | booléen                                                        | vide   | `true` : les animaux apparaissent, la ligne `spawn-animals`. `false` : les arrête aussi dans un monde solo                                                                                                                                                                                                                                                                                                                        |
| `worldSpawnNpcs`       | booléen                                                        | vide   | `true` : les villageois apparaissent, la ligne `spawn-npcs`. `false` : les arrête aussi dans un monde solo                                                                                                                                                                                                                                                                                                                        |
| `worldViewDistance`    | entier, -1 à 32                                                | `-1`   | Jusqu'à combien de chunks un serveur dédié envoie le monde à chaque joueur, la ligne `view-distance`. Un monde solo suit la distance d'affichage à la place                                                                                                                                                                                                                                                                       |
| `worldBuildHeight`     | entier, -1 à 256                                               | `-1`   | Le y le plus élevé auquel un bloc peut être placé, la ligne `max-build-height`, arrondi à un multiple de 16 entre 64 et 256. Un monde solo la prend aussi                                                                                                                                                                                                                                                                         |

**`worldGameMode`** (groupe `server`) : `survival`, `hardcore`, `creative`, `adventure` ou `spectator`. Appliqué à la création du monde seulement ; les mondes existants ne sont pas touchés, et un changement de mode ultérieur est laissé tranquille. `hardcore` est survie plus l'indicateur hardcore vanilla de toute la sauvegarde ; `creative` active aussi les triches, comme le ferait la case à cocher de l'écran de création. L'écran de création s'ouvre avec le mode (et la graine du pack) présélectionnés ; un joueur peut le changer là, mais le pack le remet en place à la création. `adventure` et `spectator` ne sont pas proposés sur cet écran et sont appliqués au moment où le monde est créé.

**`worldLanCommands`** (groupe `server`) : `true` (par défaut) laisse l'écran Ouvrir au LAN tel que vanilla l'a. `false` grise son bouton Autoriser les triches et le maintient désactivé, si bien qu'un joueur qui ouvre le monde au LAN ne peut pas donner les commandes à tous ceux qui le rejoignent. Le monde est aussi ouvert sans commandes côté serveur, quoi qui les demande, `/publish` compris. Cela ne régit que l'ouverture au LAN ; un serveur dédié n'est pas concerné.

**`worldDifficulty`** (groupe `server`) : `peaceful`, `easy`, `normal` ou `hard`. Une valeur seule couvre toutes les dimensions ; des lignes `dimension=difficulté` (`-1=hard`) surchargent dimension par dimension. Le verrou tient face au menu pause. Vide (par défaut), la difficulté est laissée au joueur.

### Journalisation

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "logBlockedOres": true,
    "logBlockedBiomes": true,
    "logBlockedGenerators": true,
    "logBlockedRecipes": true,
    "logBlockReplacements": true
  }
}
```

| Réglage                | Type    | Défaut | Rôle                                                                                                                                                |
| ---------------------- | ------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `logBlockedOres`       | booléen | `true` | `true` : journalise la première fois que chaque mod et chaque type de minerai est refoulé. `false` : rien n'est journalisé                          |
| `logBlockedBiomes`     | booléen | `true` | `true` : journalise un décompte par mod des biomes bloqués. `false` : rien n'est journalisé                                                         |
| `logBlockedGenerators` | booléen | `true` | `true` : consigne la première fois que chaque mod et générateur est bloqué. `false` : rien n'est consigné                                           |
| `logBlockedRecipes`    | booléen | `true` | `true` : journalise un décompte par mod de ce qui a été bloqué. `false` : rien n'est journalisé                                                     |
| `logBlockReplacements` | booléen | `true` | `true` : journalise la première fois que chaque remplacement est effectué, et un total quand un monde est rattrapé. `false` : rien n'est journalisé |

`logBlockedOres`, `logBlockedBiomes`, `logBlockedRecipes` et `logBlockReplacements` journalisent chacun la première fois que quelque chose est refusé, de sorte que vous voyez ce qu'une règle de blocage a réellement attrapé plutôt que de deviner d'après ce qui manque. C'est la première chose à activer quand une règle semble ne rien faire, ou en faire trop.

Les opérateurs sont prévenus dans le chat quand un pack consigne des erreurs. La configuration du mod peut aussi les prévenir des avertissements :

| Option            | Catégorie | Défaut  | Rôle                                                                                                                                                                                                           |
| ----------------- | --------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tellOpsWarnings` | `packs`   | `false` | `true` : les opérateurs sont aussi prévenus, une fois, des packs qui ont consigné des avertissements, à leur connexion ou dès que l'avertissement est consigné. `false` : ils ne sont prévenus que des erreurs |

### Recettes

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockRecipes": true,
    "recipeWhitelist": ["minecraft", "mypack"],
    "blockedRecipeMods": ["tconstruct"],
    "blockFurnaceRecipes": true,
    "furnaceWhitelist": ["minecraft", "mypack"],
    "blockedFurnaceMods": ["tconstruct"],
    "recipeMatch": "recipe"
  }
}
```

| Réglage               | Type                         | Défaut      | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| --------------------- | ---------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockRecipes`        | booléen                      | `false`     | `true` : supprime toutes les recettes d'artisanat sauf celles des mods de `recipeWhitelist`. La liste blanche ne contient que `minecraft` par défaut, donc les recettes vanilla restent et celles de tous les autres mods disparaissent ; listez le namespace de votre propre pack pour conserver ses recettes. Les ajouts de CraftTweaker et de GroovyScript survivent toujours. `false` : les recettes d'artisanat restent telles quelles |
| `recipeWhitelist`     | liste d'ids de mods          | `minecraft` | Les mods dont les recettes d'artisanat survivent                                                                                                                                                                                                                                                                                                                                                                                            |
| `blockedRecipeMods`   | liste d'ids de mods          | aucun       | Les mods dont les recettes d'artisanat sont purement supprimées, quoi qu'en dise la liste blanche                                                                                                                                                                                                                                                                                                                                           |
| `blockFurnaceRecipes` | booléen                      | `false`     | `true` : même chose pour les recettes de four, le mod étant lu d'après l'objet produit. `false` : aucune recette de four n'est supprimée                                                                                                                                                                                                                                                                                                    |
| `furnaceWhitelist`    | liste d'ids de mods          | `minecraft` | Les mods dont les recettes de fourneau survivent                                                                                                                                                                                                                                                                                                                                                                                            |
| `blockedFurnaceMods`  | liste d'ids de mods          | aucun       | Les mods dont les recettes de fourneau sont purement supprimées                                                                                                                                                                                                                                                                                                                                                                             |
| `recipeMatch`         | `recipe`, `output` ou `both` | `recipe`    | D'où l'identifiant du mod est lu quand les recettes d'artisanat sont bloquées : le nom propre de la recette, l'objet qu'elle produit, ou l'un ou l'autre, ce qui bloque quand l'un des deux correspond et épargne quand l'un des deux est sur liste blanche                                                                                                                                                                                 |

`blockRecipes` et `blockFurnaceRecipes` suppriment tout sauf les mods de leurs listes blanches. Les deux listes blanches ne contiennent que `minecraft` par défaut, donc les recettes vanilla restent et celles de tous les autres mods disparaissent ; listez le namespace de votre propre pack pour conserver ses recettes. Les ajouts de CraftTweaker et de GroovyScript survivent toujours, quoi qu'en dise la liste blanche. Les listes blanches sont `recipeWhitelist` et `furnaceWhitelist` ; `blockedRecipeMods` et `blockedFurnaceMods` vont dans l'autre sens et suppriment les recettes d'un mod nommé quoi qu'en dise la liste blanche. `recipeMatch` décide d'où l'identifiant du mod est lu quand les recettes d'artisanat sont bloquées : `recipe`, la valeur par défaut, utilise le nom propre de la recette, `output` utilise l'objet qu'elle produit, et `both` bloque quand l'un des deux correspond et épargne quand l'un des deux est sur liste blanche.

#### Rechargement des recettes

*ce que fait chaque groupe*

Les recettes sont normalement lues une fois, au démarrage. Un réglage de la configuration du mod permet à `/rdplserver reload` de les relire :

| Option    | Catégorie | Défaut  | Rôle                                                                                                                                                                                                                                                                         |
| --------- | --------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `recipes` | `reload`  | `false` | `true` : `/rdplserver reload` relance aussi les changements de recettes d'artisanat, de fours et de dictionnaire de minerais. Les recettes ajoutées par un autre mod ou un script ne sont pas touchées. `false` : un redémarrage est nécessaire pour l'un de ces changements |

Un fichier qui remplace une recette entière demande encore un redémarrage, et le journal le nomme. Les joueurs doivent se reconnecter pour voir les recettes modifiées dans le livre de recettes et dans JEI.

Quelques autres choses attendent aussi un redémarrage : un type d'entité avec un `kind`, et une définition de bloc ou d'objet avec un `container`. Le journal nomme chacune qui a été ajoutée, modifiée ou supprimée. Les générateurs se relancent juste après l'analyse des packs, et les joueurs d'un serveur qui ont le mod actualisent eux-mêmes leur côté. Avec `vanillaClients` activé, ils ne le font pas.

---

[Sommaire](../../HOWTO.md#français) · [← Précédent](09-control-1.md) · [Suivant →](10-other-mods.md)
