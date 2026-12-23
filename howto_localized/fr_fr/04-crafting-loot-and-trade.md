[Sommaire](../../HOWTO.md#français) · [← Précédent](03-blocks-and-items-2.md) · [Suivant →](05-creatures-and-hazards-1.md)

# Artisanat, butin et commerce

## Blocs et objets désactivés

*artisanat, butin et commerce*

`<namespace>/disabled/*.json`

Le nom du fichier est à vous de choisir, seul le dossier est lu, et plusieurs fichiers se cumulent.

Retire des blocs et des objets du jeu sans les désenregistrer : les mondes gardent donc leurs identifiants, et supprimer le fichier ramène tout. Le contenu vanilla, de mod et de pack est traité de la même façon, y compris les propres blocs et objets d'un pack, et un bloc désactivé désactive son objet tout comme un objet désactivé désactive son bloc.

```json
{
  "requires": ["thermalfoundation"],
  "names": ["thermalfoundation:ore", "thermalfoundation:material:128", "mekanism:salt*"],
  "namespaces": ["bigreactors"],
  "oreDict": ["oreTin"],
  "fluids": ["lava"],
  "dimensions": ["the_nether"],
  "hideOnly": false,
  "untag": ["minecraft:stick"],
  "withPlacedForm": true,
  "bridges": true
}
```

| Clé              | Requis | Valeur                                     | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ---------------- | ------ | ------------------------------------------ | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `names`          | non    | liste de noms de blocs et d'objets         | aucun   | Ce qui est désactivé. Une métadonnée en troisième partie, `"thermalfoundation:material:128"`, désactive cet objet précis, et `:*` toutes les métadonnées. Un nom se terminant par `*` correspond à tout nom commençant par le reste. `"@tab:buildingBlocks"` correspond à tout objet de cet onglet créatif, le libellé de l'onglet suit `@tab:`, en respectant la casse. Un libellé inconnu consigne une erreur qui liste les libellés connus, et ne correspond à rien. `"*"` seul désigne tout                                                                                                                  |
| `namespaces`     | non    | liste d'ids de mods                        | aucun   | Chaque bloc et objet du mod                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `oreDict`        | non    | liste de noms du dictionnaire des minerais | aucun   | Chaque objet enregistré sous le nom, et le nom est laissé vide                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `hideOnly`       | non    | `true` ou `false`                          | `false` | Avec `true`, le fichier masque ce qu'il liste dans JEI et HEI seulement. Ces blocs et objets restent fabricables, posables et utilisables                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `untag`          | non    | liste de noms de blocs et d'objets         | aucun   | Retire les objets listés de tous les noms du dictionnaire des minerais d'un coup. Ils restent en jeu, contrairement aux objets désactivés. Les noms s'écrivent comme dans `names`                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `hideCategories` | non    | liste d'ids de catégories JEI              | aucune  | Catégories de recettes JEI à masquer, par l'id que JEI donne à la catégorie, comme `minecraft.smelting` pour les recettes de four. Chaque catégorie listée disparaît de JEI et de HEI, avec ses recettes. Lue dans chaque fichier, quoi que dise `hideOnly`, et sans effet sur le jeu lui-même. Un id qu'aucune extension chargée n'enregistre est journalisé comme erreur, et la catégorie reste affichée comme avant. Sans JEI ni HEI, cela ne fait rien. Un pack qui masque des catégories sans fichier désactivé le fait dans un [fichier de visualisation](10-other-mods.md#fichiers-de-visualisation-jei). |
| `fluids`         | non    | liste de noms de fluides                   | aucun   | Chaque objet qui contient l'un de ces fluides, comme un seau rempli, un objet réservoir ou un bidon, est désactivé comme un objet listé : il ne peut être utilisé, placé ou ramassé, et le fluide ne peut pas en être versé. Les noms sont des noms de fluides 1.12.2 comme `lava` ; un nom qui n'est pas un fluide enregistré est journalisé comme une erreur                                                                                                                                                                                                                                                   |
| `dimensions`     | non    | liste de dimensions                        | aucune  | Limite ce que le fichier désactive pour l'utilisation, la pose, le ramassage et le balayage à ces dimensions, par identifiant comme `-1` ou par nom comme `the_nether`. Les recettes, le butin et les échanges restent désactivés partout. Un fichier sans ce champ désactive partout                                                                                                                                                                                                                                                                                                                            |
| `requires`       | non    | liste d'ids de mods                        | aucun   | Le fichier est ignoré sauf si tous sont chargés. Les entrées `config:` et `file:` fonctionnent comme partout ailleurs                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `withPlacedForm` | non    | `true` ou `false`                          | `false` | `true` désactive aussi, pour chaque objet que ce fichier sélectionne, l'objet sous lequel il est posé                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `bridges`        | non    | `true` ou `false`                          | `false` | `true` retire aussi les entrées désactivées des machines atteintes par un [pont de recettes](#recettes-de-machines). Un fichier qui le règle active le réglage pour chaque fichier désactivé                                                                                                                                                                                                                                                                                                                                                                                                                     |

Un bloc ou un objet désactivé :

- disparaît de chaque onglet créatif et de l'onglet de recherche, et est masqué dans JEI et HEI
- n'a aucune recette qui le fabrique ou l'utilise : toute recette d'artisanat dont il est le résultat disparaît, ainsi que toute recette d'artisanat comportant un emplacement que lui seul peut remplir, de même que toute recette de fourneau qui le cuit ou le produit. Un emplacement qui accepte aussi autre chose garde sa recette, et un emplacement du dictionnaire des minerais perd simplement cette recette avec le nom
- est retiré de chaque nom du dictionnaire des minerais
- est retiré de chaque tirage de butin, coffres, mobs et pêche confondus, des butins de blocs et des échanges de villageois, et une pile qui en est lâchée disparaît
- ne peut être ni placé, ni utilisé, ni balancé, ni ramassé, et la pile en main est supprimée quand un joueur essaie
- est supprimé partout où une pile apparaît : de l'inventaire et du coffre de l'Ender d'un joueur à la connexion puis chaque seconde ensuite, de tout conteneur quand un joueur l'ouvre, des coffres et autres inventaires au chargement de leur chunk, et d'un stockage Ender de pack à la connexion, à son ouverture et quand l'automatisation l'atteint. Le balayage couvre aussi ce que les mobs et entités portent, vérifié à leur arrivée dans le monde ou au chargement de leur chunk : cadres d'objets, équipement des armor stands et des mobs, coffres de wagonnets, inventaires de chevaux et de villageois, et stockage d'entités de pack, qui refuse aussi une pile désactivée venant de l'automatisation
- est retiré du monde là où il est placé : chaque bloc de ce type devient de l'air, son entité de bloc avec lui, au chargement de son chunk et de nouveau une fois le chunk et ses voisins peuplés, si bien qu'un bloc que la génération du monde décore est balayé aussi
- n'est jamais placé par une réaction de fluides ni par un échange de dureté `becomes` : une réaction ou un échange qui placerait un bloc désactivé ne place rien, et le journal le signale au démarrage

Pour remplacer des blocs placés par autre chose au lieu de les retirer, donnez-leur dans le modèle de monde une ligne `blockReplacements` telle que `thermalfoundation:ore=minecraft:stone`, voir [Remplacements](09-control-2.md#remplacements). Un bloc que le processus de remplacement échange lui est laissé. Les recettes qu'un autre mod conserve dans ses propres machines appartiennent à ce mod et ne sont pas atteintes, sauf celles qu'un pont de recettes atteint lorsque `bridges` vaut `true`. Les fichiers sont lus une seule fois au démarrage, et `content.disabled` dans la configuration désactive le dossier, ce qui demande un redémarrage.

Pour vider un nom du dictionnaire des minerais tout en gardant ses objets en jeu, utilisez plutôt `"-name": ["*"]` dans un fichier de [dictionnaire des minerais](03-blocks-and-items-2.md#dictionnaire-des-minerais).

## Verrous d'objets

*artisanat, butin et commerce*

`<namespace>/item_locks/*.json`

Le nom du fichier est à vous de choisir, seul le dossier est lu, et plusieurs fichiers se cumulent. Masque des objets dans les onglets créatifs, la recherche créative et JEI d'un joueur tant qu'il n'a pas obtenu un progrès.

```json
{
  "advancement": "mypack:deep_miner",
  "team": "miners",
  "data": { "name": "quest.stage", "atLeast": 2 },
  "worn": "mypack:miner_helmet",
  "gate": "mypack:deep_mine",
  "requires": ["thermalfoundation"],
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:material:128", "mekanism:salt*"],
  "namespaces": ["tconstruct"],
  "oreDict": ["oreTin"],
  "fluids": ["lava"],
  "recipes": true,
  "tooltip": "Reserved for the miners team",
  "message": "Only the miners team can craft this",
  "withPlacedForm": true
}
```

| Clé                                                                                                     | Requis | Valeur                                     | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                                          |
| ------------------------------------------------------------------------------------------------------- | ------ | ------------------------------------------ | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | oui    | `namespace:path`                           | aucun   | Le progrès qu'un joueur doit avoir obtenu pour que ces objets s'affichent chez lui. Un fichier qui n'a ni progrès ni l'une des clés de condition ci-dessous reste verrouillé pour tout le monde, de même qu'un fichier qui nomme un progrès qu'aucun pack ne définit ; le journal le signale au démarrage du serveur                                                          |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | non    | comme dans un verrou de recette            | aucun   | Le statut qu'un joueur doit avoir, vérifié comme pour un verrou de recette. Avec `advancement` défini, un joueur a besoin des deux                                                                                                                                                                                                                                            |
| `data`                                                                                                  | non    | objet ou liste d'objets                    | aucun   | Vérifications de données synchronisées que le joueur doit remplir, écrites comme le `data` d'un [passage](06-the-world-2.md#passages) de spawn. Chaque vérification doit tenir                                                                                                                                                                                                |
| `worn`                                                                                                  | non    | nom d'objet                                | aucun   | Un objet que le joueur doit porter dans un emplacement d'armure, ou dans un emplacement de Baubles quand Baubles est installé                                                                                                                                                                                                                                                 |
| `gate`                                                                                                  | non    | identifiant de gate                        | aucun   | Un [passage](06-the-world-2.md#passages) que le joueur doit avoir débloqué. Un passage que rien ne définit ne s'ouvre jamais                                                                                                                                                                                                                                                  |
| `names`                                                                                                 | non    | liste de noms d'objets                     | aucun   | Ce qui est verrouillé. Une métadonnée en troisième partie, `"thermalfoundation:material:128"`, verrouille cet objet précis, et `:*` toutes les métadonnées. Un nom se terminant par `*` correspond à tout nom commençant par le reste. `"@tab:buildingBlocks"` correspond à tout objet de cet onglet créatif, comme dans un fichier de désactivation. `"*"` seul désigne tout |
| `namespaces`                                                                                            | non    | liste d'ids de mods                        | aucun   | Chaque objet du mod                                                                                                                                                                                                                                                                                                                                                           |
| `oreDict`                                                                                               | non    | liste de noms du dictionnaire des minerais | aucun   | Chaque objet enregistré sous le nom                                                                                                                                                                                                                                                                                                                                           |
| `fluids`                                                                                                | non    | liste de noms de fluides                   | aucun   | Chaque objet qui contient l'un de ces fluides, comme un seau rempli ou un objet réservoir. Les noms sont des noms de fluides 1.12.2 comme `lava`                                                                                                                                                                                                                              |
| `recipes`                                                                                               | non    | `true` ou `false`                          | `false` | `true` bloque aussi l'artisanat : une recette d'artisanat dont le résultat est l'un de ces objets affiche un emplacement de résultat vide tant que le verrou est fermé pour ce joueur, comme le fait un [verrou de recette](#verrous-de-recettes). Un joueur qui a rempli le verrou fabrique comme d'habitude                                                                 |
| `tooltip`                                                                                               | non    | texte                                      | aucun   | Une ligne ajoutée à l'infobulle d'un objet verrouillé tant que la condition `team`, `notTeam`, `anyTeam` ou de score du joueur échoue. Le client voit toujours les équipes, et un score seulement quand le tableau des scores lui a envoyé cet objectif ; un verrou qui attend `tag`, `dietAtLeast`, `data`, `worn`, `gate` ou un progrès n'affiche donc aucune ligne         |
| `requires`                                                                                              | non    | liste d'ids de mods                        | aucun   | Le fichier est ignoré sauf si tous sont chargés. Les entrées `config:` et `file:` fonctionnent comme partout ailleurs                                                                                                                                                                                                                                                         |
| `message`                                                                                               | non    | texte ou `card:<id>`                       | aucun   | Texte brut, pas une clé de langue, affiché en rouge avec les marques de texte habituelles (gras, italique, code) au-dessus de la barre d'accès rapide lorsque le verrou bloque un artisanat, donc seulement avec `recipes` à `true`, au plus une fois toutes les 2 secondes. `card:<id>` affiche cette carte à la place                                                       |
| `withPlacedForm`                                                                                        | non    | `true` ou `false`                          | `false` | `true` verrouille aussi, pour chaque objet que ce fichier sélectionne, l'objet sous lequel il est posé                                                                                                                                                                                                                                                                        |

Un objet verrouillé reste masqué dans les onglets créatifs, la recherche créative et JEI d'un joueur tant qu'il n'a pas obtenu le progrès et ne remplit pas chaque condition que le fichier fixe. Un fichier avec des conditions et sans progrès s'ouvre dès qu'elles tiennent. Cela vaut pour chaque joueur, et le serveur indique à chaque client quels verrous sont ouverts pour ce joueur. Une liste JEI ouverte se met à jour au prochain changement d'écran. Un verrou ne change que ce que montrent les listes : l'usage est retenu par les [verrous de recettes](#verrous-de-recettes) et `anvils`, et les [blocs et objets désactivés](#blocs-et-objets-désactivés) retirent un objet du jeu pour tout le monde. Plusieurs fichiers se cumulent, et un objet qui correspond à deux fichiers exige les deux progrès. Un fichier qui ne sélectionne aucun objet est ignoré, et le journal le signale. `content.itemLocks` dans la configuration désactive le dossier. L'infobulle indique où l'objet est visible, comme dans l'inventaire d'un joueur ; un objet fermé reste masqué des onglets créatifs, de la recherche et de JEI.

## Poids des objets

*artisanat, butin et commerce*

`<namespace>/weights/*.json`

Le nom du fichier est à vous de choisir, seul le dossier est lu, et plusieurs fichiers se cumulent. Donne aux objets un poids porté et une limite de charge, et ralentit le joueur par paliers lorsque sa charge dépasse cette limite. La fonction est désactivée tant qu'aucun poids n'est chargé, et `content.weights` réglé sur `false` dans la configuration la désactive aussi.

```json
{
  "requires": ["thermalfoundation"],
  "unit": "kg",
  "default": 0.5,
  "limit": 120,
  "hardLimit": 1.25,
  "stackBudget": 64,
  "bonuses": [
    { "advancement": "mypack:pack_mule", "add": 40 },
    { "worn": ["mypack:strap_belt", "mypack:pack_frame:*", "#itemBelt"], "add": 25 },
    { "team": "porters", "data": { "name": "quest.stage", "atLeast": 2 }, "add": 10 }
  ],
  "tiers": [
    { "above": 0.75, "speed": -0.10, "color": "FFFF00" },
    { "above": 1.0, "speed": -0.25, "sprint": false, "exhaustion": 0.01, "message": "mypack.weight.heavy",
      "effects": [ { "potion": "minecraft:mining_fatigue", "amplifier": 0 } ] },
    { "above": 1.25, "speed": -0.60, "sprint": false, "jump": false }
  ],
  "containerFactor": 1.0,
  "countContents": "rdpl",
  "wornFactor": 1.0,
  "creative": false,
  "tooltip": true,
  "hud": { "show": "tiers", "inventory": true, "anchor": "hotbar", "x": 0, "y": 0, "actionBar": false },
  "items": [
    { "names": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "weight": 0.9 },
    { "names": ["minecraft:cobblestone", "minecraft:stone:*"], "weight": 1.5 },
    { "oreDict": ["blockIron"], "weight": 8 },
    { "namespaces": ["mypack"], "weight": 1 },
    { "names": ["minecraft:feather"], "weight": 0 }
  ]
}
```

| Clé               | Requis | Valeur                     | Défaut        | Rôle                                                                                                                   |
| ----------------- | ------ | -------------------------- | ------------- | ---------------------------------------------------------------------------------------------------------------------- |
| `requires`        | non    | liste d'ids de mods        | aucun         | Le fichier est ignoré sauf si tous sont chargés. Les entrées `config:` et `file:` fonctionnent comme partout ailleurs  |
| `unit`            | non    | chaîne                     | `""`          | Étiquette des nombres, comme `kg`. Le dernier fichier qui la définit l'emporte                                         |
| `default`         | non    | nombre à partir de 0       | `0`           | Poids de tout objet qu'aucune entrée ne nomme. `0` laisse libres les objets sans nom                                   |
| `limit`           | non    | nombre supérieur à 0       | aucun         | La limite de charge. Sans elle, les poids sont comptés mais rien n'est imposé                                          |
| `hardLimit`       | non    | nombre supérieur à 0       | aucun         | Plafond strict en multiple de `limit` (`1.1` signifie 110 pour cent). Au-delà, ce que nomme `hardLimitMode` est refusé |
| `hardLimitMode`   | non    | `pickup`, `take` ou `both` | `both`        | Quelle manière de gagner des objets le plafond strict refuse, voir plus bas                                            |
| `stackBudget`     | non    | nombre supérieur à 0       | aucun         | Abaisse la taille maximale de pile de chaque objet pesé à cette valeur divisée par le poids de l'objet, voir plus bas  |
| `stackBudgetMin`  | non    | nombre entier de 1 à 64    | `1`           | La taille maximale de pile la plus basse que fixe `stackBudget`                                                        |
| `bonuses`         | non    | liste d'entrées de bonus   | aucun         | Chacune ajoute à la limite tant que sa condition est remplie, voir plus bas                                            |
| `tiers`           | non    | liste d'entrées de palier  | aucun         | Paliers d'encombrement, voir plus bas                                                                                  |
| `containerFactor` | non    | nombre à partir de 0       | `1.0`         | Part du contenu d'un conteneur porté qui compte. Le poids propre du conteneur compte toujours en entier                |
| `countContents`   | non    | `none`, `rdpl` ou `all`    | `rdpl`        | Quels conteneurs portés comptent leur contenu, voir plus bas                                                           |
| `wornFactor`      | non    | nombre à partir de 0       | `1.0`         | Part des emplacements d'armure et de Baubles qui compte                                                                |
| `creative`        | non    | booléen                    | `false`       | `true` : les joueurs en mode créatif sont encombrés. `false` : ils ne le sont pas. Les spectateurs ne le sont jamais   |
| `tooltip`         | non    | booléen                    | `true`        | `true` : les infobulles des objets affichent les poids, voir plus bas. `false` : elles ne les affichent pas            |
| `hud`             | non    | objet                      | voir plus bas | La barre de poids et la ligne d'inventaire, voir plus bas                                                              |
| `items`           | non    | liste d'entrées d'objets   | aucun         | Le poids de chaque objet ou groupe, voir plus bas                                                                      |

`items` est une liste d'entrées. Chacune prend `weight` (un nombre à partir de 0, obligatoire ; une entrée sans lui est ignorée et signalée dans le journal) et au moins un moyen de choisir les objets : `names` (les mêmes formes qu'ailleurs : `namespace:name`, `namespace:name:meta`, `namespace:name:*` pour toutes les métadonnées, et un `*` final pour tout nom qui commence par le reste ; un nom de bloc pèse comme son objet), `namespaces` (chaque objet du mod) ou `oreDict` (chaque objet enregistré sous ce nom). Quand plusieurs règles correspondent à un objet, la plus précise l'emporte, dans cet ordre : la clé `weight` dans le fichier propre de l'objet, du bloc ou d'une surcharge ; une entrée `names` avec métadonnées ; une entrée `names` ; `oreDict` ; `namespaces` ou un préfixe `*` final ; et `default`.

`bonuses` est une liste d'entrées qui ajoutent chacune `add` à la limite tant qu'une condition est remplie. `add` est un nombre, obligatoire, et peut être négatif. `advancement` (`namespace:path`) est rempli dès que le joueur a obtenu le progrès, et `worn` (une liste de noms d'objets) est rempli tant que l'un d'eux est porté dans un emplacement d'armure, de main secondaire ou de Baubles, et prend les mêmes formes que `names` sous `items` : `namespace:name:meta`, `namespace:name:*`, un `*` final, et `#oreName` pour un nom du dictionnaire des minerais. Une entrée qui définit `advancement` et `worn` compte quand l'un des deux tient. `data` (vérifications de données synchronisées, écrites comme le `data` d'une gate de spawn) et les clés de statut `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast` et `dietCount` (comme dans un verrou de recette) doivent aussi tenir, et une entrée qui ne définit que celles-ci compte tant qu'elles tiennent. Une entrée sans aucune de ces conditions est ignorée, et le journal le signale. Un `advancement` qu'aucun pack ne définit est nommé dans le journal au démarrage du serveur et après un refield, et ce bonus ne s'applique jamais.

`tiers` est une liste de paliers, triés par `above`, qui est un multiple de `limit` (`0.75` signifie 75 pour cent). Le palier le plus haut atteint s'applique, et les paliers ne se cumulent pas. Chaque palier prend `above` (un nombre supérieur à 0, obligatoire), `speed` (de -1 à 0, défaut `0`, la variation de vitesse de déplacement, donc `-0.25` signifie 25 pour cent plus lent), `sprint` (booléen, défaut `true`, `false` interdit de courir), `jump` (booléen, défaut `true`, `false` interdit de sauter), `exhaustion` (nombre à partir de 0, défaut `0`, épuisement de faim supplémentaire par seconde), `effects` (liste des mêmes objets que prennent les effets de nourriture, maintenue tant que le joueur reste dans le palier et rafraîchie toutes les 2 secondes, particules masquées) `color` (une couleur hexadécimale comme `FF8800`, défaut `FFFFFF`, la couleur de la barre de poids tant que le joueur est dans le palier), et `message` (texte ou clé de langue, affiché dans la barre d'action quand le joueur entre dans le palier).

Ce que voit le joueur : avec `tooltip` à `true`, l'infobulle d'un objet se termine par une ligne grise avec son poids, plus le poids de toute la pile quand il y en a plus d'un, et un conteneur porté ajoute une ligne avec le poids de son contenu. `hud` prend `show` (`never`, `tiers` ou `always`, défaut `tiers`, qui n'affiche la barre qu'une fois le premier palier atteint) et `inventory` (booléen, défaut `true`, une ligne avec le total et la limite sous la fenêtre d'inventaire). `anchor` choisit où se trouve la barre : `hotbar` (le défaut, à droite de la barre d'accès rapide), `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` ou `bottom_right`. `x` et `y` (nombres entiers, défaut `0`) la déplacent ensuite en pixels d'interface, `x` vers la droite et `y` vers le bas ; rien n'est borné, si bien qu'une barre déplacée hors de l'écran n'est pas vue. Elle est pleine à `limit` multiplié par `hardLimit` (à `limit` sans `hardLimit`) et prend la `color` du palier courant. Rien de tout cela n'est dessiné tant que l'option de configuration `vanillaClients` vaut `true`. `actionBar` (booléen, défaut `false`) est la seule clé de `hud` que voient les clients vanilla : à `true`, le serveur met une ligne dans la barre d'action à chaque changement de palier du joueur, comme `Steve carries 62.500 of 50.000, tier 2, speed 0.0750`, qui est la ligne qu'affiche `/rdplserver weight`.

`hardLimit` refuse les objets qui feraient dépasser au joueur `limit` multiplié par `hardLimit`. Avec `pickup` ou `both`, un joueur ne ramasse d'une pile lâchée que ce qui tient, le reste reste au sol, et la barre d'action indique que c'est trop lourd. Avec `take` ou `both`, un clic qui ferait dépasser au joueur le plafond est refusé et rien ne bouge : prendre dans un coffre ou un autre conteneur, un résultat d'établi ou de four, ou un conteneur porté ouvert (au prorata de `containerFactor`, donc jamais avec `1`). Un clic gauche ou un shift-clic pèse la pile entière, un clic droit la moitié arrondie au supérieur, et la barre d'action indique que c'est trop lourd. Non vérifié : un shift-clic sur un résultat d'établi ne pèse que le premier craft, et un slot d'un autre mod qui remplace `canTakeStack` sans appeler l'original, comme le `SlotItemHandler` de Forge utilisé par beaucoup de blocs de stockage modés, ou un slot Baubles. `stackBudget` fixe la taille maximale de pile de chaque objet à `stackBudget` divisé par son poids, arrondi à l'inférieur, jamais en dessous de `stackBudgetMin` et jamais au-dessus de la taille maximale propre de l'objet. Un objet aux poids multiples selon ses métadonnées prend le plus lourd ; les objets endommageables, ceux qui s'empilent déjà à 1 et ceux qui pèsent 0 gardent leur taille maximale de pile. `/give` et les autres commandes refusent ensuite une quantité supérieure à la nouvelle taille maximale de pile.

Sont comptés comme portés : l'inventaire principal et la barre d'accès rapide, la main secondaire, la pile sur le curseur, les emplacements d'armure et de Baubles (multipliés par `wornFactor`), un bloc porté avec la fonction de portage de RDPL, et les conteneurs portés selon ce que `countContents` permet. Un coffre ouvert, le coffre de l'Ender et les objets au sol ne comptent pas. `countContents` accepte `none` (seul l'objet conteneur lui-même), `rdpl` (sacs et objets conteneurs de RDPL) ou `all` (aussi tout autre objet porté qui contient des objets, comme une boîte de shulker ou le sac à dos d'un autre mod, via un gestionnaire d'objets ou un `BlockEntityTag` avec une liste `Items`, imbriqué jusqu'à 3 niveaux). `containerFactor` fixe la part du contenu d'un conteneur qui compte.

Les valeurs sont conservées en milièmes. Le total est mis à jour au ramassage, au lancer, à la fabrication, à la fonte, à l'utilisation, à la pose, à l'ouverture et à la fermeture d'un conteneur, à la connexion, à la réapparition, au changement de dimension et lors des progrès, et il est aussi vérifié toutes les demi-secondes. Une valeur incorrecte journalise une erreur nommant le fichier et est ignorée. Les opérateurs peuvent lire le total d'un joueur avec `/rdplserver weight [player]`. La vitesse est un modificateur d'attribut et ne demande aucun mod client, donc les poids fonctionnent avec les clients vanilla.

## Recettes de fourneau et combustibles

*artisanat, butin et commerce*

`<namespace>/furnace/*.json`

Le nom du fichier est à vous de choisir, seul le dossier est lu, et plusieurs fichiers se cumulent.

Ajoute et retire des recettes de cuisson.

```json
{
  "remove": [
    "minecraft:iron_ingot",
    { "input": "minecraft:gold_ore" },
    { "input": "minecraft:iron_ore", "result": "minecraft:iron_ingot" }
  ],
  "add": [
    { "input": "mypack:ruby_ore", "output": "mypack:ruby", "count": 2, "experience": 1.0, "time": 100 }
  ],
  "fuel_conversions": [
    { "smelted": "minecraft:sponge:1", "fuel": "minecraft:bucket", "leaves": "minecraft:water_bucket" }
  ]
}
```

Un fichier peut porter `requires`, une liste d'identifiants de mods, d'espaces de noms de packs ou d'options `config:` qui doivent être présents ; sinon le fichier est ignoré.

Entrées sous `add` :

| Clé          | Requis | Valeur           | Défaut | Rôle                                                                                                                                   |
| ------------ | ------ | ---------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------- |
| `input`      | oui    | nom d'objet      | aucun  | Ce qui entre. Un nom commençant par `#` est un nom du dictionnaire des minerais et ajoute une recette pour chaque objet qui s'y trouve |
| `output`     | oui    | nom d'objet      | aucun  | Ce qui sort                                                                                                                            |
| `count`      | non    | entier           | `1`    | Combien en sortent                                                                                                                     |
| `experience` | non    | nombre           | `0.0`  | Expérience par cuisson. Le minerai de fer donne 0.7                                                                                    |
| `time`       | non    | entier, en ticks | `200`  | Durée d'une cuisson, au moins 1                                                                                                        |

Un ajout dont l'entrée cuit déjà est ignoré, et le journal indique ce en quoi cette entrée cuit désormais ; retirez cette recette dans le même fichier pour la remplacer. Fait exception un ajout ayant la même entrée et la même sortie qu'une recette existante avec un `time` autre que 200, qui règle seulement le temps de cette recette.

Les entrées sous `remove` sont soit un simple nom d'objet, qui retire toute recette le produisant, soit un objet nommant `input`, `result`, ou les deux pour affiner. Un `input` commençant par `#` est un nom du dictionnaire des minerais et retire les recettes de chaque objet qui s'y trouve. Une suppression qui ne nomme ni l'un ni l'autre est ignorée, et le journal le signale.

`fuel_conversions` est une liste de règles pour l'emplacement de combustible : lorsqu'un four termine la cuisson d'un `smelted` avec `fuel` dans cet emplacement, tout le contenu de l'emplacement est remplacé par un seul objet `leaves`, comme une éponge mouillée avec un seau vide laisse un seau d'eau. Une règle ultérieure l'emporte.

| Clé       | Obligatoire | Valeur                      | Défaut | Ce qu'il fait                                            |
| --------- | ----------- | --------------------------- | ------ | -------------------------------------------------------- |
| `smelted` | oui         | nom d'objet, nom `#` ou `*` | aucun  | Ce qui doit être cuit                                    |
| `fuel`    | oui         | nom d'objet, nom `#` ou `*` | aucun  | Ce qui doit se trouver dans l'emplacement de combustible |
| `leaves`  | oui         | nom d'objet                 | aucun  | Ce que l'emplacement de combustible contient ensuite     |

`<namespace>/fuels/*.json`

Le nom du fichier est à vous de choisir, seul le dossier est lu, et plusieurs fichiers se cumulent.

```json
{
  "fuels": [
    { "item": "mypack:ruby_coal", "burnTime": 2400 },
    { "oreDict": "gemRuby", "burnTime": 800 }
  ]
}
```

| Clé        | Requis        | Valeur                           | Défaut | Rôle                                    |
| ---------- | ------------- | -------------------------------- | ------ | --------------------------------------- |
| `item`     | l'un des deux | nom d'objet                      | aucun  | L'objet qui brûle                       |
| `oreDict`  | l'un des deux | nom du dictionnaire des minerais | aucun  | Tout ce qui se trouve sous ce nom brûle |
| `burnTime` | oui           | entier, ticks                    | `0`    | Le charbon vaut 1600, une planche 300   |

## Suppressions de recettes

*artisanat, butin et commerce*

`<namespace>/recipe_removals/*.json`

Le nom du fichier est à votre choix, seul le dossier est lu, et plusieurs fichiers s'empilent. Supprime des recettes d'artisanat, et d'autres types de recettes tels que décrits par `types` et les clés ci-dessous. Une recette disparaît dès qu'un seul sélecteur la retient, ou, avec `match` à `all`, quand chaque clé listée par le fichier la retient.

```json
{
  "names": ["minecraft:bow", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#ingotCopper"],
  "inputs": ["minecraft:string", "#plankWood"],
  "regex": ["^minecraft:.*_slab$"],
  "includeScripted": true
}
```

Avec `match` à `all`, un fichier ne supprime que les recettes qui correspondent à chaque clé qu'il liste. Celui-ci supprime les arcs qui prennent de la ficelle :

```json
{
  "match": "all",
  "outputs": ["minecraft:bow"],
  "inputs": ["minecraft:string"]
}
```

Un nom d'objet dans `inputs` peut aussi être `@tab:` suivi du libellé d'un onglet créatif, ce qui désigne chaque objet de cet onglet (`outputs` ne le prend pas). Celui-ci supprime toute recette qui utilise un objet de l'onglet des blocs de construction :

```json
{
  "inputs": ["@tab:buildingBlocks"]
}
```

`outputNbt` choisit une recette selon le NBT de son résultat, et `grid` selon la disposition dans laquelle elle est fabriquée. Ce fichier retire la recette de torche à forme :

```json
{
  "grid": { "pattern": ["C", "S"], "key": { "C": "minecraft:coal", "S": "#stickWood" } }
}
```

Celui-ci retire les recettes dont le résultat porte le tag :

```json
{
  "outputNbt": "{display:{Name:\"Old Blade\"}}"
}
```

| Clé               | Requis | Valeur                 | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ----------------- | ------ | ---------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | non    | liste de chaînes       | aucun   | Identifiants de mods, espaces de noms de packs ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                                                                                                                                                                                                                                                                                                                            |
| `includeScripted` | non    | booléen                | `false` | `true` : ce fichier supprime aussi les recettes épargnées nommées plus bas ; `false` : elles restent                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `names`           | non    | liste                  | aucun   | Noms de recettes à supprimer. Un `*` final correspond à tous les noms qui commencent par ce texte                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `namespaces`      | non    | liste                  | aucun   | Toutes les recettes de ces namespaces                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `outputs`         | non    | liste de noms d'objets | aucun   | Toutes les recettes qui fabriquent l'un de ces objets. Un nom commençant par `#` est un nom de dictionnaire des minerais et correspond à toute recette dont le résultat s'y trouve                                                                                                                                                                                                                                                                                                                                                    |
| `inputs`          | non    | liste de noms d'objets | aucun   | Toutes les recettes dont un ingrédient correspond à l'un de ces objets. Un nom commençant par `#` est un nom de dictionnaire des minerais                                                                                                                                                                                                                                                                                                                                                                                             |
| `regex`           | non    | liste de textes        | aucun   | Une expression régulière Java qui correspond à une partie quelconque du nom de la recette (trouvée, non une correspondance complète ; ancrez-la avec `^` et `$`), comme `minecraft:oak_.*`                                                                                                                                                                                                                                                                                                                                            |
| `types`           | non    | liste                  | aucun   | Sur 1.12.2, il nomme des types de recettes : `minecraft:crafting` (à forme et sans forme), `minecraft:smelting`, `minecraft:brewing` (recettes de brassage Forge et mélanges vanilla), `minecraft:anvil` (travaux d'enclume du pack), un identifiant de pont comme `ie:crusher`, ou un motif comme `ie:*`. `*` et `minecraft:*` n'atteignent jamais la cuisson, le brassage ni l'enclume, il faut donc les nommer. Avec `match` à `any`, il sélectionne des types entiers ; avec `all`, il restreint les autres clés aux types listés |
| `paths`           | non    | liste                  | aucun   | Non disponible sur 1.12.2, qui lit les ingrédients dans l'objet de recette. Le journal le signale et la clé est ignorée                                                                                                                                                                                                                                                                                                                                                                                                               |
| `groups`          | non    | liste de textes        | aucun   | Toutes les recettes dont la chaîne `group` figure parmi celles-ci                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `match`           | non    | `any` ou `all`         | `any`   | `any` : une recette est sélectionnée dès qu'une clé listée la retient. `all` : seulement quand chaque clé listée la retient ; dans une même clé, une seule de ses valeurs suffit. Toute autre valeur écrit une ligne dans le journal et ne sélectionne rien. Chaque fichier garde son propre `match`                                                                                                                                                                                                                                  |
| `outputNbt`       | non    | texte SNBT             | aucun   | Recettes dont le résultat contient ce NBT. Correspondance partielle, donc le résultat peut en contenir davantage. Fonctionne seul ; avec d'autres clés à côté, toutes doivent être vraies                                                                                                                                                                                                                                                                                                                                             |
| `grid`            | non    | objet ou liste         | aucun   | Recettes fabriquées ainsi. Un objet avec `pattern` et `key` est une disposition à forme de même taille, la forme miroir étant acceptée, un espace désignant une case vide. Une liste est une disposition sans forme de même nombre. Chaque case est `mod:item`, `mod:item:meta` ou `#ore` et doit égaler ce que la case accepte. Ne correspond jamais aux entrées de cuisson, de brassage, d'enclume ou de pont. Fonctionne seul ; avec d'autres clés à côté, toutes doivent être vraies                                              |

Un sélecteur qui ne donne que `types` fonctionne dans `recipe_removals`, dans la portée d'un échange, dans les réécritures de recettes et dans les info-bulles de verrouillage de recettes. Un pack qui listait `types` auparavant sur 1.12.2 le voyait ignoré ; il sélectionne maintenant des types entiers avec `any`, et les restreint avec `all`. Sur un pont de machine, un texte d'entrée ou de sortie sans `:` est un nom de fluide, et `gas:<name>` désigne un gaz Mekanism. Un bloc d'une recette, comme l'entrée de la Pâquerette pure, correspond à son objet, ou à son nom de fluide lorsqu'il s'agit d'un fluide comme l'eau. Un sélecteur qui nomme un identifiant de pont dans `types` retire aussi les recettes de machine de ce pont, et le résumé les compte à part des recettes d'artisanat.

Les recettes enregistrées par un autre mod après celui-ci, ainsi que celles de CraftTweaker, KubeJS et GroovyScript, sont épargnées des suppressions et du blocage de recettes. Un fichier avec `includeScripted` à `true` les retire aussi ; le blocage de recettes les épargne toujours. Une recette que le sélecteur ne peut pas lire, comme celle d'un autre mod qui lève une exception à sa lecture, est ignorée avec une ligne de journal et n'est pas sélectionnée.

## Échanges de recettes

*artisanat, butin et commerce*

`<namespace>/recipe_swaps/*.json`

Le nom du fichier est à votre choix, seul le dossier est lu, et plusieurs fichiers s'empilent. Remplace un objet par un autre dans les recettes d'artisanat et de cuisson, sans réécrire chaque recette à la main.

```json
{
  "requires": ["thermalfoundation"],
  "swaps": [
    {
      "from": { "names": ["minecraft:cobblestone", "thermalfoundation:material:128"], "oreDict": ["ingotTin"] },
      "to": "minecraft:iron_ingot"
    },
    {
      "from": { "names": ["minecraft:string"] },
      "to": "thermalfoundation:material:801",
      "output": true,
      "recipes": { "names": ["minecraft:bow", "thermalfoundation:*"], "namespaces": ["tconstruct"], "regex": ["^minecraft:.*_bow$"], "inputs": ["#plankWood"] }
    }
  ]
}
```

Un fichier qui remplace les échanges par des restes :

```json
{
  "recipes": { "names": ["minecraft:mushroom_stew"] },
  "remainder": [
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle", "slot": 2 },
    { "ingredient": "minecraft:shears", "mode": "damage", "damage": 2 }
  ]
}
```

| Clé         | Requis                                                                                          | Valeur             | Défaut | Rôle                                                                                                                                                                                                                                                                                                                   |
| ----------- | ----------------------------------------------------------------------------------------------- | ------------------ | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`  | non                                                                                             | liste d'ids de mod | aucun  | Le fichier n'est lu que si tous ces mods sont chargés                                                                                                                                                                                                                                                                  |
| `swaps`     | oui, sauf si le fichier a `remainder`, `transfer`, `template`, `edit`, `script` ou `scriptFile` | liste              | aucun  | Les échanges, appliqués dans l'ordre                                                                                                                                                                                                                                                                                   |
| `transfer`  | non                                                                                             | objet              | aucun  | Un fichier avec `transfer` et un objet `recipes`, sans `swaps`, fait que les recettes d'artisanat nommées transmettent les données de la grille au résultat, comme décrit sous Transfert plus bas                                                                                                                      |
| `remainder` | non                                                                                             | liste              | aucun  | Un fichier avec `remainder` et un objet `recipes`, sans `swaps`, définit ce que les recettes d'artisanat nommées laissent dans la grille, à la place de ce qu'elles laissaient avant ; leurs entrées sont décrites ci-dessous. `recipes` prend les sélecteurs de [Suppressions de recettes](#suppressions-de-recettes) |

Entrées sous `remainder` :

| Clé          | Obligatoire     | Valeur                                          | Défaut      | Ce qu'il fait                                                                                                                                        |
| ------------ | --------------- | ----------------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ingredient` | oui             | nom d'objet ou nom `#`                          | aucun       | L'ingrédient consommé auquel l'entrée s'applique                                                                                                     |
| `returns`    | en mode `fixed` | nom d'objet, `"self"`, `"none"` ou objet        | aucun       | Ce qu'il laisse. `"self"` équivaut à `reuse` et `"none"` à `none` ; les deux, comme la forme objet, ne comptent qu'en mode `fixed`                   |
| `slot`       | non             | entier                                          | chaque case | L'indice de case de la grille à partir de 0, comme sous Règles d'artisanat                                                                           |
| `mode`       | non             | `fixed`, `reuse`, `damage`, `none` ou `destroy` | `fixed`     | `fixed` laisse `returns` ; `reuse` laisse l'ingrédient lui-même ; `damage` le laisse endommagé ; `none` et `destroy` laissent tous deux la case vide |
| `amount`     | non             | entier                                          | `1`         | Nombre rendu, dans les modes `fixed`, `reuse` et `damage`. En mode `fixed` sans lui, le compte écrit dans `returns` reste                            |
| `damage`     | non             | entier                                          | `1`         | Dégâts ajoutés en mode `damage`. Un objet qui dépasse son maximum se brise, et un objet sans durabilité reste inchangé                               |
| `nbt`        | non             | texte SNBT                                      | aucun       | Fusionné dans ce qui est rendu                                                                                                                       |

Entrées sous `swaps` :

| Clé        | Requis | Valeur      | Défaut         | Rôle                                                                                                                                                                                                                                                                                                                                                              |
| ---------- | ------ | ----------- | -------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`     | oui    | objet       | aucun          | Ce qui est remplacé : `names` (avec une valeur de métadonnées comme troisième partie, `:*` pour toutes, ou un `*` final), `namespaces` et `oreDict`, les clés de [Blocs et objets désactivés](#blocs-et-objets-désactivés)                                                                                                                                        |
| `to`       | oui    | nom d'objet | aucun          | Ce qui le remplace, avec une valeur de métadonnées facultative comme `thermalfoundation:material:128`. Un joker ou un objet inconnu ignore l'entrée, et le journal le signale                                                                                                                                                                                     |
| `output`   | non    | booléen     | `false`        | `true` : remplace aussi `from` là où il s'agit de ce qu'une recette produit. Le nombre reste. `false` : les sorties ne sont pas touchées                                                                                                                                                                                                                          |
| `recipes`  | non    | objet       | chaque recette | Limite l'échange aux recettes d'artisanat que son sélecteur choisit, avec les mêmes clés et le même `match` que [suppressions de recettes](#suppressions-de-recettes). Une entrée avec `recipes` laisse les recettes de cuisson intactes, car elles n'ont pas de nom. Le brassage et les travaux d'enclume ne sont échangés que lorsque `recipes.types` les nomme |
| `types`    | non    | liste       | aucune         | Non lu sur 1.12.2, qui n'a pas de types de recettes ; nommez les types dans `recipes.types`. L'entrée fonctionne toujours pour les recettes d'artisanat et de cuisson, et le journal dit `A swap in <file> has types, which 1.12.2 does not read, ignoring it`                                                                                                    |
| `except`   | non    | objet       | aucun          | Laisse de côté les recettes choisies : les clés de `recipes`, plus `outputs`, les noms d'objets ou noms avec `#` de ce que fait une recette                                                                                                                                                                                                                       |
| `to` + NBT | non    | chaîne      | aucun          | `to` peut porter du NBT après son nom, comme `mod:sword{Tier:2}`. Un emplacement remplacé n'accepte alors que les objets ayant ce NBT, et un résultat remplacé le porte. 1.12.2 laisse alors les entrées de four telles quelles. Sur 1.21.1 et 26.x, chaque composant doit correspondre exactement                                                                |
| `paths`    | non    | liste       | aucune         | Non lu sur 1.12.2. L'entrée fonctionne toujours pour les recettes d'artisanat et de cuisson, et le journal dit `A swap in <file> has paths, which 1.12.2 does not read, ignoring it`                                                                                                                                                                              |

Un emplacement qui n'accepte que des objets `from` devient `to`. Un emplacement qui accepte aussi d'autres objets les garde et accepte `to` également, mais perd son lien avec le dictionnaire des minerais, donc un objet ajouté plus tard à ce nom n'y est pas pris. Un objet masqué dans les onglets créatifs sort aussi d'un tel emplacement.

Sur 1.12.2, un `to` qui commence par `#` est un nom du dictionnaire de minerais : un emplacement remplacé accepte tout objet sous ce nom. Les entrées de four restent telles quelles, et `output` est alors noté dans le journal et ignoré. Il ne peut pas non plus remplacer un résultat de brassage, ni un réactif de brassage qui n'est pas un objet.

Le brassage et les travaux d'enclume ne sont touchés que lorsque `recipes.types` nomme `minecraft:brewing` ou `minecraft:anvil`, et `output` remplace alors leurs résultats aussi. Les mélanges de potions restent tels quels.

Un `to` qui correspond à son propre `from` est conservé : les autres objets de `from` sont remplacés, et un emplacement qui ne contient que `to` reste tel quel. Un ingrédient de cuisson n'est pas échangé quand `to` est déjà l'ingrédient d'une autre recette, et le journal nomme cette recette.

Les échanges s'appliquent une fois le chargement terminé, après que les suppressions et le blocage de recettes ont choisi leurs recettes, de sorte qu'ils jugent encore une recette d'après ce qu'elle produisait avant l'échange. [Blocs et objets désactivés](#blocs-et-objets-désactivés) et [verrous de recettes](#verrous-de-recettes) voient la recette échangée.

Les recettes d'artisanat des types vanilla et Forge, à forme et sans forme, sont réécrites, ainsi que la cuisson, les machines reliées par pont, et le brassage et les travaux d'enclume lorsqu'ils sont nommés. Une recette d'un autre mod de son propre type qui nomme un objet remplacé est laissée telle quelle, et le journal nomme son type une fois avec un exemple de recette. Le journal résume ensuite : `Replaced N ingredient(s) and N result(s) in N crafting and N furnace recipe(s)`, et `Left N recipe(s) of N type(s) alone` quand il en reste.

Les échanges réécrivent aussi les recettes de machine d'un pont ([Recettes de machines](#recettes-de-machines)). Un échange à portée, celui qui a `recipes`, n'atteint un pont que lorsque son `recipes.types` liste cet identifiant de pont ; un échange sans portée atteint chaque pont. Les noms de minerais sont laissés en place et notés dans le journal : une entrée qui en nomme un est ignorée, et le journal écrit `Left <n> entry(ies) of bridge <id> alone, they name a replaced item where RDPL cannot rewrite it`. Les fluides et les gaz ne sont jamais réécrits et ne sont pas notés. Le résumé compte ce qui a été modifié sous la forme `Replaced <n> item(s) in <n> entry(ies) of bridge <id>`.

Une réécriture de recette peut aussi modifier les entrées de machine d'un pont, avec `edit` seul. Chaque `path` est un membre de l'entrée de machine ; un nombre, un texte ou un booléen existant peut être réglé ou remplacé par une valeur du même genre, rien n'est ajouté, et `multiply` met aussi à l'échelle les quantités de piles. Un `template` ou un `script` visant un pont consigne une erreur et est ignoré.

Transfert : un fichier qui fait garder au résultat les données d'un ingrédient et prendre des parties d'un autre :

```json
{
  "recipes": { "names": ["mypack:enchant_armor"] },
  "transfer": { "from": "armor", "take": ["enchantments"], "source": "book" }
}
```

| Clé      | Requis | Valeur                                         | Défaut | Rôle                                                                                                                                                                                                                                                                                                                                                                   |
| -------- | ------ | ---------------------------------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`   | oui    | `armor`, `tool`, `weapon`, objet ou `#minerai` | aucun  | L'ingrédient dont le résultat garde les données entières, dégâts compris. `armor`, `tool` et `weapon` correspondent au genre d'objet ; un nom d'objet ou un nom de dictionnaire des minerais `#` correspond à celui-là                                                                                                                                                 |
| `source` | oui    | `book`, objet ou `#minerai`                    | aucun  | L'ingrédient d'où viennent les parties de `take`. `book` est un livre enchanté, dont les enchantements stockés comptent comme ses enchantements                                                                                                                                                                                                                        |
| `take`   | oui    | liste                                          | aucun  | Les parties prises sur `source` : `enchantments` se fusionnent sur le résultat, le niveau le plus haut l'emportant, et un enchantement que le résultat ne peut pas prendre ou qui en heurte un qu'il a est laissé de côté, comme à l'enclume ; `name` fixe le nom personnalisé ; `damage` fixe les dégâts ; `nbt` fusionne le reste de la balise, enchantements exclus |

Le premier ingrédient correspondant dans la grille sert pour chacun, et les deux doivent occuper des emplacements différents. La recette est enveloppée, si bien que l'aperçu de l'emplacement du résultat, un clic normal et un clic maj donnent le même résultat, et qu'un client vanilla le voit par la mise à jour de l'emplacement. Le journal le résume : `Gave N crafting recipe(s) a transfer`.

Réécritures de recettes : un fichier de `recipe_swaps` qui a `template`, `edit`, `script` ou plusieurs de ces clés, et pas de `swaps`, réécrit les recettes d'après leur JSON. Il couvre les recettes que nomment sa limite `recipes` et sa liste `types`, et quand les deux sont données, une recette doit correspondre aux deux. Sur 1.12.2, une réécriture atteint les recettes d'artisanat qui viennent d'un fichier de recette : celles de vanilla, les fichiers `assets/<mod>/recipes` d'un mod et le dossier `recipes` du pack. Le JSON est celui d'une recette 1.12.2, donc un résultat est `result.item`, `result.data` et `result.count`, et un emplacement de dictionnaire des minerais est `{ "type": "forge:ore_dict", "ore": "ingotIron" }`. Un objet à sous-types, comme la teinture, exige `data` sur chaque objet qu'un `template` écrit, comme `"data": 0` ; sans lui, la forme réécrite ne s'analyse pas et la recette reste intacte.

Edit : un fichier qui double le nombre de résultats de chaque recette de planches et en fixe le groupe.

```json
{
  "types": ["minecraft:crafting_shaped", "minecraft:crafting_shapeless"],
  "recipes": { "namespaces": ["minecraft"], "regex": ["_planks$"] },
  "edit": [
    { "op": "multiply", "path": "result.count", "by": 2 },
    { "op": "set", "path": "group", "value": "boards" }
  ]
}
```

Template : un fichier qui remplace chaque recette nommée par une recette sans forme qui garde son nombre de résultats.

```json
{
  "recipes": { "names": ["mypack:iron_rod"] },
  "template": {
    "type": "minecraft:crafting_shapeless",
    "ingredients": [{ "item": "{result.item}" }],
    "result": { "item": "mypack:rod_bundle", "count": "{result.count}" }
  }
}
```

Script : un fichier qui fait donner 8 objets à chaque recette de bâton nommée.

```json
{
  "recipes": { "names": ["minecraft:stick"] },
  "script": "(function (text) { var recipe = JSON.parse(text); recipe.result.count = 8; return recipe; })"
}
```

| Clé          | Requis                            | Valeur        | Défaut | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------ | --------------------------------- | ------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | non                               | liste de mods | aucun  | Le fichier n'est lu que si tous ces mods sont chargés                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `recipes`    | l'un de cette clé et de `types`   | objet         | aucun  | Quelles recettes, avec les mêmes clés et le même `match` que [Suppressions de recettes](#suppressions-de-recettes) : `names` (un `*` final correspond à chaque nom commençant par ce texte), `namespaces`, `regex`, une liste d'expressions testées sur l'id complet de la recette comme `minecraft:iron_ingot`, où une correspondance n'importe où dans l'id compte, et aussi `outputs`, `inputs`, `groups` et `types`. Sur 1.12.2, `inputs`, `outputs` et `groups` lisent la recette enregistrée, et `types` fonctionne comme dans [Suppressions de recettes](#suppressions-de-recettes). Une `regex` non valide est consignée et le fichier est ignoré            |
| `types`      | l'un de cette clé et de `recipes` | liste         | aucun  | La chaîne JSON `type` de la recette, avec un `*` final pour un préfixe, comme dans les `types` d'un swap. Un type écrit sans espace de noms, comme le fait vanilla, compte dans l'espace de noms propre à la recette, donc `crafting_shaped` dans un fichier vanilla vaut `minecraft:crafting_shaped`                                                                                                                                                                                                                                                                                                                                                                |
| `template`   | non                               | objet         | aucun  | La recette devient cet objet. Dans chaque chaîne, `{path}` est remplacé par ce que l'ancienne recette contient à ce chemin pointé, comme `{result.item}` ou `{ingredients.0.item}`. Une chaîne qui n'est qu'un marqueur prend la valeur telle quelle, qu'il s'agisse d'un nombre, d'un texte, d'un objet ou d'une liste. Un marqueur dans un texte plus long doit avoir une seule valeur, sinon la recette est laissée telle quelle et le journal dit pourquoi. Un chemin absent de l'ancienne recette laisse la recette telle quelle. Un modèle qui n'est pas un objet est consigné et ignoré. Les conditions de la recette sont gardées quand le modèle n'en a pas |
| `edit`       | non                               | liste         | aucun  | Modifications apportées à la recette, dans l'ordre. Voir plus bas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `script`     | non                               | texte         | aucun  | JavaScript qui modifie chaque recette correspondante, voir plus bas. Pas avec `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `scriptFile` | non                               | chemin        | aucun  | Idem, un chemin sous `scripts/` dans le même espace de noms, se terminant par `.js`, voir [Scripting](09-control-1.md#scripts)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |

| Clé de `edit` | Requis                  | Valeur        | Défaut    | Rôle                                                                                                                                                                                                                                    |
| ------------- | ----------------------- | ------------- | --------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `op`          | oui                     | texte         | aucun     | `set` place `value` à `path`, en l'ajoutant s'il manque, tant que la partie au-dessus existe. `replace` place `value` à `path` et exige que le chemin existe. `multiply` multiplie le nombre à `path` par `by`                          |
| `path`        | oui                     | chemin pointé | aucun     | Où se trouve la valeur dans le JSON de la recette, comme `cookingtime`, `result.count` ou `ingredients.0.item`. Un chemin dont une partie est vide est consigné et la modification est ignorée                                          |
| `value`       | pour `set` et `replace` | tout JSON     | aucun     | Ce qu'il faut y mettre. Un `value` manquant est consigné et la modification est ignorée                                                                                                                                                 |
| `by`          | pour `multiply`         | nombre        | aucun     | Le facteur. Un `by` absent ou non numérique est consigné et la modification est ignorée                                                                                                                                                 |
| `round`       | non                     | texte         | `nearest` | Pour `multiply` sur un nombre entier : `nearest`, `down` ou `up`. Un nombre positif n'arrondit jamais à 0, il devient 1. Un nombre écrit avec un point décimal reste décimal. Toute autre valeur est consignée et `nearest` est utilisé |

Un script de réécriture s'exécute une fois pour chaque recette correspondante, après la liste `edit` et le `template` du fichier. Le script doit s'évaluer en fonction, d'où les parenthèses comme dans l'exemple. La fonction reçoit le JSON de la recette sous forme de texte, rien d'autre, et renvoie du texte JSON ou un objet, qui devient la recette. Une recette reste telle qu'elle était avant le script quand la fonction renvoie null ou rien, renvoie une valeur qui n'est pas un objet JSON, renvoie une recette qui ne se lit pas, ou échoue. Un script qui échoue ou dépasse 50 ms n'est plus appelé avant le prochain rechargement, si bien que les autres recettes de ce fichier restent telles quelles. Le journal signale chaque cas une fois par fichier et par rechargement : `The script of recipe rewrite file <file> <why> (first seen on <recipe>), keeping each such recipe as it was before the script`, où `<why>` vaut `failed: <message>`, `returned null`, `returned text that is not JSON`, `returned JSON that is not an object` ou `returned a recipe that does not parse`. Un fichier qui a à la fois `script` et `scriptFile` est consigné comme `Recipe rewrite file <file> has more than one of script and scriptFile, ignoring both` ; sa liste `edit` et son `template` s'appliquent toujours.

Une modification qui ne peut pas s'appliquer, parce que le chemin manque pour `replace` ou `multiply` ou que le nombre n'en est pas un, laisse cette recette telle quelle, et le journal dit laquelle. Une recette dont la forme réécrite ne se lit pas est laissée telle qu'elle était, et le journal dit `Left <recipe> alone, its rewritten form from <file> does not parse`. Une modification avec un `op` autre que ces trois, ou sans `path`, est consignée et ignorée. Le journal fait le total avec `Edited N recipe(s) and rewrote N recipe(s) from a template`. Un fichier de `recipe_swaps` qui n'a ni `swaps`, ni `template`, ni `edit`, ni `remainder`, ni `transfer` est consigné comme n'ayant pas de tableau swaps. Mettre `swaps` à `false` dans la configuration `recipes` désactive les réécritures avec les échanges. Une recette qu'aucun fichier de recette n'a faite, comme une recette qu'un mod enregistre depuis du code, une recette d'un mod de scripts ou une des recettes spéciales de vanilla (teinture d'armure, feux d'artifice, copie de carte et de livre, bannières, décoration de bouclier, flèches aux effets, réparation, coloration de boîte de shulker), est laissée telle quelle, et le journal dit `Left <recipe> alone, no recipe file made it` pour chacune qu'une limite `recipes` a nommée. Les réécritures s'exécutent avant les échanges et avant les suppressions quand les recettes s'enregistrent, et chaque fichier de réécriture s'exécute une fois au démarrage, donc `before_swaps` n'est pas lu.

## Recettes de machines

*artisanat, butin et échanges*

Un pont de recettes indique à RDPL comment atteindre la liste de recettes de la machine d'un autre mod. C'est un fichier JSON dans `<namespace>/recipe_bridges/` : RDPL lit la liste et appelle la méthode d'ajout du mod par réflexion. Un fichier `machine_recipes` ajoute et retire ensuite des entrées par un pont, désigné par son identifiant.

`<namespace>/machine_recipes/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent. Les entrées vont dans la liste propre de la machine : c'est ainsi qu'un pack modifie les recettes de machine d'un mod, comme le broyeur (crusher) d'Immersive Engineering.

```json
{
  "bridge": "ie:crusher",
  "remove": [
    { "input": "minecraft:iron_ore" }
  ],
  "add": [
    { "output": "mypack:ruby_dust", "input": "mypack:ruby_ore", "energy": 6400 }
  ]
}
```

| Clé        | Requis | Valeur              | Défaut | Rôle                                                                                                                                                                                                                                                              |
| ---------- | ------ | ------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bridge`   | oui    | identifiant de pont | aucun  | L'identifiant du pont, comme `ie:crusher`. Un fichier sans lui est consigné et ignoré                                                                                                                                                                             |
| `add`      | non    | liste d'objets      | aucun  | Une recette par objet. Chaque clé est un nom d'argument de l'appel `add` du pont, comme `output`, `input` et `energy` pour `ie:crusher`. Un argument facultatif peut être omis                                                                                    |
| `remove`   | non    | liste d'objets      | aucun  | Entrées retirées de la liste de la machine. Chaque objet nomme `input`, `output`, ou les deux, avec `shape` (`shaped` ou `shapeless`) et `exact` à côté, ou vaut `{ "all": true }`, qui vide la liste. Un objet sans aucun de ces éléments est consigné et ignoré |
| `requires` | non    | liste de textes     | aucun  | Identifiants de mods, espaces de noms de packs ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                                                        |

Un `remove` n'a besoin d'aucune méthode du mod : les entrées correspondantes sont retirées de la liste. `{ "all": true }` vide toute la liste avant les autres `remove` du fichier et avant tout `add`, si bien qu'un fichier peut vider une machine puis n'ajouter que ses propres recettes. Un rechargement remet chaque entrée retirée. `{ "all": true }` vide aussi un pont qui utilise un adaptateur, comme une table de machine Thermal Expansion. Un fichier qui nomme un pont dont le mod est absent est ignoré avec une ligne d'information.

```json
{
  "bridge": "mekanism:sawmill",
  "remove": [
    { "all": true }
  ],
  "add": [
    { "input": "minecraft:log", "primary": "minecraft:planks 0*6" }
  ]
}
```

Une entrée `remove` peut lister plusieurs textes pour `input` ou `output`, et `exact` rend la correspondance entière. Cet exemple ne retire que les recettes d'apothicaire dont les entrées sont exactement ces deux pétales :

```json
{
  "bridge": "botania:apothecary",
  "remove": [
    { "input": ["#petalYellow", "#petalBrown"], "exact": true }
  ]
}
```

Dans `input` et `output`, un texte ou une liste de textes est accepté, et chaque texte d'une liste doit toucher la recette. Avec `exact: true` à côté, chaque sélecteur doit toucher un emplacement et chaque emplacement de la recette doit être touché par un sélecteur. `shape` limite la correspondance aux recettes de cette forme. Un gaz se désigne par `#gas:<nom>` ou par son nom seul, un fluide par son nom seul, et une classe d'entité par son identifiant de registre d'entité, comme `minecraft:zombie`. Les jetons de rôle `#<rôle>:<id>[:meta]`, comme `#catalyst:`, `#additive:` ou `#no_additive`, et les jetons de nom `#<nom>` correspondent là où un pont les expose ; la section de chaque mod nomme ses jetons. `exact` échoue sur un pont dont les entrées exposent des jetons de nom ou de rôle, car un jeton occupe un emplacement qu'aucun sélecteur d'objet ne touche : utilisez alors la forme en liste.

Certains ponts d'Immersive Engineering prennent des arguments supplémentaires, ou répondent à un `remove` d'une façon qui mérite d'être détaillée. Ce fichier ajoute une recette de four à arc de type Alloying, une recette de presse à métal qui prend 2 objets en entrée, et un minéral d'excavateur qui ne se génère que dans l'Overworld et le Nether :

```json
{
  "bridge": "ie:arc_furnace",
  "add": [
    { "output": "minecraft:iron_ingot", "input": "minecraft:iron_ore", "time": 200, "energy": 512, "additives": [], "specialRecipeType": "Alloying" }
  ]
}
```

```json
{
  "bridge": "ie:metal_press",
  "remove": [{ "input": "immersiveengineering:mold:4" }],
  "add": [
    { "output": "minecraft:stick 0*4", "input": "minecraft:planks", "mold": "immersiveengineering:mold:2", "energy": 2400, "inputSize": 2 }
  ]
}
```

```json
{
  "bridge": "ie:excavator",
  "add": [
    { "name": "mypack_gold", "weight": 20, "failChance": 0.1, "ores": ["oreGold"], "chances": [1.0], "whitelist": [0, -1] }
  ]
}
```

`specialRecipeType` est le texte qu'emploient le manuel et les scripts d'Immersive Engineering pour l'onglet du four à arc : `Alloying`, `Ores` ou `Recycling`. `inputSize` est le nombre d'objets que la presse prend dans l'entrée. Sur `ie:excavator`, `whitelist` liste les identifiants de dimension où le minéral peut apparaître, et `blacklist` ceux où il ne le peut pas ; sans l'une ni l'autre, la liste noire par défaut du mod s'applique. Un `remove` sur `ie:metal_press` qui nomme un objet de moule retire toutes les recettes faites avec ce moule, et un `remove` sur `ie:blueprint` dont `input` est un nom de catégorie, comme `components`, retire toutes les recettes de ce plan. Les combustibles du générateur diesel, ceux de la foreuse et les sources de chaleur thermoélectriques sont des ponts distincts :

```json
{
  "bridge": "ie:diesel_fuel",
  "remove": [{ "input": "biodiesel" }],
  "add": [{ "fuel": "lava", "burnTime": 100 }]
}
```

```json
{
  "bridge": "ie:thermoelectric",
  "add": [{ "source": "blockGold", "kelvin": 900 }]
}
```

`ie:diesel_fuel` prend le nom du fluide et la durée de combustion pour 1000 mB, `ie:drill_fuel` seulement `fuel`, `ie:thermoelectric` un nom de dictionnaire de minerai et une température en Kelvin, et `ie:thermoelectric_item` écrit la source sous forme d'objet, comme `{ "item": "minecraft:magma" }`. Un `remove` nomme le fluide, le nom de minerai ou l'objet de la même façon.

Immersive Petroleum et Immersive Technology ont encore quelques ponts qui ne sont qu'un fluide et un ou deux nombres. Ce fichier ajoute un réservoir qui ne se forme que dans le Nether et hors des biomes froids, un combustible de générateur portable, un lubrifiant, un carburant de bateau à moteur, et un fluide que les tuyaux d'Immersive Technology traitent comme naturellement sous pression :

```json
{
  "bridge": "immersivepetroleum:reservoir",
  "add": [
    { "name": "mypack_lava", "fluid": "lava", "minSize": 1000, "maxSize": 5000, "replenishRate": 100, "weight": 20, "dimensionWhitelist": [-1], "biomeBlacklist": ["cold"] }
  ]
}
```

```json
{
  "bridge": "immersivepetroleum:portable_generator_fuel",
  "add": [{ "fuel": "lava", "fluxPerTick": 150, "mbPerTick": 2 }]
}
```

```json
{
  "bridge": "immersivetech:pressurized_fluid",
  "remove": [{ "input": "fluegas" }],
  "add": [{ "fluid": "lava" }]
}
```

Sur `immersivepetroleum:reservoir`, `dimensionWhitelist` et `dimensionBlacklist` sont des listes d'identifiants de dimension, et `biomeWhitelist` et `biomeBlacklist` des listes de noms de type de biome, comme `cold` ou `hot` ; une liste blanche l'emporte sur la liste noire de même sorte, et sans aucune des deux le réservoir se forme partout. `immersivepetroleum:portable_generator_fuel` prend le fluide, le flux produit par tick et les millibuckets consommés par tick, `immersivepetroleum:motorboat_fuel` le fluide (`fuel`) et `mbPerTick`, et `immersivepetroleum:lubricant` le fluide (`lubricant`) et son `amount`, le nombre qu'Immersive Petroleum garde pour lui. `immersivetech:pressurized_fluid` ne prend que `fluid`. Un `remove` sur ces quatre ponts nomme le fluide dans `input` ; sur un combustible de générateur portable, il retire le combustible de la liste des combustibles valides.

Un pont est lui-même un fichier JSON. Cet exemple fictif atteint la liste de recettes d'un mod de moulin :

```json
{
  "id": "mypack:mill",
  "requires": ["mypack"],
  "class": "com.example.mill.MillRecipes",
  "list": { "field": "RECIPES", "input": "input", "output": "output" },
  "add": { "method": "addRecipe", "args": ["output:stack", "input:ingredient", "energy:int?"] }
}
```

Un pont avec `inherit` peut créer une recette correspondante dans une autre machine après l'ajout d'une recette du pack, comme le fait le mod lui-même lorsque sa propre recette est ajoutée avec héritage. Le pont d'enclume Pyrotech livré possède cette clé :

```json
{
  "inherit": [
    {
      "when": "inherit",
      "into": "pyrotech:anvil",
      "from": "add",
      "transform": {
        "class": "com.codetaylor.mc.pyrotech.modules.tech.basic.init.recipe.AnvilIroncladRecipesAdd",
        "field": "INHERIT_TRANSFORMER"
      },
      "prefix": "granite_anvil",
      "if": { "tier": ["granite"] }
    }
  ]
}
```

| Clé            | Requis         | Valeur                  | Défaut | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| -------------- | -------------- | ----------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`           | oui            | texte `mod:name`        | aucun  | L'identifiant que nomment les fichiers `machine_recipes`. Deux packs ne peuvent pas définir le même identifiant ; un fichier de pack qui porte l'identifiant d'un pont livré avec RDPL remplace celui-ci                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `requires`     | non            | liste de textes         | aucun  | Identifiants de mods, espaces de noms de packs ou options `config:` qui doivent être présents. Le pont est ignoré sinon                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `class`        | oui            | nom de classe           | aucun  | La classe qui porte le champ de liste et l'appel d'ajout, par son nom complet. Une classe absente, ou qui ne peut pas servir de ce côté, est consignée et le pont est ignoré                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `add`          | non            | objet                   | aucun  | L'appel qui ajoute une recette. Il a `method` (une méthode de `class`) ou `new` (un constructeur), exactement un, plus `args`, la liste des arguments, et `then`, des appels exécutés sur l'objet renvoyé. Chaque appel `then` a une `method` et ses propres `args`, ou un `set` qui nomme un champ public de cet objet et prend exactement un argument, écrit dans ce champ. Un appel `then` dont les arguments facultatifs sont tous omis est ignoré                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `list`         | oui            | objet                   | aucun  | Où sont les recettes. `field` est un champ statique de `class`. `get` est une méthode sans argument appelée sur ce champ quand la liste se trouve un cran plus loin. `input` et `output` nomment les champs de chaque entrée qui portent ses entrées et ses sorties, en texte ou en liste de textes. `key` est `input` ou `field:<name>` et sert de clé à un magasin de type map, requis avec `new`. `roles` donne des jetons de rôle, sous la forme `{ "<role>": ["<path>", ...] }` : chaque chemin se lit comme `input`, et chaque valeur atteinte devient un jeton d'entrée `<role>:<id>`, qu'un remove sélectionne par `#<role>:<id>[:meta]`, si bien qu'un pont JSON peut exposer des pièces qui n'ont pas d'emplacement propre. `by`, `kind` et `sort` sont décrits sous ce tableau                                                                                                                                                                                                                                                                                                                                                             |
| `refresh`      | non            | objet ou liste d'objets | aucun  | Un appel avec `method` ou `new` et `args`, exécuté après que le pont a modifié sa liste, ou une liste de tels appels exécutés dans l'ordre. Un échec est consigné et l'appel suivant s'exécute quand même. Un appel peut aussi porter `each`, décrit sous ce tableau                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `refresh_with` | non            | objet                   | aucun  | Valeurs des arguments de l'appel `refresh`, nommées comme dans une entrée de `machine_recipes`. Demande `refresh` ; sans lui, la clé est consignée et ignorée. `{ "refresh": { "method": "recalculateChances", "args": ["mute:boolean"] }, "refresh_with": { "mute": false } }` est la façon pour un pont de donner à son appel refresh un booléen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `adapter`      | non            | texte                   | aucun  | Un adaptateur intégré, par son nom, utilisé à la place de `class`, `add`, `list` et `refresh`. Les adaptateurs sont `enderio_xml` (voir Machines Ender IO plus bas), `thermalexpansion_native` (machines Thermal Expansion), `chisel_native`, `draconicevolution_native`, `industrialforegoing_native` (les trois sections après Thermal Expansion) et `appliedenergistics2_native` (machines Applied Energistics 2), `ic2classic_native` (machines IndustrialCraft 2 Classic), `extrautils2_native` (machines Extra Utilities 2), `botania_native` (Botania), `astralsorcery_native` (Astral Sorcery), `armorplus_native` (établis ArmorPlus), `avaritia_native` (table d'artisanat extrême d'Avaritia), `extendedcrafting_native` (table Extended Crafting et Ender Crafter), `betterwithmods_native` (enclume de Better With Mods), `pyrotech_native` (réglages Pyrotech), `quarryplus_native` (Quarry Plus), `advancedmortars_native` (Advanced Mortars), `advancedrocketry_native` (Advanced Rocketry) et `alchemistry_native` (électrolyseur Alchemistry) ; un nom inconnu, ou dont le mod n'est pas chargé, est consigné et le pont est ignoré |
| `machine`      | avec `adapter` | texte                   | aucun  | La machine que l'adaptateur alimente. Pour `enderio_xml`, c'est `alloying`, `sagmilling`, `enchanting`, `slicing`, `fermenting`, `grinding`, `soulbinding`, `tanking`, `fuel` ou `coolant` ; les autres adaptateurs listent les leurs dans leur propre section                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |

`inherit` est une clé de pont de plus : une liste d'étapes. Elle ne sert pas aux ponts d'adaptation.

| Clé         | Obligatoire                       | Valeur                        | Défaut | Ce qu'il fait                                                                                                                                                                |
| ----------- | --------------------------------- | ----------------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `when`      | oui                               | nom de membre                 | aucun  | Un membre `true` ou `false` de l'entrée de recette du pack. Quand il vaut `false` ou manque, l'étape est sautée                                                              |
| `into`      | oui                               | id de pont                    | aucun  | Le pont qui reçoit la copie                                                                                                                                                  |
| `from`      | non                               | `add` ou `previous`           | `add`  | Ce dont part l'étape : la recette qui vient d'être ajoutée, ou ce que la dernière étape exécutée a produit                                                                   |
| `transform` | l'une de cette clé et `native`    | objet avec `class` et `field` | aucun  | Une `Function` statique dans le code du mod, qui prend la recette source et renvoie la nouvelle                                                                              |
| `prefix`    | avec `transform`                  | texte                         | aucun  | La copie est enregistrée sous `<namespace>:<prefix>/<path>` de la source, donc la source a besoin d'un nom de registre                                                       |
| `native`    | l'une de cette clé et `transform` | nom                           | aucun  | Une étape intégrée à RDPL, sans `prefix`. Elle sert aux ponts livrés avec RDPL ; un pack utilise normalement `transform`                                                     |
| `if`        | non                               | objet                         | aucun  | Membres d'entrée supplémentaires, chacun avec une valeur ou une liste de valeurs admises, sans tenir compte de la casse. Tous doivent correspondre, sinon l'étape est sautée |

Lorsque la machine dans laquelle une étape entre n'est pas chargée, ou qu'une étape ne produit rien, les étapes restantes ne s'exécutent pas.

Un mod qui garde un cache de recherche à côté de sa liste de recettes doit voir ce cache reconstruit après que RDPL a modifié la liste, sans quoi une recette retirée continue de fonctionner. Une liste `refresh` peut le faire. Un appel avec `each` nomme un chemin, écrit comme le serait un champ de `list`, qui donne une collection, et sa `method` s'exécute une fois pour chaque élément de celle-ci. Chaque argument d'un tel appel est `name:each`, qui fournit l'élément lui-même, et `then` n'est pas permis sur lui. Les ponts de machines IC2 livrés vident les deux caches du gestionnaire et réajoutent chaque recette restante :

```json
{
  "refresh": [
    { "method": "macerator.recipeCache#clear" },
    { "method": "macerator.uncacheableRecipes#clear" },
    { "each": "macerator.recipes.values()", "method": "macerator#addToCache", "args": ["recipe:each"] }
  ]
}
```

Quatre clés de `list` changent la façon dont le magasin est lu. Elles vont à côté de `field` : le `field`, le `input` et l'`output` de la liste nomment toujours le magasin et ses entrées.

```json
{
  "id": "mypack:reservoir",
  "requires": ["mypack"],
  "class": "com.example.oil.Reservoirs",
  "list": { "field": "reservoirList", "by": "key", "input": ["name"], "output": ["fluid"] },
  "add": { "method": "addReservoir", "args": ["name:string", "fluid:string", "weight:int"] }
}
```

| Clé       | Valeur                                   | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| --------- | ---------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `by`      | `key`                                    | Le magasin est une map dont les clés sont les recettes et dont les valeurs ne sont qu'un poids ou une quantité. Les entrées sont lues, mises en correspondance et retirées par clé, et une paire retirée est remise entière au rechargement. Un ajout doit passer par `method`, et cette méthode doit mettre la paire elle-même ; `new` dans une telle map n'est pas pris en charge. Un champ qui n'est pas une map est consigné et la clé ignorée                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `entries` | nom de classe                            | Seules les entrées de cette classe sont lues, mises en correspondance et retirées ; toute autre entrée du magasin est laissée en place. À utiliser quand un mod garde plusieurs sortes de recettes dans une même liste. Une classe introuvable est consignée et toutes les entrées sont lues                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `kind`    | `forge_registry`                         | `field` est un registre Forge statique. RDPL le dégèle, enregistre chaque objet ajouté et retire en modifiant les tables propres au registre, puis le regèle s'il était gelé. L'objet ajouté a besoin d'un nom de registre, donc son `add` en fixe un par un appel `then` à `setRegistryName`. Un rechargement remet les entrées retirées et supprime les ajoutées. Le nom est un texte `espace:nom` complet, et un ajout dont le nom est déjà enregistré est consigné et ignoré. Les variantes qu'un mod dérive lui-même, comme les copies en brique et mécaniques de Pyrotech, sont des ajouts séparés. Un registre sauvegardé avec le monde et synchronisé avec les joueurs garde les entrées ajoutées : chaque client a besoin du même pack, et retirer le pack d'un monde existant fait demander à Forge quoi faire des entrées manquantes. Il ne peut pas être combiné avec `by` |
| `sort`    | chemin, avec `-` devant pour décroissant | Un chemin, écrit comme dans `input` et `output`, vers un nombre sur chaque entrée d'un magasin de liste. Après les ajouts, la liste est triée par lui, en gardant l'ordre des entrées égales. Un chemin qui ne donne aucun nombre est consigné et l'ordre reste tel quel. Un rechargement annule le tri avant de remettre les autres entrées                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |

Dans un chemin `input` ou `output`, un segment peut donner plusieurs noms séparés par `|`, comme `getMatchingStacks|func_193365_a()`. RDPL les essaie dans l'ordre sur l'entrée et prend le premier qui existe, comme champ ou comme méthode, ce qui permet à un même fichier de pont de marcher sur une copie de développement comme sur une version publiée d'un mod. Le `()` à la fin marque le segment entier comme un appel de méthode. Il en va de même pour un genre `lookup`, écrit `lookup:<class>.<name>|<name>`, qui prend la première méthode statique publique de ce nom acceptant un texte. Rien n'est consigné, sauf si aucun nom n'existe.

Les types `pattern` et `map` prennent des structures JSON. Cette entrée `machine_recipes` pour les ponts livrés `forestry:carpenter` et `forestry:centrifuge` écrit une grille de forme et une map des sorties vers leurs chances :

```json
{
  "bridge": "forestry:carpenter",
  "add": [
    {
      "packagingTime": 50,
      "box": "minecraft:paper",
      "product": "minecraft:book",
      "materials": { "rows": ["PP", "P "], "key": { "P": "#paper" } }
    }
  ]
}
```

```json
{
  "bridge": "forestry:centrifuge",
  "add": [
    {
      "timePerItem": 20,
      "resource": "minecraft:string",
      "products": { "minecraft:wool 0": 0.5, "minecraft:feather": 0.25 }
    }
  ]
}
```

Chaque entrée de `args` est `name:kind`, comme `output:stack`. Un `?` après le type, comme dans `energy:int?`, marque un argument facultatif ; il est omis quand l'entrée de `machine_recipes` ne le nomme pas. Un `?=<valeur>` après le type, comme dans `chance:int?=0`, donne la valeur à utiliser quand l'entrée ne la nomme pas. Une valeur par défaut de liste est un tableau JSON, comme dans `output:list:stack?=[]`. Une valeur par défaut de map suit le type de valeur après un `=`, comme dans `products:map:stack:float=1.0`, et s'applique à une clé dont la valeur est `null` ou omise. Un intervalle vient en dernier, après une valeur par défaut, comme dans `chance:int?=0@0..100` ; il est inclusif, une extrémité peut être omise (`int@1..`), et il n'est vérifié que sur les arguments `int`, `long` et `float`. Une valeur hors de l'intervalle est consignée par `<name> is X, which is outside the range a..b, skipping it` et l'entrée est ignorée. Un argument facultatif écrit `null` dans une entrée de `machine_recipes` passe `null` à l'appel, pour un mod qui n'accepte aucune valeur à cet endroit ; un argument de liste ne peut pas prendre `null`. Quand les constructeurs d'un mod ne prennent que la forme courte ou la forme complète, les arguments facultatifs sont donnés ensemble ou pas du tout : `chops` et `quantities` de `pyrotech:chopping_block` sont tous deux nommés ou tous deux omis.

```json
{
  "add": { "method": "addRecipe", "args": ["output:list:stack?=[]", "products:map:stack:float=1.0", "chance:int?=0@0..100", "energy:int@1.."] }
}
```

| Type               | Prend                                                                                                                                                                                                                                                                                                                                                                                                                                 | Exemple                                                                                                      |
| ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------ |
| `stack`            | Un nom d'objet, avec une métadonnée et une quantité facultatives après un espace : `4*2` est la métadonnée 4 et la quantité 2. Un nom du dictionnaire des minerais écrit `#ore`, qui se développe comme décrit sous le tableau. Des accolades après la quantité contiennent du SNBT que la pile conserve, comme dans `minecraft:stick 0*1 {Unbreakable:1b}`. Le texte `empty` donne une pile vide                                     | `minecraft:dye 4*2`                                                                                          |
| `ingredient`       | Un objet comme pour `stack`, un nom du dictionnaire des minerais, ou plusieurs objets séparés par `\|`, qui conviennent comme un seul ingrédient. Là où le constructeur prend l'`Ingredient` de Minecraft, un nom de minerai fait un ingrédient de minerai, et des objets joints par `\|` en font un qui accepte l'un d'eux                                                                                                           | `#ingotIron` ou `minecraft:coal\|minecraft:charcoal`                                                         |
| `fluid`            | Un nom de fluide, avec une quantité facultative en millibuckets après un espace. La quantité est 1000 si elle est omise                                                                                                                                                                                                                                                                                                               | `water 250`                                                                                                  |
| `int`              | Un nombre entier. Il remplit aussi un paramètre byte ou short, et une valeur hors de cette plage est une erreur                                                                                                                                                                                                                                                                                                                       | `6400`                                                                                                       |
| `long`             | Un nombre entier jusqu'à la plage d'un long. Il remplit aussi un paramètre int, dont la plage est vérifiée. Une valeur qui n'est pas un long est consignée et l'entrée est ignorée                                                                                                                                                                                                                                                    | `9000000000`                                                                                                 |
| `float`            | Un nombre, décimales permises                                                                                                                                                                                                                                                                                                                                                                                                         | `0.5`                                                                                                        |
| `block`            | Un nom de bloc. L'argument est le bloc, et non un état ; une métadonnée se donne comme argument `int` séparé                                                                                                                                                                                                                                                                                                                          | `minecraft:log`                                                                                              |
| `registry`         | Un nom cherché dans le registre Forge qui contient la classe, écrit `registry:<class>` ; la classe est le type d'entrée du registre. Un nom inconnu est consigné et l'entrée est ignorée. La recette doit être ajoutée plus tôt, donc un pont qui nomme les entrées d'un autre pont doit être trié après lui                                                                                                                          | `"name:registry:<class>"`                                                                                    |
| `crafting`         | Une recette d'artisanat vanilla pour une grille 3 x 3, écrite comme un objet au format de table partagé : `pattern` et `key` pour une recette à forme, ou `ingredients` pour une recette sans forme, plus `output` (`mod:item meta*count`). L'argument est la recette, pour un paramètre qui prend `IRecipe`                                                                                                                          | `{ "pattern": ["XX", "XX"], "key": { "X": "minecraft:cobblestone" }, "output": "minecraft:stonebrick 0*4" }` |
| `string`           | Un texte. Un paramètre qui prend un ResourceLocation reçoit le texte lu comme tel                                                                                                                                                                                                                                                                                                                                                     | `"metal"`                                                                                                    |
| `boolean`          | `true` ou `false`                                                                                                                                                                                                                                                                                                                                                                                                                     | `true`                                                                                                       |
| `enum`             | Le nom d'une constante du type enum du paramètre, dans n'importe quelle casse                                                                                                                                                                                                                                                                                                                                                         | `"HIGH"`                                                                                                     |
| `list`             | Une liste JSON dont les entrées prennent le type après les deux-points, écrit `list:<kind>`. Une valeur par défaut est un tableau JSON, comme dans `?=[]`                                                                                                                                                                                                                                                                             | `"additives:list:ingredient"`                                                                                |
| `lookup`           | Un texte passé à une méthode statique publique, écrit `lookup:<class>.<method>`, qui prend un texte. L'objet qu'elle renvoie est l'argument. Un résultat `null` est consigné et l'entrée est ignorée                                                                                                                                                                                                                                  | `"gas:lookup:<class>.<method>"`                                                                              |
| `field:<Class>`    | Le nom d'un champ statique public de la classe, écrit `field:<fully.qualified.Class>`. La valeur du champ est l'argument et doit convenir au paramètre. Un défaut est un nom entre guillemets. Un nom sans champ de ce type est consigné et l'entrée est ignorée                                                                                                                                                                      | `"lensDefaultConversion"`                                                                                    |
| `pattern`          | Une grille de forme pour un paramètre qui prend un `Object[]` dans la forme vanilla de recette de forme. Un objet avec `rows`, une liste de textes, une par ligne de la grille, et `key`, un objet qui associe chaque symbole d'un caractère utilisé dans les lignes à un `ingredient` (un objet, ou un nom du dictionnaire des minerais). Un espace dans une ligne n'a pas besoin de clé et désigne un emplacement vide              | `{ "rows": ["II", "I "], "key": { "I": "minecraft:iron_ingot" } }`                                           |
| `map`              | Un objet JSON ou une liste de paires, écrit `map:<key kind>:<value kind>`. Le type de clé est un type simple, comme `stack` ; le type de valeur peut être n'importe quel type, donc `map:stack:float` associe des objets à des nombres. En objet, les clés sont les textes de clé ; en liste de paires, chaque entrée est `[key, value]`. Une valeur par défaut suit le type de valeur après un `=`, comme dans `map:stack:float=1.0` | `"products:map:stack:float"` avec `{ "minecraft:string": 0.5 }` ou `[["minecraft:string", 0.5]]`             |
| `entity`           | Un identifiant d'entité, qui devient la classe de l'entité. Un identifiant inconnu est consigné et l'entrée est ignorée. Le paramètre doit prendre une classe                                                                                                                                                                                                                                                                         | `minecraft:zombie`                                                                                           |
| `entity_predicate` | Un identifiant d'entité, que la recette prend comme un test qui correspond à ce type d'entité. Un identifiant inconnu est consigné et l'entrée est ignorée                                                                                                                                                                                                                                                                            | `minecraft:zombie`                                                                                           |
| `predicate`        | Un texte d'ingrédient, comme le prend `ingredient`, construit comme un prédicat sur les piles d'objets qui accepte tout objet que l'ingrédient accepte                                                                                                                                                                                                                                                                                | `minecraft:nether_star`                                                                                      |
| `object`           | Écrit comme un objet, pas comme un texte : `name`, `kind` à `object`, `class` et `args`. L'argument est construit par le constructeur de `class` à partir de ses propres `args`, et `optional` peut être défini                                                                                                                                                                                                                       | `{ "name": "left", "kind": "object", "class": "<class>", "args": [] }`                                       |
| `objects`          | Écrit comme un objet, comme `object`, avec `kind` à `objects`. La valeur de `machine_recipes` est une liste JSON d'objets, et chacun est construit par le constructeur de `class` à partir de `args`. L'argument est une liste quand l'appel prend une `List`, et un tableau de cette classe quand il prend des varargs ; quand les deux conviennent, c'est la version `List` qui est choisie                                         | `{ "name": "outputs", "kind": "objects", "class": "<class>", "args": ["name:string", "amount:int"] }`        |

Un nom `#ore` donné comme pile se développe en une recette pour chaque objet sous ce nom de minerai, et la pile garde le SNBT écrit après sa quantité. Le développement touche aussi une `list` de piles, et les piles dans les arguments `object` et `objects` et dans les listes de ceux-ci, avec une recette par combinaison.

Les ponts Mekanism livrés utilisent `lookup` pour leurs arguments de type de gaz et d'infusion.

```json
{
  "bridge": "mekanism:osmium_compressor",
  "add": [
    { "input": "minecraft:glowstone_dust", "output": "minecraft:glowstone" }
  ]
}
```

Certains ponts Mekanism et Tinkers' Construct prennent des clés que les autres ponts de leur mod ne prennent pas. Leurs listes complètes de clés se trouvent dans la [référence](11-reference.md).

| Pont                                                         | Remarques                                                                                                                                                                                                                                                                     |
| ------------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mekanism:smelter`                                           | L'Aciérie énergisée. `input` et `output` sont des piles ; `add` et `remove` fonctionnent tous deux.                                                                                                                                                                           |
| `mekanism:osmium_compressor`, `mekanism:purification`        | `gas` est facultatif. Sans lui, la recette utilise le gaz par défaut de la machine.                                                                                                                                                                                           |
| `mekanism:gas_conversion`                                    | Fait compter un objet ou un nom de minerai comme un gaz. `item` ou `ore`, l'un des deux ; `gas`, un nom de gaz ; `amount`, un entier. Un `remove` retire l'entrée de la table de conversion, mais la laisse dans la liste d'affichage propre à Mekanism (`gasToIngredients`). |
| `tconstruct:melting`, `tconstruct:melting_ore`               | `temperature` est facultatif et correspond à la température brute de Tinkers. Sans lui, la recette prend la température par défaut de Tinkers.                                                                                                                                |
| `tconstruct:entity_melting`, `tconstruct:entity_melting_key` | Les deux ajoutent la même recette. Un `remove` dans `entity_melting` se fait par le `fluid` ; un `remove` dans `entity_melting_key` se fait par l'identifiant `entity`.                                                                                                       |
| `tconstruct:casting_table`, `tconstruct:casting_basin`       | Une entrée `remove` correspond sur le `cast`.                                                                                                                                                                                                                                 |

### Machines Ender IO

Ender IO lit ses recettes en XML, donc ses ponts livrés utilisent l'adaptateur `enderio_xml` à la place de `class`, `add` et `list`. RDPL écrit chaque entrée `add` comme un XML de recette Ender IO et la remet au chargeur propre à Ender IO, et retire une entrée `remove` de la liste active de la machine.

```json
{
  "bridge": "enderio:alloysmelter",
  "remove": [
    { "output": "enderio:item_alloy_ingot 3" }
  ],
  "add": [
    { "input": ["minecraft:iron_ingot", "#dustRedstone"], "output": "mypack:red_iron", "energy": 3000, "exp": 0.2, "level": "advanced" }
  ]
}
```

| Pont                       | Machine            | Clés d'entrée                                                                                                                                                                                                                                                                                                                                                                       |
| -------------------------- | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enderio:alloysmelter`     | Alloy Smelter      | `input`, un à trois objets ; `output`, un objet ; `energy`, facultatif, 5000 par défaut (une valeur inférieure à 1 utilise 5000) ; `exp`, facultatif, 0 par défaut, ramené à 0 quand il est inférieur à 0 et conservé quand il est supérieur à 1 ; `level`, facultatif, `any`, `simple`, `normal` ou `advanced`, le niveau de l'Alloy Smelter qui peut l'exécuter, `any` par défaut |
| `enderio:sagmill`          | SAG Mill           | `input`, un objet ; `output`, un à quatre objets ; `energy`, facultatif, 5000 par défaut (une valeur inférieure à 1 utilise 5000) ; `chance`, un nombre de 0 à 1, ou une liste de ces nombres, un par sortie dans l'ordre, 1 par défaut ; `bonus`, `none`, `multiply_output` ou `chance_only`, `none` par défaut ; `level`, facultatif, `simple`, `normal` ou `advanced`            |
| `enderio:sagmill_grinding` | SAG Mill (broyage) | `input`, un objet sans quantité ; `duration`, entier supérieur à 0 ; `chance`, `power` et `grinding`, multiplicateurs supérieurs à 0, chacun facultatif avec 1 par défaut ; les valeurs supérieures à 5 sont ramenées à 5                                                                                                                                                           |
| `enderio:enchanter`        | Enchanter          | `input`, un objet dont la quantité est le montant par niveau ; `enchantment`, un identifiant d'enchantement ; `cost` supérieur à 0, 1 par défaut, le multiplicateur de coût                                                                                                                                                                                                         |
| `enderio:slicensplice`     | Slice'n'Splice     | `input`, un à six objets ; `output`, un objet ; `energy`, facultatif, 5000 par défaut (une valeur inférieure à 1 utilise 5000) ; `xp`, facultatif, l'expérience que donne la sortie, 0 par défaut (une valeur inférieure à 0 utilise 0)                                                                                                                                             |
| `enderio:soulbinder`       | Soul Binder        | `input`, un objet ; `output`, un objet ; `entity`, un identifiant d'entité ou une liste de ces identifiants, les âmes qu'accepte la recette (un identifiant inconnu fait ignorer l'entrée) ; `energy`, facultatif, 5000 par défaut ; `levels`, facultatif, de 1 à 100, 2 par défaut, les niveaux d'expérience que coûte la recette                                                  |
| `enderio:tank`             | Tank               | `type`, `fill` ou `empty` ; `input`, un objet ; `fluid`, un texte comme `"water 500"`, quantité par défaut 1000 ; `output`, facultatif, un objet                                                                                                                                                                                                                                    |
| `enderio:fuel`             | Fuel               | `fluid`, un nom de fluide ; `perTick`, nombre entier supérieur à 0, la quantité brûlée à chaque tick ; `ticks`, nombre entier supérieur à 0, la durée de combustion d'une portion                                                                                                                                                                                                   |
| `enderio:coolant`          | Coolant            | `fluid`, un nom de fluide ; `amount`, un nombre supérieur à 0, la valeur de refroidissement du fluide                                                                                                                                                                                                                                                                               |
| `enderio:vat`              | Vat                | `input`, un ou deux objets, un par emplacement, quantité 1 chacun ; `inputFluid` et `outputFluid`, un texte comme `"water 500"`, les deux quantités supérieures à 0 ; `energy`, facultatif, 5000 par défaut                                                                                                                                                                         |

Un objet s'écrit comme pour `stack`, ou comme un nom du dictionnaire des minerais commençant par `#`. Une entrée avec un mauvais nombre, un objet ou un enchantement inconnu, ou un nom de minerai sans objet, est consignée et ignorée avant qu'Ender IO la voie, car Ender IO arrête le jeu sur une recette qu'il ne peut pas lire aussi tard. L'Enchanter indexe une recette sur son entrée : une recette ajoutée dont l'entrée est déjà utilisée par une recette Ender IO remplace cette recette ; un rechargement la rétablit.

`enderio:sagmill_grinding` prend un objet comme `input` sans quantité, et une entrée `remove` correspond sur `input`.

```json
{
  "bridge": "enderio:soulbinder",
  "remove": [
    { "input": "enderio:item_soul_vial", "output": "enderio:item_soul_vial" }
  ],
  "add": [
    { "input": "minecraft:emerald", "output": "mypack:soul_gem", "entity": ["minecraft:villager", "minecraft:witch"], "energy": 20000, "levels": 4 }
  ]
}
```

Le `remove` du Soul Binder correspond aux piles d'objets `input` et `output`. Le `remove` du Tank correspond à l'objet avec le fluide, qui se trouve dans `input` pour une recette `fill` et dans `output` pour une recette `empty`. `enderio:fuel` et `enderio:coolant` retirent avec `{ "input": "<nom du fluide>" }`. Le `remove` du Vat liste dans `input` un objet par emplacement et le fluide d'entrée, et dans `output` le seul fluide de sortie ; les recettes Vat livrées par Ender IO lisent le fluide d'entrée comme 1000 quel que soit le multiplicateur de l'objet, donc nommez le fluide sans quantité.

### Machines Thermal Expansion

Les ponts Thermal Expansion ne se chargent que lorsque Thermal Expansion est installé. Leurs entrées `add` prennent pour clés les arguments de méthode de recette propres à la machine, et une entrée `remove` retire une recette de la liste active de la machine.

```json
{
  "bridge": "thermalexpansion:pulverizer",
  "remove": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel" }
  ],
  "add": [
    { "energy": 4000, "input": "minecraft:iron_ore", "output": "mypack:iron_dust", "secondary": "minecraft:gravel", "chance": 10 }
  ]
}
```

Une entrée de mob sur `thermalexpansion:centrifuge_mobs` nomme une entité, et un pont d'ensemble comme `thermalexpansion:food` ne prend qu'un `input`.

```json
{
  "bridge": "thermalexpansion:centrifuge_mobs",
  "remove": [
    { "input": "minecraft:zombie" }
  ],
  "add": [
    { "entity": "minecraft:cow", "xp": 100, "output": ["minecraft:leather", "minecraft:beef"], "chance": [50, 25] }
  ]
}
```

```json
{
  "bridge": "thermalexpansion:fossil_fuel",
  "add": [
    { "input": "creosote" }
  ]
}
```

| Pont                                        | Machine                             | Clés d'entrée                                                                                                                                                                                                                                                                                                                                                        |
| ------------------------------------------- | ----------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `thermalexpansion:pulverizer`               | Pulverizer                          | `energy`, entier, facultatif, 4000 par défaut ; `input`, un objet ; `output`, un objet ; `secondary`, un objet, facultatif, `empty` par défaut ; `chance`, entier, facultatif, 0 par défaut                                                                                                                                                                          |
| `thermalexpansion:sawmill`                  | Sawmill                             | `energy`, entier, facultatif, 2000 par défaut ; `input`, un objet ; `output`, un objet ; `secondary`, un objet, facultatif, `empty` par défaut ; `chance`, entier, facultatif, 0 par défaut                                                                                                                                                                          |
| `thermalexpansion:furnace`                  | Redstone Furnace                    | `energy`, entier, facultatif, 2000 par défaut ; `input`, un objet ; `output`, un objet                                                                                                                                                                                                                                                                               |
| `thermalexpansion:furnace_pyrolysis`        | Pyrolyzer                           | `energy`, entier, facultatif, 2000 par défaut ; `input`, un objet ; `output`, un objet ; `creosote`, entier, facultatif, 0 par défaut                                                                                                                                                                                                                                |
| `thermalexpansion:charger`                  | Charger                             | `energy`, entier, facultatif, 8000 par défaut ; `input`, un objet ; `output`, un objet                                                                                                                                                                                                                                                                               |
| `thermalexpansion:smelter`                  | Induction Smelter                   | `energy`, entier, facultatif, 4000 par défaut ; `primaryInput`, un objet ; `secondaryInput`, un objet ; `primaryOutput`, un objet ; `secondaryOutput`, un objet, facultatif, `empty` par défaut ; `secondaryChance`, entier, facultatif, 0 par défaut                                                                                                                |
| `thermalexpansion:insolator`                | Phytogenic Insolator                | `energy`, entier, facultatif, 4800 par défaut ; `primary`, un objet ; `secondary`, un objet ; `output`, un objet ; `water`, entier, facultatif, 0 par défaut ; `byproduct`, un objet, facultatif, `empty` par défaut ; `chance`, entier, facultatif, 0 par défaut, au moins 0 ; `type`, enum, facultatif, `STANDARD` par défaut                                      |
| `thermalexpansion:crucible`                 | Magma Crucible                      | `energy`, entier, facultatif, 8000 par défaut ; `input`, un objet ; `output`, un fluide                                                                                                                                                                                                                                                                              |
| `thermalexpansion:brewer`                   | Alchemical Imbuer                   | `energy`, entier, facultatif, 4800 par défaut ; `input`, un objet ; `inputFluid`, un fluide ; `outputFluid`, un fluide                                                                                                                                                                                                                                               |
| `thermalexpansion:compactor_plate`          | Compactor (plate)                   | `energy`, entier, facultatif, 4000 par défaut ; `input`, un objet ; `output`, un objet ; `mode`, enum, facultatif, le mode propre au fichier (PLATE) par défaut                                                                                                                                                                                                      |
| `thermalexpansion:compactor_coin`           | Compactor (coin)                    | `energy`, entier, facultatif, 4000 par défaut ; `input`, un objet ; `output`, un objet ; `mode`, enum, facultatif, le mode propre au fichier (COIN) par défaut                                                                                                                                                                                                       |
| `thermalexpansion:compactor_gear`           | Compactor (gear)                    | `energy`, entier, facultatif, 4000 par défaut ; `input`, un objet ; `output`, un objet ; `mode`, enum, facultatif, le mode propre au fichier (GEAR) par défaut                                                                                                                                                                                                       |
| `thermalexpansion:transposer_fill`          | Fluid Transposer (fill)             | `energy`, entier, facultatif, 400 par défaut ; `input`, un objet ; `output`, un objet, facultatif, `empty` par défaut ; `fluid`, un fluide ; `chance`, entier, facultatif, 0 par défaut, de 0 à 100 ; `reversible`, booléen, facultatif, `false` par défaut                                                                                                          |
| `thermalexpansion:transposer_extract`       | Fluid Transposer (extract)          | `energy`, entier, facultatif, 400 par défaut ; `input`, un objet ; `output`, un objet, facultatif, `empty` par défaut ; `fluid`, un fluide ; `chance`, entier, facultatif, 0 par défaut, de 0 à 100 ; `reversible`, booléen, facultatif, `false` par défaut                                                                                                          |
| `thermalexpansion:centrifuge`               | Centrifuge                          | `energy`, entier, facultatif, 2000 par défaut ; `input`, un objet ; `output`, une liste d'objets ; `chance`, une liste d'entiers de 0 à 100, facultatif, 100 par défaut pour chaque sortie ; `fluid`, un fluide, facultatif                                                                                                                                          |
| `thermalexpansion:centrifuge_mobs`          | Centrifuge (mobs)                   | `energy`, entier, facultatif, 2000 par défaut ; `input`, un objet ; `output`, une liste d'objets ; Soit `energy`, entier, facultatif, 2000 par défaut ; `input`, un objet ; `output`, une liste d'objets ; `chance`, une liste d'entiers, obligatoire ; `fluid`, un fluide, facultatif. Ou, avec une clé `entity`, une recette morb comme dans le tableau ci-dessous |
| `thermalexpansion:compactor_all`            | Compactor (all modes)               | `energy`, entier, facultatif, 4000 par défaut ; `input`, un objet ; `output`, un objet ; `mode`, enum, facultatif, le mode propre au fichier (ALL) par défaut                                                                                                                                                                                                        |
| `thermalexpansion:fossil_fuel`              | Fractionating Still (fossile)       | `input`, un fluide                                                                                                                                                                                                                                                                                                                                                   |
| `thermalexpansion:bio_fuel`                 | Fractionating Still (bio)           | `input`, un fluide                                                                                                                                                                                                                                                                                                                                                   |
| `thermalexpansion:food`                     | Redstone Furnace (nourriture)       | `input`, un objet                                                                                                                                                                                                                                                                                                                                                    |
| `thermalexpansion:fertilizer`               | Phytogenic Insolator (verrouillage) | `input`, un objet                                                                                                                                                                                                                                                                                                                                                    |
| `thermalexpansion:flux`                     | Induction Smelter (verrouillage)    | `input`, un objet                                                                                                                                                                                                                                                                                                                                                    |
| `thermalexpansion:arcana`                   | Arcane Ensorcellator (verrouillage) | `input`, un objet                                                                                                                                                                                                                                                                                                                                                    |
| `thermalexpansion:reactant_fluid_elemental` | Reactant Dynamo (fluides)           | `input`, un fluide                                                                                                                                                                                                                                                                                                                                                   |
| `thermalexpansion:refinery`                 | Fractionating Still                 | `energy`, entier, facultatif, 5000 par défaut ; `input`, un fluide ; `output`, un fluide ; `item`, un objet, facultatif, `empty` par défaut ; `chance`, entier, facultatif, 0 par défaut                                                                                                                                                                             |
| `thermalexpansion:refinery_potion`          | Fractionating Still (potion)        | `energy`, entier, facultatif, 5000 par défaut ; `input`, un fluide ; `output`, un fluide ; `item`, un objet, facultatif, `empty` par défaut ; `chance`, entier, facultatif, 0 par défaut, de 0 à 100                                                                                                                                                                 |
| `thermalexpansion:enchanter`                | Arcane Ensorcellator                | `energy`, entier, facultatif, 4000 par défaut ; `primaryInput`, un objet ; `secondaryInput`, un objet ; `output`, un objet ; `experience`, entier, facultatif, 500 par défaut ; `type`, enum, facultatif, `STANDARD` par défaut                                                                                                                                      |
| `thermalexpansion:factorizer`               | Pneumatic Servo                     | `input`, un objet ; `output`, un objet ; `reverse`, booléen, facultatif, `false` par défaut                                                                                                                                                                                                                                                                          |
| `thermalexpansion:factorizer_reverse`       | Pneumatic Servo (reverse)           | `input`, un objet ; `output`, un objet ; `reverse`, booléen, facultatif, `true` par défaut                                                                                                                                                                                                                                                                           |
| `thermalexpansion:reactant`                 | Reactant Dynamo                     | `reactant`, un objet ; `fluid`, un fluide ; `energy`, entier, facultatif, 100000 par défaut, de 10000 à 200000000                                                                                                                                                                                                                                                    |
| `thermalexpansion:reactant_elemental`       | Reactant Dynamo (elemental)         | `reactant`, un objet ; `fluid`, un fluide ; `energy`, entier, de 10000 à 200000000, obligatoire                                                                                                                                                                                                                                                                      |

Une entrée `remove` correspond sur `input` et `output`, et les ponts Reactant ne retirent que par `input` (`reactant`). Les clés marquées facultatives peuvent être omises ; toutes les autres sont requises. Une entrée de mob sur `centrifuge_mobs` prend `entity`, un identifiant d'entité que Thermal Expansion accepte comme morb ; `xp`, entier, facultatif, 0 par défaut ; `energy`, entier, facultatif, 4000 par défaut ; `output`, une liste d'objets ; `chance`, une liste d'entiers, un pour chaque sortie ; et `fluid`, un fluide, facultatif. Quand `fluid` est omis et que `xp` est supérieur à 0, le fluide est de l'expérience à `xp` fois 20. Elle ajoute à la fois la recette morb standard et la recette réutilisable, et une entrée `remove` sur `centrifuge_mobs` peut nommer l'identifiant de l'entité comme son `input` pour retirer les deux. Les sept ponts d'ensemble (`fossil_fuel`, `bio_fuel`, `food`, `fertilizer`, `flux`, `arcana`, `reactant_fluid_elemental`) ajoutent ou retirent un seul `input` dans les listes propres à Thermal Expansion des fluides valides et des objets verrouillés, et un fluide s'écrit par son nom. `{ "all": true }` vide l'une de ces tables. Les ponts `transposer_fill`, `insolator` et `refinery_potion` remplacent une recette ayant la même clé au lieu de refuser l'ajout. Les `chance` de `transposer_extract`, `transposer_fill` et `refinery_potion` vont de 0 à 100, et le `chance` de `insolator` va de 0 ou plus.

L'adaptateur `thermalexpansion_native` atteint une machine Thermal Expansion par son nom plutôt que par une classe, donc le pont nomme une `machine` à la place de `class`, `add` et `list`. Les 21 ponts qui prennent une recette par leurs propres arguments de méthode ou qui modifient une des listes de Thermal Expansion, `compactor_plate`, `compactor_coin`, `compactor_gear`, `compactor_all`, `factorizer`, `factorizer_reverse`, `transposer_fill`, `transposer_extract`, `insolator`, `refinery_potion`, `reactant`, `reactant_elemental`, `reactant_fluid_elemental`, `centrifuge`, `centrifuge_mobs`, `fossil_fuel`, `bio_fuel`, `food`, `fertilizer`, `flux` et `arcana`, utilisent aussi cet adaptateur. Le fichier de pont du Magmatic Dynamo définit `"id": "thermalexpansion:magmatic"`, `"requires": ["thermalexpansion"]`, `"adapter": "thermalexpansion_native"` et `"machine": "magmatic"` ; son fichier machine_recipes se lit ainsi.

```json
{
  "bridge": "thermalexpansion:magmatic",
  "remove": [
    { "input": "lava" }
  ],
  "add": [
    { "input": "creosote", "energy": 120000 }
  ]
}
```

| Machine                | Contenu                                                              | Clés d'ajout                                                            |
| ---------------------- | -------------------------------------------------------------------- | ----------------------------------------------------------------------- |
| `extruder_igneous`     | Recettes de l'Igneous Extruder                                       | `energy`, `output`, `hot`, `cold`                                       |
| `extruder_sedimentary` | Recettes du Sedimentary Extruder                                     | `energy`, `output`, `hot`, `cold`                                       |
| `precipitator`         | Recettes du Precipitator                                             | `energy`, `output`, `input`                                             |
| `fisher`               | Résultats de pêche du Fisher, pondérés                               | `output`, `weight`                                                      |
| `steam`                | Combustibles en objets pour le Steam Dynamo                          | `input`, `energy`                                                       |
| `enervation`           | Combustibles en objets pour l'Enervation Dynamo                      | `input`, `energy`                                                       |
| `numismatic`           | Combustibles en objets pour le Numismatic Dynamo                     | `input`, `energy`                                                       |
| `lapidary`             | Combustibles en gemmes pour le Lapidary Dynamo                       | `input`, `energy`                                                       |
| `gourmand`             | Combustibles alimentaires pour le Gourmand Dynamo                    | `input`, `energy`                                                       |
| `magmatic`             | Combustibles liquides pour le Magmatic Dynamo                        | `input`, `energy`                                                       |
| `compression`          | Combustibles liquides pour le Compression Dynamo                     | `input`, `energy`                                                       |
| `coolant`              | Réfrigérants, chacun avec une valeur RF et un facteur                | `input`, `rf`, `factor`                                                 |
| `fisher_bait`          | Appâts pour le Fisher, chacun avec un multiplicateur                 | `input`, `multiplier`                                                   |
| `tapper_fertilizer`    | Engrais pour le Tapper, chacun avec un multiplicateur                | `input`, `multiplier`                                                   |
| `xp_collector`         | Catalyseurs pour le XP Collector, chacun avec de l'XP et un facteur  | `input`, `xp`, `factor`                                                 |
| `diffuser`             | Réactifs pour le Diffuser, chacun avec un amplificateur et une durée | `input`, `amplifier`, `duration`                                        |
| `tapper_item`          | Sortie de fluide pour un objet d'entrée                              | `input`, `output` (un fluide)                                           |
| `tapper_block`         | Sortie de fluide pour un bloc d'entrée                               | `input`, `output` (un fluide)                                           |
| `tapper_tree`          | Blocs de bûche et de feuillage que le Tapper lit sur un arbre        | `log`, `leaf` (un bloc sous la forme `modid:name` ou `modid:name:meta`) |

Une entrée `remove` correspond sur `input` (`output` pour `fisher`, `log` pour `tapper_tree`). Un rechargement rétablit les valeurs d'origine. La dernière entrée `fisher` et la dernière entrée `tapper_tree` ne peuvent pas être retirées, car Thermal Expansion planterait ; RDPL le consigne et garde cette entrée.

### Sculpture Chisel

L'adaptateur `chisel_native` modifie les groupes de sculpture de Chisel, les ensembles de blocs que le ciseau transforme les uns en les autres. Le pont `chisel:carving` ne se charge que si Chisel est installé. Ses entrées sont de trois sortes : une par groupe, qui a un nom et aucun résultat, une par variante, qui a un résultat et aucun nom, et une par son du groupe, qui a un nom et aucun résultat. Une entrée `remove` nomme donc un groupe, une variante ou, par le nom du groupe, son son. Chisel garde ses groupes dans plusieurs index liés, si bien que RDPL ne les modifie que par les appels propres à Chisel.

```json
{
  "bridge": "chisel:carving",
  "remove": [
    { "input": "#cobblestone" },
    { "output": "minecraft:stonebrick:1" }
  ],
  "add": [
    { "group": "mypack_marble", "output": "minecraft:stone:3" },
    { "group": "cobblestone", "output": "minecraft:glass", "order": 40 },
    { "group": "cobblestone", "sound": "minecraft:block.glass.break" }
  ]
}
```

| Clé d'entrée | Où     | Valeur                                     | Rôle                                                                                                                                                             |
| ------------ | ------ | ------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`      | remove | `#<nom de groupe>`                         | Retire le groupe entier avec ses variantes                                                                                                                       |
| `output`     | remove | objet                                      | Retire cette variante de chaque groupe qui la contient. Avec `input` égal à `#<nom du groupe>` dans la même entrée, elle ne la retire que de ce groupe           |
| `group`      | add    | texte, requis                              | Le nom du groupe. Un groupe qui n'existe pas est créé                                                                                                            |
| `output`     | add    | objet, facultatif                          | La variante à mettre dans le groupe. Omise, l'entrée ne fait que créer un groupe vide                                                                            |
| `order`      | add    | nombre entier, facultatif                  | Où la variante se classe dans le groupe. Par défaut, l'ordre le plus élevé du groupe plus 1                                                                      |
| `sound`      | add    | identifiant d'événement sonore, facultatif | Le son que joue le ciseau pour le groupe. Sans `output`, il règle le son d'un groupe existant, ou crée d'abord le groupe. Un événement sonore inconnu est refusé |

Un ajout est refusé et consigné quand le groupe existe déjà et que ni `output` ni `sound` ne sont donnés, ou quand le groupe contient déjà cet objet. Chisel ne retire pas de variantes d'un groupe construit à partir d'un nom du dictionnaire des minerais, si bien que retirer dans un tel groupe consigne le refus de Chisel lui-même. Un rechargement annule chaque ajout et chaque retrait, et remet le son modifié d'un groupe à celui qu'il avait.

### Fusion Draconic Evolution

L'adaptateur `draconicevolution_native` modifie les recettes de fusion (Fusion Crafting). Le pont `draconicevolution:fusion` ne se charge que si Draconic Evolution est installé. Chaque recette de fusion est une entrée : ses entrées sont le catalyseur et les ingrédients, sa sortie le résultat. La structure du noyau d'énergie n'en fait pas partie : ses blocs ont leur propre pont, `draconicevolution:energy_core`, sous le titre suivant.

```json
{
  "bridge": "draconicevolution:fusion",
  "remove": [
    { "output": "draconicevolution:draconic_core" }
  ],
  "add": [
    { "output": "minecraft:diamond 2", "catalyst": "minecraft:diamond", "ingredients": ["#gemEmerald", "minecraft:gold_ingot"], "energy": 20000, "tier": 1 }
  ]
}
```

| Clé d'entrée  | Où     | Valeur                                | Rôle                                                                                           |
| ------------- | ------ | ------------------------------------- | ---------------------------------------------------------------------------------------------- |
| `input`       | remove | objet ou `#<nom de minerai>`          | Correspond au catalyseur ou à n'importe quel ingrédient                                        |
| `output`      | remove | objet                                 | Correspond au résultat. Donner les deux clés pour correspondre aux deux                        |
| `output`      | add    | objet, requis                         | Le résultat                                                                                    |
| `catalyst`    | add    | objet, requis                         | L'objet de l'injecteur central                                                                 |
| `ingredients` | add    | liste d'objets ou `#<nom de minerai>` | Un ou plusieurs objets pour les injecteurs extérieurs. Un nom de minerai sans objet est refusé |
| `energy`      | add    | nombre entier, 0 ou plus              | L'énergie que coûte chaque ingrédient                                                          |
| `tier`        | add    | nombre entier de 0 à 3, facultatif    | `0` est basique et `3` est chaotique. Par défaut `0`                                           |

Le contrôle propre à Draconic Evolution peut encore refuser une recette, par exemple quand elle a trop d'ingrédients, et le refus est consigné. Un rechargement remet ce qui a été retiré et supprime ce qui a été ajouté.

### Bioréacteur et réacteur à protéines Industrial Foregoing

L'adaptateur `industrialforegoing_native` modifie les objets qu'acceptent le Bioréacteur et le Réacteur à protéines. Les ponts `industrialforegoing:bioreactor` et `industrialforegoing:protein_reactor` ne se chargent que si Industrial Foregoing est installé. Chaque entrée est un objet accepté et n'a pas de sortie.

```json
{
  "bridge": "industrialforegoing:bioreactor",
  "remove": [
    { "input": "minecraft:carrot" }
  ],
  "add": [
    { "input": "minecraft:apple" },
    { "input": "minecraft:golden_apple", "nbt": { "Foo": 1 } }
  ]
}
```

| Clé d'entrée | Où     | Valeur                            | Rôle                                                                                                                                                                                                                      |
| ------------ | ------ | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`      | remove | objet ou `#<nom de minerai>`      | Retire l'entrée qui accepte cet objet                                                                                                                                                                                     |
| `input`      | add    | objet, requis                     | L'objet que la machine accepte                                                                                                                                                                                            |
| `nbt`        | add    | composé ou texte SNBT, facultatif | Une pile avec NBT n'est acceptée que si son tag contient chaque clé et chaque valeur donnée ici. Une pile sans NBT est toujours acceptée. Omis, le NBT n'est jamais vérifié. Un composé qui ne se lit pas refuse l'entrée |

Un rechargement supprime les entrées ajoutées et remet les entrées retirées à leur place.

### Noyau d'énergie Draconic Evolution

L'adaptateur `draconicevolution_native` modifie aussi la structure du noyau d'énergie. Le pont `draconicevolution:energy_core` ne se charge que si Draconic Evolution est installé. Chaque entrée fixe le bloc qui remplace une couche d'un palier de noyau, la couche externe ou la couche interne, dans chaque noyau d'énergie de ce palier. Les couches sont celles de la version d'origine : la couche externe contient des blocs de draconium aux paliers 2 à 7 et des blocs draconiques au palier 8, et la couche interne contient des blocs de redstone aux paliers 4 à 7 et des blocs de draconium au palier 8.

```json
{
  "bridge": "draconicevolution:energy_core",
  "add": [
    { "tier": 5, "inner": "minecraft:gold_block", "outer": "minecraft:iron_block" }
  ]
}
```

| Clé d'entrée | Où  | Valeur                             | Rôle                                                                                   |
| ------------ | --- | ---------------------------------- | -------------------------------------------------------------------------------------- |
| `tier`       | add | nombre entier de 1 à 8, requis     | Le palier de noyau à modifier                                                          |
| `inner`      | add | nom de bloc enregistré, facultatif | Remplace la couche interne de ce palier. Les paliers 1 à 3 n'ont pas de blocs internes |
| `outer`      | add | nom de bloc enregistré, facultatif | Remplace la couche externe de ce palier. Le palier 1 n'a pas de blocs externes         |

Donnez `inner`, `outer` ou les deux. Un nom qui n'est pas un bloc enregistré, ou une couche que le palier n'a pas, refuse l'entrée entière et consigne la raison, et l'autre clé de cette entrée n'est pas appliquée non plus. Un rechargement annule chaque modification et remet les blocs d'origine.

### Foreuse laser Industrial Foregoing

L'adaptateur `industrialforegoing_native` modifie ce que mine la foreuse laser. Le pont `industrialforegoing:laser_drill` ne se charge que si Industrial Foregoing est installé. Chaque entrée est une rareté d'un minerai : la sortie est le minerai, et il n'y a aucune entrée. Après chaque changement, RDPL reconstruit les tables de niveaux de la foreuse comme le fait Industrial Foregoing.

```json
{
  "bridge": "industrialforegoing:laser_drill",
  "remove": [
    { "output": "minecraft:coal_ore" },
    { "lens": 4, "output": "minecraft:glowstone" },
    { "whitelist": "minecraft:mesa" }
  ],
  "add": [
    { "output": "minecraft:diamond_ore", "lens": 3, "weight": 4, "minY": 5, "maxY": 40, "whitelist": ["minecraft:plains"] }
  ]
}
```

| Clé d'entrée | Où     | Valeur                                       | Rôle                                                                                                                                           |
| ------------ | ------ | -------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `output`     | remove | objet ou `#<nom de minerai>`                 | Retire chaque rareté de ce minerai                                                                                                             |
| `lens`       | remove | nombre entier de 0 à 32767                   | Retire les raretés de chaque minerai extrait avec cette lentille, par sa valeur de métadonnée                                                  |
| `whitelist`  | remove | identifiant de biome ou liste d'identifiants | Retire les raretés dont la liste blanche contient l'un de ces biomes. Un identifiant de biome inexistant ne retire rien                        |
| `blacklist`  | remove | identifiant de biome ou liste d'identifiants | Retire les raretés dont la liste noire contient l'un de ces biomes. Un identifiant de biome inexistant ne retire rien                          |
| `output`     | add    | objet ou `#<nom de minerai>`, requis         | Le minerai. Un nom du dictionnaire des minerais utilise son premier objet                                                                      |
| `lens`       | add    | nombre entier de 0 à 32767, requis           | La lentille, par sa valeur de métadonnée, qui le mine. Si le minerai a déjà une entrée, Industrial Foregoing garde la lentille de cette entrée |
| `weight`     | add    | nombre entier, 1 ou plus, requis             | Sa probabilité face aux autres minerais à la même hauteur                                                                                      |
| `minY`       | add    | nombre entier de 0 à 255, requis             | La hauteur la plus basse à laquelle on le trouve                                                                                               |
| `maxY`       | add    | nombre entier de 0 à 255, requis             | La hauteur la plus haute. `minY` ne peut pas la dépasser                                                                                       |
| `whitelist`  | add    | liste d'identifiants de biomes, facultatif   | Les biomes où on le trouve. Omise, n'importe quel biome                                                                                        |
| `blacklist`  | add    | liste d'identifiants de biomes, facultatif   | Les biomes où on ne le trouve pas. Un identifiant de biome inexistant refuse l'entrée                                                          |

Une entrée `remove` peut contenir ensemble `output`, `input`, `lens`, `whitelist` et `blacklist`, et ne retire que les raretés qui correspondent à toutes les clés qu'elle nomme. Une entrée avec seulement `lens`, `whitelist` ou `blacklist` est valide. Un minerai sans aucune rareté est retiré de la foreuse.

Un rechargement remet les raretés retirées à leur place et supprime les ajoutées.

### Machines Applied Energistics 2

Les ponts Applied Energistics 2 ne se chargent que lorsque Applied Energistics 2 est installé. `appliedenergistics2:charger` est un pont simple. Le Broyeur, le Graveur, l'Accordage, le Canon à matière et le Stockage spatial passent par l'adaptateur `appliedenergistics2_native`, donc leurs fichiers de pont nomment une `machine` (`grinder`, `inscriber`, `attunement`, `cannon` ou `spatial`) à la place de `class`, `add` et `list`.

```json
{
  "bridge": "appliedenergistics2:grinder",
  "remove": [
    { "input": "minecraft:gravel" }
  ],
  "add": [
    { "input": "minecraft:stick", "output": "minecraft:planks 0*2", "turns": 4, "optional": "minecraft:gravel", "optional_chance": 0.3 }
  ]
}
```

| Pont                             | Machine                           | Clés d'entrée                                                                                                                                                                                                                                                                                                                                           |
| -------------------------------- | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `appliedenergistics2:charger`    | Chargeur                          | `item`, un objet ; `rate`, un nombre, qu'Applied Energistics 2 plafonne à 16000                                                                                                                                                                                                                                                                         |
| `appliedenergistics2:grinder`    | Broyeur                           | `input`, un objet ; `output`, un objet ; `turns`, nombre entier, 8 par défaut ; `optional`, un objet, facultatif ; `optional_chance`, un nombre, facultatif, 1.0 par défaut ; `second_optional`, un objet, facultatif ; `second_chance`, un nombre, facultatif, 1.0 par défaut                                                                          |
| `appliedenergistics2:inscriber`  | Graveur                           | `type`, `inscribe` ou `press`, facultatif, `press` par défaut ; `input`, une liste d'objets ou de noms de minerais ; `output`, un objet ; `top`, un objet ; `bottom`, un objet                                                                                                                                                                          |
| `appliedenergistics2:attunement` | Accordage (tunnels P2P)           | exactement un de `item` (un objet ou un nom de minerai commençant par `#`), `mod` (un identifiant de mod) ou `capability` (le nom de classe de l'interface de capacité, comme `net.minecraftforge.energy.IEnergyStorage`) ; `tunnel`, un de `ME`, `IC2_POWER`, `FE_POWER`, `REDSTONE`, `FLUID`, `ITEM`, `LIGHT`, `BUNDLED_REDSTONE`, `COMPUTER_MESSAGE` |
| `appliedenergistics2:cannon`     | Munitions du Canon à matière      | `item`, un objet (sa taille est ignorée) ; `weight`, un nombre égal ou supérieur à zéro                                                                                                                                                                                                                                                                 |
| `appliedenergistics2:spatial`    | Liste blanche du stockage spatial | `class`, le nom de classe d'une entité de bloc que le stockage spatial peut déplacer                                                                                                                                                                                                                                                                    |

Un `remove` du Chargeur prend `input`, l'objet, et rien d'autre, car le chargeur ne garde qu'une quantité par objet. Ajouter un objet qui a déjà une quantité en change la valeur, et un rechargement ne remet pas l'ancienne. Le Broyeur et le Graveur font correspondre une entrée `remove` sur `input` et `output`, et l'`input` du Graveur accepte aussi un nom de minerai commençant par `#`. Un `add` du Graveur demande au moins un de `top` et `bottom`. Le Broyeur consigne `already has a recipe` quand l'entrée est déjà prise. Un `optional_chance` ou un `second_chance` donné sans son objet est refusé. Un `remove` de l'Accordage prend `input`, l'objet, l'identifiant de mod ou le nom de classe de la capacité. Un `remove` du Canon à matière prend `input`, l'objet. Un `remove` du Stockage spatial prend `input`, le nom de classe. Ajouter un objet que l'Accordage ou le Canon à matière possède déjà remplace son ancienne valeur. Le Stockage spatial refuse une classe qui n'est pas une entité de bloc, `TileEntity` lui-même et une classe déjà sur la liste.

Une recette de Graveur retirée reste dans les listes d'entrées acceptées et d'objets facultatifs d'Applied Energistics 2, car son API ne peut pas les vider. La recette elle-même ne s'exécute plus.

### Machines Forestry

Les ponts Forestry ne se chargent que lorsque Forestry est installé. La plupart prennent la recette ou le combustible d'une machine comme arguments de leur propre appel `add`, donc une entrée nomme ces arguments comme clés. Une entrée `remove` fait correspondre l'entrée et la sortie d'une recette, et `{ "all": true }` vide la machine.

```json
{
  "bridge": "forestry:carpenter",
  "remove": [
    { "output": "minecraft:paper" }
  ],
  "add": [
    {
      "packagingTime": 50,
      "liquid": "water 250",
      "box": "minecraft:paper",
      "product": "minecraft:book",
      "materials": { "rows": ["PP", "P "], "key": { "P": "#paper" } }
    }
  ]
}
```

Les entrées des abeilles et du charbon de bois nomment les espèces par leur identifiant (uid) et les blocs par leur nom :

```json
{
  "bridge": "forestry:bee_mutation",
  "remove": [
    { "input": "forestry.speciesWintry", "output": "forestry.speciesCommon" }
  ],
  "add": [
    {
      "output": "forestry.speciesDiligent",
      "first": "forestry.speciesForest",
      "second": "forestry.speciesValiant",
      "chance": 0.2,
      "temperature": "ICY",
      "maxTemperature": "COLD",
      "time": "night"
    }
  ]
}
```

| Pont                           | Machine                                  | Clés d'entrée                                                                                                                                                                                                                       |
| ------------------------------ | ---------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `forestry:carpenter`           | Charpentier                              | `packagingTime`, entier, facultatif, 20 par défaut ; `liquid`, un fluide, facultatif ; `box`, un objet, facultatif, `empty` par défaut ; `product`, un objet ; `materials`, un `pattern`                                            |
| `forestry:centrifuge`          | Centrifugeuse                            | `timePerItem`, entier, facultatif, 20 par défaut ; `resource`, un objet ; `products`, un `map:stack:float` d'objets vers des chances ; une chance omise vaut 1.0                                                                    |
| `forestry:fabricator`          | Fabricateur thermionique                 | `plan`, un objet, facultatif, `empty` par défaut ; `molten`, un fluide ; `result`, un objet ; `pattern`, un `pattern`                                                                                                               |
| `forestry:fabricator_smelting` | Fonte du fabricateur thermionique        | `resource`, un objet ; `molten`, un fluide ; `meltingPoint`, entier                                                                                                                                                                 |
| `forestry:fermenter`           | Fermenteur                               | `resource`, un objet ; `fermentationValue`, entier, facultatif, 100 par défaut ; `modifier`, nombre décimal, facultatif, 1.0 par défaut ; `output`, un fluide ; `liquid`, un fluide, facultatif                                     |
| `forestry:fermenter_ore`       | Fermenteur (minerai)                     | `resource`, un nom du dictionnaire des minerais ; `fermentationValue`, entier, facultatif, 100 par défaut ; `modifier`, nombre décimal, facultatif, 1.0 par défaut ; `output`, un fluide ; `liquid`, un fluide, facultatif          |
| `forestry:moistener`           | Humidificateur                           | `resource`, un objet ; `product`, un objet ; `timePerItem`, entier, facultatif, 20 par défaut                                                                                                                                       |
| `forestry:squeezer`            | Presse                                   | `timePerItem`, entier, facultatif, 20 par défaut ; `resources`, une liste d'un à neuf objets ; `liquid`, un fluide ; `remnants`, un objet, facultatif, `empty` par défaut ; `chance`, entier, facultatif, 100 par défaut            |
| `forestry:still`               | Alambic                                  | `timePerUnit`, entier, facultatif, 100 par défaut ; `input`, un fluide ; `output`, un fluide                                                                                                                                        |
| `forestry:hygroregulator`      | Hygrorégulateur                          | `resource`, un fluide ; `transferTime`, entier ; `tempChange`, nombre décimal ; `humidChange`, nombre décimal                                                                                                                       |
| `forestry:squeezer_container`  | Presse (conteneurs)                      | `container`, un objet ; `time`, entier ; `remnants`, un objet ; `chance`, nombre décimal                                                                                                                                            |
| `forestry:fermenter_fuel`      | Combustible du fermenteur                | `item`, un objet ; `fermentPerCycle`, entier ; `burnDuration`, entier                                                                                                                                                               |
| `forestry:moistener_resource`  | Ressources de l'humidificateur           | `item`, un objet ; `product`, un objet ; `stage`, entier ; `moistenerValue`, entier                                                                                                                                                 |
| `forestry:rain_substrate`      | Substrats du Rainmaker                   | `item`, un objet ; `duration`, entier, facultatif ; `speed`, nombre décimal                                                                                                                                                         |
| `forestry:bronze_engine_fuel`  | Combustible du moteur de bronze          | `fluid`, un nom de fluide ; `powerPerCycle`, entier ; `burnDuration`, entier ; `dissipationMultiplier`, entier                                                                                                                      |
| `forestry:copper_engine_fuel`  | Combustible du moteur de cuivre          | `fuel`, un objet ; `powerPerCycle`, entier ; `burnDuration`, entier                                                                                                                                                                 |
| `forestry:generator_fuel`      | Combustible du moteur électrique         | `fuel`, un fluide ; `eu`, entier ; `rate`, entier                                                                                                                                                                                   |
| `forestry:bee_product`         | Produits des abeilles                    | `species`, un identifiant d'espèce d'abeille comme `forestry.speciesForest` ; `output`, un objet ; `chance`, un nombre supérieur à 0 et au plus 1. Un `remove` donne l'identifiant d'espèce comme `input` et l'objet comme `output` |
| `forestry:bee_specialty`       | Produits spéciaux des abeilles           | `species`, un identifiant d'espèce d'abeille ; `output`, un objet ; `chance`, un nombre supérieur à 0 et au plus 1. Un `remove` donne l'identifiant d'espèce comme `input` et l'objet comme `output`                                |
| `forestry:bee_mutation`        | Mutations des abeilles                   | `output`, `first` et `second`, des identifiants d'espèces d'abeilles ; `chance`, un nombre supérieur à 0 et au plus 1 ; conditions facultatives `secret`, `temperature`, `maxTemperature`, `humidity`, `maxHumidity` et `time`      |
| `forestry:charcoal_wall`       | Murs de la pile à charbon de bois        | `block`, un bloc ; `amount`, entier                                                                                                                                                                                                 |
| `forestry:charcoal_wall_state` | Murs de la pile à charbon de bois (état) | `state`, un état de bloc ; `amount`, entier                                                                                                                                                                                         |

Le Charpentier et le Fabricateur prennent leur grille comme `pattern`. Leurs grilles n'ont pas d'indicateur miroir, et Forestry refuse une alternative `|`, donc écrivez chaque alternative comme un nom du dictionnaire des minerais. Dans le Charpentier, `liquid` peut être omis. La `resources` de la Presse est une liste, écrite `["minecraft:sugar"]` ; une simple chaîne ne fonctionne plus. Les `remnants` et `chance` de la Presse vont ensemble : donnez les deux, ou aucun. Une entrée `rain_substrate` sans `duration` est un substrat inverse que le Rainmaker prend comme charge de dissipation par défaut. Dans `bronze_engine_fuel`, le fluide s'écrit par son seul nom, comme `water`, et une entrée `remove` le nomme de la même façon. Les entrées `generator_fuel` par défaut utilisent une pile de 1 mB, donc un pack écrit `"bio.ethanol 1"` pour son combustible.

Le Hygrorégulateur et les ponts de combustible qui n'ont pas de produit n'ont pas de `output` à faire correspondre, donc une entrée `remove` pour eux ne donne que `input`.

Un `remove` passe outre au retrait propre à Forestry, donc l'Alambic et le Fermenteur gardent le fluide d'une recette retirée dans leurs listes de fluides acceptés, et le réservoir le prend encore. Une machine que la configuration de Forestry désactive n'a pas de liste de recettes, et son pont consigne qu'il ne peut pas la trouver. Les listes de combustibles sont remplies pendant la pré-initialisation de Forestry, donc un pont ne les modifie qu'après.

`forestry:fermenter_ore` prend sa `resource` comme nom du dictionnaire des minerais sans `#`, comme `treeSapling`, et a par ailleurs les clés, les défauts et la liste de recettes de `forestry:fermenter`.

Les ponts d'abeilles nomment une espèce par son identifiant, comme `forestry.speciesForest`, et une espèce non enregistrée ignore l'entrée. `bee_product` ajoute un produit qu'une abeille de cette espèce fait dans le rucher, et `bee_specialty` ajoute un produit spécial, qu'une abeille ne fait que lorsqu'elle est jubilante, c'est-à-dire contente de son environnement ; chacun prend un `chance` supérieur à 0 et au plus 1. Un `remove` pour l'un ou l'autre donne l'identifiant d'espèce comme `input` et l'objet comme `output`. Il associe le produit par objet, donc le `chance` de l'entrée n'est pas comparé et le retrait prend le produit quelle que soit sa chance.

`forestry:bee_mutation` ajoute une mutation de deux espèces parentes en un seul résultat. `chance` est une fraction, et Forestry la stocke en pourcentage entier arrondi, donc `0.2` vaut 20 %. `secret` vaut true ou false et marque la mutation comme secrète, comme Forestry le fait pour ses propres mutations secrètes. `temperature` et `humidity` sont des noms comme `ICY`, `COLD`, `NORMAL`, `WARM`, `HOT`, `HELLISH` (et `NONE`) et `ARID`, `NORMAL`, `DAMP` ; avec une clé `max` à côté, ils donnent une plage, et une clé `max` seule est refusée. `time` vaut `day` ou `night`. Une mutation ne peut recevoir ni type de biome, ni plage de dates, ni bloc requis. Un `remove` prend l'identifiant de l'un des parents comme `input` et celui du résultat comme `output` ; `output` seul retire chaque mutation qui produit cette espèce.

Les deux ponts de charbon de bois ajoutent un mur à la pile de charbon de bois. `forestry:charcoal_wall` prend un bloc entier de n'importe quel état, et `forestry:charcoal_wall_state` un seul état de bloc, écrit `minecraft:stone[variant=granite]`. `amount` est la quantité de charbon que le mur ajoute, de -7 à 54 avec la quantité de charbon par défaut de Forestry. Forestry refuse toute autre quantité, et RDPL consigne cette entrée comme échouée. Un `remove` sur l'un ou l'autre pont prend le nom du bloc comme `input` et retire chaque mur qui correspond, quel que soit le pont qui l'a ajouté, là où le retrait propre à Forestry ne prend que le premier.

### Machines IndustrialCraft 2

IndustrialCraft 2 existe en deux versions qui partagent l'identifiant de mod `ic2` : la version expérimentale et IndustrialCraft 2 Classic, dont le code de machines diffère. Les ponts de la version expérimentale sont décrits ici ; ils portent dans leur `requires` l'entrée `class:` de [Options de pack](02-how-packs-work.md#options-de-pack), si bien qu'ils restent inactifs sous Classic. Les ponts Classic figurent dans la section suivante.

```json
{
  "bridge": "ic2:macerator",
  "remove": [
    { "input": "minecraft:iron_ore" }
  ],
  "add": [
    {
      "input": "minecraft:cobblestone*2",
      "metadata": "{}",
      "replace": false,
      "outputs": ["minecraft:gravel"]
    }
  ]
}
```

Une `input` s'écrit `modid:item@meta*amount`, `OreDict:name*amount` ou, pour un fluide, `Fluid:name*amount`. Omettre `@meta` revient à la métadonnée 0, et `@*` correspond à n'importe quelle métadonnée. Le `metadata` est un texte sous forme de compound NBT, comme `{minHeat:1000}`, et `{}` lorsque la machine n'en a pas besoin. Avec `replace` à `true`, une recette existante pour la même entrée est remplacée. Un objet inconnu est consigné et l'entrée est ignorée.

| Pont                         | Machine                                       | Clés d'entrée                                                                                           |
| ---------------------------- | --------------------------------------------- | ------------------------------------------------------------------------------------------------------- |
| `ic2:macerator`              | Broyeur                                       | `input`, `metadata`, `replace`, `outputs`, une liste d'objets                                           |
| `ic2:extractor`              | Extracteur                                    | `input`, `metadata`, `replace`, `outputs`                                                               |
| `ic2:compressor`             | Compresseur                                   | `input`, `metadata`, `replace`, `outputs`                                                               |
| `ic2:centrifuge`             | Centrifugeuse thermique                       | `input`, `metadata` avec `minHeat`, `replace`, `outputs`                                                |
| `ic2:block_cutter`           | Découpeuse de blocs                           | `input`, `metadata` avec `hardness`, `replace`, `outputs`                                               |
| `ic2:blast_furnace`          | Haut fourneau                                 | `input`, `metadata` avec `fluid` et `duration`, `replace`, `outputs`                                    |
| `ic2:metal_former_extruding` | Former à métal (extrusion)                    | `input`, `metadata`, `replace`, `outputs`                                                               |
| `ic2:metal_former_cutting`   | Former à métal (découpe)                      | `input`, `metadata`, `replace`, `outputs`                                                               |
| `ic2:metal_former_rolling`   | Former à métal (laminage)                     | `input`, `metadata`, `replace`, `outputs`                                                               |
| `ic2:ore_washing`            | Installation de lavage de minerai             | `input`, `metadata` avec `amount`, `replace`, `outputs`                                                 |
| `ic2:canner_bottle`          | Machine de mise en conserve (remplissage)     | `container`, `fill`, les deux écrits comme un `input` ; `output`, un objet                              |
| `ic2:canner_enrich`          | Machine de mise en conserve (enrichissement)  | `fluid`, un fluide ; `additive`, écrit comme un `input` ; `output`, un fluide                           |
| `ic2:fermenter`              | Fermenteur                                    | `input`, un nom de fluide ; `inputAmount` ; `heat` ; `output`, un nom de fluide ; `outputAmount`        |
| `ic2:electrolyzer`           | Électrolyseur                                 | `input`, un nom de fluide ; `inputAmount` ; `euPerTick` ; `ticksNeeded` ; `outputs`, une liste d'objets |
| `ic2:semi_fluid_generator`   | Générateur semi-fluide                        | `fluidName` ; `energyPerMb` ; `energyPerTick`                                                           |
| `ic2:fluid_heat_generator`   | Foyer à combustible liquide                   | `fluidName` ; `amount` ; `heat`                                                                         |
| `ic2:liquid_heatup`          | Échangeur thermique liquide (chauffage)       | `fluidName`, le fluide froid ; `fluidOutput` ; `huPerMB`                                                |
| `ic2:liquid_cooldown`        | Échangeur thermique liquide (refroidissement) | `fluidName`, le fluide chaud ; `fluidOutput` ; `huPerMB`                                                |
| `ic2:matter_amplifier`       | Amplificateurs de la Fabrique de masse        | `input`, `amplification`, `metadata`, `replace`                                                         |
| `ic2:recycler_blacklist`     | Liste noire du recycleur                      | `input`                                                                                                 |
| `ic2:recycler_whitelist`     | Liste blanche du recycleur                    | `input`                                                                                                 |
| `ic2:scrapbox_drops`         | Drops de la Boîte à déchets                   | `drop`, un objet ; `weight`, un nombre relatif aux autres drops                                         |

Les `outputs` de l'Électrolyseur sont des objets avec `fluidName`, `fluidAmount` et `tankDirection`, un nom de face ; c'est le type `objects` de la table des types d'arguments sous [Recettes de machines](#recettes-de-machines). Une entrée `remove` correspond sur `input` et `output` lorsque la liste de la machine contient les deux. Le Fermenteur et l'Électrolyseur font correspondre une entrée `remove` sur le nom du fluide de sortie. Les combustibles fluides, l'échangeur thermique et les listes du Recycleur n'ont pas de sortie à faire correspondre, donc leurs entrées `remove` ne donnent que `input` ; les amplificateurs de la Fabrique de masse fonctionnent de la même façon. Les drops de la Boîte à déchets correspondent sur `output`, l'objet. Les machines qui gardent un cache de recettes, du Broyeur aux listes du Recycleur, sont rafraîchies après un changement, comme montré sous `refresh` plus haut, si bien qu'une recette retirée cesse de fonctionner tout de suite. Donnez les clés de métadonnées que la table indique : une recette du Haut fourneau avec `{}` a un `fluid` et une `duration` à 0 et ne tourne jamais.

IndustrialCraft 2 n'a pas de magasin qu'un pont pourrait modifier pour quatre choses, qui n'ont donc pas de pont : les recettes du Recycleur elles-mêmes (utilisez les deux listes ci-dessus), les machines qui vident et remplissent les conteneurs de fluide, le fourneau (il lit les recettes de fourneau vanilla, voir [Recettes de fourneau et combustibles](#recettes-de-fourneau-et-combustibles)), et les recettes d'artisanat avancé, qui sont des recettes de table d'artisanat.

Le Fermenteur et l'Électrolyseur passent aussi par l'adaptateur `ic2_native`, avec les machines `fermenter` et `electrolyzer`, si bien qu'une entrée `remove` pour l'une ou l'autre correspond au nom du fluide de sortie, et que les clés `add` sont celles du tableau. Les drops de la Boîte à déchets passent par le même adaptateur, avec la machine `scrapbox`. Après tout changement, une suppression, un ajout ou une restauration, le pont recalcule les bornes de chance cumulées des drops, si bien que les drops restants se partagent la chance selon leurs poids.

### Machines IndustrialCraft 2 Classic

Les ponts Classic ne se chargent que sous IndustrialCraft 2 Classic, qu'ils reconnaissent par l'entrée `class:` de leur `requires`. Chaque entrée `add` a besoin d'un `id`, un nom de votre choix pour la recette ; un doublon reçoit un suffixe. La machine de mise en conserve, son combustible et ses recettes de réparation passent par l'adaptateur `ic2classic_native`, si bien que leurs fichiers de pont nomment une `machine` à la place de `class`, `add` et `list`.

```json
{
  "bridge": "ic2classic:macerator",
  "remove": [
    { "input": "minecraft:redstone_ore" }
  ],
  "add": [
    {
      "id": "pack_gravel",
      "input": { "stack": "minecraft:cobblestone", "amount": 2 },
      "output": "minecraft:gravel"
    }
  ]
}
```

| Pont                                | Machine                                       | Clés d'entrée                                                                                                                                                                                                               |
| ----------------------------------- | --------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ic2classic:macerator`              | Broyeur                                       | `id` ; `input`, un objet avec `stack` et `amount` ; `output`, un objet ; `xp`, nombre, facultatif, 0 par défaut                                                                                                             |
| `ic2classic:compressor`             | Compresseur                                   | `id`, `input`, `output`, `xp`, nombre, facultatif, 0 par défaut                                                                                                                                                             |
| `ic2classic:extractor`              | Extracteur                                    | `id`, `input`, `output`, `xp`, nombre, facultatif, 0 par défaut                                                                                                                                                             |
| `ic2classic:sawmill`                | Scierie                                       | `id`, `input`, `output`, `xp`, nombre, facultatif, 0 par défaut                                                                                                                                                             |
| `ic2classic:massfab_amplifier`      | Amplificateurs de la Fabrique de masse        | `input`, un objet ; `amplification`, nombre entier ; `id`, facultatif ; la sortie de matière UU est ajoutée par IC2 Classic                                                                                                 |
| `ic2classic:recycler`               | Recycleur                                     | `id`, `input`, `output`                                                                                                                                                                                                     |
| `ic2classic:electrolyzer_charge`    | Électrolyseur (charge)                        | `id` ; `input`, un objet ; `output`, un objet ; `energy`, nombre entier                                                                                                                                                     |
| `ic2classic:electrolyzer_discharge` | Électrolyseur (décharge)                      | `id`, `input`, `output`, `energy`                                                                                                                                                                                           |
| `ic2classic:electrolyzer_both`      | Électrolyseur (dans les deux sens)            | `id`, `input`, `output`, `energy` ; une recette qui charge et décharge                                                                                                                                                      |
| `ic2classic:fluid_generator`        | Générateur à fluide                           | `fluid`, un nom de fluide ; `burnTicks`, nombre entier ; `euPerTick`, un nombre                                                                                                                                             |
| `ic2classic:rare_earth`             | Extracteur de terres rares                    | `value`, un nombre ; `items`, une liste d'objets                                                                                                                                                                            |
| `ic2classic:scrapbox`               | Drops de la Boîte à déchets                   | `drop`, un objet ; `chance`, un nombre                                                                                                                                                                                      |
| `ic2classic:canner`                 | Machine de mise en conserve                   | `container`, un objet ; `input`, un objet ou un nom de minerai commençant par `#` ; `output`, un objet ; `amount`, facultatif                                                                                               |
| `ic2classic:canner_fuel`            | Combustible de la machine de mise en conserve | `item`, un objet ; `amount`, obligatoire, de 1 à 1000000 ; `multiplier`, facultatif, 0 par défaut                                                                                                                           |
| `ic2classic:canner_effect`          | Machine de mise en conserve (effet)           | `item`, un objet ; `effect`, entier de 1 à 1023                                                                                                                                                                             |
| `ic2classic:canner_repair`          | Mise en conserve (réparation)                 | `item`, un objet endommageable IC2 Classic ; `meta`, entier de 0 à 32767, facultatif, 32767 par défaut ; `input`, un objet ou un nom de minerai commençant par `#` ; `amount`, facultatif ; `effect`, entier de 1 à 1000000 |

Dans les ponts de machines, une entrée `remove` correspond sur `input` et `output`. Le Générateur à fluide et l'Extracteur de terres rares ne donnent que `input`, et la Boîte à déchets ne donne que `output`. Un `remove` du Recycleur ne peut pas empêcher un objet d'être recyclé, car les objets sans recette retombent sur la ferraille dans la machine elle-même. Une recette d'Électrolyseur qui fonctionne dans les deux sens est une seule entrée dans `ic2classic:electrolyzer_both` ; la retirer de ce pont supprime les deux sens, alors qu'un retrait dans le pont de charge ou celui de décharge laisse l'autre sens. Si un `id` est déjà utilisé, le pont réessaie avec `id_2`, `id_3` et ainsi de suite jusqu'à 99 avant d'abandonner. Après un changement de la Boîte à déchets, le pont recalcule lui-même les chances de drop.

`ic2classic:canner_repair` liste les recettes de réparation de la machine de mise en conserve, si bien qu'une entrée `remove` correspond sur `input`, et qu'un `all` au niveau du fichier les vide.

`ic2classic:canner_effect` définit l'identifiant d'effet que la machine de mise en conserve donne à un objet. Un `add` donne un identifiant d'effet à l'objet, et une entrée `remove` nomme l'`item` et lui retire son identifiant d'effet. L'effet lui-même, ce que fait l'identifiant lorsque l'objet est mis en conserve, est du code dans IC2 Classic : un pack ne peut donc qu'attacher à un objet un identifiant d'effet qui existe déjà. Un nouvel effet se trouve sous Laissé de côté dans la [référence](11-reference.md).

IndustrialCraft 2 Classic n'a pas de pont pour le fourneau (il lit les recettes de fourneau vanilla), les recettes d'artisanat avancé (ce sont des recettes de table d'artisanat), le registre de scan de minerai ni le registre de téléporteurs, aucun de ces éléments n'étant une liste de recettes de machines.

### Machines Extra Utilities 2

Les ponts Extra Utilities 2 ne se chargent que lorsque Extra Utilities 2 est installé. Le four, le broyeur, l'enchanteur, le résonateur et les dix générateurs passent tous par l'adaptateur `extrautils2_native`, et chaque fichier de pont nomme la machine ou le générateur comme sa `machine`.

```json
{
  "bridge": "extrautils2:crusher",
  "remove": [
    { "input": "minecraft:blaze_rod" }
  ],
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:gold_nugget 0*9", "secondary": "minecraft:gravel", "chance": 0.25, "energy": 6000, "time": 100 }
  ]
}
```

```json
{
  "bridge": "extrautils2:resonator",
  "add": [
    { "input": "minecraft:diamond", "output": "minecraft:emerald", "energy": 4000, "ownerTag": false, "rainbow": true, "requirementText": "Needs a rainbow" }
  ]
}
```

| Pont                               | Machine                       | Clés d'entrée                                                                                                                                           |
| ---------------------------------- | ----------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `extrautils2:furnace`              | Four                          | `input`, un objet ; `output`, un objet ; `energy`, facultatif, 2000 par défaut ; `time`, facultatif, 200 par défaut                                     |
| `extrautils2:crusher`              | Broyeur                       | `input`, `output` ; `secondary` et `chance` ensemble, facultatifs ; `energy`, facultatif, 4000 par défaut ; `time`, facultatif, 200 par défaut          |
| `extrautils2:enchanter`            | Enchanteur                    | `input`, `output` ; `lapis`, nombre entier ; `gem`, un nom de minerai ; `energy`, obligatoire ; `time`, facultatif                                      |
| `extrautils2:resonator`            | Résonateur                    | `input`, `output` ; `energy`, nombre entier ; `ownerTag`, `true` ou `false` ; `requirementText`, facultatif ; `rainbow`, facultatif, `false` par défaut |
| `extrautils2:generator_tnt`        | Générateur de TNT             | `input`, un objet ; `energy`, RF au total ; `rate`, RF par tick, obligatoire                                                                            |
| `extrautils2:generator_pink`       | Générateur rose               | `input`, `energy`, `rate`, obligatoire                                                                                                                  |
| `extrautils2:generator_netherstar` | Générateur à étoile du Nether | `input`, `energy`, `rate`, obligatoire                                                                                                                  |
| `extrautils2:generator_ender`      | Générateur d'Ender            | `input`, `energy`, `rate`, obligatoire                                                                                                                  |
| `extrautils2:generator_dragon`     | Générateur du dragon          | `input`, `energy`, `rate`, obligatoire                                                                                                                  |
| `extrautils2:generator_ice`        | Générateur de glace           | `input`, `energy`, `rate`, obligatoire                                                                                                                  |
| `extrautils2:generator_death`      | Générateur de mort            | `input`, `energy`, `rate`, obligatoire                                                                                                                  |
| `extrautils2:generator_lava`       | Générateur de lave            | `energy`, `rate` ; `fluid`, un nom de fluide ; `amount`, en millibuckets                                                                                |
| `extrautils2:generator_redstone`   | Générateur de redstone        | `energy`, `rate` ; `item`, un objet ou un nom de minerai ; `count` ; `fluid` ; `amount`                                                                 |
| `extrautils2:generator_slime`      | Générateur de slime           | `energy`, `rate` ; `item` ; `count` ; `item2`, un objet avec son nombre                                                                                 |

Pour le four, le broyeur et l'enchanteur, `energy` est le total de RF qu'une cuisson consomme et `time` la durée de traitement en ticks (de 1 à 1000000). L'enchanteur exige `energy` ; sans `time`, il utilise la cadence de l'enchanteur, 40 RF par tick. `secondary` et `chance` doivent être donnés tous les deux, ou omis tous les deux. Sur le résonateur, `rainbow` à `true` ne fait progresser la recette que lorsqu'un Rainbow Generator sur la même fréquence fournit de la puissance, et fixe le texte d'exigence à « [Requires an active Rainbow Generator] », sauf si `requirementText` donne un autre texte. Sans `rainbow`, `requirementText` ne change que le texte affiché. La fonction `shouldProgress` du résonateur (une fermeture Groovy) n'a pas de forme de données, si bien qu'un pack ne peut pas en fixer une ; `rainbow` couvre le cas courant.

Le premier groupe de générateurs prend un seul objet combustible. Sa durée de combustion est `energy` divisé par `rate`, et `rate` est obligatoire. Le Générateur de glace prend aussi la neige, qui fait partie de ses combustibles. Les trois derniers générateurs prennent une recette avec les entrées indiquées, et une clé que la machine n'a pas est refusée. Une entrée `remove` correspond à l'objet, ou pour le Broyeur à `input` et `output`. Les recettes intégrées de `extrautils2:furnace` reprennent la cuisson vanilla, si bien qu'un `remove` sur ce pont ne les touche jamais : retirez-les par la cuisson vanilla (voir [Recettes de fourneau et combustibles](#recettes-de-fourneau-et-combustibles)), et n'utilisez le pont que pour ajouter des recettes propres au four. La recette par défaut du Générateur rose n'a pas d'entrées listées, si bien qu'un `remove` ne la retire jamais. Le pont de l'Enchanteur ne s'ouvre qu'une fois qu'Extra Utilities 2 a mis en place ses machines, et les générateurs et les autres machines rétablissent une recette retirée à son ancienne place lors d'un rechargement.

Six générateurs n'ont pas de pont. Le four, le générateur de survie et le générateur de surcharge utilisent les durées de combustion vanilla, que change un gestionnaire de combustible Forge. Les générateurs de potion, d'enchantement et culinaire calculent leur sortie à partir de la pile, si bien qu'il n'existe pour eux aucune liste de recettes.

Le pont Grid Power (`extrautils2:grid_power`) règle le multiplicateur de puissance, la mise à l'échelle et la puissance de base d'un générateur passif. Chaque entrée nomme un `generator`, l'un des types de générateurs passifs d'Extra Utilities 2, reconnu sans tenir compte de la casse. Donnez un `multiplier`, un `scaling`, un `basePower` ou plusieurs d'entre eux. `basePower` est la puissance de base du générateur en GP, le nombre qu'Extra Utilities 2 affiche comme « Base Power Given » : la sortie du générateur est multipliée par votre valeur divisée par la valeur d'origine, si bien que le Solar Panel à `basePower` 3 donne trois fois sa sortie normale, et une valeur égale à l'origine ne change rien. L'infobulle affiche toujours le nombre d'origine. Le niveau de puissance de fermeture n'est pas modifiable. Ce pont n'a pas de `remove` : retirez l'entrée du fichier, ou tout le pack, puis rechargez, et les valeurs du générateur reviennent exactement à ce qu'elles étaient.

```json
{
  "bridge": "extrautils2:grid_power",
  "add": [
    { "generator": "dragon", "multiplier": "solar" },
    { "generator": "netherstar", "scaling": [80, 0.66, 160, 0.5] },
    { "generator": "wind", "basePower": 3 }
  ]
}
```

| Clé          | Obligatoire                                  | Type               | Défaut                    | Signification                                                                                                                                             |
| ------------ | -------------------------------------------- | ------------------ | ------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `generator`  | Oui                                          | Texte              | Aucun                     | Le type de générateur passif. L'erreur liste les noms acceptés.                                                                                           |
| `multiplier` | Un de `multiplier`, `scaling` ou `basePower` | Nombre ou texte    | La valeur d'avant le pack | Un nombre de 0 à 1000000, ou l'un de `constant`, `solar`, `lunar` ou `wind`.                                                                              |
| `scaling`    | Un de `multiplier`, `scaling` ou `basePower` | Tableau de nombres | La valeur d'avant le pack | Paires d'un seuil de puissance (GP, de 0 à 1000000000, croissant) et d'un facteur (de 0 à 1), comme `[80, 0.66, 160, 0.5]`.                               |
| `basePower`  | Un de `multiplier`, `scaling` ou `basePower` | Nombre             | La valeur d'avant le pack | Un nombre de 0 à 1000000, la puissance de base du générateur en GP. La sortie est multipliée par cette valeur divisée par la puissance de base d'origine. |

### Machines Botania

Les ponts Botania ne se chargent que lorsque Botania est installé. La plupart sont des ponts simples qui déclarent leurs clés dans le fichier de pont. Les fleurs spéciales, les types de potions, les entrées du Lexicon, ses pages et ses correspondances de recettes passent par l'adaptateur `botania_native`, si bien que leurs fichiers de pont nomment une `machine` à la place de `class`, `add` et `list`. Le constructeur d'agglomération de Botania Tweaks et ses pages passent par le même adaptateur (voir Botania Tweaks plus bas). Voici les limites connues :

- Un retrait par objet de sortie retire aussi les recettes du dictionnaire de minerais qui fabriquent cet objet.
- Retirer une fleur spéciale comme sortie (apothicaire à pétales) retire toutes les recettes de l'apothicaire pour une fleur spéciale, car les sorties correspondent sans NBT.
- Une recette retirée reste affichée sur sa page du Lexicon.
- L'infusion de mana, l'alchimie et la conjuration partagent une seule liste de recettes : un retrait par sortie dans un pont retire aussi les recettes correspondantes des deux autres.
- Une recette dont l'entrée est un contenant de fluide ne correspond jamais à un sélecteur de nom de fluide.
- Une fleur posée dont la clé a été retirée reste dans le monde et ne fait rien.
- Les pages de recette du Lexicon (artisanat, infusion, rune, pétale, elfique) prennent la première recette dont la sortie correspond à l'objet et à la méta de l'entrée, sans NBT ; une page d'artisanat prend un `recipe` (un identifiant ou une liste d'identifiants), et une page de potion prend `brew` et un texte `bottom`. Un `remove` sur `botania:lexicon_entry` avec `input` à `#<nom de catégorie>` retire toutes les entrées de cette catégorie, et sur `botania:lexicon_page` avec `input` à `#<nom d'entrée>` retire les pages de cette entrée.
- Une correspondance de recette du Lexicon détermine l'entrée et la page que le Lexicon ouvre pour un objet. Un retrait supprime seulement la correspondance ; la page reste.
- Un `remove` sur `botania:mana_infusion` avec `input` à `#catalyst:<bloc>` ou `#catalyst:<bloc>:<méta>` retire les recettes de la liste partagée qui utilisent ce bloc catalyseur, comme `#catalyst:botania:alchemycatalyst` ; une recette sans catalyseur ne correspond jamais. Seule l'infusion de mana a le rôle de catalyseur.
- Une fleur ajoutée avec `mini` est retirée avec sa fleur miniature au rechargement du pack ; retirer une fleur de Botania ne retire pas sa fleur Chibi, qui reste sous sa propre clé.

```json
{
  "bridge": "botania:apothecary",
  "remove": [
    { "output": "botania:petal 0" }
  ],
  "add": [
    { "output": "mypack:mossy_petal", "inputs": ["minecraft:cobblestone", "minecraft:vine"] }
  ]
}
```

```json
{
  "bridge": "botania:mana_infusion",
  "remove": [
    { "input": "#catalyst:botania:conjurationcatalyst" }
  ],
  "add": [
    { "output": "minecraft:emerald", "input": "minecraft:bone", "mana": 700, "catalyst": "botania:alchemycatalyst" }
  ]
}
```

```json
{
  "bridge": "botania:brew",
  "add": [
    {
      "brew": {
        "key": "mypack_quick",
        "name": "mypack.quick",
        "cost": 1200,
        "incense": false,
        "bloodPendant": false,
        "effects": [{ "potion": "minecraft:speed", "duration": 200, "amplifier": 0 }]
      }
    }
  ]
}
```

| Pont                       | Machine                                             | Clés d'entrée                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| -------------------------- | --------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `botania:apothecary`       | Apothicaire à pétales                               | `output`, un objet ; `inputs`, une liste d'ingrédients                                                                                                                                                                                                                                                                                                                                                                                          |
| `botania:brew`             | Types de potions                                    | `brew`, un objet avec `key`, `name`, `color`, `cost`, `effects`, `incense` et `bloodPendant` ; `color` est facultatif, 16777215 (0xFFFFFF) par défaut ; chaque effet a `potion`, `duration` et `amplifier` ; `incense` et `bloodPendant` sont facultatifs, `true` ou `false`, `true` par défaut, et `false` tient la potion à l'écart des bâtonnets d'encens ou du pendentif de sang. Un retrait prend la `key` du type de potion comme `input` |
| `botania:brew_recipe`      | Recettes de potions                                 | `brew`, la clé d'un type de potion ; `inputs`, une liste d'ingrédients                                                                                                                                                                                                                                                                                                                                                                          |
| `botania:elven_trade`      | Échange elfique                                     | `outputs`, une liste d'objets ; `inputs`, une liste d'ingrédients                                                                                                                                                                                                                                                                                                                                                                               |
| `botania:flower_menu`      | Menu des fleurs en créatif                          | `key`, la clé d'une fleur spéciale                                                                                                                                                                                                                                                                                                                                                                                                              |
| `botania:flowers`          | Fleurs spéciales (adaptateur)                       | `key` ; `class`, la classe de la fleur ; `mod`, facultatif, `botania` par défaut ; `mini`, facultatif, la classe d'une fleur miniature, enregistrée sous `<key>Chibi` avec sa signature, son entrée de table des fleurs miniatures et la recette d'infusion de mana qui la transforme en fleur                                                                                                                                                  |
| `botania:knowledge`        | Types de savoir du Lexicon                          | `id` ; `color`, un nom de couleur, facultatif, `RESET` par défaut ; `autoUnlock`, `true` ou `false`, facultatif, `false` par défaut                                                                                                                                                                                                                                                                                                             |
| `botania:lexicon_category` | Catégories du Lexicon                               | `name` ; `icon`, un objet avec `path` ; `priority`, un nombre entier, facultatif, 5 par défaut                                                                                                                                                                                                                                                                                                                                                  |
| `botania:lexicon_entry`    | Entrées du Lexicon (adaptateur)                     | `name` ; `category` ; `icon`, facultatif ; `priority`, facultatif, `true` ou `false` ; `knowledge`, facultatif, un identifiant de type de savoir ; `extra`, un objet ou une liste, facultatif                                                                                                                                                                                                                                                   |
| `botania:lexicon_page`     | Pages du Lexicon (adaptateur)                       | `entry`, le nom de l'entrée du Lexicon ; `type` ; `name` ; `index`, facultatif ; `resource` pour une image ; `entity` et `size` pour une page d'entité, `size` un nombre entier à partir de 1 ; `recipe` pour une page d'artisanat, un identifiant ou une liste ; `output` pour une page de pétale, de rune, d'infusion ou d'elfe, un objet ou une liste ; `brew` et `bottom` pour une page de potion                                           |
| `botania:lexicon_mapping`  | Correspondances de recettes du Lexicon (adaptateur) | `stack`, un objet ; `entry`, le nom de l'entrée du Lexicon ; `page`, un nombre entier de 0 à la dernière page de l'entrée. Un ajout est refusé quand l'objet a déjà une correspondance, que l'entrée est inconnue ou que la page est hors limites. Un retrait prend l'objet correspondant comme `input`, ou `#<nom d'entrée>` pour toutes les correspondances d'une entrée                                                                      |
| `botania:magnet_block`     | Liste noire de l'aimant à mana (blocs)              | `block`, un nom de bloc ; `meta`, un nombre entier                                                                                                                                                                                                                                                                                                                                                                                              |
| `botania:magnet_item`      | Liste noire de l'aimant à mana (objets)             | `item`, un objet                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `botania:mana_alchemy`     | Alchimie de mana                                    | `output`, un objet ; `input`, un ingrédient ; `mana`, un nombre entier, facultatif, 100 par défaut                                                                                                                                                                                                                                                                                                                                              |
| `botania:mana_conjuration` | Conjuration de mana                                 | `output`, un objet ; `input`, un ingrédient ; `mana`, un nombre entier, facultatif, 100 par défaut                                                                                                                                                                                                                                                                                                                                              |
| `botania:mana_infusion`    | Infusion de mana                                    | `output`, un objet ; `input`, un ingrédient ; `mana`, un nombre entier, facultatif, 100 par défaut ; `catalyst`, un état de bloc, facultatif, comme `botania:alchemycatalyst`                                                                                                                                                                                                                                                                   |
| `botania:orechid`          | Orchidée à minerai                                  | `ore`, un nom de minerai ; `weight`, un nombre entier                                                                                                                                                                                                                                                                                                                                                                                           |
| `botania:orechid_ignem`    | Orchidée à minerai d'Ignem                          | `ore`, un nom de minerai ; `weight`, un nombre entier                                                                                                                                                                                                                                                                                                                                                                                           |
| `botania:pure_daisy`       | Pâquerette pure                                     | `input`, un état de bloc ; `output`, un état de bloc ; `time`, facultatif, un nombre entier                                                                                                                                                                                                                                                                                                                                                     |
| `botania:rune_altar`       | Autel à runes                                       | `output`, un objet ; `mana`, un nombre entier ; `inputs`, une liste d'ingrédients                                                                                                                                                                                                                                                                                                                                                               |

Un retrait par `input` prend les recettes qui contiennent toutes les entrées données ; avec `exact: true`, les entrées de la recette doivent être exactement l'ensemble donné.

### Tables d'artisanat

Les établis ArmorPlus, la table d'artisanat extrême d'Avaritia, les tables Extended Crafting et l'enclume de Better With Mods partagent un même format de recette. Chaque pont ne se charge que lorsque son mod est installé. Une recette est à forme (`pattern` et `key`) ou sans forme (`ingredients`), jamais les deux. Une entrée `remove` retire des recettes par `output` ou `input` ; `{ "all": true }` n'est pas permis sur ces ponts. Un rechargement remet ce qui a été retiré et supprime ce qui a été ajouté.

```json
{
  "bridge": "avaritia:extreme_crafting",
  "remove": [
    { "output": "avaritia:resource" }
  ],
  "add": [
    { "pattern": ["XXX", "X X", "XXX"], "key": { "X": "minecraft:gold_ingot" }, "output": "minecraft:gold_block 0*2" },
    { "ingredients": ["minecraft:stone", "#ingotIron"], "output": "minecraft:diamond" }
  ]
}
```

La table de Pyrotech prend le même format de recette dans `recipe` et un `name`, avec un outil facultatif : `tool` est un objet ou `#<nom de minerai>` que le joueur doit tenir, et `toolDamage` est l'usure que chaque fabrication lui inflige. Les ponts `pyrotech:worktable_blacklist` et `pyrotech:worktable_whitelist` ajoutent un identifiant de recette vanilla (`recipe`) aux listes de la table ; un chemin `*` vise tout un mod, comme `minecraft:*`. `stages`, facultatif, est l'arbre de stades qu'un joueur doit posséder pour utiliser cette recette, comme dans la section Pyrotech ci-dessous.

```json
{
  "bridge": "pyrotech:worktable",
  "add": [
    { "name": "mypack:iron_plate", "recipe": { "ingredients": ["minecraft:iron_ingot", "minecraft:iron_ingot"], "output": "minecraft:iron_block" }, "tool": "pyrotech:iron_hammer", "toolDamage": 3 }
  ]
}
```

| Clé           | Où     | Valeur                                                               | Rôle                                                                                                                                                                                                                                                                                                      |
| ------------- | ------ | -------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`       | remove | objet ou `#<nom de minerai>`                                         | Correspond à n'importe quel ingrédient                                                                                                                                                                                                                                                                    |
| `output`      | remove | objet                                                                | Correspond au résultat                                                                                                                                                                                                                                                                                    |
| `output`      | add    | objet comme `mod:item meta*count`, requis                            | Le résultat et son nombre                                                                                                                                                                                                                                                                                 |
| `pattern`     | add    | liste de lignes                                                      | La grille à forme, une chaîne par ligne, un espace pour un emplacement vide ; chaque ligne a la même longueur et tient dans la taille de la table                                                                                                                                                         |
| `key`         | add    | objet qui associe des caractères à des objets ou `#<nom de minerai>` | Ce que chaque caractère signifie ; chaque clé doit être utilisée. Un nom de minerai sans objet est refusé                                                                                                                                                                                                 |
| `ingredients` | add    | liste d'objets ou `#<nom de minerai>`                                | Les entrées sans forme, au plus autant que la table a d'emplacements                                                                                                                                                                                                                                      |
| `mirrored`    | add    | `true` ou `false`, facultatif                                        | Si le motif miroir correspond aussi ; par défaut `false` pour la table d'artisanat extrême d'Avaritia, les tables Extended Crafting, l'enclume de Better With Mods, l'établi de Pyrotech et l'infuseur de Better With Addons, et `true` sinon. ArmorPlus accepte les deux sens quoi que dise cette valeur |
| `tier`        | add    | nombre entier de 0 à 4, facultatif                                   | Extended Crafting seulement : `1` Basic, `2` Advanced, `3` Elite, `4` Ultimate ; `0`, par défaut, convient à toute table assez grande                                                                                                                                                                     |
| `shape`       | remove | `shaped` ou `shapeless`, facultatif                                  | Limite le remove aux recettes à forme ou sans forme ; seul, il retire toutes les recettes de cette forme. Les tables Extended Crafting ne peuvent pas les distinguer, donc il consigne une erreur et ne retire rien                                                                                       |

| Pont                        | Table                                        | Grille        |
| --------------------------- | -------------------------------------------- | ------------- |
| `armorplus:workbench`       | Établi ArmorPlus                             | 3 x 3         |
| `armorplus:high_tech_bench` | Établi High-Tech ArmorPlus                   | 5 x 5         |
| `armorplus:ulti_tech_bench` | Établi Ulti-Tech ArmorPlus                   | 7 x 7         |
| `armorplus:champion_bench`  | Établi Champion ArmorPlus                    | 9 x 9         |
| `avaritia:extreme_crafting` | Table d'artisanat extrême d'Avaritia         | 9 x 9         |
| `extendedcrafting:table`    | Tables Extended Crafting                     | 3 x 3 à 9 x 9 |
| `betterwithmods:anvil`      | Enclume Soulforged Steel de Better With Mods | 4 x 4         |

Limites : l'enclume de Better With Mods fabrique aussi chaque recette vanilla qui y tient, et un `remove` n'atteint que la liste propre à l'enclume. La table de Pyrotech fabrique aussi les recettes vanilla, sauf si sa liste noire les masque, et un `remove` n'atteint que sa propre liste. « Tout bloquer » n'est pas proposé ; listez plutôt les recettes vanilla ou `mod:*`.

```json
{
  "bridge": "extendedcrafting:ender",
  "remove": [
    { "input": "minecraft:redstone_block" }
  ],
  "add": [
    { "pattern": ["XXX", "X X", "XXX"], "key": { "X": "minecraft:iron_ingot" }, "output": "minecraft:iron_block", "time": 10 }
  ]
}
```

`extendedcrafting:ender` (Ender Crafter) prend les clés de pont de table ci-dessus sauf `tier`, sur une grille 3 x 3. `time` est la durée de fabrication en secondes entières, 1 ou plus ; quand il est absent, la config du mod la fixe. Un `remove` retire des recettes par `output` ou `input`.

```json
{
  "bridge": "extendedcrafting:compression",
  "add": [
    { "output": "minecraft:gold_ingot 0*7", "input": "minecraft:clay_ball", "inputCount": 100, "catalyst": "minecraft:diamond", "consumeCatalyst": true, "powerCost": 10000, "powerRate": 1000 }
  ],
  "remove": [
    { "output": "extendedcrafting:singularity:6" }
  ]
}
```

`extendedcrafting:compression` (Compressor) prend `inputCount` objets par fabrication, et `catalyst` occupe l'emplacement du catalyseur et est facultatif : il vaut par défaut `extendedcrafting:material 11`, et la config `default_catalyst` du mod n'est pas lue. `consumeCatalyst` vaut false par défaut. `powerCost` est le total en RF et `powerRate` le RF par tick, la valeur de config par défaut quand il est absent. Un remove par `input` retire aussi les recettes qui utilisent cet objet comme catalyseur.

```json
{
  "bridge": "extendedcrafting:combination",
  "add": [
    { "input": "minecraft:iron_block", "pedestals": ["minecraft:redstone", "minecraft:gold_ingot"], "output": "minecraft:diamond", "cost": 10000, "perTick": 100 }
  ]
}
```

`extendedcrafting:combination` (Crafting Core) prend `input` sur le noyau et `pedestals`, une liste d'objets ou de `#ore`. `cost` est le total en RF et `perTick` le RF par tick, la valeur de config par défaut quand il est absent. `cost` est un nombre entier de 0 à 9223372036854775807.

```json
{
  "bridge": "avaritia:compressor",
  "add": [
    { "name": "mypack:iron_compressed", "output": "minecraft:iron_block", "cost": 9, "absolute": true, "ingredients": ["#ingotIron"] }
  ],
  "remove": [
    { "output": "avaritia:singularity" }
  ]
}
```

`avaritia:compressor` (Compresseur de neutronium) prend `cost`, le nombre d'objets requis, facultatif, 300 par défaut, et `ingredients`, une liste d'objets ou de `#ore` dont un seul est nécessaire. `absolute: true` ignore le facteur d'équilibre d'Avaritia, et `name` est le nom de la recette.

```json
{
  "bridge": "armorplus:lava_infuser",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:clay_ball 0*2", "xp": 5.0 }
  ],
  "remove": [
    { "output": "armorplus:lava_infused_obsidian" }
  ]
}
```

`armorplus:lava_infuser` prend les objets `input` et `output` et un `xp` facultatif (0 par défaut). Un `remove` par `input` ou `output` arrête aussi la machine et masque la recette JEI.

### Pyrotech

Les ponts Pyrotech ne se chargent que lorsque Pyrotech est installé ; `pyrotech:stages` demande aussi Game Stages. Quatre d'entre eux n'ajoutent pas de recettes : ils modifient les réglages de Pyrotech à la manière de CraftTweaker, et chaque entrée nomme ce qu'elle change avec `target`. Un fichier de machine peut mêler plusieurs cibles. Un `remove` par `input` n'atteint que `pyrotech:lists` et `pyrotech:fuel_modifier`, pour toutes leurs cibles ; pour annuler les autres, supprimez l'entrée et rechargez, et le réglage revient à sa valeur d'origine.

```json
{
  "bridge": "pyrotech:stages",
  "add": [
    { "target": "drying_rack", "stages": { "and": ["chapter_1", { "not": "cursed" }] } },
    { "target": "crate", "stages": "chapter_2" }
  ]
}
```

```json
{
  "bridge": "pyrotech:lists",
  "add": [
    { "target": "campfire_fuel_whitelist", "item": "minecraft:coal_block" }
  ]
}
```

```json
{
  "bridge": "pyrotech:biome_speed",
  "add": [
    { "target": "drying_rack", "biome": "minecraft:desert", "speed": 2.0 }
  ]
}
```

```json
{
  "bridge": "pyrotech:fuel_modifier",
  "add": [
    { "target": "bloomery", "fuel": "minecraft:coal_block", "value": 1.5 }
  ]
}
```

| Nœud           | Rôle                                     |
| -------------- | ---------------------------------------- |
| `<stage name>` | Le joueur doit posséder ce stage.        |
| `and`          | Chaque nœud d'une liste non vide.        |
| `or`           | Un nœud quelconque d'une liste non vide. |
| `not`          | Le nœud ne doit pas être vrai.           |

Les cibles de `pyrotech:stages`, une ligne par module. Une cible porte le nom de son champ de config Pyrotech, en minuscules, et `drying_rack_crude` s'écrit `crude_drying_rack`.

| Module          | Cibles                                                                                                                                                                                                                                      |
| --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `storage`       | `durable_rock_bag`, `simple_rock_bag`, `brick_tank`, `stone_tank`, `wood_rack`, `crate`, `durable_crate`, `shelf`, `durable_shelf`, `stash`, `durable_stash`, `faucet_stone`, `faucet_brick`                                                |
| `hunting`       | `carcass`, `butchers_block`                                                                                                                                                                                                                 |
| `ignition`      | `oil_lamp`                                                                                                                                                                                                                                  |
| `tech.basic`    | `worktable`, `worktable_stone`, `soaking_pot`, `pit_kiln`, `crude_drying_rack`, `drying_rack`, `compacting_bin`, `compost_bin`, `chopping_block`, `campfire`, `anvil_ironclad`, `anvil_granite`, `anvil_obsidian`, `barrel`, `tanning_rack` |
| `tech.bloomery` | `bloom`, `bloomery`, `wither_forge`                                                                                                                                                                                                         |
| `tech.machine`  | `brick_crucible`, `brick_kiln`, `brick_oven`, `brick_sawmill`, `stone_crucible`, `stone_kiln`, `stone_oven`, `stone_sawmill`, `mechanical_hopper`, `mechanical_mulcher`, `trip_hammer`, `bellows`, `mechanical_bellows`                     |

Pour les cibles de `pyrotech:lists`, `item` est un objet, `#<nom de minerai>` ou des objets joints par `|`.

| Cible                           | Rôle                                                                     |
| ------------------------------- | ------------------------------------------------------------------------ |
| `campfire_smelting_blacklist`   | Objets que le feu de camp ne peut pas fondre.                            |
| `campfire_smelting_whitelist`   | Objets que le feu de camp peut fondre.                                   |
| `stone_oven_smelting_blacklist` | Objets que le four de pierre ne peut pas fondre.                         |
| `stone_oven_smelting_whitelist` | Objets que le four de pierre peut fondre.                                |
| `brick_oven_smelting_blacklist` | Objets que le four de brique ne peut pas fondre.                         |
| `brick_oven_smelting_whitelist` | Objets que le four de brique peut fondre.                                |
| `campfire_fuel_whitelist`       | Objets que le feu de camp peut brûler.                                   |
| `campfire_fuel_blacklist`       | Objets que le feu de camp ne peut pas brûler ; la liste noire l'emporte. |

`speed` sur `pyrotech:biome_speed` est un nombre, 1.0 étant la vitesse normale. Un biome inconnu consigne une erreur.

`value` sur `pyrotech:fuel_modifier` multiplie la combustion. Les entrées sont vérifiées dans l'ordre, et la première qui correspond compte.

« Tout bloquer » n'a pas de pont.

Les ponts de machine Pyrotech nomment chacun une machine et reprennent la recette de cette machine. Ils ne se chargent que lorsque Pyrotech est installé, et chaque entrée prend `name`, le nom de registre de la recette.

```json
{
  "bridge": "pyrotech:stone_sawmill",
  "add": [
    { "name": "mypack:planks_sawing", "output": "minecraft:stick 0*4", "input": "minecraft:planks", "time": 100, "woodChips": 2, "tiers": true }
  ]
}
```

Avec `tiers` à true et sans `blade`, l'entrée est la recette de lame de pierre du palier 0, et les paliers 1 à 3 (les lames de silex et d'os, de fer et de diamant) sont ajoutés sous les noms `<name>_tier_1` à `<name>_tier_3`, chacun avec son propre temps et sa propre sortie. La scierie en brique prend les mêmes clés et la même lame par défaut. Une recette de scierie en pierre avec `inherit` passe aussi dans la scierie en brique, et quand `tiers` vaut true, seule sa recette du palier 0 y passe.

| Pont                                                     | Clés obligatoires                                                                | Clés facultatives, avec leurs défauts                                                                                                                 |
| -------------------------------------------------------- | -------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pyrotech:stone_sawmill`, `pyrotech:brick_sawmill`       | `name`, `output`, `input`, `time`, `woodChips`                                   | `blade` (un ingrédient, `pyrotech:sawmill_blade_stone:*` par défaut), `tiers` (true ou false), `inherit` (scierie en pierre seulement, true ou false) |
| `pyrotech:bloomery`, `pyrotech:wither_forge`             | `name`, `output`, `input`, `slagCount`, `slagItem`, `failureItems`, `anvilTiers` | `burnTimeTicks` 21600, `experience` 0, `failureChance` 0.25, `bloomYieldMin` 12, `bloomYieldMax` 15, `langKey` (un texte)                             |
| `pyrotech:bloomery_anvil`, `pyrotech:wither_forge_anvil` | `name`, `output`, `input`, `tiers`                                               | `hits` 8, `type` `hammer`                                                                                                                             |
| `pyrotech:soaking_pot`                                   | `name`, `output`, `input`, `fluid`, `time`                                       | `campfire` false                                                                                                                                      |
| `pyrotech:mechanical_compacting_bin`                     | `name`, `output`, `input`, `amount`                                              | `toolUses` `[4,3,2,1]`                                                                                                                                |

`failureItems` est une liste d'objets, chacun avec `itemStack` et `weight`. Le défaut `hits` de 8 coups de l'enclume et le défaut `toolUses` `[4,3,2,1]` du bac de compactage sont les valeurs de configuration par défaut de Pyrotech, écrites dans le pont. Une configuration modifiée n'est pas suivie : mettez la valeur dans l'entrée quand un pack en a besoin d'une autre.

### Advanced Mortars

Le pont `advancedmortars:mortar` ne se charge que lorsque Advanced Mortars est installé et utilise l'adaptateur `advancedmortars_native`.

```json
{
  "bridge": "advancedmortars:mortar",
  "add": [
    { "types": ["stone", "iron"], "output": "minecraft:blaze_powder 0*2", "duration": 3, "secondaryOutput": "minecraft:gunpowder", "secondaryChance": 0.25, "inputs": ["minecraft:blaze_rod"] }
  ]
}
```

`types` liste les mortiers qui reçoivent la recette : `wood`, `stone`, `iron`, `diamond`, `gold`, `obsidian` ou `emerald`. `output` est un objet et `duration` un nombre entier, 1 ou plus. `secondaryOutput` est un second objet facultatif et `secondaryChance` sa probabilité, de 0 à 1, 1.0 par défaut. `inputs` compte de un à huit objets ou noms `#ore`. Un `remove` par `input` ou `output` retire la recette de chaque type de mortier qui la possède ; `output` correspond aussi à la sortie secondaire.

### Advanced Rocketry

Les ponts Advanced Rocketry ne se chargent que lorsque Advanced Rocketry et LibVulpes sont installés et utilisent l'adaptateur `advancedrocketry_native`. Il y a un pont par machine, nommée dans sa clé `machine` : `advancedrocketry:arc_furnace`, `centrifuge`, `chemical_reactor`, `crystallizer`, `cutting_machine`, `electrolyser`, `laser_etcher`, `lathe`, `plate_press`, `precision_assembler` et `rolling_machine`.

```json
{
  "bridge": "advancedrocketry:crystallizer",
  "add": [
    { "inputs": ["minecraft:quartz 0*2"], "fluidInputs": ["water 500"], "outputs": ["minecraft:quartz_block", { "item": "minecraft:diamond", "chance": 0.1 }], "time": 100, "power": 40 }
  ]
}
```

`time` vaut 1 ou plus et `power` 1 ou plus, dans les unités propres au mod. `inputs` est une liste d'objets ou de noms `#ore`, `fluidInputs` une liste de fluides avec une quantité facultative en millibuckets (1000 si elle est omise). `outputs` est une liste dont chaque entrée est un objet ou un objet JSON avec `item` et `chance` (0 à 1, 1 par défaut), et `fluidOutputs` une liste de fluides. Une entrée a besoin d'au moins une entrée et d'au moins une sortie, de l'un ou l'autre genre. `outputSize` est facultatif, 0 ou plus, et plafonne le nombre de sorties ; 0 ou absent ne fixe aucun plafond. Un `remove` par `input` ou `output` fonctionne ; `{ "all": true }` non, puisque ces ponts passent par un adaptateur. Chaque machine vérifie ses propres nombres d'entrées et de sorties, comme le fait GroovyScript : le four à arc accepte 11 trappes et l'assembleur de précision 6, et la presse à plaques ne prend que des blocs comme entrées.

### Aether

Les ponts Aether ne se chargent que lorsque l'Aether (legacy) est installé. Ils ajoutent aux registres propres de l'Aether : un `remove` retire donc une entrée du registre, et un rechargement la remet.

```json
{
  "bridge": "aether:enchanter",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:gold_block", "time": 1000 }
  ]
}
```

| Pont                    | Clés                                         |
| ----------------------- | -------------------------------------------- |
| `aether:enchanter`      | `input`, `output`, `time` (un nombre entier) |
| `aether:enchanter_fuel` | `fuel`, `time`                               |
| `aether:freezer`        | `input`, `output`, `time`                    |
| `aether:freezer_fuel`   | `fuel`, `time`                               |
| `aether:accessory`      | `item`, `type`                               |

`type` de `aether:accessory` est le nom d'un des types d'accessoires de l'Aether, quelle que soit la casse. Les deux ponts de combustible et le pont d'accessoires n'ont pas de sortie : un `remove` nomme donc `input` (le combustible ou l'objet).

### Alchemistry

Les ponts Alchemistry ne se chargent que lorsque Alchemistry est installé. Cinq sont des ponts simples et `alchemistry:electrolyzer` utilise l'adaptateur `alchemistry_native`.

```json
{
  "bridge": "alchemistry:combiner",
  "add": [
    { "output": "minecraft:diamond", "inputs": ["minecraft:coal 0*4", "minecraft:coal_block"] }
  ]
}
```

| Pont                       | Clés                                                           |
| -------------------------- | -------------------------------------------------------------- |
| `alchemistry:atomizer`     | `reversible?`, `input` (un fluide), `output`                   |
| `alchemistry:combiner`     | `output`, `inputs`, `gamestage?`                               |
| `alchemistry:dissolver`    | `input`, `reversible?`, `outputs`                              |
| `alchemistry:evaporator`   | `input` (un fluide), `output`                                  |
| `alchemistry:liquifier`    | `input`, `output` (un fluide)                                  |
| `alchemistry:electrolyzer` | `input`, `electrolyte?`, `consumption?`, `outputs`, `chances?` |

`reversible` vaut false par défaut. Le `outputs` d'un dissolver est un objet écrit comme dans le tableau des genres plus haut : `groups`, une liste d'objets avec `items` (une liste d'objets) et `probability` (1.0 par défaut), plus `relativeProbability` (false par défaut) et `rolls` (1 par défaut). Un dissolver ne se retire que par `input`.

```json
{
  "bridge": "alchemistry:electrolyzer",
  "add": [
    { "input": "water 1000", "electrolyte": "minecraft:redstone", "consumption": 10, "outputs": ["minecraft:redstone", "minecraft:glowstone_dust"], "chances": [50] }
  ]
}
```

Pour l'électrolyseur, `input` est un fluide avec une quantité facultative (1000 si elle est omise) et `electrolyte` un objet ou un nom `#ore` facultatif. `consumption` est un nombre entier de 0 à 100, 0 par défaut. `outputs` compte de un à quatre objets, et `chances` jusqu'à deux nombres entiers de 0 à 100, pour la troisième et la quatrième sortie dans l'ordre ; une probabilité omise vaut 50.

### Arcane Archives

`arcanearchives:gem_cutting_table` ne se charge que lorsque Arcane Archives est installé et utilise l'adaptateur `arcanearchives_native`.

```json
{
  "bridge": "arcanearchives:gem_cutting_table",
  "add": [
    {
      "recipe": {
        "name": "mypack:cut_diamond",
        "result": "minecraft:diamond 0*2",
        "ingredients": [ { "stack": "minecraft:diamond_ore" } ]
      }
    }
  ]
}
```

L'entrée n'a qu'une clé, `recipe`, un objet contenant `name` (un texte), `result` (un objet) et `ingredients`, une liste d'objets JSON qui contiennent chacun un `stack` (un objet ou un nom `#ore`, avec une quantité facultative après `*`, comme `"#gemDiamond * 2"`). Le `refresh` du pont retire une recette par son `name` avant que RDPL ne remette la liste au rechargement. Un `name` sans deux-points prend l'espace de noms `arcanearchives`, et un nom avec espace de noms garde le sien ; un nom en double est refusé. Un `remove` se fait par `input`, qui correspond aux stacks d'ingrédients, ou par `output`.

### Arcane World

Les ponts de rituel d'Arcane World ne se chargent que lorsque Arcane World est installé. Chacun ajoute un type de rituel au registre des rituels : chaque entrée prend donc `name` (le nom de registre, `mod:name`), `key` (la clé de traduction) et `ingredients` (une liste d'objets ou de noms `#ore`), plus les clés du tableau.

```json
{
  "bridge": "arcaneworld:ritual_time",
  "add": [
    { "name": "mypack:ritual_midnight", "key": "mypack.ritual.midnight", "time": 18000, "ingredients": ["minecraft:clock", "minecraft:ender_pearl"] }
  ]
}
```

| Pont                               | Clés supplémentaires                                    |
| ---------------------------------- | ------------------------------------------------------- |
| `arcaneworld:ritual_arena`         | `entity`, un id d'entité                                |
| `arcaneworld:ritual_command`       | `commands`, une liste de textes                         |
| `arcaneworld:ritual_create_item`   | `result`, un objet                                      |
| `arcaneworld:ritual_dragon_breath` | aucune                                                  |
| `arcaneworld:ritual_dungeon`       | aucune                                                  |
| `arcaneworld:ritual_summon`        | `entity`, un id d'entité                                |
| `arcaneworld:ritual_time`          | `time`, un nombre entier                                |
| `arcaneworld:ritual_weather`       | `weather`, le nom d'une météo, quelle que soit la casse |

Un `remove` se fait par `input`, qui correspond aux ingrédients du rituel, et `arcaneworld:ritual_create_item` prend aussi `output`. `arcaneworld:ritual_command` n'accepte que `add`. Un rituel ajouté est de nouveau retiré au rechargement.

### Atum

Les ponts Atum ne se chargent que lorsque Atum est installé. Chacun ajoute aux listes de recettes propres d'Atum : chaque entrée prend donc un `name`, le nom de registre de la recette.

```json
{
  "bridge": "atum:quern",
  "add": [
    { "name": "mypack:flint_dust", "input": "minecraft:flint", "output": "minecraft:gunpowder", "rotations": 3 }
  ]
}
```

| Pont                      | Clés                                                               |
| ------------------------- | ------------------------------------------------------------------ |
| `atum:kiln`               | `name`, `input`, `output`, `experience?` (un nombre, 0 par défaut) |
| `atum:kiln_ore`           | `name`, `input` (un nom de minerai), `output`, `experience?`       |
| `atum:quern`              | `name`, `input`, `output`, `rotations` (un nombre entier)          |
| `atum:quern_ore`          | `name`, `input` (un nom de minerai), `output`, `rotations`         |
| `atum:spinning_wheel`     | `name`, `input`, `output`, `rotations`                             |
| `atum:spinning_wheel_ore` | `name`, `input` (un nom de minerai), `output`, `rotations`         |

Les ponts `_ore` prennent comme texte `input` un nom du dictionnaire de minerais, comme `ingotIron`, et partagent la liste de leur pont simple ; les deux genres se lisent et se retirent par `input` et `output`.

### The Aurorian

Les ponts de The Aurorian ne se chargent que lorsque The Aurorian est installé.

```json
{
  "bridge": "theaurorian:moonlight_forge",
  "add": [
    { "input1": "minecraft:iron_ingot", "input2": "minecraft:coal", "output": "minecraft:diamond" }
  ]
}
```

| Pont                          | Clés                         |
| ----------------------------- | ---------------------------- |
| `theaurorian:moonlight_forge` | `input1`, `input2`, `output` |
| `theaurorian:scrapper`        | `input`, `output`            |

Chacune de `input1`, `input2` et `input` est un objet ou un nom de minerai `#` et doit correspondre à au moins un objet. `output` est un objet. Toutes les clés sont obligatoires, et aucune n'est facultative sur l'un ou l'autre pont.

`theaurorian:moonlight_forge` ajoute une recette pour chaque paire de stacks correspondant à `input1` et `input2`. `theaurorian:scrapper` ajoute une recette pour chaque stack correspondant à `input`.

### Better With Addons

Les ponts Better With Addons ne se chargent que lorsque Better With Addons est installé. Deux d'entre eux demandent aussi un module de Better With Mods : `betterwithaddons:packing` et `betterwithaddons:spindle` demandent le module CondensedOutputs de Better With Mods, et un pont dont la classe manque est consigné et ignoré.

```json
{
  "bridge": "betterwithaddons:sand_net",
  "add": [
    { "outputs": ["minecraft:gold_nugget", "minecraft:flint"], "input": "minecraft:gravel", "sand": 2 }
  ]
}
```

| Pont                                   | Clés                                     |
| -------------------------------------- | ---------------------------------------- |
| `betterwithaddons:drying_box`          | `input`, `output`                        |
| `betterwithaddons:soaking_box`         | `input`, `output`                        |
| `betterwithaddons:tatara`              | `input`, `output`                        |
| `betterwithaddons:fire_net`            | `outputs`, `input`, `sand?`              |
| `betterwithaddons:sand_net`            | `outputs`, `input`, `sand?`              |
| `betterwithaddons:water_net`           | `outputs`, `input`, `sand?`              |
| `betterwithaddons:infuser`             | `recipe`, `spirits`                      |
| `betterwithaddons:transmutation`       | `input`, `spirits`, `output`             |
| `betterwithaddons:packing`             | `output`, `jeiOutput?`, `input`          |
| `betterwithaddons:spindle`             | `outputs`, `input`, `consumesSpindle`    |
| `betterwithaddons:lure_tree`           | `stack`, `amount`                        |
| `betterwithaddons:lure_tree_blacklist` | `entity` (un nom de registre d'entité)   |
| `betterwithaddons:rotting`             | `match`, `time?`, `baseName?`, `rotted?` |

`input` est un objet, un nom `#ore` ou des objets joints par `|`. `outputs` est une liste d'objets. `spirits`, `sand`, `amount` et `time` sont des nombres entiers, et `consumesSpindle` vaut true ou false. Le `recipe` de l'infuser est une recette d'artisanat au format partagé du genre `crafting`. Le `output` de `betterwithaddons:packing` est un état de bloc, un nom de bloc avec des propriétés facultatives comme dans `minecraft:stone[variant=granite]`, et `jeiOutput` est un objet affiché dans JEI. `betterwithaddons:lure_tree` n'a pas de sortie : un `remove` nomme donc l'aliment comme `input`. `betterwithaddons:rotting` prend `match` comme l'objet qui pourrit, `baseName` comme nom de l'étape de pourrissement et `rotted` comme l'objet qu'il devient. Sans valeur, `time` vaut la valeur de configuration de 72000, que la configuration modifiée ne suit pas, `baseName` vaut `food` et `rotted` vaut `betterwithaddons:rotten_food`. `betterwithaddons:lure_tree_blacklist` ajoute une entité à la liste noire de l'arbre à leurres, et un `remove` nomme l'entité comme `input` par son nom de classe.

### Better With Mods

Les ponts Better With Mods ne se chargent que lorsque Better With Mods est installé.

```json
{
  "bridge": "betterwithmods:cauldron",
  "add": [
    { "input": ["#ingotIron*2", "minecraft:gunpowder"], "output": ["mypack:red_mash"], "heat": 2, "priority": 2 }
  ]
}
```

| Pont                            | Clés                                                                                                                                                   |
| ------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `betterwithmods:cauldron`       | `input` (liste d'ingrédients comptés), `output` (liste de stacks), `heat?` (nombre entier), `ignoreHeat?` (true ou false), `priority?` (nombre entier) |
| `betterwithmods:crucible`       | `input` (liste d'ingrédients comptés), `output` (liste de stacks), `heat?` (nombre entier), `ignoreHeat?` (true ou false), `priority?` (nombre entier) |
| `betterwithmods:heat`           | `input` (ingrédient de bloc), `heat` (nombre entier)                                                                                                   |
| `betterwithmods:hopper`         | `name` (texte), `input` (ingrédient compté), `output?` (liste de stacks), `inWorldItemOutput?` (liste de stacks)                                       |
| `betterwithmods:hopper_filters` | `name` (texte), `filter` (ingrédient), `filtered?` (liste d'ingrédients)                                                                               |
| `betterwithmods:kiln`           | `input` (ingrédient de bloc), `output` (liste de stacks), `heat?` (nombre entier), `ignoreHeat?` (true ou false)                                       |
| `betterwithmods:mill`           | `input` (liste d'ingrédients comptés), `output` (liste de stacks), `sound?` (texte), `ticks?` (nombre entier), `priority?` (nombre entier)             |
| `betterwithmods:saw`            | `input` (ingrédient de bloc), `output` (liste de stacks)                                                                                               |
| `betterwithmods:turntable`      | `input` (ingrédient de bloc), `output?` (liste de stacks), `outputBlock?` (état de bloc), `rotations?` (nombre entier)                                 |

Un ingrédient de bloc est un objet avec une clé `ingredient`, `{ "ingredient": "#ore" }` ou `{ "ingredient": "mod:item meta" }`. Le kiln, la scie, le plateau tournant et le chauffage le prennent. Un nom de minerai dans un ingrédient de bloc est lu en stacks quand le pont se construit.

Un ingrédient compté est `#ore*N` ou `mod:item meta*N`. Le nombre après `*` vaut 1 quand il est omis. Le chaudron, le creuset, le moulin et la trémie le prennent.

`heat` vaut 1 par défaut, `ignoreHeat` false et `priority` 1 sur le chaudron et le creuset. Le `heat` et le `ignoreHeat` du kiln ont les mêmes défauts. Sur le moulin, `ticks` et `priority` valent 1 par défaut, et `sound` n'est appliqué que s'il est donné. Le `outputBlock` du plateau tournant vaut `minecraft:air` et `rotations` 1. Le `output` du plateau tournant, et les `output` et `inWorldItemOutput` de la trémie, valent par défaut une liste vide, et il en va de même pour la liste `filtered` d'un filtre de trémie. Le `name` d'un filtre de trémie n'a pas de valeur par défaut et reste obligatoire.

Une entrée `remove` prend `input`, `output` ou `all`, comme sur les autres ponts. Le chauffage et le filtre de trémie ne prennent que `input` et `all`. Sur la trémie, `input` correspond aux entrées et `output` à l'insertion et aux sorties dans le monde. Sur le filtre de trémie, `input` correspond au nom, au filtre ou aux objets filtrés. Retirer depuis le kiln, la scie ou le plateau tournant vide aussi le cache de recettes de cette machine.

L'enclume de Better With Mods (`betterwithmods:anvil`) est documentée dans les tables d'artisanat.

### The Betweenlands

Les ponts The Betweenlands ne se chargent que lorsque The Betweenlands est installé. Leurs ids utilisent l'id de mod `thebetweenlands`.

```json
{
  "bridge": "thebetweenlands:purifier",
  "add": [
    { "output": "minecraft:iron_ingot", "input": "minecraft:iron_ore" }
  ]
}
```

| Pont                                    | Clés                                                                                           |
| --------------------------------------- | ---------------------------------------------------------------------------------------------- |
| `thebetweenlands:animator`              | `input`, `fuel`, `life`, `result?`, `lootTable?`, `entity?`, `render?`                         |
| `thebetweenlands:compost`               | `amount`, `time`, `input`                                                                      |
| `thebetweenlands:crab_pot_bubbler`      | `output`, `input`                                                                              |
| `thebetweenlands:crab_pot_silt`         | `output`, `input`                                                                              |
| `thebetweenlands:druid_altar`           | `input1`, `input2`, `input3`, `input4`, `output`                                               |
| `thebetweenlands:pestle_mortar`         | `output`, `input`                                                                              |
| `thebetweenlands:purifier`              | `output`, `input`                                                                              |
| `thebetweenlands:smoking_rack`          | `output`, `time?`, `input`                                                                     |
| `thebetweenlands:steeping_pot`          | `output`, `fluid`, `input`, une liste d'objets                                                 |
| `thebetweenlands:steeping_pot_fluid`    | `fluidOutput`, `fluid`, `input` (une liste d'objets), `meta?` (un nombre entier, 0 par défaut) |
| `thebetweenlands:steeping_pot_accepted` | `stack` (un objet que le pot accepte)                                                          |

Tous les objets s'écrivent `stack` ; `fluid` est un fluide avec une quantité facultative. `amount`, `fuel`, `life` et `time` sont des nombres entiers. Le `time` du fumoir est facultatif, 1 par défaut, et l'animator prend l'un de `result`, `lootTable` ou `entity`. L'animator se retire par `input` ou `result`, ou par `output` écrit `#<id de table de butin>` pour sa table de butin, ou `#<id de registre d'entité>`, comme `#minecraft:zombie`, pour son entité. Le pont de compost se retire par `input` seulement, et les autres par `input` ou `output`.

Le pont `thebetweenlands:steeping_pot` oublie à chaque rechargement les objets qu'il accepte. `thebetweenlands:steeping_pot_accepted` et `thebetweenlands:steeping_pot_fluid` remplacent cette partie : le premier ajoute les objets acceptés, un `stack` par entrée, et le second ajoute la recette de fluide. Une entrée `remove` de `steeping_pot_accepted` correspond sur `stack`, et `all` au niveau du fichier vide chaque objet accepté.

### Quarry Plus

`quarryplus:workbench` ne se charge que lorsque Quarry Plus est installé et utilise l'adaptateur `quarryplus_native`.

```json
{
  "bridge": "quarryplus:workbench",
  "add": [
    { "name": "mypack:iron_block_craft", "output": "minecraft:iron_block", "energy": 4000, "inputs": ["minecraft:iron_ingot 0*9"] }
  ]
}
```

`name` est le nom de la recette ; sans `:`, elle va dans l'espace de noms `rdpl`. `output` est un objet et `energy` un nombre supérieur à 0. `inputs` est une liste d'un ou plusieurs objets ou noms `#ore`, un emplacement chacun. Un objet porte sa quantité comme `minecraft:iron_ingot 0*9`, un nom de minerai comme `#ingotIron*9` ; une quantité omise vaut 1. Un `remove` par `input` ou `output` fonctionne.

### Machines Astral Sorcery

Les ponts Astral Sorcery ne se chargent que lorsque Astral Sorcery est installé. La plupart sont des ponts simples qui déclarent leurs clés dans le fichier de pont. L'autel, les constellations, l'effet de la carte des constellations, l'arbre des atouts, les quatre ponts de chance de minerai et le pont de recherche passent par l'adaptateur `astralsorcery_native`, si bien que leurs fichiers de pont nomment une `machine` à la place de `class`, `add` et `list`. Voici les limites connues :

- Chaque changement d'Astral doit aussi figurer dans le pack côté client : le journal, JEI et les identifiants de recette viennent du registre du client, et aucun paquet ne les synchronise.
- Les changements d'infusion réassignent les identifiants de recette sauvegardés dans les autels d'infusion posés.
- L'infusion ne peut pas régler la consommation multiple.
- La `constellation` de la transmutation de lumière, y compris sur le pont à bloc, n'accepte que les constellations majeures.
- Les ajouts à l'autel ne peuvent pas régler un temps de fabrication, et les changements d'autel ne sont pas transmis à JEI.
- Les changements de recherche ne fonctionnent que côté client ; un serveur dédié consigne une ligne et les ignore.
- `/rdpl reload` sur un serveur dédié n'atteint pas les clients. Après un changement de constellation ou d'arbre des atouts, redémarrez le serveur et les clients.

```json
{
  "bridge": "astralsorcery:infusion",
  "remove": [
    { "output": "minecraft:emerald" }
  ],
  "add": [
    { "output": "mypack:star_crystal", "input": "minecraft:quartz", "consumptionChance": 0.5 }
  ]
}
```

| Pont                                        | Machine                                                | Clés d'entrée                                                                                                                                                                                                                                                                                    |
| ------------------------------------------- | ------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `astralsorcery:altar`                       | Autel stellaire (adaptateur)                           | `tier`, l'un de `discovery`, `attunement`, `constellation` ou `trait` ; `id` ; `output` ; `rows` ; `key` ; `outer`, facultatif ; `starlight`, facultatif, 1 par défaut et ramené au maximum du palier ; `constellation`, facultatif ; `attunement_slots`, `constellation_slots` et `trait_slots` |
| `astralsorcery:chalice_interaction`         | Interaction de liquide au calice                       | `probability`, facultatif, un nombre entier, 1 par défaut ; `fluid1` et `fluid2`, des noms de fluide ; `action`, un objet avec `chance1` et `chance2`, tous deux facultatifs, 1.0 par défaut, et `result`                                                                                        |
| `astralsorcery:fountain`                    | Fontaine                                               | `fluid`, un nom de fluide ; `rarity`, un nombre entier ; `guaranteedAmount`, un nombre entier ; `additionalRandomAmount`, un nombre entier                                                                                                                                                       |
| `astralsorcery:grindstone`                  | Meule                                                  | `recipe`, un objet avec `input`, un objet, ou `inputOre`, un objet avec `ore`, un nom du dictionnaire des minerais ; `output`, un objet ; `chance`, un nombre entier ; `doubleChance`, un nombre                                                                                                 |
| `astralsorcery:infusion`                    | Infusion stellaire                                     | `output`, un objet ; `input`, un objet ; `consumptionChance`, facultatif, un nombre, 0.05 par défaut ; `chalices`, facultatif, `true` ou `false`, `true` par défaut                                                                                                                              |
| `astralsorcery:infusion_low`                | Infusion stellaire à faible consommation               | `output`, un objet ; `input`, un objet ; `consumptionChance`, facultatif, un nombre, 0.05 par défaut ; `chalices`, facultatif, `true` ou `false`, `true` par défaut                                                                                                                              |
| `astralsorcery:light_transmutation_block`   | Transmutation de lumière, entrée de bloc               | `input`, un bloc ; `output`, un état de bloc ; `inputDisplay`, un objet ; `outputDisplay?`, un objet, `empty` par défaut ; `cost`, un nombre ; `constellation?`, le nom d'une constellation majeure                                                                                              |
| `astralsorcery:light_transmutation`         | Transmutation de lumière                               | `transmutation`, un objet avec `input`, un état de bloc ; `output`, un état de bloc ; `cost`, un nombre ; `constellation`, facultatif, le nom d'une constellation majeure                                                                                                                        |
| `astralsorcery:lightwell`                   | Puits lumineux                                         | `catalyst`, un objet ; `fluid`, un nom de fluide ; `productionMultiplier` et `shatterMultiplier`, des nombres ; `color`, un objet avec `rgb`                                                                                                                                                     |
| `astralsorcery:lightwell_nocolor`           | Puits lumineux sans couleur                            | Les clés de `astralsorcery:lightwell`, sans `color`                                                                                                                                                                                                                                              |
| `astralsorcery:constellation_map_effect`    | Effet de la carte des constellations (adaptateur)      | `constellation` ; `enchantments`, une liste de `enchantment`, `min`, `max` et `ignoreCompatibility` facultatif ; `potions`, une liste de `potion`, `min` et `max`                                                                                                                                |
| `astralsorcery:aevitas_ore_perk`            | Atout de minerai Aevitas (adaptateur)                  | `ore` ; `weight`, un nombre entier                                                                                                                                                                                                                                                               |
| `astralsorcery:mineralis_ritual`            | Rituel de Mineralis (adaptateur)                       | `ore` ; `weight`, un nombre entier                                                                                                                                                                                                                                                               |
| `astralsorcery:treasure_shrine`             | Sanctuaire au trésor (adaptateur)                      | `ore` ; `weight`, un nombre entier                                                                                                                                                                                                                                                               |
| `astralsorcery:perk_void_trash_replacement` | Atout de remplacement des déchets du vide (adaptateur) | `ore` ; `weight`, un nombre entier                                                                                                                                                                                                                                                               |
| `astralsorcery:research`                    | Nœuds de recherche (adaptateur)                        | voir Recherche d'Astral Sorcery                                                                                                                                                                                                                                                                  |
| `astralsorcery:constellation`               | Constellations et objets de signature (adaptateur)     | voir Constellations d'Astral Sorcery                                                                                                                                                                                                                                                             |
| `astralsorcery:perk_tree`                   | Arbre des atouts (adaptateur)                          | voir Arbre des atouts d'Astral Sorcery                                                                                                                                                                                                                                                           |
| `astralsorcery:stage_level_cap`             | Plafond de niveau d'atout par stade de jeu             | `stage`, un nom de stade de jeu ; `levelCap`, un nombre entier de 1 à 100                                                                                                                                                                                                                        |
| `astralsorcery:stage_constellation`         | Découverte de constellation par stade de jeu           | `stage`, un nom de stade de jeu ; `constellation`, le nom complet de la constellation, par exemple `astralsorcery.constellation.discidia`                                                                                                                                                        |

`astralsorcery:light_transmutation_block` est la transmutation de lumière pour une entrée de bloc. `inputDisplay` est obligatoire, car le mod échoue sur une entrée de bloc avec un affichage vide. `astralsorcery:lightwell_nocolor` prend les clés du puits lumineux sans `color` et n'enregistre aucune couleur, comme le fait GroovyScript. Comme pour `astralsorcery:light_transmutation`, `constellation` n'accepte que les constellations majeures.

La meule prend `input` ou `inputOre` dans son `recipe` ; avec `inputOre`, chaque objet de cette entrée du dictionnaire des minerais est broyé. `astralsorcery:stage_level_cap` et `astralsorcery:stage_constellation` demandent ensemble Astral Sorcery, CraftTweaker et Game Stages, car le mod ne les lit qu'à ce prix. Un plafond de niveau limite le niveau d'atout d'un joueur tant qu'il possède le stade. Une constellation qui a au moins un stade listé ne peut être découverte que par un joueur possédant un de ses stades, et une constellation sans stade reste ouverte à tous.

### Constellations d'Astral Sorcery

`astralsorcery:constellation` ajoute et retire des constellations entières ainsi que leurs objets de signature, les objets qui vont dans le papier de constellation et la cape.

```json
{
  "bridge": "astralsorcery:constellation",
  "remove": [
    { "input": "astralsorcery.constellation.bootes" },
    { "input": "astralsorcery.constellation.discidia.signature" }
  ],
  "add": [
    {
      "type": "major",
      "name": "square",
      "color": "0xE01903",
      "connections": [[12, 2, 2, 2], [12, 12, 12, 2], [2, 12, 12, 12], [2, 2, 2, 12]],
      "signature": ["minecraft:diamond", "#gemEmerald"]
    },
    {
      "type": "minor",
      "name": "slow",
      "connections": [[10, 5, 5, 5], [5, 10, 5, 5]],
      "phases": ["FULL", "NEW"]
    },
    { "constellation": "astralsorcery.constellation.discidia", "signature": ["minecraft:gold_ingot"] }
  ]
}
```

Une entrée d'ajout avec `type` crée une constellation. Une entrée d'ajout avec `constellation` donne des objets de signature à une constellation existante.

| Clé             | Valeur                                                                                                                                                  |
| --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`          | `major`, `weak` ou `minor`                                                                                                                              |
| `name`          | Lettres minuscules, chiffres et tirets bas. Le nom complet devient `astralsorcery.constellation.<name>`                                                 |
| `connections`   | Les lignes, chacune `[x1, y1, x2, y2]` avec des nombres entiers de 0 à 29. Chaque extrémité est une étoile, et une ligne relie deux étoiles différentes |
| `stars`         | Facultatif. D'autres étoiles, chacune `[x, y]` de 0 à 29                                                                                                |
| `color`         | Facultatif. Un nombre entier, ou un texte comme `0xE01903` ou `#E01903`                                                                                 |
| `phases`        | `minor` seulement, et obligatoire là. Une liste de `FULL`, `WANING3_4`, `WANING1_2`, `WANING1_4`, `NEW`, `WAXING1_4`, `WAXING1_2` et `WAXING3_4`        |
| `signature`     | Une liste d'objets : `modid:item`, `modid:item:meta`, `#oreName` ou `~fluid`. Facultatif sur une nouvelle constellation                                 |
| `constellation` | Le nom complet de la constellation qui reçoit les objets de signature                                                                                   |

Dans `remove`, l'`input` est soit le nom complet d'une constellation, soit ce nom suivi de `.signature`, ce qui retire tous ses objets de signature, soit un objet, ce qui retire les objets de signature qui l'acceptent.

Donnez à une nouvelle constellation ces clés de lang : `astralsorcery.constellation.<name>` pour son nom et `astralsorcery.constellation.<name>.info` pour sa ligne de thème. Le journal affiche aussi `.effect`, `.enchantments`, `.capeeffect`, `.ritual` et `.trait` après le même nom lorsqu'elles existent.

Voici les limites :

- Une nouvelle constellation `weak` ou `major` peut être découverte et accordée, mais elle n'a ni rituel, ni effet de cape, ni atout racine. Un piédestal de rituel avec son cristal ne fait rien.
- Ajouter ou retirer une constellation change les nuits où chaque constellation apparaît, y compris dans les mondes existants.
- Retirer une constellation désaccorde pour de bon les joueurs qui y sont accordés. Ses cristaux collecteurs disparaissent sans drop, et les papiers qui la représentent se transforment en une autre constellation. Ce que les joueurs ont découvert est conservé et revient si la constellation est ajoutée de nouveau.
- Ne rajoutez jamais un nom retiré avec l'autre type, `minor` à la place de `weak` ou `major`, ou l'inverse : ses cristaux font planter le jeu.
- Ne retirez jamais toutes les constellations `weak` et `major` : l'amélioration des cristaux en exige au moins une.
- Un changement de signature réécrit les recettes du papier et de la cape de constellation, ainsi que le journal. Les autres recettes d'autel gardent leurs objets.
- Après un rechargement, un monde où `doDaylightCycle` est désactivé n'a aucune constellation dans son ciel tant que la règle n'est pas réactivée.

### Arbre des atouts d'Astral Sorcery

`astralsorcery:perk_tree` retire des atouts, et ses entrées d'ajout font chacune une opération, nommée par `op`.

```json
{
  "bridge": "astralsorcery:perk_tree",
  "remove": [
    { "input": "astralsorcery.mec_inc_ms_2" }
  ],
  "add": [
    { "op": "disable", "perk": "astralsorcery:key_reach" },
    { "op": "modify", "perk": "astralsorcery:med_inc_ms", "multiplier": 2.0 },
    { "op": "move", "perk": "astralsorcery:magnet_ats_reach", "x": 30, "y": 30 },
    { "op": "connect", "perk": "astralsorcery:med_inc_ms", "to": "astralsorcery:magnet_ats_reach" },
    { "op": "disconnect", "perk": "astralsorcery:med_inc_ms", "to": "astralsorcery:not_vic_dodge_ms" },
    {
      "op": "add",
      "perk": "mypack:swift",
      "x": 40,
      "y": 12,
      "connect": ["astralsorcery:med_inc_ms"],
      "modifiers": [{ "type": "astralsorcery.movespeed", "mode": "added_multiply", "value": 0.1 }]
    },
    { "op": "levels", "cap": 5, "xp": [200, 250, 300, 350, 400] }
  ]
}
```

| `op`                      | Clés                                                                                                                                                                                                                                                                                            |
| ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disable`                 | `perk`. L'atout reste dans l'arbre et ses bonus d'attribut cessent                                                                                                                                                                                                                              |
| `modify`                  | `perk` ; `multiplier`, de 0.001 à 1000, multiplie ce que l'atout donne                                                                                                                                                                                                                          |
| `move`                    | `perk` ; `x` et `y`, nombres entiers de -1000 à 1000, un point qu'aucun autre atout n'occupe                                                                                                                                                                                                    |
| `connect` ou `disconnect` | `perk` et `to`, les deux atouts                                                                                                                                                                                                                                                                 |
| `add`                     | `perk`, le nouvel identifiant avec votre espace de noms ; `x` et `y` ; `connect`, une liste d'au moins un atout ; `modifiers`, une liste de `type`, un attribut tel que `astralsorcery.movespeed` ; `mode`, l'un de `addition`, `added_multiply` ou `stacking_multiply` ; et `value`, un nombre |
| `levels`                  | `cap`, le niveau d'atout le plus haut, de 1 à 100 ; `xp`, l'expérience que prend chaque niveau, un nombre entier par niveau. L'un ou l'autre peut être omis                                                                                                                                     |

Dans `remove`, écrivez l'identifiant de l'atout avec un point à la place des deux-points, `astralsorcery.mec_inc_ms_2`, car un texte avec deux-points est lu comme un objet. Un `output` de `base`, `root`, `major`, `key`, `epiphany` ou `focus` retire tous les atouts de ce genre.

Donnez à un nouvel atout les clés de lang `perk.<namespace>.<path>.name` et `perk.<namespace>.<path>.desc`.

Voici les limites :

- `disable` n'arrête pas l'effet spécial d'un atout clé ou d'un atout racine. Retirez l'atout pour arrêter cet effet aussi.
- Un atout retiré quitte la progression d'un joueur au prochain démarrage du serveur ou du monde, et son point revient. Il n'est pas rendu si l'atout revient. Les points libres d'un atout épiphanie retiré sont conservés.
- Les joueurs accordés à une constellation dont l'atout racine est retiré n'ont plus de point de départ dans l'arbre.
- Un plafond de niveau plus bas ne retire aucun atout, mais un joueur au-dessus ne peut plus dépenser de points tant que ses points ne sont pas de nouveau supérieurs à zéro.
- Après un rechargement, les joueurs du monde se reconnectent pour voir le changement. En solo, reconnectez-vous avant de débloquer un autre atout. Un joueur qui possède déjà un atout créé par `add` garde ses anciennes valeurs jusqu'au redémarrage du serveur ou du monde.

### Recherche d'Astral Sorcery

`astralsorcery:research` retire, ajoute, déplace et relie les nœuds du journal. Dans `remove`, l'`input` est le nom d'un nœud.

```json
{
  "bridge": "astralsorcery:research",
  "remove": [
    { "input": "CPAPER" }
  ],
  "add": [
    {
      "name": "MY_NODE",
      "tab": "discovery",
      "x": 3,
      "z": 4,
      "icon": "minecraft:pumpkin",
      "pages": [
        { "type": "text", "key": "mypack.journal.my_node.1" },
        { "type": "empty" },
        { "type": "discovery", "output": "astralsorcery:blockaltar 1" }
      ],
      "connections": ["ALTAR1"]
    },
    { "op": "move", "name": "SOOTYMARBLE", "x": 5, "z": 4 },
    { "op": "connect", "from": "MY_NODE", "to": "SOOTYMARBLE" },
    { "op": "disconnect", "from": "SHRINES", "to": "WAND" }
  ]
}
```

| `op`                      | Clés                                                                                                                                                                                                                                                                                                                 |
| ------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `node`, ou aucun `op`     | `name`, nouveau et unique ; `tab`, l'un de `discovery`, `exploration`, `attunement`, `constellation`, `radiance` ou `brilliance` ; `x` et `z`, nombres entiers de -100 à 100, un emplacement qu'aucun autre nœud n'occupe ; `icon`, un objet, ou `texture` ; `pages` ; `connections`, facultatif, une liste de nœuds |
| `move`                    | `name`, `x` et `z`                                                                                                                                                                                                                                                                                                   |
| `connect` ou `disconnect` | `from` et `to`, les deux nœuds                                                                                                                                                                                                                                                                                       |

Une `texture` est un objet avec `location`, l'un de `items`, `blocks`, `gui`, `misc`, `models`, `effect` ou `environment`, et `name`, un fichier dans `assets/astralsorcery/textures/<location>/` sans `.png`. `rows` et `columns`, donnés ensemble, lisent le fichier comme une planche de sprites.

| Page `type`                                           | Affiche                                                                                 |
| ----------------------------------------------------- | --------------------------------------------------------------------------------------- |
| `text`                                                | Le texte de la clé de lang dans `key`. `<NL>` dans le texte commence une nouvelle ligne |
| `empty`                                               | Rien                                                                                    |
| `discovery`, `attunement`, `constellation` ou `trait` | La recette d'autel de ce niveau qui fabrique `output`, un objet                         |

Le titre d'un nouveau nœud est la clé de lang `research.<NAME>.name`. Pour remplacer un nœud, retirez-le et ajoutez-en un de même nom dans le même fichier. Après un rechargement, rouvrez l'onglet pour voir le changement.

### Bewitchment

Les ponts Bewitchment ne se chargent que lorsque Bewitchment est installé. Son four prend un objet comme entrée, et non un nom de minerai.

```json
{
  "bridge": "bewitchment:oven",
  "add": [
    { "name": "mypack:bone_oven", "input": "minecraft:bone", "output": "minecraft:stick", "byproduct": "minecraft:flint", "chance": 0.5, "requiresJar": false }
  ]
}
```

| Pont                         | Clés                                                                                                                                                                                                                                                          |
| ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bewitchment:altar_upgrade`  | `type`, `state` ou `item`, `gain?`, `multiplier?`                                                                                                                                                                                                             |
| `bewitchment:athame_loot`    | `entity` (un prédicat d'entité), `loot` (une liste d'objets)                                                                                                                                                                                                  |
| `bewitchment:brew`           | `name`, `input` (un ingrédient), `output?` (un objet), `effect` (un objet : `potion`, `duration`, `amplifier`), `outputCheck?` (un ingrédient, qui demande `output`)                                                                                          |
| `bewitchment:cauldron`       | `name`, `input` (une liste d'ingrédients), `output` (une liste d'objets)                                                                                                                                                                                      |
| `bewitchment:curse`          | (suppression seulement)                                                                                                                                                                                                                                       |
| `bewitchment:distillery`     | `name`, `input` (une liste d'ingrédients), `output` (une liste d'objets)                                                                                                                                                                                      |
| `bewitchment:fortune`        | (suppression seulement)                                                                                                                                                                                                                                       |
| `bewitchment:frostfire`      | `name`, `input` (un ingrédient), `output` (un objet)                                                                                                                                                                                                          |
| `bewitchment:incense`        | `name`, `input` (une liste d'ingrédients), `effects` (une liste de potions), `time` (un nombre entier supérieur à 0)                                                                                                                                          |
| `bewitchment:oven`           | `name`, `input` (un objet), `output` (un objet), `byproduct?` (un objet, `empty` par défaut), `chance?` (un nombre), `requiresJar?` (vrai ou faux, faux par défaut)                                                                                           |
| `bewitchment:pet`            | `entity` (un nom de registre d'entité)                                                                                                                                                                                                                        |
| `bewitchment:ritual`         | `name`, `input` (une liste d'ingrédients), `sacrifice?` (un prédicat d'entité), `output` (une liste d'objets), `remote?` (vrai ou faux), `time`, `startingPower`, `runningPower`, `small` (nombres entiers supérieurs à 0), `medium`, `big` (nombres entiers) |
| `bewitchment:sigil`          | `name`, `input` (une liste d'ingrédients), `output` (un objet)                                                                                                                                                                                                |
| `bewitchment:spinning_wheel` | `name`, `input` (une liste d'ingrédients), `output` (une liste d'objets)                                                                                                                                                                                      |

Le pont `altar_upgrade` est un pont adaptateur. `type` vaut `cup`, `pentacle`, `sword` ou `wand`, et chaque entrée prend exactement une de ces clés : `state`, un état de bloc, ou `item`, un nom d'objet ou de minerai. `gain` est un nombre entier et `multiplier` un nombre quelconque, décimaux et négatifs compris ; tous deux valent 0 quand on les omet. Un `remove` par `output` nomme le type d'amélioration, comme `cup`, et retire toutes les améliorations de ce type. `curse` et `fortune` ne font que retirer ce que la liste contient déjà.

Un brew se retire par `input`, qui correspond aussi au nom de registre de sa potion, comme `minecraft:strength`. Un incense se retire par `input` sous la forme `#potion:<nom de potion>`, comme `#potion:minecraft:haste`. Un rituel sans sortie s'écrit avec `"output": []`, une liste vide.

### Blood Arsenal

Les ponts Blood Arsenal ne se chargent que lorsque Blood Arsenal est installé.

```json
{
  "bridge": "bloodarsenal:sanguine_infusion",
  "add": [
    { "output": "mypack:ruby_dust", "cost": 500, "infuse": "minecraft:redstone", "inputs": [{ "left": "minecraft:gold_ingot", "right": 2 }] }
  ]
}
```

| Pont                              | Clés                                                                                                                                                 |
| --------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bloodarsenal:sanguine_blacklist` | `class` (un nom de classe)                                                                                                                           |
| `bloodarsenal:sanguine_infusion`  | `output` (un objet), `cost?` (un nombre entier, 0 par défaut), `infuse` (un objet), `inputs` (une liste de paires)                                   |
| `bloodarsenal:sanguine_modifier`  | `cost?` (un nombre entier, 0 par défaut), `modifier` (un texte), `levelMultiplier?` (un nombre entier, 0 par défaut), `inputs` (une liste de paires) |

Chaque paire de `inputs` est un objet avec `left`, un ingrédient, et `right`, un nombre entier. `left` peut aussi être un nom de minerai avec `#`, des objets joints par `|` (le premier compte), ou `filter:<objet, a|b ou #ore>`, qui prend `right` 0. La `class` de la liste noire est un nom de classe complet, cherché par son nom.

### Blood Magic

Les ponts Blood Magic ne se chargent que lorsque Blood Magic est installé.

```json
{
  "bridge": "bloodmagic:blood_altar",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "mypack:blood_gold", "minimumTier": 1, "syphon": 500, "consumeRate": 10, "drainRate": 5 }
  ]
}
```

| Pont                                | Clés                                                                                                                                                                                                                       |
| ----------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bloodmagic:alchemy_array`          | `input` (un ingrédient), `catalyst` (un ingrédient), `output` (un objet), `texture?` (un texte)                                                                                                                            |
| `bloodmagic:alchemy_array_catalyst` | (suppression seulement)                                                                                                                                                                                                    |
| `bloodmagic:alchemy_table`          | `inputs` (une liste d'ingrédients), `output` (un objet), `syphon?`, `ticks`, `minimumTier?` (nombres entiers ; `syphon` et `minimumTier` valent 0 par défaut)                                                              |
| `bloodmagic:blood_altar`            | `input` (un ingrédient), `output` (un objet), `minimumTier?`, `syphon?`, `consumeRate?`, `drainRate?` (nombres entiers, 0 par défaut)                                                                                      |
| `bloodmagic:meteor`                 | `catalyst` (un objet), `components` (une liste d'objets), `explosionStrength?` (un nombre, 0 par défaut), `radius` (un nombre entier), `cost?` (un nombre entier, défini après la création du météore, 1000000 par défaut) |
| `bloodmagic:sacrificial`            | `entity` (un texte), `value` (un nombre entier)                                                                                                                                                                            |
| `bloodmagic:tartaric_forge`         | `inputs` (une liste d'ingrédients), `output` (un objet), `minimumSouls?`, `soulDrain?` (nombres, 0 par défaut)                                                                                                             |
| `bloodmagic:tranquility_block`      | `block` (un bloc), `tranquility` (un objet : `type`, un nom de type de tranquillité, et `value`, un nombre)                                                                                                                |
| `bloodmagic:tranquility`            | `state` (un état de bloc), `type` (un texte), `value` (un nombre)                                                                                                                                                          |

Chaque entrée de `components` d'un météore est un objet avec `weight`, un nombre entier, et `oreName`, un nom du dictionnaire des minerais. Le `cost` du météore ne fait pas partie de son constructeur ; RDPL le définit sur le météore une fois celui-ci construit. La clé `entity` de `sacrificial` est le nom de l'entité sans son espace de noms. Un `remove` sacrificiel par input prend l'entité sous la forme `#minecraft:villager` ; un nom nu ne correspond plus. `alchemy_array` se retire par input seulement, `alchemy_array_catalyst` se retire par son catalyseur, et `tranquility_block` ajoute la valeur pour chaque état du bloc.

`bloodmagic:alchemy_array_catalyst` n'a pas d'entrée d'ajout. Une entrée `remove` correspond au catalyseur sur `input`. `bloodmagic:tranquility_block` règle la valeur de tranquillité de chaque état de `block`.

### Botania Tweaks

Les ponts Botania Tweaks ne se chargent que lorsque Botania Tweaks est installé. Le constructeur d'agglomération et les pages d'agglomération passent par l'adaptateur `botania_native`, si bien que leurs fichiers de pont nomment une `machine`.

```json
{
  "bridge": "botaniatweaks:agglomeration",
  "add": [
    { "inputs": ["minecraft:diamond", "#gemEmerald"], "output": "mypack:agglomerated_gem", "mana": 5000, "colorStart": 0, "colorEnd": 16777215, "center": "minecraft:diamond_block", "edge": "minecraft:emerald_block", "corner": "minecraft:lapis_block" }
  ]
}
```

```json
{
  "bridge": "botaniatweaks:agglomeration_multiblock",
  "add": [
    { "inputs": ["minecraft:flint"], "output": "minecraft:diamond", "mana": 4242, "checker": { "five": "minecraft:stone", "four": "minecraft:cobblestone" }, "allReplacement": "minecraft:air" }
  ]
}
```

```json
{
  "bridge": "botaniatweaks:agglomeration_page",
  "add": [
    { "entry": "botania.entry.terrasteel", "name": "mypack.page", "inputs": ["minecraft:flint"], "output": "minecraft:prismarine_shard" }
  ]
}
```

| Pont                                     | Clés                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `botaniatweaks:agglomeration`            | `inputs` (une liste d'ingrédients), `output` (un objet), `mana?`, `colorStart?`, `colorEnd?` (nombres entiers ; `mana` vaut 500000 par défaut et au moins 1, les couleurs valent 0), `center`, `edge`, `corner` (états de bloc), `centerReplacement?`, `edgeReplacement?`, `cornerReplacement?` (états de bloc)                                                                                                                                                                                                                                                                                                                                                                      |
| `botaniatweaks:agglomeration_multiblock` | `inputs` (objets ou noms `#minerai`), `output` (un objet), `mana?`, `colorStart?`, `colorEnd?` (`mana` vaut 500000 et au moins 1, les couleurs 255 et 65280 par défaut) ; le multibloc sous forme `center`, `edge`, `corner`, ou `all`, ou `checker` (un objet avec `five` pour le centre et les coins et `four` pour les bords), l'une des trois formes, omise pour de la roche vivante au centre, un bloc de lapis sur les bords et de la roche vivante dans les coins ; le remplacement sous forme `centerReplacement`, `edgeReplacement`, `cornerReplacement` (ceux omis), ou `allReplacement`, ou `checkerReplacement`. Un bloc est `<mod>:<bloc>` avec un `:<meta>` facultatif |
| `botaniatweaks:agglomeration_page`       | `entry`, le nom de l'entrée du Lexicon ; `name` ; `index?` (par défaut après la dernière page) ; et les mêmes clés de recette que `botaniatweaks:agglomeration_multiblock`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |

Les trois clés `Replacement` sont des états de bloc omis par défaut. Un `remove` par `input` prend `#center:<bloc>`, `#edge:<bloc>` ou `#corner:<bloc>`, chacun avec un `:<meta>` facultatif. `inputs` prend des objets ou des noms de minerai, comme le fait le genre `ingredient`. Un `remove` sur `botaniatweaks:agglomeration` prend aussi `#mana:<quantité>` et `#centerReplacement:<bloc>`, `#edgeReplacement:<bloc>`, `#cornerReplacement:<bloc>`, et avec `"exact": true` il correspond à la recette entière, comme le fait le retrait de CraftTweaker, qui ignore les couleurs. Pour consommer un bloc quand la recette se termine (`consumeCenter` de CraftTweaker), donnez au remplacement `minecraft:air`. Les ponts `agglomeration_multiblock` et `agglomeration_page` retirent par leurs objets d'entrée et de sortie ; un `remove` sur le pont de page prend `#<nom d'entrée>` ou le nom de la page, et retire aussi la correspondance du Lexicon de l'objet.

### Botanic Additions

Les ponts Botanic Additions ne se chargent que lorsque Botanic Additions est installé.

```json
{
  "bridge": "botanicadds:gaia_plate",
  "add": [
    { "output": "minecraft:diamond", "mana": 10000, "inputs": ["minecraft:emerald", "#gemLapis"] }
  ]
}
```

| Pont                     | Clés                                                                                                            |
| ------------------------ | --------------------------------------------------------------------------------------------------------------- |
| `botanicadds:gaia_plate` | `output` (un objet), `mana?` (un nombre entier supérieur à 0, 1 par défaut), `inputs` (une liste d'ingrédients) |

La liste `inputs` prend des objets ou des noms de minerai, comme le fait le genre `ingredient`.

### Calculator

Les ponts Calculator ne se chargent que lorsque Calculator est installé. Chaque machine prend les clés de son propre genre, et chaque pont nomme sa machine par l'adaptateur.

```json
{
  "bridge": "calculator:calculator",
  "add": [
    { "inputs": ["minecraft:iron_ingot", "minecraft:redstone"], "outputs": ["mypack:iron_alloy"] }
  ]
}
```

| Pont                               | Clés                                                                                  |
| ---------------------------------- | ------------------------------------------------------------------------------------- |
| `calculator:algorithm_separator`   | `inputs` (1 objet ou nom de minerai), `outputs` (2 objets)                            |
| `calculator:analysing_chamber`     | `slot`, `location` (nombres entiers), `output` (un objet)                             |
| `calculator:atomic_calculator`     | `inputs` (3 objets ou noms de minerai), `outputs` (1 objet)                           |
| `calculator:calculator`            | `inputs` (2 objets ou noms de minerai), `outputs` (1 objet)                           |
| `calculator:conductor_mast`        | `input` (un objet ou nom de minerai), `value` (un nombre entier), `output` (un objet) |
| `calculator:extraction_chamber`    | `input` (un objet ou nom de minerai), `output` (un objet), `damaged?` (vrai ou faux)  |
| `calculator:fabrication_chamber`   | `inputs` (une liste de cartes de circuit), `output` (un objet)                        |
| `calculator:flawless_calculator`   | `inputs` (4 objets ou noms de minerai), `outputs` (1 objet)                           |
| `calculator:glowstone_extractor`   | `input` (un objet ou nom de minerai), `value` (un nombre entier)                      |
| `calculator:health_processor`      | `input` (un objet ou nom de minerai), `value` (un nombre entier)                      |
| `calculator:precision_chamber`     | `inputs` (1 objet ou nom de minerai), `outputs` (2 objets)                            |
| `calculator:processing_chamber`    | `inputs` (1 objet ou nom de minerai), `outputs` (1 objet)                             |
| `calculator:reassembly_chamber`    | `inputs` (1 objet ou nom de minerai), `outputs` (1 objet)                             |
| `calculator:redstone_extractor`    | `input` (un objet ou nom de minerai), `value` (un nombre entier)                      |
| `calculator:restoration_chamber`   | `inputs` (1 objet ou nom de minerai), `outputs` (1 objet)                             |
| `calculator:scientific_calculator` | `inputs` (2 objets ou noms de minerai), `outputs` (1 objet)                           |
| `calculator:starch_extractor`      | `input` (un objet ou nom de minerai), `value` (un nombre entier)                      |
| `calculator:stone_separator`       | `inputs` (1 objet ou nom de minerai), `outputs` (2 objets)                            |

Les listes `inputs` et `outputs` s'écrivent en texte : un nom d'objet, ou un nom de minerai précédé d'un `#` pour une entrée. Un objet en entrée peut se terminer par du SNBT, comme dans `calculator:circuitboard:8 {Stable:0,Analysed:1}`. `damaged` sur la chambre d'extraction est un indicateur, et les autres nombres entiers se lisent tels qu'ils sont écrits.

### Compact Machines

Le pont Compact Machines ne se charge que lorsque Compact Machines est installé. Il s'ajoute aux recettes de miniaturisation.

```json
{
  "bridge": "compactmachines3:miniaturization",
  "add": [
    { "name": "mypack:stone_cell", "input": "minecraft:stone", "output": "mypack:miniature_stone", "shape": [["XX", "X "]], "keys": { "X": { "state": "minecraft:stone" } } }
  ]
}
```

| Pont                               | Clés                                                                                                                                                                                     |
| ---------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `compactmachines3:miniaturization` | `name?`, `input` (un objet), `output` (un objet), `symmetrical?` (un indicateur), `ticks?` (un nombre entier, 100 par défaut), `shape` (une liste de couches), `keys` (un objet de clés) |

Chaque couche de `shape` est une liste de lignes de texte, et chaque caractère d'une ligne est une position. Un espace ou `_` désigne de l'air. Chaque lettre de `keys` est un objet avec `state`, un bloc écrit `modid:name` ou `modid:name:meta`, et les clés facultatives `ignoreMeta`, `nbt` (NBT écrit en texte) et `reference` (un objet). Une recette sans nom reçoit `rdpl:autogenerated_<n>`, le premier numéro libre. Le nom doit être unique parmi les recettes de miniaturisation.

### Cyclic

Les ponts Cyclic ne se chargent que lorsque Cyclic est installé.

```json
{
  "bridge": "cyclic:packager",
  "add": [
    { "output": "mypack:packed_coal", "inputs": ["minecraft:coal", "minecraft:coal"] }
  ]
}
```

| Pont                | Clés                                                                                                                            |
| ------------------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `cyclic:dehydrator` | `input` (un objet), `output` (un objet), `time?` (un nombre entier, 10 par défaut), `water?` (un nombre entier, 100 par défaut) |
| `cyclic:hydrator`   | `inputs` (une liste d'objets), `output` (un objet), `water?` (un nombre entier, 25 par défaut)                                  |
| `cyclic:melter`     | `inputs` (une liste d'objets), `fluidName` (un texte), `amount` (un nombre entier)                                              |
| `cyclic:packager`   | `output` (un objet), `inputs` (une liste d'objets)                                                                              |
| `cyclic:solidifier` | `inputs` (une liste d'objets), `output` (un objet), `fluidName` (un texte), `amount` (un nombre entier)                         |

La clé `fluidName` est un nom de fluide, et `amount` est la quantité de fluide en millibuckets. Un nom de fluide inconnu ignore l'entrée et consigne une erreur. Les clés `water` et `time` sont omises par défaut, donc ce sont les valeurs du tableau qui s'appliquent.

### Erebus

Les ponts Erebus ne se chargent que lorsque Erebus est installé. Le pont de matériau du composteur est un pont adaptateur.

```json
{
  "bridge": "erebus:offering_altar",
  "add": [
    { "output": "mypack:cursed_gem", "inputs": ["minecraft:bone", "#gemEmerald"] }
  ]
}
```

| Pont                         | Clés                                                                                                                                                                                                                                                                                                                                                                                  |
| ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `erebus:composter_blacklist` | `item` (un objet)                                                                                                                                                                                                                                                                                                                                                                     |
| `erebus:composter_material`  | `material` (l'un de `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`) |
| `erebus:composter_registry`  | `item` (un objet)                                                                                                                                                                                                                                                                                                                                                                     |
| `erebus:offering_altar`      | `output` (un objet), `inputs` (une liste d'ingrédients)                                                                                                                                                                                                                                                                                                                               |
| `erebus:smoothie`            | `output` (un objet), `container` (un objet), `fluids` (une liste de fluides), `inputs` (une liste d'ingrédients)                                                                                                                                                                                                                                                                      |

La clé `material` de `composter_material` nomme un matériau vanilla, l'un des noms ci-dessus, que le composteur ajoute à sa liste. Un matériau déjà présent dans la liste n'est pas ajouté une seconde fois. Un `remove` d'un smoothie par input prend `#container:<objet>` pour correspondre au contenant.

### EssentialCraft

Les ponts EssentialCraft ne se chargent que lorsque EssentialCraft est installé. Le pont de commerce du démon, le pont de la rune du vent, la table du magicien et la chambre rayonnante sont des ponts adaptateurs.

```json
{
  "bridge": "essentialcraft:magician_table",
  "add": [
    { "inputs": ["minecraft:diamond", "minecraft:gold_ingot"], "output": "mypack:arcane_ingot", "mru": 2000 }
  ]
}
```

| Pont                                | Clés                                                                                                                                                                                                  |
| ----------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `essentialcraft:demon_trade`        | `item` (un objet) ou `entity` (un nom de registre), exactement un des deux                                                                                                                            |
| `essentialcraft:magician_table`     | `inputs` (une liste d'ingrédients), `output` (un objet), `mru` (un nombre entier)                                                                                                                     |
| `essentialcraft:magmatic_smeltery`  | `ore` (un texte), `output` (un texte), `color`, `amount?` (nombres entiers, `amount` vaut 1 par défaut)                                                                                               |
| `essentialcraft:mithriline_furnace` | `input` (un ingrédient), `output` (un objet), `espe` (un nombre), `count?` (un nombre entier, 1 par défaut)                                                                                           |
| `essentialcraft:radiating_chamber`  | `inputs` (une liste d'ingrédients), `output` (un objet), `mru` (un nombre entier), `upper?`, `lower?` (nombres de 0 à 2, 2.0 et 0.0 par défaut), `modifier?` (un nombre, 1.0 ou plus, 1.0 par défaut) |
| `essentialcraft:wind_rune`          | `input` (un objet ou nom de minerai), `output` (un objet), `espe` (un nombre entier, 1 ou plus)                                                                                                       |

Un échange du démon est retrouvé et retiré par son identifiant d'entité, comme `minecraft:zombie`. L'`input` d'une rune du vent est un objet ou un nom de minerai précédé d'un `#`, et son `espe` est un nombre entier égal à 1 ou plus. La table du magicien prend de 1 à 5 entrées et la chambre rayonnante 1 ou 2 ; tout autre nombre est refusé.

### EvilCraft

Les ponts EvilCraft ne se chargent que lorsque EvilCraft est installé. Les deux ponts sont des ponts adaptateurs.

```json
{
  "bridge": "evilcraft:environmental_accumulator",
  "add": [
    { "input": "minecraft:sand", "output": "minecraft:glass", "input_weather": "rain", "output_weather": "clear", "duration": 100, "cooldown": 20, "speed": 1.5 }
  ]
}
```

| Pont                                  | Clés                                                                                                                                                                                                       |
| ------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `evilcraft:blood_infuser`             | `input` (un objet ou nom de minerai), `output` (un objet), `fluid` (un nom de fluide), `amount` (un nombre entier), `tier?` (un nombre entier de 0 à 3), `duration?` (un nombre entier), `xp?` (un nombre) |
| `evilcraft:environmental_accumulator` | `input` (un objet ou nom de minerai), `output` (un objet), `input_weather`, `output_weather` (any, clear, rain ou lightning), `duration?`, `cooldown?` (nombres entiers), `speed?` (un nombre, 0 ou plus)  |

La `duration` et le `speed` de l'accumulateur peuvent valoir 0. Les clés de météo sont obligatoires et prennent l'une de `any`, `clear`, `rain` ou `lightning`. Un `duration`, `cooldown` ou `speed` non défini prend la valeur par défaut de la configuration d'EvilCraft. Sur l'infuseur de sang, un `tier`, `duration` ou `xp` non défini vaut 0.

### ExtraBotany

Les ponts ExtraBotany ne se chargent que lorsque ExtraBotany est installé.

```json
{
  "bridge": "extrabotany:pedestal",
  "add": [
    { "output": "minecraft:diamond", "input": "minecraft:coal" }
  ]
}
```

| Pont                   | Clés                                    |
| ---------------------- | --------------------------------------- |
| `extrabotany:pedestal` | `output` (un objet), `input` (un objet) |

Les deux clés prennent un seul objet, sans liste ni nom de minerai, et le pont du piédestal est le seul du mod.

### Factory Tech

Les ponts Factory Tech ne se chargent que lorsque Factory Tech est installé. Les ponts de centrifugeuse, de centrifugeuse magnétique, de foreuse profonde, de grille de rivière et de démonteur sont des ponts adaptateurs.

```json
{
  "bridge": "factorytech:compressor",
  "add": [
    { "input": "minecraft:cobblestone", "fluidIn": "water", "output": "minecraft:gravel" }
  ]
}
```

| Pont                            | Clés                                                                                                                             |
| ------------------------------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `factorytech:agitator`          | `input?` (un objet ou un nom `#ore`), `output?` (un objet), `fluidOut?` (un fluide), `fluidA` (un fluide), `fluidB?` (un fluide) |
| `factorytech:centrifuge`        | `input` (un objet ou un nom `#ore`), `outputs` (une liste d'objets), `bad?` (vrai ou faux)                                       |
| `factorytech:compressor`        | `input` (un objet ou un nom `#ore`), `fluidIn?` (un fluide), `output` (un objet)                                                 |
| `factorytech:crucible`          | `input` (un objet ou un nom `#ore`), `output` (un fluide)                                                                        |
| `factorytech:deep_drill`        | `output` (un objet), `weight?` (un nombre, 0 par défaut)                                                                         |
| `factorytech:disassembler`      | `entity` (un nom de registre d'entité vivante), `outputs` (une liste d'objets)                                                   |
| `factorytech:electroplater`     | `input` (un objet ou un nom `#ore`), `output` (un objet), `bad?` (vrai ou faux)                                                  |
| `factorytech:grindstone`        | `input` (un objet ou un nom `#ore`), `output` (un objet), `bad?` (vrai ou faux)                                                  |
| `factorytech:hightechfurnace`   | `input` (un objet ou un nom `#ore`), `output` (un objet), `bad?` (vrai ou faux)                                                  |
| `factorytech:magnet_centrifuge` | `input` (un objet ou un nom `#ore`), `outputs` (une liste d'objets), `bad?` (vrai ou faux)                                       |
| `factorytech:magnetizer`        | `input` (un objet ou un nom `#ore`), `output` (un objet), `bad?` (vrai ou faux)                                                  |
| `factorytech:metalcutter`       | `input` (un objet ou un nom `#ore`), `output` (un objet), `bad?` (vrai ou faux)                                                  |
| `factorytech:oredrill`          | `input` (un objet ou un nom `#ore`), `output` (un objet), `bad?` (vrai ou faux)                                                  |
| `factorytech:reclaimer`         | `input` (un objet ou un nom `#ore`), `output` (un objet), `bad?` (vrai ou faux)                                                  |
| `factorytech:refrigerator`      | `input` (un fluide), `output` (un objet)                                                                                         |
| `factorytech:river_grate`       | `weight?` (un nombre, 0 par défaut), `output` (un objet), `bad?` (vrai ou faux)                                                  |
| `factorytech:saw`               | `input` (un objet ou un nom `#ore`), `output` (un objet), `bad?` (vrai ou faux)                                                  |
| `factorytech:temperer`          | `input` (un objet ou un nom `#ore`), `output` (un objet), `time?` (un nombre entier, 5 par défaut)                               |

Un indicateur `bad?` vaut faux quand il est omis, sur chaque machine qui en prend un, les centrifugeuses comprises. Les valeurs `weight` de la foreuse profonde et de la grille de rivière sont des nombres à partir de 0, 0 par défaut. Une entrée du démonteur est retrouvée et retirée par son identifiant d'entité, comme `minecraft:zombie`, et son `entity` doit être une entité vivante.

### FutureMC

Les ponts FutureMC ne se chargent que lorsque FutureMC est installé.

```json
{
  "bridge": "futuremc:smoker",
  "add": [
    { "input": "minecraft:kelp", "output": "minecraft:dried_kelp" }
  ]
}
```

| Pont                     | Clés                                                                        |
| ------------------------ | --------------------------------------------------------------------------- |
| `futuremc:blast_furnace` | `input` (un ingrédient), `output` (un objet)                                |
| `futuremc:campfire`      | `input` (un ingrédient), `output` (un objet), `duration` (un nombre entier) |
| `futuremc:composter`     | `input` (un ingrédient), `chance` (un nombre entier de 0 à 100)             |
| `futuremc:smithing`      | `input` (un ingrédient), `material` (un ingrédient), `output` (un objet)    |
| `futuremc:smoker`        | `input` (un ingrédient), `output` (un objet)                                |
| `futuremc:stonecutter`   | `input` (un ingrédient), `output` (un objet)                                |

Chaque `input` et `material` prend un objet ou un nom de minerai, comme le fait le genre `ingredient`. Le pont `composter` n'a pas de sortie : il ajoute son `input` aux objets valides du composteur, avec un `chance` qui est un nombre entier de 0 à 100. Le pont `smithing` prend deux ingrédients, `input` et `material`.

### HorsePower

Les ponts HorsePower ne se chargent que lorsque HorsePower est installé.

```json
{
  "bridge": "horsepower:grindstone",
  "add": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel", "secondary": "minecraft:flint", "chance": 25, "time": 200, "hand": false }
  ]
}
```

| Pont                               | Clés                                                                                                                                         |
| ---------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `horsepower:chopping_block`        | `input`, `output`, `secondary?` (objets, aucun par défaut), `chance?`, `time` (nombres entiers, chance 0 par défaut), `hand?` (vrai ou faux) |
| `horsepower:grindstone`            | `input`, `output`, `secondary?` (objets, aucun par défaut), `chance?`, `time` (nombres entiers, chance 0 par défaut), `hand?` (vrai ou faux) |
| `horsepower:manual_chopping_block` | `input`, `output`, `secondary?` (objets, aucun par défaut), `chance?`, `time` (nombres entiers, chance 0 par défaut), `hand?` (vrai ou faux) |
| `horsepower:manual_grindstone`     | `input`, `output`, `secondary?` (objets, aucun par défaut), `chance?`, `time` (nombres entiers, chance 0 par défaut), `hand?` (vrai ou faux) |
| `horsepower:press`                 | `input` (un objet), `output` (un objet)                                                                                                      |
| `horsepower:press_fluid`           | `input` (un objet), `fluidOutput` (un fluide)                                                                                                |

L'indicateur `hand` vaut faux par défaut sur les ponts de machine et vrai sur les ponts manuels. Le billot manuel retire aussi `secondary`. Les ponts HorsePower sont appliqués de nouveau chaque fois que HorsePower recharge ses propres recettes, si bien que son rechargement garde les modifications du pack. Avec la configuration par défaut de HorsePower, la meule manuelle et le billot manuel partagent la liste de la machine principale.

### Ice and Fire

Les ponts Ice and Fire ne se chargent que lorsque Ice and Fire est installé.

```json
{
  "bridge": "iceandfire:ice_forge",
  "add": [
    { "input": "minecraft:packed_ice", "blood": "minecraft:redstone", "output": "mypack:frost_ingot" }
  ]
}
```

| Pont                    | Clés                                |
| ----------------------- | ----------------------------------- |
| `iceandfire:fire_forge` | `input`, `blood`, `output` (objets) |
| `iceandfire:ice_forge`  | `input`, `blood`, `output` (objets) |

Chaque forge prend les trois mêmes objets, `input`, `blood` et `output`, comme le montrent ses clés. Chaque forge garde sa propre liste, si bien que la forge de feu et la forge de glace ne partagent pas de recettes.

### Inspirations

Les ponts Inspirations ne se chargent que lorsque Inspirations est installé.

```json
{
  "bridge": "inspirations:cauldron_standard",
  "add": [
    { "input": { "stacks": ["minecraft:gold_ingot"] }, "fluidInput": "water", "output": "minecraft:gold_nugget", "levels": 1, "sound": "minecraft:block.anvil.land" }
  ]
}
```

| Pont                                 | Clés                                                           |
| ------------------------------------ | -------------------------------------------------------------- |
| `inspirations:anvil_breaking`        | (retrait seulement)                                            |
| `inspirations:anvil_smashing`        | `input`, `output`                                              |
| `inspirations:anvil_smashing_blocks` | `input`, `output`                                              |
| `inspirations:cauldron_brewing`      | `inputPotion`, `input`, `outputPotion`                         |
| `inspirations:cauldron_dye`          | `input`, `dye`, `output`, `levels`                             |
| `inspirations:cauldron_fill`         | `input`, `fluidInput`, `amount`, `output`, `boiling?`, `sound` |
| `inspirations:cauldron_mix`          | `fluidInput`, `secondFluidInput`, `output`                     |
| `inspirations:cauldron_potion`       | `input`, `inputPotion`, `output`, `levels`, `boiling?`         |
| `inspirations:cauldron_standard`     | `input`, `fluidInput`, `output`, `boiling?`, `levels`, `sound` |
| `inspirations:cauldron_transform`    | `input`, `fluidInput`, `fluidOutput`, `boiling?`, `levels`     |

Les ponts de chaudron n'ont pas de classe d'adaptation. Leurs clés viennent du JSON du pont. Sur les ponts de chaudron, `input` est un objet avec `stacks`, une liste d'objets (obligatoire), `needed` (1 par défaut) et `matched` (1 par défaut).

`boiling` est facultatif et vaut null par défaut, ce qui signifie l'un ou l'autre état d'ébullition. `levels` est obligatoire et est un nombre entier supérieur à 0, jusqu'au maximum du chaudron. `dye` est un nom d'énumération, quelle que soit la casse. `inputPotion` et `outputPotion` sont des noms de registre de types de potions. `sound` est un identifiant d'événement sonore. `amount` sur `cauldron_fill` est un nombre entier.

Sur le pont de forge à enclume, `input` et `output` sont des états de bloc. Sur le pont de blocs de forge à enclume, `input` est un identifiant de bloc et `output` un état de bloc. Les deux clés sont obligatoires. Un nom absent ou inconnu est refusé.

`inspirations:anvil_breaking` n'a pas d'ajout. Il est retiré par `input`, qui correspond à tout bloc du matériau. Retirer par l'un de ses blocs retire tout le matériau.

Les sélecteurs de retrait sont `input` et `output`. Sur les ponts de forge à enclume, ils correspondent à la paire d'entrée et de sortie. `cauldron_mix` et `cauldron_brewing` n'ont aucun sélecteur qui les atteigne.

### Integrated Dynamics

Les ponts Integrated Dynamics ne se chargent que lorsque Integrated Dynamics est installé.

```json
{
  "bridge": "integrateddynamics:mechanical_squeezer",
  "add": [
    { "input": "minecraft:cobblestone", "outputs": [ { "item": "minecraft:gravel", "chance": 0.5 }, { "item": "minecraft:flint" } ], "fluid": "water", "amount": 250, "duration": 20 }
  ]
}
```

| Pont                                         | Clés                                                                                                 |
| -------------------------------------------- | ---------------------------------------------------------------------------------------------------- |
| `integrateddynamics:drying_basin`            | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?` |
| `integrateddynamics:mechanical_drying_basin` | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?` |
| `integrateddynamics:mechanical_squeezer`     | `input`, `outputs?`, `fluid?`, `amount?`, `duration?`                                                |
| `integrateddynamics:squeezer`                | `input`, `outputs?`, `fluid?`, `amount?`                                                             |

Sur les squeezers, `input` est un objet ou un nom de minerai précédé de `#`. Sur les bassins de séchage, `input` est un objet seulement.

Chaque bassin de séchage a besoin de `input` ou de `input_fluid`, et de `output` ou de `output_fluid`. `input_amount` est obligatoire avec `input_fluid`, et `output_amount` avec `output_fluid`. Chaque quantité est un nombre entier à partir de 1.

`outputs` sur un squeezer prend jusqu'à 3 objets. Chacun a un `item` obligatoire et un `chance` facultatif, 1 par défaut, de 0 à 1. Un squeezer a besoin de `outputs`, de `fluid`, ou des deux. `fluid` est le fluide de sortie, et `amount` est obligatoire avec lui, comme nombre entier à partir de 1.

`duration` est un nombre entier à partir de 0, 10 par défaut, sur le squeezer mécanique et les deux bassins de séchage. Le squeezer de base n'a pas de clé `duration`, et ses recettes enregistrent une durée de 0.

Chaque entrée refusée est consignée avec sa raison et ignorée.

Les sélecteurs de retrait sont `input` et `output`, et ils ne correspondent qu'à des objets. La sortie d'un squeezer correspond à ses objets de sortie. La sortie d'un bassin de séchage correspond à son premier objet de sortie. Les côtés fluide ne sont pas lus, donc aucun sélecteur de retrait ne correspond à un fluide.

### LazyAE2

Les ponts LazyAE2 ne se chargent que lorsque le mod `threng` est installé.

```json
{
  "bridge": "lazyae2:energizer",
  "add": [
    { "input": "minecraft:iron_ingot", "energy": 1000, "output": "minecraft:gold_ingot" }
  ]
}
```

| Pont                 | Clés                                 |
| -------------------- | ------------------------------------ |
| `lazyae2:aggregator` | `inputs`, `output`                   |
| `lazyae2:centrifuge` | `input`, `output`                    |
| `lazyae2:energizer`  | `input`, `output`, `energy`          |
| `lazyae2:etcher`     | `input`, `top?`, `bottom?`, `output` |

Sur l'agrégateur, `inputs` prend une à trois entrées, chacune un objet ou un nom `#oredict`, et tout autre nombre est refusé. Sur l'etcher, `input` est l'emplacement du milieu. `top` et `bottom` sont facultatifs, et un emplacement absent ne correspond qu'à un emplacement vide. Sur l'energizer, `energy` est obligatoire et prend un nombre entier de 1 à 2147483647.

Un nom `#` sans objet dans le dictionnaire des minerais est refusé. Un retrait par `input` ou `output` correspond à l'entrée de la recette. La restauration ajoute l'entrée de nouveau à la fin de la liste des recettes, et non à son ancienne place.

### LightningCraft

Les ponts LightningCraft ne se chargent que lorsque LightningCraft est installé.

```json
{
  "bridge": "lightningcraft:infusion",
  "add": [
    { "center": "minecraft:diamond", "inputs": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "output": "minecraft:emerald", "le": 500, "nbt_sensitive": false }
  ]
}
```

| Pont                            | Clés                                                   |
| ------------------------------- | ------------------------------------------------------ |
| `lightningcraft:crusher`        | `input`, `output`                                      |
| `lightningcraft:infusion`       | `center`, `inputs?`, `output`, `le?`, `nbt_sensitive?` |
| `lightningcraft:transformation` | `inputs`, `output`                                     |

Sur le broyeur, `input` prend un objet ou un nom `#ore`, et chaque pile qu'il correspond entre dans une seule recette.

Sur la transformation, `inputs` prend une ou plusieurs entrées, chacune un objet ou un nom `#ore`. Chaque combinaison des choix fait une recette. Une liste vide est refusée.

Sur l'infusion, `center` prend un objet ou un nom `#ore`, et chaque pile correspondante fait une recette. Chaque pile du centre doit avoir une taille de pile de 1, sinon toute l'entrée est refusée. `inputs` est facultatif et prend jusqu'à quatre entrées, chacune un objet ou un nom `#ore`. Chaque combinaison fait une recette, et une cinquième entrée est refusée. Omis, la recette n'a pas d'entrée. `le` vaut 0 par défaut et prend un nombre entier de 0 à 2147483647. `nbt_sensitive` prend true ou false. Omis, la recette est sensible au NBT lorsque le centre ou une pile d'entrée porte des données NBT.

Un retrait par `input` sur le broyeur et l'infusion correspond aux piles d'entrée, et sur l'infusion cela inclut le centre. Sur la transformation, un retrait par `input` correspond à chaque pile de la liste d'entrées de la recette.

### Magneticraft

Les ponts Magneticraft ne se chargent que lorsque Magneticraft est installé.

```json
{
  "bridge": "magneticraft:grinder",
  "add": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel", "secondary": "minecraft:flint", "chance": 0.25, "ticks": 200 }
  ]
}
```

| Pont                             | Clés                                                                      |
| -------------------------------- | ------------------------------------------------------------------------- |
| `magneticraft:crushing_table`    | `input`, `output`                                                         |
| `magneticraft:gasification_unit` | `input`, `output?`, `fluidOutput?`, `duration`, `minTemperature?`         |
| `magneticraft:grinder`           | `input`, `output`, `secondary?`, `chance?`, `ticks`                       |
| `magneticraft:hydraulic_press`   | `input`, `output`, `ticks`, `mode?`                                       |
| `magneticraft:oil_heater`        | `fluidInput`, `fluidOutput`, `duration`, `minTemperature?`                |
| `magneticraft:refinery`          | `fluidInput`, `fluidOutput`, `fluidOutput2?`, `fluidOutput3?`, `duration` |
| `magneticraft:sieve`             | `input`, `outputs`, `duration`                                            |
| `magneticraft:sluice_box`        | `input`, `outputs`                                                        |
| `magneticraft:thermopile`        | `state`, `temperature?`, `conductivity?`                                  |

`input` sur les machines à objets est un objet, ou un nom de minerai précédé de `#`. Un nom de minerai n'utilise que le premier objet que le dictionnaire des minerais lui donne, et un nom de minerai sans objet est refusé. La thermopile n'a pas de `input` ; elle lit `state`.

`duration` et `ticks` sont obligatoires, supérieurs à 0 et jusqu'à 1.0E9. `minTemperature`, `temperature` et `conductivity` sont facultatifs, valent 0 par défaut, et prennent toute valeur de -1.0E9 à 1.0E9.

`chance` sur le broyeur est facultatif, 0 par défaut, de 0 à 1. Un `chance` sur une sortie de tamis ou de caisse à goulotte est facultatif, 1.0 par défaut, supérieur à 0 et jusqu'à 1.

`mode` sur la presse hydraulique est facultatif, `light` par défaut. Il prend `light`, `medium` ou `heavy`, quelle que soit la casse. Tout autre texte est refusé.

`state` sur la thermopile est un bloc sous la forme `modid:name` ou `modid:name:meta`.

Les clés de fluide prennent un nom de fluide enregistré, suivi facultativement d'un espace et d'une quantité. La quantité vaut 1000 par défaut. Un nom avec un préfixe `modid:` revient au nom après les deux-points lorsque le nom complet n'est pas un fluide.

`outputs` sur le tamis prend 1 à 3 entrées, chacune avec un `item` et un `chance` facultatif. Sur la caisse à goulotte, il prend une ou plusieurs entrées. Une unité de gazéification a besoin de `output`, de `fluidOutput`, ou des deux.

Chaque entrée refusée est consignée avec sa raison et ignorée. Les méta génériques ne sont pas développées.

Les sélecteurs de retrait sont `input` et `output`, lus depuis les accesseurs propres à la machine. La presse hydraulique prend aussi `#mode:light`, `#mode:medium` ou `#mode:heavy` dans `input`. Le retrait d'une entrée de thermopile par le texte de son état de bloc n'a pas été testé.

### Mystical Agriculture

Le pont Mystical Agriculture ne se charge que lorsque Mystical Agriculture est installé.

```json
{
  "bridge": "mysticalagriculture:reprocessor",
  "add": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel" }
  ]
}
```

| Pont                              | Clés              |
| --------------------------------- | ----------------- |
| `mysticalagriculture:reprocessor` | `output`, `input` |

`output` est un objet et `input` est un objet ou un nom `#` de minerai. `input` doit correspondre à au moins un objet. Une recette est ajoutée pour chaque pile qu'il correspond, chacune avec une quantité d'entrée de 1. Un `input` absent, illisible ou vide est consigné et l'entrée n'est pas ajoutée.

### Nature's Aura

Les ponts Nature's Aura ne se chargent que lorsque Nature's Aura est installé.

```json
{
  "bridge": "naturesaura:altar",
  "add": [
    { "name": "mypack:cobble_altar", "input": "minecraft:cobblestone", "output": "minecraft:stone", "catalyst": "minecraft:gold_ingot", "aura": 500, "time": 100 }
  ]
}
```

| Pont                   | Clés                                                                                                                                                                     |
| ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `naturesaura:altar`    | `name?` (texte), `input` (objet ou #ore), `output` (objet), `catalyst?` (objet ou #ore), `aura` (nombre entier, 1 ou plus), `time` (nombre entier, 1 ou plus)            |
| `naturesaura:offering` | `name?` (texte), `input` (objet ou #ore), `catalyst` (objet ou #ore), `output` (objet)                                                                                   |
| `naturesaura:ritual`   | `name?` (texte), `sapling` (objet ou #ore), `output` (objet), `time` (nombre entier, 1 ou plus), `input` (liste de 1 à 8 objets ou #ore)                                 |
| `naturesaura:spawning` | `name?` (texte), `entity` (identifiant d'entité), `aura` (nombre entier, 1 ou plus), `time` (nombre entier, 1 ou plus), `input` (liste d'un ou plusieurs objets ou #ore) |

La clé `name` est un texte facultatif. Absente ou vide, l'adaptateur écrit `rdpl:<machine>_<hex>`, en descendant à partir de `ffff`, et utilise le premier identifiant qui n'est pas dans la carte des recettes en vigueur. Un nom donné va dans la recette tel quel, et l'adaptateur n'ajoute aucun espace de noms, donc écrivez vous-même l'espace de noms.

`altar` et `offering` prennent un ingrédient dans `input`. `altar` n'a pas de catalyseur quand `catalyst` est absent. `offering` exige `catalyst`. `ritual` prend son plant dans `sapling` et ses ingrédients dans la liste `input`, jusqu'à 8. `spawning` prend sa liste `input` sans limite haute, et `entity` doit être un identifiant d'entité enregistré.

Les nombres entiers vont de 1 à 2147483647 pour `aura` et `time`. Une valeur qui n'est pas un nombre entier, ou qui est hors de cette plage, est refusée. Autres refus : une clé obligatoire absente ou non textuelle, une liste `input` vide, un objet ou une entité inconnus, et un nom de minerai sans objet. Une clé inconnue est consignée comme avertissement et ignorée.

Une entrée de retrait sélectionne la recette par sa sortie ou par `#naturesaura:<name>`. La sortie est celle de la recette, et `spawning` expose à la place son identifiant d'entité. `altar` et `offering` exposent aussi leur catalyseur comme `#catalyst:<id>` ou `#catalyst:<id>:<meta>`, sans la méta pour une correspondance générique. `ritual` expose son plant de la même façon, comme `#sapling:<id>` ou `#sapling:<id>:<meta>`, et ses ingrédients comme liste d'entrée. Le catalyseur et le plant ne sont pas des entrées d'objet, donc seuls leurs jetons les sélectionnent. Les jetons viennent des piles que l'ingrédient correspond.

Chaque rechargement annule les changements du pont et applique de nouveau le pack.

### PneumaticCraft

Les ponts PneumaticCraft ne se chargent que lorsque PneumaticCraft est installé.

```json
{
  "bridge": "pneumaticcraft:thermopneumatic",
  "add": [
    { "input": "minecraft:iron_ingot", "fluid_input": "water 1000", "fluid_output": "lava 1000", "pressure": 2.5, "required_temperature": -20 }
  ]
}
```

| Pont                                                               | Clés                                                                                                          |
| ------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------- |
| `pneumaticcraft:amadron_periodic`, `pneumaticcraft:amadron_static` | `input?`, `fluid_input?`, `output?`, `fluid_output?`                                                          |
| `pneumaticcraft:assembly_drill`, `pneumaticcraft:assembly_laser`   | `input`, `output`                                                                                             |
| `pneumaticcraft:explosion`                                         | `input`, `output`, `loss_rate?`                                                                               |
| `pneumaticcraft:heat_frame_cooling`                                | `input`, `output`                                                                                             |
| `pneumaticcraft:liquid_fuel`                                       | `fluid_input`, `pressure`                                                                                     |
| `pneumaticcraft:plastic_mixer`                                     | `fluid_input`, `output`, `meta?`, `required_temperature?`, `allow_melting?`, `allow_solidifying?`, `use_dye?` |
| `pneumaticcraft:pressure_chamber`                                  | `inputs`, `pressure`, `outputs`                                                                               |
| `pneumaticcraft:refinery`                                          | `temperature?`, `input`, `outputs`                                                                            |
| `pneumaticcraft:thermopneumatic`                                   | `input?`, `fluid_input`, `fluid_output`, `pressure?`, `required_temperature?`                                 |
| `pneumaticcraft:xp_fluid`                                          | `fluid_input`, `ratio`                                                                                        |

Une clé de fluide prend un nom de registre, suivi facultativement d'un espace et d'une quantité. Sans quantité, le fluide vaut 1000. Un nom inconnu, une quantité qui n'est pas un nombre entier, ou plus de deux parties est refusé. Le `fluid_input` de `liquid_fuel` et de `xp_fluid` prend le nom seul, donc une quantité y est refusée.

Sur les ponts Amadron, `input` prend un objet ou un nom `#ore`, et `fluid_input` prend un fluide. `output` prend un objet, et `fluid_output` prend un fluide. Si `input` et `fluid_input` sont donnés tous deux, `input` est utilisé. Si `output` et `fluid_output` sont donnés tous deux, `fluid_output` est utilisé. Chaque pile correspondante d'une entrée `#ore` ajoute une offre. Une offre périodique déjà dans la liste n'est pas ajoutée de nouveau. Les offres ajoutées par un pont sont écrites dans les fichiers de configuration d'Amadron de PneumaticCraft à l'arrêt du serveur, et elles peuvent survivre à un rechargement, comme avec GroovyScript.

Sur le pont thermopneumatique, `input` est facultatif. Sans lui, la recette a une entrée d'objet vide. `input` prend un objet ou un nom `#ore`, et chaque pile correspondante ajoute une recette. `pressure` et `required_temperature` valent 0 par défaut et acceptent les valeurs négatives.

`pressure` de la chambre à pression est obligatoire et accepte les valeurs négatives. `required_temperature` du mélangeur à plastique vaut 0 par défaut, prend tout nombre entier, et accepte les valeurs négatives. Les valeurs qui ne sont pas des nombres, ou qui sont NaN ou infinies, sont refusées.

Sur le mélangeur à plastique, `meta` vaut 0 par défaut et prend un nombre entier de -1 à 32767. `allow_melting` et `allow_solidifying` valent false par défaut, et l'un d'eux au moins doit être true sinon l'entrée est refusée. `use_dye` vaut false par défaut.

Sur le pont d'explosion, `loss_rate` vaut 0 par défaut et prend un nombre entier de 0 à 2147483647. `input` prend un objet ou un nom `#ore`, et chaque pile correspondante ajoute une recette.

Sur les ponts d'assemblage, chaque pile correspondante d'une entrée `#ore` ajoute une recette. Le programme est fixé par la machine, donc la foreuse et le laser ont chacun leur liste. La chaîne d'assemblage est recalculée après chaque changement.

Sur les ponts de refroidissement de cadre thermique et de chambre à pression, un ingrédient est un objet, un nom `#ore`, ou un objet avec `ore` et `amount`. `amount` vaut 1 par défaut et prend un nombre entier de 1 ou plus. Un nom de minerai inconnu du dictionnaire des minerais est refusé. Sur la chambre à pression, `inputs` demande un ou plusieurs ingrédients, et `outputs` un ou plusieurs objets.

Sur le pont de carburant liquide, `pressure` est obligatoire et prend un nombre entier de 1 à 2147483647. Sur le pont de fluide d'XP, `ratio` prend la même plage et est obligatoire. Un fluide déjà dans la table voit sa valeur remplacée.

Sur le pont de raffinerie, `temperature` vaut 373 par défaut. `outputs` doit contenir deux à quatre fluides ; un ou cinq fluides ou plus font échouer l'ajout. `input` et chacun des `outputs` sont un nom de fluide avec une quantité facultative en millibuckets après un espace, comme `oil 10`.

Les sélecteurs de retrait sont les correspondances simples `input` et `output`. La restauration remet une offre Amadron retirée à son ancien index.

### Primal Tech

Les ponts Primal Tech ne se chargent que lorsque Primal Tech est installé.

```json
{
  "bridge": "primaltech:wooden_basin",
  "add": [
    { "inputs": ["minecraft:dirt", "minecraft:sand"], "fluid": "water", "amount": 500, "output": "minecraft:clay_ball" }
  ]
}
```

| Pont                      | Clés                                                                                                                                 |
| ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| `primaltech:clay_kiln`    | `input` (objet ou #ore), `output` (objet), `cookTime?` (nombre entier, 0 à 1000000)                                                  |
| `primaltech:stone_anvil`  | `input` (objet ou #ore), `output` (objet)                                                                                            |
| `primaltech:water_saw`    | `input` (objet ou #ore), `output` (objet), `choppingTime?` (nombre entier, 0 à 1000000)                                              |
| `primaltech:wooden_basin` | `inputs` (liste de 1 à 4 objets ou #ore), `fluid` (nom de fluide enregistré), `amount?` (nombre entier, 1 ou plus), `output` (objet) |

Ces ponts ne prennent aucun `name`, et leurs recettes ne portent aucun nom.

`cookTime` sur `clay_kiln` et `choppingTime` sur `water_saw` valent 0 par défaut lorsqu'ils sont absents. `stone_anvil` n'a pas de clé de temps, donc un `cookTime` y est une clé inconnue, consignée et ignorée. Chacun de ces trois ponts enregistre une recette pour chaque pile que son entrée correspond, donc un nom de minerai enregistre une recette pour chaque pile de ce minerai.

Sur `wooden_basin`, `amount` vaut 1 par défaut et va de 1 à 2147483647. Chaque emplacement de `inputs` contient un objet ou un nom de minerai. Un emplacement d'objet se développe en chaque pile qu'il correspond, et un nom de minerai reste un nom par emplacement. Les emplacements se combinent en produit, donc le pont enregistre une recette pour chaque combinaison.

Refus : une clé obligatoire absente ou non textuelle, un objet inconnu, un nom de minerai sans objet, une durée ou une quantité hors plage ou non entière, un `fluid` absent ou non enregistré, une liste `inputs` hors de 1 à 4 objets, et une sortie inconnue. Une clé inconnue est consignée comme avertissement et ignorée.

Une entrée de retrait sélectionne par l'entrée et la sortie de la recette. Sur `wooden_basin`, les piles d'entrée et le fluide sont aussi exposés. Une recette retirée revient à son ancienne place dans la liste lorsque le pont la restaure.

Chaque rechargement annule les changements du pont et applique de nouveau le pack.

### ProdigyTech

Les ponts ProdigyTech ne se chargent que lorsque ProdigyTech est installé.

```json
{
  "bridge": "prodigytech:solderer",
  "add": [
    { "pattern": "minecraft:iron_ingot", "input": "minecraft:gold_ingot", "output": "minecraft:gold_nugget", "gold": 2, "time": 100 }
  ]
}
```

| Pont                                                             | Clés                                                         |
| ---------------------------------------------------------------- | ------------------------------------------------------------ |
| `prodigytech:atomic_reshaper`                                    | `input`, `outputs`, `weights?`, `time?`, `primordium`        |
| `prodigytech:dampener`, `prodigytech:explosive`                  | `input`, `power`                                             |
| `prodigytech:explosion_furnace`                                  | `input`, `reagent?`, `output`, `power`, `craft_per_reagent?` |
| `prodigytech:heat_sawmill`, `prodigytech:ore_refinery`           | `input`, `output`, `time?`, `secondary?`, `chance?`          |
| `prodigytech:magnetic_reassembler`, `prodigytech:rotary_grinder` | `input`, `output`, `time?`                                   |
| `prodigytech:primordialis_reactor`                               | `input`                                                      |
| `prodigytech:solderer`                                           | `pattern`, `input?`, `output`, `gold`, `time?`               |
| `prodigytech:zorra_bow`, `prodigytech:zorra_sword`               | `enchantment`, `level`                                       |

Les clés `input`, `pattern` et `reagent` prennent un objet sous la forme `mod:item`, un nom `#ore`, `ore:name`, ou un nom de minerai seul. Un nom seul ne compte comme nom de minerai que s'il ne contient pas de deux-points et que le dictionnaire des minerais le connaît. Chaque pile correspondante d'un nom de minerai ajoute une recette.

Sur `explosive`, `dampener` et `primordialis_reactor`, une entrée d'objet `input` doit avoir une taille de pile de 1. Un texte d'objet avec une quantité supérieure à 1 est refusé. Un nom de minerai ne porte aucune quantité.

Sur les machines simples, `time` vaut par défaut la valeur de la configuration de ProdigyTech pour cette machine, et prend un nombre entier de 1 ou plus. Sur la scierie chauffante et le raffinage de minerai, `secondary` est un objet et vaut aucun par défaut, et `chance` vaut 1 par défaut et doit être un nombre de 0 à 1. Ces deux clés sont refusées sur les autres machines simples.

Sur le réassembleur atomique, `outputs` demande un ou plusieurs objets. `weights` est facultatif et, s'il est donné, doit contenir un nombre entier de 1 ou plus pour chaque sortie. Sans `weights`, chaque sortie pèse 1. `primordium` est obligatoire et prend un nombre entier de 1 à 100 fois le maximum du réassembleur atomique dans la configuration de ProdigyTech. `time` vaut par défaut la valeur de configuration.

Sur le four à explosion, `power` est obligatoire et prend un nombre entier de 1 ou plus. `craft_per_reagent` vaut 1 par défaut et prend un nombre entier de 1 ou plus. L'ancienne clé `craftPerReagent` est refusée. Sans `reagent`, chaque entrée ajoute une recette sans réactif. Avec `reagent`, chaque réactif ajoute sa propre recette.

Sur `explosive` et `dampener`, `power` est obligatoire et prend tout nombre entier. Chaque source `input` est ajoutée comme additif.

Sur le soudeur, `pattern` prend un objet ou un nom de minerai, et chaque pile correspondante est un motif. `input` est facultatif et prend un objet ou un nom de minerai. Chaque pile correspondante est un additif. Sans `input`, la recette n'a pas d'additif. `gold` est obligatoire et prend un nombre entier de 1 au maximum d'or du soudeur dans la configuration de ProdigyTech. `time` vaut par défaut la valeur de configuration. Le soudeur et le four à explosion ne vérifient pas la taille de pile.

Sur le soudeur, les sélecteurs de retrait sur `input` sont `#additive:<modid:item>` et `#additive:<modid:item>:<meta>`, qui sélectionnent les recettes par leur pile d'additif, et `#no_additive`, qui sélectionne les recettes sans additif. Le motif et la pile d'additif correspondent toujours comme avant.

Sur les ponts Zorra, `enchantment` est un nom de registre comme `minecraft:sharpness`, et un nom non enregistré est refusé. `level` est obligatoire et prend un nombre entier de 1 à 32767. Un retrait par `input` correspond au nom de registre de l'enchantement.

Au-delà de l'entrée et de la sortie simples, les seuls sélecteurs de retrait sont les jetons du soudeur ci-dessus.

### ProjectE

Les ponts ProjectE ne se chargent que lorsque ProjectE est installé.

```json
{
  "bridge": "projecte:entity_randomizer_mobs",
  "add": [
    { "entity": "minecraft:zombie" }
  ]
}
```

| Pont                                                                      | Clés                      |
| ------------------------------------------------------------------------- | ------------------------- |
| `projecte:entity_randomizer_mobs`, `projecte:entity_randomizer_peacefuls` | `entity`                  |
| `projecte:world_transmutation`                                            | `input`, `output`, `alt?` |

Le pont des mobs ajoute à la liste de mobs du randomiseur, et le pont des pacifiques ajoute à sa liste de pacifiques. Chacun prend un `entity`, un identifiant d'entité comme `minecraft:zombie` ; un identifiant inconnu est consigné et l'entrée est ignorée.

Le pont de transmutation du monde prend des états de bloc pour `input`, `output` et `alt`, écrits comme un nom de bloc avec des propriétés facultatives entre crochets, comme `minecraft:stone[variant=granite]`. `output` est ce que produit un usage normal, et `alt`, facultatif, ce que produit un usage en étant accroupi.

Une entrée du randomiseur est retirée par son identifiant de registre d'entité, écrit avec un dièse devant, comme `"input": "#minecraft:zombie"` sur le pont des mobs ou `"input": "#minecraft:pig"` sur le pont des pacifiques.

### Random Things

Les ponts Random Things ne se chargent que lorsque Random Things est installé.

```json
{
  "bridge": "randomthings:anvil",
  "add": [
    { "first": "minecraft:iron_ingot", "second": "minecraft:redstone", "output": "minecraft:dirt", "cost": 5 }
  ]
}
```

| Pont                   | Clés                                |
| ---------------------- | ----------------------------------- |
| `randomthings:anvil`   | `first`, `second`, `output`, `cost` |
| `randomthings:imbuing` | `main`, `inputs`, `output`          |

`randomthings:anvil` prend `first` et `second` comme objets ou noms de minerai, et `output` comme un objet. `cost` est obligatoire et un nombre entier à partir de 1. Une recette est ajoutée pour chaque paire de piles correspondant à `first` et `second`.

`randomthings:imbuing` prend `main` comme un objet ou un nom de minerai, `inputs` comme une liste de exactement 3 objets ou noms de minerai distincts, et `output` comme un objet. Une liste qui n'a pas exactement 3 entrées distinctes est refusée. Une recette est ajoutée pour chaque combinaison des piles correspondantes de `main` et des trois entrées.

### Roots

Les ponts Roots ne se chargent que lorsque Roots est installé.

```json
{
  "bridge": "roots:mortar",
  "add": [
    { "name": "grit", "output": "minecraft:sand", "inputs": ["minecraft:gravel"], "red1": 0.5, "generate": true }
  ]
}
```

| Pont                        | Clés                                                                                                                                                                                                                                                  |
| --------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `roots:animal_harvest`      | `name?` (texte), `entity` (identifiant d'entité vivante)                                                                                                                                                                                              |
| `roots:animal_harvest_fish` | `name?` (texte), `output` (objet), `weight` (nombre entier, 1 ou plus)                                                                                                                                                                                |
| `roots:bark_carving`        | `name?` (texte), `input` (objet bloc), `output` (objet)                                                                                                                                                                                               |
| `roots:chrysopoeia`         | `name?` (texte), `input` (objet), `output` (objet)                                                                                                                                                                                                    |
| `roots:fey_crafter`         | `name?` (texte), `output` (objet), `xp?` (nombre entier, 0 ou plus), `inputs` (exactement 5 objets ou #ore)                                                                                                                                           |
| `roots:flower_generation`   | `name?` (texte), `flower` (état de bloc), `allowedSoils?` (0 à 64 objets ou #ore)                                                                                                                                                                     |
| `roots:life_essence`        | `entity` (identifiant d'entité vivante)                                                                                                                                                                                                               |
| `roots:modifiers`           | `modifier?` (identifiant de modificateur), `spell?` (nom de sort), `disable_all?` (true ou false) ; exactement un des trois                                                                                                                           |
| `roots:mortar`              | `name?` (texte), `output` (objet), `inputs` (1 à 5 objets ou #ore), `red1?`, `green1?`, `blue1?`, `red2?`, `green2?`, `blue2?` (décimal, 0 à 1), `generate?` (true ou false)                                                                          |
| `roots:moss`                | `input` (objet bloc), `output` (objet bloc)                                                                                                                                                                                                           |
| `roots:pacifist`            | `name?` (texte), `entity` (identifiant d'entité)                                                                                                                                                                                                      |
| `roots:pyre`                | `name?` (texte), `output` (objet), `xp?` (nombre entier, 0 ou plus), `inputs` (exactement 5 objets ou #ore), `burnTime?` (nombre entier, 0 ou plus)                                                                                                   |
| `roots:rituals`             | `ritual?` (nom de rituel), `recipe?` (exactement 5 objets ou #ore), `disabled?` (true ou false), `properties?` (objet), `disable_all?` (true ou false) ; `disable_all` se suffit à lui-même                                                           |
| `roots:runic_shear_block`   | `name?` (texte), `state` (état de bloc), `replacement` (état de bloc), `output` (objet), `display?` (objet)                                                                                                                                           |
| `roots:runic_shear_entity`  | `name?` (texte), `entity` (identifiant d'entité vivante), `output` (objet), `cooldown?` (nombre entier, 0 ou plus)                                                                                                                                    |
| `roots:spells`              | `spell?` (nom de sort), `recipe?` (1 à 5 objets ou #ore), `disabled?` (true ou false), `properties?` (objet), `sound?` (objet), `costs?` (objet), `clear_costs?` (true ou false), `disable_all?` (true ou false) ; `disable_all` se suffit à lui-même |
| `roots:summon_creature`     | `name?` (texte), `entity` (identifiant d'entité vivante), `inputs` (1 à 10 objets ou #ore)                                                                                                                                                            |
| `roots:transmutation`       | `name?` (texte), `start` (état de bloc), `state?` (état de bloc), `output?` (objet) ; exactement un de `state` et `output`                                                                                                                            |

Chaque pont prend `name` comme texte. Un nom sans deux-points va dans l'espace de noms `roots`, donc `grit` devient `roots:grit`. Un nom avec deux-points est utilisé tel quel. Sans `name`, l'adaptateur écrit `roots:rdpl_<machine>_<N>`, où N est le premier nombre à partir de 1 dont l'identifiant n'est pas dans la carte des recettes en vigueur. Un nom vide ou non textuel est refusé. Les ponts `modifiers`, `life_essence`, `moss`, `rituals` et `spells` n'ont pas de clé `name`.

Les clés facultatives prennent les valeurs par défaut suivantes. `xp` vaut 0. `allowedSoils` est une liste vide. Les couleurs de mortier `red1` à `blue2` valent 1.0. `generate` vaut true. `burnTime` vaut 200. `cooldown` vaut 0. Dans `sound`, `enabled` vaut true et `volume` vaut 1.0. Les autres clés facultatives n'ont pas de valeur par défaut : lorsqu'une est absente, rien ne change.

Plages : `weight` va de 1 à 2147483647. `xp`, `burnTime` et `cooldown` vont de 0 à 2147483647. Les couleurs de mortier vont de 0 à 1. `allowedSoils` contient 0 à 64 objets. `inputs` contient 1 à 10 sur `summon_creature`, 1 à 5 sur `mortar`, et exactement 5 sur `fey_crafter` et `pyre`. `recipe` contient 1 à 5 sur `spells` et exactement 5 sur `rituals`. Un nombre qui n'est pas entier est refusé.

Avec `generate` à true et une seule entrée, `mortar` enregistre cinq recettes, `<name>_1` à `<name>_5`, chacune contenant autant de copies de l'entrée, et la quantité de sortie multipliée par ce nombre. Tout autre nombre d'entrées, ou `generate` à false, enregistre une seule recette sous `name`. Retirer le nom de base retire les cinq. Le nom généré considère une base comme prise lorsque `<name>_1` existe.

Une entrée est refusée, consignée et ignorée lorsqu'une clé obligatoire manque ou a le mauvais type, qu'un nombre est hors plage ou n'est pas entier, qu'un objet, un état de bloc, une entité, un modificateur, un sort ou une herbe est inconnu, qu'une entité n'est pas vivante là où la table l'exige, qu'une liste a le mauvais nombre d'éléments, que `disable_all` ou `clear_costs` n'est pas true ou false, que `generate` n'est pas true ou false, que `sound` n'est pas un objet, que `costs` n'est pas un objet ou nomme une herbe inconnue, que `modifiers` n'a pas exactement une de ses clés, que `transmutation` a à la fois ou aucun de `state` et `output`, ou qu'un `runic_shear_block` n'a ni `display` ni d'objet correspondant à son état. Roots refuse comme un ajout échoué une invocation de créature dont le nom, la classe ou l'ensemble d'ingrédients est déjà pris. Une clé inconnue est consignée comme avertissement et ignorée.

Un identifiant de modificateur sans deux-points est lu comme `roots:<id>`. Un nom de sort sans deux-points est lu comme `roots:spell_<name>`, sauf s'il commence déjà par `spell_`. `spell` dans `modifiers` désactive chaque modificateur que le sort liste. `disable_all` à true dans `modifiers` désactive chaque modificateur enregistré. Dans `spells`, `disable_all` à true désactive chaque sort, et dans `rituals` chaque rituel, qui reçoit aussi une recette vide. À false, il ne fait rien. Dans `spells`, `clear_costs` à true vide la table des coûts avant que `costs` soit appliqué, et `costs` associe un nom d'herbe à une quantité, le préfixe `roots:` étant retiré du nom. `properties` est un objet qui associe un nom de propriété à une valeur ; une propriété inconnue ou une valeur qui ne convient pas est consignée et ignorée. Les coûts de modificateur n'ont pas de forme JSON.

Une entrée de retrait correspond à ce que chaque pont expose. Le nom de la recette en fait partie sur chaque pont sauf `life_essence`, `moss`, `modifiers`, `spells` et `rituals`. `mortar` expose aussi son nom de base, le nom sans `_1` à `_5`. `runic_shear_block`, `runic_shear_entity` et `transmutation` retirent par nom sous la forme `#<name>`. Les autres valeurs exposées sont le nom de classe et l'identifiant d'entité sur `animal_harvest` et `pacifist`, l'identifiant d'entité sur `life_essence` et `runic_shear_entity`, les listes d'ingrédients sur `fey_crafter`, `pyre`, `mortar` et `summon_creature`, l'identifiant du modificateur sur `modifiers`, les piles d'entrée et de sortie sur `moss`, les sols et le nom du bloc de fleur sur `flower_generation`, et l'objet d'affichage ainsi que les objets correspondants sur `runic_shear_block`. `spells` et `rituals` n'exposent ni entrée ni sortie, donc une entrée de retrait ne peut en sélectionner aucun.

Chaque rechargement annule les changements du pont et applique de nouveau le pack. `pacifist` et `summon_creature` reconstruisent leurs cartes de classes Roots après chaque changement, `moss` reconstruit ses cartes de blocs, `runic_shear_entity` vide les recettes d'entités générées par Roots, et `animal_harvest` rafraîchit le cache de Roots.

### Rustic

Les ponts Rustic ne se chargent que lorsque Rustic est installé.

```json
{
  "bridge": "rustic:alchemy",
  "add": [
    { "inputs": ["minecraft:gold_ingot"], "output": "minecraft:gold_nugget", "fluid": "water", "amount": 125, "time": 400, "advanced": false }
  ]
}
```

| Pont                       | Clés                                                                                              |
| -------------------------- | ------------------------------------------------------------------------------------------------- |
| `rustic:alchemy`           | `inputs`, `output?`, `effect?`, `fluid?`, `amount?`, `time?`, `advanced?`, `modifier?`, `bottle?` |
| `rustic:brewing_barrel`    | `output`, `input`                                                                                 |
| `rustic:crushing_tub`      | `input`, `fluid`, `amount`, `byproduct?`                                                          |
| `rustic:evaporating_basin` | `fluid`, `amount`, `output`, `time?`                                                              |

`rustic:alchemy` prend `inputs` comme une liste d'un ou plusieurs objets ou noms de minerai, avec au plus 2 entrées lorsque `advanced` est false et au plus 3 lorsqu'il est true. Exactement un de `output` et `effect` est obligatoire. Un objet `effect` contient `id` (un identifiant de potion enregistré), `duration` et `amplifier`, et le résultat est un élixir Rustic avec cet effet. Un `modifier` demande que `advanced` soit true, et un `modifier` ou un `bottle` qui n'est pas un objet ou un nom de minerai est refusé. `fluid` vaut `water` par défaut ; `amount` vaut 125 par défaut et doit être un nombre entier à partir de 1. `time` vaut 400 par défaut et doit être un nombre entier à partir de 1. La quantité de chaque entrée que prend la recette vient du nombre de cette entrée, donc `minecraft:gold_ingot 0*2` en prend deux ; un nom de minerai en prend un. `advanced` vaut false par défaut.

`rustic:crushing_tub` prend `input` comme un objet ou un nom de minerai, et `fluid` est obligatoire sans valeur par défaut. `amount` est obligatoire, un nombre entier à partir de 1. `byproduct` est un objet facultatif. Une recette est ajoutée pour chaque pile que l'entrée correspond.

`rustic:evaporating_basin` prend `fluid` (le fluide d'entrée, obligatoire) et `amount` (obligatoire, un nombre entier à partir de 1). `output` est un objet. `time` est un nombre entier à partir de 1 et vaut par défaut la quantité `amount` du fluide.

`rustic:brewing_barrel` est lu par le pont de classe générique, pas par un adaptateur, donc ses valeurs par défaut et ses refus ne sont pas indiqués ici.

### Silent's Gems

Le pont Silent's Gems ne se charge que lorsque Silent's Gems est installé.

```json
{
  "bridge": "silentgems:chaos_altar",
  "add": [
    { "input": "minecraft:diamond", "output": "minecraft:emerald", "cost": 10, "catalyst": "minecraft:nether_star" }
  ]
}
```

| Pont                     | Clés                                   |
| ------------------------ | -------------------------------------- |
| `silentgems:chaos_altar` | `output`, `cost`, `catalyst?`, `input` |

`output` est un objet. `cost` est obligatoire et un nombre entier à partir de 1. `catalyst` est un objet facultatif. `input` est un objet ou un nom de minerai, et une recette est ajoutée pour chaque pile qu'il correspond. Un `input` absent, illisible ou vide est consigné et l'entrée n'est pas ajoutée.

Une recette avec un catalyseur répond aussi aux sélecteurs de retrait `#catalyst:<id>` et `#catalyst:<id>:<meta>`, où `<id>` est le nom de registre de l'objet catalyseur et `<meta>` sa valeur de méta.

### Tech Reborn

Les ponts Tech Reborn ne se chargent que lorsque Tech Reborn est installé.

```json
{
  "bridge": "techreborn:alloy_smelter",
  "add": [
    { "input": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "output": ["minecraft:dirt"], "time": 200, "perTick": 20 }
  ]
}
```

| Pont                                                                                                                                                                                                                                                                                       | Clés                                                                                                            |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------- |
| `techreborn:alloy_smelter`, `techreborn:assembling_machine`, `techreborn:centrifuge`, `techreborn:chemical_reactor`, `techreborn:compressor`, `techreborn:extractor`, `techreborn:grinder`, `techreborn:plate_bending_machine`, `techreborn:solid_canning_machine`, `techreborn:wire_mill` | `input`, `output`, `time`, `perTick` (nombres entiers)                                                          |
| `techreborn:implosion_compressor`, `techreborn:vacuum_freezer`                                                                                                                                                                                                                             | `input`, `output`, `time?`, `perTick?`                                                                          |
| `techreborn:blast_furnace`                                                                                                                                                                                                                                                                 | `input`, `output`, `time?`, `perTick?`, `neededHeat?`                                                           |
| `techreborn:distillation_tower`, `techreborn:industrial_electrolyzer`                                                                                                                                                                                                                      | `input`, `output`, `time?`, `perTick?`, `oreDict?`                                                              |
| `techreborn:industrial_grinder`, `techreborn:industrial_sawmill`                                                                                                                                                                                                                           | `input`, `output`, `fluidInput`, `time?`, `perTick?`, `oreDict?`                                                |
| `techreborn:scrapbox`                                                                                                                                                                                                                                                                      | `output`, `time?`, `perTick?`                                                                                   |
| `techreborn:fluid_replicator`                                                                                                                                                                                                                                                              | `fluidOutput`, `matter?`, `time?`, `perTick?`                                                                   |
| `techreborn:fusion_reactor`                                                                                                                                                                                                                                                                | `input`, `output`, `start?`, `time?`, `perTick?`, `size?`                                                       |
| `techreborn:fuel_diesel_generator`, `techreborn:fuel_gas_turbine`, `techreborn:fuel_plasma_generator`, `techreborn:fuel_semi_fluid_generator`, `techreborn:fuel_thermal_generator`                                                                                                         | `fluidInput`, `energy`, `perTick` (nombres supérieurs à zéro)                                                   |
| `techreborn:rolling_machine`                                                                                                                                                                                                                                                               | `pattern` et `key`, ou `ingredients` (une grille d'artisanat), `output` (une pile), `mirrored?` (true ou false) |

Les listes `input` et `output` prennent ces nombres d'entrées. Pour alloy_smelter, assembling_machine, chemical_reactor et solid_canning_machine, `input` prend exactement 2 entrées et `output` 1. Pour centrifuge, `input` prend 1 à 2 entrées et `output` 1 à 4. Pour compressor, extractor, grinder, plate_bending_machine et wire_mill, les deux prennent 1 entrée (`output` 1). Pour les machines de l'ancien style, `input` prend 1 à 2 entrées sur blast_furnace, distillation_tower, implosion_compressor et industrial_electrolyzer, et 1 entrée sur industrial_grinder, industrial_sawmill et vacuum_freezer ; scrapbox n'a pas de `input`. `output` prend 1 à 2 entrées sur blast_furnace et implosion_compressor, 1 à 4 sur distillation_tower, industrial_electrolyzer et industrial_grinder, 1 à 3 sur industrial_sawmill, et 1 sur vacuum_freezer et scrapbox. Une liste hors de son nombre est refusée.

Les éléments de `input` et `output` sont lus comme des textes d'objet. Sur le premier groupe, un texte `input` peut aussi commencer par `fluid:`, ce qui fait une entrée de fluide ; un texte `#` est un nom de minerai avec un `*count` facultatif, et ce count doit être supérieur à zéro. Un nom de minerai sans objet est refusé. Un texte de fluide est un nom de fluide enregistré avec un `*amount` facultatif, et un fluide inconnu est refusé. Lorsqu'un nom de fluide nu ne se résout pas, il est essayé de nouveau dans l'espace de noms `techreborn:`, sur chaque clé qui prend un texte de fluide.

`time` et `perTick` du premier groupe sont des nombres entiers obligatoires à partir de 1. Sur les machines de l'ancien style, `time` vaut 0 par défaut et `perTick` aussi, sauf blast_furnace, où `perTick` vaut 128 par défaut. `neededHeat` vaut 0 par défaut. `oreDict` est un booléen et vaut false par défaut. `fluidInput` est obligatoire sur industrial_grinder et industrial_sawmill ; un texte de fluide sans `*amount` prend 1000.

`fluidOutput` sur fluid_replicator est obligatoire et prend le même texte de fluide, avec 1000 comme quantité lorsqu'aucune n'est donnée. `matter`, `time` et `perTick` valent 0 par défaut et sont des nombres entiers à partir de 0.

Sur fusion_reactor, `input` contient exactement 2 entrées (haut et bas), et `output` est un objet. `start`, `time` et `perTick` valent 0 par défaut, et `size` vaut 0 par défaut, dans une plage de 0 à 50. Une recette est ajoutée pour chaque paire de piles haut et bas correspondantes.

Les générateurs à combustible prennent `fluidInput` (obligatoire, 1000 comme quantité lorsqu'aucun `*amount` n'est donné), `energy` et `perTick`. Les deux nombres sont obligatoires, peuvent être décimaux, et doivent être supérieurs à zéro. Ils n'ont pas de `output` ni d'entrée d'objet.

Une clé que l'adaptateur ne lit pas est refusée.

La rolling machine prend les clés communes des tables d'artisanat : `pattern` et `key` pour une recette à forme, ou `ingredients` pour une recette sans forme, plus `output` et `mirrored`. La recette n'est pas à palier, et `mirrored` vaut false par défaut. Chaque recette est enregistrée sous `rdpl:rolling_<n>`, où `n` part du nombre de recettes déjà dans la machine et compte plus haut que tout nom déjà pris. Retirez une recette rolling par son nom avec une entrée de retrait `#<name>`, par exemple `#rdpl:rolling_0`. Une recette retirée sans nom mémorisé est remise comme une nouvelle recette lorsque le pont est restauré.

### Thaumcraft

Les ponts Thaumcraft ne se chargent que lorsque Thaumcraft est installé.

```json
{
  "bridge": "thaumcraft:arcane_shaped",
  "add": [
    { "output": "minecraft:diamond", "pattern": ["AB", "BA"], "key": { "A": "minecraft:iron_ingot", "B": "minecraft:stick" }, "vis": 10, "crystals": { "ignis": 5 }, "research": "EXAMPLE", "name": "example_recipe" }
  ]
}
```

| Pont                            | Clés                                                                                                    |
| ------------------------------- | ------------------------------------------------------------------------------------------------------- |
| `thaumcraft:arcane_shaped`      | `output`, `pattern`, `mirrored?`, `key?`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`         |
| `thaumcraft:arcane_shapeless`   | `output`, `inputs`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`                               |
| `thaumcraft:aspect`             | `tag`, `chatColor?`, `blend?`, `components?`, `image?`                                                  |
| `thaumcraft:crucible`           | `output`, `catalyst`, `aspects`, `research?`, `name?`                                                   |
| `thaumcraft:dust_trigger_block` | `research`, `block`, `output`                                                                           |
| `thaumcraft:dust_trigger_ore`   | `research`, `ore`, `output`                                                                             |
| `thaumcraft:entity_aspects`     | `entity`, `strip?`, `aspects?`                                                                          |
| `thaumcraft:infusion`           | `output`, `instability?`, `aspects?`, `main`, `inputs`, `research?`, `name?`                            |
| `thaumcraft:loot_bag_common`    | `item`, `weight`                                                                                        |
| `thaumcraft:loot_bag_rare`      | `item`, `weight`                                                                                        |
| `thaumcraft:loot_bag_uncommon`  | `item`, `weight`                                                                                        |
| `thaumcraft:object_aspects`     | `object`, `strip?`, `aspects?`                                                                          |
| `thaumcraft:research_category`  | `key`, `researchKey?`, `formula?`, `icon`, `background`, `background2?`, `location?`                    |
| `thaumcraft:scannable`          | `item?`, `block?`, `entity?`, `material?`, `enchantment?`, `potion?`, `inherited?`, `nbt?`, `research?` |
| `thaumcraft:smelting_bonus`     | `input`, `output`, `chance?`                                                                            |
| `thaumcraft:warp`               | `item`, `amount`                                                                                        |

Les montants d'aspects dans `aspects`, `crystals` et `formula` sont des objets qui associent un nom d'aspect à un nombre entier. Les montants de cristaux et d'infusion valent au moins 1. Sur `entity_aspects` et `object_aspects`, un montant de 0 retire cet aspect.

Sur les ponts arcanes, `vis` est un nombre entier de zéro ou plus et vaut 0 par défaut. `crystals` est facultatif. `research` vaut une clé de recherche vide par défaut. `mirrored` vaut false par défaut sur `arcane_shaped` ; `arcane_shapeless` n'a pas de clé `mirrored`.

`replace` est facultatif sur les ponts arcanes. Une valeur `output` retire chaque recette du même type de pont ayant le même objet de sortie, donc shaped ne remplace que shaped, et une valeur `name` retire la recette portant le `name` donné. Toute autre valeur est refusée, et `name` comme valeur demande un `name` sur l'entrée. Un `name` donné déjà enregistré est refusé. Un nom sans deux-points est placé dans l'espace de noms `rdpl`. Sans nom, la recette est `rdpl:arcane_shaped_<namespace>_<path>` ou `rdpl:arcane_shapeless_<namespace>_<path>` de l'objet de sortie, avec `_2`, `_3` et ainsi de suite ajoutés tant que le nom est pris. Le retrait correspond aussi au nom de registre d'une recette, écrit `#<registry name>`.

Un texte d'objet peut porter du SNBT après sa méta, sous la forme `mod:item meta {snbt}`. Cela fonctionne dans les entrées `key` et dans `inputs`. Un nom de minerai (commençant par `#`) ne peut pas porter de SNBT et est refusé.

Sur `aspect`, `tag` est le nom de l'aspect en minuscules, et il ne doit pas déjà être enregistré. `chatColor` est un nombre entier de 0 à 16777215 (0xFFFFFF) et vaut 0 par défaut. `blend` est un nombre entier de zéro ou plus et vaut 1 par défaut. `components` nomme exactement deux aspects ou est omis. `image` est un chemin de ressource. Un nouveau type d'aspect survit à un rechargement.

Sur `crucible`, `catalyst` est un objet ou un nom de minerai. `aspects` est obligatoire et doit être un objet non vide de montants d'aspects. `research` vaut vide par défaut. `name` est facultatif. Sans nom, la recette prend comme clé le nom d'affichage de sa sortie, sans espace de noms `rdpl`, donc deux recettes de creuset avec la même sortie s'écrasent. Un nom déjà tenu par une recette d'un autre type est refusé.

Sur les ponts de déclencheur de poussière, `research`, `block` ou `ore` et `output` sont obligatoires. `ore` prend un nom de minerai. Le retrait ne lit que la sortie.

Sur les ponts de sacs de butin, `item` et `weight` sont obligatoires. `weight` est un entier. Chaque sac a sa propre liste, et le retrait ne lit que l'objet.

Sur `entity_aspects`, `entity` est obligatoire et doit être un identifiant d'entité enregistré. `strip` vaut false par défaut ; lorsqu'il est true, les aspects existants de l'entité sont effacés avant que `aspects` soit appliqué. `aspects` ne peut être omis qu'avec `strip`, car le fichier refuse une entrée sans l'un ni l'autre. Donner à une entité non scannée un montant de 0 ajoute une étiquette de montant 0. Le retrait accepte le nom de l'entité ou son identifiant de registre.

Sur `object_aspects`, `object` est un objet ou un nom de minerai qui correspond à au moins un objet, et les aspects s'appliquent à chaque objet correspondant. Un objet qui ne correspond à aucun objet est refusé. `strip` et `aspects` fonctionnent comme sur `entity_aspects`.

Sur `infusion`, `output`, `main` et `inputs` sont obligatoires. `main` est un objet ou un nom de minerai, et `inputs` est une liste non vide d'objets ou de noms de minerai. `instability` est un nombre entier qui vaut 0 par défaut ; une valeur négative est ramenée à 0. `aspects` est facultatif. `research` vaut vide par défaut. Un `name` donné reçoit l'espace de noms `rdpl` lorsqu'il n'a pas de deux-points ; sans lui, la recette est `rdpl:<namespace>_<path>` de la sortie, avec `_2` et ainsi de suite tant que le nom est pris. Un nom tenu par une recette d'un autre type est refusé. Le retrait peut nommer l'objet principal ou n'importe laquelle des entrées listées.

`research_category` prend soit une catégorie, soit un `location`. Une catégorie demande `key`, `icon` et `background`, et peut prendre `researchKey` (vide par défaut), `formula` (montants d'aspects), et `background2` comme superposition. Un `location` est un chemin de ressource seul, sans autre clé dans l'entrée ; il enregistre un emplacement de recherche et relit la recherche. Un emplacement de recherche survit à un rechargement.

`scannable` prend exactement un de `item`, `block`, `entity`, `material`, `enchantment` ou `potion`. `item` est une pile d'objets. `block`, `entity`, `enchantment` et `potion` sont des identifiants enregistrés, et `material` est un nom de matériau ; un nom de matériau inconnu est refusé. `entity` et `material` demandent une clé `research`. `enchantment` et `potion` refusent une clé `research`, puisque leur recherche vient de leur nom. `item` prend un `research` facultatif, et `block` aussi, où une valeur vide prend le nom de registre du bloc. `inherited` et `nbt` ne concernent que `entity` ; `inherited` vaut false par défaut, et `nbt` est un objet qui associe un nom de balise à un texte, à `true` ou `false`, ou à un nombre entier. Un `true` ou `false` correspond à une balise byte, et un nombre entier à une balise int, donc les balises d'autres types ne correspondent jamais. Le retrait correspond à un objet par sa pile et à une entité par son identifiant de registre.

Sur `smelting_bonus`, `input` est un objet ou un nom de minerai (commençant par `#`) qui a des objets ; une liste séparée par `|` est refusée. `output` est un objet. `chance` est un nombre qui vaut 0.33 par défaut ; un nombre négatif devient 0.33. Le retrait fait correspondre `input` à l'entrée et `output` à la sortie.

Sur `warp`, `item` est une pile d'objet et `amount` est un nombre entier de zéro ou plus ; le warp est ajouté à cet objet et à sa méta. Le retrait correspond à l'objet et à sa méta.

### Tinkers' Complement

Les ponts Tinkers' Complement ne se chargent que lorsque Tinkers' Complement est installé.

```json
{
  "bridge": "tcomplement:high_oven_mixing",
  "add": [
    { "input": "water", "input_amount": 500, "output": "iron", "output_amount": 500, "time": 100, "oxidizer": "minecraft:coal", "oxidizer_chance": 10 }
  ]
}
```

| Pont                            | Clés                                                                                                                                                                         |
| ------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tcomplement:high_oven`         | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                         |
| `tcomplement:high_oven_fuel`    | `input`, `time?`, `rate?`                                                                                                                                                    |
| `tcomplement:high_oven_heating` | `input`, `output`, `temperature?`, `time?`                                                                                                                                   |
| `tcomplement:high_oven_mixing`  | `input`, `input_amount`, `output`, `output_amount`, `temperature?`, `time?`, `oxidizer?`, `oxidizer_chance?`, `reducer?`, `reducer_chance?`, `purifier?`, `purifier_chance?` |
| `tcomplement:melter`            | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                         |
| `tcomplement:melter_blacklist`  | `input`                                                                                                                                                                      |

`input` sur le melter, le high oven et le blacklist est un objet ou un nom de minerai précédé de `#`. Un nom de minerai correspond à chaque objet que le dictionnaire des minerais lui associe. `input` sur le pont de combustible est le même genre d'objet ou de nom de minerai.

`amount` sur le melter et le high oven est un nombre entier à partir de 1 et il est obligatoire. `output` y est un nom de fluide.

Sur le pont de chauffage, `input` et `output` sont des textes de fluide, c'est-à-dire un nom avec une quantité facultative. La quantité vaut 1000 par défaut.

`temperature` est facultatif, 0 par défaut, ce qui est stocké comme 300. Une valeur donnée est stockée comme la valeur plus 300, donc elle accepte -299 et plus. Sur le melter et le high oven, un résultat stocké inférieur à 1 est refusé.

`time` est facultatif, un nombre entier à partir de 1. Lorsqu'il est donné, `time` détermine la température, calculée à partir de la température du fluide de sortie, et `temperature` n'est pas lu. Sur le pont de mélange, la température calculée utilise le plus chaud des fluides d'entrée et de sortie. L'adaptateur n'applique aucune vérification de valeur inférieure à 1 sur les ponts de chauffage ou de mélange.

`time` et `rate` sur le pont de combustible sont des nombres entiers à partir de 1, valant chacun 1 par défaut.

`input_amount` et `output_amount` sur le pont de mélange sont des nombres entiers à partir de 1 et sont obligatoires. `input` et `output` y sont des noms de fluide.

Le pont de mélange a besoin d'au moins un de `oxidizer`, `reducer` ou `purifier`. Chacun prend un objet ou un nom de minerai. Sa clé `_chance` est un nombre entier de 0 à 100, 0 par défaut.

Chaque entrée refusée est consignée avec sa raison et ignorée.

Les sélecteurs de retrait sont `input` et `output`. Le melter et le high oven correspondent à leurs objets d'entrée et au nom de leur fluide de sortie. Le pont de chauffage correspond à ses noms de fluides. Les ponts de combustible et de blacklist ne correspondent qu'à `input`. Le pont de mélange correspond à son fluide d'entrée, à ses objets additifs et à son fluide de sortie.

Le pont de mélange prend aussi `#oxidizer:<modid:item>[:meta]`, `#reducer:<modid:item>[:meta]` et `#purifier:<modid:item>[:meta]` dans `input`. La partie `:meta` est omise pour une méta générique.

Retirer ou restaurer une recette de mélange ajoutée par ce pont retire aussi ses correspondances d'additifs de la réserve globale d'additifs, ou les y remet. Un retrait par le pack d'une recette de mélange de base laisse la réserve intacte.

### Woot

Les ponts Woot ne se chargent que lorsque Woot est installé.

```json
{
  "bridge": "woot:anvil",
  "add": [
    { "inputs": ["minecraft:iron_ingot"], "base": "minecraft:anvil", "output": "minecraft:diamond", "preserveBase": false }
  ]
}
```

Un réglage global sur `woot:mob_config` n'a ni `name` ni `tag`, et la recette de spawn par défaut sur `woot:spawning` est marquée avec `default` :

```json
{ "bridge": "woot:mob_config", "add": [ { "key": "spawn_ticks", "value": 100 } ] }
```

```json
{ "bridge": "woot:spawning", "add": [ { "default": true, "items": ["minecraft:gold_ingot"], "fluids": ["water 1000"] } ] }
```

| Pont              | Clés                                             |
| ----------------- | ------------------------------------------------ |
| `woot:anvil`      | `output`, `base`, `inputs`, `preserveBase?`      |
| `woot:drops`      | `name`, `tag?`, `output`, `chance`, `size`       |
| `woot:mob_config` | `name?`, `tag?`, `value`, `key`                  |
| `woot:policy`     | `list`, `value`, `tag?`                          |
| `woot:spawning`   | `default?`, `name?`, `tag?`, `items?`, `fluids?` |

`preserveBase` vaut false par défaut. `inputs` est une liste d'un ou plusieurs objets ou noms de minerai ; la première pile correspondante de chacun est utilisée. `base` doit avoir une taille de pile de 1. Le retrait correspond à l'objet de base. Les ingrédients ne se retirent pas par leur entrée.

`name` est un nom de registre d'entité et il est obligatoire sur `drops`. `tag` est facultatif. Sur `drops`, `chance` et `size` sont chacun une liste de exactement quatre nombres entiers de zéro ou plus, et toute autre forme est refusée. Le retrait correspond au nom du mob.

Sur `mob_config`, `key` est un nom de clé de configuration de Woot, quelle que soit la casse ; il est comparé en majuscules et doit être une clé de configuration connue de Woot, sinon l'entrée est refusée. `value` est un nombre entier. Avec un `name`, l'entrée règle la valeur de ce mob, et `name` est alors obligatoire. Sans `name` ni `tag`, elle règle la valeur globale de la clé. Les clés d'une entrée sont sa clé complète enregistrée et, lorsque cette clé contient un deux-points, la partie avant le dernier deux-points et la partie après. Retirez un réglage global du pack et rechargez, et la valeur propre à Woot revient, ou la clé est abandonnée si le mod n'en avait pas. Lorsque deux entrées règlent une même clé, la valeur d'origine ne revient qu'une fois les deux retirées.

`list` sur `policy` doit être l'un de `entity_mod_blacklist`, `entity_blacklist`, `item_mod_blacklist`, `item_blacklist`, `entity_whitelist` ou `generate_only_list` ; tout autre nom est refusé, et le refus liste les six noms. `value` est obligatoire. Sur les deux listes noires de mods, c'est un identifiant de mod ; sur `item_blacklist`, c'est un objet ; et sur les listes d'entités et `generate_only_list`, c'est un nom d'entité, avec `tag` facultatif. Le retrait correspond à la valeur, et `output` nomme la liste, donc une sortie limite un retrait à une seule liste.

`items` prend jusqu'à 6 objets ou noms de minerai et `fluids` jusqu'à 6 fluides, et chaque liste est refusée au-delà de 6. Un fluide s'écrit comme son nom suivi d'une quantité facultative ; la quantité vaut 1000 par défaut et doit être un nombre. Un fluide inconnu est refusé, et un texte d'objet qui ne correspond à aucun objet est refusé. Une recette par mob demande `name`, avec `tag` facultatif. Avec `default` à true, `name` et `tag` sont refusés, et les objets et fluides sont ajoutés à la recette de spawn par défaut de Woot. Retirez cette entrée et rechargez, et la recette par défaut revient à ce qu'elle contenait avant ; Woot la livre vide. Le retrait d'une recette par mob correspond au nom du mob, à n'importe quelle pile d'objet de la recette, ou à l'un de ses fluides.

## Verrous de recettes

*artisanat, butin et commerce*

`<namespace>/recipe_locks/*.json`

Le nom du fichier est à vous de choisir, seul le dossier est lu, et plusieurs fichiers se cumulent. Garde les recettes d'artisanat fermées pour un joueur tant qu'il n'a pas obtenu un progrès.

```json
{
  "advancement": "mypack:deep_miner",
  "team": "miners",
  "objective": "kills",
  "scoreAtLeast": 5,
  "data": { "name": "quest.stage", "atLeast": 2 },
  "worn": "mypack:miner_helmet",
  "gate": "mypack:deep_mine",
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#ingotCopper"],
  "regex": ["^tconstruct:.*_pickaxe$"],
  "message": "Join the miners team to craft this",
  "tooltip": "Reserved for the miners team"
}
```

| Clé                         | Requis | Valeur                 | Défaut   | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| --------------------------- | ------ | ---------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                  | non    | liste de chaînes       | aucun    | Identifiants de mods, espaces de noms de packs ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                                                                                                                                                                                                                                                                                |
| `advancement`               | non    | `namespace:path`       | aucun    | Le progrès dont un joueur a besoin pour que ces recettes fonctionnent. Un verrou exige soit lui, soit une condition d'équipe ou de score (`team`, ou `objective` avec `scoreAtLeast`) ; si les deux sont définis, le joueur doit remplir les deux. Un fichier sans l'un ni l'autre est ignoré, et le journal le signale                                                                                                                                                                   |
| `names`                     | non    | liste                  | aucun    | Les noms de recettes à retenir. Un `*` final correspond à tous les noms qui commencent par ce texte, comme `thermalfoundation:*`. Un `*` seul correspond à chaque recette                                                                                                                                                                                                                                                                                                                 |
| `namespaces`                | non    | liste                  | aucun    | Toutes les recettes de ces namespaces.                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `outputs`                   | non    | liste de noms d'objets | aucun    | Toutes les recettes qui fabriquent l'un de ces objets. Un nom commençant par `#` est un nom de dictionnaire des minerais et correspond à toute recette dont le résultat s'y trouve.                                                                                                                                                                                                                                                                                                       |
| `inputs`                    | non    | liste de noms d'objets | aucun    | Toutes les recettes dont un ingrédient correspond à l'un de ces objets. Un nom commençant par `#` est un nom de dictionnaire des minerais.                                                                                                                                                                                                                                                                                                                                                |
| `groups`                    | non    | liste de textes        | aucun    | Toutes les recettes dont la chaîne `group` figure parmi celles-ci.                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `regex`                     | non    | liste de textes        | aucun    | Une expression régulière Java qui correspond à une partie quelconque du nom de la recette (trouvée, non une correspondance complète ; ancrez-la avec `^` et `$`)                                                                                                                                                                                                                                                                                                                          |
| `match`                     | non    | `any` ou `all`         | `any`    | `any` : une recette est verrouillée dès qu'une clé listée correspond. `all` : seulement quand chaque clé listée correspond ; dans une même clé, une seule de ses valeurs suffit. Toute autre valeur écrit une ligne dans le journal et ne sélectionne rien, donc le fichier est ignoré                                                                                                                                                                                                    |
| `types`                     | non    | liste                  | aucun    | Sur 1.12.2, il nomme des types de recettes : `minecraft:crafting` (à forme et sans forme), `minecraft:smelting`, un identifiant de pont comme `ie:crusher`, ou un motif comme `ie:*`. Avec `match` à `any`, il sélectionne des types entiers ; avec `all`, il restreint les autres clés aux types listés                                                                                                                                                                                  |
| `paths`                     | non    | liste                  | aucun    | Non disponible sur 1.12.2, qui lit les ingrédients dans l'objet de recette. Le journal le signale et la clé est ignorée                                                                                                                                                                                                                                                                                                                                                                   |
| `team`, `notTeam`           | non    | texte ou liste         | aucun    | L'équipe du tableau des scores dans laquelle le joueur doit être (l'une d'elles, pour une liste), ou dans laquelle il ne doit pas être. `anyTeam` (`true`) exige que le joueur soit dans une équipe, et `tag` exige chaque étiquette de tableau des scores donnée, posée avec `/tag`, pour qu'une étape `RdplApi` puisse ouvrir le verrou                                                                                                                                                 |
| `scoreOf`                   | non    | `player` ou `team`     | `player` | De qui la ligne `objective` est lue : celle du joueur, ou la ligne de l'équipe du joueur, où les fichiers de score écrivent les totaux d'équipe                                                                                                                                                                                                                                                                                                                                           |
| `anyTeam`, `tag`            | non    | booléen, liste         | aucun    | Voir la ligne `team`                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `objective`, `scoreAtLeast` | non    | texte, entier          | aucun    | Le score du joueur dans l'objectif doit être au moins celui-ci. Les deux sont nécessaires                                                                                                                                                                                                                                                                                                                                                                                                 |
| `dietAtLeast`               | non    | entier, 1 ou plus      | aucun    | Les repas mémorisés du joueur comptent au moins ce nombre d'aliments différents, ou, avec `dietCount` à `lifetime`, chaque aliment que le joueur a jamais mangé. Il faut un fichier de variété alimentaire, sinon la condition n'est jamais remplie                                                                                                                                                                                                                                       |
| `dietCount`                 | non    | `memory`, `lifetime`   | `memory` | Ce que compte `dietAtLeast` : les repas mémorisés, ou chaque aliment différent que le joueur a jamais mangé                                                                                                                                                                                                                                                                                                                                                                               |
| `data`                      | non    | objet ou liste         | aucun    | Vérifications de données synchronisées que le joueur doit remplir, écrites comme le `data` d'une gate de spawn. Chaque vérification doit tenir. `data`, `worn` et `gate` comptent aussi comme un statut pour un verrou sans `advancement`                                                                                                                                                                                                                                                 |
| `worn`                      | non    | nom d'objet            | aucun    | Un objet que le joueur doit porter dans un emplacement d'armure, ou dans un emplacement de Baubles quand Baubles est installé                                                                                                                                                                                                                                                                                                                                                             |
| `gate`                      | non    | identifiant de gate    | aucun    | Un [passage](06-the-world-2.md#passages) que le joueur doit avoir débloqué. Un passage que rien ne définit ne s'ouvre jamais                                                                                                                                                                                                                                                                                                                                                              |
| `message`                   | non    | texte ou `card:<id>`   | aucun    | Affiché au-dessus de la barre d'accès rapide à un joueur dont ce verrou bloque l'artisanat. `card:<id>` affiche cette carte à la place. Au plus une fois toutes les 2 secondes par joueur et par fichier. Un verrou sans lui bloque en silence, comme avant                                                                                                                                                                                                                               |
| `tooltip`                   | non    | texte                  | aucun    | Une ligne ajoutée à l'infobulle d'un objet que ce fichier sélectionne par `outputs`, tant que l'équipe du joueur ou un score détenu par le client fait échouer le verrou. Les verrous qui sélectionnent par `names`, `namespaces`, `regex`, `inputs` ou `groups` n'affichent aucune infobulle, car une infobulle connaît l'objet, non la recette. Avec `match` à `all`, un verrou qui liste `outputs` avec une autre clé n'en affiche pas non plus, bien que la fabrication reste bloquée |

Un joueur sans le progrès voit une case de résultat vide pour une recette concernée, dans une table d'artisanat, dans la grille 2x2 de l'inventaire et quand le livre de recettes remplit la grille ; un joueur qui l'a fabrique comme d'habitude. Les fours, les enclumes et les fabricants automatiques ne sont pas retenus. Plusieurs fichiers se cumulent, et une recette qui correspond à deux fichiers exige les deux progrès. Un fichier qui ne sélectionne aucune recette est ignoré, et le journal le signale. Un fichier qui nomme un progrès qu'aucun pack ne définit bloque tout le monde, et le journal le signale au démarrage du serveur et après un refield. JEI masque les recettes d'artisanat qu'un verrou bloque au joueur qui ne peut pas les fabriquer, et les réaffiche quand le verrou s'ouvre ; le serveur indique à un client moddé quelles recettes sont bloquées, et un client vanilla n'est informé de rien. Un fichier avec `message` indique aussi au joueur la raison.

## Règles d'artisanat

*artisanat, butin et commerce*

`<namespace>/craft_rules/*.json`

Le nom du fichier est à vous de choisir, seul le dossier est lu, et plusieurs fichiers se cumulent. Modifie ce que fabriquent les recettes d'artisanat nommées, ce qu'elles laissent dans la grille et qui peut les fabriquer, joueur par joueur.

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "tag": "smith", "dimensions": "minecraft:overworld", "advancement": "mypack:forge_found" },
  "result": { "copy": ["damage", "enchantments"], "from": "minecraft:iron_sword", "count": 1, "set": "{RuneMark:1b}" },
  "remainders": [
    { "ingredient": "minecraft:stick", "returns": "minecraft:coal" },
    { "ingredient": "minecraft:water_bucket", "returns": "minecraft:bucket", "slot": 1 }
  ],
  "deny": "Only smiths can craft this",
  "scriptFile": "scripts/rune_craft.js"
}
```

Une règle peut lancer un script à elle seule, et `when` peut en contenir un aussi. Ici le script de `when` reçoit un argument `rank`, et le script du résultat inclut d'abord un fichier partagé :

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "scriptFile": "scripts/smith_only.js", "args": { "rank": 2 } },
  "scriptFile": "scripts/rune_craft.js",
  "include": ["scripts/rune_common.js"]
}
```

| Clé               | Requis | Valeur                                          | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ----------------- | ------ | ----------------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | non    | liste de chaînes                                | aucun   | Identifiants de mods, espaces de noms de packs ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `recipes`         | oui    | objet                                           | aucun   | Les recettes d'artisanat que la règle couvre, avec les mêmes clés et `match` que [Suppressions de recettes](#suppressions-de-recettes). Un fichier qui ne sélectionne aucune recette est ignoré, et le journal le signale                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `when`            | non    | objet                                           | aucun   | Ce que l'artisan doit remplir, chaque clé listée : les mêmes conditions de joueur que [Verrous de recettes](#verrous-de-recettes) (`tag`, `objective` avec `scoreAtLeast`, `gate` et le reste), plus `advancement` et `dimensions` (un nom comme `minecraft:the_nether`, ou une liste, il suffit d'un seul)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `includeScripted` | non    | booléen                                         | `false` | `true` : cette règle atteint aussi les recettes que des scripts ajoutent tard. `false` : elle les laisse de côté                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `result`          | non    | objet                                           | aucun   | Modifications du résultat : `count` (1 ou plus, jamais au-delà de la limite de pile), `copy` (une liste de `damage`, `enchantments`, `name`, `nbt`) avec `from` (l'ingrédient dont elles viennent : `armor`, `tool`, `weapon`, `book`, un objet ou un nom de dictionnaire des minerais `#`, comme pour le transfert), et `set` (NBT en texte fusionné dans le résultat)                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `remainders`      | non    | objet                                           | aucun   | Ce qu'un ingrédient laisse dans la grille : soit un objet dont chaque clé est un nom d'objet ou un nom de dictionnaire des minerais `#` et chaque valeur l'objet laissé à sa place, soit une liste d'entrées avec un `ingredient`, un objet `returns`, et les clés facultatives `slot`, `mode`, `amount`, `damage` et `nbt`, comme le décrit le tableau après les règles. `slot` est l'indice de case à partir de 0, ligne par ligne, celui de l'inventaire de craft lui-même : 0 à 8 dans une table d'artisanat et 0 à 3 dans la grille 2x2 de l'inventaire, donc la case 5 n'existe pas là-bas. L'entrée ne s'applique alors qu'à cette case. Sans `slot`, elle s'applique à chaque case. Une case hors de la grille où l'on fabrique écrit une ligne dans le journal qui nomme la règle et la case, et cette entrée est ignorée |
| `ingredients`     | non    | liste d'objets                                  | aucun   | Ce que la grille doit contenir pour que la recette corresponde. Chaque entrée exige au moins une pile correspondante, et toutes doivent tenir. Sinon la recette ne correspond pour personne, automatisation comprise, et aucun texte `deny` ne s'affiche. Les clés d'entrée figurent dans le tableau après les règles                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `hideInViewer`    | non    | booléen                                         | `false` | `true` : les recettes que ce fichier couvre sont masquées dans JEI et HEI pour un joueur dont `when` échoue, et reviennent dès qu'il est rempli. `false` : elles restent listées. Un `script` dans `when` ne peut pas être évalué avant la fabrication, il ne masque donc rien                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `hide`            | non    | booléen                                         | `false` | `true` : pareil, et les objets que ces recettes produisent sont masqués eux aussi, dans JEI, HEI et les onglets créatifs. `false` : les objets restent listés                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `tooltip`         | non    | texte                                           | aucun   | Une ligne ajoutée à l'infobulle d'un objet que ce fichier sélectionne par `outputs`, tant que le joueur est hors de `dimensions` ou ne remplit pas la condition d'équipe ou un score que le client connaît. Les autres clés de `when` n'affichent aucune ligne                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `deny`            | non    | texte                                           | aucun   | Affiché au-dessus de la barre d'accès rapide à un joueur dont `when` échoue, au plus une fois toutes les 2 secondes par joueur et par fichier. `card:<id>` affiche cette carte à la place                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `script`          | non    | texte                                           | aucun   | Texte de script en ligne à la place de `scriptFile`, jamais les deux. Il s'exécute et renvoie comme `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `args`            | non    | objet                                           | aucun   | Les valeurs que le script lit comme `args`. Une valeur qui n'est pas un objet est journalisée et ignorée                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `include`         | non    | `scripts/<name>.js` ou une liste de ces chemins | aucun   | Fichiers de script exécutés d'abord, dans la même portée que le script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `scriptFile`      | non    | `scripts/<name>.js`                             | aucun   | Un script exécuté pour un joueur qui remplit `when`. Il voit `rdpl`, `player`, `result` (une copie de la pile du résultat) et `inputs` (les piles de la grille, un tableau de copies). Renvoyer une pile d'objet en fait le résultat, renvoyer `"cancel"` laisse la case de résultat vide, et toute autre valeur garde le résultat et écrit une erreur dans le journal                                                                                                                                                                                                                                                                                                                                                                                                                                                             |

Une règle peut ne porter qu'un script à côté de `recipes`, sans aucune autre clé. Un `when` accepte les mêmes clés de script, et une règle d'artisanat dont le script renvoie `"cancel"` refuse la fabrication. Tout le contrat de script se trouve dans [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition).

Un joueur qui ne remplit pas `when` voit une case de résultat vide pour une recette concernée, dans une table d'artisanat et dans la grille 2x2 de l'inventaire, et `deny` s'affiche ; un joueur qui le remplit fabrique comme d'habitude. La recette est enveloppée, si bien qu'un clic normal et un clic maj donnent le même résultat, et un client vanilla le voit par la mise à jour de la case. Une recette qu'aucune règle ne sélectionne reste intacte. Quand plusieurs règles en sélectionnent une, elles s'appliquent dans l'ordre des fichiers, et la première dont `when` échoue arrête la vérification. La fabrication par la grille d'un autre mod, JEI et l'automatisation reçoivent le résultat et les restes modifiés, mais ni `when`, ni `deny`, ni le script. Une table d'artisanat moddée qui n'utilise pas la mise à jour de grille vanilla saute aussi `when`, `deny` et le script, si bien qu'elle fabrique la recette pour tout le monde. Les règles sont lues pendant que le jeu construit ses recettes au démarrage, Une règle modifiée s'applique au `/rdplserver reload` pour les recettes qui avaient une règle au chargement du jeu ; une recette qui n'en avait pas demande l'option de configuration `reload.recipes` ou un redémarrage, et `config` `recipes.swaps` à `false` désactive ce dossier. Le journal le résume : `Gave N crafting recipe(s) a craft rule`.

Chaque entrée de la liste `remainders` prend ces clés.

```json
{
  "remainders": [
    { "ingredient": "minecraft:iron_sword", "returns": "self", "mode": "damage", "damage": 2 },
    { "ingredient": "minecraft:stick", "returns": "minecraft:coal", "mode": "fixed", "amount": 1 },
    { "ingredient": "minecraft:water_bucket", "returns": "minecraft:bucket", "slot": 1, "nbt": "{Tag:1b}" }
  ]
}
```

| Clé          | Requis          | Valeur                                              | Défaut  | Rôle                                                                                                                                                                                                                                                                         |
| ------------ | --------------- | --------------------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ingredient` | oui             | nom d'objet ou nom de dictionnaire des minerais `#` | aucun   | L'ingrédient auquel l'entrée s'applique                                                                                                                                                                                                                                      |
| `returns`    | en mode `fixed` | nom d'objet, `self` ou `none`                       | aucun   | Ce qui reste dans la grille : un objet, `self` pour réutiliser l'ingrédient, ou `none` pour rien                                                                                                                                                                             |
| `slot`       | non             | entier, 0 ou plus                                   | aucun   | La case de la grille, comme dans la ligne `remainders` du tableau des règles. Sans elle, chaque case                                                                                                                                                                         |
| `mode`       | non             | `fixed`, `reuse`, `damage`, `none` ou `destroy`     | `fixed` | `fixed` laisse `returns` tel quel. `reuse` remet l'ingrédient. `damage` le remet avec `damage` retiré de sa durabilité, et l'objet se brise après sa dernière utilisation. `none` et `destroy` ne laissent rien. Un mode inconnu consigne une erreur et compte comme `fixed` |
| `amount`     | non             | entier, 1 ou plus                                   | `1`     | Combien sont laissés                                                                                                                                                                                                                                                         |
| `damage`     | non             | entier, 0 ou plus                                   | `1`     | Durabilité prise à chaque fabrication, pour le mode `damage`                                                                                                                                                                                                                 |
| `nbt`        | non             | texte SNBT                                          | aucun   | Fusionné à ce qui est laissé                                                                                                                                                                                                                                                 |

Chaque entrée de `ingredients` prend ces clés.

```json
{
  "ingredients": [
    { "ingredient": "mypack:rune_blade", "slot": 4, "damaged": false, "tag": "{RuneMark:1b}", "count": 1 },
    { "ingredient": "minecraft:water_bucket", "slot": 1, "contains": "water" },
    { "ingredient": "minecraft:coal", "count": 2, "consume": 2 }
  ]
}
```

| Clé          | Requis | Valeur                                                   | Défaut   | Rôle                                                                                      |
| ------------ | ------ | -------------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------- |
| `ingredient` | oui    | nom d'objet, nom de dictionnaire des minerais `#` ou `*` | aucun    | L'objet que la case de la grille doit contenir, `*` pour tout objet                       |
| `slot`       | non    | entier, 0 ou plus                                        | aucun    | La case de la grille, comme dans `remainders`                                             |
| `damaged`    | non    | booléen                                                  | `false`  | `true` : seul un objet endommagé compte                                                   |
| `anyDamage`  | non    | booléen                                                  | `false`  | `true` : les dégâts de l'objet n'ont pas d'importance                                     |
| `tag`        | non    | texte SNBT                                               | aucun    | NBT que l'objet doit contenir                                                             |
| `contains`   | non    | nom de fluide                                            | aucun    | Un fluide que l'objet doit contenir                                                       |
| `count`      | non    | entier, 0 ou plus                                        | `0`      | La plus petite taille de pile qui compte                                                  |
| `consume`    | non    | entier, 1 ou plus                                        | `1`      | Combien sont consommés par la fabrication                                                 |
| `nbtMatch`   | non    | `subset` ou `exact`                                      | `subset` | Comment `tag` est comparé au NBT de l'objet, en sous-ensemble ou en correspondance exacte |

## Générateurs

*artisanat, butin et commerce*

`<namespace>/for_each/*.json`

Le nom du fichier est à vous de choisir, seul le dossier est lu, et plusieurs fichiers se cumulent. Un générateur écrit des fichiers de pack à partir d'un modèle, une fois pour chaque objet, bloc, entité, valeur ou recette qu'il trouve : une famille de lingots n'a donc besoin que d'un seul fichier au lieu d'une douzaine. Le premier exemple crée un objet poussière, sa recette et son modèle pour deux lingots. Le second crée une recette à partir de chaque recette que le sélecteur trouve.

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "files": {
    "assets/mypack/items/{ingot.path}_dust.json": {
      "variants": { "{ingot.path}_dust": { "meta": 0 } }
    },
    "assets/mypack/recipes/{ingot.path}_to_dust.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [{ "item": "{ingot.id}", "data": 0 }],
      "result": { "item": "mypack:{ingot.path}_dust", "data": 0 }
    },
    "assets/mypack/models/item/{ingot.path}_dust.json": {
      "parent": "item/generated",
      "textures": { "layer0": "{ingot.id}" }
    }
  }
}
```

```json
{
  "for_each": { "recipes": { "names": ["minecraft:iron_ingot_from_block"] }, "as": "r" },
  "files": {
    "assets/mypack/recipes/{r.name}_twice.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [
        { "item": "{r.result.id}", "data": 0 },
        { "item": "{r.result.id}", "data": 0 }
      ],
      "result": { "item": "minecraft:diamond", "data": 0 }
    }
  }
}
```

Un générateur peut construire ses fichiers avec un script au lieu d'un modèle. Le script s'exécute une fois par correspondance et le lit comme `match`, avec les clés qu'utilisent les espaces réservés, de sorte que `{ingot.name}` vaut `match.name`. Il renvoie les chemins et leur JSON, et `args` et `include` fonctionnent comme dans toute définition. Un générateur qui ne repose que sur un script n'écrit que des dossiers d'assets, et `files` peut être omis :

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "scriptFile": "scripts/ingot_files.js",
  "args": { "prefix": "mypack" },
  "include": ["scripts/names.js"]
}
```

| Clé                                      | Requis              | Valeur                                          | Défaut | Rôle                                                                                                                                                                                                                               |
| ---------------------------------------- | ------------------- | ----------------------------------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                               | non                 | liste de textes                                 | aucun  | Identifiants de mod, espaces de noms de pack ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                           |
| `for_each`                               | oui                 | objet                                           | aucun  | Ce sur quoi boucler, avec exactement un des `items`, `blocks`, `entities`, `values` ou `recipes`, et `as`, le préfixe des espaces réservés                                                                                         |
| `for_each.items`, `.blocks`, `.entities` | non                 | liste de textes                                 | aucun  | Les identifiants à retenir. Chaque entrée est un identifiant, une forme `id@meta`, une expression régulière, `espace:*` ou `#oreName` pour un nom du dictionnaire des minerais                                                     |
| `for_each.values`                        | non                 | liste d'objets                                  | aucun  | Une correspondance par objet. `{as.<key>}` lit cette clé de l'objet, avec des points pour les clés imbriquées                                                                                                                      |
| `for_each.recipes`                       | non                 | sélecteur de recette                            | aucun  | Sélectionne des recettes avec les mêmes clés que les [suppressions de recettes](#suppressions-de-recettes) et les [verrous de recettes](#verrous-de-recettes). Un sélecteur ne retient jamais une recette qu'un générateur a créée |
| `for_each.as`                            | oui                 | texte                                           | aucun  | Le préfixe des espaces réservés, `ingot` dans `{ingot.id}`                                                                                                                                                                         |
| `files`                                  | non, avec un script | objet                                           | aucun  | Chaque clé est un chemin complet du pack, `assets/<namespace>/<dossier>/<nom>.json`, et chaque valeur est le modèle JSON écrit à cet endroit                                                                                       |
| `script`                                 | non                 | texte                                           | aucun  | Texte de script en ligne à la place de `scriptFile`, jamais les deux. Il renvoie un objet chemin de sortie vers JSON, comme dans l'exemple ci-dessus                                                                               |
| `args`                                   | non                 | objet                                           | aucun  | Les valeurs que le script lit comme `args`. Une valeur qui n'est pas un objet est journalisée et ignorée                                                                                                                           |
| `include`                                | non                 | `scripts/<name>.js` ou une liste de ces chemins | aucun  | Fichiers de script exécutés d'abord, dans la même portée que le script                                                                                                                                                             |
| `scriptFile`                             | non                 | chemin                                          | aucun  | Un fichier de script exécuté comme `script`, à la place de celui-ci, jamais les deux. Il renvoie un objet chemin de sortie vers JSON, comme dans l'exemple ci-dessus                                                               |

Les espaces réservés sont remplis dans chaque valeur de texte et chaque clé d'objet, donc ils fonctionnent dans les chemins de fichiers comme dans les noms à l'intérieur d'un modèle.

| Espace réservé                                                 | Disponible pour        | Ce qu'il contient                                                                                                                                      |
| -------------------------------------------------------------- | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `{as.id}`                                                      | objets, blocs, entités | L'identifiant complet, `minecraft:iron_ingot`                                                                                                          |
| `{as.namespace}`, `{as.path}`                                  | objets, blocs, entités | Les deux moitiés de l'identifiant                                                                                                                      |
| `{as.name}`                                                    | objets, blocs, entités | La partie nom de l'identifiant                                                                                                                         |
| `{as.meta}`                                                    | objets, blocs          | La méta d'une entrée `id@meta`                                                                                                                         |
| `{as.<key>}`                                                   | valeurs                | Cette clé de l'objet, avec des points pour les clés imbriquées                                                                                         |
| `{r.name}`, `{r.id}`, `{r.namespace}`, `{r.path}`, `{r.group}` | recettes               | Le nom de la recette, son identifiant, les deux moitiés de l'identifiant, et son groupe. Ici `r` désigne votre `as`                                    |
| `{r.result.id}`, `{r.result.meta}`, `{r.result.count}`         | recettes               | Le résultat de la recette                                                                                                                              |
| `{r.ingredient}`, `{r.ingredients.N}`                          | recettes               | Le premier ingrédient, et l'ingrédient numéro `N`. Un ingrédient s'écrit `ns:item@meta`, ou `#oreName` pour un ingrédient du dictionnaire des minerais |

Un espace réservé inconnu fait ignorer cette correspondance, avec une erreur dans le journal qui le nomme ; les autres correspondances sont tout de même écrites. Quand l'ingrédient d'une recette est un ensemble d'objets sans rapport entre eux, ce champ reste vide, donc un modèle qui s'en sert ignore cette recette.

Les générateurs tournent en quatre passes, dans cet ordre :

| Passe    | Ce qu'elle exécute                                                                                                                                               |
| -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| registre | Générateurs qui sélectionnent par identifiant, expression régulière ou `values`. C'est la seule passe qui peut écrire des fichiers `items/` ou `blocks/`         |
| tags     | Générateurs avec un sélecteur `#`. Ils voient le dictionnaire des minerais tel qu'il est à l'événement des recettes, avec les fichiers `oredict/` du pack inclus |
| recettes | Générateurs avec `for_each.recipes`                                                                                                                              |
| assets   | Générateurs dont tous les fichiers sont des modèles, textures, blockstates, lang ou sons. Ils tournent sur le client seulement                                   |

Un générateur de tags ou de recettes qui écrit `items/` ou `blocks/` est rejeté en entier. Sur 1.12.2, une expression régulière ou `espace:*` dans un générateur qui fabrique des objets ou des blocs ne voit que les identifiants vanilla, car les définitions d'objets se chargent avant que les autres mods n'enregistrent les leurs : nommez donc les identifiants d'un autre mod dans une liste. Un générateur d'assets seuls voit les identifiants de tous les mods.

Les fichiers de recette sur 1.12.2 peuvent être de type artisanat seulement (`minecraft:crafting_shaped`, `minecraft:crafting_shapeless`, `forge:ore_shaped` ou `forge:ore_shapeless`) ou un fichier `furnace/`. Tout autre type est signalé dans le journal comme demandant un pont, et il est ignoré.

Les fichiers générés agissent comme des fichiers de pack ordinaires pour les suppressions, les échanges, les verrous et le reste. Un fichier que le pack fournit à la main sous le même chemin l'emporte, et le journal le dit. `/rdplserver dump generated` écrit chaque fichier généré dans `rdpl_generated/` du dossier du serveur, ce qui est le moyen le plus rapide de vérifier un modèle.

Un chemin de script que la passe ne peut pas écrire, parce qu'il n'est pas sous `assets/<namespace>/<dossier>/<nom>.json` ou que son dossier n'est pas lu pendant cette passe, est journalisé, et seul ce chemin est sauté ; les autres chemins sont tout de même écrits.

`/rdplserver reload` relance les générateurs, juste après l'analyse des packs. Une modification de la sortie dans `items/`, `blocks/`, `recipes/`, `furnace/` ou `oredict/` demande un redémarrage, et la ligne `Generators reload: <n> file(s) differ from startup, restart needed` indique combien de fichiers sont concernés. Les autres données et les assets se rechargent à chaud. Deux lignes de `logs/rdpl.log` montrent ce qui a tourné : `Generators <pass> pass: <n> file(s) from <m> generator(s), <k> skipped`, et `Generators <file id>: for_each.recipes matched <n>`.

## Infobulles

*objets, blocs et enchantements*

`<namespace>/tooltips/*.json`

Le nom du fichier est à vous de choisir, seul le dossier est lu, et plusieurs fichiers se cumulent. Chaque ligne est une clé de langue si les fichiers de langue chargés la contiennent, et du texte brut sinon. Les lignes d'un objet sont ajoutées en dernier, en gris ; celles d'un enchantement se placent juste sous son nom, sur un livre enchanté comme sur un objet enchanté. `content.tooltips` dans la configuration désactive le dossier.

```json
{
  "items": [
    { "item": "mypack:ruby:1", "lines": ["tooltip.mypack.ruby", "Found deep underground. Stage {data:quest.stage|0}."], "when": { "data": { "name": "quest.stage", "atLeast": 1 } } },
    { "item": "mypack:ruby_ring", "lines": ["Hums while you wear the crown."], "when": { "worn": "mypack:crown", "holds": "minecraft:diamond", "advancement": "mypack:quest/ring" } },
    { "item": "#gemRuby", "lines": ["A cut ruby of any mod."] },
    { "item": "minecraft:potion", "potion": "minecraft:healing", "lines": ["Smells of copper and honey."] },
    { "item": "mypack:relic", "clear": true, "lines": ["Nothing is known about it."] },
    { "item": "minecraft:diamond_sword", "regex": "^Attack Damage", "replace": true, "lines": ["Cuts anything."] },
    { "item": "minecraft:iron_sword", "regex": "Durability" }
  ],
  "enchantments": [
    { "enchantment": "minecraft:sharpness", "lines": ["Extra damage to every mob."] }
  ]
}
```

| Clé            | Requis | Valeur          | Défaut | Rôle                                          |
| -------------- | ------ | --------------- | ------ | --------------------------------------------- |
| `items`        | non    | liste d'entrées | aucun  | Lignes ajoutées aux objets et aux blocs       |
| `enchantments` | non    | liste d'entrées | aucun  | Lignes ajoutées sous le nom d'un enchantement |

Une entrée de `items` ou `enchantments` accepte ces clés.

| Clé           | Requis                          | Valeur                | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------- | ------------------------------- | --------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | oui, sauf si `food` vaut `true` | nom d'objet           | aucun   | L'objet, ou l'objet d'un bloc. `:meta` après le nom choisit une variante, `:*` les choisit toutes, `#name` correspond à chaque objet de ce nom du dictionnaire des minerais, et `*` correspond à chaque objet. Seule une entrée de `items` le prend, et une entrée plus exacte ne masque jamais une entrée générale : chaque entrée qui correspond ajoute ses lignes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `food`        | non                             | booléen               | `false` | `true` : l'entrée correspond à chaque objet alimentaire, et `item` peut alors être omis. `false` : `item` seul choisit les objets                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `potion`      | non                             | nom de type de potion | aucun   | Une entrée de `items` seulement : les lignes ne s'affichent que sur une pile de ce type de potion, comme `minecraft:strong_healing` ou `minecraft:water`, si bien qu'une bouteille de potion, une potion en éclaboussure ou une potion persistante peut porter des lignes par type. Omis, l'entrée correspond à tout ce que son `item` correspond. Un nom qui n'est pas un type de potion ignore l'entrée et le journal le signale                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `enchantment` | oui                             | nom d'enchantement    | aucun   | L'enchantement qui reçoit les lignes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `lines`       | oui                             | liste de textes       | aucun   | Clés de langue ou texte brut, dans l'ordre. Une entrée de `items` avec `clear` ou `regex` peut omettre ce champ                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `shift`       | non                             | booléen               | `false` | `true` : les lignes ne s'affichent que tant que le joueur maintient Maj, si bien qu'un objet peut porter un court indice et laisser le reste à la demande. `false` : elles s'affichent toujours                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `position`    | non                             | entier, 0 ou plus     | aucune  | Où vont les lignes. `0` les place juste sous le nom de l'objet, ou juste sous le nom de l'enchantement pour une entrée d'enchantement ; `1` les place une ligne plus bas. Un nombre au-delà de la fin de l'infobulle les ajoute à la fin. Sans lui, les lignes d'objet passent en dernier et les lignes d'enchantement juste après le nom. Un nombre négatif est journalisé et l'entrée est ignorée                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `replace`     | non                             | booléen               | `false` | `true` : la première ligne de l'entrée prend la place de la ligne déjà présente à `position`, et les lignes suivantes s'ajoutent après elle. `false` : les lignes s'ajoutent sans rien retirer. Il faut `position` : sans lui le journal le signale et les lignes sont ajoutées à la fin. Rien n'est remplacé quand `position` dépasse la fin de l'infobulle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `when`        | non                             | objet                 | aucun   | Affiche les lignes seulement tant que les vérifications tiennent. `tag` : des tags d'étape, comme dans [Verrous de recettes](#verrous-de-recettes). `data` : une vérification ou une liste, comme dans [Données synchronisées](05-creatures-and-hazards-1.md#données-synchronisées). `worn` : un objet que le joueur qui regarde porte dans un emplacement d'armure ou, avec Baubles, dans un emplacement de bijou. `holds` : un objet dans l'une des deux mains, et un nom d'objet seul fonctionne aussi. `advancement` : un identifiant de progrès que le joueur a complété. Viennent aussi `biomes`, `dimension`, les clés d'horloge, `season`, `environments`, `gameMode`, `team`, `notTeam`, `anyTeam` et `dietAtLeast`. Chaque clé donnée doit tenir, et un objet `worn` ou `holds` prend `:meta` et `:*` comme `item`. Toute autre clé est journalisée et l'entrée est ignorée |
| `clear`       | non                             | booléen               | `false` | Une entrée de `items` seulement. `true` : chaque ligne de l'infobulle, sauf le nom de l'objet, est d'abord retirée, puis les lignes de l'entrée s'ajoutent comme d'habitude                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `regex`       | non                             | texte                 | aucun   | Une entrée de `items` seulement. Une expression régulière (syntaxe Java). Chaque ligne où elle trouve une correspondance est retirée, jamais le nom de l'objet. Avec `replace` à `true`, les lignes de l'entrée prennent la place de la première ligne correspondante, et rien n'est ajouté si aucune ligne ne correspond. `position` n'est pas nécessaire avec `regex`. Un motif invalide est journalisé avec le fichier, l'objet et le motif, et la clé est ignorée                                                                                                                                                                                                                                                                                                                                                                                                                 |

**Conditions que le client ne peut pas vérifier.** Un `when` qui contient `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, `objective` avec `scoreAtLeast`, `luckAtLeast` ou `luckAtMost` n'est pas vérifiable côté client : cette entrée est donc ignorée avec une erreur.

**Nettoyage et correspondance.** `lines` peut être omis d'une entrée de `items` qui a `clear` ou `regex`. Les lignes existantes sont comparées sans leurs codes de mise en forme, si bien que `regex` voit `Attack Damage`, jamais `§9+7 Attack Damage`, et le motif peut correspondre n'importe où dans la ligne. Une entrée avec `clear` ou `regex` s'exécute après tous les autres gestionnaires du client, à priorité normale ou plus haute, si bien qu'elle retire aussi les lignes que d'autres mods ajoutent ainsi, et les lignes du pack lui-même : poids, régime, verrou, affixe et châsse, ainsi que les lignes des autres entrées du même objet. Les lignes propres à l'entrée s'ajoutent après ce retrait. Les autres entrées gardent leur place comme avant. Un mod qui ajoute ses lignes à la priorité la plus basse peut s'exécuter après, et ses lignes restent. `clear` et `regex` ne fonctionnent que sur un client qui a le pack, et pas avec `vanillaClients` activé.

**Valeurs de l'objet.** Une ligne peut afficher une valeur stockée dans l'objet regardé. `{nbt:path}` est remplacé par la valeur trouvée à ce chemin dans le tag de l'objet lui-même, et `{item:path}` fait de même sur 1.12.2. Le chemin s'écrit comme des noms séparés par des points, et une partie qui est un nombre entier désigne cette place d'une liste, en comptant à partir de 0. Cela fonctionne aussi bien dans les clés de langue que dans le texte brut.

```json
{
  "items": [
    { "item": "mypack:ruby_ring", "lines": ["Charge {nbt:mypack.charge} of {nbt:mypack.max}", "First gem: {nbt:gems.0.id}"] }
  ]
}
```

Un nombre s'affiche comme un nombre entier quand il n'a pas de fraction, et un texte s'affiche sans ses codes de couleur. Ce qui n'est pas là, une place au-delà de la fin d'une liste, ou une partie qui contient plusieurs valeurs au lieu d'un seul nombre ou d'un seul texte, ne s'affiche pas du tout. Un `{nbt:}` sans chemin, et un `{nbt:` qui n'est jamais refermé par `}`, restent dans la ligne telle qu'elle est écrite, et le vide est journalisé.

Une ligne peut afficher une valeur synchronisée avec `{data:name|fallback}`. Le client lit les valeurs synchronisées que le serveur lui a envoyées ; un client sans le mod, ou un serveur avec `vanillaClients` activé, n'affiche donc jamais une entrée avec `when` et affiche le repli dans la ligne. Les vérifications `worn`, `holds` et `advancement` lisent ce que le client du joueur connaît, si bien qu'elles demandent le pack côté client aussi, et un `advancement` s'affiche une fois que le serveur a indiqué au client que le progrès est acquis.

## Passages de langue

*entrées de langue qui dépendent d'une condition*

`<namespace>/langgates/<name>/gate.json`

Un passage de langue est un ensemble d'entrées de langue qu'un pack ne charge que tant que son `requires` est rempli, ce qui permet à un pack de proposer d'autres noms derrière une option du pack, un mod installé ou un fichier. Les entrées se placent dans `<namespace>/langgates/<name>/<lang>.lang`, écrites comme les fichiers de `lang/` mais avec les seules entrées qui changent, et `gate.json`, dans le même dossier, dit quand elles s'appliquent. Le nom du dossier est à votre choix.

Supposons qu'un pack ait une option `stupidNames` et veuille que `Block A` s'appelle `Stupid Block!` tant qu'elle vaut `true` :

    mypack/langgates/stupid_names/gate.json
    mypack/langgates/stupid_names/en_us.lang

```json
{
  "requires": ["config:stupidNames"]
}
```

et `en_us.lang`, dans ce dossier, contient l'entrée modifiée :

    tile.mypack:block_a.name=Stupid Block!

| Clé        | Requis | Valeur          | Défaut              | Rôle                                                                                                                                                                                     |
| ---------- | ------ | --------------- | ------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | non    | liste de textes | s'applique toujours | Chaque entrée doit être remplie pour que le passage s'applique. Les mêmes entrées que dans n'importe quelle définition : un id de mod ou un espace de noms de pack, `config:` et `file:` |

- Le nom du fichier est le code de langue : `de_de.lang` ne change donc que l'allemand. Un dossier qui contient des fichiers de langue mais pas de `gate.json` est ignoré, avec un avertissement. Une clé de `gate.json` autre que `requires` est journalisée comme avertissement, et le journal liste les portes qui tiennent au démarrage.
- Tant que le passage est rempli, ses entrées sont posées sur le `lang/<lang>.lang` du même espace de noms, et une entrée du passage l'emporte sur la même clé de ce fichier. Un passage pour une langue dont le pack n'a pas de fichier ajoute les entrées de cette langue tant qu'il est rempli. Quand il ne l'est pas, le fichier de base est lu tel quel.
- Chaque entrée du `requires` d'un passage doit être remplie. Pour un « ou », écrivez deux dossiers.
- Les passages s'appliquent dans l'ordre des packs, puis par nom de dossier, et le dernier l'emporte sur une clé. Un passage modifie le fichier de base quel que soit le pack qui le détient, mais un fichier de langue d'un pack qui prend le dessus sur les packs de ressources l'emporte toujours sur un passage d'un pack normal, voir [Packs de ressources : qui l'emporte](01-getting-started.md#packs-de-ressources--qui-lemporte).
- Les clés de vanilla ou d'un autre mod vont dans un passage sous cet espace de noms, par exemple `minecraft/langgates/<name>/en_us.lang`. Il se place au-dessus du fichier du mod lui-même et change donc aussi les noms du mod.
- Un id de mod dans `requires` est ici une dépendance stricte, comme partout. Pour un texte qui ne doit apparaître que si quelque chose est installé, utilisez plutôt une entrée `file:` ou un espace de noms de pack.
- Les fichiers de langue sont lus au chargement des ressources : un passage qui dépend d'un mod ou d'un fichier est donc décidé à ce moment, et F3+T le relit. Pour une option `config:`, appuyer sur Terminé dans l'écran des options du pack recharge aussitôt les fichiers de langue, sans message de redémarrage.
- La langue n'est lue que côté client : un serveur dédié ignore le dossier. Un `<lang>.json` dans un pack écrit pour 1.20.1, 1.21.1 ou 26.x est reconverti en `.lang` comme les fichiers de `lang/` ; un pack écrit pour 1.12.2 n'utilise que `.lang`.

## Potions, types de potions et alchimie

*artisanat, butin et commerce*

`<namespace>/potions/*.json`

Le chemin du fichier est le nom de registre de l'effet : `mypack/potions/ruby_sight.json` enregistre donc `mypack:ruby_sight`, qu'un type de potion nomme ensuite.

```json
{
  "name": "effect.mypack.ruby_sight",
  "color": "C0304A",
  "badEffect": false,
  "beneficial": true,
  "instant": false,
  "effectiveness": 0.5,
  "icon": { "x": 0, "y": 0 },
  "iconTexture": "mypack:textures/gui/effects.png",
  "tickDamage": { "amount": 1.0, "perAmplifier": 1.0, "every": 40 },
  "breakSpeed": 0.8,
  "attributes": [
    { "attribute": "generic.movementSpeed", "uuid": "91AEAA56-376B-4498-935B-2F7F68070635", "amount": 0.2, "operation": 2 }
  ]
}
```

| Clé             | Requis | Valeur                | Défaut                                                      | Rôle                                                                                                                 |
| --------------- | ------ | --------------------- | ----------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------- |
| `name`          | non    | clé de traduction     | `effect.<namespace>.<name>`                                 | Ce que voit le joueur                                                                                                |
| `color`         | non    | couleur hexadécimale  | `FFFFFF`                                                    | Couleur des particules                                                                                               |
| `badEffect`     | non    | booléen               | `false`                                                     | `true` : compte comme nuisible, un œil d'araignée fermenté l'inverse donc. `false` : il ne compte pas comme nuisible |
| `beneficial`    | non    | booléen               | `false`                                                     | `true` : affiché comme un effet bénéfique. `false` : il n'est pas affiché comme tel                                  |
| `instant`       | non    | booléen               | `false`                                                     | `true` : s'applique une fois au lieu de durer. `false` : s'applique dans la durée                                    |
| `effectiveness` | non    | flottant              | `0.5`                                                       | Acceptée et conservée, mais sans aucun effet : vanilla ne la lit jamais                                              |
| `icon`          | non    | objet avec `x` et `y` | `0`, `0`                                                    | Position de l'icône dans la feuille                                                                                  |
| `iconTexture`   | non    | chemin de texture     | l'icône RDPL, ou la feuille vanilla quand `icon` est défini | Votre propre icône de 18 sur 18                                                                                      |
| `attributes`    | non    | liste d'objets        | aucun                                                       | `attribute`, `uuid`, `amount` (`0.0`), `operation` (`0`)                                                             |
| `tickDamage`    | non    | objet                 | aucun                                                       | Blesse l'entité à un rythme fixe tant que l'effet dure. Voir [Comportement des potions](#comportement-des-potions)   |
| `breakSpeed`    | non    | flottant, 0 à 16      | `1.0`                                                       | Multiplicateur de vitesse de minage par niveau                                                                       |
| `jump`          | non    | flottant, 0 à 16      | `1.0`                                                       | Multiplicateur de force de saut par niveau                                                                           |
| `blocksSprint`  | non    | booléen               | `false`                                                     | `true` : un joueur avec l'effet ne peut pas courir                                                                   |
| `noAI`          | non    | booléen               | `false`                                                     | `true` : un mob avec l'effet a son IA coupée jusqu'à la fin de l'effet                                               |

### Comportement des potions

```json
{
  "tickDamage": { "amount": 1.0, "perAmplifier": 1.0, "every": 40, "halvesPerAmplifier": true,
                  "damageType": "magic", "fireImmuneMultiplier": 2.0, "ignoresHurtTime": false },
  "breakSpeed": 0.8,
  "jump": 0.75,
  "blocksSprint": true,
  "noAI": true
}
```

Ces clés donnent à un effet de pack un comportement propre ; un effet sans elles fonctionne comme avant.

`tickDamage` blesse l'entité toutes les `every` ticks, compté sur le temps qu'il reste à l'effet, comme le font Poison et Wither. Chaque coup vaut `amount` plus `perAmplifier` pour chaque niveau au-dessus du premier, multiplié par `fireImmuneMultiplier` sur une entité que le feu ne peut pas blesser (blazes, cubes de magma, cochons-zombies). Avec `halvesPerAmplifier`, chaque niveau au-dessus du premier divise `every` par deux, comme Poison accélère. Une créature qui vient d'être blessée ignore les coups plus faibles pendant une demi-seconde, si bien qu'un `every` inférieur à 10 perd des coups sauf si `ignoresHurtTime` vaut `true`. Contrairement à Poison, ces dégâts peuvent tuer. Un type de dégât de feu (`lava`, `in_fire`, `on_fire`, `hot_floor`) ne blesse jamais une entité que le feu ne peut pas blesser, si bien que `fireImmuneMultiplier` demande un autre type.

`breakSpeed` et `jump` se multiplient une fois par niveau : `0.8` au niveau II vaut 0.8 × 0.8 = 0.64. `jump` met à l'échelle tout le saut, Saut amélioré compris, pour les joueurs et les mobs. Plusieurs de ces effets se multiplient entre eux. `blocksSprint` arrête la course d'un joueur à chaque tick, comme une charge lourde avec `sprint` désactivé le fait.

`noAI` coupe l'IA d'un mob, comme le fait le tag `NoAI`, tant que dure l'effet ; les joueurs ne sont pas touchés. Quand l'effet s'estompe ou est retiré, l'IA revient, sauf si un autre effet `noAI` est encore sur le mob. Un mob qui avait déjà `NoAI` le garde. Pendant qu'il est figé, le mob porte le tag de tableau des scores `rdpl_potion_noai`, que RDPL utilise pour savoir ce qu'il a modifié ; ne pas donner soi-même ce tag.

Les sauts et la course du joueur sont calculés sur son propre ordinateur, si bien que ces clés demandent RDPL côté client, comme le font déjà les effets de pack.

| Clé                               | Requis | Valeur                     | Défaut  | Ce qu'elle fait                                                                                                                                                                       |
| --------------------------------- | ------ | -------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tickDamage.amount`               | non    | flottant, 0 à 1000         | `1.0`   | Dégâts de chaque coup au niveau I                                                                                                                                                     |
| `tickDamage.perAmplifier`         | non    | flottant, 0 à 1000         | `0.0`   | Dégâts ajoutés pour chaque niveau au-dessus de I                                                                                                                                      |
| `tickDamage.every`                | non    | entier en ticks, 1 à 72000 | `20`    | Ticks entre les coups                                                                                                                                                                 |
| `tickDamage.halvesPerAmplifier`   | non    | booléen                    | `false` | `true` : chaque niveau au-dessus de I divise `every` par deux ; à 0, il frappe à chaque tick                                                                                          |
| `tickDamage.damageType`           | non    | nom de dégât               | `magic` | `magic`, `wither`, `generic`, `lava`, `in_fire`, `on_fire`, `hot_floor`, `drown`, `fireworks`, ou tout autre nom pour un dégât propre (son message de mort est `death.attack.<name>`) |
| `tickDamage.fireImmuneMultiplier` | non    | flottant, 0 à 100          | `1.0`   | Multiplicateur de dégâts sur les entités que le feu ne peut pas blesser                                                                                                               |
| `tickDamage.ignoresHurtTime`      | non    | booléen                    | `false` | `true` : chaque coup porte en entier, même juste après un autre                                                                                                                       |
| `breakSpeed`                      | non    | flottant, 0 à 16           | `1.0`   | Multiplicateur de vitesse de minage par niveau ; `0` arrête le minage                                                                                                                 |
| `jump`                            | non    | flottant, 0 à 16           | `1.0`   | Multiplicateur de force de saut par niveau ; `0` empêche de sauter                                                                                                                    |
| `blocksSprint`                    | non    | booléen                    | `false` | `true` : un joueur avec l'effet ne peut pas courir                                                                                                                                    |
| `noAI`                            | non    | booléen                    | `false` | `true` : un mob avec l'effet reste immobile, IA coupée                                                                                                                                |

Un nombre hors de sa plage est journalisé et le défaut est utilisé.

### Types de potions

*potions, types de potions et alchimie*

`<namespace>/potion_types/*.json`

Le chemin du fichier est le nom de registre du type de potion, qu'un objet `potion_bottle` nomme ensuite dans `potionTypes`.

```json
{
  "baseName": "ruby_sight",
  "effects": [
    { "potion": "mypack:ruby_sight", "duration": 3600, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

| Clé        | Requis | Valeur         | Défaut                 | Rôle                                               |
| ---------- | ------ | -------------- | ---------------------- | -------------------------------------------------- |
| `baseName` | non    | texte          | le namespace et le nom | Le nom à partir duquel la bouteille est construite |
| `effects`  | oui    | liste d'objets |                        | Voir ci-dessous                                    |

Chaque effet accepte `potion` (requis), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) et `showParticles` (`true`).

### Alchimie

*potions, types de potions et alchimie*

`<namespace>/brewing/*.json`

Le nom du fichier est à vous de choisir, seul le dossier est lu, et plusieurs fichiers se cumulent.

```json
{
  "brewing": [
    { "input": "minecraft:potion", "ingredient": "mypack:ruby", "output": "mypack:ruby_potion", "requires": ["mypack"] },
    { "from": "minecraft:awkward", "ingredient": "mypack:ruby", "to": "mypack:ruby_tonic" },
    { "from": "minecraft:awkward", "ingredient": "#gemRuby", "to": "minecraft:strong_healing" },
    { "from": "minecraft:awkward", "ingredient": "minecraft:ghast_tear", "to": "minecraft:regeneration", "remove": true }
  ]
}
```

Chaque entrée est soit `input`, `ingredient` et `output`, qui transforme un objet en un autre, soit `from`, `ingredient` et `to`, qui transforme un type de potion en un autre. `ingredient` est requis dans les deux cas.

| Clé          | Signification                                                                                                                                                                       |
| ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`      | L'objet placé dans les emplacements de fiole, avec `output`                                                                                                                         |
| `output`     | L'objet qui en sort, avec `input`                                                                                                                                                   |
| `from`       | Le type de potion placé dedans, avec `to`                                                                                                                                           |
| `to`         | Le type de potion qui en sort, avec `from`                                                                                                                                          |
| `ingredient` | L'objet placé dans l'emplacement du haut. `#name` accepte tout objet de cette entrée du dictionnaire des minerais                                                                   |
| `requires`   | Mods ou packs qui doivent être présents, pour qu'une recette puisse être ignorée sans que le fichier le soit                                                                        |
| `remove`     | `true` supprime la recette que décrivent `from`, `ingredient` et `to`, ou `input`, `ingredient` et `output`, au lieu d'en ajouter une, mélanges vanilla compris. Par défaut `false` |

Les fichiers de brassage sont lus dès que `content.brewing` est activé, avec ou sans `content.potions`, et avec les clients vanilla autorisés. Une recette dont l'entrée, l'ingrédient ou la sortie est un objet désactivé est ignorée. Après `/rdpl reload`, les recettes ajoutées par un pack sont retirées puis rajoutées à partir des fichiers tels qu'ils sont désormais, et celles qu'il a retirées reviennent en premier. Une suppression ne touche que les mélanges et recettes du type de potion ou de la forme d'objet qu'elle nomme, si bien qu'une bouteille modifiée par `splash` ou `lingering` n'est pas une recette de brassage qu'elle peut retirer.

## Enchantements

*artisanat, butin et commerce*

`<namespace>/enchantments/*.json`

Le chemin du fichier est le nom d'enregistrement de l'enchantement : `mypack/enchantments/venom_edge.json` enregistre donc `mypack:venom_edge`. Il se pose sur les objets de sa `category` et sur chaque objet nommé dans `items` ; la table d'enchantement le propose, le butin le porte et les villageois le vendent comme n'importe quel autre.

```json
{
  "name": "enchantment.mypack.venom_edge",
  "maxLevel": 3,
  "rarity": "uncommon",
  "slots": ["mainhand"],
  "category": "weapon",
  "items": ["mypack:ruby_blade"],
  "treasure": false,
  "incompatible": ["mypack:solar_edge"],
  "minCost": { "base": 10, "perLevel": 10 },
  "maxCost": { "base": 60, "perLevel": 10 },
  "effects": [
    { "type": "apply_effect", "on": "attack", "potion": "minecraft:wither", "duration": { "base": 100, "perLevel": 60 }, "amplifier": 0 },
    { "type": "damage", "mob": "undead", "amount": { "base": 1.0, "perLevel": 0.5 }, "when": "night" },
    { "type": "attract_items", "radius": 6, "amount": { "base": 0.004, "perLevel": 0.002 } }
  ],
  "requires": ["mypack"]
}
```

| Clé            | Requis | Valeur                                                                                                                                     | Défaut                                           | Rôle                                                                                                                                                       |
| -------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`         | non    | clé de traduction                                                                                                                          | `enchantment.<namespace>.<name>`                 | Ce que voit le joueur                                                                                                                                      |
| `maxLevel`     | non    | entier de 1 à 255                                                                                                                          | `1`                                              | Le niveau maximal. Une valeur hors de la plage est ramenée dans la plage, avec une ligne d'erreur                                                          |
| `rarity`       | non    | `common`, `uncommon`, `rare`, `very_rare`                                                                                                  | `common`                                         | Fréquence à laquelle la table d'enchantement et le butin le choisissent : poids 10, 5, 2 ou 1                                                              |
| `slots`        | non    | liste de `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn`                                                                    | `["mainhand"]`                                   | L'emplacement où l'objet doit être tenu ou porté pour que l'enchantement compte. `worn` est un emplacement Baubles                                         |
| `category`     | non    | `all`, `armor`, `armor_head`, `armor_chest`, `armor_legs`, `armor_feet`, `weapon`, `digger`, `fishing_rod`, `breakable`, `bow`, `wearable` | aucune                                           | Les types d'objets qui l'acceptent. `weapon` désigne les épées et `digger` les haches, pioches et pelles. `all` désigne tous les objets                    |
| `items`        | non    | liste d'identifiants d'objets, ou noms de dictionnaire de minerais `#`                                                                     | aucun                                            | Les objets qui l'acceptent aussi, ou les seuls quand il n'y a pas de `category`. `#ingotGold` désigne tous les objets de ce nom de minerai                 |
| `treasure`     | non    | booléen                                                                                                                                    | `false`                                          | `true` : se trouve seulement dans le butin ou les échanges, jamais proposé par la table d'enchantement. `false` : la table d'enchantement peut le proposer |
| `minCost`      | non    | objet avec `base` et `perLevel`                                                                                                            | `11` et `10`                                     | La puissance d'enchantement qu'exige le niveau                                                                                                             |
| `maxCost`      | non    | objet avec `base` et `perLevel`                                                                                                            | le `base` de `minCost` plus 5, et son `perLevel` | La plus forte puissance d'enchantement à laquelle le niveau apparaît encore                                                                                |
| `effects`      | non    | liste d'objets                                                                                                                             | aucun                                            | Ce que fait l'enchantement, voir plus bas                                                                                                                  |
| `incompatible` | non    | liste d'identifiants d'enchantements                                                                                                       | aucun                                            | Enchantements qui refusent de partager un objet avec celui-ci, sur la table d'enchantement, l'enclume et `/enchant`. Il suffit de le lister d'un seul côté |
| `requires`     | non    | liste d'identifiants de mods                                                                                                               | aucun                                            | Ignore le fichier quand l'un de ces mods manque                                                                                                            |

Un fichier sans `category` ni `items` est ignoré avec une ligne d'erreur dans le journal, tout comme un fichier sans emplacement utilisable. Un identifiant de `items` qu'aucun mod installé ne fournit ne gêne pas. Les coûts suivent `base + perLevel * (level - 1)`.

Chaque entrée de `effects` a un `type` :

| Type            | Clés                                    | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| --------------- | --------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `protection`    | `from`, `amount`, `mode`                | Compte comme points de protection sur l'armure portée, comme les enchantements de protection de vanilla. `from` liste `all`, `fire`, `fall`, `explosion` et `projectile` (`all` par défaut, ce qui exclut les dégâts qui ignorent la protection). Avec `mode` à `fraction`, `amount` est une part des dégâts subis retirée (0,01 vaut un pour cent), additionnée sur les pièces portées et plafonnée à 1, au lieu de points de protection |
| `damage`        | `mob`, `amount`                         | Dégâts supplémentaires avec l'arme, contre les mobs `any` (par défaut), `undead`, `arthropod` ou `illager`                                                                                                                                                                                                                                                                                                                                |
| `attract_items` | `radius`, `amount`                      | Attire les objets lâchés vers le joueur qui le tient ou le porte à chaque tick. `radius` est en blocs (`4`, de 0,5 à 32), `amount` est la force de chaque tick, en blocs par tick au carré (la gravité vaut 0,04). Les objets qui ne peuvent pas encore être ramassés sont laissés tranquilles                                                                                                                                            |
| `apply_effect`  | `on`, `potion`, `duration`, `amplifier` | Donne un effet de potion. `on` vaut `attack` (le mob touché le reçoit, par défaut) ou `hurt` (l'attaquant le reçoit quand le porteur est touché). `potion` est requis, `duration` est en ticks (`100`) et `amplifier` va de 0 à 255 (`0`)                                                                                                                                                                                                 |

Un emplacement `worn` prend effet sur un objet placé dans un emplacement Baubles, quand son porteur frappe ou est frappé : `protection` réduit les dégâts subis par le porteur (la somme des points de tous les enchantements portés vaut au plus 20, chaque point valant 4 pour cent, comme dans vanilla), `damage` s'ajoute aux dégâts que le porteur inflige au corps à corps, et `apply_effect` donne sa potion sur `attack` ou `hurt`. Sans Baubles, il ne fait rien. Un anneau porté qui protège du feu, à porter sur n'importe quel objet :

```json
{
  "name": "enchantment.mypack.ember_ward",
  "maxLevel": 2,
  "slots": ["worn"],
  "category": "all",
  "items": ["#ingotGold"],
  "effects": [
    { "type": "protection", "from": ["fire"], "amount": { "base": 4, "perLevel": 2 } }
  ]
}
```

`amount` et `duration` utilisent la même paire `base` et `perLevel` que les coûts, et `protection` arrondit les deux valeurs à l'entier inférieur, sauf si `mode` vaut `fraction`. Un effet `protection` sur un emplacement qui n'est pas une armure, et un `apply_effect` qui nomme une potion inconnue, sont ignorés avec une ligne d'erreur.

Chaque effet accepte aussi `when` : `always` (la valeur par défaut), `day` (heure du monde de 0 à 12000) ou `night` (de 13000 à 23000), lue sur l'horloge du monde où se trouve le porteur. Le jour correspond aux 24000 ticks propres au monde, pas à une durée de jour personnalisée d'un pack. Un effet `damage` avec `when` vise les attaques des joueurs : un mob qui manie l'objet peut ou non en profiter. `mode` n'est lu que par `protection`, `radius` que par `attract_items`, et une valeur hors des listes est consignée dans le journal, la valeur par défaut étant alors utilisée.

Le registre des enchantements est enregistré avec le monde, comme les potions personnalisées. Retirer le pack fait passer le serveur par l'invite de Forge pour les entrées manquantes, qui demande une confirmation et fait d'abord une sauvegarde du monde ; un serveur dédié l'attend, sauf s'il est lancé avec `-Dfml.queryResult=confirm`. L'identifiant reste réservé pour qu'aucun autre enchantement ne le reprenne, les objets le gardent dans leur tag, vanilla l'ignore tant que le pack manque, et il revient avec le pack.

Un fichier [lié à l'âme](#objets-liés-à-lâme) peut aussi désigner un enchantement, de sorte que chaque pile qui le porte reste avec le joueur à la mort.

## Travail à l'enclume

*artisanat, butin et commerce*

`<namespace>/anvils/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent. Chaque fichier décrit une opération.

Placez l'objet indiqué dans l'emplacement gauche d'une enclume et son objet `with` dans l'emplacement droit : l'enclume propose alors l'objet de gauche avec les enchantements listés, ou son `result`, pour le nombre de niveaux indiqué. Un exemplaire de chaque est consommé, sauf si un nombre en demande davantage, et le reste de chaque pile demeure dans l'enclume. Retirer le résultat peut aussi accorder un progrès, et l'objet peut être inutilisable tant que ce progrès n'est pas obtenu : une épée qui ne frappe qu'une fois travaillée.

```json
{
  "item": "minecraft:iron_sword",
  "with": "minecraft:wooden_sword",
  "levels": 3,
  "enchantments": { "minecraft:sharpness": 2 },
  "result": { "item": "minecraft:diamond_sword", "count": 1 },
  "advancement": "mypack:sword_rite",
  "grants": "mypack:sword_rite",
  "locks": true
}
```

Tout nom de dictionnaire de minerais ou `*` fonctionne aussi pour les objets de gauche et de droite, donc cela prend n'importe quelle planche et n'importe quel bâton, et verrouille les cisailles jusqu'à ce que le travail soit retiré :

```json
{
  "item": "#plankWood",
  "with": "#stickWood",
  "levels": 1,
  "enchantments": { "minecraft:unbreaking": 1 },
  "grants": "mypack:plank_rite",
  "locks": true
}
```

| Clé                                                                         | Requis | Valeur                                | Défaut            | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                           |
| --------------------------------------------------------------------------- | ------ | ------------------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`                                                                      | oui    | nom d'objet, ou `{ "item", "count" }` |                   | Ce qui va dans l'emplacement gauche, et combien d'exemplaires un travail en prend, un par défaut ; le reste de la pile reste pour le suivant. `{ "item": "minecraft:coal", "count": 8 }` avec un `result` en diamant, c'est huit charbons pour un diamant. Métadonnée comme `minecraft:dye:4`. Peut aussi être `#oreName` pour tout objet enregistré sous ce nom de dictionnaire de minerais, ou `*` pour n'importe quel objet |
| `with`                                                                      | oui    | nom d'objet, ou `{ "item", "count" }` |                   | Ce qui va dans l'emplacement droit, et combien d'exemplaires sont consommés, un par défaut : `{ "item": "minecraft:coal", "count": 10 }` demande une pile d'au moins dix et en prend dix. Une enclume ne réagit jamais à un objet seul, donc chaque travail est une paire. Il accepte les mêmes formes `#oreName`, `*` et de métadonnées que `item`                                                                            |
| `result`                                                                    | non    | nom d'objet, ou `{ "item", "count" }` | l'objet de gauche | Ce qui sort à la place de l'objet de gauche, et en quelle quantité, une par défaut, en gardant les tags de l'objet de gauche : une pioche en fer incassable et dix charbons peuvent ainsi donner une pioche en diamant incassable. Les enchantements vont sur ce qui sort                                                                                                                                                      |
| `levels`                                                                    | non    | entier                                | `1`               | Les niveaux d'expérience que coûte l'opération, 1 au minimum                                                                                                                                                                                                                                                                                                                                                                   |
| `enchantments`                                                              | non    | objet nom d'enchantement vers niveau  | aucun             | Ce avec quoi l'objet ressort. Un niveau déjà présent à cette valeur ou plus est laissé tel quel, et s'il n'y a rien à relever l'enclume ne propose rien, sauf si `grants` est défini                                                                                                                                                                                                                                           |
| `grants`                                                                    | non    | `namespace:path`                      | aucun             | Un progrès obtenu quand le résultat est retiré. Fournissez-le sous `advancements/` avec un critère `impossible`, pour que rien d'autre ne l'accorde                                                                                                                                                                                                                                                                            |
| `locks`                                                                     | non    | booléen                               | `false`           | `true` : tant que le joueur n'a pas `grants`, l'objet ne peut ni frapper quoi que ce soit, ni être utilisé, ni être utilisé sur un bloc ou une entité, ni servir à creuser ; le joueur est informé de ce qu'il attend dès qu'il le prend en main. Le placer dans l'enclume reste permis, c'est ainsi qu'on le déverrouille. `false` : rien n'est verrouillé                                                                    |
| `advancement`                                                               | non    | `namespace:path`                      | aucun             | Un progrès que le joueur doit avoir avant que le travail soit proposé du tout, donc sans lui l'emplacement de résultat reste vide. Contrairement à `grants`, que le travail accorde, celui-ci est exigé pour lui                                                                                                                                                                                                               |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | non    | comme les clés `needs` d'un objet     | aucun             | Les clés de statut, identiques aux `needs` d'un objet : le travail n'est proposé qu'à un joueur qui les remplit                                                                                                                                                                                                                                                                                                                |
| `requires`                                                                  | non    | liste de chaînes                      | aucun             | Identifiants de mods, espaces de noms de pack ou options `config:` qui doivent tous être présents, sinon le fichier est ignoré                                                                                                                                                                                                                                                                                                 |

Le travail d'enclume d'un mob ignore `advancement` et les clés de statut, puisqu'un mob n'a ni progrès ni statut d'équipe.

Les réparations et combinaisons propres à l'enclume restent intactes : elle ne répond ici que lorsque la gauche contient un objet nommé et la droite son `with`.

Un mob avec `collectsExperience` dépense lui aussi ses niveaux ici. Tant qu'il tient `item` dans sa main principale et `with` dans sa main secondaire et qu'il a de quoi payer `levels`, il se rend à une enclume située à moins de 16 blocs et l'utilise une fois à moins de 3 blocs : les niveaux sont retirés des siens comme de ceux d'un joueur, `with` est consommé, l'enclume s'use comme sous un joueur, et le résultat finit dans sa main principale. En passant sur un objet au sol que certaines opérations nomment sous `with`, il le ramasse dans sa main secondaire. `grants` et `locks` ne concernent que les joueurs : un mob n'obtient rien avec `grants` et aucun verrou ne le retient.

### Trop cher

Un fichier qui contient `tooExpensive` déplace le point où l'enclume abandonne. Un travail qui coûte ce nombre de niveaux ou plus affiche « Trop cher ! » et ne peut pas être retiré, sauf en mode Créatif, et un simple renommage coûte toujours au plus un niveau de moins. La clé peut tenir dans son propre fichier ou à côté d'un travail, et le dernier fichier chargé l'emporte.

```json
{
  "tooExpensive": 60
}
```

| Clé            | Requis | Valeur               | Défaut | Rôle                                                                        |
| -------------- | ------ | -------------------- | ------ | --------------------------------------------------------------------------- |
| `tooExpensive` | oui    | entier, de 1 à 32767 | `40`   | Le coût en niveaux à partir duquel un travail à l'enclume devient trop cher |

### Règles de l'enclume

Un fichier qui contient `match` modifie la façon dont l'enclume répare et combine l'objet qu'il nomme. Une clé absente garde la façon vanilla, si bien qu'un fichier avec `match` seul se comporte exactement comme vanilla. Le renommage n'est jamais touché : son niveau et le coût des travaux antérieurs que portent les objets s'ajoutent toujours à tout coût fixé ici. JEI liste chaque travail d'enclume du dossier `anvils` dans une catégorie Travail d'enclume, avec l'entrée gauche, l'entrée droite, le résultat et le coût en niveaux.

```json
{
  "match": "minecraft:iron_sword",
  "advancement": "mypack:sword_rite",
  "repairWith": "minecraft:iron_ingot",
  "repairPerUnit": 0.5,
  "repairCost": 2,
  "combineCost": { "multiplier": 0.5 },
  "penalty": "none"
}
```

| Clé                                                                         | Requis | Valeur                                                          | Défaut                                     | Rôle                                                                                                                                                                                       |
| --------------------------------------------------------------------------- | ------ | --------------------------------------------------------------- | ------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `match`                                                                     | oui    | nom d'objet, `#` et un nom du dictionnaire des minerais, ou `*` |                                            | L'objet de l'emplacement gauche visé par la règle. Un nom d'objet l'emporte sur un nom du dictionnaire et celui-ci sur `*` ; entre deux du même genre, le dernier fichier chargé l'emporte |
| `advancement`                                                               | non    | `namespace:path`                                                |                                            | Un progrès que le joueur doit avoir avant que la règle s'applique. Non rempli, l'enclume répond comme vanilla                                                                              |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | non    | comme les clés `needs` d'un objet                               |                                            | Les clés de statut, identiques aux `needs` d'un objet. Non rempli, l'enclume répond comme vanilla                                                                                          |
| `repairWith`                                                                | non    | nom d'objet, `#` et un nom du dictionnaire des minerais, ou `*` | le matériau de réparation propre à l'objet | Ce qui le répare depuis l'emplacement droit                                                                                                                                                |
| `repairPerUnit`                                                             | non    | nombre au-dessus de 0 jusqu'à 1                                 | `0.25`                                     | La part de la durabilité totale que rend chaque objet de réparation                                                                                                                        |
| `repairCost`                                                                | non    | entier de 1 à 32767, ou `{ "multiplier": n }`                   | vanilla                                    | Les niveaux que coûte une réparation. Un nombre remplace le prix vanilla, et un multiplicateur au-dessus de 0 jusqu'à 100 le met à l'échelle, arrondi et au moins 1                        |
| `combineCost`                                                               | non    | comme `repairCost`                                              | vanilla                                    | La même chose pour réunir deux de ces objets                                                                                                                                               |
| `bookCost`                                                                  | non    | comme `repairCost`                                              | vanilla                                    | La même chose pour un livre enchanté dans l'emplacement droit                                                                                                                              |
| `penalty`                                                                   | non    | `"vanilla"`, `"none"` ou `{ "factor": n }`                      | `"vanilla"`                                | Comment le coût des travaux antérieurs grandit à chaque usage. Vanilla le double et ajoute un, `none` le laisse où il est, et un facteur de 0 à 16 le multiplie et ajoute un               |
| `repair`                                                                    | non    | booléen                                                         | `true`                                     | `true` : l'enclume le répare. `false` : l'enclume ne le répare pas                                                                                                                         |
| `combine`                                                                   | non    | booléen                                                         | `true`                                     | `true` : l'enclume réunit deux de ces objets. `false` : l'enclume ne réunit pas deux de ces objets ; les livres enchantés s'appliquent toujours                                            |
| `requires`                                                                  | non    | liste de chaînes                                                | aucun                                      | Identifiants de mods, espaces de noms de pack ou options `config:` qui doivent tous être présents, sinon le fichier est ignoré                                                             |

## Affixes et châsses

*artisanat, butin et commerce*

`<namespace>/affixes/*.json`, `<namespace>/gems/*.json`

Les noms de fichier sont libres, seuls les dossiers sont lus, et plusieurs fichiers se cumulent. Un fichier d'affixes nomme un objet et les bonus qu'il peut tirer, et un fichier de gemme nomme un objet qui entre dans une châsse.

Un objet correspondant est tiré une seule fois, la première fois qu'un joueur le tient, et garde ce qu'il a tiré. Avec Baubles installé, un objet placé dans un emplacement Baubles est tiré aussi, et un affixe ou une gemme avec `"slot": "worn"` modifie l'attribut du porteur tant que l'objet reste dans un emplacement Baubles, le bonus disparaissant quand il en est retiré. Il ne compte jamais ailleurs. Les gemmes entrent dans ses châsses à l'enclume pour les niveaux de la gemme. L'objet ne doit pas s'empiler. Un pack retiré laisse les valeurs tirées sur la pile.

Avec un objet déjà tiré qui a une châsse vide dans la case gauche d'une enclume et une gemme dans la droite, l'enclume rend l'objet avec la gemme dans sa première châsse vide et le bonus de la gemme ajouté, et consomme une gemme. Un objet sans châsse vide ne se voit rien proposer, et une gemme n'est jamais retirée. L'infobulle de l'objet montre chaque affixe par son `name`, puis chaque châsse, vide ou avec sa gemme.

```json
{
  "item": "minecraft:diamond_sword",
  "rolls": { "min": 1, "max": 2 },
  "sockets": { "min": 0, "max": 3 },
  "affixes": [
    { "name": "Keen", "attribute": "generic.attackDamage", "min": 1.0, "max": 3.0, "operation": 0, "slot": "mainhand", "weight": 3 }
  ]
}
```

| Clé       | Requis | Valeur                    | Défaut | Ce que ça fait                                                                                          |
| --------- | ------ | ------------------------- | ------ | ------------------------------------------------------------------------------------------------------- |
| `item`    | oui    | nom d'objet, ou `id:meta` |        | L'objet qui tire. Il ne doit pas s'empiler : un objet empilable est une erreur et le fichier est ignoré |
| `rolls`   | non    | `{ "min", "max" }`        | `1`    | Combien d'affixes différents il tire                                                                    |
| `sockets` | non    | `{ "min", "max" }`        | `0`    | Combien de châsses à gemme il tire                                                                      |
| `affixes` | oui    | liste d'objets            |        | Ce qu'il peut tirer, chaque entrée comme ci-dessous. Une entrée à l'attribut inconnu est ignorée        |

Un anneau qui tire un bonus porté :

```json
{
  "item": "mypack:lucky_ring",
  "rolls": { "min": 1, "max": 1 },
  "affixes": [
    { "name": "Hardy", "attribute": "generic.maxHealth", "min": 2.0, "max": 4.0, "operation": 0, "slot": "worn" }
  ]
}
```

Une gemme avec le même `slot` fonctionne de la même façon par une châsse. L'objet ne doit pas s'empiler.

Chaque entrée de `affixes` accepte :

| Clé         | Requis | Valeur                                                                  | Défaut | Ce que ça fait                                                                                                                                 |
| ----------- | ------ | ----------------------------------------------------------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`      | non    | texte, ou une clé de langue                                             | aucun  | La ligne que l'infobulle de l'objet montre pour lui                                                                                            |
| `attribute` | oui    | nom d'attribut                                                          |        | Ce qu'il change, comme `generic.attackDamage` ou `generic.maxHealth`                                                                           |
| `min`       | non    | nombre                                                                  | `0`    | Le minimum qu'il ajoute                                                                                                                        |
| `max`       | non    | nombre                                                                  | `min`  | Le maximum qu'il ajoute. Des valeurs égales donnent un bonus exact, sinon on tire entre les deux                                               |
| `operation` | non    | `0`, `1` ou `2`                                                         | `0`    | `0` ajoute à l'attribut, `1` multiplie sa base, `2` multiplie le total                                                                         |
| `slot`      | non    | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn` ou `any` | `any`  | L'emplacement où l'objet doit se trouver pour que le bonus compte. `worn` ne compte que tant que l'objet se trouve dans un emplacement Baubles |
| `weight`    | non    | entier                                                                  | `1`    | Sa probabilité face aux autres. Les affixes d'un objet sont différents les uns des autres, tirés selon le poids                                |

```json
{
  "item": "minecraft:emerald",
  "name": "Emerald",
  "attribute": "generic.maxHealth",
  "amount": 2.0,
  "operation": 0,
  "slot": "any",
  "levels": 1
}
```

| Clé         | Requis | Valeur                                                                  | Défaut            | Ce que ça fait                                                                                                                                              |
| ----------- | ------ | ----------------------------------------------------------------------- | ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`      | oui    | nom d'objet, ou `id:meta`                                               |                   | La gemme, qui va dans la case droite de l'enclume                                                                                                           |
| `name`      | non    | texte, ou une clé de langue                                             | le nom de l'objet | Ce que l'infobulle affiche une fois la gemme dans une châsse. Sans valeur, l'infobulle affiche le nom d'affichage de l'objet gemme dans la langue du joueur |
| `attribute` | oui    | nom d'attribut                                                          |                   | Ce que la gemme change                                                                                                                                      |
| `amount`    | non    | nombre                                                                  | `0`               | Ce qu'elle ajoute                                                                                                                                           |
| `operation` | non    | `0`, `1` ou `2`                                                         | `0`               | Comme pour un affixe                                                                                                                                        |
| `slot`      | non    | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn` ou `any` | `any`             | Comme pour un affixe, `worn` compris                                                                                                                        |
| `levels`    | non    | entier                                                                  | `1`               | Les niveaux d'expérience que coûte la pose de la gemme, 1 au minimum et toujours sous le seuil de trop cher de l'enclume                                    |

## Table d'enchantement

*artisanat, butin et commerce*

`<namespace>/enchanting/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers s'additionnent. Un fichier qui contient `enchantment` façonne un enchantement, un fichier qui contient `match` un objet, et tout autre fichier règle la table dans son ensemble. Une clé absente garde la façon vanilla, si bien qu'un fichier avec seulement `enchantment` ou `match` ne change rien. Le réglage `enchanting` de la catégorie `data` de la configuration désactive tout le dossier.

### Chaque enchantement

```json
{
  "enchantment": "minecraft:sharpness",
  "weight": 30,
  "minLevel": 2,
  "maxLevel": 4
}
```

| Clé           | Requis | Valeur             | Défaut  | Rôle                                                                                                                                               |
| ------------- | ------ | ------------------ | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantment` | oui    | nom d'enchantement |         | L'enchantement visé par le fichier                                                                                                                 |
| `off`         | non    | booléen            | `false` | `true` : la table ne le propose jamais ; le butin, le commerce et les enclumes le peuvent toujours. `false` : la table le propose comme d'habitude |
| `weight`      | non    | entier, 1 ou plus  | le sien | La fréquence à laquelle il sort face aux autres ; en vanilla, cela va de 1 pour les plus rares à 10                                                |
| `minLevel`    | non    | entier, 1 ou plus  | le sien | Le niveau le plus bas que propose la table                                                                                                         |
| `maxLevel`    | non    | entier, 1 ou plus  | le sien | Le niveau le plus haut que propose la table, qui peut dépasser le maximum propre à l'enchantement                                                  |
| `requires`    | non    | liste de chaînes   | aucun   | Identifiants de mods, espaces de noms de pack ou options `config:` qui doivent tous être présents, sinon le fichier est ignoré                     |

### Chaque objet

```json
{
  "match": "minecraft:shears",
  "enchantable": true,
  "enchantability": 10,
  "enchantments": ["minecraft:efficiency", "minecraft:unbreaking"]
}
```

| Clé              | Requis | Valeur                                                          | Défaut                    | Rôle                                                                                                                                                                                   |
| ---------------- | ------ | --------------------------------------------------------------- | ------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`          | oui    | nom d'objet, `#` et un nom du dictionnaire des minerais, ou `*` |                           | L'objet posé sur la table. Un nom d'objet l'emporte sur un nom du dictionnaire et celui-ci sur `*` ; entre deux du même genre, le dernier fichier chargé l'emporte                     |
| `enchantable`    | non    | booléen                                                         | vanilla                   | `true` laisse la table accepter un objet que vanilla refuse, et `false` refuse un objet qu'elle accepterait                                                                            |
| `enchantability` | non    | entier, 1 ou plus                                               | celle de l'objet          | À quel point il prend bien les enchantements : plus c'est haut, plus les tirages sont forts et nombreux. En vanilla, cela va de 1 à 25 ; les outils en diamant ont 10 et ceux en or 22 |
| `enchantments`   | non    | liste de noms d'enchantement                                    | ce qui convient à l'objet | Les seuls enchantements que la table peut tirer pour lui, qu'ils lui conviennent autrement ou non                                                                                      |
| `requires`       | non    | liste de chaînes                                                | aucun                     | Identifiants de mods, espaces de noms de pack ou options `config:` qui doivent tous être présents, sinon le fichier est ignoré                                                         |

Un objet rendu enchantable qui n'a pas d'enchantabilité propre a aussi besoin de `enchantability`, sinon rien n'est jamais tiré pour lui.

### La table entière

```json
{
  "enchantLevels": [5, 15, 30],
  "enchantCosts": [1, 2, 3],
  "lapisCosts": [1, 2, 3],
  "shelfCap": 20,
  "shelfPower": 1.5,
  "advancement": "mypack:enchanter_rite",
  "keepLapis": true
}
```

| Clé                                                                         | Requis | Valeur                               | Défaut       | Rôle                                                                                                                                                                                                                                                                                                                                                            |
| --------------------------------------------------------------------------- | ------ | ------------------------------------ | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantLevels`                                                             | non    | liste de 3 entiers, chacun 1 ou plus | tiré au sort | Le niveau que demande chaque emplacement, de haut en bas, à la place de celui tiré au sort ; ses enchantements sont aussi tirés à ce niveau                                                                                                                                                                                                                     |
| `enchantCosts`                                                              | non    | liste de 3 entiers, chacun 0 ou plus | `[1, 2, 3]`  | Les niveaux que prend chaque emplacement une fois choisi                                                                                                                                                                                                                                                                                                        |
| `lapisCosts`                                                                | non    | liste de 3 entiers, chacun 1 ou plus | `[1, 2, 3]`  | Le lapis-lazuli que prend chaque emplacement une fois choisi, qui doit se trouver dans la table                                                                                                                                                                                                                                                                 |
| `shelfCap`                                                                  | non    | entier, 0 ou plus                    | `15`         | Combien de bibliothèques comptent au plus                                                                                                                                                                                                                                                                                                                       |
| `shelfPower`                                                                | non    | nombre de 0 à 16                     | `1`          | Ce que compte chaque bibliothèque, arrondi sur l'ensemble                                                                                                                                                                                                                                                                                                       |
| `keepLapis`                                                                 | non    | booléen                              | `false`      | `true` fait que le lapis-lazuli posé dans la table y reste quand l'écran se ferme, s'affiche au joueur suivant qui l'ouvre et tombe quand la table est cassée. Un second joueur qui ouvre la table alors qu'un autre l'a ouverte trouve l'emplacement vide. `false` : la table ne le garde pas, et le lapis-lazuli revient au joueur à la fermeture de l'écran. |
| `advancement`                                                               | non    | `namespace:path`                     | aucun        | Un progrès que le joueur doit avoir pour utiliser la table du tout. Non rempli, le clic d'enchantement ne fait rien                                                                                                                                                                                                                                             |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | non    | comme les clés `needs` d'un objet    | aucun        | Les clés de statut, identiques aux `needs` d'un objet. Non rempli, le clic d'enchantement ne fait rien                                                                                                                                                                                                                                                          |
| `requires`                                                                  | non    | liste de chaînes                     | aucun        | Identifiants de mods, espaces de noms de pack ou options `config:` qui doivent tous être présents, sinon le fichier est ignoré                                                                                                                                                                                                                                  |

Avec Quark's Matrix Enchanting à `true`, la table de Quark garde son lapis et `keepLapis` n'est pas pris en compte.

L'écran affiche toujours le un, deux et trois de vanilla à côté des emplacements et dans leurs infobulles ; ce que la table vérifie et prend suit le fichier.

## Sommeil

`<namespace>/sleeping/*.json` règle le fonctionnement des lits et du passage de la nuit sur tout le serveur. Le nom du fichier est celui du pack ; plusieurs fichiers se cumulent, une clé définie par un fichier ultérieur l'emporte, et une clé omise garde le comportement de vanilla.

```json
{
  "bedSetsSpawn": false,
  "bedSpawnByDay": true,
  "sleepShare": 50,
  "sleepLeavesOutBelow": 54,
  "sleepSays": "rdpl.sleep.asleep",
  "wakeSays": "rdpl.sleep.awake",
  "morningSays": "rdpl.sleep.morning",
  "sleepSaysIn": "chat"
}
```

| Clé                   | Requis | Valeur                 | Défaut  | Ce qu'il fait                                                                                                                                                                                                                                                                      |
| --------------------- | ------ | ---------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bedSetsSpawn`        | non    | booléen                | `true`  | `true` : dormir dans un lit déplace le point d'apparition. `false` : dormir dans un lit ne déplace plus un point d'apparition que le joueur a déjà ; l'écran du lit reçoit à la place un bouton Définir l'apparition. Un joueur sans point d'apparition valide a quand même le lit |
| `bedSpawnByDay`       | non    | booléen                | `false` | `true` : utiliser un lit de jour fixe le point d'apparition là, sauf si le joueur s'accroupit. `false` : un lit utilisé de jour ne fixe pas le point d'apparition. Lu seulement quand `bedSetsSpawn` vaut `false`                                                                  |
| `sleepShare`          | non    | entier de 0 à 100      | `100`   | Pourcentage des joueurs comptés qui doivent dormir pour passer la nuit ; `0` signifie qu'un seul dormeur suffit                                                                                                                                                                    |
| `sleepLeavesOutBelow` | non    | entier (Y)             | aucun   | Les joueurs éveillés qui se tiennent sous ce Y sont exclus du décompte                                                                                                                                                                                                             |
| `sleepSays`           | non    | clé de langue ou texte | aucun   | Ligne envoyée aux joueurs de cette dimension quand quelqu'un s'endort                                                                                                                                                                                                              |
| `wakeSays`            | non    | clé de langue ou texte | aucun   | Ligne quand quelqu'un sort du lit alors que la nuit n'est pas finie                                                                                                                                                                                                                |
| `morningSays`         | non    | clé de langue ou texte | aucun   | Ligne quand le sommeil fait passer la nuit                                                                                                                                                                                                                                         |
| `sleepSaysIn`         | non    | `chat` ou `bar`        | `chat`  | Où s'affichent les trois lignes : dans le chat ou dans la barre d'action                                                                                                                                                                                                           |

Les lignes prennent `%1$s` le nom du joueur, `%2$s` les joueurs endormis, `%3$s` les joueurs comptés et `%4$s` les joueurs exclus ; la ligne du matin nomme l'un des derniers joueurs endormis. Une valeur est l'une des clés prêtes de RDPL (`rdpl.sleep.asleep`, `rdpl.sleep.awake`, `rdpl.sleep.morning`), une clé du fichier de langue du pack, ou du texte brut, affiché tel quel.

Avec `bedSetsSpawn` à `false`, l'écran du lit affiche le bouton Définir l'apparition quand le lit n'est pas le point d'apparition du joueur, une ligne bleue quand il l'est, une ligne rouge quand le joueur n'a pas encore de point d'apparition et que ce lit le deviendra, et une ligne verte une fois que le bouton l'a déplacé. Un point d'apparition défini avec `/spawnpoint` compte comme un point que le joueur possède. Avec `bedSpawnByDay`, une ligne du chat indique que le point d'apparition a été défini. Un joueur sans RDPL côté client n'a pas de bouton, et le point d'apparition reste où il était.

Un `rules.sleep` à `false` dans un environnement empêche une dimension de dormir du tout ([Environnements](06-the-world-1.md#environnements)).

## Butins des blocs

*artisanat, butin et commerce*

`<namespace>/block_drops/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent.

Les blocs vanilla de 1.12 n'ont pas de tables de butin : un pack pouvait donc ajouter à ce que ses propres blocs lâchent, mais pas toucher à la pierre, à un minerai ou au bloc d'un autre mod. Ceci le permet : une règle désigne un bloc et ce que lâche un joueur qui le récolte, en plus des butins habituels ou à leur place.

```json
{
  "block": "minecraft:stone",
  "meta": 0,
  "replace": false,
  "advancement": "mypack:deep_miner",
  "luckAtLeast": 1,
  "drops": [
    { "item": "minecraft:diamond", "count": "1-2", "chance": 0.05, "fortune": 1, "silkTouch": "never" },
    { "item": "minecraft:emerald", "silkTouch": "only" },
    { "experience": "2-4", "chance": 0.5 }
  ]
}
```

Une règle peut lancer un script à la place de ses butins, ou à côté. Celle-ci lance un fichier de script avec un argument et un include partagé, et ne lâche rien par elle-même :

```json
{
  "block": "minecraft:stone",
  "scriptFile": "scripts/deep_stone.js",
  "args": { "tier": 2 },
  "include": ["scripts/common.js"]
}
```

| Clé                                                                                                     | Requis              | Valeur                                          | Défaut  | Rôle                                                                                                                                                                                                                                                                    |
| ------------------------------------------------------------------------------------------------------- | ------------------- | ----------------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | non                 | liste de chaînes                                | aucun   | Identifiants de mods, espaces de noms de pack ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                                                               |
| `block`                                                                                                 | oui                 | id de bloc                                      |         | Le bloc surveillé par la règle                                                                                                                                                                                                                                          |
| `meta`                                                                                                  | non                 | entier                                          | `-1`    | Uniquement cette métadonnée du bloc ; `-1` désigne tous les états                                                                                                                                                                                                       |
| `replace`                                                                                               | non                 | booléen                                         | `false` | Indique si les butins habituels sont écartés avant que ceux-ci soient tirés. `true` : ils le sont. `false` : ils sont gardés                                                                                                                                            |
| `advancement`                                                                                           | non                 | `namespace:path`                                | aucun   | La règle ne compte que pour un joueur ayant ce progrès, si bien que le même bloc peut lâcher une chose avant et une autre après                                                                                                                                         |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | non                 | comme dans un verrou de recette                 | aucun   | Le statut que le joueur qui casse le bloc doit avoir, vérifié comme pour un verrou de recette. Une casse sans joueur n'en rencontre jamais                                                                                                                              |
| `luckAtLeast`, `luckAtMost`                                                                             | non                 | flottant                                        | aucun   | L'attribut Chance (Luck) du joueur qui casse le bloc doit être au moins, ou au plus, cette valeur. Une casse sans joueur n'en rencontre jamais                                                                                                                          |
| `once`                                                                                                  | non                 | objet                                           | aucun   | Fait que la règle ne se déclenche qu'une fois par joueur. `per` doit valoir `player` et `grant` l'identifiant d'un progrès. La règle s'applique à un joueur qui n'a pas encore ce progrès, et le progrès lui est accordé dès que la règle a été exécutée. Voir plus bas |
| `runs`                                                                                                  | non                 | id de fonction                                  | aucun   | Une fonction lancée à chaque fois que la règle s'applique, en tant que le joueur qui a cassé le bloc, ou à l'emplacement du bloc quand aucun joueur ne l'a cassé. Une fonction qu'aucun pack ne fournit est journalisée                                                 |
| `where`                                                                                                 | non                 | objet                                           | aucun   | `dimensions`, `environments`, `seasons`, `biomes` et `structures`, vérifiés au niveau du bloc. Absent, cela signifie partout                                                                                                                                            |
| `when`                                                                                                  | non                 | objet                                           | aucun   | Juge le bris avec les mêmes clés que le `when` d'une carte. Absent, aucune vérification n'a lieu                                                                                                                                                                        |
| `script`                                                                                                | non                 | texte                                           | aucun   | Texte de script en ligne à la place de `scriptFile`, jamais les deux. Il voit `pos`, la position du bloc, avec `drops` et `state` à côté. Renvoyer `"cancel"` efface les butins                                                                                         |
| `scriptFile`                                                                                            | non                 | `scripts/<name>.js`                             | aucun   | Un fichier de script exécuté comme `script`, à la place de celui-ci                                                                                                                                                                                                     |
| `args`                                                                                                  | non                 | objet                                           | aucun   | Les valeurs que le script lit comme `args`. Une valeur qui n'est pas un objet est journalisée et ignorée                                                                                                                                                                |
| `include`                                                                                               | non                 | `scripts/<name>.js` ou une liste de ces chemins | aucun   | Fichiers de script exécutés d'abord, dans la même portée que le script                                                                                                                                                                                                  |
| `drops`                                                                                                 | non, avec un script | liste de butins                                 |         | Chacun est tiré indépendamment quand un joueur casse le bloc                                                                                                                                                                                                            |

Chaque butin :

| Clé          | Requis                      | Valeur                      | Défaut   | Rôle                                                                                                                                                                  |
| ------------ | --------------------------- | --------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`       | oui, sauf avec `experience` | id d'objet                  |          | Ce qui est lâché, avec une métadonnée comme `minecraft:dye:4`                                                                                                         |
| `experience` | non                         | nombre ou `bas-haut`        |          | À la place d'un objet, cette quantité d'expérience sous forme d'orbes, tirée uniformément dans l'intervalle. `chance` et `silkTouch` s'appliquent comme pour un objet |
| `count`      | non                         | nombre ou `bas-haut`        | `1`      | La quantité, tirée uniformément dans l'intervalle                                                                                                                     |
| `chance`     | non                         | flottant                    | `1.0`    | La probabilité que le butin ait lieu, `0.05` valant un bloc cassé sur vingt                                                                                           |
| `fortune`    | non                         | entier                      | `0`      | Jusqu'à ce nombre d'exemplaires supplémentaires par niveau de Fortune sur l'outil                                                                                     |
| `silkTouch`  | non                         | `either`, `only` ou `never` | `either` | Indique si le butin exige un outil avec Toucher de soie, le refuse, ou y est indifférent                                                                              |

Les règles ne voient que la récolte d'un joueur ; les explosions, les pistons et la destruction par les mobs ne tirent rien. Plusieurs règles pour un même bloc s'appliquent toutes, un `replace` sur l'une d'elles effaçant d'abord les butins habituels.

Un `when` accepte aussi un membre `script`. Une règle avec un script et sans butins est valide. Le script s'exécute après la fonction `runs`, et un script qui renvoie `"cancel"` efface les butins de cette casse. Tout le contrat de script se trouve dans [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition).

**Tag dans `block`.** Écrivez un nom du dictionnaire des minerais précédé d'un `#`, comme `"#oreIron"`, et la règle s'applique à chaque bloc qui a un objet sous ce nom dans le dictionnaire. Un nom avec deux-points, comme `"#forge:ores/iron"`, est transformé en nom du dictionnaire des minerais là où il existe. Un nom qui n'existe pas sur cette version, ou qui n'a aucun membre, est journalisé et le fichier est ignoré. `meta` s'applique toujours aux blocs qui correspondent. Les membres sont calculés la première fois que la règle en a besoin, puis de nouveau après un rechargement.

**Une fois par joueur.** `once` remet une récompense une seule fois à chaque joueur, en utilisant un progrès pour retenir qui l'a reçue. `per` (qui doit valoir `player`) et `grant` sont tous deux obligatoires, et le fichier est ignoré avec une ligne de journal si l'un des deux manque ou si `once` n'est pas un objet. La règle ne compte que pour un vrai joueur sur un serveur, jamais pour une explosion, une machine ou un faux joueur, et seulement tant que ce joueur n'a pas le progrès `grant`. Une fois que la règle a lâché ses objets et lancé sa fonction, le joueur reçoit le progrès, si bien que la casse suivante ne fait rien. Si aucun pack ne fournit le progrès, le journal indique que la règle est ignorée, et elle ne s'applique jamais. `once` peut se combiner avec `advancement`, qui doit lui aussi être vrai.

```json
{
  "block": "minecraft:dirt",
  "replace": true,
  "once": { "per": "player", "grant": "mypack:first_dirt" },
  "runs": "mypack:first_dirt",
  "drops": [ { "item": "minecraft:diamond" } ]
}
```

## Récolte par clic droit

*artisanat, butin et commerce*

`<namespace>/harvests/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent.

Un clic droit sur une culture mûre ne fait normalement rien. Un fichier ici fait récolter les cultures nommées quand un joueur leur fait un clic droit à maturité : la culture lâche ses drops habituels et est replantée sur place à l'âge 0, si bien qu'un clic fait le travail de la casser et de planter une graine. Sans fichier, rien ne change, et un pack qui veut laisser le choix au joueur met une entrée `config:` dans `requires`, comme décrit dans Options de pack.

```json
{
  "requires": ["config:enableRightClickHarvest"],
  "crops": ["minecraft:wheat", "minecraft:carrots", "minecraft:potatoes", "minecraft:beetroots", "minecraft:nether_wart"],
  "replant": true,
  "age": 7,
  "advancement": "mypack:farmer"
}
```

| Clé                                                                                                     | Requis | Valeur                          | Défaut                                | Rôle                                                                                                                                        |
| ------------------------------------------------------------------------------------------------------- | ------ | ------------------------------- | ------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `crops`                                                                                                 | oui    | liste d'id de blocs             |                                       | Les blocs de culture récoltés par clic droit, vanilla ou d'un pack. Un bloc que rien n'enregistre est ignoré avec une ligne dans le journal |
| `age`                                                                                                   | non    | int                             | le plus grand `age` que le bloc admet | L'âge à partir duquel une culture est mûre, pour toutes les cultures du fichier                                                             |
| `replant`                                                                                               | non    | boolean                         | `true`                                | Si la culture retourne à l'âge 0 sur place (`true`), ou disparaît une fois ses drops sortis (`false`)                                       |
| `advancement`                                                                                           | non    | texte                           | aucun                                 | Un progrès que le joueur doit avoir pour que ce fichier fonctionne pour lui. Sans lui, le fichier s'applique à tous                         |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | non    | comme dans un verrou de recette | aucun                                 | Le statut qu'un joueur doit avoir pour que ce fichier fonctionne pour lui, vérifié comme pour un verrou de recette                          |
| `requires`                                                                                              | non    | liste de chaînes                | aucun                                 | Ids de mod, espaces de noms de pack ou options `config:` qui doivent être présents, comme pour toute définition                             |

Tout bloc avec une propriété entière `age` peut être nommé. Une culture non mûre, un joueur accroupi, un spectateur et un joueur qui n'a pas le progrès `advancement` ou le statut requis restent au clic droit habituel. La récolte demande d'abord l'événement de cassure de bloc, si bien que les claims, zones et scripts peuvent la refuser, et elle compte la statistique de bloc cassé et coûte l'épuisement de la casse d'un bloc. Les drops sont ceux que donnerait la casse de la culture, avec la Fortune de l'outil tenu et toutes les règles de Butins des blocs appliquées, et la replantation retire une graine de la culture de ces drops si le joueur en possède une. La tâche `harvestFarmland` du villageois est distincte et inchangée.

## Minage de filons

*artisanat, butin et commerce*

`<namespace>/veins/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent.

Casser un minerai à la pioche ne casse normalement que ce seul bloc. Un fichier ici nomme un groupe de blocs et les outils qui le minent d'un seul coup : quand un joueur en survie casse un bloc du groupe avec l'un de ces outils en main principale, les blocs de même nature qui le touchent sont cassés aussi, les plus proches d'abord, jusqu'à une limite. Sans fichier, rien ne change, et un pack qui veut laisser le choix au joueur met une entrée `config:` dans `requires`, comme décrit dans Options de pack.

```json
{
  "requires": [],
  "blocks": ["minecraft:coal_ore", { "block": "minecraft:log", "meta": 0 }],
  "tools": ["minecraft:iron_pickaxe", "minecraft:diamond_pickaxe"],
  "limit": 16,
  "hunger": 0.5,
  "advancement": "mypack:found_ore"
}
```

| Clé                                                                                                     | Requis | Valeur                                                                                                         | Défaut | Rôle                                                                                                                                                                 |
| ------------------------------------------------------------------------------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`                                                                                                | oui    | liste d'id de blocs, avec `meta` (1.12.2) ou `properties` (1.20.1 et suivantes) comme dans un groupe de dureté |        | Le groupe. Seuls des blocs de même nature forment un filon, jamais deux blocs différents du groupe                                                                   |
| `tools`                                                                                                 | oui    | liste d'id d'objets, `modid:item:meta` en 1.12.2                                                               |        | Tenu en main principale quand le premier bloc se casse. Un objet qui n'existe pas est ignoré avec une ligne dans le journal                                          |
| `limit`                                                                                                 | non    | int, de 1 à 256                                                                                                | `16`   | Nombre maximal de blocs cassés en plus du premier                                                                                                                    |
| `hunger`                                                                                                | non    | float, 0 ou plus                                                                                               | `0.1`  | Points de faim par bloc supplémentaire. 1 point vaut 4 d'épuisement. Le premier bloc coûte le montant habituel de vanilla                                            |
| `advancement`                                                                                           | non    | texte                                                                                                          | aucun  | Un progrès que le joueur doit avoir pour que le groupe s'applique à lui. Sans lui, le groupe vaut pour tous                                                          |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | non    | comme dans un verrou de recette                                                                                | aucun  | Le statut qu'un joueur doit avoir pour que ce groupe fonctionne pour lui, vérifié comme pour un verrou de recette. Un faux joueur n'active jamais le minage de filon |
| `requires`                                                                                              | non    | liste de chaînes                                                                                               | aucun  | Ids de mod, espaces de noms de pack ou options `config:` qui doivent être présents, comme pour toute définition                                                      |

Se toucher veut dire partager une face, une arête ou un coin, si bien qu'un bloc a 26 voisins. En survie seulement : les joueurs en créatif et les spectateurs cassent un seul bloc comme d'habitude. Cela s'arrête quand l'outil se brise ou que la barre de faim du joueur tombe à 0. Chaque bloc supplémentaire donne ses drops habituels, avec la Fortune de l'outil tenu et toutes les règles de Butins des blocs, et use l'outil d'une utilisation. Cela ne s'applique pas à un bloc qu'un groupe de dureté conserve. Ce sont des données de pack côté serveur seulement, sans rien à prévoir côté client. Un fichier sans blocs ni outils valides est ignoré avec une ligne d'erreur.

## Colonnes qui tombent

*artisanat, butin et commerce*

`<namespace>/columns/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent.

Quand un joueur casse un bloc, la suite de blocs qui tombent listés juste au-dessus de lui casse aussi, jusqu'à une limite. Chaque bloc déclenche son propre événement de cassure, donc les protections peuvent l'arrêter, et la colonne ne subit aucune usure d'outil et ne tient compte ni de la Fortune, ni du Toucher de soie, ni de la fonte, ni de la faim, quoi que le joueur tienne en main.

```json
{
  "blocks": ["minecraft:gravel", {"block": "minecraft:sand", "meta": 0}],
  "limit": 256,
  "includeSelf": false,
  "unlessSneaking": false,
  "alternate": {"item": "minecraft:flint", "chance": 0.1},
  "dropRules": true,
  "advancement": "mypack:found_gravel"
}
```

| Clé                                                                                                     | Requis | Valeur                                                                                                         | Défaut  | Rôle                                                                                                                                                                                                    |
| ------------------------------------------------------------------------------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | non    | liste de chaînes                                                                                               | aucun   | Ids de mods qui doivent être chargés, comme ailleurs.                                                                                                                                                   |
| `blocks`                                                                                                | oui    | liste d'id de blocs, avec `meta` (1.12.2) ou `properties` (1.20.1 et suivantes) comme dans un groupe de dureté |         | Correspondances de blocs, dans la même forme que `blocks` du minage de filons.                                                                                                                          |
| `limit`                                                                                                 | non    | int, de 1 à 256                                                                                                | `256`   | Nombre maximal de blocs retirés au-dessus du bloc cassé.                                                                                                                                                |
| `includeSelf`                                                                                           | non    | bool                                                                                                           | `false` | `true` : casser un bloc listé retire aussi les blocs listés au-dessus de lui. `false` : il ne retire que le bloc cassé.                                                                                 |
| `unlessSneaking`                                                                                        | non    | bool                                                                                                           | `false` | `true` : un joueur accroupi ne casse que ce seul bloc. `false` : être accroupi ne change rien.                                                                                                          |
| `alternate`                                                                                             | non    | objet avec `item` et `chance` (0 à 1)                                                                          | aucun   | Chaque bloc de la colonne donne `item` à un jet réussi, ou son propre objet de bloc en cas d'échec. Sans lui, chaque bloc donne ses drops normaux à Fortune 0.                                          |
| `dropRules`                                                                                             | non    | bool                                                                                                           | `false` | Avec `true`, les drops de chaque bloc de colonne passent par toutes les règles de la section Drops de blocs, comme une récolte de culture. Avec `false`, ces règles ne voient pas les drops de colonne. |
| `advancement`                                                                                           | non    | texte                                                                                                          | aucun   | Un progrès que le joueur doit avoir pour que ce fichier fonctionne pour lui. Sans lui, le fichier s'applique à tous.                                                                                    |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | non    | comme dans un verrou de recette                                                                                | aucun   | Le statut qu'un joueur doit avoir pour que ce fichier fonctionne pour lui, vérifié comme pour un verrou de recette.                                                                                     |

Les faux joueurs ne la déclenchent jamais, et les joueurs en créatif ne reçoivent aucun drop. Les fichiers se cumulent ; le premier fichier dont les blocs contiennent le bloc au-dessus du bloc cassé est utilisé. Au chargement, le journal affiche `Loaded N falling column group(s)`, et un fichier qui nomme un bloc non enregistré ou un `alternate` invalide signale une erreur.

## Dégradation des feuilles

*artisanat, butin et commerce*

`<namespace>/leaf_decay/*.json`

Le nom du fichier est libre, seul le dossier est lu, un fichier contient une règle, et plusieurs fichiers se cumulent.

Quand on retire une bûche ou un autre bloc qui soutient des feuilles, les feuilles couvertes dans un rayon de 4 blocs sont marquées pour se dégrader, et un tick de dégradation est programmé après un délai aléatoire entre `minTicks` et `maxTicks`, au lieu d'attendre les ticks aléatoires de vanilla. C'est ensuite la dégradation de vanilla elle-même qui décide si chaque feuille tombe vraiment : les feuilles encore reliées à une bûche restent, et les feuilles posées par un joueur ne sont jamais touchées.

```json
{
  "blocks": ["minecraft:leaves", "minecraft:leaves2"],
  "tag": ["#treeLeaves"],
  "except": {"blocks": [{"block": "minecraft:leaves2", "meta": 1}]},
  "dimensions": ["overworld"],
  "minTicks": 10,
  "maxTicks": 60
}
```

| Clé          | Requis       | Valeur                                                                                                         | Défaut                | Rôle                                                                                                                                                    |
| ------------ | ------------ | -------------------------------------------------------------------------------------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | non          | liste de chaînes                                                                                               | aucun                 | Ids de mods qui doivent être chargés, comme ailleurs.                                                                                                   |
| `blocks`     | un des trois | liste d'id de blocs, avec `meta` (1.12.2) ou `properties` (1.20.1 et suivantes) comme dans un groupe de dureté |                       | Blocs de feuilles couverts par la règle, dans la même forme que `blocks` des colonnes qui tombent.                                                      |
| `tag`        | un des trois | liste de chaînes                                                                                               |                       | Noms du dictionnaire des minerais précédés de `#`, comme `#treeLeaves`. Un id de bloc est aussi accepté. Les noms sont lus à leur première utilisation. |
| `all`        | un des trois | bool                                                                                                           | `false`               | `true` : tout bloc de feuilles qui peut se dégrader est couvert. `false` : ils ne sont pas couverts.                                                    |
| `except`     | non          | objet avec `blocks` et `tag`                                                                                   | aucun                 | Feuilles que la règle ne couvre pas même si les clés ci-dessus les nomment, dans les mêmes formes.                                                      |
| `dimensions` | non          | liste d'identifiants ou de noms de dimensions                                                                  | toutes les dimensions | Les dimensions où la règle s'applique, par identifiant ou par nom, comme `-1` ou `the_nether`.                                                          |
| `minTicks`   | non          | int, de 1 à 1200                                                                                               | `10`                  | Délai le plus court avant le tick de dégradation d'une feuille.                                                                                         |
| `maxTicks`   | non          | int, de 1 à 1200                                                                                               | `60`                  | Délai le plus long. Il ne doit pas être inférieur à `minTicks`.                                                                                         |

Une règle a besoin d'au moins une des clés `blocks`, `tag` ou `all` ; un fichier sans aucune est ignoré avec une ligne d'erreur, tout comme celui dont `maxTicks` est inférieur à `minTicks`. La première règle, dans l'ordre des fichiers, qui couvre la feuille et la dimension sans l'exclure fixe le délai. Seules les feuilles que vanilla laisse se dégrader sont couvertes, et seulement dans des chunks chargés. Un bloc de feuilles de mod qui redéfinit `updateTick` reçoit un tick de plus par déclenchement, et les feuilles de Dynamic Trees ne sont jamais touchées, même si un fichier les liste. Ce sont des données de pack serveur qui ne demandent rien au client ; sans fichier, aucun travail en plus et les feuilles se comportent comme aujourd'hui. Au chargement, le journal affiche `Loaded N leaf decay rule(s)`, et un fichier qui ne nomme ni bloc enregistré ni étiquette affiche `Leaf decay <key> names no registered blocks, ignoring it`.

## Règles de croissance des arbres

*artisanat, butin et commerce*

`<namespace>/tree_growth/*.json`

Une règle donne des arbres en croissance aux pousses qui ne sont pas les vôtres : celles de vanilla ou d'un autre mod. Elle a les mêmes clés de croissance que le bloc `sapling` de [Pousses](03-blocks-and-items-1.md#pousses), et n'enregistre rien. Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent.

```json
{
  "saplings": ["minecraft:sapling:0", { "block": "minecraft:sapling", "meta": 2 }, "#treeSapling"],
  "chance": 0.2,
  "light": 9,
  "trees": [
    { "vanilla": "minecraft:sapling:2", "weight": 2 },
    { "own": true }
  ],
  "growBy": "chance",
  "bonemeal": "step"
}
```

| Clé                                      | Requis | Valeur                     | Défaut                                   | Rôle                                                                                                                                                                                                                                                                                                                                                                         |
| ---------------------------------------- | ------ | -------------------------- | ---------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `saplings`                               | oui    | une cible ou une liste     |                                          | Les états de pousse que la règle prend. Une cible est `"minecraft:sapling:0"` (bloc, puis meta), `{ "block": "minecraft:sapling", "meta": 2 }`, ou `"#treeSapling"`, un nom du dictionnaire des minerais reconnu par l'objet du bloc et sa méta lâchée. Quand deux règles correspondent à un même état, la première chargée l'emporte et l'autre journalise un avertissement |
| `chance`                                 | non    | nombre de `0` à `1`        | aucun : le tick aléatoire du bloc décide | Chance qu'un tick aléatoire ou de croissance compte, `0.2` pour une sur cinq. Quand elle est donnée, RDPL décide du tick aléatoire de la pousse au lieu du bloc                                                                                                                                                                                                              |
| `light`                                  | non    | entier, comme dans Pousses | aucun : le tick aléatoire du bloc décide | Quand elle est donnée, RDPL décide du tick aléatoire de la pousse au lieu du bloc                                                                                                                                                                                                                                                                                            |
| toute autre clé de croissance de Pousses | non    | comme dans Pousses         | comme dans Pousses                       | `trees`, `steps`, `blocked`, `growBy`, `stepTicks`, `catchUp`, `catchUpLimit`, `bonemeal`, `bonemealTicks`, `bonemealChecks`, `biomes`, `needsSky`, `needsWater` et `waterRange` fonctionnent de la même façon ici                                                                                                                                                           |

Sans `trees`, une règle ne change que ce que ses autres clés changent. Une règle sans autre clé que `saplings` journalise un avertissement et ne fait rien.

Une règle ne lit jamais `stages`, `soil`, `log`, `leaves`, `height`, `structure` ni `structures` : l'étape propre au bloc, son test de survie et son propre arbre décident de cela. Une règle qui nomme l'un de vos blocs `sapling` RDPL est ignorée avec un avertissement, parce que le JSON de ce bloc est sa règle. Un bloc correspondant sur lequel on ne peut pas utiliser de poudre d'os et qui ne reçoit aucun tick aléatoire est ignoré avec un avertissement, car RDPL n'a aucun moyen de le faire pousser.

Les pousses de Dynamic Trees restent toujours à Dynamic Trees. Une règle qui en nomme une est ignorée et le journal le dit.

La croissance par chance et par tick aléatoire demande un randomTickSpeed supérieur à 0 ; à 0, rien de ce genre ne pousse. Une pousse que la génération du monde ou une structure a placée sous une règle `time` ne démarre qu'à partir d'un tick aléatoire, donc à randomTickSpeed 0 elle attend, alors qu'une pousse posée par un joueur pousse.

## Propagation des fleurs

*artisanat, butin et commerce*

`<namespace>/flower_spreads/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent.

La poudre d'os sur l'herbe fait pousser de l'herbe haute et les fleurs propres au biome. Un fichier ici ajoute autour du bloc des fleurs de votre choix, de n'importe quel mod, que ce soit un joueur ou un distributeur qui utilise la poudre d'os. La pousse vanilla continue de fonctionner, donc ces fleurs viennent en plus. Une fleur n'est jamais posée à un endroit où l'utilisateur de la poudre d'os ne pourrait pas la poser : un claim qui refuse leur pose, ou une zone dont la liste `places` refuse cette fleur, ignore l'emplacement. Sans fichier, rien ne change ; un pack qui veut que le choix revienne au joueur met une entrée `config:` dans `requires`, comme décrit dans Options de pack.

```json
{
  "on": ["minecraft:grass"],
  "flowers": ["minecraft:red_flower:1", {"block": "minecraft:yellow_flower"}],
  "oreDict": ["flowerCustom"],
  "everyMod": false,
  "radius": 3,
  "count": 4
}
```

| Clé        | Requis | Valeur                                                                                                         | Défaut                                                                    | Rôle                                                                                                                                                                                                            |
| ---------- | ------ | -------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | non    | liste de chaînes                                                                                               | aucun                                                                     | Ids de mods qui doivent être chargés, ou options `config:`, comme ailleurs.                                                                                                                                     |
| `on`       | non    | liste d'id de blocs, avec `meta` (1.12.2) ou `properties` (1.20.1 et suivantes) comme dans un groupe de dureté | `minecraft:grass` (1.12.2), `minecraft:grass_block` (1.20.1 et suivantes) | Blocs sur lesquels la poudre d'os est utilisée. Tout bloc que la poudre d'os peut faire pousser convient, comme une culture.                                                                                    |
| `flowers`  | non    | liste d'id de blocs, avec `meta` ou `properties`                                                               | aucun                                                                     | Fleurs à placer. Un bloc sans `meta` ni `properties` place n'importe lequel de ses états.                                                                                                                       |
| `oreDict`  | non    | liste de noms de minerai (1.12.2 seulement)                                                                    | aucun                                                                     | Chaque bloc enregistré sous ces noms de minerai est ajouté aux fleurs.                                                                                                                                          |
| `tag`      | non    | liste de tags de blocs (1.20.1 et suivantes)                                                                   | aucun                                                                     | Chaque bloc de ces tags est ajouté aux fleurs.                                                                                                                                                                  |
| `everyMod` | non    | bool                                                                                                           | `false`                                                                   | `true` : chaque fleur de chaque mod est ajoutée : sur 1.12.2 chaque bloc de fleur, sur 1.20.1 et suivantes le tag `minecraft:small_flowers` sans la rose wither. `false` : cela n'ajoute pas toutes les fleurs. |
| `radius`   | non    | int, de 1 à 8                                                                                                  | `3`                                                                       | Distance maximale du bloc, en cercle, où les fleurs peuvent se trouver.                                                                                                                                         |
| `count`    | non    | int, de 1 à 64                                                                                                 | `4`                                                                       | Nombre maximal de fleurs placées par utilisation de poudre d'os.                                                                                                                                                |

Une fleur ne va que dans l'air, à un bloc au-dessus du niveau du sol du bloc utilisé ou un bloc plus haut ou plus bas, et seulement là où cette fleur peut tenir, jamais dans le bloc juste au-dessus du bloc utilisé. La liste de fleurs est lue à chaque utilisation, donc les tags et noms de minerai que d'autres mods remplissent tard comptent quand même. Les fichiers se cumulent ; le premier fichier dont `on` contient le bloc est utilisé. Un fichier doit avoir au moins un de `flowers`, `oreDict`, `tag` ou `everyMod`. Au chargement, le journal affiche `Loaded N flower spread rule(s)`, et un fichier sans bloc `on` enregistré ou sans source de fleurs journalise une erreur et est ignoré. Sur 1.20.1 et suivantes, un fichier qui utilise `oreDict` journalise un avertissement pour utiliser `tag`. Ce sont des données serveur, et rien n'est nécessaire côté client.

## Portage

*artisanat, butin et commerce*

`<namespace>/carries/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent.

Un joueur qui s'accroupit et fait un clic droit avec la main principale vide ramasse un bloc ou un mob de la liste, et s'accroupir en faisant un clic droit sur un bloc le repose sur la face visée. Un bloc porté garde les données de son bloc-entité, et un mob porté garde toutes ses données d'entité. Le porteur avance à demi-vitesse, une ligne de la barre d'action indique ce qui est porté, et la charge est gardée dans les données du joueur à travers la reconnexion, et à travers la mort sauf si `onDeath` dit autrement. Les lignes de la barre d'action sont envoyées sous forme de texte fini, si bien qu'un client sans le mod les lit aussi.

```json
{
  "requires": ["config:enableCarrying"],
  "blocks": ["minecraft:chest", "minecraft:furnace", { "block": "mypack:crate", "meta": 2 }],
  "mobs": ["minecraft:cow", "minecraft:sheep"],
  "advancement": "mypack:strong_back",
  "onDeath": "drop",
  "includeVariants": true
}
```

| Clé                                                                                                     | Requis | Valeur                                            | Défaut  | Rôle                                                                                                                                                                                                                                                                                                          |
| ------------------------------------------------------------------------------------------------------- | ------ | ------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | non    | texte                                             | aucun   | Un progrès que le joueur doit avoir pour ramasser ce que ce fichier liste. Sans lui, le fichier s'applique à tous                                                                                                                                                                                             |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | non    | comme dans un verrou de recette                   | aucun   | Le statut qu'un joueur doit avoir pour ramasser ce que ce fichier liste, vérifié comme pour un verrou de recette. Un joueur qui ne l'a pas reçoit le message de refus habituel                                                                                                                                |
| `onDeath`                                                                                               | non    | `keep`, `drop`, `release`                         | `keep`  | Ce qui arrive à un portage quand son porteur meurt. `keep` : il reste dans les données du joueur. `drop` : un bloc tombe sous forme d'objet, un mob est relâché. `release` : un bloc est posé à l'endroit où le joueur est mort, ou tombe sous forme d'objet si cet endroit est occupé, et un mob est relâché |
| `blocks`                                                                                                | non    | liste d'ids de bloc ou d'objets de correspondance | aucun   | Les blocs qui peuvent être portés, vanilla ou d'un pack. Chaque entrée s'écrit comme une entrée `blocks` du Minage de filons : un id, `modid:block:meta` ou un objet avec `block` et `meta`. Un bloc que rien n'enregistre est ignoré avec une ligne dans le journal                                          |
| `mobs`                                                                                                  | non    | liste d'id d'entités                              | aucun   | Les mobs qui peuvent être portés, par id d'entité, vanilla ou d'un pack. Un id qu'aucun mod n'enregistre est ignoré avec une ligne de journal                                                                                                                                                                 |
| `includeVariants`                                                                                       | non    | boolean                                           | `false` | `true` : les mobs listés dans ce fichier couvrent aussi les variantes d'entités qui en dérivent. `false` : seuls les identifiants exacts sont retenus                                                                                                                                                         |
| `requires`                                                                                              | non    | liste de chaînes                                  | aucun   | Ids de mod, espaces de noms de pack ou options `config:` qui doivent être présents, comme pour toute définition                                                                                                                                                                                               |

Ids seulement, pas de tags. Les structures de deux blocs, comme les portes, les grandes plantes et les lits, ne peuvent pas être portées, ni les blocs protégés ou de dureté inférieure à 0. Les passagers d'un mob descendent quand on le ramasse, la laisse n'a pas de traitement particulier et rien n'est dessiné sur le porteur. Les données portées ne passent pas par le data fixer lors des mises à jour du jeu, et une charge dont le bloc ou le mob ne se résout plus est effacée avec une ligne d'erreur dans le journal. Un mob de pack accroupi qui a une interface de stockage est ramassé au lieu de l'ouvrir.

## Portes appariées

*artisanat, butin et commerce*

`<namespace>/paired_doors/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent.

Une porte placée à côté d'une autre, avec des gonds en miroir, bouge avec elle. Quand un joueur en utilise une, qu'un signal de redstone la change, ou qu'un mob l'ouvre ou la ferme, son partenaire s'ouvre ou se ferme à l'identique, si bien qu'une double porte se comporte comme une seule porte. Sans fichier rien ne change ; un pack qui veut que l'appariement soit un choix du joueur met une entrée `config:` dans `requires`, comme décrit sous Options de pack.

```json
{
  "requires": [],
  "blocks": ["minecraft:wooden_door", {"block": "mypack:gate_door"}],
  "all": false,
  "unlessSneaking": true,
  "mobs": false
}
```

| Clé              | Requis | Valeur                                       | Défaut  | Rôle                                                                                                                                                                                                                                                                     |
| ---------------- | ------ | -------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`       | non    | liste de chaînes                             | aucun   | Ids de mod, espaces de noms de pack ou options `config:` qui doivent être présents, comme ailleurs.                                                                                                                                                                      |
| `blocks`         | non    | liste d'ids de bloc ou d'objets avec `block` | aucun   | Les portes que cette règle couvre. N'écrire que des ids : le meta d'une porte porte son orientation et son état ouvert, pas son type, donc il ne peut pas isoler une porte. Une règle a besoin de `blocks` ou de `all`, sinon elle journalise une erreur et est ignorée. |
| `all`            | non    | booléen                                      | `false` | `true` : chaque porte de chaque mod compte, sans liste. `false` : seules les portes de la liste comptent.                                                                                                                                                                |
| `unlessSneaking` | non    | booléen                                      | `true`  | `true` : un joueur accroupi ne bouge que la porte qu'il a utilisée. `false` : être accroupi ne change rien.                                                                                                                                                              |
| `mobs`           | non    | booléen                                      | `false` | `true` : une porte changée par un mob, une commande ou du code d'un autre mod entraîne aussi son partenaire. `false` garde le comportement actuel, et le partenaire ne bouge pas.                                                                                        |

Deux portes s'apparient quand le partenaire se trouve juste à côté de la porte, a des gonds en miroir et la même orientation, est couvert par la même règle, est dans le même état d'ouverture que celui où était la porte avant le changement, et peut être ouvert à la main de la même façon. Les portes en fer s'apparient avec des portes en fer et suivent le redstone et les mobs, mais un clic à la main ne bouge jamais l'une d'elles. Un signal de redstone sur l'une des deux les bouge toutes les deux, et un partenaire que le redstone maintient alimenté n'est jamais refermé par sa paire. Tout ce qui n'est ni un clic de joueur ni du redstone compte comme un changement de mob sur 1.12.2, et le partenaire ne le suit que si `mobs` vaut vrai. Un clic ne bouge le partenaire que si le joueur peut utiliser les deux portes selon les règles de claim, et un changement de redstone ou de mob ne le bouge que si les deux portes ont le même propriétaire de claim. Un partenaire qui se tient dans une zone dont la liste `opens` refuse cette porte n'est pas bougé, quel que soit celui qui a changé la première porte. Un partenaire qui bouge en premier déclenche l'événement de script `block_interact` pour sa position, et un script qui l'annule garde le partenaire tel qu'il est. Les faux joueurs ne bougent jamais une paire, et les trappes et les portillons ne sont pas inclus. Un chargement consigne `Loaded N paired door rule(s)`, et un fichier qui nomme un bloc non enregistré consigne une ligne d'erreur et est ignoré. Il n'y a pas de clé `tag` sur 1.12.2 ; les tags commencent en 1.20.1.

## Comportements de distributeur

*artisanat, butin et commerce*

`<namespace>/dispenser_behaviors/*.json`

Le nom du fichier n'apparaît que dans le journal et rien d'autre ne le lit, donc plusieurs fichiers s'empilent.

Décide ce que fait un distributeur avec un objet. Un fichier contient un objet ou une liste d'objets, un par objet.

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:sapling:1" },
  { "item": ["mypack:dust", "#dustIron"], "action": "none", "requires": ["mypack"] },
  { "food": true, "when": { "dimensionIs": "overworld" }, "scriptFile": "scripts/feed.js" }
]
```

| Clé                                       | Type             | Défaut                   | Ce qu'elle fait                                                                                                                                                                                                                                                                                                                                       |
| ----------------------------------------- | ---------------- | ------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | id d'objet       | aucun                    | L'objet que gère le distributeur. Chaque valeur est `namespace:name` (toutes les metas), `namespace:name:meta` ou `#` suivi d'un nom du dictionnaire de minerais. `*` n'est pas accepté. Un objet inconnu écrit une ligne dans le journal qui nomme le fichier et l'id, et l'entrée est ignorée.                                                      |
| `food`                                    | booléen          | `false`                  | `true` : seuls les objets alimentaires correspondent ; sans `item`, chaque objet alimentaire correspond.                                                                                                                                                                                                                                              |
| `action`                                  | texte            | aucun                    | L'une des actions ci-dessous. Une action inconnue écrit une ligne dans le journal qui nomme le fichier, et l'entrée est ignorée. Elle peut être omise quand il y a un script.                                                                                                                                                                         |
| `when`                                    | objet            | aucun                    | Les clés du [Quand](08-game-modes.md#quand) d'une carte, vérifiées au distributeur. Quand il échoue, la règle suivante pour l'objet est essayée, puis le comportement que l'objet avait auparavant.                                                                                                                                                   |
| `script`, `scriptFile`, `args`, `include` | comme d'habitude | aucun                    | [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition). Le script voit `world`, `pos`, `facing` (un nom), `stack` et `rdpl`. Une valeur vraie signifie qu'il a géré l'objet et qu'il doit réduire lui-même la pile. `false` ou `null` exécute `action`. Un script en échec ne change rien et écrit une ligne dans le journal. |
| `block`                                   | id de bloc       | le bloc propre à l'objet | `place` seulement. Le bloc posé devant le distributeur, sous la forme `namespace:name` ou `namespace:name:meta`. Un bloc inconnu ignore l'entrée.                                                                                                                                                                                                     |
| `entity`                                  | id d'entité      | aucun                    | `shoot` seulement, obligatoire. L'entité qui apparaît devant le distributeur. Un id inconnu, ou aucun, ignore l'entrée.                                                                                                                                                                                                                               |
| `speed`                                   | nombre           | `1.1`                    | `shoot` seulement. La vitesse à laquelle l'entité quitte le distributeur.                                                                                                                                                                                                                                                                             |
| `inaccuracy`                              | nombre           | `6.0`                    | `shoot` seulement. De combien le tir peut dévier de tout droit devant. `0` vole droit.                                                                                                                                                                                                                                                                |
| `requires`                                | liste            | aucun                    | Ids de packs qui doivent tous être chargés pour que l'entrée s'applique.                                                                                                                                                                                                                                                                              |

| Action  | Ce que fait le distributeur                                                                                                                                                |
| ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `drop`  | Recrache un objet, comme le fait vanilla pour un objet sans comportement.                                                                                                  |
| `place` | Pose devant lui le bloc si cet endroit est remplaçable, comme l'air, et consomme un objet. Sinon il lâche l'objet.                                                         |
| `shoot` | Fait apparaître l'entité devant lui, en suivant le sens dans lequel le distributeur est tourné, et consomme un objet.                                                      |
| `fluid` | Pose devant lui le fluide que contient l'objet, comme un seau plein, et laisse le contenant vide dans la case. Sans fluide, ou sans endroit remplaçable, il lâche l'objet. |
| `none`  | Ne fait rien et garde la pile. Le distributeur joue son clic d'échec.                                                                                                      |

L'entrée remplace le comportement que l'objet avait, y compris celui d'un objet du pack. Quand deux entrées correspondent à la même pile, la dernière lue est essayée en premier. Une règle dont le script renvoie `false` ou `null` et n'a pas d'`action` passe à la règle suivante, puis au comportement que l'objet avait auparavant. Chaque rechargement remet d'abord les comportements du jeu, donc retirer un fichier les rétablit.

## Conversions par piston

*artisanat, butin et commerce*

`<namespace>/piston_conversions/*.json`

Le nom du fichier n'apparaît que dans le journal et rien d'autre ne le lit, donc plusieurs fichiers s'empilent.

Transforme un bloc en un autre quand un piston le pousse : le bloc se déplace d'une case et se pose sous sa nouvelle forme. Une entrée peut aussi transformer un objet lâché en un autre quand un bloc poussé se déplace dans son espace. Un fichier contient un objet ou une liste d'objets, chacun avec soit un `block`, soit un `item`.

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2", "minHarvestLevel": 0, "maxPerPush": 1 },
  { "item": "minecraft:reeds", "becomes": { "item": "minecraft:paper" }, "requires": ["mypack"] }
]
```

| Clé                                       | Type             | Défaut | Ce qu'elle fait                                                                                                                                                                                                                                                                                                         |
| ----------------------------------------- | ---------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | id de bloc       | aucun  | Le bloc qu'une poussée convertit. `namespace:name` couvre toutes les variantes de ce bloc ; `namespace:name:meta` ne couvre que cette meta. Un bloc inconnu écrit une ligne dans le journal et ignore l'entrée. Indiquer soit `block`, soit `item`, jamais les deux.                                                    |
| `item`                                    | id d'objet       | aucun  | L'objet lâché qu'une poussée convertit, sous la forme `namespace:name`, `namespace:name:meta` ou `namespace:name:*` pour toutes les metas.                                                                                                                                                                              |
| `becomes`                                 | id de bloc/objet | aucun  | Obligatoire. Pour un `block`, ce en quoi le bloc se pose, sous la forme `namespace:name` ou `namespace:name:meta` ; un bloc inconnu, ou aucun, écrit une ligne dans le journal et ignore l'entrée. Pour un `item`, un objet avec les clés `item` et `count` de [Conversions par explosion](#conversions-par-explosion). |
| `minHarvestLevel`                         | nombre           | aucun  | Entrées `block` seulement. Le bloc poussé doit exiger au moins ce niveau de récolte.                                                                                                                                                                                                                                    |
| `maxPerPush`                              | nombre           | `0`    | Le nombre maximal de conversions que fait cette entrée en une seule poussée. `0` n'a pas de limite.                                                                                                                                                                                                                     |
| `when`                                    | objet            | aucun  | Les clés du [Quand](08-game-modes.md#quand) d'une carte, vérifiées là où le bloc poussé se pose.                                                                                                                                                                                                                        |
| `script`, `scriptFile`, `args`, `include` | comme d'habitude | aucun  | [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition). Une valeur vraie convertit ; `false` ou un échec laisse les choses telles quelles, et un échec écrit une ligne dans le journal.                                                                                                         |
| `requires`                                | liste            | aucun  | Ids de packs qui doivent tous être chargés pour que l'entrée s'applique.                                                                                                                                                                                                                                                |

Les entrées `item` et les entrées avec `maxPerPush`, `when` ou un script ne tournent que sur le serveur, donc un client voit l'ancien bloc se déplacer, puis le nouveau une fois posé.

Seule une poussée convertit : un piston collant qui ramène un bloc le laisse tel quel. Une règle avec une meta l'emporte sur une règle pour le bloc entier, et quand deux entrées nomment le même bloc, la dernière lue gagne. Les blocs que le piston casse au lieu de les déplacer, comme les fleurs, ne sont pas convertis, et un objet lâché ne se convertit que par une entrée `item`. Le bloc prend son nouvel aspect pendant son déplacement, et un monde sauvegardé au milieu d'une poussée garde le nouveau bloc. Sur un serveur dont les joueurs n'ont pas le pack, ils voient l'ancien bloc se déplacer, puis le nouveau une fois posé. Chaque rechargement repart de zéro, donc retirer un fichier arrête la conversion. Un chargement écrit `Loaded N piston conversion(s)`.

## Conversions d'objets dans le monde

*artisanat, butin et commerce*

`<namespace>/item_in_fluid/*.json`, `<namespace>/burn_conversions/*.json`

Le nom du fichier n'apparaît que dans le journal et rien d'autre ne le lit, donc plusieurs fichiers s'empilent.

Un objet lâché se transforme en un autre, soit après avoir séjourné un moment dans un fluide, soit une fois que le feu lui inflige des dégâts. Chaque fichier contient une conversion.

Un fichier `item_in_fluid` :

```json
{ "item": "minecraft:sand", "fluid": "water", "becomes": { "item": "minecraft:clay_ball", "count": 2 }, "ticks": 40 }
```

Un fichier `item_in_fluid` avec plusieurs entrées :

```json
{
  "inputs": [
    { "item": "minecraft:sand", "count": 4 },
    { "item": "minecraft:bucket", "consume": false }
  ],
  "fluid": "lava",
  "fluidConsume": true,
  "ticks": 1,
  "becomes": { "block": "minecraft:glass" }
}
```

Un fichier `burn_conversions` :

```json
{ "item": "minecraft:log:*", "becomes": { "item": "minecraft:coal:1" }, "ticks": 40, "requires": ["mypack"] }
```

| Clé                                       | Type             | Défaut     | Ce qu'elle fait                                                                                                                                                                                                                                                                                                          |
| ----------------------------------------- | ---------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`                                    | id d'objet       | aucun      | L'objet lâché qui se convertit, sous la forme `namespace:name`, `namespace:name:meta`, ou `namespace:name:*` pour toutes les metas. Un objet inconnu écrit une ligne dans le journal qui nomme le fichier et l'id, et le fichier est ignoré. Obligatoire sauf si `inputs` est donné.                                     |
| `inputs`                                  | liste            | aucun      | `item_in_fluid` seulement, à la place de `item`. Objets avec `item`, `count` (`1`) et `consume` (`true` : les objets sont consommés ; `false` : ils doivent seulement être là). Tous doivent se trouver dans le même espace de bloc.                                                                                     |
| `fluid`                                   | nom de fluide    | aucun      | `item_in_fluid` seulement, obligatoire. Le fluide dans lequel l'objet doit se trouver : `water`, `lava`, le nom d'un fluide Forge ou l'id de son bloc. Le fluide stationnaire et le fluide courant comptent pareil. Un nom qui ne correspond à aucun fluide posable ignore le fichier.                                   |
| `fluidConsume`                            | booléen          | `false`    | `item_in_fluid` seulement. `true` : le bloc de fluide est retiré par la conversion.                                                                                                                                                                                                                                      |
| `ticks`                                   | nombre           | `20` / `0` | Dans `item_in_fluid`, le nombre de ticks de jeu (20 par seconde) pendant lesquels l'objet doit rester dans le fluide ; en sortir recommence le compte. Dans `burn_conversions`, le temps pendant lequel l'objet doit subir des dégâts de feu avant de se convertir, `0` tout de suite ; il n'est pas blessé entre-temps. |
| `becomes`                                 | objet            | aucun      | Obligatoire. Ce en quoi l'objet se transforme, avec les clés ci-dessous.                                                                                                                                                                                                                                                 |
| `when`                                    | objet            | aucun      | Les clés du [Quand](08-game-modes.md#quand) d'une carte, vérifiées là où l'objet se trouve.                                                                                                                                                                                                                              |
| `script`, `scriptFile`, `args`, `include` | comme d'habitude | aucun      | [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition). Le script voit l'objet lâché sous le nom `entity`. Une valeur vraie convertit ; `false` ou un échec le laisse tel quel, et un échec écrit une ligne dans le journal.                                                                     |
| `requires`                                | liste            | aucun      | Ids de packs qui doivent tous être chargés pour que le fichier s'applique.                                                                                                                                                                                                                                               |

| Clé de `becomes` | Type       | Défaut | Ce qu'elle fait                                                                                                                                        |
| ---------------- | ---------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`           | id d'objet | aucun  | Le résultat, sous la forme `namespace:name` ou `namespace:name:meta`, avec le NBT entre accolades après si besoin. Facultatif avec `block` ou `fluid`. |
| `count`          | nombre     | `1`    | Combien de résultats donne chaque objet d'entrée, ou chaque jeu de `inputs`.                                                                           |
| `block`          | id de bloc | aucun  | `item_in_fluid` seulement. Le bloc qui prend la place du fluide d'origine. Non cumulable avec `fluid`.                                                 |
| `fluid`          | fluide     | aucun  | `item_in_fluid` seulement. Le fluide qui prend la place du fluide d'origine. Non cumulable avec `block`.                                               |

Avec `block`, `fluid` ou `fluidConsume`, une seule conversion a lieu à la fois et prend un de chaque entrée, ou `count` de chaque dans `inputs`.

Chaque objet d'une pile lâchée se convertit : 16 sables avec `count` à 2 donnent 32 boules d'argile. Le résultat prend la place de l'objet lâché, et ce qui ne tient pas dans une pile se lâche à côté, en piles supplémentaires. Quand deux fichiers convertissent le même objet (dans le même fluide), le premier lu gagne.

Une conversion par le feu se produit à tout dégât de feu : lave, bloc de feu, fluide en flammes, ou objet déjà en feu. Le résultat ne brûle pas. Il reste dans la lave ou le feu sans dommage jusqu'à être ramassé ou disparu, ou jusqu'à ce que son chunk se décharge ; après cela il brûle comme tout objet. Un objet que le feu ne peut pas blesser (un objet avec `fireResistant`) ne se convertit que dans un bloc de feu, car la lave ne lui fait jamais de dégâts.

La lave détruit un objet en deux ticks : un fichier `item_in_fluid` pour `lava` a donc besoin de `ticks` à `1`, d'un objet avec `fireResistant`, ou d'une conversion par le feu à la place.

Le temps passé dans un fluide n'est pas sauvegardé : un objet dont le chunk se décharge avant d'être converti recommence à compter. Les deux dossiers sont relus à chaque rechargement.

## Conversions par explosion

*artisanat, butin et commerce*

`<namespace>/explosion_conversions/*.json`

Le nom du fichier n'apparaît que dans le journal et rien d'autre ne le lit, donc plusieurs fichiers s'empilent.

Transforme un bloc ou un objet lâché en un autre quand une explosion l'atteint. Un fichier contient un objet ou une liste d'objets, chacun avec soit un `block`, soit un `item`.

```json
[
  { "block": "minecraft:stone", "becomes": "minecraft:cobblestone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2" },
  { "item": "minecraft:iron_ore", "becomes": { "item": "minecraft:iron_ingot", "count": 2 }, "requires": ["mypack"] }
]
```

| Clé                                       | Type                | Défaut | Ce qu'elle fait                                                                                                                                                                                                                                                                   |
| ----------------------------------------- | ------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | id de bloc          | aucun  | Un bloc que l'explosion casserait. `namespace:name` couvre toutes les variantes de ce bloc ; `namespace:name:meta` ne couvre que cette meta. Un bloc inconnu écrit une ligne dans le journal et ignore l'entrée. Donnez `block` ou `item`, jamais les deux.                       |
| `item`                                    | id d'objet          | aucun  | Un objet lâché que l'explosion atteint, sous la forme `namespace:name`, `namespace:name:meta` ou `namespace:name:*` pour toutes les metas. Un objet inconnu écrit une ligne dans le journal et ignore l'entrée.                                                                   |
| `becomes`                                 | id de bloc ou objet | aucun  | Obligatoire. Pour un `block`, le bloc qui reste à sa place, sous la forme `namespace:name` ou `namespace:name:meta`. Pour un `item`, un objet avec les clés ci-dessous.                                                                                                           |
| `chance`                                  | nombre              | `1.0`  | De 0 à 1. La chance que chaque bloc capturé ou chaque pile lâchée se convertisse.                                                                                                                                                                                                 |
| `when`                                    | objet               | aucun  | Les clés du [Quand](08-game-modes.md#quand) d'une carte, vérifiées au bloc ou à l'objet.                                                                                                                                                                                          |
| `script`, `scriptFile`, `args`, `include` | comme d'habitude    | aucun  | [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition). Une valeur vraie convertit ; `false` ou un échec laisse les choses telles quelles, et un échec écrit une ligne dans le journal. Le script d'une entrée d'objet voit l'objet sous le nom `entity`. |
| `requires`                                | liste               | aucun  | Ids de packs qui doivent tous être chargés pour que l'entrée s'applique.                                                                                                                                                                                                          |

| Clé de `becomes` | Type       | Défaut | Ce qu'elle fait                                                                                                    |
| ---------------- | ---------- | ------ | ------------------------------------------------------------------------------------------------------------------ |
| `item`           | id d'objet | aucun  | Le résultat, sous la forme `namespace:name` ou `namespace:name:meta`, avec le NBT entre accolades après si besoin. |
| `count`          | nombre     | `1`    | Combien de résultats donne chaque objet d'entrée.                                                                  |

Un bloc converti n'est ni cassé ni ne lâche rien : il devient le nouveau bloc à sa place. Une règle avec une meta l'emporte sur une règle pour le bloc entier, et quand deux entrées nomment le même bloc, la dernière lue gagne. Un objet converti prend la place de l'objet lâché, et le souffle ne le blesse pas. Chaque objet d'une pile se convertit, et ce qui ne tient pas dans une pile se lâche à côté, en piles supplémentaires. Quand deux entrées nomment le même objet, la première lue gagne. Seules les explosions côté serveur convertissent. Chaque rechargement repart de zéro, donc retirer un fichier arrête la conversion. Un chargement écrit `Loaded N explosion conversion(s)`.

---

## Injections de butin

*artisanat, butin et commerce*

`<namespace>/loot_injections/*.json`

Un fichier placé ici ajoute des réserves aux tables de butin qui existent déjà, qu'elles viennent de vanilla ou d'un mod, sans les remplacer comme le fait un fichier de `loot_tables/`. Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent. Une réserve injectée est ajoutée après les retraits de [Retraits de butin](#retraits-de-butin), si bien qu'un retrait ne la retire jamais.

```json
{
  "target": ["minecraft:chests/simple_dungeon", "@mymod", "/minecraft:chests/village/.*/"],
  "targetType": "chest",
  "where": { "dimensions": ["overworld"] },
  "pools": [
    {
      "name": "mypack_extra",
      "rolls": 1,
      "entries": [
        { "type": "item", "name": "mypack:turnip", "weight": 3 }
      ]
    }
  ]
}
```

| Clé          | Requis                              | Valeur                     | Défaut | Rôle                                                                                                                                                                                                                                                                                                                                              |
| ------------ | ----------------------------------- | -------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | non                                 | liste de chaînes           | aucun  | Identifiants de mods, espaces de noms de pack ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                                                                                                                                         |
| `target`     | oui, sauf si `targetType` est donné | chaîne ou liste de chaînes | aucun  | Les tables auxquelles le fichier ajoute. Chaque mot est un identifiant de table (un nom nu reçoit `minecraft:`), `@namespace` pour toutes les tables de cet espace de noms, ou `/regex/`, qui doit correspondre à `namespace:path` en entier                                                                                                      |
| `targetType` | oui, sauf si `target` est donné     | chaîne                     | aucun  | Restreint les tables par type : `chest` (`chests/`), `block` (`blocks/`), `entity` (`entities/`) ou `fishing` (`gameplay/fishing`). Avec `target` aussi, les deux doivent correspondre. `gift`, `barter` et `archaeology` sont acceptés et ne correspondent à rien sur cette version, avec un avertissement. Toute autre valeur ignore le fichier |
| `pools`      | oui                                 | liste d'objets de réserve  | aucun  | Réserves de butin ordinaires, écrites comme dans un fichier de `loot_tables/`. Chacune est ajoutée à chaque table visée par le fichier. Donnez à chaque réserve injectée son propre `name`, car une réserve dont le nom existe déjà dans la table est journalisée et ignorée                                                                      |
| `where`      | non                                 | objet                      | aucun  | `dimensions`, `environments`, `seasons`, `biomes` et `structures`. Ajouté comme condition à chaque réserve du fichier, pour qu'elle ne tire qu'à cet endroit. Absent, cela signifie partout                                                                                                                                                       |

Toute table de butin peut aussi utiliser la condition et la fonction de script propres à RDPL, dans un pool injecté ou ailleurs.

La condition `rdpl:script` prend les clés d'un [Quand](08-game-modes.md#quand) de carte et les clés de script, écrites directement dans la condition. Le joueur est le tueur, sinon le mob dont on récupère le butin est jugé, sinon la position. Une erreur compte comme faux.

```json
{ "condition": "rdpl:script", "tag": "guard", "scriptFile": "scripts/rare_drop.js" }
```

La fonction `rdpl:script` exécute un script sur la pile lâchée. Elle voit `item`, `entity` (le mob butiné), `player` (le tueur), `pos` et `rdpl`. Une pile d'objets qu'elle renvoie remplace le butin ; `false`, `null` ou un échec le conserve. Elle demande `script` ou `scriptFile`.

```json
{ "function": "rdpl:script", "scriptFile": "scripts/polish.js", "args": { "value": 5 } }
```

Les deux prennent [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition).

- `lootInjections` dans la configuration les désactive. Les tables de butin sont des données serveur, donc le serveur seul suffit.
- Les clés `target` et `targetType` fonctionnent de la même façon dans [Retraits de butin](#retraits-de-butin).

## Retraits de butin

*artisanat, butin et commerce*

`<namespace>/loot_removals/*.json`

Un fichier placé ici modifie une table de butin existante, qu'elle vienne de vanilla ou d'un mod : il retire des entrées, change leur poids, leur nombre ou leur objet, ajuste une réserve, ou vide la table, sans remplacer la table comme le fait un fichier de `loot_tables/`. Un fichier peut viser plusieurs tables avec `target` et `targetType` (les mêmes clés que dans [Injections de butin](#injections-de-butin)), et plusieurs fichiers pour la même table s'appliquent tous.

```json
{
  "target": "minecraft:chests/simple_dungeon",
  "entries": [
    { "pool": "main", "entry": "minecraft:saddle" },
    { "pool": "main", "item": "minecraft:golden_apple", "set": { "weight": 1, "quality": 0, "count": { "min": 1, "max": 2 } } }
  ],
  "items": [
    "minecraft:golden_apple",
    { "id": "minecraft:diamond_sword", "enchanted": true, "not": { "nbt": { "display": { "Name": "Keepsake" } } } }
  ],
  "pools": [
    { "pool": "main", "rolls": { "min": 1, "max": 3 }, "bonusRolls": 0, "conditions": [], "functions": [] }
  ],
  "replace": { "minecraft:saddle": "minecraft:lead" }
}
```

```json
{ "targetType": "entity", "target": "@nyx", "clear": true }
```

| Clé          | Valeur                                                     | Rôle                                                                                                                                                                                                                                                |
| ------------ | ---------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | liste de chaînes                                           | Identifiants de mods, espaces de noms de pack ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                                           |
| `target`     | chaîne ou liste de chaînes                                 | Les tables modifiées par le fichier : un identifiant de table (un nom nu reçoit `minecraft:`), `@namespace` pour toutes les tables de cet espace de noms, ou `/regex/`, comparé à `namespace:path` en entier. Requis sauf si `targetType` est donné |
| `targetType` | chaîne                                                     | `chest`, `block`, `entity` ou `fishing` : seulement les tables de ce type. Avec `target` aussi, les deux doivent correspondre. `gift`, `barter` et `archaeology` ne correspondent à rien sur cette version. Une autre valeur ignore le fichier      |
| `clear`      | booléen, défaut `false`                                    | `true` : retire toutes les réserves. La table reste vide, et toutes les autres clés sont ignorées. `false` : les réserves sont conservées telles qu'écrites.                                                                                        |
| `entries`    | tableau de `{pool, entry}` ou `{pool, item ou entry, set}` | `{pool, entry}` retire l'entrée `entry` de la réserve `pool`. Un objet avec `set` modifie les entrées à la place, voir plus bas                                                                                                                     |
| `items`      | tableau d'identifiants d'objets ou d'objets                | Retire chaque entrée de cet objet, dans toutes les réserves. Un objet teste l'objet de plus près, voir plus bas                                                                                                                                     |
| `pools`      | tableau d'objets                                           | Modifie une réserve sur place, voir plus bas                                                                                                                                                                                                        |
| `replace`    | objet, identifiant d'objet vers identifiant d'objet        | Chaque entrée du premier objet, dans toutes les réserves, donne le second à la place. Le poids, la qualité, les fonctions, les conditions et le nom de l'entrée restent                                                                             |

Un objet `items` accepte ces clés, et une entrée qui n'en teste aucune est ignorée :

| Clé                    | Valeur                           | Ce qu'il teste                                                                                                    |
| ---------------------- | -------------------------------- | ----------------------------------------------------------------------------------------------------------------- |
| `id`                   | identifiant d'objet              | L'objet est celui-ci                                                                                              |
| `enchanted`, `damaged` | booléen                          | La pile est, ou n'est pas, enchantée ou endommagée                                                                |
| `nbt` ou `component`   | objet ou chaîne NBT              | La pile porte ces balises. Les deux clés ont le même effet sur cette version, et en donner deux ignore l'entrée   |
| `allOf`, `anyOf`       | liste non vide de formes d'objet | Toutes, ou au moins une, des formes correspondent. Une forme est un identifiant d'objet ou un objet avec ces clés |
| `not`                  | une forme d'objet                | La forme ne correspond pas                                                                                        |

Un objet `entries` avec `set` modifie les entrées qu'il trouve et n'en retire aucune. Il lui faut exactement un de `item` (chaque entrée de cet objet) ou `entry` (l'entrée de ce nom), et `pool` est facultatif : absent, cela vaut pour toutes les réserves :

| Clé (dans `set`) | Valeur                            | Ce qu'il fait                                                                                                                                        |
| ---------------- | --------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `weight`         | nombre entier, 0 à 1000000        | Le poids de l'entrée                                                                                                                                 |
| `quality`        | nombre entier, -1000000 à 1000000 | La qualité de l'entrée                                                                                                                               |
| `count`          | nombre ou `{min, max}`            | Une fonction `set_count` ajoutée après les fonctions propres à l'entrée. Une entrée qui n'est pas une entrée d'objet l'ignore, avec un avertissement |

Un objet `pools` demande `pool` et au moins une des autres clés :

| Clé          | Valeur                       | Ce qu'il fait                                                                |
| ------------ | ---------------------------- | ---------------------------------------------------------------------------- |
| `pool`       | nom de réserve               | La réserve à modifier, trouvée comme le fait `entries`                       |
| `rolls`      | nombre ou `{min, max}`       | Remplace les tirages de la réserve                                           |
| `bonusRolls` | nombre ou `{min, max}`       | Remplace les tirages bonus de la réserve                                     |
| `conditions` | liste de conditions de butin | Remplace chaque condition de la réserve, si bien que `[]` n'en laisse aucune |
| `functions`  | liste de fonctions de butin  | Ajoutée après les fonctions de chaque entrée d'objet de la réserve           |

- `pool` correspond d'abord au nom d'une réserve. Si aucune réserve n'a ce nom, `main` désigne la première réserve et `pool<N>` la réserve à l'index N, en comptant à partir de 0.
- `entry` est le nom de l'entrée, soit son identifiant d'objet, sauf si la table définit un `entryName`.
- Un identifiant `items` simple ignore les fonctions d'une entrée : il retire donc l'entrée quels que soient le nombre, les dégâts ou le NBT qu'elle aurait donnés. Un objet `items` qui teste `enchanted`, `damaged` ou `nbt` ne peut être jugé que sur la pile qu'une table tire : il retire donc les piles correspondantes de ce que la table donne, au lieu de retirer l'entrée.
- Dans un fichier, l'ordre est : retraits `entries`, `items`, `replace`, `entries` avec `set`, puis `pools`.
- Les retraits s'exécutent avant `loot_injections`, donc une réserve injectée n'est jamais retirée. Un mod qui ajoute à la table après RDPL garde ce qu'il a ajouté.
- Une réserve, une entrée ou un objet sans correspondance produit un avertissement dans `rdpl.log`, pour que le pack continue de fonctionner après la suppression d'un mod.
- `lootRemovals` dans la configuration les désactive. Les tables de butin sont des données serveur, donc le serveur seul suffit.
- Pour retirer un objet des drops d'un mob selon ce que le mob portait ou tenait, utilisez [Drops de mobs](#drops-de-mobs) : l'équipement tombe hors de la table de butin, donc `items` ici ne peut pas l'atteindre.

## Noms de tables de butin modernes

*artisanat, butin et commerce*

Les tables de butin écrites pour les versions plus récentes de Minecraft utilisent des noms que 1.12.2 ne connaît pas. RDPL en enregistre neuf, si bien qu'une telle table, ou une réserve d'un fichier `loot_tables/`, `loot_injections/` ou `loot_removals/`, se lit telle qu'elle est écrite. Les noms s'emploient comme la version plus récente les emploie : les conditions par `condition`, les entrées par `type`, les fonctions par `function`, et les propriétés d'entité à l'intérieur de `entity_properties`.

```json
{
  "pools": [
    {
      "name": "mypack_rain_only",
      "rolls": 1,
      "conditions": [
        { "condition": "any_of", "terms": [
          { "condition": "weather_check", "raining": true },
          { "condition": "inverted", "term": { "condition": "time_check", "value": { "min": 0, "max": 12000 }, "period": 24000 } }
        ] },
        { "condition": "location_check", "offsetY": 1, "predicate": { "light": { "light": { "min": 0, "max": 7 } } } },
        { "condition": "entity_properties", "entity": "this", "properties": { "distance": { "horizontal": { "min": 0, "max": 20 } }, "slots": { "weapon.mainhand": { "item": "minecraft:bow" } } } }
      ],
      "entries": [
        { "type": "minecraft:alternatives", "children": [
          { "type": "item", "name": "mypack:rain_drop", "conditions": [ { "condition": "weather_check", "thundering": true } ] },
          { "type": "item", "name": "mypack:turnip",
            "functions": [ { "function": "toggle_tooltips", "toggles": { "minecraft:enchantments": false } } ] }
        ] }
      ]
    }
  ]
}
```

Conditions :

| Nom              | Clé                                          | Valeur                                    | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------- | -------------------------------------------- | ----------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `any_of`         | `terms`                                      | liste de conditions                       | Vraie quand au moins un terme l'est                                                                                                                                                                                                                                                                                                                                                                                                  |
| `all_of`         | `terms`                                      | liste de conditions                       | Vraie quand chaque terme l'est                                                                                                                                                                                                                                                                                                                                                                                                       |
| `inverted`       | `term`                                       | une condition                             | Vraie quand le terme ne l'est pas                                                                                                                                                                                                                                                                                                                                                                                                    |
| `weather_check`  | `raining`, `thundering`                      | booléen chacune, toutes deux facultatives | Vraie quand la pluie et l'orage du monde sont comme indiqué. Une clé absente n'est pas vérifiée                                                                                                                                                                                                                                                                                                                                      |
| `time_check`     | `value`, `period`                            | nombre ou `{min, max}` ; entier           | Vraie quand l'heure du monde est dans `value`. Avec un `period` supérieur à 0, l'heure est d'abord prise modulo cette période, si bien que `24000` donne l'heure de la journée                                                                                                                                                                                                                                                       |
| `location_check` | `offsetX`, `offsetY`, `offsetZ`, `predicate` | entiers, `0` par défaut ; objet           | Vérifie le bloc à la position de l'entité butinée, ou à celle du tueur s'il n'y en a pas, décalé par les décalages. Jamais vraie s'il n'y a ni l'un ni l'autre. `predicate.light.light` est un nombre ou `{min, max}` dans lequel doit se trouver le niveau de lumière, et `predicate.fluid.fluids` une liste de noms de fluides, dont le bloc doit en contenir un. Un autre membre de `predicate` est ignoré, avec un avertissement |

Propriétés d'entité, écrites dans les `properties` d'une condition `entity_properties` :

| Nom        | Valeur                                                         | Rôle                                                                                                                                                                              |
| ---------- | -------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `distance` | objet avec `x`, `y`, `z`, `horizontal`, `absolute`             | Vraie quand la distance entre l'entité butinée et l'entité testée correspond. Jamais vraie quand la table n'a pas d'entité butinée                                                |
| `slots`    | objet associant chaque nom d'emplacement à un prédicat d'objet | Vraie quand, pour chaque nom donné, au moins un emplacement de ce nom porte un objet qui correspond au prédicat. Un nom d'emplacement inconnu fait échouer la lecture de la table |

Les noms d'emplacement sont `weapon` (le même que `weapon.mainhand`), `weapon.mainhand`, `weapon.offhand`, `weapon.*`, `armor.head`, `armor.chest`, `armor.legs`, `armor.feet`, `armor.*`, `hotbar.0` à `hotbar.8`, `inventory.0` à `inventory.26`, `enderchest.0` à `enderchest.26`, `villager.0` à `villager.7`, `horse.saddle` et `horse.0` à `horse.14`. Un `*` en fin de nom (`hotbar.*`, `inventory.*`, `enderchest.*`, `villager.*`, `horse.*`) désigne n'importe quel emplacement de ce groupe.

Entrées, écrites comme `type` avec ou sans `minecraft:` :

| Nom            | Clés                                                       | Rôle                                                                                        |
| -------------- | ---------------------------------------------------------- | ------------------------------------------------------------------------------------------- |
| `alternatives` | `children`, `conditions`, `weight`, `quality`, `entryName` | Propose le premier enfant dont les conditions sont remplies, et aucun après                 |
| `sequence`     | `children`, `conditions`, `weight`, `quality`, `entryName` | Propose les enfants dans l'ordre, jusqu'au premier dont les conditions ne sont pas remplies |
| `group`        | `children`, `conditions`, `weight`, `quality`, `entryName` | Propose chaque enfant dont les conditions sont remplies                                     |

Ce qu'une entrée composée propose est tiré par la réserve comme ses autres entrées : un choix par tirage, au poids, parmi tout ce qui est proposé. `weight` vaut `1` par défaut et `quality` `0`. Les `conditions` de l'entrée elle-même doivent d'abord être remplies, et les enfants peuvent être eux-mêmes des entrées composées.

Fonction :

| Nom               | Clé       | Valeur                                       | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ----------------- | --------- | -------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `toggle_tooltips` | `toggles` | objet d'identifiant d'infobulle vers booléen | `true` affiche cette partie de l'infobulle de l'objet, `false` la cache, en modifiant ses `HideFlags`. Les identifiants sont `minecraft:enchantments`, `minecraft:attribute_modifiers`, `minecraft:unbreakable`, `minecraft:can_destroy`, `minecraft:can_place_on` et `minecraft:stored_enchantments`, `minecraft:dyed_color`, `minecraft:potion_contents`, `minecraft:jukebox_playable`, qui partagent un seul indicateur. Un autre identifiant est ignoré, avec un avertissement |

## Aliments de reproduction

*animaux*

`<namespace>/breeding/*.json`

Le nom du fichier vous appartient, seul le dossier est lu, et plusieurs fichiers se cumulent.

```json
{
  "breeding": [
    { "entity": "minecraft:pig", "items": ["mypack:turnip"] },
    { "entity": "minecraft:chicken", "items": ["mypack:corn_kernel", "mypack:rye:0"], "temptSpeed": 1.2 }
  ]
}
```

| Clé          | Requis | Valeur                   | Défaut | Rôle                                                                            |
| ------------ | ------ | ------------------------ | ------ | ------------------------------------------------------------------------------- |
| `entity`     | oui    | nom de registre d'entité | aucun  | L'animal, par son nom de registre exact. Les sous-classes ne sont pas reconnues |
| `items`      | oui    | liste de noms d'objets   | aucun  | Les aliments. Un nom d'objet peut se terminer par `:meta`                       |
| `temptSpeed` | non    | nombre                   | `1.0`  | La vitesse à laquelle l'animal suit un joueur qui tient l'un de ces objets      |

Elles s'ajoutent à ce que l'animal accepte déjà. Elles le nourrissent comme sa propre nourriture : un clic droit rend un adulte amoureux et accélère la croissance d'un bébé. Les chevaux, ânes, mulets et lamas doivent être apprivoisés et adultes, comme avec une carotte dorée, et la nourriture ne soigne ni ne fait grandir un poulain. Un animal qui suit déjà sa propre nourriture (cochon, poule, vache, mouton, champignon-vache, lapin, ocelot) suit aussi un joueur qui tient ces objets, à `temptSpeed` ; les autres ne commencent pas à suivre. Un animal de mod fonctionne par son identifiant, sauf si sa propre classe décide elle-même de sa nourriture.

## Drops de mobs

*artisanat, butin et commerce*

`<namespace>/mob_drops/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers s'additionnent. Un fichier retire des objets nommés de ce que les mobs listés lâchent à leur mort, quelle qu'en soit l'origine (une table de butin, ou l'équipement porté et tenu), et ajoute des piles. Une règle peut dépendre de ce que tient le tueur, du type de dégâts qui a tué le mob, et du fait que le mob a déjà lâché un objet. Sans fichier, rien n'est retiré ni ajouté.

```json
{
  "entities": ["minecraft:skeleton", "minecraft:stray", "#water_creature", "team:Red", "tag:boss"],
  "includeVariants": false,
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "stripTagged": false,
  "adds": [
    { "item": "minecraft:skull:0", "count": 1, "chance": 1.0, "killerHolds": ["mypack:blade", "mypack:blade2"], "damageTypes": ["fireworks"] }
  ]
}
```

Un ajout peut aussi dépendre du joueur qui a tué le mob et varier avec le Pillage :

```json
{
  "entities": ["minecraft:zombie"],
  "ranks": ["mypack:elite"],
  "where": { "dimensions": ["overworld"] },
  "adds": [
    { "item": "mypack:coin", "count": 1, "looting": 1, "playerOnly": true, "advancement": "mypack:knight", "tag": "guard", "killerWears": ["mypack:helm"], "runs": "mypack:paid" }
  ]
}
```

Un second fichier donne à un squelette wither sa propre tête, sauf s'il en a déjà lâché une :

```json
{
  "entities": ["minecraft:wither_skeleton"],
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "adds": [
    { "item": "minecraft:skull:1", "killerHolds": ["mypack:blade", "mypack:blade2"], "damageTypes": ["fireworks"], "unlessDropped": ["minecraft:skull:1"] },
    { "item": "mypack:fragment", "chance": 1.0, "unlessDropped": ["minecraft:skull:1"] }
  ]
}
```

Un fichier peut remplacer un drop par un autre, et un ajout peut dépendre d'un drop déjà présent, donner de l'expérience, ou demander la chance du tueur :

```json
{
  "entities": ["minecraft:skeleton"],
  "replace": { "minecraft:bone": "mypack:old_bone", "minecraft:arrow:0": "mypack:flint_arrow" },
  "adds": [
    { "item": "mypack:marrow", "ifDropped": ["mypack:old_bone"], "luckAtLeast": 1 },
    { "experience": "3-6", "playerOnly": true, "luckAtMost": 0 }
  ]
}
```

Un mob peut être jugé par un script `when`, et un ajout peut lancer son propre script avec un argument :

```json
{
  "entities": ["minecraft:zombie"],
  "when": { "dimensions": ["overworld"], "scriptFile": "scripts/night_only.js" },
  "adds": [
    { "item": "mypack:coin", "count": 1, "scriptFile": "scripts/coin.js", "args": { "value": 5 }, "include": ["scripts/common.js"] }
  ]
}
```

| Clé                                                                                                            | Requis                      | Valeur                                                                                   | Défaut  | Ce qu'elle fait                                                                                                                                                                                                                                                                                                                            |
| -------------------------------------------------------------------------------------------------------------- | --------------------------- | ---------------------------------------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`                                                                                                     | non                         | liste de chaînes                                                                         | aucun   | Identifiants de mods, espaces de noms de pack ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                                                                                                                                  |
| `entities`                                                                                                     | oui                         | liste de noms d'entités, de types, d'équipes ou de tags                                  | aucun   | Les mobs auxquels le fichier s'applique, vanilla ou issus de n'importe quel mod : identifiants, un type (`#monster`, `#creature`, `#ambient`, `#water_creature`, ou `#skeleton` pour toutes les sortes de squelettes), `team:<team>` pour les membres d'une équipe de scoreboard, `tag:<tag>` pour les entités portant ce tag de commande. |
| `includeVariants`                                                                                              | non                         | booléen                                                                                  | `false` | `true` : une variante d'entité compte aussi comme l'entité dont elle dérive, si bien qu'une variante de `minecraft:zombie` reprend la règle listée pour le zombie. `false` : seul l'identifiant exact compte                                                                                                                               |
| `strip`                                                                                                        | non                         | liste d'identifiants d'objets (`id:meta`), ou `#` et un nom du dictionnaire des minerais | aucun   | Retirés des drops de ces mobs                                                                                                                                                                                                                                                                                                              |
| `stripTagged`                                                                                                  | non                         | booléen                                                                                  | `false` | `true` : une pile portant du NBT autre que les dégâts (enchantée, nommée) est retirée des butins, comme le fait `strip`. `false` : elle est conservée                                                                                                                                                                                      |
| `replace`                                                                                                      | non                         | objet, un objet vers un autre                                                            | aucun   | Chaque drop du premier objet (`id` ou `id:meta` ; sans meta, n'importe quel meta correspond) devient le second objet, en gardant sa quantité. Quand le nouvel objet a des sous-types, le meta du drop est gardé aussi. S'exécute après `strip` et avant `adds`. Un fichier avec `replace` seul est valide                                  |
| `except`                                                                                                       | non                         | liste de noms d'entités, de types, d'équipes ou de tags                                  | aucun   | Mobs que le fichier laisse de côté même si `entities` les nomme, sous les mêmes formes                                                                                                                                                                                                                                                     |
| `adds`                                                                                                         | non                         | liste d'objets                                                                           | aucun   | Piles ajoutées aux drops, dans l'ordre                                                                                                                                                                                                                                                                                                     |
| `adds[].item`                                                                                                  | oui, sauf avec `experience` | identifiant d'objet, `id:meta`                                                           | aucun   | Ce qui est ajouté                                                                                                                                                                                                                                                                                                                          |
| `adds[].count`                                                                                                 | non                         | entier, ou `{min, max}`                                                                  | `1`     | La taille de la pile                                                                                                                                                                                                                                                                                                                       |
| `adds[].chance`                                                                                                | non                         | flottant de 0 à 1                                                                        | `1.0`   | Tiré une fois par mise à mort                                                                                                                                                                                                                                                                                                              |
| `adds[].killerHolds`                                                                                           | non                         | liste d'identifiants d'objets ou de noms `#` du dictionnaire des minerais                | aucun   | La main principale du tueur tient l'un de ceux-ci                                                                                                                                                                                                                                                                                          |
| `adds[].damageTypes`                                                                                           | non                         | liste de noms de sources de dégâts                                                       | aucun   | Les dégâts qui ont tué le mob sont l'un de ceux-ci. Les dégâts de feu d'artifice sont `fireworks`, les dégâts instantanés et la santé instantanée sur les morts-vivants `magic`                                                                                                                                                            |
| `adds[].requireAll`                                                                                            | non                         | booléen                                                                                  | `false` | Avec `false`, `killerHolds` ou `damageTypes` suffit ; avec `true`, il faut les deux. Sans aucun des deux, l'ajout s'applique toujours                                                                                                                                                                                                      |
| `adds[].unlessDropped`                                                                                         | non                         | liste d'identifiants d'objets (`id:meta` ; sans meta, n'importe quel meta correspond)    | aucun   | L'ajout est ignoré si les drops, ajouts précédents compris, en contiennent déjà un                                                                                                                                                                                                                                                         |
| `adds[].ifDropped`                                                                                             | non                         | liste d'identifiants d'objets (`id:meta` ; sans meta, n'importe quel meta correspond)    | aucun   | L'ajout ne s'applique que si les drops, ajouts précédents compris, en contiennent au moins un de ceux-ci                                                                                                                                                                                                                                   |
| `adds[].experience`                                                                                            | non                         | nombre ou `bas-haut`                                                                     | aucun   | Orbes d'expérience apparus à la position du mob quand l'ajout s'applique, tirés uniformément dans l'intervalle. Sans `item`, l'ajout ne donne que l'expérience. `chance`, les conditions de mise à mort et `runs` s'appliquent comme pour un objet. `count` et `looting` ne changent que l'objet                                           |
| `when`                                                                                                         | non                         | objet                                                                                    | aucun   | Juge le mob sur place : les clés de monde comme pour `where`, plus `script`, qui voit le mob comme `entity`. Les clés qui demandent un joueur, comme `advancement` ou un statut, ne sont pas vérifiées pour un mob. Un mob qui échoue est ignoré par le fichier                                                                            |
| `ranks`                                                                                                        | non                         | liste de noms de rangs                                                                   | tous    | Le fichier ne s'applique qu'à un mob d'un de ces [rangs](05-creatures-and-hazards-1.md#rangs-de-mobs). Absent, cela signifie tout mob, classé ou non                                                                                                                                                                                       |
| `where`                                                                                                        | non                         | objet                                                                                    | aucun   | `dimensions`, `environments`, `seasons`, `biomes` et `structures`, vérifiés au niveau du mob. Absent, cela signifie partout. Permis aussi dans un ajout                                                                                                                                                                                    |
| `adds[].killerWears`                                                                                           | non                         | liste d'identifiants d'objets ou de noms de dictionnaire de minerais `#`                 | aucun   | Le tueur, un joueur, porte l'un de ceux-ci dans un emplacement d'armure ou un emplacement Baubles. S'ajoute à `killerHolds` : les deux doivent être remplis                                                                                                                                                                                |
| `adds[].advancement`                                                                                           | non                         | `namespace:path`                                                                         | aucun   | L'ajout ne s'applique que lorsqu'un joueur a tué le mob et possède ce progrès                                                                                                                                                                                                                                                              |
| `adds[].team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | non                         | comme dans un verrou de recette                                                          | aucun   | Le statut que le joueur tueur doit avoir, vérifié comme pour un verrou de recette. Un meurtre commis par autre chose qu'un joueur n'en rencontre jamais                                                                                                                                                                                    |
| `adds[].luckAtLeast`, `luckAtMost`                                                                             | non                         | flottant                                                                                 | aucun   | L'attribut Chance (Luck) du joueur qui a tué le mob doit être au moins, ou au plus, cette valeur. Un meurtre commis par autre chose qu'un joueur n'en rencontre jamais                                                                                                                                                                     |
| `adds[].runs`                                                                                                  | non                         | identifiant de fonction                                                                  | aucun   | Une fonction exécutée à chaque fois que l'ajout s'applique, en tant que joueur tueur, ou à la position du mob quand aucun joueur ne l'a tué                                                                                                                                                                                                |
| `script`, `scriptFile`, `args`, `include`                                                                      | non                         | comme d'habitude                                                                         | aucun   | Un script pour le fichier entier, exécuté après les retraits et ajouts : [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition)                                                                                                                                                                                    |
| `adds[].script`                                                                                                | non                         | texte                                                                                    | aucun   | Texte de script en ligne à la place de `adds[].scriptFile`, jamais les deux. Il voit `entity`, le mob, avec `drops` à côté. Renvoyer `"cancel"` efface les drops du mob                                                                                                                                                                    |
| `adds[].scriptFile`                                                                                            | non                         | `scripts/<name>.js`                                                                      | aucun   | Un fichier de script exécuté comme `adds[].script`, à la place de celui-ci                                                                                                                                                                                                                                                                 |
| `adds[].args`                                                                                                  | non                         | objet                                                                                    | aucun   | Les valeurs que le script lit comme `args`. Une valeur qui n'est pas un objet est journalisée et ignorée                                                                                                                                                                                                                                   |
| `adds[].include`                                                                                               | non                         | `scripts/<name>.js` ou une liste de ces chemins                                          | aucun   | Fichiers de script exécutés d'abord, dans la même portée que le script                                                                                                                                                                                                                                                                     |
| `adds[].looting`                                                                                               | non                         | int                                                                                      | `0`     | Objets supplémentaires ajoutés pour chaque niveau de Pillage sur l'arme du tueur                                                                                                                                                                                                                                                           |
| `adds[].playerOnly`                                                                                            | non                         | booléen                                                                                  | `false` | `true` : l'ajout ne s'applique que lorsqu'un joueur a tué le mob, si bien qu'une mort par `/kill`, le feu ou un autre mob n'ajoute rien                                                                                                                                                                                                    |

- L'équipement ne tombe que si un joueur a tué le mob ou si la chance de drop du slot dépasse 1, donc un pack qui retire l'épée d'un squelette ne la voit disparaître que dans ces cas.
- Les retraits passent d'abord, puis les ajouts dans l'ordre, après les drops propres du mob et après les drops de rang.
- Un fichier peut aussi porter un `script` ou un `scriptFile` à lui, qui s'exécute après les retraits et les ajouts. Un script là-dedans qui renvoie `"cancel"` efface tous les drops de ce mob. Tout le contrat de script se trouve dans [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition).
- `mobDrops` dans la configuration désactive le dossier. Les drops sont des données serveur, donc le serveur seul suffit.

## Butin des joueurs

*artisanat, butin et commerce*

`<namespace>/player_loot/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent.

Vanilla 1.12 ne donne aucune table de butin aux joueurs : à la mort, seul l'inventaire tombe, et il n'existe aucun nom de table qu'un pack pourrait surcharger. RDPL en ajoute une, tirée à la mort d'un joueur :

```json
{
  "table": "mypack:entities/player",
  "mode": "add",
  "rollOnKeepInventory": false,
  "dropLoose": false
}
```

Une entrée peut être un script seul, sans table, et elle reçoit ses arguments et ses includes comme tout autre script :

```json
{
  "scriptFile": "scripts/death_toll.js",
  "args": { "toll": 5 },
  "include": ["scripts/common.js"]
}
```

| Clé                   | Requis              | Valeur                                          | Défaut  | Rôle                                                                                                                                                                                          |
| --------------------- | ------------------- | ----------------------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`            | non                 | liste de chaînes                                | aucun   | Identifiants de mods, espaces de noms de pack ou options `config:` qui doivent être présents, comme dans toute définition                                                                     |
| `table`               | non, avec un script | nom de table                                    |         | La table de butin tirée à la mort d'un joueur                                                                                                                                                 |
| `mode`                | non                 | `add` ou `replace`                              | `add`   | Indique si les objets de la table s'ajoutent à l'inventaire ou le remplacent                                                                                                                  |
| `rollOnKeepInventory` | non                 | booléen                                         | `false` | Indique si la table est tirée lors d'une mort où l'inventaire a été conservé. `true` : elle l'est. `false` : elle ne l'est pas                                                                |
| `script`              | non                 | texte                                           | aucun   | Texte de script en ligne à la place de `scriptFile`, jamais les deux. Il voit le joueur mourant comme `entity`, avec `drops` à côté. Renvoyer `"cancel"` efface les drops de cette mort       |
| `scriptFile`          | non                 | `scripts/<name>.js`                             | aucun   | Un fichier de script exécuté comme `script`, à la place de celui-ci                                                                                                                           |
| `args`                | non                 | objet                                           | aucun   | Les valeurs que le script lit comme `args`. Une valeur qui n'est pas un objet est journalisée et ignorée                                                                                      |
| `include`             | non                 | `scripts/<name>.js` ou une liste de ces chemins | aucun   | Fichiers de script exécutés d'abord, dans la même portée que le script                                                                                                                        |
| `when`                | non                 | objet                                           | aucun   | Juge le joueur mourant : les mêmes clés que le `when` d'une carte, plus `script`, qui voit le joueur mourant comme `player`. Retient l'entrée quand il échoue                                 |
| `dropLoose`           | non                 | booléen                                         | `false` | Indique si les objets sont posés directement au sol au lieu de rejoindre les butins de mort. `true` : elles sont posées au sol. `false` : elles rejoignent les butins de mort                 |
| `where`               | non                 | objet                                           | aucun   | `dimensions`, `environments`, `seasons`, `biomes` et `structures`, comme pour la condition `rdpl:where` ci-dessous, vérifiés à l'endroit où le joueur est mort. Absent, cela signifie partout |

`add` lâche les objets de la table en plus de l'inventaire : à utiliser pour des primes de meurtre. `replace` écarte l'inventaire et ne lâche que ce que la table tire. Une entrée `replace` ne retire jamais un objet [lié à l'âme](#objets-liés-à-lâme).

Avec `rollOnKeepInventory` à `false`, les morts sous `keepInventory` (et les morts en spectateur, qui conservent toujours l'inventaire) ne tirent rien. L'activer garde les morts coûteuses dans les mondes où l'inventaire est conservé.

Plusieurs fichiers se cumulent, chacun évalué pour son propre compte. Si une entrée applicable est en `replace`, l'inventaire est vidé une seule fois avant le tirage, de sorte qu'une entrée `add` à ses côtés est quand même appliquée.

La table est une table de butin ordinaire retrouvée par son nom : elle peut se trouver dans le pack à `loot_tables/entities/player.json`, être n'importe quelle table vanilla ou de mod, et être atteinte par `loot_injections`. Contexte de butin : le joueur qui meurt est l'entité dépouillée, le tueur (s'il y en a un) est le joueur qui tue, et la source de dégâts est définie — `killed_by_player`, `entity_properties`, `random_chance_with_looting`, `looting_enchant` et `quality` se comportent tous normalement.

Une fonction de butin est propre à RDPL, utilisable dans toute table avec une entité dépouillée : `rdpl:killed_name` donne à l'objet lâché le nom de la victime. `format` façonne le nom affiché (`%s` est la victime, par défaut simplement le nom), et `tag` écrit à la place le nom brut dans une clé de chaîne NBT, pour les objets qui la lisent eux-mêmes.

```json
{ "item": "mypack:human_skull", "weight": 1,
  "functions": [ { "function": "rdpl:killed_name", "format": "%s's Skull" } ] }
```

Deux conditions de butin sont propres à RDPL, utilisables dans n'importe quel pool ou entrée de n'importe quelle table :

```json
{ "item": "mypack:crest", "weight": 1,
  "conditions": [
    { "condition": "rdpl:standing", "advancement": "mypack:knight", "tag": "guard", "notTeam": "red" },
    { "condition": "rdpl:where", "dimensions": ["overworld"], "biomes": ["minecraft:plains"] }
  ] }
```

Un fichier `loot_injections`, un fichier `block_drops`, un fichier `mob_drops` et un fichier `player_loot` acceptent aussi un objet `where` aux mêmes clés, si bien que le pool injecté ou la règle ne s'applique qu'à cet endroit ; sans `where`, il s'applique partout, comme avant.

| Condition       | Clés                                                                                                                   | Ce qu'elle fait                                                                                                                                                                                                                                                        |
| --------------- | ---------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:standing` | `advancement`, `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | Vrai quand le joueur du contexte de butin remplit le statut, vérifié comme pour un verrou de recette : le tueur quand un joueur a tué l'entité butinée, sinon le joueur pour qui la table est tirée, comme celui qui ouvre un coffre. Sans joueur, la condition échoue |
| `rdpl:where`    | `dimensions`, `environments`, `seasons`, `biomes`, `structures`                                                        | Vrai quand le lieu du contexte de butin se trouve dans chaque clé donnée. Le lieu est l'entité butinée, sinon le joueur ; sans l'un ni l'autre, une clé qui demande une position échoue, et `dimensions` et `seasons` sont tout de même vérifiées                      |

Une entrée de script s'exécute après sa table, si elle en a une, et un script qui renvoie `"cancel"` efface les drops de cette mort, comme pour un drop de mob. Tout le contrat de script se trouve dans [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition).

**Mods de tombes.** Les objets tirés rejoignent les butins de mort ordinaires avant qu'un mod de tombes ne les lise, ils finissent donc dans la tombe avec tout le reste (`replace` met le contenu de la table dans la tombe à la place de l'inventaire). Cela vaut pour Gravestone, GraveStone Mod, Corail Tombstone et tout autre mod qui travaille à partir de la liste des butins de la mort. Aucune configuration requise.

`dropLoose` contourne entièrement la liste des butins : les objets sont posés directement dans le monde, les mods de tombes ne les voient donc jamais — l'inventaire va dans la tombe, les objets de la table traînent au sol pour le tueur. À utiliser pour des dépouilles qui reviennent au tueur plutôt qu'à la tombe de la victime. Sans mod de tombes, cela change peu de choses. Mise en garde : les objets existent avant que quoi que ce soit en aval puisse annuler les butins, donc les entrées qui ne doivent pas survivre à une mort annulée devraient s'en passer.

Réglez `playerLoot` de la catégorie `data` de la configuration sur `false` pour désactiver entièrement le dossier.

## Objets liés à l'âme

*artisanat, butin et commerce*

`<namespace>/soulbound/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent. Chaque fichier crée une marque, par un enchantement, une liste d'objets ou un booléen dans la balise propre de la pile, donc chaque fichier contient exactement un de `enchantment`, `items` et `nbt`. Un fichier sans aucun de ces trois, ou avec plusieurs, est consigné dans le journal et ignoré.

```json
{
  "enchantment": "mypack:binding_soul",
  "loseChance": 0.25,
  "rollOnKeepInventory": false,
  "graves": "player",
  "loseFirst": false,
  "keepVanishing": false,
  "tooltip": "Soulbound"
}
```

```json
{ "items": ["minecraft:elytra", "mypack:ruby_blade"], "tooltip": "mypack.tooltip.bound" }
```

```json
{ "nbt": "mypack_soulbound", "loseChance": 0.1 }
```

| Clé                                                                         | Requis         | Valeur                          | Défaut                                             | Rôle                                                                                                                                                                                                                                                                                             |
| --------------------------------------------------------------------------- | -------------- | ------------------------------- | -------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`                                                                  | non            | liste de chaînes                | aucun                                              | Identifiants de mods, espaces de noms de pack ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                                                                                        |
| `enchantment`                                                               | un parmi trois | identifiant d'enchantement      |                                                    | Tout enchantement enregistré : un du pack, de vanilla ou d'un autre mod. Une pile de niveau 1 ou plus est marquée. Un identifiant inconnu est consigné une fois et le fichier ignoré à l'usage                                                                                                   |
| `items`                                                                     | un parmi trois | liste d'identifiants d'objets   |                                                    | Marqués quelles que soient leurs balises. Sur 1.12.2, `:meta` et `:*` fonctionnent après l'identifiant, comme dans `tooltips`                                                                                                                                                                    |
| `nbt`                                                                       | un parmi trois | nom de balise                   |                                                    | Marqué quand la balise racine de la pile contient ce booléen à vrai                                                                                                                                                                                                                              |
| `loseChance`                                                                | non            | 0 à 1                           | `0`                                                | Chance par mort que la marque disparaisse : un niveau pour `enchantment` (le dernier niveau retire l'enchantement), l'indicateur pour `nbt`. Les marques `items` ne se perdent pas, la clé y est donc ignorée avec une ligne de journal. 0 jamais, 1 toujours, rien entre les deux n'est arrondi |
| `rollOnKeepInventory`                                                       | non            | booléen                         | `false`                                            | Si la chance est tirée lors d'une mort qui a conservé l'inventaire (règle keepInventory ou spectateur). `true` : elle l'est. `false` : elle ne l'est pas. Même nom et même défaut que `player_loot`                                                                                              |
| `graves`                                                                    | non            | `player` ou `grave`             | `player`                                           | `player` : l'objet n'atteint jamais la liste des butins, donc aucun mod de tombes ne le voit. `grave` : il voyage avec les butins ; un mod de tombes qui le prend ou le retire le garde, sinon il revient au joueur                                                                              |
| `loseFirst`                                                                 | non            | booléen                         | `false`                                            | `false` : l'objet revient cette mort et réapparaît sans la marque perdue. `true` : le tirage passe en premier, et un objet qui perd toute sa marque tombe comme les autres                                                                                                                       |
| `keepVanishing`                                                             | non            | booléen                         | `false`                                            | `false` : un objet avec la malédiction de disparition disparaît toujours, comme dans vanilla. `true` : la marque l'emporte                                                                                                                                                                       |
| `tooltip`                                                                   | non            | clé de langue ou texte brut     | `rdpl.tooltip.soulbound` (affiche « Lié à l'âme ») | La ligne affichée. Une chaîne vide n'en affiche aucune. Une clé de langue quand un fichier de langue chargé la possède, sinon du texte brut, comme `tooltips`                                                                                                                                    |
| `advancement`                                                               | non            | `namespace:path`                | aucun                                              | Le progrès que le joueur mourant doit avoir pour que cette marque garde quoi que ce soit. Sans lui, la marque ne s'applique pas à ce joueur                                                                                                                                                      |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | non            | comme dans un verrou de recette | aucun                                              | Le statut que le joueur mourant doit avoir pour que cette marque garde quoi que ce soit, vérifié comme pour un verrou de recette. `tag` accepte un nom ou une liste. Une marque qui ne s'applique pas au joueur ne marque rien lors de cette mort                                                |
| `baubles`                                                                   | non            | booléen                         | `false`                                            | `true` : un objet marqué porté dans un emplacement Baubles est aussi gardé, et revient dans le même emplacement à la réapparition si celui-ci est libre. Nécessite Baubles ; la clé ne fait rien sans lui                                                                                        |

Plusieurs marques sur une même pile : elle est marquée dès qu'une entrée correspond. `graves` vaut `player` si une entrée correspondante le dit. Chaque entrée `enchantment` ou `nbt` correspondante tire sa propre chance. Une ligne d'infobulle s'affiche pour chaque `tooltip` distinct et non vide des entrées correspondantes.

**À la mort.** Avec `graves` à `player`, la valeur par défaut, un objet marqué est retiré de l'inventaire au début de la mort, avant que tout mod de tombes ou la liste des butins ne le voie, et revient au joueur à la réapparition. Si un autre mod annule la mort, comme le fait un effet de type totem, les objets retournent dans l'inventaire.

**Perte de la marque.** Avec `loseFirst` à `false`, une marque perdue garde tout de même l'objet pour cette mort, et l'objet revient sans la marque. Avec `loseFirst` à `true`, le tirage passe en premier, et un objet qui perd toute sa marque tombe comme les autres.

**Tombes.** Avec `graves` à `grave`, les objets marqués rejoignent les butins avec le reste. Les objets qu'un mod de tombes prend restent avec lui, et les autres reviennent au joueur à la réapparition.

**keepInventory et spectateurs.** Vanilla garde tout lors d'une mort avec keepInventory et lors d'une mort en spectateur, donc rien n'est déplacé. Une marque n'est tirée lors d'une telle mort que si `rollOnKeepInventory` est vrai.

**Remplacement.** Une entrée `replace` de [Butin des joueurs](#butin-des-joueurs) ne retire jamais un objet lié à l'âme.

**Malédiction de disparition.** Vanilla détruit un objet maudit à la mort du joueur, avant que les butins n'existent. Un objet porteur de cette malédiction prend donc toujours le mode joueur quand `keepVanishing` est vrai, quelle que soit la valeur de `graves`. Avec `keepVanishing` à faux, il disparaît comme dans vanilla.

**Conditions.** Une marque avec `advancement` ou une clé de statut est vérifiée contre le joueur mourant à chaque étape de la mort. L'infobulle vérifie le joueur qui tient la pile, ainsi que le progrès et les lignes du scoreboard tels que le client les connaît. Les tags de scoreboard ne sont pas envoyés à un client : une marque conditionnée par `tag` n'affiche donc aucune ligne d'infobulle là-bas, bien que le serveur garde toujours l'objet.

**Ce qu'elle n'atteint pas.** Les objets hors de l'inventaire vanilla ne sont atteints que dans les emplacements Baubles, et seulement par une marque dont `baubles` vaut `true`.

**Configuration.** Réglez `soulbound` de la catégorie `data` de la configuration sur `false` pour désactiver le dossier : aucun fichier n'est lu, rien n'est conservé et aucune infobulle n'apparaît. L'infobulle est aussi désactivée quand `vanillaClients` vaut `true`, et elle nécessite le mod côté client. Le marquage fonctionne avec un serveur seul et des clients vanilla.

## Variété alimentaire

*artisanat, butin et commerce*

`<namespace>/diets/*.json`

Le nom du fichier est libre, seul le dossier est lu, et un seul fichier compte : s'il y en a plusieurs, le premier chargé est utilisé, les autres sont consignés dans le journal et ignorés.

Normalement, un aliment nourrit pareil, quel que soit le nombre de fois où on le mange. Un fichier ici fait qu'un aliment déjà présent parmi les derniers repas d'un joueur nourrit moins, et qu'un régime varié nourrit plus. Sans fichier, rien ne change et rien n'est suivi.

```json
{
  "requires": [],
  "memory": 8,
  "tooltip": true,
  "repeat": [1.0, 0.5, 0.25],
  "exempt": ["minecraft:rotten_flesh", "minecraft:spider_eye", "#listAllmeatraw"],
  "variety": [ { "distinct": 4, "multiplier": 1.25, "effects": [ { "potion": "minecraft:regeneration", "duration": 200 } ] },
               { "distinct": 7, "multiplier": 1.5, "effects": [ { "potion": "minecraft:resistance" } ], "runs": "mypack:diet/well_fed" } ],
  "keepOnDeath": { "hunger": [4, 20], "saturation": [0, 20] }
}
```

| Clé           | Requis | Valeur                                          | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------- | ------ | ----------------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `memory`      | non    | int ≥ 1                                         | `10`    | Le nombre de repas que chaque joueur retient ; le plus ancien est oublié en premier                                                                                                                                                                                                                                                                                                                                                                                                            |
| `repeat`      | non    | liste de float ≥ 0                              | `[1.0]` | Le multiplicateur de la 1re, 2e, 3e fois où le même aliment figure parmi les repas retenus ; la dernière entrée se répète                                                                                                                                                                                                                                                                                                                                                                      |
| `variety`     | non    | liste d'objets                                  | aucun   | Chaque objet a `distinct` (int ≥ 1) et `multiplier` (float ≥ 0) : dès que les repas retenus comptent autant d'aliments différents, le gain est multiplié par `multiplier`                                                                                                                                                                                                                                                                                                                      |
| `groups`      | non    | liste de textes                                 | aucun   | Identifiants d'objets ou noms `#ore` ; un aliment correspondant compte comme cette entrée, donc un nom de minerai vaut un aliment ; la première l'emporte                                                                                                                                                                                                                                                                                                                                      |
| `exempt`      | non    | liste de textes                                 | aucun   | Ids d'objet ou noms `#ore` ; un aliment qui correspond à une entrée est laissé tranquille : il n'est ni mémorisé ni compté, et son gain n'est jamais modifié. Prime sur `groups`                                                                                                                                                                                                                                                                                                               |
| `effects`     | non    | liste d'objets                                  | aucun   | Dans un objet `variety` : effets de potion donnés après chaque repas tant que ce palier est le plus haut atteint par le joueur. Chacun a `potion`, `duration` en ticks (défaut `1200`), `amplifier`, `ambient` et `showParticles` (défaut `false`)                                                                                                                                                                                                                                             |
| `runs`        | non    | id de fonction                                  | aucun   | Dans un objet `variety` : une fonction exécutée en tant que le joueur au repas qui le fait monter dans ce palier depuis en dessous, une fois par franchissement                                                                                                                                                                                                                                                                                                                                |
| `script`      | non    | texte                                           | aucun   | Dans un objet `variety` : texte de script en ligne, exécuté avec `runs` au même repas, une fois par franchissement. Jamais avec `scriptFile` dans le même palier                                                                                                                                                                                                                                                                                                                               |
| `scriptFile`  | non    | `scripts/<name>.js`                             | aucun   | Dans un objet `variety` : un fichier de script exécuté comme `script`                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `args`        | non    | objet                                           | aucun   | Dans un objet `variety` : les valeurs que le script lit comme `args`. Une valeur qui n'est pas un objet est journalisée et ignorée                                                                                                                                                                                                                                                                                                                                                             |
| `include`     | non    | `scripts/<name>.js` ou une liste de ces chemins | aucun   | Dans un objet `variety` : fichiers de script exécutés d'abord, dans la même portée que le script                                                                                                                                                                                                                                                                                                                                                                                               |
| `keepOnDeath` | non    | objet                                           | aucun   | À la réapparition après une mort, le nouveau joueur reprend la faim et la saturation de l'ancien, chacune bornée par la plage `hunger` ou `saturation`, une paire `[min, max]` comprise entre 0 et 20, `[0, 20]` par défaut. Sans cette clé, la remise à zéro de vanilla reste en place. Un fichier qui ne contient que cette clé n'est pas un fichier de régime : il ne fixe aucun régime et ne compte pas comme le fichier de régime unique. Le premier fichier qui définit la clé l'emporte |
| `tooltip`     | non    | booléen                                         | `false` | `true` : chaque aliment affiche une ligne de plus dans son infobulle, indiquant si le joueur l'a déjà mangé, ne l'a jamais mangé, ou si l'aliment ne compte pas. `false` : les infobulles des aliments restent telles quelles. Le pack doit aussi être installé côté client                                                                                                                                                                                                                    |
| `messages`    | non    | objet                                           | —       | Barre d'action après un repas : `repeat` si le multiplicateur de répétition est sous 1, `variety` s'il est au-dessus ; texte, clé ou `""` ; défaut `rdpl.diet.*`                                                                                                                                                                                                                                                                                                                               |
| `requires`    | non    | liste de chaînes                                | aucun   | Ids de mod, espaces de noms de pack ou options `config:` qui doivent être présents, comme pour toute définition                                                                                                                                                                                                                                                                                                                                                                                |

Une valeur incorrecte consigne une erreur avec le nom du fichier, et ce fichier est ignoré. Une potion qui n'existe pas est ignorée au moment de donner l'effet. `runs` se déclenche de nouveau si des repas sortent de la mémoire, que le joueur retombe sous le palier puis y remonte. Une entrée `exempt` qui ne correspond à rien consigne un avertissement avec le nom du fichier et de l'entrée, et seule cette entrée est ignorée ; le reste du fichier est chargé.

Partout où une condition d'équipe ou de score est lue, comme le `when` d'une carte, un passage ou une récompense de cœurs gagnés, `dietAtLeast` (entier ≥ 1) fonctionne à côté : elle est vraie tant que les repas mémorisés du joueur comptent au moins autant d'aliments différents, `groups` appliqués. Ajoutez `"dietCount": "lifetime"` à côté pour compter chaque aliment différent que le joueur a déjà mangé, au lieu des seuls repas mémorisés ; `"dietCount": "memory"` est le défaut et l'ancien comportement. Sans fichier de Variété alimentaire, elle n'est jamais remplie et le journal consigne une erreur.

Quand un joueur finit de manger, la faim et la saturation que l'aliment a réellement rendues (après le plafond propre à vanilla) sont multipliées par un seul nombre : l'entrée de `repeat` selon le nombre de fois où l'aliment figure déjà parmi les repas retenus (aucune fois, c'est la 1re entrée), multipliée par le palier de `variety` ayant le plus grand `distinct` atteint, où qu'il se trouve dans le fichier. `distinct` compte les aliments différents parmi les repas retenus, celui-ci compris, une fois la liste ramenée à `memory`. Le gain de faim est arrondi à des demi-cuisses entières et le nouveau niveau de faim reste entre 0 et 20 ; la saturation est mise à l'échelle de la même façon et ne dépasse jamais le nouveau niveau de faim. Avec l'exemple ci-dessus, une deuxième pomme d'affilée rend moitié moins, et le quatrième aliment différent en mémoire rend 1,25 fois plus.

Chaque aliment compte : vanilla, celui d'un mod ou d'un pack, y compris celui défini par `overrides`. Un aliment qui donne 1 point de faim ou plus est toujours retenu, même quand le joueur est déjà rassasié et que rien n'est restauré, si bien qu'une pomme dorée mangée à pleine faim compte. Un aliment qui ne donne aucun point de faim ne compte que si le repas fait monter la faim ou la saturation ; les potions et le lait ne comptent jamais. Le gâteau compte aussi, une part par repas, comme l'aliment `minecraft:cake`, et c'est le cas d'un bloc de gâteau d'un mod qui étend celui de vanilla ; `groups` et `exempt` s'appliquent à lui par son objet. Un objet qui n'est pas un aliment, ni un gâteau, ni un aliment créé par un override ne compte jamais, quoi qu'il restaure. La ligne `tooltip` suit la même règle, si bien qu'elle s'affiche sur le gâteau et sur les aliments créés par override, et sur rien d'autre. Les repas sont conservés par joueur et survivent à la mort et aux redémarrages.

Outre les repas mémorisés, chaque joueur a une liste à vie : chaque aliment différent qu'il a déjà mangé, avec `groups` et `exempt` appliqués, jamais réduite par `memory`. Elle survit à la mort et aux redémarrages. Un joueur dont la sauvegarde précède la liste la reçoit remplie une seule fois, à partir de ses repas mémorisés. La liste n'est lue que là où un pack le demande avec `dietCount` `lifetime`, dans une récompense ou une perte de cœurs et dans tout `dietAtLeast` ; `repeat` et `variety` utilisent toujours les repas mémorisés.

Un aliment avec variantes, comme la pomme dorée, compte chaque variante comme un aliment à part.

## Villageois et échanges

*artisanat, butin et commerce*

`<namespace>/villagers/*.json`

Le chemin du fichier est le nom de registre de la profession : `mypack/villagers/jeweller.json` enregistre donc `mypack:jeweller`, qu'un échange désigne ensuite dans `profession`.

```json
{
  "careers": ["gem_cutter", "appraiser"],
  "texture": "mypack:textures/entity/villager/jeweller.png",
  "zombieTexture": "mypack:textures/entity/zombie_villager/jeweller.png"
}
```

| Clé             | Requis | Valeur            | Défaut                       | Rôle                                                                                   |
| --------------- | ------ | ----------------- | ---------------------------- | -------------------------------------------------------------------------------------- |
| `careers`       | oui    | liste de noms     | aucun                        | Les carrières proposées par cette profession. Une profession sans carrière est refusée |
| `texture`       | non    | chemin de texture | le villageois vanilla        | L'apparence du villageois                                                              |
| `zombieTexture` | non    | chemin de texture | le zombie villageois vanilla | Son apparence une fois zombifié                                                        |

### Échanges

*villageois et échanges*

`<namespace>/trades/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent.

```json
{
  "trades": [
    {
      "profession": "mypack:jeweller",
      "career": "gem_cutter",
      "level": 1,
      "maxUses": 12,
      "buy": { "item": "minecraft:emerald", "min": 2, "max": 4 },
      "buySecondary": { "item": "minecraft:gold_nugget", "min": 1, "max": 2 },
      "sell": { "item": "mypack:ruby", "min": 1 }
    }
  ]
}
```

| Clé            | Requis | Valeur            | Défaut | Rôle                                     |
| -------------- | ------ | ----------------- | ------ | ---------------------------------------- |
| `profession`   | oui    | nom de profession |        | À qui appartient cet échange             |
| `career`       | oui    | nom de carrière   |        | Quelle carrière au sein de celle-ci      |
| `level`        | non    | entier            | `1`    | À quel palier d'échange il apparaît      |
| `maxUses`      | non    | entier            | `12`   | Nombre d'utilisations avant blocage      |
| `buy`          | oui    | pile              |        | Ce que demande le villageois             |
| `buySecondary` | non    | pile              | aucun  | Un second objet demandé en plus de `buy` |
| `sell`         | oui    | pile              |        | Ce que le villageois donne en échange    |

Une pile s'écrit `item` avec `min` (`1`) et `max` (`min`), donc un prix fixe n'est que `min`. Ajoutez `nbt` pour demander ou remettre une pile avec balise :

```json
{ "item": "minecraft:potion", "min": 1, "nbt": "{Potion:\"minecraft:healing\"}" }
```

| Clé    | Requis | Valeur              | Défaut | Ce qu'elle fait                                                                                                                            |
| ------ | ------ | ------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `item` | oui    | nom d'objet         |        | L'objet, sous la forme `mod:item` ou `mod:item:meta`                                                                                       |
| `min`  | non    | int                 | `1`    | Le nombre, ou le plus petit nombre                                                                                                         |
| `max`  | non    | int                 | `min`  | Le plus grand nombre                                                                                                                       |
| `nbt`  | non    | texte NBT (`{...}`) | aucun  | La balise de la pile. Le même texte peut suivre le nom de l'objet à la place, sous la forme `minecraft:potion{Potion:"minecraft:healing"}` |

Partout où un nom est lu comme une pile, un `{...}` qui le suit fixe la balise de la pile, et une porte, un combustible ou toute autre vérification qui compare des piles accepte toute pile portant au moins ces balises, si bien qu'une pile simple de l'objet ne compte pas. Un nom dans une pile qui n'existe plus est aussi recherché dans les renommages du registre.

Un tableau `clear` à côté de `trades` retire les échanges qu'une carrière possède déjà. Un fichier peut contenir `clear` sans `trades`.

```json
{
  "clear": [
    { "profession": "minecraft:farmer", "career": "farmer", "level": 1 },
    { "profession": "minecraft:librarian", "requires": ["mypack:library"] },
    { "profession": "minecraft:farmer", "career": "farmer", "sells": "minecraft:bread" },
    { "profession": "minecraft:farmer", "buys": ["minecraft:wheat", "#cropPumpkin"] }
  ]
}
```

| Clé                  | Requis | Valeur              | Défaut | Rôle                                                                                                                                          |
| -------------------- | ------ | ------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `clear`              | non    | tableau             | aucun  | Les carrières à vider, chacune sous forme d'objet                                                                                             |
| `clear[].profession` | oui    | nom de profession   |        | Dont les échanges sont retirés                                                                                                                |
| `clear[].career`     | non    | nom de carrière     | toutes | Quelle carrière au sein de celle-ci ; toutes les carrières de la profession si omis                                                           |
| `clear[].level`      | non    | `1` à `5`           | tous   | Quel palier d'échange vider ; tous les paliers si omis                                                                                        |
| `clear[].requires`   | non    | liste de mods       | aucun  | L'entrée ne s'applique que lorsque ces mods sont chargés, comme `requires` ailleurs                                                           |
| `clear[].sells`      | non    | sélecteurs d'objets | aucun  | Ne retire que les échanges dont l'objet obtenu correspond ; les autres échanges de la carrière restent                                        |
| `clear[].buys`       | non    | sélecteurs d'objets | aucun  | Ne retire que les échanges dont un objet payé correspond dans l'un des deux emplacements de prix ; les autres échanges de la carrière restent |

`sells` et `buys` acceptent un nom ou une liste de noms : `mod:item`, `mod:item:meta`, `mod:*` pour tout un mod, `#oredictname` et `@tab:Label`. Avec les deux, un échange doit correspondre aux deux pour être retiré. Un `clear` avec `sells` ou `buys` retire les échanges correspondants des listes que la carrière possède déjà, dans le `level` et la `career` donnés, et laisse le reste. Un sélecteur qui ne correspond à aucun objet écrit une ligne dans le journal qui nomme le fichier et le sélecteur, et cette entrée ne retire rien.

Vider retire les échanges donnés à la carrière par vanilla et les autres mods, une fois que chaque mod a ajouté les siens, et avant l'ajout de tout échange de votre pack. Les échanges qu'un mod ajoute plus tard, au démarrage du serveur, ne sont pas retirés. Les villageois qui possèdent déjà des échanges les conservent. Vider le palier 1 sans rien ajouter laisse un villageois incapable d'échanger. Les échanges du pack passent désormais après ceux des autres mods au même palier.

Un échange peut aussi dépendre du joueur qui ouvre la fenêtre. Un joueur qui ne remplit pas une condition ne voit pas l'échange, et les autres joueurs ne sont pas touchés. Toutes les conditions doivent être remplies, et elles sont vérifiées à chaque ouverture de la fenêtre.

```json
{
  "trades": [
    {
      "profession": "minecraft:farmer",
      "career": "farmer",
      "level": 1,
      "advancement": "mypack:ready",
      "team": "red",
      "objective": "rep",
      "scoreAtLeast": 5,
      "priceScale": { "objective": "rep", "perPoint": -0.1, "min": 0.5, "max": 2.0 },
      "buy": { "item": "minecraft:clay_ball", "min": 10 },
      "sell": { "item": "minecraft:emerald" }
    }
  ]
}
```

| Clé                                    | Requis | Valeur                                        | Défaut | Rôle                                                                                                                                                                                                                                                             |
| -------------------------------------- | ------ | --------------------------------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                          | non    | `namespace:path`                              | aucun  | Seul un joueur qui a ce progrès voit l'échange                                                                                                                                                                                                                   |
| `team`                                 | non    | nom d'équipe                                  | aucun  | Seul un membre de cette équipe du tableau des scores voit l'échange                                                                                                                                                                                              |
| `objective`, `scoreAtLeast`            | non    | texte, entier                                 | aucun  | Seul un joueur dont le score dans l'objectif atteint au moins cette valeur voit l'échange. Les deux sont nécessaires, et un joueur sans score échoue                                                                                                             |
| `notTeam`, `anyTeam`, `tag`, `scoreOf` | non    | comme dans un verrou de recette               | aucun  | `team` accepte aussi une liste. `notTeam` masque l'échange à un membre de ces équipes, `anyTeam` (`true`) exige que le joueur soit dans une équipe, `tag` exige chaque tag de scoreboard donné, et `scoreOf` réglé sur `team` lit la ligne de l'équipe du joueur |
| `dimensions`                           | non    | liste d'identifiants ou de noms de dimensions | aucun  | Proposé uniquement lorsque le villageois se trouve dans l'une de ces dimensions, par identifiant ou nom, comme `-1` ou `the_nether`                                                                                                                              |
| `environments`                         | non    | liste de noms d'environnements                | aucun  | Proposé uniquement quand l'un de ces environnements est actif à la position du villageois. C'est une condition sur l'échange ; la liste `trades` d'un environnement est une autre façon de donner d'autres échanges à un villageois                              |
| `seasons`                              | non    | liste de noms de saisons                      | aucun  | Proposé uniquement lorsque la dimension du villageois est dans l'une de ces saisons                                                                                                                                                                              |
| `priceScale`                           | non    | objet                                         | aucun  | Multiplie la quantité de `buy` par `clamp(1 + score * perPoint, min, max)`, arrondie, d'au moins 1 et d'au plus la taille de la pile. `objective` et `perPoint` sont requis, `min` vaut `0.0` par défaut et `max` `10.0`, et un joueur sans score compte pour 0  |

`priceScale` ne change que `buy`, jamais `buySecondary`. Le jeu distingue un échange conditionnel des autres échanges du villageois par sa profession et ses objets (`buy`, `buySecondary` et `sell`, avec leurs métadonnées), donc donnez-lui des objets qu'aucun autre échange de cette profession n'utilise. Deux échanges du pack avec les mêmes objets : le second est ignoré et consigné dans le journal. Il en va de même pour les échanges conditionnels à l'intérieur de la liste `trades` d'un environnement, comparés uniquement au sein de cet environnement, si bien que deux environnements peuvent chacun porter un échange aux mêmes objets. Les villageois dont les échanges ont déjà été générés les conservent.

---

[Sommaire](../../HOWTO.md#français) · [← Précédent](03-blocks-and-items-2.md) · [Suivant →](05-creatures-and-hazards-1.md)
