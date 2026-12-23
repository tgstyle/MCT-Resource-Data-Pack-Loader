[Sommaire](../../HOWTO.md#français) · [← Précédent](05-creatures-and-hazards-1.md) · [Suivant →](06-the-world-1.md)

## Ordres de travail

*créatures et dangers*

`<namespace>/orders/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers s'additionnent. Un fichier contient une liste `orders` et, à côté, trois réglages pour tout le pack ; le premier fichier qui en fixe un le décide.

Un ordre est un travail que les variantes d'entité nommées comme ses preneurs font pour un joueur : elles extraient les blocs qu'il nomme dans sa zone, ou rapportent ses objets depuis d'autres coffres, et déposent ce qu'elles obtiennent dans son coffre. Chaque façon d'en ouvrir un fonctionne depuis un client vanilla :

- **Un panneau.** Posez un panneau sur un coffre ou à côté, et écrivez le mot `sign` de l'ordre sur sa première ligne. L'ordre s'ouvre à ce coffre, et la deuxième ligne du panneau indique combien d'objets manquent encore. Casser le panneau, ou le coffre, l'annule.
- **Un outil.** Faites un clic droit sur un travailleur, sans vous accroupir, avec un outil du type `tool` de l'ordre. Le travailleur prend l'outil, celui qu'il tenait vous revient, et il exécute l'ordre au coffre le plus proche dans sa zone.
- **Un coffre de réserve.** Renommez un coffre en `stockName` dans une enclume et posez-le. Chaque objet de sa première rangée est maintenu à une pile complète : les travailleurs le rapportent d'autres coffres dans la zone du premier ordre `haul` du pack, avec les preneurs, la priorité et la zone de cet ordre.
- **Une parcelle de village.** Une parcelle qui indique un `orderSign` dresse elle-même le panneau. Le coffre doit se trouver juste sous le panneau ou à côté, et le modèle de la parcelle doit le contenir. Tout travailleur libre que les `takers` de l'ordre nomment (un travailleur qu'aucun joueur n'a engagé et qui n'est dans aucune équipe) peut l'exécuter, et l'ordre fait apparaître des travailleurs libres comme n'importe quel ordre. Il ne verse ni points, ni butin, ni fonction, car aucun joueur ne l'a ouvert ; donnez-lui `standing` pour le garder ouvert. Un panneau dont le mot ne correspond à aucun ordre consigne une erreur au chargement de son chunk. Sur une parcelle de carte de structures tournée, le panneau se place par rapport à l'emprise de toute la carte ; avec une pièce plus petite que sa cellule, il est donc décalé de la taille de la cellule moins la largeur de la pièce.

```json
{
  "stockName": "Stock",
  "hire": "minecraft:emerald",
  "spawnCap": 1,
  "orders": [
    {
      "job": "mine",
      "blocks": "oreIron",
      "sign": "Mine",
      "tool": "pickaxe",
      "areaByTier": [8, 16, 24, 32],
      "limit": 64,
      "workers": 2,
      "priority": 1,
      "speed": 1.5,
      "wins": "mypack:ore_done",
      "points": 5,
      "loot": "mypack:miner_reward",
      "takers": ["mypack:miner", "team:Red", "tag:digger"]
    },
    {
      "job": "farm",
      "blocks": "cropWheat",
      "sign": "Farm",
      "tool": "hoe",
      "standing": 64,
      "area": 12,
      "takers": ["mypack:farmer"]
    },
    {
      "job": "haul",
      "blocks": "logWood",
      "sign": "Haul",
      "deliver": "chest",
      "takers": ["mypack:porter"]
    }
  ]
}
```

Deux ordres de plus. Le premier garde ses travailleurs hors des terrains que le joueur qui l'a ouvert n'a pas le droit de creuser. Le second ne s'ouvre que pour les joueurs qui ont obtenu un progrès et font partie d'une équipe, et seulement en hiver et dans l'Overworld. Un joueur qui ne remplit pas ces conditions voit « Vous ne pouvez pas encore ouvrir cet ordre » et l'ordre reste fermé.

```json
{
  "orders": [
    {
      "job": "mine",
      "blocks": "oreIron",
      "sign": "Mine",
      "tool": "pickaxe",
      "claims": "owner",
      "takers": ["mypack:miner"]
    },
    {
      "job": "gather",
      "blocks": "logWood",
      "sign": "Chop",
      "advancement": "mypack:foresters_guild",
      "anyTeam": true,
      "seasons": ["winter"],
      "dimensions": ["0"],
      "takers": ["mypack:logger"]
    }
  ]
}
```

Réglages à côté de `orders` :

| Clé         | Requis | Valeur      | Défaut  | Rôle                                                                                                                                                                                                                                               |
| ----------- | ------ | ----------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `stockName` | non    | texte       | `Stock` | Le nom qui fait d'un coffre posé un coffre de réserve, sans tenir compte de la casse. Vide désactive les coffres de réserve                                                                                                                        |
| `hire`      | non    | nom d'objet | aucun   | Engage un travailleur libre : faites un clic droit dessus avec cet objet, sans vous accroupir : il vous appartient et l'objet est consommé. Un travailleur libre n'appartient à aucun joueur ni aucune équipe. Métadonnées comme `minecraft:dye:4` |
| `spawnCap`  | non    | entier      | `1`     | Combien de travailleurs un ordre peut faire apparaître à son coffre quand aucun ne vient. `0` n'en fait apparaître aucun                                                                                                                           |

Clés d'un ordre :

```json
{
  "job": "gather",
  "blocks": "oreIron",
  "wins": {
    "runs": "mypack:ore_done",
    "scriptFile": "scripts/ore_done.js",
    "args": { "bonus": 2 },
    "include": [ "scripts/lib/common.js" ]
  }
}
```

| Clé                                                                                                         | Requis                | Valeur                             | Défaut   | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ----------------------------------------------------------------------------------------------------------- | --------------------- | ---------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `job`                                                                                                       | oui                   | `gather`, `mine`, `farm` ou `haul` |          | `gather` et `mine` extraient les blocs que nomme `blocks`, comme bloc lui-même ou comme ce qu'il lâche, dès qu'une face donne sur l'air ou sur un bloc qui n'est pas un cube plein. `farm` récolte les cultures mûres et replante chacune avec ses propres graines. `haul` porte les objets que nomme `blocks` depuis d'autres coffres et conteneurs jusqu'au coffre de l'ordre                                                                                  |
| `blocks`                                                                                                    | oui, sauf pour `farm` | nom du dictionnaire des minerais   | aucun    | Ce que veut l'ordre, comme `oreIron`, `logWood` ou `cropWheat`, sans tenir compte de la casse. Sur un ordre `farm`, il limite la récolte aux cultures qui le lâchent                                                                                                                                                                                                                                                                                             |
| `area`                                                                                                      | non                   | entier                             | `16`     | Jusqu'où le travail s'étend depuis le coffre, en blocs le long de chaque axe                                                                                                                                                                                                                                                                                                                                                                                     |
| `areaByTier`                                                                                                | non                   | liste d'entiers                    | aucun    | La portée selon le niveau de récolte de l'outil du travailleur : la première entrée sans outil ou au niveau 0, puis une entrée par niveau, et la dernière pour tout niveau au-delà de la fin. Remplace `area`                                                                                                                                                                                                                                                    |
| `deliver`                                                                                                   | non                   | `chest` ou `self`                  | `chest`  | `chest` porte ce qui est récolté au coffre de l'ordre. `self` le garde dans le stockage du travailleur, et l'ordre le compte à la récolte                                                                                                                                                                                                                                                                                                                        |
| `limit`                                                                                                     | non                   | entier                             | `64`     | Combien d'objets l'ordre veut avant de se fermer                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `standing`                                                                                                  | non                   | entier                             | `0`      | Au-dessus de `0`, l'ordre ne se ferme jamais : il garde autant de ses objets dans le coffre et travaille dès qu'il y en a moins. `limit` n'est alors pas lu                                                                                                                                                                                                                                                                                                      |
| `wins`                                                                                                      | non                   | id de fonction ou objet            | aucun    | S'exécute en tant que chaque joueur récompensé quand l'ordre est rempli : le joueur qui l'a ouvert, ou chaque membre connecté de l'équipe pour laquelle il a été ouvert. Accepte un id de fonction ou la forme objet ci-dessus, voir Scripts dans toute définition dans le chapitre Contrôle                                                                                                                                                                     |
| `points`                                                                                                    | non                   | entier                             | `0`      | Points crédités à chaque joueur récompensé quand l'ordre est rempli, dans chaque objectif où `points.order` est à `true`. Un ordre qui n'est jamais rempli ne rapporte rien                                                                                                                                                                                                                                                                                      |
| `loot`                                                                                                      | non                   | table de butin                     | aucun    | Une table de butin tirée une fois pour chaque joueur récompensé quand l'ordre est rempli. Les objets vont dans son inventaire, ou tombent à ses pieds s'il est plein                                                                                                                                                                                                                                                                                             |
| `workers`                                                                                                   | non                   | entier                             | `1`      | Le nombre maximal de travailleurs sur l'ordre en même temps                                                                                                                                                                                                                                                                                                                                                                                                      |
| `priority`                                                                                                  | non                   | entier                             | `0`      | Un travailleur inactif prend d'abord l'ordre ouvert de plus haute priorité, puis le plus proche                                                                                                                                                                                                                                                                                                                                                                  |
| `takers`                                                                                                    | oui                   | liste                              |          | Qui peut l'exécuter : un nom de variante, `team:<team>` pour tout membre d'une équipe du tableau des scores, ou `tag:<tag>` pour toute entité portant ce tag                                                                                                                                                                                                                                                                                                     |
| `sign`                                                                                                      | non                   | texte                              | aucun    | Le mot sur la première ligne d'un panneau qui ouvre l'ordre, sans tenir compte de la casse                                                                                                                                                                                                                                                                                                                                                                       |
| `speed`                                                                                                     | non                   | nombre                             | `1`      | Multiplie la vitesse d'extraction du travailleur. `2` extrait deux fois plus vite qu'un joueur avec le même outil                                                                                                                                                                                                                                                                                                                                                |
| `claims`                                                                                                    | non                   | `ignore` ou `owner`                | `ignore` | `owner` fait ignorer aux travailleurs chaque bloc ou coffre que le joueur qui a ouvert l'ordre n'a pas le droit de casser : à l'intérieur d'un claim dont ce joueur n'est pas membre, ou là où la règle `break` d'une zone refuse le bloc. Un claim dont l'ouvreur est hors ligne compte comme fermé, et un ordre ouvert par une parcelle de village n'a pas d'ouvreur, donc il ignore chaque bloc protégé. `ignore` fonctionne partout où se trouvent les blocs |
| `advancement`                                                                                               | non                   | nom de progrès                     | aucun    | Un joueur n'ouvre l'ordre (panneau, outil ou coffre de stock) qu'une fois qu'il possède ce progrès                                                                                                                                                                                                                                                                                                                                                               |
| `team`, `objective` et `scoreAtLeast`, `dietAtLeast` et `dietCount`, `tag`, `notTeam`, `anyTeam`, `scoreOf` | non                   | comme pour un verrou de recette    | aucun    | La situation que doit avoir le joueur qui ouvre l'ordre, vérifiée comme pour un verrou de recette                                                                                                                                                                                                                                                                                                                                                                |
| `gate`                                                                                                      | non                   | clé de porte                       | aucun    | Le joueur qui ouvre l'ordre doit avoir débloqué cette porte                                                                                                                                                                                                                                                                                                                                                                                                      |
| `data`                                                                                                      | non                   | vérifications de données           | aucun    | Données du joueur que doit remplir le joueur qui ouvre l'ordre, écrites comme le `data` d'une porte d'apparition                                                                                                                                                                                                                                                                                                                                                 |
| `seasons` et `dimensions`                                                                                   | non                   | listes                             | aucun    | L'ordre ne s'ouvre que dans ces saisons et dans ces dimensions                                                                                                                                                                                                                                                                                                                                                                                                   |
| `tool`                                                                                                      | non                   | type d'outil                       | aucun    | Le type d'outil, comme `pickaxe`, `axe`, `shovel` ou `hoe`, qui donne cet ordre à un travailleur par clic droit. Un travailleur dont l'outil ne peut pas récolter un bloc retourne au coffre en chercher un de ce type                                                                                                                                                                                                                                           |

**Comment travaille un travailleur.** Une variante que nomme un preneur, ou toute variante dès qu'un preneur est une équipe ou un tag, cherche du travail une fois par seconde quand elle est inactive. Elle prend le meilleur ordre ouvert dont le coffre se trouve dans sa zone plus 32 blocs, le tient par un bail qui expire quand elle cesse de travailler, et garde ce bail à la sauvegarde et au rechargement. L'extraction prend autant de temps que pour un joueur tenant l'outil du travailleur, Efficacité comprise, et Fortune compte pour ce qui tombe ; Toucher de soie non. Ce qu'elle extrait va dans ses objets de `storage` quand la variante en a, sinon dans sa main secondaire, jamais au sol. Quand elle ne peut plus rien porter, elle va au coffre et y dépose tout. Chaque bloc use l'outil, et un travailleur dont l'outil se casse retourne au coffre en chercher un autre du même type, ou se repose une minute s'il n'y en a pas. À sa mort, un travailleur lâche son outil et ce qu'il a en main, et son stockage se vide une fois, comme le stockage le fait toujours. `mobGriefing` ne l'arrête pas, puisqu'un joueur a demandé le travail.

**Qui travaille pour qui.** Quand le joueur qui ouvre un ordre est dans une équipe du tableau des scores, seuls les travailleurs de cette équipe le prennent. Sinon l'ordre appartient à ce joueur, et un travailleur appartient au premier joueur qui lui donne un travail, par un outil, par `hire` ou en prenant un ordre de ce joueur ; ensuite il n'exécute que les ordres de ce joueur. Un travailleur libre engagé, ou à qui un joueur d'une équipe donne un outil, rejoint cette équipe.

**Apparition au coffre.** Un ordre resté dix secondes sans travailleur fait apparaître l'un de ses preneurs variantes à côté de son coffre, jusqu'à `spawnCap` pour cet ordre. Le travailleur apparu appartient à l'équipe ou au joueur de l'ordre.

## Expositions

*créatures et dangers*

`<namespace>/exposures/*.json`

Le chemin du fichier est le nom du danger, et son message de mort provient de la clé de langue `death.attack.rdpl.<file name>`.

Un danger défini par le pack : des blocs, des objets, des dimensions, des biomes, des structures, des régions de grottes et des hauteurs nommés exposent les joueurs qui se tiennent près de ces blocs, qui portent ces objets ou qui séjournent dans ces dimensions, par niveaux, chaque niveau appliquant des effets et des dégâts périodiques. Un danger peut aussi être contracté auprès de mobs et de joueurs proches, ou tomber avec la pluie ([Contagion et météo](#contagion-et-météo)). Un fichier définit un danger ; plusieurs coexistent. Les valeurs par défaut de chaque clé sont les nombres qu'utilise la radioactivité d'Immersive World.

```json
{
  "blocks": [ "mypack:nuclear_waste=2", "mypack:uranium_ore" ],
  "items": [ "mypack:nuclear_waste", "#oreUranium=2" ],
  "dimensions": [ "-1" ],
  "biomes": [ "minecraft:desert=2", "#SANDY" ],
  "structures": [ "Village", "mypack:ruin=2" ],
  "caveRegions": [ "mypack:glowcave=2" ],
  "heights": [ "-64:0=2", "200:=1" ],
  "seasons": [ "summer", "winter=2" ],
  "seasonDimension": "mypack:skylands",
  "immunity": "mypack:antirad",
  "immuneItems": [ "mypack:hazmat_helmet", "#itemHazmat" ],
  "immuneTeams": [ "scientists" ],
  "onClear": "mypack:rad/clear",
  "scanInterval": 20,
  "range": 10,
  "sourcesForNextLevel": 4,
  "skipsCreative": true,
  "levels": [
    { "effect": "mypack:radiation_1", "onEnter": "mypack:rad/low", "damage": 4.0, "damageInterval": 160,
      "effects": [ { "potion": "minecraft:nausea", "duration": 0, "amplifier": 0, "ambient": false, "showParticles": false },
                   { "potion": "minecraft:hunger" } ] },
    { "effect": "mypack:radiation_2", "onEnter": "mypack:rad/high", "damage": 8.0, "damageInterval": 120,
      "effects": [ { "potion": "minecraft:nausea", "amplifier": 1 }, { "potion": "minecraft:hunger", "amplifier": 1 } ] }
  ]
}
```

`onClear` et le `onEnter` de chaque niveau acceptent aussi la forme objet, montrée ici avec les deux :

```json
{
  "onClear": {
    "runs": "mypack:rad/clear",
    "scriptFile": "scripts/rad_clear.js",
    "args": { "sound": "mypack:geiger_off" }
  },
  "levels": [
    { "effect": "mypack:radiation_1", "onEnter": { "include": [ "scripts/lib/rad.js" ], "scriptFile": "scripts/rad_low.js" } }
  ]
}
```

| Clé                   | Requis        | Valeur                                        | Défaut          | Rôle                                                                                                                                                                                                                                                                                                                                      |
| --------------------- | ------------- | --------------------------------------------- | --------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`              | l'un des onze | liste de `block` ou `block=level`             |                 | Blocs qui exposent un joueur se tenant près d'eux. Sans niveau, c'est 1                                                                                                                                                                                                                                                                   |
| `items`               | l'un des onze | liste de `item` ou `item=level`               |                 | Objets qui exposent un joueur qui les porte en main ou les revêt, dans l'inventaire, la main gauche, les emplacements d'armure et les emplacements Baubles. Un nom peut aussi être `#ore`, `*` ou toute forme qu'un nom d'objet prend ailleurs                                                                                            |
| `dimensions`          | l'un des onze | liste de `dim` ou `dim=level`                 |                 | Identifiants de dimension ou `namespace:name` d'un fichier de dimension du pack qui exposent tout joueur s'y trouvant                                                                                                                                                                                                                     |
| `biomes`              | l'un des onze | liste de `biome` ou `biome=level`             |                 | Biomes qui exposent tout joueur s'y trouvant. `#` désigne un type BiomeDictionary                                                                                                                                                                                                                                                         |
| `environments`        | l'un des onze | liste de `environment` ou `environment=level` |                 | Environnements qui exposent tout joueur de la dimension tant qu'ils sont actifs, nommés comme le fichier de la dimension les nomme. `default` compte aussi. Sans niveau, c'est 1                                                                                                                                                          |
| `structures`          | l'un des onze | liste de `structure` ou `structure=level`     |                 | Structures qui exposent un joueur se trouvant à l'intérieur. Une structure du pack compte dans un rayon de `range` blocs                                                                                                                                                                                                                  |
| `caveRegions`         | l'un des onze | liste de `region` ou `region=level`           |                 | Régions de grottes qui exposent un joueur s'y trouvant. Un nom sans espace de noms prend celui de ce fichier                                                                                                                                                                                                                              |
| `heights`             | l'un des onze | liste de `from:to=level`                      |                 | Bandes de Y qui exposent un joueur s'y trouvant. Laissez un côté vide pour ne mettre aucune limite                                                                                                                                                                                                                                        |
| `seasons`             | l'un des onze | liste de `season` ou `season=level`           |                 | Saisons du cycle de saisons d'une dimension du pack qui exposent tout joueur tant qu'elles sont en vigueur, nommées comme `seasons.order` de la dimension les nomme. Sans niveau, c'est 1. Une dimension sans saisons ne correspond jamais                                                                                                |
| `seasonDimension`     | non           | identifiant de dimension ou `namespace:name`  | celle du joueur | La dimension dont le cycle des saisons lu par `seasons`. Omettez-la pour lire la dimension où se trouve le joueur                                                                                                                                                                                                                         |
| `levels`              | oui           | liste de niveaux                              |                 | L'échelle de gravité, la première entrée est le niveau 1. Un joueur reçoit le plus haut niveau qu'atteint une source                                                                                                                                                                                                                      |
| `immunity`            | non           | nom de potion                                 | aucun           | Un effet dont le porteur n'est pas du tout exposé                                                                                                                                                                                                                                                                                         |
| `immuneItems`         | non           | liste de noms d'objets                        | aucun           | Une entité qui porte ou tient l'un de ces objets (emplacements d'armure, les deux mains et les emplacements Baubles) n'est pas exposée du tout, comme avec `immunity`. Un nom peut aussi être `#ore` ou `*`. Indiquez une pièce par partie de tenue ; une seule pièce suffit. Un nom d'objet inconnu est consigné comme erreur et ignoré. |
| `immuneTeams`         | non           | liste de noms d'équipes du scoreboard         | aucun           | Les membres de ces équipes (fichiers d'équipes du pack ou `/scoreboard teams`) ne sont pas exposés. Un nom d'équipe inconnu ne correspond jamais.                                                                                                                                                                                         |
| `onClear`             | non           | id de fonction ou objet                       | aucun           | S'exécute en tant que joueur quand son niveau tombe à 0, y compris lorsqu'il passe en créatif. Accepte un id de fonction ou la forme objet montrée ci-dessus, voir Scripts dans toute définition dans le chapitre Contrôle.                                                                                                               |
| `scanInterval`        | non           | ticks                                         | `20`            | Fréquence de vérification de l'environnement et de l'inventaire                                                                                                                                                                                                                                                                           |
| `range`               | non           | blocs                                         | `10`            | Portée de l'exposition d'un bloc, sous forme de sphère                                                                                                                                                                                                                                                                                    |
| `sourcesForNextLevel` | non           | entier                                        | `0`             | Ce nombre de sources proches d'un même niveau le fait monter d'un niveau. `0` désactive cela                                                                                                                                                                                                                                              |
| `skipsCreative`       | non           | booléen                                       | `true`          | `true` : les joueurs en créatif et en spectateur sont épargnés. `false` : ils ne le sont pas                                                                                                                                                                                                                                              |

### Niveaux

*expositions*

Chaque niveau :

| Clé              | Requis | Valeur                  | Défaut | Rôle                                                                                                                                                                                                                                |
| ---------------- | ------ | ----------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `effect`         | oui    | nom de potion           |        | L'effet qui marque le niveau sur le joueur. Sa présence entraîne les dégâts, donc il doit être un effet que le pack définit pour cet usage                                                                                          |
| `damage`         | non    | demi-cœurs              | `0`    | Dégâts infligés tous les `damageInterval` ticks tant que le niveau tient. Ils ignorent l'armure                                                                                                                                     |
| `damageInterval` | non    | ticks                   | `160`  | Fréquence de ces dégâts                                                                                                                                                                                                             |
| `effects`        | non    | liste d'effets          | aucun  | Effets supplémentaires appliqués en même temps, de la même forme que ceux des types de potions. Sans `duration`, ils suivent la fenêtre d'analyse                                                                                   |
| `onEnter`        | non    | id de fonction ou objet | aucun  | S'exécute en tant que joueur à chaque changement vers ce niveau, à la hausse comme à la baisse. Accepte un id de fonction ou la forme objet montrée sous Expositions, voir Scripts dans toute définition dans le chapitre Contrôle. |

La première vérification après qu'un joueur a rejoint n'affiche aucune carte : un joueur trouvé au niveau 0 est laissé tranquille, donc `onClear` ne s'exécute pas, et un joueur trouvé au-dessus de 0 exécute le `onEnter` de ce niveau.

L'immunité prend trois formes, et chacune laisse le porteur non exposé : la potion `immunity`, l'un des `immuneItems` portés ou tenus, ou l'appartenance à l'une des `immuneTeams`. Un changement de niveau exécute le `onEnter` du nouveau niveau (un id de fonction ou la forme objet), ou `onClear` lorsque le niveau tombe à 0. Les fonctions s'exécutent au niveau de permission 2 avec @s pour joueur, après application de l'effet marqueur du niveau. La première vérification après la connexion fixe le niveau de départ sans déclencher, donc un joueur qui se connecte déjà exposé n'exécute rien tant que le niveau ne change pas, et une réapparition conserve le niveau. Ce même changement déclenche aussi le déclencheur de carte `exposure_level`.

Les effets du niveau durent un peu au-delà de l'analyse suivante, si bien qu'en s'éloignant on les laisse s'éteindre d'eux-mêmes. La mort par dégâts d'exposition lit son message dans `death.attack.rdpl.<file name>`, que fournissent les fichiers de langue du pack.

Une source qui s'applique aux pieds du joueur est vérifiée à chaque scan, elle prend donc fin dès que le joueur la quitte.

### Contagion et météo

*expositions*

Deux sources de plus, écrites dans le même fichier. Les porteurs et les sujets exposés transmettent le danger aux receveurs autour d'eux, et la pluie ou l'orage exposent les joueurs sur lesquels ils tombent.

```json
{
  "carriers": [ "minecraft:zombie_villager=2" ],
  "contagious": true,
  "catchers": [ "minecraft:player", "minecraft:villager" ],
  "contagionRange": 4,
  "contagionChance": 0.1,
  "contagionDuration": 1200,
  "weather": [ "rain", "thunder=2" ],
  "weatherDimensions": [ "0" ],
  "levels": [ { "effect": "mypack:sickness_1", "damage": 1.0 }, { "effect": "mypack:sickness_2", "damage": 2.0, "damageInterval": 80 } ]
}
```

| Clé                 | Requis        | Valeur                              | Défaut                | Rôle                                                                                                                                                             |
| ------------------- | ------------- | ----------------------------------- | --------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `carriers`          | l'un des onze | liste de `entity` ou `entity=level` |                       | Mobs, ou `minecraft:player`, qui transmettent toujours le danger à ce niveau. Sans niveau, c'est 1                                                               |
| `contagious`        | non           | booléen                             | `false`               | `true` : toute personne exposée transmet le danger au niveau qu'elle détient. `false` : l'exposition ne transmet rien                                            |
| `catchers`          | non           | liste de noms d'entités             | `minecraft:player`    | Qui peut le contracter. Un mob ne le contracte qu'auprès de porteurs et de sujets exposés, jamais auprès de blocs, d'objets ou de la météo                       |
| `contagionRange`    | non           | blocs                               | `4`                   | Portée d'un porteur ou d'un sujet exposé, sous forme de sphère                                                                                                   |
| `contagionChance`   | non           | `0` à `1`                           | `0.1`                 | La probabilité, à chaque analyse du porteur ou du sujet exposé, que chaque receveur à portée le contracte                                                        |
| `contagionDuration` | non           | ticks                               | `1200`                | Durée pendant laquelle un danger contracté conserve le niveau attrapé. Le contracter de nouveau remet le compteur à zéro                                         |
| `weather`           | l'un des onze | liste de `kind` ou `kind=level`     |                       | `rain` expose un joueur sur lequel tombe la pluie : ciel dégagé au-dessus de lui, dans un biome où il pleut. `thunder` compte pendant un orage                   |
| `weatherDimensions` | non           | liste de `dim`                      | toutes les dimensions | Identifiants de dimension ou `namespace:name` d'un fichier de dimension du pack où la météo expose                                                               |
| `inDimensions`      | non           | liste de `dim`                      | toutes les dimensions | Identifiants de dimension ou `namespace:name` d'un fichier de dimension du pack. Quand elle est définie, le fichier n'expose les joueurs que dans ces dimensions |

Un danger contracté compte comme une source de plus dans l'analyse, le plus haut niveau l'emportant comme pour toute autre, et `immunity` en protège aussi. Rien ne se propage tant que `contagionRange` et `contagionChance` ne sont pas supérieurs à `0` et que le fichier ne nomme pas `carriers` ou ne définit pas `contagious`, et les mobs ne sont examinés que lorsqu'un fichier le demande.

---

[Sommaire](../../HOWTO.md#français) · [← Précédent](05-creatures-and-hazards-1.md) · [Suivant →](06-the-world-1.md)
